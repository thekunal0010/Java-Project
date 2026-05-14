package com.events.util;

import com.events.model.Event;
import com.events.exception.EventException;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

// Topic 11 & 12: File Read and Write operations
public class FileUtil {

    public static void writeEvents(String filePath, List<Event> events) throws EventException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (Event e : events) {
                writer.write(e.toCSV());
                writer.newLine();
            }
        } catch (IOException ex) {
            throw new EventException("Error writing to file: " + ex.getMessage(), 500);
        }
    }

    public static List<Event> readEvents(String filePath) throws EventException {
        List<Event> events = new ArrayList<>();
        File f = new File(filePath);
        if (!f.exists()) return events;
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Topic 8: String operations - trim, isEmpty
                line = line.trim();
                if (!line.isEmpty()) {
                    Event e = Event.fromCSV(line);
                    if (e != null) events.add(e);
                }
            }
        } catch (IOException ex) {
            throw new EventException("Error reading file: " + ex.getMessage(), 500);
        }
        return events;
    }
}
