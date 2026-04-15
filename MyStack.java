class GStack<T> {
    int tos;
    Object [] stack;

    public GStack() {
        tos = 0;
        stack = new Object [10];
    }

    public void push(T item) {
        if(tos == 10)
            return;
        stack[tos] = item;
        tos++;
    }

    public T pop(T item) {
        if(tos == 0)
            return null;
        tos--;
        return (T)stack[tos];     //타입 매개변수 타입으로 캐스팅
    }
}


public class MyStack {
    public static void main(String [] args) {
        GStack<String> stringStack = new GStack<String>();

        stringStack.push("Seoul");
        stringStack.push("busan");
        stringStack.push("LA");

        for (int i = 0; i<3; i++) {
            System.out.println(stringStack.pop());
        }

        GStack<Integer> intStack = new GStack<Integer>();

        intStack.push(1);
        intStack.push(3);
        intStack.push(5);

        for(int n = 0; n<3; n++ ) {
            System.out.println(intStack.pop());
        }
    }
}
