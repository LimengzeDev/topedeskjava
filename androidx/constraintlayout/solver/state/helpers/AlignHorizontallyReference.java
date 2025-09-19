package androidx.constraintlayout.solver.state.helpers;

import androidx.constraintlayout.solver.state.ConstraintReference;
import androidx.constraintlayout.solver.state.HelperReference;
import androidx.constraintlayout.solver.state.State;
import java.util.Iterator;

public class AlignHorizontallyReference extends HelperReference {
   private float mBias = 0.5F;
   private Object mEndToEnd;
   private Object mEndToStart;
   private Object mStartToEnd;
   private Object mStartToStart;

   public AlignHorizontallyReference(State var1) {
      super(var1, State.Helper.ALIGN_VERTICALLY);
   }

   public void apply() {
      Iterator var2 = this.mReferences.iterator();

      while(var2.hasNext()) {
         Object var3 = var2.next();
         ConstraintReference var5 = this.mState.constraints(var3);
         var5.clearHorizontal();
         Object var4 = this.mStartToStart;
         if (var4 != null) {
            var5.startToStart(var4);
         } else {
            var4 = this.mStartToEnd;
            if (var4 != null) {
               var5.startToEnd(var4);
            } else {
               var5.startToStart(State.PARENT);
            }
         }

         var4 = this.mEndToStart;
         if (var4 != null) {
            var5.endToStart(var4);
         } else {
            var4 = this.mEndToEnd;
            if (var4 != null) {
               var5.endToEnd(var4);
            } else {
               var5.endToEnd(State.PARENT);
            }
         }

         float var1 = this.mBias;
         if (var1 != 0.5F) {
            var5.horizontalBias(var1);
         }
      }

   }

   public void bias(float var1) {
      this.mBias = var1;
   }

   public void endToEnd(Object var1) {
      this.mEndToEnd = var1;
   }

   public void endToStart(Object var1) {
      this.mEndToStart = var1;
   }

   public void startToEnd(Object var1) {
      this.mStartToEnd = var1;
   }

   public void startToStart(Object var1) {
      this.mStartToStart = var1;
   }
}
