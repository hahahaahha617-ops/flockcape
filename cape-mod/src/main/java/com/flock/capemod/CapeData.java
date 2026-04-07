package com.flock.capemod;

import net.minecraft.util.Identifier;
import java.util.ArrayList;
import java.util.List;

public class CapeData {
    private final String id;
    private final String displayName;
    private final int frameCount;
    private final int frameSpeed;
    private final List<Identifier> frameTextures;

    public CapeData(String id, String displayName, int frameCount, int frameSpeed) {
        this.id = id;
        this.displayName = displayName;
        this.frameCount = frameCount;
        this.frameSpeed = frameSpeed;
        this.frameTextures = new ArrayList<>();

        for (int i = 0; i < frameCount; i++) {
            if (frameCount == 1) {
                frameTextures.add(Identifier.of(FlockCapesMod.MOD_ID, "textures/capes/" + id + ".png"));
            } else {
                frameTextures.add(Identifier.of(FlockCapesMod.MOD_ID, "textures/capes/" + id + "/frame_" + i + ".png"));
            }
        }
    }

    public String getId() { return id; }
    public String getDisplayName() { return displayName; }
    public int getFrameCount() { return frameCount; }
    public int getFrameSpeed() { return frameSpeed; }

    public Identifier getTextureForTick(int tick) {
        if (frameCount <= 1) return frameTextures.get(0);
        int frame = (tick / frameSpeed) % frameCount;
        return frameTextures.get(frame);
    }

    public Identifier getPreviewTexture() {
        return frameTextures.get(0);
    }
}
