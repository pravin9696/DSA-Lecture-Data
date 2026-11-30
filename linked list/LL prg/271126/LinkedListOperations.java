class Node {
	int data; // data store int value
	Node next;// reference variable store address of another Node type object
	// constructor

	public Node() {

	}

	public Node(int dd) {
		data = dd;
		next = null;
	}

}

class MyLinkedList {
	Node head = null;
	public void DeleteByValue(int val)
	{
		if(head==null)
		 {
			 System.out.println("Delete "+val+" from given LL not possible !!!!");
		 }
		 else if(val==head.data)
		 {
			 Node tt=head;
			 head=head.next;
			 tt.next=null;
			 System.out.println("Node deleted succssfully...");
		 }
		 else
		 {
			 Node prev=head;
			 Node curr=head.next;
			 
			 while(curr!=null)
			 {
				 if(curr.data==val)
				 {
					 prev.next=curr.next;
					  System.out.println("Node deleted succssfully...");
					  return;					 
				 }
				 prev=curr;
				 curr=curr.next;
			 }
			  System.out.println(val+" to Delete from LL not found!!!!");
			 
		 }
	}
	public void DeletePosition(int pos)
	{
		int NodeCount=count();
		 if(head==null)
		 {
			 System.out.println("Delete from given position not possible !!!!");
		 }
		 else if(pos<1 || pos>NodeCount)
		 {
			System.out.println("Wrong Delete position provided!!!!!"); 
		 }
		 else if(pos==1)
		 {
			 Node tt=head;
			 head=head.next;
			 tt.next=null;
		 }
		 else
		 {
			 Node temp=head;
			 Node tt=null;
			 int i=1;
			 while(i<pos-1)
			 {
				 i++;
				 temp=temp.next;
			 }
			 tt=temp.next;
			 temp.next=temp.next.next;
			 tt.next=null;
			 System.out.println("Node from "+pos+" deleted succssfully..." ); 
		 }
	}
	public void deleteLast()
	{
		if(head==null) //LL is empty
		{
			System.out.println("Delete last Node not possible !!!!");
			return;
			
		}
		 if(head.next==null)// only one node in LL
		{
			head=null;
			return;
		}
		Node temp=head;
		 while(temp.next.next!=null)
		 {
			 temp=temp.next;
		 }
		 temp.next=null;

	}
	public void deleteFirst()
          {
            if(head==null)
              {
                System.out.println("LL is empty!!!");
         
              }
               else
                 {
                   head=head.next;
                 }
            }

	
 public boolean SearchValue2(int v) 
   {
	   int value=v;	   
	  Node temp=head;
	  boolean flag=false;
	  if(head==null)
	  {
		  System.out.println("LL is empty!!!!!");
		  return false;
	
	  }
	  else
	  {
	  while(temp!=null)
	  {
		  if(temp.data==value)
		  {
			  flag=true;
			  break;
		  }
		  else
		  {
			  temp=temp.next;
		  }
	  }
	  return flag;
	  
	  }
   }
   public void SearchValue(int v) 
   {
	   int value=v;	   
	  Node temp=head;
	  boolean flag=false;
	  if(head==null)
	  {
		  System.out.println("LL is empty!!!!!");
	
	  }
	  else
	  {
	  while(temp!=null)
	  {
		  if(temp.data==value)
		  {
			  flag=true;
			  break;
		  }
		  else
		  {
			  temp=temp.next;
		  }
	  }
	  if(flag==true)
	  {
		  System.out.println(value+" found...");
	  }
	  else
	  {
		  System.out.println(value+" Not found!!!");
	  }
	  
	  }
   }
	public void displayLL() {

		if (head == null) {
			System.out.println("LL is Empty!!!");
		} else {
			Node temp = head;
			System.out.println();
			while (temp != null) {
				System.out.print(temp.data + "->");
				temp = temp.next;
			}
			System.out.print("null  \n");
		}
	}

	public int count() {
		int c = 0;
		Node temp = head;
		while (temp != null) {
			c++;
			temp = temp.next;
		}
		return c;
	}

	public void insertAtPosition(int d, int p)// d==> data p==> position
	{
		int size = count();// 4
		if (p < 1 || p > size + 1)// for wrong position provided
		{
			System.out.println("Wrong position number provided!!!!");
		} else {

			// if position is first
			if (p == 1) {
				insertAtBegnning(d);
			} else if (p == size) // insert at end
			{
				insertAtEnd(d);
			} else {
				Node nn = new Node(d);
				int i = 1;
				Node temp = head;
				while (i < p-1) {
					temp = temp.next;
					i++;
				}

				nn.next = temp.next;
				temp.next = nn;
			}
		}

	}

	public void insertAtEnd(int d) {
		Node nn = new Node(d);
		// if LL is empty
		if (head == null) {
			head = nn;
		} else {
			Node temp = head;
			while (temp.next != null) {
				temp = temp.next;
			}
			temp.next = nn;
		}
	}

	public void insertAtBegnning(int d) {
		Node nn = new Node(d);

		if (head == null) {
			head = nn;
		} else {
			// store address of head into nn.next
			nn.next = head;
			head = nn;
		}

	}

}

// create link list

class LinkedListOperations {
	public static void main(String[] args) {

		MyLinkedList obj = new MyLinkedList();
		int cc;

				
		obj.displayLL();
		obj.insertAtEnd(100);
		obj.insertAtEnd(200);
		obj.insertAtEnd(300);
		obj.insertAtEnd(400);
		
		obj.displayLL();
		obj.DeleteByValue(2000);
		obj.displayLL();
	
		
		

	}
}