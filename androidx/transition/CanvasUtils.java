package androidx.transition;

import android.graphics.Canvas;
import android.os.Build.VERSION;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

class CanvasUtils {
   private static Method sInorderBarrierMethod;
   private static boolean sOrderMethodsFetched;
   private static Method sReorderBarrierMethod;

   private CanvasUtils() {
   }

   static void enableZ(Canvas var0, boolean var1) {
      InvocationTargetException var10000;
      label86: {
         if (VERSION.SDK_INT >= 21) {
            if (VERSION.SDK_INT >= 29) {
               if (var1) {
                  var0.enableZ();
               } else {
                  var0.disableZ();
               }
            } else {
               if (VERSION.SDK_INT == 28) {
                  throw new IllegalStateException("This method doesn't work on Pie!");
               }

               Method var2;
               if (!sOrderMethodsFetched) {
                  try {
                     var2 = Canvas.class.getDeclaredMethod("insertReorderBarrier");
                     sReorderBarrierMethod = var2;
                     var2.setAccessible(true);
                     var2 = Canvas.class.getDeclaredMethod("insertInorderBarrier");
                     sInorderBarrierMethod = var2;
                     var2.setAccessible(true);
                  } catch (NoSuchMethodException var3) {
                  }

                  sOrderMethodsFetched = true;
               }

               boolean var10001;
               if (var1) {
                  try {
                     var2 = sReorderBarrierMethod;
                  } catch (IllegalAccessException var10) {
                     var10001 = false;
                     return;
                  } catch (InvocationTargetException var11) {
                     var10000 = var11;
                     var10001 = false;
                     break label86;
                  }

                  if (var2 != null) {
                     try {
                        var2.invoke(var0);
                     } catch (IllegalAccessException var8) {
                        var10001 = false;
                        return;
                     } catch (InvocationTargetException var9) {
                        var10000 = var9;
                        var10001 = false;
                        break label86;
                     }
                  }
               }

               if (!var1) {
                  try {
                     var2 = sInorderBarrierMethod;
                  } catch (IllegalAccessException var6) {
                     var10001 = false;
                     return;
                  } catch (InvocationTargetException var7) {
                     var10000 = var7;
                     var10001 = false;
                     break label86;
                  }

                  if (var2 != null) {
                     try {
                        var2.invoke(var0);
                     } catch (IllegalAccessException var4) {
                        var10001 = false;
                     } catch (InvocationTargetException var5) {
                        var10000 = var5;
                        var10001 = false;
                        break label86;
                     }
                  }
               }
            }
         }

         return;
      }

      InvocationTargetException var12 = var10000;
      throw new RuntimeException(var12.getCause());
   }
}
