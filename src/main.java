import java.util.EmptyStackException;

public class MyStack<T> {
private Object[] data;
private int top; // aponta para a próxima posição livre

public MyStack() {
this(16);
}

public MyStack(int capacity) {
if (capacity < = 0) throw new IllegalArgumentException("capacity must be > 0");
data = new Object[capacity];
top = 0;
}

public void push(T value) {
ensureCapacity();
data[top + + ] = value;
}

@ SuppressWarnings("unchecked")
public T pop() {
if (isEmpty()) throw new EmptyStackException();
T value = (T) data[- - top];
data[top] = null; cia
return value;
}

@ SuppressWarnings("unchecked")
public T peek() {
if (isEmpty()) throw new EmptyStackException();
return (T) data[top - 1];
}

public boolean isEmpty() {
return top == 0;
}

public int size() {
return top;
}

private void ensureCapacity() {
if (top == data.length) {
Object[] bigger = new Object[data.length * 2];
System.arraycopy(data, 0, bigger, 0, data.length);
data = bigger;
}
}

// Exemplo rápido
public static void main(String[] args) {
MyStack < String > s = new MyStack < >();
s.push("A");
s.push("B");
System.out.println(s.peek()); // B
System.out.println(s.pop());  // B
System.out.println(s.pop());  // A
System.out.println(s.isEmpty()); // true
}
}
