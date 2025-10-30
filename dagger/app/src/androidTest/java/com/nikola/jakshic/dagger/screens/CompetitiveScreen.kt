package com.nikola.jakshic.dagger.screens

import android.view.View
import com.nikola.jakshic.dagger.R
import com.nikola.jakshic.dagger.screens.SearchScreen.PlayerItem
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher

object CompetitiveScreen : Screen<CompetitiveScreen>() {
    val search = KButton { withId(R.id.menu_home_search) }
    val bookmark = KButton { withId(R.id.action_bookmark) }

    val listOfMatch = KRecyclerView(
        builder = { withId(R.id.recyclerView) },
        itemTypeBuilder = {
            itemType(::MatchItem)
        }
    )

    class MatchItem(matcher: Matcher<View>) : KRecyclerItem<MatchItem>(matcher) {
        val nameRadiant = KTextView { withId(R.id.tvRadiantName) }
        val nameDire = KTextView { withId(R.id.tvDireName) }
    }

}