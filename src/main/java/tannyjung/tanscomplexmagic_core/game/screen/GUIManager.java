package tannyjung.tanscomplexmagic_core.game.screen;

import io.netty.buffer.Unpooled;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;
import tannyjung.tanscomplexmagic_core.Core;
import tannyjung.tanscomplexmagic_core.game.EntityManager;
import tannyjung.tanscomplexmagic_core.game.NBTManager;
import tannyjung.tanscomplexmagic_core.outside.NetworkManager;
import tannyjung.tanscomplexmagic_handcode.HandcodeGUI;

import java.util.*;

public class GUIManager {

    public static final List<ServerPlayer> server_player_watching = new ArrayList<>();
    private static final Set<ServerPlayer> queue_refresh_player = new HashSet<>();

    public static void loop () {

        if (queue_refresh_player.isEmpty() == true) {

            return;

        }

        for (ServerPlayer scan : queue_refresh_player) {

            NetworkManager.runClient(scan, "gui", "refresh", new CompoundTag());

        }

        queue_refresh_player.clear();

    }

    public static void setRefreshQueue (ServerPlayer player_server) {

        queue_refresh_player.add(player_server);

    }

    public static void open (ServerPlayer player_server, String nbt_type, String category, String name) {

        MenuProvider provider = new MenuProvider() {

            @Override
            public @NotNull Component getDisplayName () {

                return Component.literal(Core.mod_name);

            }

            @Override
            public boolean shouldTriggerClientSideContainerClosingOnOpen () {

                return false;

            }

            @Override
            public AbstractContainerMenu createMenu (int id, @NotNull Inventory inventory, Player player) {

                return new GUIContainer(id, inventory, new FriendlyByteBuf(Unpooled.buffer()).writeBlockPos(player.blockPosition()));

            }

        };

        if (GUIManager.getCurrentName(player_server).isEmpty() == true) {

            server_player_watching.add(player_server);

        }

        NBTManager.Mob.setText(player_server, "gui", "category", category, true);
        NBTManager.Mob.setText(player_server, "gui", "name", name, true);
        NBTManager.Mob.setText(player_server, "gui", "nbt_type", nbt_type, true);
        player_server.openMenu(provider, player_server.blockPosition());

    }

    public static void close (ServerPlayer player_server) {

        player_server.closeContainer();
        GUIManager.server_player_watching.remove(player_server);
        NBTManager.Mob.setText(player_server, "gui", "category", "", true);
        NBTManager.Mob.setText(player_server, "gui", "name", "", true);
        NBTManager.Mob.setText(player_server, "gui", "nbt_type", "", true);

    }

    public static String getCurrentCategory (Player player) {

        return NBTManager.Mob.getText(player, "gui", "category");

    }

    public static String getCurrentName (Player player) {

        return NBTManager.Mob.getText(player, "gui", "name");

    }

    public static String getCurrentNBTType (Player player) {

        return NBTManager.Mob.getText(player, "gui", "nbt_type");

    }

    public static class NBT {

        public static boolean getLogic (Player player, String type, String name) {

            if (NBTManager.Mob.getText(player, "gui", "nbt_type").equals("item") == true) {

                return NBTManager.Item.getLogic(player.getItemBySlot(EquipmentSlot.MAINHAND), type, name);

            } else {

                return NBTManager.Mob.getLogic(player, type, name);

            }

        }

        public static void setLogic (Player player, String type, String name, boolean value) {

            if (NBTManager.Mob.getText(player, "gui", "nbt_type").equals("item") == true) {

                NBTManager.Item.setLogic(player.getItemBySlot(EquipmentSlot.MAINHAND), type, name, value);

            } else {

                NBTManager.Mob.setLogic(player, type, name, value, true);

            }

        }

        public static String getText (Player player, String type, String name) {

            if (NBTManager.Mob.getText(player, "gui", "nbt_type").equals("item") == true) {

                return NBTManager.Item.getText(player.getItemBySlot(EquipmentSlot.MAINHAND), type, name);

            } else {

                return NBTManager.Mob.getText(player, type, name);

            }

        }

        public static void setText (Player player, String type, String name, String value) {

            if (NBTManager.Mob.getText(player, "gui", "nbt_type").equals("item") == true) {

                NBTManager.Item.setText(player.getItemBySlot(EquipmentSlot.MAINHAND), type, name, value);

            } else {

                NBTManager.Mob.setText(player, type, name, value, true);

            }

        }

        public static double getNumber (Player player, String type, String name) {

            if (NBTManager.Mob.getText(player, "gui", "nbt_type").equals("item") == true) {

                return NBTManager.Item.getNumber(player.getItemBySlot(EquipmentSlot.MAINHAND), type, name);

            } else {

                return NBTManager.Mob.getNumber(player, type, name);

            }

        }

