package aerospace.models;

public class Vessel extends SpacecraftItem {
    private String attr1;
    private String attr2;
    private double attr3;

    public Vessel() {
        this.attr1 = "DEFAULT-ID";
        this.attr2 = "DEFAULT-OPERATOR";
        this.attr3 = 0.0;
    }

    public Vessel(String attr1, String attr2, double attr3) throws LaunchProtocolException {
        if (attr1 == null || attr1.trim().isEmpty()) throw new LaunchProtocolException("Kode Pesawat tidak boleh kosong!");
        if (attr2 == null || attr2.trim().isEmpty()) throw new LaunchProtocolException("Komandan Misi tidak boleh kosong!");
        if (attr3 < 0) throw new LaunchProtocolException("Bobot Peluncuran (Ton) tidak boleh negatif!");
        this.attr1 = attr1;
        this.attr2 = attr2;
        this.attr3 = attr3;
    }

    public String getAttr1() { return attr1; }
    public String getAttr2() { return attr2; }
    public double getAttr3() { return attr3; }

    public void setAttr3(double attr3) throws LaunchProtocolException {
        if (attr3 < 0) throw new LaunchProtocolException("Bobot Peluncuran (Ton) tidak boleh negatif!");
        this.attr3 = attr3;
    }

    public void displayInfo() {
        System.out.println("Vessel{" + "Kode Pesawat='" + attr1 + "', Komandan Misi='" + attr2 + "', Bobot Peluncuran (Ton)=" + attr3 + "}");
    }

    @Override
    public String infoItem() {
        return attr1 + " | " + attr2 + " | " + attr3;
    }
}
