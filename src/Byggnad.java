abstract class Byggnad{
    protected double pris;
    protected String adress;
    protected String agare;

    public Byggnad(double pris, String adress, String agare){
        this.pris = pris;
        this.adress = adress.toLowerCase();
        this.agare = agare.toLowerCase();
    }
    public String toString(){
        String str = 
        "Villa"
        +"/n Pris:"+pris
        +"/n Adress:"+adress
        +"/n agare:"+agare
        ;
        return str;
    };
}