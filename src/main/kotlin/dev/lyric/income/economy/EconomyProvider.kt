package dev.lyric.income.economy

import org.bukkit.entity.Player
import java.text.NumberFormat

interface EconomyProvider {

	/**
	 * The identifier used for the provider
	 * @throws IllegalArgumentException If the identifier does not match `[a-z0-9_.-]`
	 */
	val identifier: String

	val displayName: String

	fun formatCurrency(amount: Double, argument: String?, style: NumberFormat.Style): String?

	fun withdraw(player: Player, amount: Double, argument: String?)

	fun deposit(player: Player, amount: Double, argument: String?)

	fun has(player: Player, amount: Double, argument: String?): Boolean

	fun argumentDisplayName(argument: String): String

	fun validateArgument(argument: String): Boolean

}
