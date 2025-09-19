package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaRecordComponent;
import kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.sequences.SequencesKt;

public final class ReflectJavaClass extends ReflectJavaElement implements ReflectJavaAnnotationOwner, ReflectJavaModifierListOwner, JavaClass {
   private final Class<?> klass;

   public ReflectJavaClass(Class<?> var1) {
      Intrinsics.checkNotNullParameter(var1, "klass");
      super();
      this.klass = var1;
   }

   private final boolean isEnumValuesOrValueOf(Method var1) {
      String var4 = var1.getName();
      boolean var3 = Intrinsics.areEqual(var4, "values");
      boolean var2 = true;
      if (var3) {
         Class[] var5 = var1.getParameterTypes();
         Intrinsics.checkNotNullExpressionValue(var5, "method.parameterTypes");
         if (((Object[])var5).length == 0) {
            return var2;
         }
      } else if (Intrinsics.areEqual(var4, "valueOf")) {
         var2 = Arrays.equals(var1.getParameterTypes(), new Class[]{String.class});
         return var2;
      }

      var2 = false;
      return var2;
   }

   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof ReflectJavaClass && Intrinsics.areEqual(this.klass, ((ReflectJavaClass)var1).klass)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public ReflectJavaAnnotation findAnnotation(FqName var1) {
      return ReflectJavaAnnotationOwner.DefaultImpls.findAnnotation(this, var1);
   }

   public List<ReflectJavaAnnotation> getAnnotations() {
      return ReflectJavaAnnotationOwner.DefaultImpls.getAnnotations(this);
   }

   public List<ReflectJavaConstructor> getConstructors() {
      Constructor[] var1 = this.klass.getDeclaredConstructors();
      Intrinsics.checkNotNullExpressionValue(var1, "klass.declaredConstructors");
      return SequencesKt.toList(SequencesKt.map(SequencesKt.filterNot(ArraysKt.asSequence((Object[])var1), (Function1)null.INSTANCE), (Function1)null.INSTANCE));
   }

   public Class<?> getElement() {
      return this.klass;
   }

   public List<ReflectJavaField> getFields() {
      Field[] var1 = this.klass.getDeclaredFields();
      Intrinsics.checkNotNullExpressionValue(var1, "klass.declaredFields");
      return SequencesKt.toList(SequencesKt.map(SequencesKt.filterNot(ArraysKt.asSequence((Object[])var1), (Function1)null.INSTANCE), (Function1)null.INSTANCE));
   }

   public FqName getFqName() {
      FqName var1 = ReflectClassUtilKt.getClassId(this.klass).asSingleFqName();
      Intrinsics.checkNotNullExpressionValue(var1, "klass.classId.asSingleFqName()");
      return var1;
   }

   public List<Name> getInnerClassNames() {
      Class[] var1 = this.klass.getDeclaredClasses();
      Intrinsics.checkNotNullExpressionValue(var1, "klass.declaredClasses");
      return SequencesKt.toList(SequencesKt.mapNotNull(SequencesKt.filterNot(ArraysKt.asSequence((Object[])var1), (Function1)null.INSTANCE), (Function1)null.INSTANCE));
   }

   public LightClassOriginKind getLightClassOriginKind() {
      return null;
   }

   public List<ReflectJavaMethod> getMethods() {
      Method[] var1 = this.klass.getDeclaredMethods();
      Intrinsics.checkNotNullExpressionValue(var1, "klass.declaredMethods");
      return SequencesKt.toList(SequencesKt.map(SequencesKt.filter(ArraysKt.asSequence((Object[])var1), (Function1)(new Function1<Method, Boolean>(this) {
         final ReflectJavaClass this$0;

         {
            this.this$0 = var1;
         }

         public final Boolean invoke(Method var1) {
            boolean var2 = var1.isSynthetic();
            boolean var3 = true;
            if (!var2) {
               var2 = var3;
               if (!this.this$0.isEnum()) {
                  return var2;
               }

               ReflectJavaClass var4 = this.this$0;
               Intrinsics.checkNotNullExpressionValue(var1, "method");
               if (!var4.isEnumValuesOrValueOf(var1)) {
                  var2 = var3;
                  return var2;
               }
            }

            var2 = false;
            return var2;
         }
      })), (Function1)null.INSTANCE));
   }

   public int getModifiers() {
      return this.klass.getModifiers();
   }

   public Name getName() {
      Name var1 = Name.identifier(this.klass.getSimpleName());
      Intrinsics.checkNotNullExpressionValue(var1, "identifier(klass.simpleName)");
      return var1;
   }

