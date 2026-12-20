
package neptune.settings;

import neptune.helper.NativeBufferHelper;

public class ModeSetting extends ComponentSetting {
    private final BoolModeSetting[] modes;
    private int selectedIndex;

    public ModeSetting(final String string, final int integer, final BoolModeSetting... arr) {
        super(null, string, arr);
        this.selectedIndex = 0;
        for (int length = arr.length, i = 0; i < length; ++i) {
            arr[i].enabled = false;
        }
        this.modes = arr;
        arr[integer].enabled = true;
    }

    public static BoolModeSetting[] a(final String... arr) {
        final BoolModeSetting[] array = new BoolModeSetting[arr.length];
        for (int i = 0; i < arr.length; ++i) {
            array[i] = new BoolModeSetting(arr[i]);
        }
        return array;
    }

    public int getSelectedIndex() {
        return this.selectedIndex;
    }

    @Override
    public void onChange() {
        if (!this.modes[this.selectedIndex].enabled) {
            this.modes[this.selectedIndex].enabled = true;
        } else {
            this.modes[this.selectedIndex].enabled = false;
            this.selectedIndex = 0;
            while (this.selectedIndex < this.modes.length) {
                if (this.modes[this.selectedIndex].enabled) {
                    break;
                }
                ++this.selectedIndex;
            }
        }
    }

    @Override
    public void readSettings(final byte[] arr) {
        if (arr.length > 3) {
            this.selectedIndex = NativeBufferHelper.getIntFromByteArray(arr);
            BoolModeSetting[] modes;
            for (int length = (modes = this.modes).length, i = 0; i < length; ++i) {
                modes[i].enabled = false;
            }
            this.modes[this.selectedIndex].enabled = true;
        }
    }

    @Override
    public byte[] writeSettings() {
        return NativeBufferHelper.convertIntArrayToByteArray(this.selectedIndex);
    }
}
