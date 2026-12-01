package tannyjung.tanscomplexmagic_handcode.systems;

import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import tannyjung.tanscomplexmagic.init.TanscomplexmagicModItems;
import tannyjung.tanscomplexmagic_core.Core;
import tannyjung.tanscomplexmagic_core.game.*;
import tannyjung.tanscomplexmagic_core.game.screen.GUIManager;

public class Book {

    public static void whenRightClick (ServerPlayer player_server) {

        boolean is_main_key_active = Utils.isMainKeyActive(player_server);
        ItemStack item_left = player_server.getItemBySlot(EquipmentSlot.OFFHAND);
        ItemStack item_right = player_server.getItemBySlot(EquipmentSlot.MAINHAND);

        if (item_left.isEmpty() == true) {

            if (item_right.getItem() == TanscomplexmagicModItems.USER_BOOK.asItem()) {

                if (is_main_key_active == true) {

                    player_server.setItemSlot(EquipmentSlot.MAINHAND, TanscomplexmagicModItems.USER_BOOK_OPEN.toStack());
                    GameUtils.playSound(player_server.serverLevel(), player_server.position(), (Math.random() * 0.5) + 0.25, 10, "minecraft:item.book.page_turn");

                }

            } else if (item_right.getItem() == TanscomplexmagicModItems.USER_BOOK_OPEN.asItem()) {

                if (is_main_key_active == true) {

                    player_server.setItemSlot(EquipmentSlot.MAINHAND, TanscomplexmagicModItems.USER_BOOK.toStack());

                    Core.DelayedWork.createBasic(4, () -> {

                        GameUtils.playSound(player_server.serverLevel(), player_server.position(), (Math.random() * 0.5) + 0.25, 10, "minecraft:block.wood.break");

                    });

                } else {

                    int page = Book.getCurrentPageNumber(player_server);

                    if (page == 0) {

                        page = 1;

                    }

                    openByPage(player_server, page);

                }

            }

        } else {

            if (item_left.getItem() == TanscomplexmagicModItems.USER_BOOK_OPEN.asItem()) {

                ItemManager.setCooldown(player_server, item_left, 20);

            }

        }

    }

    public static void whenRightClickAtBlock (ServerPlayer player_server, Vec3 vec3) {

        if (Utils.isMainKeyActive(player_server) == false || player_server.getMainHandItem().getItem() != TanscomplexmagicModItems.USER_BOOK.asItem()) {

            whenRightClick(player_server);
            return;

        }

        if (Utils.isUser(player_server) == false) {

            return;

        }

        vec3 = vec3.add(0.5, 1.5, 0.5);

        if (player_server.serverLevel().getBlockState(BlockPos.containing(vec3)).canBeReplaced() == false) {

            whenRightClick(player_server);
            return;

        }

        Fly.place(player_server, vec3);

    }

    public static void openByPage (ServerPlayer player_server, int page) {

        String name = GUIManager.getNameFromNumber("book", page);

        if (name.isEmpty() == true) {

            return;

        }

        NBTManager.Mob.setNumber(player_server, "book", "page", page, true);
        GameUtils.playSound(player_server.serverLevel(), player_server.position(), (Math.random() * 0.5) + 0.25, 10, "minecraft:item.book.page_turn");
        GUIManager.open(player_server, "entity", "book", name);

    }

    public static void openByName (ServerPlayer player_server, String name) {

        int page = GUIManager.getNumberFromName("book", name);
        openByPage(player_server, page);

    }

    public static void close (ServerPlayer player_server) {

        GameUtils.playSound((ServerLevel) player_server.level(), player_server.position(), (Math.random() * 0.5) + 0.25, 20, "minecraft:item.book.page_turn");
        GUIManager.close(player_server);

    }

    public static void pageTurnPrevious (ServerPlayer player_server) {

        openByPage(player_server, Book.getCurrentPageNumber(player_server) - 1);

    }

    public static void pageTurnNext (ServerPlayer player_server) {

        openByPage(player_server, Book.getCurrentPageNumber(player_server) + 1);

    }

