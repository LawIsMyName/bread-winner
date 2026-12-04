
![breadwinnerbanner](images/breadwinner-banner.svg)

 ***"Greatness Between Two Slices"***

---

## Project Overview

Breadwinner is a Java console based Point of Sale (POS) application designed for a custom sandwich shop. The application allows customers to build personalized sandwiches, select toppings, add drinks and chips, and complete their orders.

## Features

### Order Management

- Create a new customer order.
- Add multiple sandwiches, drinks, and chips.
- View the current order and running total.
- Review order details before checkout.
- Confirm or cancel an order.
- Generate and save customer receipts.

### Sandwich Customization

Customers can customize their sandwiches by selecting:

- Bread type: White, Wheat, Rye, or Wrap.
- Sandwich size: 4-inch, 8-inch, or 12-inch.
- Premium meats and cheeses.
- Extra portions of premium toppings.
- Regular toppings and sauces.
- Free sides.
- Toasted or untoasted bread.

### Additional Features

- Automatic price calculations.
- Duplicate topping prevention.
- Input validation and error handling.
- Custom welcome banner.
- Consistent console menu navigation.
- Accurate monetary calculations using `BigDecimal`.

## Menu and Pricing

### Sandwich Prices

| Size | Base Price |
|------|-----------:|
| 4-inch | $5.50 |
| 8-inch | $7.00 |
| 12-inch | $8.50 |

### Premium Topping Prices

| Topping | 4-inch | 8-inch | 12-inch |
|---------|-------:|-------:|--------:|
| Meat | $1.00 | $2.00 | $3.00 |
| Extra Meat | $0.50 | $1.00 | $1.50 |
| Cheese | $0.75 | $1.50 | $2.25 |
| Extra Cheese | $0.30 | $0.60 | $0.90 |

Extra topping prices are added to the regular premium topping price.

Regular toppings, sauces, and sides are included at no additional cost.

### Drink Prices

| Size | Price |
|------|------:|
| Small | $2.00 |
| Medium | $2.50 |
| Large | $3.00 |

### Chips

All chip varieties cost $1.50.

## Available Ingredients

### Meats

- Steak
- Ham
- Salami
- Roast Beef
- Chicken
- Bacon

### Cheeses

- American
- Provolone
- Cheddar
- Swiss

### Regular Toppings

- Lettuce
- Peppers
- Onions
- Tomatoes
- Jalapenos
- Cucumbers
- Pickles
- Guacamole
- Mushrooms

### Sauces

- Mayo
- Mustard
- Ketchup
- Italian
- Thousand Island
- Vinaigrette

### Sides

- Au Jus
- Sauce on the side

## Project Structure

```text
com.breadwinner
│
├── model
│   ├── Product.java
│   ├── Sandwich.java
│   ├── Drink.java
│   ├── Chips.java
│   ├── Topping.java
│   ├── PremiumTopping.java
│   ├── RegularTopping.java
│   └── Order.java
│
├── data
│   └── ReceiptWriter.java
│
└── ui
    └── UserInterface.java
```

## Class Responsibilities

| Class | Responsibility |
|-------|----------------|
| Product | Defines the methods required by all purchasable products. |
| Sandwich | Manages sandwich customization, toppings, and pricing. |
| Drink | Manages drink sizes, flavors, and pricing. |
| Chips | Manages chip varieties and pricing. |
| Topping | Abstract parent class for sandwich toppings. |
| PremiumTopping | Calculates meat, cheese, and extra portion prices. |
| RegularTopping | Represents toppings that have no additional cost. |
| Order | Manages products, order summaries, and total calculations. |
| ReceiptWriter | Handles saving customer receipts. |
| UserInterface | Manages console menus, user input, and application navigation. |

## Object Oriented Programming Concepts

### Encapsulation

Private fields are used throughout the application to protect object data. Getters and other public methods provide controlled access to that data.

### Inheritance

The `PremiumTopping` and `RegularTopping` classes inherit shared properties and behavior from the abstract `Topping` class.

### Abstraction

The abstract `Topping` class defines common topping properties while allowing its child classes to implement their own pricing calculations.

### Interfaces

The `Product` interface defines the `getPrice()` and `getDescription()` methods that sandwiches, drinks, and chips must implement.

### Polymorphism

The `Order` class stores sandwiches, drinks, and chips in a single `ArrayList<Product>`. Each product calculates its own price using its implementation of the `getPrice()` method.

## Interesting Code
```java
 public boolean hasTopping(String name) {

    for (Topping topping : toppings) {
        if (topping.getName().equalsIgnoreCase(name)) {
            return true;
        }
    }

    return false;
}

public void addTopping(Topping topping) {
if (!hasTopping(topping.getName())) {
toppings.add(topping);
}
```

## Input Validation

The application uses reusable input helper methods to prevent invalid user input and improve the customer experience.

- `promptForString()` validates text input.
- `promptForInt()` ensures the user enters a valid integer.
- `promptForYesNo()` accepts valid Y or N responses.
- `promptForChoice()` restricts selections to the available menu options.
- `hasTopping()` checks whether a topping has already been added to a sandwich.

These methods help prevent invalid selections, duplicate toppings, and unexpected application errors.

## Example Order

```text
12" Sandwich on White - $13.75
  Toasted: Yes
  - Steak: $3.00
  - Provolone: $2.25
  - Lettuce: $0.00
  - Onions: $0.00
  - Mayo: $0.00
  - Mustard: $0.00
  - Vinaigrette (On the Side): $0.00

Medium Root Beer - $2.50

BBQ Chips - $1.50

Order total: $17.75
```

## Screenshots

### Welcome Screen

![Welcome Screen](images/WelcomeScreen.png)

### Home Screen

![Home Screen](images/HomeScreen.png)

### Order Screen

![Order Screen](images/OrderScreen.png)

### Sandwich Customization
![Bread Types](images/BreadTypes.png)


![Sandwich Size](images/SandwichSize.png)


![Meat Types](images/MeatTypes.png)


![Toppings Menu](images/ToppingsMenu.png)

### Checkout Screen

![Checkout Screen](images/CheckoutScreen.png)

### Customer Receipt

![Customer Receipts](images/CustomerReceipts.png)

## Class Diagram

![UpdatedDiagram.png](images/UpdatedDiagram.png)

## Technologies Used

- Java
- IntelliJ IDEA
- Git
- GitHub
- GitHub Projects
- BigDecimal
- ArrayList
- Java File I/O

## How to Run the Application

1. Clone the GitHub repository.
2. Open the project in IntelliJ IDEA.
3. Make sure the appropriate Java Development Kit is configured.
4. Locate the application's main class.
5. Run the application.
6. Follow the console prompts to create and complete an order.

## Challenges and Lessons Learned

Throughout the development of Breadwinner, I learned how to organize a larger Java application using multiple classes, interfaces, and abstract classes.

One of the challenges I encountered was preventing duplicate toppings while still allowing customers to select extra portions. I addressed this by checking whether a topping already exists before adding it to a sandwich.

I also learned how to separate responsibilities between classes, calculate prices accurately using `BigDecimal`, and create reusable methods to improve code readability and reduce repetition.

This project helped strengthen my understanding of object-oriented programming and how its concepts can be applied to a real-world application.

---

**BREADWINNER — Greatness Between Two Slices**
