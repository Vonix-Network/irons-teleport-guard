package network.vonix.ironsteleportguard;

import java.util.List;
import java.util.Set;

import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/** Applies the guard only when Iron's Spellbooks is present on the server. */
public final class IronTeleportGuardMixinPlugin implements IMixinConfigPlugin {
    private static final String TARGET = "io.redspace.ironsspellbooks.spells.ender.TeleportSpell";
    private static boolean targetPresent;


    @Override
    public void onLoad(final String mixinPackage) {
        final var targetUrl = IronTeleportGuardMixinPlugin.class.getClassLoader()
                .getResource(TARGET.replace('.', '/') + ".class");
        targetPresent = targetUrl != null;
    }

    @Override
    public String getRefMapperConfig() { return null; }

    @Override
    public boolean shouldApplyMixin(final String targetClassName, final String mixinClassName) {
        return targetPresent && TARGET.equals(targetClassName);
    }

    @Override public void acceptTargets(final Set<String> myTargets, final Set<String> otherTargets) { }
    @Override public List<String> getMixins() { return null; }
    @Override public void preApply(final String targetClassName, final ClassNode targetClass,
                                   final String mixinClassName, final IMixinInfo mixinInfo) { }
    @Override public void postApply(final String targetClassName, final ClassNode targetClass,
                                    final String mixinClassName, final IMixinInfo mixinInfo) { }

}
