package com.example.android_task.comosables

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.android_task.R
import com.example.android_task.data.entity.BirdObservation
import com.example.android_task.viewModel.ListScreenViewModel
import com.example.android_task.ui.theme.AndroidtaskTheme
import com.journeyapps.barcodescanner.ScanContract
import com.journeyapps.barcodescanner.ScanOptions

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(
    viewModel: ListScreenViewModel = hiltViewModel()
) {
    val listTasks = viewModel.listToDisplay.collectAsStateWithLifecycle(emptyList())
    val isRefreshing by viewModel.isRefreshing.collectAsStateWithLifecycle()
    val searchBarVisible by viewModel.searchBarVisible.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()

    val scanLauncher = rememberLauncherForActivityResult(
        contract = ScanContract(),
        onResult = { result ->
            viewModel.handleScanResult(result.contents)
        }
    )

    val startScanAction: () -> Unit = {
        scanLauncher.launch(
            ScanOptions()
                .apply {
                    setDesiredBarcodeFormats(ScanOptions.ALL_CODE_TYPES)
                    setBeepEnabled(true)
                    setOrientationLocked(false)
                }
        )
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            if (searchBarVisible) {
                MySearchBar(
                    searchQuery,
                    { viewModel.onQueryChanged(it) },
                    {
                    },
                    {
                        viewModel.toggleSearchBarVisibility()
                        viewModel.onQueryChanged("")
                    }
                )
            } else {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        titleContentColor = MaterialTheme.colorScheme.primary,
                    ),
                    title = {
                        Text(
                            "Birds Observations",
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    actions = {
                        IconButton(
                            onClick = { viewModel.toggleSearchBarVisibility() }
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Search,
                                contentDescription = "Search"
                            )
                        }
                        IconButton(onClick = { startScanAction() }) {
                            Icon(
                                painter = painterResource(id = R.drawable.qr_code_24px),
                                contentDescription = "Scan QR Code"
                            )
                        }
                    },
                )
            }
        }
    ) { innerPadding ->
        LazyList(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            listTasks = listTasks.value,
            isRefreshing = isRefreshing,
            onRefresh = { viewModel.onRefresh() }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LazyList(
    modifier: Modifier,
    listTasks: List<BirdObservation>,
    isRefreshing: Boolean,
    onRefresh: () -> Unit
) {
    PullToRefreshBox(
        isRefreshing = isRefreshing,
        onRefresh = onRefresh,
        modifier = Modifier
            .fillMaxSize()
    ) {
        LazyColumn(
            modifier = modifier
        ) {
            items(listTasks) { bird ->
                ItemCard(
                    bird.comName,
                    bird.sciName,
                    bird.locName,
                    bird.obsDt,
                    bird.howMany,
                    bird.lat,
                    bird.lng,
                    bird.obsValid,
                    bird.obsReviewed,
                    bird.locationPrivate
                )
            }
        }
    }
}

@Composable
fun ItemCard(
    comName: String,
    sciName: String,
    locName: String,
    obsDt: String,
    howMany: Int,
    lat: Double,
    lng: Double,
    obsValid: Boolean,
    obsReviewed: Boolean,
    locationPrivate: Boolean
) {
    Card(
        modifier = Modifier
            .padding(20.dp)
            .fillMaxWidth()
            .wrapContentHeight(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp),
        border = BorderStroke(1.dp, Color.Black)
    ) {
        Column(
            modifier = Modifier
                .padding(10.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = comName,
                style = MaterialTheme.typography.headlineLarge,
                textAlign = TextAlign.Center
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(5.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Scientific name: ",
                    Modifier.padding(end = 5.dp),
                    style = MaterialTheme.typography.titleSmall,
                )
                Text(
                    text = sciName,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                )
            }
            Column (
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(5.dp)
            ) {
                Text(
                    text = "Location address: ",
                    Modifier.padding(end = 5.dp),
                    style = MaterialTheme.typography.titleSmall
                )
                Text(
                    text = locName,
                    Modifier.padding(start = 10.dp),
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(5.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Date of the observation: ",
                    Modifier.padding(end = 5.dp),
                    style = MaterialTheme.typography.titleSmall
                )
                Text(
                    text = obsDt,
                    Modifier.padding(start = 10.dp),
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(5.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Quantity: ",
                    Modifier.padding(end = 5.dp),
                    style = MaterialTheme.typography.titleSmall
                )
                Text(
                    text = howMany.toString(),
                    Modifier.padding(start = 10.dp),
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(5.dp)
            ) {
                Text(
                    text = "Coordinates: ",
                    Modifier.padding(end = 5.dp),
                    style = MaterialTheme.typography.titleSmall
                )
                Text(
                    text = "Longitude: $lng     Latitude: $lat",
                    Modifier.padding(start = 5.dp, end = 5.dp),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            if (obsValid)
            Text(
                text = "Observation is valid",
                Modifier.padding(5.dp),
                style = MaterialTheme.typography.titleSmall
            )
            if (obsReviewed)
                Text(
                    text = "Observation is reviewed",
                    Modifier.padding(5.dp),
                    style = MaterialTheme.typography.titleSmall
                )
            if (locationPrivate)
            Text(
                text = "Location is private",
                Modifier.padding(5.dp),
                style = MaterialTheme.typography.titleSmall
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewList() {
    AndroidtaskTheme {
        Column(Modifier.fillMaxSize()) {
            LazyList(
                modifier = Modifier.fillMaxSize(),
                listTasks = listOf(
                    BirdObservation(
                        1,
                        "WWWWWWW",
                        "BBBB",
                        "Birdddd",
                        "ymyu",
                        "mymzkshhcksnvkajwrnvalrveltvaelivmeari eii mel er er ueu ero ero iejqirfjwiocjy",
                        "myumum",
                        2,
                        0.2563,
                        0.25874,
                        true,
                        false,
                        true,
                        ""
                    )
                ),
                isRefreshing = false,
                onRefresh = {}
            )
        }
    }
}