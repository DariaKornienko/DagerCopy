package com.nikola.jakshic.dagger.screens

import android.view.View
import com.nikola.jakshic.dagger.R
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.text.KTextView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import org.hamcrest.Matcher

object PlayerScreen : Screen<PlayerScreen>() {

    val playerName = KTextView { withId(R.id.tvPlayerName) }
    val avatar = KImageView { withId(R.id.imgPlayerAvatar) }
    val follow = KButton { withId(R.id.btnFollow) }

}
