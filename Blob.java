public class Blob {

    // coordinates of the center of mass
    private double cx, cy;
    // number of pixels in a blob
    private int mass;

    // creates an empty blob, cx and cy initialized to NaN
    public Blob() {
        mass = 0;
        cx = Double.NaN;
        cy = Double.NaN;
    }

    // adds pixel (x, y) to this blob
    public void add(int x, int y) {
        int newmass = mass + 1;

        // if empty, can't do regular multiplication, set cx, cy to x, y
        // (cast to double)
        if (mass == 0) {
            cx = 1.0 * x;
            cy = 1.0 * y;
        }
        else {

            // calculate sum, add new x, and divide by new mass
            cx = (cx * mass + x) / newmass;
            cy = (cy * mass + y) / newmass;
        }

        // update mass
        mass = newmass;
    }

    // number of pixels added to this blob
    public int mass() {
        return mass;
    }

    // Euclidean distance between the centers of mass of the two blobs, return
    // NaN if any one is empty
    public double distanceTo(Blob that) {
        if (this.mass == 0 || that.mass == 0) return Double.NaN;
        double deltax = this.cx - that.cx;
        double deltay = this.cy - that.cy;
        return Math.sqrt(deltax * deltax + deltay * deltay);
    }

    // string representation of this blob
    public String toString() {
        return String.format("%2d (%8.4f, %8.4f)", mass, cx, cy);
    }

    // tests this class by directly calling all instance methods
    public static void main(String[] args) {

        // create new testing objects
        Blob test1 = new Blob();
        Blob test2 = new Blob();

        // test add() and implicitly toString()
        StdOut.println("Test 1: should print");
        StdOut.println(" 2 (  0.0000,   0.0000)");
        test1.add(1, 1);
        test1.add(-1, -1);
        StdOut.println(test1);

        // test corner case for when blob is empty
        StdOut.println("Test 2: should print");
        StdOut.println(" 0 (     NaN,      NaN)");
        StdOut.println(test2);

        // test distanceTo()
        StdOut.println("Test 3: should print 2.0");
        test2.add(2, 0);
        StdOut.println(test1.distanceTo(test2));

        // test mass()
        StdOut.println("Test 4: should print 1");
        StdOut.println(test2.mass());
    }
}
