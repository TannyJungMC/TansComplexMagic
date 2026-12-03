package tannyjung.tanscomplexmagic_core.game.events;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.storage.LevelResource;
import tannyjung.tanscomplexmagic_core.Core;
import tannyjung.tanscomplexmagic_core.game.EntityManager;
import tannyjung.tanscomplexmagic_core.game.GameUtils;
import tannyjung.tanscomplexmagic_core.game.NBTManager;
import tannyjung.tanscomplexmagic_core.game.world_gen.WorldGenEnd;
import tannyjung.tanscomplexmagic_core.game.screen.GUIManager;
import tannyjung.tanscomplexmagic_core.outside.DataMigration;
import tannyjung.tanscomplexmagic_core.outside.network.NetworkManager;
import tannyjung.tanscomplexmagic_core.outside.custom.CustomPack;
import tannyjung.tanscomplexmagic_core.outside.custom.CustomPackMain;
import tannyjung.tanscomplexmagic_handcode.*;

/*
(1.20.1)
@net.minecraftforge.fml.common.Mod.EventBusSubscriber public class EventCenterServer {
(1.21.1)
@net.neoforged.fml.common.EventBusSubscriber public class EventCenterServer {
*/
@net.neoforged.fml.common.EventBusSubscriber public class EventCenterServer {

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
        NetworkManager.runClientCore(player_server, "nbt", "sync", NBTManager.Mob.getAll(player_server));
        NetworkManager.runClientCore(player_server, "gui", "sync", new CompoundTag());

        if (first_player_joined == false) {

            first_player_joined = true;

            Core.DelayedWork.createAsync(100, () -> {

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

        Player player = event.getEntity();

        if (player.level().isClientSide() == true) {

            return;

        }

        NetworkManager.runClientCore((ServerPlayer) player, "nbt", "sync", NBTManager.Mob.getAll(event.getEntity()));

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

        NetworkManager.runClientCore((ServerPlayer) player, "nbt", "sync", NBTManager.Mob.getAll(event.getEntity()));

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
    @net.minecraftforge.eventbus.api.SubscribeEvent public static void eventTickServer (net.minecraftforge.event.TickEvent.ServerTickEvent event) {
    (1.21.1)
    @net.neoforged.bus.api.SubscribeEvent public static void eventTickServer (net.neoforged.neoforge.event.tick.ServerTickEvent.Post event) {
    */
    @net.neoforged.bus.api.SubscribeEvent public static void eventTick (net.neoforged.neoforge.event.tick.ServerTickEvent.Post event) {

        if (Core.global_locking == true) {

            return;

        }

        /*
        (1.20.1)
        if (event.phase == TickEvent.Phase.START) return;
        (1.21.1)
        // if (event.phase == TickEvent.Phase.START) return;
        */
        // if (event.phase == TickEvent.Phase.START) return;

        Core.DelayedWork.tick();

        if (tick > 1) {

            tick = tick - 1;

        } else {

            tick = 20;

            for (ServerLevel scan : event.getServer().getAllLevels()) {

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

}
