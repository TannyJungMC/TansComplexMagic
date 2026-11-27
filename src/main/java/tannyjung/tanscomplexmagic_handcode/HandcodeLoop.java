package tannyjung.tanscomplexmagic_handcode;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import tannyjung.tanscomplexmagic_core.game.EntityManager;
import tannyjung.tanscomplexmagic_core.game.GameUtils;
import tannyjung.tanscomplexmagic_handcode.systems.*;

import java.util.List;

public class HandcodeLoop {

    public static void tick (ServerLevel level_server) {

        List<Entity> list = EntityManager.Population.getEverywhereStatic(level_server, "", "", new String[]{Utils.Tag.getUser()});

        if (list.isEmpty() == true) {

            return;

        }

        for (ServerPlayer player_server : EntityManager.Population.filterPlayerServer(list)) {

            Book.Fly.loopTick(player_server);
            SpellB.loopTick(player_server);
            SpellA1.loopTick(player_server);

        }

    }

    public static void second (ServerLevel level_server) {

        List<Entity> list = EntityManager.Population.getEverywhereStatic(level_server, "", "", new String[]{Utils.Tag.getUser()});

        if (list.isEmpty() == true) {

            return;

        }

        for (ServerPlayer player_server : EntityManager.Population.filterPlayerServer(list)) {

            Book.TextDisplay.update(player_server);
            SpellB.loopSecond(player_server);
            SpellA1.loopSecond(player_server);

        }

    }

}
