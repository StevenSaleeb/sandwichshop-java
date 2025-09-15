import java.util.Scanner;

/**
 * a program for a SandwichShop that offers three speciality sandwiches and three drinks 
 * it will calculate the cost of the order and the pickup time.
 * 
 * @author Steven Saleeb
 */


public class SandwichShop {
     /** max number of minutes, can not have minutes above 59 */
    public static final int MIN_MAX = 59;

    /** the hour when the shop opens */
    public static final int OPENING_HOUR = 11;

    /** afternoon hour */
    public static final int AFTERNOON = 12;

    /** max number number can be input for the hour */
    public static final int HOUR_MAX = 6;

    /** The first day the shop will open on october 15 */
    public static final int OPENING_DAY = 15;

    /** The max numbers of days a month can have */
    public static final int MAX_DAYS_IN_MONTH = 31;

    /** The month of November */
    public static final int NOVEMBER = 11;

    /** The max numbers of days the month of november can have */
    public static final int MAX_DAYS_IN_NOVEMBER = 30;

    /** The month of December */
    public static final int DECEMBER = 12;

    /** The price of the chicken */
    public static final int CHICKEN_PRICE = 525;

    /** The price of the Burger Bonanza */
    public static final int BURGER_PRICE = 550;

    /** The price of the Veggie Delite */
    public static final int VEGGIE_PRICE = 495;

    /** The price of the Water */
    public static final int WATER_PRICE = 150;

    /** The price of the Coffee */
    public static final int COFFEE_PRICE = 195;

    /** The price of the Chocolate Shake */
    public static final int SHAKE_PRICE = 355;

    /** The number of minutes in one hour */
    public static final int MIN_IN_HOUR = 60;

    /** The number of minutes that will be added to estimate the pickup time on weekdays */
    public static final int MIN_IN_WEEKDAY = 20;

    /** The number of minutes that will be added to estimate the pickup time on weekends */
    public static final int MIN_IN_WEEKEND = 30;

    /** We calculate if it is a weekday or a weekend based on this year */
    public static final int YEAR = 2024;

    /** Zeller’s Algorithm number fourteen */
    public static final int ZELLER_FOURTEEN = 14;

    /** Zeller’s Algorithm number twelve */
    public static final int ZELLER_TWELVE = 12;
    
     /** Zeller’s Algorithm number four */
    public static final int ZELLER_FOUR = 4;

    /** Zeller’s Algorithm number one hundred */
    public static final int ZELLER_ONE_HUNDRED = 100;

    /** Zeller’s Algorithm number four hundred */
    public static final int ZELLER_FOUR_HUNDRED = 400;

    /** Zeller’s Algorithm number thirty one */
    public static final int ZELLER_THIRTY_ONE = 31;

    /** Zeller’s Algorithm number seven */
    public static final int ZELLER_SEVEN = 7;

    /** Zeller’s Algorithm number two */
    public static final int ZELLER_TWO = 2;

    /** Zeller’s Algorithm number two */
    public static final int THURSDAY = 4;

    /**
     * using the main method to start the program and test methods inside the SandwichShop system.
     * @param args line arguments
     */

