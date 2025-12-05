class Example{
    
    int i;
    boolean flag;

    public synchronized void produce(int i){
        if(flag){

            try {
                wait();
            } catch (Exception e) {
                e.printStackTrace();
            }

        }
        this.i=i;
        System.out.println("Produced:"+i);
        flag=true;
        notify();
    }

    public synchronized void consume(){
        
        if(!flag){

            try {
                wait();
            } catch (Exception e) {
                e.printStackTrace();
            }

        }

        System.out.println("Consumed:"+i);
        flag=false;
        notify();
    }
}

class InterThread1 implements Runnable{

    Example example;

    InterThread1(Example example){
    this.example = example;
    }

    public void run(){
        for (int i=1;i<=5;i++){
            example.produce(i);
        } 
    }
}

class InterThread2 implements Runnable{

    Example example;

    InterThread2(Example example){
    this.example = example;
    }

    public void run(){
        for(int i=1;i<=5;i++){
            example.consume();
        }
    }
}  

class ThreadCommunication{
    public static void main(String [] args){

        Example example=new Example();

        InterThread1 thread1=new InterThread1(example);

        InterThread2 thread2=new InterThread2(example);

        Thread t1=new Thread(thread1);
        t1.start();
        Thread t2=new Thread(thread2);
        t2.start();
    }
}