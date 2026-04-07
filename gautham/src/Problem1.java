import java.util.*;

class Transaction {
    String id;
    double fee;
    String timestamp;

    Transaction(String id,double fee,String ts){
        this.id=id;
        this.fee=fee;
        this.timestamp=ts;
    }
}

public class Problem1 {

    static void bubbleSort(ArrayList<Transaction> list){

        int n=list.size();

        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){

                if(list.get(j).fee > list.get(j+1).fee){

                    Transaction temp=list.get(j);
                    list.set(j,list.get(j+1));
                    list.set(j+1,temp);
                }
            }
        }
    }

    public static void main(String[] args){

        ArrayList<Transaction> transactions=new ArrayList<>();

        transactions.add(new Transaction("id1",10.5,"10:00"));
        transactions.add(new Transaction("id2",25.0,"09:30"));
        transactions.add(new Transaction("id3",5.0,"10:15"));

        bubbleSort(transactions);

        System.out.println("Sorted by Fee:");

        for(Transaction t:transactions)
            System.out.println(t.id+" : "+t.fee);

    }
}