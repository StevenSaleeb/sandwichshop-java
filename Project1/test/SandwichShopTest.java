import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * Program to test SandwichShop methods
 * @author Suzanne Balik
 * @author Michelle Glatz
 * @author Steven Saleeb
 */
public class SandwichShopTest {

    /**
     * Checks if 2:20 is a ValidTime
     */

    @Test
    public void testIsValidTimeAfternoonValid() {

        assertTrue(SandwichShop.isValidTime(2, 20), "SandwichShop.isValidTime(2, 20)");

    }
    /**
     * checks if 7:40 is a ValidTime
     */

    @Test
    public void testIsValidTimeEveningInvalid() {

        assertFalse(SandwichShop.isValidTime(7, 4), "SandwichShop.isValidTime(7, 4)");

    }

    /**
     * Checks border time if it is valid
     */
    
    @Test
    public void testIsValidTimeMorningBorderValid() {
        
    // Replace the below code with an appropriate assert statement 
        assertTrue(SandwichShop.isValidTime(11,0), "SandwichShop.isValidTime(11, 0)");  
        

    }
    

    /**
     * Checks time Morning Border if it is valid
     */

    @Test
    public void testIsValidTimeMorningBorderInvalid() {
        
    // Replace the below code with an appropriate assert statement 
        assertFalse(SandwichShop.isValidTime(10,59), "SandwichShop.isValidTime(10, 59)");
        

    }

    /**
     * check if minutes are negative then it should be invalid
     */

    @Test
    public void testIsValidTimeNegativeMinute() {
        
    // Replace the below code with an appropriate assert statement 
        assertFalse(SandwichShop.isValidTime(4,-1), "SandwichShop.isValidTime(4, -1)");
    }    
    

    /**
     * check if the date is valid for october
     */

    @Test
    public void testIsValidDateOctoberValid() {

        assertTrue(SandwichShop.isValidDate(10, 20), "SandwichShop.isValidDate(10, 20)");

    }

    /**
     * checks the date for december 4th
     */

    @Test
    public void testIsValidDateDecember() {

        assertTrue(SandwichShop.isValidDate(12, 4), "SandwichShop.isValidDate(12, 4)");

    }

    /**
     * checks the date for October that is invalid
     */

    @Test
    public void testIsValidDateOctoberInvalid() {
            
    // Replace the below code with an appropriate assert statement 
        assertFalse(SandwichShop.isValidDate(10, 13), "SandwichShop.isValidDate(10, 13)");
    }

    /**
     * checks the date for december Border is valid
     */

    @Test
    public void testIsValidDateDecemberBorderValid() {
        
    // Replace the below code with an appropriate assert statement 
        assertTrue(SandwichShop.isValidDate(12, 31), "SandwichShop.isValidDate(12, 31)");

    }

    /**
     * checks the date for November that is invalid
     */

    @Test
    public void testIsValidDateNovemberInvalidDay() {
        
    // Replace the below code with an appropriate assert statement 
        assertFalse(SandwichShop.isValidDate(11, 31), "SandwichShop.isValidDate(11, 31)");

    }    

    /**
     * checks the date for december 5th is valid
     */

    @Test
    public void testIsWeekdayDecemberThursday() {

        assertTrue(SandwichShop.isWeekday(12, 5), "SandwichShop.isWeekday(12, 5)");

    }

    /**
     * checks the date if October 26th is valid
     */

    @Test
    public void testIsWeekdayOctoberSaturday() {

        assertFalse(SandwichShop.isWeekday(10, 26), "SandwichShop.isWeekday(10, 26)");

    }

    /**
     * checks if it friday is a weekday or a weekend in November
     */

    @Test
    public void testIsWeekdayNovemberFriday() {
            
    // Replace the below code with an appropriate assert statement 
        assertFalse(SandwichShop.isWeekday(11, 15), "SandwichShop.isWeekday(11, 15)");

    }

    /**
     * checks if it Monday is a weekday in November
     */

    @Test
    public void testIsWeekdayNovemberMonday() {
        
    // Replace the below code with an appropriate assert statement 
        assertTrue(SandwichShop.isWeekday(11, 11), "SandwichShop.isWeekday(11, 11)");

    }

    /**
     * checks if sunday is a weekdend in November
     */

