
package neptune;

import neptune.modules.Module;
import neptune.helper.RenderHelper;
import net.minecraft.client.particle.EffectRenderer;
import net.minecraft.entity.Entity;
import neptune.helper.ReflectFields;

public class NeptuneEffectRenderer extends EffectRenderer {
    public NeptuneEffectRenderer(final EffectRenderer effectRenderer) {
        super(null, null);
        ReflectFields.copyNonStaticField(this, effectRenderer);
    }

    public void renderParticles(final Entity entity, final float float2) {
        RenderHelper.enableTransparencyAndBlend();
        Module.renderParticlesEvent(float2);
        RenderHelper.disableTransparencyAndEnableDepth();
        super.renderParticles(entity, float2);
    }
}
