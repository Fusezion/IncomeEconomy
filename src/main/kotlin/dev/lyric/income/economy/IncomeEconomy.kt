package dev.lyric.income.economy

import dev.lyric.income.economy.provider.ExcellentEconomyProvider
import dev.lyric.income.economy.provider.ProviderRegistry
import org.bukkit.plugin.java.JavaPlugin
import su.nightexpress.excellenteconomy.api.ExcellentEconomyAPI

class IncomeEconomy : JavaPlugin() {

	companion object {
		lateinit var providerRegistry: ProviderRegistry
	}

	var excellentEconomyProvider: ExcellentEconomyProvider? = null

	override fun onEnable() {
		providerRegistry = ProviderRegistry()
		val serviceProvider = server.servicesManager.getRegistration(ExcellentEconomyAPI::class.java)
		if (serviceProvider != null) {
			excellentEconomyProvider = ExcellentEconomyProvider(serviceProvider.provider)
			providerRegistry.registerProvider(excellentEconomyProvider!!)
		}
	}

	override fun onDisable() {
		if (excellentEconomyProvider != null)
			providerRegistry.unregisterProvider(excellentEconomyProvider!!)
	}

}
