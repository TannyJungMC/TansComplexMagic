package tannyjung.tanscomplexmagic_handcode.systems;

import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import tannyjung.tanscomplexmagic_core.game.*;
import tannyjung.tanscomplexmagic_core.game.screen.GUIManager;

import java.util.ArrayList;
import java.util.List;

public class SpellB3SeekingChain {

    public static final int CAPACITOR_PER_MANA = 30;
    public static final int MAX_RADIUS = 100;

    private static final int CHAIN_MAX_COUNT = 500;
    private static final double CHAIN_MOVE = 0.28;
    private static final double CHAIN_SIZE = 0.4;

    public static void loopTick (ServerPlayer player_server, Entity entity_book) {

        Entity entity_center = EntityManager.Population.getEverywhereOneStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b3-center"}));

        if (entity_center == null) {

            return;

        } else {

            ParticleSpawner.createContinuousEntityBasic(1, 1.0, player_server.serverLevel(), entity_center, 0, 0, 0, 0.1, 0.1, 0.1, 0.15, 3, "minecraft:reverse_portal");
            boolean is_active = NBTManager.Mob.getLogic(player_server, "spell_b3", "is_active");

            // Key Activate
            {

                if (is_active != NBTManager.Mob.getLogic(entity_center, "main", "is_active_save")) {

                    NBTManager.Mob.setLogic(entity_center, "main", "is_active_save", is_active, false);

                    if (is_active == true) {

                        Book.Fly.setCustomLook(entity_book, entity_center.position());

                    } else {

                        Book.Fly.resetCustomLook(entity_book);
                        ParticleSpawner.createSingleEntity(player_server.serverLevel(), entity_book, 0, 0, 0, 0.1, 0.1, 0.1, 0.25, 20, "minecraft:reverse_portal");
                        GameUtils.playSound(player_server.serverLevel(), entity_book.position(), 2, 20, "minecraft:block.conduit.attack.target");

                    }

                }

            }

            // Book Effect
            {

                if (is_active == true) {

                    boolean is_book_open = Book.Fly.isModelOpen(entity_book) == true;

                    if (is_book_open != NBTManager.Mob.getLogic(entity_center, "main", "is_book_open_save")) {

                        NBTManager.Mob.setLogic(entity_center, "main", "is_book_open_save", is_book_open, false);

                        if (is_book_open == true) {

                            ParticleSpawner.createSingleEntity(player_server.serverLevel(), entity_book, 0, 0, 0, 0.1, 0.1, 0.1, 0.25, 20, "minecraft:reverse_portal");
                            GameUtils.playSound(player_server.serverLevel(), entity_book.position(), 1.5, 20, "minecraft:block.beacon.power_select");

                        }

                    }

                }

            }

        }

        Entity entity_head = EntityManager.Population.getEverywhereOneStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b3-head"}));

        if (entity_head == null) {

            return;

        }

        if (Math.random() < 0.25) {

            GameUtils.playSound(player_server.serverLevel(), entity_head.position(), (Math.random() * 0.5) + 0.75, 20, "minecraft:block.chain.place");

        }

        if (isPullBack(entity_center) == true) {

            travelBack(player_server, entity_center, entity_head);

        } else {

            travelTo(player_server, entity_center, entity_head);

        }

    }

