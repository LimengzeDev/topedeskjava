package com.tpln.core.base.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"},
   d2 = {"Lcom/tpln/core/base/adapter/PagerFragmentAdapter;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "fm", "Landroidx/fragment/app/FragmentManager;", "list", "", "Landroidx/fragment/app/Fragment;", "(Landroidx/fragment/app/FragmentManager;Ljava/util/List;)V", "getCount", "", "getItem", "position", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class PagerFragmentAdapter extends FragmentStatePagerAdapter {
   private final FragmentManager fm;
   private final List<Fragment> list;

   public PagerFragmentAdapter(FragmentManager var1, List<Fragment> var2) {
      Intrinsics.checkNotNullParameter(var1, "fm");
      super(var1);
      this.fm = var1;
      this.list = var2;
   }

   public int getCount() {
      List var2 = this.list;
      int var1;
      if (var2 != null) {
         var1 = var2.size();
      } else {
         var1 = 0;
      }

      return var1;
   }

   public Fragment getItem(int var1) {
      List var2 = this.list;
      Fragment var4;
      if (var2 != null) {
         Fragment var3 = (Fragment)var2.get(var1);
         var4 = var3;
         if (var3 != null) {
            return var4;
         }
      }

      var4 = new Fragment();
      return var4;
   }
}
