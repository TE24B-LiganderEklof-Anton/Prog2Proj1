abstract class Byggnad{
    protected double pris;
    protected String adress;
    protected String agare;

    public Byggnad(int pris, String adress, String agare){
        this.pris = pris;
        this.adress = adress;
        this.agare = agare;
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