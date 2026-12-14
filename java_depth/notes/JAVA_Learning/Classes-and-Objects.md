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
> ⬅ [[JAVA|Return to Master Roadmap]] | Prev: [[JDK-JRE-JVM]] | Next: [[Encapsulation]] ➡

# Classes and Objects

## 1. Feynman Summary (3 Bullets Without Docs)
- **Class (Blueprint):** A compile-time template stored in JVM Metaspace that defines the state (fields) and behavior (methods) a domain entity can have, consuming zero heap memory for instance data until instantiated.
- **Object (Instance):** A runtime entity allocated on the **JVM Heap** via `new`, holding its own independent copy of instance variables while sharing method bytecode with other instances of the same class.
- **Reference Variable:** A pointer stored on the **Stack** (or inside another object) that holds the memory address of the actual object on the Heap—assigning one reference to another copies the address, not the object.

## 2. Official Reference & Book Notes
- **Official Docs:** [Dev.java — Classes and Objects](https://dev.java/learn/classes-objects/)
- **Book Reference:** *Effective Java* (3rd Ed.) by Joshua Bloch — Chapter 2 (Creating and Destroying Objects: Static Factory Methods & Builders).

## 3. Code Proof (Stack Reference vs. Heap Object)
```java
public class BankAccount {
    private final String accountId;
    private double balance;

    public BankAccount(String accountId, double initialBalance) {
        this.accountId = accountId;
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
        }
    }

    public double getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        BankAccount primary = new BankAccount("ACC-101", 1000.0);
        BankAccount alias = primary; // Copies reference, points to SAME Heap object
        alias.deposit(500.0);

        System.out.println("Primary balance: " + primary.getBalance()); // 1500.0
    }
}
```

## 4. Production Edge Cases / Interview Traps
- **`==` vs. `.equals()`:** `==` compares **memory addresses** (reference equality), while `.equals()` compares **logical state** (value equality—must be overridden alongside `hashCode()`).
- **Default Constructors:** The compiler generates a no-arg constructor *only* if zero constructors are declared; adding any parameterized constructor removes the default no-arg constructor (which can break frameworks like JPA/Jackson that rely on no-arg constructors).
- **Java `==` Pass-by-Value:** Java is strictly **pass-by-value**; when passing an object to a method, Java passes a copy of the *reference value*, meaning mutating fields inside the method affects the caller's object, but reassigning the parameter variable does not.