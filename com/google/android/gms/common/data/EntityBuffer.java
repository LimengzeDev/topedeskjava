package com.google.android.gms.common.data;

import java.util.ArrayList;

public abstract class EntityBuffer<T> extends AbstractDataBuffer<T> {
   private boolean zame = false;
   private ArrayList<Integer> zamf;

   protected EntityBuffer(DataHolder var1) {
      super(var1);
   }

   private final void zacb() {
      synchronized(this){}

      Throwable var10000;
      boolean var10001;
      label707: {
         label712: {
            int var2;
            ArrayList var4;
            try {
               if (this.zame) {
                  break label712;
               }

               var2 = this.mDataHolder.getCount();
               var4 = new ArrayList();
               this.zamf = var4;
            } catch (Throwable var78) {
               var10000 = var78;
               var10001 = false;
               break label707;
            }

            if (var2 > 0) {
               int var1;
               String var5;
               String var7;
               try {
                  var4.add(0);
                  var7 = this.getPrimaryDataMarkerColumn();
                  var1 = this.mDataHolder.getWindowIndex(0);
                  var5 = this.mDataHolder.getString(var7, 0, var1);
               } catch (Throwable var77) {
                  var10000 = var77;
                  var10001 = false;
                  break label707;
               }

               String var80;
               for(var1 = 1; var1 < var2; var5 = var80) {
                  int var3;
                  String var6;
                  try {
                     var3 = this.mDataHolder.getWindowIndex(var1);
                     var6 = this.mDataHolder.getString(var7, var1, var3);
                  } catch (Throwable var76) {
                     var10000 = var76;
                     var10001 = false;
                     break label707;
                  }

                  if (var6 == null) {
                     try {
                        var2 = String.valueOf(var7).length();
                        StringBuilder var83 = new StringBuilder(var2 + 78);
                        var83.append("Missing value for markerColumn: ");
                        var83.append(var7);
                        var83.append(", at row: ");
                        var83.append(var1);
                        var83.append(", for window: ");
                        var83.append(var3);
                        NullPointerException var81 = new NullPointerException(var83.toString());
                        throw var81;
                     } catch (Throwable var73) {
                        var10000 = var73;
                        var10001 = false;
                        break label707;
                     }
                  }

                  var80 = var5;

                  label699: {
                     try {
                        if (var6.equals(var5)) {
                           break label699;
                        }

                        this.zamf.add(var1);
                     } catch (Throwable var79) {
                        var10000 = var79;
                        var10001 = false;
                        break label707;
                     }

                     var80 = var6;
                  }

                  ++var1;
               }
            }

            try {
               this.zame = true;
            } catch (Throwable var75) {
               var10000 = var75;
               var10001 = false;
               break label707;
            }
         }

         label677:
         try {
            return;
         } catch (Throwable var74) {
            var10000 = var74;
            var10001 = false;
            break label677;
         }
      }

      while(true) {
         Throwable var82 = var10000;

         try {
            throw var82;
         } catch (Throwable var72) {
            var10000 = var72;
            var10001 = false;
            continue;
         }
      }
   }

   private final int zah(int var1) {
      if (var1 >= 0 && var1 < this.zamf.size()) {
         return (Integer)this.zamf.get(var1);
      } else {
         StringBuilder var2 = new StringBuilder(53);
         var2.append("Position ");
         var2.append(var1);
         var2.append(" is out of bounds for this buffer");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public final T get(int var1) {
      this.zacb();
      int var5 = this.zah(var1);
      byte var4 = 0;
      int var2 = var4;
      if (var1 >= 0) {
         if (var1 == this.zamf.size()) {
            var2 = var4;
         } else {
            int var3;
            if (var1 == this.zamf.size() - 1) {
               var2 = this.mDataHolder.getCount();
               var3 = (Integer)this.zamf.get(var1);
            } else {
               var2 = (Integer)this.zamf.get(var1 + 1);
               var3 = (Integer)this.zamf.get(var1);
            }

            var2 -= var3;
            if (var2 == 1) {
               var1 = this.zah(var1);
               var3 = this.mDataHolder.getWindowIndex(var1);
               String var6 = this.getChildDataMarkerColumn();
               if (var6 != null && this.mDataHolder.getString(var6, var1, var3) == null) {
                  var2 = var4;
               }
            }
         }
      }

      return this.getEntry(var5, var2);
   }

   protected String getChildDataMarkerColumn() {
      return null;
   }

   public int getCount() {
      this.zacb();
      return this.zamf.size();
   }

   protected abstract T getEntry(int var1, int var2);

   protected abstract String getPrimaryDataMarkerColumn();
}
