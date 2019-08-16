package com.batonstu.illdo.utils.extensions

import android.widget.EditText
import androidx.core.widget.doOnTextChanged

fun EditText.onTextChanged(block: (String?) -> Unit) {
    this.doOnTextChanged { text, start, count, after ->
        block(text.toString())
    }
}
