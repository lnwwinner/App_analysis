package com.example.ui.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.R
import com.example.core.engine.analysis.Finding
import com.example.core.engine.analysis.AnalysisResult
import com.example.ui.theme.*

@Composable
fun DashboardScreen(
    modifier: Modifier = Modifier, 
    onOpenDrawer: () -> Unit = {},
    viewModel: DashboardViewModel = viewModel(factory = DashboardViewModelFactory())
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(AppBackground)
    ) {
        TopBar(onOpenDrawer = onOpenDrawer)

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(12.dp)
        ) {
            ProjectHealthCard()
            Spacer(modifier = Modifier.height(12.dp))

            when (val state = uiState) {
                is DashboardUiState.Loading -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = AppPrimary)
                    }
                }
                is DashboardUiState.Error -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Error: ${state.message}", color = Red500)
                    }
                }
                is DashboardUiState.Success -> {
                    val findings = state.analysisResult.findings
                    DensityGrid(findings)
                    Spacer(modifier = Modifier.height(12.dp))
                    ChecklistSection(findings, modifier = Modifier.weight(1f))
                }
            }
        }
        BottomNav()
    }
}

@Composable
fun TopBar(onOpenDrawer: () -> Unit = {}) {
    Row(
    modifier = Modifier
        .fillMaxWidth()
        .height(64.dp)
        .background(Color.White)
        .shadow(elevation = 1.dp)
        .padding(horizontal = 8.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.SpaceBetween
    ) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        IconButton(onClick = onOpenDrawer) {
        Icon(Icons.Default.Menu, contentDescription = "Menu")
        }
        Spacer(modifier = Modifier.width(4.dp))
        Box(
        modifier = Modifier
            .size(40.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(AppPrimary),
        contentAlignment = Alignment.Center
        ) {
        Text("🛡️", fontSize = 20.sp)
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column {
        Text(
            text = stringResource(R.string.title_nexus_core_analysis),
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = Slate900,
            lineHeight = 16.sp
        )
        Text(
            text = stringResource(R.string.mode_principal_architect),
            fontSize = 10.sp,
            fontWeight = FontWeight.SemiBold,
            color = Slate500,
            letterSpacing = 1.sp
        )
        }
    }
    Row {
        IconButton(onClick = { /*TODO*/ }) {
        Text("🔍", fontSize = 20.sp)
        }
        IconButton(onClick = { /*TODO*/ }) {
        Text("⚙️", fontSize = 20.sp)
        }
    }
    }
}

@Composable
fun ProjectHealthCard() {
    Column(
    modifier = Modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(24.dp))
        .background(AppPrimaryContainer)
        .padding(16.dp)
    ) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top
    ) {
        Box(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(Color.White.copy(alpha = 0.5f))
            .padding(horizontal = 8.dp, vertical = 4.dp)
        ) {
        Text(
            text = stringResource(R.string.stage_mvp_review),
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = Slate900
        )
        }
        Text(
        text = stringResource(R.string.id_label),
        fontSize = 10.sp,
        fontFamily = FontFamily.Monospace,
        color = AppOnPrimaryContainer
        )
    }
    Spacer(modifier = Modifier.height(8.dp))
    Text(
        text = stringResource(R.string.unified_auth_microservice),
        fontSize = 18.sp,
        fontWeight = FontWeight.SemiBold,
        color = AppOnPrimaryContainer,
        lineHeight = 22.sp
    )
    Spacer(modifier = Modifier.height(4.dp))
    Text(
        text = stringResource(R.string.infrastructure_audit),
        fontSize = 12.sp,
        color = AppOnPrimaryContainer.copy(alpha = 0.8f)
    )
    }
}

@Composable
fun DensityGrid(findings: List<Finding>) {
    val archFinding = findings.find { it.category == Finding.Category.ARCHITECTURE }
    val perfFinding = findings.find { it.category == Finding.Category.PERFORMANCE }
    val riskFinding = findings.find { it.category == Finding.Category.SECURITY }

    Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
    Column(
        modifier = Modifier.weight(1f),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        MetricCard(
        title = stringResource(R.string.architecture_review),
        value = if (archFinding != null) "92%" else "N/A",
        valueColor = Green600,
        subtitle = archFinding?.description ?: stringResource(R.string.arch_subtitle)
        )
        MetricCard(
        title = stringResource(R.string.performance),
        value = if (perfFinding != null) "142ms" else "N/A",
        valueColor = Blue600,
        subtitle = perfFinding?.description ?: stringResource(R.string.perf_subtitle)
        )
    }
    Column(
        modifier = Modifier.weight(1f),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        MetricCard(
        title = stringResource(R.string.risk_assessment),
        value = riskFinding?.severity?.name ?: stringResource(R.string.status_critical),
        valueColor = if (riskFinding?.severity == Finding.Severity.CRITICAL) Red500 else Green600,
        subtitle = riskFinding?.description ?: stringResource(R.string.risk_subtitle)
        )
        MetricCard(
        title = stringResource(R.string.ai_readiness),
        value = stringResource(R.string.status_optimal),
        valueColor = Slate900,
        subtitle = stringResource(R.string.ai_subtitle)
        )
    }
    }
}

