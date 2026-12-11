public class Villa extends Byggnad {
    private int antalRum;

    public Villa(int pris, String adress, String agare, int antalRum){
        super(pris,adress,agare);
        this.antalRum = antalRum;
    }

    public String toString(){
        String str = super.toString();
        str += "/n antalRum:" + antalRum;
        return str;
    }
}
