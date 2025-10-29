# Java Fundamentals Koans

Welcome to Java Fundamentals Koans! This is an interactive way to learn Java fundamentals by making failing tests pass.

## What are Koans?

Koans are small exercises that guide you through learning a programming language. Each test contains a blank (`__`) that you need to fill in with the correct value. Your goal is to replace all the blanks and make all tests pass.

## Prerequisites

You need to have installed:
- **Java 11 or higher** - [Download here](https://adoptium.net/)
- **Maven** - [Download here](https://maven.apache.org/download.cgi)

To verify your installation:
```bash
java -version    # Should show Java 11 or higher
mvn -version     # Should show Maven installed
```

## Getting Started

1. **Navigate to the project directory**
   ```bash
   cd koan
   ```

2. **Run the tests**
   ```bash
   mvn test
   ```

   Or use the provided script:
   ```bash
   ./run.sh
   ```

3. **You'll see failing tests**
   The output will show which tests are failing and why. Each failure points to a blank (`__`) you need to fill in.

4. **Fix the first failing test**
   - Open `src/test/java/JavaFundamentalsKoans.java`
   - Find the first failing test
   - Replace `__` with the correct value
   - Save the file

5. **Run the tests again**
   ```bash
   mvn test
   ```

6. **Repeat until all tests pass**
   Work through each test one by one. Read the comments - they contain hints about what you should be learning!

## Important Rules

1. **DO NOT** change the assertions (the `assertEquals` statements)
2. **DO NOT** skip tests - work through them in order
3. **DO** read the comments and think about WHY each answer is what it is
4. **DO** experiment - try wrong answers to see what happens!

## Topics Covered

The koans cover these fundamental Java concepts:
- Primitives (int, double, boolean, char)
- Type casting and promotion
- Strings and string immutability
- String equality (== vs .equals())
- Null references
- Object references and equality
- Arrays
- Boolean logic
- Wrapper classes and autoboxing
- String pooling

## Tips

- Work through the tests in order - they build on each other
- Don't just make the test pass - understand WHY the answer is correct
- The comments in each test contain important hints
- If you're stuck, try printing values to understand what's happening
- Some tests are designed to surprise you - they teach important Java gotchas!

## Need Help?

If you get stuck:
1. Read the test comments carefully
2. Try running the code in a simple main method to see what happens
3. Research the topic online
4. Ask your instructor

## Project Structure

```
koan/
├── pom.xml                              # Maven configuration
├── src/
│   └── test/
│       └── java/
│           └── JavaFundamentalsKoans.java  # The koans to solve
├── run.sh                               # Quick run script
└── README.md                            # This file
```

## Running Tests in Your IDE

You can also import this project into your favorite IDE:
- **IntelliJ IDEA**: File → Open → Select the koan folder
- **Eclipse**: File → Import → Existing Maven Project
- **VS Code**: Open the folder and install the Java Extension Pack

Happy learning!
