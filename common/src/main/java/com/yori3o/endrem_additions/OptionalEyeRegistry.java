package com.yori3o.endrem_additions;


import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

import com.teamremastered.endrem.item.JsonEye;
import com.teamremastered.endrem.util.FileUtils;



public final class OptionalEyeRegistry {

    public record OptionalEye(String modId, String name, String lootTableId) {}

    public static final Map<String, OptionalEye> OPTIONAL_EYES =
            new LinkedHashMap<>();

    private OptionalEyeRegistry() {}

    public static void registerIfModLoaded(
            ArrayList<JsonEye> eyes,
            String modId,
            String name,
            String rarity,
            String lootTable,
            String... lootConditions
    ) throws FileNotFoundException {
        OPTIONAL_EYES.put(name, new OptionalEye(modId, name, lootTable));

        if (!PlatformUtils.isModLoaded(modId)) {
            return;
        }

        eyes.add(new JsonEye(
                name,
                rarity,
                lootTable,
                FileUtils.createStringArrayList(lootConditions)
        ));
    }
}