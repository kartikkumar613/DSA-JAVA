import java.util.Scanner;

public  class selectionSort {
   public static void SelectionSort(int a[],int r){
	int p,s,temp,min,index;
	for(p=0;p<r-1;p++){
			min=a[p];
			index=p;
			for(s=p+1;s<r;s++){
				if(min>a[s]){
					min=a[s];
					index=s;
				}	
			}
			temp=a[p];
			a[p]=a[index];
			a[index]=temp;
		}
}
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.print("Enter the elements of array: ");
        for(int i=0;i<n;i++){
            a[i] = sc.nextInt();
        }
        SelectionSort(a, n);
        System.out.print("Sorted Array: ");
        for(int i=0;i<n;i++){
            System.out.print(a[i]+" ");
        }
        sc.close();
    }
}

