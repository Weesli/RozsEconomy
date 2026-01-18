package net.weesli;

import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.arguments.system.RequiredArg;
import com.hypixel.hytale.server.core.command.system.arguments.types.ArgTypes;
import com.hypixel.hytale.server.core.command.system.basecommands.CommandBase;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import net.weesli.model.User;
import org.jetbrains.annotations.NotNull;

public class EconomyCommand extends CommandBase {

    public EconomyCommand() {
        super("money", "Base command for RozsEconomy");

        this.addSubCommand(new MoneyAddCommand());
        this.addSubCommand(new MoneyRemoveCommand());
        this.addSubCommand(new MoneySetCommand());
    }

    @Override
    @SuppressWarnings("removal")
    protected void executeSync(@NotNull CommandContext context) {
        if (context.isPlayer()) {
            Player player = context.senderAs(Player.class);
            User user = User.get(player.getUuid());
            String balanceMsg = EconomyPlugin.getInstance().getConfigManager().getConfig().messages.money
                    .replaceAll("<balance>", user.getBalance().toString());
            player.sendMessage(Message.raw(balanceMsg));
        } else {
            context.sender().sendMessage(Message.raw("This command is only runnable by Player!"));
        }
    }

    public static class MoneyAddCommand extends CommandBase {
        private final RequiredArg<PlayerRef> playerArg;
        private final RequiredArg<Float> amountArg;

        public MoneyAddCommand() {
            super("add", "Add money to a player");
            playerArg = this.withRequiredArg("player", "target player", ArgTypes.PLAYER_REF);
            amountArg = this.withRequiredArg("amount", "amount to add", ArgTypes.FLOAT);
        }

        @Override
        protected void executeSync(@NotNull CommandContext context) {
            if (!context.sender().hasPermission("rozseconomy.admin")){
                context.sender().sendMessage(Message.raw("You don't permission for this command!"));
                return;
            }
            PlayerRef ref = this.playerArg.get(context);
            Float amount = this.amountArg.get(context);

            User user = User.get(ref.getUuid());
            user.addBalance(amount);

            context.sender().sendMessage(Message.raw(amount + " added to " + ref.getUsername() + "'s balance."));
        }
    }

    public static class MoneyRemoveCommand extends CommandBase {
        private final RequiredArg<PlayerRef> playerArg;
        private final RequiredArg<Float> amountArg;

        public MoneyRemoveCommand() {
            super("remove", "Remove money from a player");
            playerArg = this.withRequiredArg("player", "target player", ArgTypes.PLAYER_REF);
            amountArg = this.withRequiredArg("amount", "amount to remove", ArgTypes.FLOAT);
        }

        @Override
        protected void executeSync(@NotNull CommandContext context) {
            if (!context.sender().hasPermission("rozseconomy.admin")){
                context.sender().sendMessage(Message.raw("You don't permission for this command!"));
                return;
            }
            PlayerRef ref = this.playerArg.get(context);
            Float amount = this.amountArg.get(context);

            User user = User.get(ref.getUuid());
            if (user.getBalance() < amount) {
                context.sender().sendMessage(Message.raw("Player doesn't have enough money!"));
                return;
            }

            user.removeBalance(amount);
            context.sender().sendMessage(Message.raw( amount + " removed from " + ref.getUsername() + "'s balance."));
        }
    }

    public static class MoneySetCommand extends CommandBase {
        private final RequiredArg<PlayerRef> playerArg;
        private final RequiredArg<Float> amountArg;

        public MoneySetCommand() {
            super("set", "Set a player's balance");
            playerArg = this.withRequiredArg("player", "target player", ArgTypes.PLAYER_REF);
            amountArg = this.withRequiredArg("amount", "new balance", ArgTypes.FLOAT);
        }

        @Override
        protected void executeSync(@NotNull CommandContext context) {
            if (!context.sender().hasPermission("rozseconomy.admin")){
                context.sender().sendMessage(Message.raw("You don't permission for this command!"));
                return;
            }
            PlayerRef ref = this.playerArg.get(context);
            Float amount = this.amountArg.get(context);

            if (amount < 0) {
                context.sender().sendMessage(Message.raw("Amount cannot be negative!"));
                return;
            }

            User user = User.get(ref.getUuid());
            user.setBalance(amount);

            context.sender().sendMessage(Message.raw(ref.getUsername() + "'s balance set to " + amount + "."));
        }
    }
}