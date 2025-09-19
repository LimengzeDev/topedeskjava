package com.liulishuo.filedownloader;

import com.alibaba.sdk.android.httpdns.CacheTtlChanger;
import com.alibaba.sdk.android.httpdns.RequestIpType;

// $FF: synthetic class
public final class FileDownloader$$ExternalSyntheticLambda0 implements CacheTtlChanger {
   public static final FileDownloader$$ExternalSyntheticLambda0 INSTANCE = new FileDownloader$$ExternalSyntheticLambda0();

   // $FF: synthetic method
   private FileDownloader$$ExternalSyntheticLambda0() {
   }

   public final int changeCacheTtl(String var1, RequestIpType var2, int var3) {
      return FileDownloader.lambda$buildInitConfig$0(var1, var2, var3);
   }
}
