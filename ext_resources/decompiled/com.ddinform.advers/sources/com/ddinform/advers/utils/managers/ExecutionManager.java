package com.ddinform.advers.utils.managers;

/* JADX INFO: loaded from: classes.dex */
public class ExecutionManager {
    private static final long MIN_DELAY_MS = 100;
    private static ExecutionManager instance;
    private static long lastExecutionTime;

    private ExecutionManager() {
    }

    public static synchronized ExecutionManager getInstance() {
        if (instance == null) {
            instance = new ExecutionManager();
        }
        return instance;
    }

    public static boolean canExecute() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - lastExecutionTime < MIN_DELAY_MS) {
            return false;
        }
        lastExecutionTime = jCurrentTimeMillis;
        return true;
    }

    public static void reset() {
        lastExecutionTime = 0L;
    }
}
