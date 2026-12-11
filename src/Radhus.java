public class Radhus extends Byggnad{
    private int antalRum;
    private int rad;

    public Radhus(int pris, String adress, String agare, int antalRum, int rad){
        super(pris,adress,agare);
        this.antalRum = antalRum;
        this.rad = rad;
    }

    public String toString(){
        String str = super.toString();
        str += "/n antalRum:" + antalRum;
        str += "/n rad:" + rad;
        return str;
    }


}
