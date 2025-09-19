package net.bytebuddy.build;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Comparator;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.ClassFileLocator;
import net.bytebuddy.dynamic.DynamicType;
import net.bytebuddy.implementation.EqualsMethod;
import net.bytebuddy.implementation.HashCodeMethod;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.attribute.AnnotationValueFilter;
import net.bytebuddy.implementation.attribute.MethodAttributeAppender;
import net.bytebuddy.jar.asm.AnnotationVisitor;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class HashCodeAndEqualsPlugin implements Plugin, Plugin.Factory, MethodAttributeAppender.Factory, MethodAttributeAppender {
   private static final MethodDescription.InDefinedShape ENHANCE_INCLUDE_SYNTHETIC_FIELDS;
   private static final MethodDescription.InDefinedShape ENHANCE_INVOKE_SUPER;
   private static final MethodDescription.InDefinedShape ENHANCE_PERMIT_SUBCLASS_EQUALITY;
   private static final MethodDescription.InDefinedShape ENHANCE_SIMPLE_COMPARISON_FIRST;
   private static final MethodDescription.InDefinedShape ENHANCE_USE_TYPE_HASH_CONSTANT;
   private static final MethodDescription.InDefinedShape SORTED_VALUE;
   private static final MethodDescription.InDefinedShape VALUE_HANDLING_VALUE;
   @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
   @MaybeNull
   private final String annotationType;

   static {
      MethodList var0 = TypeDescription.ForLoadedType.of(Enhance.class).getDeclaredMethods();
      ENHANCE_INVOKE_SUPER = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("invokeSuper"))).getOnly();
      ENHANCE_SIMPLE_COMPARISON_FIRST = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("simpleComparisonsFirst"))).getOnly();
      ENHANCE_INCLUDE_SYNTHETIC_FIELDS = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("includeSyntheticFields"))).getOnly();
      ENHANCE_PERMIT_SUBCLASS_EQUALITY = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("permitSubclassEquality"))).getOnly();
      ENHANCE_USE_TYPE_HASH_CONSTANT = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("useTypeHashConstant"))).getOnly();
      VALUE_HANDLING_VALUE = (MethodDescription.InDefinedShape)((MethodList)TypeDescription.ForLoadedType.of(ValueHandling.class).getDeclaredMethods().filter(ElementMatchers.named("value"))).getOnly();
      SORTED_VALUE = (MethodDescription.InDefinedShape)((MethodList)TypeDescription.ForLoadedType.of(Sorted.class).getDeclaredMethods().filter(ElementMatchers.named("value"))).getOnly();
   }

   public HashCodeAndEqualsPlugin() {
      this((String)null);
   }

   public HashCodeAndEqualsPlugin(@MaybeNull String var1) {
      this.annotationType = var1;
   }

   public DynamicType.Builder<?> apply(DynamicType.Builder<?> var1, TypeDescription var2, ClassFileLocator var3) {
      AnnotationDescription.Loadable var4 = var2.getDeclaredAnnotations().ofType(Enhance.class);
      Object var10 = var1;
      ElementMatcher.Junction var6;
      if (((MethodList)var2.getDeclaredMethods().filter(ElementMatchers.isHashCode())).isEmpty()) {
         DynamicType.Builder.MethodDefinition.ImplementationDefinition var5 = var1.method(ElementMatchers.isHashCode());
         HashCodeMethod var11 = ((Enhance.InvokeSuper)var4.getValue(ENHANCE_INVOKE_SUPER).load(Enhance.class.getClassLoader()).resolve(Enhance.InvokeSuper.class)).hashCodeMethod(var2, (Boolean)var4.getValue(ENHANCE_USE_TYPE_HASH_CONSTANT).resolve(Boolean.class), (Boolean)var4.getValue(ENHANCE_PERMIT_SUBCLASS_EQUALITY).resolve(Boolean.class));
         if ((Boolean)var4.getValue(ENHANCE_INCLUDE_SYNTHETIC_FIELDS).resolve(Boolean.class)) {
            var6 = ElementMatchers.none();
         } else {
            var6 = ElementMatchers.isSynthetic();
         }

         var10 = var5.intercept(var11.withIgnoredFields(var6).withIgnoredFields(new ValueMatcher(HashCodeAndEqualsPlugin.ValueHandling.Sort.IGNORE)).withNonNullableFields(this.nonNullable(new ValueMatcher(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY))));
      }

      Object var7 = var10;
      if (((MethodList)var2.getDeclaredMethods().filter(ElementMatchers.isEquals())).isEmpty()) {
         EqualsMethod var8 = ((Enhance.InvokeSuper)var4.getValue(ENHANCE_INVOKE_SUPER).load(Enhance.class.getClassLoader()).resolve(Enhance.InvokeSuper.class)).equalsMethod(var2);
         if ((Boolean)var4.getValue(ENHANCE_INCLUDE_SYNTHETIC_FIELDS).resolve(Boolean.class)) {
            var6 = ElementMatchers.none();
         } else {
            var6 = ElementMatchers.isSynthetic();
         }

         var8 = var8.withIgnoredFields(var6).withIgnoredFields(new ValueMatcher(HashCodeAndEqualsPlugin.ValueHandling.Sort.IGNORE)).withNonNullableFields(this.nonNullable(new ValueMatcher(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY))).withFieldOrder(HashCodeAndEqualsPlugin.AnnotationOrderComparator.INSTANCE);
         EqualsMethod var12 = var8;
         if ((Boolean)var4.getValue(ENHANCE_SIMPLE_COMPARISON_FIRST).resolve(Boolean.class)) {
            var12 = var8.withPrimitiveTypedFieldsFirst().withEnumerationTypedFieldsFirst().withPrimitiveWrapperTypedFieldsFirst().withStringTypedFieldsFirst();
         }

         DynamicType.Builder.MethodDefinition.ImplementationDefinition var13 = ((DynamicType.Builder)var10).method(ElementMatchers.isEquals());
         Object var9 = var12;
         if ((Boolean)var4.getValue(ENHANCE_PERMIT_SUBCLASS_EQUALITY).resolve(Boolean.class)) {
            var9 = var12.withSubclassEquality();
         }

         var7 = var13.intercept((Implementation)var9).attribute(this);
      }

      return (DynamicType.Builder)var7;
   }

   public void apply(MethodVisitor var1, MethodDescription var2, AnnotationValueFilter var3) {
      if (this.annotationType != null) {
         StringBuilder var5 = new StringBuilder();
         var5.append("L");
         var5.append(this.annotationType.replace('.', '/'));
         var5.append(";");
         AnnotationVisitor var4 = var1.visitParameterAnnotation(0, var5.toString(), true);
         if (var4 != null) {
            var4.visitEnd();
         }
      }

   }

   public void close() {
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         String var2 = this.annotationType;
         String var3 = ((HashCodeAndEqualsPlugin)var1).annotationType;
         if (var3 != null) {
            if (var2 == null) {
               return false;
            }

            if (!var2.equals(var3)) {
               return false;
            }
         } else if (var2 != null) {
            return false;
         }

         return true;
      }
   }

   public int hashCode() {
      int var2 = this.getClass().hashCode() * 31;
      String var3 = this.annotationType;
      int var1 = var2;
      if (var3 != null) {
         var1 = var2 + var3.hashCode();
      }

      return var1;
   }

   public Plugin make() {
      return this;
   }

   public MethodAttributeAppender make(TypeDescription var1) {
      return this;
   }

   public boolean matches(@MaybeNull TypeDescription var1) {
      boolean var2;
      if (var1 != null && var1.getDeclaredAnnotations().isAnnotationPresent(Enhance.class)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   protected ElementMatcher<FieldDescription> nonNullable(ElementMatcher<FieldDescription> var1) {
      return var1;
   }

   protected static enum AnnotationOrderComparator implements Comparator<FieldDescription.InDefinedShape> {
      private static final AnnotationOrderComparator[] $VALUES;
      INSTANCE;

      static {
         AnnotationOrderComparator var0 = new AnnotationOrderComparator("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new AnnotationOrderComparator[]{var0};
      }

      public int compare(FieldDescription.InDefinedShape var1, FieldDescription.InDefinedShape var2) {
         AnnotationDescription.Loadable var5 = var1.getDeclaredAnnotations().ofType(Sorted.class);
         AnnotationDescription.Loadable var6 = var2.getDeclaredAnnotations().ofType(Sorted.class);
         int var3;
         if (var5 == null) {
            var3 = 0;
         } else {
            var3 = (Integer)var5.getValue(HashCodeAndEqualsPlugin.SORTED_VALUE).resolve(Integer.class);
         }

         int var4;
         if (var6 == null) {
            var4 = 0;
         } else {
            var4 = (Integer)var6.getValue(HashCodeAndEqualsPlugin.SORTED_VALUE).resolve(Integer.class);
         }

         if (var3 > var4) {
            return -1;
         } else {
            return var3 < var4 ? 1 : 0;
         }
      }
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @java.lang.annotation.Target({ElementType.TYPE})
   public @interface Enhance {
      boolean includeSyntheticFields() default false;

      InvokeSuper invokeSuper() default HashCodeAndEqualsPlugin.Enhance.InvokeSuper.IF_DECLARED;

      boolean permitSubclassEquality() default false;

      boolean simpleComparisonsFirst() default true;

      boolean useTypeHashConstant() default true;

      public static enum InvokeSuper {
         private static final InvokeSuper[] $VALUES;
         ALWAYS,
         IF_ANNOTATED,
         IF_DECLARED,
         NEVER;

         static {
            InvokeSuper var1 = new InvokeSuper("IF_DECLARED", 0) {
               protected EqualsMethod equalsMethod(TypeDescription var1) {
                  for(TypeDescription.Generic var3 = var1.getSuperClass(); var3 != null && !var3.represents(Object.class); var3 = var3.getSuperClass()) {
                     if (var3.asErasure().getDeclaredAnnotations().isAnnotationPresent(Enhance.class)) {
                        return EqualsMethod.requiringSuperClassEquality();
                     }

                     MethodList var2 = (MethodList)var3.getDeclaredMethods().filter(ElementMatchers.isHashCode());
                     if (!var2.isEmpty()) {
                        EqualsMethod var4;
                        if (((MethodDescription)var2.getOnly()).isAbstract()) {
                           var4 = EqualsMethod.isolated();
                        } else {
                           var4 = EqualsMethod.requiringSuperClassEquality();
                        }

                        return var4;
                     }
                  }

                  return EqualsMethod.isolated();
               }

               protected HashCodeMethod hashCodeMethod(TypeDescription var1, boolean var2, boolean var3) {
                  HashCodeMethod var6;
                  for(TypeDescription.Generic var5 = var1.getSuperClass(); var5 != null && !var5.represents(Object.class); var5 = var5.getSuperClass()) {
                     if (var5.asErasure().getDeclaredAnnotations().isAnnotationPresent(Enhance.class)) {
                        return HashCodeMethod.usingSuperClassOffset();
                     }

                     MethodList var4 = (MethodList)var5.getDeclaredMethods().filter(ElementMatchers.isHashCode());
                     if (!var4.isEmpty()) {
                        if (((MethodDescription)var4.getOnly()).isAbstract()) {
                           if (var2) {
                              var6 = HashCodeMethod.usingTypeHashOffset(var3 ^ true);
                           } else {
                              var6 = HashCodeMethod.usingDefaultOffset();
                           }
                        } else {
                           var6 = HashCodeMethod.usingSuperClassOffset();
                        }

                        return var6;
                     }
                  }

                  if (var2) {
                     var6 = HashCodeMethod.usingTypeHashOffset(var3 ^ true);
                  } else {
                     var6 = HashCodeMethod.usingDefaultOffset();
                  }

                  return var6;
               }
            };
            IF_DECLARED = var1;
            InvokeSuper var3 = new InvokeSuper("IF_ANNOTATED", 1) {
               protected EqualsMethod equalsMethod(TypeDescription var1) {
                  TypeDescription.Generic var2 = var1.getSuperClass();
                  EqualsMethod var3;
                  if (var2 != null && var2.asErasure().getDeclaredAnnotations().isAnnotationPresent(Enhance.class)) {
                     var3 = EqualsMethod.requiringSuperClassEquality();
                  } else {
                     var3 = EqualsMethod.isolated();
                  }

                  return var3;
               }

               protected HashCodeMethod hashCodeMethod(TypeDescription var1, boolean var2, boolean var3) {
                  TypeDescription.Generic var4 = var1.getSuperClass();
                  HashCodeMethod var5;
                  if (var4 != null && var4.asErasure().getDeclaredAnnotations().isAnnotationPresent(Enhance.class)) {
                     var5 = HashCodeMethod.usingSuperClassOffset();
                  } else if (var2) {
                     var5 = HashCodeMethod.usingTypeHashOffset(var3 ^ true);
                  } else {
                     var5 = HashCodeMethod.usingDefaultOffset();
                  }

                  return var5;
               }
            };
            IF_ANNOTATED = var3;
            InvokeSuper var0 = new InvokeSuper("ALWAYS", 2) {
               protected EqualsMethod equalsMethod(TypeDescription var1) {
                  return EqualsMethod.requiringSuperClassEquality();
               }

               protected HashCodeMethod hashCodeMethod(TypeDescription var1, boolean var2, boolean var3) {
                  return HashCodeMethod.usingSuperClassOffset();
               }
            };
            ALWAYS = var0;
            InvokeSuper var2 = new InvokeSuper("NEVER", 3) {
               protected EqualsMethod equalsMethod(TypeDescription var1) {
                  return EqualsMethod.isolated();
               }

               protected HashCodeMethod hashCodeMethod(TypeDescription var1, boolean var2, boolean var3) {
                  HashCodeMethod var4;
                  if (var2) {
                     var4 = HashCodeMethod.usingTypeHashOffset(var3 ^ true);
                  } else {
                     var4 = HashCodeMethod.usingDefaultOffset();
                  }

                  return var4;
               }
            };
            NEVER = var2;
            $VALUES = new InvokeSuper[]{var1, var3, var0, var2};
         }

         private InvokeSuper() {
         }

         // $FF: synthetic method
         InvokeSuper(Object var3) {
            this();
         }

         protected abstract EqualsMethod equalsMethod(TypeDescription var1);

         protected abstract HashCodeMethod hashCodeMethod(TypeDescription var1, boolean var2, boolean var3);
      }
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @java.lang.annotation.Target({ElementType.FIELD})
   public @interface Sorted {
      int DEFAULT = 0;

      int value();
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @java.lang.annotation.Target({ElementType.FIELD})
   public @interface ValueHandling {
      Sort value();

      public static enum Sort {
         private static final Sort[] $VALUES;
         IGNORE,
         REVERSE_NULLABILITY;

         static {
            Sort var1 = new Sort("IGNORE", 0);
            IGNORE = var1;
            Sort var0 = new Sort("REVERSE_NULLABILITY", 1);
            REVERSE_NULLABILITY = var0;
            $VALUES = new Sort[]{var1, var0};
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class ValueMatcher extends ElementMatcher.Junction.ForNonNullValues<FieldDescription> {
      private final ValueHandling.Sort sort;

      protected ValueMatcher(ValueHandling.Sort var1) {
         this.sort = var1;
      }

      protected boolean doMatch(FieldDescription var1) {
         AnnotationDescription.Loadable var3 = var1.getDeclaredAnnotations().ofType(ValueHandling.class);
         boolean var2;
         if (var3 != null && var3.getValue(HashCodeAndEqualsPlugin.VALUE_HANDLING_VALUE).load(ValueHandling.class.getClassLoader()).resolve(ValueHandling.Sort.class) == this.sort) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (!super.equals(var1)) {
            return false;
         } else if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.sort.equals(((ValueMatcher)var1).sort);
         }
      }

      public int hashCode() {
         return super.hashCode() * 31 + this.sort.hashCode();
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class WithNonNullableFields extends HashCodeAndEqualsPlugin {
      public WithNonNullableFields() {
         this((String)null);
      }

      public WithNonNullableFields(@MaybeNull String var1) {
         super(var1);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (!super.equals(var1)) {
            return false;
         } else if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else {
            return this.getClass() == var1.getClass();
         }
      }

      public int hashCode() {
         return super.hashCode();
      }

      protected ElementMatcher<FieldDescription> nonNullable(ElementMatcher<FieldDescription> var1) {
         return ElementMatchers.not(var1);
      }
   }
}
