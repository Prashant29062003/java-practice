---
month: 1
status: learning
confidence: 3
github_repo: ""
date: 2026-12-14
tags:
  - java-concept
  - modern-java
---

> [!nav] Navigation
> ⬅ [[JAVA|Return to Master Roadmap]] | Prev: [[Wrapper-Classes-Autoboxing]] | Next: [[Java-Records]] ➡

# Java Enums

## 1. Feynman Summary (3 Bullets Without Docs)
- **Type-Safe Constants:** Unlike C/C++ integer constants, a Java `enum` is a full-fledged, `final` class extending `java.lang.Enum` that restricts valid values at compile time (e.g., `OrderStatus.PAID`).
- **Rich Behavior & State:** Enums can declare private constructors, fields, concrete methods, and constant-specific abstract methods—turning them into clean, thread-safe strategy or state machines.
- **Singleton Guarantee:** The JVM instantiates enum constants once during class loading, making a single-element enum the safest, serialization-proof way to implement a Singleton.

## 2. Official Reference & Book Notes
- **Official Docs:** [Dev.java — Enum Types](https://dev.java/learn/classes-objects/enums/)
- **Book Reference:** *Effective Java* (3rd Ed.) by Joshua Bloch — Item 34 (Use enums instead of int constants) & Item 37 (Use `EnumMap` instead of ordinal indexing).

## 3. Code Proof (Enum with Fields & State Transition Logic)
```java
public enum OrderStatus {
    PENDING(false) {
        @Override
        public boolean canTransitionTo(OrderStatus next) {
            return next == PAID || next == CANCELLED;
        }
    },
    PAID(false) {
        @Override
        public boolean canTransitionTo(OrderStatus next) {
            return next == SHIPPED || next == REFUNDED;
        }
    },
    SHIPPED(true),
    CANCELLED(true),
    REFUNDED(true);

    private final boolean terminal;

    OrderStatus(boolean terminal) {
        this.terminal = terminal;
    }

    public boolean isTerminal() {
        return terminal;
    }

    public boolean canTransitionTo(OrderStatus next) {
        return false;
    }
}
```

## 4. Production Edge Cases / Interview Traps
- **Never Persist `.ordinal()` in Databases:** Using `@Enumerated(EnumType.ORDINAL)` in JPA breaks data integrity if someone later inserts a new enum constant in the middle; always use `@Enumerated(EnumType.STRING)` or an explicit code field.
- **`EnumSet` & `EnumMap`:** Use `EnumSet` and `EnumMap` instead of `HashSet`/`HashMap` when keys are enums—they are backed internally by bit vectors and arrays for near-zero memory and $O(1)$ speed.
- **`valueOf()` Exception:** `OrderStatus.valueOf("invalid")` throws an unchecked `IllegalArgumentException`; in REST DTOs, handle invalid enum deserialization cleanly inside `@ControllerAdvice`.