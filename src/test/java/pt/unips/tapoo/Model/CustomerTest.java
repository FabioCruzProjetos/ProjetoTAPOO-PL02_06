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
    void changeValidKVValue(){

        Customer customer = new Customer(Tension.KV_0_4,10);

        Tension oldKVValue = customer.getKVValue();
        Tension newKVValue = Tension.KV_15;

        assertNotEquals(newKVValue, oldKVValue);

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

        double oldMWValue = customer.getMWValue();
        double newMWValue = 12;

        assertNotEquals(newMWValue, oldMWValue);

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
