package com.fusheng.community.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.fusheng.community.navigation.AppDestination
import com.fusheng.community.navigation.BottomDestinations
import com.fusheng.community.ui.theme.FushengBlue
import com.fusheng.community.ui.theme.FushengBlueSoft
import com.fusheng.community.ui.theme.FushengCard as FushengCardColor
import com.fusheng.community.ui.theme.FushengGreen
import com.fusheng.community.ui.theme.FushengGreenSoft
import com.fusheng.community.ui.theme.FushengLine
import com.fusheng.community.ui.theme.FushengMuted
import com.fusheng.community.ui.theme.FushengPurple
import com.fusheng.community.ui.theme.FushengPurpleSoft
import com.fusheng.community.ui.theme.FushengText

@Composable
fun PageTitle(title: String, subtitle: String? = null) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        if (subtitle != null) {
            Spacer(Modifier.height(4.dp))
            Text(subtitle, color = FushengMuted, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
fun FushengTopBar(title: String, onBack: (() -> Unit)? = null, action: String? = null, onAction: (() -> Unit)? = null) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .border(1.dp, FushengLine)
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (onBack != null) {
            CircularBackButton(onClick = onBack)
            Spacer(Modifier.width(12.dp))
        }
        Text(title, modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold, color = FushengText, style = MaterialTheme.typography.titleMedium)
        if (action != null && onAction != null) {
            Text(action, color = FushengBlue, modifier = Modifier.clickable { onAction() })
        }
    }
}

@Composable
fun CircularBackButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .size(44.dp)
            .shadow(3.dp, CircleShape, clip = false)
            .clip(CircleShape)
            .background(FushengBlueSoft)
            .border(1.dp, FushengLine, CircleShape)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            "<",
            color = FushengBlue,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleMedium
        )
    }
}

@Composable
fun FushengCard(modifier: Modifier = Modifier, tonal: Boolean = false, content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = if (tonal) FushengBlueSoft else Color.White),
        shape = RoundedCornerShape(18.dp),
        border = if (tonal) null else androidx.compose.foundation.BorderStroke(1.dp, FushengLine),
        elevation = CardDefaults.cardElevation(defaultElevation = if (tonal) 0.dp else 1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp), content = content)
    }
}

@Composable
fun SectionHeader(title: String, action: String? = null, onAction: (() -> Unit)? = null) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text(title, modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold, color = FushengText)
        if (action != null && onAction != null) {
            Text(action, color = FushengBlue, style = MaterialTheme.typography.bodySmall, modifier = Modifier.clickable { onAction() })
        }
    }
}

@Composable
fun Tag(text: String, selected: Boolean = false, tone: String = "blue", modifier: Modifier = Modifier, onClick: (() -> Unit)? = null) {
    val bg = when {
        selected -> FushengBlueSoft
        tone == "green" -> FushengGreenSoft
        tone == "purple" -> FushengPurpleSoft
        else -> FushengCardColor
    }
    val fg = when (tone) {
        "green" -> FushengGreen
        "purple" -> FushengPurple
        else -> if (selected) FushengBlue else FushengMuted
    }
    Text(
        text = text,
        color = fg,
        style = MaterialTheme.typography.labelMedium,
        modifier = modifier
            .clip(RoundedCornerShape(999.dp))
            .background(bg)
            .then(if (selected) Modifier.border(1.dp, FushengBlue, RoundedCornerShape(999.dp)) else Modifier)
            .clickable(enabled = onClick != null) { onClick?.invoke() }
            .padding(horizontal = 12.dp, vertical = 7.dp)
    )
}

@Composable
fun ChipRows(items: List<String>, selected: Set<String> = emptySet(), onToggle: ((String) -> Unit)? = null) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        items.chunked(3).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                row.forEach { item ->
                    Tag(item, selected = selected.contains(item), onClick = onToggle?.let { { it(item) } })
                }
            }
        }
    }
}

@Composable
fun PrimaryButton(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = modifier.height(46.dp),
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(containerColor = FushengBlue)
    ) {
        Text(text)
    }
}

@Composable
fun SecondaryButton(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.height(46.dp),
        shape = RoundedCornerShape(14.dp)
    ) {
        Text(text, color = FushengBlue)
    }
}

@Composable
fun ListRow(title: String, subtitle: String, meta: String? = null, unread: Boolean = false, onClick: (() -> Unit)? = null) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(if (unread) FushengBlueSoft else Color.White)
            .clickable(enabled = onClick != null) { onClick?.invoke() }
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(if (unread) FushengBlue else FushengCardColor),
            contentAlignment = Alignment.Center
        ) {
            Text(title.take(1), color = if (unread) Color.White else FushengBlue, fontWeight = FontWeight.Bold)
        }
        Column(modifier = Modifier.weight(1f).padding(start = 10.dp)) {
            Text(title, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(subtitle, color = FushengMuted, style = MaterialTheme.typography.bodySmall, maxLines = 2, overflow = TextOverflow.Ellipsis)
        }
        if (meta != null) {
            Text(meta, color = FushengMuted, style = MaterialTheme.typography.labelSmall)
        }
    }
}

@Composable
fun BottomNavigationBar(current: AppDestination, onNavigate: (AppDestination) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .border(1.dp, FushengLine)
            .padding(horizontal = 10.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        BottomDestinations.forEach { destination ->
            val active = current == destination
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .clip(RoundedCornerShape(18.dp))
                    .background(if (active) FushengBlueSoft else Color.Transparent)
                    .clickable { onNavigate(destination) }
                    .padding(horizontal = 8.dp, vertical = 7.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(26.dp)
                        .clip(CircleShape)
                        .background(if (active) Color.White else FushengCardColor),
                    contentAlignment = Alignment.Center
                ) {
                    Text(destination.title.take(1), color = if (active) FushengBlue else FushengMuted, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelSmall)
                }
                Text(destination.title, color = if (active) FushengBlue else FushengMuted, fontWeight = if (active) FontWeight.Bold else FontWeight.Normal, style = MaterialTheme.typography.labelSmall)
            }
        }
    }
}

@Composable
fun StepIndicator(current: Int) {
    val steps = listOf("选择关注内容", "选择常用工具", "完成推荐")
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        steps.forEachIndexed { index, step ->
            Tag("${index + 1} $step", selected = current == index + 1, modifier = Modifier.weight(1f))
        }
    }
}
