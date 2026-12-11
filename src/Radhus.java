import java.util.ArrayList;

public class Radhus extends Byggnad implements LedigAdress
{
    private int antalRum;
    private int rad;

    public Radhus(double pris, String adress, String agare, int antalRum, int rad){
        super(pris,adress,agare);
        this.antalRum = antalRum;
        this.rad = rad;
    }

    @Override 
    public String toString(){
        String str = super.toString();
        str += "/n antalRum:" + antalRum;
        str += "/n rad:" + rad;
        return str;
    }

    @Override
    public boolean adressArLedig(ArrayList<Byggnad> bastallningar) {
        boolean ledig = true;
        for (Byggnad byggnad : bastallningar) {
            if (byggnad.adress == adress) {
                ledig = false;
                break;
            }
        }
        return ledig;
    }
    

}
