package com.tpln.view.widget.note;

import java.util.List;

public class DayThinkDetailBean {
   private String articleId;
   private int audioNum;
   private String authorName;
   private String childId;
   private List<ContentBean> content;
   private String noteId;
   private int pictureNum;
   private String title;
   private int type;
   private long updateTime;
   private int wordNum;

   public String getArticleId() {
      return this.articleId;
   }

   public int getAudioNum() {
      return this.audioNum;
   }

   public String getAuthorName() {
      return this.authorName;
   }

   public String getChildId() {
      return this.childId;
   }

   public List<ContentBean> getContent() {
      return this.content;
   }

   public String getNoteId() {
      return this.noteId;
   }

   public int getPictureNum() {
      return this.pictureNum;
   }

   public String getTitle() {
      return this.title;
   }

   public int getType() {
      return this.type;
   }

   public long getUpdateTime() {
      return this.updateTime;
   }

   public int getWordNum() {
      return this.wordNum;
   }

   public void setArticleId(String var1) {
      this.articleId = var1;
   }

   public void setAudioNum(int var1) {
      this.audioNum = var1;
   }

   public void setAuthorName(String var1) {
      this.authorName = var1;
   }

   public void setChildId(String var1) {
      this.childId = var1;
   }

   public void setContent(List<ContentBean> var1) {
      this.content = var1;
   }

   public void setNoteId(String var1) {
      this.noteId = var1;
   }

   public void setPictureNum(int var1) {
      this.pictureNum = var1;
   }

   public void setTitle(String var1) {
      this.title = var1;
   }

   public void setType(int var1) {
      this.type = var1;
   }

   public void setUpdateTime(long var1) {
      this.updateTime = var1;
   }

   public void setWordNum(int var1) {
      this.wordNum = var1;
   }

   public static class ContentBean {
      public static final int ET_TYPE_IMG = 1;
      public static final int ET_TYPE_OTHER = 5;
      public static final int ET_TYPE_RECORD = 2;
      public static final int ET_TYPE_TEXT = 0;
      public static final int ET_TYPE_TITLE = 4;
      private String content;
      private int index;
      private long second;
      private int type;

      public String getContent() {
         return this.content;
      }

      public int getIndex() {
         return this.index;
      }

      public long getSecond() {
         return this.second;
      }

      public int getType() {
         return this.type;
      }

      public void setContent(String var1) {
         this.content = var1;
      }

      public void setIndex(int var1) {
         this.index = var1;
      }

      public void setSecond(long var1) {
         this.second = var1;
      }

      public void setType(int var1) {
         this.type = var1;
      }
   }
}
