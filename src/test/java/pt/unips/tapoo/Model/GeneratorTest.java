package pt.unips.tapoo.Model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GeneratorTest {

    // Cria um gerador com valores válidos e confirma que guarda a tensão e a potência
    @Test
    void createValidGenerator(){

        Generator generator = new Generator(Tension.KV_0_4,10);

        assertNotNull(generator);
        assertEquals(Tension.KV_0_4,generator.getKVValue());
        assertEquals(10,generator.getMWValue(),0);
    }

    // Cria um gerador com o id 30 e confirma que o nome fica "G30"
    @Test
    void createValidGeneratorWithCustomID(){

        int customID = 30;
        Generator generator = new Generator(customID,Tension.KV_0_4,10);
        String finalName = "G" + customID;

        assertNotNull(generator);
        assertEquals(finalName,generator.getName());
        assertEquals(customID,generator.getId());
        assertEquals(Tension.KV_0_4,generator.getKVValue());
        assertEquals(10,generator.getMWValue(),0);

    }

    @Test
    void defaultGeneratorHaveCorrectName(){

        Generator generator = new Generator(Tension.KV_0_4,10);

        assertEquals('G', generator.getName().charAt(0));

    }

    @Test
    void customGeneratorHaveCorrectName(){

        int customID = 20;
        Generator generator = new Generator(customID,Tension.KV_0_4,10);

        assertEquals("G" + customID, generator.getName());

    }

    // Um id negativo tem de lançar exceção
    @Test
    void createGeneratorWithNegativeID(){

        assertThrows(IllegalArgumentException.class,
                () -> new Generator(-5,Tension.KV_0_4,10),
                "Should've Throw an Exception");

    }

    // O id 0 também não é válido e tem de lançar exceção
    @Test
    void createGeneratorWithZeroID(){

        assertThrows(IllegalArgumentException.class,
                () -> new Generator(0,Tension.KV_0_4,10),
                "Should've Throw an Exception");

    }

    @Test
    void createGeneratorWithCustomIDAndNullTension(){

        assertThrows(IllegalArgumentException.class,
                () -> new Generator(12,null,10),
                "Should've Throw an Exception");

    }

    @Test
    void createGeneratorWithCustomIDAndZeroMWValue(){

        assertThrows(IllegalArgumentException.class,
                () -> new Generator(12,Tension.KV_0_4,0),
                "Should've Throw an Exception");

    }

    @Test
    void createGeneratorWithCustomIDAndNegativeMWValue(){

        assertThrows(IllegalArgumentException.class,
                () -> new Generator(12,Tension.KV_0_4,-12),
                "Should've Throw an Exception");

    }

    @Test
    void createCustomGeneratorAndDefaultGeneratorHaveSuccessiveIDs(){

        Generator generator1 = new Generator(90,Tension.KV_0_4,10);
        Generator generator2 = new Generator(Tension.KV_0_4,10);

        assertEquals(generator1.getId() + 1, generator2.getId());

    }

    @Test
    void createDefaultGeneratorsHaveSuccessiveIDs(){

        Generator generator1 = new Generator(Tension.KV_0_4,10);
        Generator generator2 = new Generator(Tension.KV_0_4,10);

        assertEquals(generator1.getId() + 1, generator2.getId());

    }

    @Test
    void createLowerCustomIDDoesNotDecreaseCounter()
    {
        Generator generator1 = new Generator(Tension.KV_0_4,10);

        int higherId = generator1.getId() + 10;
        int lowerId = generator1.getId() + 5;

        Generator generator2 = new Generator(
                higherId, Tension.KV_0_4, 10
        );

        Generator generator3 = new Generator(
                lowerId, Tension.KV_0_4, 10
        );

        Generator generator4 = new Generator(Tension.KV_0_4,10);

        assertEquals(generator4.getId(), generator2.getId() + 1);
        assertTrue(generator4.getId() > generator3.getId());
    }

    // Criar um gerador sem tensão tem de lançar exceção
    @Test
    void createGeneratorWithNullTension(){

        assertThrows(IllegalArgumentException.class,
                () -> new Generator(null,10));

    }

    // A potência tem de ser maior que 0, por isso 0 lança exceção
    @Test
    void createGeneratorWithZeroRequeriedPower(){

        assertThrows(IllegalArgumentException.class,
                () -> new Generator(Tension.KV_0_4,0));

    }

    // Uma potência negativa tem de lançar exceção
    @Test
    void createGeneratorWithNegativeRequeriedPower(){

        assertThrows(IllegalArgumentException.class,
                () -> new Generator(Tension.KV_0_4,-12));

    }

    // Dois geradores criados com id automático recebem ids diferentes
    @Test
    void differentGeneratorsHaveDifferentID(){

        Generator generator1 = new Generator(Tension.KV_0_4,10);
        Generator generator2 = new Generator(Tension.KV_0_4,12);

        assertNotEquals(generator1.getId(),generator2.getId());

    }

    // Muda o nome para um valor válido e confirma a alteração
    @Test
    void changeValidName(){

        Generator generator = new Generator(46,Tension.KV_0_4,10);

        String newName = "NewName";
        String oldName = generator.getName();

        generator.setName(newName);

        assertNotEquals(newName,oldName);
        assertEquals(newName,generator.getName());
    }

    // Um nome nulo lança exceção e o nome antigo mantém-se
    @Test
    void changeNullName(){

        Generator generator = new Generator(80,Tension.KV_0_4,10);

        String oldName = generator.getName();

        assertThrows(IllegalArgumentException.class,
                () -> generator.setName(null));

        assertNotEquals(null,generator.getName());
        assertEquals(oldName,generator.getName());
    }

    // Um nome vazio lança exceção e o nome antigo mantém-se
    @Test
    void changeEmptyName(){

        Generator generator = new Generator(43,Tension.KV_0_4,10);

        String newName = "";
        String oldName = generator.getName();

        assertThrows(IllegalArgumentException.class,
                () -> generator.setName(newName));

        assertNotEquals(newName,generator.getName());
        assertEquals(oldName,generator.getName());
    }

    @Test
    void changeNameDontChangeTheID(){

        Generator generator = new Generator(Tension.KV_0_4,30);

        int idBefore = generator.getId();
        String nameBefore = generator.getName();

        String newName = "New Name";
        generator.setName(newName);

        int idAfter = generator.getId();
        String nameAfter = generator.getName();

        assertEquals(idAfter,idBefore);
        assertNotEquals(nameAfter,nameBefore);
        assertEquals(newName,generator.getName());
    }

    // Muda a tensão de ligação e confirma o novo valor
    @Test
    void changeValidKVValue(){

        Generator generator = new Generator(Tension.KV_0_4,10);

        Tension newKVValue = Tension.KV_15;

        generator.setKvConnectTension(newKVValue);

        assertEquals(newKVValue,generator.getKVValue());
    }

    // Uma tensão nula lança exceção e a tensão antiga mantém-se
    @Test
    void changeInvalidKVValue(){

        Generator generator = new Generator(Tension.KV_0_4,10);
        Tension oldKVValue = generator.getKVValue();

        assertThrows(IllegalArgumentException.class,
                () -> generator.setKvConnectTension(null));

        assertEquals(oldKVValue,generator.getKVValue());
    }

    // Muda a potência para um valor válido e confirma o novo valor
    @Test
    void changeValidMWValue(){

        Generator generator = new Generator(Tension.KV_0_4,10);

        double newMWValue = 12;

        generator.setMwMaxProduction(newMWValue);

        assertEquals(newMWValue,generator.getMWValue());
    }

    // Potências negativas ou 0 lançam exceção e a potência antiga mantém-se
    @Test
    void changeInvalidMWValue(){

        Generator generator = new Generator(Tension.KV_0_4,10);

        double oldMWValue = generator.getMWValue();
        double newMWValue = -12;
        double newMWValue2 = 0;

        assertNotEquals(newMWValue,oldMWValue);

        assertThrows(IllegalArgumentException.class,
                () -> generator.setMwMaxProduction(newMWValue));

        assertThrows(IllegalArgumentException.class,
                () -> generator.setMwMaxProduction(newMWValue2));

        assertEquals(oldMWValue,generator.getMWValue());

    }

    // Um gerador de 0,4 kV aceita 0,4 kV e recusa 15 kV e 60 kV
    @Test
    void supportsValidTension(){

        Generator generator = new Generator(Tension.KV_0_4,10);

        assertTrue(generator.supportsTension(Tension.KV_0_4));
        assertFalse(generator.supportsTension(Tension.KV_15));
        assertFalse(generator.supportsTension(Tension.KV_60));
        assertFalse(generator.supportsTension(null));

    }

    @Test
    void supportsTensionAfterChange(){

        Generator generator = new Generator(Tension.KV_0_4,10);

        assertTrue(generator.supportsTension(Tension.KV_0_4));
        assertFalse(generator.supportsTension(Tension.KV_15));
        assertFalse(generator.supportsTension(Tension.KV_60));
        assertFalse(generator.supportsTension(null));

        generator.setKvConnectTension(Tension.KV_60);

        assertFalse(generator.supportsTension(Tension.KV_0_4));
        assertFalse(generator.supportsTension(Tension.KV_15));
        assertTrue(generator.supportsTension(Tension.KV_60));
        assertFalse(generator.supportsTension(null));
    }

}