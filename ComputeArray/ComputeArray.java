
public class ComputeArray {

    public static int[] computeArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            int val = array[i];
            int mod = val % 3;
            if (mod == 0) {
                array[i] = val * 5;
            } else if (mod == 1) {
                array[i] = val + 7;
            }
        }
        return array;
    }
}