@Composable
fun MetricCard(title: String, value: String, valueColor: Color, subtitle: String) {
    Column(
    modifier = Modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(16.dp))
        .background(Color.White)
        .border(1.dp, Slate200, RoundedCornerShape(16.dp))
        .padding(12.dp)
    ) {
    Text(
        text = title.uppercase(),
        fontSize = 10.sp,
        fontWeight = FontWeight.Bold,
        color = Slate500,
    )
    Spacer(modifier = Modifier.height(4.dp))
    Text(
        text = value,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        fontFamily = FontFamily.Monospace,
        color = valueColor
    )
    Spacer(modifier = Modifier.height(4.dp))
    Text(
        text = subtitle,
        fontSize = 10.sp,
        color = Slate900,
        lineHeight = 12.sp
    )
    }
}

@Composable
fun ChecklistSection(findings: List<Finding>, modifier: Modifier = Modifier) {
    Column(
    modifier = modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(24.dp))
        .background(Color.White)
        .border(1.dp, Slate200, RoundedCornerShape(24.dp))
    ) {
    Row(
        modifier = Modifier
        .fillMaxWidth()
        .background(Slate50)
        .padding(12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
        text = "LIVE FINDINGS (${findings.size})",
        fontSize = 11.sp,
        fontWeight = FontWeight.Bold,
        color = Slate900,
        letterSpacing = 0.5.sp
        )
        Text(
        text = stringResource(R.string.view_all),
        fontSize = 10.sp,
        fontWeight = FontWeight.Bold,
        color = AppPrimary,
        modifier = Modifier.clickable { }
        )
    }
    HorizontalDivider(color = Slate100, thickness = 1.dp)

    LazyColumn(modifier = Modifier.fillMaxSize().background(Slate100)) {
        items(findings) { finding ->
        val isCritical = finding.severity == Finding.Severity.CRITICAL || finding.severity == Finding.Severity.HIGH
        Row(
            modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 1.dp)
            .background(Color.White)
            .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
            modifier = Modifier
                .size(20.dp)
                .border(1.dp, if (isCritical) Red400 else Slate300, RoundedCornerShape(4.dp)),
            contentAlignment = Alignment.Center
            ) {
            if (isCritical) {
                Text("!", color = Red500, fontSize = 10.sp, fontWeight = FontWeight.Bold)
            }
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
            Text(
                text = "${finding.category.name} - ${finding.location ?: "Global"}",
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = Slate900,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = finding.description,
                fontSize = 10.sp,
                color = Slate500
            )
            }
        }
        }
    }
    }
}

@Composable
fun BottomNav() {
    Row(
    modifier = Modifier
        .fillMaxWidth()
        .height(80.dp)
        .background(Color.White)
        .shadow(elevation = 8.dp, ambientColor = Slate200, spotColor = Slate200)
        .padding(horizontal = 8.dp),
    horizontalArrangement = Arrangement.SpaceAround,
    verticalAlignment = Alignment.CenterVertically
    ) {
    NavItem("📊", stringResource(R.string.nav_audit), true)
    NavItem("🏗️", stringResource(R.string.nav_arch), false)
    NavItem("⚠️", stringResource(R.string.nav_risks), false)
    NavItem("🚀", stringResource(R.string.nav_launch), false)
    
    Box(
        modifier = Modifier
        .size(48.dp)
        .shadow(8.dp, RoundedCornerShape(16.dp))
        .clip(RoundedCornerShape(16.dp))
        .background(AppPrimary)
        .clickable { },
        contentAlignment = Alignment.Center
    ) {
        Icon(Icons.Default.Add, contentDescription = "Add", tint = Color.White)
    }
    }
}

@Composable
fun NavItem(icon: String, label: String, selected: Boolean) {
    Column(
    horizontalAlignment = Alignment.CenterHorizontally,
    modifier = Modifier
        .clickable { }
        .padding(8.dp)
    ) {
    Text(
        text = icon,
        fontSize = 20.sp,
        modifier = Modifier.padding(bottom = 4.dp),
        color = if (selected) Color.Unspecified else Color.Unspecified.copy(alpha = 0.5f)
    )
    Text(
        text = label,
        fontSize = 10.sp,
        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
        color = if (selected) AppPrimary else Slate900.copy(alpha = 0.5f)
    )
    }
}
