public class Avogadro {

    // main method to calculate Avogadro's number and the Boltzmann constant
    public static void main(String[] args) {

        // basic constants
        double M_PER_PIXEL = 0.175E-6; // meters per pixel
        int ABSOLUTE_TEMP = 297; // absolute temperature
        double VISCOCITY = 9.135E-4; // viscosity of water at room temperature
        double BEAD_RADIUS = 0.5E-6; // radius of bead
        double UNIVERSAL_GAS_CONSTANT = 8.31446; // universal gas constant

        // calculate sum of radius squared and keep track of the number of terms
        double sum = 0.0;
        int count = 0;
        while (!StdIn.isEmpty()) {

            // increment value squared (after conversion)
            sum += Math.pow(StdIn.readDouble() * M_PER_PIXEL, 2);
            count++;
        }

        // calculate sigma squared or in this case D
        double d = sum / 2 / count;

        // calculate two values using given formulas
        double boltzmann = 6 * Math.PI * VISCOCITY * BEAD_RADIUS * d / ABSOLUTE_TEMP;
        double avocado = UNIVERSAL_GAS_CONSTANT / boltzmann;

        // print results
        StdOut.printf("Boltzmann = %.4e", boltzmann);
        StdOut.println();
        StdOut.printf("Avogadro  = %.4e", avocado);
        StdOut.println();
    }
}
