package deepsea.models;

public class MannedSubmersible extends SubmersibleUnit {
    private double childAttr1;
    private String childAttr2;

    public MannedSubmersible(String attr1, String attr2, double attr3, double childAttr1, String childAttr2) throws DepthExceededException {
        super(attr1, attr2, attr3);
        if (childAttr1 <= 0) throw new DepthExceededException("Jumlah Awak harus lebih dari 0!");
        if (childAttr2 == null || childAttr2.trim().isEmpty()) throw new DepthExceededException("Tekanan Kabin (Bar) tidak boleh kosong!");
        this.childAttr1 = childAttr1;
        this.childAttr2 = childAttr2;
    }

    public double getChildAttr1() { return childAttr1; }
    public String getChildAttr2() { return childAttr2; }

    @Override
    public String infoItem() {
        return getAttr1() + " | Jumlah Awak=" + childAttr1 + " | Tekanan Kabin (Bar)=" + childAttr2;
    }
}
