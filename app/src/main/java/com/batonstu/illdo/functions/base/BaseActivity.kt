package com.batonstu.illdo.functions.base

import android.os.Bundle
import com.batonstu.illdo.R
import com.bluelinelabs.conductor.Conductor
import com.bluelinelabs.conductor.Controller
import com.bluelinelabs.conductor.Router
import com.bluelinelabs.conductor.RouterTransaction
import com.ivianuu.contributer.conductor.HasControllerInjector
import dagger.android.AndroidInjector
import dagger.android.DispatchingAndroidInjector
import dagger.android.support.DaggerAppCompatActivity
import kotlinx.android.synthetic.main.activity_base.*
import javax.inject.Inject

abstract class BaseActivity : DaggerAppCompatActivity(), HasControllerInjector {

    @Inject
    lateinit var controllerInjector: DispatchingAndroidInjector<Controller>

    override fun controllerInjector(): AndroidInjector<Controller> = controllerInjector

    abstract val rootController: Controller?
    var rootRouter: Router? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        rootController?.let { controller ->
            setContentView(R.layout.activity_base)
            rootRouter = Conductor.attachRouter(this, baseView, savedInstanceState).apply {
                if (!hasRootController()) {
                    setRoot(RouterTransaction.with(controller))
                }
            }
        }
    }


    override fun onBackPressed() {
        val router = rootRouter
        if (router != null) {
            if (!router.handleBack()) {
                super.onBackPressed()
            }
        } else {
            super.onBackPressed()
        }
    }
}