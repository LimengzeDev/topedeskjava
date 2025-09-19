package com.tpln.desktop_login.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.view.View;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.core.exts.ActivityKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.utils.L;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.databinding.ActivityInteriorEntranceBinding;
import com.tpln.desktop_login.databinding.ItemInteriorEntranceBinding;
import com.tpln.desktop_login.utils.NetCheckUtilsKt;
import com.tpln.desktop_login.utils.OnNetListener;
import com.tpln.mvvm.activity.StateLessActivity;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0003J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0011H\u0016J\b\u0010\u0017\u001a\u00020\u0011H\u0016J\b\u0010\u0018\u001a\u00020\u0011H\u0016R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR&\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"},
   d2 = {"Lcom/tpln/desktop_login/activity/InteriorEntranceActivity;", "Lcom/tpln/mvvm/activity/StateLessActivity;", "Lcom/tpln/desktop_login/databinding/ActivityInteriorEntranceBinding;", "()V", "demoList", "", "Lcom/tpln/desktop_login/activity/InteriorEntranceActivity$DemoInfoBean;", "getDemoList", "()Ljava/util/List;", "mDemoAdapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/desktop_login/databinding/ItemInteriorEntranceBinding;", "getMDemoAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "setMDemoAdapter", "(Lcom/tpln/view/adapter/BaseRVSimpleAdapter;)V", "bindAction", "", "getDns", "", "getLayoutId", "", "initData", "initObserve", "initView", "DemoInfoBean", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class InteriorEntranceActivity extends StateLessActivity<ActivityInteriorEntranceBinding> {
   private final List<DemoInfoBean> demoList;
   private BaseRVSimpleAdapter<DemoInfoBean, ItemInteriorEntranceBinding> mDemoAdapter;

   public InteriorEntranceActivity() {
      List var1 = (List)(new ArrayList());
      this.demoList = var1;
      this.mDemoAdapter = (BaseRVSimpleAdapter)(new BaseRVSimpleAdapter<DemoInfoBean, ItemInteriorEntranceBinding>(this, var1, R.layout.item_interior_entrance, null.INSTANCE) {
         public void bindOtherViewIfNeed(ItemInteriorEntranceBinding var1, DemoInfoBean var2, int var3) {
            Intrinsics.checkNotNullParameter(var1, "binding");
            Intrinsics.checkNotNullParameter(var2, "t");
            super.bindOtherViewIfNeed((ViewDataBinding)var1, var2, var3);
            var1.tvDemoName.setText((CharSequence)var2.getDemoName());
         }
      });
   }

   private final String getDns() {
      Object var2 = this.getSystemService("connectivity");
      Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type android.net.ConnectivityManager");
      ConnectivityManager var6 = (ConnectivityManager)var2;
      Network var5 = var6.getActiveNetwork();
      StringBuilder var4 = new StringBuilder();
      Unit var7 = null;
      InetAddress var3 = null;
      InteriorEntranceActivity var10;
      if (var5 != null) {
         LinkProperties var11 = var6.getLinkProperties(var5);
         var7 = var3;
         if (var11 != null) {
            List var8 = var11.getDnsServers();
            Intrinsics.checkNotNullExpressionValue(var8, "it.dnsServers");

            for(Iterator var9 = var8.iterator(); var9.hasNext(); var4.append(var3.getHostAddress())) {
               var3 = (InetAddress)var9.next();
               StringBuilder var13 = new StringBuilder();
               var13.append("DNS Server: ");
               var13.append(var3.getHostAddress());
               L.d(var13.toString());
               boolean var1;
               if (((CharSequence)var4).length() > 0) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               if (var1) {
                  var4.append(",");
               }
            }

            var7 = Unit.INSTANCE;
         }

         if (var7 == null) {
            var10 = (InteriorEntranceActivity)this;
            L.d("No LinkProperties found.");
         }

         var7 = Unit.INSTANCE;
      }

      if (var7 == null) {
         var10 = (InteriorEntranceActivity)this;
         L.d("No active network found.");
      }

      String var12 = var4.toString();
      Intrinsics.checkNotNullExpressionValue(var12, "sb.toString()");
      return var12;
   }

   public void bindAction() {
   }

   public final List<DemoInfoBean> getDemoList() {
      return this.demoList;
   }

   public int getLayoutId() {
      return R.layout.activity_interior_entrance;
   }

   public final BaseRVSimpleAdapter<DemoInfoBean, ItemInteriorEntranceBinding> getMDemoAdapter() {
      return this.mDemoAdapter;
   }

   public void initData() {
   }

   public void initObserve() {
   }

   public void initView() {
      ((ActivityInteriorEntranceBinding)this.getBinding()).rvDemo.setLayoutManager((RecyclerView.LayoutManager)(new LinearLayoutManager((Context)this)));
      ((ActivityInteriorEntranceBinding)this.getBinding()).rvDemo.setAdapter((RecyclerView.Adapter)this.mDemoAdapter);
      ViewKt.clickDelay$default((View)((ActivityInteriorEntranceBinding)this.getBinding()).btnBack, (Function1)((Function1)(new Function1<ImageView, Unit>(this) {
         final InteriorEntranceActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.finish();
         }
      })), 0, 0, false, 14, (Object)null);
      ((ActivityInteriorEntranceBinding)this.getBinding()).rvDemo.addItemDecoration((RecyclerView.ItemDecoration)(new RecyclerView.ItemDecoration(this) {
         final InteriorEntranceActivity this$0;

         {
            this.this$0 = var1;
         }

         public void getItemOffsets(Rect var1, View var2, RecyclerView var3, RecyclerView.State var4) {
            Intrinsics.checkNotNullParameter(var1, "outRect");
            Intrinsics.checkNotNullParameter(var2, "view");
            Intrinsics.checkNotNullParameter(var3, "parent");
            Intrinsics.checkNotNullParameter(var4, "state");
            var1.set(0, 0, 0, (int)this.this$0.getResources().getDimension(R.dimen.dp_10));
         }
      }));
      List var1 = this.demoList;
      var1.add(new DemoInfoBean("dig-ping", (Function0)(new Function0<Unit>(this) {
         final InteriorEntranceActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke() {
            NetCheckUtilsKt.setNetListener((OnNetListener)(new OnNetListener(this.this$0) {
               final InteriorEntranceActivity this$0;

               {
                  this.this$0 = var1;
               }

               public void onResult(String var1, String var2) {
                  Intrinsics.checkNotNullParameter(var1, "ip");
                  Intrinsics.checkNotNullParameter(var2, "dns");
                  NetCheckActivity.Companion var5 = NetCheckActivity.Companion;
                  Activity var4 = (Activity)this.this$0;
                  StringBuilder var3 = new StringBuilder();
                  var3.append("https://dig.tope365.com?dns=");
                  var3.append(var2);
                  var3.append("&localDns=");
                  var3.append(this.this$0.getDns());
                  var5.start(var4, var3.toString());
               }
            }));
         }
      })));
      var1.add(new DemoInfoBean("uninstall-app", (Function0)(new Function0<Unit>(this) {
         final InteriorEntranceActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke() {
            ActivityKt.open$default((Activity)this.this$0, UninstallActivity.class, (Intent)null, 2, (Object)null);
         }
      })));
      this.mDemoAdapter.setData(this.demoList);
   }

   public final void setMDemoAdapter(BaseRVSimpleAdapter<DemoInfoBean, ItemInteriorEntranceBinding> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.mDemoAdapter = var1;
   }

   @Metadata(
      d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"},
      d2 = {"Lcom/tpln/desktop_login/activity/InteriorEntranceActivity$DemoInfoBean;", "", "demoName", "", "itemClick", "Lkotlin/Function0;", "", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getDemoName", "()Ljava/lang/String;", "setDemoName", "(Ljava/lang/String;)V", "getItemClick", "()Lkotlin/jvm/functions/Function0;", "setItemClick", "(Lkotlin/jvm/functions/Function0;)V", "desktop_login_release"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class DemoInfoBean {
      private String demoName;
      private Function0<Unit> itemClick;

      public DemoInfoBean(String var1, Function0<Unit> var2) {
         Intrinsics.checkNotNullParameter(var1, "demoName");
         super();
         this.demoName = var1;
         this.itemClick = var2;
      }

      // $FF: synthetic method
      public DemoInfoBean(String var1, Function0 var2, int var3, DefaultConstructorMarker var4) {
         if ((var3 & 2) != 0) {
            var2 = null;
         }

         this(var1, var2);
      }

      public final String getDemoName() {
         return this.demoName;
      }

      public final Function0<Unit> getItemClick() {
         return this.itemClick;
      }

      public final void setDemoName(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.demoName = var1;
      }

      public final void setItemClick(Function0<Unit> var1) {
         this.itemClick = var1;
      }
   }
}
