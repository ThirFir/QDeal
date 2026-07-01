package com.thirfir.feature.deal.main.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.thirfir.core.designsystem.R
import com.thirfir.core.designsystem.component.text.DateTimeText
import com.thirfir.core.designsystem.component.text.PriceText
import com.thirfir.core.designsystem.theme.QDealTheme
import com.thirfir.core.model.Deal
import com.thirfir.core.model.DealCategory
import com.thirfir.feature.deal.main.viewmodel.DealsUiState
import java.time.LocalDateTime

@Composable
internal fun DealsScreenSuccessContent(
    state: DealsUiState.Success,
    onItemClick: (Deal) -> Unit,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier
    ) {
        LazyColumn(
            modifier = Modifier.padding(horizontal = 24.dp)
        ) {
            items(
                items = state.deals
            ) {
                DealItem(
                    deal = it,
                    onClick = onItemClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 10.dp)
                )
            }
        }
    }
}

@Composable
internal fun DealItem(
    deal: Deal,
    onClick: (Deal) -> Unit,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier
            .clip(
                RoundedCornerShape(12.dp)
            )
            .border(
                shape = RoundedCornerShape(12.dp),
                width = 1.dp,
                color = QDealTheme.colors.gray200
            ).clickable {
                onClick(deal)
            }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min)
        ) {
            if (LocalInspectionMode.current)
                Image(
                    painter = painterResource(R.drawable.img),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(10.dp))
                        .aspectRatio(.9f),
                    contentScale = ContentScale.Crop
                )
            else {
                AsyncImage(
                    model = deal.imageUrl,
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(10.dp))
                        .aspectRatio(.85f),
                    contentScale = ContentScale.Crop
                )
            }

            Column(
                modifier = Modifier.padding(
                    horizontal = 14.dp,
                    vertical = 12.dp
                )
            ) {
                Text(
                    text = deal.title + "\n",
                    style = QDealTheme.typography.titleMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.fillMaxWidth()
                )

                PriceText(
                    price = deal.price,
                    style = QDealTheme.typography.titleLarge,
                    color = QDealTheme.colors.blue600,
                    maxLines = 1,
                    modifier = Modifier.padding(top = 16.dp)
                )

                Row(
                    modifier = Modifier.padding(top = 12.dp)
                ) {
                    Text(
                        text = deal.shop,
                        style = QDealTheme.typography.labelLarge,
                        color = QDealTheme.colors.gray700,
                        maxLines = 1,
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    DateTimeText(
                        dateTime = deal.uploadedAt,
                        style = QDealTheme.typography.labelLarge,
                        color = QDealTheme.colors.gray500,
                        maxLines = 1,
                    )
                }
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
private fun DealItemPreview() {
    DealsScreenSuccessContent(
        state = DealsUiState.Success(
            deals = buildList {
                repeat(10) {
                    add(
                        Deal(
                            id = 0,
                            title = "물통 리터당 1,200 급처당 1,200 급처당 1,200 급처당 1,200 급처당 1,200 급처당 1,200 급처",
                            category = DealCategory.GAME,
                            price = 1200,
                            deliveryCharge = 0,
                            shop = "메소마켓",
                            link = "https://",
                            imageUrl = "https:/",
                            uploadedAt = LocalDateTime.now()
                        )
                    )
                }
            }
        ),
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp),
        onItemClick = {}
    )
}
