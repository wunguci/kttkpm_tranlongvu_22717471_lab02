package iuh.fit.logger_servicesingleton.service;

import org.springframework.stereotype.Service;

@Service
public class LoggerService {
    private int logCount = 0;

    public LoggerService() {
        System.out.println("LoggerService instance created with hashCode: " + this.hashCode());
    }

    public void log(String message) {
        logCount++;
        System.out.println("[LOG #" + logCount + "] " + message);
    }

    public int getLogCount() {
        return logCount;
    }
}