    public static int getCurrentPageNumber (Player player) {

        return (int) NBTManager.Mob.getNumber(player, "book", "page");

    }

    public static String getCurrentPageName (Player player) {

        return GUIManager.getNameFromNumber("book", getCurrentPageNumber(player));

    }

    public static class Fly {

        private static final double MOVE_SPEED = 0.4;
        public static final int MAX_DISTANCE_SET_STAY = 100;

        public static void loopTick (ServerPlayer player_server) {

            Entity entity_book = Fly.get(player_server);

            if (entity_book == null) {

                return;

            }

            // Fly Follow
            {

                boolean is_follow = isFollowMode(entity_book) == true;
                Vec3 vec3 = null;

                if (is_follow == true) {

                    vec3 = EntityManager.DirectionalPos.getOffset(player_server, 1.25, 0, 1.25);
                    vec3 = new Vec3(vec3.x, player_server.getEyeY() + 0.75, vec3.z);

                } else {

                    vec3 = getStayPosition(entity_book);

                }

                double distance = entity_book.position().distanceTo(vec3);

                if (distance > MOVE_SPEED + 0.5) {

                    entity_book.setPos(EntityManager.DirectionalPos.getRayWithDistance(entity_book, vec3, MOVE_SPEED, false).vec3());

                } else {

                    if (is_follow == false && isCurrentlyStay(entity_book) == false) {

                        entity_book.setPos(vec3);

                        if (player_server.serverLevel().getBlockState(entity_book.blockPosition()).isAir() == true) {

                            BlockManager.placeNormal(player_server.serverLevel(), entity_book.blockPosition(), BlockManager.PropertyData.setNumber(Blocks.LIGHT.defaultBlockState(), "level", 10));

                        }

                    }

                }

            }

            // Fly Up Down
            {

                int fly_up_down = (int) NBTManager.Mob.getNumber(entity_book, "main", "fly_up_down");

                if (fly_up_down > 1) {

                    fly_up_down = fly_up_down - 1;
                    NBTManager.Mob.setNumber(entity_book, "main", "fly_up_down", fly_up_down, false);

                } else {

                    NBTManager.Mob.setNumber(entity_book, "main", "fly_up_down", 200, false);

                }

                if (fly_up_down >= 100) {

                    entity_book.setPos(entity_book.position().add(0, 0.001, 0));

                } else {

                    entity_book.setPos(entity_book.position().add(0, -0.001, 0));

                }

            }

            int tick_between_open_close = (int) NBTManager.Mob.getNumber(entity_book, "main", "tick_between_open_close");
            boolean is_user_look_at = isUserLookAt(player_server, entity_book) == true;

            if (is_user_look_at == true || haveCustomLook(entity_book) == true) {

                if (tick_between_open_close < 20) {

                    tick_between_open_close = tick_between_open_close + 1;
                    NBTManager.Mob.setNumber(entity_book, "main", "tick_between_open_close", tick_between_open_close, false);

                    if (tick_between_open_close == 20) {

                        DisplayManager.setItemID(entity_book, "tanscomplexmagic:user_book_open");
                        GameUtils.playSound(player_server.serverLevel(), entity_book.position(), (Math.random() * 0.5) + 0.25, 10, "minecraft:item.book.page_turn");

                    }

                }

                Vec3 vec3_look = null;

                if (is_user_look_at == true) {

                    vec3_look = player_server.getEyePosition();

                } else {

                    vec3_look = getCustomLook(entity_book);

                }

                entity_book.lookAt(EntityAnchorArgument.Anchor.FEET, vec3_look);

            } else {

                if (tick_between_open_close > 0) {

                    tick_between_open_close = tick_between_open_close - 1;
                    NBTManager.Mob.setNumber(entity_book, "main", "tick_between_open_close", tick_between_open_close, false);

                    if (tick_between_open_close == 0) {

                        DisplayManager.setItemID(entity_book, "tanscomplexmagic:user_book");
                        GameUtils.playSound(player_server.serverLevel(), entity_book.position(), (Math.random() * 0.5) + 0.25, 10, "minecraft:block.wood.break");

                        entity_book.setXRot(0);
                        entity_book.setYRot((float) (Math.random() * 360));

                    }

                } else {

                    entity_book.setYRot(entity_book.getYRot() + 1);

                }

            }

        }

