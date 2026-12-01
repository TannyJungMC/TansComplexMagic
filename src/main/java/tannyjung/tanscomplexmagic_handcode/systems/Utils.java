package tannyjung.tanscomplexmagic_handcode.systems;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import tannyjung.tanscomplexmagic_core.Core;
import tannyjung.tanscomplexmagic_core.game.NBTManager;

import java.util.ArrayList;
import java.util.List;

public class Utils {

    public static boolean isUser (Player player) {

        return NBTManager.Mob.getLogic(player, "main", "is_user") == true;

    }

    public static boolean isMainKeyActive (ServerPlayer player_server) {

        return NBTManager.Mob.getLogic(player_server, "main", "is_main_key_active") == true;

    }

    public static class Tag {

        private static int getPlayerID (Player player) {

            return player.getUUID().hashCode();

        }

        public static String getUser () {

            return Core.mod_id_big + "_user";

        }

        public static String getAlly (Player player) {

            return Core.mod_id_big + "_ally_" + getPlayerID(player);

        }

        public static String getEnemy (Player player) {

            return "!" + getAlly(player);

        }

        public static String getSystemGeneral (String tag) {

            return Core.mod_id_big + "_" + tag;

        }

        public static String getSystemUser (Player player, String tag) {

            return getSystemGeneral(tag) + "_" + getPlayerID(player);

        }

        public static String[] convertSystemUser (Player player, String[] tags) {

            List<String> list = new ArrayList<>();
            list.add(Core.mod_id_big + "_system_" + getPlayerID(player));

            for (String scan : tags) {

                list.add(getSystemGeneral(scan));
                list.add(getSystemUser(player, scan));

            }

            return list.toArray(new String[]{});

        }

    }

}
