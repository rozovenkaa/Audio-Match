package com.example.presentation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.domain.model.MenuChat
import com.example.presentation.databinding.FragmentChatsBinding
import androidx.appcompat.widget.PopupMenu
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.button.MaterialButton
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class ChatsFragment : Fragment() {

    private var _binding: FragmentChatsBinding? = null
    private val binding get() = _binding!!
    private lateinit var chatAdapter: ChatAdapter
    private var rememberChat: MenuChat? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentChatsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        loadChats()
    }

    private fun setupRecyclerView() {
        chatAdapter = ChatAdapter(
            onItemClick = { chat ->
                openChat(chat)
            },
            onItemLongClick = { chat ->
                showContextMenu(chat)
            }
        )

        binding.contactsList.apply {
            adapter = chatAdapter
            layoutManager = LinearLayoutManager(requireContext())
            addItemDecoration(
                DividerItemDecoration(
                    requireContext(),
                    LinearLayoutManager.VERTICAL
                )
            )
        }
    }

    private fun updateChatName(chatId: Long, newName: String) {
        chatAdapter.updateChatName(chatId, newName)
    }

    private fun loadChats() {
        val chatList = listOf(
            MenuChat(
                id = 1L,
                avatarUrl = R.drawable.ic_avatar,
                nameTextView = "Аноним",
                lastMessageTextView = "Привет, как дела? У меня опять кошка обос..."
            ),
            MenuChat(
                id = 2L,
                avatarUrl = R.drawable.ic_avatar,
                nameTextView = "Стремный чел",
                lastMessageTextView = "Я наконец-то помылся"
            ),
            MenuChat(
                id = 3L,
                avatarUrl = R.drawable.ic_avatar,
                nameTextView = "Людка",
                lastMessageTextView = "Чем занимаешься?"
            )
        )

        chatAdapter.submitList(chatList)
    }

    private fun openChat(chat: MenuChat) {
        // Будет навигация, еще не делали другие экраны

    }

    private fun showContextMenu(chat: MenuChat) {
        rememberChat = chat

        val popup = PopupMenu(requireContext(), binding.root)
        popup.menuInflater.inflate(R.menu.chat_context_menu, popup.menu)

        popup.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.action_change_avatar -> {
                    changeAvatar(chat)
                    true
                }
                R.id.action_change_name -> {
                    changeName(chat)
                    true
                }
                R.id.action_delete_contact -> {
                    chatAdapter.deleteChat(chat.id)
                    true
                }
                else -> false
            }
        }
        popup.show()
    }

    private fun changeAvatar(chat: MenuChat) {
        //как это делать? Todo
    }

    private fun changeName(chat: MenuChat) {
        val bottomSheetDialog = BottomSheetDialog(requireContext())
        val view = layoutInflater.inflate(R.layout.bottom_sheet_change_name, null)
        bottomSheetDialog.setContentView(view)
        val nameInput = view.findViewById<TextInputEditText>(R.id.nameInput)
        val btnCancel = view.findViewById<MaterialButton>(R.id.btnCancel)
        val btnSave = view.findViewById<MaterialButton>(R.id.btnSave)

        nameInput.setText(chat.nameTextView)

        nameInput.requestFocus()
        bottomSheetDialog.window?.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE)

        btnCancel.setOnClickListener {
            bottomSheetDialog.dismiss()
        }

        btnSave.setOnClickListener {
            val newName = nameInput.text.toString().trim()
            if (newName.isNotEmpty()) {
                updateChatName(chat.id, newName)
                bottomSheetDialog.dismiss()
                Toast.makeText(
                    requireContext(),
                    getString(R.string.name_changed_success, newName),
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                val nameInputLayout = view.findViewById<TextInputLayout>(R.id.nameInputLayout)
                nameInputLayout.error = getString(R.string.enter_name_error)
            }
        }

        bottomSheetDialog.show()
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}