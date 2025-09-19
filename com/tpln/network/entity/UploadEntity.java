package com.tpln.network.entity;

import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002B\u0005¢\u0006\u0002\u0010\u0004R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006\u000e"},
   d2 = {"Lcom/tpln/network/entity/UploadEntity;", "T", "Lcom/tpln/network/entity/RequestEntity;", "Lcom/tpln/network/entity/ResponseEntity;", "()V", "fileName", "", "getFileName", "()Ljava/lang/String;", "setFileName", "(Ljava/lang/String;)V", "filePath", "getFilePath", "setFilePath", "network_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class UploadEntity<T> extends RequestEntity<ResponseEntity<?>> {
   private String fileName;
   private String filePath;

   public final String getFileName() {
      return this.fileName;
   }

   public final String getFilePath() {
      return this.filePath;
   }

   public final void setFileName(String var1) {
      this.fileName = var1;
   }

   public final void setFilePath(String var1) {
      this.filePath = var1;
   }
}
