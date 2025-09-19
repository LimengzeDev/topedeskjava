package com.tpln.view.widget.note;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(
   d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u000e\u000fB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004J\b\u0010\b\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\t\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\b\u0010\f\u001a\u00020\rH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"},
   d2 = {"Lcom/tpln/view/widget/note/NoteEditBean;", "", "()V", "noteDayThinking", "Lcom/tpln/view/widget/note/NoteEditBean$NoteDayThinkingBean;", "readingInspiration", "Lcom/tpln/view/widget/note/NoteEditBean$ReadingInspirationBean;", "getNoteDayThinking", "getReadingInspiration", "setNoteDayThinking", "", "setReadingInspiration", "toString", "", "NoteDayThinkingBean", "ReadingInspirationBean", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class NoteEditBean {
   private NoteDayThinkingBean noteDayThinking;
   private ReadingInspirationBean readingInspiration;

   public final NoteDayThinkingBean getNoteDayThinking() {
      return this.noteDayThinking;
   }

   public final ReadingInspirationBean getReadingInspiration() {
      return this.readingInspiration;
   }

   public final void setNoteDayThinking(NoteDayThinkingBean var1) {
      this.noteDayThinking = var1;
   }

   public final void setReadingInspiration(ReadingInspirationBean var1) {
      this.readingInspiration = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("DayThinkDetailBean2{noteDayThinking=");
      var1.append(this.noteDayThinking);
      var1.append(", readingInspiration=");
      var1.append(this.readingInspiration);
      var1.append('}');
      return var1.toString();
   }

   @Metadata(
      d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0001%B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\u000fR\u001a\u0010\"\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001e¨\u0006&"},
      d2 = {"Lcom/tpln/view/widget/note/NoteEditBean$NoteDayThinkingBean;", "", "()V", "content", "", "Lcom/tpln/view/widget/note/NoteEditBean$NoteDayThinkingBean$ContentBean;", "getContent", "()Ljava/util/List;", "setContent", "(Ljava/util/List;)V", "id", "", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "noteId", "getNoteId", "setNoteId", "sign", "", "getSign", "()Z", "setSign", "(Z)V", "textLimitNum", "", "getTextLimitNum", "()I", "setTextLimitNum", "(I)V", "title", "getTitle", "setTitle", "titleLimitNum", "getTitleLimitNum", "setTitleLimitNum", "ContentBean", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class NoteDayThinkingBean {
      private List<ContentBean> content;
      private String id;
      private String noteId;
      private boolean sign;
      private int textLimitNum;
      private String title;
      private int titleLimitNum;

      public final List<ContentBean> getContent() {
         return this.content;
      }

      public final String getId() {
         return this.id;
      }

      public final String getNoteId() {
         return this.noteId;
      }

      public final boolean getSign() {
         return this.sign;
      }

      public final int getTextLimitNum() {
         return this.textLimitNum;
      }

      public final String getTitle() {
         return this.title;
      }

      public final int getTitleLimitNum() {
         return this.titleLimitNum;
      }

      public final void setContent(List<ContentBean> var1) {
         this.content = var1;
      }

      public final void setId(String var1) {
         this.id = var1;
      }

      public final void setNoteId(String var1) {
         this.noteId = var1;
      }

      public final void setSign(boolean var1) {
         this.sign = var1;
      }

      public final void setTextLimitNum(int var1) {
         this.textLimitNum = var1;
      }

      public final void setTitle(String var1) {
         this.title = var1;
      }

      public final void setTitleLimitNum(int var1) {
         this.titleLimitNum = var1;
      }

      @Metadata(
         d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\t\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000e¨\u0006\u0019"},
         d2 = {"Lcom/tpln/view/widget/note/NoteEditBean$NoteDayThinkingBean$ContentBean;", "", "()V", "content", "", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "index", "", "getIndex", "()I", "setIndex", "(I)V", "second", "", "getSecond", "()J", "setSecond", "(J)V", "type", "getType", "setType", "Companion", "view_release"},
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
            d2 = {"Lcom/tpln/view/widget/note/NoteEditBean$NoteDayThinkingBean$ContentBean$Companion;", "", "()V", "ET_TYPE_IMG", "", "ET_TYPE_OTHER", "ET_TYPE_RECORD", "ET_TYPE_TEXT", "ET_TYPE_TITLE", "view_release"},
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

   @Metadata(
      d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0016B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"},
      d2 = {"Lcom/tpln/view/widget/note/NoteEditBean$ReadingInspirationBean;", "", "()V", "content", "", "Lcom/tpln/view/widget/note/NoteEditBean$ReadingInspirationBean$ContentBeanX;", "getContent", "()Ljava/util/List;", "setContent", "(Ljava/util/List;)V", "id", "", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "textLimitNum", "", "getTextLimitNum", "()I", "setTextLimitNum", "(I)V", "ContentBeanX", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class ReadingInspirationBean {
      private List<ContentBeanX> content;
      private String id;
      private int textLimitNum;

      public final List<ContentBeanX> getContent() {
         return this.content;
      }

      public final String getId() {
         return this.id;
      }

      public final int getTextLimitNum() {
         return this.textLimitNum;
      }

      public final void setContent(List<ContentBeanX> var1) {
         this.content = var1;
      }

      public final void setId(String var1) {
         this.id = var1;
      }

      public final void setTextLimitNum(int var1) {
         this.textLimitNum = var1;
      }

      @Metadata(
         d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000e¨\u0006\u0015"},
         d2 = {"Lcom/tpln/view/widget/note/NoteEditBean$ReadingInspirationBean$ContentBeanX;", "", "()V", "content", "", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "index", "", "getIndex", "()I", "setIndex", "(I)V", "second", "getSecond", "setSecond", "type", "getType", "setType", "view_release"},
         k = 1,
         mv = {1, 6, 0},
         xi = 48
      )
      public static final class ContentBeanX {
         private String content;
         private int index;
         private int second;
         private int type;

         public final String getContent() {
            return this.content;
         }

         public final int getIndex() {
            return this.index;
         }

         public final int getSecond() {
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

         public final void setSecond(int var1) {
            this.second = var1;
         }

         public final void setType(int var1) {
            this.type = var1;
         }
      }
   }
}
