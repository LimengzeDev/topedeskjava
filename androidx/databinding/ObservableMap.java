package androidx.databinding;

import java.util.Map;

public interface ObservableMap<K, V> extends Map<K, V> {
   void addOnMapChangedCallback(OnMapChangedCallback<? extends ObservableMap<K, V>, K, V> var1);

   void removeOnMapChangedCallback(OnMapChangedCallback<? extends ObservableMap<K, V>, K, V> var1);

   public abstract static class OnMapChangedCallback<T extends ObservableMap<K, V>, K, V> {
      public abstract void onMapChanged(T var1, K var2);
   }
}
