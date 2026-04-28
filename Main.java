import java.util.Arrays;

public class Main {
    static int arrayLength = 90000000;
    static int threadNumber = 30;

    public static void main(String[] args) {
        //System.out.println("Головний потік почав свою роботу");
        ArrayClass arrayClass = new ArrayClass(arrayLength, threadNumber);
        System.out.println("Початок обчислень");
        long startTime = System.currentTimeMillis();
        int min = arrayClass.threadGlobalMin();
        int indexMin = arrayClass.getIndexMin();
        long endTime = System.currentTimeMillis();
        long totalTime = endTime - startTime;

        //System.out.println("Головний потік закінчив роботу");
        System.out.println("Мінімальне число в масиві: "+ min+ "; з індексом: "+indexMin);
        System.out.println("Час виконання обчислень: " + totalTime + " мілісекунд");
    }


}
