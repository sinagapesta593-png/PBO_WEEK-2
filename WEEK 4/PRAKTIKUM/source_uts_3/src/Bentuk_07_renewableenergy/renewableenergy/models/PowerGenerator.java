package renewableenergy.models;

public class PowerGenerator extends EnergyItem {
    private String attr1;
    private String attr2;
    private double attr3;

    public PowerGenerator() {
        this.attr1 = "DEFAULT-ID";
        this.attr2 = "DEFAULT-OPERATOR";
        this.attr3 = 0.0;
    }

    public PowerGenerator(String attr1, String attr2, double attr3) throws GridOverloadException {
        if (attr1 == null || attr1.trim().isEmpty()) throw new GridOverloadException("Kode Pembangkit tidak boleh kosong!");
        if (attr2 == null || attr2.trim().isEmpty()) throw new GridOverloadException("Teknisi Utama tidak boleh kosong!");
        if (attr3 < 0) throw new GridOverloadException("Kapasitas Output (KW) tidak boleh negatif!");
        this.attr1 = attr1;
        this.attr2 = attr2;
        this.attr3 = attr3;
    }

    public String getAttr1() { return attr1; }
    public String getAttr2() { return attr2; }
    public double getAttr3() { return attr3; }

    public void setAttr3(double attr3) throws GridOverloadException {
        if (attr3 < 0) throw new GridOverloadException("Kapasitas Output (KW) tidak boleh negatif!");
        this.attr3 = attr3;
    }

    public void displayInfo() {
        System.out.println("PowerGenerator{" + "Kode Pembangkit='" + attr1 + "', Teknisi Utama='" + attr2 + "', Kapasitas Output (KW)=" + attr3 + "}");
    }

    @Override
    public String infoItem() {
        return attr1 + " | " + attr2 + " | " + attr3;
    }
}
