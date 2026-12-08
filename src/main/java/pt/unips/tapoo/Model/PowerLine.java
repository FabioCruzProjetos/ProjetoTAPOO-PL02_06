package pt.unips.tapoo.Model;

import java.util.Objects;

/**
 * Linha elétrica. Guarda apenas os dados da linha; os extremos são
 * representados pelo grafo (a linha é o elemento da aresta).
 */
public class PowerLine
{
    private final String id;
    private double size;
    private Tension kvTension;
    private double mwMaxCapacity;
    private boolean isActive;

    public PowerLine(String id, double size, Tension tension, double mwMaxCapacity)
    {
        if (id == null || id.isBlank())
        {
            throw new IllegalArgumentException("O identificador da linha é obrigatório.");
        }
        validateSize(size);
        validateTension(tension);
        validateMaxCapacity(mwMaxCapacity);

        this.id = id;
        this.size = size;
        this.kvTension = tension;
        this.mwMaxCapacity = mwMaxCapacity;
        this.isActive = true;
    }



    private static void validateSize(double size)
    {
        if (Double.isNaN(size) || Double.isInfinite(size) || size <= 0)
        {
            throw new IllegalArgumentException("O comprimento da linha tem de ser um número positivo.");
        }
    }

    private static void validateTension(Tension tension)
    {
        if (tension == null)
        {
            throw new IllegalArgumentException("A tensão não pode ser nula.");
        }
    }

    private static void validateMaxCapacity(double mwMaxCapacity)
    {
        if (Double.isNaN(mwMaxCapacity) || Double.isInfinite(mwMaxCapacity) || mwMaxCapacity <= 0)
        {
            throw new IllegalArgumentException("A capacidade máxima (MW) tem de ser um número positivo.");
        }
    }

    /** Identificador único da linha (imutável). */
    public String getId()
    {
        return id;
    }

    public double getSize()
    {
        return size;
    }

    public void setSize(double size)
    {
        validateSize(size);
        this.size = size;
    }

    public Tension getKvTension()
    {
        return kvTension;
    }

    public void setKvTension(Tension kvTension)
    {
        validateTension(kvTension);
        this.kvTension = kvTension;
    }

    public double getMwMaxCapacity()
    {
        return mwMaxCapacity;
    }

    public void setMwMaxCapacity(double mwMaxCapacity)
    {
        validateMaxCapacity(mwMaxCapacity);
        this.mwMaxCapacity = mwMaxCapacity;
    }

    public boolean isActive()
    {
        return isActive;
    }

    public void setActive(boolean isActive)
    {
        this.isActive = isActive;
    }

    @Override
    public boolean equals(Object obj)
    {
        if (this == obj) return true;
        if (!(obj instanceof PowerLine other)) return false;
        return id.equals(other.id);
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(id);
    }

    @Override
    public String toString()
    {
        return id;
    }
}