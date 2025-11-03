# KMM Java Library Wrapper POC

This is a proof of concept demonstrating how to wrap a simple Java library in Kotlin Multiplatform Mobile (KMM) and use it in an iOS app.

## Overview

This POC demonstrates:
- Creating a simple Java utility library
- Wrapping the Java library with Kotlin Multiplatform code
- Using the wrapped library in both JVM and iOS platforms
- Exporting the functionality as an iOS framework

## Project Structure

```
KMM-sample/
├── shared/
│   ├── src/
│   │   ├── commonMain/kotlin/         # Platform-agnostic Kotlin code
│   │   │   └── com/example/shared/
│   │   │       ├── TextProcessor.kt   # expect declarations
│   │   │       ├── Calculator.kt      # expect declarations
│   │   │       └── JavaWrapperDemo.kt # Main demo class
│   │   ├── jvmMain/kotlin/            # JVM-specific implementations (wraps Java)
│   │   │   └── com/example/shared/
│   │   │       ├── TextProcessor.kt   # Wraps StringUtils Java class
│   │   │       ├── Calculator.kt      # Wraps MathUtils Java class
│   │   │       └── Platform.kt
│   │   ├── iosMain/kotlin/            # iOS-specific implementations (pure Kotlin)
│   │   │   └── com/example/shared/
│   │   │       ├── TextProcessor.kt
│   │   │       ├── Calculator.kt
│   │   │       └── Platform.kt
│   │   └── javaLib/java/              # Java library source
│   │       └── com/example/javalib/
│   │           ├── StringUtils.java   # String utility functions
│   │           └── MathUtils.java     # Math utility functions
│   └── build.gradle.kts
└── build.gradle.kts
```

## The Java Library

Two simple Java utility classes demonstrate typical Java library functionality:

### StringUtils
- `reverse(String)` - Reverses a string
- `toTitleCase(String)` - Converts to title case
- `countWords(String)` - Counts words in a string
- `isPalindrome(String)` - Checks if string is a palindrome

### MathUtils
- `factorial(int)` - Calculates factorial
- `isPrime(int)` - Checks if number is prime
- `fibonacci(int)` - Generates Fibonacci sequence
- `gcd(int, int)` - Calculates greatest common divisor

## How It Works

### 1. Expect/Actual Pattern

The project uses Kotlin's `expect`/`actual` mechanism:

- **commonMain**: Defines `expect` declarations for platform-agnostic interfaces
- **jvmMain**: Provides `actual` implementations that wrap the Java library
- **iosMain**: Provides `actual` implementations in pure Kotlin (iOS cannot use Java directly)

### 2. JVM Implementation

On JVM, the Kotlin code directly wraps the Java classes:

```kotlin
actual object TextProcessor {
    actual fun reverse(input: String): String? {
        return StringUtils.reverse(input)  // Calls Java library
    }
}
```

### 3. iOS Implementation

On iOS, the functionality is reimplemented in pure Kotlin:

```kotlin
actual object TextProcessor {
    actual fun reverse(input: String): String? {
        return input.reversed()  // Pure Kotlin implementation
    }
}
```

## Building the Project

### Prerequisites
- JDK 11 or higher
- Kotlin 1.9.20
- Xcode (for iOS development)

### Build Commands

Build everything:
```bash
./gradlew build
```

Build iOS framework:
```bash
./gradlew :shared:linkDebugFrameworkIosSimulatorArm64
```

The iOS framework will be generated at:
```
shared/build/bin/iosSimulatorArm64/debugFramework/shared.framework
```

## Using in an iOS App

### Step 1: Add the Framework to Xcode

1. Build the iOS framework using the command above
2. In Xcode, drag the `shared.framework` into your project
3. In Build Phases > Embed Frameworks, add the framework

### Step 2: Import and Use

```swift
import shared

class ViewController: UIViewController {
    override func viewDidLoad() {
        super.viewDidLoad()

        // Create an instance of the wrapper
        let demo = JavaWrapperDemo()

        // Test text processing
        let textResult = demo.demonstrateTextProcessing(input: "Hello KMM World")
        print(textResult)

        // Test math operations
        let mathResult = demo.demonstrateMathOperations(number: 10)
        print(mathResult)

        // Get platform info
        let platform = JavaWrapperDemo.companion.getPlatformInfo()
        print(platform)  // "Running on: iOS 16.0" (or similar)
    }
}
```

### Step 3: Run on iOS Simulator or Device

The code will execute using the pure Kotlin iOS implementation, providing the same functionality as the Java library on JVM.

## Key Insights

### ✅ What Works

1. **Java libraries can be used in KMM projects** on JVM targets
2. **Kotlin wrappers provide a unified API** across platforms
3. **iOS gets equivalent functionality** through Kotlin implementations
4. **Type safety is maintained** across all platforms

### ⚠️ Important Notes

1. **Java code only runs on JVM** - iOS cannot execute Java bytecode
2. **iOS requires reimplementation** - You must provide Kotlin implementations for iOS
3. **API compatibility** - Ensure your Kotlin implementations match Java behavior
4. **Testing is critical** - Test both JVM and iOS implementations thoroughly

### 🎯 Best Use Cases

This approach works well when:
- You have a Java library used in Android
- You want to share business logic with iOS
- The Java library logic can be reimplemented in Kotlin
- You want to maintain a single API across platforms

## Alternatives Considered

1. **J2ObjC** - Converts Java to Objective-C (complex setup)
2. **Multi-OS Engine** - Intel's solution (deprecated)
3. **Pure Kotlin from start** - Best long-term solution
4. **This POC approach** - Good for migration scenarios

## Conclusion

This POC demonstrates that while you cannot directly use Java libraries in iOS, you can:
1. Wrap Java libraries in Kotlin for JVM/Android
2. Provide equivalent Kotlin implementations for iOS
3. Share a common API across all platforms
4. Maintain type safety and code reusability

This approach is particularly valuable for teams migrating from Java to Kotlin Multiplatform.