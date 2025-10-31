package com.example.presentation

import androidx.recyclerview.widget.RecyclerView
import com.example.domain.model.MenuChat
import com.example.presentation.databinding.ItemMenuChatBinding

class ChatViewHolder(
    private val binding: ItemMenuChatBinding,
    private val onItemLongClick: (MenuChat) -> Unit,
    private val onItemClick: (MenuChat) -> Unit
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(chat: MenuChat) {
        binding.avatarImageView.setImageResource(chat.avatarUrl)

        binding.nameTextView.text = chat.nameTextView

        binding.lastMessageTextView.text = chat.lastMessageTextView

        binding.root.setOnClickListener {
            onItemClick(chat)
        }

        binding.root.setOnLongClickListener {
            onItemLongClick(chat)
            true
        }
    }
}