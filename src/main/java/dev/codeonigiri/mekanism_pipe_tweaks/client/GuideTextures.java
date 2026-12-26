package dev.codeonigiri.mekanism_pipe_tweaks.client;

import dev.codeonigiri.mekanism_pipe_tweaks.MekanismPipeTweaks;
import java.util.List;
import net.minecraft.resources.Identifier;

public final class GuideTextures {
    /** A side that is connected, or (in placement mode) an empty side a transmitter can go on. */
    public static final Identifier CONNECT = texture("tool_pipe_connect");
    /** A side that is disconnected. Placement mode draws nothing on occupied sides. */
    public static final Identifier BLOCK = texture("tool_pipe_block");

    /** The cell icons, in the order the renderer submits their batches. */
    public static final List<Identifier> ICONS = List.of(CONNECT, BLOCK);

    private GuideTextures() {
    }

    private static Identifier texture(String name) {
        return Identifier.fromNamespaceAndPath(MekanismPipeTweaks.MOD_ID, "textures/gui/overlay/" + name + ".png");
    }
}
