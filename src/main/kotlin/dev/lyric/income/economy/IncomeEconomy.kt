package dev.lyric.income.economy

import org.bukkit.plugin.java.JavaPlugin
import su.nightexpress.excellenteconomy.api.ExcellentEconomyAPI

class IncomeEconomy : JavaPlugin() {

	var excellentEconomyProvider: ExcellentEconomyProvider? = null

	override fun onEnable() {
		val serviceProvider = server.servicesManager.getRegistration(ExcellentEconomyAPI::class.java)
		if (serviceProvider != null) {
			excellentEconomyProvider = ExcellentEconomyProvider(serviceProvider.provider)
			EconomyProviderRegistry.unregister(excellentEconomyProvider!!)
		}
	}

	override fun onDisable() {
		if (excellentEconomyProvider != null)
			EconomyProviderRegistry.unregister(excellentEconomyProvider!!)
	}

}
