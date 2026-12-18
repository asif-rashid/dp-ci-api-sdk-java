package com.chemicalinsightsapi

import com.chemicalinsightsapi.servers.DefaultServerConfiguration
import com.chemicalinsightsapi.servers.QuaternaryServerConfiguration
import com.chemicalinsightsapi.servers.SecondaryServerConfiguration
import com.chemicalinsightsapi.servers.TertiaryServerConfiguration

class ServerConfiguration
private constructor(
    val default_: DefaultServerConfiguration,
    val secondary: SecondaryServerConfiguration,
    val tertiary: TertiaryServerConfiguration,
    val quaternary: QuaternaryServerConfiguration,
) {

    class Builder {
        private var default_: DefaultServerConfiguration = DefaultServerConfiguration.default()
        private var secondary: SecondaryServerConfiguration = SecondaryServerConfiguration.default()
        private var tertiary: TertiaryServerConfiguration = TertiaryServerConfiguration.default()
        private var quaternary: QuaternaryServerConfiguration =
            QuaternaryServerConfiguration.default()

        fun default_(default_: DefaultServerConfiguration): Builder = apply {
            this.default_ = default_
        }

        fun secondary(secondary: SecondaryServerConfiguration): Builder = apply {
            this.secondary = secondary
        }

        fun tertiary(tertiary: TertiaryServerConfiguration): Builder = apply {
            this.tertiary = tertiary
        }

        fun quaternary(quaternary: QuaternaryServerConfiguration): Builder = apply {
            this.quaternary = quaternary
        }

        fun build(): ServerConfiguration =
            ServerConfiguration(default_, secondary, tertiary, quaternary)
    }

    companion object {
        @JvmStatic fun builder(): Builder = Builder()

        @JvmStatic fun default(): ServerConfiguration = builder().build()
    }
}
