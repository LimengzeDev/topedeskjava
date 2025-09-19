package com.tpln.desktop_login.infoset;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"},
   d2 = {"Lcom/tpln/desktop_login/infoset/InfoSetPagerBaseAdapter;", "Landroidx/fragment/app/FragmentPagerAdapter;", "fm", "Landroidx/fragment/app/FragmentManager;", "(Landroidx/fragment/app/FragmentManager;)V", "currentFragment", "Landroidx/fragment/app/Fragment;", "getCurrentFragment", "()Landroidx/fragment/app/Fragment;", "setCurrentFragment", "(Landroidx/fragment/app/Fragment;)V", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public abstract class InfoSetPagerBaseAdapter extends FragmentPagerAdapter {
   private Fragment currentFragment;

   public InfoSetPagerBaseAdapter(FragmentManager var1) {
      Intrinsics.checkNotNullParameter(var1, "fm");
      super(var1);
   }

   public final Fragment getCurrentFragment() {
      return this.currentFragment;
   }

   public final void setCurrentFragment(Fragment var1) {
      this.currentFragment = var1;
   }
}
