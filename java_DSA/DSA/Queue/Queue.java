// implenmentation of Queue using Array;



class Queue{

	int front,rear,size;
	int capacity;
	int array[];

	Queue(int capacity){
	       front=0;
	       rear=-1;
	       capacity=capacity;
	       array=new int [capacity]
	}

	boolean isFull(Queue queue){

		return(queue.size== queue.capacity);
	}
	boolean isEmpty(Queue queue){
		return (queue.size==0);
	}
	void enqueue(int item){
		if(isFull(this)){
			return;
		
		}


	       this.rear= (this.rear+1)%this.capacity;
	       this.array[this.rear]= item;
	       this.size=this.size+1;
   	       System.out.println(item+ "enque to queue ");
		
	}

	int dequeue(){
		
		if(isEmpty(this)){
		       return Integer.MIN_VALUE;
		}
 		
		int item= this.array[this.front];
		System.out.println(item);
		this.front=(this.front+1)
			     %this.capacity;
		
		this.size=this.size-1;
		
		return item;
	}

	int front(){
		
		if(isEmpty(this)){
			return Integer.MIN_VALUE;
		}
		return this.array[this.front];
	}

	int rear(){

		if(isEmpty(this)){
			return Integer.MIN_VALUE;
		}
		
		return this.array[this.rear];
	}
}


class test{

	public static void main(String[] args){


		Queue queue = new Queue(1000);


			
		queue.enqueue(10);
		queue.enqueue(20);
		queue.enqueue(30);
		queue.enqueue(40);

		System.out.println(queue.dequeue() + "dequed from queue\n");


		System.out.println("front item is"+ queue.front());


		System.out.println("Rear item is"+ queue.rear());
	}
}




