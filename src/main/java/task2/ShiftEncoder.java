package task2;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Logger;

public class ShiftEncoder extends FilterOutputStream {
    private static final Logger logger = LoggerSetup.get(ShiftEncoder.class);
    private int shift;

    public ShiftEncoder(int shift, OutputStream out) {
        super(out);
        this.shift = shift;
        logger.info("Створено ShiftEncoder зі зсувом: " + shift);
    }

    @Override
    public void write(int b) throws IOException {
        int shifted = (shift + b) % 256;
        logger.finest("Шифрування байту: " + b + " -> " + shifted + " (зсув: " + shift + ")");
        super.write(shifted);
    }

    public void setShift(int shift) {
        logger.info("Зміна зсуву з " + this.shift + " на " + shift);
        this.shift = shift;
    }

    public void cypherString(String str) {


        logger.info("Початок шифрування рядка довжиною: " + str.length() + " символів");

        try {
            int charCount = 0;
            for (char c : str.toCharArray()) {
                this.write(c);
                charCount++;
            }
            logger.info("Успішно зашифровано " + charCount + " символів");
            logger.fine("Зашифрований текст: " + str);

        } catch (IOException e) {
            logger.severe("Помилка при шифруванні: " + e.getMessage());
            System.err.println("Error: " + e.getMessage());
        }
    }
}