package kotlin.reflect.full;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KCallable;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KFunction;
import kotlin.reflect.KParameter;
import kotlin.reflect.KProperty0;
import kotlin.reflect.KProperty1;
import kotlin.reflect.KProperty2;
import kotlin.reflect.KType;
import kotlin.reflect.jvm.internal.KCallableImpl;
import kotlin.reflect.jvm.internal.KClassImpl;
import kotlin.reflect.jvm.internal.KFunctionImpl;
import kotlin.reflect.jvm.internal.KTypeImpl;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.utils.DFS;

@Metadata(
   d1 = {"\u0000Z\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\r\u001a+\u0010S\u001a\u0002H\u001d\"\b\b\u0000\u0010\u001d*\u00020\u0010*\b\u0012\u0004\u0012\u0002H\u001d0\u00022\b\u0010T\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0002\u0010U\u001a!\u0010V\u001a\u0002H\u001d\"\b\b\u0000\u0010\u001d*\u00020\u0010*\b\u0012\u0004\u0012\u0002H\u001d0\u0002H\u0007¢\u0006\u0002\u0010\u0013\u001a\u001c\u0010W\u001a\u000203*\u0006\u0012\u0002\b\u00030\u00022\n\u0010X\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0007\u001a\u001c\u0010Y\u001a\u000203*\u0006\u0012\u0002\b\u00030\u00022\n\u0010Z\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0007\u001a-\u0010[\u001a\u0004\u0018\u0001H\u001d\"\b\b\u0000\u0010\u001d*\u00020\u0010*\b\u0012\u0004\u0012\u0002H\u001d0\u00022\b\u0010T\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0002\u0010U\",\u0010\u0000\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"(\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u000e\"$\u0010\u000f\u001a\u0004\u0018\u00010\u0010*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0013\",\u0010\u0014\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00150\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006\",\u0010\u0018\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00150\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006\"B\u0010\u001b\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u0002H\u001d\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001c0\u0001\"\b\b\u0000\u0010\u001d*\u00020\u0010*\b\u0012\u0004\u0012\u0002H\u001d0\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001e\u0010\u0004\u001a\u0004\b\u001f\u0010\u0006\",\u0010 \u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00150\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b!\u0010\u0004\u001a\u0004\b\"\u0010\u0006\">\u0010#\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u0002H\u001d\u0012\u0002\b\u00030$0\u0001\"\b\b\u0000\u0010\u001d*\u00020\u0010*\b\u0012\u0004\u0012\u0002H\u001d0\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b%\u0010\u0004\u001a\u0004\b&\u0010\u0006\",\u0010'\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030(0\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b)\u0010\u0004\u001a\u0004\b*\u0010\u0006\"\"\u0010+\u001a\u00020\b*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b,\u0010\u0004\u001a\u0004\b-\u0010.\",\u0010/\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00150\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b0\u0010\u0004\u001a\u0004\b1\u0010\u0006\"\u001c\u00102\u001a\u000203*\u0006\u0012\u0002\b\u0003048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b2\u00105\"\u001c\u00106\u001a\u000203*\u0006\u0012\u0002\b\u0003048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00105\",\u00107\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00150\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b8\u0010\u0004\u001a\u0004\b9\u0010\u0006\"B\u0010:\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u0002H\u001d\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001c0\u0001\"\b\b\u0000\u0010\u001d*\u00020\u0010*\b\u0012\u0004\u0012\u0002H\u001d0\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b;\u0010\u0004\u001a\u0004\b<\u0010\u0006\",\u0010=\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00150\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b>\u0010\u0004\u001a\u0004\b?\u0010\u0006\">\u0010@\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u0002H\u001d\u0012\u0002\b\u00030$0\u0001\"\b\b\u0000\u0010\u001d*\u00020\u0010*\b\u0012\u0004\u0012\u0002H\u001d0\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\bA\u0010\u0004\u001a\u0004\bB\u0010\u0006\"6\u0010C\u001a\n\u0012\u0004\u0012\u0002H\u001d\u0018\u00010\u0015\"\b\b\u0000\u0010\u001d*\u00020\u0010*\b\u0012\u0004\u0012\u0002H\u001d0\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\bD\u0010\u0004\u001a\u0004\bE\u0010F\",\u0010G\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00150\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\bH\u0010\u0004\u001a\u0004\bI\u0010\u0006\",\u0010J\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030K0\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\bL\u0010\u0004\u001a\u0004\bM\u0010\u0006\",\u0010N\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020O*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\bP\u0010\u0004\u001a\u0004\bQ\u0010R¨\u0006\\"},
   d2 = {"allSuperclasses", "", "Lkotlin/reflect/KClass;", "getAllSuperclasses$annotations", "(Lkotlin/reflect/KClass;)V", "getAllSuperclasses", "(Lkotlin/reflect/KClass;)Ljava/util/Collection;", "allSupertypes", "Lkotlin/reflect/KType;", "getAllSupertypes$annotations", "getAllSupertypes", "companionObject", "getCompanionObject$annotations", "getCompanionObject", "(Lkotlin/reflect/KClass;)Lkotlin/reflect/KClass;", "companionObjectInstance", "", "getCompanionObjectInstance$annotations", "getCompanionObjectInstance", "(Lkotlin/reflect/KClass;)Ljava/lang/Object;", "declaredFunctions", "Lkotlin/reflect/KFunction;", "getDeclaredFunctions$annotations", "getDeclaredFunctions", "declaredMemberExtensionFunctions", "getDeclaredMemberExtensionFunctions$annotations", "getDeclaredMemberExtensionFunctions", "declaredMemberExtensionProperties", "Lkotlin/reflect/KProperty2;", "T", "getDeclaredMemberExtensionProperties$annotations", "getDeclaredMemberExtensionProperties", "declaredMemberFunctions", "getDeclaredMemberFunctions$annotations", "getDeclaredMemberFunctions", "declaredMemberProperties", "Lkotlin/reflect/KProperty1;", "getDeclaredMemberProperties$annotations", "getDeclaredMemberProperties", "declaredMembers", "Lkotlin/reflect/KCallable;", "getDeclaredMembers$annotations", "getDeclaredMembers", "defaultType", "getDefaultType$annotations", "getDefaultType", "(Lkotlin/reflect/KClass;)Lkotlin/reflect/KType;", "functions", "getFunctions$annotations", "getFunctions", "isExtension", "", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "(Lkotlin/reflect/jvm/internal/KCallableImpl;)Z", "isNotExtension", "memberExtensionFunctions", "getMemberExtensionFunctions$annotations", "getMemberExtensionFunctions", "memberExtensionProperties", "getMemberExtensionProperties$annotations", "getMemberExtensionProperties", "memberFunctions", "getMemberFunctions$annotations", "getMemberFunctions", "memberProperties", "getMemberProperties$annotations", "getMemberProperties", "primaryConstructor", "getPrimaryConstructor$annotations", "getPrimaryConstructor", "(Lkotlin/reflect/KClass;)Lkotlin/reflect/KFunction;", "staticFunctions", "getStaticFunctions$annotations", "getStaticFunctions", "staticProperties", "Lkotlin/reflect/KProperty0;", "getStaticProperties$annotations", "getStaticProperties", "superclasses", "", "getSuperclasses$annotations", "getSuperclasses", "(Lkotlin/reflect/KClass;)Ljava/util/List;", "cast", "value", "(Lkotlin/reflect/KClass;Ljava/lang/Object;)Ljava/lang/Object;", "createInstance", "isSubclassOf", "base", "isSuperclassOf", "derived", "safeCast", "kotlin-reflection"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class KClasses {
   public static final <T> T cast(KClass<T> var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var0.isInstance(var1)) {
         Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type T of kotlin.reflect.full.KClasses.cast");
         return var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Value cannot be cast to ");
         var2.append(var0.getQualifiedName());
         throw new TypeCastException(var2.toString());
      }
   }

   public static final <T> T createInstance(KClass<T> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Iterator var6 = ((Iterable)var0.getConstructors()).iterator();
      Object var4 = null;
      Object var3 = null;
      boolean var1 = false;

      while(true) {
         if (!var6.hasNext()) {
            if (!var1) {
               var3 = var4;
            }
            break;
         }

         boolean var2;
         Object var5;
         label53: {
            var5 = var6.next();
            Iterable var7 = (Iterable)((KFunction)var5).getParameters();
            if (!(var7 instanceof Collection) || !((Collection)var7).isEmpty()) {
               Iterator var10 = var7.iterator();

               while(var10.hasNext()) {
                  if (!((KParameter)var10.next()).isOptional()) {
                     var2 = false;
                     break label53;
                  }
               }
            }

            var2 = true;
         }

         if (var2) {
            if (var1) {
               var3 = var4;
               break;
            }

            var3 = var5;
            var1 = true;
         }
      }

      KFunction var8 = (KFunction)var3;
      if (var8 != null) {
         return var8.callBy(MapsKt.emptyMap());
      } else {
         StringBuilder var9 = new StringBuilder();
         var9.append("Class should have a single no-arg constructor: ");
         var9.append(var0);
         throw new IllegalArgumentException(var9.toString());
      }
   }

   public static final Collection<KClass<?>> getAllSuperclasses(KClass<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Iterable var4 = (Iterable)getAllSupertypes(var0);
      Collection var2 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10)));
      Iterator var3 = var4.iterator();

      while(var3.hasNext()) {
         KType var1 = (KType)var3.next();
         KClassifier var5 = var1.getClassifier();
         if (var5 instanceof KClass) {
            var0 = (KClass)var5;
         } else {
            var0 = null;
         }

         if (var0 == null) {
            StringBuilder var6 = new StringBuilder();
            var6.append("Supertype not a class: ");
            var6.append(var1);
            throw new KotlinReflectionInternalError(var6.toString());
         }

         var2.add(var0);
      }

      return (Collection)((List)var2);
   }

   // $FF: synthetic method
   public static void getAllSuperclasses$annotations(KClass var0) {
   }

   public static final Collection<KType> getAllSupertypes(KClass<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Object var1 = DFS.dfs((Collection)var0.getSupertypes(), (DFS.Neighbors)null.INSTANCE, (DFS.Visited)(new DFS.VisitedWithSet()), (DFS.NodeHandler)(new DFS.NodeHandlerWithListResult<KType, KType>() {
         public boolean beforeChildren(KType var1) {
            Intrinsics.checkNotNullParameter(var1, "current");
            ((LinkedList)this.result).add(var1);
            return true;
         }
      }));
      Intrinsics.checkNotNullExpressionValue(var1, "dfs(\n        supertypes,…        }\n        }\n    )");
      return (Collection)var1;
   }

   // $FF: synthetic method
   public static void getAllSupertypes$annotations(KClass var0) {
   }

   public static final KClass<?> getCompanionObject(KClass<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Iterator var2 = ((Iterable)var0.getNestedClasses()).iterator();

      KClass var1;
      Object var3;
      do {
         if (!var2.hasNext()) {
            var3 = null;
            break;
         }

         var3 = var2.next();
         var1 = (KClass)var3;
         Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
      } while(!((KClassImpl)var1).getDescriptor().isCompanionObject());

      return (KClass)var3;
   }

   // $FF: synthetic method
   public static void getCompanionObject$annotations(KClass var0) {
   }

   public static final Object getCompanionObjectInstance(KClass<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var0 = getCompanionObject(var0);
      Object var1;
      if (var0 != null) {
         var1 = var0.getObjectInstance();
      } else {
         var1 = null;
      }

      return var1;
   }

   // $FF: synthetic method
   public static void getCompanionObjectInstance$annotations(KClass var0) {
   }

   public static final Collection<KFunction<?>> getDeclaredFunctions(KClass<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Iterable var1 = (Iterable)((KClassImpl.Data)((KClassImpl)var0).getData().invoke()).getDeclaredMembers();
      Collection var3 = (Collection)(new ArrayList());
      Iterator var2 = var1.iterator();

      while(var2.hasNext()) {
         Object var4 = var2.next();
         if (var4 instanceof KFunction) {
            var3.add(var4);
         }
      }

      return (Collection)((List)var3);
   }

   // $FF: synthetic method
   public static void getDeclaredFunctions$annotations(KClass var0) {
   }

   public static final Collection<KFunction<?>> getDeclaredMemberExtensionFunctions(KClass<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Iterable var2 = (Iterable)((KClassImpl.Data)((KClassImpl)var0).getData().invoke()).getDeclaredNonStaticMembers();
      Collection var5 = (Collection)(new ArrayList());
      Iterator var3 = var2.iterator();

      while(var3.hasNext()) {
         Object var6 = var3.next();
         KCallableImpl var4 = (KCallableImpl)var6;
         boolean var1;
         if (isExtension(var4) && var4 instanceof KFunction) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            var5.add(var6);
         }
      }

      return (Collection)((List)var5);
   }

   // $FF: synthetic method
   public static void getDeclaredMemberExtensionFunctions$annotations(KClass var0) {
   }

   public static final <T> Collection<KProperty2<T, ?, ?>> getDeclaredMemberExtensionProperties(KClass<T> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Iterable var2 = (Iterable)((KClassImpl.Data)((KClassImpl)var0).getData().invoke()).getDeclaredNonStaticMembers();
      Collection var5 = (Collection)(new ArrayList());
      Iterator var4 = var2.iterator();

      while(var4.hasNext()) {
         Object var6 = var4.next();
         KCallableImpl var3 = (KCallableImpl)var6;
         boolean var1;
         if (isExtension(var3) && var3 instanceof KProperty2) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            var5.add(var6);
         }
      }

      return (Collection)((List)var5);
   }

   // $FF: synthetic method
   public static void getDeclaredMemberExtensionProperties$annotations(KClass var0) {
   }

   public static final Collection<KFunction<?>> getDeclaredMemberFunctions(KClass<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Iterable var2 = (Iterable)((KClassImpl.Data)((KClassImpl)var0).getData().invoke()).getDeclaredNonStaticMembers();
      Collection var5 = (Collection)(new ArrayList());
      Iterator var4 = var2.iterator();

      while(var4.hasNext()) {
         Object var6 = var4.next();
         KCallableImpl var3 = (KCallableImpl)var6;
         boolean var1;
         if (isNotExtension(var3) && var3 instanceof KFunction) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            var5.add(var6);
         }
      }

      return (Collection)((List)var5);
   }

   // $FF: synthetic method
   public static void getDeclaredMemberFunctions$annotations(KClass var0) {
   }

   public static final <T> Collection<KProperty1<T, ?>> getDeclaredMemberProperties(KClass<T> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Iterable var2 = (Iterable)((KClassImpl.Data)((KClassImpl)var0).getData().invoke()).getDeclaredNonStaticMembers();
      Collection var5 = (Collection)(new ArrayList());
      Iterator var6 = var2.iterator();

      while(var6.hasNext()) {
         Object var4 = var6.next();
         KCallableImpl var3 = (KCallableImpl)var4;
         boolean var1;
         if (isNotExtension(var3) && var3 instanceof KProperty1) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            var5.add(var4);
         }
      }

      return (Collection)((List)var5);
   }

   // $FF: synthetic method
   public static void getDeclaredMemberProperties$annotations(KClass var0) {
   }

   public static final Collection<KCallable<?>> getDeclaredMembers(KClass<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return ((KClassImpl.Data)((KClassImpl)var0).getData().invoke()).getDeclaredMembers();
   }

   // $FF: synthetic method
   public static void getDeclaredMembers$annotations(KClass var0) {
   }

   public static final KType getDefaultType(KClass<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      SimpleType var1 = ((KClassImpl)var0).getDescriptor().getDefaultType();
      Intrinsics.checkNotNullExpressionValue(var1, "this as KClassImpl<*>).descriptor.defaultType");
      return (KType)(new KTypeImpl((KotlinType)var1, (Function0)(new Function0<Type>(var0) {
         final KClass<?> $this_defaultType;

         {
            this.$this_defaultType = var1;
         }

         public final Type invoke() {
            return (Type)((KClassImpl)this.$this_defaultType).getJClass();
         }
      })));
   }

   // $FF: synthetic method
   @Deprecated(
      message = "This function creates a type which rarely makes sense for generic classes. For example, such type can only be used in signatures of members of that class. Use starProjectedType or createType() for clearer semantics."
   )
   public static void getDefaultType$annotations(KClass var0) {
   }

   public static final Collection<KFunction<?>> getFunctions(KClass<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Iterable var1 = (Iterable)var0.getMembers();
      Collection var3 = (Collection)(new ArrayList());
      Iterator var4 = var1.iterator();

      while(var4.hasNext()) {
         Object var2 = var4.next();
         if (var2 instanceof KFunction) {
            var3.add(var2);
         }
      }

      return (Collection)((List)var3);
   }

   // $FF: synthetic method
   public static void getFunctions$annotations(KClass var0) {
   }

   public static final Collection<KFunction<?>> getMemberExtensionFunctions(KClass<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Iterable var2 = (Iterable)((KClassImpl.Data)((KClassImpl)var0).getData().invoke()).getAllNonStaticMembers();
      Collection var5 = (Collection)(new ArrayList());
      Iterator var4 = var2.iterator();

      while(var4.hasNext()) {
         Object var6 = var4.next();
         KCallableImpl var3 = (KCallableImpl)var6;
         boolean var1;
         if (isExtension(var3) && var3 instanceof KFunction) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            var5.add(var6);
         }
      }

      return (Collection)((List)var5);
   }

   // $FF: synthetic method
   public static void getMemberExtensionFunctions$annotations(KClass var0) {
   }

   public static final <T> Collection<KProperty2<T, ?, ?>> getMemberExtensionProperties(KClass<T> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Iterable var2 = (Iterable)((KClassImpl.Data)((KClassImpl)var0).getData().invoke()).getAllNonStaticMembers();
      Collection var5 = (Collection)(new ArrayList());
      Iterator var6 = var2.iterator();

      while(var6.hasNext()) {
         Object var3 = var6.next();
         KCallableImpl var4 = (KCallableImpl)var3;
         boolean var1;
         if (isExtension(var4) && var4 instanceof KProperty2) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            var5.add(var3);
         }
      }

      return (Collection)((List)var5);
   }

   // $FF: synthetic method
   public static void getMemberExtensionProperties$annotations(KClass var0) {
   }

   public static final Collection<KFunction<?>> getMemberFunctions(KClass<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Iterable var2 = (Iterable)((KClassImpl.Data)((KClassImpl)var0).getData().invoke()).getAllNonStaticMembers();
      Collection var5 = (Collection)(new ArrayList());
      Iterator var3 = var2.iterator();

      while(var3.hasNext()) {
         Object var6 = var3.next();
         KCallableImpl var4 = (KCallableImpl)var6;
         boolean var1;
         if (isNotExtension(var4) && var4 instanceof KFunction) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            var5.add(var6);
         }
      }

      return (Collection)((List)var5);
   }

   // $FF: synthetic method
   public static void getMemberFunctions$annotations(KClass var0) {
   }

   public static final <T> Collection<KProperty1<T, ?>> getMemberProperties(KClass<T> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Iterable var2 = (Iterable)((KClassImpl.Data)((KClassImpl)var0).getData().invoke()).getAllNonStaticMembers();
      Collection var5 = (Collection)(new ArrayList());
      Iterator var4 = var2.iterator();

      while(var4.hasNext()) {
         Object var3 = var4.next();
         KCallableImpl var6 = (KCallableImpl)var3;
         boolean var1;
         if (isNotExtension(var6) && var6 instanceof KProperty1) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            var5.add(var3);
         }
      }

      return (Collection)((List)var5);
   }

   // $FF: synthetic method
   public static void getMemberProperties$annotations(KClass var0) {
   }

   public static final <T> KFunction<T> getPrimaryConstructor(KClass<T> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Iterator var1 = ((Iterable)((KClassImpl)var0).getConstructors()).iterator();

      Object var3;
      FunctionDescriptor var4;
      do {
         if (!var1.hasNext()) {
            var3 = null;
            break;
         }

         var3 = var1.next();
         KFunction var2 = (KFunction)var3;
         Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KFunctionImpl");
         var4 = ((KFunctionImpl)var2).getDescriptor();
         Intrinsics.checkNotNull(var4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ConstructorDescriptor");
      } while(!((ConstructorDescriptor)var4).isPrimary());

      return (KFunction)var3;
   }

   // $FF: synthetic method
   public static void getPrimaryConstructor$annotations(KClass var0) {
   }

   public static final Collection<KFunction<?>> getStaticFunctions(KClass<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Iterable var1 = (Iterable)((KClassImpl.Data)((KClassImpl)var0).getData().invoke()).getAllStaticMembers();
      Collection var3 = (Collection)(new ArrayList());
      Iterator var2 = var1.iterator();

      while(var2.hasNext()) {
         Object var4 = var2.next();
         if (var4 instanceof KFunction) {
            var3.add(var4);
         }
      }

      return (Collection)((List)var3);
   }

   // $FF: synthetic method
   public static void getStaticFunctions$annotations(KClass var0) {
   }

   public static final Collection<KProperty0<?>> getStaticProperties(KClass<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Iterable var2 = (Iterable)((KClassImpl.Data)((KClassImpl)var0).getData().invoke()).getAllStaticMembers();
      Collection var5 = (Collection)(new ArrayList());
      Iterator var4 = var2.iterator();

      while(var4.hasNext()) {
         Object var6 = var4.next();
         KCallableImpl var3 = (KCallableImpl)var6;
         boolean var1;
         if (isNotExtension(var3) && var3 instanceof KProperty0) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            var5.add(var6);
         }
      }

      return (Collection)((List)var5);
   }

   // $FF: synthetic method
   public static void getStaticProperties$annotations(KClass var0) {
   }

   public static final List<KClass<?>> getSuperclasses(KClass<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Iterable var3 = (Iterable)var0.getSupertypes();
      Collection var1 = (Collection)(new ArrayList());
      Iterator var2 = var3.iterator();

      while(var2.hasNext()) {
         KClassifier var4 = ((KType)var2.next()).getClassifier();
         if (var4 instanceof KClass) {
            var0 = (KClass)var4;
         } else {
            var0 = null;
         }

         if (var0 != null) {
            var1.add(var0);
         }
      }

      return (List)var1;
   }

   // $FF: synthetic method
   public static void getSuperclasses$annotations(KClass var0) {
   }

   private static final boolean isExtension(KCallableImpl<?> var0) {
      boolean var1;
      if (var0.getDescriptor().getExtensionReceiverParameter() != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static final boolean isNotExtension(KCallableImpl<?> var0) {
      return isExtension(var0) ^ true;
   }

   public static final boolean isSubclassOf(KClass<?> var0, KClass<?> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "base");
      boolean var2;
      if (!Intrinsics.areEqual((Object)var0, (Object)var1)) {
         Boolean var3 = DFS.ifAny((Collection)CollectionsKt.listOf(var0), (DFS.Neighbors)(new DFS.Neighbors((Function1)null.INSTANCE) {
            private final Function1 function;

            {
               this.function = var1;
            }

            // $FF: synthetic method
            public final Iterable getNeighbors(Object var1) {
               return (Iterable)this.function.invoke(var1);
            }
         }), (Function1)(new Function1<KClass<?>, Boolean>(var1) {
            final KClass<?> $base;

            {
               this.$base = var1;
            }

            public final Boolean invoke(KClass<?> var1) {
               return Intrinsics.areEqual((Object)var1, (Object)this.$base);
            }
         }));
         Intrinsics.checkNotNullExpressionValue(var3, "base: KClass<*>): Boolea…erclasses) { it == base }");
         if (!var3) {
            var2 = false;
            return var2;
         }
      }

      var2 = true;
      return var2;
   }

   public static final boolean isSuperclassOf(KClass<?> var0, KClass<?> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "derived");
      return isSubclassOf(var1, var0);
   }

   public static final <T> T safeCast(KClass<T> var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var0.isInstance(var1)) {
         Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type T of kotlin.reflect.full.KClasses.safeCast");
      } else {
         var1 = null;
      }

      return var1;
   }
}
