package tannyjung.tanscomplexmagic_core.outside;

import io.netty.buffer.Unpooled;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import org.jetbrains.annotations.NotNull;
import tannyjung.tanscomplexmagic_core.Core;
import tannyjung.tanscomplexmagic_core.game.NBTManager;
import tannyjung.tanscomplexmagic_core.game.ParticleSpawner;
import tannyjung.tanscomplexmagic_core.game.screen.GUIManager;
import tannyjung.tanscomplexmagic_core.game.screen.GUIScreen;
import tannyjung.tanscomplexmagic_handcode.HandcodeNetwork;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public record NetworkManager(String category, String name, CompoundTag extra) implements CustomPacketPayload {

    public static final Type<NetworkManager> type = new Type<>(ResourceLocation.fromNamespaceAndPath(Core.mod_id, "network"));

    public static final StreamCodec<RegistryFriendlyByteBuf, NetworkManager> stream = StreamCodec.of((RegistryFriendlyByteBuf buffer, NetworkManager data) -> {

        buffer.writeUtf(data.category);
        buffer.writeUtf(data.name);
        buffer.writeNbt(data.extra);

    }, (RegistryFriendlyByteBuf buffer) -> new NetworkManager(buffer.readUtf(), buffer.readUtf(), buffer.readNbt()));

    @Override
    public @NotNull Type<NetworkManager> type () {

        return type;

    }

    public static void runClient (ServerPlayer player_server, String category, String name, CompoundTag extra) {

        PacketDistributor.sendToPlayer(player_server, new NetworkManager(category, name, extra));
        Debug.add(category, name, extra, false, false);

    }

    public static void runServer (String category, String name, CompoundTag extra) {

        PacketDistributor.sendToServer(new NetworkManager(category, name, extra));
        Debug.add(category, name, extra, true, false);

    }

    public static class Debug {

        private static String timestamp = "";
        private static int total_send = 0;
        private static int total_receive = 0;

        public static void restart () {

            String description = "This place for network debugging. It shows all network sending and receiving in my handcode systems since last restart, so I can check if there is something wrong in my network. You can also see how much my network use your internet when in a server, hope it looks fine. You may need to turn on developer mode to see them here.\n";

            if (Core.developer_mode == true) {

                description = description + "\nRecording Started at " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")) + " on " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd MMMM yyyy")) + "\n\n";

            }

            FileManager.writeTXT(Core.path_folder_config + "/debug_network.txt", description, false);
            timestamp = TimeUtils.getTimestampCurrent();
            total_send = 0;
            total_receive = 0;

        }

        public static void add (String category, String name, CompoundTag extra, boolean is_client, boolean is_receiving) {

            if (Core.developer_mode == false) {

                return;

            }

            int size = new FriendlyByteBuf(Unpooled.buffer()).writeUtf(category).writeUtf(name).writeNbt(extra).readableBytes();
            String client_server = "";

            if (is_client == true) {

                client_server = "Client";

            } else {

                client_server = "Server";

            }

            String send_receive = "";
            int total = 0;

            if (is_receiving == true) {

                send_receive = "Receive";
                total_receive = total_receive + size;
                total = total_receive;

            } else {

                send_receive = "Send";
                total_send = total_send + size;
                total = total_send;

            }

            FileManager.writeTXT(Core.path_folder_config + "/debug_network.txt", "[" + TimeUtils.convertSecondToReadable(TimeUtils.getInterval(timestamp)) + "] " + client_server + " " + send_receive + " -> " + OutsideUtils.Calculation.convertByteToDigitalStorageUnit(total) + " (+" + OutsideUtils.Calculation.convertByteToDigitalStorageUnit(size) + ") -> " + category + "/" + name + " -> " + extra + "\n", true);

        }

    }

    public static class Storage {

        private static final Map<String, Map<String, Runnable>> network_client = new HashMap<>();
        private static final Map<String, Map<String, Runnable>> network_server = new HashMap<>();
        public record Network (String category, String name, Runnable runnable) {}

        public static Player player_client = null;
        public static Player player_server = null;
        public static CompoundTag extra_client = null;
        public static CompoundTag extra_server = null;

        public static void receiver (NetworkManager data, IPayloadContext context) {

            boolean is_client = context.player().level().isClientSide == true;
            String category = data.category;
            String name = data.name;
            CompoundTag extra = data.extra;

            Storage.run(context.player(), category, name, extra, is_client);
            Debug.add(category, name, extra, is_client, true);

        }

        public static void register (boolean is_client) {

            if (is_client == true) {

                for (Network scan : builtinClient()) {

                    network_client.computeIfAbsent(scan.category, create -> new HashMap<>()).put(scan.name, scan.runnable);

                }

            } else {

                for (Network scan : builtinServer()) {

                    network_server.computeIfAbsent(scan.category, create -> new HashMap<>()).put(scan.name, scan.runnable);

                }

                for (Network scan : HandcodeNetwork.register()) {

                    network_server.computeIfAbsent(scan.category, create -> new HashMap<>()).put(scan.name, scan.runnable);

                }

            }

        }

        public static void run (Player player, String category, String name, CompoundTag extra, boolean is_client) {

            Map<String, Runnable> map = null;

            if (is_client == true) {

                map = network_client.get(category);

            } else {

                map = network_server.get(category);

            }

            if (map == null) {

                return;

            }

            Runnable runnable = map.get(name);

            if (runnable == null) {

                return;

            }

            if (is_client == true) {

                Storage.player_client = player;
                Storage.extra_client = extra;

            } else {

                Storage.player_server = player;
                Storage.extra_server = extra;

            }

            runnable.run();

        }

        public static List<Network> builtinClient () {

            List<Network> list = new ArrayList<>();

            list.add(new Network("particle", "render", () -> {

                int entity_id = extra_client.getInt("entity_id");
                double posX = extra_client.getDouble("posX");
                double posY = extra_client.getDouble("posY");
                double posZ = extra_client.getDouble("posZ");
                double offsetX = extra_client.getDouble("offsetX");
                double offsetY = extra_client.getDouble("offsetY");
                double offsetZ = extra_client.getDouble("offsetZ");
                double specialX = extra_client.getDouble("specialX");
                double specialY = extra_client.getDouble("specialY");
                double specialZ = extra_client.getDouble("specialZ");
                double speed = extra_client.getDouble("speed");
                int count = extra_client.getInt("count");
                String id = extra_client.getString("id");

                ParticleSpawner.Client.render(player_client, entity_id, new Vec3(posX, posY, posZ), new Vec3(offsetX, offsetY, offsetZ), specialX, specialY, specialZ, speed, count, id);

            }));

            list.add(new Network("particle", "add", () -> {

                int tick = extra_client.getInt("tick");
                double random = extra_client.getDouble("random");

                int entity_id = extra_client.getInt("entity_id");
                double posX = extra_client.getDouble("posX");
                double posY = extra_client.getDouble("posY");
                double posZ = extra_client.getDouble("posZ");
                double offsetX = extra_client.getDouble("offsetX");
                double offsetY = extra_client.getDouble("offsetY");
                double offsetZ = extra_client.getDouble("offsetZ");
                double specialX = extra_client.getDouble("specialX");
                double specialY = extra_client.getDouble("specialY");
                double specialZ = extra_client.getDouble("specialZ");
                double speed = extra_client.getDouble("speed");
                int count = extra_client.getInt("count");
                String id = extra_client.getString("id");

                ParticleSpawner.Client.addContinuous(tick, random, entity_id, new Vec3(posX, posY, posZ), new Vec3(offsetX, offsetY, offsetZ), specialX, specialY, specialZ, speed, count, id);

            }));

            list.add(new Network("particle", "remove", () -> {

                Integer key = extra_client.getInt("key");
                ParticleSpawner.Client.removeContinuous(key);

            }));

            list.add(new Network("gui", "sync", () -> {

                GUIScreen.sync(player_client);

            }));

            list.add(new Network("gui", "refresh", () -> {

                GUIScreen.setRefreshQueue();

            }));

            list.add(new Network("nbt", "sync", () -> {

                NBTManager.Mob.merge(player_client, extra_client, false);
                GUIScreen.setRefreshQueue();

            }));

            list.add(new Network("nbt", "list_set", () -> {

                String tag_category = extra_client.getString("tag_category");
                String tag_name = extra_client.getString("tag_name");
                ListTag tag_value = extra_client.getList("tag_value", Tag.TAG_STRING);
                NBTManager.Mob.setListSpecificMultiple(player_client, tag_category, tag_name, tag_value, false);
                GUIScreen.setRefreshQueue();

            }));

            list.add(new Network("nbt", "list_add", () -> {

                String tag_category = extra_client.getString("tag_category");
                String tag_name = extra_client.getString("tag_name");
                ListTag tag_value = extra_client.getList("tag_value", Tag.TAG_STRING);
                NBTManager.Mob.addListMultiple(player_client, tag_category, tag_name, tag_value, false);
                GUIScreen.setRefreshQueue();

            }));

            list.add(new Network("nbt", "list_remove", () -> {

                String tag_category = extra_client.getString("tag_category");
                String tag_name = extra_client.getString("tag_name");
                ListTag tag_value = extra_client.getList("tag_value", Tag.TAG_STRING);
                NBTManager.Mob.removeListMultiple(player_client, tag_category, tag_name, tag_value, false);
                GUIScreen.setRefreshQueue();

            }));

            return list;

        }

        private static List<Network> builtinServer () {

            List<Network> list = new ArrayList<>();

            list.add(new Network("gui", "close", () -> {

                GUIManager.close((ServerPlayer) player_server);

            }));

            list.add(new Network("gui", "switch", () -> {

                String nbt_type = extra_server.getString("nbt_category");
                String nbt_name = extra_server.getString("nbt_name");
                GUIManager.NBT.setLogic(player_server, nbt_type, nbt_name, GUIManager.NBT.getLogic(player_server, nbt_type, nbt_name) == false);

            }));

            list.add(new Network("gui", "slider", () -> {

                String nbt_type = extra_server.getString("nbt_category");
                String nbt_name = extra_server.getString("nbt_name");
                double nbt_value = extra_server.getDouble("nbt_value");
                GUIManager.NBT.setNumber(player_server, nbt_type, nbt_name, nbt_value);

            }));

            list.add(new Network("gui", "radio", () -> {

                String nbt_type = extra_server.getString("nbt_category");
                String nbt_name = extra_server.getString("nbt_name");
                String nbt_value = extra_server.getString("nbt_value");
                GUIManager.NBT.setText(player_server, nbt_type, nbt_name, nbt_value);

            }));

            list.add(new Network("gui", "text_box", () -> {

                String nbt_type = extra_server.getString("nbt_category");
                String nbt_name = extra_server.getString("nbt_name");
                String nbt_value = extra_server.getString("nbt_value");
                GUIManager.NBT.setText(player_server, nbt_type, nbt_name, nbt_value);

            }));

            list.add(new Network("gui", "board_entity_refresh", () -> {

                String nbt_name = extra_server.getString("nbt_name");
                GUIManager.Board.refreshEntity((ServerPlayer) player_server, nbt_name);

            }));

            list.add(new Network("gui", "board_entity_add", () -> {

                String nbt_name = extra_server.getString("nbt_name");
                GUIManager.Board.addEntity((ServerPlayer) player_server, nbt_name);
                GUIManager.Board.refreshEntity((ServerPlayer) player_server, nbt_name);

            }));

            list.add(new Network("gui", "board_entity_clear", () -> {

                String nbt_name = extra_server.getString("nbt_name");
                GUIManager.Board.clearEntity((ServerPlayer) player_server, nbt_name);
                GUIManager.Board.refreshEntity((ServerPlayer) player_server, nbt_name);

            }));

            list.add(new Network("gui", "board_entity_remove", () -> {

                String nbt_name = extra_server.getString("nbt_name");
                GUIManager.Board.removeEntity((ServerPlayer) player_server, nbt_name);
                GUIManager.Board.refreshEntity((ServerPlayer) player_server, nbt_name);

            }));

            return list;

        }

    }

}