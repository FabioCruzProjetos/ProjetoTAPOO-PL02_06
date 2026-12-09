package pt.unips.tapoo.Model;

/**
 * Níveis de tensão que a rede aceita: 0,4 kV, 15 kV e 60 kV.
 *
 * É um enum porque só há estes três valores. Assim não dá para criar um
 * componente ou uma linha com uma tensão fora da lista.
 */
public enum Tension
{
    /** baixa tensão */
    KV_0_4(0.4),
    /** média tensão */
    KV_15(15.0),
    /** alta tensão */
    KV_60(60.0);

    //Valor da tensão atual
    private final double kv;

    /**
     * Guarda o valor em kV de cada nível.
     *
     * @param kv valor em kV
     */
    Tension(double kv)
    {
        this.kv = kv;
    }

    /**
     * Valor numérico da tensão, para mostrar na interface ou gravar num ficheiro.
     *
     * @return tensão em kV
     */
    public double getKv()
    {
        return kv;
    }
}
