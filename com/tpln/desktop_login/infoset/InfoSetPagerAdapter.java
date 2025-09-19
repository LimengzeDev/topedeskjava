package com.tpln.desktop_login.infoset;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0016J \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0010"},
   d2 = {"Lcom/tpln/desktop_login/infoset/InfoSetPagerAdapter;", "Lcom/tpln/desktop_login/infoset/InfoSetPagerBaseAdapter;", "fm", "Landroidx/fragment/app/FragmentManager;", "(Landroidx/fragment/app/FragmentManager;)V", "getCount", "", "getItem", "Landroidx/fragment/app/Fragment;", "position", "setPrimaryItem", "", "container", "Landroid/view/ViewGroup;", "object", "", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class InfoSetPagerAdapter extends InfoSetPagerBaseAdapter {
   public InfoSetPagerAdapter(FragmentManager var1) {
      Intrinsics.checkNotNullParameter(var1, "fm");
      super(var1);
   }

   public int getCount() {
      return 4;
   }

   public Fragment getItem(int var1) {
      if (var1 != 0) {
         if (var1 != 1) {
            if (var1 != 2) {
               return var1 != 3 ? (Fragment)(new BirthdaySetFragment()) : (Fragment)(new GradeSetFragment());
            } else {
               return (Fragment)(new BirthdaySetFragment());
            }
         } else {
            return (Fragment)(new AreaSetFragment());
         }
      } else {
         return (Fragment)(new SexSetFragment());
      }
   }

   public void setPrimaryItem(ViewGroup var1, int var2, Object var3) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var3, "object");
      this.setCurrentFragment((Fragment)var3);
      super.setPrimaryItem(var1, var2, var3);
   }
}
