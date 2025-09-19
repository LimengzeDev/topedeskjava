package com.tpln.view.widget.note;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u00020\u0001:\u0001.B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\"\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0006\"\u0004\b\u001e\u0010\bR\u001a\u0010\u001f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\f\"\u0004\b!\u0010\u000eR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0006\"\u0004\b$\u0010\bR\u001a\u0010%\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\f\"\u0004\b'\u0010\u000eR\u001c\u0010(\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0006\"\u0004\b*\u0010\bR\u001a\u0010+\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\f\"\u0004\b-\u0010\u000e¨\u0006/"},
   d2 = {"Lcom/tpln/view/widget/note/NoteDetailBean;", "", "()V", "articleId", "", "getArticleId", "()Ljava/lang/String;", "setArticleId", "(Ljava/lang/String;)V", "audioNum", "", "getAudioNum", "()I", "setAudioNum", "(I)V", "authorName", "getAuthorName", "setAuthorName", "childId", "getChildId", "setChildId", "content", "", "Lcom/tpln/view/widget/note/NoteDetailBean$ContentBean;", "getContent", "()Ljava/util/List;", "setContent", "(Ljava/util/List;)V", "noteId", "getNoteId", "setNoteId", "pictureNum", "getPictureNum", "setPictureNum", "title", "getTitle", "setTitle", "type", "getType", "setType", "updateTime", "getUpdateTime", "setUpdateTime", "wordNum", "getWordNum", "setWordNum", "ContentBean", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class NoteDetailBean {
   private String articleId;
   private int audioNum;
   private String authorName;
   private String childId;
   private List<ContentBean> content;
   private String noteId;
   private int pictureNum;
   private String title;
   private int type;
   private String updateTime;
   private int wordNum;

   public final String getArticleId() {
      return this.articleId;
   }

   public final int getAudioNum() {
      return this.audioNum;
   }

   public final String getAuthorName() {
      return this.authorName;
   }

   public final String getChildId() {
      return this.childId;
   }

   public final List<ContentBean> getContent() {
      return this.content;
   }

   public final String getNoteId() {
      return this.noteId;
   }

   public final int getPictureNum() {
      return this.pictureNum;
   }

   public final String getTitle() {
      return this.title;
   }

   public final int getType() {
      return this.type;
   }

   public final String getUpdateTime() {
      return this.updateTime;
   }

   public final int getWordNum() {
      return this.wordNum;
   }

   public final void setArticleId(String var1) {
      this.articleId = var1;
   }

   public final void setAudioNum(int var1) {
      this.audioNum = var1;
   }

   public final void setAuthorName(String var1) {
      this.authorName = var1;
   }

   public final void setChildId(String var1) {
      this.childId = var1;
   }

   public final void setContent(List<ContentBean> var1) {
      this.content = var1;
   }

   public final void setNoteId(String var1) {
      this.noteId = var1;
   }

   public final void setPictureNum(int var1) {
      this.pictureNum = var1;
   }

   public final void setTitle(String var1) {
      this.title = var1;
   }

   public final void setType(int var1) {
      this.type = var1;
   }

   public final void setUpdateTime(String var1) {
      this.updateTime = var1;
   }

   public final void setWordNum(int var1) {
      this.wordNum = var1;
   }

   @Metadata(
      d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\t\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000e¨\u0006\u0019"},
      d2 = {"Lcom/tpln/view/widget/note/NoteDetailBean$ContentBean;", "", "()V", "content", "", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "index", "", "getIndex", "()I", "setIndex", "(I)V", "second", "", "getSecond", "()J", "setSecond", "(J)V", "type", "getType", "setType", "Companion", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class ContentBean {
      public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
      public static final int ET_TYPE_IMG = 1;
      public static final int ET_TYPE_OTHER = 5;
      public static final int ET_TYPE_RECORD = 2;
      public static final int ET_TYPE_TEXT = 0;
      public static final int ET_TYPE_TITLE = 4;
      private String content;
      private int index;
      private long second;
      private int type;

      public final String getContent() {
         return this.content;
      }

      public final int getIndex() {
         return this.index;
      }

      public final long getSecond() {
         return this.second;
      }

      public final int getType() {
         return this.type;
      }

      public final void setContent(String var1) {
         this.content = var1;
      }

      public final void setIndex(int var1) {
         this.index = var1;
      }

      public final void setSecond(long var1) {
         this.second = var1;
      }

      public final void setType(int var1) {
         this.type = var1;
      }

      @Metadata(
         d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"},
         d2 = {"Lcom/tpln/view/widget/note/NoteDetailBean$ContentBean$Companion;", "", "()V", "ET_TYPE_IMG", "", "ET_TYPE_OTHER", "ET_TYPE_RECORD", "ET_TYPE_TEXT", "ET_TYPE_TITLE", "view_release"},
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
}
