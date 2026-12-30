<div align="center">

# ☕ Lab 02: Java Basics & User Input

</div><br>

## 1. 🏗️ JDK vs. JRE vs. JVM

| Layer | Full Form | Contains | Purpose |
| :--- | :--- | :--- | :--- |
| **JDK** | Java Development Kit | `JRE` + Compiler (`javac`) + Dev Tools | **Write & compile** Java code |
| **JRE** | Java Runtime Environment | `JVM` + Core Libraries (`java.util`, etc.) | **Run** Java applications |
| **JVM** | Java Virtual Machine | Execution Engine | **Executes** `.class` bytecode on your OS |

<br>

## 2. 🧬 Anatomy of a Java Program

```java
// File: Program2.java
public class Program2 {
    public static void main(String[] args) {
        System.out.println("Welcome to OOPJ Lab!");
    }
}
```

### 🔹 Class & File Rules
| Token | Meaning |
| :--- | :--- |
| `public` | Accessible from anywhere (including the JVM). |
| `class` | Container for your code
| `Program2` | Class name — **PascalCase** (first letter capital for all words). |

> [WARNING]
> **File Name Rule:** `public class Program2` **must** be saved as `Program2.java` (case-sensitive).  
> **Mismatch?** $\rightarrow$ **Compile-Time Error** (`class Program2 is public, should be declared in a file named Program2.java`).

### 🔹 The `main` Method (Entry Point)
| Token | Role |
| :--- | :--- |
| `public` | Allows the JVM (external) to call `main`. |
| `static` | JVM can run `main` directly without creating an object. |
| `void` | Returns nothing when finished. |
| `main` | Fixed method name the JVM looks for to start execution. |
| `String[] args` | Array holding **Command-Line Arguments** passed at runtime. |

### 🔹 Console Output
| Token | Role |
| :--- | :--- |
| `System` | Built-in class (`java.lang`) for system resources. |
| `out` | Standard output stream (terminal/console). |
| `println()` | Prints text + **new line**. *(Use `print()` to stay on the **same line**.)* |

<br>


## 3. ⚡ Compile & Run Java Programs

```bash
javac Program2.java             # Compile -> creates Program2.class file
java Program2                   # Run (NO .java or .class extension!)
```

<br>

## 4. ⌨️ Taking User Input

### Method 1: Command-Line Arguments (`args[]`)
Pass values directly when running from the terminal:

```bash
javac Program2.java
java Program2 Alice 20
```

- `args[0]` $\rightarrow$ `"Alice"` | `args[1]` $\rightarrow$ `"20"`

> [IMPORTANT]
> `args[]` always stores **`String`** values! Convert before doing math:
> ```java
> int num = Integer.parseInt(args[1]);        // "20" -> 20
> ```

<br>

### Method 2: `Scanner` Class (`java.util.Scanner`)

**3-Step Setup:**
```java
import java.util.Scanner;                 // 1. Import (top of file)
Scanner sc = new Scanner(System.in);      // 2. Create (inside main)
sc.close();                               // 3. Close (end of main)
```

#### 📋 Essential `Scanner` Methods
| Type | Method | Reads |
| :--- | :--- | :--- |
| `int` | `sc.nextInt()` | Whole number (`42`) |
| `float` | `sc.nextFloat()` | Decimal (`3.14`) |
| `double` | `sc.nextDouble()` | High-precision decimal |
| `String` | `sc.next()` | Single word *(stops at space)* |
| `String` | `sc.nextLine()` | Full line *(includes spaces)* |
| `boolean` | `sc.nextBoolean()` | `true` / `false` |
| `char` | **`sc.next().charAt(0)`** | **Single character** *(no `nextChar()` in Java!)* |

<br>

## 5. 🧠 Class vs. Object Memory Allocation

A **class** is only a logical **blueprint** (template). Defining a class **does not occupy any memory** for its data.

Memory is only allocated when an **object** is created, specifically whenever the **`new`** keyword is used:

```java
Scanner sc = new Scanner(System.in);
```

| Memory Area | What is Stored | Example |
| :--- | :--- | :--- |
| **Stack** | Reference variable (holds the memory address) | `sc` |
| **Heap** | Actual object created using `new` | `new Scanner(System.in)` |

> [NOTE]
> The reference variable (`sc`) is stored in **Stack** memory and points to the actual object allocated in **Heap** memory.