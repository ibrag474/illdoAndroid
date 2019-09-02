package com.batonstu.illdo.functions.jobs

import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import com.batonstu.illdo.R
import com.batonstu.illdo.functions.base.BaseController
import com.batonstu.illdo.utils.adapter.DelegateAdapter
import kotlinx.android.synthetic.main.controller_jobs.*

class JobsController : BaseController() {
    override var layoutId: Int = R.layout.controller_jobs

    private val adapter = DelegateAdapter()

    override fun onViewCreated(view: View) {
        jobsList.adapter = adapter
        jobsList.layoutManager = LinearLayoutManager(applicationContext)
        // adapter.updateItems(listToDisplayableItem(result))
    }

    override fun postViewCreated(view: View) {
    }
    /*
    private fun listToDisplayableItem(array: List<BalanceBonusModel>): List<DisplayableItem> {
        return array
            .map { item ->
                BonusGiftDisplayableItem(item)
            }
    }*/
}
