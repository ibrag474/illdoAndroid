package com.batonstu.illdo.di.builders

import com.batonstu.illdo.MainActivity
import com.batonstu.illdo.di.modules.MainActivityModule
import com.batonstu.illdo.di.scopes.ActivityScope
import dagger.Module
import dagger.android.ContributesAndroidInjector

@Module
abstract class ActivityBuilder {

    @ContributesAndroidInjector(modules = [MainActivityModule::class, MainControllersBuilder::class])
    @ActivityScope
    abstract fun contributeMainActivity(): MainActivity
}