package archives.tater.phantomfall;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.monster.Phantom;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;

public class PhantomFallAttachments {
    public interface Carrier {
        PhantomFallAttachments phantomfall$state();
        CompoundTag phantomfall$data();
        void phantomfall$data(CompoundTag data);
    }
    public int cooldown, spawned;
    private CompoundTag last;
    private Phantom cached;
    public static PhantomFallAttachments state(Entity e){ return ((Carrier)e).phantomfall$state(); }
    public static boolean hasWings(Entity e){ return e instanceof Carrier c && !c.phantomfall$data().isEmpty(); }
    public static void setPhantom(Entity e, Phantom phantom){
        ((Carrier)e).phantomfall$data(phantom.saveWithoutId(new CompoundTag()));
    }
    public static Phantom getPhantom(Entity e){
        if (!hasWings(e)) return null;
        var s=state(e);
        var data=((Carrier)e).phantomfall$data();
        if(s.last!=data){
            s.cached=EntityType.PHANTOM.create(e.level());
            if(s.cached!=null) s.cached.load(data);
            s.last=data;
        }
        return s.cached;
    }
    public static void increaseAmount(Entity e){ state(e).spawned++; }
    public static void setCooldown(Entity e){ state(e).cooldown=20*PhantomFall.CONFIG.server.spawnCooldown; }
    public static void register(){
        ServerPlayerEvents.COPY_FROM.register((old,current,alive)->{
            state(current).cooldown=state(old).cooldown;
            state(current).spawned=state(old).spawned;
            if(alive) ((Carrier)current).phantomfall$data(((Carrier)old).phantomfall$data().copy());
        });
    }
    public static void tickAttachments(ServerPlayer player){
        if(state(player).cooldown>0) state(player).cooldown--;
        if(!hasWings(player) || (player.isAlive() && player.isFallFlying() && PhantomFall.canWearPhantom(player))) return;
        var phantomData=((Carrier)player).phantomfall$data();
        ((Carrier)player).phantomfall$data(new CompoundTag());
        var phantom = EntityType.PHANTOM.create(player.level());
        if (phantom == null) return;
        phantom.load(phantomData);
        phantom.setPos(player.position());
        phantom.setDeltaMovement(Vec3.ZERO);
        player.level().addFreshEntity(phantom);
        phantom.hurt(player.damageSources().playerAttack(player), Float.MAX_VALUE);
    }

}
