package com.msa.composeacademy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.app.ComponentActivity
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.msa.composeacademy.ui.AcademyHomeScreen
import com.msa.composeacademy.ui.AcademyScaffold
import com.msa.composeacademy.ui.LessonDetailScreen
import com.msa.composeacademy.ui.composeAcademyCatalog
import com.msa.composeacademy.ui.theme.ComposeAcademyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeAcademyTheme {
                ComposeAcademyApp()
            }
        }
    }
}

fun ComposeAcademyApp() {
    val navController = rememberNavController()
    val sections = remember { composeAcademyCatalog() }
    val lessons = remember(sections) { sections.flatMap { it.lessons } }

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            AcademyScaffold(
                title = "Compose Academy",
                subtitle = "نقشه‌ی راه کامل با تمام نمونه‌ها",
                canNavigateBack = false,
                onNavigateBack = null
            ) { paddingValues ->
                AcademyHomeScreen(
                    sections = sections,
                    modifier = Modifier.padding(paddingValues),
                    onLessonSelected = { lesson -> navController.navigate(lesson.route) }
                )
            }
        }

        lessons.forEach { lesson ->
            composable(lesson.route) {
                AcademyScaffold(
                    title = lesson.title,
                    subtitle = lesson.description,
                    canNavigateBack = true,
                    onNavigateBack = { navController.navigateUp() },
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                ) { paddingValues ->
                    LessonDetailScreen(
                        lesson = lesson,
                        modifier = Modifier.padding(paddingValues)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ComposeAcademyPreview() {
    ComposeAcademyTheme {
        ComposeAcademyApp()
    }
}