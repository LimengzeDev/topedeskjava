package com.tpln.user.utils;

import com.tpln.core.base.constants.ConstantsKt;
import com.tpln.core.utils.AppManagerKt;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"},
   d2 = {"Lcom/tpln/user/utils/JacocoHelper;", "", "()V", "DEFAULT_COVERAGE_FILE_PATH", "", "getDEFAULT_COVERAGE_FILE_PATH", "()Ljava/lang/String;", "TAG", "generateEcFile", "", "isNew", "", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class JacocoHelper {
   private static final String DEFAULT_COVERAGE_FILE_PATH;
   public static final JacocoHelper INSTANCE = new JacocoHelper();
   private static final String TAG = "JacocoHelper";

   static {
      StringBuilder var0 = new StringBuilder();
      var0.append(ConstantsKt.getEnvPath());
      var0.append('/');
      var0.append(AppManagerKt.getAppPackageName());
      var0.append("/coverage.ec");
      DEFAULT_COVERAGE_FILE_PATH = var0.toString();
   }

   private JacocoHelper() {
   }

   public final void generateEcFile(boolean param1) {
      // $FF: Couldn't be decompiled
   }

   public final String getDEFAULT_COVERAGE_FILE_PATH() {
      return DEFAULT_COVERAGE_FILE_PATH;
   }
}
