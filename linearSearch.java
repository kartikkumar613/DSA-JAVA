public class linearSearch {
    public static int linearsearch(int num[],int key){
        for(int i=0;i<num.length;i++){
            if(num[i] == key){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int num[] = {12,23,34,20,44,10,67};
        int key = 44;
        int index = linearsearch(num,key);
        if(index == -1){
            System.out.println("NOT FOUND");
        }
        else{
            System.out.println("Key found at "+index+" index");
        }
    }
}
