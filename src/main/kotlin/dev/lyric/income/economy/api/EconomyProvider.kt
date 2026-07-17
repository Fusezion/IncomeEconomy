package dev.lyric.income.economy.api

import org.bukkit.entity.Player

interface EconomyProvider {

	/**
	 * The identifier used for the provider
	 * @throws IllegalArgumentException If the identifier does not match `[a-z0-9_.-]`
	 */
	val identifier: String

	val displayName: String

	fun formatCurrency(amount: Double, argument: String?): String?

	fun withdraw(player: Player, amount: Double, argument: String?)

	fun deposit(player: Player, amount: Double, argument: String?)

	fun get(player: Player, argument: String?): Double?

	fun difference(player: Player, amount: Double, argument: String?): Double?

	fun has(player: Player, amount: Double, argument: String?): Boolean

	fun argumentDisplayName(argument: String): String

	fun validateArgument(argument: String): Boolean

}