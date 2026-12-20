package legend.game.android;

import legend.game.saves.BoolConfigEntry;
import legend.game.saves.ConfigCategory;
import legend.game.saves.ConfigCollection;
import legend.game.saves.ConfigStorageLocation;

public final class SecondScreenConfigEntry extends BoolConfigEntry {
  public SecondScreenConfigEntry() {
    super(false, ConfigStorageLocation.GLOBAL, ConfigCategory.GRAPHICS);
  }

  @Override public boolean hasHelp() {
    return true;
  }

  @Override
  public void onChange(final ConfigCollection configs, final Boolean previous, final Boolean enabled) {
    super.onChange(configs, previous, enabled);
    AndroidEnv.setSecondScreen(enabled);
  }
}
