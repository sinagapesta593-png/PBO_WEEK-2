package quantumlab.models;

public class OpticalQuantumUnit extends ProcessorUnit {
    private double childAttr1;
    private String childAttr2;

    public OpticalQuantumUnit(String attr1, String attr2, double attr3, double childAttr1, String childAttr2) throws DecoherenceException {
        super(attr1, attr2, attr3);
        if (childAttr1 <= 0) throw new DecoherenceException("Panjang Gelombang Laser (nm) harus lebih dari 0!");
        if (childAttr2 == null || childAttr2.trim().isEmpty()) throw new DecoherenceException("Jenis Foton tidak boleh kosong!");
        this.childAttr1 = childAttr1;
        this.childAttr2 = childAttr2;
    }

    public double getChildAttr1() { return childAttr1; }
    public String getChildAttr2() { return childAttr2; }

    @Override
    public String infoItem() {
        return getAttr1() + " | Panjang Gelombang Laser (nm)=" + childAttr1 + " | Jenis Foton=" + childAttr2;
    }
}
