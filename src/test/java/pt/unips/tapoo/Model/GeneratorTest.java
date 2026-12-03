package pt.unips.tapoo.Model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GeneratorTest {

    @Test
    void createValidGenerator(){
        Generator generator = new Generator(Tension.KV_60, 60);

        assertNotNull(generator);
        assertEquals(Tension.KV_60,generator.getKVValue());
        assertEquals(60,generator.getMWValue(),0);
    }


    @Test
    void createGeneratorWithNullTension(){

        assertThrows(IllegalArgumentException.class, () -> {
            Generator generator = new Generator(null, 60);
        });
    }

    @Test
    void createGeneratorWithZeroRequeriedPower(){

        assertThrows(IllegalArgumentException.class, () -> {
            Generator generator = new Generator(Tension.KV_60, 0);
        });
    }

    @Test
    void createGeneratorWithNegativeRequeriedPower(){

        assertThrows(IllegalArgumentException.class, () -> {
            Generator generator = new Generator(Tension.KV_60, -60);
        });
    }

    @Test
    void differentGeneratorHaveDifferentID(){

        Generator generator1 = new Generator(Tension.KV_60, 60);
        Generator generator2 = new Generator(Tension.KV_0_4, 30);

        assertNotEquals(generator1.getId(),generator2.getId());
    }

    @Test
    void changeValidKVValue(){

        Generator generator = new Generator(Tension.KV_60, 120);

        Tension oldKVValue = generator.getKVValue();
        Tension newKVValue = Tension.KV_15;

        assertNotEquals(newKVValue, oldKVValue);

        generator.setKvConnectTension(newKVValue);

        assertEquals(newKVValue, generator.getKVValue());
    }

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

    @Test
    void changeValidMWValue(){

        Generator generator = new Generator(Tension.KV_60, 120);

        double oldMWValue = generator.getMWValue();
        double newMWValue = 12;

        assertNotEquals(newMWValue, oldMWValue);

        generator.setMwMaxProduction(newMWValue);

        assertEquals(newMWValue, generator.getMWValue());
    }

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

    @Test
    void supportsValidTension(){

        Generator generator = new Generator(Tension.KV_60, 120);

        assertFalse(generator.supportsTension(Tension.KV_0_4));
        assertFalse(generator.supportsTension(Tension.KV_15));
        assertTrue(generator.supportsTension(Tension.KV_60));

    }

}