        public static void setNumber (Player player, String type, String name, double value) {

            if (NBTManager.Mob.getText(player, "gui", "nbt_type").equals("item") == true) {

                NBTManager.Item.setNumber(player.getItemBySlot(EquipmentSlot.MAINHAND), type, name, value);

            } else {

                NBTManager.Mob.setNumber(player, type, name, value, true);

            }

        }

        public static List<String> getList (Player player, String type, String name) {

            if (NBTManager.Mob.getText(player, "gui", "nbt_type").equals("item") == true) {

                return NBTManager.Item.getListAlternate(player.getItemBySlot(EquipmentSlot.MAINHAND), type, name);

            } else {

                return NBTManager.Mob.getListAlternate(player, type, name);

            }

        }

        public static void setList (Player player, String type, String name, List<String> value) {

            if (NBTManager.Mob.getText(player, "gui", "nbt_type").equals("item") == true) {

                NBTManager.Item.setList(player.getItemBySlot(EquipmentSlot.MAINHAND), type, name, value);

            } else {

                NBTManager.Mob.setList(player, type, name, value, true);

            }

        }

        public static void setListSpecific (Player player, String type, String name, int line, String value) {

            if (NBTManager.Mob.getText(player, "gui", "nbt_type").equals("item") == true) {



            } else {

                NBTManager.Mob.setListSpecific(player, type, name, line, value, true);

            }

        }

        public static void setListSpecificMultiple (Player player, String type, String name, Map<Integer, String> value) {

            if (NBTManager.Mob.getText(player, "gui", "nbt_type").equals("item") == true) {



            } else {

                NBTManager.Mob.setListSpecificMultipleAlternate(player, type, name, value, true);

            }

        }

        public static void addListMultiple (Player player, String type, String name, List<String> value) {

            if (NBTManager.Mob.getText(player, "gui", "nbt_type").equals("item") == true) {

                NBTManager.Item.addListMultiple(player.getItemBySlot(EquipmentSlot.MAINHAND), type, name, value);

            } else {

                NBTManager.Mob.addListMultipleAlternate(player, type, name, value, true);

            }

        }

        public static void removeListMultiple (Player player, String type, String name, List<Integer> value) {

            if (NBTManager.Mob.getText(player, "gui", "nbt_type").equals("item") == true) {



            } else {

                NBTManager.Mob.removeListMultipleAlternate(player, type, name, value, true);

            }

        }

    }

    public static class Board {

        private static String getSelect (List<String> list, int select) {

            if (list.isEmpty() == true) {

                return "";

            }

            if (list.size() <= select) {

                return "";

            }

            return list.get(select);

        }

        public static String getSelectBasic (ServerPlayer player_server, String name) {

            return getSelect(NBT.getList(player_server, "gui", "board_" + name), (int) NBT.getNumber(player_server, "gui", "board_" + name + "_select"));

        }

        public static Entity getSelectEntity (ServerPlayer player_server, String tag) {

            String select = getSelect(NBT.getList(player_server, "gui", "board_entity_" + tag + "_list_uuid"), (int) NBT.getNumber(player_server, "gui", "board_entity_" + tag + "_select"));
            return EntityManager.getByUUID(player_server.serverLevel(), select);

        }

