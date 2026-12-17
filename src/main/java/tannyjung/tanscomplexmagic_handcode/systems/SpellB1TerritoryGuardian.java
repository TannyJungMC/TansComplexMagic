package tannyjung.tanscomplexmagic_handcode.systems;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.phys.Vec3;
import tannyjung.tanscomplexmagic_core.game.*;

import java.util.ArrayList;
import java.util.List;

public class SpellB1TerritoryGuardian {

    public static final int CAPACITOR_PER_MANA = 10;
    public static final int MAX_RADIUS = 100;
    private static final double FIREBALL_SPEED = 0.4;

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

            ParticleSpawner.createContinuousEntityBasic(1, 1.0, player_server.serverLevel(), entity_fireball, 0, 0, 0, 0, 0, 0, 1, 1, "minecraft:small_flame");
            return;

        } else {

            Book.Fly.setCustomLook(entity_book, entity_target.position().add(0, 1, 0));

        }

        Vec3 vec3_destination = entity_target.position().add(0, 1, 0);
        EntityManager.DirectionalPos.Result result = EntityManager.DirectionalPos.getRayWithDistance(entity_fireball, vec3_destination, FIREBALL_SPEED, false);

        if (result.is_hit_block() == true) {

            explode(entity_fireball);

        } else {

            ParticleSpawner.createContinuousEntityBasic(1, 1.0, player_server.serverLevel(), entity_fireball, 0, 0, 0, 0, 0, 0, 0.35, 2, "minecraft:small_flame");
            entity_fireball.setPos(result.vec3());

            if (entity_fireball.position().distanceTo(vec3_destination) < FIREBALL_SPEED + 0.1) {

                damage(player_server, entity_fireball, entity_target);

            }

        }

    }

    public static void loopSecond (ServerPlayer player_server, Entity entity_book) {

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
                ParticleSpawner.createSingleEntity(player_server.serverLevel(), entity_fireball, 0, 0, 0, 0, 0, 0, 1, 10, "minecraft:small_flame");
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

    public static void cancel (ServerPlayer player_server) {

        Entity entity_fireball = EntityManager.Population.getEverywhereOneStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b1"}));

        if (entity_fireball == null) {

            return;

        }

        explode(entity_fireball);

    }

    private static Entity getNearestTarget (ServerPlayer player_server, Entity entity_book) {

        int radius = (int) NBTManager.Mob.getNumber(player_server, "spell_b1", "radius");
        String target = NBTManager.Mob.getText(player_server, "spell_b1", "target");
        List<Entity> list = new ArrayList<>();

        if (target.equals("Prey") == true) {

            Entity entity = EntityManager.getTarget(player_server);

            if (entity == null) {

                return null;

            }

            list.add(entity);

        } else if (target.equals("Mark") == true) {

            list = EntityManager.Population.getAreaOnlyLiving(player_server.serverLevel(), entity_book.position(), radius, "", "", new String[]{Utils.Tag.getSystemUser(player_server, "spell_b_target_mark")});

        } else {

            for (Entity scan : EntityManager.Population.getAreaOnlyLiving(player_server.serverLevel(), entity_book.position(), radius, "", "", new String[]{Utils.Tag.getEnemy(player_server)})) {

                if (target.equals("Attacker") == true) {

                    if (EntityManager.getTarget(scan) != player_server) {

                        continue;

                    }

                } else if (target.equals("Non-Ally Enemy") == true) {

                    if (scan instanceof Enemy == false) {

                        continue;

                    }

                } else if (target.equals("Non-Ally Player") == true) {

                    if (scan instanceof ServerPlayer == false) {

                        continue;

                    }

                }

                list.add(scan);

            }

        }

        for (Entity scan : EntityManager.Population.sort(list, entity_book.position(), false, 0)) {

            if (EntityManager.DirectionalPos.getRay(entity_book, scan.position().add(0, 1, 0), false).is_hit_block() == true) {

                continue;

            }

            return scan;

        }

        return null;

    }

    private static Entity summon (ServerPlayer player_server, Entity entity_book) {

        Entity entity_fireball = EntityManager.summonAnchor(player_server.serverLevel(), EntityManager.DirectionalPos.getRayForward(entity_book, 0.5, false).vec3(), "Territory Guardian Fireball", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b1"}));

        if (entity_fireball == null) {

            return null;

        }

        NBTManager.Mob.addNumber(player_server, "spell_b1", "ammo", -1, true);
        NBTManager.Mob.addNumber(player_server, "spell_b1", "ammo_max", -1, true);

        int radius = (int) NBTManager.Mob.getNumber(player_server, "spell_b1", "radius");
        NBTManager.Mob.setNumber(entity_book, "spell_b1", "life_time", radius / FIREBALL_SPEED, false);
        ParticleSpawner.createSingleEntity(player_server.serverLevel(), entity_fireball, 0, 0, 0, 0, 0, 0, 1, 10, "minecraft:small_flame");
        GameUtils.playSound(player_server.serverLevel(), entity_fireball.position(), Math.random() + 1.0, 20, "minecraft:entity.blaze.shoot");
        return entity_fireball;

    }

    private static void explode (Entity entity_fireball) {

        ParticleSpawner.createSingleEntity((ServerLevel) entity_fireball.level(), entity_fireball, 0, 0, 0, 0, 0, 0, 1, 10, "minecraft:small_flame");
        GameUtils.playSound((ServerLevel) entity_fireball.level(), entity_fireball.position(), Math.random() + 1.0, 20, "minecraft:entity.player.hurt_on_fire");
        entity_fireball.discard();

    }

    private static void damage (ServerPlayer player_server, Entity entity_fireball, Entity entity_target) {

        entity_target.setRemainingFireTicks(100);
        EntityManager.damage(entity_target, player_server, 5);
        explode(entity_fireball);

    }

}
