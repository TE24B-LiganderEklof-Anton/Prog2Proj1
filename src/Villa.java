import java.util.ArrayList;

public class Villa extends Byggnad implements LedigAdress{
    private int antalRum;

    public Villa(double pris, String adress, String agare, int antalRum){
        super(pris,adress,agare);
        this.antalRum = antalRum;
    }

    @Override 
    public String toString(){
        String str = super.toString();
        str += "/n antalRum:" + antalRum;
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
