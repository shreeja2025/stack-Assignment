package com.igr.stack;

import java.util.EmptyStackException;

public class ArrayStack {
	private BOOK[] arr;
	private int top;
	private int capacity;
	
	public ArrayStack(int size) {
		this.capacity = size;
		this.arr = new BOOK [size];
		this.top = -1;
   }
	
    public void push (BOOK item) {
    	if(top == capacity -1)
    		throw new StackOverflowError("Stack is full");
    	arr[++top] = item;	
    }
    public BOOK pop() {
    	if (top == -1)
    		throw new EmptyStackException ();
    	return arr[top--];
    }
    
    public BOOK peek() {
    	if (top == -1)
    		throw new EmptyStackException ();
    	return arr[top];
}
    public int size() {
    	return top + 1;
    	}
       public static void main(String[]args) {
    	   ArrayStack ast = new ArrayStack(5);
    	   ast.push(new BOOK ("green"));
    	   System.out.println(ast.peek().toString());
       }
    }