    @Test
    public void testIsWeekdayDecemberSundayValid() {
        
        assertFalse(SandwichShop.isWeekday(12, 8), "SandwichShop.isWeekday(12, 8)"); 

    }    

    /**
     * Calculate the order cost for one chicken
     */

    @Test
    public void testGetOrderCostOneChicken() {
        assertEquals(525, SandwichShop.getOrderCost(1, 0, 0, 0, 0, 0),
                     "SandwichShop.getOrderCost(1, 0, 0, 0, 0, 0)");

    }

    /**
     * Calculate the order cost for two burgers
     */

    @Test
    public void testGetOrderCostTwoBurgers() {
            
        assertEquals(1100, SandwichShop.getOrderCost(0, 2, 0, 0, 0, 0),
            "SandwichShop.getOrderCost(0, 2, 0, 0, 0, 0)");

    }

    /**
     * Calculate the order cost for one veggie water
     */

    @Test
    public void testGetOrderCostOneVeggieOneWater() {
        
    // Replace the below code with an appropriate assert statement 
        assertEquals(495, SandwichShop.getOrderCost(0, 0, 1, 0, 0, 0),
            "SandwichShop.getOrderCost(0, 0, 1, 0, 0, 0)"); 

    }

    /**
     * Calculate the order cost for three coffees
     */

    @Test
    public void testGetOrderCostThreeCoffees() {
        
    // Replace the below code with an appropriate assert statement 
        assertEquals(585, SandwichShop.getOrderCost(0, 0, 0, 0, 3, 0),
            "SandwichShop.getOrderCost(0, 0, 0, 0, 3, 0)"); 

    }    

    /**
     * Calculate the order cost for one shake
     */

    @Test
    public void testGetOrderCostOneShake() {
            
    // Replace the below code with an appropriate assert statement 
        assertEquals(355, SandwichShop.getOrderCost(0, 0, 0, 0, 0, 1),
                "SandwichShop.getOrderCost(0, 0, 0, 0, 0, 1)");
    }

    /**
     * Calculate the order cost for nothing
     */

    @Test
    public void testGetOrderCostNothing() {
        
    // Replace the below code with an appropriate assert statement 
        assertEquals(0, SandwichShop.getOrderCost(0, 0, 0, 0, 0, 0),
            "SandwichShop.getOrderCost(0, 0, 0, 0, 0, 0)");
    }

    /**
     * Calculate the order cost for one of everything
     */

    @Test
    public void testGetOrderCostOneOfEverything() {
        
        assertEquals(2270, SandwichShop.getOrderCost(1, 1, 1, 1, 1, 1),
            "SandwichShop.getOrderCost(1, 1, 1, 1, 1, 1)"); 

    }    

    /**
     * test the pickup time of weekday evening
     */

    @Test
    public void testGetPickupTimeWeekdayEvening() {
        assertEquals("6:25", SandwichShop.getPickupTime(10, 23, 6, 5),
                     "SandwichShop.getDeliveryTime(10, 23, 6, 5)");

    }

    /**
     * test the pickup time of weekday for last order time 
     */

    @Test
    public void testGetPickupTimeWeekdayLatestOrderTime() {
            
    // Replace the below code with an appropriate assert statement 
        assertEquals("7:19", SandwichShop.getPickupTime(11, 12, 6, 59),
                "SandwichShop.getDeliveryTime(11, 12, 6, 59)"); 

    }

    /**
     * test the pickup time of weekend for 12:30 order time 
     */

    @Test
    public void testGetPickupTimeWeekendTwelveThirtyOrderTime() {
        
    // Replace the below code with an appropriate assert statement 
        assertEquals("1:00", SandwichShop.getPickupTime(10, 19, 12, 30),
            "SandwichShop.getDeliveryTime(10, 19, 12, 30)"); 

    }

    /**
     * test the pickup time of weekend for morning order time 
     */

    @Test
    public void testGetPickupTimeWeekendMorning() {
        
    // Replace the below code with an appropriate assert statement 
        assertEquals("11:50", SandwichShop.getPickupTime(11, 9, 11, 20),
            "SandwichShop.getDeliveryTime(11, 9, 11, 20)"); 

    }    

    /**
     * test the pickup time of weekday for 2:52 order time 
     */


