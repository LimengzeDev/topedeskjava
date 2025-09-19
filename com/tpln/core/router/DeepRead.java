package com.tpln.core.router;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(
   d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"},
   d2 = {"Lcom/tpln/core/router/DeepRead;", "", "()V", "Companion", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class DeepRead {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final String DEEP_READ_ENTRANCE = "/deepread/entrance";
   public static final String DEEP_READ_ENTRANCE_DESC = "精读入口";
   public static final String DEEP_READ_FIRST_PLAY = "key_dr_play_first";
   public static final String DEEP_READ_MAIN_JSON = "deepread-currentjson";
   public static final String DEEP_READ_MAIN_PATH = "/deepread/main";
   public static final String DEEP_READ_MAIN_PATH_DESC = "精读主界面";
   public static final String DEEP_READ_OPTION_DES = "/deepread/option_des";
   public static final String DEEP_READ_OPTION_DES_DESC = "精读自选说明";
   public static final String DEEP_READ_OPTION_ENTRANCE = "/deepread/option_entrance";
   public static final String DEEP_READ_OPTION_ENTRANCE_DESC = "精读自选入口";
   public static final String DEEP_READ_OPTION_LIST = "/deepread/option_list";
   public static final String DEEP_READ_OPTION_LIST_DESC = "精读自选入口列表";
   public static final String DEEP_READ_OPTION_REGULAR = "/deepread/option_regular";
   public static final String DEEP_READ_OPTION_REGULAR_DESC = "精读自选勋章说明";
   public static final String DEEP_READ_PROVIDER = "/deepread/provider";
   public static final String DEEP_READ_QUIZ_DETAIL = "/deepread/quiz_detail";
   public static final String DEEP_READ_QUIZ_DETAIL_DESC = "精读quiz详情界面";
   public static final String DEEP_READ_SHOW_BTN = "key_dr_show_btn";
   public static final String DEEP_READ_STUDY_FRAGMENT_PATH = "/deepread/deepreadstudy";
   public static final String DEEP_READ_STUDY_FRAGMENT_PATH_DESC = "精读书籍听读";
   public static final String GOLD_NUM = "gold_num";

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"},
      d2 = {"Lcom/tpln/core/router/DeepRead$Companion;", "", "()V", "DEEP_READ_ENTRANCE", "", "DEEP_READ_ENTRANCE_DESC", "DEEP_READ_FIRST_PLAY", "DEEP_READ_MAIN_JSON", "DEEP_READ_MAIN_PATH", "DEEP_READ_MAIN_PATH_DESC", "DEEP_READ_OPTION_DES", "DEEP_READ_OPTION_DES_DESC", "DEEP_READ_OPTION_ENTRANCE", "DEEP_READ_OPTION_ENTRANCE_DESC", "DEEP_READ_OPTION_LIST", "DEEP_READ_OPTION_LIST_DESC", "DEEP_READ_OPTION_REGULAR", "DEEP_READ_OPTION_REGULAR_DESC", "DEEP_READ_PROVIDER", "DEEP_READ_QUIZ_DETAIL", "DEEP_READ_QUIZ_DETAIL_DESC", "DEEP_READ_SHOW_BTN", "DEEP_READ_STUDY_FRAGMENT_PATH", "DEEP_READ_STUDY_FRAGMENT_PATH_DESC", "GOLD_NUM", "core_release"},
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
