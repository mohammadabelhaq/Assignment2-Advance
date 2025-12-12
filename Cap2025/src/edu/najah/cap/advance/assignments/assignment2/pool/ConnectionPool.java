package edu.najah.cap.advance.assignments.assignment2.pool;

import java.util.ArrayDeque;
import java.util.Queue;

public class ConnectionPool {

    private final Queue<DbConnection> available = new ArrayDeque<DbConnection>();
    private int created = 0;
    private final int max;

    public ConnectionPool(int max) {
        this.max = max;
    }

    public synchronized DbConnection acquire() {
        if (!available.isEmpty()) return available.poll();
        if (created < max) {
            created++;
            return new DbConnection("conn-" + created);
        }
        try {
            wait();
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
        return acquire();
    }

    public synchronized void release(DbConnection c) {
        available.offer(c);
        notifyAll();
    }
}
