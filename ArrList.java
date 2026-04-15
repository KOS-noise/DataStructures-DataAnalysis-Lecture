import java.util.NoSuchElementException;

public class ArrList<E> {
    private E a[]; //리스트의 항목을 저장할 배열
    private int size; //리스트의 항목 수
    
    public ArrList() { //생성자
        a = (E[]) new Object[1]; //최초로 크기가 1인 배열 생성
        size = 0; //항목 수를 0으로 초기화

    }

    public E peek(int k) {
        if (size == 0)
            throw new NoSuchElementException();
        return a[k];
    }

    public void insertLast(E newItem) {
        if (size == a.length)
            resize(2*a.length);
        a[size++] = newItem;
    }

    public void insert(E, newItem, int k) {
        if ( size == a.length)
            resize(2*a.length);

        for (int i = size-1; i>=k; i--) a[i+1] = a[i];
        a[k] = newItem;
        size++;

    }

}
