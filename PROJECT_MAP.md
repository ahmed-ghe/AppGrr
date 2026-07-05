# Green Vision — PROJECT_MAP

> **Last updated:** 2026-06-29  
> **Platform:** Android (Kotlin + Jetpack Compose)  
> **Min SDK:** 24 | **Target SDK:** 35 | **Compile SDK:** 35  
> **Build:** `assembleDebug` ✅ 0 warnings

---

## [TECH_STACK]

| Layer | Technology | Version | Status |
|---|---|---|---|
| Language | Kotlin | **2.0.21** | ✅ |
| Build | AGP | 8.10.1 | ✅ Latest stable |
| Build | Gradle | 9.4.1 | ✅ Cached |
| UI | Jetpack Compose BOM | **2026.06.00** | ✅ |
| Navigation | Compose Navigation | 2.8.4 | ✅ Added |
| Images | Coil Compose | 2.6.0 | ✅ |
| Maps | Maps Compose | 4.4.1 | ✅ |
| Maps | Play Services Maps | 18.2.0 | ✅ |
| Icons | Material Icons Extended | (managed by BOM) | ✅ |
| ViewModel | lifecycle-viewmodel-compose | 2.8.7 | ✅ |
| Theme | Custom green palette | wired | ✅ Fixed |
| Backend | (TBD) | — | ⏳ Pending |
| Auth | (TBD) | — | ⏳ Pending |
| DB | (TBD) | — | ⏳ Pending |

---

## [SYSTEM_FLOW]

### Navigation Architecture (Current)
**Compose Navigation** with `NavHost` in `MainActivity`.  
Sealed `Screen` routes in `core/ui/navigation/Screen.kt`.  
`AppNavGraph` composable defines all 11 destinations.

### Screen Routes
```
[Register]      → "register"
[Home]          → "home"              ← startDestination
[Market]        → "market"
[AddProduct]    → "add-product"
[ProductDetail] → "product/{productId}"
[SellerProfile] → "seller/{sellerId}"
[Campaigns]     → "campaigns"
[CampaignMap]   → "campaign-map"
[Orders]        → "orders"
[Donations]     → "donations"
[Profile]       → "profile"
```

### User Journey
```
[Register]
     │
     ▼
[Home] ──────────────────────────────────────────────┐
  │  ├── Banner + Quick Stats                        │
  │  ├── Donation Section (QuickDonateDialog)        │
  │  ├── Market Preview (LazyRow)                    │
  │  └── Campaigns Preview (LazyRow)                 │
  │                                                  │
  ├──► [Market] ──► [ProductDetail] ──► [SellerProfile]
  │      │               │                  ├── Products tab
  │      │               │                  ├── Rent tab
  │      │               │                  └── Reviews tab
  │      │               └── OrderConfirmDialog
  │      └── [AddProduct]
  │
  ├──► [Campaigns] ──► CampaignDetail
  │      │               └── JoinCampaignDialog
  │      └── [CampaignMap] (Google Maps + markers)
  │
  ├──► [Orders] ──► OrderDetailDialog
  │
  ├──► [Donations] ──► CampaignDonationDetail
  │      │                 └── DonateDialog
  │      └── DonationSuccessDialog
  │
  └──► [ProfileMenu] (Navigation Drawer overlay)
         ├── Home / Market / Map / Campaigns
         ├── Orders / Donations
         └── Personal Profile
```

---

## [ARCHITECTURE]

### Current Package Structure

```
com.example.appgreen/
├── MainActivity.kt                  // @AndroidEntryPoint-free, NavHost host
│
├── core/
│   ├── ui/
│   │   ├── navigation/
│   │   │   ├── Screen.kt            // Sealed route definitions
│   │   │   └── NavGraph.kt          // NavHost with all composable destinations
│   │   └── components/
│   │       └── SharedComponents.kt  // LoadingIndicator, ErrorState, CommissionChip, WilayaBadge
│
├── ui/
│   ├── theme/                       // Color, Theme (green), Type
│   ├── screens/
│   │   ├── home/      → HomeScreen.kt
│   │   ├── market/    → MarketScreen, ProductDetailScreen, AddProductScreen (+ MarketProduct data class)
│   │   ├── campaigns/ → CampaignsScreen (+ TreeCampaign, VolunteerRole data classes)
│   │   ├── map/       → CampaignMapScreen (+ CampaignMarker data class)
│   │   ├── orders/    → OrdersScreen (+ Order data class, enums)
│   │   ├── donations/ → DonationsScreen (+ DonationCampaign, CampaignNeed data classes)
│   │   ├── seller/    → SellerProfileScreen (+ Product, Review data classes)
│   │   ├── profile/   → PersonalInfoScreen
│   │   └── menu/      → ProfileMenuScreen
│
├── Components.kt                    // Legacy shared: CustomTextField, AccountTypeGrid
├── HeaderSection.kt                 // Legacy branded header
├── Wilayas.kt                       // 58 wilayas list
├── RegisterScreen.kt                // Registration form
├── RegisterViewModel.kt             // Basic ViewModel for registration
```

### Data Flow (Current)
All screens use **local `remember`/`mutableStateOf`** with **hardcoded mock data**.  
No API, no database, no repository layer yet.

---

## [LOGGING STRATEGY]

Designed in plan — **not yet implemented.**  
Will use async `Channel<LogEntry>` with file rotation when backend layer is added.

---

## [ORPHANS & PENDING]

| Item | Priority | Notes |
|---|---|---|
| **No real backend API** | 🔴 Blocking | All data is hardcoded |
| **No authentication** | 🔴 Blocking | RegisterScreen exists but no real auth |
| **No data persistence** | High | Need Room or similar |
| **No DI (Hilt)** | Medium | Will help when backend is added |
| **No ViewModels** | Medium | Only RegisterViewModel exists; others use local state |
| **No tests** | Medium | Zero unit/instrumentation tests |
| **Accessibility** | Low | Some missing content descriptions |
| **ProductDetail route** | Low | Currently passes dummy product (can't serialize via nav args) |
| **Async Logger** | Low | Not yet implemented |
