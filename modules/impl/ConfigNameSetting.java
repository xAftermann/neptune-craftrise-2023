
package neptune.modules.impl;

import neptune.settings.StringSetting;

class ConfigNameSetting extends StringSetting {
    public ConfigNameSetting(final String string) {
        super(string);
    }

    @Override
    public void readSettings(final byte[] arr) {
    }

    @Override
    public byte[] writeSettings() {
        return null;
    }
}
