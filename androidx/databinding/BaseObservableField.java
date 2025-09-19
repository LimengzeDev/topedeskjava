package androidx.databinding;

abstract class BaseObservableField extends BaseObservable {
   public BaseObservableField() {
   }

   public BaseObservableField(Observable... var1) {
      if (var1 != null && var1.length != 0) {
         DependencyCallback var3 = new DependencyCallback(this);

         for(int var2 = 0; var2 < var1.length; ++var2) {
            var1[var2].addOnPropertyChangedCallback(var3);
         }
      }

   }

   class DependencyCallback extends Observable.OnPropertyChangedCallback {
      final BaseObservableField this$0;

      DependencyCallback(BaseObservableField var1) {
         this.this$0 = var1;
      }

      public void onPropertyChanged(Observable var1, int var2) {
         this.this$0.notifyChange();
      }
   }
}
