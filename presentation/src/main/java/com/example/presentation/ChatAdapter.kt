package com.example.presentation

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.domain.model.MenuChat
import com.example.presentation.databinding.ItemMenuChatBinding

class ChatAdapter(
    private val onItemClick: (MenuChat) -> Unit,
    private val onItemLongClick: (MenuChat) -> Unit
) : RecyclerView.Adapter<ChatViewHolder>() {

    private val chats = mutableListOf<MenuChat>()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChatViewHolder {
        val binding = ItemMenuChatBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ChatViewHolder(binding, onItemClick, onItemLongClick)
    }

    override fun onBindViewHolder(holder: ChatViewHolder, position: Int) {
        holder.bind(chats[position])
    }

    override fun getItemCount(): Int = chats.size

    fun submitList(newChats: List<MenuChat>) {
        chats.clear()
        chats.addAll(newChats)
        notifyDataSetChanged()
    }

    fun updateChatName(chatId: Long, newName: String) {
        val position = chats.indexOfFirst { it.id == chatId }
        if (position != -1) {
            val updatedChat = chats[position].copy(nameTextView = newName)
            chats[position] = updatedChat
            notifyItemChanged(position)
        }
    }

    fun deleteChat(chatId: Long) {
        val position = chats.indexOfFirst { it.id == chatId }
        if (position != -1) {
            chats.removeAt(position)
            notifyItemRemoved(position)
        }
    }
}
