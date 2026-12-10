package pt.unips.tapoo.Model;

import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.HashSet;

/**
 * Subestação. É o único componente que pode ter várias tensões, e é por isso que serve de ponte entre níveis.
 *
 * Liga-se a geradores, a consumidores e a outras subestações.
 * Os ids seguem a sequência {@code S1}, {@code S2} etc...
 */
public class Substation extends ElectricalComponent
{
    private static final Set<Integer> usedIds = new HashSet<>();
    /** Próximo número livre para uma subestação criada sem id. */
    private static int nextIdValue = 1;

    private final char idChar = 'S';
    private final int idValue;
    private String name;
    private double mwMaxCapacity;
    /** Tensões suportadas. Num {@code EnumSet} não há repetidos. */
    private final Set<Tension> kvSupportedTensions = EnumSet.noneOf(Tension.class);

    /**
     * Cria uma subestação com o próximo id livre e com o nome igual ao id.
     *
     * @param tensions tensões suportadas (tem de haver pelo menos uma)
     * @param mwMaxCapacity capacidade máxima, em MW
     * @throws IllegalArgumentException se a lista vier nula, vazia ou com alguma tensão nula, ou se a capacidade não for positiva
     */
    public Substation(List<Tension> tensions, double mwMaxCapacity)
    {
        if (tensions == null || tensions.isEmpty())
        {
            throw new IllegalArgumentException("É obrigatória pelo menos uma tensão.");
        }

        tensions.forEach(this::addSupportedTension);
        setMWValue(mwMaxCapacity);

        this.idValue = nextIdValue++;
        usedIds.add(this.idValue);

        this.name = getName();
    }

    /**
     * Cria uma subestação com um id escolhido (importação, undo).
     * O contador passa à frente deste id, se ainda não tiver passado.
     *
     * @param id número do id ({@code 2} dá {@code S2})
     * @param tensions tensões suportadas, tem de haver pelo menos uma
     * @param mwMaxCapacity capacidade máxima, em MW
     * @throws IllegalArgumentException se a lista vier nula, vazia ou com alguma tensão nula, ou se a capacidade não for positiva
     */
    public Substation(int id, List<Tension> tensions, double mwMaxCapacity)
    {
        if(id <= 0)
        {
            throw new IllegalArgumentException("O ID tem de ser maior que zero!");
        }

        if(usedIds.contains(id))
        {
            throw new IllegalArgumentException("Já existe uma subestação com este ID!");
        }

        if (tensions == null || tensions.isEmpty())
        {
            throw new IllegalArgumentException("É obrigatória pelo menos uma tensão.");
        }

        tensions.forEach(this::addSupportedTension);
        setMWValue(mwMaxCapacity);

        this.idValue = id;
        usedIds.add(id);

        this.name = getName();

        nextIdValue = Math.max(nextIdValue, idValue + 1);
    }

    /**
     * {@inheritDoc}
     *
     * @return id no formato {@code S<n>}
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
     * Capacidade máxima da subestação.
     *
     * @return capacidade em MW
     */
    public double getMWValue()
    {
        return mwMaxCapacity;
    }

    /**
     * Muda a capacidade máxima.
     *
     * @param mw nova capacidade, em MW
     * @throws IllegalArgumentException se {@code mw} for zero, negativo ou infinito
     */
    public void setMWValue(double mw)
    {
        if (!(mw > 0) || Double.isInfinite(mw))
        {
            throw new IllegalArgumentException("A capacidade tem de ser positiva.");
        }
        this.mwMaxCapacity = mw;
    }

    /**
     * Tensões que a subestação suporta.
     *
     * @return lista só de leitura, para a mudar, usa {@link #addSupportedTension} {@link #removeSupportedTension}
     */
    public List<Tension> getSupportedTensions()
    {
        return List.copyOf(kvSupportedTensions);
    }

    /**
     * Junta uma tensão às suportadas.
     * Se já lá estiver, não acontece nada.
     *
     * @param tension tensão a juntar
     * @throws IllegalArgumentException se {@code tension} for nula
     */
    public void addSupportedTension(Tension tension)
    {
        if (tension == null)
        {
            throw new IllegalArgumentException("A tensão é obrigatória.");
        }
        kvSupportedTensions.add(tension);
    }

    /**
     * Tira uma tensão da lista.
     * Atenção que não verifica se há linhas ligadas a usá-la.
     * O {@code NetworkValidator} tem de tratar disso antes.
     *
     * @param tension tensão a tirar
     * @throws IllegalStateException se for a última tensão que resta
     */
    public void removeSupportedTension(Tension tension)
    {
        if (kvSupportedTensions.size() == 1 && kvSupportedTensions.contains(tension))
        {
            throw new IllegalStateException("A subestação tem de manter uma tensão.");
        }
        kvSupportedTensions.remove(tension);
    }

    /**
     * Muda o nome.
     * O id fica igual.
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
     * Diz se a tensão está na lista das suportadas.
     *
     * @param tension tensão da linha
     * @return {@code true} se a subestação a suportar
     */
    @Override
    public boolean supportsTension(Tension tension)
    {
        return kvSupportedTensions.contains(tension);
    }
}