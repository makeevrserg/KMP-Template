package examplepackage.services.core.di

import com.russhwolf.settings.Settings
import com.russhwolf.settings.SharedPreferencesSettings
import ru.astrainteractive.klibs.mikro.platform.PlatformConfiguration

internal actual fun buildSettings(configuration: PlatformConfiguration): Settings {
    return SharedPreferencesSettings.Factory(configuration.applicationContext)
        .create("SETTINGS")
}
