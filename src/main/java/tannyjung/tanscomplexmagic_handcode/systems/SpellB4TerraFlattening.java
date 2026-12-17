package tannyjung.tanscomplexmagic_handcode.systems;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import tannyjung.tanscomplexmagic_core.game.*;
import tannyjung.tanscomplexmagic_core.outside.OutsideUtils;

public class SpellB4TerraFlattening {

    public static void loopTick (ServerPlayer player_server, Entity entity_book) {

        String mode = NBTManager.Mob.getText(player_server, "spell_b4", "mode");

        if (mode.equals("Destroy") == false) {

            return;

        }

        if (Book.Fly.isModelOpen(entity_book) == false) {

            return;

        }

        if (Book.Fly.isUserLookAt(player_server, entity_book) == true) {

            return;

        }

        Vec3 vec3_start = getPointStart(entity_book);
        Vec3 vec3_end = getPointEnd(entity_book);
        Vec3 vec3_current = getPosCurrent(entity_book);

        if (vec3_start == null || vec3_end == null || vec3_current == null) {

            return;

        }

        BlockPos pos = null;
        double hardness = 0.0;
        Vec3 vec3_hit = null;

        int delay_start_break1 = 0;
        int delay_start_break2 = 0;
        double flame_particle_speed = 0.0;

        for (int repeat = 50; repeat > 0; repeat--) {

            pos = BlockPos.containing(vec3_current);
            hardness = BlockManager.getHardness(player_server.serverLevel(), pos);
            vec3_hit = EntityManager.DirectionalPos.getRay(entity_book, vec3_current, false).vec3();

            if (vec3_hit.distanceTo(entity_book.position()) > 20 || vec3_hit.distanceTo(vec3_current) > 1 || hardness < 0 ||  player_server.serverLevel().getBlockState(pos).isAir() == true) {

                vec3_current = getNextCurrent(entity_book, vec3_start, vec3_end, vec3_current);

                if (vec3_current == null) {

                    stopDestroy(entity_book);
                    return;

                }

                setPosCurrent(entity_book, vec3_current);
                continue;

            }

            Book.Fly.setCustomLook(entity_book, vec3_current);
            NBTManager.Mob.setLogic(entity_book, "spell_b4", "is_have_block", true, false);

            // Delay Start Break 1
            {

                delay_start_break1 = (int) NBTManager.Mob.getNumber(entity_book, "spell_b4", "delay_start_break1");

                if (delay_start_break1 < 10) {

                    NBTManager.Mob.setNumber(entity_book, "spell_b4", "delay_start_break1", delay_start_break1 + 1, false);
                    return;

                }

            }

            flame_particle_speed = OutsideUtils.Mathematical.shorterDouble(1, entity_book.position().distanceTo(vec3_current) / 12.5);
            ParticleSpawner.createContinuousEntityBasic(1, 1.0, player_server.serverLevel(), entity_book, 0, 0, 0.25, 0, 0, 0, 0.5, 1, "minecraft:soul_fire_flame");
            ParticleSpawner.createContinuousEntityRay(1, 1.0, player_server.serverLevel(), entity_book, 0, 0, 0.25, vec3_current, flame_particle_speed, "minecraft:soul_fire_flame");

            if (Math.random() < 0.25) {

                GameUtils.playSound(player_server.serverLevel(), entity_book.position(), (Math.random() * 0.5) + 0.5, 20, "minecraft:entity.illusioner.cast_spell");

            }

            // Delay Start Break 2
            {

                delay_start_break2 = (int) NBTManager.Mob.getNumber(entity_book, "spell_b4", "delay_start_break2");

                if (delay_start_break2 < 10) {

                    NBTManager.Mob.setNumber(entity_book, "spell_b4", "delay_start_break2", delay_start_break2 + 1, false);
                    return;

                }

            }

            GameUtils.spawnParticleBasic(player_server.serverLevel(), vec3_hit, 0, 0, 0, 0.1, 3, "minecraft:soul_fire_flame");

            if (Math.random() < 0.25) {

                GameUtils.playSound(player_server.serverLevel(), vec3_hit, (Math.random() * 1.5) + 0.5, 20, "minecraft:block.fire.extinguish");

            }

            breakBlock(entity_book, vec3_current, pos, hardness);
            break;

        }

    }

