package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function10;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function12;
import kotlin.jvm.functions.Function13;
import kotlin.jvm.functions.Function14;
import kotlin.jvm.functions.Function15;
import kotlin.jvm.functions.Function16;
import kotlin.jvm.functions.Function17;
import kotlin.jvm.functions.Function18;
import kotlin.jvm.functions.Function19;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function20;
import kotlin.jvm.functions.Function21;
import kotlin.jvm.functions.Function22;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

public final class ReflectClassUtilKt {
   private static final Map<Class<? extends Function<?>>, Integer> FUNCTION_CLASSES;
   private static final List<KClass<? extends Object>> PRIMITIVE_CLASSES;
   private static final Map<Class<? extends Object>, Class<? extends Object>> PRIMITIVE_TO_WRAPPER;
   private static final Map<Class<? extends Object>, Class<? extends Object>> WRAPPER_TO_PRIMITIVE;

   static {
      KClass var1 = Reflection.getOrCreateKotlinClass(Boolean.TYPE);
      int var0 = 0;
      List var4 = CollectionsKt.listOf(new KClass[]{var1, Reflection.getOrCreateKotlinClass(Byte.TYPE), Reflection.getOrCreateKotlinClass(Character.TYPE), Reflection.getOrCreateKotlinClass(Double.TYPE), Reflection.getOrCreateKotlinClass(Float.TYPE), Reflection.getOrCreateKotlinClass(Integer.TYPE), Reflection.getOrCreateKotlinClass(Long.TYPE), Reflection.getOrCreateKotlinClass(Short.TYPE)});
      PRIMITIVE_CLASSES = var4;
      Iterable var2 = (Iterable)var4;
      Collection var5 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
      Iterator var6 = var2.iterator();

      KClass var3;
      while(var6.hasNext()) {
         var3 = (KClass)var6.next();
         var5.add(TuplesKt.to(JvmClassMappingKt.getJavaObjectType(var3), JvmClassMappingKt.getJavaPrimitiveType(var3)));
      }

      WRAPPER_TO_PRIMITIVE = MapsKt.toMap((Iterable)((List)var5));
      var2 = (Iterable)PRIMITIVE_CLASSES;
      var5 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
      var6 = var2.iterator();

      while(var6.hasNext()) {
         var3 = (KClass)var6.next();
         var5.add(TuplesKt.to(JvmClassMappingKt.getJavaPrimitiveType(var3), JvmClassMappingKt.getJavaObjectType(var3)));
      }

      PRIMITIVE_TO_WRAPPER = MapsKt.toMap((Iterable)((List)var5));
      var2 = (Iterable)CollectionsKt.listOf(new Class[]{Function0.class, Function1.class, Function2.class, Function3.class, Function4.class, Function5.class, Function6.class, Function7.class, Function8.class, Function9.class, Function10.class, Function11.class, Function12.class, Function13.class, Function14.class, Function15.class, Function16.class, Function17.class, Function18.class, Function19.class, Function20.class, Function21.class, Function22.class});
      var5 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));

      for(var6 = var2.iterator(); var6.hasNext(); ++var0) {
         Object var7 = var6.next();
         if (var0 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         var5.add(TuplesKt.to((Class)var7, var0));
      }

      FUNCTION_CLASSES = MapsKt.toMap((Iterable)((List)var5));
   }

   public static final ClassId getClassId(Class<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      StringBuilder var2;
      if (!var0.isPrimitive()) {
         if (var0.isArray()) {
            var2 = new StringBuilder();
            var2.append("Can't compute ClassId for array type: ");
            var2.append(var0);
            throw new IllegalArgumentException(var2.toString());
         } else {
            ClassId var6;
            if (var0.getEnclosingMethod() == null && var0.getEnclosingConstructor() == null) {
               String var5 = var0.getSimpleName();
               Intrinsics.checkNotNullExpressionValue(var5, "simpleName");
               boolean var1;
               if (((CharSequence)var5).length() == 0) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               if (!var1) {
                  label28: {
                     Class var7 = var0.getDeclaringClass();
                     if (var7 != null) {
                        var6 = getClassId(var7);
                        if (var6 != null) {
                           ClassId var3 = var6.createNestedClassId(Name.identifier(var0.getSimpleName()));
                           var6 = var3;
                           if (var3 != null) {
                              break label28;
                           }
                        }
                     }

                     var6 = ClassId.topLevel(new FqName(var0.getName()));
                  }

                  Intrinsics.checkNotNullExpressionValue(var6, "declaringClass?.classId?…Id.topLevel(FqName(name))");
                  return var6;
               }
            }

            FqName var4 = new FqName(var0.getName());
            var6 = new ClassId(var4.parent(), FqName.topLevel(var4.shortName()), true);
            return var6;
         }
      } else {
         var2 = new StringBuilder();
         var2.append("Can't compute ClassId for primitive type: ");
         var2.append(var0);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public static final String getDesc(Class<?> var0) {
      StringBuilder var3;
      label57: {
         Intrinsics.checkNotNullParameter(var0, "<this>");
         String var2;
         if (var0.isPrimitive()) {
            String var1 = var0.getName();
            if (var1 == null) {
               break label57;
            }

            switch (var1.hashCode()) {
               case -1325958191:
                  if (!var1.equals("double")) {
                     break label57;
                  }

                  var2 = "D";
                  break;
               case 104431:
                  if (!var1.equals("int")) {
                     break label57;
                  }

                  var2 = "I";
                  break;
               case 3039496:
                  if (!var1.equals("byte")) {
                     break label57;
                  }

                  var2 = "B";
                  break;
               case 3052374:
                  if (!var1.equals("char")) {
                     break label57;
                  }

                  var2 = "C";
                  break;
               case 3327612:
                  if (!var1.equals("long")) {
                     break label57;
                  }

                  var2 = "J";
                  break;
               case 3625364:
                  if (!var1.equals("void")) {
                     break label57;
                  }

                  var2 = "V";
                  break;
               case 64711720:
                  if (!var1.equals("boolean")) {
                     break label57;
                  }

                  var2 = "Z";
                  break;
               case 97526364:
                  if (!var1.equals("float")) {
                     break label57;
                  }

                  var2 = "F";
                  break;
               case 109413500:
                  if (var1.equals("short")) {
                     var2 = "S";
                     break;
                  }
               default:
                  break label57;
            }
         } else if (var0.isArray()) {
            var2 = var0.getName();
            Intrinsics.checkNotNullExpressionValue(var2, "name");
            var2 = StringsKt.replace$default(var2, '.', '/', false, 4, (Object)null);
         } else {
            var3 = new StringBuilder();
            var3.append('L');
            var2 = var0.getName();
            Intrinsics.checkNotNullExpressionValue(var2, "name");
            var3.append(StringsKt.replace$default(var2, '.', '/', false, 4, (Object)null));
            var3.append(';');
            var2 = var3.toString();
         }

         return var2;
      }

      var3 = new StringBuilder();
      var3.append("Unsupported primitive type: ");
      var3.append(var0);
      throw new IllegalArgumentException(var3.toString());
   }

   public static final Integer getFunctionClassArity(Class<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return (Integer)FUNCTION_CLASSES.get(var0);
   }

   public static final List<Type> getParameterizedTypeArguments(Type var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (!(var0 instanceof ParameterizedType)) {
         return CollectionsKt.emptyList();
      } else {
         ParameterizedType var1 = (ParameterizedType)var0;
         if (var1.getOwnerType() == null) {
            Type[] var2 = var1.getActualTypeArguments();
            Intrinsics.checkNotNullExpressionValue(var2, "actualTypeArguments");
            return ArraysKt.toList((Object[])var2);
         } else {
            return SequencesKt.toList(SequencesKt.flatMap(SequencesKt.generateSequence(var0, (Function1)null.INSTANCE), (Function1)null.INSTANCE));
         }
      }
   }

   public static final Class<?> getPrimitiveByWrapper(Class<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return (Class)WRAPPER_TO_PRIMITIVE.get(var0);
   }

   public static final ClassLoader getSafeClassLoader(Class<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ClassLoader var1 = var0.getClassLoader();
      ClassLoader var2 = var1;
      if (var1 == null) {
         var2 = ClassLoader.getSystemClassLoader();
         Intrinsics.checkNotNullExpressionValue(var2, "getSystemClassLoader()");
      }

      return var2;
   }

   public static final Class<?> getWrapperByPrimitive(Class<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return (Class)PRIMITIVE_TO_WRAPPER.get(var0);
   }

   public static final boolean isEnumClassOrSpecializedEnumEntryClass(Class<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return Enum.class.isAssignableFrom(var0);
   }
}
