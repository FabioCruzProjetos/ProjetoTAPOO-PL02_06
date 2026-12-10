package pt.unips.tapoo.Model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CustomerTest {

    // Cria um consumidor com valores válidos e confirma que guarda a tensão e a potência
    @Test
    void createValidCustomer(){
        Customer customer = new Customer(Tension.KV_0_4,10);

        assertNotNull(customer);
        assertEquals(Tension.KV_0_4,customer.getKVValue());
        assertEquals(10,customer.getMWValue(),0);
    }

    // Cria um consumidor com o id 30 e confirma que o nome fica "C30"
    @Test
    void createValidCustomerWithCustomID(){

        int customID = 30;
        Customer customer = new Customer(customID,Tension.KV_0_4,10);
        String finalName = "C" + customID;

        assertNotNull(customer);
        assertEquals(finalName,customer.getName());
        assertEquals(customID,customer.getId());
        assertEquals(Tension.KV_0_4,customer.getKVValue());
        assertEquals(10,customer.getMWValue(),0);

    }

    @Test
    void defaultCustomerHaveCorrectName(){

        Customer customer = new Customer(Tension.KV_0_4,10);

        assertEquals('C', customer.getName().charAt(0));

    }

    @Test
    void customCustomerHaveCorrectName(){

        int customID = 20;
        Customer customer = new Customer(customID,Tension.KV_0_4,10);

        assertEquals("C" + customID, customer.getName());

    }

    // Um id negativo tem de lançar exceção
    @Test
    void createCustomerWithNegativeID(){

        assertThrows(IllegalArgumentException.class, () -> new Customer(-5,Tension.KV_0_4,10),"Should've Throw an Exception");

    }

    // O id 0 também não é válido e tem de lançar exceção
    @Test
    void createCustomerWithZeroID(){

        assertThrows(IllegalArgumentException.class, () -> new Customer(0,Tension.KV_0_4,10),"Should've Throw an Exception");
    }

    @Test
    void createCustomerWithCustomIDAndNullTension(){

        assertThrows(IllegalArgumentException.class, () -> new Customer(12,null,10),"Should've Throw an Exception");

    }

    @Test
    void createCustomerWithCustomIDAndZeroMWValue(){

        assertThrows(IllegalArgumentException.class, () -> new Customer(12,Tension.KV_0_4,0),"Should've Throw an Exception");

    }

    @Test
    void createCustomerWithCustomIDAndNegativeMWValue(){

        assertThrows(IllegalArgumentException.class, () -> new Customer(12,Tension.KV_0_4,-12),"Should've Throw an Exception");

    }

    @Test
    void createCustomCustomerAndDefaultCustomerHaveSuccessiveIDs(){

        Customer customer1 = new Customer(90,Tension.KV_0_4,10);
        Customer customer2 = new Customer(Tension.KV_0_4,10);

        assertEquals(customer1.getId() + 1, customer2.getId());

    }

    @Test
    void createDefaultCustomersHaveSuccessiveIDs(){

        Customer customer1 = new Customer(Tension.KV_0_4,10);
        Customer customer2 = new Customer(Tension.KV_0_4,10);

        assertEquals(customer1.getId() + 1, customer2.getId());
    }

    @Test
    void createLowerCustomIDDoesNotDecreaseCounter()
    {
        Customer customer1 = new Customer(Tension.KV_0_4, 10);

        int higherId = customer1.getId() + 10;
        int lowerId = customer1.getId() + 5;

        Customer customer2 = new Customer(
                higherId, Tension.KV_0_4, 10
        );

        Customer customer3 = new Customer(
                lowerId, Tension.KV_0_4, 10
        );

        Customer customer4 = new Customer(Tension.KV_0_4, 10);

        assertEquals(customer4.getId(), customer2.getId() + 1);
        assertTrue(customer4.getId() > customer3.getId());
    }

    // Criar um consumidor sem tensão tem de lançar exceção
    @Test
    void createCustomerWithNullTension(){

        assertThrows(IllegalArgumentException.class, () -> new Customer(null,10));
    }

    // A potência tem de ser maior que 0, por isso 0 lança exceção
    @Test
    void createCustomerWithZeroRequeriedPower(){

        assertThrows(IllegalArgumentException.class, () -> new Customer(Tension.KV_0_4,0));
    }

    // Uma potência negativa tem de lançar exceção
    @Test
    void createCustomerWithNegativeRequeriedPower(){

        assertThrows(IllegalArgumentException.class, () -> new Customer(Tension.KV_0_4,-12));
    }

    // Dois consumidores criados com id automático recebem ids diferentes
    @Test
    void differentCustomersHaveDifferentID(){

        Customer customer1 = new Customer(Tension.KV_0_4,10);
        Customer customer2 = new Customer(Tension.KV_0_4,12);

        assertNotEquals(customer1.getId(),customer2.getId());
    }

    // Muda o nome para um valor válido e confirma a alteração
    @Test
    void changeValidName(){
        Customer customer = new Customer(46,Tension.KV_0_4,10);

        String newName = "NewName";
        String oldName = customer.getName();

        customer.setName(newName);

        assertNotEquals(newName,oldName);
        assertEquals(newName,customer.getName());
    }

    // Um nome nulo lança exceção e o nome antigo mantém-se
    @Test
    void changeNullName(){

        Customer customer = new Customer(80,Tension.KV_0_4,10);

        String oldName = customer.getName();

        assertThrows(IllegalArgumentException.class, () -> customer.setName(null));

        assertNotEquals(null,customer.getName());
        assertEquals(oldName,customer.getName());
    }

    // Um nome vazio lança exceção e o nome antigo mantém-se
    @Test
    void changeEmptyName(){

        Customer customer = new Customer(43,Tension.KV_0_4,10);

        String newName = "";
        String oldName = customer.getName();

        assertThrows(IllegalArgumentException.class, () -> customer.setName(newName));

        assertNotEquals(newName,customer.getName());
        assertEquals(oldName,customer.getName());
    }

    @Test
    void changeNameDontChangeTheID(){

        Customer customer = new Customer(Tension.KV_0_4, 30);

        int idBefore = customer.getId();
        String nameBefore = customer.getName();

        String newName = "New Name";
        customer.setName(newName);

        int idAfter = customer.getId();
        String nameAfter = customer.getName();

        assertEquals(idAfter, idBefore);
        assertNotEquals(nameAfter,nameBefore);
        assertEquals(newName, customer.getName());
    }

    // Muda a tensão de ligação e confirma o novo valor
    @Test
    void changeValidKVValue(){

        Customer customer = new Customer(Tension.KV_0_4,10);

        Tension newKVValue = Tension.KV_15;

        customer.setKVValue(newKVValue);

        assertEquals(newKVValue, customer.getKVValue());
    }

    // Uma tensão nula lança exceção e a tensão antiga mantém-se
    @Test
    void changeInvalidKVValue(){

        Customer customer = new Customer(Tension.KV_0_4,10);

        Tension oldKVValue = customer.getKVValue();


        assertThrows(IllegalArgumentException.class, () -> customer.setKVValue(null));

        assertEquals(oldKVValue, customer.getKVValue());
    }

    // Muda a potência para um valor válido e confirma o novo valor
    @Test
    void changeValidMWValue(){

        Customer customer = new Customer(Tension.KV_0_4,10);

        double newMWValue = 12;

        customer.setMWValue(newMWValue);

        assertEquals(newMWValue, customer.getMWValue());
    }

    // Potências negativas ou 0 lançam exceção e a potência antiga mantém-se
    @Test
    void changeInvalidMWValue(){

        Customer customer = new Customer(Tension.KV_0_4,10);

        double oldMWValue = customer.getMWValue();
        double newMWValue = -12;
        double newMWValue2 = 0;

        assertNotEquals(newMWValue, oldMWValue);

        assertThrows(IllegalArgumentException.class, () -> customer.setMWValue(newMWValue));

        assertThrows(IllegalArgumentException.class, () -> customer.setMWValue(newMWValue2));

        assertEquals(oldMWValue, customer.getMWValue());

    }

    // Um consumidor de 0,4 kV aceita 0,4 kV e recusa 15 kV e 60 kV
    @Test
    void supportsValidTension(){

        Customer customer = new Customer(Tension.KV_0_4,10);

        assertTrue(customer.supportsTension(Tension.KV_0_4));
        assertFalse(customer.supportsTension(Tension.KV_15));
        assertFalse(customer.supportsTension(Tension.KV_60));
        assertFalse(customer.supportsTension(null));

    }

    @Test
    void supportsTensionAfterChange(){

        Customer customer = new Customer(Tension.KV_0_4,10);

        assertTrue(customer.supportsTension(Tension.KV_0_4));
        assertFalse(customer.supportsTension(Tension.KV_15));
        assertFalse(customer.supportsTension(Tension.KV_60));
        assertFalse(customer.supportsTension(null));

        customer.setKVValue(Tension.KV_60);

        assertFalse(customer.supportsTension(Tension.KV_0_4));
        assertFalse(customer.supportsTension(Tension.KV_15));
        assertTrue(customer.supportsTension(Tension.KV_60));
        assertFalse(customer.supportsTension(null));
    }


}
