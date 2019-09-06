package com.batonstu.illdo.di.modules

import android.content.Context
import android.content.Intent
import androidx.core.content.ContextCompat.startActivity
import com.batonstu.illdo.api.AppService
import com.batonstu.illdo.api.LoginService
import com.batonstu.illdo.di.scopes.AppScope
import com.batonstu.illdo.utils.PreferenceUtils
import dagger.Module
import dagger.Provides
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory
import retrofit2.converter.moshi.MoshiConverterFactory
import javax.inject.Singleton
import com.batonstu.illdo.BuildConfig
import com.batonstu.illdo.LoginActivity

@Module
class ApiModule {

    val base_url = "http://192.168.1.235:8080"

    @Provides
    @AppScope
    fun provideOkhttpClient(context: Context): OkHttpClient {
        val client = OkHttpClient.Builder()
        client.addInterceptor(getHeaderInterceptor(context))
        client.addInterceptor(getUnauthorizedErrorInterceptor(context))
        val interceptor = HttpLoggingInterceptor()
        interceptor.level = HttpLoggingInterceptor.Level.BODY
        client.addInterceptor(interceptor)
        return client.build()
    }

    @Provides
    @AppScope
    fun provideLoginService(okhttpClient: OkHttpClient): LoginService =
        provideRetrofit(okhttpClient).create(LoginService::class.java)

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

    private fun getHeaderInterceptor(context: Context): Interceptor {
        return Interceptor { chain ->
            val requestBuilder = chain.request().newBuilder()
            requestBuilder.header("Content-Type", "application/json")
            requestBuilder.header("Accept", "application/json")
            requestBuilder.header("X-Device-Type", "Android")
            requestBuilder.header("X-App-Version", BuildConfig.VERSION_NAME)
            PreferenceUtils.getToken(context)?.let {
                requestBuilder.header("Token", it)
            }
            chain.proceed(requestBuilder.build())
        }
    }
    private fun getUnauthorizedErrorInterceptor(context: Context): Interceptor {
        return Interceptor { chain ->
            val request = chain.request()
            val response = chain.proceed(request)
            if (response.code() == 401) {
                PreferenceUtils.deleteToken(context)
                val intent = Intent(context, LoginActivity::class.java)
                startActivity(context, intent, null)
            }
            response
        }
    }
}
