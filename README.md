SandwichShop
This is a simple Java console program that takes sandwich and drink orders and tells you the total cost and pickup time.
It was written as a class project to practice Java basics like input validation, arithmetic, and working with dates and times.

What it Does
    Lets the user enter:
        The time of the order (between 11:00 AM and 6:59 PM)
        The date (between October 15 and December 31, 2024)
        Quantities for six menu items
        (Chicken Supreme, Burger Bonanza, Veggie Delite, Water, Coffee, Chocolate Shake)
        Calculates the total cost in dollars and cents.
        Uses Zeller’s algorithm to figure out if the date is a weekday or weekend,
        then adds either 20 (weekday) or 30 (weekend) minutes to estimate the pickup time.