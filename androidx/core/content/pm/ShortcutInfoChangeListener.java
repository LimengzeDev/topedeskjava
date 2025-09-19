package androidx.core.content.pm;

import java.util.List;

public abstract class ShortcutInfoChangeListener {
   public void onAllShortcutsRemoved() {
   }

   public void onShortcutAdded(List<ShortcutInfoCompat> var1) {
   }

   public void onShortcutRemoved(List<String> var1) {
   }

   public void onShortcutUpdated(List<ShortcutInfoCompat> var1) {
   }

   public void onShortcutUsageReported(List<String> var1) {
   }
}
