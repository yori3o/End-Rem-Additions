package com.yori3o.endrem_additions.mixin;

import com.teamremastered.endrem.item.JsonEye;
import java.util.ArrayList;
import java.util.List;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = JsonEye.class, remap = false)
public abstract class JsonEyeMixin {
    @Inject(method = "load()Ljava/util/ArrayList;", at = @At("RETURN"))
    private static void endrem_additions$register(CallbackInfoReturnable<ArrayList<JsonEye>> result) {
        var eyes = result.getReturnValue();
        eyes.add(new JsonEye("fishing_eye", "uncommon", "endrem:gameplay/fishing/fish",
            new ArrayList<>(List.of("minecraft:gameplay/fishing/fish"))));
        eyes.add(new JsonEye("potato_eye", "uncommon", "endrem:blocks/potato_eye",
            new ArrayList<>(List.of("minecraft:blocks/potatoes"))));
        eyes.add(new JsonEye("trial_eye", "rare", "endrem:trial_chamber/trial_eye",
            new ArrayList<>(List.of("minecraft:chests/trial_chambers/reward_ominous_rare"))));
        eyes.add(new JsonEye("sculk_eye", "uncommon", "endrem:chests/sculk_eye",
            new ArrayList<>(List.of("minecraft:chests/ancient_city"))));
        eyes.add(new JsonEye("ominous_eye", "rare"));
        if (endrem_additions$loaded("aether")) {
            eyes.add(new JsonEye("aether_eye", "uncommon", "endrem:aether/aether_eye",
                new ArrayList<>(List.of("aether:chests/ruined_portal",
                    "aether:chests/dungeon/bronze/bronze_dungeon_reward",
                    "aether:chests/dungeon/silver/silver_dungeon_reward",
                    "aether:chests/dungeon/gold/gold_dungeon_reward"))));
        }
        if (endrem_additions$loaded("bosses_of_mass_destruction")) {
            eyes.add(new JsonEye("blossom_eye", "rare", "endrem:bosses_of_mass_destruction/void_blossom",
                new ArrayList<>(List.of("bosses_of_mass_destruction:entities/void_blossom"))));
        }
    }

    private static boolean endrem_additions$loaded(String id) {
        //? if fabric {
        return net.fabricmc.loader.api.FabricLoader.getInstance().isModLoaded(id);
        //? } else {
        /*return net.neoforged.fml.loading.LoadingModList.get().getModFileById(id) != null;
        *///? }
    }
}
