class MyQueueArray
{
	int[]a;//to handle queue elements
	
     int front;
	 int rear;
	 int size;
	 public MyQueueArray(int s)
	 {
		 size =s;
		 a=new int[size];
		 rear=-1;
		 front=-1;
	 }
	   public boolean isEmpty()
	   {
		   if(front==-1)
		   {
			   return true;
		   }
		   else
		   {
			   return false;
		   }  		     
	   }
	   public boolean isFull()
	   {
		   if(rear==size-1)
		   {
			   return true;
		   }
		   else
			   return false;
	   }
	   public void display()
	   {
		   if(isEmpty()==true)
		   {
			   System.out.println("Queue is empty / underflow");
		   }
		   else
		   {
			   System.out.println("---- queue elements  ---");
			   int curr=front;
			   while(curr<=rear)
			   {
				   System.out.print(" "+a[curr]);
				   curr++;
			   }
			   System.out.println("\n-----------------------");
		   }
	   }
	   public void enqueue(int data)
	   {
		   if(isFull()==true)
		   {
			   System.out.println("Queue is full/overflow...");
			   
		   }
		   else
		   {
			   if(front==-1)
			   {
				   front=0;
			   }
			   rear++;
			   a[rear]=data;
			    System.out.println(data+":enqueue done.");
		   }
	   }
	   public int dequeue()
	   {
		   if(isEmpty()==true)
		   {
			   System.out.println("Queue is empty / underflow");
			   return -1;
		   }
		   else
		   {
			   int data=a[front];
			   if(front==rear)
			   {
				   front=-1;
			        rear=-1;
			   }
			   else
			   {
				   front=front+1;
				   //front++;
			   }
			   System.out.println(data+" dequeue done..");
			   return data;
		   }
	   }
}
class QueueArray
{
	public static void main(String[]args)
	{
		  MyQueueArray obj=new MyQueueArray(5);
		  obj.enqueue(100);
		  obj.enqueue(200);
		  obj.enqueue(300);
		  obj.enqueue(400);
		  obj.enqueue(500);
		  obj.enqueue(600);
		  obj.display();
		  obj.dequeue();//100 remove
		  obj.dequeue();//200 remove
		   obj.dequeue();//300
		  obj.dequeue();//400
		  obj.dequeue();
		  obj.dequeue();
	}
}