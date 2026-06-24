package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EducationScreen(
    modifier: Modifier = Modifier
) {
    var activeSubTab by remember { mutableIntStateOf(0) } // 0 = Psychoeducation, 1 = Cognitive Rehab Game

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Insights & Mind Training",
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                        Text(
                            text = "Learn schizophrenia coping skills and support memory.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Elegant sub-tabs for switching between readings and training game
            TabRow(
                selectedTabIndex = activeSubTab,
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.primary,
                modifier = Modifier.fillMaxWidth()
            ) {
                Tab(
                    selected = activeSubTab == 0,
                    onClick = { activeSubTab = 0 },
                    text = { Text("Psychoeducation", fontWeight = FontWeight.Bold, fontSize = 14.sp) },
                    icon = { Icon(Icons.Default.MenuBook, contentDescription = null, modifier = Modifier.size(20.dp)) }
                )
                Tab(
                    selected = activeSubTab == 1,
                    onClick = { activeSubTab = 1 },
                    text = { Text("Mind Training", fontWeight = FontWeight.Bold, fontSize = 14.sp) },
                    icon = { Icon(Icons.Default.Psychology, contentDescription = null, modifier = Modifier.size(20.dp)) }
                )
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.background)
            ) {
                if (activeSubTab == 0) {
                    PsychoeducationTab()
                } else {
                    CognitiveRehabilitationTab()
                }
            }
        }
    }
}

// PSYCHOEDUCATION READINGS
@Composable
fun PsychoeducationTab() {
    val topics = listOf(
        PsychoeducationTopic(
            title = "1. Understanding Schizophrenia",
            shortDesc = "Learn the neurobiology and demystify the symptoms.",
            fullContent = "Schizophrenia is a complex, long-term biological brain condition. It affects roughly 1% of the population worldwide. It involves imbalances in brain chemicals like dopamine and glutamate, which coordinate perception and thoughts.\n\nSymptom clusters typically include:\n• Positive symptoms (additional experiences, like auditory hallucinations or fixed beliefs/delusions).\n• Negative symptoms (reduced motivation, emotional flatness, social withdrawal).\n• Cognitive symptoms (difficulties with working memory, attention, or decision-making).\n\nUnderstanding that these are organic brain glitches—and not flaws of character or personal failures—helps break internal stigma and allows you to look at episodes with clinical objectivity.",
            icon = Icons.Default.Psychology
        ),
        PsychoeducationTopic(
            title = "2. Medication: Your Foundation",
            shortDesc = "How antipsychotic treatments restore chemical balance.",
            fullContent = "Antipsychotics are the cornerstone of schizophrenia management. They work primarily by modifying chemical receptor signals in brain pathways to quiet down hyperactive sensory responses (like hearing voices).\n\nKey Principles for Success:\n• Consistency is Key: Stopping medication abruptly is the #1 predictor of relapse. Keep taking it even when you feel completely fine.\n• Side-Effect Advocacy: If you experience fatigue, restless muscles (akathisia), or weight changes, discuss them honestly with your doctor. Do not quit treatment; psychiatrists can adjust dosages or switch to alternative, well-tolerated formulas.\n• Long-Acting Injections: If daily pills are tough to remember, ask your doctor about monthly or multi-month injections (LAIs).",
            icon = Icons.Default.Healing
        ),
        PsychoeducationTopic(
            title = "3. Relapse Prevention & Warnings",
            shortDesc = "How to spot early warning signs and act preemptively.",
            fullContent = "A relapse rarely happens overnight. The brain usually provides subtle warning indicators days or weeks before an acute episode occurs.\n\nCommon Warning Signs:\n• Changes in sleep patterns (insomnia, staying up all night).\n• Increasing social isolation or withdrawing from family.\n• Irritability, anxiety, or suspiciousness/paranoia.\n• Forgetting or skipping medication.\n• Subtly hearing background whispers or feeling overly distracted.\n\nPreemptive Action Plan:\nWhen you notice these signs, immediately contact your doctor or caregiver, request a medication check, and reduce external stressors or sensory overload.",
            icon = Icons.Default.NotificationsActive
        ),
        PsychoeducationTopic(
            title = "4. Daily Living & Coping Strategies",
            shortDesc = "Structuring a supportive, calm lifestyle for recovery.",
            fullContent = "A predictable daily routine protects the brain from the cognitive distress and chaos that triggers relapse.\n\nKey Lifestyle Guidelines:\n• Sleep Hygiene: Maintain a strict sleep schedule. Insomnia dramatically heightens psychosis risk.\n• Stress Management: Avoid high-pressure environments. Set boundaries and take regular relaxation breaks.\n• Avoiding Substances: Alcohol, cannabis, and stimulants significantly disrupt neurochemistry, making medications less effective and triggering severe psychotic symptoms.\n• Stay Socially Connected: Even small, low-stress interactions with family, therapists, or support groups promote emotional stability and provide reality anchors.",
            icon = Icons.Default.Eco
        )
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "Coping & Management Insights",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Bite-sized clinically-informed guides designed to support psychoeducation and empower your daily recovery journey.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        items(topics.size) { index ->
            TopicExpandableCard(topic = topics[index])
        }
    }
}

