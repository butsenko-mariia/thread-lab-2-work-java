public class ThreadMin extends Thread {
    private int startIndex;
    private int endIndex;
    private ArrayClass arrayClass;

    public ThreadMin(int startIndex, int endIndex, ArrayClass arrayClass) {
        //System.out.println("Потік :" + id + " створено");
        this.startIndex = startIndex;
        this.endIndex = endIndex;
        this.arrayClass = arrayClass;
    }

    @Override
    public void run() {
        //System.out.println("Потік :" + id + " почав роботу");
        int minIndex = arrayClass.localSearch(startIndex, endIndex);
        arrayClass.collectMin(arrayClass.array[minIndex], minIndex);
        arrayClass.incThreadCount();
        //System.out.println("Потік :" + id + " закінчив роботу");
    }

}
