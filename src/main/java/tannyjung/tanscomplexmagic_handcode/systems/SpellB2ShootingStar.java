package tannyjung.tanscomplexmagic_handcode.systems;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import tannyjung.tanscomplexmagic_core.game.*;

import java.util.List;

public class SpellB2ShootingStar {

    public static final int CAPACITOR_PER_MANA = 180;
    public static final int LEVEL_MIN = 1;
    public static final int LEVEL_MAX = 10;

    private static final int CAPACITOR_SPEND_PER_LEVEL = 1;
    private static final int RADIUS_MIN = 10;
    private static final int RADIUS_MAX = 100;
    private static final double CENTER_MOVE_SPEED = 0.15;
    private static final double DISTANCE_BETWEEN_LIGHT = 1.5;

    public static void loopTick (ServerPlayer player_server, Entity entity_book) {

        int level = (int) NBTManager.Mob.getNumber(player_server, "spell_b2", "level");
        int capacitor = (int) NBTManager.Mob.getNumber(player_server, "spell_b2", "capacitor");

        if (capacitor < level * CAPACITOR_SPEND_PER_LEVEL) {

            return;

        }

        Entity entity_center = EntityManager.Population.getEverywhereOneStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b2-center"}));

        if (entity_center == null) {

            return;

        }

        int radius = getRadius(level);
        ParticleSpawner.createContinuousEntityBasic(1, 1.0, player_server.serverLevel(), entity_center, 0, 0, 0, 0, 0, 0, radius / 50.0, (int) Math.ceil(((double) radius / RADIUS_MAX) * 20), "minecraft:end_rod");

        if (Book.Fly.isUserLookAt(player_server, entity_book) == false) {

            // Move
            {

                double min_distance_to_book = getMinDistanceToBook(radius);
                Vec3 vec3 = null;
                boolean should_stay_above = false;

                if (Book.Fly.isCurrentlyStay(entity_book) == true) {

                    if (player_server.serverLevel().getBlockState(BlockPos.containing(entity_book.position().add(0, -1.4, 0))).canBeReplaced() == false) {

                        vec3 = entity_book.position().add(0, min_distance_to_book, 0);
                        should_stay_above = true;

                    } else {

                        vec3 = EntityManager.DirectionalPos.getRayForward(entity_book, min_distance_to_book, false).vec3();

                    }

                } else {

                    vec3 = EntityManager.DirectionalPos.getOffset(player_server, 0, 0, 10);
                    vec3 = new Vec3(vec3.x, entity_book.getY() + 5, vec3.z);
                    vec3 = EntityManager.DirectionalPos.getRayWithDistance(entity_book, vec3, min_distance_to_book, false).vec3();

                }

                Book.Fly.setCustomLook(entity_book, entity_center.position());

                if (entity_center.position().distanceTo(vec3) > CENTER_MOVE_SPEED + 0.1) {

                    entity_center.setPos(EntityManager.DirectionalPos.getRayWithDistance(entity_center, vec3, CENTER_MOVE_SPEED, false).vec3());

                } else {

                    if (should_stay_above == true) {

                        if (entity_book.getX() != entity_center.getX() || entity_book.getX() != entity_center.getZ()) {

                            entity_center.setPos(vec3);

                        }

                    }

                }

            }

        }

        place(player_server, entity_center);
        updateAllLights(player_server, entity_center);

    }

