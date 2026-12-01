package tannyjung.tanscomplexmagic_handcode.systems;

import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import tannyjung.tanscomplexmagic_core.game.*;
import tannyjung.tanscomplexmagic_core.game.screen.GUIManager;

import java.util.ArrayList;
import java.util.List;

public class SpellB {

    public static void cancel (ServerPlayer player_server) {

        Entity entity_book = Book.Fly.get(player_server);

        if (entity_book != null) {

            Book.Fly.resetCustomLook(entity_book);

        }

        TerritoryGuardian.cancel(player_server);
        ShootingStar.cancel(player_server);
        SeekingChain.cancel(player_server);

    }

    public static void loopTick (ServerPlayer player_server) {

        Entity entity_book = Book.Fly.get(player_server);

        if (entity_book == null) {

            return;

        }

        String spell_b = NBTManager.Mob.getText(player_server, "main", "spell_b");

        if (spell_b.equals("Territory Guardian") == true)
            TerritoryGuardian.loopTick(player_server, entity_book);
        if (spell_b.equals("Shooting Star") == true)
            ShootingStar.loopTick(player_server, entity_book);
        if (spell_b.equals("Seeking Chain") == true)
            SeekingChain.loopTick(player_server, entity_book);

    }

    public static void loopSecond (ServerPlayer player_server) {

        Entity entity_book = Book.Fly.get(player_server);

        if (entity_book == null) {

            return;

        }

        String spell_b = NBTManager.Mob.getText(player_server, "main", "spell_b");

        if (spell_b.equals("Territory Guardian") == true)
            TerritoryGuardian.loopSecond(player_server, entity_book);
        if (spell_b.equals("Shooting Star") == true)
            ShootingStar.loopSecond(player_server, entity_book);
        if (spell_b.equals("Seeking Chain") == true)
            SeekingChain.loopSecond(player_server, entity_book);

    }

    private static class TerritoryGuardian {

        private static final double FIREBALL_SPEED = 0.5;

        private static void cancel (ServerPlayer player_server) {

            Entity entity_fireball = EntityManager.Population.getEverywhereOneStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b1"}));

            if (entity_fireball == null) {

                return;

            }

            explode(entity_fireball);

        }

        public static void loopTick (ServerPlayer player_server, Entity entity_book) {

            Entity entity_fireball = EntityManager.Population.getEverywhereOneStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b1"}));

            if (entity_fireball == null) {

                return;

            }

            // Life Time
            {

                int life_time = (int) NBTManager.Mob.getNumber(entity_book, "spell_b1", "life_time");

                if (life_time > 1) {

                    NBTManager.Mob.setNumber(entity_book, "spell_b1", "life_time", life_time - 1, false);

                } else {

                    explode(entity_fireball);
                    return;

                }

            }

            Entity entity_target = EntityManager.getByUUID(player_server.serverLevel(), NBTManager.Mob.getText(entity_book, "spell_b1", "target"));

            if (entity_target == null) {

                GameUtils.spawnParticle(player_server.serverLevel(), entity_fireball.position(), 0, 0, 0, 0.01, 1, "minecraft:small_flame");
                return;

            }

            Book.Fly.setCustomLook(entity_book, entity_target.position().add(0, 1, 0));
            EntityManager.DirectionalPos.Result hit_result = null;

            for (double loop = 0; loop < FIREBALL_SPEED; loop = loop + 0.25) {

                GameUtils.spawnParticle(player_server.serverLevel(), entity_fireball.position(), 0, 0, 0, 0.01, 1, "minecraft:small_flame");
                hit_result = EntityManager.DirectionalPos.getRayWithDistance(entity_fireball, entity_target.position().add(0, 1, 0), 0.25, false);

                if (hit_result.is_hit_block() == true) {

                    explode(entity_fireball);

                } else {

                    entity_fireball.setPos(hit_result.vec3());

                    if (entity_fireball.position().distanceTo(entity_target.position().add(0, 1, 0)) < 0.5) {

                        damage(player_server, entity_fireball, entity_target);
                        return;

                    }

                }

            }

        }

