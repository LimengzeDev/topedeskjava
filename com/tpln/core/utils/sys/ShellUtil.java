package com.tpln.core.utils.sys;

import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J%\u0010\u0006\u001a\u00020\u00072\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ-\u0010\u0006\u001a\u00020\u00072\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bJ\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bJ \u0010\u0006\u001a\u00020\u00072\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00102\u0006\u0010\n\u001a\u00020\u000bJ(\u0010\u0006\u001a\u00020\u00072\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00102\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bR\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"},
   d2 = {"Lcom/tpln/core/utils/sys/ShellUtil;", "", "()V", "LINE_SEP", "", "kotlin.jvm.PlatformType", "execCmd", "Lcom/tpln/core/utils/sys/CommandResult;", "commands", "", "isRooted", "", "([Ljava/lang/String;Z)Lcom/tpln/core/utils/sys/CommandResult;", "isNeedResultMsg", "([Ljava/lang/String;ZZ)Lcom/tpln/core/utils/sys/CommandResult;", "command", "", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class ShellUtil {
   public static final ShellUtil INSTANCE = new ShellUtil();
   private static final String LINE_SEP = System.getProperty("line.separator");

   private ShellUtil() {
   }

   public final CommandResult execCmd(String var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "command");
      return this.execCmd(new String[]{var1}, var2, true);
   }

   public final CommandResult execCmd(String var1, boolean var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "command");
      return this.execCmd(new String[]{var1}, var2, var3);
   }

   public final CommandResult execCmd(List<String> var1, boolean var2) {
      String[] var4;
      if (var1 != null) {
         Object[] var3 = ((Collection)var1).toArray(new String[0]);
         Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         var4 = (String[])var3;
      } else {
         var4 = null;
      }

      return this.execCmd(var4, var2, true);
   }

   public final CommandResult execCmd(List<String> var1, boolean var2, boolean var3) {
      String[] var5;
      if (var1 != null) {
         Object[] var4 = ((Collection)var1).toArray(new String[0]);
         Intrinsics.checkNotNull(var4, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         var5 = (String[])var4;
      } else {
         var5 = null;
      }

      return this.execCmd(var5, var2, var3);
   }

   public final CommandResult execCmd(String[] var1, boolean var2) {
      return this.execCmd(var1, var2, true);
   }

   public final CommandResult execCmd(String[] param1, boolean param2, boolean param3) {
      // $FF: Couldn't be decompiled
   }
}
