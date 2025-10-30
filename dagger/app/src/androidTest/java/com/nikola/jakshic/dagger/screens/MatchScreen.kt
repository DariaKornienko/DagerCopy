package com.nikola.jakshic.dagger.screens

import com.nikola.jakshic.dagger.R
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import androidx.appcompat.widget.Toolbar
import io.github.kakaocup.kakao.common.views.KView
import java.util.concurrent.atomic.AtomicReference

object MatchScreen {

    val toolbar = KView { withId(R.id.toolbar) }

    fun getToolbarTitle(): String {
        val ref = AtomicReference<String>()
        toolbar.view.check { view, _ ->
            ref.set((view as Toolbar).title?.toString().orEmpty())
        }
        return ref.get()
    }

    val bookmarkButton = KButton { withId(R.id.imgBookmark) }
}