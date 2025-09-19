package androidx.databinding;

public interface Observable {
   void addOnPropertyChangedCallback(OnPropertyChangedCallback var1);

   void removeOnPropertyChangedCallback(OnPropertyChangedCallback var1);

   public abstract static class OnPropertyChangedCallback {
      public abstract void onPropertyChanged(Observable var1, int var2);
   }
}
