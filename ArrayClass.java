import java.util.Random;

public class ArrayClass {
    private int threadNumber;
    public int[] array;
    private int min = Integer.MAX_VALUE;
    private int threadCount = 0;
    private int indexMin = -1;

    public ArrayClass(int size, int threadNumber) {
        this.fillArray(size);
        this.threadNumber = threadNumber;
    }

    private void fillArray(int size) {
        Random random = new Random();
        array = random.ints(size, 1, size).toArray();
        int indx = random.nextInt(array.length);
        array[indx] *= (-1);
        System.out.println("Створено масив з рандомними додатніми числами. Рандомне число позначене від'ємним, його індекс: "+indx+" значення числа: "+array[indx]);
    }

    public int threadGlobalMin(){
        ThreadMin[] threads = new ThreadMin[threadNumber];
        int elementsInThread = array.length / threadNumber;
        int ostacha = array.length % threadNumber;

        for (int i = 0; i < threads.length; i++) {
            if (i == 0){
                threads[i] = new ThreadMin(0, elementsInThread + ostacha, this);
                continue;
            }
            int start = (i * elementsInThread) + ostacha;
            threads[i] = new ThreadMin(start, start + elementsInThread, this);
        }
        //System.out.println("Масив розбито на участки для виконання потоків");

        for (var thread : threads) {
            thread.start();
        }
        //System.out.println("Потоки запущено");

        return getMin();
    }

    public int localSearch(int startIndex, int endIndex) {
        int localMinIndex = startIndex;

        for (int i = startIndex + 1; i < endIndex; i++) {
            if (array[i] < array[localMinIndex]) {
                localMinIndex = i;
            }
        }

        return localMinIndex;
    }

    synchronized void collectMin(int localMin, int localMinIndex){
        //System.out.print("Потік :" + id + " віддав мінімум: " + array[localMinIndex]);
        if  (localMin < min) {
            min = localMin;
            indexMin = localMinIndex;
        }
        //System.out.println(". Тепер мінімум становить: " + min);
    }

    synchronized void incThreadCount(){
        threadCount++;
        notify();
        //System.out.println("Потік :" + id + " збільшив тредкаунт та повідомив головний потік");
    }

    synchronized int getMin(){
        while (threadCount < threadNumber){
            try {
                //System.out.println(threadCount + " < " + threadNumber);
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        //System.out.println("Віддано мінімум: "+min);
        return min;
    }

    public int getIndexMin(){
        return indexMin;
    }
}
