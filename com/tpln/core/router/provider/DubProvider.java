package com.tpln.core.router.provider;

import android.app.Activity;
import android.os.Bundle;
import com.alibaba.android.arouter.facade.template.IProvider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

@Metadata(
   d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\tH&J\b\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\tH&J0\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH&J\b\u0010\u0014\u001a\u00020\tH&J\b\u0010\u0015\u001a\u00020\tH&J\b\u0010\u0016\u001a\u00020\u0003H&J\b\u0010\u0017\u001a\u00020\u0003H&J\b\u0010\u0018\u001a\u00020\fH&J\u0010\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u001bH&J\u0010\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u001bH&J\u0018\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\tH&J\b\u0010 \u001a\u00020\fH&J\b\u0010!\u001a\u00020\fH&J\u0010\u0010\"\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u001bH&J\u0010\u0010#\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u001bH&J\b\u0010$\u001a\u00020\fH&J\u0018\u0010%\u001a\u00020\f2\u0006\u0010&\u001a\u00020\t2\u0006\u0010'\u001a\u00020(H&J\u0010\u0010)\u001a\u00020\f2\u0006\u0010*\u001a\u00020\tH&J\u0010\u0010+\u001a\u00020\f2\u0006\u0010,\u001a\u00020\tH&J=\u0010-\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020\t2#\u0010/\u001a\u001f\u0012\u0013\u0012\u00110\t¢\u0006\f\b1\u0012\b\b\u000f\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020\f\u0018\u000100H&J=\u00102\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020(2#\u0010/\u001a\u001f\u0012\u0013\u0012\u00110(¢\u0006\f\b1\u0012\b\b\u000f\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020\f\u0018\u000100H&J\u0018\u00103\u001a\u00020\f2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u0003H&J\b\u00107\u001a\u00020\fH&J\u0010\u00108\u001a\u00020\f2\u0006\u00109\u001a\u00020\tH&J\u0018\u0010:\u001a\u00020\f2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u0003H&J \u0010;\u001a\u00020\f2\u0006\u0010<\u001a\u00020\t2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u0003H&R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0002\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0004¨\u0006@"},
   d2 = {"Lcom/tpln/core/router/provider/DubProvider;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "isLastSenNum", "", "()Z", "setLastSenNum", "(Z)V", "isPlayNotifycation", "checkReadStatusJson", "", "studentId", "delReadPass", "", "delReadStatus", "getETPGameUrl", "name", "paramGameUrl", "paramZipUrl", "paramVersion", "paramModuleCode", "getReadPass", "getWebUrlConfig", "isGameBook", "isGameVideo", "loginOut", "matchJumpBook", "activity", "Landroid/app/Activity;", "mathJumpVideo", "openETPGame", "gameUrl", "serverId", "reCheckReadStatus", "resetbookStartReadSentenceIndex", "returnBook", "returnVideo", "setBookStartReadSentenceIndex", "setCurrentPlayingStory", "educationOpinionID", "postion", "", "setReadPass", "pass", "setWebUrlConfig", "toJson", "showMainDialog", "tabId", "confirm", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "showStudyCenterDialog", "toDubBook", "bundle", "Landroid/os/Bundle;", "isFromMath", "toDubMain", "toDubOtherMain", "attentionId", "toDubVideo", "updateReadStatus", "putReadStatusJson", "thisSentencesTime", "", "isComplete", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface DubProvider extends IProvider {
   String checkReadStatusJson(String var1);

   void delReadPass();

   void delReadStatus(String var1);

   String getETPGameUrl(String var1, String var2, String var3, String var4, String var5);

   String getReadPass();

   String getWebUrlConfig();

   boolean isGameBook();

   boolean isGameVideo();

   boolean isLastSenNum();

   boolean isPlayNotifycation();

   void loginOut();

   void matchJumpBook(Activity var1);

   void mathJumpVideo(Activity var1);

   void openETPGame(String var1, String var2);

   void reCheckReadStatus();

   void resetbookStartReadSentenceIndex();

   void returnBook(Activity var1);

   void returnVideo(Activity var1);

   void setBookStartReadSentenceIndex();

   void setCurrentPlayingStory(String var1, int var2);

   void setLastSenNum(boolean var1);

   void setReadPass(String var1);

   void setWebUrlConfig(String var1);

   boolean showMainDialog(Activity var1, String var2, Function1<? super String, Unit> var3);

   boolean showStudyCenterDialog(Activity var1, int var2, Function1<? super Integer, Unit> var3);

   void toDubBook(Bundle var1, boolean var2);

   void toDubMain();

   void toDubOtherMain(String var1);

   void toDubVideo(Bundle var1, boolean var2);

   void updateReadStatus(String var1, long var2, boolean var4);
}