        private static void loopSecond (ServerPlayer player_server, Entity entity_book) {

            Entity entity_target = null;
            Entity entity_fireball = EntityManager.Population.getEverywhereOneStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b1"}));

            if (entity_fireball == null) {

                if (Book.Fly.isUserLookAt(player_server, entity_book) == true) {

                    return;

                }

                if (NBTManager.Mob.getNumber(player_server, "spell_b1", "ammo") > 0) {

                    entity_target = getNearestTarget(player_server, entity_book);

                }

                if (entity_target == null) {

                    Book.Fly.resetCustomLook(entity_book);
                    return;

                } else {

                    Book.Fly.setCustomLook(entity_book, entity_target.position().add(0, 1, 0));

                    if (Book.Fly.isModelOpen(entity_book) == false) {

                        return;

                    }

                    NBTManager.Mob.setText(entity_book, "spell_b1", "target", entity_target.getStringUUID(), false);
                    entity_fireball = summon(player_server, entity_book);

                    if (entity_fireball == null) {

                        return;

                    }

                }

            }

            GameUtils.playSound(player_server.serverLevel(), entity_fireball.position(), (Math.random() * 1.5) + 0.5, 20, "minecraft:block.fire.ambient");

            if (entity_target == null) {

                entity_target = EntityManager.getByUUID(player_server.serverLevel(), NBTManager.Mob.getText(entity_book, "spell_b1", "target"));

            }

            if (entity_target == null) {

                entity_target = getNearestTarget(player_server, entity_book);

                if (entity_target != null) {

                    NBTManager.Mob.setText(entity_book, "spell_b1", "target", entity_target.getStringUUID(), false);
                    GameUtils.spawnParticle(player_server.serverLevel(), entity_fireball.position(), 0, 0, 0, 0.05, 10, "minecraft:small_flame");
                    GameUtils.playSound(player_server.serverLevel(), entity_fireball.position(), Math.random() + 1.0, 20, "minecraft:entity.blaze.shoot");

                }

            }

            if (entity_target == null) {

                explode(entity_fireball);
                return;

            }

            // Target Out of Range or Sight
            {

                int radius = (int) NBTManager.Mob.getNumber(player_server, "spell_b1", "radius");

                if (entity_book.position().distanceTo(entity_fireball.position().add(0, 1, 0)) > radius || EntityManager.DirectionalPos.getRay(entity_book, entity_target.position().add(0, 1, 0), false).is_hit_block() == true) {

                    NBTManager.Mob.setText(entity_book, "spell_b1", "target", "", false);
                    return;

                }

            }

            // Prevent Block Stuck
            {

                String pos_old = NBTManager.Mob.getText(entity_fireball, "main", "pos_old");
                String pos_new = entity_fireball.getBlockX() + "/" + entity_fireball.getBlockY() + "/" + entity_fireball.getBlockZ();

                if (pos_old.equals(pos_new) == true) {

                    explode(entity_fireball);

                } else {

                    NBTManager.Mob.setText(entity_fireball, "main", "pos_old", pos_new, false);

                }

            }

        }

        private static Entity getNearestTarget (ServerPlayer player_server, Entity entity_book) {

            int radius = (int) NBTManager.Mob.getNumber(player_server, "spell_b1", "radius");
            String target = NBTManager.Mob.getText(player_server, "spell_b1", "target");
            List<Entity> targets = new ArrayList<>();
            String tag = "";

            if (target.equals("Mark") == true) {

                tag = Utils.Tag.getSystemUser(player_server, "spell_b_target_mark");

            } else {

                tag = Utils.Tag.getEnemy(player_server);

            }

            for (Entity scan : EntityManager.Population.sort(EntityManager.Population.getAreaOnlyLiving(player_server.serverLevel(), entity_book.position(), radius, "", "", new String[]{tag}), entity_book.position(), false, 0)) {

                if (target.equals("Attacker") == true) {

                    if (scan instanceof ServerPlayer scan_player) {

                        if (scan_player.getLastHurtMob() != player_server) {

                            continue;

                        }

                    } else {

                        if (EntityManager.getTarget(scan) != player_server) {

                            continue;

                        }

                    }

                } else if (target.equals("Non-Ally Enemy") == true) {

                    if (scan instanceof Enemy == false) {

                        continue;

                    }

                }

                if (EntityManager.DirectionalPos.getRay(entity_book, scan.position().add(0, 1, 0), false).is_hit_block() == true) {

                    continue;

                }

                return scan;

            }

            return null;

        }

