public class BeadTracker {

    // main method prints out all the distances that beads move from frame to frame
    public static void main(String[] args) {

        // read in basic experimental parameters (min, tau, delta)
        int min = Integer.parseInt(args[0]);
        double tau = Double.parseDouble(args[1]);
        double delta = Double.parseDouble(args[2]);

        // declare two pictures and two blob arrays for comparison
        Picture frame1;
        Picture frame2 = new Picture(args[3]); // read in first image (special)
        Blob[] first;
        Blob[] second;

        // loop until running out of command-line arguments, start at args[4] where
        // standardized reading-in of images begins
        for (int index = 4; index < args.length; index++) {

            // shift frames by one
            frame1 = frame2;
            frame2 = new Picture(args[index]);

            // two blob arrays store beads in two frames
            first = new BeadFinder(frame1, tau).getBeads(min);
            second = new BeadFinder(frame2, tau).getBeads(min);

            // loop through to find the shortest distance if within the length
            // of one pixel (repeat for every single element in the second array)
            for (int i = 0; i < second.length; i++) {
                double result = Double.POSITIVE_INFINITY;
                for (int j = 0; j < first.length; j++) {
                    double dist = first[j].distanceTo(second[i]);
                    if (dist < result && dist <= delta) {
                        result = dist;
                    }
                }

                // only print actual values, exclude referential infinity value
                if (result != Double.POSITIVE_INFINITY) {
                    StdOut.printf("%7.4f", result);
                    StdOut.println();
                }
            }
        }
    }
}
