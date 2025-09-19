package net.bytebuddy.description;

import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeList;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.nullability.AlwaysNull;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface TypeVariableSource extends ModifierReviewable.OfAbstraction {
   @AlwaysNull
   TypeVariableSource UNDEFINED;

   <T> T accept(Visitor<T> var1);

   TypeDescription.Generic findExpectedVariable(String var1);

   @MaybeNull
   TypeDescription.Generic findVariable(String var1);

   @MaybeNull
   TypeVariableSource getEnclosingSource();

   TypeList.Generic getTypeVariables();

   boolean isGenerified();

   boolean isInferrable();

   public abstract static class AbstractBase extends ModifierReviewable.AbstractBase implements TypeVariableSource {
      public TypeDescription.Generic findExpectedVariable(String var1) {
         TypeDescription.Generic var2 = this.findVariable(var1);
         if (var2 != null) {
            return var2;
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("Cannot resolve ");
            var3.append(var1);
            var3.append(" from ");
            var3.append(this.toSafeString());
            throw new IllegalArgumentException(var3.toString());
         }
      }

      @MaybeNull
      public TypeDescription.Generic findVariable(String var1) {
         TypeList.Generic var2 = (TypeList.Generic)this.getTypeVariables().filter(ElementMatchers.named(var1));
         if (var2.isEmpty()) {
            TypeVariableSource var4 = this.getEnclosingSource();
            TypeDescription.Generic var3;
            if (var4 == null) {
               var3 = TypeDescription.Generic.UNDEFINED;
            } else {
               var3 = var4.findVariable(var1);
            }

            return var3;
         } else {
            return (TypeDescription.Generic)var2.getOnly();
         }
      }

      protected abstract String toSafeString();
   }

   public interface Visitor<T> {
      T onMethod(MethodDescription.InDefinedShape var1);

      T onType(TypeDescription var1);

      public static enum NoOp implements Visitor<TypeVariableSource> {
         private static final NoOp[] $VALUES;
         INSTANCE;

         static {
            NoOp var0 = new NoOp("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new NoOp[]{var0};
         }

         public TypeVariableSource onMethod(MethodDescription.InDefinedShape var1) {
            return var1;
         }

         public TypeVariableSource onType(TypeDescription var1) {
            return var1;
         }
      }
   }
}
