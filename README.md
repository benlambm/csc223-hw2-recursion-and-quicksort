# CSC 223 Coding Homework 2: Recursion and Quicksort

You will write two recursive algorithms in Java: recursive binary search and
quicksort. The project comes with unit tests that tell you when each one
works.

## What you need

**Eclipse IDE for Java Developers**, a current release. It brings its own
Java and Git, and this project brings its own copy of JUnit, so there is
nothing else to install.

## Import the project into Eclipse

1. Copy this address:

   ```text
   https://github.com/benlambm/csc223-hw2-recursion-and-quicksort.git
   ```

2. In Eclipse, choose **File → Import…**
3. Open the **Git** folder, choose **Projects from Git (with smart import)**,
   then **Next**.
4. Choose **Clone URI**, then **Next**.
5. Paste the address into the **URI** box if Eclipse has not already filled
   it in. Leave the user and password boxes empty.
6. Click **Next** on each screen to accept the defaults, then **Finish**.

The project `csc223-hw2-recursion-and-quicksort` appears in the Package
Explorer with no error marks.

## What is in the project

All six classes are in one package, `edu.vwcc.csc223mod2`, inside the `src`
folder.

| File | What it is | Method |
| --- | --- | --- |
| `Factorial.java` | Worked example | `factorial` |
| `RangeSum.java` | Worked example | `rangeSum` |
| `Fibonacci.java` | Worked example | `fib` |
| `Gcd.java` | Worked example | `gcd` |
| `RecursiveBinarySearch.java` | **Your task** | `binarySearch` |
| `QuickSort.java` | **Your task** | `partition` and `doQuickSort` |

The four worked examples are complete. They come from Gaddis sections 15.2
and 15.3. Read them first: each one shows a base case and a recursive case.

The `test` folder holds one test file for each class, such as
`FactorialTest.java` for `Factorial.java`. The `lib` folder holds JUnit.
Leave both folders as they are.

## Your tasks

Write the body of these three methods, in this order.

| # | Method | File | Read first | Tests |
| --- | --- | --- | --- | --- |
| 1 | `binarySearch` | `RecursiveBinarySearch.java` | Gaddis 15.4 | 14 |
| 2 | `partition` | `QuickSort.java` | Gaddis 16.1 | 5 |
| 3 | `doQuickSort` | `QuickSort.java` | Gaddis 16.1 | 11 |

For each method:

1. Read the comment above the method. It says what the method takes in and
   what it must return.
2. Find the line marked `// TODO`. Delete the `throw` line below it and
   write your code there.
3. Run that file's tests until they all pass.

The methods `search`, `quickSort`, and `swap` are already written. Leave
them as they are. The tests for `doQuickSort` need a working `partition`,
so finish task 2 first.

Three rules:

- Write each algorithm yourself, the way Gaddis presents it. `binarySearch`
  and `doQuickSort` must call themselves: recursion is the point of this
  homework. Do not call a ready-made search or sort such as `Arrays.sort`
  or `Arrays.binarySearch`.
- Keep each method's name, parameters, and return type exactly as given.
- Do not change the test files. Your work is graded with the original
  tests.

## Run the unit tests

1. In the Package Explorer, right-click the project.
2. Choose **Run As → JUnit Test**.

The JUnit view opens and shows a bar. Green means every test passed. Red
means at least one did not.

To run the tests for one class only, right-click its test file, such as
`QuickSortTest.java`, and choose **Run As → JUnit Test**.

**On a fresh copy, 20 tests pass and 30 do not.** That is the correct
starting point. The 20 belong to the worked examples. The 30 are your three
tasks.

Click any test with a mark on it to see what went wrong.

| Message | What it means |
| --- | --- |
| `binarySearch is not written yet` | The `throw` line is still in the method. |
| `expected: <6> but was: <-1>` | The test wanted 6. Your method returned -1. |
| `java.lang.StackOverflowError` | Your method keeps calling itself and never reaches a base case. |
| `timed out after 2 seconds` | A loop never ends. |

You are finished when the JUnit view shows **Runs: 50/50**, **Errors: 0**,
and **Failures: 0**.

## Submit

Submit a zip file of your `src` folder.

1. Save everything with **File → Save All**, then run the tests one last
   time.
2. In the Package Explorer, right-click the `src` folder and choose
   **Show In → System Explorer**. A file window opens with `src` selected.
3. Zip the `src` folder:
   - **Windows:** right-click `src`, then **Compress to → ZIP File**. On
     older versions of Windows, choose **Send to → Compressed (zipped)
     folder**.
   - **Mac:** right-click `src`, then **Compress "src"**.
4. Upload `src.zip` to the Coding Homework 2 assignment in Canvas.
