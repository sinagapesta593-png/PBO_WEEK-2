package renewableenergy.models;

public class WindTurbineNode extends PowerGenerator {
    private double childAttr1;
    private String childAttr2;

    public WindTurbineNode(String attr1, String attr2, double attr3, double childAttr1, String childAttr2) throws GridOverloadException {
        super(attr1, attr2, attr3);
        if (childAttr1 <= 0) throw new GridOverloadException("Kecepatan Angin (m/s) harus lebih dari 0!");
        if (childAttr2 == null || childAttr2.trim().isEmpty()) throw new GridOverloadException("Panjang Bilah (Meter) tidak boleh kosong!");
        this.childAttr1 = childAttr1;
        this.childAttr2 = childAttr2;
    }

    public double getChildAttr1() { return childAttr1; }
    public String getChildAttr2() { return childAttr2; }

    @Override
    public String infoItem() {
        return getAttr1() + " | Kecepatan Angin (m/s)=" + childAttr1 + " | Panjang Bilah (Meter)=" + childAttr2;
    }
}
