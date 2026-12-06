class MyStackArray
{
	int[]arr;  //array of 10
	int top;  // 2
	int size;// 10
	  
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
		public void push(int val) // used to insert element into stack100
		{
			if(isFull()==true)
			{
				System.out.println("Stack is Full /overflow.  push not possible..");				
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
			if(isEmpty()==true)
			{
				System.out.println("Stack is empty/ underflow");
				return -1; //-1 no element from stack  other than -1 element from stack
			}
			else
			{
				int temp;
				temp=arr[top];
				top=top-1;
				System.out.println(temp+":popped..");
				return temp;
			}
		}
		public int peek()
		{
			if(isEmpty()==true)
			{
				System.out.println("Stack is empty/ underflow");
				return -1; //-1 no element from stack  other than -1 element from stack
			}
			else
			{
				int temp=arr[top];
				System.out.println(temp+":peeked..");
				return temp;
			}
		}
		public void display()
		{
			if(isEmpty()==true)
			{
				System.out.println("Stack is empty/ underflow");				
			}
			else
			{
				System.out.println("\n---- stack elements are ----");
				int curr=top;//curr ==> current element index
				while(curr!=-1)
				{
				System.out.println(arr[curr]);	
				curr--;
				}
				System.out.println("-----------------------------");
			}
		}
}
class StackArray
{
	public static void main(String[]args)
	{
		MyStackArray obj=new MyStackArray(5);//top=-1
		
		
		obj.push(100);
		obj.push(200);
		obj.push(300);
	    obj.push(400);
		obj.push(500);
		obj.push(600);
		obj.display();
		
		 
		 
	}
}