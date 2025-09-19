package androidx.databinding;

public class BaseObservable implements Observable {
   private transient PropertyChangeRegistry mCallbacks;

   public void addOnPropertyChangedCallback(Observable.OnPropertyChangedCallback var1) {
      synchronized(this){}

      label136: {
         Throwable var10000;
         boolean var10001;
         label131: {
            try {
               if (this.mCallbacks == null) {
                  PropertyChangeRegistry var2 = new PropertyChangeRegistry();
                  this.mCallbacks = var2;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label131;
            }

            label128:
            try {
               break label136;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label128;
            }
         }

         while(true) {
            Throwable var15 = var10000;

            try {
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      }

      this.mCallbacks.add(var1);
   }

   public void notifyChange() {
      synchronized(this){}

      Throwable var10000;
      boolean var10001;
      label173: {
         PropertyChangeRegistry var1;
         try {
            var1 = this.mCallbacks;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            break label173;
         }

         if (var1 == null) {
            label166:
            try {
               return;
            } catch (Throwable var19) {
               var10000 = var19;
               var10001 = false;
               break label166;
            }
         } else {
            label169: {
               try {
                  ;
               } catch (Throwable var20) {
                  var10000 = var20;
                  var10001 = false;
                  break label169;
               }

               var1.notifyCallbacks(this, 0, (Object)null);
               return;
            }
         }
      }

      while(true) {
         Throwable var22 = var10000;

         try {
            throw var22;
         } catch (Throwable var18) {
            var10000 = var18;
            var10001 = false;
            continue;
         }
      }
   }

   public void notifyPropertyChanged(int var1) {
      synchronized(this){}

      Throwable var10000;
      boolean var10001;
      label173: {
         PropertyChangeRegistry var2;
         try {
            var2 = this.mCallbacks;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label173;
         }

         if (var2 == null) {
            label166:
            try {
               return;
            } catch (Throwable var20) {
               var10000 = var20;
               var10001 = false;
               break label166;
            }
         } else {
            label169: {
               try {
                  ;
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label169;
               }

               var2.notifyCallbacks(this, var1, (Object)null);
               return;
            }
         }
      }

      while(true) {
         Throwable var23 = var10000;

         try {
            throw var23;
         } catch (Throwable var19) {
            var10000 = var19;
            var10001 = false;
            continue;
         }
      }
   }

   public void removeOnPropertyChangedCallback(Observable.OnPropertyChangedCallback var1) {
      synchronized(this){}

      Throwable var10000;
      boolean var10001;
      label173: {
         PropertyChangeRegistry var2;
         try {
            var2 = this.mCallbacks;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label173;
         }

         if (var2 == null) {
            label166:
            try {
               return;
            } catch (Throwable var20) {
               var10000 = var20;
               var10001 = false;
               break label166;
            }
         } else {
            label169: {
               try {
                  ;
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label169;
               }

               var2.remove(var1);
               return;
            }
         }
      }

      while(true) {
         Throwable var23 = var10000;

         try {
            throw var23;
         } catch (Throwable var19) {
            var10000 = var19;
            var10001 = false;
            continue;
         }
      }
   }
}