    public static void loopSecond (ServerPlayer player_server, Entity entity_book) {

        // Frame Particle
        {

            Vec3 vec3_A = getPointA(entity_book);
            Vec3 vec3_B = getPointB(entity_book);

            if (vec3_A != null) {

                GameUtils.spawnParticleBasic(player_server.serverLevel(), vec3_A, 0, 0, 0, 0, 3, "minecraft:cloud");

            }

            if (vec3_B != null) {

                GameUtils.spawnParticleBasic(player_server.serverLevel(), vec3_B, 0, 0, 0, 0, 3, "minecraft:sneeze");

            }

            if (vec3_A != null && vec3_B != null) {

                Vec3 vec3_start = getPointStart(entity_book);
                Vec3 vec3_end = getPointEnd(entity_book);

                if (vec3_start != null && vec3_end != null) {

                    for (double scanX = vec3_start.x; scanX > vec3_end.x; scanX--) {

                        GameUtils.spawnParticleBasic(player_server.serverLevel(), new Vec3(scanX, vec3_start.y, vec3_start.z), 0, 0, 0, 0, 1, "minecraft:end_rod");
                        GameUtils.spawnParticleBasic(player_server.serverLevel(), new Vec3(scanX, vec3_start.y, vec3_end.z), 0, 0, 0, 0, 1, "minecraft:end_rod");
                        GameUtils.spawnParticleBasic(player_server.serverLevel(), new Vec3(scanX, vec3_end.y, vec3_start.z), 0, 0, 0, 0, 1, "minecraft:end_rod");
                        GameUtils.spawnParticleBasic(player_server.serverLevel(), new Vec3(scanX, vec3_end.y, vec3_end.z), 0, 0, 0, 0, 1, "minecraft:end_rod");

                    }

                    for (double scanZ = vec3_start.z; scanZ > vec3_end.z; scanZ--) {

                        GameUtils.spawnParticleBasic(player_server.serverLevel(), new Vec3(vec3_start.x, vec3_start.y, scanZ), 0, 0, 0, 0, 1, "minecraft:end_rod");
                        GameUtils.spawnParticleBasic(player_server.serverLevel(), new Vec3(vec3_end.x, vec3_start.y, scanZ), 0, 0, 0, 0, 1, "minecraft:end_rod");
                        GameUtils.spawnParticleBasic(player_server.serverLevel(), new Vec3(vec3_start.x, vec3_end.y, scanZ), 0, 0, 0, 0, 1, "minecraft:end_rod");
                        GameUtils.spawnParticleBasic(player_server.serverLevel(), new Vec3(vec3_end.x, vec3_end.y, scanZ), 0, 0, 0, 0, 1, "minecraft:end_rod");

                    }

                    for (double scanY = vec3_start.y; scanY >= vec3_end.y; scanY--) {

                        GameUtils.spawnParticleBasic(player_server.serverLevel(), new Vec3(vec3_start.x, scanY, vec3_start.z), 0, 0, 0, 0, 1, "minecraft:end_rod");
                        GameUtils.spawnParticleBasic(player_server.serverLevel(), new Vec3(vec3_start.x, scanY, vec3_end.z), 0, 0, 0, 0, 1, "minecraft:end_rod");
                        GameUtils.spawnParticleBasic(player_server.serverLevel(), new Vec3(vec3_end.x, scanY, vec3_start.z), 0, 0, 0, 0, 1, "minecraft:end_rod");
                        GameUtils.spawnParticleBasic(player_server.serverLevel(), new Vec3(vec3_end.x, scanY, vec3_end.z), 0, 0, 0, 0, 1, "minecraft:end_rod");

                    }

                }

            }

        }

        Vec3 vec3_current = getPosCurrent(entity_book);

        if (vec3_current == null) {

            return;

        }

        Book.Fly.setCustomLook(entity_book, vec3_current);

    }

