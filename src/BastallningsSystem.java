import java.util.ArrayList;

public class BastallningsSystem {
    private ArrayList<Byggnad> bastallningar = new ArrayList<>();
   
    public void listaBastallningar(){
        for (Byggnad bastallning : bastallningar) {
            IO.println(bastallning.toString());
        }
    }
    public double beraknaVinst(){
        double vinst = 0;
        for (Byggnad bastallning : bastallningar) {
            vinst += bastallning.pris;
        }
        return vinst;
    }
    public void avBastall(Byggnad bastallning){
        bastallningar.remove(bastallning);
    }
    public void bastall(Byggnad bastallning){
        bastallningar.add(bastallning);
    }
    public ArrayList<Byggnad> getBastallningar(){
        return  bastallningar;
    }

}
