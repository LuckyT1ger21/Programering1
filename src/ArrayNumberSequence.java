// ArrayNumberSequence.java

import static java.lang.System.out;

/****************************************************************

ArrayNumberSequence represents a sequence of real numbers.
Such a sequence is defined by the interface NumberSequence.
The class uses an array to store the numbers in the sequence.

Author
Fadil Galjic

****************************************************************/

public class ArrayNumberSequence implements NumberSequence
{
	// numbers in the sequence
    private double[] numbers;

    // create the sequence
    public ArrayNumberSequence (double[] numbers)
    {
		if (numbers.length < 2)
		    throw new IllegalArgumentException("not a sequence");

		this.numbers = new double[numbers.length];
		for (int i = 0; i < numbers.length; i++)
		    this.numbers[i] = numbers[i];
	}

    // toString returns the character string representing this
    // sequence
	public String toString ()
	{
		String s = "";
		for (int i = 0; i < numbers.length - 1; i++)
		    s = s + numbers[i] + ", ";
		s = s + numbers[numbers.length - 1];

		return s;
	}

    // add code here

    @Override
    public int length() {
        return this.numbers.length;
    }

    @Override
    public double upperBound() {
        double highestNumber=this.numbers[0];
        for (double number : this.numbers)
        {
         highestNumber = (number > highestNumber) ? number : highestNumber;
        }
        return highestNumber;
    }

    @Override
    public double lowerBound() {
        double lowestNumber=this.numbers[0];
        for (double number : this.numbers)
        {
            lowestNumber = (number < lowestNumber) ? number : lowestNumber;
        }
        return lowestNumber;
    }

    @Override
    public double numberAt(int position) throws IndexOutOfBoundsException {
        if (position < 0 || position >= this.numbers.length){
            throw new IndexOutOfBoundsException();
        }
        return this.numbers[position];
    }

    @Override
    public int positionOf(double number) {
        for (int i = 0; i < this.numbers.length; i++)
        {
            if (this.numbers[i] == number)
                return i;
        }
        return -1;
    }

    @Override
    public boolean isIncreasing() {
        double lastNumber=this.numbers[0];
        for (int i = 1; i < this.numbers.length; i++)
        {
            if (this.numbers[i] <= lastNumber)
            {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isDecreasing() {
        double lastNumber=this.numbers[0];
        for (int i = 1; i < this.numbers.length; i++)
        {
            if (this.numbers[i] >= lastNumber)
            {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean contains(double number) {
        for (double aNumber: this.numbers)
        {
            if (aNumber == number)
                return true;
        }
        return false;
    }

    @Override
    public void add(double number) {
    double[] newNumbers = new double[this.numbers.length + 1];
    for (int i = 0; i < this.numbers.length; i++)
            newNumbers[i] = this.numbers[i];
    newNumbers[this.numbers.length] = number;
    this.numbers = newNumbers;
    }

    @Override
    public void insert(int position, double number) throws IndexOutOfBoundsException {
        if (position < 0 || position > this.numbers.length)
            throw new IndexOutOfBoundsException();
        double[] newNumbers = new double[this.numbers.length + 1];
        for (int i = 0; i <= this.numbers.length; i++)
        {
            if (i == position)
            {
                newNumbers[i]=number;
            }
            else if (i>position){
            newNumbers[i] = this.numbers[i-1];
            }
            else
            {
                newNumbers[i]=this.numbers[i];
            }
        }
        this.numbers = newNumbers;
    }

    @Override
    public void removeAt(int position) throws IndexOutOfBoundsException, IllegalStateException {
        if (this.numbers.length <= 2)
        {
            throw new IllegalStateException();
        }
        if (position < 0 || position >= this.numbers.length)
            throw new IndexOutOfBoundsException();
        double[] newNumbers = new double[this.numbers.length - 1];
        for (int i = 0; i < this.numbers.length-1; i++)
        {
            if  (i == position)
            {
                newNumbers[i]=this.numbers[i+1];
            }
            if (i>position){
                newNumbers[i] = this.numbers[i+1];
            }
            else if  (i<position)
            {
                newNumbers[i]=this.numbers[i];
            }
        }
        this.numbers = newNumbers;
    }

    @Override
    public double[] asArray() {
        return this.numbers;
    }
}