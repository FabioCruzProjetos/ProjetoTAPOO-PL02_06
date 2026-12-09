package pt.unips.tapoo.Model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CustomerTest {

    @Test
    void createValidCustomer(){
        Customer customer = new Customer(Tension.KV_0_4,10);

        assertNotNull(customer);
        assertEquals(Tension.KV_0_4,customer.getKVValue());
        assertEquals(10,customer.getMWValue(),0);
    }

    @Test
    void createValidCustomerWithCustomID(){

        int customID = 30;
        Customer customer = new Customer(customID,Tension.KV_0_4,10);
        String finalName = "C" + customID;

        assertNotNull(customer);
        assertEquals(finalName,customer.getName());
        assertEquals(Tension.KV_0_4,customer.getKVValue());
        assertEquals(10,customer.getMWValue(),0);

    }

    @Test
    void createCustomerWithNegativeID(){

        assertThrows(Exception.class, () -> {
            Customer customer = new Customer(-5,Tension.KV_0_4,10);
        },"Should've Throw an Exception");

    }

    @Test
    void createCustomerWithZeroID(){

        assertThrows(IllegalArgumentException.class, () -> {
            Customer customer = new Customer(0,Tension.KV_0_4,10);
        },"Should've Throw an Exception");
    }

    @Test
    void createDifferentCustomersHaveDifferentID(){

        Customer customer1 = new Customer(40,Tension.KV_0_4,10);
        Customer customer2 = new Customer(70,Tension.KV_0_4,10);

        assertNotEquals(customer2.getName(),customer1.getName());

    }

    @Test
    void createCustomerWithNullTension(){

        assertThrows(IllegalArgumentException.class, () -> {
            Customer customer = new Customer(null,10);
        });
    }

    @Test
    void createCustomerWithZeroRequeriedPower(){

        assertThrows(IllegalArgumentException.class, () -> {
            Customer customer = new Customer(Tension.KV_0_4,0);
        });
    }

    @Test
    void createCustomerWithNegativeRequeriedPower(){

        assertThrows(IllegalArgumentException.class, () -> {
            Customer customer = new Customer(Tension.KV_0_4,-12);
        });
    }

    @Test
    void differentCustomersHaveDifferentID(){

        Customer customer1 = new Customer(Tension.KV_0_4,10);
        Customer customer2 = new Customer(Tension.KV_0_4,12);

        assertNotEquals(customer1.getId(),customer2.getId());
    }

    @Test
    void changeValidName(){
        Customer customer = new Customer(46,Tension.KV_0_4,10);

        String newName = "NewName";
        String oldName = customer.getName();

        customer.setName(newName);

        assertNotEquals(newName,oldName);
        assertEquals(newName,customer.getName());
    }

    @Test
    void changeNullName(){

        Customer customer = new Customer(43,Tension.KV_0_4,10);

        String newName = null;
        String oldName = customer.getName();

        assertThrows(IllegalArgumentException.class, () -> {
            customer.setName(newName);
        });

        assertNotEquals(newName,customer.getName());
        assertEquals(oldName,customer.getName());
    }

    @Test
    void changeEmptyName(){

        Customer customer = new Customer(43,Tension.KV_0_4,10);

        String newName = "";
        String oldName = customer.getName();

        assertThrows(IllegalArgumentException.class, () -> {
            customer.setName(newName);
        });

        assertNotEquals(newName,customer.getName());
        assertEquals(oldName,customer.getName());
    }

    @Test
    void changeValidKVValue(){

        Customer customer = new Customer(Tension.KV_0_4,10);

        Tension newKVValue = Tension.KV_15;

        customer.setKVValue(newKVValue);

        assertEquals(newKVValue, customer.getKVValue());
    }

    @Test
    void changeInvalidKVValue(){

        Customer customer = new Customer(Tension.KV_0_4,10);

        Tension oldKVValue = customer.getKVValue();
        Tension newKVValue = null;

        assertThrows(IllegalArgumentException.class, () -> {
            customer.setKVValue(newKVValue);
        });

        assertEquals(oldKVValue, customer.getKVValue());
    }

    @Test
    void changeValidMWValue(){

        Customer customer = new Customer(Tension.KV_0_4,10);

        double newMWValue = 12;

        customer.setMWValue(newMWValue);

        assertEquals(newMWValue, customer.getMWValue());
    }

    @Test
    void changeInvalidMWValue(){

        Customer customer = new Customer(Tension.KV_0_4,10);

        double oldMWValue = customer.getMWValue();
        double newMWValue = -12;
        double newMWValue2 = 0;

        assertNotEquals(newMWValue, oldMWValue);

        assertThrows(IllegalArgumentException.class, () -> {
            customer.setMWValue(newMWValue);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            customer.setMWValue(newMWValue2);
        });

        assertEquals(oldMWValue, customer.getMWValue());

    }

    @Test
    void supportsValidTension(){

        Customer customer = new Customer(Tension.KV_0_4,10);

        assertTrue(customer.supportsTension(Tension.KV_0_4));
        assertFalse(customer.supportsTension(Tension.KV_15));
        assertFalse(customer.supportsTension(Tension.KV_60));

    }

}