    public static void loopSecond (ServerPlayer player_server, Entity entity_book) {

        Entity entity_center = EntityManager.Population.getEverywhereOneStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b3-center"}));

        if (entity_center == null) {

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

            entity_center = summonCenter(player_server, entity_book);

            if (entity_center != null) {

                if (NBTManager.Mob.getLogic(player_server, "spell_b3", "is_active") == false) {

                    Book.Fly.resetCustomLook(entity_book);

                }

            }

            return;

        }

        if (Math.random() < 0.5) {

            GameUtils.playSound(player_server.serverLevel(), entity_center.position(), (Math.random() * 0.5) + 0.5, 20, "minecraft:block.portal.ambient");

        }

        boolean is_ready = NBTManager.Mob.getNumber(player_server, "spell_b3", "capacitor") > 0 && Book.Fly.isModelOpen(entity_book) == true && Book.Fly.haveCustomLook(entity_book) == true;
        Entity entity_head = EntityManager.Population.getEverywhereOneStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b3-head"}));

        if (entity_head == null) {

            if (is_ready == false) {

                return;

            }

            entity_head = summonHead(player_server, entity_center);

            if (entity_head == null) {

                return;

            }

        }

        // Chain Particle
        {

            for (Entity entity_chain : EntityManager.Population.getEverywhereStatic(player_server.serverLevel(), "", "", new String[]{Utils.Tag.getSystemUser(player_server, "spell_b3-chain")})) {

                if (Math.random() >= 0.01) {

                    continue;

                }

                ParticleSpawner.createSingleEntity(player_server.serverLevel(), entity_chain, 0, 0, 0, 0.1, 0.1, 0.1, 0.25, 1, "minecraft:reverse_portal");

            }

        }

        if (is_ready == false) {

            resetDestination(entity_center);
            Entity entity_target = getCurrentTarget(entity_center);

            if (entity_target != null) {

                cancelPull(entity_center, entity_target);

            }

            return;

        }

        if (isPullBack(entity_center) == true) {

            Entity entity_target = getCurrentTarget(entity_center);

            if (entity_target != null) {

                EffectManager.giveBasic(entity_target, "minecraft:resistance", 100, 25);

            }

        } else {

            Entity entity_target = getNearestTarget(player_server, entity_center, entity_head);
            Vec3 vec3 = null;

            if (entity_target == null) {

                vec3 = entity_head.position().add(50.0 - (Math.random() * 100.0), 50.0 - (Math.random() * 100.0), 50.0 - (Math.random() * 100.0));

            } else {

                vec3 = entity_target.position().add(0, 1, 0);

            }

            setTarget(entity_center, entity_target);
            setDestination(entity_center, vec3);

        }

        int capacitor = (int) NBTManager.Mob.getNumber(player_server, "spell_b3", "capacitor");

        if (capacitor >= 1) {

            capacitor = capacitor - 1;
            NBTManager.Mob.setNumber(player_server, "spell_b3", "capacitor", capacitor, true);
            NBTManager.Mob.addNumber(player_server, "spell_b3", "capacitor_max", -1, true);

        }

    }

