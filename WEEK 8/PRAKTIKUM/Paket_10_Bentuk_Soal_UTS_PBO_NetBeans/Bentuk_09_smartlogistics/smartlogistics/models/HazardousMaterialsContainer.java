package smartlogistics.models;

public class HazardousMaterialsContainer extends FreightContainer {
    private double childAttr1;
    private String childAttr2;

    public HazardousMaterialsContainer(String attr1, String attr2, double attr3, double childAttr1, String childAttr2) throws CargoProtocolException {
        super(attr1, attr2, attr3);
        if (childAttr1 <= 0) throw new CargoProtocolException("Tingkat Bahaya (1-9) harus lebih dari 0!");
        if (childAttr2 == null || childAttr2.trim().isEmpty()) throw new CargoProtocolException("Sertifikat Penanganan tidak boleh kosong!");
        this.childAttr1 = childAttr1;
        this.childAttr2 = childAttr2;
    }

    public double getChildAttr1() { return childAttr1; }
    public String getChildAttr2() { return childAttr2; }

    @Override
    public String infoItem() {
        return getAttr1() + " | Tingkat Bahaya (1-9)=" + childAttr1 + " | Sertifikat Penanganan=" + childAttr2;
    }
}
