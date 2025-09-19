package com.tpln.netty.socket;

import android.os.Handler;
import android.os.Looper;
import com.tpln.netty.util.NetUti;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u0006\u0010\t\u001a\u00020\u0007J\u0016\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"},
   d2 = {"Lcom/tpln/netty/socket/SocketResp;", "", "()V", "mListeners", "", "Lcom/tpln/netty/socket/SocketResListener;", "addListener", "", "listener", "clearListener", "dispatchResp", "url", "", "resp", "", "removeListener", "netty_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class SocketResp {
   private final List<SocketResListener> mListeners = (List)(new ArrayList());

   // $FF: synthetic method
   public static void $r8$lambda$j3sCT8pSRgbN9a3GmFwtyJ5PNbg(SocketResListener var0, byte[] var1) {
      dispatchResp$lambda-4$lambda-3$lambda-2(var0, var1);
   }

   private static final void dispatchResp$lambda_4$lambda_3$lambda_2/* $FF was: dispatchResp$lambda-4$lambda-3$lambda-2*/(SocketResListener var0, byte[] var1) {
      Intrinsics.checkNotNullParameter(var0, "$callBack");
      Intrinsics.checkNotNullParameter(var1, "$resp");
      var0.onResponse(0, var1);
   }

   public final void addListener(SocketResListener var1) {
      Intrinsics.checkNotNullParameter(var1, "listener");
      List var4 = this.mListeners;
      synchronized(var4){}
      boolean var3 = false;

      Throwable var10000;
      label215: {
         Iterator var5;
         boolean var10001;
         try {
            var5 = this.mListeners.iterator();
         } catch (Throwable var24) {
            var10000 = var24;
            var10001 = false;
            break label215;
         }

         while(true) {
            boolean var2 = var3;

            label211: {
               try {
                  if (!var5.hasNext()) {
                     break label211;
                  }

                  if (((SocketResListener)var5.next()).getMTag() != var1.getMTag()) {
                     continue;
                  }
               } catch (Throwable var25) {
                  var10000 = var25;
                  var10001 = false;
                  break;
               }

               var2 = true;
            }

            if (!var2) {
               try {
                  var1.setMAddTime(System.currentTimeMillis());
                  this.mListeners.add(var1);
               } catch (Throwable var23) {
                  var10000 = var23;
                  var10001 = false;
                  break;
               }
            }

            try {
               Unit var27 = Unit.INSTANCE;
               return;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break;
            }
         }
      }

      Throwable var26 = var10000;
      throw var26;
   }

   public final void clearListener() {
      this.mListeners.clear();
   }

   public final void dispatchResp(String var1, byte[] var2) {
      Intrinsics.checkNotNullParameter(var1, "url");
      Intrinsics.checkNotNullParameter(var2, "resp");
      List var3 = this.mListeners;
      synchronized(var3){}

      Throwable var10000;
      label165: {
         Iterator var7;
         boolean var10001;
         try {
            NetUti var5 = NetUti.INSTANCE;
            StringBuilder var4 = new StringBuilder();
            var4.append("receive ser Msg - mListeners size == ");
            var4.append(this.mListeners.size());
            var5.nettLog(var4.toString());
            var7 = this.mListeners.iterator();
         } catch (Throwable var18) {
            var10000 = var18;
            var10001 = false;
            break label165;
         }

         while(true) {
            try {
               if (!var7.hasNext()) {
                  break;
               }

               SocketResListener var23 = (SocketResListener)var7.next();
               if (Intrinsics.areEqual(var23.getUrl(), var1)) {
                  Handler var6 = new Handler(Looper.getMainLooper());
                  SocketResp$$ExternalSyntheticLambda0 var22 = new SocketResp$$ExternalSyntheticLambda0(var23, var2);
                  var6.post(var22);
                  if (var23.getOnce()) {
                     var7.remove();
                  }
               }
            } catch (Throwable var19) {
               var10000 = var19;
               var10001 = false;
               break label165;
            }
         }

         label145:
         try {
            Unit var21 = Unit.INSTANCE;
            return;
         } catch (Throwable var17) {
            var10000 = var17;
            var10001 = false;
            break label145;
         }
      }

      Throwable var20 = var10000;
      throw var20;
   }

   public final void removeListener(SocketResListener var1) {
      Intrinsics.checkNotNullParameter(var1, "listener");
      List var2 = this.mListeners;
      synchronized(var2){}

      Throwable var10000;
      label152: {
         boolean var10001;
         Iterator var3;
         try {
            var3 = this.mListeners.iterator();
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label152;
         }

         while(true) {
            try {
               if (!var3.hasNext()) {
                  break;
               }

               if (Intrinsics.areEqual((SocketResListener)var3.next(), var1)) {
                  var3.remove();
               }
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label152;
            }
         }

         label134:
         try {
            Unit var17 = Unit.INSTANCE;
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label134;
         }
      }

      Throwable var16 = var10000;
      throw var16;
   }
}
