package com.batonstu.illdo.utils.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import io.reactivex.subjects.PublishSubject

class DelegateAdapter : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private val _listReachedEnd: PublishSubject<DisplayableItem> = PublishSubject.create()
    @Deprecated("Use RecyclerView.addOnListEndReachedListener instead")
    val listReachedEnd = _listReachedEnd.hide()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(viewType, parent, false)
        return BasicViewHolder(view)
    }

    private var items = listOf<DisplayableItem>()

    fun updateItems(newItems: List<DisplayableItem>) {
        val diffCallback = DisplayableItemDiffCallback(oldList = items, newList = newItems)
        val diffResult = DiffUtil.calculateDiff(diffCallback)
        items = newItems
        diffResult.dispatchUpdatesTo(this)
    }

    override fun getItemCount(): Int {
        return items.size
    }

    override fun getItemViewType(position: Int): Int {
        return items[position].layoutId
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {}

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int, payloads: MutableList<Any>) {
        super.onBindViewHolder(holder, position, payloads)
        val item = items[position]
        if (payloads.isNotEmpty()) {
            item.bindPartially(holder.itemView, payloads)
        } else {
            item.bind(holder.itemView)
            item.bind(holder.itemView, position)
        }
        if (position == items.size - 1) {
            _listReachedEnd.onNext(item)
        }
    }

    override fun onViewAttachedToWindow(holder: RecyclerView.ViewHolder) {
        super.onViewAttachedToWindow(holder)
        items[holder.adapterPosition].onViewAttachedToWindow(holder)
    }

    override fun onViewDetachedFromWindow(holder: RecyclerView.ViewHolder) {
        super.onViewDetachedFromWindow(holder)
        if (holder.adapterPosition != -1) {
            items[holder.adapterPosition].onViewDetachedFromWindow(holder)
        }
    }
}