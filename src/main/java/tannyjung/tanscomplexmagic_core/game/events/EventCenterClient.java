package tannyjung.tanscomplexmagic_core.game.events;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import tannyjung.tanscomplexmagic_core.RegisterGUI;
import tannyjung.tanscomplexmagic_core.RegisterKey;
import tannyjung.tanscomplexmagic_core.game.screen.GUIScreen;
import tannyjung.tanscomplexmagic_core.game.screen.ScreenDrawing;
import tannyjung.tanscomplexmagic_handcode.*;

/*
(1.20.1)
@net.minecraftforge.fml.common.Mod.EventBusSubscriber(net.minecraftforge.api.distmarker.Dist.CLIENT) public class EventCenterClient {
(1.21.1)
@net.neoforged.fml.common.EventBusSubscriber(net.neoforged.api.distmarker.Dist.CLIENT) public class EventCenterClient {
*/
@net.neoforged.fml.common.EventBusSubscriber(net.neoforged.api.distmarker.Dist.CLIENT) public class EventCenterClient {

    /*
    (1.20.1)
    ???
    (1.21.1)
    @net.neoforged.bus.api.SubscribeEvent public static void eventRegisterKey (net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent event) {
    */
    @net.neoforged.bus.api.SubscribeEvent public static void eventRegisterKey (net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent event) {

        RegisterKey.register();

        for (KeyMapping scan : RegisterKey.getAllKeys()) {

            event.register(scan);

        }

    }

    /*
    (1.20.1)
    ???
    (1.21.1)
    @net.neoforged.bus.api.SubscribeEvent public static void eventRegisterGUI (net.neoforged.neoforge.client.event.RegisterMenuScreensEvent event) {
    */
    @net.neoforged.bus.api.SubscribeEvent public static void eventRegisterGUI (net.neoforged.neoforge.client.event.RegisterMenuScreensEvent event) {

        event.register(RegisterGUI.gui.get(), GUIScreen::new);
        RegisterGUI.register();

    }

    /*
    (1.20.1)
    ???
    (1.21.1)
    @net.neoforged.bus.api.SubscribeEvent public static void eventTick (net.neoforged.neoforge.event.tick.PlayerTickEvent.Post event) {
    */
    @net.neoforged.bus.api.SubscribeEvent public static void eventTick (net.neoforged.neoforge.event.tick.PlayerTickEvent.Post event) {

        RegisterKey.tick();

    }

    /*
    (1.20.1)
    @net.minecraftforge.eventbus.api.SubscribeEvent(priority = net.minecraftforge.eventbus.api.EventPriority.NORMAL) public static void eventOverlayMenu (net.minecraftforge.client.event.ScreenEvent.Render.Post event) {
    (1.21.1)
    @net.neoforged.bus.api.SubscribeEvent(priority = net.neoforged.bus.api.EventPriority.NORMAL) public static void eventOverlayMenu (net.neoforged.neoforge.client.event.ScreenEvent.Render.Post event) {
    */
    @net.neoforged.bus.api.SubscribeEvent(priority = net.neoforged.bus.api.EventPriority.NORMAL) public static void eventOverlayMenu (net.neoforged.neoforge.client.event.ScreenEvent.Render.Post event) {

        if (GUIScreen.gui_screen != null) {

            return;

        }

        ScreenDrawing.graphic = event.getGuiGraphics();
        ScreenDrawing.player_local = Minecraft.getInstance().player;
        HandcodeOverlay.drawMenu();

    }

    /*
    (1.20.1)
    @net.minecraftforge.eventbus.api.SubscribeEvent(priority = net.minecraftforge.eventbus.api.EventPriority.NORMAL) public static void eventOverlayInGame (net.minecraftforge.client.event.RenderGuiEvent.Post event) {
    (1.21.1)
    @net.neoforged.bus.api.SubscribeEvent(priority = net.neoforged.bus.api.EventPriority.NORMAL) public static void eventOverlayInGame (net.neoforged.neoforge.client.event.RenderGuiEvent.Post event) {
    */
    @net.neoforged.bus.api.SubscribeEvent(priority = net.neoforged.bus.api.EventPriority.NORMAL) public static void eventOverlayInGame (net.neoforged.neoforge.client.event.RenderGuiEvent.Post event) {

        if (Minecraft.getInstance().options.hideGui == true) {

            return;

        }

        if (GUIScreen.gui_screen != null) {

            return;

        }

        ScreenDrawing.graphic = event.getGuiGraphics();
        ScreenDrawing.player_local = Minecraft.getInstance().player;
        HandcodeOverlay.drawInGame();

    }


}
