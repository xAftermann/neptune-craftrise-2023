
package neptune.modules.impl;

import java.util.List;
import java.util.Random;

class TargetHUDPosition {
    private static Random random;
    public byte stage;
    public double x;
    public double y;
    public double z;

    static {
        TargetHUDPosition.random = new Random();
    }

    public TargetHUDPosition(final int integer1, final int integer2) {
        this.x = integer1;
        this.y = integer2;
        this.stage = 0;
        this.z = Math.toRadians(TargetHUDPosition.random.nextInt(360));
    }

    public void update() {
        this.x += Math.cos(this.z);
        this.y += Math.sin(this.z);
        ++this.stage;
    }

    public static void generatePositions(final int integer1, final int integer2, final int integer3, final int integer4, final int integer5, final List<TargetHUDPosition> list) {
        for (int i = 0; i < integer5; ++i) {
            list.add(new TargetHUDPosition(integer1 + TargetHUDPosition.random.nextInt(integer3), integer2 + TargetHUDPosition.random.nextInt(integer4)));
        }
    }
}
