package archives.tater.phantomfall.mixin;
import archives.tater.phantomfall.PhantomFall;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.damagesource.DamageSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
@Mixin(LivingEntity.class)
public class PickupMixin {
    @Inject(method="hurt",at=@At("RETURN"))
    private void phantomfall$pickup(DamageSource source,float amount,CallbackInfoReturnable<Boolean> cir){
        LivingEntity entity=(LivingEntity)(Object)this;
        if(cir.getReturnValueZ() && !entity.level().isClientSide && entity.isAlive())
            PhantomFall.pickup(entity,source);
    }
}
