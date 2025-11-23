public class Main {

    static void main(String[] args) {

        //INTERPOLATION SEARCH - Improvement over binary search best used for "uniformly" distributed data.
        //                       "guesses" where a value might be based on calculated probe results.
        //                       If probe is incorrect, search area is narrowed and a new probe calculated.

        //                       average case: O(log(log n))
        //                       worst case O(n) values increase exponentially.

        int[] array = {2, 4, 8, 16, 32, 64, 128, 256, 1024, 2048, 4096};

        int index = interpolationSearch(array, 2048);

        if(index != -1){
            System.out.println("Element found at index : " + index);
        }else {
            System.out.println("Element not found");
        }

    }

    private static int interpolationSearch(int[] array, int value) {

        int high = array.length - 1;
        int low = 0;

        while(value >= array[low] && value <= array[high] && low <= high){

            int probe = low + (high - low) * (value - array[low]) / (array[high] - array[low]);

            System.out.println("Probe " + probe);

            if (array [probe] == value){
                return probe;
            }else if (array [probe] < value){
                low = probe + 1;
            }else{
                high = probe - 1;
            }
        }

        return -1;
    }
}

