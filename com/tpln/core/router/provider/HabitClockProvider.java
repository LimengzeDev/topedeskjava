package com.tpln.core.router.provider;

import androidx.appcompat.app.AppCompatActivity;
import com.alibaba.android.arouter.facade.template.IProvider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

@Metadata(
   d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H&J\b\u0010\n\u001a\u00020\u0005H&J\u001c\u0010\u000b\u001a\u00020\u00032\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030\rH&J\b\u0010\u000e\u001a\u00020\u0003H&J\u0016\u0010\u000f\u001a\u00020\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0005H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0005H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\u0016\u001a\u00020\u0003H&¨\u0006\u0017"},
   d2 = {"Lcom/tpln/core/router/provider/HabitClockProvider;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "asyncHabit", "", "checkShow", "", "createViewModel", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "isHome", "isHwChannel", "logout", "callback", "Lkotlin/Function1;", "refreshConfig", "setHabitClockInitSwitchCallback", "block", "Lkotlin/Function0;", "setHwChannel", "setSchool", "isSchool", "showGuide", "updateClock", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface HabitClockProvider extends IProvider {
   void asyncHabit();

   boolean checkShow();

   void createViewModel(AppCompatActivity var1, boolean var2);

   boolean isHwChannel();

   void logout(Function1<? super Boolean, Unit> var1);

   void refreshConfig();

   void setHabitClockInitSwitchCallback(Function0<Unit> var1);

   void setHwChannel(boolean var1);

   void setSchool(boolean var1);

   void showGuide(AppCompatActivity var1);

   void updateClock();
}
