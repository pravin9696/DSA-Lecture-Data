class CQArray
{
	int []a;
	int size;
	int front,rear;
	 public CQArray(int s)
	 {
		 size=s;
		 a=new int[size];
		 front=-1;
		 rear=-1;
	 }
	 public boolean isFull()
	 {
		 if((rear+1)%size ==front)
		 {
			 return true;
		 }
		 else
		 {
			 return false;
		 }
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
	 public int dequeue()
	 {
		 if(isEmpty())
		 {
			 System.out.println("Q is empty / underflow!!!");
			 return -1;
		 } 
		 else
		 {
			 int d=a[front];
			 if(front==rear)
			 {
				 front=-1;
				 rear=-1;
			 }
			 else
			 {
				 front=(front+1)%size;
			 }
			  System.out.println(d+" dequeue done...");
			  return d;
		 }
	 }
	 public void enqueue(int d)
	 {
		 if(isFull())
		 {
			 System.out.println("Q is full / overflow!!!");
		 }
		 else
		 {
			 if(front==-1)//q is empty
			 {
				 front=0;		     
			 }
			  rear=(rear+1)%size;
			  a[rear]=d;
			  System.out.println(d+": enqueue done  front ="+front+"  rear ="+rear);
		 }
	 }
}
class CircularQueueDemo
{
	public static void main(String[]args)
	{
		CQArray obj=new CQArray(5);
		obj.enqueue(100);
		obj.enqueue(200);
		obj.dequeue();
		obj.dequeue();
		
	}
}