package com.innoji.evinsight2.data.repository

import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.innoji.evinsight2.data.model.NewsCategory
import com.innoji.evinsight2.data.model.NewsDateFormatter
import com.innoji.evinsight2.data.model.NewsItem

class NewsRepository {
    private val database = FirebaseDatabase.getInstance()
    private val newsReference =
        database.getReference("news_ev")
    private val pageSize = 5
    fun fetchNews(
        lastKey: String?,
        categoryId: String?,
        onSuccess: (List<NewsItem>, String?) -> Unit,
        onError: (String) -> Unit
    ) {
        val category = NewsCategory.find(categoryId)
        val offset = lastKey?.toIntOrNull() ?: 0
        newsReference.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val sortedNews = snapshot.children.mapNotNull { it.getValue(NewsItem::class.java) }
                    .filter { category.id == null || it.matchesCategory(category) }
                    .sortedWith(compareByDescending<NewsItem> {
                            NewsDateFormatter.parseToMillis(it.published_at.ifBlank { it.scraped_at })
                        }.thenByDescending { it.scraped_at }
                    )
                val page = sortedNews.drop(offset).take(pageSize)
                val nextOffset = offset + page.size
                val nextKey = if (nextOffset < sortedNews.size) nextOffset.toString() else null

                onSuccess(page, nextKey)
            }
            override fun onCancelled(error: DatabaseError) {
                onError(error.message)
            }
        })
    }

    private fun NewsItem.matchesCategory(category: NewsCategory): Boolean {
        return NewsCategory.inferFor(this).id == category.id
    }
}