    @Test
    public void testGetPickupTimeWeekdayTwoFiftyTwoOrderTime() {
            
    // Replace the below code with an appropriate assert statement 
        assertEquals("3:12", SandwichShop.getPickupTime(12, 10, 2, 52),
            "SandwichShop.getDeliveryTime(12, 10, 2, 52)"); 
    }

    /**
     * test the pickup time of weekend for 6:30 order time 
     */

    @Test
    public void testGetPickupTimeWeekendSixThirtyOrderTime() {
        
        assertEquals("7:00", SandwichShop.getPickupTime(12, 21, 6, 30),
            "SandwichShop.getDeliveryTime(12, 21, 6, 30)"); 
    }


    /**
     * Test the SandwichShop methods with invalid values
     */
    
    @Test
    public void testInvalidMethods() {

        // Invalid test cases are provided for you below - You do NOT
        // need to add additional invalid tests. Just make sure these
        // pass!

        Exception exception = assertThrows(IllegalArgumentException.class,
            () -> SandwichShop.isWeekday(2, 27),
                                 "SandwichShop.isWeekday(2, 27)");
        assertEquals("Invalid date", exception.getMessage(),
                     "Testing SandwichShop.isWeekday(2, 27) - " +
                     "exception message");
        exception = assertThrows(IllegalArgumentException.class,
            () -> SandwichShop.getOrderCost(-1, 2, 3, 4, 0, 1),
                                           "SandwichShop.getOrderCost(-1, 2, 3, 4, 0, 1)");
        assertEquals("Invalid amount", exception.getMessage(),
                     "Testing SandwichShop.getOrderCost(-1, 2, 3, 4, 0, 1) - exception message");


        exception = assertThrows(IllegalArgumentException.class,
            () -> SandwichShop.getOrderCost(2, -2, 3, 4, 0, 1),
                                 "SandwichShop.getOrderCost(2, -2, 3, 4, 0, 1)");
        assertEquals("Invalid amount", exception.getMessage(),
                     "Testing SandwichShop.getOrderCost(2, -2, 3, 4, 0, 1) - exception message");


        exception = assertThrows(IllegalArgumentException.class,
            () -> SandwichShop.getOrderCost(0, 2, -3, 4, 0, 1),
                                 "SandwichShop.getOrderCost(0, 2, -3, 4, 0, 1)");
        assertEquals("Invalid amount", exception.getMessage(),
                     "Testing SandwichShop.getOrderCost(0, 2, -3, 4, 0, 1) - exception message");


        exception = assertThrows(IllegalArgumentException.class,
            () -> SandwichShop.getOrderCost(1, 2, 3, -3, 0, 1),
                                 "SandwichShop.getOrderCost(1, 2, 3, -3, 0, 1)");
        assertEquals("Invalid amount", exception.getMessage(),
                     "Testing SandwichShop.getOrderCost(1, 2, 3, -3, 0, 1) - " +
                     "exception message");


        exception = assertThrows(IllegalArgumentException.class,
            () -> SandwichShop.getOrderCost(1, 2, 3, 4, -1, 1),
                                 "SandwichShop.getOrderCost(1, 2, 3, 4, -1, 1)");
        assertEquals("Invalid amount", exception.getMessage(),
                     "Testing SandwichShop.getOrderCost(1, 2, 3, 4, -1, 1) - " +
                     "exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> SandwichShop.getOrderCost(1, 2, 3, 4, 1, -3),
                                 "SandwichShop.getOrderCost(1, 2, 3, 4, 1, -3)");
        assertEquals("Invalid amount", exception.getMessage(),
                     "Testing SandwichShop.getOrderCost(1, 2, 3, 4, 1, -3) - " +
                     "exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> SandwichShop.getPickupTime(1, 15, 3, 20),
                                 "SandwichShop.getPickupTime(1, 15, 3, 20)");
        assertEquals("Invalid date", exception.getMessage(),
                     "Testing SandwichShop.getPickupTime(1, 15, 3, 20) - " +
                     "exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> SandwichShop.getPickupTime(11, 10, 8, 30),
                                 "SandwichShop.getPickupTime(11, 10, 8, 30)");
        assertEquals("Invalid time", exception.getMessage(),
                     "Testing SandwichShop.getPickupTime(11, 10, 8, 30) - " +
                     "exception message");


    }
}