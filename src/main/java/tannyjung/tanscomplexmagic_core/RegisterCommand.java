package tannyjung.tanscomplexmagic_core;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;
import tannyjung.tanscomplexmagic_core.game.GameUtils;
import tannyjung.tanscomplexmagic_core.outside.custom.TXTFunction;
import tannyjung.tanscomplexmagic_core.outside.TimeUtils;
import tannyjung.tanscomplexmagic_core.outside.custom.CustomPackMain;
import tannyjung.tanscomplexmagic_handcode.HandcodeCommand;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RegisterCommand {

    public record Command (boolean is_for_all_players, Type type, String[] structure, Runnable runnable) {}
    public static ServerLevel level_server = null;
    public static ServerPlayer player_server = null;
    public static Vec3 vec3 = null;
    public static boolean input_logic = false;
    public static double input_number = 0.0;
    public static String input_text = "";

    public enum Type {

        BASIC,
        LOGIC,
        NUMBER,
        TEXT

    }

    public static void register (CommandDispatcher<CommandSourceStack> dispatcher) {

        List<Command> commands = new ArrayList<>();
        commands.addAll(Builtin.register());
        commands.addAll(HandcodeCommand.register());

        LiteralArgumentBuilder<CommandSourceStack> builder = null;
        boolean first = false;

        for (Command command : commands) {

            List<String> structure = new ArrayList<>(Arrays.stream(command.structure).toList().reversed());
            structure.add(Core.mod_id_big);

            if (command.type.equals(Type.BASIC) == true) {

                {

                    builder = Commands.literal(structure.getFirst()).executes(context -> {

                        runCommand(context, command);
                        return 0;

                    });

                }

            } else if (command.type.equals(Type.LOGIC) == true) {

                {

                    builder = Commands.literal(structure.getFirst()).then(Commands.argument(" Logic ", BoolArgumentType.bool()).executes(context -> {

                        input_logic = BoolArgumentType.getBool(context, " Logic ");
                        runCommand(context, command);
                        return 0;

                    }));

                }

            } else if (command.type.equals(Type.NUMBER) == true) {

                {

                    builder = Commands.literal(structure.getFirst()).then(Commands.argument(" Number ", DoubleArgumentType.doubleArg()).executes(context -> {

                        input_number = DoubleArgumentType.getDouble(context, " Number ");
                        runCommand(context, command);
                        return 0;

                    }));

                }

            } else if (command.type.equals(Type.TEXT) == true) {

                {

                    builder = Commands.literal(structure.getFirst()).then(Commands.argument(" Text ", StringArgumentType.greedyString()).executes(context -> {

                        input_text = StringArgumentType.getString(context, " Text ");
                        runCommand(context, command);
                        return 0;

                    }));

                }

            }

            first = true;

            for (String scan : structure) {

                if (first == true) {

                    first = false;
                    continue;

                }

                builder = Commands.literal(scan).then(builder);

            }

            dispatcher.register(builder);

        }

    }

    private static void runCommand (CommandContext<CommandSourceStack> context, Command command) {

        level_server = context.getSource().getLevel();
        player_server = context.getSource().getPlayer();
        vec3 = context.getSource().getPosition();
        int permission = 0;

        if (command.is_for_all_players == false) {

            permission = 1;

        }

        if (player_server.hasPermissions(permission) == true) {

            command.runnable.run();

        } else {

            GameUtils.sendChatMessagePrivate(player_server, "You must have server permission minimum level " + permission + " to use this command. If you're in singleplayer, try enable cheat mode or temporary open LAN. If you're in multiplayer, try give yourself OP or contact server admin. / red");

        }

    }

    private static class Builtin {

        private static List<Command> register () {

            List<Command> commands = new ArrayList<>();
            commands.add(new Command(false, Type.BASIC, new String[]{"restart"}, () -> Core.DataManagement.restart(level_server, true, true)));
            commands.add(new Command(false, Type.BASIC, new String[]{"command", "reset_timestamp_every"}, TimeUtils::resetTimestampEvery));
            commands.add(new Command(false, Type.BASIC, new String[]{"command", "txt_function"}, () -> TXTFunction.run(level_server, BlockPos.containing(vec3), input_text, true)));

            if (Core.have_custom_pack == true) {

                commands.add(new Command(false, Type.BASIC, new String[]{"pack", "check_update_main"}, () -> {

                    Core.thread.submit(() -> {

                        CustomPackMain.runCheckUpdate(level_server);

                    });

                }));

                commands.add(new Command(false, Type.BASIC, new String[]{"pack", "update_main"}, () -> {

                    Core.thread.submit(() -> {

                        CustomPackMain.runUpdate(level_server);

                    });

                }));

            }

            return commands;

        }

    }

}
