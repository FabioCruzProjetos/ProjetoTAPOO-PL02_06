package pt.unips.tapoo.Model;
import java.util.Set;
import java.util.HashSet;
import java.util.Objects;

/**
 * Linha elétrica. Esta classe só guarda os dados da linha.
 * Os dois componentes que ela liga são conhecidos pelo grafo, porque a linha é o elemento da aresta.
 * Uma linha desligada continua no modelo, mas as análises ignoram-na.
 */
public class PowerLine
{
    private static int nextIdValue = 1;
    private static final Set<Integer> usedIds = new HashSet<>();
    private final int id;
    private double size;
    private Tension kvTension;
    private double mwMaxCapacity;
    private boolean isActive;

    /**
     * Cria uma linha com o próximo ID livre e coloca-a imediatamente em serviço.
     *
     * @param size comprimento, em km
     * @param tension tensão da linha
     * @param mwMaxCapacity capacidade máxima, em MW
     * @throws IllegalArgumentException se a tensão for nula ou se o comprimento ou a capacidade não forem números positivos
     */
    public PowerLine(double size, Tension tension, double mwMaxCapacity)
    {
        validateSize(size);
        validateTension(tension);
        validateMaxCapacity(mwMaxCapacity);

        this.id = nextIdValue++;
        usedIds.add(this.id);

        this.size = size;
        this.kvTension = tension;
        this.mwMaxCapacity = mwMaxCapacity;
        this.isActive = true;
    }

    /**
     * Cria uma linha com um ID escolhido (importação, undo).
     * O contador passa à frente deste ID, se ainda não tiver passado.
     *
     * @param id número identificador da linha (por exemplo, {@code 1} corresponde a {@code L1})
     * @param size comprimento, em km
     * @param tension tensão da linha
     * @param mwMaxCapacity capacidade máxima, em MW
     * @throws IllegalArgumentException se o ID for menor ou igual a zero, se já existir,
     * se a tensão for nula ou se o comprimento ou a capacidade não forem números positivos
     */
    public PowerLine(int id, double size, Tension tension, double mwMaxCapacity)
    {
        if(id <= 0)
        {
            throw new IllegalArgumentException("O ID tem de ser maior que zero!");
        }

        if(usedIds.contains(id))
        {
            throw new IllegalArgumentException("Já existe uma linha com este ID!");
        }

        validateSize(size);
        validateTension(tension);
        validateMaxCapacity(mwMaxCapacity);

        this.id = id;
        usedIds.add(id);

        this.size = size;
        this.kvTension = tension;
        this.mwMaxCapacity = mwMaxCapacity;
        this.isActive = true;

        nextIdValue = Math.max(nextIdValue, id + 1);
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

    /**
     * Id da linha. Não tem setter, por isso nunca muda.
     *
     * @return id da linha
     */
    public int getId()
    {
        return this.id;
    }

    /**
     * Nome da linha, composto pela letra L e pelo seu ID.
     *
     * @return nome da linha no formato {@code L<n>}
     */

    public String getName()
    {
        return String.format("L%d", getId());
    }



    /**
     * Comprimento da linha.
     *
     * @return comprimento em km
     */
    public double getSize()
    {
        return size;
    }

    /**
     * Muda o comprimento.
     *
     * @param size novo comprimento, em km
     * @throws IllegalArgumentException se não for um número positivo
     */
    public void setSize(double size)
    {
        validateSize(size);
        this.size = size;
    }

    /**
     * Tensão da linha.
     *
     * @return tensão da linha
     */
    public Tension getKvTension()
    {
        return kvTension;
    }

    /**
     * Muda a tensão.
     * Não confirma se os componentes nas pontas a suportam.
     *
     * @param kvTension nova tensão
     * @throws IllegalArgumentException se {@code kvTension} for nula
     */
    public void setKvTension(Tension kvTension)
    {
        validateTension(kvTension);
        this.kvTension = kvTension;
    }

    /**
     * Capacidade máxima da linha.
     *
     * @return capacidade em MW
     */
    public double getMwMaxCapacity()
    {
        return mwMaxCapacity;
    }

    /**
     * Muda a capacidade máxima.
     *
     * @param mwMaxCapacity nova capacidade, em MW
     * @throws IllegalArgumentException se não for um número positivo
     */
    public void setMwMaxCapacity(double mwMaxCapacity)
    {
        validateMaxCapacity(mwMaxCapacity);
        this.mwMaxCapacity = mwMaxCapacity;
    }

    /**
     * Diz se a linha está em serviço.
     *
     * @return {@code true} se estiver ativa
     */
    public boolean isActive()
    {
        return isActive;
    }

    /**
     * Liga ou desliga a linha. Desligar não a tira do grafo.
     *
     * @param isActive {@code false} para pôr a linha fora de serviço
     */
    public void setActive(boolean isActive)
    {
        this.isActive = isActive;
    }

    /**
     * Compara pelo id, tal como nos componentes.
     *
     * @param obj objeto a comparar
     * @return {@code true} se {@code obj} for uma linha com o mesmo id
     */
    @Override
    public boolean equals(Object obj)
    {
        if (this == obj) return true;
        if (!(obj instanceof PowerLine other)) return false;
        return id == other.id;
    }

    /**
     * Hash do id, para bater certo com {@link #equals(Object)}.
     *
     * @return hash do id
     */
    @Override
    public int hashCode()
    {
        return Objects.hash(id);
    }

    /**
     * O id, que é o texto que aparece no grafo.
     *
     * @return id da linha
     */

}