data class PsychoeducationTopic(
    val title: String,
    val shortDesc: String,
    val fullContent: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

@Composable
fun TopicExpandableCard(topic: PsychoeducationTopic) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded }
            .testTag("topic_card_${topic.title.replace(" ", "_")}"),
        colors = CardDefaults.cardColors(
            containerColor = if (expanded) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.15f) else MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = topic.icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(28.dp)
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = topic.title,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = topic.shortDesc,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                }
                Icon(
                    imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = if (expanded) "Collapse" else "Expand",
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            AnimatedVisibility(
                visible = expanded,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                Column {
                    Spacer(modifier = Modifier.height(16.dp))
                    HorizontalDivider(color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f))
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = topic.fullContent,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.9f),
                        lineHeight = 22.sp
                    )
                }
            }
        }
    }
}


// COGNITIVE REHABILITATION GAME (Mind Training)
@Composable
fun CognitiveRehabilitationTab() {
    val coroutineScope = rememberCoroutineScope()

    // Game state
    var isPlaying by remember { mutableStateOf(false) }
    var patternSequence by remember { mutableStateOf(listOf<Int>()) } // List of grid indexes 0-8
    var userSequence by remember { mutableStateOf(listOf<Int>()) }
    var isShowingPattern by remember { mutableStateOf(false) }
    var activeFlashIndex by remember { mutableStateOf(-1) } // The index of grid cell that is currently flashing
    var score by remember { mutableIntStateOf(0) }
    var lives by remember { mutableIntStateOf(3) }
    var gameMessage by remember { mutableStateOf("Ready to train focus?") }

    // Start a new game or next level
    val startNextLevel: () -> Unit = {
        userSequence = emptyList()
        isShowingPattern = true
        isPlaying = true

        // Generate a random sequence based on score. Higher score = longer sequence (3 up to 5)
        val seqLength = (3 + (score / 2)).coerceAtMost(6)
        val newPattern = List(seqLength) { (0..8).random() }
        patternSequence = newPattern

        coroutineScope.launch {
            gameMessage = "Observe the pattern..."
            delay(1000)
            for (idx in newPattern) {
                activeFlashIndex = idx
                delay(800)
                activeFlashIndex = -1
                delay(300)
            }
            isShowingPattern = false
            activeFlashIndex = -1
            gameMessage = "Your turn! Replicate the pattern."
        }
    }

    val resetGame: () -> Unit = {
        score = 0
        lives = 3
        gameMessage = "Train your attention with sequence recall."
        isPlaying = false
        patternSequence = emptyList()
        userSequence = emptyList()
    }

    val onGridClick: (Int) -> Unit = { index ->
        if (isPlaying && !isShowingPattern) {
            coroutineScope.launch {
                // Visual feedback highlight
                activeFlashIndex = index
                delay(150)
                activeFlashIndex = -1

                val expectedIndex = userSequence.size
                if (patternSequence[expectedIndex] == index) {
                    // Correct tap
                    userSequence = userSequence + index
                    if (userSequence.size == patternSequence.size) {
                        // Level complete!
                        score++
                        gameMessage = "Excellent! Correct sequence."
                        delay(800)
                        startNextLevel()
                    }
                } else {
                    // Wrong tap
                    lives--
                    if (lives <= 0) {
                        gameMessage = "Game over! You scored $score."
                        isPlaying = false
                    } else {
                        gameMessage = "Incorrect. Try that sequence again!"
                        userSequence = emptyList()
                        // Re-show the pattern
                        isShowingPattern = true
                        delay(1000)
                        for (idx in patternSequence) {
                            activeFlashIndex = idx
                            delay(800)
                            activeFlashIndex = -1
                            delay(300)
                        }
                        isShowingPattern = false
                        gameMessage = "Try again!"
                    }
                }
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Cognitive Rehabilitation Training",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Simple, non-punitive focus training helps support the prefrontal cortex, enhancing working memory and executive functioning.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 8.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Status Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Row(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(text = "Score: $score", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyLarge)
                    Text(text = "Target Length: ${(3 + (score / 2)).coerceAtMost(6)} blocks", style = MaterialTheme.typography.bodySmall)
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(text = "Lives: ${"❤ ".repeat(lives.coerceAtLeast(0))}", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.error)
                    Text(text = gameMessage, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Medium)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // 3x3 Grid
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .size(240.dp)
                .testTag("memory_grid")
        ) {
            for (row in 0..2) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) {
                    for (col in 0..2) {
                        val index = row * 3 + col
                        val isFlashing = activeFlashIndex == index

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxSize()
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    when {
                                        isFlashing -> MaterialTheme.colorScheme.secondary
                                        else -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)
                                    }
                                )
                                .clickable(enabled = isPlaying && !isShowingPattern) {
                                    onGridClick(index)
                                }
                                .testTag("grid_cell_$index")
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        if (!isPlaying) {
            Button(
                onClick = {
                    resetGame()
                    startNextLevel()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("start_game_button"),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Text(if (score > 0) "Play Again" else "Start Mind Training", fontWeight = FontWeight.Bold)
            }
        } else {
            OutlinedButton(
                onClick = resetGame,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("quit_game_button")
            ) {
                Text("Quit Training")
            }
        }
    }
}
