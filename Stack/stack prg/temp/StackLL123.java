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
class MyStackLL
{
	Node top;	
	int size;
	  
	  //constructor
	    public MyStackLL()  //s==> size of array
		{
			top=null;
			size=0;
		}
		public boolean isEmpty()
		{
			if(top==null)
				return true;
			else
				return false;
		}
		
		public void push(int val) // used to insert element into stack
		{
			Node nn=new Node(val);
			nn.next=top;
			top=nn;
			size++;
			System.out.println(val+":pushed");
		}
		public int pop()
		{
			if(top==null)
			{
				System.out.println("Stack is empty / underflow");
				return -1;
			}
			else
			{
				int val=top.data;
				top=top.next;
				size--;
				System.out.println(val+":popped");
				return val;
			}
		}
		public int peek()
		{
			if(top==null)
			{
				System.out.println("Stack is empty / underflow");
				return -1;
			}
			else
			{
				int val=top.data;
				//top=top.next;
				//size--;
				System.out.println(val+":peek");
				return val;
			}
		}
		public void display()
		{
			if(top==null)
			{
				System.out.println("stack is empty / underflow");
			}
			else
			{
				  System.out.println("---stack elements are ----");
			  Node temp=top;
			  while(temp!=null)
			  {
				  System.out.println(temp.data+" ");
				  temp=temp.next;
			  }
			}
		}
}
class StackLL123
{
	public static void main(String[]args)
	{
		MyStackLL obj=new MyStackLL();//top=-1
		
		obj.push(100);
		obj.push(200);
		obj.display();
		obj.pop();
		obj.pop();
		obj.pop();
		obj.push(999);
		obj.pop();
		obj.display();
		
		 
	}
}