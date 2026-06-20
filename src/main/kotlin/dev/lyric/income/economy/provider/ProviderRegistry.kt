package dev.lyric.income.economy.provider

import dev.lyric.income.economy.api.EconomyProvider

class ProviderRegistry {

	private val providers = mutableMapOf<String, EconomyProvider>()

	fun registerProvider(provider: EconomyProvider) {
		providers[provider.identifier] = provider
	}

	fun unregisterProvider(provider: EconomyProvider) {
		providers.remove(provider.identifier)
	}

	fun unregisterProvider(providerId: String) {
		providers.remove(providerId)
	}

	fun hasProvider(providerId: String): Boolean = providers.containsKey(providerId)

	fun hasProvider(provider: EconomyProvider): Boolean = providers.containsValue(provider)

	fun getProvider(providerId: String): EconomyProvider? = providers[providerId]

	fun getProviders(): List<EconomyProvider> = providers.values.toList()

}