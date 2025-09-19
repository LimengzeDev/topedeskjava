package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.KotlinRetention;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.KotlinTarget;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaEnumValueAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;

public final class JavaAnnotationTargetMapper {
   public static final JavaAnnotationTargetMapper INSTANCE = new JavaAnnotationTargetMapper();
   private static final Map<String, KotlinRetention> retentionNameList;
   private static final Map<String, EnumSet<KotlinTarget>> targetNameLists;

   static {
      targetNameLists = MapsKt.mapOf(new Pair[]{TuplesKt.to("PACKAGE", EnumSet.noneOf(KotlinTarget.class)), TuplesKt.to("TYPE", EnumSet.of((Enum)KotlinTarget.CLASS, (Enum)KotlinTarget.FILE)), TuplesKt.to("ANNOTATION_TYPE", EnumSet.of((Enum)KotlinTarget.ANNOTATION_CLASS)), TuplesKt.to("TYPE_PARAMETER", EnumSet.of((Enum)KotlinTarget.TYPE_PARAMETER)), TuplesKt.to("FIELD", EnumSet.of((Enum)KotlinTarget.FIELD)), TuplesKt.to("LOCAL_VARIABLE", EnumSet.of((Enum)KotlinTarget.LOCAL_VARIABLE)), TuplesKt.to("PARAMETER", EnumSet.of((Enum)KotlinTarget.VALUE_PARAMETER)), TuplesKt.to("CONSTRUCTOR", EnumSet.of((Enum)KotlinTarget.CONSTRUCTOR)), TuplesKt.to("METHOD", EnumSet.of((Enum)KotlinTarget.FUNCTION, (Enum)KotlinTarget.PROPERTY_GETTER, (Enum)KotlinTarget.PROPERTY_SETTER)), TuplesKt.to("TYPE_USE", EnumSet.of((Enum)KotlinTarget.TYPE))});
      retentionNameList = MapsKt.mapOf(new Pair[]{TuplesKt.to("RUNTIME", KotlinRetention.RUNTIME), TuplesKt.to("CLASS", KotlinRetention.BINARY), TuplesKt.to("SOURCE", KotlinRetention.SOURCE)});
   }

   private JavaAnnotationTargetMapper() {
   }

   public final ConstantValue<?> mapJavaRetentionArgument$descriptors_jvm(JavaAnnotationArgument var1) {
      boolean var2 = var1 instanceof JavaEnumValueAnnotationArgument;
      Object var4 = null;
      JavaEnumValueAnnotationArgument var5;
      if (var2) {
         var5 = (JavaEnumValueAnnotationArgument)var1;
      } else {
         var5 = null;
      }

      EnumValue var3 = (EnumValue)var4;
      if (var5 != null) {
         Map var8 = retentionNameList;
         Name var6 = var5.getEntryName();
         String var7;
         if (var6 != null) {
            var7 = var6.asString();
         } else {
            var7 = null;
         }

         KotlinRetention var9 = (KotlinRetention)var8.get(var7);
         var3 = (EnumValue)var4;
         if (var9 != null) {
            ClassId var10 = ClassId.topLevel(StandardNames.FqNames.annotationRetention);
            Intrinsics.checkNotNullExpressionValue(var10, "topLevel(StandardNames.F…ames.annotationRetention)");
            var6 = Name.identifier(var9.name());
            Intrinsics.checkNotNullExpressionValue(var6, "identifier(retention.name)");
            var3 = new EnumValue(var10, var6);
         }
      }

      return (ConstantValue)var3;
   }

   public final Set<KotlinTarget> mapJavaTargetArgumentByName(String var1) {
      EnumSet var2 = (EnumSet)targetNameLists.get(var1);
      Set var3;
      if (var2 != null) {
         var3 = (Set)var2;
      } else {
         var3 = SetsKt.emptySet();
      }

      return var3;
   }

   public final ConstantValue<?> mapJavaTargetArguments$descriptors_jvm(List<? extends JavaAnnotationArgument> var1) {
      Intrinsics.checkNotNullParameter(var1, "arguments");
      Iterable var2 = (Iterable)var1;
      Collection var5 = (Collection)(new ArrayList());
      Iterator var8 = var2.iterator();

      while(var8.hasNext()) {
         Object var3 = var8.next();
         if (var3 instanceof JavaEnumValueAnnotationArgument) {
            var5.add(var3);
         }
      }

      Iterable var6 = (Iterable)((List)var5);
      Collection var10 = (Collection)(new ArrayList());

      JavaAnnotationTargetMapper var4;
      String var11;
      for(Iterator var12 = var6.iterator(); var12.hasNext(); CollectionsKt.addAll(var10, (Iterable)var4.mapJavaTargetArgumentByName(var11))) {
         JavaEnumValueAnnotationArgument var7 = (JavaEnumValueAnnotationArgument)var12.next();
         var4 = INSTANCE;
         Name var9 = var7.getEntryName();
         if (var9 != null) {
            var11 = var9.asString();
         } else {
            var11 = null;
         }
      }

      var2 = (Iterable)((List)var10);
      var5 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
      var8 = var2.iterator();

      while(var8.hasNext()) {
         KotlinTarget var14 = (KotlinTarget)var8.next();
         ClassId var13 = ClassId.topLevel(StandardNames.FqNames.annotationTarget);
         Intrinsics.checkNotNullExpressionValue(var13, "topLevel(StandardNames.FqNames.annotationTarget)");
         Name var15 = Name.identifier(var14.name());
         Intrinsics.checkNotNullExpressionValue(var15, "identifier(kotlinTarget.name)");
         var5.add(new EnumValue(var13, var15));
      }

      return (ConstantValue)(new ArrayValue((List)var5, (Function1)null.INSTANCE));
   }
}
