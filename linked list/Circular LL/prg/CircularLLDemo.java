class Node {
	int data;
	Node next;

	public Node(int d) {
		data = d;
		next = null;
	}
}

class myCLL {
	Node head = null;
    public void deleteNode(int val)
	{
		boolean flag=false; //not deleted
		if(head==null)
		{
			System.out.println("CLL is empty!!!");
			return;
		}
		// if deleting head node
		if(head.data==val)
		{
			//step1 move tail to last node
			Node tail=head;
			while(tail.next!=head)
			{
				tail=tail.next;
			}
			//step 2 move head not next node and copy head add in tail.next
			   head=head.next;
			   tail.next=head;
			   flag=true;
		}
		else  //deleting other node from CLL
		{
			
           Node prev=head;
           Node curr=head.next;
              while(curr.next!=head)
			  {
				  if(curr.data==val)
				  {
					  prev.next=curr.next;
					  curr.next=null;
					  flag=true;
					  break;
				  }
				  prev=curr;
				  curr=curr.next;
			  }	
              
		}
		if(flag==true)
			  {
				  System.out.println("\n Node deleted successfully...");
			  }				  
			  else
			  {
				  	  System.out.println("\n Node Not found / Not deleted!!!");
			  }
	}
	public void insertAtEnd(int data) {
		Node newNode = new Node(data);
		if (head == null) { // empty list → points to itself
			newNode.next = newNode;
			head = newNode;
		} else {
			Node last = head;
			while (last.next != head) // find last node
				last = last.next;
			last.next = newNode;
			newNode.next = head;
		}
	}

	public void insertAtBeginning(int data) {
		Node newNode = new Node(data);
		if (head == null) { // empty list → points to itself
			newNode.next = newNode;
			head = newNode;
		} else {
			Node last = head;
			while (last.next != head) // find last node
				last = last.next;
			newNode.next = head;
			last.next = newNode;
			head = newNode;
		}

	}

	public void displayCLL() {

		if (head == null) {
			System.out.println("Circular LL is empty!!!");
		} else {
			Node temp = head;
			System.out.println();
			do {
				System.out.print(temp.data + "->");
				temp = temp.next;
			} while (temp != head);
			System.out.print(head.data);

		}
	}
}

class CircularLLDemo {
	public static void main(String[] args) {
		myCLL obj = new myCLL();
		obj.displayCLL();
		obj.insertAtEnd(100);
		obj.insertAtEnd(200);
		obj.insertAtEnd(300);

		obj.displayCLL();
		obj.deleteNode(3700);
		obj.displayCLL();
	}
}