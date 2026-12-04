package network.vonix.ironsteleportguard;

import net.minecraftforge.fml.common.Mod;

/** Server-side compatibility companion; behavior is supplied by the guarded mixin. */
@Mod(IronTeleportGuard.MOD_ID)
public final class IronTeleportGuard {
    public static final String MOD_ID = "irons_teleport_guard";

    public IronTeleportGuard() {
        // The mixin configuration is discovered from mods.toml.
    }
}
