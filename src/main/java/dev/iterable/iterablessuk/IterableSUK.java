package dev.iterable.iterablessuk;

import com.mojang.logging.LogUtils;
import dev.iterable.iterablessuk.block.SukBlocks;
import dev.iterable.iterablessuk.item.SukCreativeTab;
import dev.iterable.iterablessuk.item.SukItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import org.slf4j.Logger;

@Mod(IterableSUK.MODID)
public class IterableSUK {

    public static final String MODID = "iterablessuk";
    private static final Logger LOGGER = LogUtils.getLogger();

    public IterableSUK(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);

        SukBlocks.register(modEventBus);
        SukItems.register(modEventBus);
        SukCreativeTab.register(modEventBus);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
    }

}
