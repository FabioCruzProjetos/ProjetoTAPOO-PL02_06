package pt.unips.tapoo.Model;

public class Generator extends ElectricalComponent
{
        private static int nextIdValue = 1;

        private final int idValue;
        private final char idChar = 'G';
        private String name;
        private double mwMaxProduction;
        private Tension kvConnectTension;

        public Generator(Tension tension, double mwMaxProduction)
        {
                setKvConnectTension(tension);
                setMwMaxProduction(mwMaxProduction);
                this.idValue = nextIdValue++;
                this.name = getId();
        }

        public Generator(int idValue, Tension tension, double mwMaxProduction)
        {
            setKvConnectTension(tension);
            setMwMaxProduction(mwMaxProduction);
            this.idValue = idValue;
            this.name = getId();
            nextIdValue = Math.max(nextIdValue, idValue + 1);
        }

        @Override
        public String getId()
        {
            return String.format("%c%d", idChar, idValue);
        }

    @Override
    public String getName() {
        return name;
    }
    public Tension getKVValue()
    {
        return kvConnectTension;
    }

    public double getMWValue()
    {
        return mwMaxProduction;
    }

    public void setMwMaxProduction(double mw)
    {
        if(mw <= 0)
        {
            throw new IllegalArgumentException("A potência tem de ser positiva e maior que 0!");
        }
        this.mwMaxProduction = mw;
    }

    public void setKvConnectTension(Tension tension)
    {
        if(tension == null)
        {
            throw new IllegalArgumentException("A tensão não pode ser nula");
        }
        this.kvConnectTension = tension;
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
        return kvConnectTension == tension;
    }
}
