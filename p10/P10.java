package p10;

class P10 extends Thread {
        @Override
        public void run()
        {
            int i = 50;
            for (int j=0;j<=i;j++){
                if(j%2==0){
                    System.out.println(j);
                }
            }
        }
}
