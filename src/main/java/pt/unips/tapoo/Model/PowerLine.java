package pt.unips.tapoo.Model;

import java.util.Objects;

/**
 * Linha elétrica. Esta classe só guarda os dados da linha.
 * Os dois componentes que ela liga são conhecidos pelo grafo, porque a linha é o elemento da aresta.
 * Uma linha desligada continua no modelo, mas as análises ignoram-na.
 */
public class PowerLine
{
    private final String id;
    private double size;
    private Tension kvTension;
    private double mwMaxCapacity;
    private boolean isActive;

    /**
     * Cria uma linha, já em serviço.
     *
     * @param id id da linha, como {@code "L1"}
     * @param size comprimento, em km
     * @param tension tensão da linha
     * @param mwMaxCapacity capacidade máxima, em MW
     * @throws IllegalArgumentException se o id vier nulo ou em branco, se a tensão for nula, ou se o comprimento ou a capacidade
     * não forem números positivos
     */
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

    /**
     * Id da linha. Não tem setter, por isso nunca muda.
     *
     * @return id da linha
     */
    public String getId()
    {
        return id;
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
        return id.equals(other.id);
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
    @Override
    public String toString()
    {
        return id;
    }
}