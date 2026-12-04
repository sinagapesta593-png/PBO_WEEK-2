package aerospace.models;

public class CargoShuttle extends Vessel {
    private double childAttr1;
    private String childAttr2;

    public CargoShuttle(String attr1, String attr2, double attr3, double childAttr1, String childAttr2) throws LaunchProtocolException {
        super(attr1, attr2, attr3);
        if (childAttr1 <= 0) throw new LaunchProtocolException("Volume Kargo (m3) harus lebih dari 0!");
        if (childAttr2 == null || childAttr2.trim().isEmpty()) throw new LaunchProtocolException("Jenis Muatan tidak boleh kosong!");
        this.childAttr1 = childAttr1;
        this.childAttr2 = childAttr2;
    }

    public double getChildAttr1() { return childAttr1; }
    public String getChildAttr2() { return childAttr2; }

    @Override
    public String infoItem() {
        return getAttr1() + " | Volume Kargo (m3)=" + childAttr1 + " | Jenis Muatan=" + childAttr2;
    }
}
