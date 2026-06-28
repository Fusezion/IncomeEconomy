package dev.lyric.income.economy.api

import org.bukkit.entity.Player
import kotlin.collections.iterator

data class EconomyCollection(
	val entries: List<EconomyEntry>
): Iterable<EconomyEntry> {

	fun has(player: Player): Boolean {
		val entryMap = getCompactedEntries()
		return entryMap.all { (providerKey, amount) ->
			val (providerId, argument) = providerKey
			val provider = EconomyAPI.getProvider(providerId) ?: return@all false
			return@all provider.has(player, amount, argument)
		}
	}

	fun withdraw(player: Player) {
		for ((providerKey, amount) in getCompactedEntries()) {
			val (providerId, argument) = providerKey
			val provider = EconomyAPI.getProvider(providerId) ?: continue
			provider.withdraw(player, amount, argument)
		}
	}

	fun deposit(player: Player) {
		for ((providerKey, amount) in getCompactedEntries()) {
			val (providerId, argument) = providerKey
			val provider = EconomyAPI.getProvider(providerId) ?: continue
			provider.deposit(player, amount, argument)
		}
	}

	/**
	 * Returns a merged formatted output of the economy entries contained.
	 * @param formatFunc The format the formatted strings are connected with.
	 */
	fun format(formatFunc: (String, String) -> String): String {
		val collection = getCompactedEntries().mapNotNull { (providerKey, amount) ->
			val (providerId, argument) = providerKey
			val provider = EconomyAPI.getProvider(providerId) ?: return@mapNotNull null
			if (argument != null && !provider.validateArgument(argument)) return@mapNotNull null
			return@mapNotNull provider.formatCurrency(amount, argument)
		}
		return collection.reduceOrNull(formatFunc) ?: ""
	}

	/**
	 * Returns a merged formatted output of the economy entries contained.
	 * By default, the entries are connected by a space between each.
	 */
	fun format(): String {
		return format { acc, string -> "$acc $string" }
	}

	/**
	 * Merges and compacts any entries of the same key together
	 */
	fun getCompactedEntries(): Map<ProviderKey, Double> {
		val entryMap = mutableMapOf<ProviderKey, Double>()
		for ((providerKey, amount) in entries) {
			entryMap.merge(providerKey, amount, Double::plus)
		}
		return entryMap
	}

	override fun iterator(): Iterator<EconomyEntry> {
		return entries.iterator()
	}

}
