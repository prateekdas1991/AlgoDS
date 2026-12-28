package com.prateek.ds.stack;

import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;

public class StackWithMax {
    static void main() {
        Deque<Integer> stack = LinkedListStack.getStack();

        stack.push(10);
        stack.push(14);
        stack.push(5);
        stack.push(9);

        System.out.println(LinkedListStack.getMax());

        LinkedListStack2 stack2 = new LinkedListStack2();

        stack2.push(10);
        stack2.push(5);
        stack2.push(14);
        stack2.push(9);

        System.out.println(stack2.getMax());

        stack2.pop();
        stack2.pop();
        System.out.println(stack2.getMax());

        stack2.push(18);
        System.out.println(stack2.getMax());
    }

}

class LinkedListStack {
    private static Deque<Integer> stack = new LinkedList<Integer>();
    private static int maxVal;
    public LinkedListStack() {}

    public static Deque<Integer> getStack(){
        return stack;
    }

    public static Integer getMax(){
        if(stack.isEmpty()) return 0;
        Iterator<Integer> it = stack.iterator();
        while (it.hasNext()){
            int next = it.next();
            if(maxVal < next) maxVal = next;
        }
        return maxVal;
    }

}



class LinkedListStack2 {
    private Deque<Element> stack = new LinkedList<>();
    private int maxVal;
    public LinkedListStack2() {}

    public Deque<Element> getStack(){
        return stack;
    }

    public Integer getMax(){
        if(stack.isEmpty()) return 0;
        return stack.peek().maxValue;
    }

    public void push(Integer x){
        stack.push(new Element(x, Math.max(x, stack.isEmpty()? x:getMax())));
    }

    public void pop(){
        if(stack.isEmpty()) return;
        stack.pop();
    }

    private static class Element {
        public Integer value;
        public Integer maxValue;

        public Element(Integer x, int max) {
            this.value = x;
            this.maxValue = max;
        }
    }
}
