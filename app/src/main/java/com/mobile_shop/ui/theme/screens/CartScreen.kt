package com.mobile_shop.ui.theme.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.mobile_shop.model.CartItem
import com.mobile_shop.ui.theme.BrandOrange
import com.mobile_shop.ui.theme.OnSurfaceDim
import com.mobile_shop.ui.theme.ShopViewModel
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    viewModel: ShopViewModel,
    onBack: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var showCheckoutDialog by remember { mutableStateOf(false) }
    var showOrderConfirmed by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Shopping Bag",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold)
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.Close, contentDescription = "Back")            }
                },
                actions = {
                    if (uiState.cartItems.isNotEmpty()) {
                        TextButton(onClick = { viewModel.clearCart() }) {
                            Text("Clear All", color = MaterialTheme.colorScheme.error)
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { innerPadding ->

        if (uiState.cartItems.isEmpty() && !showOrderConfirmed) {
            Box(modifier = Modifier.fillMaxSize().padding(innerPadding),
                contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("🛒", fontSize = 72.sp)
                    Text("Your bag is empty",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold)
                    Text("Add some products to get started",
                        style = MaterialTheme.typography.bodyMedium,
                        color = OnSurfaceDim)
                    Spacer(Modifier.height(8.dp))
                    Button(onClick = onBack,
                        colors = ButtonDefaults.buttonColors(containerColor = BrandOrange)) {
                        Text("Browse Products")
                    }
                }
            }
        } else {
            Column(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
                AnimatedVisibility(visible = showOrderConfirmed,
                    enter = slideInVertically() + fadeIn(),
                    exit  = slideOutVertically() + fadeOut()) {
                    Card(modifier = Modifier.fillMaxWidth().padding(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF1B5E20)),
                        shape = RoundedCornerShape(16.dp)) {
                        Row(modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Text("✅", fontSize = 28.sp)
                            Column {
                                Text("Order Confirmed!", fontWeight = FontWeight.Bold,
                                    color = Color.White)
                                Text("Your items are on their way 🚀",
                                    color = Color.White.copy(alpha = 0.8f),
                                    style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
                LazyColumn(modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(uiState.cartItems, key = { it.shopItem.id }) { cartItem ->
                        CartItemRow(cartItem,
                            onAdd    = { viewModel.addToCart(cartItem.shopItem) },
                            onRemove = { viewModel.removeFromCart(cartItem.shopItem) },
                            onDelete = { viewModel.deleteFromCart(cartItem.shopItem) })
                    }
                }
                OrderSummaryCard(
                    itemCount  = uiState.cartItemCount,
                    subtotal   = uiState.cartTotal,
                    onCheckout = { showCheckoutDialog = true }
                )
            }
        }
    }

    if (showCheckoutDialog) {
        AlertDialog(
            onDismissRequest = { showCheckoutDialog = false },
            title = { Text("Confirm Order", fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("${uiState.cartItemCount} item(s)")
                    HorizontalDivider()
                    Row(modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Total", fontWeight = FontWeight.Bold)
                        Text("$${String.format(Locale.US, "%.2f", uiState.cartTotal)}",
                            color = BrandOrange, fontWeight = FontWeight.Black)
                    }
                }
            },
            confirmButton = {
                Button(onClick = {
                    showCheckoutDialog = false
                    showOrderConfirmed = true
                    viewModel.clearCart()
                }, colors = ButtonDefaults.buttonColors(containerColor = BrandOrange)) {
                    Text("Place Order")
                }
            },
            dismissButton = {
                TextButton(onClick = { showCheckoutDialog = false }) { Text("Cancel") }
            }
        )
    }
}

@Composable
private fun CartItemRow(
    cartItem: CartItem,
    onAdd: () -> Unit,
    onRemove: () -> Unit,
    onDelete: () -> Unit
) {
    Card(shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)) {
        Row(modifier = Modifier.fillMaxWidth().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Box(modifier = Modifier
                .size(80.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Brush.linearGradient(listOf(
                    MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f),
                    MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.2f)
                ))),
                contentAlignment = Alignment.Center) {
                AsyncImage(model = cartItem.shopItem.image,
                    contentDescription = cartItem.shopItem.name,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(cartItem.shopItem.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold, maxLines = 1)
                Text("$${String.format(Locale.US, "%.2f", cartItem.shopItem.price)} each",
                    style = MaterialTheme.typography.bodySmall, color = OnSurfaceDim)
                Text("Subtotal: $${String.format(Locale.US, "%.2f", cartItem.totalPrice)}",
                    style = MaterialTheme.typography.bodySmall,
                    color = BrandOrange, fontWeight = FontWeight.SemiBold)
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    FilledIconButton(onClick = onRemove, modifier = Modifier.size(26.dp),
                        colors = IconButtonDefaults.filledIconButtonColors(
                            containerColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))) {
                        Icon(Icons.Default.Remove, null, modifier = Modifier.size(14.dp))
                    }
                    Text(cartItem.quantity.toString(),
                        modifier = Modifier.padding(horizontal = 8.dp),
                        fontWeight = FontWeight.Bold)
                    FilledIconButton(onClick = onAdd, modifier = Modifier.size(26.dp),
                        colors = IconButtonDefaults.filledIconButtonColors(containerColor = BrandOrange)) {
                        Icon(Icons.Default.Add, null, tint = Color.White,
                            modifier = Modifier.size(14.dp))
                    }
                }
                Spacer(Modifier.height(4.dp))
                IconButton(onClick = onDelete, modifier = Modifier.size(28.dp)) {
                    Icon(Icons.Default.Delete, "Delete",
                        tint = MaterialTheme.colorScheme.error.copy(alpha = 0.7f),
                        modifier = Modifier.size(16.dp))
                }
            }
        }
    }
}

@Composable
private fun OrderSummaryCard(itemCount: Int, subtotal: Double, onCheckout: () -> Unit) {
    val shipping = if (subtotal >= 75.0) 0.0 else 9.99
    val tax      = subtotal * 0.13
    val total    = subtotal + shipping + tax

    Surface(tonalElevation = 4.dp,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        color = MaterialTheme.colorScheme.surface) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text("Order Summary", style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))
            SummaryRow("Subtotal ($itemCount items)",
                "$${String.format(Locale.US, "%.2f", subtotal)}")
            SummaryRow(
                if (shipping == 0.0) "Shipping (FREE over \$75)" else "Shipping",
                if (shipping == 0.0) "FREE" else "$${String.format(Locale.US, "%.2f", shipping)}",
                if (shipping == 0.0) Color(0xFF4CAF50) else null)
            SummaryRow("HST (13%)", "$${String.format(Locale.US, "%.2f", tax)}")
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            Row(modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically) {
                Text("Total", style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Black)
                Text("$${String.format(Locale.US, "%.2f", total)}",
                    style = MaterialTheme.typography.titleLarge,
                    color = BrandOrange, fontWeight = FontWeight.Black)
            }
            Spacer(Modifier.height(14.dp))
            Button(onClick = onCheckout,
                modifier = Modifier.fillMaxWidth().height(52.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BrandOrange),
                shape = RoundedCornerShape(14.dp)) {
                Text("Checkout  →  $${String.format(Locale.US, "%.2f", total)}",
                    style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun SummaryRow(label: String, value: String, valueColor: Color? = null) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp),
        horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, style = MaterialTheme.typography.bodyMedium, color = OnSurfaceDim)
        Text(value, style = MaterialTheme.typography.bodyMedium,
            color = valueColor ?: MaterialTheme.colorScheme.onSurface,
            fontWeight = FontWeight.SemiBold)
    }
}