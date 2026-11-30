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

    @Override
    public boolean supportsTension(Tension tension)
    {
        return kvConnectionTension == tension;
    }
}