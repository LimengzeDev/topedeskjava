package androidx.databinding;

import java.io.Serializable;

public class ObservableField<T> extends BaseObservableField implements Serializable {
   static final long serialVersionUID = 1L;
   private T mValue;

   public ObservableField() {
   }

   public ObservableField(T var1) {
      this.mValue = var1;
   }

   public ObservableField(Observable... var1) {
      super(var1);
   }

   public T get() {
      return this.mValue;
   }

   public void set(T var1) {
      if (var1 != this.mValue) {
         this.mValue = var1;
         this.notifyChange();
      }

   }
}
