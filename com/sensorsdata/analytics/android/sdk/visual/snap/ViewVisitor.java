package com.sensorsdata.analytics.android.sdk.visual.snap;

import android.view.View;
import java.util.List;

public abstract class ViewVisitor implements Pathfinder.Accumulator {
   private static final String TAG = "SA.ViewVisitor";
   private final List<Pathfinder.PathElement> mPath;
   private final Pathfinder mPathfinder;

   protected ViewVisitor(List<Pathfinder.PathElement> var1) {
      this.mPath = var1;
      this.mPathfinder = new Pathfinder();
   }

   public abstract void cleanup();

   protected abstract String name();

   public void visit(View var1) {
      this.mPathfinder.findTargetsInRoot(var1, this.mPath, this);
   }
}
