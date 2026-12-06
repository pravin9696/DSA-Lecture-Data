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
		//System.out.println(d+": pushed..");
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
			//System.out.println(d+":popped..");
			return d;
		}
	}
}
class ReverseArrayUsingStack
{
	public static void showArray(int[]a)
	{
		System.out.println("--- Array elements are ---");
		for(int i=0;i<a.length;i++)
		{
			System.out.print(" "+a[i]);
		}
		System.out.println();
	}
	public static void reverseArray(int[]a)
	{
		MyStackLL obj=new MyStackLL();
		//push all array elements into stack
		for(int i=0;i<a.length;i++)
		{
			obj.push(a[i]);
		}
		
		// pop all elements from stack and store into array
		for(int i=0;i<a.length;i++)
		{
			a[i]=obj.pop();
		}
		
		
	}
	public static void main(String[]args)
	{
		int[]arr=new int[]{100,200,300,400,500};
		showArray(arr);
		reverseArray(arr);
		showArray(arr);
		
	}
}