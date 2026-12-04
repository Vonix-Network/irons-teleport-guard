package network.vonix.ironsteleportguard.mixin;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.api.spells.CastSource;
import io.redspace.ironsspellbooks.api.spells.ICastData;
import io.redspace.ironsspellbooks.spells.ender.TeleportSpell;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

/**
 * Guards the consumer boundary in Iron's Spellbooks TeleportSpell.
 *
 * <p>TeleportSpell accepts only its own TeleportData. A queued cast can leave a
 * different ICastData value in MagicData; discard that invalid cast instead of
 * allowing the host's unchecked cast to kill the server tick loop. A valid
 * TeleportData value is untouched.</p>
 */
@Mixin(value = TeleportSpell.class, remap = false)
public abstract class TeleportSpellGuardMixin {
    private static final Logger LOGGER = LogManager.getLogger("Iron's Teleport Guard");

    @Inject(method = "onCast", at = @At("HEAD"), cancellable = true, remap = false, require = 1)
    private void guardIncompatibleCastData(final Level level, final int spellLevel,
                                           final LivingEntity entity, final CastSource source,
                                           final MagicData magicData, final CallbackInfo callback) {
        ICastData data = magicData.getAdditionalCastData();
        if (data != null && !(data instanceof TeleportSpell.TeleportData)) {
            magicData.resetAdditionalCastData();
            LOGGER.warn("Discarded TeleportSpell cast with incompatible additional cast data: {}",
                    data.getClass().getName());
            callback.cancel();
        }
    }
}
