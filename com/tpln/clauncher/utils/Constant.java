package com.tpln.clauncher.utils;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"},
   d2 = {"Lcom/tpln/clauncher/utils/Constant;", "", "()V", "Companion", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class Constant {
   public static final String ACTION_BROADCAST_CHECK_APK_INSTALL = "action.BROADCAST_CHECK_APK_INSTALL";
   public static final String ACTION_BROADCAST_DOWNLOAD_APK_RESOURCE = "action.BROADCAST_DOWNLOAD_APK_RESOURCE";
   public static final String ACTION_BROADCAST_INSTALL_APK = "action.BROADCAST_INSTALL_APK";
   public static final String ACTION_BROADCAST_INSTALL_CONFIRM = "action.BROADCAST_INSTALL_CONFIRM";
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final String EXTRA_ALLOW_DOWNLOAD = "extra.ALLOW_DOWNLOAD";
   public static final String EXTRA_ALLOW_UPDATE = "extra.ALLOW_UPDATE";
   public static final String EXTRA_APP_ID = "extra.APP_ID";
   public static final String EXTRA_CHANNEL = "extra.CHANNEL";
   public static final String EXTRA_CONFIRM_MESSAGE = "extra.CONFIRM_MESSAGE";
   public static final String EXTRA_DOWNLOAD_CACHE_FILE_NAME = "extra.DOWNLOAD_CACHE_FILE_NAME";
   public static final String EXTRA_DOWNLOAD_LINK = "extra.DOWNLOAD_LINK";
   public static final String EXTRA_DOWNLOAD_LINK_BATCH_MODE_LEVEL = "extra.DOWNLOAD_LINK_BATCH_MODE_LEVEL";
   public static final String EXTRA_DOWNLOAD_LINK_MODE = "extra.DOWNLOAD_LINK_MODE";
   public static final String EXTRA_DOWNLOAD_STORAGE_PATH = "extra.DOWNLOAD_STORAGE_PATH";
   public static final String EXTRA_PACKAGE_NAME = "extra.PACKAGE_NAME";
   public static final String EXTRA_PRODUCT_POWER = "extra.PRODUCT_POWER";
   public static final String EXTRA_SCREEN_STATES = "extra.SCREEN_STATES";
   public static final String HW_CHANNEL_I5 = "i5hw001";
   public static final String HW_CHANNEL_TCL = "tptclsea000";
   public static final String META_DATA_CHANNEL_TPHW000 = "tphw000";
   public static final String beat_cancel_mc = "143922495685369135246";
   public static final String beat_mc = "143922495685364782482";
   public static final String beat_onekey_mc = "143922495685367451890";
   public static final String calendar_pv = "143922495685370419546";
   public static final String desktop_pv = "143922495685358623018";
   public static final String home_pv = "143922495685360512145";
   public static final String msg_click_pv = "143969921094291985060";
   public static final String msg_reject_pv = "143969921094295578479";
   public static final String msg_turn_fail_pv = "143969921094294351392";
   public static final String new_ok_mc = "143922495685363055702";
   public static final String new_pv = "143922495685361832697";

   @Metadata(
      d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006&"},
      d2 = {"Lcom/tpln/clauncher/utils/Constant$Companion;", "", "()V", "ACTION_BROADCAST_CHECK_APK_INSTALL", "", "ACTION_BROADCAST_DOWNLOAD_APK_RESOURCE", "ACTION_BROADCAST_INSTALL_APK", "ACTION_BROADCAST_INSTALL_CONFIRM", "EXTRA_ALLOW_DOWNLOAD", "EXTRA_ALLOW_UPDATE", "EXTRA_APP_ID", "EXTRA_CHANNEL", "EXTRA_CONFIRM_MESSAGE", "EXTRA_DOWNLOAD_CACHE_FILE_NAME", "EXTRA_DOWNLOAD_LINK", "EXTRA_DOWNLOAD_LINK_BATCH_MODE_LEVEL", "EXTRA_DOWNLOAD_LINK_MODE", "EXTRA_DOWNLOAD_STORAGE_PATH", "EXTRA_PACKAGE_NAME", "EXTRA_PRODUCT_POWER", "EXTRA_SCREEN_STATES", "HW_CHANNEL_I5", "HW_CHANNEL_TCL", "META_DATA_CHANNEL_TPHW000", "beat_cancel_mc", "beat_mc", "beat_onekey_mc", "calendar_pv", "desktop_pv", "home_pv", "msg_click_pv", "msg_reject_pv", "msg_turn_fail_pv", "new_ok_mc", "new_pv", "isHWChannel", "", "channel", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final boolean isHWChannel(String var1) {
         Intrinsics.checkNotNullParameter(var1, "channel");
         return ArraysKt.contains(new String[]{"tphw000", "i5hw001", "tptclsea000"}, var1);
      }
   }
}
