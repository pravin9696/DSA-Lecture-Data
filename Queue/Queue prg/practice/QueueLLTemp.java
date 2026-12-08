class Node
{
	int data;
	Node next;
	public Node(int d)
	{
		data=d;
		next=null;
	}
}
class QueueLL
{
	Node front;
	Node rear;
	int size;
	
	public QueueLL()
	{ 
	  front=null;
	  rear=null;
	  size=0;			
	}
	public boolean isEmpty()
	{
		if (front==null)
			return true;
		   else
			  return false;
	}	
	public void enqueue(int d)
	{
	    Node nn=new Node(d);
		if(front==null)// queue is empty
		{
			front=nn;
			rear=nn;
		}
		else
		{
		 rear.next=nn;
		 nn=rear;
		}
		 System.out.println(d+": enqueue done..");
		
	}
	public int peek()
	{
	 if(front==null)
		{
			System.out.println("Queue is empty / underflow!!");
			return -1;
		}
		else
		{
			int data=front.data;
			System.out.println(data+": peek ..");
			return data;
			
		}			
	}
	public int dequeue()
	{ 
	    if(front==null)
		{
			System.out.println("Queue is empty / underflow!!");
			return -1;
		}
		else
		{
			int data=front.data;
			if(front.next==null)//only one node in Queue
			{
				front=null;
				rear=null;
			}
			else
			{
				front=front.next;
			}
			System.out.println(data+": dequeue ..");
			return data;
		}
		
	}
	public void display()
	{
		 if(front==null)
		{
			System.out.println("Queue is empty / underflow!!");			
		}
		else
		{
			Node temp=front;
			System.out.println("---- Queue elements are----");
			while(temp!=null)
			{
				System.out.print(" "+temp.data);
				temp=temp.next;
			}
			System.out.println("\n--------------------------");
		}
		
		
	}
}
class QueueLLTemp
{
	public static void main(String[]args)
	{
		 
		 QueueLL obj=new QueueLL();
		// obj.enqueue(100);
		// obj.enqueue(200);
		 obj.display();
		 obj.peek();
		 obj.peek();
		 obj.peek();
	}
}