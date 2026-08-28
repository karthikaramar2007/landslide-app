package com.landslidealertai.ui.screens.officer

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.landslidealertai.R
import com.landslidealertai.data.repository.LandslideRepository
import com.landslidealertai.domain.model.TaskState
import com.landslidealertai.services.LocationService
import com.landslidealertai.ui.components.TaskCard
import com.landslidealertai.ui.theme.*
import kotlinx.coroutines.launch

@Composable
fun OfficerTasksScreen(
    repository: LandslideRepository,
    locationService: LocationService,
    onOpenVerification: (String) -> Unit
) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf(
        stringResource(R.string.tasks_assigned),
        stringResource(R.string.tasks_in_progress),
        stringResource(R.string.tasks_completed)
    )

    val allTasks by repository.tasks.collectAsState(initial = emptyList())
    val coroutineScope = rememberCoroutineScope()

    val filteredTasks = remember(allTasks, selectedTab) {
        when (selectedTab) {
            0 -> allTasks.filter { it.status == TaskState.ASSIGNED }
            1 -> allTasks.filter { it.status == TaskState.IN_PROGRESS }
            else -> allTasks.filter { it.status == TaskState.COMPLETED }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackground)
    ) {
        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = AppSurface,
            contentColor = ForestGreen
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title, fontWeight = FontWeight.Bold) }
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (filteredTasks.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.no_tasks_found),
                    style = MaterialTheme.typography.bodyLarge,
                    color = SecondaryText
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filteredTasks, key = { it.taskId }) { task ->
                    TaskCard(
                        task = task,
                        onStartTask = { taskId ->
                            coroutineScope.launch {
                                val (lat, lng) = locationService.getCurrentLocation()
                                repository.startTask(taskId, lat, lng)
                                selectedTab = 1
                            }
                        },
                        onCompleteTask = { taskId ->
                            onOpenVerification(taskId)
                        }
                    )
                }
            }
        }
    }
}
