// NumberSequenceTest.java

/****************************************************************

NumberSequenceTest is a test program for the classes
ArrayNumberSequence and LinkedNumberSequence.

Author
Fadil Galjic

****************************************************************/

import java.util.Arrays;

import static java.lang.System.out;

class NumberSequenceTest
{
    public static void main (String[] args)
    {
		double[] realNumbers = {8.0, 2.0, 16.0, 5.0, 1.0, 12.0, 4.0};
        NumberSequence sequence = null;
        // sequence = new ArrayNumberSequence(realNumbers);
        sequence = new LinkedNumberSequence(realNumbers);
        out.println("the sequence:");
        out.println(sequence);
        out.println();
        out.println(sequence.length());
        out.println(sequence.upperBound());
        out.println(sequence.lowerBound());
        out.println();
        out.println(sequence.isDecreasing());
        out.println(sequence.isIncreasing());
        out.println(sequence.contains(16));
        out.println();
        sequence.add(32);
        out.println(sequence);
        sequence.insert(7,0);
        out.println(sequence);
        sequence.removeAt(7);
        out.println(sequence);
        for (double number: sequence.asArray())
            out.print(number+" ");

        // add code here
    }
}