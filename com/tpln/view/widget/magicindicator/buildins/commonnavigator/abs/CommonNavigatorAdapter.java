package com.tpln.view.widget.magicindicator.buildins.commonnavigator.abs;

import android.content.Context;
import android.database.DataSetObservable;
import android.database.DataSetObserver;

public abstract class CommonNavigatorAdapter {
   private final DataSetObservable mDataSetObservable = new DataSetObservable();

   public abstract int getCount();

   public abstract IPagerIndicator getIndicator(Context var1);

   public abstract IPagerTitleView getTitleView(Context var1, int var2);

   public float getTitleWeight(Context var1, int var2) {
      return 1.0F;
   }

   public final void notifyDataSetChanged() {
      this.mDataSetObservable.notifyChanged();
   }

   public final void notifyDataSetInvalidated() {
      this.mDataSetObservable.notifyInvalidated();
   }

   public final void registerDataSetObserver(DataSetObserver var1) {
      this.mDataSetObservable.registerObserver(var1);
   }

   public final void unregisterDataSetObserver(DataSetObserver var1) {
      this.mDataSetObservable.unregisterObserver(var1);
   }
}
