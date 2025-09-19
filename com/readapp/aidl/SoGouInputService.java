package com.readapp.aidl;

import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.sogou.toplearning.ISwitchForTopLearning;
import com.tpln.core.utils.AppInstallUtilsKt;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import java.util.WeakHashMap;

public class SoGouInputService {
   private static WeakHashMap<Integer, Boolean> ctrlMap = new WeakHashMap();
   private static boolean mConnected;
   private static final ServiceConnection mConnection = new ServiceConnection() {
      public void onServiceConnected(ComponentName param1, IBinder param2) {
         // $FF: Couldn't be decompiled
      }

      public void onServiceDisconnected(ComponentName var1) {
         SoGouInputService.mConnected = false;
         StringBuilder var2 = new StringBuilder();
         var2.append("搜狗输入法 ComponentName:");
         var2.append(var1);
         L.e(var2.toString());
      }
   };
   private static ISwitchForTopLearning mISwitchForTopLearning;

   // $FF: synthetic method
   static ISwitchForTopLearning access$002(ISwitchForTopLearning var0) {
      mISwitchForTopLearning = var0;
      return var0;
   }

   // $FF: synthetic method
   static void access$100(int var0, boolean var1) {
      ctrlSoGouInputSwitch(var0, var1);
   }

   // $FF: synthetic method
   static WeakHashMap access$300() {
      return ctrlMap;
   }

   private static void bindSoGouInput(int var0, boolean var1) {
      if (AppInstallUtilsKt.havePackageNameAPK("com.sohu.inputmethod.sogouoem")) {
         if (!mConnected) {
            ctrlMap.put(var0, var1);
            Intent var3 = new Intent("com.sogou.toplearning.service");
            var3.setPackage("com.sohu.inputmethod.sogouoem");
            Application var2 = AppManagerKt.getApplication();
            if (var2 != null) {
               var2.bindService(var3, mConnection, 1);
            }
         } else {
            ctrlSoGouInputSwitch(var0, var1);
         }
      }

   }

   private static void ctrlSoGouInputSwitch(int var0, boolean var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("搜狗输入法,type:");
      var2.append(var0);
      var2.append("\nSwitch:");
      var2.append(var1);
      L.e(var2.toString());
      if (mConnected) {
         ISwitchForTopLearning var14 = mISwitchForTopLearning;
         if (var14 != null) {
            Exception var10000;
            boolean var10001;
            if (var0 == 0) {
               try {
                  var14.setEmojiShowInCandidateSwitch(var1);
                  mISwitchForTopLearning.setShowAlternativeCloudSwitch(var1);
                  return;
               } catch (Exception var4) {
                  var10000 = var4;
                  var10001 = false;
               }
            } else if (var0 == 1) {
               try {
                  var14.setEmojiShowInCandidateSwitch(var1);
                  return;
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
               }
            } else if (var0 == 2) {
               try {
                  var14.setSymbolJapaneseSwitch(var1);
                  return;
               } catch (Exception var6) {
                  var10000 = var6;
                  var10001 = false;
               }
            } else if (var0 == 3) {
               try {
                  var14.setShowAlternativeCloudSwitch(var1);
                  return;
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
               }
            } else if (var0 == 4) {
               try {
                  var14.setAssociationEnable(var1);
                  return;
               } catch (Exception var8) {
                  var10000 = var8;
                  var10001 = false;
               }
            } else if (var0 == 5) {
               try {
                  var14.setQuickTranslationEnable(var1);
                  return;
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
               }
            } else if (var0 == 6) {
               try {
                  var14.setCombineWordEnable(var1);
                  return;
               } catch (Exception var10) {
                  var10000 = var10;
                  var10001 = false;
               }
            } else if (var0 == 7) {
               try {
                  var14.setKeyboardWritingEnable(var1);
                  return;
               } catch (Exception var11) {
                  var10000 = var11;
                  var10001 = false;
               }
            } else if (var0 == 8) {
               try {
                  var14.setSpecificKeyboardEnableByType(var1, 3);
                  return;
               } catch (Exception var12) {
                  var10000 = var12;
                  var10001 = false;
               }
            } else {
               if (var0 != 9) {
                  return;
               }

               try {
                  var14.setClipboardEnable(var1);
                  return;
               } catch (Exception var13) {
                  var10000 = var13;
                  var10001 = false;
               }
            }

            Exception var3 = var10000;
            var2 = new StringBuilder();
            var2.append("ctrlSoGouInputSwitch:");
            var2.append(var3.getMessage());
            L.e(var2.toString());
         }
      }

   }

   public static void setAssociationEnable(boolean var0) {
      bindSoGouInput(4, var0);
   }

   public static void setClipboardEnable(boolean var0) {
      bindSoGouInput(9, var0);
   }

   public static void setCombineWordEnable(boolean var0) {
      bindSoGouInput(6, var0);
   }

   public static void setEmojiAndAlternativeCloudSwitch(boolean var0) {
      bindSoGouInput(0, var0);
   }

   public static void setEmojiShowInCandidateSwitch(boolean var0) {
      bindSoGouInput(1, var0);
   }

   public static void setKeyboardWritingEnable(boolean var0) {
      bindSoGouInput(7, var0);
   }

   public static void setQuickTranslationEnable(boolean var0) {
      bindSoGouInput(5, var0);
   }

   public static void setShowAlternativeCloudSwitch(boolean var0) {
      bindSoGouInput(3, var0);
   }

   public static void setSpecificKeyboardEnableByType(boolean var0) {
      bindSoGouInput(8, var0);
   }

   public static void setSymbolJapaneseSwitch(boolean var0) {
      bindSoGouInput(2, var0);
   }
}
