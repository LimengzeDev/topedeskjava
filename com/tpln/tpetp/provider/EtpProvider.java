package com.tpln.tpetp.provider;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.alibaba.android.arouter.facade.template.IProvider;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\tH&J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u000fH&J\b\u0010\u0011\u001a\u00020\tH&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\tH&J\b\u0010\u0014\u001a\u00020\u0005H&J\b\u0010\u0015\u001a\u00020\u0005H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\rH&J\b\u0010\u0018\u001a\u00020\u0003H&J\b\u0010\u0019\u001a\u00020\u0003H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\tH&J\b\u0010\u001c\u001a\u00020\u0003H&J\"\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020\u0007H&¨\u0006!"},
   d2 = {"Lcom/tpln/tpetp/provider/EtpProvider;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "disableEyeDistanceService", "", "etp2Enable", "", "getControlPopup", "", "getGLocalDataDirPath", "", "getGlocalETP", "getIsTest", "context", "Landroid/app/Activity;", "getMainEnter", "Landroidx/fragment/app/Fragment;", "getPushEnter", "getTokenId", "initConfig", "is4GETPShow", "isEtpOpen", "isLowVersionPAD", "netSetting", "activity", "publishGetGold", "resetEyeDistanceService", "set4GETPShow", "s", "toRead", "toVideoForResult", "extras", "Landroid/os/Bundle;", "requestCode", "crossprocess_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface EtpProvider extends IProvider {
   void disableEyeDistanceService();

   boolean etp2Enable();

   int getControlPopup();

   String getGLocalDataDirPath();

   String getGlocalETP();

   int getIsTest(Activity var1);

   Fragment getMainEnter();

   Fragment getPushEnter();

   String getTokenId();

   void initConfig();

   String is4GETPShow();

   boolean isEtpOpen();

   boolean isLowVersionPAD();

   void netSetting(Activity var1);

   void publishGetGold();

   void resetEyeDistanceService();

   void set4GETPShow(String var1);

   void toRead();

   void toVideoForResult(Activity var1, Bundle var2, int var3);
}
