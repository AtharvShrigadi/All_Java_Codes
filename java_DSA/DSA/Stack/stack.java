//implementation using linked list





class StackAsLinkedlist{

	StackNode root;

	static class StackNode{
		int data;
		StackNode next;

		StackNode(int data){
			this.data=data;
		}
	}

	
	public void push(int data){
		
		StackNode newNode = new StackNode(data);

		if(root==null){
			root = newNode;
		}
		else{
			StackNode temp=root;
			root=newNode;
			newNode.next=temp;
		}
		System.out.println(data + "pushed to stack");
	}

	public int pop(){

		int popped = Integer.MIN_VALUE;
		
		if(root==null){
			System.out.println("Stack is Empty");
		}
		else{
			popped=root.data;
			root= root.next;
		}
		return popped;
	}

	public int peek(){
		
		if(root==null){
			System.out.println("Stack is Empty");
			return Integer.MIN_VALUE;
		}
		else{
			return root.data;
		}
	}




	public static void main(String[] args){

		StackAsLinkedlist sl= new StackAsLinkedlist();
		sl.push(10);
		sl.push(20);
		sl.push(40);
		
		System.out.println(sl.pop() + "popped from stack");

		System.out.println("Top element is "+ sl.peek());
	}
}


