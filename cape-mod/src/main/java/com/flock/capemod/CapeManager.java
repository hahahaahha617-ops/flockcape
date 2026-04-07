package com.flock.capemod;

import net.minecraft.util.Identifier;

import java.util.*;

public class CapeManager {
    private static final Set<UUID> WHITELISTED_PLAYERS = new HashSet<>();
    private static final Map<String, CapeData> CAPES = new LinkedHashMap<>();
    private static String equippedCapeId = null;
    private static int tickCounter = 0;

    static {
        WHITELISTED_PLAYERS.add(UUID.fromString("a0b6f7bb-458c-48e9-b649-ce15f635bea4")); // swexity
        WHITELISTED_PLAYERS.add(UUID.fromString("da2ef042-b12c-4da4-9605-17a17bb89ae3")); // doctoaxolotl
        WHITELISTED_PLAYERS.add(UUID.fromString("3b04c5e7-d33b-4cb5-b744-91579a6e57ee")); // 3fjm
    }

    public static void init() {
        registerCape(new CapeData("gem", "Gem Cape", 1, 4));
        registerCape(new CapeData("gold_cloak", "Gold Cloak", 1, 4));
        registerCape(new CapeData("code_cloak", "Code Cloak", 1, 4));
        registerCape(new CapeData("amethyst_cloak", "Amethyst Cloak", 1, 4));
        registerCape(new CapeData("black_life", "Don't Touch My Life (Black)", 1, 4));
        registerCape(new CapeData("diamond_cloak", "Diamond Cloak", 1, 4));
        registerCape(new CapeData("silver_cloak", "Silver Cloak", 1, 4));
        registerCape(new CapeData("demon_dead", "Demon 2024 Dead", 1, 4));
        registerCape(new CapeData("white_life", "Don't Touch My Life (White)", 1, 4));
        registerCape(new CapeData("nebula", "Nebula Cape", 1, 4));
        registerCape(new CapeData("goated_cloak", "Goated Cloak", 1, 4));
        registerCape(new CapeData("end_crystal", "End Crystal Cape", 1, 4));
        registerCape(new CapeData("rocket_cloak", "Rocket Cloak (Jan 2025)", 1, 4));
    }

    private static void registerCape(CapeData cape) {
        CAPES.put(cape.getId(), cape);
    }

    public static boolean isPlayerWhitelisted(UUID uuid) {
        return WHITELISTED_PLAYERS.contains(uuid);
    }

    public static Collection<CapeData> getAllCapes() {
        return CAPES.values();
    }

    public static CapeData getCape(String id) {
        return CAPES.get(id);
    }

    public static void equipCape(String capeId) {
        if (CAPES.containsKey(capeId)) {
            equippedCapeId = capeId;
        }
    }

    public static void unequipCape() {
        equippedCapeId = null;
    }

    public static String getEquippedCapeId() {
        return equippedCapeId;
    }

    public static boolean hasCustomCape() {
        return equippedCapeId != null;
    }

    public static Identifier getCurrentCapeTexture() {
        if (equippedCapeId == null) return null;
        CapeData cape = CAPES.get(equippedCapeId);
        if (cape == null) return null;
        return cape.getTextureForTick(tickCounter);
    }

    public static void tick() {
        tickCounter++;
    }

    public static int getTickCounter() {
        return tickCounter;
    }
}
