Final Programming Project: Atomic Nature of Matter

/**********************************************************************
 * Approximate number of hours to complete this assignment            *
 **********************************************************************/

Number of hours: 5


/**************************************************************************
 *  The input size n for BeadTracker is the product of the number of      *
 *  pixels per frame and the number of frames. What is the estimated      *
 *  running time (in seconds) of BeadTracker as a function of n?          *
 *  Justify your answer with empirical data and explain how you used it.  *
 *  Your answer should be of the form a*n^b where b is an integer.        *
 **************************************************************************/
Data: (all images used are 640 * 480)
frames          n           time (s)
100          30720000        0.980
200          61440000        1.668
400         122880000        3.089
800         245760000        5.836
1600        491520000        10.926
3200        983040000        21.457
6400       1966090000        42.646

Doubling n results in the doubling of time. We can therefore predict the running
time to be linear. The formula therefore becomes t = a * n. By dividing t by n
(using highest t and n to produce the most accurate scalable result), I get
a = 2.169E-8.

Thus, t = 2.169E-8 * n.

/**********************************************************************
 *  Did you encounter any serious problems? If so, please describe.
 **********************************************************************/

No



/**************************************************************************
 *  List any other comments here.                                         *
 **************************************************************************/

NA
