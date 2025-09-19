package com.tpln.crossprocess;

import androidx.appcompat.app.AppCompatActivity;
import com.alibaba.android.arouter.facade.template.IProvider;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0005H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&¨\u0006\r"},
   d2 = {"Lcom/tpln/crossprocess/DeskTopProvider;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "doLoginInfo", "", "getLoginBeanString", "", "isInDeskTop", "", "setLoginBeanString", "loginBeanString", "toHomeOrOther", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "crossprocess_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface DeskTopProvider extends IProvider {
   void doLoginInfo();

   String getLoginBeanString();

   boolean isInDeskTop();

   void setLoginBeanString(String var1);

   void toHomeOrOther(AppCompatActivity var1);
}
