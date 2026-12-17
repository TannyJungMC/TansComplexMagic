package tannyjung.tanscomplexmagic_core.game;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import tannyjung.tanscomplexmagic_core.Core;
import tannyjung.tanscomplexmagic_core.outside.NetworkManager;
import tannyjung.tanscomplexmagic_core.outside.OutsideUtils;

import java.util.*;

public class ParticleSpawner {

    private static final int MAX_RADIUS = 256;

    private record Particle (int tick, double random, int entity_id, Vec3 vec3_block, Vec3 vec3_offset, double specialX, double specialY, double specialZ, double speed, int count, String id) {}
    private static final Map<Integer, List<ServerPlayer>> particles = new HashMap<>();
    private static final Set<Integer> continuous_auto_remove = new HashSet<>();

    private static void createSingle (ServerLevel level_server, int entity_id, Vec3 vec3_block, Vec3 vec3_offset, double specialX, double specialY, double specialZ, double speed, int count, String id) {

        CompoundTag tag = convertExportData(entity_id, vec3_block, vec3_offset, specialX, specialY, specialZ, speed, count, id);

        for (ServerPlayer scan : level_server.players()) {

            if (scan.position().distanceTo(vec3_block) > MAX_RADIUS) {

                continue;

            }

            NetworkManager.runClient(scan, "particle", "render", tag);

        }

    }

    public static void createSingleBlock (ServerLevel level_server, Vec3 vec3, double spreadX, double spreadY, double spreadZ, double speed, int count, String id) {

        createSingle(level_server, -1, vec3, new Vec3(0, 0, 0), spreadX, spreadY, spreadZ, speed, count, id);

    }

    public static void createSingleEntity (ServerLevel level_server, Entity entity, double offsetX, double offsetY, double offsetZ, double spreadX, double spreadY, double spreadZ, double speed, int count, String id) {

        if (entity == null) {

            return;

        }

        createSingle(level_server, entity.getId(), entity.position(), new Vec3(offsetX, offsetY, offsetZ), spreadX, spreadY, spreadZ, speed, count, id);

    }

    private static void createContinuous (int tick, double random, ServerLevel level_server, int entity_id, Vec3 vec3_block, Vec3 vec3_offset, Vec3 vec3_distance_test, double specialX, double specialY, double specialZ, double speed, int count, String id) {

        Particle particle = new Particle(tick, random, entity_id, vec3_block, vec3_offset, specialX, specialY, specialZ, speed, count, id);
        int key = particle.hashCode();
        List<ServerPlayer> list = null;

        CompoundTag tag = convertExportData(entity_id, vec3_block, vec3_offset, specialX, specialY, specialZ, speed, count, id);
        tag.putInt("tick", tick);
        tag.putDouble("random", random);

        for (ServerPlayer scan : level_server.players()) {

            if (scan.position().distanceTo(vec3_distance_test) > MAX_RADIUS) {

                continue;

            }

            list = particles.computeIfAbsent(key, create -> new ArrayList<>());

            if (list.contains(scan) == true) {

                continue;

            }

            list.add(scan);
            NetworkManager.runClient(scan, "particle", "add", tag);

        }

        // Auto Remove
        {

            continuous_auto_remove.add(key);

            Core.DelayWork.createBasicServerPre(tick, () -> {

                continuous_auto_remove.remove(key);

            });

            Core.DelayWork.createBasicServerPost(tick, () -> {

                if (continuous_auto_remove.contains(key) == false) {

                    removeContinuous(key);

                }

                continuous_auto_remove.remove(key);

            });

        }

    }

    public static void createContinuousBlockBasic (int tick, double random, ServerLevel level_server, Vec3 vec3, double spreadX, double spreadY, double spreadZ, double speed, int count, String id) {

        createContinuous(tick, random, level_server, 0, vec3, new Vec3(0, 0, 0), vec3, spreadX, spreadY, spreadZ, speed, count, id);

    }

    public static void createContinuousBlockRay (int tick, double random, ServerLevel level_server, Vec3 vec3, Vec3 vec3_offset, Vec3 vec3_facing, double speed, String id) {

        createContinuous(tick, random, level_server, 0, vec3, vec3, vec3_offset, vec3_facing.x, vec3_facing.y, vec3_facing.z, speed, 0, id);

    }

    public static void createContinuousEntityBasic (int tick, double random, ServerLevel level_server, Entity entity, double offsetX, double offsetY, double offsetZ, double spreadX, double spreadY, double spreadZ, double speed, int count, String id) {

        if (entity == null) {

            return;

        }

        createContinuous(tick, random, level_server, entity.getId(), new Vec3(0, 0, 0), new Vec3(offsetX, offsetY, offsetZ), entity.position(), spreadX, spreadY, spreadZ, speed, count, id);

    }

    public static void createContinuousEntityRay (int tick, double random, ServerLevel level_server, Entity entity, double offsetX, double offsetY, double offsetZ, Vec3 vec3_facing, double speed, String id) {

        if (entity == null) {

            return;

        }

        createContinuous(tick, random, level_server, entity.getId(), new Vec3(0, 0, 0), new Vec3(offsetX, offsetY, offsetZ), entity.position(), vec3_facing.x, vec3_facing.y, vec3_facing.z, speed, 0, id);

    }

