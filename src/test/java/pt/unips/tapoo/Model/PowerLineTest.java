package pt.unips.tapoo.Model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PowerLineTest {

    @Test
    void createValidPowerLine(){

        PowerLine powerLine = new PowerLine(1,10,Tension.KV_0_4,12);

        assertNotNull(powerLine);
        assertEquals(1,powerLine.getId());
        assertEquals(10, powerLine.getSize());
        assertEquals(Tension.KV_0_4,powerLine.getKvTension());
        assertEquals(12, powerLine.getMwMaxCapacity());
        assertTrue(powerLine.isActive());

    }

    @Test
    void createPowerLineWithIDZero(){

        assertThrows(IllegalArgumentException.class, () -> new PowerLine(0,10,Tension.KV_0_4,12),"Should've Throw an Exception");

    }

    @Test
    void createPowerLineWithNegativeID(){

        assertThrows(IllegalArgumentException.class, () -> new PowerLine(-12,10,Tension.KV_0_4,12),"Should've Throw an Exception");

    }

    @Test
    void createPowerLineWithSizeZero(){

        assertThrows(IllegalArgumentException.class, () -> new PowerLine(12,0,Tension.KV_0_4,12),"Should've Throw an Exception");

    }

    @Test
    void createPowerLineWithNegativeSize(){

        assertThrows(IllegalArgumentException.class, () -> new PowerLine(12,-10,Tension.KV_0_4,12),"Should've Throw an Exception");

    }

    @Test
    void createPowerLineWithPositiveInfinitySize(){

        assertThrows(IllegalArgumentException.class, () -> new PowerLine(12,Double.POSITIVE_INFINITY,Tension.KV_0_4,12),"Should've Throw an Exception");

    }

    @Test
    void createPowerLineWithNegativeInfinitySize(){

        assertThrows(IllegalArgumentException.class, () -> new PowerLine(12,Double.NEGATIVE_INFINITY,Tension.KV_0_4,12),"Should've Throw an Exception");

    }

    @Test
    void createPowerLineWithNaNSize(){

        assertThrows(IllegalArgumentException.class, () -> new PowerLine(12,Double.NaN,Tension.KV_0_4,12),"Should've Throw an Exception");

    }

    @Test
    void createPowerLineWithInvalidTension(){

        assertThrows(IllegalArgumentException.class, () -> new PowerLine(14,12,null,12),"Should've Throw an Exception");

    }

    @Test
    void createPowerLineWithZeroMWValue(){

        assertThrows(IllegalArgumentException.class, () -> new PowerLine(12,12,Tension.KV_0_4,0),"Should've Throw an Exception");

    }

    @Test
    void createPowerLineWithNegativeMWValue(){

        assertThrows(IllegalArgumentException.class, () -> new PowerLine(12,12,Tension.KV_0_4,-12),"Should've Throw an Exception");

    }

    @Test
    void createPowerLineWithPositiveInfinityMWValue(){

        assertThrows(IllegalArgumentException.class, () -> new PowerLine(12,12,Tension.KV_0_4,Double.POSITIVE_INFINITY),"Should've Throw an Exception");

    }

    @Test
    void createPowerLineWithNegativeInfinityMWValue(){

        assertThrows(IllegalArgumentException.class, () -> new PowerLine(12,12,Tension.KV_0_4,Double.NEGATIVE_INFINITY),"Should've Throw an Exception");

    }

    @Test
    void createPowerLineWithNaNMWValue(){

        assertThrows(IllegalArgumentException.class, () -> new PowerLine(12,12,Tension.KV_0_4,Double.NaN),"Should've Throw an Exception");

    }

    @Test
    void changeValidSize(){

        PowerLine powerLine = new PowerLine(1,10,Tension.KV_0_4,12);

        double sizeBefore = powerLine.getSize();

        powerLine.setSize(13);

        double sizeAfter = powerLine.getSize();

        assertEquals(13, powerLine.getSize());
        assertNotEquals(sizeAfter,sizeBefore);


    }

    @Test
    void changeInvalidSize(){

        PowerLine powerLine = new PowerLine(1,10,Tension.KV_0_4,12);

        double sizeBefore = powerLine.getSize();

        assertThrows(IllegalArgumentException.class, () -> powerLine.setSize(0));
        assertEquals(sizeBefore,powerLine.getSize());

        assertThrows(IllegalArgumentException.class, () -> powerLine.setSize(-10));
        assertEquals(sizeBefore,powerLine.getSize());

        assertThrows(IllegalArgumentException.class, () -> powerLine.setSize(Double.POSITIVE_INFINITY));
        assertEquals(sizeBefore,powerLine.getSize());

        assertThrows(IllegalArgumentException.class, () -> powerLine.setSize(Double.NEGATIVE_INFINITY));
        assertEquals(sizeBefore,powerLine.getSize());

        assertThrows(IllegalArgumentException.class, () -> powerLine.setSize(Double.NaN));
        assertEquals(sizeBefore,powerLine.getSize());

    }

    @Test
    void changeValidTension(){

        PowerLine powerLine = new PowerLine(1,10,Tension.KV_0_4,12);

        Tension tensionBefore = powerLine.getKvTension();

        powerLine.setKvTension(Tension.KV_15);

        Tension tensionAfter = powerLine.getKvTension();

        assertEquals(Tension.KV_15,powerLine.getKvTension());
        assertNotEquals(tensionAfter,tensionBefore);

    }

    @Test
    void changeInvalidTension(){

        PowerLine powerLine = new PowerLine(1,10,Tension.KV_0_4,12);

        Tension tensionBefore = powerLine.getKvTension();

        assertThrows(IllegalArgumentException.class, () -> powerLine.setKvTension(null));

        assertEquals(tensionBefore,powerLine.getKvTension());

    }

    @Test
    void changeValidMWValue(){

        PowerLine powerLine = new PowerLine(1,10,Tension.KV_0_4,12);

        double mwBefore = powerLine.getMwMaxCapacity();

        powerLine.setMwMaxCapacity(20);

        double mwAfter = powerLine.getMwMaxCapacity();

        assertEquals(20,powerLine.getMwMaxCapacity());
        assertNotEquals(mwAfter,mwBefore);

    }

    @Test
    void changeInvalidMWValue(){

        PowerLine powerLine = new PowerLine(1,10,Tension.KV_0_4,12);

        double mwBefore = powerLine.getMwMaxCapacity();

        assertThrows(IllegalArgumentException.class, () -> powerLine.setMwMaxCapacity(0));
        assertEquals(mwBefore,powerLine.getMwMaxCapacity());

        assertThrows(IllegalArgumentException.class, () -> powerLine.setMwMaxCapacity(-12));
        assertEquals(mwBefore,powerLine.getMwMaxCapacity());

        assertThrows(IllegalArgumentException.class, () -> powerLine.setMwMaxCapacity(Double.POSITIVE_INFINITY));
        assertEquals(mwBefore,powerLine.getMwMaxCapacity());

        assertThrows(IllegalArgumentException.class, () -> powerLine.setMwMaxCapacity(Double.NEGATIVE_INFINITY));
        assertEquals(mwBefore,powerLine.getMwMaxCapacity());

        assertThrows(IllegalArgumentException.class, () -> powerLine.setMwMaxCapacity(Double.NaN));
        assertEquals(mwBefore,powerLine.getMwMaxCapacity());

    }

    @Test
    void createPowerLineWithDecimalValues(){

        PowerLine powerLine = new PowerLine(1,10.5,Tension.KV_0_4,12.75);

        assertEquals(10.5,powerLine.getSize());
        assertEquals(12.75,powerLine.getMwMaxCapacity());

    }

    @Test
    void changeValidDecimalSize(){

        PowerLine powerLine = new PowerLine(1,10,Tension.KV_0_4,12);

        double newSize = 15.75;

        powerLine.setSize(newSize);

        assertEquals(newSize,powerLine.getSize());

    }

    @Test
    void changeValidDecimalMWValue(){

        PowerLine powerLine = new PowerLine(1,10,Tension.KV_0_4,12);

        double newMWValue = 20.75;

        powerLine.setMwMaxCapacity(newMWValue);

        assertEquals(newMWValue,powerLine.getMwMaxCapacity());

    }

    @Test
    void deactivatePowerLine(){

        PowerLine powerLine = new PowerLine(1,10,Tension.KV_0_4,12);

        assertTrue(powerLine.isActive());

        powerLine.setActive(false);

        assertFalse(powerLine.isActive());

    }

    @Test
    void reactivatePowerLine(){

        PowerLine powerLine = new PowerLine(1,10,Tension.KV_0_4,12);

        powerLine.setActive(false);

        assertFalse(powerLine.isActive());

        powerLine.setActive(true);

        assertTrue(powerLine.isActive());

    }

    @Test
    void changeValuesDontChangeTheID(){

        PowerLine powerLine = new PowerLine(1,10,Tension.KV_0_4,12);

        int idBefore = powerLine.getId();

        powerLine.setSize(20);
        powerLine.setKvTension(Tension.KV_60);
        powerLine.setMwMaxCapacity(30);
        powerLine.setActive(false);

        int idAfter = powerLine.getId();

        assertEquals(idBefore,idAfter);

    }

    @Test
    void deactivatePowerLineDontChangeOtherValues(){

        PowerLine powerLine = new PowerLine(1,10,Tension.KV_0_4,12);

        powerLine.setActive(false);

        assertFalse(powerLine.isActive());
        assertEquals(1,powerLine.getId());
        assertEquals(10,powerLine.getSize());
        assertEquals(Tension.KV_0_4,powerLine.getKvTension());
        assertEquals(12,powerLine.getMwMaxCapacity());

    }

    @Test
    void powerLinesWithSameIDAreEqual(){

        PowerLine powerLine1 = new PowerLine(1,10,Tension.KV_0_4,12);
        PowerLine powerLine2 = new PowerLine(1,20,Tension.KV_60,30);

        assertEquals(powerLine1,powerLine2);

    }

    @Test
    void powerLinesWithDifferentIDsAreNotEqual(){

        PowerLine powerLine1 = new PowerLine(1,10,Tension.KV_0_4,12);
        PowerLine powerLine2 = new PowerLine(2,10,Tension.KV_0_4,12);

        assertNotEquals(powerLine1,powerLine2);

    }

    @Test
    void powerLineEqualsItself(){

        PowerLine powerLine = new PowerLine(1,10,Tension.KV_0_4,12);

        assertTrue(powerLine.equals(powerLine));

    }

    @Test
    void powerLineDoesNotEqualNull(){

        PowerLine powerLine = new PowerLine(1,10,Tension.KV_0_4,12);

        assertFalse(powerLine.equals(null));

    }

    @Test
    void powerLineDoesNotEqualDifferentObjectType(){

        PowerLine powerLine = new PowerLine(1,10,Tension.KV_0_4,12);

        assertFalse(powerLine.equals("PowerLine"));

    }

    @Test
    void powerLineEqualsIsSymmetric(){

        PowerLine powerLine1 = new PowerLine(1,10,Tension.KV_0_4,12);
        PowerLine powerLine2 = new PowerLine(1,20,Tension.KV_60,30);

        assertTrue(powerLine1.equals(powerLine2));
        assertTrue(powerLine2.equals(powerLine1));

    }

    @Test
    void powerLineEqualsIsTransitive(){

        PowerLine powerLine1 = new PowerLine(1,10,Tension.KV_0_4,12);
        PowerLine powerLine2 = new PowerLine(1,20,Tension.KV_60,30);
        PowerLine powerLine3 = new PowerLine(1,30,Tension.KV_15,40);

        assertEquals(powerLine1,powerLine2);
        assertEquals(powerLine2,powerLine3);
        assertEquals(powerLine1,powerLine3);

    }

    @Test
    void changeValuesDontChangeEquality(){

        PowerLine powerLine1 = new PowerLine(1,10,Tension.KV_0_4,12);
        PowerLine powerLine2 = new PowerLine(1,10,Tension.KV_0_4,12);

        assertEquals(powerLine1,powerLine2);

        powerLine1.setSize(20);
        powerLine1.setKvTension(Tension.KV_60);
        powerLine1.setMwMaxCapacity(30);
        powerLine1.setActive(false);

        assertEquals(powerLine1,powerLine2);

    }

    @Test
    void powerLinesWithSameIDHaveSameHashCode(){

        PowerLine powerLine1 = new PowerLine(1,10,Tension.KV_0_4,12);
        PowerLine powerLine2 = new PowerLine(1,20,Tension.KV_60,30);

        assertEquals(powerLine1.hashCode(),powerLine2.hashCode());

    }

    @Test
    void changeValuesDontChangeHashCode(){

        PowerLine powerLine = new PowerLine(1,10,Tension.KV_0_4,12);

        int hashCodeBefore = powerLine.hashCode();

        powerLine.setSize(20);
        powerLine.setKvTension(Tension.KV_60);
        powerLine.setMwMaxCapacity(30);
        powerLine.setActive(false);

        int hashCodeAfter = powerLine.hashCode();

        assertEquals(hashCodeBefore,hashCodeAfter);

    }

}