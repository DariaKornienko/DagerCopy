package com.nikola.jakshic.dagger.screens

import android.view.View
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.pressImeActionButton
import androidx.test.espresso.matcher.ViewMatchers.withId
import com.nikola.jakshic.dagger.R
import com.nikola.jakshic.dagger.screens.CompetitiveScreen.MatchItem
import com.nikola.jakshic.dagger.screens.SearchScreen.PlayerItem
import com.nikola.jakshic.dagger.screens.SearchScreen.searchField
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher

object BookmarkScreen : Screen<BookmarkScreen>() {

    val tabMatches = KView { withText("MATCHES") }
    val baseTextMatch = KTextView { withId(R.id.tvEmptyMatchBookmark) }

    val bookmarkPlayer = KRecyclerView(
        builder = { withId(R.id.recView) },
        itemTypeBuilder = {
            itemType(::PlayerItem)
        }
    )

    class PlayerItem(matcher: Matcher<View>) : KRecyclerItem<BookmarkScreen.PlayerItem>(matcher) {
        val name = KTextView { withId(R.id.tvPlayerName) }
        val avatar = KImageView { withId(R.id.imgAvatar) }
    }

    val bookmarkMatch = KRecyclerView(
        builder = { withId(R.id.recView) },
        itemTypeBuilder = {
            itemType(::MatchItem)
        }
    )

    class MatchItem(matcher: Matcher<View>) : KRecyclerItem<CompetitiveScreen.MatchItem>(matcher) {
        val note = KTextView { withId(R.id.tvMatchNote) }
        val matchID = KTextView { withId(R.id.tvMatchId) }
    }

}