package smartfarm.models;

public class SoilQualitySensor extends AgritechSensor {
    private double childAttr1;
    private String childAttr2;

    public SoilQualitySensor(String attr1, String attr2, double attr3, double childAttr1, String childAttr2) throws AgricultureAlertException {
        super(attr1, attr2, attr3);
        if (childAttr1 <= 0) throw new AgricultureAlertException("Tingkat Kelembaban (%) harus lebih dari 0!");
        if (childAttr2 == null || childAttr2.trim().isEmpty()) throw new AgricultureAlertException("Nilai pH Tanah tidak boleh kosong!");
        this.childAttr1 = childAttr1;
        this.childAttr2 = childAttr2;
    }

    public double getChildAttr1() { return childAttr1; }
    public String getChildAttr2() { return childAttr2; }

    @Override
    public String infoItem() {
        return getAttr1() + " | Tingkat Kelembaban (%)=" + childAttr1 + " | Nilai pH Tanah=" + childAttr2;
    }
}
