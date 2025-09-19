package com.ccl.jnitest;

import android.content.Context;
import com.getkeepsafe.relinker.ReLinker;
import com.tpln.core.utils.AppManagerKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(
   d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0005¢\u0006\u0002\u0010\u0002J\u001b\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0086 ¨\u0006\t"},
   d2 = {"Lcom/ccl/jnitest/JNITest;", "", "()V", "decrypt", "", "code", "", "length", "Companion", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class JNITest {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);

   static {
      ReLinker.loadLibrary((Context)AppManagerKt.getApplication(), "Decrypt");
   }

   public final native int decrypt(String var1, int var2);

   @Metadata(
      d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"},
      d2 = {"Lcom/ccl/jnitest/JNITest$Companion;", "", "()V", "core_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }
}
