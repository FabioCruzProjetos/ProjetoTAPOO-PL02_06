package pt.unips.tapoo.Model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PowerLineTest {

    @Test
    void createValidPowerLine(){

        PowerLine powerLine = new PowerLine(33,10,Tension.KV_0_4,12);

        assertNotNull(powerLine);
        assertEquals(33,powerLine.getId());
        assertEquals(10, powerLine.getSize());
        assertEquals(Tension.KV_0_4,powerLine.getKvTension());
        assertEquals(12, powerLine.getMwMaxCapacity());
        assertTrue(powerLine.isActive());

    }

    @Test
    void createValidPowerLineWithAutomaticID(){
        PowerLine powerLine = new PowerLine(10, Tension.KV_0_4, 12);

        assertNotNull(powerLine);
        assertTrue(powerLine.getId() > 0);
        assertEquals(10, powerLine.getSize());
        assertEquals(Tension.KV_0_4, powerLine.getKvTension());
        assertEquals(12, powerLine.getMwMaxCapacity());
        assertTrue(powerLine.isActive());
    }

    @Test
    void createPowerLinesWithSequentialIDs(){
        PowerLine powerLine1 = new PowerLine(10, Tension.KV_0_4, 12);
        PowerLine powerLine2 = new PowerLine(10, Tension.KV_0_4, 12);

        assertEquals(powerLine1.getId() + 1, powerLine2.getId());
    }

    @Test
    void createAutomaticPowerLineAfterManualID(){
        PowerLine powerLine1 = new PowerLine(10, Tension.KV_0_4, 12);

        int manualID = powerLine1.getId() + 100;

        PowerLine powerLine2 = new PowerLine(manualID, 10, Tension.KV_0_4, 12);
        PowerLine powerLine3 = new PowerLine(10, Tension.KV_0_4, 12);

        assertEquals(powerLine2.getId() + 1, powerLine3.getId());
    }

    @Test
    void createManualPowerLineWithLowerIDDoesNotResetCounter(){
        PowerLine powerLine1 = new PowerLine(10, Tension.KV_0_4, 12);

        int higherID = powerLine1.getId() + 100;

        PowerLine powerLine2 = new PowerLine(higherID, 10, Tension.KV_0_4, 12);
        PowerLine powerLine3 = new PowerLine(higherID - 1, 10, Tension.KV_0_4, 12);
        PowerLine powerLine4 = new PowerLine(10, Tension.KV_0_4, 12);

        assertEquals(powerLine2.getId() + 1, powerLine4.getId());
    }

    @Test
    void createAutomaticPowerLineWithInvalidSize(){
        assertThrows(IllegalArgumentException.class,
                () -> new PowerLine(0, Tension.KV_0_4, 12));

        assertThrows(IllegalArgumentException.class,
                () -> new PowerLine(-10, Tension.KV_0_4, 12));

        assertThrows(IllegalArgumentException.class,
                () -> new PowerLine(Double.POSITIVE_INFINITY, Tension.KV_0_4, 12));

        assertThrows(IllegalArgumentException.class,
                () -> new PowerLine(Double.NEGATIVE_INFINITY, Tension.KV_0_4, 12));

        assertThrows(IllegalArgumentException.class,
                () -> new PowerLine(Double.NaN, Tension.KV_0_4, 12));
    }

    @Test
    void createAutomaticPowerLineWithInvalidTension(){
        assertThrows(IllegalArgumentException.class,
                () -> new PowerLine(10, null, 12));
    }

    @Test
    void createAutomaticPowerLineWithInvalidMWValue(){
        assertThrows(IllegalArgumentException.class,
                () -> new PowerLine(10, Tension.KV_0_4, 0));

        assertThrows(IllegalArgumentException.class,
                () -> new PowerLine(10, Tension.KV_0_4, -12));

        assertThrows(IllegalArgumentException.class,
                () -> new PowerLine(10, Tension.KV_0_4, Double.POSITIVE_INFINITY));

        assertThrows(IllegalArgumentException.class,
                () -> new PowerLine(10, Tension.KV_0_4, Double.NEGATIVE_INFINITY));

        assertThrows(IllegalArgumentException.class,
                () -> new PowerLine(10, Tension.KV_0_4, Double.NaN));
    }

    @Test
    void failedCreationDoesNotIncrementID(){
        PowerLine powerLine1 = new PowerLine(10, Tension.KV_0_4, 12);

        assertThrows(IllegalArgumentException.class,
                () -> new PowerLine(-10, Tension.KV_0_4, 12));

        assertThrows(IllegalArgumentException.class,
                () -> new PowerLine(10, null, 12));

        assertThrows(IllegalArgumentException.class,
                () -> new PowerLine(10, Tension.KV_0_4, -12));

        PowerLine powerLine2 = new PowerLine(10, Tension.KV_0_4, 12);

        assertEquals(powerLine1.getId() + 1, powerLine2.getId());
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

        PowerLine powerLine = new PowerLine(65,10,Tension.KV_0_4,12);

        double sizeBefore = powerLine.getSize();

        powerLine.setSize(13);

        double sizeAfter = powerLine.getSize();

        assertEquals(13, powerLine.getSize());
        assertNotEquals(sizeAfter,sizeBefore);


    }

    @Test
    void changeInvalidSize(){

        PowerLine powerLine = new PowerLine(103,10,Tension.KV_0_4,12);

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

        PowerLine powerLine = new PowerLine(7,10,Tension.KV_0_4,12);

        Tension tensionBefore = powerLine.getKvTension();

        powerLine.setKvTension(Tension.KV_15);

        Tension tensionAfter = powerLine.getKvTension();

        assertEquals(Tension.KV_15,powerLine.getKvTension());
        assertNotEquals(tensionAfter,tensionBefore);

    }

    @Test
    void changeInvalidTension(){

        PowerLine powerLine = new PowerLine(72,10,Tension.KV_0_4,12);

        Tension tensionBefore = powerLine.getKvTension();

        assertThrows(IllegalArgumentException.class, () -> powerLine.setKvTension(null));

        assertEquals(tensionBefore,powerLine.getKvTension());

    }

    @Test
    void changeValidMWValue(){

        PowerLine powerLine = new PowerLine(16,10,Tension.KV_0_4,12);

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

        PowerLine powerLine = new PowerLine(102,10.5,Tension.KV_0_4,12.75);

        assertEquals(10.5,powerLine.getSize());
        assertEquals(12.75,powerLine.getMwMaxCapacity());

    }

    @Test
    void changeValidDecimalSize(){

        PowerLine powerLine = new PowerLine(13,10,Tension.KV_0_4,12);

        double newSize = 15.75;

        powerLine.setSize(newSize);

        assertEquals(newSize,powerLine.getSize());

    }

    @Test
    void changeValidDecimalMWValue(){

        PowerLine powerLine = new PowerLine(19,10,Tension.KV_0_4,12);

        double newMWValue = 20.75;

        powerLine.setMwMaxCapacity(newMWValue);

        assertEquals(newMWValue,powerLine.getMwMaxCapacity());

    }

    @Test
    void deactivatePowerLine(){

        PowerLine powerLine = new PowerLine(32,10,Tension.KV_0_4,12);

        assertTrue(powerLine.isActive());

        powerLine.setActive(false);

        assertFalse(powerLine.isActive());

    }

    @Test
    void reactivatePowerLine(){

        PowerLine powerLine = new PowerLine(98,10,Tension.KV_0_4,12);

        powerLine.setActive(false);

        assertFalse(powerLine.isActive());

        powerLine.setActive(true);

        assertTrue(powerLine.isActive());

    }

    @Test
    void changeValuesDontChangeTheID(){

        PowerLine powerLine = new PowerLine(70,10,Tension.KV_0_4,12);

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

        PowerLine powerLine = new PowerLine(38,10,Tension.KV_0_4,12);

        powerLine.setActive(false);

        assertFalse(powerLine.isActive());
        assertEquals(38,powerLine.getId());
        assertEquals(10,powerLine.getSize());
        assertEquals(Tension.KV_0_4,powerLine.getKvTension());
        assertEquals(12,powerLine.getMwMaxCapacity());

    }

    @Test
    void powerLinesWithDifferentIDsAreNotEqual(){

        PowerLine powerLine1 = new PowerLine(46,10,Tension.KV_0_4,12);
        PowerLine powerLine2 = new PowerLine(108,10,Tension.KV_0_4,12);

        assertNotEquals(powerLine1,powerLine2);

    }

    @Test
    void powerLineEqualsItself(){

        PowerLine powerLine = new PowerLine(6,10,Tension.KV_0_4,12);

        assertEquals(powerLine, powerLine);

    }

    @Test
    void powerLineDoesNotEqualNull(){

        PowerLine powerLine = new PowerLine(94,10,Tension.KV_0_4,12);

        assertFalse(powerLine.equals(null));

    }

    @Test
    void powerLineDoesNotEqualDifferentObjectType(){

        PowerLine powerLine = new PowerLine(92,10,Tension.KV_0_4,12);

        assertFalse(powerLine.equals("PowerLine"));

    }


    @Test
    void changeValuesDontChangeHashCode(){

        PowerLine powerLine = new PowerLine(81,10,Tension.KV_0_4,12);

        int hashCodeBefore = powerLine.hashCode();

        powerLine.setSize(20);
        powerLine.setKvTension(Tension.KV_60);
        powerLine.setMwMaxCapacity(30);
        powerLine.setActive(false);

        int hashCodeAfter = powerLine.hashCode();

        assertEquals(hashCodeBefore,hashCodeAfter);

    }

    @Test
    void getCorrectPowerLineName(){
        PowerLine powerLine = new PowerLine(10, Tension.KV_0_4, 12);

        assertEquals("L" + powerLine.getId(), powerLine.getName());
    }

    @Test
    void changeValuesDontChangeTheName(){
        PowerLine powerLine = new PowerLine(10, Tension.KV_0_4, 12);

        String nameBefore = powerLine.getName();

        powerLine.setSize(20);
        powerLine.setKvTension(Tension.KV_60);
        powerLine.setMwMaxCapacity(30);
        powerLine.setActive(false);

        assertEquals(nameBefore, powerLine.getName());
    }

}