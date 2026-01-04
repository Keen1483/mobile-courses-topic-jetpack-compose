package com.dongmo.coursetopic

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dongmo.coursetopic.data.Datasource
import com.dongmo.coursetopic.model.Topic
import com.dongmo.coursetopic.ui.theme.CourseTopicTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CourseTopicTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CourseTopicApp()
                }
            }
        }
    }
}

@Composable
fun CourseTopicApp() {
    val layoutDirection = LocalLayoutDirection.current
    Surface(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(
                start = WindowInsets.safeDrawing.asPaddingValues()
                    .calculateStartPadding(layoutDirection),
                end = WindowInsets.safeDrawing.asPaddingValues()
                    .calculateEndPadding(layoutDirection)
            )
    ) {
        TopicList(
            topics = Datasource().loadTopics(),
            modifier = Modifier
        )
    }
}

@Composable
fun TopicItem(topic: Topic, modifier: Modifier = Modifier
) {
    Row (
        modifier = Modifier
            .clip(shape = RoundedCornerShape(12.dp))
            .background(color = Color.LightGray)
    ) {
        Image(
            painter = painterResource(topic.imageResourceId),
            contentDescription = stringResource(topic.nameResourceId),
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .width(68.dp)
                .height(68.dp)
        )
        Column(
            modifier = Modifier
                .padding(top = 16.dp, end = 16.dp)
        ) {
            Text(
                text = stringResource(topic.nameResourceId),
                modifier = Modifier
                    .padding(start = 16.dp, bottom = 8.dp),
                style = MaterialTheme.typography.bodyMedium
            )
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(R.drawable.ic_grain),
                    contentDescription = null,
                    colorFilter = ColorFilter.tint(Color.Black),
                    modifier = Modifier
                        .padding(start = 16.dp, end = 8.dp)

                )
                Text(
                    text = stringResource(topic.associatedCoursesNumber),
                    style = MaterialTheme.typography.labelMedium
                )
            }
        }
    }
}

@Composable
fun TopicList(topics: List<Topic>, modifier: Modifier = Modifier) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(8.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(items = topics) { topic ->
            TopicItem(topic = topic, modifier = Modifier)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TopicItemPreview() {
    val topics = listOf(
        Topic(R.drawable.architecture, R.string.architecture, R.string.architecture_topics),
        Topic(R.drawable.automotive, R.string.automotive, R.string.automotive_topics),
        Topic(R.drawable.biology, R.string.biology, R.string.biology_topics),
        Topic(R.drawable.business, R.string.business, R.string.business_topics)
    )
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(items = topics) { topic ->
            TopicItem(topic = topic, modifier = Modifier)
        }
    }

//    TopicItem(
//        topic = Topic(R.drawable.architecture, R.string.architecture, R.string.architecture_topics),
//        modifier = Modifier
//    )
}