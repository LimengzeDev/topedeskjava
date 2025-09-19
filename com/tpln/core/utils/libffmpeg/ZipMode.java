package com.tpln.core.utils.libffmpeg;

import java.io.Serializable;
import java.util.List;

public class ZipMode implements Serializable {
   private int id;
   private String isCallSrt;
   private String level;
   private String name;
   private String priority;
   private List<DialogListBean> sentenceList;
   private String totalTime;
   private String type;

   public int getId() {
      return this.id;
   }

   public String getIsCallSrt() {
      return this.isCallSrt;
   }

   public String getLevel() {
      return this.level;
   }

   public String getName() {
      return this.name;
   }

   public String getPriority() {
      return this.priority;
   }

   public List<DialogListBean> getSentenceList() {
      return this.sentenceList;
   }

   public String getTotalTime() {
      return this.totalTime;
   }

   public String getType() {
      return this.type;
   }

   public void setId(int var1) {
      this.id = var1;
   }

   public void setIsCallSrt(String var1) {
      this.isCallSrt = var1;
   }

   public void setLevel(String var1) {
      this.level = var1;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public void setPriority(String var1) {
      this.priority = var1;
   }

   public void setSentenceList(List<DialogListBean> var1) {
      this.sentenceList = var1;
   }

   public void setTotalTime(String var1) {
      this.totalTime = var1;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public static class DialogListBean {
      private String content_cn;
      private String content_en;
      private int play_begin;
      private int play_end;
      private int time_begin;
      private int time_end;

      public String getContent_cn() {
         return this.content_cn;
      }

      public String getContent_en() {
         return this.content_en;
      }

      public int getPlay_begin() {
         return this.play_begin;
      }

      public int getPlay_end() {
         return this.play_end;
      }

      public int getTime_begin() {
         return this.time_begin;
      }

      public int getTime_end() {
         return this.time_end;
      }

      public void setContent_cn(String var1) {
         this.content_cn = var1;
      }

      public void setContent_en(String var1) {
         this.content_en = var1;
      }

      public void setPlay_begin(int var1) {
         this.play_begin = var1;
      }

      public void setPlay_end(int var1) {
         this.play_end = var1;
      }

      public void setTime_begin(int var1) {
         this.time_begin = var1;
      }

      public void setTime_end(int var1) {
         this.time_end = var1;
      }
   }
}
