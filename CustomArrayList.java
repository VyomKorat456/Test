public class CustomArrayList<E>{
    private Object[] data;
    private int size = 0;
    private static final int INITIAL_CAPACITY = 10;

    public CustomArrayList(){
        data = new Object[INITIAL_CAPACITY];
    }

    private void ensureCapacity(){
        if(size == data.length){
                    Object[] newArr = new Object[data.length * 2];
            for(int i =0;i< data.length;i++){
                newArr[i] = data[i];
            }
            data=newArr;
        }
    }

    private void chechkIndex(int index){
    if(index<0|| index>=size){
        throw new IndexOutOfBoundsException("invalid index"+index);
    }
    }

    public void add(E element){
        ensureCapacity();
        data[size] = element;
        size++;
    }

    public E get(int index){
        chechkIndex(index);
        return (E) data[index];
    }

    public void remove(int index){
        chechkIndex(index);

        for (int i = index;i<size-1;i++){
            data[i]=data[i+1];
        }
        data[size-1]=null;
        size--;
    }
    public int size(){
        return size;
    }

    public static void main(String[] args) {
        CustomArrayList<String> list = new CustomArrayList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        list.add("D");

        System.out.println(list.get(1));

        list.remove(1);

        System.out.println(list.get(1));
        System.out.println(list.size());

    }
}