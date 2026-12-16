package com.algorithmssolutions.sms;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

/** Demonstrates a separate worker thread for a backup operation. */
public class BackgroundTask implements Runnable {
    private final Path destination;
    private final List<Student> snapshot;

    public BackgroundTask(Path destination, List<Student> snapshot) {
        this.destination = destination;
        this.snapshot = snapshot;
    }

    @Override
    public void run() {
        try {
            FileHandler.save(destination, snapshot);
            System.out.println("Background backup completed: " + destination);
        } catch (IOException ex) {
            System.err.println("Background backup failed: " + ex.getMessage());
        }
    }
}
