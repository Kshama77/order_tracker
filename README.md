# OrderTracker

A beginner-friendly Java console application to manage customer orders and track their statuses.

## Features
- Add a customer order
- View all orders
- Search for an order by ID
- Update an order's status
- Delete an order
- Validate basic user input

## Order statuses
- Pending
- Processing
- Shipped
- Delivered
- Cancelled

## Concepts used
- Classes and objects
- Encapsulation (private fields, getters, setter)
- Constructors
- ArrayList
- Loops and conditional statements
- Methods
- Scanner for user input

## Requirements
- Java 17 or later
- No external libraries required

## Run the application

Open a terminal in the project folder.

Compile:
```bash
javac -d out src/main/java/com/kshama/ordertracker/*.java
```

Run:
```bash
java -cp out com.kshama.ordertracker.Main
```

## Example
When you add an order, the application assigns it an order ID and sets its status to `Pending`. You can then update it as the order moves through processing, shipping, and delivery.

## Future improvements
- Save orders to a file so they remain available after closing the program
- Add dates and order totals
- Build a graphical interface or connect a database
