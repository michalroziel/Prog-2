package Vorlesung_Programme;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Random;
import java.util.function.*;

public class DataStructure {
    int[] a;

    public DataStructure(int size){
        a = new int[size];
        Random ran = new Random();
        for(int i=0; i<a.length; i++)
            a[i] = ran.nextInt(100);
    }

    public void sort(Comparator c){
        for (int i=a.length; i>0; i--){
            for (int j=0; j<a.length-1; j++){
                if (c.compare(a[j],a[j+1])>0){
                    swap(j, j+1);
                }
            }
        }
    }

    private void swap(int i, int j){
        int tmp = a[i];
        a[i] = a[j];
        a[j] = tmp;
    }

    public void print()
    {
        System.out.println("print array:");
        for(int i=0; i<a.length; i++)
            System.out.print(a[i]+", ");
        System.out.println("\ndone");
    }




    //Aufgabe: Verarbeiten der Werte des Arrays mithilfe eines Consumers
    public void consumeArray(IntConsumer consumer) {
          for (int value : a) {
              consumer.accept(value);
          }
    }




    //Aufgabe: Setzen neuer Werte mithilfe eines Suppliers
    public void setNewValues(IntSupplier supplier) {
            for (int i = 0; i< a.length; i++){
                a[i] = supplier.getAsInt();
            }
    }



    //Aufgabe: Anwenden eines Operators auf die Werte des Arrays
    public void applyOperatorToArray(IntUnaryOperator op){
                for (int i = 0; i < a.length; i++){
                    a[i] = op.applyAsInt(a[i]);
                }
    }



    //Aufgabe: Anwenden einer Funktion auf die Werte des Arrays und Rückgabe der Ergebnisse
    public double[] applyFunctionToArray(IntToDoubleFunction f){
            double[] results = new double[a.length];
            for (int i = 0; i < a.length; i++){
               results[i] = f.applyAsDouble(a[i]);
        }
            return results;
    }

    //Aufgabe: Filtern des Arrays mithilfe eines Predicate und Rückgabe der gefilterten Liste
    public ArrayList<Integer> filter(IntPredicate pred) {
        ArrayList<Integer> result = new ArrayList<Integer>();
        for (int value : a){
            if(pred.test(value)){
                result.add(value);
            }
        }
        return result;
    }


    //Aufgabe: Sortieren des Arrays mithilfe eines BiPredicate
    public void sort2(BiPredicate<Integer, Integer> pred) {
        for (int i = a.length; i > 0; i--) {
            for (int j = 0; j < a.length - 1; j++) {
                if (pred.test(a[j], a[j + 1])) {
                    swap(j, j + 1);
                }
            }
        }
    }
    //Aufgabe: Sortieren des Arrays mithilfe eines IntBinaryOperator
    public void sort3() {
        IntBinaryOperator op = (x,y) -> Integer.compare(x,y);
        for (int i=a.length; i>0; i--){
            for (int j=0; j<a.length-1; j++){
                if(op.applyAsInt(a[j],a[j+1])>0) {
                    swap(j, j + 1);
                }
            }
        }
    }

}
