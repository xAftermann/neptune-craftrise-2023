
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.settings.Setting;
import neptune.mapping.MappingUtil;
import neptune.settings.FloatSetting;
import neptune.settings.BooleanSetting;

public class Fly extends SimpleModule {
    public static BooleanSetting auto;
    public static FloatSetting speed;
    private boolean originalFlyingState;
    private float originalSpeed;

    static {
        Fly.auto = new BooleanSetting("Auto Fly", true);
        Fly.speed = new FloatSetting("Speed", 0.0f, 0.1f, 1.0f, 0.01f);
    }

    public Fly() {
        super(Category.WORLD, 100, 1000);
    }

    public static void setFlyState(final boolean flying, final boolean allowFlying, final float flySpeed) {
        if (Fly.auto.enabled) {
            MappingUtil.getCapabilities().isFlying = flying;
        }
        MappingUtil.getCapabilities().allowFlying = allowFlying;
        MappingUtil.getCapabilities().setFlySpeed(flySpeed);
    }

    @Override
    public void onDisable() {
        setFlyState(this.originalFlyingState, false, this.originalSpeed);
        super.onDisable();
    }

    @Override
    public void onEnable() {
        this.originalFlyingState = MappingUtil.getCapabilities().allowFlying;
        this.originalSpeed = MappingUtil.getCapabilities().getFlySpeed();
        setFlyState(true, true, Fly.speed.getValue());
        super.onEnable();
    }

    @Override
    public void updateDelay() {
        if (this.isEnabled()) {
            setFlyState(true, true, Fly.speed.getValue());
            super.updateDelay();
        }
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{Fly.auto, Fly.speed};
    }

    @Override
    public String getName() {
        return "Fly";
    }
}