    public static void cancel (ServerPlayer player_server) {



    }

    public static void keyMode (ServerPlayer player_server) {

        String mode = NBTManager.Mob.getText(player_server, "spell_b4", "mode");

        if (mode.equals("Set Point A") == true) {

            mode = "Set Point B";

        } else if (mode.equals("Set Point B") == true) {

            mode = "Destroy";

        } else if (mode.equals("Destroy") == true) {

            mode = "Set Point A";
            
        }

        NBTManager.Mob.setText(player_server, "spell_b4", "mode", mode, true);

    }

    public static void keySet (ServerPlayer player_server) {

        Entity entity_book = Book.Fly.get(player_server);

        if (entity_book == null) {

            return;

        }

        String mode = NBTManager.Mob.getText(player_server, "spell_b4", "mode");

        if (mode.equals("Destroy") == true) {

            Vec3 vec3_current = getPosCurrent(entity_book);

            if (vec3_current == null) {

                startDestroy(entity_book);

            } else {

                stopDestroy(entity_book);

            }

        } else {

            Vec3 vec3 = entity_book.blockPosition().below().getCenter();

            if (mode.equals("Set Point A") == true) {

                setPointA(entity_book, vec3);

            } else if (mode.equals("Set Point B") == true) {

                setPointB(entity_book, vec3);

            }

        }

    }

    private static Vec3 getPointA (Entity entity_book) {

        double posX = NBTManager.Mob.getNumber(entity_book, "spell_b4", "pointAX");
        double posY = NBTManager.Mob.getNumber(entity_book, "spell_b4", "pointAY");
        double posZ = NBTManager.Mob.getNumber(entity_book, "spell_b4", "pointAZ");

        if (posX == 0 && posY == 0 && posZ == 0) {

            return null;

        } else {

            return new Vec3(posX, posY, posZ);

        }

    }

    private static void setPointA (Entity entity_book, Vec3 vec3) {

        NBTManager.Mob.setNumber(entity_book, "spell_b4", "pointAX", vec3.x, false);
        NBTManager.Mob.setNumber(entity_book, "spell_b4", "pointAY", vec3.y, false);
        NBTManager.Mob.setNumber(entity_book, "spell_b4", "pointAZ", vec3.z, false);

    }

    private static Vec3 getPointB (Entity entity_book) {

        double posX = NBTManager.Mob.getNumber(entity_book, "spell_b4", "pointBX");
        double posY = NBTManager.Mob.getNumber(entity_book, "spell_b4", "pointBY");
        double posZ = NBTManager.Mob.getNumber(entity_book, "spell_b4", "pointBZ");

        if (posX == 0 && posY == 0 && posZ == 0) {

            return null;

        } else {

            return new Vec3(posX, posY, posZ);

        }

    }

    private static void setPointB (Entity entity_book, Vec3 vec3) {

        NBTManager.Mob.setNumber(entity_book, "spell_b4", "pointBX", vec3.x, false);
        NBTManager.Mob.setNumber(entity_book, "spell_b4", "pointBY", vec3.y, false);
        NBTManager.Mob.setNumber(entity_book, "spell_b4", "pointBZ", vec3.z, false);

    }

    private static Vec3 getPointStart (Entity entity_book) {

        Vec3 vec3_A = getPointA(entity_book);

        if (vec3_A == null) {

            return null;

        }

        Vec3 vec3_B = getPointB(entity_book);

        if (vec3_B == null) {

            return null;

        }

        double startX = Math.max(vec3_A.x, vec3_B.x);
        double startY = Math.max(vec3_A.y, vec3_B.y);
        double startZ = Math.max(vec3_A.z, vec3_B.z);
        return new Vec3(startX, startY, startZ);

    }

    private static Vec3 getPointEnd (Entity entity_book) {

        Vec3 vec3_A = getPointA(entity_book);

        if (vec3_A == null) {

            return null;

        }

        Vec3 vec3_B = getPointB(entity_book);

        if (vec3_B == null) {

            return null;

        }

        double startX = Math.min(vec3_A.x, vec3_B.x);
        double startY = Math.min(vec3_A.y, vec3_B.y);
        double startZ = Math.min(vec3_A.z, vec3_B.z);
        return new Vec3(startX, startY, startZ);

    }

