# 🍕 Slice of Heaven – Pizzeria Management System

## The Story

You're building the backend for a small pizzeria called **"Slice of Heaven"**.

It's a single-restaurant app (not a chain). Customers can build their own pizza or pick a preset. The shop offers two themed meal combos: **Italian** and **Mexican**, each pairing a pizza style with a matching side.

That's the whole product. Now design the classes!

---

## Requirements

### 1. Restaurant Settings – `Pizzeria` (Singleton Pattern)

The pizzeria has shop-wide settings that the rest of the application needs to access:

- `shopName` (e.g., `"Slice of Heaven"`)
- `currency` (e.g., `"INR"`)
- `deliveryRadiusKm` (e.g., `5`)

**Constraints:**
- These settings should be accessible anywhere in the application.
- There should be **only one `Pizzeria` instance** throughout the program.
- Nobody should be able to accidentally create another instance.

### 2. Custom Pizza – `Pizza` (Builder Pattern)

A pizza has the following attributes:

**Required fields:**
- `size` (`"small"` / `"medium"` / `"large"`)
- `crust` (`"thin"` / `"thick"` / `"cheeseburst"`)

**Optional fields:**
- `extraCheese` (boolean)
- `toppings` (a list of strings)
- `spicyLevel` (0–5)
- `glutenFree` (boolean)

**Constraints:**
- Most fields are optional.
- A constructor with six parameters, where four are usually defaults, would be difficult to use and maintain.
- Each `Pizza` object must be **immutable** once created.

We should be able to create a pizza using a clean and readable approach without passing all the optional parameters.

### 3. Preset Pizzas – (Factory Pattern)

90% of customers don't customize their pizzas. They simply say, "Give me a Margherita!"

The shop offers three preset pizzas:

| Pizza | Size | Crust | Extra Cheese | Toppings | Spicy Level |
|---|---|---|---|---|---|
| Margherita | Medium | Thin | Yes | None | 0 |
| Pepperoni | Medium | Thick | Yes | Pepperoni | 2 |
| Veggie | Medium | Thin | No | Olives, Mushrooms, Capsicum | 1 |

**Constraint:**

Customers should be able to request a preset pizza by name (e.g., `"margherita"`), without worrying about how the pizza is constructed internally.

### 4. Themed Meal Combos – (Abstract Factory Pattern)

Every meal combo consists of a **pizza + a side**, and both must belong to the same theme.

You cannot mix an Italian pizza with a Mexican side.

| Theme | Pizza | Side |
|---|---|---|
| Italian | Margherita | Garlic Bread |
| Mexican | Pepperoni | Nachos |

**Constraint:**

- The customer selects the theme only once.
- The appropriate pizza and side should be created together as a matched pair.
- The implementation should prevent mixing products from different themes.

---

## Your Tasks

Complete the following tasks in order:

### Task 1: Design the Class Structure

Outline the class structures required to implement the above functionality.

You don't need to write fully compilable code. Pseudocode or partial Java implementations are perfectly fine.

Consider which classes, interfaces, enums, and methods are required.

### Task 2: Implement the Main Method (Optional)

*Only if time permits.*

Write a `main()` method that demonstrates all four design patterns:

1. **Singleton:** Print the pizzeria settings using the single `Pizzeria` instance.
2. **Builder:** Build one custom pizza with selected optional attributes.
3. **Factory:** Create one preset pizza using the simple factory.
4. **Abstract Factory:** Create:
   - One Italian meal combo.
   - One Mexican meal combo.

---

## Design Patterns to Implement

| Design Pattern | Class | Purpose |
|---|---|---|
| Singleton | `Pizzeria` | Maintain one shared restaurant configuration. |
| Builder | `Pizza` | Construct immutable pizzas with optional attributes. |
| Factory | `PizzaFactory` | Create predefined pizzas based on their names. |
| Abstract Factory | `PizzaThemeFactory` | Create matching themed pizzas and sides. |

**Goal:** Practice implementing multiple creational design patterns together in one small, realistic Java application.