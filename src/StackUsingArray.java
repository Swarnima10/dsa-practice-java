
public class StackUsingArray {
	int[] arr;
	int top;
	int capacity;
	
	StackUsingArray(int capacity){
		this.capacity = capacity;
		arr = new int[capacity];
		top=-1;//stack is empty
	}
	
	public boolean isEmpty() {
		return top==-1;
	}
	 public int size() {
		 return top+1;
	 }
	 public int top() {
		 if(isEmpty()) {
			 return -1;
		 } else {
			 return arr[top];
		 }
	 }
	 public void push(int element) {
		 if(top==capacity-1) {
			 return ;//overflow
		 } else {
			 arr[++top] =element;
		 }
		 
	 }
	 
	 public void pop() {
	        if (isEmpty()) {
	            return; // underflow
	        }
	        top--;
	    }
	 
	 //TC:O(1)
	 //SC:O(1)
	
}
