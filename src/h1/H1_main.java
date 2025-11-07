package h1;

public class H1_main {

	public static void main(String[] args) {
		
        double guthaben = -50.0;
        double monEingang = 60.0;
        int rating = -1;
        boolean warnhinweis = false;
        boolean negativ = false;

        if (guthaben < 0) {
            negativ = true;
        } else {
            negativ = false;
        }

        if (guthaben > 0) {
            rating += 3;
        } else if (guthaben == 0) {
            rating += 2;
        } else { 
            if (Math.abs(monEingang) >= Math.abs(guthaben)) {
                rating += 1;
            } else {
                rating -= 1;
            }
        }

        if (guthaben < 0 && Math.abs(monEingang) < Math.abs(guthaben) && rating < 0) {
            warnhinweis = true;
        } else {
            warnhinweis = false;
        }

        System.out.println("negativ: " + negativ);
        System.out.println("rating: " + rating);
        System.out.println("warnhinweis: " + warnhinweis);

	}

}
