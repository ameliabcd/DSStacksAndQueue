public class Main {
    public static void main(String[] args) {
        ARStack<Integer> test= new ARStack<>(Integer.class,4);
//       test.enqueue(0);
//       test.enqueue(1);
//        test.enqueue(2);
//        test.enqueue(3);
//        test.dequeue();
//        test.enqueue(10);//what will happen
//        test.enqueue(4);
//        test.enqueue(5);
//        test.enqueue(6);//what will happen
//        test.dequeue();
//        test.enqueue(1);
//        test.enqueue(2);
        test.push(1);
        test.push(2);
        test.push(3);
        test.push(4);
        test.pop();




        //System.out.println("popped: " + test.pop());

        System.out.println(test.peek());
    }
}