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
> ⬅ [[JAVA|Return to Master Roadmap]] | Prev: [[Inheritance]] | Next: [[Wrapper-Classes-Autoboxing]] ➡

# Polymorphism

## 1. Feynman Summary (3 Bullets Without Docs)
- **Compile-Time Polymorphism (Method Overloading):** Defining multiple methods in the same class with the same name but different parameter lists (type, count, or order); resolved by the compiler using the reference type.
- **Runtime Polymorphism (Method Overriding / Dynamic Dispatch):** Calling an overridden method through a superclass or `interface` reference (`PaymentGateway gw = new StripeGateway()`), where the JVM resolves which implementation to run at runtime based on the actual object on the Heap.
- **Interface-Driven Decoupling:** Programming to interfaces (`List`, `PaymentProcessor`) lets Spring Boot inject or swap concrete implementations without modifying business logic.

## 2. Official Reference & Book Notes
- **Official Docs:** [Dev.java — Polymorphism](https://dev.java/learn/inheritance/polymorphism/) & [Dev.java — Interfaces](https://dev.java/learn/interfaces/)
- **Book Reference:** *Effective Java* (3rd Ed.) by Joshua Bloch — Item 52 (Use overloading judiciously) & Item 64 (Refer to objects by their interfaces).

## 3. Code Proof (Dynamic Method Dispatch)
```java
interface PaymentProcessor {
    void pay(double amount);
}

class UpiProcessor implements PaymentProcessor {
    @Override
    public void pay(double amount) {
        System.out.println("Paid INR " + amount + " via UPI");
    }
}

class CardProcessor implements PaymentProcessor {
    @Override
    public void pay(double amount) {
        System.out.println("Paid INR " + amount + " via Credit Card");
    }
}

public class CheckoutService {
    public static void processOrder(PaymentProcessor processor, double amount) {
        // JVM decides at runtime whether UpiProcessor.pay or CardProcessor.pay runs
        processor.pay(amount);
    }

    public static void main(String[] args) {
        processOrder(new UpiProcessor(), 499.0);
        processOrder(new CardProcessor(), 1299.0);
    }
}
```

## 4. Production Edge Cases / Interview Traps
- **Fields Are Not Polymorphic:** Instance variables are resolved at **compile time** based on the *reference type*, whereas overridden instance methods are resolved at **runtime** based on the *actual object type*.
- **Covariant Return Types:** An overriding method can narrow the return type to a subtype of the parent method's return type (e.g., returning `Dog` instead of `Animal`), and cannot throw broader checked exceptions.
- **Downcasting Safety:** Before downcasting a superclass reference to a subtype, use modern **Pattern Matching for `instanceof`** (`if (processor instanceof UpiProcessor upi)`) to avoid `ClassCastException`.