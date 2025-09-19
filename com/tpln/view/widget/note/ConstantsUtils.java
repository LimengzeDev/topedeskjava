package com.tpln.view.widget.note;

import com.tpln.core.base.constants.ConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(
   d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"},
   d2 = {"Lcom/tpln/view/widget/note/ConstantsUtils;", "", "()V", "Companion", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class ConstantsUtils {
   public static final String BOOK_NOTE_RESULT = "is_show_reward";
   private static final String CACHE_IMAGE_PATH_EDIT;
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final int DIARY_TYPE_PARAM_DAY_THINK = 1;
   public static final int DIARY_TYPE_PARAM_INSPIRE = 0;
   public static final String GET_COMMON_CONFIG = "commonConfig";
   public static final String IS_SHOW_REWARD = "is_show_reward";
   public static final String KEY_DAY_THINK_NOTE_ID = "key_day_think_note_id";
   private static final String PATH_ART;
   private static final String PATH_DAY_THINK;
   private static final String PATH_DAY_THINK_RECORD;
   private static final String PATH_DIR;
   private static final String PATH_IMG;
   public static final int SYN_ACTION_MP3_PLAY_END = 4111;
   public static final int SYN_ACTION_RECORD_SUCCESS = 110;
   public static final int SYN_ACTION_WRITE = 100;
   public static final int SYN_ACTION_WRITE_FAILED = 101;
   public static final int SYN_LETTER_WRITE = 1010;

   static {
      String var0 = ConstantsKt.getEnvPath();
      PATH_DIR = var0;
      StringBuilder var1 = new StringBuilder();
      var1.append(var0);
      var1.append("/ireading/article");
      PATH_ART = var1.toString();
      var1 = new StringBuilder();
      var1.append(var0);
      var1.append("/ireading/img");
      String var2 = var1.toString();
      PATH_IMG = var2;
      var1 = new StringBuilder();
      var1.append(var2);
      var1.append("/img_edit");
      CACHE_IMAGE_PATH_EDIT = var1.toString();
      var1 = new StringBuilder();
      var1.append(var0);
      var1.append("/ireading/daythink");
      String var4 = var1.toString();
      PATH_DAY_THINK = var4;
      StringBuilder var3 = new StringBuilder();
      var3.append(var4);
      var3.append("/record");
      PATH_DAY_THINK_RECORD = var3.toString();
   }

   @Metadata(
      d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0011\u0010\u0016\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u000e\u0010\u0018\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001d"},
      d2 = {"Lcom/tpln/view/widget/note/ConstantsUtils$Companion;", "", "()V", "BOOK_NOTE_RESULT", "", "CACHE_IMAGE_PATH_EDIT", "getCACHE_IMAGE_PATH_EDIT", "()Ljava/lang/String;", "DIARY_TYPE_PARAM_DAY_THINK", "", "DIARY_TYPE_PARAM_INSPIRE", "GET_COMMON_CONFIG", "IS_SHOW_REWARD", "KEY_DAY_THINK_NOTE_ID", "PATH_ART", "getPATH_ART", "PATH_DAY_THINK", "getPATH_DAY_THINK", "PATH_DAY_THINK_RECORD", "getPATH_DAY_THINK_RECORD", "PATH_DIR", "getPATH_DIR", "PATH_IMG", "getPATH_IMG", "SYN_ACTION_MP3_PLAY_END", "SYN_ACTION_RECORD_SUCCESS", "SYN_ACTION_WRITE", "SYN_ACTION_WRITE_FAILED", "SYN_LETTER_WRITE", "view_release"},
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

      public final String getCACHE_IMAGE_PATH_EDIT() {
         return ConstantsUtils.CACHE_IMAGE_PATH_EDIT;
      }

      public final String getPATH_ART() {
         return ConstantsUtils.PATH_ART;
      }

      public final String getPATH_DAY_THINK() {
         return ConstantsUtils.PATH_DAY_THINK;
      }

      public final String getPATH_DAY_THINK_RECORD() {
         return ConstantsUtils.PATH_DAY_THINK_RECORD;
      }

      public final String getPATH_DIR() {
         return ConstantsUtils.PATH_DIR;
      }

      public final String getPATH_IMG() {
         return ConstantsUtils.PATH_IMG;
      }
   }
}
