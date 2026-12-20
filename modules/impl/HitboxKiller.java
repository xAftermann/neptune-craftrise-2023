
package neptune.modules.impl;

import neptune.mapping.MappingUtil;
import neptune.helper.FriendHelper;
import neptune.Utility;
import neptune.modules.Category;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MovingObjectPosition;

public class HitboxKiller extends SimpleModule {
    public HitboxKiller() {
        super(Category.COMBAT, 140, 500);
    }

    @Override
    public void updateDelay() {
        if (this.isEnabled()) {
            final MovingObjectPosition objectMouseOver = Utility.getObjectMouseOver();
            if (objectMouseOver != null && objectMouseOver.typeOfHit == MovingObjectPosition.MovingObjectType.ENTITY && objectMouseOver.entityHit instanceof EntityLivingBase &&
                    !FriendHelper.isBlack(objectMouseOver.entityHit.getName())
                    && !MappingUtil.isDead((EntityLivingBase) objectMouseOver.entityHit)) {
                MappingUtil.attack(objectMouseOver.entityHit);
                super.updateDelay();
            }
        }
    }

    @Override
    public String getName() {
        return "Hitbox Killer";
    }
}
