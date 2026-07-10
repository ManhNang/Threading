import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * HỆ THỐNG ROBOLOGISTICS (LEGACY CODE)
 * Vấn đề 1: Trọng lượng sai lệch do Race Condition.
 * Vấn đề 2: Treo cứng do Deadlock.
 */
public class RobotControlSystem {

    private AtomicInteger totalWeight = new AtomicInteger(0);

    public void dropItem() {
        try {
            Thread.sleep(5);
        } catch (InterruptedException e) {
            System.out.println("Lỗi khi đang thả hàng!");
        }
        totalWeight.addAndGet(10);
    }

    public int getTotalWeight() {
        return totalWeight.get();
    }

    // --- SỰ CỐ 2: DEADLOCK ---
    static class Zone {
        final Lock zoneLock = new ReentrantLock();
        String name;

        public Zone(String name) {
            this.name = name;
        }
    }

    public void moveRobot(Zone currentZone, Zone nextZone, String robotName) {

        boolean hasNextKey = false;
        try {
            while (true) {
                currentZone.zoneLock.lock();
                System.out.println(robotName + " đã chiếm " + currentZone.name + " và đang nhìn sang " + nextZone.name);
                Thread.sleep(50);
                hasNextKey = nextZone.zoneLock.tryLock(1, TimeUnit.SECONDS);
                if (hasNextKey) {
                    System.out.println(
                            robotName + " đã di chuyển thành công từ " + currentZone.name + " sang " + nextZone.name);
                    return;
                }
                currentZone.zoneLock.unlock();
                Thread.sleep((int) Math.random() * 2000 + 1000);
            }
        } catch (InterruptedException e) {
            System.out.println("Robot đã dừng khi đang di chuyển!");
        } finally {
            currentZone.zoneLock.unlock();
            if (hasNextKey) {
                nextZone.zoneLock.unlock();
            }
        }

    }

    public static void main(String[] args) throws InterruptedException {
        RobotControlSystem system = new RobotControlSystem();

        // 1. Gây bão Race Condition (500 robot cùng thả hàng)
        Thread[] robots = new Thread[500];
        for (int i = 0; i < 500; i++) {
            robots[i] = new Thread(() -> system.dropItem());
            robots[i].start();
        }
        for (Thread r : robots)
            r.join(); // Đợi tất cả thả xong
        System.out.println("Kỳ vọng: 5000 kg. Thực tế trạm cân ghi nhận: " + system.getTotalWeight() + " kg");

        // 2. Gây treo hệ thống (Deadlock)
        System.out.println("\n--- Bắt đầu mô phỏng ngã tư ---");
        Zone zoneA = new Zone("Khu A");
        Zone zoneB = new Zone("Khu B");

        Thread robot1 = new Thread(() -> system.moveRobot(zoneA, zoneB, "Robot-Alpha"));
        Thread robot2 = new Thread(() -> system.moveRobot(zoneB, zoneA, "Robot-Beta"));

        robot1.start();
        robot2.start();

        System.out.println("Hệ thống đứng hình, không bao giờ tới được dòng lệnh này...");
    }
}