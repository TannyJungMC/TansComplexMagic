package tannyjung.tanscomplexmagic_core.game;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.storage.LevelResource;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.EntityLeaveLevelEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.level.ChunkEvent;
import net.neoforged.neoforge.event.server.ServerAboutToStartEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.event.server.ServerStoppingEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import tannyjung.tanscomplexmagic.TanscomplexmagicMod;
import tannyjung.tanscomplexmagic_core.Core;
import tannyjung.tanscomplexmagic_core.game.screen.GUIManager;
import tannyjung.tanscomplexmagic_core.game.screen.GUIScreen;
import tannyjung.tanscomplexmagic_core.game.screen.ScreenDrawing;
import tannyjung.tanscomplexmagic_core.game.world_gen.*;
import tannyjung.tanscomplexmagic_core.outside.NetworkManager;
import tannyjung.tanscomplexmagic_core.outside.TXTFunction;
import tannyjung.tanscomplexmagic_core.outside.config.CustomPack;
import tannyjung.tanscomplexmagic_core.outside.config.TannyPackManager;
import tannyjung.tanscomplexmagic_handcode.*;

import java.util.Map;

/*
(1.20.1)
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.level.ChunkEvent;
import net.minecraftforge.event.server.ServerAboutToStartEvent;
import net.minecraftforge.event.server.ServerStartedEvent;
import net.minecraftforge.event.server.ServerStoppingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.api.distmarker.Dist;
(1.21.1)
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.level.ChunkEvent;
import net.neoforged.neoforge.event.server.ServerAboutToStartEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.event.server.ServerStoppingEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.api.distmarker.Dist;
*/

@EventBusSubscriber
public class EventCenter {

    private static boolean first_player_joined = false;
    private static int loop = 0;

    public static void register (IEventBus bus) {

        GUIManager.register.register(bus);

        // Features
        {

            DeferredRegister<Feature<?>> register = DeferredRegister.create(Registries.FEATURE, Core.mod_id);
            register.register("world_gen_before_plants", WorldGenStepBeforePlants::new);
            register.register("world_gen_last", WorldGenStepLast::new);
            register.register("area_grass", FeatureAreaGrass::new);
            register.register("area_dirt", FeatureAreaDirt::new);
            register.register(bus);

        }

    }

    @SubscribeEvent
    public static void setup (FMLCommonSetupEvent event) {

        TanscomplexmagicMod.addNetworkMessage(NetworkManager.type, NetworkManager.stream, NetworkManager::receive);

    }

    @SubscribeEvent
    public static void eventRegisterCommand (RegisterCommandsEvent event) {

        CommandMaker.BuiltinCommands.registry(event);
        HandcodeCommand.registry(event);

    }

    @SubscribeEvent
    public static void eventWorldAboutToStart (ServerAboutToStartEvent event) {

        String path_world = event.getServer().getWorldPath(new LevelResource(".")).toString();
        Core.path_folder_world_core = path_world + "/data/tannyjung/" + Core.data_structure_version_core;
        Core.path_folder_world_mod = path_world + "/data/" + Core.mod_id;

        Core.DataMigration.runWorld();
        Core.DataManagement.restart(null, false, true);

    }

    @SubscribeEvent
    public static void eventWorldStart (ServerStartedEvent event) {

        ServerLevel level_server = event.getServer().overworld();
        Core.DataManagement.restart(level_server, true, false);

    }

    @SubscribeEvent
    public static void eventWorldStop (ServerStoppingEvent event) {

        first_player_joined = false;

    }

    @SubscribeEvent
    public static void eventChunkLoad (ChunkEvent.Load event) {

        LevelAccessor level_accessor = event.getLevel();

        if (level_accessor.isClientSide() == true) {

            return;

        }

        if (event.isNewChunk() == true) {

            ServerLevel level_server = (ServerLevel) level_accessor;
            String dimension = GameUtils.Space.getDimensionID(level_server).replace(":", "-");
            ChunkPos chunk_pos = event.getChunk().getPos();

            Core.thread.submit(() -> {

                WorldGenStepEnd.start(dimension, chunk_pos);

            });

        }

    }

    @SubscribeEvent
    public static void eventEntityJoin (EntityJoinLevelEvent event) {

        if (event.getLevel().isClientSide == true) {

            return;

        }

        EntityManager.Population.forceAdd(event.getEntity());

    }

    @SubscribeEvent
    public static void eventEntityLeave (EntityLeaveLevelEvent event) {

        if (event.getLevel().isClientSide == true) {

            return;

        }

        EntityManager.Population.forceRemove(event.getEntity(), false);

    }

