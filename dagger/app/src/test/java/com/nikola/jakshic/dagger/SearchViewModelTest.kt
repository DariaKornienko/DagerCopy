package com.nikola.jakshic.dagger

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.lifecycle.Observer
import coil.size.Dimension
import com.nikola.jakshic.dagger.common.Status
import com.nikola.jakshic.dagger.search.SearchViewModel
import com.nikola.jakshic.dagger.common.sqldelight.SearchHistoryQueries
import com.nikola.jakshic.dagger.profile.PlayerRepository
import com.nikola.jakshic.dagger.profile.PlayerUI
import io.qameta.allure.Owner
import io.qameta.allure.junit4.DisplayName
import com.nikola.jakshic.dagger.common.Dispatchers as AppDispatchers
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.*
import org.mockito.InOrder
import org.mockito.Mockito.mock
import org.mockito.kotlin.*
import org.mockito.Mockito.`when`

@OptIn(ExperimentalCoroutinesApi::class)
class SearchViewModelTest {

    @get:Rule
    val instantExecutor = InstantTaskExecutorRule()
    private val testDispatcher = StandardTestDispatcher()
    private lateinit var appDispatchers: AppDispatchers
    private lateinit var searchHistoryQueries: SearchHistoryQueries
    private lateinit var repository: PlayerRepository
    private lateinit var vm: SearchViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        searchHistoryQueries = mock()
        repository = mock()
        appDispatchers = mock {
            on {main} doReturn Dispatchers.Main
            on {io} doReturn testDispatcher
        }
        vm = SearchViewModel(
            searchHistoryQueries = searchHistoryQueries,
            repository = repository,
            dispatchers = appDispatchers
        )
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    @Owner("da.kornienko")
    @DisplayName("1 - Тест на получение списка игроков")
    fun `fetchPlayers emits LOADING then SUCCESS and updates list`() = runTest {
        val players = listOf(
            fakePlayerUI(1, "Dendi"),
            fakePlayerUI(2, "N0tail")
        )
        `when`(repository.fetchPlayers("den")).thenReturn(players)

        val statusObserver = mock<Observer<Status>>()
        vm.status.observeForever(statusObserver)

        vm.fetchPlayers("den")
        testDispatcher.scheduler.advanceUntilIdle()

        val inOrder: InOrder = inOrder(statusObserver)
        inOrder.verify(statusObserver).onChanged(Status.LOADING)
        inOrder.verify(statusObserver).onChanged(Status.SUCCESS)
        vm.status.removeObserver(statusObserver)

        Assert.assertEquals(Status.SUCCESS, vm.status.value)
        Assert.assertEquals(players, vm.playerList.value)

        verify(repository, times(1)).fetchPlayers("den")
        verifyNoMoreInteractions(repository)
    }

    @Test
    @Owner("da.kornienko")
    @DisplayName("2 - Тест c ошибкой на получение списка игроков")
    fun `fetchPlayers emits LOADING then ERROR on exception`() = runTest {
        `when`(repository.fetchPlayers("oops")).thenThrow(RuntimeException("Network error"))

        val statusObserver = mock<Observer<Status>>()
        vm.status.observeForever(statusObserver)

        vm.fetchPlayers("oops")
        testDispatcher.scheduler.advanceUntilIdle()

        val inOrder: InOrder = inOrder(statusObserver)
        inOrder.verify(statusObserver).onChanged(Status.LOADING)
        inOrder.verify(statusObserver).onChanged(Status.ERROR)
        vm.status.removeObserver(statusObserver)

        Assert.assertEquals(Status.ERROR, vm.status.value)
        verify(repository).fetchPlayers("oops")
        verifyNoMoreInteractions(repository)
    }

    @Test
    @Owner("da.kornienko")
    @DisplayName("3 - Тест на очистку найденного списка игроков")
    fun `clearList empties playerList`() = runTest {
        `when`(repository.fetchPlayers(any())).thenReturn(
            listOf(
                fakePlayerUI(1, "Dendi"),
                fakePlayerUI(2, "N0tail")
            )
        )

        vm.fetchPlayers("dendi")
        testDispatcher.scheduler.advanceUntilIdle()
        Assert.assertEquals(2, vm.playerList.value?.size)

        vm.clearList()
        Assert.assertTrue(vm.playerList.value?.isEmpty() == true)
    }

    @Test
    @Owner("da.kornienko")
    @DisplayName("4 - Тест на сохранение запроса поиска")
    fun `saveQuery calls insert on SearchHistoryQueries`() = runTest {
        vm.saveQuery("dendi")
        testDispatcher.scheduler.advanceUntilIdle()

        verify(searchHistoryQueries).insert("dendi")
        verifyNoMoreInteractions(searchHistoryQueries)
    }

    @Test
    @Owner("da.kornienko")
    @DisplayName("5 - Тест на очистку истории поиска")
    fun `deleteSearchHistory calls deleteAll on SearchHistoryQueries`() = runTest {
        vm.deleteSearchHistory()
        testDispatcher.scheduler.advanceUntilIdle()

        verify(searchHistoryQueries).deleteAll()
        verifyNoMoreInteractions(searchHistoryQueries)
    }


    private fun fakePlayerUI(
        id: Long,
        name: String
    ) = PlayerUI(
        id = id,
        name = name,
        personaName = "$name Persona",
        avatarUrl = null,
        rankTier = 0,
        leaderboardRank = 0,
        wins = 0,
        losses = 0
    )

}
