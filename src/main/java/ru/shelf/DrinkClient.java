package ru.shelf;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.*;
import net.neoforged.neoforge.common.NeoForge;

@Mod(value="shelfdecor",dist=Dist.CLIENT)
public class DrinkClient {
    private float forward,side;
    private boolean delayed;
    public DrinkClient(IEventBus bus) {
        bus.addListener((FMLClientSetupEvent e)->e.enqueueWork(()->{
            var item=BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("shelfdecor","jagermeister"));
            ItemProperties.register(item,ResourceLocation.fromNamespaceAndPath("shelfdecor","fill"),
                (stack,world,entity,seed)->Drink.left(stack)/5f);
        }));
        NeoForge.EVENT_BUS.addListener(this::move);
        NeoForge.EVENT_BUS.addListener(this::camera);
        NeoForge.EVENT_BUS.addListener(this::blur);
    }
    private void move(MovementInputUpdateEvent e) {
        var player=e.getEntity();
        if(!player.hasEffect(Drinks.TIPSY) || player.isPassenger() || player.isSpectator()
            || Minecraft.getInstance().screen!=null) { delayed=false; return; }
        var input=e.getInput();
        float f=input.forwardImpulse,s=input.leftImpulse;
        input.forwardImpulse=delayed?forward:0;
        input.leftImpulse=delayed?side:0;
        forward=f;
        side=s;
        delayed=true;
    }
    private void camera(ViewportEvent.ComputeCameraAngles e) {
        if(!(e.getCamera().getEntity() instanceof Player p)) return;
        var effect=p.getEffect(Drinks.TIPSY);
        if(effect==null) return;
        double t=(p.tickCount+e.getPartialTick())/20.0;
        double scale=Math.min(1,effect.getDuration()/40.0)*Minecraft.getInstance().options.screenEffectScale().get();
        e.setRoll(e.getRoll()+(float)(Math.sin(t*2.15)*2.1*scale));
        e.setPitch(e.getPitch()+(float)(Math.sin(t*1.7)*0.55*scale));
    }
    private void blur(RenderGuiEvent.Pre e) {
        var mc=Minecraft.getInstance();
        if(mc.screen!=null || mc.player==null || !mc.player.hasEffect(Drinks.TIPSY)
                || mc.options.screenEffectScale().get()==0 || mc.options.getMenuBackgroundBlurriness()==0) return;
        RenderSystem.disableDepthTest();
        mc.gameRenderer.processBlurEffect(e.getPartialTick().getGameTimeDeltaPartialTick(false));
        mc.getMainRenderTarget().bindWrite(false);
        RenderSystem.enableDepthTest();
    }
}