    private static Vec3 getPosCurrent (Entity entity_book) {

        double posX = NBTManager.Mob.getNumber(entity_book, "spell_b4", "currentX");
        double posY = NBTManager.Mob.getNumber(entity_book, "spell_b4", "currentY");
        double posZ = NBTManager.Mob.getNumber(entity_book, "spell_b4", "currentZ");

        if (posX == 0 && posY == 0 && posZ == 0) {

            return null;

        } else {

            return new Vec3(posX, posY, posZ);

        }

    }

    private static void setPosCurrent (Entity entity_book, Vec3 vec3) {

        NBTManager.Mob.setNumber(entity_book, "spell_b4", "currentX", vec3.x, false);
        NBTManager.Mob.setNumber(entity_book, "spell_b4", "currentY", vec3.y, false);
        NBTManager.Mob.setNumber(entity_book, "spell_b4", "currentZ", vec3.z, false);

    }

    private static void startDestroy (Entity entity_book) {

        Vec3 vec3 = getPointStart(entity_book);

        if (vec3 == null) {

            return;

        }

        Book.Fly.setCustomLook(entity_book, vec3);
        setPosCurrent(entity_book, vec3);
        NBTManager.Mob.setLogic(entity_book, "spell_b4", "is_have_block", false, false);

    }

    private static void stopDestroy (Entity entity_book) {

        Book.Fly.resetCustomLook(entity_book);
        setPosCurrent(entity_book, new Vec3(0, 0, 0));

    }

    private static Vec3 getNextCurrent (Entity entity_book, Vec3 vec3_start, Vec3 vec3_end, Vec3 vec3_current) {

        if (vec3_current.x > vec3_end.x) {

            return vec3_current.add(-1, 0, 0);

        }

        vec3_current = new Vec3(vec3_start.x, vec3_current.y, vec3_current.z);

        if (vec3_current.z > vec3_end.z) {

            return vec3_current.add(0, 0, -1);

        }

        vec3_current = new Vec3(vec3_current.x, vec3_current.y, vec3_start.z);

        if (vec3_current.y > vec3_end.y) {

            return vec3_current.add(0, -1, 0);

        }

        if (NBTManager.Mob.getLogic(entity_book, "spell_b4", "is_have_block") == true) {

            NBTManager.Mob.setLogic(entity_book, "spell_b4", "is_have_block", false, false);
            return vec3_start;

        }

        return null;

    }

    private static void breakBlock (Entity entity_book, Vec3 vec3_current, BlockPos pos, double hardness) {

        double break_speed_tick = NBTManager.Mob.getNumber(entity_book, "spell_b4", "break_speed_tick");

        if (break_speed_tick < hardness) {

            NBTManager.Mob.setNumber(entity_book, "spell_b4", "break_speed_tick", break_speed_tick + 5, false);
            return;

        } else {

            NBTManager.Mob.setNumber(entity_book, "spell_b4", "break_speed_tick", 0, false);

        }

        int break_progress = (int) NBTManager.Mob.getNumber(entity_book, "spell_b4", "break_progress");

        if (break_progress < 9) {

            Book.Fly.setCustomLook(entity_book, vec3_current);
            BlockManager.setBreakProgress((ServerLevel) entity_book.level(), pos, break_progress);
            NBTManager.Mob.setNumber(entity_book, "spell_b4", "break_progress", break_progress + 1, false);
            return;

        } else {

            NBTManager.Mob.setNumber(entity_book, "spell_b4", "break_progress", 0, false);

        }

        NBTManager.Mob.setNumber(entity_book, "spell_b4", "delay_start_break1", 0, false);
        NBTManager.Mob.setNumber(entity_book, "spell_b4", "delay_start_break2", 0, false);
        BlockManager.removeBasic((ServerLevel) entity_book.level(), pos, true);

    }

}
