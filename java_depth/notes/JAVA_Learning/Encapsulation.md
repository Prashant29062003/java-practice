---
month: 1
status: learning
confidence: 3
github_repo: ""
date: 2026-12-14
tags:
  - java-concept
  - oop
---

> [!nav] Navigation
> ⬅ [[JAVA|Return to Master Roadmap]] | Prev: [[Classes-and-Objects]] | Next: [[Inheritance]] ➡

# Encapsulation

## 1. Feynman Summary (3 Bullets Without Docs)
- **Information Hiding:** Bundling state (fields) and behavior (methods) inside a class while restricting direct external field access using `private` (or package-private) modifiers.
- **Controlled Mutation:** Exposing state transitions exclusively through validated methods (`deposit()`, `updateEmail()`, or controlled setters) so an object can never enter an invalid business state.
- **Decoupled Internals:** Internal data structures (e.g., switching an internal `ArrayList` to a `LinkedHashSet`) can be refactored without breaking external callers that depend only on public method signatures.

## 2. Official Reference & Book Notes
- **Official Docs:** [Dev.java — Controlling Access to Members of a Class](https://dev.java/learn/classes-objects/more-on-classes/#access-control)
- **Book Reference:** *Effective Java* (3rd Ed.) by Joshua Bloch — Item 15 (Minimize the accessibility of classes and members) & Item 16 (In public classes, use accessor methods, not public fields).

## 3. Code Proof (Invariant Protection & Defensive Copying)
```java
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {
    private final String orderId;
    private final List<String> items;

    public Order(String orderId, List<String> initialItems) {
        if (orderId == null || orderId.isBlank()) {
            throw new IllegalArgumentException("Order ID cannot be blank");
        }
        this.orderId = orderId;
        // Defensive copy prevents external caller from mutating internal list
        this.items = new ArrayList<>(initialItems);
    }

    public void addItem(String item) {
        if (item == null || item.isBlank()) {
            throw new IllegalArgumentException("Item cannot be blank");
        }
        this.items.add(item);
    }

    // Return unmodifiable view to preserve encapsulation
    public List<String> getItems() {
        return Collections.unmodifiableList(items);
    }
}
```

## 4. Production Edge Cases / Interview Traps
- **Blind Getters/Setters Anti-Pattern:** Marking every field `private` and blindly generating public getters and setters for all of them is **not** true encapsulation—it still lets external callers put the object into an inconsistent state.
- **Mutable Field Leaks:** Returning a raw `List`, `Date`, or array from a getter breaks encapsulation because callers can call `order.getItems().clear()` directly; always return `Collections.unmodifiableList(...)`, `List.copyOf(...)`, or immutable `java.time` types.
- **Access Modifier Hierarchy (Strictest to Widest):** `private` (class only) → *default/package-private* (same package) → `protected` (same package + subclasses) → `public` (everywhere).