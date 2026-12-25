package examplepackage.features.root.impl.di

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.childContext
import examplepackage.features.root.impl.component.DefaultRootComponent
import examplepackage.features.root.impl.component.RootComponent
import examplepackage.features.root.impl.modal.component.DefaultRootBottomSheetComponent
import examplepackage.features.root.impl.screen.component.DefaultRootScreenComponent
import examplepackage.features.root.impl.screen.component.RootScreenComponent
import examplepackage.features.splash.api.component.SplashComponent

class RootFeatureModule(private val splashFactory: SplashComponent.Factory) {
    fun buildRootComponent(componentContext: ComponentContext): RootComponent {
        val rootBottomSheetComponent = DefaultRootBottomSheetComponent(
            componentContext = componentContext.childContext("RootBottomSheetComponent")
        )
        val rootScreenComponent = DefaultRootScreenComponent(
            componentContext = componentContext.childContext("RootScreenComponent"),
            childFactory = RootScreenComponent.Child.Factory { configuration, context ->
                when (configuration) {
                    is RootScreenComponent.Configuration.Splash -> RootScreenComponent.Child.Splash(
                        splashComponent = splashFactory.invoke(context)
                    )
                }
            }
        )
        return DefaultRootComponent(
            componentContext = componentContext,
            rootBottomSheetComponent = rootBottomSheetComponent,
            rootScreenComponent = rootScreenComponent
        )
    }
}
