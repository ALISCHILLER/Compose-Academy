package com.msa.composeacademy.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AcademyScaffold(
    title: String,
    subtitle: String?,
    canNavigateBack: Boolean,
    onNavigateBack: (() -> Unit)?,
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.background,
    content: @Composable (PaddingValues) -> Unit
) {
    Scaffold(
        modifier = modifier,
        containerColor = containerColor,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(text = title, style = MaterialTheme.typography.titleLarge)
                        if (!subtitle.isNullOrEmpty()) {
                            Text(
                                text = subtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                },
                navigationIcon = {
                    if (canNavigateBack && onNavigateBack != null) {
                        IconButton(onClick = onNavigateBack) {
                            Icon(
                                imageVector = Icons.Default.ArrowBack,
                                contentDescription = "بازگشت"
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = containerColor
                )
            )
        }
    ) { paddingValues ->
        content(paddingValues)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AcademyHomeScreen(
    sections: List<LessonSection>,
    modifier: Modifier = Modifier,
    onLessonSelected: (Lesson) -> Unit
) {
    var query by rememberSaveable { mutableStateOf("") }
    var selectedSection by rememberSaveable { mutableStateOf<String?>(null) }

    val totalLessons = remember(sections) { sections.sumOf { it.lessons.size } }
    val highlightedLessons = remember(sections) { sections.flatMap { it.lessons.filter { lesson -> lesson.highlight } } }
    val trimmedQuery = remember(query) { query.trim() }
    val filteredSections = remember(trimmedQuery, selectedSection, sections) {
        sections.mapNotNull { section ->
            if (selectedSection != null && section.title != selectedSection) return@mapNotNull null
            val filteredLessons = section.lessons.filter { lesson ->
                if (trimmedQuery.isBlank()) return@filter true
                lesson.title.contains(trimmedQuery, ignoreCase = true) ||
                        lesson.description.contains(trimmedQuery, ignoreCase = true) ||
                        lesson.tags.any { tag -> tag.contains(trimmedQuery, ignoreCase = true) }
            }
            if (filteredLessons.isEmpty()) null else section.copy(lessons = filteredLessons)
        }
    }
    val resultCount = remember(filteredSections) { filteredSections.sumOf { it.lessons.size } }
    val hasResults = filteredSections.isNotEmpty()

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            HeroBanner(totalLessons = totalLessons, sectionCount = sections.size)
        }

        item {
            CatalogFilters(
                sections = sections,
                query = query,
                selectedSection = selectedSection,
                onQueryChange = { query = it },
                onSectionChange = { selectedSection = it },
                onClearFilters = {
                    query = ""
                    selectedSection = null
                },
                activeCount = resultCount
            )
        }

        if (highlightedLessons.isNotEmpty()) {
            item {
                HighlightsCarousel(highlightedLessons, onLessonSelected)
            }
        }

        if (hasResults) {
            items(filteredSections, key = { it.title }) { section ->
                SectionCard(section = section, onLessonSelected = onLessonSelected)
            }
        } else {
            item {
                EmptyCatalogState(
                    query = trimmedQuery,
                    onReset = {
                        selectedSection = null
                        query = ""
                    }
                )
            }
        }
    }
}

@Composable
private fun HeroBanner(totalLessons: Int, sectionCount: Int) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = Color.Transparent)
    ) {
        Box(
            modifier = Modifier
                .background(
                    Brush.linearGradient(
                        listOf(
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
                            MaterialTheme.colorScheme.secondary.copy(alpha = 0.18f)
                        )
                    )
                )
                .padding(20.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                AssistChip(
                    onClick = {},
                    label = { Text("کاتالوگ کامل درس‌ها") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.08f),
                        labelColor = MaterialTheme.colorScheme.onSurface,
                        leadingIconContentColor = MaterialTheme.colorScheme.primary
                    )
                )
                Text(
                    text = "تمام نمونه‌های Compose در یک تجربه حرفه‌ای",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "جست‌وجو، فیلتر و اجرای مستقیم تمام دموها برای یادگیری سریع‌تر.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    StatPill(label = "فصل", value = sectionCount.toString())
                    StatPill(label = "درس", value = totalLessons.toString())
                    StatPill(label = "پیش‌نمایش زنده", value = "آماده")
                }
            }
        }
    }
}

