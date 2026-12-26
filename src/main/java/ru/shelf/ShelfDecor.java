package ru.shelf;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.block.SoundType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod("shelfdecor")
public class ShelfDecor {
    public ShelfDecor(IEventBus bus) {
        var blocks=DeferredRegister.createBlocks("shelfdecor");
        var items=DeferredRegister.createItems("shelfdecor");
        var glass=blocks.register("jagermeister",Bottle::new);
        var bottle=items.register("jagermeister",()->new Drink(glass.get()));
        var pulse=items.register("pulseup",()->new Consumable(true));
        var vape=items.register("disposable",()->new Consumable(false));
        Drinks.TYPES.register(bus);
        var orb=items.registerSimpleBlockItem(blocks.register("orb",()->new Ornament(SoundType.AMETHYST,
            new double[]{2,5,2,14,13,14},new double[]{4,3,4,12,15,12})));
        blocks.register(bus);
        items.register(bus);
        bus.addListener((BuildCreativeModeTabContentsEvent event)->{
            if(event.getTabKey()==CreativeModeTabs.FOOD_AND_DRINKS) event.accept(pulse.get());
            if(event.getTabKey()==CreativeModeTabs.TOOLS_AND_UTILITIES) event.accept(vape.get());
            if(event.getTabKey()==CreativeModeTabs.FUNCTIONAL_BLOCKS) {
                event.accept(bottle.get());
                event.accept(orb.get());
            }
        });
    }
}
