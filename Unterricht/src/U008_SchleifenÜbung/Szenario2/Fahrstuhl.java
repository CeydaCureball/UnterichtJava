package U008_SchleifenÜbung.Szenario2;

public class Fahrstuhl {

    int untersteEtage;
    int obersteEtage;
    int aktuelleEtage;
    int zielEtage;



    //public Fahrstuhl(){};

    public Fahrstuhl(int lowestFloor, int highestFloor,int currFloor) {
        this.untersteEtage = lowestFloor;
        this.obersteEtage = highestFloor;
        this.aktuelleEtage = currFloor;
    }
}