@Composable
private fun StatPill(label: String, value: String) {
    ElevatedCard(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(text = label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(text = value, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun CatalogFilters(
    sections: List<LessonSection>,
    query: String,
    selectedSection: String?,
    onQueryChange: (String) -> Unit,
    onSectionChange: (String?) -> Unit,
    onClearFilters: () -> Unit,
    activeCount: Int
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        OutlinedTextField(
            value = query,
            onValueChange = onQueryChange,
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = {
                Icon(imageVector = Icons.Default.Search, contentDescription = null)
            },
            placeholder = { Text("جست‌وجوی سریع بر اساس عنوان، توضیح یا تگ") },
            singleLine = true
        )

        ActiveFiltersSummary(
            query = query,
            selectedSection = selectedSection,
            resultCount = activeCount,
            onClearFilters = onClearFilters
        )

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    label = "همه",
                    selected = selectedSection == null,
                    onClick = { onSectionChange(null) }
                )
            }
            items(sections, key = { it.title }) { section ->
                FilterChip(
                    label = section.title,
                    selected = selectedSection == section.title,
                    onClick = { onSectionChange(section.title) }
                )
            }
        }
    }
}

@Composable
private fun ActiveFiltersSummary(
    query: String,
    selectedSection: String?,
    resultCount: Int,
    onClearFilters: () -> Unit
) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(text = "نتایج فیلتر شده", style = MaterialTheme.typography.titleSmall)
                val badgeText = buildString {
                    if (!query.isBlank()) append("جست‌وجو: \"$query\"")
                    if (selectedSection != null) {
                        if (isNotEmpty()) append(" · ")
                        append("بخش: $selectedSection")
                    }
                    if (isEmpty()) append("همه درس‌ها")
                }
                Text(
                    text = "$resultCount مورد · $badgeText",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            TextButton(onClick = onClearFilters, enabled = query.isNotBlank() || selectedSection != null) {
                Icon(imageVector = Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(text = "بازنشانی")
            }
        }
    }
}

@Composable
private fun EmptyCatalogState(query: String, onReset: () -> Unit) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(text = "موردی پیدا نشد", style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = if (query.isBlank()) "فیلتر بخش جاری نتیجه‌ای نداشت." else "برای \"$query\" نتیجه‌ای یافت نشد.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AssistChip(
                    onClick = onReset,
                    label = { Text("پاک کردن فیلترها") },
                    leadingIcon = {
                        Icon(imageVector = Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                    }
                )
            }
        }
    }
}

@Composable
private fun FilterChip(label: String, selected: Boolean, onClick: () -> Unit) {
    AssistChip(
        onClick = onClick,
        label = { Text(label, maxLines = 1, overflow = TextOverflow.Ellipsis) },
        leadingIcon = if (selected) {
            {
                Icon(imageVector = Icons.Default.Star, contentDescription = null, modifier = Modifier.size(16.dp))
            }
        } else null,
        colors = AssistChipDefaults.assistChipColors(
            containerColor = if (selected) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surface,
            labelColor = if (selected) MaterialTheme.colorScheme.onSecondaryContainer else MaterialTheme.colorScheme.onSurface,
            leadingIconContentColor = MaterialTheme.colorScheme.onSecondaryContainer
        )
    )
}

