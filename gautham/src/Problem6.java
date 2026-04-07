public class Problem6 {

    static int floor(int arr[],int target){

        int floor=-1;

        for(int num:arr)
            if(num<=target)
                floor=num;

        return floor;
    }

    static int ceiling(int arr[],int target){

        for(int num:arr)
            if(num>=target)
                return num;

        return -1;
    }

    public static void main(String[] args){

        int risks[]={10,25,50,100};

        int target=30;

        System.out.println("Floor: "+floor(risks,target));
        System.out.println("Ceiling: "+ceiling(risks,target));
    }
}