# Honor Society Checker

A Java console app that reads student records from a file, computes a GPA
threshold from the group average, and lists students eligible for honor
society membership.

## How it works

- Input file `students.txt`: one student per line —
  `Name CreditHours QualityPoints YearOrDegree`
  (Freshman/Sophomore/Junior/Senior for undergraduates,
  Masters/Doctorate for graduates)
- GPA threshold = midpoint between the group average GPA and 4.0
- Undergraduates must be Juniors or Seniors above the threshold
- Graduates must be Masters students above the threshold

A sample `students.txt` with fictional data is included.

## Design notes

- Inheritance and polymorphism: `Undergraduate` and `Graduate` extend
  `Student` and override `eligibleForHonorSociety()`, so the main loop
  treats every student uniformly while each type applies its own rule.
- The GPA threshold is a static field on `Student`, set once after the
  average is known and shared by all instances.

## Running it

Requires Java 8 or later.

```bash
javac HonorSocietyChecker.java Student.java Undergraduate.java Graduate.java
java HonorSocietyChecker
```

## Author

Zachery Gunn — Computer Science student at UMGC, U.S. Marine Corps veteran.
