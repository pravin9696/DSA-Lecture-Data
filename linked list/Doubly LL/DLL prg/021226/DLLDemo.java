// Doubly Linked List Node
class DNode
{
	int data;
	DNode next;
	DNode prev;
	public DNode(int d)
	{
		data=d;
		next=null;
		prev=null;
	}
}
class MyDLL
{
	DNode head;
	public MyDLL()
	{
		head=null;
	}
	public void SearchVal(int val)
	{
		boolean flag=false;// false ==> val not found  true  val found in DLL
	      if(head==null)
		  {
			  System.out.println("DLL is empty Search not possible!!!");			  
		  }	
		  else
		  {
			  DNode curr=head;
			  while(curr!=null)
			  {
				 if(curr.data==val)
				 {
					 flag=true;
					 break;
				 }	

                   curr=curr.next;				 
			  }
			  if(flag==true)
			  {
				  System.out.println(val+" found in DLL..");
			  }
			  else
			  {
				 System.out.println(val+" NOT found!!!!"); 
			  }
		  }
	}
	//remove node by given value
	public void deleteByVal(int val)
	{
		boolean flag=false; // false==> not deleted  true==> deleted
		if(head==null)
		  {
			  System.out.println("DLL is empty delete not possible!!!");			  
		  }
		  else
		  {
			  if(head.data==val)
			  {
				  deleteFirst();
				  flag=true;
			  }
			  else
			  {
				  DNode curr=head;
				  while(curr!=null)
				  {
					  if(curr.data==val)//false
					  {
						  curr.prev.next=curr.next;
						  if(curr.next!=null)
						      curr.next.prev=curr.prev;
						  flag=true;
						  break;
					  }
					  curr=curr.next;
				  }
				  
				 
			  }
			   if(flag==true)
			   {
				   System.out.println("Node deleted successfully...");
			   }
			   else
			   {
				   System.out.println("Node Not found!!!");
			   }
		  }
	}
	//remove given position node
	public void deletePos(int pos)
	{
		int size=count();
		if(head==null)
		  {
			  System.out.println("DLL is empty delete not possible!!!");			  
		  }
		 else if(pos<1 || pos>size)
			  {
				  System.out.println("Wrong position provided!!");
			  }
		     else
		     {
				 if(pos==1)// delete first node logic
				 {
					deleteFirst(); 
				 }
				 else
				 {
			    DNode curr=head;
				for(int i=1;i<pos;i++)
				{
					curr=curr.next;
				}
				curr.prev.next=curr.next;
				 if(curr.next!=null)
				 {
					 curr.next.prev=curr.prev;
				 }
				 }
				   System.out.println(pos+" node deleted...");
		     }
		
	}
	//remove last node from DLL
	public void deleteLast()
	{
		 if(head==null)
		  {
			  System.out.println("DLL is empty delete Last node not possible 	!!!");
			  
		  }
		  else
		  {
			  //only one node in DLL
			  if(head.next==null)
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
				  temp.prev=null;
			  }
			   System.out.println("Last node deleted from DLL");
		  }
	}
	  // method to remove first Node from DLL
	  public void deleteFirst()
	  {
		  if(head==null)
		  {
			  System.out.println("DLL is empty delete first node not possible 	!!!");
			  
		  }
		  else
		  {
			 head=head.next;
			  if(head!=null)
			  {
				  head.prev.next=null;
				  head.prev=null;
			  }
			   
			  System.out.println("First Node deleted from DLL...");
		  }
		  
	  }
	// method to count Total nodes in DLL
	public int count()	
	{
		int cnt=0;
		DNode temp=head;
		while(temp!=null)
		{
			cnt++;
			temp=temp.next;
		}
		return cnt;
	}
	//insert new node at given position
	  public void insertAtPos(int pos,int d)//pos->position  d->data
	  {
       int size=count();//
          if(pos<1|| pos>size+1)
		  {
			  System.out.println("Invalid position!!!");
		  }			  
		  else
		  {
			  if(pos==1)//if position is 1 ie at 1st place in DLL
			  {
				  insertAtBeginning(d);
			  }
			  else
			  {
			    DNode newNode=new DNode(d);
			    DNode temp=head;
			    for(int i=1;i<pos-1;i++)
			      {
				    temp=temp.next;				 
			      }
			      newNode.next=temp.next;
			      newNode.prev=temp;
			      if(temp.next!=null)
			        {
				      temp.next.prev=newNode;
			        }
			  temp.next=newNode;
			  }
			   System.out.println("new node inserted at given position "+pos);
		  }
	  }
	//insert new node at end of DLL
	public void insertAtEnd(int d)
	{
      DNode newNode=new DNode(d);
        //DLL is empty
		if(head==null)
		{
			head=newNode;
		}			
		else
		{
			DNode temp=head;
			while(temp.next!=null)
			{
				temp=temp.next;
			}
			temp.next=newNode;
			newNode.prev=temp;
		}
		System.out.println(d +" added at the end of DLL");
	}
	//Insert at Beginning
	public void insertAtBeginning(int d)
      {
       DNode newNode=new DNode(d);      
        newNode.next=head;
         if(head!=null)
           {
              head.prev=newNode;     
           }    
          head=newNode;
       }
	   public void displayDLL()
	   {
		   if(head==null)
		   {
			   System.out.println("DLL is empty!!!");
		   }
		   else
		   {
			   DNode temp=head;
			   System.out.println();
			      System.out.print("null<--");
			   while(temp!=null)
			   {
				   System.out.print(temp.data);
				    if(temp.next!=null)
					{
						System.out.print("<-->");
					}
				   temp=temp.next;
			   }
			   System.out.println("-->null");
		   }
	   }

}
class DLLDemo
{
	public static void main(String[]args)
	{
		MyDLL obj=new MyDLL();
		obj.insertAtBeginning(100);
		obj.insertAtEnd(200);
		obj.insertAtEnd(300);
		 obj.displayDLL();
		 obj.SearchVal(400);
	    obj.displayDLL();
		
		
	}
}