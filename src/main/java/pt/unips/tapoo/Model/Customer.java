package pt.unips.tapoo.Model;

public class Customer extends ElectricalComponent
{
    private static int nextIdValue = 1;

    private final char idChar = 'C';
    private final int idValue;
    private String name;
    private double mwRequiredPower;
    private Tension kvConnectionTension;

    public Customer(Tension tension, double mwRequiredPower)
    {
        setKVValue(tension);
        setMWValue(mwRequiredPower);
        this.idValue = nextIdValue++;
        this.name = getId();
    }
    public Customer(int idValue, Tension tension, double mwRequiredPower)
    {
        setKVValue(tension);
        setMWValue(mwRequiredPower);
        this.idValue = idValue;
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

    public Tension getKVValue()
    {
        return kvConnectionTension;
    }

    public double getMWValue()
    {
        return mwRequiredPower;
    }

    public void setMWValue(double mw)
    {
        if (mw <= 0)
        {
            throw new IllegalArgumentException("A potência tem de ser maior que 0");
        }
        this.mwRequiredPower = mw;
    }

    public void setKVValue(Tension tension)
    {
        if (tension == null)
        {
            throw new IllegalArgumentException("A tensão é obrigatória.");
        }
        this.kvConnectionTension = tension;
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
        return kvConnectionTension == tension;
    }
}