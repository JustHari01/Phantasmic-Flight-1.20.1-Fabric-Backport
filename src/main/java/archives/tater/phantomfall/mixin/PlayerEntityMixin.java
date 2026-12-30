package archives.tater.phantomfall.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Phantom;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import archives.tater.phantomfall.PhantomFallAttachments;
import net.minecraft.network.syncher.*;
import net.minecraft.nbt.CompoundTag;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Player.class)
public abstract class PlayerEntityMixin extends LivingEntity implements PhantomFallAttachments.Carrier {
    @Unique private static final EntityDataAccessor<CompoundTag> PHANTOMFALL_DATA =
        SynchedEntityData.defineId(Player.class, EntityDataSerializers.COMPOUND_TAG);
    @Unique private final PhantomFallAttachments phantomfall$fields = new PhantomFallAttachments();
    public PhantomFallAttachments phantomfall$state(){return phantomfall$fields;}
    public CompoundTag phantomfall$data(){return entityData.get(PHANTOMFALL_DATA);}
    public void phantomfall$data(CompoundTag data){entityData.set(PHANTOMFALL_DATA,data);}
    @Inject(method="defineSynchedData",at=@At("TAIL"))
    private void phantomfall$define(CallbackInfo ci){entityData.define(PHANTOMFALL_DATA,new CompoundTag());}
    @Inject(method="addAdditionalSaveData",at=@At("TAIL"))
    private void phantomfall$save(CompoundTag tag, CallbackInfo ci){
        tag.putInt("phantomfall:cooldown",phantomfall$fields.cooldown);
        tag.putInt("phantomfall:spawned",phantomfall$fields.spawned);
        tag.put("phantomfall:wings",phantomfall$data().copy());
    }
    @Inject(method="readAdditionalSaveData",at=@At("TAIL"))
    private void phantomfall$read(CompoundTag tag, CallbackInfo ci){
        phantomfall$fields.cooldown=tag.getInt("phantomfall:cooldown");
        phantomfall$fields.spawned=tag.getInt("phantomfall:spawned");
        phantomfall$data(tag.getCompound("phantomfall:wings"));
    }

    protected PlayerEntityMixin(EntityType<? extends LivingEntity> entityType, Level world) {
        super(entityType, world);
    }

    @ModifyReturnValue(
            method = "wantsToStopRiding",
            at = @At("RETURN")
    )
    private boolean preventDismountPhantom(boolean original) {
        return original && !(getVehicle() instanceof Phantom);
    }
}
