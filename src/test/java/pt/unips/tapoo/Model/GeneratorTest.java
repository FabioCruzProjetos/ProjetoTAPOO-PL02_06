package pt.unips.tapoo.Model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class GeneratorTest {

    // Cria um gerador com valores válidos e confirma que guarda a tensão e a potência
    @Test
    void createValidGenerator(){
        Generator generator = new Generator(Tension.KV_60, 60);

        assertNotNull(generator);
        assertEquals(Tension.KV_60,generator.getKVValue());
        assertEquals(60,generator.getMWValue(),0);
    }

    // Cria um gerador com o id 30 e confirma que o nome fica "G30"
    @Test
    void createValidGeneratorWithCustomID(){

        int customID = 30;
        Generator generator = new Generator(customID,Tension.KV_0_4,10);
        String finalName = "G" + customID;

        assertNotNull(generator);
        assertEquals(finalName,generator.getName());
        assertEquals(Tension.KV_0_4,generator.getKVValue());
        assertEquals(10,generator.getMWValue(),0);

    }

    // Um id negativo tem de lançar exceção
    @Test
    void createGeneratorWithNegativeID(){

        assertThrows(Exception.class, () -> {
            Generator generator = new Generator(-5,Tension.KV_0_4,10);
        },"Should've Throw an Exception");

    }

    // O id 0 também não é válido e tem de lançar exceção
    @Test
    void createGeneratorWithZeroID(){

        assertThrows(IllegalArgumentException.class, () -> {
            Generator generator = new Generator(0,Tension.KV_0_4,10);
        },"Should've Throw an Exception");
    }

    // Dois geradores com ids escolhidos diferentes não podem ficar com o mesmo nome
    @Test
    void createDifferentGeneratorsHaveDifferentID(){

        Generator generator1 = new Generator(40,Tension.KV_0_4,10);
        Generator generator2 = new Generator(70,Tension.KV_0_4,10);

        assertNotEquals(generator2.getName(),generator1.getName());

    }


    // Criar um gerador sem tensão tem de lançar exceção
    @Test
    void createGeneratorWithNullTension(){

        assertThrows(IllegalArgumentException.class, () -> {
            Generator generator = new Generator(null, 60);
        });
    }

    // A potência tem de ser maior que 0, por isso 0 lança exceção
    @Test
    void createGeneratorWithZeroRequeriedPower(){

        assertThrows(IllegalArgumentException.class, () -> {
            Generator generator = new Generator(Tension.KV_60, 0);
        });
    }

    // Uma potência negativa tem de lançar exceção
    @Test
    void createGeneratorWithNegativeRequeriedPower(){

        assertThrows(IllegalArgumentException.class, () -> {
            Generator generator = new Generator(Tension.KV_60, -60);
        });
    }

    // Dois geradores criados com id automático recebem ids diferentes
    @Test
    void differentGeneratorHaveDifferentID(){

        Generator generator1 = new Generator(Tension.KV_60, 60);
        Generator generator2 = new Generator(Tension.KV_0_4, 30);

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

        Generator generator = new Generator(43,Tension.KV_0_4,10);

        String newName = null;
        String oldName = generator.getName();

        assertThrows(IllegalArgumentException.class, () -> {
            generator.setName(newName);
        });

        assertNotEquals(newName,generator.getName());
        assertEquals(oldName,generator.getName());
    }

    // Um nome vazio lança exceção e o nome antigo mantém-se
    @Test
    void changeEmptyName(){

        Generator generator = new Generator(43,Tension.KV_0_4,10);

        String newName = "";
        String oldName = generator.getName();

        assertThrows(IllegalArgumentException.class, () -> {
            generator.setName(newName);
        });

        assertNotEquals(newName,generator.getName());
        assertEquals(oldName,generator.getName());
    }

    // Muda a tensão de ligação e confirma o novo valor
    @Test
    void changeValidKVValue(){

        Generator generator = new Generator(Tension.KV_60, 120);

        Tension oldKVValue = generator.getKVValue();
        Tension newKVValue = Tension.KV_15;

        assertNotEquals(newKVValue, oldKVValue);

        generator.setKvConnectTension(newKVValue);

        assertEquals(newKVValue, generator.getKVValue());
    }

    // Uma tensão nula lança exceção e a tensão antiga mantém-se
    @Test
    void changeInvalidKVValue(){

        Generator generator = new Generator(Tension.KV_60, 120);

        Tension oldKVValue = generator.getKVValue();
        Tension newKVValue = null;

        assertThrows(IllegalArgumentException.class, () -> {
            generator.setKvConnectTension(newKVValue);
        });

        assertEquals(oldKVValue, generator.getKVValue());
    }

    // Muda a potência para um valor válido e confirma o novo valor
    @Test
    void changeValidMWValue(){

        Generator generator = new Generator(Tension.KV_60, 120);

        double oldMWValue = generator.getMWValue();
        double newMWValue = 12;

        assertNotEquals(newMWValue, oldMWValue);

        generator.setMwMaxProduction(newMWValue);

        assertEquals(newMWValue, generator.getMWValue());
    }

    // Potências negativas ou 0 lançam exceção e a potência antiga mantém-se
    @Test
    void changeInvalidMWValue(){

        Generator generator = new Generator(Tension.KV_60, 120);

        double oldMWValue = generator.getMWValue();
        double newMWValue = -12;
        double newMWValue2 = 0;

        assertNotEquals(newMWValue, oldMWValue);

        assertThrows(IllegalArgumentException.class, () -> {
            generator.setMwMaxProduction(newMWValue);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            generator.setMwMaxProduction(newMWValue2);
        });

        assertEquals(oldMWValue, generator.getMWValue());

    }

    // Um gerador de 60 kV aceita 60 kV e recusa 0,4 kV e 15 kV
    @Test
    void supportsValidTension(){

        Generator generator = new Generator(Tension.KV_60, 120);

        assertFalse(generator.supportsTension(Tension.KV_0_4));
        assertFalse(generator.supportsTension(Tension.KV_15));
        assertTrue(generator.supportsTension(Tension.KV_60));

    }

}
