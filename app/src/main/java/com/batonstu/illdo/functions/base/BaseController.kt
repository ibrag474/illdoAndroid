package com.batonstu.illdo.functions.base

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.annotation.LayoutRes
import com.bluelinelabs.conductor.rxlifecycle2.RxController
import com.ivianuu.contributer.conductor.ConductorInjection
import kotlinx.android.extensions.LayoutContainer

abstract class BaseController : RxController(), LayoutContainer {

    @get:LayoutRes
    abstract var layoutId: Int
    val baseActivity: BaseActivity
        get() = activity as BaseActivity
    val context: Context
        get() = _containerView!!.context
    private var _containerView: View? = null
    override val containerView: View?
        get() = _containerView
    open val initialRetainViewMode: RetainViewMode = RetainViewMode.RELEASE_DETACH
    private var isRestoringState: Boolean = false

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup): View {
        inject()
        if (!isRestoringState) {
            onInitialCreate()
        }
        retainViewMode = initialRetainViewMode
        val view = inflater.inflate(layoutId, container, false).also {
            _containerView = it
        }
        onViewCreated(view)
        view.post {
            postViewCreated(view)
        }
        return view
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        isRestoringState = true
        inject()
        super.onRestoreInstanceState(savedInstanceState)
    }

    private fun inject() {
        try {
            ConductorInjection.inject(this)
        } catch (exception: NullPointerException) {
        } // TODO: Fix error
    }

    open fun onInitialCreate() {}
    open fun onViewCreated(view: View) {}
    open fun postViewCreated(view: View) {}

}