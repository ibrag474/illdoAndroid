package com.batonstu.illdo

import com.batonstu.illdo.functions.base.BaseActivity
import com.batonstu.illdo.functions.login.LoginController
import com.bluelinelabs.conductor.Controller

class MainActivity(override val rootController: Controller = LoginController()) : BaseActivity() {
}
