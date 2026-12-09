package pt.unips.tapoo.Model;

/**
 * Vértice do grafo: um gerador, uma subestação ou um consumidor.
 *
 * Cada subclasse trata do seu próprio id
 * Aqui fica só o que os três têm em comum, incluindo a igualdade, que compara apenas o id.
 */
public abstract class  ElectricalComponent
{
    /**
     * Id do componente, que não se repete na rede.
     *
     * @return letra do tipo seguida de um número
     */
    public abstract String getId();

    /**
     * Nome do componente. Enquanto ninguém o mudar, é igual ao id.
     *
     * @return nome do componente
     */
    public abstract String getName();

    /**
     * Diz se uma linha com esta tensão se pode ligar ao componente.
     *
     * @param tension tensão da linha
     * @return {@code true} se a tensão for compatível
     */
    public abstract boolean supportsTension(Tension tension);

    /**
     * Compara pelo id. Dois objetos com o mesmo id contam como o mesmo componente, mesmo que os outros atributos sejam diferentes.
     *
     * @param obj objeto a comparar
     * @return {@code true} se {@code obj} for um componente com o mesmo id
     */
    @Override
    public boolean equals(Object obj)
    {
        if (this == obj) return true;
        if (!(obj instanceof ElectricalComponent other)) return false;
        return getId().equals(other.getId());
    }

    /**
     * Hash do id, para bater certo com {@link #equals(Object)}.
     *
     * @return hash do id
     */
    @Override
    public int hashCode()
    {
        return getId().hashCode();
    }

    /**
     * O id, que é o texto que aparece no grafo.
     *
     * @return id do componente
     */
    @Override
    public String toString()
    {
        return getId();
    }
}

