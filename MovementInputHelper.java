
package neptune;

import neptune.mapping.MappingUtil;

public class MovementInputHelper {
    public static float getMovementInputMoveStrafe() {
        return MappingUtil.getMovementInput().moveStrafe;
    }

    public static float getMovementInputMoveForward() {
        return MappingUtil.getMovementInput().moveForward;
    }
}
