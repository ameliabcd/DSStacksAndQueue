import org.w3c.dom.Node;

import java.util.LinkedList;

public class LLStack<T> implements StackInterface<T>{
LinkedList<T> myLL=new LinkedList<>();
int size=0;


    @Override
    public void push(T item) {
        myLL.addFirst(item);
        size++;
    }

    @Override
    public T pop() {
        if(size==0)
         return null;
        return myLL.removeFirst();
    }

    @Override
    public T peek() {
        if(size==0)
            return null;
        return myLL.getFirst();
    }

    @Override
    public boolean isEmpty() {
        return myLL.isEmpty();
    }

    @Override
    public int size() {
        return myLL.size();
    }

    @Override
    public void clear() {
        myLL.clear();
    }
}