    private static void removeContinuous (int key) {

        List<ServerPlayer> list = particles.get(key);

        if (list == null) {

            return;

        }

        particles.remove(key);
        CompoundTag tag = new CompoundTag();
        tag.putInt("key", key);

        for (ServerPlayer scan : list) {

            NetworkManager.runClient(scan, "particle", "remove", tag);

        }

    }

    private static CompoundTag convertExportData (int entity_id, Vec3 vec3_block, Vec3 vec3_offset, double specialX, double specialY, double specialZ, double speed, int count, String id) {

        CompoundTag tag = new CompoundTag();

        if (entity_id != 0) {

            tag.putInt("entity_id", entity_id);

        }

        if (vec3_block.x != 0) {

            tag.putDouble("posX", vec3_block.x);

        }

        if (vec3_block.y != 0) {

            tag.putDouble("posY", vec3_block.y);

        }

        if (vec3_block.z != 0) {

            tag.putDouble("posZ", vec3_block.z);

        }

        if (vec3_offset.x != 0) {

            tag.putDouble("offsetX", vec3_offset.x);

        }

        if (vec3_offset.y != 0) {

            tag.putDouble("offsetY", vec3_offset.y);

        }

        if (vec3_offset.z != 0) {

            tag.putDouble("offsetZ", vec3_offset.z);

        }

        if (specialX != 0) {

            tag.putDouble("specialX", specialX);

        }

        if (specialY != 0) {

            tag.putDouble("specialY", specialY);

        }

        if (specialZ != 0) {

            tag.putDouble("specialZ", specialZ);

        }

        if (speed != 0) {

            tag.putDouble("speed", speed);

        }

        if (count != 0) {

            tag.putInt("count", count);

        }

        tag.putString("id", id);
        return  tag;

    }

    public static class Client {

        private static final Map<Integer, Particle> particles = new HashMap<>();
        private static final Set<Integer> on_cooldown = new HashSet<>();

        public static void clear () {

            particles.clear();

        }

        public static void addContinuous (int tick, double random, int entity_id, Vec3 vec3_block, Vec3 vec3_offset, double specialX, double specialY, double specialZ, double speed, int count, String id) {

            Particle particle = new Particle(tick, random, entity_id, vec3_block, vec3_offset, specialX, specialY, specialZ, speed, count, id);
            particles.put(particle.hashCode(), particle);

        }

        public static void removeContinuous (Integer key) {

            particles.remove(key);
            on_cooldown.remove(key);

        }

        public static void loop (Player player) {

            if (particles.isEmpty() == true) {

                return;

            }

            for (Map.Entry<Integer, Particle> entry : particles.entrySet()) {

                if (on_cooldown.contains(entry.getKey()) == true) {

                    continue;

                } else {

                    if (entry.getValue().tick > 1) {

                        on_cooldown.add(entry.getKey());

                        Core.DelayWork.createBasicClientPre(entry.getValue().tick, () -> {

                            on_cooldown.remove(entry.getKey());

                        });

                    }

                }

                if (Math.random() >= entry.getValue().random) {

                    continue;

                }

                render(player, entry.getValue().entity_id, entry.getValue().vec3_block, entry.getValue().vec3_offset, entry.getValue().specialX, entry.getValue().specialY, entry.getValue().specialZ, entry.getValue().speed, entry.getValue().count, entry.getValue().id);

            }

        }

        public static void render (Player player, int entity_id, Vec3 vec3_block, Vec3 vec3_offset, double specialX, double specialY, double specialZ, double speed, int count, String id) {

            ParticleType<?> particle = player.level().registryAccess().registryOrThrow(Registries.PARTICLE_TYPE).get(ResourceLocation.parse(id));

            if (particle == null) {

                return;

            }

            Vec3 vec3 = null;

            if (vec3_block.x == 0 && vec3_block.y == 0 && vec3_block.z == 0) {

                Entity entity = player.level().getEntity(entity_id);

                if (entity == null) {

                    return;

                }

                vec3 = EntityManager.DirectionalPos.getOffset(entity, vec3_offset.x, vec3_offset.y, vec3_offset.z);

            } else {

                vec3 = vec3_block;

            }

            if (player.position().distanceTo(vec3) > MAX_RADIUS) {

                return;

            }

            Vec3 vec3_special = null;
            double spreadX = 0.0;
            double spreadY = 0.0;
            double spreadZ = 0.0;
            int count_loop = 0;

            if (count == 0) {

                count_loop = 1;

            } else {

                count_loop = count;

            }

            for (int loop = count_loop; loop > 0; loop--) {

                if (count == 0) {

                    vec3_special = new Vec3(specialX, specialY, specialZ).subtract(vec3).normalize().scale(speed);

                } else {

                    vec3_special = OutsideUtils.Calculation.randomSphereVec3(speed / 10.0);
                    spreadX = Math.random() * specialX;
                    spreadY = Math.random() * specialX;
                    spreadZ = Math.random() * specialX;

                    if (Math.random() < 0.5) {

                        spreadX = -spreadX;

                    }

                    if (Math.random() < 0.5) {

                        spreadY = -spreadY;

                    }

                    if (Math.random() < 0.5) {

                        spreadZ = -spreadZ;

                    }

                }

                player.level().addParticle((ParticleOptions) particle, true, vec3.x + spreadX, vec3.y + spreadY, vec3.z + spreadZ, vec3_special.x, vec3_special.y, vec3_special.z);

            }

        }

    }

}
