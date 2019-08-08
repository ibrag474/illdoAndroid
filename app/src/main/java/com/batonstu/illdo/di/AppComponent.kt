package com.batonstu.illdo.di

import com.batonstu.illdo.IlldoApp
import com.batonstu.illdo.di.builders.ActivityBuilder
import com.batonstu.illdo.di.modules.ApiModule
import com.batonstu.illdo.di.modules.ApplicationModule
import com.ivianuu.contributer.annotations.AndroidInjectorKeyRegistry
import com.batonstu.illdo.di.scopes.AppScope
import com.ivianuu.contributer.conductor.ConductorInjectionModule
import com.ivianuu.contributer.conductor.ControllerKey
import dagger.Component
import dagger.Provides
import dagger.android.AndroidInjector
import dagger.android.support.AndroidSupportInjectionModule

@AppScope
@AndroidInjectorKeyRegistry(keys = [ControllerKey::class])
@Component(
    modules = [
        ActivityBuilder::class,
        ApplicationModule::class,
        ApiModule::class,
        AndroidSupportInjectionModule::class,
        ConductorInjectionModule::class
    ]
)

interface AppComponent : AndroidInjector<IlldoApp> {
    @Component.Builder
    abstract class Builder : AndroidInjector.Builder<IlldoApp>()
}