    public static void cancel (ServerPlayer player_server) {

        Entity entity_center = EntityManager.Population.getEverywhereOneStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b3-center"}));

        if (entity_center != null) {

            Entity entity_target = getCurrentTarget(entity_center);

            if (entity_target != null) {

                cancelPull(entity_center, entity_target);

            }

            ParticleSpawner.createSingleEntity(player_server.serverLevel(), entity_center, 0, 0, 0, 0, 0, 0, 0, 1, "minecraft:flash");
            ParticleSpawner.createSingleEntity(player_server.serverLevel(), entity_center, 0, 0, 0, 0, 0, 0, 0.5, 20, "minecraft:dragon_breath");
            GameUtils.playSound(player_server.serverLevel(), entity_center.position(), (Math.random() * 1.5) + 0.5, 20, "minecraft:entity.illusioner.cast_spell");
            entity_center.discard();

        }

        for (Entity entity_head : EntityManager.Population.getEverywhereStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b3-head"}))) {

            entity_head.discard();

        }

        for (Entity entity_chain : EntityManager.Population.getEverywhereStatic(player_server.serverLevel(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b3-chain"}))) {

            if (Math.random() < 0.25) {

                ParticleSpawner.createSingleEntity(player_server.serverLevel(), entity_chain, 0, 0, 0, 0, 0, 0, 0, 1, "minecraft:flash");

            }

            if (Math.random() < 0.25) {

                ParticleSpawner.createSingleEntity(player_server.serverLevel(), entity_chain, 0, 0, 0, 0, 0, 0, 0.1, 1, "minecraft:campfire_signal_smoke");

            }

            if (Math.random() < 0.1) {

                GameUtils.playSound(player_server.serverLevel(), entity_chain.position(), (Math.random() * 1.5) + 0.5, 20, "minecraft:entity.illusioner.cast_spell");

            }

            entity_chain.discard();

        }

    }

    public static void key (ServerPlayer player_server) {

        NBTManager.Mob.setLogic(player_server, "spell_b3", "is_active", NBTManager.Mob.getLogic(player_server, "spell_b3", "is_active") == false, true);

    }

    private static Entity summonCenter (ServerPlayer player_server, Entity entity_book) {

        Entity entity_center = EntityManager.summonAnchor(player_server.serverLevel(), Book.Fly.getCustomLook(entity_book), "Seeking Chain Center", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b3-center"}));

        if (entity_center == null) {

            return null;

        }

        entity_center.setYRot(entity_book.getYRot());

        if (player_server.serverLevel().getBlockState(entity_book.blockPosition().below(2)).canBeReplaced() == true) {

            entity_center.setXRot(entity_book.getXRot());

        } else {

            entity_center.setXRot(-90);

        }

        ParticleSpawner.createSingleEntity(player_server.serverLevel(), entity_center, 0, 0, 0, 0, 0, 0, 0, 1, "minecraft:flash");
        ParticleSpawner.createSingleEntity(player_server.serverLevel(), entity_center, 0, 0, 0, 0, 0, 0, 0.5, 20, "minecraft:dragon_breath");
        GameUtils.playSound(player_server.serverLevel(), entity_center.position(), 0, 20, "minecraft:entity.firework_rocket.large_blast");
        GameUtils.playSound(player_server.serverLevel(), entity_center.position(), 0, 20, "minecraft:entity.evoker.prepare_summon");
        return entity_center;

    }

    private static Entity summonHead (ServerPlayer player_server, Entity entity_center) {

        Entity entity_head = EntityManager.summonMarker((ServerLevel) entity_center.level(), entity_center.position(), "Seeking Chain Head", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b3-head"}), "");

        if (entity_head == null) {

            return null;

        }

        ParticleSpawner.createSingleEntity(player_server.serverLevel(), entity_center, 0, 0, 0, 0, 0, 0, 0.5, 20, "minecraft:dragon_breath");
        GameUtils.playSound((ServerLevel) entity_center.level(), entity_center.position(), 2, 20, "minecraft:entity.illusioner.prepare_mirror");
        GameUtils.playSound((ServerLevel) entity_center.level(), entity_center.position(), 0, 20, "minecraft:block.enchantment_table.use");

        entity_head.setXRot(entity_center.getXRot());
        entity_head.setYRot(entity_center.getYRot());
        setDestination(entity_center, EntityManager.DirectionalPos.getRayForward(entity_head, 20, false).vec3());
        return entity_head;

    }

    private static void travelTo (ServerPlayer player_server, Entity entity_center, Entity entity_head) {

        int chain_number = (int) NBTManager.Mob.getNumber(entity_center, "main", "chain_number") + 1;

        if (chain_number > CHAIN_MAX_COUNT) {

            resetDestination(entity_center);
            setTarget(entity_center, null);
            return;

        }

        int radius = (int) NBTManager.Mob.getNumber(player_server, "spell_b3", "radius");

        if (entity_center.position().distanceTo(entity_head.position()) > radius) {

            resetDestination(entity_center);
            setTarget(entity_center, null);
            return;

        }

        Entity entity_target = getCurrentTarget(entity_center);
        Vec3 vec3 = null;

        if (entity_target == null) {

            vec3 = getDestination(entity_center);

        } else {

            vec3 = entity_target.position().add(0, 1, 0);

            if (entity_head.position().distanceTo(vec3) < 1) {

                setPull(entity_center, entity_head, entity_target);
                return;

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
        double curvatureY = 0;

        // Get Curvature
        {

            double curvatureYA = rotationY - entity_head.getYRot();
            double curvatureYB = rotationY - (entity_head.getYRot() + 360);
            double curvatureYC = rotationY - (entity_head.getYRot() - 360);

            if (Math.abs(curvatureYA) > Math.abs(curvatureYB)) {

                curvatureY = curvatureYB;

            } else {

                curvatureY = curvatureYA;

            }

            if (Math.abs(curvatureY) > Math.abs(curvatureYC)) {

                curvatureY = curvatureYC;

            }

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
        DisplayManager.summonItem(player_server.serverLevel(), entity_head.position(), (int) entity_head.getYRot(), (int) (entity_head.getXRot() + 90), CHAIN_SIZE, 0, false, "Seeking Chain Body", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b3-chain", "spell_b3-chain" + chain_number}), "minecraft:chain");

    }

    private static void travelBack (ServerPlayer player_server, Entity entity_center, Entity entity_head) {

        Entity entity_target = getCurrentTarget(entity_center);
        int speed_delay = 0;
        int speed_repeat = 0;

        if (entity_target == null) {

            speed_repeat = 5;

        } else if (entity_target instanceof LivingEntity == true) {

            speed_repeat = 1;
            speed_delay = 1;

        } else {

            speed_repeat = 3;

        }

        int speed_delay_save = (int) NBTManager.Mob.getNumber(entity_head, "main", "speed_delay_save");

        if (speed_delay_save == 0) {

            NBTManager.Mob.setNumber(entity_head, "main", "speed_delay_save", speed_delay, false);

        } else {

            NBTManager.Mob.setNumber(entity_head, "main", "speed_delay_save", speed_delay_save - 1, false);
            return;

        }

        int chain_number = 0;

        for (int loop = speed_repeat; loop > 0; loop--) {

            chain_number = (int) NBTManager.Mob.getNumber(entity_center, "main", "chain_number");

            if (chain_number == 0) {

                if (entity_target != null) {

                    cancelPull(entity_center, entity_target);

                }

                entity_head.discard();
                return;

            }

            NBTManager.Mob.setNumber(entity_center, "main", "chain_number", chain_number - 1, false);
            Entity entity_chain = EntityManager.Population.getEverywhereOneStatic((ServerLevel) entity_center.level(), "", "", Utils.Tag.convertSystemUser(player_server, new String[]{"spell_b3-chain" + chain_number}));

            if (entity_chain == null) {

                return;

            }

            entity_head.setPos(entity_chain.position());
            entity_chain.discard();

            if (entity_target != null) {

                double reduce_posY = (entity_target.getEyeY() - entity_target.getY()) / 2.0;

                if (entity_target instanceof ServerPlayer == true) {

                    entity_target.teleportTo(entity_head.getX(), entity_head.getY() - reduce_posY, entity_head.getZ());

                } else {

                    entity_target.setPos(entity_head.position().add(0, -reduce_posY, 0));

                }

            }

        }

    }

    private static Entity getNearestTarget (ServerPlayer player_server, Entity entity_center, Entity entity_head) {

        String target = NBTManager.Mob.getText(player_server, "spell_b3", "target");
        int radius = (int) NBTManager.Mob.getNumber(player_server, "spell_b3", "radius");
        int radius_ignore = (int) NBTManager.Mob.getNumber(player_server, "spell_b3", "radius_ignore");
        List<Entity> list = new ArrayList<>();

        if (target.equals("User") == true) {

            list = EntityManager.Population.getAreaAny((ServerLevel) entity_center.level(), entity_center.position(), radius, "", "", new String[]{Utils.Tag.getUser()});

        } else if (target.equals("Item and Experience Orb") == true) {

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

            return entity_target;

        }

        return null;

    }

    private static Entity getCurrentTarget (Entity entity_center) {

        return EntityManager.getByUUID((ServerLevel) entity_center.level(), NBTManager.Mob.getText(entity_center, "main", "target"));

    }

    private static void setTarget (Entity entity_center, Entity entity_target) {

        String uuid = "";

        if (entity_target != null) {

            uuid = entity_target.getStringUUID();

        }

        NBTManager.Mob.setText(entity_center, "main", "target", uuid, false);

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

    private static void resetDestination (Entity entity_center) {

        setDestination(entity_center, new Vec3(0, 0, 0));

    }

    private static void setPull (Entity entity_center, Entity entity_head, Entity entity_target) {

        if (entity_target.isNoGravity() == false) {

            NBTManager.Mob.setLogic(entity_center, "main", "is_target_no_gravity", true, false);
            entity_target.setNoGravity(true);

        }

        ParticleSpawner.createSingleEntity((ServerLevel) entity_center.level(), entity_head, 0, 0, 0, 1, 1, 1, 0.1, 20, "minecraft:campfire_signal_smoke");
        GameUtils.playSound((ServerLevel) entity_center.level(), entity_head.position(), (Math.random() * 1.5) + 0.5, 20, "minecraft:entity.ender_dragon.flap");
        resetDestination(entity_center);

    }

    private static void cancelPull (Entity entity_center, Entity entity_target) {

        setTarget(entity_center, null);

        if (NBTManager.Mob.getLogic(entity_center, "main", "is_target_no_gravity") == true) {

            NBTManager.Mob.setLogic(entity_center, "main", "is_target_no_gravity", false, false);
            entity_target.setNoGravity(false);

        }

    }

    private static boolean isPullBack (Entity entity_center) {

        Vec3 vec3 = getDestination(entity_center);
        return vec3.x == 0 && vec3.y == 0 && vec3.z == 0;

    }

}
