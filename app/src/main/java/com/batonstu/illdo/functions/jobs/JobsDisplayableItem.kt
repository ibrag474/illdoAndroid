package com.batonstu.illdo.functions.jobs

import android.annotation.SuppressLint
import android.view.View
import com.batonstu.illdo.R
import com.batonstu.illdo.api.model.JobsModel
import com.batonstu.illdo.utils.adapter.DisplayableItem
import com.batonstu.illdo.utils.extensions.onClick
import kotlinx.android.synthetic.main.item_job.view.*
import java.text.DecimalFormat

class JobsDisplayableItem(
    private val item: JobsModel,
    private val onClick: ((String) -> Unit)
) : DisplayableItem {

    private var formatter = DecimalFormat("0.00")

    override val layoutId: Int = R.layout.item_job

    override fun isSameContent(other: DisplayableItem): Boolean {
        return other is JobsDisplayableItem && item == other.item
    }

    override fun isSameItem(other: DisplayableItem): Boolean = other is JobsDisplayableItem

    @SuppressLint("SetTextI18n")
    override fun bind(view: View, position: Int) {
        super.bind(view, position)
        view.apply {
            itemJobTitle.text = item.title
            itemJobDescription.text = item.description
            itemJobLocationCity.text = item.location.city
            itemJobWage.text = "${formatter.format(item.wage.amount)} ${item.wage.currency}"
            onClick { onClick?.invoke(this@JobsDisplayableItem.item.id) }
        }
    }
}
