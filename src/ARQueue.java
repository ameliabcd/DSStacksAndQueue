import java.lang.reflect.Array;

public class ARQueue<T> implements QueueInterface<T>{
    T[] arr;
    int top=-1;
    int bottom=-1;//top bigger than bottom
    int size=0;


    public ARQueue(Class<T> classType)
    {
        arr = (T[]) Array.newInstance(classType,10);
    }

    public ARQueue(Class<T> classType,int size) //overloaded constructor with custom size
    {
        arr = (T[]) Array.newInstance(classType,size);
    }
    @Override
    public void enqueue(T item) {
        if(bottom==-1) //when the array was empty
        {
            bottom=0;
            top=0;
            arr[top]=item;
            size++;
            return;
        }

        if(this.size()==arr.length) //when the size of the queue is bigger than array length, dynamic resizing
        {
            T[] newArr=(T[]) Array.newInstance(arr[0].getClass(),2*arr.length);
            int x=0;
            if(top>=bottom) //the normal case
            {
                for(int i=bottom;i<=top;i++)
                {
                    newArr[x]=arr[i];
                    x++;
                }
            }
            else //the wrapped around case
            {
                for(int i=bottom;i<arr.length;i++) //the first half: bottom to end of the array
                {
                    newArr[x]=arr[i];
                    x++;
                }
                for(int i=0;i<=top;i++) //the second half: 0 to top
                {
                    newArr[x]=arr[i];
                    x++;
                }

            }
            top=this.size()-1; //update top
            bottom=0;
            arr=newArr;
        }

        top=(top+1)%arr.length; //update top, including the wrapped around case
        arr[top]=item;
        size++;

    }

    @Override
    public T dequeue() {
        if(this.isEmpty()) //handle empty arrays
        {

            throw new EmptyQueueException();
        }
        T item = arr[bottom];
        arr[bottom]=null;
        if(this.size()==0)//update top and bottom
        {
            bottom=-1;
            top=-1;
        }
        else {
            bottom=(bottom+1)%arr.length;
        }

        size--;
        return item;
    }

    @Override
    public T front() { //handle the edge case of empty arrays
        if(this.isEmpty())
            throw new EmptyQueueException();
        return arr[bottom];
    }

    @Override
    public boolean isEmpty() {
        return this.size()==0;
    }

    @Override
    public int size() {
        return this.size;
    }

    @Override
    public void clear() {
        top=-1;
        bottom=-1;
        size=0;
    }
}
