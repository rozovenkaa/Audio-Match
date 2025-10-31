package com.example.presentation

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.InputMethodManager
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.google.android.material.textfield.TextInputEditText

class BottomSheetChangeName : BottomSheetDialogFragment() {
    private var onNameChanged: ((String) -> Unit)? = null

    fun setOnNameChangedListener(listener: (String) -> Unit) {
        onNameChanged = listener
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.bottom_sheet_change_name, container, false)
    }

    private fun showKeyboard(editText: TextInputEditText) {
        editText.postDelayed({
            editText.requestFocus()
            val imm =
                editText.context.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.showSoftInput(editText, InputMethodManager.SHOW_IMPLICIT)
        }, 200)
    }

    private fun saveName(nameInput: TextInputEditText) {
        val newName = nameInput.text?.toString()?.trim()
        if (!newName.isNullOrEmpty()) {
            onNameChanged?.invoke(newName)
            dismiss()
        } else {
            nameInput.error
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val nameInput = view.findViewById<TextInputEditText>(R.id.nameInput)
        val btnCancel =
            view.findViewById<com.google.android.material.button.MaterialButton>(R.id.btnCancel)
        val btnSave =
            view.findViewById<com.google.android.material.button.MaterialButton>(R.id.btnSave)

        showKeyboard(nameInput)

        btnCancel.setOnClickListener {
            dismiss()
        }

        btnSave.setOnClickListener {
            saveName(nameInput)
        }
    }
}