package com.tpln.webview;

import com.tpln.core.base.constants.ConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u001a\u0010\u000f\u001a\u00020\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"},
   d2 = {"ACTION_EBOOK_UPLOAD_INFO", "", "AV_ACTION_NODE_RESOURCE_DOWNLOAD_FINISH", "DATA_EXTRA_KEY_MED_ENTER_AUDIOVISUAL", "ERROR_URL", "EXIT_URL", "EXTRA_INTENT_DOWNLOAD_SUCCESS", "EXTRA_INTENT_EBOOK_ID", "HOME_HIDE_MED_JUMP_AV_GAME_LOADING", "LDBUS_KEY_PAY_SUCCESS", "TPS_AGE_STATE", "TPS_APP_ID", "WEB_INTERACTION", "WEB_RELOAD", "WEB_SETTING_HEADER", "webDir", "getWebDir", "()Ljava/lang/String;", "setWebDir", "(Ljava/lang/String;)V", "webview_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class WebContsKt {
   public static final String ACTION_EBOOK_UPLOAD_INFO = "ebook.intent.action.UPLOAD_INFO";
   public static final String AV_ACTION_NODE_RESOURCE_DOWNLOAD_FINISH = "av_action_node_resource_download_finish";
   public static final String DATA_EXTRA_KEY_MED_ENTER_AUDIOVISUAL = "medEnterAudiovisual";
   public static final String ERROR_URL = "file:///android_asset/no_net_error.html";
   public static final String EXIT_URL = "file:///android_asset/no_net_error_exit.html";
   public static final String EXTRA_INTENT_DOWNLOAD_SUCCESS = "isSuccess";
   public static final String EXTRA_INTENT_EBOOK_ID = "ebook.intent.extra.EBOOK_ID";
   public static final String HOME_HIDE_MED_JUMP_AV_GAME_LOADING = "home_hide_med_jump_av_game_loading";
   public static final String LDBUS_KEY_PAY_SUCCESS = "ldbus_key_pay_success";
   public static final String TPS_AGE_STATE = "tps_age_state";
   public static final String TPS_APP_ID = "tps_app_id";
   public static final String WEB_INTERACTION = "web_interaction";
   public static final String WEB_RELOAD = "web_reload";
   public static final String WEB_SETTING_HEADER = "webview_settings_headers";
   private static String webDir;

   static {
      StringBuilder var0 = new StringBuilder();
      var0.append(ConstantsKt.getEnvPath());
      var0.append("web/");
      webDir = var0.toString();
   }

   public static final String getWebDir() {
      return webDir;
   }

   public static final void setWebDir(String var0) {
      Intrinsics.checkNotNullParameter(var0, "<set-?>");
      webDir = var0;
   }
}
