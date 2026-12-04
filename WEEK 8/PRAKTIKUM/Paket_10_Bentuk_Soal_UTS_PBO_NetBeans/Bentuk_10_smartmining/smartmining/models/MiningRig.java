package smartmining.models;

public class MiningRig extends MiningItem {
    private String attr1;
    private String attr2;
    private double attr3;

    public MiningRig() {
        this.attr1 = "DEFAULT-ID";
        this.attr2 = "DEFAULT-OPERATOR";
        this.attr3 = 0.0;
    }

    public MiningRig(String attr1, String attr2, double attr3) throws MiningHazardException {
        if (attr1 == null || attr1.trim().isEmpty()) throw new MiningHazardException("Kode Rig tidak boleh kosong!");
        if (attr2 == null || attr2.trim().isEmpty()) throw new MiningHazardException("Kepala Tambang tidak boleh kosong!");
        if (attr3 < 0) throw new MiningHazardException("Nilai Alat (Rp) tidak boleh negatif!");
        this.attr1 = attr1;
        this.attr2 = attr2;
        this.attr3 = attr3;
    }

    public String getAttr1() { return attr1; }
    public String getAttr2() { return attr2; }
    public double getAttr3() { return attr3; }

    public void setAttr3(double attr3) throws MiningHazardException {
        if (attr3 < 0) throw new MiningHazardException("Nilai Alat (Rp) tidak boleh negatif!");
        this.attr3 = attr3;
    }

    public void displayInfo() {
        System.out.println("MiningRig{" + "Kode Rig='" + attr1 + "', Kepala Tambang='" + attr2 + "', Nilai Alat (Rp)=" + attr3 + "}");
    }

    @Override
    public String infoItem() {
        return attr1 + " | " + attr2 + " | " + attr3;
    }
}
