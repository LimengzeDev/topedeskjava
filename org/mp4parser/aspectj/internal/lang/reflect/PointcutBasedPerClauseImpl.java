package org.mp4parser.aspectj.internal.lang.reflect;

import org.mp4parser.aspectj.lang.reflect.PerClauseKind;
import org.mp4parser.aspectj.lang.reflect.PointcutBasedPerClause;
import org.mp4parser.aspectj.lang.reflect.PointcutExpression;

public class PointcutBasedPerClauseImpl extends PerClauseImpl implements PointcutBasedPerClause {
   private final PointcutExpression pointcutExpression;

   public PointcutBasedPerClauseImpl(PerClauseKind var1, String var2) {
      super(var1);
      this.pointcutExpression = new PointcutExpressionImpl(var2);
   }

   public PointcutExpression getPointcutExpression() {
      return this.pointcutExpression;
   }

   public String toString() {
      StringBuffer var2 = new StringBuffer();
      int var1 = null.$SwitchMap$org$aspectj$lang$reflect$PerClauseKind[this.getKind().ordinal()];
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               if (var1 == 4) {
                  var2.append("perthis(");
               }
            } else {
               var2.append("pertarget(");
            }
         } else {
            var2.append("percflowbelow(");
         }
      } else {
         var2.append("percflow(");
      }

      var2.append(this.pointcutExpression.asString());
      var2.append(")");
      return var2.toString();
   }
}
