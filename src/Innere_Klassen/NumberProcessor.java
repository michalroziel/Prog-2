package Innere_Klassen;

public class NumberProcessor {
    private int[] values;

    public NumberProcessor(int[] values) {
        this.values = values.clone();
    }

    public void printGreaterThan(int threshold){
        class checkThreshold {
            public void check(){
                for (int i = 0; i < values.length; i++) {
                    if (values[i] > threshold) {
                        System.out.println(values[i] + " is greater than " + threshold);
                    }
                }
            }
        }
        checkThreshold check = new checkThreshold();
        check.check();
    }
}
