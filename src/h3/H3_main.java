package h3;

public class H3_main {

	public static void main(String[] args) {
		int max = 10;      
        int fix = 10;       
        int wartend = 5; 

        boolean istVoll;   

        int freiePlaetze = max - fix;

        if (freiePlaetze > 0 && wartend > 0) {
            int platzVergeben = Math.min(freiePlaetze, wartend);
            fix += platzVergeben;
            wartend -= platzVergeben;
        }

        istVoll = (fix == max);

        System.out.println("Fixplätze vergeben: " + fix);
        System.out.println("Warteliste noch: " + wartend);
        System.out.println("Ist die Veranstaltung voll? " + istVoll);		

	}

}
