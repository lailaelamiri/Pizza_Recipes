---

## 🎯 Objectives
- Understand the organisation of an Android project into logical packages
- Manipulate a ListView with a custom Adapter
- Pass data between activities using Intents
- Implement an animated Splash Screen
- Apply object-oriented data modeling

---


https://github.com/user-attachments/assets/7381696c-3010-4700-b32f-1203ca54a32d


## 🧱 Architecture




### Design Patterns Used
| Pattern | Where | Purpose |
|---|---|---|
| **Singleton** | `ProduitService` | One shared data instance across the app |
| **ViewHolder** | `PizzaAdapter` | Smooth scrolling by caching view references |
| **DAO** | `KitchenVault<T>` | Separates data access logic from UI |
| **Generic Interface** | `KitchenVault<T>` | Reusable CRUD contract for any data type |

---

## 📦 Package Descriptions

### `classes/` — Data Model
Contains the `Produit` class representing a pizza entity with the following fields:

| Field | Type | Description |
|---|---|---|
| `id` | `long` | Auto-generated unique identifier |
| `name` | `String` | Pizza name |
| `price` | `double` | Price in euros |
| `imageRes` | `int` | Reference to mipmap image resource |
| `prepTime` | `String` | Preparation time |
| `ingredients` | `String` | List of ingredients |
| `description` | `String` | Short description |
| `steps` | `String` | Step-by-step cooking instructions |

---

### `dao/` — Data Access Interface
`KitchenVault<T>` is a generic interface defining 5 CRUD operations:

| Method | Description |
|---|---|
| `addToVault(T entry)` | Save a new object |
| `modifyInVault(T entry)` | Update an existing object |
| `wipeFromVault(long id)` | Delete by ID |
| `pullFromVault(long id)` | Find by ID |
| `dumpVault()` | Return all objects |

---

### `service/` — Business Logic
`ProduitService` implements `KitchenVault<Produit>` and manages all pizza data in memory using an `ArrayList`. It uses the **Singleton pattern** to guarantee one shared instance across the entire application. Pre-loaded with 10 real pizza recipes via `loadMenu()`.

---

### `adapter/` — UI Binding
`PizzaAdapter` extends `BaseAdapter` and binds pizza data to each row of the `ListView`. Implements the **ViewHolder pattern** with `RowHolder` to cache view references and ensure smooth scrolling performance. Each row animates in with a `fade_slide_up` effect as the user scrolls.

---

### `ui/` — User Interface

#### SplashActivity
- Full red themed screen with decorative circles
- Pizza logo bounces in with scale animation
- Title slides in from the left
- Tagline fades up from below
- Three loading dots pop in sequentially
- Navigates to `ListPizzaActivity` after 3 seconds

#### ListPizzaActivity
- Displays all 10 pizzas in a scrollable `ListView`
- Each row shows thumbnail, name, prep time and price
- Tapping a row shows a `Toast` and navigates to detail screen
- Passes `selected_pizza_id` via `Intent` to detail screen

#### PizzaDetailActivity
- Receives pizza ID from Intent
- Looks up pizza using `ProduitService.pullFromVault(id)`
- Displays hero image, title, meta info, ingredients, description and cooking steps
- Full content panel animates in with `fade_slide_up`
- Handles null pizza gracefully with error message

---

## 🎨 UI Theme

| Element | Color | Usage |
|---|---|---|
| Deep red | `#B71C1C` | Page backgrounds |
| Medium red | `#C0392B` | Headers and toolbars |
| Card red | `#C62828` | Row and card backgrounds |
| Price badge | `#E53935` | Price tags |
| White | `#ffffff` | Primary text |
| Light pink | `#FFCDD2` | Secondary text and meta |

---

## 🎬 Animations

| File | Effect | Used On |
|---|---|---|
| `spin_and_grow.xml` | Scale + rotate + fade in | Splash logo |
| `fade_slide_up.xml` | Translate Y + fade in | Text, list, detail panel |
| `fade_out.xml` | Fade to transparent | Screen exit transition |
| `zoom_bounce.xml` | Scale with bounce | Splash logo entrance |

---

## 🍕 Pizza Recipes Included

| # | Name | Price | Prep Time |
|---|---|---|---|
| 1 | Barbecued Chicken Pizza | 3.0 € | 35 min |
| 2 | Bruschetta Pizza | 5.0 € | 35 min |
| 3 | Spinach Pizza | 2.0 € | 25 min |
| 4 | Deep-Dish Sausage Pizza | 8.0 € | 45 min |
| 5 | Homemade Pizza | 4.0 € | 50 min |
| 6 | Pesto Chicken Pizza | 3.0 € | 50 min |
| 7 | Loaded Mexican Pizza | 3.0 € | 30 min |
| 8 | Bacon Cheeseburger Pizza | 2.0 € | 20 min |
| 9 | Pizza Margherita | 1.0 € | 30 min |
| 10 | Pepperoni-Sausage Stuffed Pizza | 5.0 € | 45 min |

---

## ⚙️ Technical Requirements

| Requirement | Value |
|---|---|
| Language | Java |
| Minimum SDK | API 24 (Android 7.0) |
| Target SDK | API 34 |
| IDE | Android Studio |

---

## 🚀 How to Run

1. Clone or download the project
2. Open in **Android Studio**
3. Add pizza images `pizza1.jpg` to `pizza10.jpg` in `res/mipmap`
4. Click **Run** or press `Shift + F10`
5. Choose an emulator or connected device

---

