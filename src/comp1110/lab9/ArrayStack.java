package comp1110.lab9;

import java.util.Arrays;
import java.util.EmptyStackException;
import java.util.Objects;

/**
 * This class represents a stack, in which elements are added and removed in a
 * last in, first out (LIFO) order. Duplicate elements are permitted.
 * When a stack is first created, it contains no elements.
 * The stack can grow to fit new elements as required.
 * Attempting to pop() or peek() an empty stack throws an EmptyStackException,
 * and does not result in any modification to the stack.
 * The Stack is implemented using an array data structure (a regular Java array),
 * and does not use any of the Java Collection classes other than
 * java.util.EmptyStackException.
 */
public class ArrayStack<T> {

    private T[] array;
    private int size;


    public ArrayStack(){
        this.array = (T[]) new Object[10];
        this.size=0;
    }
    /**
     * @return true if the stack is empty
     */
    public boolean isEmpty() {
        // FIXME complete this method
        if(size==0){
            return true;
        }
        return false;
    }

    /**
     * Add the given value to this stack,
     * placing it at the top of the stack.
     *
     * @param value the value to add to this stack
     */
    public void push(T value) {
        if(size+1 == array.length){
            array= Arrays.copyOf(array,2*size);
        }
        array[size] = value;
        size+=1;
        // FIXME complete this method
    }

    /**
     * Remove the value that is at the top of this stack, and return it.
     *
     * @return the value that was popped from the stack
     * @throws EmptyStackException if the stack is currently empty
     */
    public T pop() {
        if(isEmpty()){
            throw new EmptyStackException();
        }
        T ele = array[size-1];
        array[size-1] = null;
        size-=1;
        // FIXME complete this method
        return ele;
    }

    /**
     * Get the value that is currently at the top of this stack,
     * but do not remove it from the stack.
     *
     * @return the value at the top of the stack
     * @throws EmptyStackException if the stack is currently empty
     */
    public T peek() {
        if(isEmpty()){
            throw new EmptyStackException();
        }
        T ele = array[size-1];
        // FIXME complete this method
        return ele;
    }

    /**
     * Check whether a given value is contained in this stack.
     * Specifically, returns true if value is not null and
     * an element e is contained in the stack such that e.equals(value).
     *
     * @param value the value to search for
     * @return true if the value is contained in this stack
     */
    public boolean contains(T value) {
        if (value==null){
            return false;
        }for(int i = 0; i<size;i++){
            if(value.equals(array[i])){
                return true;
            }
        }
        // FIXME complete this method
        return false;
    }

    /**
     * Create a String representation of this stack.
     * Elements on the stack are listed in order from top to bottom,
     * separated by commas (without spaces).
     * If the stack is empty, an empty string is returned.
     * For example, a stack containing the elements (from top to bottom)
     * "a", "b", and "c" would be represented as "a,b,c".
     *
     * @return a String representation of this stack
     */
    public String toString() {
        StringBuilder s = new StringBuilder();
        boolean start = true;
        for(int i = 1; i<=size; i++){
            if(!start){
                s.append(",");
            }else{
                start=false;
            }
            s.append(array[size-i]);
        }
        // FIXME complete this method
        return s.toString();
    }
}
