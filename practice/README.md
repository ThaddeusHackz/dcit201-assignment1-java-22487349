# Campus library: four short Java examples

These AI-written programs are practice material, not solutions to DCIT 201 Assignment 1. Each file is a complete program with checks in its own `main` method. None depends on the other three.

| File | What to look for |
| --- | --- |
| `EncapsulationDemo.java` | `BookCopy` protects `onLoan`. Trying to borrow twice leaves the first loan in place. |
| `InheritanceDemo.java` | `Magazine` reuses the parent's title and adds an issue number to its label. |
| `PolymorphismDemo.java` | The call arguments select a `loanDays` overload. The object selects which `days()` runs. |
| `AbstractionDemo.java` | Every `Guide` has a listing, but only a guide implementing `Previewable` offers a preview. |

## Run (JDK 17 or later)

Open a terminal in the `practice` folder:

```sh
javac *.java
java EncapsulationDemo
java InheritanceDemo
java PolymorphismDemo
java AbstractionDemo
```

## Output from running the four examples

### EncapsulationDemo

```text
First borrow: true; second borrow: false
Copy is available again.
```

### InheritanceDemo

```text
Campus Atlas
Library News, issue 7
```

### PolymorphismDemo

```text
Loan period: 14 days
Loan period: 2 days
Short loan plus extension: 5 days
```

### AbstractionDemo

```text
Floor map | library desk
Audio tour | listening station
Preview: Welcome to the library.
```
