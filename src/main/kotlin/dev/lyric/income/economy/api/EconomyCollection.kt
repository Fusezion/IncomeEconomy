package dev.lyric.income.economy.api

import dev.lyric.income.economy.util.Consumer
import dev.lyric.income.economy.util.Transformer
import org.bukkit.entity.Player

data class EconomyCollection(
	val entries: List<EconomyEntry>
): Iterable<EconomyEntry> {

	fun has(player: Player): Boolean {
		return getCompactedCollection().all { it.has(player) }
	}

	fun withdraw(player: Player) {
		getCompactedCollection().forEach { it.withdraw(player) }
	}

	fun deposit(player: Player) {
		getCompactedCollection().forEach { it.deposit(player) }
	}

	fun remaining(player: Player): EconomyCollection? {
		val remaining = getCompactedCollection().mapNotNull { it.remaining(player) }
		if (remaining.isEmpty()) return null
		return EconomyCollection(remaining)
	}

	fun modify(transformer: Transformer<Double, Double>) {
		entries.forEach { entry -> entry.modify(transformer) }
	}

	fun modifyByEntry(transformer: Consumer<EconomyEntry>) {
		entries.forEach { transformer.accept(it) }
	}

	/**
	 * Returns a merged formatted output of the economy entries contained.
	 * @param joiner The format the formatted strings are joined with.
	 */
	fun format(joiner: (String, String) -> String): String {
		return getCompactedCollection().mapNotNull { it.format() }.reduceOrNull(joiner) ?: ""
	}

	/**
	 * Returns a merged formatted output of the economy entries contained.
	 * By default, the entries are joined by a space between each.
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

	fun getCompactedCollection(): EconomyCollection {
		val entries = getCompactedEntries().map { (key, amount) -> EconomyEntry(key, amount) }
		return EconomyCollection(entries)
	}

	override fun iterator(): Iterator<EconomyEntry> {
		return entries.iterator()
	}

	fun clone() : EconomyCollection {
		return EconomyCollection(this.entries.map(EconomyEntry::copy))
	}

}
