import UIKit
import shared

/**
 * Example iOS ViewController demonstrating how to use the KMM Java wrapper.
 *
 * This shows that the Java library functionality is available in iOS
 * through the Kotlin Multiplatform shared framework.
 */
class ExampleViewController: UIViewController {

    override func viewDidLoad() {
        super.viewDidLoad()

        // Example 1: Text Processing
        demonstrateTextProcessing()

        // Example 2: Math Operations
        demonstrateMathOperations()

        // Example 3: Platform Information
        demonstratePlatformInfo()
    }

    func demonstrateTextProcessing() {
        print("\n=== Text Processing Demo ===")

        let demo = JavaWrapperDemo()
        let input = "Hello KMM World"
        let result = demo.demonstrateTextProcessing(input: input)
        print(result)

        // Direct usage of TextProcessor
        if let reversed = TextProcessor.shared.reverse(input: "Swift") {
            print("Reversed 'Swift': \(reversed)")
        }

        if let titleCase = TextProcessor.shared.toTitleCase(input: "kotlin multiplatform mobile") {
            print("Title Case: \(titleCase)")
        }

        let wordCount = TextProcessor.shared.countWords(input: "This is a test")
        print("Word count: \(wordCount)")

        let isPalindrome = TextProcessor.shared.isPalindrome(input: "racecar")
        print("Is 'racecar' a palindrome? \(isPalindrome)")
    }

    func demonstrateMathOperations() {
        print("\n=== Math Operations Demo ===")

        let demo = JavaWrapperDemo()
        let result = demo.demonstrateMathOperations(number: 10)
        print(result)

        // Direct usage of Calculator
        let factorial = Calculator.shared.factorial(n: 5)
        print("Factorial of 5: \(factorial)")

        let isPrime = Calculator.shared.isPrime(n: 17)
        print("Is 17 prime? \(isPrime)")

        let fibonacci = Calculator.shared.fibonacci(n: 8)
        print("First 8 Fibonacci numbers: \(fibonacci)")

        let gcd = Calculator.shared.gcd(a: 48, b: 18)
        print("GCD of 48 and 18: \(gcd)")
    }

    func demonstratePlatformInfo() {
        print("\n=== Platform Information ===")

        let platformInfo = JavaWrapperDemo.companion.getPlatformInfo()
        print(platformInfo)

        // This will show "Running on: iOS X.X"
        // proving that we're using the iOS Kotlin implementation,
        // not the Java library
    }
}

/**
 * Example of using the framework in SwiftUI
 */
import SwiftUI

struct ContentView: View {
    @State private var inputText = "Hello KMM"
    @State private var result = ""

    let demo = JavaWrapperDemo()

    var body: some View {
        VStack(spacing: 20) {
            Text("KMM Java Wrapper Demo")
                .font(.title)
                .padding()

            TextField("Enter text", text: $inputText)
                .textFieldStyle(RoundedBorderTextFieldStyle())
                .padding()

            Button("Process Text") {
                result = demo.demonstrateTextProcessing(input: inputText)
            }
            .padding()
            .background(Color.blue)
            .foregroundColor(.white)
            .cornerRadius(8)

            ScrollView {
                Text(result)
                    .font(.system(.body, design: .monospaced))
                    .padding()
            }

            Text(JavaWrapperDemo.companion.getPlatformInfo())
                .font(.caption)
                .foregroundColor(.gray)
        }
        .padding()
    }
}

struct ContentView_Previews: PreviewProvider {
    static var previews: some View {
        ContentView()
    }
}
