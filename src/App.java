static double getInputDouble(double minValue, double maxValue) {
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
    int choice = (int) getInputDouble(1, options.length);
    return choice;
}

static String[] alternativ = {
        "Lägg till bästälnning", "Ta bort bäställning", "Lista bäställningar", "Visa vinst"
};
static String[] byggnadsTyper = {
        "Villa", "Radhus", "Garage"
};

public void main() {
    BastallningsSystem bastallningsSystem = new BastallningsSystem();

    while (true) {
        int val = fraga(alternativ);

        switch (val) {
            case 1 -> {
                Byggnad bastallning;

                IO.println("Ange Byggnadtyp:");
                int typ = fraga(byggnadsTyper);

                IO.println("Ange Pris:");
                double pris = getInputDouble(Double.MIN_VALUE, Double.MAX_VALUE);
                IO.println("Ange Adress:");
                String adress = IO.readln();
                IO.println("Ange Ägare:");
                String agare = IO.readln();

                switch (typ) {
                    case 1 -> {
                        IO.println("Ange Antal Rum:");
                        int antalRum = (int)getInputDouble(1, Double.MAX_VALUE);
                        bastallning = new Villa(pris, adress, agare, antalRum);
                    }
                    case 2 -> {
                        IO.println("Ange Antal Rum:");
                        int antalRum = (int)getInputDouble(1, Double.MAX_VALUE);
                        IO.println("Ange Rad:");
                        int rad = (int)getInputDouble(1, Double.MAX_VALUE);
                        bastallning = new Radhus(pris, adress, agare, antalRum, rad);
                    }
                    case 3 -> {
                        IO.println("Ange Bil Area");
                        double bilArea = getInputDouble(0, Double.MAX_VALUE);
                        IO.println("Ange Förråd Area");
                        double forradArea = getInputDouble(0, Double.MAX_VALUE);
                        bastallning = new Garage(pris, adress, agare, bilArea, forradArea);
                    }
                }

                bastallningsSystem.bastall(bastallning);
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
