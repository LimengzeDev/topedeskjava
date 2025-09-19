package org.mp4parser.aspectj.internal.lang.reflect;

import org.mp4parser.aspectj.lang.reflect.PerClauseKind;
import org.mp4parser.aspectj.lang.reflect.TypePattern;
import org.mp4parser.aspectj.lang.reflect.TypePatternBasedPerClause;

public class TypePatternBasedPerClauseImpl extends PerClauseImpl implements TypePatternBasedPerClause {
   private TypePattern typePattern;

   public TypePatternBasedPerClauseImpl(PerClauseKind var1, String var2) {
      super(var1);
      this.typePattern = new TypePatternImpl(var2);
   }

   public TypePattern getTypePattern() {
      return this.typePattern;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("pertypewithin(");
      var1.append(this.typePattern.asString());
      var1.append(")");
      return var1.toString();
   }
}
