class MyCircularQArray
{
	int[]a;
	int front,rear;
	int size;
	public MyCircularQArray(int s)
	{ 
	 		size=s;
			a=new int[size];
			front=-1;
			rear=-1;
	}
	public boolean isEmpty()
	{
		if(front==-1)
			return true;
		else 
			return false;
	}	
	public boolean isFull()
	{
		if(((rear+1)%size)==front)
			return true;
		else
			return false;
	}
	public void enqueue(int d)
	{
	   
	}
	public int peek()
	{
	 		
	}
	public int dequeue()
	{ 
	   	
	}
	public void display()
	{
				
	}
}
class CircularQueueArrayTemp
{
	public static void main(String[]args)
	{
		 
		 MyCircularQArray obj=new MyCircularQArray();
		
	}
}