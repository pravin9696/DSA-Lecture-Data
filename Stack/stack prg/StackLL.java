/*
   Stack using Linked List
*/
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
	public MyStackLL()
	{
		top=null;
		size=0;		
	}
	public void push(int d)//200
	{
		//step 1 create new node nn
		
		Node nn=new Node(d);
		//step 2
		nn.next=top;
		top=nn;
		size++;
		System.out.println(d+": pushed..");
	}
	public boolean isEmpty()
	{
		if(top==null)
		{
			return true;
		}
		else
		{
			return false;
		}
	}
	public void display()
	{
		System.out.println("Total Size of Stack is "+size);
		if(isEmpty()==true)
		{
			System.out.println("Stack is empty/ underflow!!!");
		}
		else			
			{
				System.out.println("\n---- stack elements are ----");
				
				Node curr=top;
				while(curr!=null)
				{
					System.out.println(curr.data);
					curr=curr.next;
				}
				System.out.println("-----------------------------");
			}
	}
	public int pop()
	{
	  if(isEmpty()==true)
		{
			System.out.println("Stack is empty/ underflow!!!");
			return -1;
		}	
		else
		{
			int d=top.data;
			top=top.next;
			System.out.println(d+":popped..");
			return d;
		}
	}
}
class StackLL
{
	public static void main(String[]args)
	{
		MyStackLL obj=new MyStackLL();
		obj.push(100);
		obj.push(200);
		obj.display();
		obj.pop();
		obj.pop();
		obj.pop();
	}
}