        public static void refreshEntity (ServerPlayer player_server, String tag) {

            for (Entity scan : EntityManager.Population.getEverywhereStatic(player_server.serverLevel(), "", "", new String[]{tag})) {

                EntityManager.removeTag(scan, tag);

            }

            List<String> list_display_old = NBT.getList(player_server, "gui", "board_entity_" + tag);
            List<String> list_display_new = new ArrayList<>();
            List<String> list_name_old = NBT.getList(player_server, "gui", "board_entity_" + tag + "_list_name");
            List<String> list_name_new = new ArrayList<>();

            String display = "";
            String display_name = "";
            String display_color = "";
            String display_status = "";

            List<String> list_uuid = NBT.getList(player_server, "gui", "board_entity_" + tag + "_list_uuid");
            List<String> list_id = NBT.getList(player_server, "gui", "board_entity_" + tag + "_list_id");
            Entity entity = null;

            for (int number = 0; number < list_uuid.size(); number++) {

                entity = EntityManager.getByUUID(player_server.serverLevel(), list_uuid.get(number));

                if (list_id.get(number).equals("minecraft:player") == true) {

                    if (entity == null) {

                        display_color = "§6";
                        display_status = " (Offline)";

                    } else {

                        display_color = "§a";
                        display_status = " (Online)";

                    }

                } else {

                    if (entity == null) {

                        display_color = "§c";
                        display_status = " (Not Detected)";

                    } else {

                        if (entity.hasCustomName() == true) {

                            display_color = "§d";
                            display_status = "";

                        } else {

                            display_color = "§f";
                            display_status = "";

                        }

                    }

                }

                if (entity == null) {

                    display_name = list_name_old.get(number);

                } else {

                    EntityManager.addTag(entity, tag);
                    display_name = entity.getDisplayName().getString();

                }

                list_name_new.add(display_name);
                display = display_color + display_name + display_status;
                list_display_new.add(display);

            }

            if (list_display_old.size() == list_display_new.size()) {

                // Find Change of Display
                {

                    Map<Integer, String> change = new HashMap<>();
                    String display_new = "";

                    for (int number = 0; number < list_display_old.size(); number++) {

                        display_new = list_display_new.get(number);

                        if (list_display_old.get(number).equals(display_new) == true) {

                            continue;

                        }

                        change.put(number, display_new);

                    }

                    if (change.isEmpty() == false) {

                        NBT.setListSpecificMultiple(player_server, "gui", "board_entity_" + tag, change);

                    }

                }

            } else {

                NBT.setList(player_server, "gui", "board_entity_" + tag, list_display_new);

            }

            if (list_name_old.size() == list_name_new.size()) {

                // Find Change of Name
                {

                    Map<Integer, String> change = new HashMap<>();
                    String name_new = "";

                    for (int number = 0; number < list_name_old.size(); number++) {

                        name_new = list_name_new.get(number);

                        if (list_name_old.get(number).equals(name_new) == true) {

                            continue;

                        }

                        change.put(number, name_new);

                    }

                    if (change.isEmpty() == false) {

                        NBT.setListSpecificMultiple(player_server, "gui", "board_entity_" + tag + "_list_name", change);

                    }

                }

            } else {

                NBT.setList(player_server, "gui", "board_entity_" + tag + "_list_name", list_name_new);

            }

        }

        public static void addEntity (ServerPlayer player_server, String tag) {

            String target_id = NBT.getText(player_server, "gui", "board_entity_" + tag + "_id");
            String target_name = NBT.getText(player_server, "gui", "board_entity_" + tag + "_name");
            int radius = (int) NBT.getNumber(player_server, "gui", "board_entity_" + tag + "_radius");

            List<String> list_uuid_original = NBT.getList(player_server, "gui", "board_entity_" + tag + "_list_uuid");
            List<String> list_uuid = new ArrayList<>();
            List<String> list_id = new ArrayList<>();
            List<String> list_name = new ArrayList<>();
            String uuid = "";

            for (Entity entity : EntityManager.Population.sort(EntityManager.Population.getAreaOnlyLiving(player_server.serverLevel(), player_server.position(), radius, target_id, target_name, new String[]{}), player_server.position(), false, 0)) {

                if (entity == player_server) {

                    continue;

                }

                uuid = entity.getStringUUID();

                if (list_uuid_original.contains(uuid) == true) {

                    continue;

                }

                list_uuid.add(uuid);
                list_id.add(EntityManager.getID(entity));
                list_name.add(entity.getDisplayName().getString());

            }

            NBT.addListMultiple(player_server, "gui", "board_entity_" + tag + "_list_uuid", list_uuid);
            NBT.addListMultiple(player_server, "gui", "board_entity_" + tag + "_list_id", list_id);
            NBT.addListMultiple(player_server, "gui", "board_entity_" + tag + "_list_name", list_name);

        }

        public static void clearEntity (ServerPlayer player_server, String tag) {

            NBT.setList(player_server, "gui", "board_entity_" + tag + "_list_uuid", new ArrayList<>());
            NBT.setList(player_server, "gui", "board_entity_" + tag + "_list_id", new ArrayList<>());
            NBT.setList(player_server, "gui", "board_entity_" + tag + "_list_name", new ArrayList<>());

        }

        public static void removeEntity (ServerPlayer player_server, String tag) {

            String mode = NBT.getText(player_server, "gui", "board_entity_" + tag + "_remove_mode");

            if (mode.equals("Area") == true) {

                removeEntityScan(player_server, tag, false);

            } else if (mode.equals("Overall") == true) {

                removeEntityScan(player_server, tag, true);

            } else if (mode.equals("Selection") == true) {

                removeEntitySelect(player_server, tag);

            }

        }

