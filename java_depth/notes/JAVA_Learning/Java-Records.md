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
> ⬅ [[JAVA|Return to Master Roadmap]] | Prev: [[Java-Enums]] | Next: [[Object-Class-and-JVM-Memory]] ➡

# Java Records & `var` Keyword

## 1. Feynman Summary (3 Bullets Without Docs)
- **Immutable Data Carriers (`record`):** Introduced in Java 16, a `record` declares a transparent, shallowly immutable data class in one line, auto-generating `private final` fields, component accessors (`user.email()`), `equals()`, `hashCode()`, and `toString()`.
- **Compact Constructors:** Records allow validation and defensive copying inside a parameterless compact constructor (`public UserDto { ... }`) without repeating parameter assignments.
- **Local Variable Type Inference (`var`):** Introduced in Java 10, `var` lets the compiler infer the static type of **local variables** from the right-hand initializer—it is *not* dynamic typing and cannot be used for fields, method parameters, or return types.

## 2. Official Reference & Book Notes
- **Official Docs:** [Dev.java — Using Record to Model Immutable Data](https://dev.java/learn/records/) & [Local Variable Type Inference (`var`)](https://dev.java/learn/language-basics/using-var/)
- **JEP Spec:** [JEP 395: Records](https://openjdk.org/jeps/395)

## 3. Code Proof (Spring Boot DTO & Structured AI Output with `record` + `var`)
```java
import java.util.List;

// Ideal for REST Request/Response DTOs and Spring AI Structured Outputs
public record CreateUserRequest(String username, String email, List<String> roles) {
    // Compact constructor for validation & immutability
    public CreateUserRequest {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username is required");
        }
        roles = (roles == null) ? List.of() : List.copyOf(roles);
    }
}

class RecordDemo {
    public static void main(String[] args) {
        var request = new CreateUserRequest("suraj", "suraj@example.com", List.of("ADMIN"));
        System.out.println(request.username()); // Accessor has no "get" prefix
        System.out.println(request);            // Clean auto-generated toString()
    }
}
```

## 4. Production Edge Cases / Interview Traps
- **Never Use `record` for JPA `@Entity` Classes:** Hibernate/JPA entities require a mutable no-arg constructor, non-`final` fields/classes for lazy-loading proxies, and ID-based equality—use `record` for **DTOs, Projections, Value Objects, and Spring AI Structured Outputs**, not entities.
- **Shallow Immutability Only:** A `record` makes its field *references* `final`, not the objects they point to; if a record holds a `List` or array, wrap it with `List.copyOf(...)` in the compact constructor.
- **Inheritance Limits:** Records are implicitly `final` and already extend `java.lang.Record`, so they cannot extend any other class, though they can implement interfaces.