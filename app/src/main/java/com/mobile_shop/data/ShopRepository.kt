package com.mobile_shop.data

import com.mobile_shop.model.ShopItem

object ShopRepository {

    val categories = listOf("All", "Sneakers", "Apparel", "Accessories", "Equipment")

    val allItems = listOf(
        ShopItem(1,  "Air Max Pro",       "Lightweight daily trainer with premium cushioning", 129.99, "Sneakers",    "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=400", 4.8f, 342),
        ShopItem(2,  "Runner Elite",      "Carbon-plate racing shoe for serious athletes",     189.99, "Sneakers",    "https://images.unsplash.com/photo-1600185365483-26d7a4cc7519?w=400", 4.7f, 215),
        ShopItem(3,  "Street Classic",    "Timeless canvas low-top with all-day comfort",       79.99, "Sneakers",    "https://images.unsplash.com/photo-1525966222134-fcfa99b8ae77?w=400", 4.5f, 520),
        ShopItem(4,  "Trail Blazer XT",   "Waterproof trail shoe with aggressive grip lugs",   149.99, "Sneakers",    "https://images.unsplash.com/photo-1606107557195-0e29a4b5b4aa?w=400", 4.6f, 178),
        ShopItem(5,  "Pro Dri-Fit Tee",   "Moisture-wicking performance tee, 4-way stretch",   34.99, "Apparel",     "https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?w=400", 4.4f, 634),
        ShopItem(6,  "Thermal Hoodie",    "Heavyweight fleece for cold-weather training",       74.99, "Apparel",     "https://images.unsplash.com/photo-1556821840-3a63f15732ce?w=400", 4.7f, 389),
        ShopItem(7,  "Wind Jacket",       "Packable ripstop jacket, DWR-coated finish",         89.99, "Apparel",     "https://images.unsplash.com/photo-1591047139829-d91aecb6caea?w=400", 4.6f, 193),
        ShopItem(8,  "Yoga Leggings",     "High-waist 7/8 length with hidden pocket",           64.99, "Apparel",     "https://images.unsplash.com/photo-1506629082955-511b1aa562c8?w=400", 4.8f, 447),
        ShopItem(9,  "Sport Watch",       "GPS multisport watch, 10-day battery life",         249.99, "Accessories", "https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=400", 4.9f, 512),
        ShopItem(10, "Gym Bag Pro",       "45L duffel with wet/dry separation compartment",     69.99, "Accessories", "https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=400", 4.6f, 308),
        ShopItem(11, "Performance Cap",   "Lightweight 6-panel cap with UPF 50+ fabric",        29.99, "Accessories", "https://images.unsplash.com/photo-1588850561407-ed78c282e89b?w=400", 4.4f, 215),
        ShopItem(12, "Water Bottle 1L",   "Insulated stainless steel, keeps cold 24h",          44.99, "Accessories", "https://images.unsplash.com/photo-1602143407151-7111542de6e8?w=400", 4.7f, 629),
        ShopItem(13, "Resistance Bands",  "Set of 5 latex bands, 10-50 lb resistance",          39.99, "Equipment",   "https://images.unsplash.com/photo-1598289431512-b97b0917affc?w=400", 4.6f, 774),
        ShopItem(14, "Foam Roller",       "High-density EVA roller, 36-inch length",            34.99, "Equipment",   "https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b?w=400", 4.5f, 491),
        ShopItem(15, "Yoga Mat Pro",      "6mm thick non-slip mat with alignment lines",        59.99, "Equipment",   "https://images.unsplash.com/photo-1599901860904-17e6ed7083a0?w=400", 4.8f, 538)
    )

    fun getByCategory(category: String): List<ShopItem> =
        if (category == "All") allItems else allItems.filter { it.category == category }
}