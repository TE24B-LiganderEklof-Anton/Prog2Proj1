static int getInputInt(int minValue, int maxValue) {
    boolean validAnswer = false;
    String answerString = "";
    int answerInt = 0;
    while (!validAnswer) {
        answerString = IO.readln();
        try {
            answerInt = Integer.parseInt(answerString);
            if (answerInt > maxValue || answerInt < minValue) {
                IO.println("Svaret måste vara mellan " + minValue + " och "
                        + maxValue + ". Försök igen:");
            } else {
                validAnswer = true;
            }
        } catch (Exception e) {
            IO.println("Ogiltigt Svar. Svaret måste bestå av endast siffror. Försök igen:");
        }
    }
    return answerInt;
}

static void skrivStringArray(String[] array) {
    for (int i = 0; i < array.length; i++) {
        IO.println(i + 1 + ":" + array[i]);
    }
}

static int fraga(String[] options) {
    skrivStringArray(options);
    IO.println("Val:");
    int choice = getInputInt(1, options.length);
    return choice;
}

static String[] alternativ = {
    "Lägg till bästälnning"
    ,"Ta bort bäställning"
    ,"Lista bäställningar"
    ,"Visa vinst"
};
static String[] byggnadsTyper = {
    "Villa"
    ,"Radhus"
    ,"Garage"
};
public void main(){
    BastallningsSystem bastallningsSystem = new BastallningsSystem();

    while (true){
        int val = fraga(alternativ);
        
        switch (val) {
            case 1 -> {
                Byggnad bastallning;
                IO.println("Ange Pris:");
            }
            case 2 -> {

            }
            case 3 -> {

            }
            case 4 -> {

            }
        }
    }
}