        private static Entity summon (ServerPlayer player_server, Entity entity_book) {
            
            Entity entity_fireball = EntityManager.summonSystem(player_server.serverLevel(), EntityManager.DirectionalPos.getRayForward(entity_book, 0.5, false).vec3(), false, "minecraft:marker", "Territory Guardian Fireball", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b1"}), "");

            if (entity_fireball == null) {

                return null;

            }

            NBTManager.Mob.addNumber(player_server, "spell_b1", "ammo", -1, true);
            NBTManager.Mob.addNumber(player_server, "spell_b1", "ammo_max", -1, true);

            int radius = (int) NBTManager.Mob.getNumber(player_server, "spell_b1", "radius");
            NBTManager.Mob.setNumber(entity_book, "spell_b1", "life_time", radius / FIREBALL_SPEED, false);
            GameUtils.spawnParticle(player_server.serverLevel(), entity_fireball.position(), 0, 0, 0, 0.05, 10, "minecraft:small_flame");
            GameUtils.playSound(player_server.serverLevel(), entity_fireball.position(), Math.random() + 1.0, 20, "minecraft:entity.blaze.shoot");
            return entity_fireball;

        }

        private static void explode (Entity entity_fireball) {

            GameUtils.spawnParticle((ServerLevel) entity_fireball.level(), entity_fireball.position(), 0, 0, 0, 0.05, 10, "minecraft:small_flame");
            GameUtils.playSound((ServerLevel) entity_fireball.level(), entity_fireball.position(), Math.random() + 1.0, 20, "minecraft:entity.player.hurt_on_fire");
            entity_fireball.discard();

        }

        private static void damage (ServerPlayer player_server, Entity entity_fireball, Entity entity_target) {

            entity_target.setRemainingFireTicks(100);
            EntityManager.damage(entity_target, player_server, 5);
            explode(entity_fireball);

        }

    }

    private static class ShootingStar {

        private static final double CENTER_MOVE_SPEED = 0.15;
        private static final double DISTANCE_BETWEEN_LIGHT = 1.5;

        private static void cancel (ServerPlayer player_server) {

            for (Entity entity_light : getAllLights(player_server)) {

                remove(entity_light);

            }

            Entity entity_center = EntityManager.Population.getEverywhereOneStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b2-center"}));

            if (entity_center == null) {

                return;

            }

            int level = (int) NBTManager.Mob.getNumber(player_server, "spell_b2", "level");
            GameUtils.spawnParticle(player_server.serverLevel(), entity_center.position(), 0, 0, 0, level * 0.05, level * 10, "minecraft:end_rod");
            GameUtils.playSound(player_server.serverLevel(), entity_center.position(), (Math.random() * 0.5) + 0.5 + (1.0 - (level / 10.0)), level * 10, "minecraft:entity.firework_rocket.blast_far");
            GameUtils.playSound(player_server.serverLevel(), entity_center.position(), 0, level * 10, "minecraft:entity.illusioner.cast_spell");
            entity_center.discard();

        }

