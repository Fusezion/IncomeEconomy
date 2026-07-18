package dev.lyric.income.economy.api

import dev.lyric.income.economy.util.Transformer
import org.bukkit.entity.Player

data class EconomyEntry(
	val key: ProviderKey,
	var amount: Double
) {

	fun modify(transformer: Transformer<Double, Double>) {
		amount = transformer.transform(amount)
	}

	fun has(player: Player): Boolean {
		val (providerId, argument) = key
		return EconomyAPI.getProvider(providerId)?.has(player, amount, argument) ?: false
	}

	fun deposit(player: Player) {
		val (providerId, argument) = key
		EconomyAPI.getProvider(providerId)?.deposit(player, amount, argument)
	}

	fun withdraw(player: Player) {
		val (providerId, argument) = key
		EconomyAPI.getProvider(providerId)?.withdraw(player, amount, argument)
	}

	fun remaining(player: Player): EconomyEntry? {
		val (providerId, argument) = key
		val difference = EconomyAPI.getProvider(providerId)?.difference(player, amount, argument) ?: return null
		return EconomyEntry(key, difference)
	}

	fun format(): String? {
		val (providerId, argument) = key
		return EconomyAPI.getProvider(providerId)?.formatCurrency(amount, argument)
	}

}
