// Implementation of tree
 

import java.util.Scanner;

class Node{

	int data;
	Node left;
	Node right;

	Node(int data){

		this.data=data;
		left = right = null;
	}

}

class BinaryTree{

	Scanner sc = new Scanner(System.in);

	Node constructBT(){
		
		System.out.println("Enter Data for node");
		int data= sc.nextInt();

		Node newNode = new Node(data);

		System.out.println("Do you want to enter node at left? : " + newNode.data );
		
		char leftNode= sc.next().charAt(0);

		if(leftNode=='y' || leftNode=='Y'){

			newNode.left=constructBT();
		}

		System.out.println("Do you want to enter node At right? : " + newNode.data);

		char rightNode = sc.next().charAt(0);

		if(rightNode=='y' || rightNode=='Y'){
			
			newNode.right= constructBT();
		}


		return newNode;
	}

	void preorderBT(Node root){
		
		if(root==null){
			return;
		}

		System.out.println(root.data+ " ");
		preorderBT(root.left);
		preorderBT(root.right);

	}

	public static void main(String[] args){
	
		Node root=null;

		BinaryTree bt= new BinaryTree();
		root = bt.constructBT();

		bt.preorderBT(root);

	
	
	}
}