    @SubscribeEvent
    public static void eventPlayerJoin (PlayerEvent.PlayerLoggedInEvent event) {

        ServerPlayer player_server = (ServerPlayer) event.getEntity();
        NetworkManager.runClientCore(player_server, "nbt", "sync", NBTManager.Mob.getAll(player_server));
        NetworkManager.runClientCore(player_server, "gui", "sync", new CompoundTag());

        if (first_player_joined == false) {

            first_player_joined = true;

            Core.DelayedWork.createAsync(100, () -> {

                CustomPack.Error2.sendMessage(player_server.serverLevel());

                if (Core.main_pack_auto_check_update == true) {

                    Core.thread.submit(() -> {

                        TannyPackManager.runCheckUpdate(player_server.serverLevel());

                    });

                }

            });

        }

    }

    @SubscribeEvent
    public static void eventPlayerRespawn (PlayerEvent.PlayerRespawnEvent event) {

        NetworkManager.runClientCore((ServerPlayer) event.getEntity(), "nbt", "sync", NBTManager.Mob.getAll(event.getEntity()));

    }

    @SubscribeEvent
    public static void eventPlayerChangeDimension (PlayerEvent.PlayerChangedDimensionEvent event) {

        NetworkManager.runClientCore((ServerPlayer) event.getEntity(), "nbt", "sync", NBTManager.Mob.getAll(event.getEntity()));

    }

    @SubscribeEvent
    public static void eventPlayerClone (PlayerEvent.Clone event) {

        NBTManager.Mob.merge(event.getEntity(), NBTManager.Mob.getAll(event.getOriginal()), true);

    }

    @SubscribeEvent

    /*
    (1.20.1)
    public static void eventTickServer (TickEvent.ServerTickEvent event) {
    (1.21.1)
    public static void eventTickServer (ServerTickEvent.Post event) {
    */
    public static void eventTickServer (ServerTickEvent.Post event) {

        if (Core.global_locking == true) {

            return;

        }

        /*
        (1.20.1)
        if (event.phase == TickEvent.Phase.START) return;
        (1.21.1)
        ### Nothing ###
        */


        Core.DelayedWork.tick();

        if (loop > 1) {

            loop = loop - 1;

        } else {

            loop = 20;

            for (ServerLevel scan : event.getServer().getAllLevels()) {

                TXTFunction.loop(scan);
                HandcodeLoop.second(scan);

            }

        }

        for (ServerLevel scan : event.getServer().getAllLevels()) {

            HandcodeLoop.tick(scan);

        }

        if (GUIManager.on_refresh_queue == true) {

            GUIManager.on_refresh_queue = false;

            for (ServerPlayer player_server : GUIManager.server_player_watching) {

                NetworkManager.runClientCore(player_server, "gui", "refresh", new CompoundTag());

            }

        }

    }

    private static void secondWorld (ServerLevel level_server) {

        TXTFunction.loop(level_server);
        HandcodeLoop.second(level_server);

    }

    @EventBusSubscriber(Dist.CLIENT)
    public static class Client {

        @SubscribeEvent
        public static void eventRegisterKey (RegisterKeyMappingsEvent event) {

            HandcodeKeyBinding.add();

            for (Map.Entry<String, KeyMapping> entry : KeyBindingMaker.Storage.keys.entrySet()) {

                event.register(entry.getValue());

            }

        }

        @SubscribeEvent
        public static void eventRegisterGUI (RegisterMenuScreensEvent event) {

            event.register(GUIManager.gui.get(), GUIScreen::new);
            HandcodeGUI.add();

        }

        @SubscribeEvent
        public static void eventTick (PlayerTickEvent.Post event) {

            KeyBindingMaker.Storage.tick();

        }

        @SubscribeEvent(priority = EventPriority.NORMAL)
        public static void eventOverlayMenu (ScreenEvent.Render.Post event) {

            if (GUIScreen.gui_screen != null) {

                return;

            }

            ScreenDrawing.graphic = event.getGuiGraphics();
            ScreenDrawing.player_local = Minecraft.getInstance().player;
            HandcodeOverlay.eventMenu();

        }

        @SubscribeEvent(priority = EventPriority.NORMAL)
        public static void eventOverlayInGame (RenderGuiEvent.Post event) {

            if (Minecraft.getInstance().options.hideGui == true) {

                return;

            }

            if (GUIScreen.gui_screen != null) {

                return;

            }

            ScreenDrawing.graphic = event.getGuiGraphics();
            ScreenDrawing.player_local = Minecraft.getInstance().player;
            HandcodeOverlay.eventInGame();

        }

    }

}
