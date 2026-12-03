package tannyjung.tanscomplexmagic_core.outside;

import tannyjung.tanscomplexmagic_core.Core;
import tannyjung.tanscomplexmagic_handcode.Handcode;

public class DataMigration {

    public static void runConfig () {

        String path = Core.path_folder_config + "/dev/version.txt";
        String version = getVersion(path);

        if (version.isEmpty() == false) {

            Handcode.DataMigration.runConfig(version);

        }

        FileManager.writeTXT(path, Core.data_structure_version_data, false);

    }

    public static void runWorld () {

        String path = Core.path_folder_world_mod + "/version.txt";
        String version = getVersion(path);

        if (version.isEmpty() == false) {

            Handcode.DataMigration.runWorld(version);

        }

        FileManager.writeTXT(path, Core.data_structure_version_data, false);

    }

    private static String getVersion (String path) {

        String version = "";

        for (String scan : FileManager.readTXT(path)) {

            if (scan.startsWith("data_structure_version = ") == false) {

                continue;

            }

            version = scan.substring("data_structure_version = ".length());
            break;

        }

        return version;

    }

}
