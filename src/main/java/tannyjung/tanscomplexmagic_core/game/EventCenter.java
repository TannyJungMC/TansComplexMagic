package tannyjung.tanscomplexmagic_core.game;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.storage.LevelResource;
import tannyjung.tanscomplexmagic.TanscomplexmagicMod;
import tannyjung.tanscomplexmagic_core.*;
import tannyjung.tanscomplexmagic_core.game.screen.GUIManager;
import tannyjung.tanscomplexmagic_core.game.screen.GUIScreen;
import tannyjung.tanscomplexmagic_core.game.screen.ScreenDrawing;
import tannyjung.tanscomplexmagic_core.game.world_gen.WorldGenBeforePlants;
import tannyjung.tanscomplexmagic_core.game.world_gen.WorldGenEnd;
import tannyjung.tanscomplexmagic_core.game.world_gen.WorldGenLast;
import tannyjung.tanscomplexmagic_core.outside.DataMigration;
import tannyjung.tanscomplexmagic_core.outside.NetworkManager;
import tannyjung.tanscomplexmagic_core.outside.custom.CustomPack;
import tannyjung.tanscomplexmagic_core.outside.custom.CustomPackMain;
import tannyjung.tanscomplexmagic_handcode.HandcodeLoop;
import tannyjung.tanscomplexmagic_handcode.HandcodeOverlay;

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
        GUIManager.Register.register.register(bus);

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

        TanscomplexmagicMod.addNetworkMessage(NetworkManager.type, NetworkManager.stream, NetworkManager.Storage::receiver);

    }

    /*
    (1.20.1)
    @net.minecraftforge.eventbus.api.SubscribeEvent public static void eventRegisterCommand (net.minecraftforge.event.RegisterCommandsEvent event) {
    (1.21.1)
    @net.neoforged.bus.api.SubscribeEvent public static void eventRegisterCommand (net.neoforged.neoforge.event.RegisterCommandsEvent event) {
    */
    @net.neoforged.bus.api.SubscribeEvent public static void eventRegisterCommand (net.neoforged.neoforge.event.RegisterCommandsEvent event) {

        CommandMaker.register(event.getDispatcher());

    }

    /*
    (1.20.1)
    @net.minecraftforge.fml.common.Mod.EventBusSubscriber public static class Server {
    (1.21.1)
    @net.neoforged.fml.common.EventBusSubscriber public static class Server {
    */
    @net.neoforged.fml.common.EventBusSubscriber public static class Server {

        private static boolean first_player_joined = false;
        private static int tick = 0;

        /*
        (1.20.1)
        @net.minecraftforge.eventbus.api.SubscribeEvent public static void eventWorldAboutToStart (net.minecraftforge.event.server.ServerAboutToStartEvent event) {
        (1.21.1)
        @net.neoforged.bus.api.SubscribeEvent public static void eventWorldAboutToStart (net.neoforged.neoforge.event.server.ServerAboutToStartEvent event) {
        */
        @net.neoforged.bus.api.SubscribeEvent public static void eventWorldAboutToStart (net.neoforged.neoforge.event.server.ServerAboutToStartEvent event) {

            String path_world = event.getServer().getWorldPath(new LevelResource(".")).toString();
            Core.path_folder_world_core = path_world + "/data/tannyjung/" + Core.data_structure_version_core;
            Core.path_folder_world_mod = path_world + "/data/" + Core.mod_id;

            DataMigration.runWorld();
            Core.DataManagement.restart(null, false, true);

            NetworkManager.Storage.register(false);

        }

        /*
        (1.20.1)
        @net.minecraftforge.eventbus.api.SubscribeEvent public static void eventWorldStart (net.minecraftforge.event.server.ServerStartedEvent event) {
        (1.21.1)
        @net.neoforged.bus.api.SubscribeEvent public static void eventWorldStart (net.neoforged.neoforge.event.server.ServerStartedEvent event) {
        */
        @net.neoforged.bus.api.SubscribeEvent public static void eventWorldStart (net.neoforged.neoforge.event.server.ServerStartedEvent event) {

            ServerLevel level_server = event.getServer().overworld();
            Core.DataManagement.restart(level_server, true, false);

        }

        /*
        (1.20.1)
        @net.minecraftforge.eventbus.api.SubscribeEvent public static void eventWorldStop (net.minecraftforge.event.server.ServerStoppingEvent event) {
        (1.21.1)
        @net.neoforged.bus.api.SubscribeEvent public static void eventWorldStop (net.neoforged.neoforge.event.server.ServerStoppingEvent event) {
        */
        @net.neoforged.bus.api.SubscribeEvent public static void eventWorldStop (net.neoforged.neoforge.event.server.ServerStoppingEvent event) {

            first_player_joined = false;

        }

        /*
        (1.20.1)
        @net.minecraftforge.eventbus.api.SubscribeEvent public static void eventChunkLoad (net.minecraftforge.event.level.ChunkEvent.Load event) {
        (1.21.1)
        @net.neoforged.bus.api.SubscribeEvent public static void eventChunkLoad (net.neoforged.neoforge.event.level.ChunkEvent.Load event) {
        */
        @net.neoforged.bus.api.SubscribeEvent public static void eventChunkLoad (net.neoforged.neoforge.event.level.ChunkEvent.Load event) {

            LevelAccessor level_accessor = event.getLevel();

            if (level_accessor.isClientSide() == true) {

                return;

            }

            if (event.isNewChunk() == true) {

                String dimension = GameUtils.Space.getDimensionID((ServerLevel) level_accessor).replace(":", "-");
                ChunkPos chunk_pos = event.getChunk().getPos();
                WorldGenEnd.start(dimension, chunk_pos);

            }

        }

        /*
        (1.20.1)
        ???
        (1.21.1)
        @net.neoforged.bus.api.SubscribeEvent public static void eventEntityJoin (net.neoforged.neoforge.event.entity.EntityJoinLevelEvent event) {
        */
        @net.neoforged.bus.api.SubscribeEvent public static void eventEntityJoin (net.neoforged.neoforge.event.entity.EntityJoinLevelEvent event) {

            if (event.getLevel().isClientSide() == true) {

                return;

            }

            EntityManager.Population.forceAdd(event.getEntity());

        }

        /*
        (1.20.1)
        ???
        (1.21.1)
        @net.neoforged.bus.api.SubscribeEvent public static void eventEntityLeave (net.neoforged.neoforge.event.entity.EntityLeaveLevelEvent event) {
        */
        @net.neoforged.bus.api.SubscribeEvent public static void eventEntityLeave (net.neoforged.neoforge.event.entity.EntityLeaveLevelEvent event) {

            if (event.getLevel().isClientSide() == true) {

                return;

            }

            EntityManager.Population.forceRemove(event.getEntity(), false);

        }

        /*
        (1.20.1)
        @net.minecraftforge.eventbus.api.SubscribeEvent public static void eventPlayerJoin (net.minecraftforge.event.entity.player.PlayerEvent.PlayerLoggedInEvent event) {
        (1.21.1)
        @net.neoforged.bus.api.SubscribeEvent public static void eventPlayerJoin (net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerLoggedInEvent event) {
        */
        @net.neoforged.bus.api.SubscribeEvent public static void eventPlayerJoin (net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerLoggedInEvent event) {

            Player player = event.getEntity();

            if (player.level().isClientSide() == true) {

                return;

            }

            ServerPlayer player_server = (ServerPlayer) player;
            NetworkManager.runClient(player_server, "nbt", "sync", NBTManager.Mob.getAll(player_server));
            NetworkManager.runClient(player_server, "gui", "sync", new CompoundTag());

            if (first_player_joined == false) {

                first_player_joined = true;

                Core.DelayWork.createAsync(100, () -> {

                    CustomPack.Error2.sendMessage(player_server.serverLevel());

                    if (Core.main_pack_auto_check_update == true) {

                        Core.thread.submit(() -> {

                            CustomPackMain.runCheckUpdate(player_server.serverLevel());

                        });

                    }

                });

            }

        }

        /*
        (1.20.1)
        @net.minecraftforge.eventbus.api.SubscribeEvent public static void eventPlayerRespawn (net.minecraftforge.event.entity.player.PlayerEvent.PlayerRespawnEvent event) {
        (1.21.1)
        @net.neoforged.bus.api.SubscribeEvent public static void eventPlayerRespawn (net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerRespawnEvent event) {
        */
        @net.neoforged.bus.api.SubscribeEvent public static void eventPlayerRespawn (net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerRespawnEvent event) {

            if (event.getEntity().level().isClientSide() == true) {

                return;

            }

            NetworkManager.runClient((ServerPlayer) event.getEntity(), "nbt", "sync", NBTManager.Mob.getAll(event.getEntity()));

        }

        /*
        (1.20.1)
        @net.neoforged.bus.api.SubscribeEvent public static void eventPlayerChangeDimension (net.minecraftforge.event.entity.player.PlayerEvent.PlayerChangedDimensionEvent event) {
        (1.21.1)
        @net.neoforged.bus.api.SubscribeEvent public static void eventPlayerChangeDimension (net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerChangedDimensionEvent event) {
        */
        @net.neoforged.bus.api.SubscribeEvent public static void eventPlayerChangeDimension (net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerChangedDimensionEvent event) {

            Player player = event.getEntity();

            if (player.level().isClientSide() == true) {

                return;

            }

            NetworkManager.runClient((ServerPlayer) player, "nbt", "sync", NBTManager.Mob.getAll(event.getEntity()));

        }

        /*
        (1.20.1)
        @net.minecraftforge.eventbus.api.SubscribeEvent public static void eventPlayerClone (net.minecraftforge.event.entity.player.PlayerEvent.Clone event) {
        (1.21.1)
        @net.neoforged.bus.api.SubscribeEvent public static void eventPlayerClone (net.neoforged.neoforge.event.entity.player.PlayerEvent.Clone event) {
        */
        @net.neoforged.bus.api.SubscribeEvent public static void eventPlayerClone (net.neoforged.neoforge.event.entity.player.PlayerEvent.Clone event) {

            Player player = event.getEntity();

            if (player.level().isClientSide() == true) {

                return;

            }

            NBTManager.Mob.merge(player, NBTManager.Mob.getAll(event.getOriginal()), true);

        }

        /*
        (1.20.1)
        @net.minecraftforge.eventbus.api.SubscribeEvent public static void eventTick (net.minecraftforge.event.TickEvent.ServerTickEvent event) {
        (1.21.1)
        @net.neoforged.bus.api.SubscribeEvent public static void eventTick (net.neoforged.neoforge.event.tick.ServerTickEvent.Post event) {
        */
        @net.neoforged.bus.api.SubscribeEvent public static void eventTick (net.neoforged.neoforge.event.tick.ServerTickEvent.Post event) {

            if (Core.global_locking == true) {

                return;

            }

            /*
            (1.20.1)
            if (event.phase == TickEvent.Phase.START) return;
            (1.21.1)
            // Blank
            */
            // Blank

            Core.DelayWork.Storage.tick(false, false);

            if (tick > 1) {

                tick = tick - 1;

            } else {

                tick = 20;

                for (ServerLevel scan : event.getServer().getAllLevels()) {

                    HandcodeLoop.second(scan);

                }

                GUIManager.loop();

            }

            for (ServerLevel scan : event.getServer().getAllLevels()) {

                HandcodeLoop.tick(scan);

            }

            Core.DelayWork.Storage.tick(false, true);

        }

    }

    /*
    (1.20.1)
    @net.minecraftforge.fml.common.Mod.EventBusSubscriber(net.minecraftforge.api.distmarker.Dist.CLIENT) public static class Client {
    (1.21.1)
    @net.neoforged.fml.common.EventBusSubscriber(net.neoforged.api.distmarker.Dist.CLIENT) public static class Client {
    */
    @net.neoforged.fml.common.EventBusSubscriber(net.neoforged.api.distmarker.Dist.CLIENT) public static class Client {

        private static int tick = 0;

        /*
        (1.20.1)
        ???
        (1.21.1)
        @net.neoforged.bus.api.SubscribeEvent public static void setup (net.neoforged.fml.event.lifecycle.FMLClientSetupEvent event) {
        */
        @net.neoforged.bus.api.SubscribeEvent public static void setup (net.neoforged.fml.event.lifecycle.FMLClientSetupEvent event) {

            NetworkManager.Storage.register(true);

        }

        /*
        (1.20.1)
        ???
        (1.21.1)
        @net.neoforged.bus.api.SubscribeEvent public static void eventRegisterKey (net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent event) {
        */
        @net.neoforged.bus.api.SubscribeEvent public static void eventRegisterKey (net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent event) {

            KeyMaker.register();

            for (KeyMapping scan : KeyMaker.getAllKeys()) {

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

            event.register(GUIManager.Register.gui.get(), GUIScreen::new);
            GUIManager.Register.register();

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

        /*
        (1.20.1)
        @net.minecraftforge.eventbus.api.SubscribeEvent(priority = net.minecraftforge.eventbus.api.EventPriority.NORMAL) public static void eventOverlayInGame (net.minecraftforge.client.event.RenderGuiEvent.Post event) {
        (1.21.1)
        @net.neoforged.bus.api.SubscribeEvent(priority = net.neoforged.bus.api.EventPriority.NORMAL) public static void eventOverlayInGame (net.neoforged.neoforge.client.event.RenderGuiEvent.Post event) {
        */
        @net.neoforged.bus.api.SubscribeEvent(priority = net.neoforged.bus.api.EventPriority.NORMAL) public static void eventPlayerLeave (net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent.LoggingOut event) {

            ParticleSpawner.Client.clear();

        }

        /*
        (1.20.1)
        ???
        (1.21.1)
        @net.neoforged.bus.api.SubscribeEvent public static void eventTick (net.neoforged.neoforge.event.tick.PlayerTickEvent.Post event) {
        */
        @net.neoforged.bus.api.SubscribeEvent public static void eventTick (net.neoforged.neoforge.event.tick.PlayerTickEvent.Post event) {

            if (event.getEntity().level().isClientSide == false) {

                return;

            }

            if (Core.global_locking == true) {

                return;

            }

            Core.DelayWork.Storage.tick(true, false);

            if (tick > 1) {

                tick = tick - 1;

            } else {

                tick = 20;

            }

            KeyMaker.tick();
            ParticleSpawner.Client.loop(event.getEntity());

            Core.DelayWork.Storage.tick(true, true);

        }

    }

}
