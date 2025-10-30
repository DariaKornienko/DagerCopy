package com.nikola.jakshic.dagger.tests

import androidx.test.espresso.Espresso
import androidx.test.ext.junit.rules.activityScenarioRule
import com.nikola.jakshic.dagger.screens.SearchScreen
import com.nikola.jakshic.dagger.screens.PlayerScreen
import com.nikola.jakshic.dagger.screens.CompetitiveScreen
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.nikola.jakshic.dagger.MainActivity
import com.nikola.jakshic.dagger.screens.BookmarkScreen
import com.nikola.jakshic.dagger.screens.MatchScreen
import getText
import io.qameta.allure.Owner
import io.qameta.allure.junit4.DisplayName
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith


@RunWith(AndroidJUnit4::class)
class FlowTests{

    @get:Rule
    val activityRule = activityScenarioRule<MainActivity>()

    @Test
    @Owner("da.kornienko")
    @DisplayName("1 - Тест на сохранение игрока из поиска")
    fun followPlayerFromSearch() {

        val searchName = "just_ns"
        CompetitiveScreen.search.click()
        SearchScreen.submitQuery(searchName)
        Thread.sleep(3000)
        SearchScreen.results.firstChild<SearchScreen.PlayerItem> { click() }
        Thread.sleep(10000)
        PlayerScreen.playerName.hasText(searchName)
        PlayerScreen.follow.click()
        Espresso.pressBack()
        Espresso.pressBack()
        CompetitiveScreen.bookmark.click()
        BookmarkScreen.bookmarkPlayer.firstChild<BookmarkScreen.PlayerItem> {
            name.hasText(searchName)
        }

    }


    @Test
    @Owner("da.kornienko")
    @DisplayName("2 - Тест на очистку истории поиска")
    fun clearSearchHistory() {

        val searchName = "just_ns"
        CompetitiveScreen.search.click()
        SearchScreen.submitQuery(searchName)
        Thread.sleep(3000)
        SearchScreen.clearButton.click()
        SearchScreen.history.firstChild<SearchScreen.HistoryItem> {
            name.hasText(searchName)
        }
        SearchScreen.clearHistory.click()
        SearchScreen.history.hasSize(0)
    }

    @Test
    @Owner("da.kornienko")
    @DisplayName("3 - Тест на удаление сохраненного матча")
    fun unbookmarkMatch() {

        Thread.sleep(3000)
        CompetitiveScreen.listOfMatch.firstChild<CompetitiveScreen.MatchItem>  { click() }
        val idMatch = MatchScreen.getToolbarTitle()
        var idMatchOnBookmarkScreen = String()
        MatchScreen.bookmarkButton.click()
        Espresso.pressBack()
        CompetitiveScreen.bookmark.click()
        BookmarkScreen.tabMatches.click()
        BookmarkScreen.bookmarkMatch.firstChild<BookmarkScreen.MatchItem> {
            idMatchOnBookmarkScreen = matchID.getText()
            click()
        }
        assertTrue(idMatch.contains(idMatchOnBookmarkScreen.substringAfter("ID ")))
        MatchScreen.bookmarkButton.click()
        Espresso.pressBack()
        BookmarkScreen.bookmarkMatch.hasSize(0)
    }

}
