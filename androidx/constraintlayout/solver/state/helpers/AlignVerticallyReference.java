package androidx.constraintlayout.solver.state.helpers;

import androidx.constraintlayout.solver.state.ConstraintReference;
import androidx.constraintlayout.solver.state.HelperReference;
import androidx.constraintlayout.solver.state.State;
import java.util.Iterator;

public class AlignVerticallyReference extends HelperReference {
   private float mBias = 0.5F;
   private Object mBottomToBottom;
   private Object mBottomToTop;
   private Object mTopToBottom;
   private Object mTopToTop;

   public AlignVerticallyReference(State var1) {
      super(var1, State.Helper.ALIGN_VERTICALLY);
   }

   public void apply() {
      Iterator var2 = this.mReferences.iterator();

      while(var2.hasNext()) {
         Object var3 = var2.next();
         ConstraintReference var5 = this.mState.constraints(var3);
         var5.clearVertical();
         Object var4 = this.mTopToTop;
         if (var4 != null) {
            var5.topToTop(var4);
         } else {
            var4 = this.mTopToBottom;
            if (var4 != null) {
               var5.topToBottom(var4);
            } else {
               var5.topToTop(State.PARENT);
            }
         }

         var4 = this.mBottomToTop;
         if (var4 != null) {
            var5.bottomToTop(var4);
         } else {
            var4 = this.mBottomToBottom;
            if (var4 != null) {
               var5.bottomToBottom(var4);
            } else {
               var5.bottomToBottom(State.PARENT);
            }
         }

         float var1 = this.mBias;
         if (var1 != 0.5F) {
            var5.verticalBias(var1);
         }
      }

   }

   public void bias(float var1) {
      this.mBias = var1;
   }

   public void bottomToBottom(Object var1) {
      this.mBottomToBottom = var1;
   }

   public void bottomToTop(Object var1) {
      this.mBottomToTop = var1;
   }

   public void topToBottom(Object var1) {
      this.mTopToBottom = var1;
   }

   public void topToTop(Object var1) {
      this.mTopToTop = var1;
   }
}
