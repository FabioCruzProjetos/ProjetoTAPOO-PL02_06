package pt.unips.tapoo.Model;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class SubstationTest {

    // Cria uma subestação com valores válidos e confirma as tensões e a capacidade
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

    // Cria uma subestação com id escolhido e confirma que o nome corresponde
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
        assertEquals(customID,substation.getId());

    }

    // Um id negativo tem de lançar exceção
    @Test
    void createValidSubstationWithNegativeID(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(Tension.KV_15);

        int customID = -30;

        assertThrows(IllegalArgumentException.class, () -> {
            new Substation(customID,tensionSet,100);
        },"Should've Throw an Exception");

    }

    // O id 0 também não é válido e tem de lançar exceção
    @Test
    void createValidSubstationWithZeroID(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(Tension.KV_15);

        int customID = 0;

        assertThrows(IllegalArgumentException.class, () -> {
            new Substation(customID,tensionSet,100);
        },"Should've Throw an Exception");

    }

    // Uma subestação sem nenhuma tensão não é válida e lança exceção
    @Test
    void createSubstationWithZeroSupportedTensions(){

        List<Tension> tensionSet = new ArrayList<>();
        assertThrows(IllegalArgumentException.class, () -> {
            new Substation(tensionSet,100);
        });
    }

    // Passar a lista de tensões a null lança exceção
    @Test
    void createSubstationWithNullSupportedTensions(){

        assertThrows(IllegalArgumentException.class, () -> {
           new Substation(null,100);
        });
    }

    // A capacidade tem de ser maior que 0, por isso 0 lança exceção
    @Test
    void createSubstationZeroMaxCapacity(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(Tension.KV_15);

        assertThrows(IllegalArgumentException.class, () -> {
            new Substation(tensionSet,0);
        });
    }

    // Uma capacidade negativa tem de lançar exceção
    @Test
    void createSubstationNegativeMaxCapacity(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(Tension.KV_15);

        assertThrows(IllegalArgumentException.class, () -> {
             new Substation(tensionSet,-100);
        });
    }

    // Duas subestações criadas com id automático recebem ids diferentes
    @Test
    void differentSubstationsHaveDifferentIDs(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(Tension.KV_15);

        Substation substation1 = new Substation(tensionSet,100);
        Substation substation2 = new Substation(tensionSet,120);

        assertNotEquals(substation2.getId(),substation1.getId());
    }

    // Muda o nome para um valor válido e confirma a alteração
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

    // Um nome nulo lança exceção e o nome antigo mantém-se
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

    // Um nome vazio lança exceção e o nome antigo mantém-se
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

    // Muda a capacidade para um valor válido e confirma o novo valor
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

    // Uma capacidade inválida lança exceção e a antiga mantém-se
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

    // A lista devolvida é uma cópia com as mesmas tensões, não a lista original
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

    // Junta uma tensão nova e confirma que passa a ser suportada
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

    // Juntar uma tensão nula lança exceção e a lista fica igual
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

    // Juntar uma tensão que já existe não a duplica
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

    // Com várias tensões, remover uma funciona e ela deixa de ser suportada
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

    // A última tensão não pode ser removida: lança exceção e a lista fica igual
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

    // Remover uma tensão que a subestação não tem não altera a lista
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

    // O mesmo, mas numa subestação com uma só tensão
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

    // Uma subestação de 60 e 15 kV aceita essas duas e recusa 0,4 kV
    @Test
    void supportsValidTension(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(Tension.KV_15);

        Substation substation1 = new Substation(tensionSet,100);

        assertFalse(substation1.supportsTension(Tension.KV_0_4));
        assertTrue(substation1.supportsTension(Tension.KV_15));
        assertTrue(substation1.supportsTension(Tension.KV_60));
        assertFalse(substation1.supportsTension(null));

    }

    @Test
    void defaultSubstationHaveCorrectName(){

        Substation substation = new Substation(List.of(Tension.KV_60),100);

        assertEquals("S" + substation.getId(),substation.getName());
    }

    @Test
    void createSubstationWithCustomIDAndNullTensions(){

        Substation initial = new Substation(List.of(Tension.KV_60),100);

        int customID = initial.getId() + 1;

        assertThrows(IllegalArgumentException.class, () -> {
            new Substation(customID,null,100);
        });
    }

    @Test
    void createSubstationWithCustomIDAndEmptyTensions(){

        Substation initial = new Substation(List.of(Tension.KV_60),100);

        int customID = initial.getId() + 1;

        assertThrows(IllegalArgumentException.class, () -> {
            new Substation(customID,new ArrayList<>(),100);
        });
    }

    @Test
    void createSubstationWithCustomIDAndZeroMWValue(){

        Substation initial = new Substation(List.of(Tension.KV_60),100);

        int customID = initial.getId() + 1;

        assertThrows(IllegalArgumentException.class, () -> {
            new Substation(customID,List.of(Tension.KV_60),0);
        });
    }

    @Test
    void createSubstationWithCustomIDAndNegativeMWValue(){

        Substation initial = new Substation(List.of(Tension.KV_60),100);

        int customID = initial.getId() + 1;

        assertThrows(IllegalArgumentException.class, () -> {
            new Substation(customID,List.of(Tension.KV_60),-100);
        });
    }

    @Test
    void createCustomSubstationAndDefaultSubstationHaveSuccessiveIDs(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(Tension.KV_15);

        Substation initial = new Substation(tensionSet,100);

        int customID = initial.getId() + 10;

        Substation substation1 = new Substation(customID,tensionSet,100);
        Substation substation2 = new Substation(tensionSet,100);

        assertEquals(substation1.getId() + 1,substation2.getId());
    }

    @Test
    void createDefaultSubstationsHaveSuccessiveIDs(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(Tension.KV_15);

        Substation substation1 = new Substation(tensionSet,100);
        Substation substation2 = new Substation(tensionSet,100);

        assertEquals(substation1.getId() + 1,substation2.getId());
    }

    @Test
    void createLowerCustomIDDoesNotDecreaseCounter(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(Tension.KV_15);

        Substation substation1 = new Substation(tensionSet,100);

        int higherId = substation1.getId() + 10;
        int lowerId = substation1.getId() + 5;

        Substation substation2 = new Substation(higherId,tensionSet,100);
        Substation substation3 = new Substation(lowerId,tensionSet,100);
        Substation substation4 = new Substation(tensionSet,100);

        assertEquals(substation2.getId() + 1,substation4.getId());
        assertTrue(substation4.getId() > substation3.getId());
    }

    @Test
    void changeNameDontChangeTheID(){

        Substation substation = new Substation(List.of(Tension.KV_60),100);

        int idBefore = substation.getId();
        String nameBefore = substation.getName();

        String newName = "New Name";
        substation.setName(newName);

        int idAfter = substation.getId();
        String nameAfter = substation.getName();

        assertEquals(idBefore,idAfter);
        assertNotEquals(nameBefore,nameAfter);
        assertEquals(newName,substation.getName());
    }

    @Test
    void createSubstationWithNullTension(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(null);

        assertThrows(IllegalArgumentException.class, () -> {
            new Substation(tensionSet,100);
        });
    }

    @Test
    void createSubstationWithCustomIDAndNullTension(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(null);

        Substation initial = new Substation(List.of(Tension.KV_60),100);

        int customID = initial.getId() + 1;

        assertThrows(IllegalArgumentException.class, () -> {
            new Substation(customID,tensionSet,100);
        });
    }

    @Test
    void getSupportedTensionsReturnsUnmodifiableList(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(Tension.KV_15);

        Substation substation = new Substation(tensionSet,100);

        List<Tension> newTensions = substation.getSupportedTensions();

        assertThrows(UnsupportedOperationException.class, () -> {
            newTensions.add(Tension.KV_0_4);
        });

        assertEquals(2,substation.getSupportedTensions().size());
    }

    @Test
    void changingOriginalListDoesNotChangeSupportedTensions(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(Tension.KV_15);

        Substation substation = new Substation(tensionSet,100);

        tensionSet.clear();

        assertEquals(2,substation.getSupportedTensions().size());
        assertTrue(substation.supportsTension(Tension.KV_60));
        assertTrue(substation.supportsTension(Tension.KV_15));
    }

    @Test
    void supportsTensionAfterChange(){

        List<Tension> tensionSet = new ArrayList<>();
        tensionSet.add(Tension.KV_60);
        tensionSet.add(Tension.KV_15);

        Substation substation = new Substation(tensionSet,100);

        assertTrue(substation.supportsTension(Tension.KV_60));
        assertTrue(substation.supportsTension(Tension.KV_15));
        assertFalse(substation.supportsTension(Tension.KV_0_4));

        substation.addSupportedTension(Tension.KV_0_4);
        substation.removeSupportedTension(Tension.KV_60);

        assertFalse(substation.supportsTension(Tension.KV_60));
        assertTrue(substation.supportsTension(Tension.KV_15));
        assertTrue(substation.supportsTension(Tension.KV_0_4));
    }


}
