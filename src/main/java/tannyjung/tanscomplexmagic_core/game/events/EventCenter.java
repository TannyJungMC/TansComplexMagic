package tannyjung.tanscomplexmagic_core.game.events;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import tannyjung.tanscomplexmagic.TanscomplexmagicMod;
import tannyjung.tanscomplexmagic_core.Core;
import tannyjung.tanscomplexmagic_core.RegisterCommand;
import tannyjung.tanscomplexmagic_core.RegisterGUI;
import tannyjung.tanscomplexmagic_core.game.world_gen.WorldGenBeforePlants;
import tannyjung.tanscomplexmagic_core.game.world_gen.WorldGenLast;
import tannyjung.tanscomplexmagic_core.outside.network.NetworkManager;

/*
(1.20.1)
@net.minecraftforge.fml.common.Mod.EventBusSubscriber public class EventCenter {
(1.21.1)
@net.neoforged.fml.common.EventBusSubscriber public class EventCenter {
*/
@net.neoforged.fml.common.EventBusSubscriber public class EventCenter {

    /*
    (1.20.1)
    ???
    (1.21.1)
    public static void bus (net.neoforged.bus.api.IEventBus bus) {
    */
    public static void bus (net.neoforged.bus.api.IEventBus bus) {

        Core.start();
        RegisterGUI.register.register(bus);

        // Register Features
        {

            /*
            (1.20.1)
            ???
            (1.21.1)
            net.neoforged.neoforge.registries.DeferredRegister<Feature<?>> register = net.neoforged.neoforge.registries.DeferredRegister.create(Registries.FEATURE, Core.mod_id);
            */
            net.neoforged.neoforge.registries.DeferredRegister<Feature<?>> register = net.neoforged.neoforge.registries.DeferredRegister.create(Registries.FEATURE, Core.mod_id);

            register.register("world_gen_before_plants", WorldGenBeforePlants::new);
            register.register("world_gen_last", WorldGenLast::new);
            register.register(bus);

        }

    }

    /*
    (1.20.1)
    ???
    (1.21.1)
    @net.neoforged.bus.api.SubscribeEvent public static void setup (net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent event) {
    */
    @net.neoforged.bus.api.SubscribeEvent public static void setup (net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent event) {

        TanscomplexmagicMod.addNetworkMessage(NetworkManager.type, NetworkManager.stream, NetworkManager::receive);

    }

    /*
    (1.20.1)
    @net.minecraftforge.eventbus.api.SubscribeEvent public static void eventRegisterCommand (net.minecraftforge.event.RegisterCommandsEvent event) {
    (1.21.1)
    @net.neoforged.bus.api.SubscribeEvent public static void eventRegisterCommand (net.neoforged.neoforge.event.RegisterCommandsEvent event) {
    */
    @net.neoforged.bus.api.SubscribeEvent public static void eventRegisterCommand (net.neoforged.neoforge.event.RegisterCommandsEvent event) {

        RegisterCommand.register(event.getDispatcher());

    }

}
