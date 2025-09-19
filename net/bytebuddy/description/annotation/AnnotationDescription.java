package net.bytebuddy.description.annotation;

import java.lang.annotation.Annotation;
import java.lang.annotation.AnnotationTypeMismatchException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.IncompleteAnnotationException;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.build.AccessControllerPlugin;
import net.bytebuddy.build.CachedReturnPlugin;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.enumeration.EnumerationDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeList;
import net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.nullability.AlwaysNull;
import net.bytebuddy.utility.nullability.MaybeNull;
import net.bytebuddy.utility.privilege.SetAccessibleAction;

public interface AnnotationDescription {
   @AlwaysNull
   Loadable<?> UNDEFINED;

   TypeDescription getAnnotationType();

   Set<ElementType> getElementTypes();

   RetentionPolicy getRetention();

   AnnotationValue<?, ?> getValue(String var1);

   AnnotationValue<?, ?> getValue(MethodDescription.InDefinedShape var1);

   boolean isDocumented();

   boolean isInherited();

   boolean isSupportedOn(String var1);

   boolean isSupportedOn(ElementType var1);

   <T extends Annotation> Loadable<T> prepare(Class<T> var1);

   public abstract static class AbstractBase implements AnnotationDescription {
      private static final Set<ElementType> DEFAULT_TARGET = new HashSet();
      private static final MethodDescription.InDefinedShape RETENTION_VALUE;
      private static final MethodDescription.InDefinedShape TARGET_VALUE;
      private transient int hashCode;

