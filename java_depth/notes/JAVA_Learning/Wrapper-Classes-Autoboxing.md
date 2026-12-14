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
> ⬅ [[JAVA|Return to Master Roadmap]] | Prev: [[Polymorphism]] | Next: [[Java-Enums]] ➡

# Wrapper Classes and Autoboxing

## 1. Feynman Summary (3 Bullets Without Docs)
- **Object Wrappers for Primitives:** Eight immutable classes (`Integer`, `Long`, `Double`, `Boolean`, `Byte`, `Short`, `Character`, `Float`) wrap primitive values into Heap objects so they can work with Java Generics (`List<Integer>`), Collections, and `null` database columns.
- **Autoboxing & Unboxing:** The Java compiler automatically inserts `Integer.valueOf(x)` when converting a primitive to a wrapper (**autoboxing**) and `.intValue()` when converting back (**unboxing**).
- **Performance & Null Cost:** Primitives live compactly on the Stack or inline inside arrays, whereas wrapper objects carry Heap object-header overhead (~16 bytes) and risk `NullPointerException` when unboxed.

## 2. Official Reference & Book Notes
- **Official Docs:** [Dev.java — Numbers and Strings (Autoboxing & Unboxing)](https://dev.java/learn/numbers-strings/autoboxing/)
- **Book Reference:** *Effective Java* (3rd Ed.) by Joshua Bloch — Item 61 (Prefer primitive types to boxed primitives).

## 3. Code Proof (Integer Cache Trap & Unboxing NPE)
```java
public class WrapperTraps {
    public static void main(String[] args) {
        // 1. Integer Cache Trap (-128 to 127 are cached by JVM)
        Integer a = 127;
        Integer b = 127;
        System.out.println("127 == 127: " + (a == b)); // true (same cached reference)

        Integer x = 200;
        Integer y = 200;
        System.out.println("200 == 200: " + (x == y));       // false (different Heap objects!)
        System.out.println("200 equals 200: " + x.equals(y)); // true (always use .equals)

        // 2. Hidden Loop Autoboxing Cost (avoid Long sum inside hot loops)
        long fastSum = 0L; // Primitive avoids creating millions of Long objects
        for (int i = 0; i < 10_000; i++) {
            fastSum += i;
        }
    }
}
```

## 4. Production Edge Cases / Interview Traps
- **JPA Entity Primary Keys (`Long` vs. `long`):** In Spring Data JPA entities, use `Long id` (nullable wrapper) rather than `long id` so Spring can distinguish an unsaved transient entity (`id == null`) from an existing row with `id == 0`.
- **Unboxing `NullPointerException`:** Evaluating `Integer count = null; int total = count + 1;` compiles cleanly but throws a `NullPointerException` at runtime when the compiler calls `count.intValue()`.
- **Integer Cache (`-128` to `127`):** `Integer.valueOf()` caches values from `-128` to `127`; comparing wrapper objects with `==` works accidentally for small numbers and fails silently in production for IDs `> 127`.