@Composable
private fun HighlightsCarousel(highlightedLessons: List<Lesson>, onLessonSelected: (Lesson) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(text = "درس‌های پیشنهادی", style = MaterialTheme.typography.titleMedium)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(highlightedLessons, key = { it.route }) { lesson ->
                ElevatedCard(
                    modifier = Modifier
                        .width(240.dp)
                        .aspectRatio(1.2f),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(text = lesson.title, style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text(
                                text = lesson.description,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 3,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            LessonMetaRow(lesson)
                            LessonTagsRow(tags = lesson.tags)
                            RowWithActions(onLessonSelected = { onLessonSelected(lesson) })
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SectionCard(section: LessonSection, onLessonSelected: (Lesson) -> Unit) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SectionHeader(section)

            section.lessons.forEach { lesson ->
                LessonRow(lesson = lesson, onLessonSelected = onLessonSelected)
            }
        }
    }
}

@Composable
private fun SectionHeader(section: LessonSection) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(text = section.title, style = MaterialTheme.typography.titleLarge)
            AssistChip(
                onClick = {},
                label = { Text(text = "${section.lessons.size} درس") },
                colors = AssistChipDefaults.assistChipColors(
                    containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.08f),
                    labelColor = MaterialTheme.colorScheme.primary
                )
            )
        }
        Text(
            text = section.summary,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun LessonRow(lesson: Lesson, onLessonSelected: (Lesson) -> Unit) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .clickable { onLessonSelected(lesson) },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            RowWithHighlight(
                title = lesson.title,
                subtitle = lesson.description,
                featured = lesson.highlight
            )
            LessonMetaRow(lesson)
            LessonTagsRow(tags = lesson.tags)
            RowWithActions(onLessonSelected = { onLessonSelected(lesson) })
        }
    }
}

@Composable
private fun LessonMetaRow(lesson: Lesson) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        AssistChip(
            onClick = {},
            label = { Text(lesson.level) },
            colors = AssistChipDefaults.assistChipColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                labelColor = MaterialTheme.colorScheme.onSecondaryContainer
            )
        )
        AssistChip(
            onClick = {},
            label = { Text(lesson.duration) },
            colors = AssistChipDefaults.assistChipColors(
                containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                labelColor = MaterialTheme.colorScheme.onTertiaryContainer
            )
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun LessonTagsRow(tags: List<String>) {
    if (tags.isEmpty()) return

    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        tags.forEach { tag ->
            AssistChip(
                onClick = {},
                label = { Text(tag) },
                colors = AssistChipDefaults.assistChipColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                    labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }
    }
}

@Composable
private fun RowWithHighlight(title: String, subtitle: String, featured: Boolean) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(text = title, style = MaterialTheme.typography.titleMedium)
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        if (featured) {
            AssistChip(
                onClick = {},
                label = {
                    Text("برگزیده")
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                },
                colors = AssistChipDefaults.assistChipColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                    labelColor = MaterialTheme.colorScheme.onSecondaryContainer,
                    leadingIconContentColor = MaterialTheme.colorScheme.onSecondaryContainer
                )
            )
        }
    }
}

@Composable
private fun RowWithActions(onLessonSelected: () -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        TextButton(onClick = onLessonSelected) {
            Icon(
                imageVector = Icons.Default.PlayCircle,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "نمایش نمونه")
        }

        Spacer(modifier = Modifier.width(12.dp))
        AssistChip(
            onClick = onLessonSelected,
            label = { Text("اطلاعات بیشتر") },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
            }
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LessonDetailScreen(lesson: Lesson, modifier: Modifier = Modifier) {
    val scrollState = rememberScrollState()
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        DetailHeader(lesson)

        ElevatedCard(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.elevatedCardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(text = "نمایش کامپوننت", style = MaterialTheme.typography.titleMedium)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 420.dp)
                        .clip(RoundedCornerShape(12.dp))
                ) {
                    lesson.content()
                }
            }
        }
    }
}

@Composable
private fun DetailHeader(lesson: Lesson) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.08f)
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(
                    imageVector = Icons.Default.PlayCircle,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(text = lesson.title, style = MaterialTheme.typography.headlineSmall)
                    Text(
                        text = lesson.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            LessonMetaRow(lesson)
            LessonTagsRow(tags = lesson.tags)

            AssistChip(
                onClick = {},
                label = { Text("پیش‌نمایش زنده آماده است") },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                },
                colors = AssistChipDefaults.assistChipColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    labelColor = MaterialTheme.colorScheme.onSurface
                )
            )
        }
    }
}