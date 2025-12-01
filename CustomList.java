    public class CustomList<E>{
        private Object[] data;
        private int size=0;
        private static final int INITIAL_CAPACITY=10;

        public CustomList(){
            data = new Object[INITIAL_CAPACITY];
        }

        private void ensureCapacity(){
            if(size == data.length){
                Object[] newArr = new Object[data.length * 2];
                for (int i =0;i<=data.length;i++){
                    newArr[i] = data[i];
                }
                data=newArr;
            }
        }

        private void checkIndex(int index){
            if(index<0||index>=size){
                throw new IndexOutOfBoundsException("invalid index" + index);
            }
        }

        public void add(E element){
            ensureCapacity();
            data[size]=element;
            size++;
        }

        public E get(int index){
                checkIndex(index);
                return (E) data[index];
        }

        public void remove(int index){
            checkIndex(index);
            for (int i = index;i<size-1;i++){
                data[i]=data[i+1];
            }
            data[size-1]=null;
            size--;
        }
        public int size(){
            return size;
        }

        public boolean contain(Object ele){
            for (int i=0;i<size;i++){
                if (data[i].equals(ele)){
                    System.out.println(ele);
                    return true;
                }
            }
            return false;
        }

        public static void main(String[] args) {
            CustomList<String> list = new CustomList<>();
            list.add("A");
            list.add("B");
            list.add("5");
            list.add("D");

            System.out.println(list.get(1));

            list.remove(1);

            System.out.println(list.get(1));
            System.out.println(list.size());

            list.contain("5");

        }
    }
