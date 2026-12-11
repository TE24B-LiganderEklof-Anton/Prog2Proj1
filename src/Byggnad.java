abstract class Byggnad{
    protected double pris;
    protected String adress;
    protected String agare;

    public Byggnad(int pris, String adress, String agare){
        this.pris = pris;
        this.adress = adress;
        this.agare = agare;
    }
    public abstract String toString();
}