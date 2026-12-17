package tannyjung.tanscomplexmagic_handcode.systems;

import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.phys.Vec3;
import tannyjung.tanscomplexmagic_core.Core;
import tannyjung.tanscomplexmagic_core.game.*;
import tannyjung.tanscomplexmagic_core.outside.TimeUtils;

import java.util.*;

public class SpellA1FalseDivination {

    public static final int CAPACITY_PER_MANA_1_POSITIVE = 60 * 3;
    public static final int CAPACITY_PER_MANA_1_NEGATIVE = 60 * 5;
    public static final int CAPACITY_PER_MANA_2_POSITIVE = 60 * 1;
    public static final int CAPACITY_PER_MANA_2_NEGATIVE = 60 * 5;
    public static final int CAPACITY_PER_MANA_3_POSITIVE = 60 * 2;
    public static final int CAPACITY_PER_MANA_3_NEGATIVE = 60 * 5;
    public static final int CAPACITY_PER_MANA_4_POSITIVE = 60 * 3;
    public static final int CAPACITY_PER_MANA_4_NEGATIVE = 60 * 3;
    public static final int CAPACITY_PER_MANA_5_POSITIVE = 60 * 1;
    public static final int CAPACITY_PER_MANA_5_NEGATIVE = 60 * 4;
    public static final int CAPACITY_PER_MANA_6_POSITIVE = 60 * 1;
    public static final int CAPACITY_PER_MANA_6_NEGATIVE = 60 * 2;
    public static final int CAPACITY_PER_MANA_7_POSITIVE = 60 * 1;
    public static final int CAPACITY_PER_MANA_7_NEGATIVE = 60 * 1;
    public static final int CAPACITY_PER_MANA_8_POSITIVE = 60 * 3;
    public static final int CAPACITY_PER_MANA_8_NEGATIVE = 60 * 2;
    public static final int CAPACITY_PER_MANA_9_POSITIVE = 60 * 2;
    public static final int CAPACITY_PER_MANA_9_NEGATIVE = 60 * 4;
    public static final int CAPACITY_PER_MANA_10_POSITIVE = 60 * 1;
    public static final int CAPACITY_PER_MANA_10_NEGATIVE = 60 * 3;
    public static final int CAPACITY_PER_MANA_11_POSITIVE = 60 * 2;
    public static final int CAPACITY_PER_MANA_11_NEGATIVE = 60 * 3;
    public static final int CAPACITY_PER_MANA_12_POSITIVE = 60 * 2;
    public static final int CAPACITY_PER_MANA_12_NEGATIVE = 60 * 3;
    public static final int CAPACITY_PER_MANA_13_POSITIVE = 60 * 1;
    public static final int CAPACITY_PER_MANA_13_NEGATIVE = 60 * 1;
    public static final int MAX_RADIUS = 100;

    public static void loopTick (ServerPlayer player_server) {

        Entity entity_center = EntityManager.Population.getEverywhereOneStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_a1", "spell_a1_center"}));

        if (entity_center == null) {

            return;

        }

        Map<Integer, Entity> cards = Card.getActive(player_server);
        updateCenter(player_server, entity_center);
        Card.loopTick(player_server, entity_center, cards);

        // Radius Key Control
        {

            int control = (int) NBTManager.Mob.getNumber(player_server, "spell_a1", "radius_key_control");

            if (control != 0) {

                int radius = (int) NBTManager.Mob.getNumber(player_server, "spell_a1", "radius");
                int tick = (int) NBTManager.Mob.getNumber(player_server, "spell_a1", "radius_key_control_tick");

                if (tick > 1) {

                    NBTManager.Mob.setNumber(player_server, "spell_a1", "radius_key_control_tick", tick - 1, false);

                } else {

                    if (radius >= 50) {

                        tick = 2;

                    } else if (radius >= 20) {

                        tick = 3;

                    } else if (radius >= 10) {

                        tick = 4;

                    } else {

                        tick = 5;

                    }

                    NBTManager.Mob.setNumber(player_server, "spell_a1", "radius_key_control_tick", tick, false);
                    int add = 0;
                    double pitch = 0;

                    if (control == 1) {

                        if (radius > 1) {

                            add = -1;
                            pitch = 1.5;

                        }

                    } else {

                        if (radius < MAX_RADIUS) {

                            add = 1;
                            pitch = 2;

                        }

                    }

                    if (add != 0) {

                        radius = radius + add;
                        NBTManager.Mob.setNumber(player_server, "spell_a1", "radius", radius, true);
                        GameUtils.playSound(player_server.serverLevel(), player_server.position(), pitch, 20, "minecraft:block.note_block.hat");

                    }

                }

            }

        }

    }

    public static void loopSecond (ServerPlayer player_server) {

        Empower.loopSecond(player_server);

        Entity entity_center = EntityManager.Population.getEverywhereOneStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_a1", "spell_a1_center"}));

        if (entity_center == null) {

            return;

        }

        Map<Integer, Entity> cards = Card.getActive(player_server);
        Card.loopSecond(player_server, entity_center, cards);

    }

