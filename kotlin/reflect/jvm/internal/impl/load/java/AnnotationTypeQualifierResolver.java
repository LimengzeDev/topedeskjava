package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

public final class AnnotationTypeQualifierResolver extends AbstractAnnotationTypeQualifierResolver<AnnotationDescriptor> {
   public AnnotationTypeQualifierResolver(JavaTypeEnhancementState var1) {
      Intrinsics.checkNotNullParameter(var1, "javaTypeEnhancementState");
      super(var1);
   }

   private final List<String> toEnumNames(ConstantValue<?> var1) {
      List var4;
      if (var1 instanceof ArrayValue) {
         Iterable var2 = (Iterable)((ArrayValue)var1).getValue();
         Collection var3 = (Collection)(new ArrayList());
         Iterator var5 = var2.iterator();

         while(var5.hasNext()) {
            CollectionsKt.addAll(var3, (Iterable)this.toEnumNames((ConstantValue)var5.next()));
         }

         var4 = (List)var3;
      } else if (var1 instanceof EnumValue) {
         var4 = CollectionsKt.listOf(((EnumValue)var1).getEnumEntryName().getIdentifier());
      } else {
         var4 = CollectionsKt.emptyList();
      }

      return var4;
   }

   protected Iterable<String> enumArguments(AnnotationDescriptor var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      Map var6 = var1.getAllValueArguments();
      Collection var3 = (Collection)(new ArrayList());

      List var8;
      for(Iterator var4 = var6.entrySet().iterator(); var4.hasNext(); CollectionsKt.addAll(var3, (Iterable)var8)) {
         Map.Entry var5 = (Map.Entry)var4.next();
         Name var7 = (Name)var5.getKey();
         ConstantValue var9 = (ConstantValue)var5.getValue();
         if (var2 && !Intrinsics.areEqual(var7, JvmAnnotationNames.DEFAULT_ANNOTATION_MEMBER_NAME)) {
            var8 = CollectionsKt.emptyList();
         } else {
            var8 = this.toEnumNames(var9);
         }
      }

      return (Iterable)((List)var3);
   }

   protected FqName getFqName(AnnotationDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      return var1.getFqName();
   }

   protected Object getKey(AnnotationDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      ClassDescriptor var2 = DescriptorUtilsKt.getAnnotationClass(var1);
      Intrinsics.checkNotNull(var2);
      return var2;
   }

   protected Iterable<AnnotationDescriptor> getMetaAnnotations(AnnotationDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      ClassDescriptor var2 = DescriptorUtilsKt.getAnnotationClass(var1);
      Object var3;
      if (var2 != null) {
         var3 = var2.getAnnotations();
         if (var3 != null) {
            return (Iterable)var3;
         }
      }

      var3 = CollectionsKt.emptyList();
      return (Iterable)var3;
   }
}
