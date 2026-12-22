# Library Book Issue System — Assignment 3

**Student:** Haris Mehmood  
**Registration No.:** L1S23BSSE0091  
**Course:** Software Construction & Development (SESD3242)  
**University:** University of Central Punjab

## Requirements
- Java JDK 8 or later
- No external libraries required

## Run in VS Code / Terminal
Open this folder in VS Code, open Terminal, then run:

```bash
javac -d out src/LibraryBookIssueSystem.java
java -cp out LibraryBookIssueSystem
```

## Implemented GUI
- Student name and numeric roll number fields
- Book category dropdown
- New / Old edition radio buttons
- Issue date and return date fields (YYYY-MM-DD)
- Optional remarks area
- Issue Book, Reset and Exit buttons

## Exception handling
- `EmptyFieldException`: required fields are empty
- `InvalidRollNumberException`: roll number is not numeric / invalid
- `InvalidDateException`: date format is invalid or return date is before issue date
- `NullSelectionException`: category or book type is not selected
- `NumberFormatException`: handled during numeric conversion
- `finally`: displays “Operation Completed” after an issue attempt

## Important notes
- The Roll Number field accepts digits only because the assignment explicitly requires rejecting alphabetic characters. Your university registration number is printed on the report title page and is not used as the numeric roll input.
- Replace the sample date values if needed.
- Capture your own screenshots after running the GUI and add them to the `screenshots` folder before submission.
- Create a public GitHub repository and add its actual URL to the report. Do not submit a made-up or placeholder repository link.
