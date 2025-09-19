package com.tpln.core.utils;

import java.io.File;
import java.io.FilenameFilter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"},
   d2 = {"Lcom/tpln/core/utils/DeleteFileFilter;", "Ljava/io/FilenameFilter;", "isPrefix", "", "mRegEx", "", "(ZLjava/lang/String;)V", "accept", "file", "Ljava/io/File;", "s", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class DeleteFileFilter implements FilenameFilter {
   private final boolean isPrefix;
   private final String mRegEx;

   public DeleteFileFilter(boolean var1, String var2) {
      Intrinsics.checkNotNullParameter(var2, "mRegEx");
      super();
      this.isPrefix = var1;
      this.mRegEx = var2;
   }

   public boolean accept(File var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "file");
      Intrinsics.checkNotNullParameter(var2, "s");
      boolean var3;
      if (this.isPrefix) {
         var3 = StringsKt.startsWith$default(var2, this.mRegEx, false, 2, (Object)null);
      } else {
         var3 = StringsKt.endsWith$default(var2, this.mRegEx, false, 2, (Object)null);
      }

      return var3;
   }
}
