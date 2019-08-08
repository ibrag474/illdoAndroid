package com.batonstu.illdo.di.modules

import android.content.Context
import com.batonstu.illdo.api.AppService
import com.batonstu.illdo.di.scopes.AppScope
import dagger.Module
import dagger.Provides
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import javax.inject.Singleton
import retrofit2.Retrofit
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory
import retrofit2.converter.moshi.MoshiConverterFactory

@Module
class ApiModule {

    val base_url = "http://192.168.1.235:8080"

    @Provides
    @AppScope
    fun provideOkhttpClient(context: Context): OkHttpClient {
        val client = OkHttpClient.Builder()
        val interceptor = HttpLoggingInterceptor()
        interceptor.level = HttpLoggingInterceptor.Level.BODY
        client.addInterceptor(interceptor)
        return client.build()
    }

    @Provides
    @AppScope
    fun provideAppService(okhttpClient: OkHttpClient): AppService =
        provideRetrofit(okhttpClient).create(AppService::class.java)

    @Provides
    @Singleton
    fun provideRetrofit(okhttpClient: OkHttpClient): Retrofit {

        return Retrofit.Builder()
            .client(okhttpClient)
            .addConverterFactory(MoshiConverterFactory.create())
            .addCallAdapterFactory(RxJava2CallAdapterFactory.create())
            .baseUrl(base_url)
            .build()
    }
}