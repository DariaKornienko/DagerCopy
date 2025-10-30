package com.nikola.jakshic.dagger.screens

import android.view.View
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.pressImeActionButton
import androidx.test.espresso.matcher.ViewMatchers.withId
import com.nikola.jakshic.dagger.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher

object SearchScreen : Screen<SearchScreen>() {

    val searchField = KEditText { withId(androidx.appcompat.R.id.search_src_text) }
    val clearButton = KView { withId(androidx.appcompat.R.id.search_close_btn) }
    val clearHistory = KButton { withId(R.id.tvClearAll) }
    val historyContainer = KView { withId(R.id.searchHistoryContainer) }

    val results = KRecyclerView(
        builder = { withId(R.id.recViewPlayers) },
        itemTypeBuilder = {
            itemType(::PlayerItem)
        }
    )

    val history = KRecyclerView(
        builder = { withId(R.id.recViewHistory) },
        itemTypeBuilder = { itemType(::HistoryItem) }
    )

    class HistoryItem(matcher: Matcher<View>) : KRecyclerItem<HistoryItem>(matcher) {
        val name = KTextView { withId(R.id.tvQuery) }
    }

    class PlayerItem(matcher: Matcher<View>) : KRecyclerItem<PlayerItem>(matcher) {
        val name = KTextView { withId(R.id.tvPlayerName) }
        val avatar = KImageView { withId(R.id.imgAvatar) }
    }

    fun submitQuery(text: String) {
        searchField.replaceText(text)
        onView(withId(androidx.appcompat.R.id.search_src_text))
            .perform(pressImeActionButton())

    }
}