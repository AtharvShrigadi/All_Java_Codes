// Create LinkedList


import java.util.*;

class LL{
	Node head;
	class Node{
		String data;
		Node next;

		Node(String data){
			this.data =data;
			this.next=null;
		}
	}

	public void addFirst(String data){
		Node newNode = new Node(data);
		if(head==null){
			head=newNode;
			return;
		}
		newNode.next=head;
		head=newNode;
	}
	public void addLast(String data){
		Node newNode= new Node(data);

		if(head==null){
			head=newNode;
			return;
		}
		
		Node temp= head;
		while(temp.next!=null){
			temp=temp.next;
		}
		temp.next=newNode;
	}
	public void deleteFirst(){
		if(head==null){
			System.out.println("List is empty");
			return;
		}
		if(head.next==null)
			head=null;
		
		head=head.next;
	}
	 public void deleteLast(){
		if(head==null){
			System.out.println("List is empty");
			return;
		}
		if(head.next==null)
			head=null;
		
		Node temp = head;

		while(temp.next.next != null){
			temp=temp.next;
		}

		temp.next=null;
	 }
		
	 public void printList(){
		 if(head==null){
			 System.out.println("List is empty");
		 }
		 Node temp=head;

		 while(temp!=null){
			 System.out.println(temp.data + "->");
			 temp=temp.next;
		 }
		 System.out.println("Null");
	 }


	 public static void main(String args[]){

		 LL list = new LL();

		 list.addFirst("I");
		 list.addLast("am");
		 list.addLast("Atharv");
		 list.addLast("Shrigadi");
		 list.printList();
		 list.deleteFirst();
		 list.deleteLast();
	         list.printList();
	 }
}