        private static void loopTick (ServerPlayer player_server, Entity entity_book) {

            Entity entity_center = EntityManager.Population.getEverywhereOneStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b2-center"}));

            if (entity_center == null) {

                return;

            }

            int level = (int) NBTManager.Mob.getNumber(player_server, "spell_b2", "level");
            GameUtils.spawnParticle(player_server.serverLevel(), entity_center.position(), 0, 0, 0, level / 200.0, level, "minecraft:end_rod");

            // Move
            {

                double distance_to_book = (level / 5.0) + 0.5;
                Vec3 vec3 = null;
                boolean should_stay_above = false;

                if (player_server.serverLevel().getBlockState(BlockPos.containing(entity_book.position().add(0, -1.4, 0))).canBeReplaced() == false) {

                    vec3 = entity_book.position().add(0, distance_to_book, 0);
                    should_stay_above = true;

                } else {

                    vec3 = EntityManager.DirectionalPos.getRayWithDistance(entity_book, entity_center.position(), distance_to_book, false).vec3();

                }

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

            place(player_server, entity_center);
            updateAllLights(player_server, entity_center);

        }

        private static void loopSecond (ServerPlayer player_server, Entity entity_book) {

            int level = (int) NBTManager.Mob.getNumber(player_server, "spell_b2", "level");
            int capacitor = (int) NBTManager.Mob.getNumber(player_server, "spell_b2", "capacitor");
            Entity entity_center = EntityManager.Population.getEverywhereOneStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b2-center"}));

            if (entity_center == null) {

                if (capacitor < level) {

                    return;

                }

                if (Book.Fly.isUserLookAt(player_server, entity_book) == true) {

                    return;

                }

                Book.Fly.setCustomLook(entity_book, entity_book.position().add(0, 1, 0));

                if (Book.Fly.isModelOpen(entity_book) == false) {

                    return;

                }

                entity_center = EntityManager.summonSystem(player_server.serverLevel(), entity_book.position().add(0, (level / 5.0) + 0.5, 0), false, "minecraft:marker", "Shooting Star Center", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b2-center"}), "");

                if (entity_center == null) {

                    return;

                }

                GameUtils.spawnParticle(player_server.serverLevel(), entity_book.position().add(0, 0.1, 0), 0, 0, 0, 0.1, 10, "minecraft:instant_effect");
                GameUtils.spawnParticle(player_server.serverLevel(), entity_center.position(), 0, 0, 0, level * 0.05, level * 10, "minecraft:end_rod");
                GameUtils.playSound(player_server.serverLevel(), entity_center.position(), (Math.random() * 0.5) + 0.5 + (1.0 - (level / 10.0)), level * 10, "minecraft:entity.firework_rocket.blast_far");
                GameUtils.playSound(player_server.serverLevel(), entity_center.position(), (Math.random() * 0.5) + 0.5 + (1.0 - (level / 10.0)), level * 10, "minecraft:block.enchantment_table.use");

            } else {

                capacitor = capacitor - level;
                NBTManager.Mob.setNumber(player_server, "spell_b2", "capacitor", capacitor, true);
                NBTManager.Mob.addNumber(player_server, "spell_b2", "capacitor_max", -level, true);

                if (capacitor < level) {

                    cancel(player_server);
                    Book.Fly.resetCustomLook(entity_book);

                }

                if (Math.random() > 0.5) {

                    return;

                }

                GameUtils.playSound(player_server.serverLevel(), entity_center.position(), (Math.random() * 0.5) + 0.5, level * 10, "minecraft:block.beacon.ambient");

            }

        }

        private static List<Entity> getAllLights (ServerPlayer player_server) {

            return EntityManager.Population.getEverywhereStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b2"}));

        }

        private static void place (ServerPlayer player_server, Entity entity_center) {

            int level = (int) NBTManager.Mob.getNumber(player_server, "spell_b2", "level");
            int radius = level * 10;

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

                Entity entity_light = EntityManager.summonSystem(player_server.serverLevel(), vec3, false, "minecraft:marker", "Shooting Star Light", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b2"}), "");

                if (entity_light == null) {

                    continue;

                }

                updateLightLevel(player_server, entity_light, distance);

            }

        }

        private static void remove (Entity entity_light) {

            if (entity_light.level().getBlockState(entity_light.blockPosition()).getBlock() == Blocks.LIGHT) {

                BlockManager.removeNormal((ServerLevel) entity_light.level(), entity_light.blockPosition());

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
            int radius = level * 10;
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

                updateLightLevel(player_server, entity_light, distance);

            }

            NBTManager.Mob.setNumber(entity_center, "main", "process", process, false);

        }

        private static void updateLightLevel (ServerPlayer player_server, Entity entity_light, double distance) {

            double level = (int) NBTManager.Mob.getNumber(player_server, "spell_b2", "level");
            level = 1.0 - (distance / (level * 10));
            level = Math.round(level * 15);
            BlockState block = BlockManager.PropertyData.setNumber(Blocks.LIGHT.defaultBlockState(), "level", (int) level);

            if (player_server.serverLevel().getBlockState(entity_light.blockPosition()) == block) {

                return;

            }

            BlockManager.placeNormal(player_server.serverLevel(), entity_light.blockPosition(), block);

        }

    }

    public static class SeekingChain {

        private static final int CHAIN_MAX_COUNT = 500;
        private static final double CHAIN_MOVE = 0.28;
        private static final double CHAIN_SIZE = 0.4;

        private static void cancel (ServerPlayer player_server) {

            Entity entity_center = EntityManager.Population.getEverywhereOneStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b3-center"}));

            if (entity_center == null) {

                return;

            }

            Entity entity_target = EntityManager.getByUUID(player_server.serverLevel(), NBTManager.Mob.getText(entity_center, "main", "target"));

            if (entity_target != null) {

                if (NBTManager.Mob.getLogic(entity_center, "main", "is_target_no_gravity") == true) {

                    entity_target.setNoGravity(false);

                }

            }

            for (Entity entity_head : EntityManager.Population.getEverywhereStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b3-head"}))) {

                entity_head.discard();

            }

            for (Entity entity_chain : EntityManager.Population.getEverywhereStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b3-chain"}))) {

                if (Math.random() < 0.5) {

                    GameUtils.spawnParticle(player_server.serverLevel(), entity_chain.position(), 0, 0, 0, 0, 1, "minecraft:flash");

                }

                if (Math.random() < 0.5) {

                    GameUtils.spawnParticle(player_server.serverLevel(), entity_chain.position(), 0, 0, 0, 0.01, 1, "minecraft:campfire_signal_smoke");

                }

                if (Math.random() < 0.1) {

                    GameUtils.playSound(player_server.serverLevel(), entity_chain.position(), (Math.random() * 1.5) + 0.5, 20, "minecraft:entity.illusioner.cast_spell");

                }

                entity_chain.discard();

            }

            GameUtils.spawnParticle(player_server.serverLevel(), entity_center.position(), 0, 0, 0, 0, 1, "minecraft:flash");
            GameUtils.spawnParticle(player_server.serverLevel(), entity_center.position(), 0, 0, 0, 0.05, 20, "minecraft:dragon_breath");
            GameUtils.playSound(player_server.serverLevel(), entity_center.position(), (Math.random() * 1.5) + 0.5, 20, "minecraft:entity.illusioner.cast_spell");
            entity_center.discard();

        }

        private static void loopTick (ServerPlayer player_server, Entity entity_book) {

            Entity entity_center = EntityManager.Population.getEverywhereOneStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b3-center"}));

            if (entity_center == null) {

                return;

            } else {

                GameUtils.spawnParticle(player_server.serverLevel(), entity_center.position(), 0.1, 0.1, 0.1, 0.01, 5, "minecraft:reverse_portal");

            }

            boolean is_activate = NBTManager.Mob.getLogic(player_server, "spell_b3", "is_activate");

            if (is_activate != NBTManager.Mob.getLogic(entity_center, "main", "is_activate_save")) {

                NBTManager.Mob.setLogic(entity_center, "main", "is_activate_save", is_activate, false);

                if (is_activate == true) {

                    Book.Fly.setCustomLook(entity_book, entity_center.position());

                } else {

                    Book.Fly.resetCustomLook(entity_book);
                    GameUtils.spawnParticle(player_server.serverLevel(), entity_book.position(), 0.1, 0.1, 0.1, 0.05, 20, "minecraft:reverse_portal");
                    GameUtils.playSound(player_server.serverLevel(), entity_book.position(), 2, 20, "minecraft:block.conduit.attack.target");

                }

            } else {

                if (is_activate == true) {

                    // Book Open Effect
                    {

                        boolean is_book_open = Book.Fly.isModelOpen(entity_book);

                        if (is_book_open != NBTManager.Mob.getLogic(entity_center, "main", "is_book_open")) {

                            NBTManager.Mob.setLogic(entity_center, "main", "is_book_open", is_book_open, false);

                            if (is_book_open == true) {

                                GameUtils.spawnParticle(player_server.serverLevel(), entity_book.position(), 0.1, 0.1, 0.1, 0.05, 20, "minecraft:reverse_portal");
                                GameUtils.playSound(player_server.serverLevel(), entity_book.position(), 1.5, 20, "minecraft:block.beacon.power_select");

                            }

                        }

                    }

                }

            }

            Entity entity_head = EntityManager.Population.getEverywhereOneStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b3-head"}));

            if (entity_head != null) {

                if (Math.random() < 0.25) {

                    GameUtils.playSound(player_server.serverLevel(), entity_head.position(), (Math.random() * 0.5) + 0.75, 20, "minecraft:block.chain.place");

                }

                if (isPullBack(entity_center) == true) {

                    travelBack(player_server, entity_center, entity_head);

                } else {

                    if (isCapacitorEnough(player_server) == false || Book.Fly.isModelOpen(entity_book) == false || Book.Fly.haveCustomLook(entity_book) == false) {

                        resetDestination(entity_center, true);
                        return;

                    }

                    travelTo(player_server, entity_center, entity_head);

                }

            }

        }

        private static void loopSecond (ServerPlayer player_server, Entity entity_book) {

            Entity entity_center = EntityManager.Population.getEverywhereOneStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b3-center"}));

            if (entity_center == null) {

                summonCenter(player_server, entity_book);
                return;

            }

            if (Math.random() < 0.5) {

                GameUtils.playSound(player_server.serverLevel(), entity_center.position(), (Math.random() * 0.5) + 0.5, 20, "minecraft:block.portal.ambient");

            }

            Entity entity_head = EntityManager.Population.getEverywhereOneStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b3-head"}));

            if (entity_head == null) {

                if (isCapacitorEnough(player_server) == false || Book.Fly.isModelOpen(entity_book) == false || Book.Fly.haveCustomLook(entity_book) == false) {

                    return;

                }

                entity_head = summonHead(player_server, entity_center);

                if (entity_head == null) {

                    return;

                }

            }

            for (Entity entity_chain : EntityManager.Population.getEverywhereStatic(player_server.serverLevel(), "", "", new String[]{Utils.Tag.getSystemUser(player_server, "spell_b3-chain")})) {

                if (Math.random() >= 0.01) {

                    continue;

                }

                GameUtils.spawnParticle(player_server.serverLevel(), entity_chain.position(), 0.1, 0.1, 0.1, 0.01, 1, "minecraft:reverse_portal");

            }

            if (isPullBack(entity_center) == true) {

                Entity entity_target = EntityManager.getByUUID(player_server.serverLevel(), NBTManager.Mob.getText(entity_center, "main", "target"));;

                if (entity_target == null) {

                    return;

                }

                EffectManager.giveBasic(entity_target, "minecraft:resistance", 100, 25);

            } else {

                if (isCapacitorEnough(player_server) == false) {

                    return;

                }

                setNearestTarget(player_server, entity_center, entity_head);

            }

        }

        public static void key (ServerPlayer player_server) {

            NBTManager.Mob.setLogic(player_server, "spell_b3", "is_activate", NBTManager.Mob.getLogic(player_server, "spell_b3", "is_activate") == false, true);

        }

        private static void summonCenter (ServerPlayer player_server, Entity entity_book) {

            if (Book.Fly.isUserLookAt(player_server, entity_book) == true) {

                return;

            }

            if (Book.Fly.haveCustomLook(entity_book) == false) {

                Vec3 vec3 = EntityManager.DirectionalPos.getLookThenOffset(entity_book, player_server.getEyePosition(), 0, 0, -1);
                Book.Fly.setCustomLook(entity_book, new Vec3(vec3.x, entity_book.getY(), vec3.z));

            }

            if (Book.Fly.isModelOpen(entity_book) == false) {

                return;

            }

            Entity entity_center = EntityManager.summonSystem(player_server.serverLevel(), Book.Fly.getCustomLook(entity_book), false, "minecraft:marker", "Seeking Chain Center", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b3-center"}), "");

            if (entity_center == null) {

                return;

            }

            entity_center.setYRot(entity_book.getYRot());

            if (player_server.serverLevel().getBlockState(entity_book.blockPosition().below(2)).canBeReplaced() == true) {

                entity_center.setXRot(entity_book.getXRot());

            } else {

                entity_center.setXRot(-90);

            }

            GameUtils.spawnParticle(player_server.serverLevel(), entity_center.position(), 0, 0, 0, 0, 1, "minecraft:flash");
            GameUtils.spawnParticle(player_server.serverLevel(), entity_center.position(), 0, 0, 0, 0.05, 20, "minecraft:dragon_breath");
            GameUtils.playSound(player_server.serverLevel(), entity_center.position(), 0, 20, "minecraft:entity.firework_rocket.large_blast");
            GameUtils.playSound(player_server.serverLevel(), entity_center.position(), 0, 20, "minecraft:entity.evoker.prepare_summon");
            Book.Fly.resetCustomLook(entity_book);

        }

        private static Entity summonHead (ServerPlayer player_server, Entity entity_center) {

            Entity entity_head = EntityManager.summonSystem(player_server.serverLevel(), entity_center.position(), false, "minecraft:marker", "Seeking Chain Head", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b3-head"}), "");

            if (entity_head == null) {

                return null;

            }

            GameUtils.spawnParticle(player_server.serverLevel(), entity_center.position(), 0, 0, 0, 0.05, 20, "minecraft:dragon_breath");
            GameUtils.playSound(player_server.serverLevel(), entity_center.position(), 2, 20, "minecraft:entity.illusioner.prepare_mirror");
            GameUtils.playSound(player_server.serverLevel(), entity_center.position(), 0, 20, "minecraft:block.enchantment_table.use");

            entity_head.setXRot(entity_center.getXRot());
            entity_head.setYRot(entity_center.getYRot());
            setDestination(entity_center, EntityManager.DirectionalPos.getRayForward(entity_head, 20, false).vec3());
            return entity_head;

        }

        private static void travelTo (ServerPlayer player_server, Entity entity_center, Entity entity_head) {

            int chain_number = (int) NBTManager.Mob.getNumber(entity_center, "main", "chain_number") + 1;

            if (chain_number > CHAIN_MAX_COUNT) {

                resetDestination(entity_center, true);
                return;

            }

            int radius = (int) NBTManager.Mob.getNumber(player_server, "spell_b3", "radius");

            if (entity_center.position().distanceTo(entity_head.position()) > radius) {

                resetDestination(entity_center, true);
                return;

            }

            Entity entity_target = EntityManager.getByUUID(player_server.serverLevel(), NBTManager.Mob.getText(entity_center, "main", "target"));
            Vec3 vec3 = null;

            if (entity_target == null) {

                vec3 = getDestination(entity_center);

            } else {

                vec3 = entity_target.position().add(0, 1, 0);

                if (entity_head.position().distanceTo(vec3) < 1) {

                    spendCapacitor(player_server);

                    // Pull Target Back
                    {

                        if (entity_target.isNoGravity() == false) {

                            NBTManager.Mob.setLogic(entity_center, "main", "is_target_no_gravity", true, false);
                            entity_target.setNoGravity(true);

                        }

                        GameUtils.spawnParticle(player_server.serverLevel(), entity_head.position(), 1, 1, 1, 0.01, 20, "minecraft:campfire_signal_smoke");
                        GameUtils.playSound(player_server.serverLevel(), entity_head.position(), (Math.random() * 1.5) + 0.5, 20, "minecraft:entity.ender_dragon.flap");
                        resetDestination(entity_center, false);
                        return;

                    }

                }

            }

            double curvature = 0.1;

            if (entity_head.position().distanceTo(vec3) < 5) {

                curvature = 0.25;

            }

            double rotationX = entity_head.getXRot();
            double rotationY = entity_head.getYRot();
            entity_head.lookAt(EntityAnchorArgument.Anchor.FEET, vec3);
            rotationX = rotationX - ((rotationX - entity_head.getXRot()) * curvature);

            double curvatureYA = rotationY - entity_head.getYRot();
            double curvatureYB = rotationY - (entity_head.getYRot() + 360);
            double curvatureYC = rotationY - (entity_head.getYRot() - 360);
            double curvatureY = 0;

            if (Math.abs(curvatureYA) > Math.abs(curvatureYB)) {

                curvatureY = curvatureYB;

            } else {

                curvatureY = curvatureYA;

            }

            if (Math.abs(curvatureY) > Math.abs(curvatureYC)) {

                curvatureY = curvatureYC;

            }

            curvatureY = curvatureY * curvature;
            rotationY = (rotationY - curvatureY) % 360;
            entity_head.setXRot((float) rotationX);
            entity_head.setYRot((float) rotationY);

            EntityManager.DirectionalPos.Result result = EntityManager.DirectionalPos.getRayForward(entity_head, CHAIN_MOVE, false);

            if (result.is_hit_block() == true) {

                // Dodging
                {

                    entity_head.setXRot((float) (entity_head.getXRot() + (45.0 - Math.random() * 90.0)));
                    entity_head.setYRot((float) (entity_head.getYRot() + (45.0 - Math.random() * 90.0)));

                    if (Math.random() < 0.25) {

                        GameUtils.playSound(player_server.serverLevel(), entity_head.position(), (Math.random() * 0.5) + 0.5, 10, "minecraft:block.chain.fall");

                    }

                }

            } else {

                entity_head.setPos(result.vec3());

            }

            NBTManager.Mob.setNumber(entity_center, "main", "chain_number", chain_number, false);
            DisplayManager.summonItem(player_server.serverLevel(), entity_head.position(), (int) entity_head.getYRot(), (int) (entity_head.getXRot() + 90), CHAIN_SIZE, false, "Seeking Chain Body", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b3-chain", "spell_b3-chain" + chain_number}), "minecraft:chain");

        }

        private static void travelBack (ServerPlayer player_server, Entity entity_center, Entity entity_head) {

            Entity entity_target = EntityManager.getByUUID(player_server.serverLevel(), NBTManager.Mob.getText(entity_center, "main", "target"));
            int speed = 0;

            if (entity_target == null) {

                speed = 4;

            } else if (entity_target instanceof LivingEntity == true) {

                speed = 1;

            } else {

                speed = 2;

            }

            for (int loop = speed; loop > 0; loop--) {

                int chain_number = (int) NBTManager.Mob.getNumber(entity_center, "main", "chain_number");

                if (chain_number == 0) {

                    if (entity_target != null) {

                        if (NBTManager.Mob.getLogic(entity_center, "main", "is_target_no_gravity") == true) {

                            NBTManager.Mob.setLogic(entity_center, "main", "is_target_no_gravity", false, false);
                            entity_target.setNoGravity(false);

                        }

                    }

                    NBTManager.Mob.setText(entity_center, "main", "target", "", false);
                    entity_head.discard();
                    return;

                }

                NBTManager.Mob.setNumber(entity_center, "main", "chain_number", chain_number - 1, false);
                Entity entity_chain = EntityManager.Population.getEverywhereOneStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b3-chain" + chain_number}));

                if (entity_chain == null) {

                    return;

                }

                entity_head.setPos(entity_chain.position());
                entity_chain.discard();

                if (entity_target != null) {

                    entity_target.teleportTo(entity_head.getX(), entity_head.getY(), entity_head.getZ());

                }

            }

        }

        private static void setNearestTarget (ServerPlayer player_server, Entity entity_center, Entity entity_head) {

            String target = NBTManager.Mob.getText(player_server, "spell_b3", "target");
            int radius = (int) NBTManager.Mob.getNumber(player_server, "spell_b3", "radius");
            int radius_ignore = (int) NBTManager.Mob.getNumber(player_server, "spell_b3", "radius_ignore");
            List<Entity> list = new ArrayList<>();

            if (target.equals("User") == true) {

                list = EntityManager.Population.getAreaAny((ServerLevel) entity_center.level(), entity_center.position(), radius, "", "", new String[]{Utils.Tag.getUser()});

            } else if (target.equals("Items and EXP Orbs") == true) {

                list.addAll(EntityManager.Population.getAreaAny((ServerLevel) entity_center.level(), entity_center.position(), radius, "minecraft:item", "", new String[]{}));
                list.addAll(EntityManager.Population.getAreaAny((ServerLevel) entity_center.level(), entity_center.position(), radius, "minecraft:experience_orb", "", new String[]{}));

            } else if (target.equals("Selected Ally") == true) {

                Entity entity = GUIManager.Board.getSelectEntity(player_server, Utils.Tag.getAlly(player_server));

                if (entity != null && entity.position().distanceTo(entity_center.position()) <= radius) {

                    list.add(entity);

                }

            } else if (target.equals("Mark") == true) {

                list = EntityManager.Population.getAreaAny((ServerLevel) entity_center.level(), entity_center.position(), radius, "", "", new String[]{Utils.Tag.getSystemUser(((ServerLevel) entity_center.level()).getRandomPlayer(), "spell_b_target_mark")});

            }

            for (Entity entity_target : EntityManager.Population.sort(list, entity_head.position(), false, 0)) {

                if (entity_center.position().distanceTo(entity_target.position()) < radius_ignore) {

                    continue;

                }

                if (EntityManager.DirectionalPos.getRay(entity_head, entity_target.position().add(0, 1, 0), false).is_hit_block() == true) {

                    continue;

                }

                NBTManager.Mob.setText(entity_center, "main", "target", entity_target.getStringUUID(), false);
                setDestination(entity_center, entity_target.position().add(0, 1, 0));
                return;

            }

            NBTManager.Mob.setText(entity_center, "main", "target", "", false);
            setDestination(entity_center, entity_head.position().add(50.0 - (Math.random() * 100.0), 50.0 - (Math.random() * 100.0), 50.0 - (Math.random() * 100.0)));

        }

        private static boolean isPullBack (Entity entity_center) {

            Vec3 vec3 = getDestination(entity_center);
            return vec3.x == 0 && vec3.y == 0 && vec3.z == 0;

        }

        private static Vec3 getDestination (Entity entity_center) {

            double destinationX = NBTManager.Mob.getNumber(entity_center, "main", "destinationX");
            double destinationY = NBTManager.Mob.getNumber(entity_center, "main", "destinationY");
            double destinationZ = NBTManager.Mob.getNumber(entity_center, "main", "destinationZ");
            return new Vec3(destinationX, destinationY, destinationZ);

        }

        private static void setDestination (Entity entity_center, Vec3 vec3) {

            NBTManager.Mob.setNumber(entity_center, "main", "destinationX", vec3.x, false);
            NBTManager.Mob.setNumber(entity_center, "main", "destinationY", vec3.y, false);
            NBTManager.Mob.setNumber(entity_center, "main", "destinationZ", vec3.z, false);

        }

        private static void resetDestination (Entity entity_center, boolean should_clear_target) {

            setDestination(entity_center, new Vec3(0, 0, 0));

            if (should_clear_target == false) {

                return;

            }

            NBTManager.Mob.setText(entity_center, "main", "target", "", false);

        }

        private static int getCapacitorSpendByTarget (ServerPlayer player_server) {

            String target = NBTManager.Mob.getText(player_server, "spell_b3", "target");
            int spend = 0;

            if (target.equals("User") == true) {

                spend = 3;

            } else if (target.equals("Items and EXP Orbs") == true) {

                spend = 1;

            } else if (target.equals("Selected Ally") == true) {

                spend = 5;

            } else if (target.equals("Mark") == true) {

                spend = 5;

            }

            return spend;

        }

        private static boolean isCapacitorEnough (ServerPlayer player_server) {

            return NBTManager.Mob.getNumber(player_server, "spell_b3", "capacitor") >= getCapacitorSpendByTarget(player_server);

        }

        private static void spendCapacitor (ServerPlayer player_server) {

            int capacitor = (int) NBTManager.Mob.getNumber(player_server, "spell_b3", "capacitor");
            int spend = getCapacitorSpendByTarget(player_server);

            if (capacitor < spend) {

                return;

            }

            NBTManager.Mob.setNumber(player_server, "spell_b3", "capacitor", capacitor - spend, true);
            NBTManager.Mob.addNumber(player_server, "spell_b3", "capacitor_max", -spend, true);

        }

    }

}