        private static void removeEntityScan (ServerPlayer player_server, String tag, boolean is_mode_overall) {

            List<String> list_uuid = NBT.getList(player_server, "gui", "board_entity_" + tag + "_list_uuid");

            if (list_uuid.isEmpty() == true) {

                return;

            }

            List<String> list_id = NBT.getList(player_server, "gui", "board_entity_" + tag + "_id");
            List<String> list_name = NBT.getList(player_server, "gui", "board_entity_" + tag + "_name");

            String target_id = NBT.getText(player_server, "gui", "board_entity_" + tag + "_id");
            String target_name = NBT.getText(player_server, "gui", "board_entity_" + tag + "_name");
            int radius = (int) NBT.getNumber(player_server, "gui", "board_entity_" + tag + "_radius");

            List<Integer> list_remove = new ArrayList<>();
            Entity entity = null;

            for (int number = 0; number < list_uuid.size(); number++) {

                if (is_mode_overall == true) {

                    if (target_id.isEmpty() == true || list_id.get(number).equals(target_id) == true) {

                        if (target_name.isEmpty() == true || list_name.get(number).equals(target_name) == true) {

                            list_remove.add(number);

                        }

                    }

                } else {

                    entity = EntityManager.getByUUID(player_server.serverLevel(), list_uuid.get(number));

                    if (entity != null) {

                        if (player_server.position().distanceTo(entity.position()) <= radius) {

                            if (target_id.isEmpty() == true || EntityManager.getID(entity).equals(target_id) == true) {

                                if (target_name.isEmpty() == true || entity.getDisplayName().getString().equals(target_name) == true) {

                                    list_remove.add(number);

                                }

                            }

                        }

                    }

                }

            }

            NBT.removeListMultiple(player_server, "gui", "board_entity_" + tag, list_remove);
            NBT.removeListMultiple(player_server, "gui", "board_entity_" + tag + "_list_uuid", list_remove);
            NBT.removeListMultiple(player_server, "gui", "board_entity_" + tag + "_list_id", list_remove);
            NBT.removeListMultiple(player_server, "gui", "board_entity_" + tag + "_list_name", list_remove);

        }

        private static void removeEntitySelect (ServerPlayer player_server, String tag) {

            List<String> list_uuid = NBT.getList(player_server, "gui", "board_entity_" + tag);

            if (list_uuid.isEmpty() == true) {

                return;

            }

            List<Integer> list = new ArrayList<>();
            list.add((int) NBT.getNumber(player_server, "gui", "board_entity_" + tag + "_select"));

            NBT.removeListMultiple(player_server, "gui", "board_entity_" + tag, list);
            NBT.removeListMultiple(player_server, "gui", "board_entity_" + tag + "_list_uuid", list);
            NBT.removeListMultiple(player_server, "gui", "board_entity_" + tag + "_list_id", list);
            NBT.removeListMultiple(player_server, "gui", "board_entity_" + tag + "_list_name", list);

        }

    }

    public static class Register {

        public static final DeferredRegister<MenuType<?>> register = DeferredRegister.create(Registries.MENU, Core.mod_id);
        public static final DeferredHolder<MenuType<?>, MenuType<GUIContainer>> gui = register.register("gui", () -> IMenuTypeExtension.create(GUIContainer::new));

        private static final Map<String, Map<String, Runnable>> guis = new HashMap<>();
        private static final Map<String, Map<String, Integer>> index_name_number = new HashMap<>();
        private static final Map<String, Map<Integer, String>> index_name_text = new HashMap<>();

        public record GUI (String category, String name, Runnable runnable) {}

        public static void register () {

            int number = 0;

            for (GUI scan : HandcodeGUI.register()) {

                number = index_name_number.getOrDefault(scan.category, new HashMap<>()).size() + 1;
                index_name_number.computeIfAbsent(scan.category, create -> new HashMap<>()).put(scan.name, number);
                index_name_text.computeIfAbsent(scan.category, create -> new HashMap<>()).put(number, scan.name);

                guis.computeIfAbsent(scan.category, create -> new HashMap<>()).put(scan.name, scan.runnable);

            }

        }

        public static void draw (String category, String name) {

            Map<String, Runnable> map = guis.get(category);

            if (map == null) {

                return;

            }

            Runnable runnable = map.get(name);

            if (runnable == null) {

                return;

            }

            runnable.run();

        }

        public static void syncWidgetValues () {

            for (Map.Entry<String, Map<String, Runnable>> entry1 : guis.entrySet()) {

                for (Map.Entry<String, Runnable> entry2 : entry1.getValue().entrySet()) {

                    entry2.getValue().run();

                }

            }

        }

        public static int getNumberFromName (String category, String name) {

            Map<String, Integer> map = index_name_number.get(category);

            if (map == null) {

                return 0;

            }

            return map.get(name);

        }

        public static String getNameFromNumber (String category, int number) {

            Map<Integer, String> map = index_name_text.get(category);

            if (map == null) {

                return "";

            }

            return Objects.requireNonNullElse(map.get(number), "");

        }

    }

}
