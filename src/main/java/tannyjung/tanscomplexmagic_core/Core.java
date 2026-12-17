package tannyjung.tanscomplexmagic_core;

import net.minecraft.server.level.ServerLevel;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import tannyjung.tanscomplexmagic_core.game.EntityManager;
import tannyjung.tanscomplexmagic_core.game.GameUtils;
import tannyjung.tanscomplexmagic_core.game.ParticleSpawner;
import tannyjung.tanscomplexmagic_core.outside.*;
import tannyjung.tanscomplexmagic_core.outside.custom.Config;
import tannyjung.tanscomplexmagic_core.outside.custom.CustomPack;
import tannyjung.tanscomplexmagic_core.outside.NetworkManager;
import tannyjung.tanscomplexmagic_handcode.Handcode;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.*;

public class Core {

    public static Logger logger = null;
    public static ExecutorService thread = null;
    public static boolean global_locking = false;
    public static String path_folder_config = "";
    public static String path_folder_world_core = "";
    public static String path_folder_world_mod = "";

    public static String mod_name = "";
    public static String mod_id = "";
    public static String mod_id_big = "";
    public static String mod_id_short = "";
    public static String github_pack = "";
    public static String url_wiki = "";
    public static boolean have_custom_pack = false;
    public static boolean have_world_data = false;
    public static int data_structure_version_core = 0;
    public static String data_structure_version_data = "";
    public static String data_structure_version_pack = "";
    public static String main_pack_type = "";
    public static String main_pack_type_original = "";

    public static boolean main_pack_auto_check_update = false;
    public static boolean main_pack_wip = false;
    public static boolean developer_mode = false;

    public static void sync (String mod_name, String mod_id, String mod_id_short, String github_pack, String wiki, boolean have_custom_pack, boolean have_world_data, int data_structure_version_core, String data_structure_version_data, String data_structure_version_pack, String main_pack_type) {

        Core.mod_name = mod_name;
        Core.mod_id = mod_id;
        Core.mod_id_big = mod_id.toUpperCase();
        Core.mod_id_short = mod_id_short;
        Core.github_pack = github_pack;
        Core.url_wiki = wiki;
        Core.have_custom_pack = have_custom_pack;
        Core.have_world_data = have_world_data;
        Core.data_structure_version_core = data_structure_version_core;
        Core.data_structure_version_data = data_structure_version_data;
        Core.data_structure_version_pack = data_structure_version_pack;
        Core.main_pack_type = main_pack_type;
        Core.main_pack_type_original = main_pack_type;

    }

    public static void start () {

        Handcode.sync();
        logger = LogManager.getLogger(mod_id);
        path_folder_config = getGameDirectory() + "/config/" + mod_id;

        thread = Executors.newFixedThreadPool(1, runnable -> {

            Thread thread = new Thread(runnable);
            thread.setName(mod_id_big + "-thread");
            return thread;

        });

        DataMigration.runConfig();
        DataManagement.restart(null, true, true);

    }

    private static String getGameDirectory () {

        /*
        (1.20.1)
        return String game_directory = net.minecraftforge.fml.loading.FMLPaths.GAMEDIR.get().toString();
        (1.21.1)
        return path_folder_config = net.neoforged.fml.loading.FMLPaths.GAMEDIR.get().toString();
        */
        return path_folder_config = net.neoforged.fml.loading.FMLPaths.GAMEDIR.get().toString();

    }

    public static class DataManagement {

        public static void restart (ServerLevel level_server, boolean message, boolean config) {

            Runnable runnable = () -> {

                // Start Message
                {

                    if (message == true && config == true) {

                        if (level_server != null) {

                            GameUtils.sendChatMessage(level_server, "Restarting the mod... / gray");

                        }

                    }

                }

                String cache_size = "";

                if (config == true) {

                    cache_size = CacheManager.clear();
                    regenerateConfigFolder(level_server);

                }

                // End Message
                {

                    if (message == true && config == true) {

                        CustomPack.Error2.sendMessage(level_server);

                        if (level_server != null) {

                            GameUtils.sendChatMessage(level_server, "Restarted and cleared main caches about " + cache_size + " / gray");

                        }

                    }

                }

            };

            if (level_server == null) {

                runnable.run();

            } else {

                thread.submit(() -> {

                    GlobalLocking.test();
                    GlobalLocking.lock();

                    Core.DelayWork.createAsync(20, () -> {

                        runnable.run();
                        EntityManager.Population.refresh();
                        GlobalLocking.unlock();

                    });

                });

            }

        }

