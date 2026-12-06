class MyStackArray
{
	int[]arr;  //array of 5
	int top;  // 2
	int size;// 5
	  
	  //constructor
	    public MyStackArray(int s)  //s==> size of array
		{
			arr=new int[s];
			size=s;
			top=-1; // -1 stack in empty
		}
		public boolean isEmpty()
		{
			if(top==-1)
			{
				return true;
			}
			else
			{
				return false;
			}
			// return top==-1;
		}
		public boolean isFull()
		{
			if(top==size-1)  //stack is full
			{
				return true;
			}
			else
			{
				return false;
			}
		}
		public void push(int val) // used to insert element into stack
		{
			if(isFull()==true)
			{
				System.out.println("Stack is Full.  push not possible..");				
			}
			else
			{
				top=top+1;
				arr[top]=val;
				System.out.println("push of"+val+" done...");	
			}
		}
		public int pop()
		{
			if(isEmpty())
			{
				System.out.println("Stack is empty!!!");
				return -1;
			}
			else
			{
				int d=arr[top];
				top--;
				System.out.println(d+": pop done");
				return d;				
			}
		}
		public int peek()
		{
			if(isEmpty())
			{
				System.out.println("Stack is empty!!!");
				return -1;
			}
			else
			{
				int d=arr[top];
				//top--;
				System.out.println(d+": peek done");
				return d;				
			}
		}
}
class StackArray123
{
	public static void main(String[]args)
	{
		MyStackArray obj=new MyStackArray(5);//top=-1
		
		obj.push(100);
		obj.push(200);
		obj.peek();
		obj.peek();
		obj.peek();
		obj.push(999);
		obj.peek();
		
		 
	}
}