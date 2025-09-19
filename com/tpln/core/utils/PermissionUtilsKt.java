package com.tpln.core.utils;

import android.media.AudioRecord;
import android.os.Process;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001\u001a\u000e\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"},
   d2 = {"hasAudioRecordPermission", "", "isPermissionRequestSuccess", "grantResults", "", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class PermissionUtilsKt {
   public static final boolean hasAudioRecordPermission() {
      boolean var0 = true;
      IllegalStateException var2 = null;

      AudioRecord var1;
      label58: {
         label63: {
            label56: {
               try {
                  Process.setThreadPriority(-19);
                  var1 = new AudioRecord(1, 16000, 2, 2, 8192);
               } catch (IllegalArgumentException var5) {
                  var1 = var2;
                  break label58;
               } catch (IllegalStateException var6) {
                  var2 = var6;
                  var1 = null;
                  break label56;
               }

               try {
                  var1.startRecording();
                  if (var1.read(new byte[8192], 0, 8192) <= 0) {
                     var1.stop();
                     var1.release();
                     return false;
                  }
                  break label63;
               } catch (IllegalArgumentException var3) {
                  break label58;
               } catch (IllegalStateException var4) {
                  var2 = var4;
               }
            }

            if (var1 == null || var1.getRecordingState() != 3) {
               var0 = false;
            }

            if (var0) {
               var1.stop();
            }

            if (var1 != null) {
               var1.release();
            }

            var2.printStackTrace();
            return false;
         }

         var1.stop();
         var1.release();
         return true;
      }

      if (var1 != null) {
         var1.stop();
      }

      if (var1 != null) {
         var1.release();
      }

      return false;
   }

   public static final boolean isPermissionRequestSuccess(int[] var0) {
      Intrinsics.checkNotNullParameter(var0, "grantResults");
      int var1 = var0.length;
      boolean var2 = true;
      boolean var3;
      if (var1 == 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (!(var3 ^ true) || var0[0] != 0) {
         var2 = false;
      }

      return var2;
   }
}
