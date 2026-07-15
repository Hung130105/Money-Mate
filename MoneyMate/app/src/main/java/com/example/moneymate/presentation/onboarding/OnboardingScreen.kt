package com.example.moneymate.presentation.onboarding

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moneymate.presentation.common.components.MMButton
import com.example.moneymate.presentation.theme.PrimaryGreen
import kotlinx.coroutines.launch

data class OnboardingPage(
    val title: String,
    val description: String,
    val icon: String // Using String as a placeholder for Emoji/Image
)

val onboardingPages = listOf(
    OnboardingPage(
        "Quản lý chi tiêu dễ dàng",
        "Theo dõi mọi khoản thu chi của bạn một cách nhanh chóng và chính xác.",
        "📱"
    ),
    OnboardingPage(
        "AI phân tích tài chính",
        "Hiểu rõ dòng tiền và thói quen chi tiêu với trợ lý ảo thông minh.",
        "🤖"
    ),
    OnboardingPage(
        "Lập kế hoạch tiết kiệm",
        "Đặt mục tiêu và nhận đề xuất phù hợp để đạt được ước mơ của bạn.",
        "🎯"
    )
)

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun OnboardingScreen(
    onFinish: () -> Unit
) {
    val pagerState = rememberPagerState(pageCount = { onboardingPages.size })
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.weight(1f))

        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxWidth()
        ) { index ->
            val page = onboardingPages[index]
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = page.icon,
                    fontSize = 120.sp
                )
                Spacer(modifier = Modifier.height(40.dp))
                Text(
                    text = page.title,
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    ),
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = page.description,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = Color.Gray
                    ),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 24.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        // Indicator
        Row(
            modifier = Modifier.height(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            repeat(onboardingPages.size) { iteration ->
                val color = if (pagerState.currentPage == iteration) PrimaryGreen else Color.LightGray
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(color, shape = MaterialTheme.shapes.small)
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        MMButton(
            text = if (pagerState.currentPage == onboardingPages.size - 1) "Bắt đầu ngay" else "Tiếp theo",
            onClick = {
                if (pagerState.currentPage < onboardingPages.size - 1) {
                    scope.launch {
                        pagerState.animateScrollToPage(pagerState.currentPage + 1)
                    }
                } else {
                    onFinish()
                }
            }
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        if (pagerState.currentPage < onboardingPages.size - 1) {
            TextButton(onClick = onFinish) {
                Text("Bỏ qua", color = Color.Gray)
            }
        } else {
            Spacer(modifier = Modifier.height(48.dp)) // Space for Skip button
        }
    }
}
