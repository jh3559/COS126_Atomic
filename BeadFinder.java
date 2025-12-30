public class BeadFinder {

    // keep track of whether visited
    private boolean[][] visited;
    // keep track of whether identified as a foreground pixel
    private boolean[][] bright;
    // queue of identified blobs
    private Queue<Blob> queue = new Queue<>();
    // height and width
    private int rows, cols;

    // finds all blobs in the specified picture using luminance threshold tau
    public BeadFinder(Picture picture, double tau) {

        // read in height and width
        rows = picture.height();
        cols = picture.width();

        // initialize two boolean arrays to correct size
        visited = new boolean[cols][rows];
        bright = new boolean[cols][rows];

        // loop through pixels, update bright[][] to true if luminance >= tau
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                bright[col][row] = Luminance.intensity(picture.get(col, row)) >= tau;
            }
        }

        // loop again with updated bright[][], call recursive function for every
        // new blob discovered
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {

                // if already checked or not a foreground pixel, skip
                if (visited[col][row] || !bright[col][row]) continue;

                // for previously unvisited foreground pixels, create new blob
                // and use dfs() to add all pixels in that blob
                Blob thisblob = new Blob();
                dfs(thisblob, col, row);

                queue.enqueue(thisblob); // after identifying blob, add to queue
            }
        }
    }

    // helper function that adds neighboring foreground pixels to the current blob
    private void dfs(Blob blob, int col, int row) {

        // if col, row out of bounds for boolean arrays, simply return
        if (col < 0 || col > cols - 1) return;
        if (row < 0 || row > rows - 1) return;

        if (visited[col][row]) return; // if visited, return
        if (!bright[col][row]) return; // if not a foreground pixel, return

        visited[col][row] = true; // update to visited
        blob.add(col, row); // add current pixel to blob

        // call itself to four neighboring pixels as long as the current pixel
        // is not on the border
        if (col != 0) {
            dfs(blob, col - 1, row);
        }
        if (col != cols - 1) {
            dfs(blob, col + 1, row);
        }
        if (row != 0) {
            dfs(blob, col, row - 1);
        }
        if (row != rows - 1) {
            dfs(blob, col, row + 1);
        }
    }

    // returns all beads (blobs with >= min pixels)
    public Blob[] getBeads(int min) {

        // initialize array to correct length using helper function
        Blob[] result = new Blob[numOfBeads(min)];

        // loop through queue and update when blob size is good, increment index
        // to put them into the array
        int index = 0;
        for (Blob thisblob : queue) {
            if (thisblob.mass() >= min) {
                result[index] = thisblob;
                index++;
            }
        }
        return result;
    }

    // helper function that determines the length of the array in getBeads
    private int numOfBeads(int min) {
        int count = 0;

        // loop through the queue, increment if blob size is good
        for (Blob thisblob : queue) {
            if (thisblob.mass() >= min) {
                count++;
            }
        }
        return count;
    }

    // test constructor and instance method
    public static void main(String[] args) {

        // read in basic experimental parameters (min and tau)
        int min = Integer.parseInt(args[0]);
        double tau = Double.parseDouble(args[1]);

        Picture pic = new Picture(args[2]); // use Picture object to store the image

        BeadFinder test = new BeadFinder(pic, tau); // test constructor

        Blob[] result = test.getBeads(min); // test getBeads()

        // print out array by element to compare with expected result
        for (int i = 0; i < result.length; i++) {
            StdOut.println(result[i]);
        }
    }
}
