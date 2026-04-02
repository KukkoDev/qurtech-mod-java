package com.github.kukkodev.qurtech

import com.github.kukkodev.qurtech.group.ModCreativeTabs
import net.fabricmc.api.ModInitializer

object QurTech : ModInitializer {
    private val logger = logger()
	const val MOD_ID = "qurtech"

	override fun onInitialize() {
		logger.info("QurTech Initialized!")

		// Items

		// Blocks

		// Other
		ModCreativeTabs.initialize()
	}
}