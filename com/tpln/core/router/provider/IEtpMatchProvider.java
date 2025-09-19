package com.tpln.core.router.provider;

import android.app.Activity;
import com.alibaba.android.arouter.facade.template.IProvider;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J \u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H&J(\u0010\f\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H&J\b\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&¨\u0006\u0014"},
   d2 = {"Lcom/tpln/core/router/provider/IEtpMatchProvider;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "openRace", "", "gameUrl", "", "serviceId", "openTalentShowH5Voice", "activity", "Landroid/app/Activity;", "url", "title", "openVideo", "isFrom", "switchVideo", "", "toDubBook", "toDubMain", "toDubOtherMain", "toDubVideo", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface IEtpMatchProvider extends IProvider {
   void openRace(String var1, String var2);

   void openTalentShowH5Voice(Activity var1, String var2, String var3);

   void openVideo(Activity var1, String var2, String var3, String var4);

   boolean switchVideo();

   void toDubBook(Activity var1);

   void toDubMain(Activity var1);

   void toDubOtherMain(Activity var1);

   void toDubVideo(Activity var1);
}
