# Exercise: Strings

Exercise code for the lesson **Exercise: Strings** in the Java Full-Stack Bootcamp on [ask-codey.com](https://www.ask-codey.com).

You will write 20 methods that turn data into text and tidy text up: HTML and XML in `Markup.java`, people's names in `NameFormatter.java`, and seven bonus word problems in `WordPlay.java`. Tests check every method.

## Run it

```bash
java src/main/java/Main.java
```

`Main.java` calls a few of your methods, so you can see what they return. In IntelliJ IDEA, open this folder as a project (choose the `pom.xml` file if it asks), then click the green **Run** arrow beside `main` in `Main.java`.

## Check your methods

```bash
./mvnw test
```

On Windows in PowerShell, write `.\mvnw test` instead. The first run downloads Maven, so it takes a minute.

In IntelliJ IDEA, right-click `StringTests` in `src/test/java` and choose **Run 'StringTests'**.

At first almost every test fails: that is expected. Each method you finish turns its tests green. A failing test's name says the values it used and what it expected, such as *reformatName("Lori Bell, PhD") gives Bell, Lori, PhD*.

## The rules

- Every method is already declared, with its parameters and return type. Replace its `return` line with your own code; don't change its name or parameters.
- The comment above each method says what it returns, with examples. Those examples are among the tests.
- Do `Markup.java` and `NameFormatter.java` first. `WordPlay.java` is for when you want more.

## Hand it in

When it works, push your solution to a public repo of your own on GitHub, then paste that repo's address into **Submit your exercise** on the lesson page at [ask-codey.com](https://www.ask-codey.com). That's what completes the lesson. The lesson page shows the Git commands, step by step.
