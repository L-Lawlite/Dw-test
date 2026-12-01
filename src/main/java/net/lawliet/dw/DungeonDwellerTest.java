package net.lawliet.dw;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

@Mod(DungeonDwellerTest.MODID)
public class DungeonDwellerTest {
    public static final String MODID = "dw";
    public static final Logger LOGGER = LogUtils.getLogger();

    public DungeonDwellerTest(IEventBus modEventBus, ModContainer modContainer) {
    }
}
