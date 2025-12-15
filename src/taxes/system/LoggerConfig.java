package taxes.system;

import java.io.IOException;
import java.util.logging.*;

public class LoggerConfig {
    private static Logger logger;

    public static Logger getLogger() {
        if (logger != null) return logger;

        logger = Logger.getLogger("TaxLogger");
        logger.setUseParentHandlers(false);
        logger.setLevel(Level.ALL);

        try {
            FileHandler fh = new FileHandler("taxes.log", true);
            fh.setFormatter(new SimpleFormatter());
            logger.addHandler(fh);
        } catch (IOException e) {
            System.err.println("Не вдалося створити taxes.log: " + e.getMessage());
        }

        return logger;
    }
}
