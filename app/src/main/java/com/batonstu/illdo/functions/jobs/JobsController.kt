package com.batonstu.illdo.functions.jobs

import android.view.View
import com.batonstu.illdo.R
import com.batonstu.illdo.functions.base.BaseController
import kotlinx.android.synthetic.main.controller_jobs.*

class JobsController : BaseController() {
    override var layoutId: Int = R.layout.controller_jobs

    override fun onViewCreated(view: View) {
        jobsTitle.text = "JobsController :D!"
    }
}
