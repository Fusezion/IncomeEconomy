package dev.lyric.income.economy.api

import dev.lyric.income.economy.IncomeEconomy

object EconomyAPI {

	fun register(provider: EconomyProvider) {
		IncomeEconomy.providerRegistry.registerProvider(provider)
	}

	fun unregister(provider: EconomyProvider) {
		IncomeEconomy.providerRegistry.unregisterProvider(provider)
	}

	fun unregister(providerId: String) {
		IncomeEconomy.providerRegistry.unregisterProvider(providerId)
	}

	fun getProvider(providerId: String) = IncomeEconomy.providerRegistry.getProvider(providerId)

	fun getProviders(): List<EconomyProvider> = IncomeEconomy.providerRegistry.getProviders()

	fun hasProvider(providerId: String): Boolean = IncomeEconomy.providerRegistry.hasProvider(providerId)

	fun hasProvider(provider: EconomyProvider): Boolean = IncomeEconomy.providerRegistry.hasProvider(provider)

	fun parseProviderKey(providerKey: String): ProviderKey {
		val parts = providerKey.split(":", limit = 2)
		return ProviderKey(parts[0], parts[1])
	}

	fun parseEconomyEntry(providerKey: String, amount: Double): EconomyEntry {
		val providerKey = parseProviderKey(providerKey)
		return EconomyEntry(providerKey, amount)
	}

	fun parseEconomyCollection(values: Map<String, Double>): EconomyCollection {
		val entries = values.map { parseEconomyEntry(it.key, it.value) }
		return EconomyCollection(entries)
	}

}