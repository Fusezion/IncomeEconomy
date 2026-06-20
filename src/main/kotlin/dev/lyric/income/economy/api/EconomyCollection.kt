package dev.lyric.income.economy.api

import org.bukkit.entity.Player
import kotlin.collections.iterator

data class EconomyCollection(
	val entries: List<EconomyEntry>
) {

	fun has(player: Player): Boolean {
		val entryMap = compactEntries()
		return entryMap.all { (providerKey, amount) ->
			val (providerId, argument) = providerKey
			val provider = ProviderRegistry.getProvider(providerId) ?: return@all false
			return@all provider.has(player, amount, argument)
		}
	}

	fun withdraw(player: Player) {
		for ((providerKey, amount) in compactEntries()) {
			val (providerId, argument) = providerKey
			val provider = ProviderRegistry.getProvider(providerId) ?: continue
			provider.withdraw(player, amount, argument)
		}
	}

	fun deposit(player: Player) {
		for ((providerKey, amount) in compactEntries()) {
			val (providerId, argument) = providerKey
			val provider = ProviderRegistry.getProvider(providerId) ?: continue
			provider.deposit(player, amount, argument)
		}
	}

	fun format(): String {
		val collection = compactEntries().mapNotNull { (providerKey, amount) ->
			val (providerId, argument) = providerKey
			val provider = ProviderRegistry.getProvider(providerId) ?: return@mapNotNull null
			if (argument != null && !provider.validateArgument(argument)) return@mapNotNull null
			return@mapNotNull provider.formatCurrency(amount, argument)
		}
		return collection.reduce { acc, string -> "$acc $string" }
	}

	private fun compactEntries(): Map<ProviderKey, Double> {
		val entryMap = mutableMapOf<ProviderKey, Double>()
		for ((providerKey, amount) in entries) {
			entryMap.merge(providerKey, amount, Double::plus)
		}
		return entryMap
	}

}
