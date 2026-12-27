# Practice Problem: E-Commerce Notification System

## Scenario

You're building a notification system for an e-commerce platform.

When an order is placed, multiple services need to be notified, the message must pass fraud checks, the notification channel is chosen at runtime, and the message can be decorated with additional formatting.

## Requirements

### 1. Observer Pattern — Order Events

- `OrderService` acts as the **Subject**.
- When a new order is placed, notify all registered listeners.
- Listeners:
  - `InventoryService`
  - `NotificationService`
  - `AnalyticsService`

### 2. Strategy Pattern — Notification Channels

- `NotificationService` uses a `NotificationChannel` strategy.
- Implement the following channels:
  - `EmailChannel`
  - `SMSChannel`
  - `PushChannel`
- The notification channel must be interchangeable at runtime.

### 3. Chain of Responsibility — Fraud Checking

Before sending a notification, the order must pass through a chain of fraud checkers.

**Fraud Check Chain:**

`AmountChecker → LocationChecker → FrequencyChecker`

- **AmountChecker:** Rejects orders exceeding $10,000.
- **LocationChecker:** Rejects orders originating from blacklisted countries.
- **FrequencyChecker:** Rejects orders if more than 5 orders are placed within an hour by the same user.

If any checker flags an order as fraudulent, the notification must be blocked, and subsequent checks should not execute.

### 4. Decorator Pattern — Message Formatting

- Base message: Order details.
- Implement the following decorators:
  - **UrgencyDecorator:** Adds an `[URGENT]` prefix for high-value orders.
  - **TimestampDecorator:** Prepends a timestamp to the message.
  - **SignatureDecorator:** Appends the company signature.
- Decorators must be stackable, allowing multiple decorators to be combined dynamically.

## Expected Output

```text
=== E-Commerce Notification System ===

--- Order 1: Normal order ---
  [Inventory] Reserving stock for Order#1001: Laptop ($999.00)
  [Analytics] Tracking Order#1001: Laptop ($999.00)
  [Fraud Check] AmountChecker: PASSED
  [Fraud Check] LocationChecker: PASSED
  [Fraud Check] FrequencyChecker: PASSED
  [EMAIL] 2024-01-15 10:30 | New order: Laptop ($999.00) — MyStore Inc.

--- Order 2: High-value order ---
  [Inventory] Reserving stock for Order#1002: Server Rack ($15000.00)
  [Analytics] Tracking Order#1002: Server Rack ($15000.00)
  [Fraud Check] AmountChecker: BLOCKED — Amount $15000.00 exceeds limit

--- Order 3: Switch to SMS channel ---
  [Inventory] Reserving stock for Order#1003: Keyboard ($79.00)
  [Analytics] Tracking Order#1003: Keyboard ($79.00)
  [Fraud Check] AmountChecker: PASSED
  [Fraud Check] LocationChecker: PASSED
  [Fraud Check] FrequencyChecker: PASSED
  [SMS] New order: Keyboard ($79.00)
```

## Learning Objectives

By completing this exercise, you should understand how to:

1. Implement the Observer Pattern for event-driven communication.
2. Use the Strategy Pattern to switch algorithms or behaviours at runtime.
3. Implement the Chain of Responsibility Pattern for sequential validation.
4. Use the Decorator Pattern to extend object behaviour dynamically.
5. Combine multiple design patterns in a single application.