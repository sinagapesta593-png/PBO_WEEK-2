package quantumlab.models;

public class ProcessorUnit extends QuantumNode {
    private String attr1;
    private String attr2;
    private double attr3;

    public ProcessorUnit() {
        this.attr1 = "DEFAULT-ID";
        this.attr2 = "DEFAULT-OPERATOR";
        this.attr3 = 0.0;
    }

    public ProcessorUnit(String attr1, String attr2, double attr3) throws DecoherenceException {
        if (attr1 == null || attr1.trim().isEmpty()) throw new DecoherenceException("ID Prosesor tidak boleh kosong!");
        if (attr2 == null || attr2.trim().isEmpty()) throw new DecoherenceException("Riset Utama tidak boleh kosong!");
        if (attr3 < 0) throw new DecoherenceException("Jumlah Qubit tidak boleh negatif!");
        this.attr1 = attr1;
        this.attr2 = attr2;
        this.attr3 = attr3;
    }

    public String getAttr1() { return attr1; }
    public String getAttr2() { return attr2; }
    public double getAttr3() { return attr3; }

    public void setAttr3(double attr3) throws DecoherenceException {
        if (attr3 < 0) throw new DecoherenceException("Jumlah Qubit tidak boleh negatif!");
        this.attr3 = attr3;
    }

    public void displayInfo() {
        System.out.println("ProcessorUnit{" + "ID Prosesor='" + attr1 + "', Riset Utama='" + attr2 + "', Jumlah Qubit=" + attr3 + "}");
    }

    @Override
    public String infoItem() {
        return attr1 + " | " + attr2 + " | " + attr3;
    }
}
