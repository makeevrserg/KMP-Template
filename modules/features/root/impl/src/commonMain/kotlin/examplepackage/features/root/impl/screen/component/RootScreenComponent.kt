package examplepackage.features.root.impl.screen.component

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.value.Value
import com.arkivanov.essenty.backhandler.BackHandlerOwner
import examplepackage.features.splash.api.component.SplashComponent
import kotlinx.serialization.Serializable

interface RootScreenComponent : BackHandlerOwner {
    val childStack: Value<ChildStack<*, Child>>

    fun push(configuration: Configuration)
    fun replaceCurrent(configuration: Configuration)
    fun replaceAll(configuration: Configuration)
    fun pop()

    sealed interface Child {
        class Splash(val splashComponent: SplashComponent) : Child

        fun interface Factory {
            operator fun invoke(configuration: Configuration, componentContext: ComponentContext): Child
        }
    }

    @Serializable
    sealed interface Configuration {
        @Serializable
        data object Splash : Configuration
    }
}
