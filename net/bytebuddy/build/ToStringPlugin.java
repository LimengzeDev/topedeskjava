package net.bytebuddy.build;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.ClassFileLocator;
import net.bytebuddy.dynamic.DynamicType;
import net.bytebuddy.implementation.ToStringMethod;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class ToStringPlugin implements Plugin, Plugin.Factory {
   private static final MethodDescription.InDefinedShape ENHANCE_INCLUDE_SYNTHETIC_FIELDS;
   private static final MethodDescription.InDefinedShape ENHANCE_PREFIX;

   static {
      MethodList var0 = TypeDescription.ForLoadedType.of(Enhance.class).getDeclaredMethods();
      ENHANCE_PREFIX = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("prefix"))).getOnly();
      ENHANCE_INCLUDE_SYNTHETIC_FIELDS = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("includeSyntheticFields"))).getOnly();
   }

   public DynamicType.Builder<?> apply(DynamicType.Builder<?> var1, TypeDescription var2, ClassFileLocator var3) {
      AnnotationDescription.Loadable var4 = var2.getDeclaredAnnotations().ofType(Enhance.class);
      Object var7 = var1;
      if (((MethodList)var2.getDeclaredMethods().filter(ElementMatchers.isToString())).isEmpty()) {
         DynamicType.Builder.MethodDefinition.ImplementationDefinition var6 = var1.method(ElementMatchers.isToString());
         ToStringMethod var8 = ToStringMethod.prefixedBy((ToStringMethod.PrefixResolver)((Enhance.Prefix)var4.getValue(ENHANCE_PREFIX).load(Enhance.class.getClassLoader()).resolve(Enhance.Prefix.class)).getPrefixResolver());
         ElementMatcher.Junction var5;
         if ((Boolean)var4.getValue(ENHANCE_INCLUDE_SYNTHETIC_FIELDS).resolve(Boolean.class)) {
            var5 = ElementMatchers.none();
         } else {
            var5 = ElementMatchers.isSynthetic();
         }

         var7 = var6.intercept(var8.withIgnoredFields(var5).withIgnoredFields(ElementMatchers.isAnnotatedWith(Exclude.class)));
      }

      return (DynamicType.Builder)var7;
   }

   public void close() {
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else {
         return this.getClass() == var1.getClass();
      }
   }

   public int hashCode() {
      return this.getClass().hashCode();
   }

   public Plugin make() {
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

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @java.lang.annotation.Target({ElementType.TYPE})
   public @interface Enhance {
      boolean includeSyntheticFields() default false;

      Prefix prefix() default ToStringPlugin.Enhance.Prefix.SIMPLE;

      public static enum Prefix {
         private static final Prefix[] $VALUES;
         CANONICAL,
         FULLY_QUALIFIED,
         SIMPLE;

         private final ToStringMethod.PrefixResolver.Default prefixResolver;

         static {
            Prefix var0 = new Prefix("FULLY_QUALIFIED", 0, ToStringMethod.PrefixResolver.Default.FULLY_QUALIFIED_CLASS_NAME);
            FULLY_QUALIFIED = var0;
            Prefix var2 = new Prefix("CANONICAL", 1, ToStringMethod.PrefixResolver.Default.CANONICAL_CLASS_NAME);
            CANONICAL = var2;
            Prefix var1 = new Prefix("SIMPLE", 2, ToStringMethod.PrefixResolver.Default.SIMPLE_CLASS_NAME);
            SIMPLE = var1;
            $VALUES = new Prefix[]{var0, var2, var1};
         }

         private Prefix(ToStringMethod.PrefixResolver.Default var3) {
            this.prefixResolver = var3;
         }

         protected ToStringMethod.PrefixResolver.Default getPrefixResolver() {
            return this.prefixResolver;
         }
      }
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @java.lang.annotation.Target({ElementType.FIELD})
   public @interface Exclude {
   }
}