    public static void main(String[]args) {

        Scanner in = new Scanner(System.in);

        System.out.println("                 Welcome to the Wolfpack Sandwich Shop!");
        System.out.print("Orders must be placed between 11:00 AM and 6:59 PM ");
        System.out.println("on Oct 15 - Dec 31. ");
        System.out.print("When prompted, please enter the time and date. ");
        System.out.println("You will then be asked to");
        System.out.print("enter the number of each sandwich/beverage ");
        System.out.println("you would like to purchase -");
        System.out.print("Chicken Supreme, Burger Bonanza, Veggie Delite, ");
        System.out.println("Water, Coffee, Chocolate");
        System.out.print("Shake. Your order cost and estimated pickup time ");
        System.out.println("will then be output.");
        System.out.println();

        System.out.print("Please enter time (hour min, e.g. 4 59): ");
        
        int hour = in.nextInt();
        int min = in.nextInt();
        
        if (isValidTime(hour,min)){
            System.out.print("Please enter date (month day, e.g. 12 15): ");
            int month = in.nextInt();
            int day = in.nextInt();
            if (isValidDate(month,day)){
                System.out.println(" ");
                System.out.print("Please enter the number of each ");
                System.out.println("sandwich/beverage that you would like to purchase:");
                System.out.print("Chicken Supreme: ");
                int chicken = in.nextInt();
    
                if (chicken < 0){
                    System.out.print("Invalid amount");
                    in.close();
                    return;
                }
                System.out.print("Burger Bonanza: ");
                int burger = in.nextInt();
                if (burger < 0) {
                    System.out.print("Invalid amount");
                    in.close();
                    return;
                }
                System.out.print("Veggie Delite: ");
                int veggie = in.nextInt();
                if (veggie < 0) {
                    System.out.print("Invalid amount");
                    in.close();
                    return;
                }
                System.out.print("Water: ");
                int water = in.nextInt();
                if (water < 0) {
                    System.out.print("Invalid amount");
                    in.close();
                    return;
                }
                System.out.print("Coffee: ");
                int coffee = in.nextInt();
                if (coffee < 0) {
                    System.out.print("Invalid amount");
                    in.close();
                    return;
                }
                System.out.print("Chocolate Shake: ");
                int shake = in.nextInt();
                if (shake < 0){
                    System.out.print("Invalid amount");
                    in.close();
                    return;
                } 
        
                if (getOrderCost(chicken,burger,veggie,water,coffee,shake) == 0) {
                    System.out.printf("Cost of Order: $%.2f",
                        (getOrderCost(chicken,burger,veggie,water,coffee,shake) / 100.0));
                    in.close();
                    return;
                    
                } else {
                    System.out.printf("Cost of Order: $%.2f",
                        (getOrderCost(chicken,burger,veggie,water,coffee,shake) / 100.0));
                }
                
                
                System.out.println("");
                System.out.printf("Estimated Pickup Time: " + getPickupTime(month,day,hour,min));

                
            } else {
                System.out.print("Invalid Date");
            }
        } else {
            System.out.print("Invalid time");
        } 
        

        in.close();

        

        


        
        
    } 
/**
 * Returns true, if hour is a value ranging from 11 to 12 or 1 to 6 and min is a value from 0 to 59
 * the hour represents 11 AM, 12 NOON, or 1 - 6 PM.
 * 
 * @param hour check
 * @param min check
 * @return true if the time is valid otherwise it returns false
 */

    public static boolean isValidTime(int hour, int min) {
        
        if ((min < 0) || (min > MIN_MAX)) {
            return false;
        } 
        
        if ((hour == OPENING_HOUR) || 
            (hour == AFTERNOON) || ((hour >= 1 && 
            hour <= HOUR_MAX))) {
            return true;
                
        }
        return false;
    }
            
                
            
            
            

        
        
        
    
/**
 * 
 * Returns true, if the month and day represent a date that is between October 15 
 * and December 31, inclusive.
 * Return false if the input of the month of november was more than 30
 * 
 * @param month check
 * @param day check
 * @return false if the date is invalid otherwise it returns false
 */



    public static boolean isValidDate(int month, int day) {
        if ((month == 10) && (day < OPENING_DAY) || (day > MAX_DAYS_IN_MONTH)) {
            return false;
        }
        if ((day <= 0) || (day > MAX_DAYS_IN_MONTH)) {
            return false;
        }
        if ((month == NOVEMBER) && (day > MAX_DAYS_IN_NOVEMBER)) {
            return false;
        }
        if ((month >= 10) && (month <= DECEMBER)) {
            return true;
        }
        return false;
    }

/**
 * Returns true, if the date falls on Monday - Thursday in 2024
 * Returns false, otherwise 
 * This method uses Zeller's Algorithm to determine if it is a weekday or a weekend.
 * Throws an IllegalArgumentException with the message, "Invalid date",
 * if the month and day do not represent a date that is between October 15
 * and December 31, inclusive.
 * 
 * @param month check if it is a weekday
 * @param day check if it is a weekday
 * @return true if it is a weekday
 * @throws IllegalArgumentException if it is an invalid date
 */
    public static boolean isWeekday(int month, int day) {
        if (!isValidDate(month,day) ){
            throw new IllegalArgumentException("Invalid date");
        }
        int w = YEAR - (ZELLER_FOURTEEN - month) / ZELLER_TWELVE;
        int x = w + w / ZELLER_FOUR - w / ZELLER_ONE_HUNDRED + w / ZELLER_FOUR_HUNDRED;
        int z = month + ZELLER_TWELVE * ((ZELLER_FOURTEEN - month) / ZELLER_TWELVE) - 2;
        int dayOfWeek = (day + x + (ZELLER_THIRTY_ONE * z) / ZELLER_TWELVE) % ZELLER_SEVEN;
        if ((dayOfWeek == 1) || (dayOfWeek == 2) || (dayOfWeek == 3) || (dayOfWeek == THURSDAY)){
            return true;
        } 
        return false;
        


    }


/**
 * Returns the cost of the order for the given number of each item, as specified above,
 * as an integer number of cents
 * Throws an IllegalArgumentException with the message, "Invalid amount", if any parameter
 * value is negative
 * 
 * 
 * @param chicken number check
 * @param burger number check
 * @param veggie number check
 * @param water number check
 * @param coffee number check
 * @param shake number check
 * @return orderCost
 * @throws IllegalArgumentException if it is an invalid amount
 */

