package tannyjung.tanscomplexmagic_core.outside.network;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.nbt.*;
import net.minecraft.world.entity.player.Player;
import tannyjung.tanscomplexmagic_core.game.NBTManager;
import tannyjung.tanscomplexmagic_core.game.screen.GUIScreen;

public class NetworkBuiltInClient {

    public static void run (Player player, String category, String name, CompoundTag extra) {

        if (category.equals("gui") == true) {

            {

                if (name.equals("sync") == true) {

                    GUIScreen.sync((LocalPlayer) player);

                } else if (name.equals("refresh") == true) {

                    GUIScreen.setRefreshQueue();

                }

            }

        } else if (category.equals("nbt") == true) {

            {

                if (name.equals("sync") == true) {

                    NBTManager.Mob.merge(player, extra, false);

                } else if (name.startsWith("list_") == true) {

                    {

                        if (name.equals("list_set") == true) {

                            String tag_category = extra.getString("tag_category");
                            String tag_name = extra.getString("tag_name");
                            ListTag tag_value = extra.getList("tag_value", Tag.TAG_STRING);
                            NBTManager.Mob.setListSpecificMultiple(player, tag_category, tag_name, tag_value, false);

                        } else if (name.equals("list_add") == true) {

                            String tag_category = extra.getString("tag_category");
                            String tag_name = extra.getString("tag_name");
                            ListTag tag_value = extra.getList("tag_value", Tag.TAG_STRING);
                            NBTManager.Mob.addListMultiple(player, tag_category, tag_name, tag_value, false);

                        } else if (name.equals("list_remove") == true) {

                            String tag_category = extra.getString("tag_category");
                            String tag_name = extra.getString("tag_name");
                            ListTag tag_value = extra.getList("tag_value", Tag.TAG_INT);
                            NBTManager.Mob.removeListMultiple(player, tag_category, tag_name, tag_value, false);

                        }

                        GUIScreen.setRefreshQueue();

                    }

                }

            }

        }

    }

}
