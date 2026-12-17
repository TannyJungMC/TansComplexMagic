package tannyjung.tanscomplexmagic_handcode.systems;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import tannyjung.tanscomplexmagic_core.game.*;

public class SpellB {

    public static void cancel (ServerPlayer player_server) {

        Entity entity_book = Book.Fly.get(player_server);

        if (entity_book != null) {

            Book.Fly.resetCustomLook(entity_book);

        }

        SpellB1TerritoryGuardian.cancel(player_server);
        SpellB2ShootingStar.cancel(player_server);
        SpellB3SeekingChain.cancel(player_server);
        SpellB4TerraFlattening.cancel(player_server);

    }

    public static void loopTick (ServerPlayer player_server) {

        Entity entity_book = Book.Fly.get(player_server);

        if (entity_book == null) {

            return;

        }

        String spell_b = NBTManager.Mob.getText(player_server, "main", "spell_b");

        if (spell_b.equals("Territory Guardian") == true) SpellB1TerritoryGuardian.loopTick(player_server, entity_book);
        if (spell_b.equals("Shooting Star") == true) SpellB2ShootingStar.loopTick(player_server, entity_book);
        if (spell_b.equals("Seeking Chain") == true) SpellB3SeekingChain.loopTick(player_server, entity_book);
        if (spell_b.equals("Terra Flattening") == true) SpellB4TerraFlattening.loopTick(player_server, entity_book);

    }

    public static void loopSecond (ServerPlayer player_server) {

        Entity entity_book = Book.Fly.get(player_server);

        if (entity_book == null) {

            return;

        }

        String spell_b = NBTManager.Mob.getText(player_server, "main", "spell_b");

        if (spell_b.equals("Territory Guardian") == true) SpellB1TerritoryGuardian.loopSecond(player_server, entity_book);
        if (spell_b.equals("Shooting Star") == true) SpellB2ShootingStar.loopSecond(player_server, entity_book);
        if (spell_b.equals("Seeking Chain") == true) SpellB3SeekingChain.loopSecond(player_server, entity_book);
        if (spell_b.equals("Terra Flattening") == true) SpellB4TerraFlattening.loopSecond(player_server, entity_book);

    }

}
