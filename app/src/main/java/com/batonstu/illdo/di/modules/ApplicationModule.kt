package com.batonstu.illdo.di.modules

import android.content.Context
import com.batonstu.illdo.IlldoApp
import com.batonstu.illdo.di.scopes.AppScope
import dagger.Module
import dagger.Provides

@Module
class ApplicationModule {

    @Provides
    @AppScope
    fun provideApplicationContext(app: IlldoApp): Context = app.applicationContext
}