        public static Entity get (ServerPlayer player_server) {

            return EntityManager.Population.getEverywhereOneStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"flying_user_book"}));

        }

        private static void place (ServerPlayer player_server, Vec3 vec3) {

            Entity entity_book = get(player_server);

            if (entity_book != null) {

                return;

            }

            entity_book = DisplayManager.summonItem(player_server.serverLevel(), vec3, (int) (Math.random() * 360), 0, 1, true, "Flying User Book", Utils.Tag.convertSystemUser(player_server, new String[]{"flying_user_book"}), "tanscomplexmagic:user_book");

            if (entity_book == null) {

                return;

            }

            setStay(player_server, entity_book, vec3);

            vec3 = getStayPosition(entity_book);
            entity_book.setPos(vec3);
            BlockManager.placeNormal(player_server.serverLevel(), entity_book.blockPosition(), BlockManager.PropertyData.setNumber(Blocks.LIGHT.defaultBlockState(), "level", 10));
            NBTManager.Mob.setNumber(entity_book, "main", "open_delay", 20, false);
            player_server.setItemSlot(EquipmentSlot.MAINHAND, ItemStack.EMPTY);

        }

        public static void pickup (ServerPlayer player_server) {

            ItemManager.removeFromBody(player_server, TanscomplexmagicModItems.USER_BOOK.asItem());
            ItemManager.removeFromBody(player_server, TanscomplexmagicModItems.USER_BOOK_OPEN.asItem());
            GameUtils.playSound(player_server.serverLevel(), player_server.position(), (Math.random() * 0.5) + 0.5, 50, "minecraft:block.bell.use");

            Core.DelayedWork.createBasic(20, () -> {

                SpellB.cancel(player_server);

                GameUtils.spawnParticle(player_server.serverLevel(), player_server.position(), 0, 0, 0, 0, 1, "minecraft:flash");
                GameUtils.playSound(player_server.serverLevel(), player_server.position(), (Math.random() * 0.5) + 0.5, 50, "minecraft:entity.illusioner.cast_spell");
                GameUtils.spawnParticle(player_server.serverLevel(), player_server.position().add(0, 1, 0), 1, 1, 1, 0, 10, "minecraft:firework");
                ItemManager.give(player_server, TanscomplexmagicModItems.USER_BOOK.toStack());

            });

            for (Entity entity_book : EntityManager.Population.getEverywhereStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"flying_user_book"}))) {

                DisplayManager.setItemID(entity_book, "tanscomplexmagic:user_book");
                GameUtils.playSound(player_server.serverLevel(), entity_book.position(), (Math.random() * 0.5) + 0.5, 50, "minecraft:block.bell.use");

                Core.DelayedWork.createBasic(20, () -> {

                    if (player_server.serverLevel().getBlockState(entity_book.blockPosition()).getBlock() == Blocks.LIGHT) {

                        BlockManager.removeNormal(player_server.serverLevel(), entity_book.blockPosition());

                    }

                    GameUtils.spawnParticle(player_server.serverLevel(), entity_book.position(), 0, 0, 0, 0, 1, "minecraft:flash");
                    GameUtils.spawnParticle(player_server.serverLevel(), entity_book.position(), 0.25, 0.25, 0.25, 0.01, 10, "minecraft:campfire_signal_smoke");
                    GameUtils.playSound(player_server.serverLevel(), player_server.position(), (Math.random() * 0.5) + 0.5, 50, "minecraft:entity.illusioner.cast_spell");
                    entity_book.discard();

                });

            }

        }

        public static boolean isUserLookAt (ServerPlayer player_server, Entity entity_book) {

            return EntityManager.DirectionalPos.getRayForward(player_server, 1, true).vec3().distanceTo(entity_book.position()) < 0.5 || EntityManager.DirectionalPos.getRayForward(player_server, 0.5, true).vec3().distanceTo(entity_book.position()) < 0.5;

        }

        public static boolean isModelOpen (Entity entity_book) {

            return DisplayManager.getItemID(entity_book).equals("tanscomplexmagic:user_book_open") == true;

        }

        public static boolean isCurrentlyStay (Entity entity_book) {

            Vec3 vec3 = getStayPosition(entity_book);

            if (entity_book.getX() == vec3.x && entity_book.getZ() == vec3.z) {

                return Math.abs(entity_book.getY() - vec3.y) < 0.25;

            }

            return false;

        }

        public static Vec3 getStayPosition (Entity entity_book) {

            double stayX = NBTManager.Mob.getNumber(entity_book, "main", "stayX");
            double stayY = NBTManager.Mob.getNumber(entity_book, "main", "stayY");
            double stayZ = NBTManager.Mob.getNumber(entity_book, "main", "stayZ");
            return new Vec3(stayX, stayY, stayZ);

        }

        public static void setStay (ServerPlayer player_server, Entity entity_book, Vec3 vec3) {

            BlockPos pos = BlockPos.containing(vec3);

            if (player_server.serverLevel().getBlockState(pos).canBeReplaced() == false) {

                if (player_server.serverLevel().getBlockState(pos.above()).canBeReplaced() == true) {

                    pos = pos.above();

                } else if (player_server.serverLevel().getBlockState(pos.below()).canBeReplaced() == true) {

                    pos = pos.below();

                } else {

                    return;

                }

            }

            vec3 = pos.getCenter();

            if (player_server.serverLevel().getBlockState(pos.below()).canBeReplaced() == false && player_server.serverLevel().getBlockState(pos.above()).canBeReplaced() == true) {

                vec3 = vec3.add(0, 0.8, 0);

            }

            NBTManager.Mob.setNumber(entity_book, "main", "stayX", vec3.x, false);
            NBTManager.Mob.setNumber(entity_book, "main", "stayY",  vec3.y, false);
            NBTManager.Mob.setNumber(entity_book, "main", "stayZ",  vec3.z, false);

            GameUtils.spawnParticle(player_server.serverLevel(), vec3, 0, 0, 0, 0, 1, "tanscomplexmagic:book_stay_mark");
            GameUtils.playSound(player_server.serverLevel(), vec3, 1, 20, "minecraft:block.amethyst_block.resonate");
            GameUtils.playSound(player_server.serverLevel(), player_server.position(), 1, 20, "minecraft:block.amethyst_block.resonate");

        }

        public static boolean isFollowMode (Entity entity_book) {

            Vec3 vec3 = getStayPosition(entity_book);
            return vec3.x == 0 && vec3.y == 0 && vec3.z == 0;

        }

        public static void setFollow (ServerPlayer player_server, Entity entity_book) {

            NBTManager.Mob.setNumber(entity_book, "main", "stayX", 0, false);
            NBTManager.Mob.setNumber(entity_book, "main", "stayY",  0, false);
            NBTManager.Mob.setNumber(entity_book, "main", "stayZ",  0, false);

            GameUtils.playSound(player_server.serverLevel(), player_server.position(), 0, 20, "minecraft:block.amethyst_block.resonate");

            if (player_server.serverLevel().getBlockState(entity_book.blockPosition()).getBlock() != Blocks.LIGHT) {

                return;

            }

            BlockManager.removeNormal(player_server.serverLevel(), entity_book.blockPosition());

        }

        public static boolean haveCustomLook (Entity entity_book) {

            Vec3 vec3 = getCustomLook(entity_book);
            return vec3.x != 0 || vec3.y != 0 || vec3.z != 0;

        }

        public static Vec3 getCustomLook (Entity entity_book) {

            double posX = NBTManager.Mob.getNumber(entity_book, "main", "lookX");
            double posY = NBTManager.Mob.getNumber(entity_book, "main", "lookY");
            double posZ = NBTManager.Mob.getNumber(entity_book, "main", "lookZ");
            return new Vec3(posX, posY, posZ);

        }

        public static void setCustomLook (Entity entity_book, Vec3 vec3) {

            NBTManager.Mob.setNumber(entity_book, "main", "lookX", vec3.x, false);
            NBTManager.Mob.setNumber(entity_book, "main", "lookY", vec3.y, false);
            NBTManager.Mob.setNumber(entity_book, "main", "lookZ", vec3.z, false);

        }

        public static void resetCustomLook (Entity entity_book) {

            NBTManager.Mob.setNumber(entity_book, "main", "lookX", 0, false);
            NBTManager.Mob.setNumber(entity_book, "main", "lookY", 0, false);
            NBTManager.Mob.setNumber(entity_book, "main", "lookZ", 0, false);

        }

    }

    public static class TextDisplay {

        public static void setType (ServerPlayer player_server) {

            String type = NBTManager.Mob.getText(player_server, "book", "text_display_type");

            if (type.isEmpty() == true) {

                type = "mana";

            } else if (type.equals("mana") == true) {

                type = "information";

            } else if (type.equals("information") == true) {

                type = "trigger";

            } else {

                type = "";

            }

            NBTManager.Mob.setText(player_server, "book", "text_display_type", type, true);
            update(player_server);

        }

        public static void update (ServerPlayer player_server) {

            String type = NBTManager.Mob.getText(player_server, "book", "text_display_type");
            String text = "";

            if (type.equals("trigger") == true) {

                text = updateTrigger(player_server);

                if (GUIManager.server_player_watching.isEmpty() == true) {

                    return;

                }

            } else {

                if (GUIManager.server_player_watching.isEmpty() == true) {

                    return;

                }

                if (type.equals("information") == true) {

                    text = updateInformation(player_server);

                }

            }

            if (text.isEmpty() == true) {

                return;

            }

            NBTManager.Mob.setText(player_server, "book", "text_display_text", text, true);

        }

        public static String updateInformation (ServerPlayer player_server) {

            String mode = NBTManager.Mob.getText(player_server, "book", "text_display_information_mode");
            String text = "";

            if (mode.equals("Current Game Time") == true) {

                {

                    long current = player_server.serverLevel().getDayTime();
                    long hour = (((current % 24000) / 1000) + 6) % 24;
                    long minute = (long) Math.floor(((current % 1000) / 1000.0) * 60.0);
                    String time = String.valueOf(minute);

                    if (time.length() == 1) {

                        time = "0" + time;

                    }

                    time = hour + ":" + time;

                    if (time.length() == 4) {

                        time = "0" + time;

                    }

                    text = "Current game time is " + time + " of day " + player_server.serverLevel().getGameTime() / 24000;

                }

            } else if (mode.equals("Distance to World Spawn") == true) {

                text = "You are " + (int) player_server.position().distanceTo(GameUtils.Space.getWorldSpawnPos(player_server.serverLevel()).getCenter()) + " block(s) away from world spawn";

            } else if (mode.equals("Distance to Custom Compass Position") == true) {

                {

                    int compassX = (int) NBTManager.Mob.getNumber(player_server, "book", "custom_compassX");
                    int compassZ = (int) NBTManager.Mob.getNumber(player_server, "book", "custom_compassZ");
                    text = "You are " + (int) player_server.position().distanceTo(new Vec3(compassX, player_server.getY(), compassZ)) + " block(s) away from custom compass position";

                }

            } else if (mode.equals("Distance to Selected Ally") == true) {

                {

                    Entity entity = GUIManager.Board.getSelectEntity(player_server, Utils.Tag.getAlly(player_server));

                    if (entity == null) {

                        text = "Can not get distance to selected ally, because not detected.";

                    } else {

                        text = "You are " + (int) player_server.position().distanceTo(entity.position()) + " block(s) away from selected ally";

                    }

                }

            }

            return "§a" + text;

        }

        public static String updateTrigger (ServerPlayer player_server) {

            String mode = NBTManager.Mob.getText(player_server, "book", "text_display_trigger_mode");
            String text = "";
            boolean cam_make_sound = false;
            Vec3 vec3 = null;

            Entity entity_book = Fly.get(player_server);

            if (entity_book == null) {

                for (ItemStack item : player_server.getHandSlots()) {

                    if (item.getItem() == TanscomplexmagicModItems.USER_BOOK.asItem() || item.getItem() == TanscomplexmagicModItems.USER_BOOK_OPEN.asItem()) {

                        vec3 = player_server.position();
                        break;

                    }

                }

            } else {

                vec3 = entity_book.position().add(0, -1, 0);

            }

            if (vec3 == null) {

                return "";

            }

            if (mode.startsWith("Nearby Enemy Non-Player (") == true) {

                {

                    int distance = Integer.parseInt(mode.substring("Nearby Enemy Non-Player (".length(), mode.length() - " Blocks)".length()));

                    for (Entity scan : EntityManager.Population.sort(EntityManager.Population.getAreaAny(player_server.serverLevel(), vec3, distance, "", "", new String[]{}), vec3, false, 0)) {

                        if (scan instanceof Enemy == false) {

                            continue;

                        }

                        text = "Detected \"" + scan.getName().getString() + "\" at " + (int) vec3.distanceTo(scan.position()) + " block(s) away";
                        cam_make_sound = true;
                        break;

                    }

                    if (text.isEmpty() == true) {

                        text = "No enemies detected within " + distance + " blocks";

                    }

                }

            } else if (mode.equals("Insomnia Danger Zone") == true) {

                {

                    int day = player_server.getStats().getValue(Stats.CUSTOM.get(Stats.TIME_SINCE_REST)) / 24000;

                    if (day == 0) {

                        text = "You have enough sleep for today";

                    } else {

                        text = "You have not slept for " + day + " day(s). ";

                        if (day < 4) {

                            text = text + "Try to sleep when have the chance.";

                        } else {

                            text = text + "This is dangerous!";
                            cam_make_sound = true;

                        }

                    }

                }

            } else if (mode.equals("Light Level 0") == true) {

                {

                    int level = player_server.serverLevel().getBrightness(LightLayer.BLOCK, BlockPos.containing(vec3));
                    text = "Light level of this position is " + level;

                    if (level == 0) {

                        cam_make_sound = true;

                    }

                }

            } else if (mode.equals("Mana Full") == true) {

                {

                    if (Mana.get(player_server)[0] == Mana.CAPACITY_MAX) {

                        cam_make_sound = true;

                    }

                }

            }

            if (cam_make_sound == true) {

                String sound = NBTManager.Mob.getText(player_server, "book", "text_display_trigger_sound");
                GameUtils.playSound(player_server.serverLevel(), vec3, 0.75, 20, "minecraft:block.note_block." + sound.toLowerCase());

            }

            return "§c" + text;

        }

    }

    public static class CustomPageFlag {

        public static String getName (Player player, int number) {

            return NBTManager.Mob.getText(player, "book", "custom_page_flag" + number);

        }

        public static void set (ServerPlayer player_server, int number, String page) {

            NBTManager.Mob.setText(player_server, "book", "custom_page_flag" + number, page, true);

        }

        public static void go (ServerPlayer player_server, int number) {

            openByName(player_server, getName(player_server, number));

        }

    }

    public static class CustomCompass {

        public static Vec3 getCustom (Player player) {

            return new Vec3(NBTManager.Mob.getNumber(player, "book", "custom_compassX"), 0, NBTManager.Mob.getNumber(player, "book", "custom_compassZ"));

        }

        public static void setCustom (ServerPlayer player_server) {

            NBTManager.Mob.setNumber(player_server, "book", "custom_compassX", Math.floor(player_server.getX()) + 0.5, true);
            NBTManager.Mob.setNumber(player_server, "book", "custom_compassZ", Math.floor(player_server.getZ()) + 0.5, true);

        }

    }

}
