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
> ⬅ [[JAVA|Return to Master Roadmap]] | Prev: [[Encapsulation]] | Next: [[Polymorphism]] ➡

# Inheritance

## 1. Feynman Summary (3 Bullets Without Docs)
- **IS-A Relationship (`extends`):** Allows a subclass to reuse non-private fields and methods from a single superclass, modeling strict hierarchical specialization (e.g., `SavingsAccount extends BankAccount`).
- **Single Implementation Inheritance:** A Java class can extend only **one** superclass to avoid the *Diamond Problem*, though it can implement multiple `interface` contracts.
- **Constructor Chaining (`super()`):** Every subclass constructor implicitly or explicitly invokes its superclass constructor first so inherited state is initialized from top to bottom.

## 2. Official Reference & Book Notes
- **Official Docs:** [Dev.java — Inheritance](https://dev.java/learn/inheritance/)
- **Book Reference:** *Effective Java* (3rd Ed.) by Joshua Bloch — Item 18 (Favor composition over inheritance) & Item 19 (Design and document for inheritance or else prohibit it).

## 3. Code Proof (Constructor Chaining & Method Reuse)
```java
public class Notification {
    protected final String recipient;

    public Notification(String recipient) {
        this.recipient = recipient;
    }

    public void send(String message) {
        System.out.println("Sending generic alert to " + recipient + ": " + message);
    }
}

class EmailNotification extends Notification {
    private final String subject;

    public EmailNotification(String recipient, String subject) {
        super(recipient); // Must be the first statement
        this.subject = subject;
    }

    @Override
    public void send(String message) {
        System.out.println("Email [" + subject + "] to " + recipient + ": " + message);
    }
}
```

## 4. Production Edge Cases / Interview Traps
- **Fragile Base Class Problem:** Inheriting concrete classes across package boundaries couples the subclass to superclass internal implementation changes; use `final` on classes not designed for extension.
- **Composition (`HAS-A`) vs. Inheritance (`IS-A`):** Use inheritance only when the subclass truly satisfies the **Liskov Substitution Principle** (every `SubType` can safely substitute `SuperType` without breaking expectations).
- **`private` & `final` Members:** Subclasses inherit `public` and `protected` members, but cannot access `private` fields directly and cannot override `final` or `static` methods (redeclaring a `static` method is *method hiding*, not overriding).