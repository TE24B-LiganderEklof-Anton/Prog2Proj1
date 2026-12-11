public class Garage extends Byggnad {
    double bilArea;
    double forradArea;
    public Garage(double pris, String adress, String agare, double bilArea, double forradArea){
        super(pris,adress,agare);
        this.bilArea = bilArea;
        this.forradArea = forradArea;
    }
    public String toString(){
        String str = super.toString();
        str += "/n Bil area:" + bilArea;
        str += "/n Förråd area:" + forradArea;
        return str;
    }
}
