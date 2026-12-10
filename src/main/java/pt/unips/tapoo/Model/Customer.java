package pt.unips.tapoo.Model;

import java.util.HashSet;
import java.util.Set;

/**
 * Consumidor, que é o ponto da rede que precisa receber energia. Tal como o gerador, liga-se só a subestações e com a sua própria tensão.
 *
 * Os ids seguem a sequência {@code C1}, {@code C2}...
 */
public class Customer extends ElectricalComponent
{
    private static final Set<Integer> usedIds = new HashSet<>();
    /** Próximo número livre para um consumidor criado sem id. */
    private static int nextIdValue = 1;

    private final char idChar = 'C';
    private final int idValue;
    private String name;
    private double mwRequiredPower;
    private Tension kvConnectionTension;

    /**
     * Cria um consumidor com o próximo id livre e com o nome igual ao id.
     *
     * @param tension tensão de ligação
     * @param mwRequiredPower potência que precisa, em MW
     * @throws IllegalArgumentException se a tensão for nula ou a potência for zero ou negativa
     */
    public Customer(Tension tension, double mwRequiredPower)
    {
        setKVValue(tension);
        setMWValue(mwRequiredPower);

        this.idValue = nextIdValue++;
        usedIds.add(this.idValue);

        this.name = getName();
    }


    /**
     * Versão com id escolhido, usada na importação e no undo (FUTURAMENTE). O contador avança se for preciso, para não voltar a dar este id.
     *
     * @param idValue número do id ({@code 3} dá {@code C3})
     * @param tension tensão de ligação
     * @param mwRequiredPower potência de que precisa, em MW
     * @throws IllegalArgumentException se a tensão for nula ou a potência for zero ou negativa
     */
    public Customer(int idValue, Tension tension, double mwRequiredPower)
    {
        if(idValue <= 0)
        {
            throw new IllegalArgumentException("O ID tem de ser maior que zero!");
        }

        if(usedIds.contains(idValue))
        {
            throw new IllegalArgumentException("Já existe um consumidor com este ID!");
        }

        setKVValue(tension);
        setMWValue(mwRequiredPower);

        this.idValue = idValue;
        usedIds.add(idValue);

        this.name = getName();

        nextIdValue = Math.max(nextIdValue, idValue + 1);
    }

    /**
     * {@inheritDoc}
     *
     * @return id no formato {@code C<n>}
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
     * Tensão a que o consumidor se liga.
     *
     * @return tensão de ligação
     */
    public Tension getKVValue()
    {
        return kvConnectionTension;
    }

    /**
     * Potência que o consumidor pede à rede.
     *
     * @return potência em MW
     */
    public double getMWValue()
    {
        return mwRequiredPower;
    }

    /**
     * Muda a potência pedida.
     *
     * @param mw nova potência, em MW
     * @throws IllegalArgumentException se {@code mw} for zero ou negativo
     */
    public void setMWValue(double mw)
    {
        if (mw <= 0)
        {
            throw new IllegalArgumentException("A potência tem de ser maior que 0");
        }
        this.mwRequiredPower = mw;
    }

    /**
     * Muda a tensão de ligação, sem olhar para as linhas já ligadas.
     *
     * @param tension nova tensão
     * @throws IllegalArgumentException se {@code tension} for nula
     */
    public void setKVValue(Tension tension)
    {
        if (tension == null)
        {
            throw new IllegalArgumentException("A tensão é obrigatória.");
        }
        this.kvConnectionTension = tension;
    }

    /**
     * Dá um novo nome ao consumidor.
     * O id não muda.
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
     * Só aceita a própria tensão de ligação, tal como o gerador.
     *
     * @param tension tensão da linha
     * @return {@code true} se for igual à tensão de ligação
     */
    @Override
    public boolean supportsTension(Tension tension)
    {
        return kvConnectionTension == tension;
    }
}