package smartlogistics.models;

public class FreightContainer extends CargoItem {
    private String attr1;
    private String attr2;
    private double attr3;

    public FreightContainer() {
        this.attr1 = "DEFAULT-ID";
        this.attr2 = "DEFAULT-OPERATOR";
        this.attr3 = 0.0;
    }

    public FreightContainer(String attr1, String attr2, double attr3) throws CargoProtocolException {
        if (attr1 == null || attr1.trim().isEmpty()) throw new CargoProtocolException("Kode Kontainer tidak boleh kosong!");
        if (attr2 == null || attr2.trim().isEmpty()) throw new CargoProtocolException("Pengirim tidak boleh kosong!");
        if (attr3 < 0) throw new CargoProtocolException("Biaya Pengiriman (Rp) tidak boleh negatif!");
        this.attr1 = attr1;
        this.attr2 = attr2;
        this.attr3 = attr3;
    }

    public String getAttr1() { return attr1; }
    public String getAttr2() { return attr2; }
    public double getAttr3() { return attr3; }

    public void setAttr3(double attr3) throws CargoProtocolException {
        if (attr3 < 0) throw new CargoProtocolException("Biaya Pengiriman (Rp) tidak boleh negatif!");
        this.attr3 = attr3;
    }

    public void displayInfo() {
        System.out.println("FreightContainer{" + "Kode Kontainer='" + attr1 + "', Pengirim='" + attr2 + "', Biaya Pengiriman (Rp)=" + attr3 + "}");
    }

    @Override
    public String infoItem() {
        return attr1 + " | " + attr2 + " | " + attr3;
    }
}
