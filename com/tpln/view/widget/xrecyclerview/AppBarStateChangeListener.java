package com.tpln.view.widget.xrecyclerview;

import com.google.android.material.appbar.AppBarLayout;

public abstract class AppBarStateChangeListener implements AppBarLayout.OnOffsetChangedListener {
   private State mCurrentState;

   public AppBarStateChangeListener() {
      this.mCurrentState = AppBarStateChangeListener.State.IDLE;
   }

   public final void onOffsetChanged(AppBarLayout var1, int var2) {
      if (var2 == 0) {
         if (this.mCurrentState != AppBarStateChangeListener.State.EXPANDED) {
            this.onStateChanged(var1, AppBarStateChangeListener.State.EXPANDED);
         }

         this.mCurrentState = AppBarStateChangeListener.State.EXPANDED;
      } else if (Math.abs(var2) >= var1.getTotalScrollRange()) {
         if (this.mCurrentState != AppBarStateChangeListener.State.COLLAPSED) {
            this.onStateChanged(var1, AppBarStateChangeListener.State.COLLAPSED);
         }

         this.mCurrentState = AppBarStateChangeListener.State.COLLAPSED;
      } else {
         if (this.mCurrentState != AppBarStateChangeListener.State.IDLE) {
            this.onStateChanged(var1, AppBarStateChangeListener.State.IDLE);
         }

         this.mCurrentState = AppBarStateChangeListener.State.IDLE;
      }

   }

   public abstract void onStateChanged(AppBarLayout var1, State var2);

   public static enum State {
      private static final State[] $VALUES = $values();
      COLLAPSED,
      EXPANDED,
      IDLE;

      // $FF: synthetic method
      private static State[] $values() {
         return new State[]{EXPANDED, COLLAPSED, IDLE};
      }
   }
}
