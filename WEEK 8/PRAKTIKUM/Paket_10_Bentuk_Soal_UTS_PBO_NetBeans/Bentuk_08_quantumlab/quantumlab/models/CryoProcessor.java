package quantumlab.models;

public class CryoProcessor extends ProcessorUnit {
    private double childAttr1;
    private String childAttr2;

    public CryoProcessor(String attr1, String attr2, double attr3, double childAttr1, String childAttr2) throws DecoherenceException {
        super(attr1, attr2, attr3);
        if (childAttr1 <= 0) throw new DecoherenceException("Suhu Operasional (MilliKelvin) harus lebih dari 0!");
        if (childAttr2 == null || childAttr2.trim().isEmpty()) throw new DecoherenceException("Tekanan Vakum (Pa) tidak boleh kosong!");
        this.childAttr1 = childAttr1;
        this.childAttr2 = childAttr2;
    }

    public double getChildAttr1() { return childAttr1; }
    public String getChildAttr2() { return childAttr2; }

    @Override
    public String infoItem() {
        return getAttr1() + " | Suhu Operasional (MilliKelvin)=" + childAttr1 + " | Tekanan Vakum (Pa)=" + childAttr2;
    }
}
