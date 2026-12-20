
package neptune.modules.impl;

import neptune.helper.BlockHelper;
import neptune.mapping.MappingUtil;
import neptune.helper.NeptuneFontRenderer;
import neptune.NeptuneGUI;
import neptune.modules.Category;
import neptune.modules.Module;
import net.minecraft.util.Vec3i;

public class PIT extends Module {
    public String a;
    public static String[] b = {"önünde", "sağında", "arkanda", "solunda"};


    public PIT() {
        super(Category.RENDER);
        this.a = null;
    }

    @Override
    public void onDisable() {
        this.a = null;
        super.onDisable();
    }

    @Override
    public void onRender2DEvent(final float float1) {
        if (this.isEnabled()) {
            if (NeptuneGUI.range < 0.0) {
                if (this.a != null) {
                    NeptuneFontRenderer.drawString(this.a, (NeptuneGUI.getScaledWidth() - NeptuneFontRenderer.getStringWidth(this.a)) / 2, TabGUI.yOffset);
                }
                return;
            }
            this.a = NeptuneGUI.target.getName();
            final float f = (float) (Math.atan2(MappingUtil.getPosX() - MappingUtil.getPosX(NeptuneGUI.target), MappingUtil.getPrevPosZ() - MappingUtil.getPrevPosZ(NeptuneGUI.target)) * MappingUtil.a);
            final Vec3i gp = BlockHelper.getFacingFromAngle(MappingUtil.getRotationYaw()).getDirectionVec();
            final Vec3i gp2 = BlockHelper.getFacingFromAngle(f).getDirectionVec();
            final int n = gp.getX() + gp2.getX();
            final int n2 = gp.getZ() + gp2.getZ();
            final Object obj = null;
            int n3 = 0;
            if (n == 2 || n == -2 || n2 == 2 || n2 == -2) {
                if (gp.getX() == 0) {
                    n3 = 2;
                }
            } else if ((n == 1 || n == -1) && (n2 == 1 || n2 == -1)) {
                if (n == n2) {
                    n3 = 3;
                } else {
                    n3 = 1;
                }
            } else {
                n3 = ((gp.getX() == 0) ? 0 : 2);
            }
            String s = PIT.b[n3];
            if (NeptuneGUI.range >= 0.0) {
                s = String.format("%s %.2fm %.1fhp %s!", this.a, NeptuneGUI.range, MappingUtil.getHealth(NeptuneGUI.target), PIT.b[n3]);
            }
            if (s != null) {
                NeptuneFontRenderer.drawString(s, (NeptuneGUI.getScaledWidth() - NeptuneFontRenderer.getStringWidth(s)) / 2, TabGUI.yOffset);
            }
        }
    }

    @Override
    public String getName() {
        return "PIT";
    }
}
