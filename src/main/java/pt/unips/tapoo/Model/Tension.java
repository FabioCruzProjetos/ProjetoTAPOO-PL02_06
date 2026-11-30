package pt.unips.tapoo.Model;

public enum Tension
{
    //Tensões permitidas
    KV_0_4(0.4),
    KV_15(15.0),
    KV_60(60.0);

    //Valor da tensão atual
    private final double kv;

    Tension(double kv)
    {
        this.kv = kv;
    }

    public double getKv()
    {
        return kv;
    }
}
