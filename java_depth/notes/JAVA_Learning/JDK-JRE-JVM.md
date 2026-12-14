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
> ⬅ [[JAVA|Return to Master Roadmap]] | Next: [[Classes-and-Objects]] ➡

# JDK, JRE, and JVM Architecture

## 1. Feynman Summary (3 Bullets Without Docs)
- **JVM (Java Virtual Machine):** An abstract runtime engine that loads, verifies, and executes compiled Java bytecode (`.class` files), making Java platform-independent (*"Write Once, Run Anywhere"*).
- **JRE (Java Runtime Environment):** Bundles the JVM together with core runtime class libraries (`java.base`, `java.sql`, etc.) needed to **run** a compiled Java program, without compilation tools.
- **JDK (Java Development Kit):** The complete developer superset containing the JRE plus development tools like `javac` (compiler), `jdb` (debugger), `jar` (archiver), and `jconsole`.

## 2. Official Reference & Book Notes
- **Official Docs:** [Dev.java — Getting Started & JDK/JVM Overview](https://dev.java/learn/getting-started/)
- **JVM Spec:** [Oracle Java Virtual Machine Specification (SE 21+)](https://docs.oracle.com/javase/specs/jvms/se21/html/index.html)
- **Book Reference:** *Effective Java* (3rd Ed.) by Joshua Bloch — Item 1 & Item 6 (Understanding object creation and runtime footprint).

## 3. Code Proof (Verify Execution Pipeline)
```java
public class JvmArchitectureCheck {
    public static void main(String[] args) {
        System.out.println("Java Version: " + System.getProperty("java.version"));
        System.out.println("JVM Name: " + System.getProperty("java.vm.name"));
        System.out.println("OS Arch: " + System.getProperty("os.arch"));
    }
}
// Terminal workflow:
// 1. javac JvmArchitectureCheck.java  --> produces JvmArchitectureCheck.class (Bytecode)
// 2. javap -c JvmArchitectureCheck     --> inspects bytecode instructions
// 3. java JvmArchitectureCheck         --> executes on JVM
```

## 4. Production Edge Cases / Interview Traps
- **Bytecode vs. JVM Portability:** Bytecode (`.class`) is platform-independent, whereas the **JVM implementation itself is platform-dependent** (Windows, Linux, and macOS each require their own native JVM build).
- **JIT (Just-In-Time) Compilation:** The JVM initially interprets bytecode, then compiles frequently executed "hot spots" directly into native machine code for near-C++ throughput.
- **Modern JDK Distribution (Java 11+):** Oracle stopped shipping a standalone public JRE after Java 8; modern production containers either install a minimal JDK or build a custom runtime image using `jlink`.