    public static void start (ServerPlayer player_server) {

        NBTManager.Mob.setLogic(player_server, "spell_a1", "is_active", true, true);
        BlockPos pos = BlockPos.containing(EntityManager.DirectionalPos.getRayForward(player_server, 200, true).vec3());

        if (BlockManager.isPassable(player_server.serverLevel(), pos) == false || BlockManager.isPassable(player_server.serverLevel(), pos.below()) == true) {

            pos = player_server.blockPosition();

        }

        Vec3 vec3 = pos.getCenter().add(0, -0.5, 0);
        Entity entity_center = EntityManager.summonMarker(player_server.serverLevel(), vec3, "Zodiac Center", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_a1", "spell_a1_center"}), "");

        if (entity_center == null) {

            return;

        }

        Card.summonAll(player_server, entity_center);
        ParticleSpawner.createSingleBlock(player_server.serverLevel(), vec3, 0, 0, 0, 1, 10, "minecraft:instant_effect");

    }

    public static void cancel (ServerPlayer player_server) {

        NBTManager.Mob.setLogic(player_server, "spell_a1", "is_active", false, true);
        Card.removeAll(player_server);

        for (Entity scan : EntityManager.Population.getEverywhereStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_a1"}))) {

            scan.discard();

        }

    }

    public static void keyActivate (ServerPlayer player_server) {

        if (NBTManager.Mob.getLogic(player_server, "spell_a1", "is_active") == false) {

            GameUtils.playSound(player_server.serverLevel(), player_server.position(), 1.5, 20, "minecraft:block.note_block.chime");

            Core.DelayWork.createBasicServerPre(3, () -> {

                GameUtils.playSound(player_server.serverLevel(), player_server.position(), 2, 20, "minecraft:block.note_block.chime");

            });

            SpellA1FalseDivination.start(player_server);

        } else {

            GameUtils.playSound(player_server.serverLevel(), player_server.position(), 1, 20, "minecraft:block.note_block.chime");

            Core.DelayWork.createBasicServerPre(3, () -> {

                GameUtils.playSound(player_server.serverLevel(), player_server.position(), 0.5, 20, "minecraft:block.note_block.chime");

            });

            SpellA1FalseDivination.cancel(player_server);

        }

    }

    public static void keyPause (ServerPlayer player_server) {

        boolean value = NBTManager.Mob.getLogic(player_server, "spell_a1", "is_pause") == false;
        NBTManager.Mob.setLogic(player_server, "spell_a1", "is_pause", value, true);
        double pitch = 0;

        if (value == true) {

            pitch = 1.75;

        } else {

            pitch = 1.25;

        }

        GameUtils.playSound(player_server.serverLevel(), player_server.position(), pitch, 20, "minecraft:block.note_block.bell");

    }

    public static void keyRadius (ServerPlayer player_server, String type) {

        if (type.equals("stop") == true) {

            NBTManager.Mob.setNumber(player_server, "spell_a1", "radius_key_control", 0, false);
            NBTManager.Mob.setNumber(player_server, "spell_a1", "radius_key_control_tick", 0, false);

        } else if (type.equals("increase") == true) {

            NBTManager.Mob.setNumber(player_server, "spell_a1", "radius_key_control", 2, false);

        } else if (type.equals("decrease") == true) {

            NBTManager.Mob.setNumber(player_server, "spell_a1", "radius_key_control", 1, false);

        }

    }

    private static void updateCenter (ServerPlayer player_server, Entity entity_center) {

        double rotation = entity_center.getYRot();
        double add = ((1.0 - (NBTManager.Mob.getNumber(player_server, "spell_a1", "radius") / 200.0)) * 0.1) + 0.025;

        if (NBTManager.Mob.getLogic(player_server, "spell_a1", "is_reverse_rotation") == true) {

            rotation = rotation - add;

            if (rotation < 0) {

                rotation = rotation + 360;

            }

        } else {

            rotation = rotation + add;

            if (rotation >= 360) {

                rotation = rotation - 360;

            }

        }

        entity_center.setYRot((float) rotation);

    }

    public static String getZodiacNameFromNumber (int number) {

        if (number == 1) return "Aries";
        else if (number == 2)
            return "Taurus";
        else if (number == 3)
            return "Gemini";
        else if (number == 4)
            return "Cancer";
        else if (number == 5)
            return "Leo";
        else if (number == 6)
            return "Virgo";
        else if (number == 7)
            return "Libra";
        else if (number == 8)
            return "Scorpio";
        else if (number == 9)
            return "Sagittarius";
        else if (number == 10)
            return "Capricorn";
        else if (number == 11)
            return "Aquarius";
        else if (number == 12)
            return "Pisces";
        else if (number == 13)
            return "Ophiuchus";

        return "";

    }

    public static class Card {

        private static void loopTick (ServerPlayer player_server, Entity entity_center, Map<Integer, Entity> cards) {

            double radius = NBTManager.Mob.getNumber(player_server, "spell_a1", "radius");

            for (Map.Entry<Integer, Entity> entry : cards.entrySet()) {

                entity_center.setYRot(entity_center.getYRot() + (float) (360.0 / cards.size()));

                if (entity_center.getYRot() >= 360) {

                    entity_center.setYRot(entity_center.getYRot() - 360);

                }

                // When Update Radius
                {

                    if (NBTManager.Mob.getNumber(entry.getValue(), "main", "save_radius") != radius) {

                        NBTManager.Mob.setNumber(entry.getValue(), "main", "save_radius", radius, false);
                        setSize(player_server, entry.getValue());

                    }

                }

                setPosition(player_server, entity_center, entry.getValue(), entry.getKey(), cards.size());
                setPose(player_server, entity_center, entry.getValue(), entry.getKey(), cards.size());

            }

        }

        private static void loopSecond (ServerPlayer player_server, Entity entity_center, Map<Integer, Entity> cards) {

            double radius = NBTManager.Mob.getNumber(player_server, "spell_a1", "radius");
            Map<String, List<Entity>> targets = new HashMap<>();
            Entity entity_card = null;

            // Get Targets
            {

                List<Entity> list = EntityManager.Population.getAreaOnlyLiving(player_server.serverLevel(), entity_center.position(), radius, "", "", new String[]{});
                targets.put("user", new ArrayList<>());

                if (list.contains(player_server) == true) {

                    targets.get("user").add(player_server);

                }

                String dimension = GameUtils.Space.getDimensionID(player_server.serverLevel());
                String[] tag_ally = new String[]{Utils.Tag.getAlly(player_server)};
                String[] tag_enemy = new String[]{Utils.Tag.getEnemy(player_server)};
                targets.put("ally_player", EntityManager.Population.filter(list, "minecraft:player", "", tag_ally));
                targets.put("ally_non_player", EntityManager.Population.filter(list, "!minecraft:player", "", tag_ally));
                targets.put("non_ally_player", EntityManager.Population.filter(list, "minecraft:player", "", tag_enemy));
                targets.put("non_ally_non_player", EntityManager.Population.filter(list, "!minecraft:player", "", tag_enemy));
                targets.put("mark", EntityManager.Population.filter(list, "", "", new String[]{Utils.Tag.getSystemUser(player_server, "spell_a1_target_mark")}));

            }

            Set<Entity> target_all = new HashSet<>();
            Entity[] target_sort = new Entity[]{};
            boolean is_activate = false;
            boolean is_negative = false;
            String positive_negative = "";

            int capacitor_spend_per_second = 0;
            int remaining_duration = 0;
            boolean is_high_power_mode = false;

            for (int number = 1; number <= 13; number++) {

                entity_card = cards.get(number);
                is_activate = NBTManager.Mob.getLogic(player_server, "spell_a1", "is_card_activate" + number);

                // When Update Card Activate
                {

                    if (is_activate != NBTManager.Mob.getLogic(player_server, "spell_a1", "save_is_card_enable" + number)) {

                        NBTManager.Mob.setLogic(player_server, "spell_a1", "save_is_card_enable" + number, is_activate, false);

                        if (entity_card == null) {

                            if (is_activate == true) {

                                summonSpecific(player_server, entity_center, new int[]{number});

                            }

                        } else {

                            if (is_activate == false) {

                                removeSpecific(player_server, entity_card, number, radius);
                                entity_card = null;

                            }

                        }

                    }

                }

                if (entity_card == null) {

                    continue;

                }

                // Sort Targets
                {

                    target_all.clear();

                    if (number != 7 && NBTManager.Mob.getText(player_server, "spell_a1", "card_status7").isEmpty() == false && NBTManager.Mob.getLogic(player_server, "spell_a1", "is_card_negative7") == false) {

                        target_sort = new Entity[]{};

                    } else {

                        if (NBTManager.Mob.getLogic(player_server, "spell_a1", "is_card_target_user" + number) == true)
                            target_all.addAll(targets.get("user"));
                        if (NBTManager.Mob.getLogic(player_server, "spell_a1", "is_card_target_ally_player" + number) == true)
                            target_all.addAll(targets.get("ally_player"));
                        if (NBTManager.Mob.getLogic(player_server, "spell_a1", "is_card_target_ally_non_player" + number) == true)
                            target_all.addAll(targets.get("ally_non_player"));
                        if (NBTManager.Mob.getLogic(player_server, "spell_a1", "is_card_target_non_ally_player" + number) == true)
                            target_all.addAll(targets.get("non_ally_player"));
                        if (NBTManager.Mob.getLogic(player_server, "spell_a1", "is_card_target_non_ally_non_player" + number) == true)
                            target_all.addAll(targets.get("non_ally_non_player"));
                        if (NBTManager.Mob.getLogic(player_server, "spell_a1", "is_card_target_mark" + number) == true)
                            target_all.addAll(targets.get("mark"));

                        target_sort = EntityManager.Population.sort(target_all.stream().toList(), entity_center.position(), false, 0);

                    }

                }

                is_negative = NBTManager.Mob.getLogic(player_server, "spell_a1", "is_card_negative" + number) == true;

                if (is_negative == true) {

                    positive_negative = "negative";

                } else {

                    positive_negative = "positive";

                }

                is_high_power_mode = NBTManager.Mob.getLogic(player_server, "spell_a1", "is_card_high_power_mode" + number);

                if (NBTManager.Mob.getText(player_server, "spell_a1", "card_status" + number).equals("Distributing") == true) {

                    // Apply Effects
                    {

                        if (is_high_power_mode == true) {

                            capacitor_spend_per_second = 2;

                        } else {

                            capacitor_spend_per_second = 1;

                        }

                        if (player_server.serverLevel().isDay() == true) {

                            capacitor_spend_per_second = capacitor_spend_per_second * 2;

                        }

                        int capacitor = (int) NBTManager.Mob.getNumber(player_server, "spell_a1", "capacitor_" + positive_negative + number);
                        int capacitor_max = (int) NBTManager.Mob.getNumber(player_server, "spell_a1", "capacitor_" + positive_negative + number + "_max");

                        for (Entity entity : target_sort) {

                            Effect.give(player_server, number, entity, is_negative, is_high_power_mode);
                            capacitor = capacitor - capacitor_spend_per_second;
                            capacitor_max = capacitor_max - capacitor_spend_per_second;

                            if (capacitor_max <= 0) {

                                capacitor_max = 0;

                            }

                            if (capacitor <= 0) {

                                capacitor = 0;
                                break;

                            }

                        }

                        NBTManager.Mob.setNumber(player_server, "spell_a1", "capacitor_" + positive_negative + number, capacitor, true);
                        NBTManager.Mob.setNumber(player_server, "spell_a1", "capacitor_" + positive_negative + number + "_max", capacitor_max, true);

                    }

                }

                remaining_duration = 0;

                if (target_sort.length != 0) {

                    remaining_duration = (int) (NBTManager.Mob.getNumber(player_server, "spell_a1", "capacitor_" + positive_negative + number) / target_sort.length);

                    if (is_high_power_mode == true) {

                        remaining_duration = remaining_duration / 2;

                    }

                    if (player_server.serverLevel().isDay() == true) {

                        remaining_duration = remaining_duration / 2;

                    }

                }

                NBTManager.Mob.setNumber(player_server, "spell_a1", "number_of_target_detected" + number, target_sort.length, true);
                NBTManager.Mob.setNumber(player_server, "spell_a1", "remaining_duration" + number, remaining_duration, true);

            }

        }

        public static void refresh (ServerPlayer player_server) {

            removeAll(player_server);

            Entity entity_center = EntityManager.Population.getEverywhereOneStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_a1", "spell_a1_center"}));

            if (entity_center == null) {

                return;

            }

            summonAll(player_server, entity_center);

        }

        private static void summonAll (ServerPlayer player_server, Entity entity_center) {

            entity_center.setYRot((float) (Math.random() * 360));
            List<Integer> list = new ArrayList<>();

            for (int number = 1; number <= 13; number++) {

                if (NBTManager.Mob.getLogic(player_server, "spell_a1", "is_card_activate" + number) == true) {

                    list.add(number);

                }

            }

            int[] numbers = new int[list.size()];

            for (int loop = 0; loop < list.size(); loop++) {

                numbers[loop] = list.get(loop);

            }

            summonSpecific(player_server, entity_center, numbers);

        }

        private static void summonSpecific (ServerPlayer player_server, Entity entity_center, int[] numbers) {

            double radius = NBTManager.Mob.getNumber(player_server, "spell_a1", "radius");
            double height = 0;

            if (radius <= NBTManager.Mob.getNumber(player_server, "spell_a1", "radius_touch_ground")) {

                height = 0.075;

            } else {

                height = radius;

            }

            Vec3 vec3 = entity_center.position().add(0, height, 0);

            for (int number : numbers) {

                entity_center.setYRot((float) (entity_center.getYRot() + (360.0 / numbers.length)));
                DisplayManager.summonItem(player_server.serverLevel(), vec3, (int) (entity_center.getYRot() + 180), 90, 0, 5, true, "Zodiac Card " + number, Utils.Tag.convertSystemUser(player_server, new String[]{"spell_a1", "spell_a1_card", "spell_a1_card" + number}), "tanscomplexmagic:spell_a_1_card_" + number);

                if (entity_center.getYRot() >= 360) {

                    entity_center.setYRot(entity_center.getYRot() - 360);

                }

            }

            ParticleSpawner.createSingleBlock(player_server.serverLevel(), vec3, 0, 0, 0, 0, 1, "minecraft:flash");
            GameUtils.playSound(player_server.serverLevel(), vec3, 0, radius * 5, "minecraft:entity.evoker.prepare_summon");
            GameUtils.playSound(player_server.serverLevel(), vec3, 0, radius * 20, "minecraft:block.enchantment_table.use");

        }

        private static void removeAll (ServerPlayer player_server) {

            double radius = NBTManager.Mob.getNumber(player_server, "spell_a1", "radius");

            Map<Integer, Entity> cards = getActive(player_server);
            Entity entity_card = null;

            for (int number = 1; number <= 13; number++) {

                entity_card = cards.get(number);

                if (entity_card == null) {

                    continue;

                }

                removeSpecific(player_server, entity_card, number, radius);

            }

        }

        private static void removeSpecific (ServerPlayer player_server, Entity entity_card, int card_number, double radius) {

            NBTManager.Mob.setText(player_server, "spell_a1", "card_status" + card_number, "", true);
            NBTManager.Mob.setNumber(player_server, "spell_a1", "number_of_target_detected" + card_number, 0, true);
            NBTManager.Mob.setNumber(player_server, "spell_a1", "remaining_duration" + card_number, 0, true);

            ParticleSpawner.createSingleEntity(player_server.serverLevel(), entity_card, 0, 0, 0, 0, 0, 0, 0, 1, "minecraft:flash");
            GameUtils.playSound(player_server.serverLevel(), entity_card.position(), 0, radius * 4, "minecraft:entity.evoker.cast_spell");
            entity_card.discard();

        }

        private static void setPosition (ServerPlayer player_server, Entity entity_center, Entity entity_card, int card_number, int card_count) {

            String status = NBTManager.Mob.getText(player_server, "spell_a1", "card_status" + card_number);
            boolean is_rest = status.isEmpty() == true;
            double radius = NBTManager.Mob.getNumber(player_server, "spell_a1", "radius");
            double height = 0;
            double far = 0;

            if (radius <= NBTManager.Mob.getNumber(player_server, "spell_a1", "radius_touch_ground")) {

                if (is_rest == true) {

                    height = 0.075;

                } else {

                    height = radius / 3.0;

                }

            } else {

                if (is_rest == true) {

                    height = radius;

                } else {

                    height = radius - (radius / 3.0);

                }

            }

            if (card_count > 1) {

                if (status.equals("Distributing") == true) {

                    far = radius;

                } else {

                    far = radius * 1.25;

                }

            }

            entity_card.setPos(EntityManager.DirectionalPos.getOffset(entity_center, 0, height, far));

        }

        private static void setPose (ServerPlayer player_server, Entity entity_center, Entity entity_card, int card_number, int card_count) {

            int degree_set = getPoseDegree(player_server, card_number);

            if (entity_card.getXRot() != degree_set) {

                // Flipping
                {

                    double radius = NBTManager.Mob.getNumber(player_server, "spell_a1", "radius");
                    boolean is_high_power_mode = NBTManager.Mob.getLogic(player_server, "spell_a1", "is_card_high_power_mode" + card_number);

                    if (NBTManager.Mob.getText(player_server, "spell_a1", "card_status" + card_number).equals("Flipping") == false) {

                        whenStartFlip(player_server, entity_card, card_number, radius, degree_set == 90);

                    }

                    // Add Degree
                    {

                        double degree = 1.0 - (radius / 200.0);
                        degree = (degree * 0.5) + 0.5;

                        if (is_high_power_mode == true) {

                            degree = degree * 0.75;

                        }

                        if (entity_card.getXRot() > degree_set && entity_card.getXRot() - (float) degree > degree_set) {

                            entity_card.setXRot(entity_card.getXRot() - (float) degree);

                        } else if (entity_card.getXRot() < degree_set && entity_card.getXRot() + (float) degree < degree_set) {

                            entity_card.setXRot(entity_card.getXRot() + (float) degree);

                        } else {

                            entity_card.setXRot((float) degree_set);

                        }

                    }

                    // Gear Sound
                    {

                        int tick = (int) NBTManager.Mob.getNumber(entity_card, "", "gear_sound_tick");

                        if (tick > 1) {

                            NBTManager.Mob.setNumber(entity_card, "", "gear_sound_tick", tick - 1, false);

                        } else {

                            double value = Math.floor(radius / 20) + 7;

                            if (is_high_power_mode == true) {

                                value = value * 1.25;

                            }

                            NBTManager.Mob.setNumber(entity_card, "", "gear_sound_tick", value, false);
                            GameUtils.playSound(player_server.serverLevel(), entity_card.position(), 0, radius * 4.0, "minecraft:block.wooden_door.open");

                        }

                    }

                    if (entity_card.getXRot() == degree_set || entity_card.getXRot() == -180) {

                        whenFinishFlip(player_server, entity_card, card_number, radius, degree_set == 90);

                    }

                }

            }

            if (card_count == 1) {

                if (NBTManager.Mob.getLogic(player_server, "spell_a1", "is_reverse_rotation") == true) {

                    entity_card.setYRot((float) (entity_card.getYRot() + 0.7));

                } else {

                    entity_card.setYRot((float) (entity_card.getYRot() - 0.7));

                }

            } else {

                float rotX_save = entity_card.getXRot();
                entity_card.lookAt(EntityAnchorArgument.Anchor.FEET, entity_center.position());
                entity_card.setXRot(rotX_save);

            }

        }

        private static int getPoseDegree (ServerPlayer player_server, int card_number) {

            if (NBTManager.Mob.getLogic(player_server, "spell_a1", "is_pause") == true) {

                return 90;

            }

            if (NBTManager.Mob.getLogic(player_server, "spell_a1", "is_card_activate_effect" + card_number) == false) {

                return 90;

            }

            boolean is_negative = NBTManager.Mob.getLogic(player_server, "spell_a1", "is_card_negative" + card_number);
            String positive_negative = "";

            if (is_negative == true) {

                positive_negative = "negative";

            } else {

                positive_negative = "positive";

            }

            if (NBTManager.Mob.getNumber(player_server, "spell_a1", "capacitor_" + positive_negative + card_number) == 0) {

                return 90;

            }

            if (is_negative == true) {

                return -180;

            } else {

                return 0;

            }

        }

        private static void setSize (ServerPlayer player_server, Entity entity_card) {

            double scale = NBTManager.Mob.getNumber(player_server, "spell_a1", "radius") / 5.0;
            DisplayManager.setItemScale(entity_card, scale);

        }

        private static Map<Integer, Entity> getActive (ServerPlayer player_server) {

            Map<Integer, Entity> map = new HashMap<>();
            Entity entity = null;

            for (int number = 1; number <= 13; number++) {

                entity = EntityManager.Population.getEverywhereOneStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_a1_card" + number}));

                if (entity == null) {

                    continue;

                }

                map.put(number, entity);

            }

            return map;

        }

        private static void whenStartFlip (ServerPlayer player_server, Entity entity_card, int card_number, double radius, boolean is_rest) {

            NBTManager.Mob.setText(player_server, "spell_a1", "card_status" + card_number, "Flipping", true);
            GameUtils.playSound(player_server.serverLevel(), entity_card.position(), (Math.random() * 0.5) + 0.5, radius * 4.0, "minecraft:block.ender_chest.open");

            if (is_rest == true) {

                return;

            }

        }

        private static void whenFinishFlip (ServerPlayer player_server, Entity entity_card, int card_number, double radius, boolean is_rest) {

            GameUtils.playSound(player_server.serverLevel(), entity_card.position(), 0, radius * 4.0, "minecraft:block.iron_door.open");

            if (is_rest == true) {

                NBTManager.Mob.setText(player_server, "spell_a1", "card_status" + card_number, "", true);

            } else {

                NBTManager.Mob.setText(player_server, "spell_a1", "card_status" + card_number, "Distributing", true);

            }

        }

    }

    private static class Effect {

        private static void give (ServerPlayer player_server, int card_number, Entity entity, boolean is_negative, boolean is_high_power_mod) {

            if (card_number == 1) give1(player_server, entity, is_negative, is_high_power_mod);
            if (card_number == 2) give2(player_server, entity, is_negative, is_high_power_mod);
            if (card_number == 3) give3(player_server, entity, is_negative, is_high_power_mod);
            if (card_number == 4) give4(player_server, entity, is_negative, is_high_power_mod);
            if (card_number == 5) give5(player_server, entity, is_negative, is_high_power_mod);
            if (card_number == 6) give6(player_server, entity, is_negative, is_high_power_mod);
            if (card_number == 7) give7(player_server, entity, is_negative, is_high_power_mod);
            if (card_number == 8) give8(player_server, entity, is_negative, is_high_power_mod);
            if (card_number == 9) give9(player_server, entity, is_negative, is_high_power_mod);
            if (card_number == 10) give10(player_server, entity, is_negative, is_high_power_mod);
            if (card_number == 11) give11(player_server, entity, is_negative, is_high_power_mod);
            if (card_number == 12) give12(player_server, entity, is_negative, is_high_power_mod);
            if (card_number == 13) give13(player_server, entity, is_negative, is_high_power_mod);

        }

        private static void give1 (ServerPlayer player_server, Entity entity, boolean is_negative, boolean is_high_power_mode) {

            if (is_negative == false) {

                if (EffectManager.hasDuration(entity, "minecraft:night_vision", 240) == false) {

                    if (EffectManager.has(entity, "minecraft:night_vision") == false) {

                        EffectManager.giveBasic(entity, "minecraft:blindness", 0, 20);
                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0.75, 20, "minecraft:entity.goat.ambient");
                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0.75, 20, "minecraft:block.beacon.power_select");
                        ParticleSpawner.createSingleBlock((ServerLevel) entity.level(), entity.getEyePosition(), 1, 1, 1, 0, 10, "minecraft:end_rod");

                    }

                    EffectManager.giveBasic(entity, "minecraft:night_vision", 1, 240);

                    if (is_high_power_mode == false) {

                        EffectManager.giveBasic(entity, "minecraft:darkness", 1, 20);

                    }

                }

            } else {

                if (EffectManager.hasDuration(entity, "minecraft:darkness", 60) == false) {

                    if (EffectManager.has(entity, "minecraft:darkness") == false) {

                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:entity.allay.death");
                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 1.25, 20, "minecraft:entity.illusioner.cast_spell");

                    }

                    if (Math.random() < 0.25) GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:entity.goat.ambient");
                    if (Math.random() < 0.1) GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:ambient.cave");

                    ParticleSpawner.createContinuousEntityBasic(20, 1.0, (ServerLevel) entity.level(), entity, 0, 0, 0, 1, 1, 1, 0, 5, "minecraft:campfire_cosy_smoke");
                    EffectManager.giveBasic(entity, "minecraft:darkness", 1, 60);

                    double chance = 0;

                    if (is_high_power_mode == true) {

                        chance = 1.0;

                    } else {

                        chance = 0.25;

                    }

                    if (Math.random() < chance) {

                        EntityManager.clearTarget(entity);
                        EntityManager.go(entity, entity.position().add(20.0 - (Math.random() * 40.0), 20.0 - (Math.random() * 40.0), 20.0 - (Math.random() * 40.0)), 1.5);

                    }

                }

            }

        }

        private static void give2 (ServerPlayer player_server, Entity entity, boolean is_negative, boolean is_high_power_mode) {

            if (is_negative == false) {

                if (EffectManager.hasDuration(entity, "minecraft:resistance", 40) == false) {

                    if (EffectManager.has(entity, "minecraft:resistance") == false) {

                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:entity.zombie_horse.ambient");
                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:block.amethyst_block.resonate");
                        ParticleSpawner.createSingleBlock((ServerLevel) entity.level(), entity.getEyePosition(), 1, 1, 1, 0, 3, "minecraft:heart");

                    }

                    int level = 0;

                    if (is_high_power_mode == true) {

                        level = 5;

                    } else {

                        level = 2;

                    }

                    EffectManager.giveBasic(entity, "minecraft:resistance", level, 40);

                }

            } else {

                if (EffectManager.hasDuration(entity, "minecraft:nausea", 100) == false) {

                    if (EffectManager.has(entity, "minecraft:nausea") == false) {

                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:entity.ravager.death");

                    }

                    EffectManager.giveBasic(entity, "minecraft:nausea", 1, 100);
                    GameUtils.spawnParticleBasic((ServerLevel) entity.level(), entity.getEyePosition(), 1, 1, 1, 0, 3, "minecraft:falling_water");

                    if (Math.random() < 0.5) {

                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), (Math.random() * 0.25) + 0.5, 20, "minecraft:entity.ghast.ambient");

                    }

                    if (Math.random() < 0.25) {

                        if (is_high_power_mode == true) {

                            GameUtils.playSound((ServerLevel) entity.level(), entity.position(), (Math.random() * 1.5) + 0.5, 20, "minecraft:ambient.cave");
                            EntityManager.go(entity, entity.position().add(20.0 - (Math.random() * 40.0), 20.0 - (Math.random() * 40.0), 20.0 - (Math.random() * 40.0)), 0.25);
                            EntityManager.clearTarget(entity);

                        }

                    }

                }

            }

        }

        private static void give3 (ServerPlayer player_server, Entity entity, boolean is_negative, boolean is_high_power_mode) {

            if (is_negative == false) {

                if (EffectManager.hasDuration(entity, "minecraft:haste", 40) == false) {

                    if (EffectManager.has(entity, "minecraft:haste") == false) {

                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:entity.allay.ambient_with_item");
                        ParticleSpawner.createSingleBlock((ServerLevel) entity.level(), entity.getEyePosition(), 1, 1, 1, 0, 5, "minecraft:glow");
                        ParticleSpawner.createSingleBlock((ServerLevel) entity.level(), entity.getEyePosition(), 0, 0, 0, 2, 5, "minecraft:portal");

                    }

                    int level = 0;

                    if (is_high_power_mode == true) {

                        level = 30;

                    } else {

                        level = 10;

                    }

                    EffectManager.giveBasic(entity, "minecraft:haste", level, 40);

                }

            } else {

                if (EffectManager.hasDuration(entity, "minecraft:mining_fatigue", 40) == false) {

                    if (EffectManager.has(entity, "minecraft:mining_fatigue") == false) {

                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:entity.allay.ambient_without_item");
                        ParticleSpawner.createSingleBlock((ServerLevel) entity.level(), entity.getEyePosition(), 1, 1, 1, 0, 5, "minecraft:glow");
                        ParticleSpawner.createSingleBlock((ServerLevel) entity.level(), entity.getEyePosition(), 1, 1, 1, 0.1, 5, "minecraft:reverse_portal");

                    }

                    int level = 0;

                    if (is_high_power_mode == true) {

                        level = 5;

                    } else {

                        level = 2;

                    }

                    EffectManager.giveBasic(entity, "minecraft:mining_fatigue", level, 40);

                }

            }

        }

        private static void give4 (ServerPlayer player_server, Entity entity, boolean is_negative, boolean is_high_power_mode) {

            if (is_negative == false) {

                if (EffectManager.hasDuration(entity, "minecraft:luck", 40) == false) {

                    if (EffectManager.has(entity, "minecraft:luck") == false) {

                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:entity.stray.step");
                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:block.beacon.power_select");
                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 1, 20, "minecraft:block.beacon.power_select");
                        ParticleSpawner.createSingleBlock((ServerLevel) entity.level(), entity.getEyePosition(), 1, 1, 1, 0, 20, "minecraft:happy_villager");

                    }

                    int level = 0;
                    double event_chance = 0;

                    if (is_high_power_mode == true) {

                        level = 100;
                        event_chance = 0.25;

                    } else {

                        level = 50;
                        event_chance = 1.0;

                    }

                    EffectManager.giveBasic(entity, "minecraft:luck", level, 40);

                    // Animal Attraction
                    {

                        if (Math.random() < event_chance) {

                            if (entity instanceof ServerPlayer == true) {

                                for (Entity scan : EntityManager.Population.getAreaAny((ServerLevel) entity.level(), entity.position(), 100, "", "", new String[]{})) {

                                    if (Math.random() >= 0.5) {

                                        continue;

                                    }

                                    if (scan instanceof Animal == true) {

                                        if (EntityManager.getTarget(scan) != null) {

                                            continue;

                                        }

                                        EntityManager.go(scan, entity.position().add(10.0 - (Math.random() * 20.0), 10.0 - (Math.random() * 20.0), 10.0 - (Math.random() * 20.0)), 0.75);

                                    }

                                }

                            }

                        }

                    }

                    // Enemy Repulsion
                    {

                        if (Math.random() < event_chance) {

                            if (entity instanceof ServerPlayer == true) {

                                for (Entity scan : EntityManager.Population.getAreaAny((ServerLevel) entity.level(), entity.position(), 100, "", "", new String[]{})) {

                                    if (Math.random() >= 0.5) {

                                        continue;

                                    }

                                    if (scan instanceof Enemy == true) {

                                        if (EntityManager.getTarget(scan) != null) {

                                            continue;

                                        }

                                        EntityManager.go(scan, EntityManager.DirectionalPos.getLookThenOffset(scan, entity.position(), 0, 0, -10), 0.75);

                                    }

                                }

                            }

                        }

                    }

                }

            } else {

                if (EffectManager.hasDuration(entity, "minecraft:unluck", 40) == false) {

                    if (EffectManager.has(entity, "minecraft:unluck") == false) {

                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:entity.stray.hurt");
                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:block.beacon.power_select");
                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 1, 20, "minecraft:block.beacon.power_select");
                        ParticleSpawner.createSingleBlock((ServerLevel) entity.level(), entity.getEyePosition(), 1, 1, 1, 0, 20, "minecraft:happy_villager");

                    }

                    int level = 0;
                    double event_chance = 0;

                    if (is_high_power_mode == true) {

                        level = 100;
                        event_chance = 0.25;

                    } else {

                        level = 50;
                        event_chance = 0.1;

                    }

                    EffectManager.giveBasic(entity, "minecraft:unluck", level, 40);

                    // Animal Repulsion
                    {

                        if (Math.random() < event_chance) {

                            if (entity instanceof ServerPlayer == true) {

                                for (Entity scan : EntityManager.Population.getAreaAny((ServerLevel) entity.level(), entity.position(), 100, "", "", new String[]{})) {

                                    if (Math.random() >= 0.5) {

                                        continue;

                                    }

                                    if (scan instanceof Animal == true) {

                                        if (EntityManager.getTarget(scan) != null) {

                                            continue;

                                        }

                                        EntityManager.go(scan, EntityManager.DirectionalPos.getLookThenOffset(scan, entity.position(), 0, 0, -10), 0.75);

                                    }

                                }

                            }

                        }

                    }

                    // Enemy Attraction
                    {

                        if (Math.random() < event_chance) {

                            if (entity instanceof ServerPlayer == true) {

                                for (Entity scan : EntityManager.Population.getAreaAny((ServerLevel) entity.level(), entity.position(), 100, "", "", new String[]{})) {

                                    if (Math.random() >= 0.5) {

                                        continue;

                                    }

                                    if (scan instanceof Enemy == true) {

                                        if (EntityManager.getTarget(scan) != null) {

                                            continue;

                                        }

                                        EntityManager.go(scan, entity.position().add(10.0 - (Math.random() * 20.0), 10.0 - (Math.random() * 20.0), 10.0 - (Math.random() * 20.0)), 0.75);

                                    }

                                }

                            }

                        }

                    }

                    // Lightning
                    {

                        if (Math.random() < event_chance) {

                            if (entity.level().isRainingAt(entity.blockPosition()) == true) {

                                EntityManager.summonBasic((ServerLevel) entity.level(), entity.position(), "minecraft:lightning_bolt", "Lightning Bolt", new String[]{}, "");

                            }

                        }

                    }

                }

            }

        }

        private static void give5 (ServerPlayer player_server, Entity entity, boolean is_negative, boolean is_high_power_mode) {

            if (is_negative == false) {

                if (EffectManager.hasDuration(entity, "minecraft:hero_of_the_village", 40) == false) {

                    if (EffectManager.has(entity, "minecraft:hero_of_the_village") == false) {

                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:entity.warden.roar");
                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:block.beacon.power_select");
                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:entity.player.levelup");
                        ParticleSpawner.createSingleBlock((ServerLevel) entity.level(), entity.getEyePosition(), 1, 1, 1, 0, 20, "minecraft:dripping_honey");
                        ParticleSpawner.createSingleBlock((ServerLevel) entity.level(), entity.getEyePosition(), 1, 1, 1, 0, 20, "minecraft:happy_villager");

                    }

                    int level = 0;

                    if (is_high_power_mode == true) {

                        level = 5;

                    } else {

                        level = 2;

                    }

                    EffectManager.giveBasic(entity, "minecraft:hero_of_the_village", level, 40);

                }

            } else {

                if (EffectManager.hasDuration(entity, "minecraft:hunger", 40) == false) {

                    if (EffectManager.has(entity, "minecraft:hunger") == false) {

                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:entity.warden.roar");
                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:block.beacon.power_select");
                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0.75, 20, "minecraft:entity.evoker.prepare_attack");
                        ParticleSpawner.createSingleBlock((ServerLevel) entity.level(), entity.getEyePosition(), 1, 1, 1, 0, 20, "minecraft:dripping_honey");
                        ParticleSpawner.createSingleBlock((ServerLevel) entity.level(), entity.getEyePosition(), 1, 1, 1, 0, 20, "minecraft:squid_ink");

                    }

                    int level = 0;
                    double event_chance = 0;

                    if (is_high_power_mode == true) {

                        level = 5;
                        event_chance = 1.0;

                    } else {

                        level = 2;
                        event_chance = 0.5;

                    }

                    EffectManager.giveBasic(entity, "minecraft:hunger", level, 40);

                    // Mob Repulsion
                    {

                        if (Math.random() < event_chance) {

                            if (entity instanceof ServerPlayer == true) {

                                for (Entity scan : EntityManager.Population.getAreaOnlyLiving((ServerLevel) entity.level(), entity.position(), 20, "", "", new String[]{})) {

                                    EntityManager.clearTarget(scan);
                                    EntityManager.go(scan, EntityManager.DirectionalPos.getLookThenOffset(scan, entity.position(), 0, 0, -20), 1.5);

                                }

                            }

                        }

                    }

                }

            }

        }

        private static void give6 (ServerPlayer player_server, Entity entity, boolean is_negative, boolean is_high_power_mode) {

            if (is_negative == false) {

                if (EffectManager.hasDuration(entity, "minecraft:invisibility", 40) == false) {

                    if (EffectManager.has(entity, "minecraft:invisibility") == false) {

                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0.75, 20, "minecraft:entity.illusioner.mirror_move");
                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0.75, 20, "minecraft:block.enchantment_table.use");
                        ParticleSpawner.createSingleBlock((ServerLevel) entity.level(), entity.getEyePosition(), 1, 1, 1, 0, 20, "minecraft:campfire_signal_smoke");

                    }

                    EffectManager.giveBasic(entity, "minecraft:invisibility", 1, 40);

                    if (is_high_power_mode == true) {

                        // Mob Blind
                        {

                            for (Entity scan : EntityManager.Population.getAreaOnlyLiving((ServerLevel) entity.level(), entity.position(), 20, "", "", new String[]{})) {

                                if (EntityManager.getTarget(scan) == entity) {

                                    EntityManager.clearTarget(scan);

                                }

                            }

                        }

                    }

                }

            } else {

                if (EffectManager.hasDuration(entity, "minecraft:glowing", 40) == false) {

                    if (EffectManager.has(entity, "minecraft:glowing") == false) {

                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 2, 20, "minecraft:block.amethyst_block.fall");

                    }

                    double chance = 0;

                    if (is_high_power_mode == true) {

                        chance = 1.0;

                    } else {

                        chance = 0.25;

                    }

                    if (Math.random() < chance) {

                        EffectManager.giveBasic(entity, "minecraft:glowing", 1, 40);
                        GameUtils.spawnParticleBasic((ServerLevel) entity.level(), entity.position().add(0, 1, 0), 1, 1, 1, 0, 1, "minecraft:firework");

                    }

                }

            }

        }

        private static void give7 (ServerPlayer player_server, Entity entity, boolean is_negative, boolean is_high_power_mode) {

            if (is_negative == false) {

                if (is_high_power_mode == false) {

                    int delay = (int) NBTManager.Mob.getNumber(entity, "spell_a1", "libra_cleanse_delay");

                    if (delay > 1) {

                        NBTManager.Mob.setNumber(entity, "spell_a1", "libra_cleanse_delay", delay - 1, false);
                        return;

                    }

                }

                if (EffectManager.clearAll(entity) == true) {

                    if (is_high_power_mode == false) {

                        NBTManager.Mob.setNumber(entity, "spell_a1", "libra_cleanse_delay", 10, false);

                    }

                    GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:block.enchantment_table.use");
                    GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0.75, 20, "minecraft:block.beacon.power_select");
                    GameUtils.spawnParticleBasic((ServerLevel) entity.level(), entity.position().add(0, 1, 0), 1, 1, 1, 0.1, 20, "minecraft:end_rod");

                }

            } else {

                if (player_server != entity) {

                    int level = 0;

                    if (is_high_power_mode == false) {

                        level = 1;

                    }

                    for (Object object_instance : EffectManager.getActive(player_server)) {

                        object_instance = EffectManager.modify(object_instance, level, 30);
                        EffectManager.giveAdvance(entity, object_instance);

                    }

                }

                GameUtils.playSound((ServerLevel) entity.level(), entity.position(), Math.random() + 1.0, 20, "minecraft:block.beacon.ambient");

            }

        }

        private static void give8 (ServerPlayer player_server, Entity entity, boolean is_negative, boolean is_high_power_mode) {

            if (is_negative == false) {

                if (EffectManager.hasDuration(entity, "minecraft:fire_resistance", 40) == false) {

                    if (EffectManager.has(entity, "minecraft:fire_resistance") == false) {

                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0.75, 20, "minecraft:entity.silverfish.ambient");
                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:entity.illusioner.prepare_blindness");
                        ParticleSpawner.createSingleBlock((ServerLevel) entity.level(), entity.getEyePosition(), 1, 1, 1, 0, 20, "minecraft:flame");

                    }

                    EffectManager.giveBasic(entity, "minecraft:fire_resistance", 1, 40);

                    if (is_high_power_mode == true) {

                        // Fire Skin
                        {

                            for (Entity scan : EntityManager.Population.getAreaOnlyLiving((ServerLevel) entity.level(), entity.position(), 10, "", "", new String[]{})) {

                                if (EntityManager.getTarget(scan) == entity) {

                                    scan.setRemainingFireTicks(20);
                                    EntityManager.damage(scan, player_server, 0);
                                    GameUtils.playSound((ServerLevel) entity.level(), scan.position(), 0, 20, "minecraft:entity.skeleton_horse.ambient");
                                    GameUtils.playSound((ServerLevel) entity.level(), scan.position(), 1, 20, "minecraft:entity.blaze.burn");
                                    GameUtils.spawnParticleBasic((ServerLevel) entity.level(), scan.position().add(0, 1, 0), 1, 1, 1, 0, 20, "minecraft:large_smoke");

                                }

                            }

                        }

                    }

                }

            } else {

                GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:entity.skeleton_horse.ambient");
                GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 1, 20, "minecraft:entity.blaze.burn");
                GameUtils.spawnParticleBasic((ServerLevel) entity.level(), entity.position().add(0, 1, 0), 1, 1, 1, 0, 20, "minecraft:large_smoke");

                double chance = 0;

                if (is_high_power_mode == true) {

                    chance = 1.0;

                } else {

                    chance = 0.5;

                }

                if (Math.random() < chance) {

                    entity.setRemainingFireTicks(20);
                    EntityManager.damage(entity, player_server, 0);

                }

            }

        }

        private static void give9 (ServerPlayer player_server, Entity entity, boolean is_negative, boolean is_high_power_mode) {

            if (is_negative == false) {

                if (entity.isSprinting() == false) {

                    return;

                }

                if (EffectManager.hasDuration(entity, "minecraft:speed", 40) == false) {

                    if (EffectManager.has(entity, "minecraft:speed") == false) {

                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 1.5, 20, "minecraft:item.trident.thunder");
                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 2, 20, "minecraft:item.trident.thunder");
                        ParticleSpawner.createSingleBlock((ServerLevel) entity.level(), entity.getEyePosition(), 1, 1, 1, 0.1, 20, "minecraft:reverse_portal");

                    }

                    int level_speed = 0;
                    int level_jump = 0;

                    if (is_high_power_mode == true) {

                        level_speed = 10;
                        level_jump = 3;

                    } else {

                        level_speed = 5;
                        level_jump = 1;

                    }

                    EffectManager.giveBasic(entity, "minecraft:speed", level_speed, 40);
                    EffectManager.giveBasic(entity, "minecraft:jump_boost", level_jump, 40);

                }

            } else {

                if (EffectManager.hasDuration(entity, "minecraft:slowness", 40) == false) {

                    int level = 0;

                    if (is_high_power_mode == true) {

                        level = 5;

                    } else {

                        level = 3;

                    }

                    EffectManager.giveBasic(entity, "minecraft:slowness", level, 40);
                    GameUtils.spawnParticleBasic((ServerLevel) entity.level(), entity.position().add(0, 1, 0), 1, 1, 1, 0.1, 1, "minecraft:reverse_portal");

                    if (Math.random() < 0.25) {

                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:ambient.crimson_forest.mood");

                    }

                }

            }

        }

        private static void give10 (ServerPlayer player_server, Entity entity, boolean is_negative, boolean is_high_power_mode) {

            if (is_negative == false) {

                if (EffectManager.hasDuration(entity, "minecraft:strength", 40) == false) {

                    if (EffectManager.has(entity, "minecraft:strength") == false) {

                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:entity.player.breath");
                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:block.enchantment_table.use");
                        ParticleSpawner.createSingleBlock((ServerLevel) entity.level(), entity.getEyePosition(), 1, 1, 1, 1, 20, "minecraft:enchant");

                    }

                    int level = 0;

                    if (is_high_power_mode == true) {

                        level = 3;

                    } else {

                        level = 1;

                    }

                    EffectManager.giveBasic(entity, "minecraft:strength", level, 40);

                }

            } else {

                if (EffectManager.hasDuration(entity, "minecraft:weakness", 40) == false) {

                    if (EffectManager.has(entity, "minecraft:weakness") == false) {

                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:entity.wither.ambient");
                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:block.beacon.power_select");
                        ParticleSpawner.createSingleBlock((ServerLevel) entity.level(), entity.getEyePosition(), 1, 1, 1, 1, 20, "minecraft:enchant");

                    }

                    int level = 0;

                    if (is_high_power_mode == true) {

                        level = 3;

                    } else {

                        level = 1;

                    }

                    EffectManager.giveBasic(entity, "minecraft:weakness", level, 40);

                }

            }

        }

        private static void give11 (ServerPlayer player_server, Entity entity, boolean is_negative, boolean is_high_power_mode) {

            if (is_negative == false) {

                if (EffectManager.hasDuration(entity, "minecraft:slow_falling", 40) == false) {

                    if (EffectManager.has(entity, "minecraft:slow_falling") == false) {

                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:entity.allay.ambient_with_item");
                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:ambient.cave");
                        ParticleSpawner.createSingleBlock((ServerLevel) entity.level(), entity.getEyePosition(), 1, 1, 1, 0.1, 20, "minecraft:cloud");

                    }

                    EffectManager.giveBasic(entity, "minecraft:slow_falling", 1, 40);
                    GameUtils.spawnParticleBasic((ServerLevel) entity.level(), entity.position().add(0, 1, 0), 1, 1, 1, 0, 5, "minecraft:instant_effect");

                    if (is_high_power_mode == true) {

                        if (entity.isShiftKeyDown() == true) {

                            EffectManager.giveBasic(entity, "minecraft:levitation", 20, 10);
                            GameUtils.playSound((ServerLevel) entity.level(), entity.position(), (Math.random() * 0.5) + 0.5, 20, "minecraft:entity.ender_dragon.flap");
                            GameUtils.spawnParticleBasic((ServerLevel) entity.level(), entity.position().add(0, 1, 0), 1, 1, 1, 0.1, 20, "minecraft:cloud");

                        }

                    }

                }

            } else {

                if (EffectManager.hasDuration(entity, "minecraft:levitation", 40) == false) {

                    if (EffectManager.has(entity, "minecraft:levitation") == false) {

                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:entity.allay.ambient_without_item");
                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:ambient.cave");
                        ParticleSpawner.createSingleBlock((ServerLevel) entity.level(), entity.getEyePosition(), 1, 1, 1, 0.1, 20, "minecraft:cloud");

                    }

                    int level = 0;

                    if (is_high_power_mode == true) {

                        level = 30;

                    } else {

                        level = 10;

                    }

                    EffectManager.giveBasic(entity, "minecraft:levitation", level, 25);
                    GameUtils.spawnParticleBasic((ServerLevel) entity.level(), entity.position().add(0, 1, 0), 1, 1, 1, 0, 5, "minecraft:instant_effect");

                    if (Math.random() < 0.25) {

                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 2, 20, "minecraft:ambient.warped_forest.mood");

                    }

                }

            }

        }

        private static void give12 (ServerPlayer player_server, Entity entity, boolean is_negative, boolean is_high_power_mode) {

            if (is_negative == false) {

                if (entity.isUnderWater() == false) {

                    return;

                }

                if (EffectManager.hasDuration(entity, "minecraft:water_breathing", 40) == false) {

                    if (EffectManager.has(entity, "minecraft:water_breathing") == false) {

                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:entity.dolphin.play");
                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:entity.allay.ambient_with_item");
                        ParticleSpawner.createSingleBlock((ServerLevel) entity.level(), entity.getEyePosition(), 1, 1, 1, 0, 20, "minecraft:glow");

                    }

                    EffectManager.giveBasic(entity, "minecraft:water_breathing", 1, 40);
                    GameUtils.spawnParticleBasic((ServerLevel) entity.level(), entity.position().add(0, 1, 0), 1, 1, 1, 0, 5, "minecraft:bubble_column_up");

                    if (is_high_power_mode == true) {

                        EffectManager.giveBasic(entity, "minecraft:dolphins_grace", 1, 40);

                    }

                }

            } else {

                if (entity.isUnderWater() == false) {

                    return;

                }

                if (EffectManager.hasDuration(entity, "minecraft:blindness", 40) == false) {

                    if (EffectManager.has(entity, "minecraft:blindness") == false) {

                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), (Math.random() * 0.5) + 0.5, 20, "minecraft:entity.player.breath");
                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 0, 20, "minecraft:entity.guardian.death");

                    }

                    EffectManager.giveBasic(entity, "minecraft:blindness", 1, 40);
                    EntityManager.damage(entity, player_server, 1);
                    GameUtils.spawnParticleBasic((ServerLevel) entity.level(), entity.position().add(0, 1, 0), 1, 1, 1, 0, 5, "minecraft:squid_ink");
                    GameUtils.spawnParticleBasic((ServerLevel) entity.level(), entity.position().add(0, 1, 0), 1, 1, 1, 0, 5, "minecraft:bubble_column_up");

                    if (Math.random() < 0.5) {

                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), (Math.random() * 0.5) + 0.5, 20, "minecraft:entity.elder_guardian.ambient");

                    }

                    if (Math.random() < 0.25) {

                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), 1.5, 20, "minecraft:ambient.underwater.loop.additions.ultra_rare");

                    }

                }

            }

        }

        private static void give13 (ServerPlayer player_server, Entity entity, boolean is_negative, boolean is_high_power_mode) {

            if (is_negative == false) {

                GameUtils.spawnParticleBasic((ServerLevel) entity.level(), entity.position().add(0, 1, 0), 1, 1, 1, 0, 1, "minecraft:soul_fire_flame");

                int delay = (int) NBTManager.Mob.getNumber(entity, "spell_a1", "ophiuchus_heal_delay");

                if (delay > 1) {

                    NBTManager.Mob.setNumber(entity, "spell_a1", "ophiuchus_heal_delay", delay - 1, false);
                    return;

                } else {

                    NBTManager.Mob.setNumber(entity, "spell_a1", "ophiuchus_heal_delay", 5, false);

                }

                if (is_high_power_mode == false) {

                    EffectManager.giveBasic(entity, "minecraft:regeneration", 3, 20);

                    if (Math.random() < 0.5) {

                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), (Math.random() * 1.5) + 0.5, 20, "minecraft:block.amethyst_block.chime");

                    }

                } else {

                    EffectManager.giveBasic(entity, "minecraft:instant_health", 1, 1);
                    GameUtils.playSound((ServerLevel) entity.level(), entity.position(), (Math.random() * 1.5) + 0.5, 20, "minecraft:block.amethyst_block.chime");
                    GameUtils.spawnParticleBasic((ServerLevel) entity.level(), entity.position().add(0, 1, 0), 1, 1, 1, 0.01, 20, "minecraft:fishing");

                }

            } else {

                if (is_high_power_mode == false) {

                    if (EffectManager.hasDuration(entity, "minecraft:poison", 40) == false) {

                        GameUtils.spawnParticleBasic((ServerLevel) entity.level(), entity.position().add(0, 1, 0), 1, 1, 1, 0, 1, "minecraft:sculk_soul");

                        if (Math.random() < 0.25) {

                            GameUtils.playSound((ServerLevel) entity.level(), entity.position(), (Math.random() * 1.5) + 0.5, 20, "minecraft:ambient.soul_sand_valley.mood");

                        }

                        int delay = (int) NBTManager.Mob.getNumber(entity, "spell_a1", "ophiuchus_poison_delay");

                        if (delay > 1) {

                            NBTManager.Mob.setNumber(entity, "spell_a1", "ophiuchus_poison_delay", delay - 1, false);
                            return;

                        } else {

                            NBTManager.Mob.setNumber(entity, "spell_a1", "ophiuchus_poison_delay", 2, false);

                        }

                        EffectManager.giveBasic(entity, "minecraft:poison", 5, 10);
                        GameUtils.spawnParticleBasic((ServerLevel) entity.level(), entity.position().add(0, 1, 0), 1, 1, 1, 1, 20, "minecraft:witch");

                    }

                } else {

                    GameUtils.spawnParticleBasic((ServerLevel) entity.level(), entity.position().add(0, 1, 0), 1, 1, 1, 0, 1, "minecraft:sculk_soul");

                    if (Math.random() < 0.25) {

                        GameUtils.playSound((ServerLevel) entity.level(), entity.position(), (Math.random() * 1.5) + 0.5, 20, "minecraft:ambient.soul_sand_valley.mood");

                    }

                    int delay = (int) NBTManager.Mob.getNumber(entity, "spell_a1", "ophiuchus_damage_delay");

                    if (delay > 1) {

                        NBTManager.Mob.setNumber(entity, "spell_a1", "ophiuchus_damage_delay", delay - 1, false);
                        return;

                    } else {

                        NBTManager.Mob.setNumber(entity, "spell_a1", "ophiuchus_damage_delay", 5, false);

                    }

                    EffectManager.giveBasic(entity, "minecraft:instant_damage", 1, 1);
                    GameUtils.spawnParticleBasic((ServerLevel) entity.level(), entity.position().add(0, 1, 0), 1, 1, 1, 1, 20, "minecraft:witch");

                }

            }

        }

    }

    private static class Empower {

        private static void loopSecond (ServerPlayer player_server) {

            int number = 0;
            int empowered_card_level = 0;
            boolean is_empowered_card_negative = false;

            if (TimeUtils.isPassed(NBTManager.Mob.getText(player_server, "spell_a1", "timestamp_next_empower")) == true) {

                NBTManager.Mob.setText(player_server, "spell_a1", "timestamp_next_empower", TimeUtils.getTimestampEvery(1, 0, 0), true);

                RandomSource random = RandomSource.create(Long.parseLong(TimeUtils.getTimestampCurrent()));
                number = random.nextInt(13) + 1;
                is_empowered_card_negative = random.nextBoolean();

                if (random.nextDouble() < 0.1) {

                    empowered_card_level = 4;

                } else if (random.nextDouble() < 0.05) {

                    empowered_card_level = 5;

                } else {

                    empowered_card_level = random.nextInt(3) + 1;

                }

                NBTManager.Mob.setNumber(player_server, "spell_a1", "empowered_card", number, true);
                NBTManager.Mob.setNumber(player_server, "spell_a1", "empowered_card_level", empowered_card_level, true);
                NBTManager.Mob.setLogic(player_server, "spell_a1", "is_empowered_card_negative", is_empowered_card_negative, true);

            } else {

                number = (int) NBTManager.Mob.getNumber(player_server, "spell_a1", "empowered_card");
                empowered_card_level = (int) NBTManager.Mob.getNumber(player_server, "spell_a1", "empowered_card_level");
                is_empowered_card_negative = NBTManager.Mob.getLogic(player_server, "spell_a1", "is_empowered_card_negative");

            }

            String positive_negative = "";

            if (is_empowered_card_negative == true) {

                positive_negative = "negative";

            } else {

                positive_negative = "positive";

            }

            int capacitor = (int) NBTManager.Mob.getNumber(player_server, "spell_a1", "capacitor_" + positive_negative + number);
            int capacitor_max = (int) NBTManager.Mob.getNumber(player_server, "spell_a1", "capacitor_" + positive_negative + number + "_max");

            if (capacitor == capacitor_max) {

                NBTManager.Mob.setNumber(player_server, "spell_a1", "capacitor_" + positive_negative + number, capacitor_max + empowered_card_level, true);

            }

            NBTManager.Mob.setNumber(player_server, "spell_a1", "capacitor_" + positive_negative + number + "_max", capacitor_max + empowered_card_level, true);

        }

    }

}
