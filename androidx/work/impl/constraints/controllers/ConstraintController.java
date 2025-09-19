package androidx.work.impl.constraints.controllers;

import androidx.work.impl.constraints.ConstraintListener;
import androidx.work.impl.constraints.trackers.ConstraintTracker;
import androidx.work.impl.model.WorkSpec;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public abstract class ConstraintController<T> implements ConstraintListener<T> {
   private OnConstraintUpdatedCallback mCallback;
   private T mCurrentValue;
   private final List<String> mMatchingWorkSpecIds = new ArrayList();
   private ConstraintTracker<T> mTracker;

   ConstraintController(ConstraintTracker<T> var1) {
      this.mTracker = var1;
   }

   private void updateCallback(OnConstraintUpdatedCallback var1, T var2) {
      if (!this.mMatchingWorkSpecIds.isEmpty() && var1 != null) {
         if (var2 != null && !this.isConstrained(var2)) {
            var1.onConstraintMet(this.mMatchingWorkSpecIds);
         } else {
            var1.onConstraintNotMet(this.mMatchingWorkSpecIds);
         }
      }

   }

   abstract boolean hasConstraint(WorkSpec var1);

   abstract boolean isConstrained(T var1);

   public boolean isWorkSpecConstrained(String var1) {
      Object var3 = this.mCurrentValue;
      boolean var2;
      if (var3 != null && this.isConstrained(var3) && this.mMatchingWorkSpecIds.contains(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public void onConstraintChanged(T var1) {
      this.mCurrentValue = var1;
      this.updateCallback(this.mCallback, var1);
   }

   public void replace(Iterable<WorkSpec> var1) {
      this.mMatchingWorkSpecIds.clear();
      Iterator var2 = var1.iterator();

      while(var2.hasNext()) {
         WorkSpec var3 = (WorkSpec)var2.next();
         if (this.hasConstraint(var3)) {
            this.mMatchingWorkSpecIds.add(var3.id);
         }
      }

      if (this.mMatchingWorkSpecIds.isEmpty()) {
         this.mTracker.removeListener(this);
      } else {
         this.mTracker.addListener(this);
      }

      this.updateCallback(this.mCallback, this.mCurrentValue);
   }

   public void reset() {
      if (!this.mMatchingWorkSpecIds.isEmpty()) {
         this.mMatchingWorkSpecIds.clear();
         this.mTracker.removeListener(this);
      }

   }

   public void setCallback(OnConstraintUpdatedCallback var1) {
      if (this.mCallback != var1) {
         this.mCallback = var1;
         this.updateCallback(var1, this.mCurrentValue);
      }

   }

   public interface OnConstraintUpdatedCallback {
      void onConstraintMet(List<String> var1);

      void onConstraintNotMet(List<String> var1);
   }
}
