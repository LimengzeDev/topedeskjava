package com.liulishuo.filedownloader.services;

import com.liulishuo.filedownloader.util.FileDownloadHelper;
import com.liulishuo.filedownloader.util.FileDownloadUtils;

public class DefaultIdGenerator implements FileDownloadHelper.IdGenerator {
   public int generateId(String var1, String var2, boolean var3) {
      return var3 ? FileDownloadUtils.md5(FileDownloadUtils.formatString("%sp%s@dir", var1, var2)).hashCode() : FileDownloadUtils.md5(FileDownloadUtils.formatString("%sp%s", var1, var2)).hashCode();
   }

   public int transOldId(int var1, String var2, String var3, boolean var4) {
      return this.generateId(var2, var3, var4);
   }
}
