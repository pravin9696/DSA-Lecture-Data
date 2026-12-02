class DNode {
    int data;
    DNode prev;
    DNode next;

    public DNode(int d) {
        data = d;
        prev = null;
        next = null;
    }
}

class MyDLL {
    DNode head;
	public void deleteByValue(int val)
	{
	if(head==null)
		{
			System.out.println("DLL is empty. Delete first node not possible!!");
			return;
		}
   boolean flag=false;	
	//if val is at first node
      if(head.data==val)		
	  {
		  deleteFirst();
		  flag=true;
	  }
	  else
	  {
		  DNode temp=head.next;	  
	      while(temp!=null)
	        {
		      if(temp.data==val)
			  {
				  temp.prev.next=temp.next;
				  if(temp.next!=null)
				  {
					  temp.next.prev=temp.prev;
				  }
				  flag=true;
				  break;
			  }
			  temp=temp.next;
	        }
	  }
	  if(flag==true)
	  {
		  System.out.println("Node containing val Deleted successfully...");
	  }
	  else
	  {
		  System.out.println(val+" Not found!!!!");
	  }
	  
	}
	public void deletePostion(int p)
	{
		if(head==null)
		{
			System.out.println("DLL is empty. Delete not possible!!");
			return;
		}
		int size=CountLength();
		if(p<1||p>size)
		{
			System.out.println("invalid position provided!!!");
			return;
		}
		if(p==1)
		{
			deleteFirst();
			return;
		}
		
		DNode current=head;
		for(int i=1;i<p;i++)
		{
		  current=current.next;	
		}
		if(current.next!=null)
		{
			current.next.prev=current.prev;
		}
		   current.prev.next=current.next;
		   System.out.println("Node deleted successfully...");
	}
	public void deleteLast()
	{
		if(head==null)
		{
			System.out.println("DLL is empty. Delete last node not possible!!");
			return;
		}
		if(head.next==null)// only one Node in DLL
		{
            head=null;
		    		
		}
		else
		{
			DNode temp=head;
			while(temp.next!=null)
			{
				temp=temp.next;
			}
			temp.prev.next=null;
		}
		System.out.println("Last node from DLL is deleted successfully...");
	}
	public void deleteFirst()
	{
		if(head==null)
		{
			System.out.println("DLL is empty. Delete first node not possible!!");
			return;
		}
		head=head.next;
		if(head!=null)//after move head having node
		{
           head.prev=null;			
		}
		System.out.println("Node deleted successfully...");
	}
	public void insertAtPos(int pos,int d)
	{
		int size=CountLength();
		if(pos<1||pos>size+1)
		{
			System.out.println("invalid  position provided!!!");
		}
		else
		{
			if(pos==1)
			{
				insertAtBeginning(d);
			}
			else if(pos==size+1)
			{
				insertAtEnd(d);
			}
			else
			{
				DNode nNode=new DNode(d);
				DNode temp=head;
				for(int i=1;i<pos-1;i++)
				{
					temp=temp.next;
				}
				nNode.next=temp.next;
				temp.next.prev=nNode;
				temp.next=nNode;
				nNode.prev=temp;
			}
		}
	}
    public void insertAtEnd(int val)
	{
		
		DNode nNode=new DNode(val);
		if(isEmpty())
		{
			head=nNode;
		}
		else
		{
  		  DNode temp=head;
		  while(temp.next!=null)
		  {
			  temp=temp.next;
		  }
		  temp.next=nNode;
		  nNode.prev=temp;
		}
	}
    public void display() {
		if(!isEmpty())
		{
        DNode temp = head;
        System.out.println();
		 System.out.print("null<--");
        while (temp != null) {
            System.out.print(temp.data);
			if(temp.next!=null)
				System.out.print("<-->");
            temp = temp.next;
        }
        System.out.println("-->null");
		}
		else
		{
			System.out.println("DLL is empty!!!");
		}
    }

    public void insertAtBeginning(int val) {
        DNode newNode = new DNode(val);
        if (head == null) {
            head = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }

    public MyDLL() {
        head = null;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public int CountLength() {
        int cnt = 0;
        DNode temp = head;
        while (temp != null) {
            cnt++;
            temp = temp.next;
        }
        return cnt;
    }
}

class DLLDemo {
    public static void main(String[] args) {
        MyDLL dll = new MyDLL();
		dll.insertAtEnd(10);
		dll.insertAtEnd(20);
		dll.insertAtEnd(30);
        dll.display();
       
         dll.deleteByValue(20);
		dll.display();
    }
}