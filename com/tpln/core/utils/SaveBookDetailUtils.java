package com.tpln.core.utils;

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J\u0006\u0010\u000b\u001a\u00020\tJ\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0005R\u0019\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"},
   d2 = {"Lcom/tpln/core/utils/SaveBookDetailUtils;", "", "()V", "mList", "", "Landroid/app/Activity;", "getMList", "()Ljava/util/List;", "addActivity", "", "mActivity", "closeAllActivities", "removeActivity", "activity", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class SaveBookDetailUtils {
   public static final SaveBookDetailUtils INSTANCE = new SaveBookDetailUtils();
   private static final List<Activity> mList = (List)(new ArrayList());

   private SaveBookDetailUtils() {
   }

   public final void addActivity(Activity var1) {
      Intrinsics.checkNotNullParameter(var1, "mActivity");
      List var2 = mList;
      Intrinsics.checkNotNull(var2);
      if (var2.size() < 1) {
         var2.add(var1);
      } else {
         ((Activity)var2.get(0)).finish();
         var2.remove(0);
         var2.add(var1);
      }

   }

   public final void closeAllActivities() {
      List var3 = mList;
      if (var3 != null && var3.size() != 0) {
         int var1 = 0;

         for(int var2 = var3.size(); var1 < var2; ++var1) {
            ((Activity)mList.get(var1)).finish();
         }

         mList.clear();
      }

   }

   public final List<Activity> getMList() {
      return mList;
   }

   public final void removeActivity(Activity var1) {
      Intrinsics.checkNotNullParameter(var1, "activity");
      List var2 = mList;
      if (var2 != null && var2.contains(var1)) {
         var2.remove(var1);
      }

   }
}
