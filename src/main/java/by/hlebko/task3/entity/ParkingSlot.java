package by.hlebko.task3.entity;

import java.util.concurrent.locks.ReentrantLock;

public class ParkingSlot {
  private final int slotId;
  private final ReentrantLock lock = new ReentrantLock();

  public ParkingSlot(int slotId) {
    this.slotId = slotId;
  }

  public int getSlotId() {
    return slotId;
  }

  public boolean tryOccupy() {
    return lock.tryLock();
  }

  public void release() {
    if (lock.isHeldByCurrentThread()) {
      lock.unlock();
    }
  }
}