//Selection Sort Time Complexity O(n^2) for best, average, worst case 
//No extra space is used
import java.util.*;

public class SelectionSort_1{
    public int[] selectionSort(int[] array){
        int size=array.length;
        for(int i=0;i<size;i++){
            int minIndex=i;
            for(int j=i;j<size;j++){
                if(array[minIndex]>array[j]){
                    minIndex=j;
                }
            }
            int temp=array[i];
            array[i]=array[minIndex];
            array[minIndex]=temp;

        }

        return array;
    }
    public static void main(String[] args){
        SelectionSort_1 sorter = new SelectionSort_1();
        int[] array = {5, 2, 8, 1, 9};
        array=sorter.selectionSort(array);
        System.out.println(Arrays.toString(array));
    }
}