package pt.unips.tapoo.Model;

import java.util.HashSet;
import java.util.Set;

/**
 * Gerador. Só se liga a subestações, e a linha tem de ter a mesma tensão que ele.
 *
 * Quando não é dado um id, recebe o seguinte da sequência ({@code G1}, {@code G2}...).
 */
public class Generator extends ElectricalComponent
{
    private static final Set<Integer> usedIds = new HashSet<>();
    /** Próximo número livre para um gerador criado sem id. */
    private static int nextIdValue = 1;

    private final int idValue;
    private final char idChar = 'G';
    private String name;
    private double mwMaxProduction;
    private Tension kvConnectTension;

    /**
     * Cria um gerador com o próximo id livre. O nome começa igual ao id.
     *
     * @param tension tensão
     * @param mwMaxProduction potência máxima, em MW
     * @throws IllegalArgumentException se a tensão for nula ou a potência for zero ou negativa
     */
    public Generator(Tension tension, double mwMaxProduction)
    {
        setKvConnectTension(tension);
        setMwMaxProduction(mwMaxProduction);

        this.idValue = nextIdValue++;
        usedIds.add(this.idValue);

        this.name = getName();
    }

    /**
     * Cria um gerador com um id escolhido, como acontece ao importar um ficheiro ou ao desfazer uma remoção. Se o id for maior do que os já
     * usados, o contador salta para a frente dele.
     *
     * @param idValue número do id
     * @param tension tensão de ligação
     * @param mwMaxProduction potência máxima, em MW
     * @throws IllegalArgumentException se a tensão for nula ou a potência for zero ou negativa
     */
    public Generator(int idValue, Tension tension, double mwMaxProduction)
    {
        if(idValue <= 0)
        {
            throw new IllegalArgumentException("O ID tem de ser maior que zero!");
        }

        if(usedIds.contains(idValue))
        {
            throw new IllegalArgumentException("Já existe um gerador com este ID!");
        }

        setKvConnectTension(tension);
        setMwMaxProduction(mwMaxProduction);

        this.idValue = idValue;
        usedIds.add(idValue);

        this.name = getName();

        nextIdValue = Math.max(nextIdValue, idValue + 1);
    }

    /**
     * {@inheritDoc}
     *
     * @return id no formato {@code G<n>}
     */
    @Override
    public int getId()
    {
        return this.idValue;
    }

    /** {@inheritDoc} */
    @Override
    public String getName()
    {
        return String.format("%s%d", this.idChar, getId());
    }

    /**
     * Tensão a que o gerador se liga.
     *
     * @return tensão de ligação
     */
    public Tension getKVValue()
    {
        return kvConnectTension;
    }

    /**
     * Potência máxima que o gerador consegue produzir.
     *
     * @return potência em MW
     */
    public double getMWValue()
    {
        return mwMaxProduction;
    }

    /**
     * Muda a potência máxima.
     *
     * @param mw nova potência, em MW
     * @throws IllegalArgumentException se {@code mw} for zero ou negativo
     */
    public void setMwMaxProduction(double mw)
    {
        if(mw <= 0)
        {
            throw new IllegalArgumentException("A potência tem de ser positiva e maior que 0!");
        }
        this.mwMaxProduction = mw;
    }

    /**
     * Muda a tensão de ligação. Não verifica as linhas que já estão ligadas ao gerador.
     *
     * @param tension nova tensão
     * @throws IllegalArgumentException se {@code tension} for nula
     */
    public void setKvConnectTension(Tension tension)
    {
        if(tension == null)
        {
            throw new IllegalArgumentException("A tensão não pode ser nula");
        }
        this.kvConnectTension = tension;
    }

    /**
     * Muda o nome. O id fica igual.
     *
     * @param name novo nome
     * @throws IllegalArgumentException se o nome for nulo ou vazio
     */
    public void setName(String name)
    {
        if(name == null || name.isEmpty())
        {
            throw new IllegalArgumentException("O nome não pode ser nulo");
        }
        this.name = name;
    }

    /**
     * Só aceita a própria tensão de ligação.
     *
     * @param tension tensão da linha
     * @return {@code true} se for igual à tensão de ligação
     */
    @Override
    public boolean supportsTension(Tension tension)
    {
        return kvConnectTension == tension;
    }
}
