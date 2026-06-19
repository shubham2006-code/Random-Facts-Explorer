
public class CatFact{

    private String fact;
    private int length;

 
    public CatFact() {
    }

    public String getFact() {
        return fact;
    }

    public int getLength() {
        return length;
    }

  
    public boolean isLengthAccurate() {
        return fact != null && fact.length() == length;
    }

    @Override
    public String toString() {
        return "CatFact{fact='" + fact + "', length=" + length + "}";
    }
}