class Client{
    String name;
    int riskScore;

    Client(String n,int r){
        name=n;
        riskScore=r;
    }
}

public class Problem2 {

    static void bubbleSort(Client arr[]){

        int n=arr.length;

        for(int i=0;i<n-1;i++)
            for(int j=0;j<n-i-1;j++)
                if(arr[j].riskScore > arr[j+1].riskScore){

                    Client temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
    }

    public static void main(String[] args){

        Client clients[]={
                new Client("A",20),
                new Client("C",80),
                new Client("B",50)
        };

        bubbleSort(clients);

        System.out.println("Ascending Risk Scores:");

        for(Client c:clients)
            System.out.println(c.name+" "+c.riskScore);
    }
}