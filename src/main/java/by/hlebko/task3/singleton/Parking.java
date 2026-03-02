package by.hlebko.task3.singleton;

import by.hlebko.task3.reader.Reader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.concurrent.Semaphore;

public class Parking {
  private static final Logger logger = LogManager.getLogger(Parking.class);
  private final Semaphore semaphore;

  private Parking() {
    int capacity = Reader.readCapacity();
    this.semaphore = new Semaphore(capacity, true);
    logger.info("Парковка инициализирована. Мест: {}", capacity);
  }

  private static class Holder {
    private static final Parking INSTANCE = new Parking();
  }

  public static Parking getInstance() {
    return Holder.INSTANCE;
  }

  public void acquireSlot() throws InterruptedException {
    semaphore.acquire();
  }

  public void releaseSlot() {
    semaphore.release();
  }
}