        private static void regenerateConfigFolder (ServerLevel level_server) {

            // Config File
            {

                Config.repair(Handcode.Config.repair());
                Map<String, String> data = Config.getValues(path_folder_config + "/config.txt");
                Handcode.Config.apply(data);

                if (have_custom_pack == true) {

                    FileManager.createEmptyFile(path_folder_config + "/custom_packs", true);
                    main_pack_auto_check_update = Boolean.parseBoolean(data.get("main_pack_auto_check_update"));
                    main_pack_wip = Boolean.parseBoolean(data.get("main_pack_wip"));

                    if (main_pack_wip == true) {

                        main_pack_type = "wip";

                    } else {

                        main_pack_type = main_pack_type_original;

                    }

                }

                developer_mode = Boolean.parseBoolean(data.get("developer_mode"));

            }

            NetworkManager.Debug.restart();

            Handcode.organizeCustomPack();
            Handcode.repairData(level_server);

        }

    }

    public static class GlobalLocking {

        private static final Object lock = new Object();

        public static void lock () {

            global_locking = true;

        }

        public static void unlock () {

            synchronized (lock) {

                global_locking = false;
                lock.notifyAll();

            }

        }

        public static void test () {

            synchronized (lock) {

                while (global_locking == true) {

                    try {

                        lock.wait();

                    } catch (Exception exception) {

                        OutsideUtils.exception(new Exception(), exception, "");
                        return;

                    }

                }

            }

        }

    }

    public static class DelayWork {

        public static void createBasicClientPre (int tick, Runnable work) {

            Storage.work_client_pre.add(new AbstractMap.SimpleEntry<>(work, tick));

        }

        public static void createBasicClientPost (int tick, Runnable work) {

            Storage.work_client_post.add(new AbstractMap.SimpleEntry<>(work, tick));

        }

        public static void createBasicServerPre (int tick, Runnable work) {

            Storage.work_server_pre.add(new AbstractMap.SimpleEntry<>(work, tick));

        }

        public static void createBasicServerPost (int tick, Runnable work) {

            Storage.work_server_post.add(new AbstractMap.SimpleEntry<>(work, tick));

        }

        public static void createAsync (int tick, Runnable work) {

            Storage.thread.schedule(work, tick * 50L, TimeUnit.MILLISECONDS);

        }
        
        public static class Storage {

            private static final Collection<AbstractMap.SimpleEntry<Runnable, Integer>> work_client_pre = new ConcurrentLinkedQueue<>();
            private static final Collection<AbstractMap.SimpleEntry<Runnable, Integer>> work_client_post = new ConcurrentLinkedQueue<>();
            private static final Collection<AbstractMap.SimpleEntry<Runnable, Integer>> work_server_pre = new ConcurrentLinkedQueue<>();
            private static final Collection<AbstractMap.SimpleEntry<Runnable, Integer>> work_server_post = new ConcurrentLinkedQueue<>();
            private static final ScheduledExecutorService thread = Executors.newScheduledThreadPool(1);
            
            public static void tick (boolean is_client, boolean is_post) {

                Collection<AbstractMap.SimpleEntry<Runnable, Integer>> works = null;

                if (is_client == true) {

                    if (is_post == true) {

                        works = work_client_post;

                    } else {

                        works = work_client_pre;

                    }

                } else {

                    if (is_post == true) {

                        works = work_server_post;

                    } else {

                        works = work_server_pre;

                    }

                }

                int lowest = 0;

                if (is_post == false) {

                    lowest = 1;

                }

                for (AbstractMap.SimpleEntry<Runnable, Integer> work : works) {

                    work.setValue(work.getValue() - 1);

                    if (work.getValue() >= lowest) {

                        continue;

                    }

                    work.getKey().run();
                    works.remove(work);

                }

            }

        }

    }
    
}