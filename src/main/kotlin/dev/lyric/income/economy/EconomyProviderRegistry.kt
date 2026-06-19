package dev.lyric.income.economy

object EconomyProviderRegistry {

	private val IDENTIFIER_REGEX: Regex = Regex("[a-z0-9_\\-.]+")
	private val providers: MutableMap<String, EconomyProvider> = mutableMapOf()

	fun register(provider: EconomyProvider) {
		require(IDENTIFIER_REGEX.matches(provider.identifier)) { "Provided identification must match $IDENTIFIER_REGEX" }
		providers[provider.identifier] = provider
	}

	fun unregister(provider: EconomyProvider) {
		providers.remove(provider.identifier)
	}

	fun get(providerId: String): EconomyProvider? = providers[providerId]

	fun contains(providerId: String): Boolean = providers.containsKey(providerId)

}
