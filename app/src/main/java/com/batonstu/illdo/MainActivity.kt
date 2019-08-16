package com.batonstu.illdo

import com.batonstu.illdo.functions.base.BaseActivity
import com.batonstu.illdo.functions.jobs.JobsController
import com.bluelinelabs.conductor.Controller

class MainActivity(override val rootController: Controller = JobsController()) : BaseActivity()
