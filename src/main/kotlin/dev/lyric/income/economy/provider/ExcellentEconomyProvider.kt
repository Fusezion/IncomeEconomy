package dev.lyric.income.economy.provider

import dev.lyric.income.economy.api.EconomyProvider
import org.bukkit.entity.Player
import su.nightexpress.excellenteconomy.api.ExcellentEconomyAPI
import su.nightexpress.excellenteconomy.api.currency.operation.NotificationTarget
import su.nightexpress.excellenteconomy.api.currency.operation.OperationContext

class ExcellentEconomyProvider(
	private val economyAPI: ExcellentEconomyAPI
) : EconomyProvider {

	private val context = OperationContext.custom("IncomeEconomy")
		.silent()
		.silentFor(NotificationTarget.FILE_LOGGER, false)

	override val identifier: String = "excellenteconomy"

	override val displayName: String = "ExcellentEconomy"

	override fun formatCurrency(amount: Double, argument: String?): String? {
		if (argument == null || !validateArgument(argument)) return null
		val currency = economyAPI.getCurrency(argument)!!
		return currency.format(amount)
	}

	override fun withdraw(player: Player, amount: Double, argument: String?) {
		if (argument == null || !validateArgument(argument)) return
		economyAPI.withdraw(player, argument, amount, context)
	}

	override fun deposit(player: Player, amount: Double, argument: String?) {
		if (argument == null || !validateArgument(argument)) return
		economyAPI.deposit(player, argument, amount, context)
	}

	override fun get(player: Player, argument: String?): Double? {
		if (argument == null || !validateArgument(argument)) return null
		val amount = economyAPI.getBalance(player, argument)
		return amount
	}

	override fun difference(player: Player, amount: Double, argument: String?): Double? {
		if (argument == null || !validateArgument(argument)) return null
		val playerAmount = get(player, argument) ?: return null
		val difference = amount - playerAmount
		return if (difference <= 0) null else difference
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