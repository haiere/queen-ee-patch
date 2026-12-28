package queen.moon.extension;

import android.os.Handler;
import java.util.Random;

public class AutoTasker {
    private static final Random random = new Random();
    private static final Handler handler = new Handler();

    public static boolean shouldAutoCheckIn() {
        if (!QueenMoonSettings.getBoolean("auto_checkin", false)) return false;
        // Add random delay to avoid detection
        return true;
    }

    public static boolean shouldAutoFarm() {
        return QueenMoonSettings.getBoolean("auto_farm", false);
    }

    // Implementation with random delays (1-5 seconds)
    public static void scheduleTask(Runnable task) {
        int delay = 1000 + random.nextInt(4000);
        handler.postDelayed(task, delay);
    }
}