    public static void loopSecond (ServerPlayer player_server, Entity entity_book) {

        int level = (int) NBTManager.Mob.getNumber(player_server, "spell_b2", "level");
        int capacitor = (int) NBTManager.Mob.getNumber(player_server, "spell_b2", "capacitor");
        int capacitor_spend_per_level = level * CAPACITOR_SPEND_PER_LEVEL;
        int radius = getRadius(level);

        Entity entity_center = EntityManager.Population.getEverywhereOneStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b2-center"}));

        if (entity_center == null) {

            if (capacitor < capacitor_spend_per_level) {

                return;

            }

            if (Book.Fly.isUserLookAt(player_server, entity_book) == true) {

                return;

            }

            Book.Fly.setCustomLook(entity_book, entity_book.position().add(0, 1, 0));

            if (Book.Fly.isModelOpen(entity_book) == false) {

                return;

            }

            entity_center = EntityManager.summonAnchor(player_server.serverLevel(), entity_book.position().add(0, getMinDistanceToBook(radius), 0), "Shooting Star Center", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b2-center"}));

            if (entity_center == null) {

                return;

            }

            ParticleSpawner.createSingleBlock(player_server.serverLevel(), entity_book.position().add(0, 0.1, 0), 0, 0, 0, 0.1, 10, "minecraft:instant_effect");
            ParticleSpawner.createSingleBlock(player_server.serverLevel(), entity_center.position(), 0, 0, 0, 0, 1, "minecraft:flash");
            ParticleSpawner.createSingleBlock(player_server.serverLevel(), entity_center.position(), 0, 0, 0, radius / 4.0, radius, "minecraft:end_rod");
            GameUtils.playSound(player_server.serverLevel(), entity_center.position(), (Math.random() * 0.5) + 0.5 + (1.0 - ((double) radius / RADIUS_MAX)), radius * 1.5, "minecraft:entity.firework_rocket.blast_far");
            GameUtils.playSound(player_server.serverLevel(), entity_center.position(), (Math.random() * 0.5) + 0.5 + (1.0 - ((double) radius / RADIUS_MAX)), radius * 1.5, "minecraft:block.enchantment_table.use");

        }

        capacitor = capacitor - capacitor_spend_per_level;
        NBTManager.Mob.setNumber(player_server, "spell_b2", "capacitor", capacitor, true);
        NBTManager.Mob.addNumber(player_server, "spell_b2", "capacitor_max", -capacitor_spend_per_level, true);

        if (capacitor < capacitor_spend_per_level) {

            cancel(player_server);
            Book.Fly.resetCustomLook(entity_book);
            return;

        }

        if (Math.random() < 0.5) {

            GameUtils.playSound(player_server.serverLevel(), entity_center.position(), (Math.random() * 0.5) + 0.5, getRadius(level), "minecraft:block.beacon.ambient");

        }

    }

    public static void cancel (ServerPlayer player_server) {

        for (Entity entity_light : getAllLights(player_server)) {

            remove(entity_light);

        }

        Entity entity_center = EntityManager.Population.getEverywhereOneStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b2-center"}));

        if (entity_center == null) {

            return;

        }

        int level = (int) NBTManager.Mob.getNumber(player_server, "spell_b2", "level");
        int radius = getRadius(level);
        ParticleSpawner.createSingleEntity(player_server.serverLevel(), entity_center, 0, 0, 0, 0, 0, 0, 0, 1, "minecraft:flash");
        ParticleSpawner.createSingleEntity(player_server.serverLevel(), entity_center, 0, 0, 0, 0, 0, 0, radius / 4.0, radius, "minecraft:end_rod");
        GameUtils.playSound(player_server.serverLevel(), entity_center.position(), (Math.random() * 0.5) + 0.5 + (1.0 - ((double) radius / RADIUS_MAX)), radius, "minecraft:entity.firework_rocket.blast_far");
        GameUtils.playSound(player_server.serverLevel(), entity_center.position(), 0, radius, "minecraft:entity.illusioner.cast_spell");
        entity_center.discard();

    }

    private static int getRadius (int level) {

        int range = RADIUS_MAX - RADIUS_MIN;
        double radius = ((double) level - LEVEL_MIN) / (LEVEL_MAX - LEVEL_MIN);
        radius = (radius * range) + RADIUS_MIN;
        return (int) radius;

    }

    private static double getMinDistanceToBook (int radius) {

        return (radius / 20.0) + 0.5;

    }

    private static List<Entity> getAllLights (ServerPlayer player_server) {

        return EntityManager.Population.getEverywhereStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b2"}));

    }

    private static void place (ServerPlayer player_server, Entity entity_center) {

        int level = (int) NBTManager.Mob.getNumber(player_server, "spell_b2", "level");
        int radius = getRadius(level);

        for (int loop = radius; loop > 0; loop--) {

            Vec3 vec3 = EntityManager.DirectionalPos.getOffset(entity_center, Mth.nextDouble(RandomSource.create(), -1, 1), Mth.nextDouble(RandomSource.create(), -1, 1), Mth.nextDouble(RandomSource.create(), -1, 1));
            vec3 = EntityManager.DirectionalPos.getRayWithDistance(entity_center, vec3, radius, false).vec3();
            BlockPos pos = BlockPos.containing(vec3);
            vec3 = pos.getCenter();
            double distance = entity_center.position().distanceTo(vec3);

            if (distance > radius - 1) {

                continue;

            }

            if (player_server.serverLevel().getBlockState(pos).isAir() == false) {

                continue;

            }

            if (EntityManager.Population.getAreaAny(player_server.serverLevel(), vec3, DISTANCE_BETWEEN_LIGHT, "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b2"})).isEmpty() == false) {

                continue;

            }

            Entity entity_light = EntityManager.summonMarker(player_server.serverLevel(), vec3, "Shooting Star Light", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b2"}), "");

            if (entity_light == null) {

                continue;

            }

            updateLightLevel(player_server, entity_light, radius, distance);

        }

    }

    private static void remove (Entity entity_light) {

        if (entity_light.level().getBlockState(entity_light.blockPosition()).getBlock() == Blocks.LIGHT) {

            BlockManager.removeBasic((ServerLevel) entity_light.level(), entity_light.blockPosition(), false);

        }

        entity_light.discard();

    }

    private static void updateAllLights (ServerPlayer player_server, Entity entity_center) {

        List<Entity> list = getAllLights(player_server);
        int process_start = (int) NBTManager.Mob.getNumber(entity_center, "main", "process");

        if (process_start == list.size()) {

            process_start = 0;

        }

        int level = (int) NBTManager.Mob.getNumber(player_server, "spell_b2", "level");
        int radius = getRadius(level);
        int process_end = process_start + radius;
        int process = 0;
        double distance = 0.0;

        for (Entity entity_light : list) {

            if (process >= process_end) {

                break;

            }

            process = process + 1;

            if (process < process_start) {

                continue;

            }

            distance = entity_center.position().distanceTo(entity_light.position());

            if (distance > radius) {

                remove(entity_light);
                continue;

            }

            if (EntityManager.DirectionalPos.getRay(entity_light, entity_center.position(), false).is_hit_block() == true) {

                remove(entity_light);
                continue;

            }

            updateLightLevel(player_server, entity_light, radius, distance);

        }

        NBTManager.Mob.setNumber(entity_center, "main", "process", process, false);

    }

    private static void updateLightLevel (ServerPlayer player_server, Entity entity_light, int radius, double distance) {

        BlockState block = BlockManager.PropertyData.setNumber(Blocks.LIGHT.defaultBlockState(), "level", (int) ((1.0 - (distance / radius)) * 15.0));

        if (player_server.serverLevel().getBlockState(entity_light.blockPosition()) == block) {

            return;

        }

        BlockManager.placeNormal(player_server.serverLevel(), entity_light.blockPosition(), block);

    }

}
