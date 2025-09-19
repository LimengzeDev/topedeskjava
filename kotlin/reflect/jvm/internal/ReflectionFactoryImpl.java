package kotlin.reflect.jvm.internal;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionBase;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference0;
import kotlin.jvm.internal.MutablePropertyReference1;
import kotlin.jvm.internal.MutablePropertyReference2;
import kotlin.jvm.internal.PropertyReference0;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference2;
import kotlin.jvm.internal.ReflectionFactory;
import kotlin.reflect.KCallable;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KMutableProperty1;
import kotlin.reflect.KMutableProperty2;
import kotlin.reflect.KProperty0;
import kotlin.reflect.KProperty1;
import kotlin.reflect.KProperty2;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;
import kotlin.reflect.full.KClassifiers;
import kotlin.reflect.jvm.ReflectLambdaKt;

public class ReflectionFactoryImpl extends ReflectionFactory {
   public static void clearCaches() {
      KClassCacheKt.clearKClassCache();
      ModuleByClassLoaderKt.clearModuleByClassLoaderCache();
   }

   private static KDeclarationContainerImpl getOwner(CallableReference var0) {
      KDeclarationContainer var1 = var0.getOwner();
      Object var2;
      if (var1 instanceof KDeclarationContainerImpl) {
         var2 = (KDeclarationContainerImpl)var1;
      } else {
         var2 = EmptyContainerForLocal.INSTANCE;
      }

      return (KDeclarationContainerImpl)var2;
   }

   public KClass createKotlinClass(Class var1) {
      return new KClassImpl(var1);
   }

   public KClass createKotlinClass(Class var1, String var2) {
      return new KClassImpl(var1);
   }

   public KFunction function(FunctionReference var1) {
      return new KFunctionImpl(getOwner(var1), var1.getName(), var1.getSignature(), var1.getBoundReceiver());
   }

   public KClass getOrCreateKotlinClass(Class var1) {
      return KClassCacheKt.getOrCreateKotlinClass(var1);
   }

   public KClass getOrCreateKotlinClass(Class var1, String var2) {
      return KClassCacheKt.getOrCreateKotlinClass(var1);
   }

   public KDeclarationContainer getOrCreateKotlinPackage(Class var1, String var2) {
      return new KPackageImpl(var1, var2);
   }

   public KType mutableCollectionType(KType var1) {
      return TypeOfImplKt.createMutableCollectionKType(var1);
   }

   public KMutableProperty0 mutableProperty0(MutablePropertyReference0 var1) {
      return new KMutableProperty0Impl(getOwner(var1), var1.getName(), var1.getSignature(), var1.getBoundReceiver());
   }

   public KMutableProperty1 mutableProperty1(MutablePropertyReference1 var1) {
      return new KMutableProperty1Impl(getOwner(var1), var1.getName(), var1.getSignature(), var1.getBoundReceiver());
   }

   public KMutableProperty2 mutableProperty2(MutablePropertyReference2 var1) {
      return new KMutableProperty2Impl(getOwner(var1), var1.getName(), var1.getSignature());
   }

   public KType nothingType(KType var1) {
      return TypeOfImplKt.createNothingType(var1);
   }

   public KType platformType(KType var1, KType var2) {
      return TypeOfImplKt.createPlatformKType(var1, var2);
   }

   public KProperty0 property0(PropertyReference0 var1) {
      return new KProperty0Impl(getOwner(var1), var1.getName(), var1.getSignature(), var1.getBoundReceiver());
   }

   public KProperty1 property1(PropertyReference1 var1) {
      return new KProperty1Impl(getOwner(var1), var1.getName(), var1.getSignature(), var1.getBoundReceiver());
   }

   public KProperty2 property2(PropertyReference2 var1) {
      return new KProperty2Impl(getOwner(var1), var1.getName(), var1.getSignature());
   }

   public String renderLambdaToString(FunctionBase var1) {
      KFunction var2 = ReflectLambdaKt.reflect(var1);
      if (var2 != null) {
         KFunctionImpl var3 = UtilKt.asKFunctionImpl(var2);
         if (var3 != null) {
            return ReflectionObjectRenderer.INSTANCE.renderLambda(var3.getDescriptor());
         }
      }

      return super.renderLambdaToString(var1);
   }

   public String renderLambdaToString(Lambda var1) {
      return this.renderLambdaToString((FunctionBase)var1);
   }

   public void setUpperBounds(KTypeParameter var1, List<KType> var2) {
   }

   public KType typeOf(KClassifier var1, List<KTypeProjection> var2, boolean var3) {
      return KClassifiers.createType(var1, var2, var3, Collections.emptyList());
   }

   public KTypeParameter typeParameter(Object var1, String var2, KVariance var3, boolean var4) {
      List var7;
      if (var1 instanceof KClass) {
         var7 = ((KClass)var1).getTypeParameters();
      } else {
         if (!(var1 instanceof KCallable)) {
            StringBuilder var6 = new StringBuilder();
            var6.append("Type parameter container must be a class or a callable: ");
            var6.append(var1);
            throw new IllegalArgumentException(var6.toString());
         }

         var7 = ((KCallable)var1).getTypeParameters();
      }

      Iterator var8 = var7.iterator();

      KTypeParameter var5;
      do {
         if (!var8.hasNext()) {
            StringBuilder var9 = new StringBuilder();
            var9.append("Type parameter ");
            var9.append(var2);
            var9.append(" is not found in container: ");
            var9.append(var1);
            throw new IllegalArgumentException(var9.toString());
         }

         var5 = (KTypeParameter)var8.next();
      } while(!var5.getName().equals(var2));

      return var5;
   }
}
