package com.batonstu.illdo.utils.extensions

import android.view.View
import android.widget.EditText
import androidx.core.widget.doOnTextChanged

fun EditText.onTextChanged(block: (String?) -> Unit) {
    this.doOnTextChanged { text, start, count, after ->
        block(text.toString())
    }
}

fun View.onClick(callback: () -> Unit) {
    setOnClickListener { callback() }
}
