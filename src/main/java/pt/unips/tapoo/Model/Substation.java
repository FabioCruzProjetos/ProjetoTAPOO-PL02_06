package pt.unips.tapoo.Model;

import java.util.EnumSet;
import java.util.List;
import java.util.Set;

public class Substation extends ElectricalComponent
{
    private static int nextIdValue = 1;

    private final char idChar = 'S';
    private final int idValue;
    private String name;
    private double mwMaxCapacity;
    private final Set<Tension> kvSupportedTensions = EnumSet.noneOf(Tension.class);

    public Substation(List<Tension> tensions, double mwMaxCapacity)
    {
        if (tensions == null || tensions.isEmpty())
        {
            throw new IllegalArgumentException("É obrigatória pelo menos uma tensão.");
        }
        tensions.forEach(this::addSupportedTension);
        setMWValue(mwMaxCapacity);
        this.idValue = nextIdValue++;
        this.name = getId();
    }
    public Substation(int id, List<Tension> tensions, double mwMaxCapacity)
    {
        if (tensions == null || tensions.isEmpty())
        {
            throw new IllegalArgumentException("É obrigatória pelo menos uma tensão.");
        }
        tensions.forEach(this::addSupportedTension);
        setMWValue(mwMaxCapacity);
        this.idValue = id;
        this.name = getId();
        nextIdValue = Math.max(nextIdValue, idValue + 1);
    }


    @Override
    public String getId()
    {
        return "" + idChar + idValue;
    }

    @Override
    public String getName()
    {
        return name;
    }

    public double getMWValue()
    {
        return mwMaxCapacity;
    }

    public void setMWValue(double mw)
    {
        if (!(mw > 0) || Double.isInfinite(mw))
        {
            throw new IllegalArgumentException("A capacidade tem de ser positiva.");
        }
        this.mwMaxCapacity = mw;
    }


    public List<Tension> getSupportedTensions()
    {
        return List.copyOf(kvSupportedTensions);
    }

    public void addSupportedTension(Tension tension)
    {
        if (tension == null)
        {
            throw new IllegalArgumentException("A tensão é obrigatória.");
        }
        kvSupportedTensions.add(tension);
    }

    public void removeSupportedTension(Tension tension)
    {
        if (kvSupportedTensions.size() == 1 && kvSupportedTensions.contains(tension))
        {
            throw new IllegalStateException("A subestação tem de manter uma tensão.");
        }
        kvSupportedTensions.remove(tension);
    }

    public void setName(String name)
    {
        if(name == null || name.isEmpty())
        {
            throw new IllegalArgumentException("O nome não pode ser nulo");
        }
        this.name = name;
    }

    @Override
    public boolean supportsTension(Tension tension)
    {
        return kvSupportedTensions.contains(tension);
    }
}