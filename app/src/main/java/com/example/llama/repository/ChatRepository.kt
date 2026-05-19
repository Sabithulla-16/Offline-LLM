package com.example.llama.repository

import com.example.llama.database.ConversationEntity
import com.example.llama.database.LlamaDao
import com.example.llama.database.MessageEntity
import kotlinx.coroutines.flow.Flow
import java.util.UUID

class ChatRepository(
    private val dao: LlamaDao,
) {
    fun observeConversations(): Flow<List<ConversationEntity>> = dao.observeConversations()

    fun observeMessages(conversationId: String): Flow<List<MessageEntity>> = dao.observeMessages(conversationId)

    suspend fun createConversation(modelId: String, title: String): ConversationEntity {
        val now = System.currentTimeMillis()
        val conversation = ConversationEntity(
            id = UUID.randomUUID().toString(),
            title = title,
            modelId = modelId,
            createdAt = now,
            updatedAt = now,
        )
        dao.upsertConversation(conversation)
        return conversation
    }

    suspend fun renameConversation(id: String, title: String) {
        dao.renameConversation(id, title, System.currentTimeMillis())
    }

    suspend fun deleteConversation(id: String) {
        dao.deleteConversation(id)
    }

    suspend fun addMessage(
        conversationId: String,
        role: String,
        content: String,
        webUsed: Boolean = false,
    ): MessageEntity {
        val message = MessageEntity(
            id = UUID.randomUUID().toString(),
            conversationId = conversationId,
            role = role,
            content = content,
            webUsed = webUsed,
            createdAt = System.currentTimeMillis(),
        )
        dao.upsertMessage(message)
        return message
    }

    suspend fun updateMessageContent(messageId: String, content: String) {
        dao.updateMessageContent(messageId, content)
    }

    suspend fun updateMessageWebUsed(messageId: String, webUsed: Boolean) {
        dao.updateMessageWebUsed(messageId, webUsed)
    }

    suspend fun updateMessageWebSources(messageId: String, webSourcesJson: String?) {
        dao.updateMessageWebSources(messageId, webSourcesJson)
    }

    suspend fun deleteMessage(messageId: String) {
        dao.deleteMessage(messageId)
    }

    suspend fun deleteMessagesFrom(conversationId: String, fromCreatedAt: Long) {
        dao.deleteMessagesFrom(conversationId, fromCreatedAt)
    }

    suspend fun clearAllChats() {
        dao.clearAllMessages()
        dao.clearAllConversations()
    }

    suspend fun snapshotForExport(): List<Pair<ConversationEntity, List<MessageEntity>>> {
        return dao.getConversationsOnce().map { conversation ->
            conversation to dao.getMessagesOnce(conversation.id)
        }
    }
}
