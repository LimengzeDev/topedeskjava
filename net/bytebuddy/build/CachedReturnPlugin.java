package net.bytebuddy.build;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.bytebuddy.asm.Advice;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.field.FieldList;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.modifier.FieldPersistence;
import net.bytebuddy.description.modifier.ModifierContributor;
import net.bytebuddy.description.modifier.Ownership;
import net.bytebuddy.description.modifier.SyntheticState;
import net.bytebuddy.description.modifier.Visibility;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.ClassFileLocator;
import net.bytebuddy.dynamic.DynamicType;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.pool.TypePool;
import net.bytebuddy.utility.RandomString;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class CachedReturnPlugin extends Plugin.ForElementMatcher implements Plugin.Factory {
   private static final String ADVICE_INFIX = "$Advice$";
   private static final MethodDescription.InDefinedShape ENHANCE_VALUE = (MethodDescription.InDefinedShape)((MethodList)TypeDescription.ForLoadedType.of(Enhance.class).getDeclaredMethods().filter(ElementMatchers.named("value"))).getOnly();
   private static final String NAME_INFIX = "_";
   @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.IGNORE)
   private final Map<TypeDescription, TypeDescription> adviceByType;
   private final ClassFileLocator classFileLocator;
   private final boolean ignoreExistingFields;
   @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.IGNORE)
   private final RandomString randomString;

   public CachedReturnPlugin() {
      this(false);
   }

   public CachedReturnPlugin(boolean var1) {
      Class var3 = CachedReturnPlugin.class;
      super(ElementMatchers.declaresMethod(ElementMatchers.isAnnotatedWith(Enhance.class)));
      this.ignoreExistingFields = var1;
      this.randomString = new RandomString();
      ClassFileLocator var4 = ClassFileLocator.ForClassLoader.of(var3.getClassLoader());
      this.classFileLocator = var4;
      TypePool var8 = TypePool.Default.of(var4);
      this.adviceByType = new HashMap();
      Class var16 = Boolean.TYPE;
      int var2 = 0;
      Class var11 = Byte.TYPE;
      Class var12 = Short.TYPE;
      Class var15 = Character.TYPE;
      Class var13 = Integer.TYPE;
      Class var6 = Long.TYPE;
      Class var14 = Float.TYPE;

      for(Class var10 = Double.TYPE; var2 < 9; ++var2) {
         Class var9 = (new Class[]{var16, var11, var12, var15, var13, var6, var14, var10, Object.class})[var2];
         Map var17 = this.adviceByType;
         TypeDescription var5 = TypeDescription.ForLoadedType.of(var9);
         StringBuilder var7 = new StringBuilder();
         var7.append(var3.getName());
         var7.append("$Advice$");
         var7.append(var9.getSimpleName());
         var17.put(var5, var8.describe(var7.toString()).resolve());
      }

   }

   public DynamicType.Builder<?> apply(DynamicType.Builder<?> var1, TypeDescription var2, ClassFileLocator var3) {
      MethodDescription.InDefinedShape var6;
      TypeDescription var9;
      Map var14;
      DynamicType.Builder.FieldDefinition.Optional.Valuable var15;
      Advice.WithCustomMapping var16;
      for(Iterator var7 = ((MethodList)var2.getDeclaredMethods().filter(ElementMatchers.not(ElementMatchers.isBridge()).and(ElementMatchers.isAnnotatedWith(Enhance.class)))).iterator(); var7.hasNext(); var1 = var15.visit(var16.to((TypeDescription)var14.get(var9), this.classFileLocator).on(ElementMatchers.is(var6)))) {
         var6 = (MethodDescription.InDefinedShape)var7.next();
         StringBuilder var10;
         if (var6.isAbstract()) {
            var10 = new StringBuilder();
            var10.append("Cannot cache the value of an abstract method: ");
            var10.append(var6);
            throw new IllegalStateException(var10.toString());
         }

         if (!var6.getParameters().isEmpty()) {
            var10 = new StringBuilder();
            var10.append("Cannot cache the value of a method with parameters: ");
            var10.append(var6);
            throw new IllegalStateException(var10.toString());
         }

         if (var6.getReturnType().represents(Void.TYPE)) {
            var10 = new StringBuilder();
            var10.append("Cannot cache void result for ");
            var10.append(var6);
            throw new IllegalStateException(var10.toString());
         }

         String var4 = (String)var6.getDeclaredAnnotations().ofType(Enhance.class).getValue(ENHANCE_VALUE).resolve(String.class);
         String var12;
         if (var4.length() == 0) {
            StringBuilder var11 = new StringBuilder();
            var11.append(var6.getName());
            var11.append("_");
            var11.append(this.randomString.nextString());
            var12 = var11.toString();
         } else {
            var12 = var4;
            if (this.ignoreExistingFields) {
               var12 = var4;
               if (!((FieldList)var2.getDeclaredFields().filter(ElementMatchers.named(var4))).isEmpty()) {
                  return var1;
               }
            }
         }

         TypeDescription var8 = var6.getReturnType().asErasure();
         Ownership var13;
         if (var6.isStatic()) {
            var13 = Ownership.STATIC;
         } else {
            var13 = Ownership.MEMBER;
         }

         FieldPersistence var5;
         if (var6.isStatic()) {
            var5 = FieldPersistence.PLAIN;
         } else {
            var5 = FieldPersistence.TRANSIENT;
         }

         var15 = var1.defineField(var12, (TypeDefinition)var8, (ModifierContributor.ForField[])(var13, var5, Visibility.PRIVATE, SyntheticState.SYNTHETIC));
         var16 = Advice.withCustomMapping().bind(CacheField.class, (Advice.OffsetMapping)(new CacheFieldOffsetMapping(var12)));
         var14 = this.adviceByType;
         if (var6.getReturnType().isPrimitive()) {
            var9 = var6.getReturnType().asErasure();
         } else {
            var9 = TypeDescription.ForLoadedType.of(Object.class);
         }
      }

      return var1;
   }

   public void close() {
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
         boolean var2 = this.ignoreExistingFields;
         CachedReturnPlugin var3 = (CachedReturnPlugin)var1;
         if (var2 != var3.ignoreExistingFields) {
            return false;
         } else {
            return this.classFileLocator.equals(var3.classFileLocator);
         }
      }
   }

   public int hashCode() {
      return (super.hashCode() * 31 + this.ignoreExistingFields) * 31 + this.classFileLocator.hashCode();
   }

   public Plugin make() {
      return this;
   }

   @Retention(RetentionPolicy.RUNTIME)
   @java.lang.annotation.Target({ElementType.PARAMETER})
   protected @interface CacheField {
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class CacheFieldOffsetMapping implements Advice.OffsetMapping {
      private final String name;

      protected CacheFieldOffsetMapping(String var1) {
         this.name = var1;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.name.equals(((CacheFieldOffsetMapping)var1).name);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.name.hashCode();
      }

      public Advice.OffsetMapping.Target resolve(TypeDescription var1, MethodDescription var2, Assigner var3, Advice.ArgumentHandler var4, Advice.OffsetMapping.Sort var5) {
         return new Advice.OffsetMapping.Target.ForField.ReadWrite((FieldDescription)((FieldList)var1.getDeclaredFields().filter(ElementMatchers.named(this.name))).getOnly());
      }
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @java.lang.annotation.Target({ElementType.METHOD})
   public @interface Enhance {
      String value() default "";
   }
}
