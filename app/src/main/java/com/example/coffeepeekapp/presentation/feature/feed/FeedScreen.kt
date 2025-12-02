package com.example.coffeepeekapp.presentation.feature.feed

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import coil.compose.AsyncImage
import com.example.coffeepeekapp.domain.model.CoffeeShop

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeedScreen(
    onNavigateToDetail: (Int) -> Unit,
    viewModel: FeedViewModel = hiltViewModel()
) {
    val coffeeShopsPaged = viewModel.coffeeShopsPaged.collectAsLazyPagingItems()
    val isRefreshing by viewModel.isRefreshing.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()
    val selectedCityId by viewModel.selectedCityId.collectAsState()
    
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Coffee Community Hub") },
                actions = {
                    CityFilterButton(
                        selectedCityId = selectedCityId,
                        onCitySelected = { cityId -> viewModel.setCityFilter(cityId) },
                        onClearFilter = { viewModel.clearCityFilter() },
                        viewModel = viewModel
                    )
                    IconButton(onClick = { viewModel.refresh() }) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "Refresh"
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
        ) {
            when {
                coffeeShopsPaged.loadState.refresh is LoadState.Loading && coffeeShopsPaged.itemCount == 0 -> {
                    // Initial loading
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }
                coffeeShopsPaged.loadState.refresh is LoadState.Error -> {
                    val error = coffeeShopsPaged.loadState.refresh as LoadState.Error
                    ErrorState(
                        message = error.error.message ?: "Unknown error",
                        onRetry = { coffeeShopsPaged.retry() },
                        hasData = coffeeShopsPaged.itemCount > 0,
                        coffeeShopsPaged = coffeeShopsPaged,
                        onShopClick = onNavigateToDetail
                    )
                }
                coffeeShopsPaged.itemCount == 0 -> {
                    EmptyState(
                        onRetry = { viewModel.refresh() }
                    )
                }
                else -> {
                    CoffeeShopPagedList(
                        coffeeShopsPaged = coffeeShopsPaged,
                        onShopClick = onNavigateToDetail,
                        isRefreshing = isRefreshing,
                        onRefresh = { viewModel.refresh() }
                    )
                }
            }
        }
    }
}

@Composable
fun CoffeeShopPagedList(
    coffeeShopsPaged: LazyPagingItems<CoffeeShop>,
    onShopClick: (Int) -> Unit,
    isRefreshing: Boolean = false,
    onRefresh: () -> Unit = {}
) {
    val swipeRefreshState = rememberSwipeRefreshState(isRefreshing)
    
    SwipeRefresh(
        state = swipeRefreshState,
        onRefresh = onRefresh
    ) {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(
                count = coffeeShopsPaged.itemCount,
                key = { index -> coffeeShopsPaged[index]?.id ?: index }
            ) { index ->
                val shop = coffeeShopsPaged[index]
                if (shop != null) {
                    CoffeeShopCard(
                        shop = shop,
                        onClick = { onShopClick(shop.id) }
                    )
                } else {
                    // Placeholder while loading
                    CoffeeShopCardPlaceholder()
                }
            }
            
            // Show loading indicator at the bottom when loading more
            coffeeShopsPaged.loadState.append.let { appendState ->
                if (appendState is LoadState.Loading) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }
                } else if (appendState is LoadState.Error) {
                    item {
                        ErrorItem(
                            message = appendState.error.message ?: "Failed to load more",
                            onRetry = { coffeeShopsPaged.retry() }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CoffeeShopCard(
    shop: CoffeeShop,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = MaterialTheme.shapes.medium,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            AsyncImage(
                model = shop.photoUrls.firstOrNull(),
                contentDescription = shop.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .background(Color.LightGray)
            )
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = shop.name,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = shop.address.fullAddress(),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = shop.description,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 2
                )
            }
        }
    }
}

@Composable
fun CoffeeShopCardPlaceholder() {
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = MaterialTheme.shapes.medium,
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.LightGray.copy(alpha = 0.3f)),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    }
}

@Composable
fun ErrorItem(
    message: String,
    onRetry: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.errorContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = message,
                color = MaterialTheme.colorScheme.onErrorContainer,
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = onRetry) {
                Text("Retry")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CityFilterButton(
    selectedCityId: Int?,
    onCitySelected: (Int?) -> Unit,
    onClearFilter: () -> Unit,
    viewModel: FeedViewModel
) {
    var showDialog by remember { mutableStateOf(false) }
    
    IconButton(onClick = { showDialog = true }) {
        Icon(
            imageVector = Icons.Default.LocationOn,
            contentDescription = "Filter by city",
            tint = if (selectedCityId != null) {
                MaterialTheme.colorScheme.primary
            } else {
                MaterialTheme.colorScheme.onSurface
            }
        )
    }
    
    if (showDialog) {
        CityFilterDialog(
            selectedCityId = selectedCityId,
            onDismiss = { showDialog = false },
            onCitySelected = { cityId ->
                onCitySelected(cityId)
                showDialog = false
            },
            onClearFilter = {
                onClearFilter()
                showDialog = false
            },
            viewModel = viewModel
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CityFilterDialog(
    selectedCityId: Int?,
    onDismiss: () -> Unit,
    onCitySelected: (Int?) -> Unit,
    onClearFilter: () -> Unit,
    viewModel: FeedViewModel
) {
    // For now, simple implementation - can be enhanced later with actual city list
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Filter by City") },
        text = { 
            Text("City filter functionality will be enhanced with city list from API")
        },
        confirmButton = {
            if (selectedCityId != null) {
                TextButton(onClick = onClearFilter) {
                    Text("Clear Filter")
                }
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}
