package dev.lyric.income.economy

import org.bukkit.entity.Player
import su.nightexpress.excellenteconomy.api.ExcellentEconomyAPI
import su.nightexpress.excellenteconomy.api.currency.operation.NotificationTarget
import su.nightexpress.excellenteconomy.api.currency.operation.OperationContext
import java.text.NumberFormat

class ExcellentEconomyProvider(
	private val economyAPI: ExcellentEconomyAPI
) : EconomyProvider {

	private val context = OperationContext.custom("IncomeEconomy")
		.silent()
		.silentFor(NotificationTarget.FILE_LOGGER, false)

	override val identifier: String = "excellenteconomy"

	override val displayName: String = "ExcellentEconomy"

	override fun formatCurrency(amount: Double, argument: String?, style: NumberFormat.Style): String? {
		if (argument == null || !validateArgument(argument)) return null
		val currency = economyAPI.getCurrency(argument)!!
		return when (style) {
			NumberFormat.Style.LONG -> currency.format(amount)
			NumberFormat.Style.SHORT -> currency.formatCompact(amount)
		}
	}

	override fun withdraw(player: Player, amount: Double, argument: String?) {
		if (argument == null || !validateArgument(argument)) return
		economyAPI.withdrawAsync(player.uniqueId, argument, amount, context)
	}

	override fun deposit(player: Player, amount: Double, argument: String?) {
		if (argument == null || !validateArgument(argument)) return
		economyAPI.depositAsync(player.uniqueId, argument, amount, context)
	}

	override fun has(player: Player, amount: Double, argument: String?): Boolean {
		if (argument == null || !validateArgument(argument)) return false
		return economyAPI.getBalance(player, argument) >= amount
	}

	override fun argumentDisplayName(argument: String): String {
		val currency = economyAPI.getCurrency(argument)!!
		return currency.name
	}

	override fun validateArgument(argument: String): Boolean {
		return economyAPI.hasCurrency(argument)
	}

}
