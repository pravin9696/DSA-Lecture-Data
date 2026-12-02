class Node {
	int data;
	Node next = null;
}

class MyCLL {
	Node head = null;

	public void search(int val) {
		boolean flag = false;
		if (head == null) {
			System.out.println("CLL is empty!!!");
			return;
		} else {

			Node current = head;
			do {
				if (current.data == val) {
					flag = true;
					break;
				}
				current = current.next;
			} while (current != head);
		}
		if (flag == true) {
			System.out.println(val + " found in CLL....");
		} else {
			System.out.println(val + " NOT found in CLL!!!!");
		}

	}

	public void deleteFromEnd() {
		if (head == null) {
			System.out.println("CLL is empty!!!");
			return;
		}
		if (count() == 1)// if only one node in CLL
		{
			head = null;
		} else {
			Node prev = head;
			Node curr = head.next;
			while (curr.next != head) {
				prev = curr;
				curr = curr.next;
			}
			prev.next = head;
		}
		System.out.println("Last Node deleted Successfully...");
	}

	public void deleteFromBeginning() {
		if (head == null) {
			System.out.println("CLL is empty!!!");
			return;
		}
		if (count() == 1)// if only one node in CLL
		{
			head = null;
		} else {
			Node tail = head.next;
			while (tail.next != head) {
				tail = tail.next;
			}
			head = head.next;
			tail.next = head;
		}
		System.out.println("First Node deleted Successfully...");
	}

	public void deleteNode(int val) {
		boolean flag = false; // not deleted
		if (head == null) {
			System.out.println("CLL is empty!!!");
			return;
		}

		// if deleting head node
		if (head.data == val) {
			if (count() == 1) {
				head = null;
				return;
			}
			// step1 move tail to last node
			Node tail = head;
			while (tail.next != head) {
				tail = tail.next;
			}
			// step 2 move head not next node and copy head add in tail.next
			head = head.next;
			tail.next = head;
			flag = true;
		} else // deleting other node from CLL
		{

			Node prev = head;
			Node curr = head.next;
			while (curr != head) {
				if (curr.data == val) {
					prev.next = curr.next;
					curr.next = null;
					flag = true;
					break;
				}
				prev = curr;
				curr = curr.next;
			}

		}
		if (flag == true) {
			System.out.println("\n Node deleted successfully...");
		} else {
			System.out.println("\n Node Not found / Not deleted!!!");
		}
	}

	public int count() {
		int cnt = 0;
		Node temp = head;
		if (head == null) {
			return 0;
		} else {
			do {
				cnt++;
				temp = temp.next;
			} while (temp != head);
		}
		return cnt;
	}

	public void insertAtPos(int pos, int val) {
		int TotalNodes = count();
		if (pos < 1 || pos > TotalNodes + 1) {
			System.out.println("Wrong position provided!!!!");

		} else {
			// if position is 1 then call insertAt beginning
			if (pos == 1) {
				InsertAtBeginning(val);
				return;
			}

			Node newNode = new Node();
			newNode.data = val;

			Node prev = head;
			Node curr = head;
			for (int i = 1; i < pos; i++) {
				prev = curr;
				curr = curr.next;
			}
			prev.next = newNode;
			newNode.next = curr;

		}

	}

	public void InsertAtEnd(int val) {
		Node newNode = new Node();
		newNode.data = val;
		if (head == null) {
			newNode.next = newNode;
			head = newNode;
		} else {
			Node tail = head;
			while (tail.next != head) {
				tail = tail.next;
			}
			tail.next = newNode;
			newNode.next = head;
		}

	}

	public void displayCLL() {
		Node temp = head;
		if (head == null) {
			System.out.println("CLL is empty!!!");
		} else {
			System.out.println();
			do {
				System.out.print(temp.data + "->");
				temp = temp.next;
			} while (temp != head);
			System.out.print(head.data + "\n");

		}

	}

	public void InsertAtBeginning(int val) {
		Node newNode = new Node();
		newNode.data = val;
		// step 1 if CLL is empty

		if (head == null) {
			newNode.next = newNode;
			head = newNode;
		} else {
			Node tail = head;
			while (tail.next != head) {
				tail = tail.next;
			}
			tail.next = newNode;
			newNode.next = head;
			head = newNode;

		}
	}
}

class CircularLLDemo {
	public static void main(String[] args) {
		MyCLL obj = new MyCLL();
		obj.InsertAtBeginning(200);
		obj.InsertAtBeginning(100);
		obj.InsertAtEnd(300);
		obj.insertAtPos(3, 400);
		obj.displayCLL();
		System.out.println("Total Nodes are :" + obj.count());

	}
}