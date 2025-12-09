package task2;

import java.io.IOException;
import java.util.logging.*;

public class LoggerSetup {

    private static boolean isConfigured = false;

    private LoggerSetup() {
        // приватний конструктор, щоб не створювати екземпляри
    }

    public static synchronized void configure() {
        if (isConfigured) return;

        try {
            LogManager.getLogManager().reset();


            FileHandler fh = new FileHandler("app.log", true);
            fh.setFormatter(new SimpleFormatter());
            fh.setLevel(Level.ALL);


            ConsoleHandler ch = new ConsoleHandler();
            ch.setLevel(Level.INFO);

            Logger root = Logger.getLogger("");
            root.addHandler(fh);
            root.addHandler(ch);
            root.setLevel(Level.ALL);

            isConfigured = true;

        } catch (IOException ex) {
            System.err.println("Не вдалося налаштувати логер: " + ex.getMessage());
        }
    }

    public static Logger get(Class<?> clazz) {
        configure();
        return Logger.getLogger(clazz.getName());
    }
}
