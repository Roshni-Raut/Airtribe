# Practice Problem: Food Court Billing System

## Problem Statement

A food court wants a small billing system. A customer places an order consisting of menu items, and the system generates a receipt showing the subtotal, discount, tax, and final total.

The system should support multiple discount offers and allow new offers to be added without modifying the existing billing logic. Receipt generation and receipt printing should also be handled separately.

## Requirements

### 1. Menu & Orders
- A menu item has a name and a price.
- An order contains a list of menu items.
- Adding the same item multiple times represents multiple quantities (e.g., ordering 3 pizzas means adding Pizza 3 times).

### 2. Tax
- Apply a flat **5% tax** on the subtotal.
- Tax must be calculated **before applying any discount**.

### 3. Discounts
Implement the following discount offers:

- **Festival Offer:** 10% discount on the subtotal.
- **Bulk Offer:** Flat ₹150 discount if the subtotal is ₹1,000 or more.

Additional rules:
- If multiple offers are applicable, select the **single best offer** for the customer.
- Discounts must not be stacked.
- The system should be extensible so that new offers (e.g., loyalty or student discounts) can be added without modifying the existing billing logic.

### 4. Receipt
- Display every ordered item with its name and price.
- Display the following billing details:
  - Subtotal
  - Discount amount and offer name
  - Tax
  - Final total
- Format all monetary amounts to **2 decimal places**.
- Separate receipt generation from receipt printing.
- The same receipt should be reusable across different output destinations, such as the console today and a file in the future.

## Sample Runs

**Menu:** Burger ₹150, Cola ₹60, Pizza ₹400.

| Order | Subtotal | Best Offer | Discount | Tax | Total |
|---|---:|---|---:|---:|---:|
| 2 Burger, 3 Cola | 480.00 | Festival 10% | 48.00 | 24.00 | 456.00 |
| 3 Pizza | 1200.00 | Bulk ₹150 off | 150.00 | 60.00 | 1110.00 |
| 5 Pizza | 2000.00 | Festival 10% | 200.00 | 100.00 | 190