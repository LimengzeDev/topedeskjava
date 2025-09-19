package net.bytebuddy.implementation.bind.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bind.MethodDelegationBinder;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.implementation.bytecode.collection.ArrayFactory;
import net.bytebuddy.implementation.bytecode.constant.NullConstant;
import net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.CompoundList;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.PARAMETER})
public @interface AllArguments {
   boolean includeSelf() default false;

   boolean nullIfEmpty() default false;

   Assignment value() default AllArguments.Assignment.STRICT;

   public static enum Assignment {
      private static final Assignment[] $VALUES;
      SLACK,
      STRICT;

      private final boolean strict;

      static {
         Assignment var0 = new Assignment("STRICT", 0, true);
         STRICT = var0;
         Assignment var1 = new Assignment("SLACK", 1, false);
         SLACK = var1;
         $VALUES = new Assignment[]{var0, var1};
      }

      private Assignment(boolean var3) {
         this.strict = var3;
      }

      protected boolean isStrict() {
         return this.strict;
      }
   }

   public static enum Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<AllArguments> {
      private static final Binder[] $VALUES;
      private static final MethodDescription.InDefinedShape INCLUDE_SELF;
      INSTANCE;

      private static final MethodDescription.InDefinedShape NULL_IF_EMPTY;
      private static final MethodDescription.InDefinedShape VALUE;

      static {
         Binder var0 = new Binder("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Binder[]{var0};
         MethodList var1 = TypeDescription.ForLoadedType.of(AllArguments.class).getDeclaredMethods();
         VALUE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("value"))).getOnly();
         INCLUDE_SELF = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("includeSelf"))).getOnly();
         NULL_IF_EMPTY = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("nullIfEmpty"))).getOnly();
      }

      public MethodDelegationBinder.ParameterBinding<?> bind(AnnotationDescription.Loadable<AllArguments> var1, MethodDescription var2, ParameterDescription var3, Implementation.Target var4, Assigner var5, Assigner.Typing var6) {
         TypeDescription.Generic var13;
         if (var3.getType().represents(Object.class)) {
            var13 = TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class);
         } else {
            if (!var3.getType().isArray()) {
               StringBuilder var11 = new StringBuilder();
               var11.append("Expected an array type for all argument annotation on ");
               var11.append(var2);
               throw new IllegalStateException(var11.toString());
            }

            var13 = var3.getType().getComponentType();
         }

         byte var8;
         if (!var2.isStatic() && (Boolean)var1.getValue(INCLUDE_SELF).resolve(Boolean.class)) {
            var8 = 1;
         } else {
            var8 = 0;
         }

         if (var8 == 0 && var2.getParameters().isEmpty() && (Boolean)var1.getValue(NULL_IF_EMPTY).resolve(Boolean.class)) {
            return new MethodDelegationBinder.ParameterBinding.Anonymous(NullConstant.INSTANCE);
         } else {
            ArrayList var9 = new ArrayList(var2.getParameters().size() + var8);
            int var7;
            if (!var2.isStatic() && var8 == 0) {
               var7 = 1;
            } else {
               var7 = 0;
            }

            Object var12;
            if (var8 != 0) {
               var12 = CompoundList.of((Object)var4.getInstrumentedType().asGenericType(), (List)var2.getParameters().asTypeList());
            } else {
               var12 = var2.getParameters().asTypeList();
            }

            TypeDescription.Generic var15;
            for(Iterator var10 = ((List)var12).iterator(); var10.hasNext(); var7 += var15.getStackSize().getSize()) {
               var15 = (TypeDescription.Generic)var10.next();
               StackManipulation.Compound var14 = new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.of(var15).loadFrom(var7), var5.assign(var15, var13, var6)});
               if (var14.isValid()) {
                  var9.add(var14);
               } else if (((Assignment)var1.getValue(VALUE).load(AllArguments.class.getClassLoader()).resolve(Assignment.class)).isStrict()) {
                  return MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE;
               }
            }

            return new MethodDelegationBinder.ParameterBinding.Anonymous(ArrayFactory.forType(var13).withValues(var9));
         }
      }

      public Class<AllArguments> getHandledType() {
         return AllArguments.class;
      }
   }
}
