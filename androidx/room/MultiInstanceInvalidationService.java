package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import java.util.HashMap;

public class MultiInstanceInvalidationService extends Service {
   private final IMultiInstanceInvalidationService.Stub mBinder = new IMultiInstanceInvalidationService.Stub(this) {
      final MultiInstanceInvalidationService this$0;

      {
         this.this$0 = var1;
      }

      public void broadcastInvalidation(int param1, String[] param2) {
         // $FF: Couldn't be decompiled
      }

      public int registerCallback(IMultiInstanceInvalidationCallback var1, String var2) {
         if (var2 == null) {
            return 0;
         } else {
            RemoteCallbackList var4 = this.this$0.mCallbackList;
            synchronized(var4){}

            Throwable var10000;
            boolean var10001;
            label137: {
               try {
                  MultiInstanceInvalidationService var5 = this.this$0;
                  int var3 = var5.mMaxClientId + 1;
                  var5.mMaxClientId = var3;
                  if (this.this$0.mCallbackList.register(var1, var3)) {
                     this.this$0.mClientNames.put(var3, var2);
                     return var3;
                  }
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label137;
               }

               label131:
               try {
                  MultiInstanceInvalidationService var19 = this.this$0;
                  --var19.mMaxClientId;
                  return 0;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label131;
               }
            }

            while(true) {
               Throwable var18 = var10000;

               try {
                  throw var18;
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  continue;
               }
            }
         }
      }

      public void unregisterCallback(IMultiInstanceInvalidationCallback param1, int param2) {
         // $FF: Couldn't be decompiled
      }
   };
   final RemoteCallbackList<IMultiInstanceInvalidationCallback> mCallbackList = new RemoteCallbackList<IMultiInstanceInvalidationCallback>(this) {
      final MultiInstanceInvalidationService this$0;

      {
         this.this$0 = var1;
      }

      public void onCallbackDied(IMultiInstanceInvalidationCallback var1, Object var2) {
         this.this$0.mClientNames.remove((Integer)var2);
      }
   };
   final HashMap<Integer, String> mClientNames = new HashMap();
   int mMaxClientId = 0;

   public IBinder onBind(Intent var1) {
      return this.mBinder;
   }
}
