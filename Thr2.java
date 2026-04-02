/**
 * this program will demonstrate the race condition two threads will update the
 * shared variable no saftey mechanism is created Inc Thread will increment the
 * inventory resource, boolean flag=ture Dec Thread will decrement the inventory
 * resource, boolean flag=false As inventory is declared static it is shared in
 * both the threads
 */

class Store extends Thread {
    static int inventory;
    int cnt = 0;
    boolean flag;

    public Store(boolean flag) {
        this.flag = flag;
    }

    public   void run(){
        while (true) {
            
          //  try{notifyAll();}catch(Exception e){}
            
            // if(cnt==300)
            //     System.exit(MAX_PRIORITY);
            if(flag){ 
                if(inventory==20){
                    System.out.println("inc threads store capacity full!! entering wait state="+cnt);
                    tr ̰y{
                        wait();
                    }
                    catch(Exception e){
                    }   
                }
                else{
                    try{
                        inventory++;
                        cnt++;//counting the increment operations
                        System.out.println("Incremented the inveontry to="+inventory+" number of times the inveotry incrimented="+cnt);                                                notifyAll();
                        notifyAll();
                    }catch(Exception e){
                    }   
                }
            }else{
                
                if(inventory==0){
                    System.out.println("dec threads store is empty !! entering wait state cnt="+cnt);
                    try{
                        wait();
                    }  
                    catch(Exception e){
                    }
                }
                else{
                    try{
                        inventory--;
                        cnt++;//counting the decrement operations
                        System.out.println("inventory decremented = "+inventory+ "number of times the inventory is decremented="+cnt);
                        notifyAll();

                    }catch(Exception e){
                    }
                }//else of inventory
            }//else
                
        }//while
    }// main
}// class

public class Thr2 {
    public static void main(String[] args) {
        Store incthread = new Store(true);
        incthread.start();
        Store decthread = new Store(false);
        decthread.start();

    }
}