      static {
         ElementType[] var3 = ElementType.values();
         int var1 = var3.length;

         for(int var0 = 0; var0 < var1; ++var0) {
            ElementType var2 = var3[var0];
            if (!var2.name().equals("TYPE_PARAMETER")) {
               DEFAULT_TARGET.add(var2);
            }
         }

         RETENTION_VALUE = (MethodDescription.InDefinedShape)((MethodList)TypeDescription.ForLoadedType.of(Retention.class).getDeclaredMethods().filter(ElementMatchers.named("value"))).getOnly();
         TARGET_VALUE = (MethodDescription.InDefinedShape)((MethodList)TypeDescription.ForLoadedType.of(Target.class).getDeclaredMethods().filter(ElementMatchers.named("value"))).getOnly();
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof AnnotationDescription)) {
            return false;
         } else {
            AnnotationDescription var4 = (AnnotationDescription)var1;
            TypeDescription var2 = this.getAnnotationType();
            if (!var4.getAnnotationType().equals(var2)) {
               return false;
            } else {
               Iterator var5 = var2.getDeclaredMethods().iterator();

               MethodDescription.InDefinedShape var3;
               do {
                  if (!var5.hasNext()) {
                     return true;
                  }

                  var3 = (MethodDescription.InDefinedShape)var5.next();
               } while(this.getValue(var3).equals(var4.getValue(var3)));

               return false;
            }
         }
      }

      public Set<ElementType> getElementTypes() {
         Loadable var1 = this.getAnnotationType().getDeclaredAnnotations().ofType(Target.class);
         Object var2;
         if (var1 == null) {
            var2 = Collections.unmodifiableSet(DEFAULT_TARGET);
         } else {
            var2 = new HashSet(Arrays.asList((Object[])var1.getValue(TARGET_VALUE).load(ClassLoadingStrategy.BOOTSTRAP_LOADER).resolve(ElementType[].class)));
         }

         return (Set)var2;
      }

      public RetentionPolicy getRetention() {
         Loadable var1 = this.getAnnotationType().getDeclaredAnnotations().ofType(Retention.class);
         RetentionPolicy var2;
         if (var1 == null) {
            var2 = RetentionPolicy.CLASS;
         } else {
            var2 = (RetentionPolicy)var1.getValue(RETENTION_VALUE).load(ClassLoadingStrategy.BOOTSTRAP_LOADER).resolve(RetentionPolicy.class);
         }

         return var2;
      }

      public AnnotationValue<?, ?> getValue(String var1) {
         MethodList var2 = (MethodList)this.getAnnotationType().getDeclaredMethods().filter(ElementMatchers.named(var1).and(ElementMatchers.takesArguments(0)).and(ElementMatchers.isPublic()).and(ElementMatchers.not(ElementMatchers.isStatic())));
         if (var2.size() == 1) {
            return this.getValue((MethodDescription.InDefinedShape)var2.getOnly());
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("Unknown property of ");
            var3.append(this.getAnnotationType());
            var3.append(": ");
            var3.append(var1);
            throw new IllegalArgumentException(var3.toString());
         }
      }

      @CachedReturnPlugin.Enhance("hashCode")
      public int hashCode() {
         int var3 = this.hashCode;
         int var2 = 0;
         int var1 = 0;
         if (var3 == 0) {
            Iterator var4 = this.getAnnotationType().getDeclaredMethods().iterator();

            while(true) {
               var2 = var1;
               if (!var4.hasNext()) {
                  break;
               }

               var1 += this.getValue((MethodDescription.InDefinedShape)var4.next()).hashCode() * 31;
            }
         }

         if (var2 == 0) {
            var2 = this.hashCode;
         } else {
            this.hashCode = var2;
         }

         return var2;
      }

      public boolean isDocumented() {
         return this.getAnnotationType().getDeclaredAnnotations().isAnnotationPresent(Documented.class);
      }

      public boolean isInherited() {
         return this.getAnnotationType().getDeclaredAnnotations().isAnnotationPresent(Inherited.class);
      }

      public boolean isSupportedOn(String var1) {
         Loadable var4 = this.getAnnotationType().getDeclaredAnnotations().ofType(Target.class);
         if (var4 == null) {
            if (var1.equals("TYPE_USE")) {
               return true;
            }

            Iterator var5 = DEFAULT_TARGET.iterator();

            while(var5.hasNext()) {
               if (((ElementType)var5.next()).name().equals(var1)) {
                  return true;
               }
            }
         } else {
            EnumerationDescription[] var6 = (EnumerationDescription[])var4.getValue(TARGET_VALUE).resolve(EnumerationDescription[].class);
            int var3 = var6.length;

            for(int var2 = 0; var2 < var3; ++var2) {
               if (var6[var2].getValue().equals(var1)) {
                  return true;
               }
            }
         }

         return false;
      }

      public boolean isSupportedOn(ElementType var1) {
         return this.isSupportedOn(var1.name());
      }

      public String toString() {
         TypeDescription var6 = this.getAnnotationType();
         StringBuilder var5 = new StringBuilder();
         var5.append('@');
         AnnotationDescription.RenderingDispatcher.CURRENT.appendType(var5, var6);
         var5.append('(');
         Iterator var4 = var6.getDeclaredMethods().iterator();
         boolean var1 = true;

         while(var4.hasNext()) {
            MethodDescription.InDefinedShape var2 = (MethodDescription.InDefinedShape)var4.next();
            AnnotationValue var3 = this.getValue(var2);
            if (var3.getState() != AnnotationValue.State.UNDEFINED) {
               if (var1) {
                  var1 = false;
               } else {
                  var5.append(", ");
               }

               AnnotationDescription.RenderingDispatcher.CURRENT.appendPrefix(var5, var2.getName(), var6.getDeclaredMethods().size());
               var5.append(var3);
            }
         }

         var5.append(')');
         return var5.toString();
      }
   }

   public static class AnnotationInvocationHandler<T extends Annotation> implements InvocationHandler {
      private static final String ANNOTATION_TYPE = "annotationType";
      private static final String EQUALS = "equals";
      private static final String HASH_CODE = "hashCode";
      private static final Object[] NO_ARGUMENT = new Object[0];
      private static final String TO_STRING = "toString";
      private final Class<? extends Annotation> annotationType;
      private transient int hashCode;
      private final LinkedHashMap<Method, AnnotationValue.Loaded<?>> values;

      protected AnnotationInvocationHandler(Class<T> var1, LinkedHashMap<Method, AnnotationValue.Loaded<?>> var2) {
         this.annotationType = var1;
         this.values = var2;
      }

      private boolean equalsRepresentation(Object param1, Object param2) {
         // $FF: Couldn't be decompiled
      }

      private int hashCodeRepresentation() {
         Iterator var3 = this.values.entrySet().iterator();
         int var1 = 0;

         while(var3.hasNext()) {
            Map.Entry var4 = (Map.Entry)var3.next();
            if (((AnnotationValue.Loaded)var4.getValue()).getState().isDefined()) {
               int var2 = ((Method)var4.getKey()).getName().hashCode();
               var1 += ((AnnotationValue.Loaded)var4.getValue()).hashCode() ^ var2 * 127;
            }
         }

         return var1;
      }

      public static <S extends Annotation> S of(@MaybeNull ClassLoader var0, Class<S> var1, Map<String, ? extends AnnotationValue<?, ?>> var2) {
         LinkedHashMap var8 = new LinkedHashMap();
         Method[] var6 = var1.getDeclaredMethods();
         int var4 = var6.length;

         for(int var3 = 0; var3 < var4; ++var3) {
            Method var7 = var6[var3];
            AnnotationValue var5 = (AnnotationValue)var2.get(var7.getName());
            if (var5 == null) {
               Object var10 = var7.getDefaultValue();
               if (var10 == null) {
                  var10 = new AnnotationValue.ForMissingValue(new TypeDescription.ForLoadedType(var7.getDeclaringClass()), var7.getName());
               } else {
                  var10 = AnnotationDescription.ForLoadedAnnotation.asValue(var10, var7.getReturnType());
               }

               var8.put(var7, ((AnnotationValue)var10).load(var0));
            } else {
               var8.put(var7, var5.filter(new MethodDescription.ForLoadedMethod(var7)).load(var0));
            }
         }

         AnnotationInvocationHandler var9 = new AnnotationInvocationHandler(var1, var8);
         return (Annotation)Proxy.newProxyInstance(var0, new Class[]{var1}, var9);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof AnnotationInvocationHandler)) {
            return false;
         } else {
            AnnotationInvocationHandler var4 = (AnnotationInvocationHandler)var1;
            if (!this.annotationType.equals(var4.annotationType)) {
               return false;
            } else {
               Iterator var2 = this.values.entrySet().iterator();

               Map.Entry var3;
               do {
                  if (!var2.hasNext()) {
                     return true;
                  }

                  var3 = (Map.Entry)var2.next();
               } while(((AnnotationValue.Loaded)var3.getValue()).equals(var4.values.get(var3.getKey())));

               return false;
            }
         }
      }

      @CachedReturnPlugin.Enhance("hashCode")
      public int hashCode() {
         int var1;
         if (this.hashCode != 0) {
            var1 = 0;
         } else {
            int var2 = this.annotationType.hashCode() * 31 + this.values.hashCode();
            Iterator var3 = this.values.entrySet().iterator();

            while(true) {
               var1 = var2;
               if (!var3.hasNext()) {
                  break;
               }

               var2 = var2 * 31 + ((Map.Entry)var3.next()).getValue().hashCode();
            }
         }

         if (var1 == 0) {
            var1 = this.hashCode;
         } else {
            this.hashCode = var1;
         }

         return var1;
      }

      public Object invoke(Object var1, Method var2, @MaybeNull Object[] var3) {
         if (var2.getDeclaringClass() != this.annotationType) {
            if (var2.getName().equals("hashCode")) {
               return this.hashCodeRepresentation();
            } else if (var2.getName().equals("equals") && var2.getParameterTypes().length == 1) {
               return this.equalsRepresentation(var1, var3[0]);
            } else if (var2.getName().equals("toString")) {
               return this.toStringRepresentation();
            } else if (var2.getName().equals("annotationType")) {
               return this.annotationType;
            } else {
               StringBuilder var4 = new StringBuilder();
               var4.append("Unexpected method: ");
               var4.append(var2);
               throw new IllegalStateException(var4.toString());
            }
         } else {
            return ((AnnotationValue.Loaded)this.values.get(var2)).resolve();
         }
      }

      protected String toStringRepresentation() {
         StringBuilder var4 = new StringBuilder();
         var4.append('@');
         AnnotationDescription.RenderingDispatcher.CURRENT.appendType(var4, TypeDescription.ForLoadedType.of(this.annotationType));
         var4.append('(');
         Iterator var2 = this.values.entrySet().iterator();
         boolean var1 = true;

         while(var2.hasNext()) {
            Map.Entry var3 = (Map.Entry)var2.next();
            if (((AnnotationValue.Loaded)var3.getValue()).getState().isDefined()) {
               if (var1) {
                  var1 = false;
               } else {
                  var4.append(", ");
               }

               AnnotationDescription.RenderingDispatcher.CURRENT.appendPrefix(var4, ((Method)var3.getKey()).getName(), this.values.entrySet().size());
               var4.append(((AnnotationValue.Loaded)var3.getValue()).toString());
            }
         }

         var4.append(')');
         return var4.toString();
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Builder {
      private final TypeDescription annotationType;
      private final Map<String, AnnotationValue<?, ?>> annotationValues;

      protected Builder(TypeDescription var1, Map<String, AnnotationValue<?, ?>> var2) {
         this.annotationType = var1;
         this.annotationValues = var2;
      }

      public static Builder ofType(Class<? extends Annotation> var0) {
         return ofType(TypeDescription.ForLoadedType.of(var0));
      }

      public static Builder ofType(TypeDescription var0) {
         if (var0.isAnnotation()) {
            return new Builder(var0, Collections.emptyMap());
         } else {
            StringBuilder var1 = new StringBuilder();
            var1.append("Not an annotation type: ");
            var1.append(var0);
            throw new IllegalArgumentException(var1.toString());
         }
      }

      public AnnotationDescription build() {
         Iterator var3 = this.annotationType.getDeclaredMethods().iterator();

         MethodDescription.InDefinedShape var1;
         AnnotationValue var2;
         do {
            if (!var3.hasNext()) {
               return new Latent(this.annotationType, this.annotationValues);
            }

            var1 = (MethodDescription.InDefinedShape)var3.next();
            var2 = (AnnotationValue)this.annotationValues.get(var1.getName());
            if (var2 == null && var1.getDefaultValue() == null) {
               StringBuilder var4 = new StringBuilder();
               var4.append("No value or default value defined for ");
               var4.append(var1.getName());
               throw new IllegalStateException(var4.toString());
            }
         } while(var2 == null || var2.filter(var1).getState() == AnnotationValue.State.RESOLVED);

         StringBuilder var5 = new StringBuilder();
         var5.append("Illegal annotation value for ");
         var5.append(var1);
         var5.append(": ");
         var5.append(var2);
         throw new IllegalStateException(var5.toString());
      }

      public AnnotationDescription build(boolean var1) {
         Object var2;
         if (var1) {
            var2 = this.build();
         } else {
            var2 = new Latent(this.annotationType, this.annotationValues);
         }

         return (AnnotationDescription)var2;
      }

      public Builder define(String var1, byte var2) {
         return this.define(var1, AnnotationValue.ForConstant.of(var2));
      }

      public Builder define(String var1, char var2) {
         return this.define(var1, AnnotationValue.ForConstant.of(var2));
      }

      public Builder define(String var1, double var2) {
         return this.define(var1, AnnotationValue.ForConstant.of(var2));
      }

      public Builder define(String var1, float var2) {
         return this.define(var1, AnnotationValue.ForConstant.of(var2));
      }

      public Builder define(String var1, int var2) {
         return this.define(var1, AnnotationValue.ForConstant.of(var2));
      }

      public Builder define(String var1, long var2) {
         return this.define(var1, AnnotationValue.ForConstant.of(var2));
      }

      public Builder define(String var1, Class<?> var2) {
         return this.define(var1, TypeDescription.ForLoadedType.of(var2));
      }

      public Builder define(String var1, Enum<?> var2) {
         return this.define(var1, (EnumerationDescription)(new EnumerationDescription.ForLoadedEnumeration(var2)));
      }

      public Builder define(String var1, String var2) {
         return this.define(var1, AnnotationValue.ForConstant.of(var2));
      }

      public Builder define(String var1, Annotation var2) {
         return this.define(var1, (AnnotationDescription)(new ForLoadedAnnotation(var2)));
      }

      public Builder define(String var1, AnnotationDescription var2) {
         return this.define(var1, (AnnotationValue)(new AnnotationValue.ForAnnotationDescription(var2)));
      }

      public Builder define(String var1, AnnotationValue<?, ?> var2) {
         MethodList var3 = (MethodList)this.annotationType.getDeclaredMethods().filter(ElementMatchers.named(var1));
         StringBuilder var5;
         if (!var3.isEmpty()) {
            HashMap var4 = new HashMap(this.annotationValues);
            if (var4.put(((MethodDescription.InDefinedShape)var3.getOnly()).getName(), var2) == null) {
               return new Builder(this.annotationType, var4);
            } else {
               var5 = new StringBuilder();
               var5.append("Property already defined: ");
               var5.append(var1);
               throw new IllegalArgumentException(var5.toString());
            }
         } else {
            var5 = new StringBuilder();
            var5.append(this.annotationType);
            var5.append(" does not define a property named ");
            var5.append(var1);
            throw new IllegalArgumentException(var5.toString());
         }
      }

      public Builder define(String var1, EnumerationDescription var2) {
         return this.define(var1, AnnotationValue.ForEnumerationDescription.of(var2));
      }

      public Builder define(String var1, TypeDescription var2) {
         return this.define(var1, AnnotationValue.ForTypeDescription.of(var2));
      }

      public Builder define(String var1, TypeDescription var2, String var3) {
         return this.define(var1, (EnumerationDescription)(new EnumerationDescription.Latent(var2, var3)));
      }

      public Builder define(String var1, short var2) {
         return this.define(var1, AnnotationValue.ForConstant.of(var2));
      }

      public Builder define(String var1, boolean var2) {
         return this.define(var1, AnnotationValue.ForConstant.of(var2));
      }

      public <T extends Annotation> Builder defineAnnotationArray(String var1, Class<T> var2, T... var3) {
         return this.defineAnnotationArray(var1, TypeDescription.ForLoadedType.of(var2), (AnnotationDescription[])(new AnnotationList.ForLoadedAnnotations(var3)).toArray(new AnnotationDescription[0]));
      }

      public Builder defineAnnotationArray(String var1, TypeDescription var2, AnnotationDescription... var3) {
         return this.define(var1, AnnotationValue.ForDescriptionArray.of(var2, var3));
      }

      public Builder defineArray(String var1, byte... var2) {
         return this.define(var1, AnnotationValue.ForConstant.of(var2));
      }

      public Builder defineArray(String var1, char... var2) {
         return this.define(var1, AnnotationValue.ForConstant.of(var2));
      }

      public Builder defineArray(String var1, double... var2) {
         return this.define(var1, AnnotationValue.ForConstant.of(var2));
      }

      public Builder defineArray(String var1, float... var2) {
         return this.define(var1, AnnotationValue.ForConstant.of(var2));
      }

      public Builder defineArray(String var1, int... var2) {
         return this.define(var1, AnnotationValue.ForConstant.of(var2));
      }

      public Builder defineArray(String var1, long... var2) {
         return this.define(var1, AnnotationValue.ForConstant.of(var2));
      }

      public Builder defineArray(String var1, String... var2) {
         return this.define(var1, AnnotationValue.ForConstant.of(var2));
      }

      public Builder defineArray(String var1, short... var2) {
         return this.define(var1, AnnotationValue.ForConstant.of(var2));
      }

      public Builder defineArray(String var1, boolean... var2) {
         return this.define(var1, AnnotationValue.ForConstant.of(var2));
      }

      public <T extends Enum<?>> Builder defineEnumerationArray(String var1, Class<T> var2, T... var3) {
         EnumerationDescription[] var7 = new EnumerationDescription[var3.length];
         int var6 = var3.length;
         int var5 = 0;

         for(int var4 = 0; var5 < var6; ++var4) {
            var7[var4] = new EnumerationDescription.ForLoadedEnumeration(var3[var5]);
            ++var5;
         }

         return this.defineEnumerationArray(var1, TypeDescription.ForLoadedType.of(var2), var7);
      }

      public Builder defineEnumerationArray(String var1, TypeDescription var2, String... var3) {
         if (!var2.isEnum()) {
            StringBuilder var6 = new StringBuilder();
            var6.append("Not an enumeration type: ");
            var6.append(var2);
            throw new IllegalArgumentException(var6.toString());
         } else {
            EnumerationDescription[] var5 = new EnumerationDescription[var3.length];

            for(int var4 = 0; var4 < var3.length; ++var4) {
               var5[var4] = new EnumerationDescription.Latent(var2, var3[var4]);
            }

            return this.defineEnumerationArray(var1, var2, var5);
         }
      }

      public Builder defineEnumerationArray(String var1, TypeDescription var2, EnumerationDescription... var3) {
         return this.define(var1, AnnotationValue.ForDescriptionArray.of(var2, var3));
      }

      public Builder defineTypeArray(String var1, Class<?>... var2) {
         return this.defineTypeArray(var1, (TypeDescription[])(new TypeList.ForLoadedTypes(var2)).toArray(new TypeDescription[0]));
      }

      public Builder defineTypeArray(String var1, TypeDescription... var2) {
         return this.define(var1, AnnotationValue.ForDescriptionArray.of(var2));
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            TypeDescription var2 = this.annotationType;
            Builder var3 = (Builder)var1;
            if (!var2.equals(var3.annotationType)) {
               return false;
            } else {
               return this.annotationValues.equals(var3.annotationValues);
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.annotationType.hashCode()) * 31 + this.annotationValues.hashCode();
      }
   }

   public static class ForLoadedAnnotation<S extends Annotation> extends AbstractBase implements Loadable<S> {
      private static final boolean ACCESS_CONTROLLER;
      private static final Object[] NO_ARGUMENT;
      private final S annotation;
      private final Class<S> annotationType;

      static {
         try {
            Class.forName("java.security.AccessController", false, (ClassLoader)null);
            ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("net.bytebuddy.securitymanager", "true"));
         } catch (ClassNotFoundException var1) {
            ACCESS_CONTROLLER = false;
         } catch (SecurityException var2) {
            ACCESS_CONTROLLER = true;
         }

         NO_ARGUMENT = new Object[0];
      }

      protected ForLoadedAnnotation(S var1) {
         this(var1, var1.annotationType());
      }

      private ForLoadedAnnotation(S var1, Class<S> var2) {
         this.annotation = var1;
         this.annotationType = var2;
      }

      private static Map<String, AnnotationValue<?, ?>> asValue(Annotation var0) {
         HashMap var4 = new HashMap();
         Method[] var3 = var0.annotationType().getDeclaredMethods();
         int var2 = var3.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            Method var5 = var3[var1];

            try {
               var4.put(var5.getName(), asValue(var5.invoke(var0, NO_ARGUMENT), var5.getReturnType()));
            } catch (InvocationTargetException var7) {
               Throwable var6 = var7.getTargetException();
               if (var6 instanceof TypeNotPresentException) {
                  var4.put(var5.getName(), new AnnotationValue.ForMissingType(((TypeNotPresentException)var6).typeName()));
               } else {
                  String var11;
                  if (var6 instanceof EnumConstantNotPresentException) {
                     var11 = var5.getName();
                     EnumConstantNotPresentException var12 = (EnumConstantNotPresentException)var6;
                     var4.put(var11, new AnnotationValue.ForEnumerationDescription.WithUnknownConstant(new TypeDescription.ForLoadedType(var12.enumType()), var12.constantName()));
                  } else if (var6 instanceof AnnotationTypeMismatchException) {
                     var11 = var5.getName();
                     AnnotationTypeMismatchException var13 = (AnnotationTypeMismatchException)var6;
                     var4.put(var11, new AnnotationValue.ForMismatchedType(new MethodDescription.ForLoadedMethod(var13.element()), var13.foundType()));
                  } else if (!(var6 instanceof IncompleteAnnotationException)) {
                     StringBuilder var9 = new StringBuilder();
                     var9.append("Cannot read ");
                     var9.append(var5);
                     throw new IllegalStateException(var9.toString(), var6);
                  }
               }
            } catch (IllegalAccessException var8) {
               StringBuilder var10 = new StringBuilder();
               var10.append("Cannot access ");
               var10.append(var5);
               throw new IllegalStateException(var10.toString(), var8);
            }
         }

         return var4;
      }

      public static AnnotationValue<?, ?> asValue(Object var0, Class<?> var1) {
         if (Enum.class.isAssignableFrom(var1)) {
            return AnnotationValue.ForEnumerationDescription.of(new EnumerationDescription.ForLoadedEnumeration((Enum)var0));
         } else {
            boolean var6 = Enum[].class.isAssignableFrom(var1);
            int var5 = 0;
            int var3 = 0;
            int var4 = 0;
            int var2;
            if (var6) {
               Enum[] var13 = (Enum[])var0;
               EnumerationDescription[] var11 = new EnumerationDescription[var13.length];
               var5 = var13.length;
               var2 = 0;

               for(var3 = var4; var3 < var5; ++var2) {
                  var11[var2] = new EnumerationDescription.ForLoadedEnumeration(var13[var3]);
                  ++var3;
               }

               return AnnotationValue.ForDescriptionArray.of(TypeDescription.ForLoadedType.of(var1.getComponentType()), var11);
            } else if (Annotation.class.isAssignableFrom(var1)) {
               return AnnotationValue.ForAnnotationDescription.of(TypeDescription.ForLoadedType.of(var1), asValue((Annotation)var0));
            } else if (Annotation[].class.isAssignableFrom(var1)) {
               Annotation[] var10 = (Annotation[])var0;
               AnnotationDescription[] var7 = new AnnotationDescription[var10.length];
               var4 = var10.length;
               var2 = 0;

               for(var3 = var5; var3 < var4; ++var2) {
                  Annotation var8 = var10[var3];
                  var7[var2] = new Latent(TypeDescription.ForLoadedType.of(var1.getComponentType()), asValue(var8));
                  ++var3;
               }

               return AnnotationValue.ForDescriptionArray.of(TypeDescription.ForLoadedType.of(var1.getComponentType()), var7);
            } else if (Class.class.isAssignableFrom(var1)) {
               return AnnotationValue.ForTypeDescription.of(TypeDescription.ForLoadedType.of((Class)var0));
            } else if (!Class[].class.isAssignableFrom(var1)) {
               return AnnotationValue.ForConstant.of(var0);
            } else {
               Class[] var9 = (Class[])var0;
               TypeDescription[] var12 = new TypeDescription[var9.length];
               var4 = var9.length;

               for(var2 = 0; var3 < var4; ++var2) {
                  var12[var2] = TypeDescription.ForLoadedType.of(var9[var3]);
                  ++var3;
               }

               return AnnotationValue.ForDescriptionArray.of(var12);
            }
         }
      }

      @AccessControllerPlugin.Enhance
      private static <T> T doPrivileged(PrivilegedAction<T> var0) {
         return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
      }

      public static <U extends Annotation> Loadable<U> of(U var0) {
         return new ForLoadedAnnotation(var0);
      }

      public TypeDescription getAnnotationType() {
         return TypeDescription.ForLoadedType.of(this.annotation.annotationType());
      }

      public AnnotationValue<?, ?> getValue(MethodDescription.InDefinedShape var1) {
         StringBuilder var22;
         if (!var1.getDeclaringType().represents(this.annotation.annotationType())) {
            var22 = new StringBuilder();
            var22.append(var1);
            var22.append(" does not represent ");
            var22.append(this.annotation.annotationType());
            throw new IllegalArgumentException(var22.toString());
         } else {
            Exception var10000;
            label100: {
               InvocationTargetException var27;
               label101: {
                  boolean var2;
                  Method var3;
                  boolean var10001;
                  label94: {
                     try {
                        var2 = var1.getDeclaringType().isPublic();
                        if (var1 instanceof MethodDescription.ForLoadedMethod) {
                           var3 = ((MethodDescription.ForLoadedMethod)var1).getLoadedMethod();
                           break label94;
                        }
                     } catch (InvocationTargetException var15) {
                        var27 = var15;
                        var10001 = false;
                        break label101;
                     } catch (Exception var16) {
                        var10000 = var16;
                        var10001 = false;
                        break label100;
                     }

                     var3 = null;
                  }

                  Method var4;
                  label102: {
                     if (var3 != null) {
                        label103: {
                           try {
                              if (var3.getDeclaringClass() != this.annotation.annotationType()) {
                                 break label103;
                              }
                           } catch (InvocationTargetException var13) {
                              var27 = var13;
                              var10001 = false;
                              break label101;
                           } catch (Exception var14) {
                              var10000 = var14;
                              var10001 = false;
                              break label100;
                           }

                           var4 = var3;
                           if (var2) {
                              break label102;
                           }

                           var4 = var3;

                           try {
                              if (var3.isAccessible()) {
                                 break label102;
                              }
                           } catch (InvocationTargetException var11) {
                              var27 = var11;
                              var10001 = false;
                              break label101;
                           } catch (Exception var12) {
                              var10000 = var12;
                              var10001 = false;
                              break label100;
                           }
                        }
                     }

                     try {
                        var3 = this.annotation.annotationType().getMethod(var1.getName());
                     } catch (InvocationTargetException var9) {
                        var27 = var9;
                        var10001 = false;
                        break label101;
                     } catch (Exception var10) {
                        var10000 = var10;
                        var10001 = false;
                        break label100;
                     }

                     var4 = var3;
                     if (!var2) {
                        try {
                           SetAccessibleAction var23 = new SetAccessibleAction(var3);
                           doPrivileged(var23);
                        } catch (InvocationTargetException var7) {
                           var27 = var7;
                           var10001 = false;
                           break label101;
                        } catch (Exception var8) {
                           var10000 = var8;
                           var10001 = false;
                           break label100;
                        }

                        var4 = var3;
                     }
                  }

                  try {
                     AnnotationValue var24 = asValue(var4.invoke(this.annotation, NO_ARGUMENT), var4.getReturnType()).filter(var1);
                     return var24;
                  } catch (InvocationTargetException var5) {
                     var27 = var5;
                     var10001 = false;
                  } catch (Exception var6) {
                     var10000 = var6;
                     var10001 = false;
                     break label100;
                  }
               }

               InvocationTargetException var21 = var27;
               Throwable var26 = var21.getTargetException();
               if (var26 instanceof TypeNotPresentException) {
                  return new AnnotationValue.ForMissingType(((TypeNotPresentException)var26).typeName());
               }

               if (var26 instanceof EnumConstantNotPresentException) {
                  EnumConstantNotPresentException var19 = (EnumConstantNotPresentException)var26;
                  return new AnnotationValue.ForEnumerationDescription.WithUnknownConstant(new TypeDescription.ForLoadedType(var19.enumType()), var19.constantName());
               }

               if (var26 instanceof AnnotationTypeMismatchException) {
                  AnnotationTypeMismatchException var18 = (AnnotationTypeMismatchException)var26;
                  return new AnnotationValue.ForMismatchedType(new MethodDescription.ForLoadedMethod(var18.element()), var18.foundType());
               }

               if (var26 instanceof IncompleteAnnotationException) {
                  IncompleteAnnotationException var17 = (IncompleteAnnotationException)var26;
                  return new AnnotationValue.ForMissingValue(new TypeDescription.ForLoadedType(var17.annotationType()), var17.elementName());
               }

               var22 = new StringBuilder();
               var22.append("Error reading annotation property ");
               var22.append(var1);
               throw new IllegalStateException(var22.toString(), var26);
            }

            Exception var20 = var10000;
            StringBuilder var25 = new StringBuilder();
            var25.append("Cannot access annotation property ");
            var25.append(var1);
            throw new IllegalStateException(var25.toString(), var20);
         }
      }

      public S load() {
         Annotation var1;
         if (this.annotationType == this.annotation.annotationType()) {
            var1 = this.annotation;
         } else {
            var1 = AnnotationDescription.AnnotationInvocationHandler.of(this.annotationType.getClassLoader(), this.annotationType, asValue(this.annotation));
         }

         return var1;
      }

      public <T extends Annotation> Loadable<T> prepare(Class<T> var1) {
         if (this.annotation.annotationType().getName().equals(var1.getName())) {
            ForLoadedAnnotation var3;
            if (var1 == this.annotation.annotationType()) {
               var3 = this;
            } else {
               var3 = new ForLoadedAnnotation(this.annotation, var1);
            }

            return var3;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append(var1);
            var2.append(" does not represent ");
            var2.append(this.annotation.annotationType());
            throw new IllegalArgumentException(var2.toString());
         }
      }
   }

   public static class Latent extends AbstractBase {
      private final TypeDescription annotationType;
      private final Map<String, ? extends AnnotationValue<?, ?>> annotationValues;

      protected Latent(TypeDescription var1, Map<String, ? extends AnnotationValue<?, ?>> var2) {
         this.annotationType = var1;
         this.annotationValues = var2;
      }

      public TypeDescription getAnnotationType() {
         return this.annotationType;
      }

      public AnnotationValue<?, ?> getValue(MethodDescription.InDefinedShape var1) {
         if (var1.getDeclaringType().equals(this.annotationType)) {
            AnnotationValue var4 = (AnnotationValue)this.annotationValues.get(var1.getName());
            if (var4 != null) {
               return var4.filter(var1);
            } else {
               AnnotationValue var3 = var1.getDefaultValue();
               Object var5 = var3;
               if (var3 == null) {
                  var5 = new AnnotationValue.ForMissingValue(this.annotationType, var1.getName());
               }

               return (AnnotationValue)var5;
            }
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("Not a property of ");
            var2.append(this.annotationType);
            var2.append(": ");
            var2.append(var1);
            throw new IllegalArgumentException(var2.toString());
         }
      }

      public <T extends Annotation> Loadable<T> prepare(Class<T> var1) {
         if (this.annotationType.represents(var1)) {
            return new Loadable(this, var1);
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append(var1);
            var2.append(" does not represent ");
            var2.append(this.annotationType);
            throw new IllegalArgumentException(var2.toString());
         }
      }

      protected class Loadable<S extends Annotation> extends AbstractBase implements Loadable<S> {
         private final Class<S> annotationType;
         final Latent this$0;

         protected Loadable(Latent var1, Class var2) {
            this.this$0 = var1;
            this.annotationType = var2;
         }

         public TypeDescription getAnnotationType() {
            return TypeDescription.ForLoadedType.of(this.annotationType);
         }

         public AnnotationValue<?, ?> getValue(MethodDescription.InDefinedShape var1) {
            return this.this$0.getValue(var1);
         }

         public S load() {
            return AnnotationDescription.AnnotationInvocationHandler.of(this.annotationType.getClassLoader(), this.annotationType, this.this$0.annotationValues);
         }

         public <T extends Annotation> Loadable<T> prepare(Class<T> var1) {
            return this.this$0.prepare(var1);
         }
      }
   }

   public interface Loadable<S extends Annotation> extends AnnotationDescription {
      S load();
   }

   public static enum RenderingDispatcher {
      private static final RenderingDispatcher[] $VALUES;
      public static final RenderingDispatcher CURRENT;
      JAVA_14_CAPABLE_VM,
      JAVA_19_CAPABLE_VM,
      LEGACY_VM;

      static {
         RenderingDispatcher var0 = new RenderingDispatcher("LEGACY_VM", 0);
         LEGACY_VM = var0;
         RenderingDispatcher var1 = new RenderingDispatcher("JAVA_14_CAPABLE_VM", 1) {
            public void appendPrefix(StringBuilder var1, String var2, int var3) {
               if (var3 > 1 || !var2.equals("value")) {
                  super.appendPrefix(var1, var2, var3);
               }

            }
         };
         JAVA_14_CAPABLE_VM = var1;
         RenderingDispatcher var2 = new RenderingDispatcher("JAVA_19_CAPABLE_VM", 2) {
            public void appendPrefix(StringBuilder var1, String var2, int var3) {
               if (var3 > 1 || !var2.equals("value")) {
                  super.appendPrefix(var1, var2, var3);
               }

            }

            public void appendType(StringBuilder var1, TypeDescription var2) {
               var1.append(var2.getCanonicalName());
            }
         };
         JAVA_19_CAPABLE_VM = var2;
         $VALUES = new RenderingDispatcher[]{var0, var1, var2};
         ClassFileVersion var3 = ClassFileVersion.ofThisVm(ClassFileVersion.JAVA_V5);
         if (var3.isAtLeast(ClassFileVersion.JAVA_V19)) {
            CURRENT = var2;
         } else if (var3.isAtLeast(ClassFileVersion.JAVA_V14)) {
            CURRENT = var1;
         } else {
            CURRENT = var0;
         }

      }

      private RenderingDispatcher() {
      }

      // $FF: synthetic method
      RenderingDispatcher(Object var3) {
         this();
      }

      public void appendPrefix(StringBuilder var1, String var2, int var3) {
         var1.append(var2);
         var1.append('=');
      }

      public void appendType(StringBuilder var1, TypeDescription var2) {
         var1.append(var2.getName());
      }
   }
}
