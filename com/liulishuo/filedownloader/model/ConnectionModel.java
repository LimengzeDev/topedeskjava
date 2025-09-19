package com.liulishuo.filedownloader.model;

import android.content.ContentValues;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.util.Iterator;
import java.util.List;

public class ConnectionModel {
   public static final String CURRENT_OFFSET = "currentOffset";
   public static final String END_OFFSET = "endOffset";
   public static final String ID = "id";
   public static final String INDEX = "connectionIndex";
   public static final String START_OFFSET = "startOffset";
   private long currentOffset;
   private long endOffset;
   private int id;
   private int index;
   private long startOffset;

   public static long getTotalOffset(List<ConnectionModel> var0) {
      Iterator var3 = var0.iterator();

      long var1;
      ConnectionModel var4;
      for(var1 = 0L; var3.hasNext(); var1 += var4.getCurrentOffset() - var4.getStartOffset()) {
         var4 = (ConnectionModel)var3.next();
      }

      return var1;
   }

   public long getCurrentOffset() {
      return this.currentOffset;
   }

   public long getEndOffset() {
      return this.endOffset;
   }

   public int getId() {
      return this.id;
   }

   public int getIndex() {
      return this.index;
   }

   public long getStartOffset() {
      return this.startOffset;
   }

   public void setCurrentOffset(long var1) {
      this.currentOffset = var1;
   }

   public void setEndOffset(long var1) {
      this.endOffset = var1;
   }

   public void setId(int var1) {
      this.id = var1;
   }

   public void setIndex(int var1) {
      this.index = var1;
   }

   public void setStartOffset(long var1) {
      this.startOffset = var1;
   }

   public ContentValues toContentValues() {
      ContentValues var1 = new ContentValues();
      var1.put("id", this.id);
      var1.put("connectionIndex", this.index);
      var1.put("startOffset", this.startOffset);
      var1.put("currentOffset", this.currentOffset);
      var1.put("endOffset", this.endOffset);
      return var1;
   }

   public String toString() {
      return FileDownloadUtils.formatString("id[%d] index[%d] range[%d, %d) current offset(%d)", this.id, this.index, this.startOffset, this.endOffset, this.currentOffset);
   }
}
