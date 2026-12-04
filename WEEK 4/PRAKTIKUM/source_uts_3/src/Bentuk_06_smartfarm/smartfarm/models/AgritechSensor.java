package smartfarm.models;

public class AgritechSensor extends FarmNode {
    private String attr1;
    private String attr2;
    private double attr3;

    public AgritechSensor() {
        this.attr1 = "DEFAULT-ID";
        this.attr2 = "DEFAULT-OPERATOR";
        this.attr3 = 0.0;
    }

    public AgritechSensor(String attr1, String attr2, double attr3) throws AgricultureAlertException {
        if (attr1 == null || attr1.trim().isEmpty()) throw new AgricultureAlertException("Kode Sensor tidak boleh kosong!");
        if (attr2 == null || attr2.trim().isEmpty()) throw new AgricultureAlertException("Pengelola Lahan tidak boleh kosong!");
        if (attr3 < 0) throw new AgricultureAlertException("Konsumsi Daya (Watt) tidak boleh negatif!");
        this.attr1 = attr1;
        this.attr2 = attr2;
        this.attr3 = attr3;
    }

    public String getAttr1() { return attr1; }
    public String getAttr2() { return attr2; }
    public double getAttr3() { return attr3; }

    public void setAttr3(double attr3) throws AgricultureAlertException {
        if (attr3 < 0) throw new AgricultureAlertException("Konsumsi Daya (Watt) tidak boleh negatif!");
        this.attr3 = attr3;
    }

    public void displayInfo() {
        System.out.println("AgritechSensor{" + "Kode Sensor='" + attr1 + "', Pengelola Lahan='" + attr2 + "', Konsumsi Daya (Watt)=" + attr3 + "}");
    }

    @Override
    public String infoItem() {
        return attr1 + " | " + attr2 + " | " + attr3;
    }
}
