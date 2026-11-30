package pt.unips.tapoo.Model;

public abstract class  ElectricalComponent
{
    /** Identificador único*/
    public abstract String getId();

    public abstract String getName();

    public abstract boolean supportsTension(Tension tension);

    @Override
    public boolean equals(Object obj)
    {
        if (this == obj) return true;
        if (!(obj instanceof ElectricalComponent other)) return false;
        return getId().equals(other.getId());
    }

    @Override
    public int hashCode()
    {
        return getId().hashCode();
    }

    @Override
    public String toString()
    {
        return getId();
    }
}

