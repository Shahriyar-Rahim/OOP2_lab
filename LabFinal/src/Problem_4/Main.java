package Problem_4;

class FileExportTask extends Thread {
    @Override
    public void run() {
        for(int i = 1; i<=3; i++) {
            System.out.println("Exporting part " + i + " in thread " + Thread.currentThread().getName());
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                System.out.println("FileExportTask interrupted");
            }
        }
    }
}

class DatabaseSyncTask implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Exporting part " + i + " in thread " + Thread.currentThread().getName());
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                System.out.println("DatabaseSyncTask interrupted");
            }
        }
    }
}

public class Main {
    static void main(String[] args) {
        FileExportTask tl = new FileExportTask();
        tl.setName("ExportThread");

        DatabaseSyncTask bd = new DatabaseSyncTask();
        Thread t = new Thread(bd, "SyncThread");

        System.out.println("Starting::::");

        tl.start();
        t.start();

        try {
            tl.join();
            t.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted while waiting");
        }
        System.out.println("Completesasdfdesf");
    }
}
