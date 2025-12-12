package edu.najah.cap.advance.assignments.assignment2;

import edu.najah.cap.advance.assignments.assignment2.pool.ConnectionPool;
import edu.najah.cap.advance.assignments.assignment2.pool.DbConnection;

@SuppressWarnings("unused")
public class PoolDatabase extends Database {

    private final ConnectionPool pool;

    public PoolDatabase(ConnectionPool pool) {
        this.pool = pool;
    }

    @Override
    public void save(String id, String data) {
        DbConnection c = pool.acquire();
        try {
            c.execute("[DB] Saved " + id + ":" + data);
        } finally {
            pool.release(c);
        }
    }
}
