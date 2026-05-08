package com.mobile_shop.ui.theme.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mobile_shop.ui.theme.BrandOrange
import com.mobile_shop.ui.theme.ShopViewModel
import com.mobile_shop.ui.theme.components.CartFab
import com.mobile_shop.ui.theme.components.CategoryChip
import com.mobile_shop.ui.theme.components.ProductCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShopScreen(
    viewModel: ShopViewModel,
    onCartClick: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var searchQuery by remember { mutableStateOf("") }

    val displayedProducts = remember(uiState.selectedCategory, searchQuery) {
        viewModel.filteredProducts().filter { item ->
            searchQuery.isBlank() ||
                    item.name.contains(searchQuery, ignoreCase = true) ||
                    item.description.contains(searchQuery, ignoreCase = true)
        }
    }

    Scaffold(
        topBar = {
            Column(modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.background)) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Shop", style = MaterialTheme.typography.displayLarge,
                            fontWeight = FontWeight.Black)
                        Text("Find your perfect gear",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.55f))
                    }
                    if (uiState.cartItemCount > 0) {
                        BadgedBox(badge = {
                            Badge(containerColor = BrandOrange) {
                                Text(uiState.cartItemCount.toString())
                            }
                        }) {
                            IconButton(onClick = onCartClick) {
                                Icon(Icons.Default.ShoppingBag, contentDescription = "Cart",
                                    tint = MaterialTheme.colorScheme.onSurface)
                            }
                        }
                    }
                }
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = {
                        Text("Search products…",
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f))
                    },
                    leadingIcon = {
                        Icon(Icons.Default.Search, null,
                            tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                    },
                    singleLine = true,
                    shape = MaterialTheme.shapes.extraLarge,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = BrandOrange,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline
                    )
                )
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(bottom = 12.dp)
                ) {
                    items(viewModel.categories) { cat ->
                        CategoryChip(
                            label = cat,
                            selected = uiState.selectedCategory == cat,
                            onClick = { viewModel.selectCategory(cat) }
                        )
                    }
                }
            }
        },
        floatingActionButton = {
            CartFab(itemCount = uiState.cartItemCount,
                total = uiState.cartTotal, onClick = onCartClick)
        },
        floatingActionButtonPosition = FabPosition.Center
    ) { innerPadding ->
        if (displayedProducts.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(innerPadding),
                contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("🔍", style = MaterialTheme.typography.displayLarge)
                    Spacer(Modifier.height(12.dp))
                    Text("No products found",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                }
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(
                    start = 12.dp, end = 12.dp,
                    top = innerPadding.calculateTopPadding() + 4.dp,
                    bottom = 120.dp
                ),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(displayedProducts, key = { it.id }) { item ->
                    ProductCard(
                        item = item,
                        quantityInCart = viewModel.quantityInCart(item),
                        onAdd    = { viewModel.addToCart(item) },
                        onRemove = { viewModel.removeFromCart(item) }
                    )
                }
            }
        }
    }
}