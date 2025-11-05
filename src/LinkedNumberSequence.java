// LinkedNumberSequence.java

/****************************************************************

LinkedNumberSequence represents a sequence of real numbers.
Such a sequence is defined by the interface NumberSequence.
The class uses linked nodes to store the numbers in the sequence.

Author
Fadil Galjic

****************************************************************/

public class LinkedNumberSequence implements NumberSequence
{
    private class Node
	{
		public double number;
		public Node next;

		public Node (double number)
		{
			this.number = number;
			next = null;
		}
	}

	// the first node in the node-sequence
    private Node first;

    // create the sequence
    public LinkedNumberSequence (double[] numbers)
    {
		if (numbers.length < 2)
		    throw new IllegalArgumentException("not a sequence");

        first = new Node(numbers[0]);
        Node n = first;
		for (int i = 1; i < numbers.length; i++)
		{
			n.next = new Node(numbers[i]);
			n = n.next;
		}
	}

    // toString returns the character string representing this
    // sequence
	public String toString ()
	{
		String s = "";
		Node n = first;
		while (n.next != null)
		{
		    s = s + n.number + ", ";
		    n = n.next;
		}
		s = s + n.number;

		return s;
	}

    // add code here
    @Override
    public int length() {
        int length = 1;
        Node n = first;
        while (n.next != null)
        {
            n = n.next;
            length++;
        }
        return length;
    }

    @Override
    public double upperBound() {
        Node n = first;
        double upperBound = first.number;
        while (n.next != null) {
            upperBound = (upperBound > n.next.number) ? upperBound : n.next.number;
            n=n.next;
        }
        return upperBound;
    }

    @Override
    public double lowerBound() {
        Node n = first;
        double upperBound = first.number;
        while (n.next != null) {
            upperBound = (upperBound < n.next.number) ? upperBound : n.next.number;
            n=n.next;
        }
        return upperBound;
    }

    @Override
    public double numberAt(int position) throws IndexOutOfBoundsException {
        Node n = first;
        for (int i = 0; i < position; i++)
        {
            n = n.next;
        }
        if (n == null)
            throw new IndexOutOfBoundsException();
        return first.number;
    }

    @Override
    public int positionOf(double number) {
        Node n = first;
        int i=0;
        while (n.next != null){
            if (n.next.number == number)
                return i;
            n = n.next;
            i++;
        }
        return -1;
    }

    @Override
    public boolean isIncreasing() {
        Node n = first;
        double number = first.number;
        while (n.next != null){
            if(n.next.number <= number)
                return false;
            n=n.next;}
        return true;
    }

    @Override
    public boolean isDecreasing() {
        Node n = first;
        double number = first.number;
        while (n.next != null){
            if(n.next.number >= number)
                return false;
            n=n.next;}
        return true;
    }

    @Override
    public boolean contains(double number) {
        Node n = first;
        while (n.next != null)
        {
            if (n.next.number == number)
                return true;
            n = n.next;
        }
        return false;
    }

    @Override
    public void add(double number) {
        Node n = first;
        Node newNode = new Node(number);
        while (n.next != null)
        {
            n = n.next;
        }
        n.next = newNode;
    }

    @Override
    public void insert(int position, double number) throws IndexOutOfBoundsException {
        if (position < 0 || position > length())
            throw new IndexOutOfBoundsException();
        Node n = first;
        Node newNode = new Node(number);
        if  (position == 0)
        {
            newNode.next = first;
            first = newNode;
            return;
        }
        for (int i =0; i+1 < position; i++)
        {
            n = n.next;
        }
        Node temp = n.next;
        n.next = newNode;
        n.next.next = temp;
    }

    @Override
    public void removeAt(int position) throws IndexOutOfBoundsException, IllegalStateException {
        if (position < 0 || position > length())
            throw new IndexOutOfBoundsException();
        Node n = first;
        int i =0;
        while (n.next != null)
        {
            if (i+1==position)
            {
                n.next = n.next.next;
                return;
            }
            n = n.next;
            i++;
        }
        if (i<=2)
            throw new IllegalStateException();

    }

    @Override
    public double[] asArray() {
        Node n = first;
        double[] array = new double[this.length()];
        for (int i = 0; i < this.length(); i++)
        {
            array[i] = n.number;
            n = n.next;
        }
        return array;
    }
}