class QueueArray
{
	int[]a;
	int front,rear,capacity;
	public QueueArray(int size)
	{
		capacity=size;
		front=rear=-1;
		a=new int[capacity];		
	}
	public boolean isEmpty()
	{
		return front==-1;
	}
	public boolean isFull()
	{
		return rear==capacity-1;
	}
	public void enqueue(int d)
	{
		if(isFull())
		{
			System.out.println("Queue is full!!!");
			return;
		}
		if(front==-1) front=0;
		rear++;
		a[rear]=d;
		System.out.println(d+":Enqueue done..");
	}
	public void dequeue()
	{
		if(isEmpty())
		{
			System.out.println("Queue is Empty!!!");
			return;
		}
		int d=a[front];
		if(front==rear)
			 front=rear=-1;
		 else
		   front++;
		 System.out.println(d+":dequeue done..");
	}
	public void display()
	{
		if(isEmpty())
		{
			System.out.println("Queue is Empty!!!");
			return;
		}
		System.out.println("----Queue is-----");
		int temp=front;
		while(temp<=rear)
		{
			System.out.print(a[temp]+" ");
			temp++;
		}
		System.out.println("\n---------");
		
		
	}
}
class QueueTemp
{
	public static void main(String[]args)
	{
		 QueueArray obj=new QueueArray(5);
		 obj.enqueue(100);
		 obj.enqueue(200);
		 obj.enqueue(300);
		 obj.enqueue(400);
		 obj.enqueue(500);
		 obj.enqueue(600);
		 obj.display();
		 obj.dequeue();
		 obj.display();
		 obj.dequeue();
		 obj.display();
		 obj.dequeue();
		 obj.display();obj.dequeue();
		 obj.display();
		 obj.dequeue();
		 obj.display();
	}
}