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
class MyQueueLL
{
	Node front;
	Node rear;
	 int count;
	  public MyQueueLL()
	  {
		  front=null;
		  rear=null;
		  count=0;
	  }
	  public boolean isEmpty()
	  {
		 if(front==null)
		 {
			 return true;
		 }			 
		 else			 
			 {
				 return false;
			 }
	  }
	 
	  public void enqueue(int d)
	  {
		  Node nn=new Node(d);
		  if(rear==null)// queue is empty
		  {
			  front=nn;
			  rear=nn;
		  }
		  else
		  {
			  rear.next=nn;
			  rear=nn;
		  }
		  System.out.println(d+":enqueue done.");
		  
	  }
	  public int dequeue()
	  {
		  if(isEmpty())
		  {
			  System.out.println("Queue is Empty / underflow!!!");
			  return -1;
		  }
		  else
		  {
			  int data=front.data;
			  if(front==rear) // queue having only one element
			  {
				  front=null;
				  rear=null;
			  }
			  else
			  {
				   front=front.next;				  
			  }
			   System.out.println(data+" dequeue done");
			   return data;
		  }
		  
	  }
	  public void display()
	  {
		   if(isEmpty())
		  {
			  System.out.println("Queue is Empty / underflow!!!");
			 
		  }
		  else
		  {
			   System.out.println("------ Queue Elements are -----");
			   Node curr=front;
			   while(curr!=null)
			   {
				   int data=curr.data;
				   curr=curr.next;
				   System.out.print(" "+data);
			   }			   
			   System.out.println("\n-----------------------------");
		  }
	  }
	  public int peek()
	  {
		   if(isEmpty())
		  {
			  System.out.println("Queue is Empty / underflow!!!");
			  return -1;
		  }
		  else
		  {
			   int data=front.data;
			    System.out.println(data+" peek done");
			   return data;
		  }
	  }
	  
	
}

class QueueLL
{
	public static void main(String[]args)
	{
		MyQueueLL obj=new MyQueueLL();
		obj.enqueue(100);
		obj.enqueue(200);
		obj.enqueue(300);
		obj.enqueue(400);
		obj.display();
		obj.dequeue();
		obj.display();
		obj.dequeue();
		obj.display();
		obj.dequeue();
		obj.display();
		obj.dequeue();
		obj.display();
		
		
		
	}
}