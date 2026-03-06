package com.vs18.microgoal.ui.screens.main

import CreateGoalScreen
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.vs18.microgoal.data.local.AppDatabase
import com.vs18.microgoal.data.repository.GoalRepository
import com.vs18.microgoal.data.repository.SettingsRepository
import com.vs18.microgoal.data.repository.StageRepository
import com.vs18.microgoal.data.settings.SettingsDataStore
import com.vs18.microgoal.navigation.BottomTab
import com.vs18.microgoal.navigation.Routes
import com.vs18.microgoal.ui.screens.analytics.AnalyticsScreen
import com.vs18.microgoal.ui.screens.goals.EditGoalScreen
import com.vs18.microgoal.ui.screens.goals.GoalDetailScreen
import com.vs18.microgoal.ui.screens.goals.GoalsListViewModel
import com.vs18.microgoal.ui.screens.goals.GoalsListViewModelFactory
import com.vs18.microgoal.ui.screens.goals.GoalsScreen
import com.vs18.microgoal.ui.screens.home.HomeScreen
import com.vs18.microgoal.ui.screens.placeholder.PlaceholderScreen
import com.vs18.microgoal.ui.screens.stages.CreateStageScreen
import com.vs18.microgoal.ui.screens.stages.EditStageScreen
import com.vs18.microgoal.ui.screens.stages.StagesOverviewScreen
import com.vs18.microgoal.ui.screens.stages.StagesViewModel
import com.vs18.microgoal.ui.screens.stages.StagesViewModelFactory
import com.vs18.microgoal.ui.settings.SettingsScreen
import com.vs18.microgoal.ui.settings.SettingsViewModel
import com.vs18.microgoal.ui.settings.SettingsViewModelFactory
import kotlinx.coroutines.flow.first
import kotlin.collections.emptyList

@Composable
fun MainScreen() {

    val context = LocalContext.current

    val database = AppDatabase.getDatabase(context)

    val goalsRepository = GoalRepository(database.goalDao())
    val stagesRepository = StageRepository(database.stageDao())

    val goalsViewModel: GoalsListViewModel = viewModel(
        factory = GoalsListViewModelFactory(goalsRepository)
    )

    val stagesViewModel: StagesViewModel = viewModel(
        factory = StagesViewModelFactory(stagesRepository, context)
    )

    val settingsDataStore = SettingsDataStore(context)
    val settingsRepository = SettingsRepository(settingsDataStore)

    val settingsViewModel: SettingsViewModel = viewModel(
        factory = SettingsViewModelFactory(settingsRepository)
    )

    val navController = rememberNavController()

    val tabs = listOf(
        BottomTab.Home,
        BottomTab.Goals,
        BottomTab.Stages,
        BottomTab.Analytics,
        BottomTab.Settings
    )

    Scaffold(
        bottomBar = {
            NavigationBar {

                val currentRoute =
                    navController.currentBackStackEntryAsState().value?.destination?.route

                tabs.forEach { tab ->
                    NavigationBarItem(
                        selected = currentRoute == tab.route,
                        onClick = {
                            navController.navigate(tab.route) {
                                popUpTo(navController.graph.startDestinationId)
                                restoreState = true
                                launchSingleTop = true
                            }
                        },
                        icon = { Icon(tab.icon, contentDescription = tab.label) },
                        label = { Text(tab.label) }
                    )
                }
            }
        }
    ) { padding ->

        NavHost(
            navController = navController,
            startDestination = BottomTab.Home.route,
            modifier = Modifier.padding(padding)
        ) {
            composable(BottomTab.Home.route) {
                HomeScreen(
                    viewModel = goalsViewModel,
                    onGoalClick = { goalId ->
                        navController.navigate("${Routes.GOAL_DETAIL}/$goalId")
                    }
                )
            }

            composable(BottomTab.Goals.route) {

                GoalsScreen(
                    viewModel = goalsViewModel,
                    onGoalClick = { id ->
                        navController.navigate("${Routes.GOAL_DETAIL}/$id")
                    },
                    onDelete = { goal ->
                        goalsViewModel.deleteGoal(goal)
                    },
                    onCreate = {
                        navController.navigate(Routes.CREATE_GOAL)
                    },
                    onEdit = { id ->
                        navController.navigate("${Routes.EDIT_GOAL}/$id")
                    }
                )
            }

            composable(BottomTab.Stages.route) {
                StagesOverviewScreen(
                    viewModel = stagesViewModel
                )
            }

            composable(BottomTab.Analytics.route) {

                val stages by stagesViewModel.stages.collectAsState()

                AnalyticsScreen(
                    stages = stages
                )
            }

            composable(BottomTab.Settings.route) {
                SettingsScreen(
                    viewModel = settingsViewModel
                )
            }

            composable(
                route = "${Routes.GOAL_DETAIL}/{goalId}"
            ) { backStack ->

                val goalId =
                    backStack.arguments?.getString("goalId")!!.toLong()

                GoalDetailScreen(
                    goalId = goalId,
                    viewModel = stagesViewModel,
                    onCreateStage = { id ->
                        navController.navigate("${Routes.CREATE_STAGE}/$id")
                    },
                    onEditStage = { stageId ->
                        navController.navigate("${Routes.EDIT_STAGE}/$stageId")
                    }
                )
            }

            composable(Routes.CREATE_GOAL) {

                CreateGoalScreen(
                    viewModel = goalsViewModel,
                    onSave = {
                        navController.popBackStack()
                    }
                )
            }

            composable("${Routes.EDIT_GOAL}/{goalId}") { backStackEntry ->
                val goalId =
                    backStackEntry.arguments?.getString("goalId")?.toLong()

                val goals by goalsViewModel.goals.collectAsState(initial = emptyList())

                val goal = goals.firstOrNull { it.id == goalId }

                goal?.let {
                    EditGoalScreen(
                        goal = it,
                        viewModel = goalsViewModel,
                        onSave = {
                            navController.popBackStack()
                        }
                    )
                }
            }

            composable(
                route = "${Routes.CREATE_STAGE}/{goalId}"
            ) { backStackEntry ->

                val goalId = backStackEntry
                    .arguments
                    ?.getString("goalId")
                    ?.toLongOrNull()
                    ?: return@composable

                CreateStageScreen(
                    goalId = goalId,
                    viewModel = stagesViewModel,
                    onSave = {
                        navController.popBackStack()
                    }
                )
            }

            composable("${Routes.EDIT_STAGE}/{stageId}") { backStackEntry ->

                val stageId = backStackEntry
                    .arguments
                    ?.getString("stageId")
                    ?.toLongOrNull()
                    ?: return@composable

                val stages by stagesViewModel.stages.collectAsState()

                val stage = stages.firstOrNull { it.id == stageId }

                stage?.let {
                    EditStageScreen(
                        stage = it,
                        viewModel = stagesViewModel,
                        onSave = {
                            navController.popBackStack()
                        }
                    )
                }
            }

        }
    }
}