   public ReflectJavaClass getOuterClass() {
      Class var1 = this.klass.getDeclaringClass();
      ReflectJavaClass var2;
      if (var1 != null) {
         var2 = new ReflectJavaClass(var1);
      } else {
         var2 = null;
      }

      return var2;
   }

   public Collection<JavaClassifierType> getPermittedTypes() {
      Class[] var3 = Java16SealedRecordLoader.INSTANCE.loadGetPermittedSubclasses(this.klass);
      Collection var5;
      if (var3 != null) {
         Collection var4 = (Collection)(new ArrayList(var3.length));
         int var1 = 0;

         for(int var2 = var3.length; var1 < var2; ++var1) {
            var4.add(new ReflectJavaClassifierType((Type)var3[var1]));
         }

         var5 = (Collection)((List)var4);
      } else {
         var5 = (Collection)CollectionsKt.emptyList();
      }

      return var5;
   }

   public Collection<JavaRecordComponent> getRecordComponents() {
      Object[] var4 = Java16SealedRecordLoader.INSTANCE.loadGetRecordComponents(this.klass);
      int var1 = 0;
      Object[] var3 = var4;
      if (var4 == null) {
         var3 = new Object[0];
      }

      Collection var5 = (Collection)(new ArrayList(var3.length));

      for(int var2 = var3.length; var1 < var2; ++var1) {
         var5.add(new ReflectJavaRecordComponent(var3[var1]));
      }

      return (Collection)((List)var5);
   }

   public Collection<JavaClassifierType> getSupertypes() {
      if (Intrinsics.areEqual(this.klass, Object.class)) {
         return (Collection)CollectionsKt.emptyList();
      } else {
         SpreadBuilder var3 = new SpreadBuilder(2);
         Type var2 = this.klass.getGenericSuperclass();
         Type var1 = var2;
         if (var2 == null) {
            var1 = (Type)Object.class;
         }

         var3.add(var1);
         Type[] var4 = this.klass.getGenericInterfaces();
         Intrinsics.checkNotNullExpressionValue(var4, "klass.genericInterfaces");
         var3.addSpread(var4);
         Iterable var5 = (Iterable)CollectionsKt.listOf(var3.toArray(new Type[var3.size()]));
         Collection var6 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var5, 10)));
         Iterator var7 = var5.iterator();

         while(var7.hasNext()) {
            var6.add(new ReflectJavaClassifierType((Type)var7.next()));
         }

         return (Collection)((List)var6);
      }
   }

   public List<ReflectJavaTypeParameter> getTypeParameters() {
      TypeVariable[] var3 = this.klass.getTypeParameters();
      Intrinsics.checkNotNullExpressionValue(var3, "klass.typeParameters");
      Object[] var5 = (Object[])var3;
      Collection var4 = (Collection)(new ArrayList(var5.length));
      int var2 = var5.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         var4.add(new ReflectJavaTypeParameter((TypeVariable)var5[var1]));
      }

      return (List)var4;
   }

   public Visibility getVisibility() {
      return ReflectJavaModifierListOwner.DefaultImpls.getVisibility(this);
   }

   public boolean hasDefaultConstructor() {
      return false;
   }

   public int hashCode() {
      return this.klass.hashCode();
   }

   public boolean isAbstract() {
      return ReflectJavaModifierListOwner.DefaultImpls.isAbstract(this);
   }

   public boolean isAnnotationType() {
      return this.klass.isAnnotation();
   }

   public boolean isDeprecatedInJavaDoc() {
      return ReflectJavaAnnotationOwner.DefaultImpls.isDeprecatedInJavaDoc(this);
   }

   public boolean isEnum() {
      return this.klass.isEnum();
   }

   public boolean isFinal() {
      return ReflectJavaModifierListOwner.DefaultImpls.isFinal(this);
   }

   public boolean isInterface() {
      return this.klass.isInterface();
   }

   public boolean isRecord() {
      Boolean var2 = Java16SealedRecordLoader.INSTANCE.loadIsRecord(this.klass);
      boolean var1;
      if (var2 != null) {
         var1 = var2;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isSealed() {
      Boolean var2 = Java16SealedRecordLoader.INSTANCE.loadIsSealed(this.klass);
      boolean var1;
      if (var2 != null) {
         var1 = var2;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isStatic() {
      return ReflectJavaModifierListOwner.DefaultImpls.isStatic(this);
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getClass().getName());
      var1.append(": ");
      var1.append(this.klass);
      return var1.toString();
   }
}
