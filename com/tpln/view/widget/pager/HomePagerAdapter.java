package com.tpln.view.widget.pager;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eJ\b\u0010\u0011\u001a\u00020\u000eH\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\u0010\u0010\u0016\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\u0014\u0010\u0017\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\u0016\u0010\u0018\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"},
   d2 = {"Lcom/tpln/view/widget/pager/HomePagerAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "activity", "Landroidx/fragment/app/FragmentActivity;", "(Landroidx/fragment/app/FragmentActivity;)V", "mFragmentLists", "", "Lcom/tpln/view/widget/pager/HomePagerTabItemEntity;", "addFragments", "", "fragments", "createFragment", "Landroidx/fragment/app/Fragment;", "position", "", "getFragment", "getHomeTabItem", "getItemCount", "hasLottieNameFragment", "", "name", "", "hasNameFragment", "setFragments", "updateFragmentWithPosition", "fragment", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class HomePagerAdapter extends FragmentStateAdapter {
   private final FragmentActivity activity;
   private List<HomePagerTabItemEntity> mFragmentLists;

   public HomePagerAdapter(FragmentActivity var1) {
      Intrinsics.checkNotNullParameter(var1, "activity");
      super(var1);
      this.activity = var1;
      this.mFragmentLists = (List)(new ArrayList());
   }

   public final void addFragments(List<HomePagerTabItemEntity> var1) {
      Intrinsics.checkNotNullParameter(var1, "fragments");
      this.mFragmentLists.addAll((Collection)var1);
      this.notifyDataSetChanged();
   }

   public Fragment createFragment(int var1) {
      Object var2 = ((HomePagerTabItemEntity)this.mFragmentLists.get(var1)).getCls().newInstance();
      Fragment var3 = (Fragment)var2;
      var3.setArguments(((HomePagerTabItemEntity)this.mFragmentLists.get(var1)).getBundle());
      Intrinsics.checkNotNullExpressionValue(var2, "mFragmentLists[position]…osition].bundle\n        }");
      return var3;
   }

   public final Fragment getFragment(int var1) {
      FragmentManager var3 = this.activity.getSupportFragmentManager();
      StringBuilder var2 = new StringBuilder();
      var2.append('f');
      var2.append(var1);
      return var3.findFragmentByTag(var2.toString());
   }

   public final HomePagerTabItemEntity getHomeTabItem(int var1) {
      return (HomePagerTabItemEntity)this.mFragmentLists.get(var1);
   }

   public int getItemCount() {
      return this.mFragmentLists.size();
   }

   public final boolean hasLottieNameFragment(String var1) {
      CharSequence var5 = (CharSequence)var1;
      boolean var3 = TextUtils.isEmpty(var5);
      boolean var2 = false;
      if (!var3) {
         Iterator var4 = ((Iterable)this.mFragmentLists).iterator();

         Object var6;
         do {
            if (!var4.hasNext()) {
               var6 = null;
               break;
            }

            var6 = var4.next();
         } while(!TextUtils.equals((CharSequence)((HomePagerTabItemEntity)var6).getLottieFileName(), var5));

         if (var6 != null) {
            var2 = true;
         }
      }

      return var2;
   }

   public final boolean hasNameFragment(String var1) {
      CharSequence var4 = (CharSequence)var1;
      boolean var3 = TextUtils.isEmpty(var4);
      boolean var2 = false;
      if (!var3) {
         Iterator var5 = ((Iterable)this.mFragmentLists).iterator();

         Object var6;
         do {
            if (!var5.hasNext()) {
               var6 = null;
               break;
            }

            var6 = var5.next();
         } while(!TextUtils.equals((CharSequence)((HomePagerTabItemEntity)var6).getTabName(), var4));

         if (var6 != null) {
            var2 = true;
         }
      }

      return var2;
   }

   public final void setFragments(List<HomePagerTabItemEntity> var1) {
      Intrinsics.checkNotNullParameter(var1, "fragments");
      this.mFragmentLists.clear();
      this.mFragmentLists.addAll((Collection)var1);
      this.notifyDataSetChanged();
   }

   public final void updateFragmentWithPosition(int var1, HomePagerTabItemEntity var2) {
      Intrinsics.checkNotNullParameter(var2, "fragment");
      this.mFragmentLists.remove(var1);
      this.mFragmentLists.add(var1, var2);
   }
}
