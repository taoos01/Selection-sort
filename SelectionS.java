import java.util.Arrays;

public class SelectionS {
    public static void main(String[] args) {
        int[] arr = {3, 5, 1, 4 ,2};
        selectionSort(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void selectionSort(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            int lastIndex = arr.length - i -1;
            int maxNo = maximumNosIndex(arr, 0, lastIndex);
            swap(arr, maxNo, lastIndex);
        }
    }

    static void swap(int[] arr, int first, int sec){
        int temp = arr[first];
        arr[first] = arr[sec];
        arr[sec] = temp; 
    }

    static int maximumNosIndex(int[] arr, int start, int end){
        int max = start;

        for (int i = 0; i <= end; i++){
            if(arr[i] > arr[max]){
                max = i;
            }
        }
        return max;
    }
}
