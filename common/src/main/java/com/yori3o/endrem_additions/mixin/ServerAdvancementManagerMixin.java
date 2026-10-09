package com.yori3o.endrem_additions.mixin;


import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.yori3o.endrem_additions.OptionalEyeRegistry;
import com.yori3o.endrem_additions.PlatformUtils;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.ServerAdvancementManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.HashMap;
import java.util.Map;



@Mixin(ServerAdvancementManager.class)
public abstract class ServerAdvancementManagerMixin {

    private static final ResourceLocation ROOT_ADVANCEMENT =
            ResourceLocation.fromNamespaceAndPath("endrem", "main/root");

    @ModifyVariable(
            method = "apply",
            at = @At("HEAD"),
            argsOnly = true,
            ordinal = 0
    )
    private Map<ResourceLocation, JsonElement> yo_hooks$filterOptionalEyes(
            Map<ResourceLocation, JsonElement> advancements
    ) {
        Map<ResourceLocation, JsonElement> filtered =
                new HashMap<>(advancements);

        Map<String, Boolean> availability = new HashMap<>();

        for (var entry : OptionalEyeRegistry.OPTIONAL_EYES.entrySet()) {
            String criterion = entry.getKey();
            String modId = entry.getValue().modId();

            boolean registered = PlatformUtils.isModLoaded(modId);
            availability.put(criterion, registered);

            if (!registered) {
                ResourceLocation advancementId =
                        ResourceLocation.fromNamespaceAndPath(
                                "endrem",
                                "main/" + criterion
                        );

                filtered.remove(advancementId);
            }
        }

        JsonElement rootElement = filtered.get(ROOT_ADVANCEMENT);

        if (rootElement == null || !rootElement.isJsonObject()) {
            return filtered;
        }

        JsonObject root = rootElement.getAsJsonObject();

        if (!root.has("criteria") || !root.has("requirements")) {
            return filtered;
        }

        JsonObject criteria = root.getAsJsonObject("criteria");
        JsonArray requirements = root.getAsJsonArray("requirements");

        for (var entry : availability.entrySet()) {
            if (entry.getValue()) {
                continue;
            }

            String criterion = entry.getKey();

            criteria.remove(criterion);

            for (int i = requirements.size() - 1; i >= 0; i--) {
                JsonArray group = requirements.get(i).getAsJsonArray();

                for (int j = group.size() - 1; j >= 0; j--) {
                    if (criterion.equals(group.get(j).getAsString())) {
                        group.remove(j);
                    }
                }

                if (group.isEmpty()) {
                    requirements.remove(i);
                }
            }
        }

        return filtered;
    }
}