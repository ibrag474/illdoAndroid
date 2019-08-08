package com.batonstu.illdo.di.builders

import com.batonstu.illdo.functions.jobs.JobsController
import com.batonstu.illdo.functions.login.LoginController
import dagger.Module
import dagger.android.ContributesAndroidInjector

@Module(includes = [GlobalControllersBuilder::class])
abstract class MainControllersBuilder {

    @ContributesAndroidInjector
    abstract fun jobsController(): JobsController

    @ContributesAndroidInjector
    abstract fun loginController(): LoginController
}