    public static int 
        getOrderCost(int chicken, int burger, int veggie, int water, int coffee, int shake) {
            // chekc if any of these are negative - throw exception
        if ((chicken < 0) || (burger < 0) 
                || (veggie < 0) || (water < 0) ||
             (coffee < 0) || (shake < 0)) {
            throw new IllegalArgumentException("Invalid amount");
        }
        int chickenPrice = CHICKEN_PRICE * chicken;
        int burgerPrice = BURGER_PRICE * burger;
        int veggiePrice = VEGGIE_PRICE * veggie;
        int waterPrice = WATER_PRICE * water;
        int coffeePrice = COFFEE_PRICE * coffee;
        int shakePrice = SHAKE_PRICE * shake;
        int orderCost = (chickenPrice + burgerPrice + 
            veggiePrice + waterPrice + coffeePrice + shakePrice);


        return orderCost;
                             
    }


/**
 * Determines and returns the pickup time as a String in which the hour and minutes are separated
 * by a colon (:), and minute values that are less than 10 are preceded by a 0.
 * For example, "3:05", "12:29", etc.
 * Throws an IllegalArgumentException with the message, "Invalid date", if the date is invalid
 * Throws an IllegalArgumentException with the message, "Invalid time", if the time is invalid
 * 
 * @param month check
 * @param day check
 * @param hour check
 * @param min check
 * @return Pickup Time
 * @throws IllegalArgumentException if it is an invalid date
 * @throws IllegalArgumentException if it is an invalid time
 */

    public static String getPickupTime(int month, int day, int hour, int min) {
        if (!isValidDate(month,day)) {
            throw new IllegalArgumentException("Invalid date");
        }
        if (!isValidTime(hour,min)) {
            throw new IllegalArgumentException("Invalid time");
        }
        if (isWeekday(month,day) == true) {
            int totalMinutes = (hour * MIN_IN_HOUR) + MIN_IN_WEEKDAY + min;
            int hourOnWeekDay = totalMinutes / MIN_IN_HOUR;
            int minOnWeekDay = totalMinutes % MIN_IN_HOUR;
            if (minOnWeekDay > MIN_MAX){
                minOnWeekDay = 0;
                hourOnWeekDay = (totalMinutes % MIN_IN_HOUR) + 1;
            }
            if (hourOnWeekDay > AFTERNOON) {
                hourOnWeekDay = 1;
            }
            return hourOnWeekDay + ":" + String.format("%02d",minOnWeekDay);
        } 
        else if (isWeekday(month,day) == false) {
            int totalMinutes = (hour * MIN_IN_HOUR) + MIN_IN_WEEKEND + min;
            int hourOnWeekend = totalMinutes / MIN_IN_HOUR;
            int minOnWeekend = totalMinutes % MIN_IN_HOUR;
            if (minOnWeekend > MIN_MAX){
                minOnWeekend = 0;
                hourOnWeekend = (totalMinutes % MIN_IN_HOUR) + 1;
            }
            if (hourOnWeekend > AFTERNOON) {
                hourOnWeekend = 1;
            }

            return hourOnWeekend + ":" + String.format("%02d",minOnWeekend);
            
        } else {
            return "Invalid time";

        } 
    }
        
                             
}

    

