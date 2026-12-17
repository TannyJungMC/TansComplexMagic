package tannyjung.tanscomplexmagic_handcode;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import tannyjung.tanscomplexmagic_core.game.EntityManager;
import tannyjung.tanscomplexmagic_handcode.systems.*;

public class HandcodeLoop {

    public static void tick (ServerLevel level_server) {

        for (Player player : EntityManager.Population.filterPlayer(EntityManager.Population.getEverywhereStatic(level_server, "", "", new String[]{Utils.Tag.getUser()}))) {

            Book.Fly.loopTick((ServerPlayer) player);
            SpellB.loopTick((ServerPlayer) player);
            SpellA1FalseDivination.loopTick((ServerPlayer) player);

        }

    }

    public static void second (ServerLevel level_server) {

        for (Player player : EntityManager.Population.filterPlayer(EntityManager.Population.getEverywhereStatic(level_server, "", "", new String[]{Utils.Tag.getUser()}))) {

            Book.TextDisplay.update((ServerPlayer) player);
            SpellB.loopSecond((ServerPlayer) player);
            SpellA1FalseDivination.loopSecond((ServerPlayer) player);

        }

    }

}
