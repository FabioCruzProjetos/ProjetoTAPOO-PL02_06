package pt.unips.tapoo.Model;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class SubstationTest {

    @Test
    void createValidSubstation(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(Tension.KV_15);

        Substation substation = new Substation(tensionSet,100);

        assertNotNull(substation);
        assertTrue(substation.getSupportedTensions().contains(Tension.KV_60));
        assertTrue(substation.getSupportedTensions().contains(Tension.KV_15));
        assertEquals(100, substation.getMWValue());

    }

    @Test
    void createValidSubstationWithCustomID(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(Tension.KV_15);

        int customID = 30;
        String customName = "S" + customID;

        Substation substation = new Substation(customID,tensionSet,100);

        assertNotNull(substation);
        assertEquals(customName,substation.getName());
        assertTrue(substation.getSupportedTensions().contains(Tension.KV_60));
        assertTrue(substation.getSupportedTensions().contains(Tension.KV_15));
        assertEquals(100, substation.getMWValue());

    }
    @Test
    void createValidSubstationWithNegativeID(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(Tension.KV_15);

        int customID = -30;

        assertThrows(Exception.class, () -> {
            Substation substation = new Substation(customID,tensionSet,100);
        },"Should've Throw an Exception");

    }

    @Test
    void createValidSubstationWithZeroID(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(Tension.KV_15);

        int customID = 0;

        assertThrows(Exception.class, () -> {
            Substation substation = new Substation(customID,tensionSet,100);
        },"Should've Throw an Exception");

    }


    @Test
    void createSubstationWithZeroSupportedTensions(){

        List<Tension> tensionSet = new ArrayList<>();
        assertThrows(IllegalArgumentException.class, () -> {
            Substation substation = new Substation(tensionSet,100);
        });
    }
    @Test
    void createSubstationWithNullSupportedTensions(){

        assertThrows(IllegalArgumentException.class, () -> {
            Substation substation = new Substation(null,100);
        });
    }

    @Test
    void createSubstationZeroMaxCapacity(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(Tension.KV_15);

        assertThrows(IllegalArgumentException.class, () -> {
            Substation substation = new Substation(tensionSet,0);
        });
    }

    @Test
    void createSubstationNegativeMaxCapacity(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(Tension.KV_15);

        assertThrows(IllegalArgumentException.class, () -> {
            Substation substation = new Substation(tensionSet,-100);
        });
    }

    @Test
    void differentSubstationsHaveDifferentIDs(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(Tension.KV_15);

        Substation substation1 = new Substation(tensionSet,100);
        Substation substation2 = new Substation(tensionSet,120);

        assertNotEquals(substation2.getId(),substation1.getId());
    }

    @Test
    void changeValidName(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(Tension.KV_15);

        Substation substation = new Substation(tensionSet,100);

        String newName = "new Name";
        String oldName = substation.getName();

        substation.setName(newName);

        assertNotEquals(newName,oldName);
        assertEquals(newName,substation.getName());
    }

    @Test
    void changeNullName(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(Tension.KV_15);

        Substation substation = new Substation(tensionSet,100);

        String newName = null;
        String oldName = substation.getName();

        assertThrows(IllegalArgumentException.class, () -> {
            substation.setName(newName);
        });

        assertNotEquals(newName,oldName);
        assertEquals(oldName,substation.getName());
    }

    @Test
    void changeEmptyName(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(Tension.KV_15);

        Substation substation = new Substation(tensionSet,100);

        String newName = "";
        String oldName = substation.getName();

        assertThrows(IllegalArgumentException.class, () -> {
            substation.setName(newName);
        });

        assertNotEquals(newName,oldName);
        assertEquals(oldName,substation.getName());
    }



    @Test
    void changeValidMWValue(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(Tension.KV_15);

        Substation substation1 = new Substation(tensionSet,100);

        double newValue = 120;

        substation1.setMWValue(newValue);

        assertEquals(newValue,substation1.getMWValue());
    }

    @Test
    void changeInvalidMWValue(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(Tension.KV_15);

        Substation substation1 = new Substation(tensionSet,100);

        assertThrows(IllegalArgumentException.class, () -> {
            substation1.setMWValue(0);
        },"Não deveria aceitar o valor 0");

        assertEquals(100, substation1.getMWValue());

        assertThrows(IllegalArgumentException.class, () -> {
            substation1.setMWValue(-120);
        }, "Não deveria aceitar valores negativos");

        assertEquals(100, substation1.getMWValue());

        assertThrows(IllegalArgumentException.class, () -> {
            substation1.setMWValue(Double.POSITIVE_INFINITY);
        },"Não deveria aceitar infinitos");

        assertEquals(100, substation1.getMWValue());

        assertThrows(IllegalArgumentException.class, () -> {
            substation1.setMWValue(Double.NEGATIVE_INFINITY);
        },"Não deveria aceitar infinitos");

        assertEquals(100, substation1.getMWValue());

        assertThrows(IllegalArgumentException.class, () -> {
            substation1.setMWValue(Double.NaN);
        },"Não deveria aceitar valores NaN");

        assertEquals(100, substation1.getMWValue());
    }

    @Test
    void getSupportedTensionsReturnsANewList(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(Tension.KV_15);

        Substation substation1 = new Substation(tensionSet,100);

        List<Tension> newTensions = substation1.getSupportedTensions();

        assertNotSame(tensionSet,newTensions);
        assertTrue(newTensions.contains(tensionSet.get(0)));
        assertTrue(newTensions.contains(tensionSet.get(1)));
        assertEquals(newTensions.size(), tensionSet.size());

    }

    @Test
    void addValidTension(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(Tension.KV_15);

        Substation substation1 = new Substation(tensionSet,100);

        int sizeBefore = substation1.getSupportedTensions().size();

        substation1.addSupportedTension(Tension.KV_0_4);

        int sizeAfter = substation1.getSupportedTensions().size();

        assertTrue(substation1.getSupportedTensions().contains(Tension.KV_0_4));
        assertTrue(substation1.getSupportedTensions().containsAll(tensionSet));
        assertEquals(sizeAfter, sizeBefore + 1);

    }

    @Test
    void addInvalidTension(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(Tension.KV_15);

        Substation substation1 = new Substation(tensionSet,100);

        int sizeBefore = substation1.getSupportedTensions().size();

        assertThrows(IllegalArgumentException.class, () -> {
            substation1.addSupportedTension(null);
        });

        int sizeAfter = substation1.getSupportedTensions().size();
        assertTrue(substation1.getSupportedTensions().containsAll(tensionSet));
        assertEquals(sizeAfter, sizeBefore );

    }
    @Test
    void addRepeatedTension(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(Tension.KV_15);

        Substation substation1 = new Substation(tensionSet,100);

        int sizeBefore = substation1.getSupportedTensions().size();

        substation1.addSupportedTension(Tension.KV_15);

        int sizeAfter = substation1.getSupportedTensions().size();

        assertTrue(substation1.getSupportedTensions().containsAll(tensionSet));
        assertEquals(sizeAfter, sizeBefore);

    }

    @Test
    void removeValidTensionWithMoreThanOneTension() {

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(Tension.KV_15);

        Substation substation1 = new Substation(tensionSet,100);

        int sizeBefore = substation1.getSupportedTensions().size();

        substation1.removeSupportedTension(Tension.KV_15);

        int sizeAfter = substation1.getSupportedTensions().size();

        assertFalse(substation1.getSupportedTensions()
                .contains(Tension.KV_15));

        assertTrue(substation1.getSupportedTensions()
                .contains(Tension.KV_60));

        assertEquals(sizeBefore - 1, sizeAfter);

    }

    @Test
    void removeValidTensionWitOneTension() {

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);

        Substation substation1 = new Substation(tensionSet,100);

        int sizeBefore = substation1.getSupportedTensions().size();

        assertThrows(IllegalStateException.class, () -> {
            substation1.removeSupportedTension(Tension.KV_60);
        });

        int sizeAfter = substation1.getSupportedTensions().size();

        assertTrue(substation1.getSupportedTensions().containsAll(tensionSet));
        assertEquals(sizeAfter, sizeBefore);

    }

    @Test
    void removeInValidTensionWithMoreThanOneTension(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(Tension.KV_15);

        Substation substation1 = new Substation(tensionSet,100);

        int sizeBefore = substation1.getSupportedTensions().size();

        substation1.removeSupportedTension(Tension.KV_0_4);

        int sizeAfter = substation1.getSupportedTensions().size();

        assertTrue(substation1.getSupportedTensions().containsAll(tensionSet));
        assertEquals(sizeAfter, sizeBefore);

    }

    @Test
    void removeInValidTensionOneTension(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);

        Substation substation1 = new Substation(tensionSet,100);

        int sizeBefore = substation1.getSupportedTensions().size();

        substation1.removeSupportedTension(Tension.KV_0_4);

        int sizeAfter = substation1.getSupportedTensions().size();

        assertTrue(substation1.getSupportedTensions().containsAll(tensionSet));
        assertEquals(sizeAfter, sizeBefore);

    }

    @Test
    void supportsValidTension(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(Tension.KV_15);

        Substation substation1 = new Substation(tensionSet,100);

        assertFalse(substation1.supportsTension(Tension.KV_0_4));
        assertTrue(substation1.supportsTension(Tension.KV_15));
        assertTrue(substation1.supportsTension(Tension.KV_60));

    }


}
