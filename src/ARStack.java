import java.lang.reflect.Array;

public class ARStack<T>implements StackInterface<T>{
    T[] arr;
    int top=-1;
    int bottom=-1;//top bigger than bottom
    int size=0;

    public ARStack(Class<T> classType)
    {
        arr = (T[]) Array.newInstance(classType,10);
    }

    public ARStack(Class<T> classType,int size)//overloaded constructor with custom size
    {
        arr = (T[]) Array.newInstance(classType,size);
    }

    @Override
    public void push(T item)
    {
        if(bottom==-1) //when the array was empty
        {
            bottom=0;
            top=0;
            arr[top]=item;
            size++;
            return;
        }
        if(this.size()==arr.length) //dynamic resizing, when size of the stack is bigger than array length
            {
                T[] newArr=(T[]) Array.newInstance(arr[0].getClass(),2*arr.length);//new array with double the size
                for(int i=0;i<=top;i++)
                {
                    newArr[i]=arr[i];
                }
                arr=newArr;
            }

        top++;
        arr[top]=item;
        size++;
    }


    @Override
    public T pop() {
        if(this.isEmpty())//handle when the array is empty
        {
            throw new EmptyStackException();
        }
        T item = arr[top];
        arr[top]=null;//clear the removed item to save memory
        size--;
        if(this.size()==0) //update top and bottom when array becomes empty
        {
            bottom=-1;
            top=-1;
        }
        else
        {
            top--;
        }
        return item;
    }

    @Override
    public T peek() {
        if(this.isEmpty())//handle when the array is empty
            throw new EmptyStackException();
        return arr[top];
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
