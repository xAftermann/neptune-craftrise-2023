
package neptune.modules;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import neptune.settings.ModuleParentSetting;
import neptune.settings.ModuleSetting;
import neptune.settings.Setting;
import neptune.NeptuneGUI;
import neptune.helper.NeptuneFontRenderer;

import java.util.ArrayList;
import java.util.List;

public class Module {
    public static List<Module> modules = new ArrayList<>();
    public static float f = 0.0f;
    public final Category category;
    public int keybind;
    public double animation = 0.0;
    public boolean enabled = false;
    public boolean toggled;
    public float curBlockDamageMP;

    public Module(Category category, int keybind, boolean toggled) {
        this.category = category;
        this.keybind = keybind;
        this.toggled = toggled;
        this.curBlockDamageMP = NeptuneFontRenderer.getStringWidth(this.getName()) + f;
        f += 0.01f;
    }

    public Module(Category category, int keybind) {
        this(category, keybind, false);
    }

    public Module(Category category) {
        this(category, 0);
    }

    public String getName() {
        return this.getClass().getSimpleName();
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public void onEnable() {
        this.enabled = true;
    }

    public void onDisable() {
        this.enabled = false;
    }

    public void onDisabling() {
    }

    public void toggle() {
        if (this.enabled) {
            this.onDisable();
        } else {
            this.onEnable();
        }
        if (250.0 > NeptuneGUI.lastModuleOpen - this.animation) {
            this.onDisabling();
            this.animation = 0.0;
        } else {
            this.animation = (double) NeptuneGUI.lastModuleOpen;
        }
    }

    public Setting[] getSettings() {
        return null;
    }

    public ModuleSetting getModuleSettings() {
        Setting[] settings = this.getSettings();
        if (settings != null) {
            Setting[] arr = new Setting[settings.length + 1];
            arr[0] = new ModuleParentSetting(this);
            System.arraycopy(settings, 0, arr, 1, settings.length);
            return new ModuleSetting(this, this.getName(), arr);
        }
        return new ModuleSetting(this, this.getName(), new Setting[]{new ModuleParentSetting(this)});
    }

    public void toggle1() {
        this.toggle();
    }

    public void onKeyboardEvent(int key, boolean repeat) {
        if (!this.toggled && this.keybind == key && repeat) {
            this.toggle1();
        }
    }

    public void onReleaseEvent(int key, boolean repeat) {
    }

    public void toggle2() {
        this.toggle();
    }

    public void onMouseBindEvent(int key, boolean repeat) {
        if (this.toggled && key == this.keybind && repeat) {
            this.toggle2();
        }
    }

    public void onReleaseMoveEvent(int key, boolean repeat) {
    }

    public void onRender2DEvent() {
    }

    public void onRenderParticlesEvent(float partialTicks) {
    }

    public void onRender2DEvent(float partialTicks) {
    }

    public boolean onCanAttackEvent(Entity entity) {
        return false;
    }

    public void onAttackPlayerEvent(Entity entity) {
    }

    public boolean onIsNotCreativeEvent() {
        return false;
    }

    public void onClickBlockEvent(BlockPos blockPos, EnumFacing enumFacing) {
    }

    public boolean onInteractWithEntitySendPacketEvent(EntityPlayer entityPlayer, Entity entity) {
        return false;
    }

    public boolean onAttackEntityEvent(EntityPlayer entityPlayer, Entity entity) {
        return false;
    }

    public boolean onPlayerRightClickEvent(BlockPos blockPos, EnumFacing enumFacing) {
        return false;
    }

    public void onKeyEvent(int key, boolean repeat) {
    }

    public void onMouseClickEvent(int key, boolean repeat) {
    }


    public boolean onCanMoveEvent() {
        return false;
    }

    public void onWorldChangeEvent() {
    }

    public boolean onDrawOutlinedBoundingBoxEvent(AxisAlignedBB axisAlignedBB, int integer2, int integer3, int integer4, int integer5) {
        return false;
    }

    public boolean onRenderItemInFirstPersonEvent(float float1) {
        return false;
    }

    public boolean onSendPacketEvent(Packet packet, boolean boolean2) {
        return false;
    }

    public boolean onReceivePacketEvent(Packet packet, boolean boolean2) {
        return false;
    }

    public boolean bindKey(int key, boolean boolean2, boolean boolean3) {
        if (boolean2) {
            this.keybind = key;
            this.toggled = true;
            if (boolean3) {
                NeptuneGUI.addNotification("KeyState", this.getName() + "; " + Mouse.getButtonName(key), 3000);
            }
            return true;
        }
        this.keybind = (key == 14 ? 0 : key);
        this.toggled = false;
        if (boolean3) {
            NeptuneGUI.addNotification("KeyState", this.getName() + "; " + (key != 14 ? Keyboard.getKeyName(key) + "!" : "unbined!"), 3000);
        }
        return false;
    }

    public static boolean canAttack(Entity entity) {
        for (Module module : modules) {
            if (module.onCanAttackEvent(entity)) {
                return true;
            }
        }
        return false;
    }

    public static void attackEvent(Entity entity) {
        for (Module module : modules) {
            module.onAttackPlayerEvent(entity);
        }
    }

    public static void clickBlockEvent(BlockPos blockPos, EnumFacing enumFacing) {
        for (Module module : modules) {
            module.onClickBlockEvent(blockPos, enumFacing);
        }
    }

    public static void onKeybindPress(int key, boolean repeat) {
        for (Module module : modules) {
            module.onKeyboardEvent(key, repeat);
        }
    }

    public static void onReleaseKey(int key, boolean repeat) {
        for (Module module : modules) {
            module.onReleaseEvent(key, repeat);
        }
    }

    public static void onMouseBind(int key, boolean repeat) {
        for (Module module : modules) {
            module.onMouseBindEvent(key, repeat);
        }
    }

    public static void onReleaseMouse(int key, boolean repeat) {
        for (Module module : modules) {
            module.onReleaseMoveEvent(key, repeat);
        }
    }

    public static boolean isNotCreativeEvent() {
        for (Module module : modules) {
            if (module.onIsNotCreativeEvent()) {
                return true;
            }
        }
        return false;
    }

    public static void preRender2DEvent(float partialTicks) {
        for (Module module : modules) {
            module.onRender2DEvent(partialTicks);
        }
    }

    public static void renderParticlesEvent(float partialTicks) {
        for (Module module : modules) {
            module.onRenderParticlesEvent(partialTicks);
        }
    }

    public static boolean playerRightClickEvent(BlockPos blockPos, EnumFacing enumFacing) {
        for (Module module : modules) {
            if (module.onPlayerRightClickEvent(blockPos, enumFacing)) {
                return true;
            }
        }
        return false;
    }

    public static boolean interactWithEntitySendPacketEvent(EntityPlayer entityPlayer, Entity entity) {
        for (Module module : modules) {
            if (module.onInteractWithEntitySendPacketEvent(entityPlayer, entity)) {
                return true;
            }
        }
        return false;
    }

    public static boolean attackEntityEvent(EntityPlayer entityPlayer, Entity entity) {
        for (Module module : modules) {
            if (module.onAttackEntityEvent(entityPlayer, entity)) {
                return true;
            }
        }
        return false;
    }

    public static void onKeyPress(int key, boolean repeat) {
        for (Module module : modules) {
            module.onKeyEvent(key, repeat);
        }
    }

    public static void onMouseClick(int key, boolean repeat) {
        for (Module module : modules) {
            module.onMouseClickEvent(key, repeat);
        }
    }

    public static void render2DEvent() {
        for (Module module : modules) {
            module.onRender2DEvent();
        }
    }

    public static boolean canMove() {
        for (Module module : modules) {
            if (module.onCanMoveEvent()) {
                return true;
            }
        }
        return false;
    }


    public static void worldChange() {
        for (Module module : modules) {
            module.onWorldChangeEvent();
        }
    }

    public static boolean drawOutlinedBoundingBoxEvent(AxisAlignedBB axisAlignedBB, int integer2, int integer3, int integer4, int integer5) {
        for (Module module : modules) {
            if (module.onDrawOutlinedBoundingBoxEvent(axisAlignedBB, integer2, integer3, integer4, integer5)) {
                return true;
            }
        }
        return false;
    }


    public static boolean renderItemInFirstPersonEvent(float float1) {
        for (Module module : modules) {
            if (module.onRenderItemInFirstPersonEvent(float1)) {
                return true;
            }
        }
        return false;
    }

    public static boolean sendPacketEvent(Packet packet) {
        boolean boolean3 = false;
        for (Module module : modules) {
            if (module.onSendPacketEvent(packet, boolean3)) {
                boolean3 = true;
            }
        }
        return boolean3;
    }

    public static boolean channelRead0Event(Packet packet) {
        boolean boolean3 = false;
        for (Module module : modules) {
            if (module.onReceivePacketEvent(packet, boolean3)) {
                boolean3 = true;
            }
        }
        return boolean3;
    }

    public static List<Module> getAllModulesInCategory(Category category) {
        List<Module> list = new ArrayList<>();
        for (Module module : modules) {
            if (module.category == category) {
                list.add(module);
            }
        }
        return list;
    }
}
