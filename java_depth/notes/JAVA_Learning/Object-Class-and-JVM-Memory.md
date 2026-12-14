---
month: 1
status: learning
confidence: 3
github_repo: ""
date: 2026-12-14
tags:
  - java-concept
  - jvm-internals
---

> [!nav] Navigation
> ⬅ [[JAVA|Return to Master Roadmap]] | Prev: [[Java-Records]] | Next: Month 2 → [[Exception-Handling]] ➡

# `Object` Class & JVM Memory Model (Stack, Heap & GC)

## 1. Feynman Summary (3 Bullets Without Docs)
- **Root `java.lang.Object` Class:** Every class in Java implicitly inherits from `Object`, gaining core contracts like `equals()`, `hashCode()`, `toString()`, `getClass()`, and monitor methods (`wait()`, `notify()`).
- **Stack vs. Heap Memory:** Each thread gets its own **JVM Stack** holding method frames, primitive local variables, and object references (cleaned up automatically on method return), while all threads share the **JVM Heap** where actual object instances live.
- **Garbage Collection (GC):** Automated background collectors (such as **G1GC** or **ZGC**) reclaim Heap memory occupied by objects that are no longer reachable from any GC Root (active stack variables, static fields, JNI references).

## 2. Official Reference & Book Notes
- **Official Docs:** [Dev.java — Object as a Superclass](https://dev.java/learn/inheritance/object-as-superclass/) & [Oracle HotSpot Garbage Collection Tuning Guide](https://docs.oracle.com/en/java/javase/21/gctuning/introduction-garbage-collection-tuning.html)
- **Book Reference:** *Effective Java* (3rd Ed.) by Joshua Bloch — Item 10 (`equals` contract), Item 11 (Always override `hashCode` when you override `equals`), and Item 7 (Eliminate obsolete object references).

## 3. Code Proof (Correct `equals` & `hashCode` Contract)
```java
import java.util.HashSet;
import java.util.Objects;

public class ApiKey {
    private final String keyId;
    private final String owner;

    public ApiKey(String keyId, String owner) {
        this.keyId = keyId;
        this.owner = owner;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ApiKey other)) return false;
        return Objects.equals(keyId, other.keyId) && Objects.equals(owner, other.owner);
    }

    @Override
    public int hashCode() {
        return Objects.hash(keyId, owner);
    }

    public static void main(String[] args) {
        var keys = new HashSet<ApiKey>();
        keys.add(new ApiKey("k-1", "service-a"));
        // Without overriding hashCode(), contains() returns false!
        System.out.println("Exists in HashSet: " + keys.contains(new ApiKey("k-1", "service-a")));
    }
}
```

## 4. Production Edge Cases / Interview Traps
- **The `equals()` / `hashCode()` Rule:** If `a.equals(b)` is `true`, `a.hashCode() == b.hashCode()` **must** also be `true`; breaking this causes `HashMap` and `HashSet` lookups to fail silently because objects land in different hash buckets.
- **Generational Heap Layout:** Most objects die young—modern GCs split the Heap into **Young Generation** (Eden + Survivor spaces, collected via fast Minor GCs) and **Old/Tenured Generation** (long-lived objects like Spring Singleton beans).
- **Memory Leaks in Java:** Even with GC, holding references in unbounded static `Map` caches, unclosed `ThreadLocal` variables, or unclosed I/O streams prevents objects from becoming unreachable and causes `OutOfMemoryError: Java heap space`.