package Ecommerce_Order_Engine_Hackathon;

import java.time.LocalDateTime;
import java.util.*;

public class AuditLogger {
    private static final List<String> logs = new ArrayList<>();

    public static void log(String message) {
        logs.add(LocalDateTime.now() + " | " + message);
    }

    public static void showLogs() {
        for (String log : logs) {
            System.out.println(log);
        }
    }
}
