package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

public final class ProtoTypeTableUtilKt {
   public static final ProtoBuf.Type abbreviatedType(ProtoBuf.Type var0, TypeTable var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "typeTable");
      if (var0.hasAbbreviatedType()) {
         var0 = var0.getAbbreviatedType();
      } else if (var0.hasAbbreviatedTypeId()) {
         var0 = var1.get(var0.getAbbreviatedTypeId());
      } else {
         var0 = null;
      }

      return var0;
   }

   public static final ProtoBuf.Type expandedType(ProtoBuf.TypeAlias var0, TypeTable var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "typeTable");
      ProtoBuf.Type var2;
      if (var0.hasExpandedType()) {
         var2 = var0.getExpandedType();
         Intrinsics.checkNotNullExpressionValue(var2, "expandedType");
      } else {
         if (!var0.hasExpandedTypeId()) {
            throw new IllegalStateException("No expandedType in ProtoBuf.TypeAlias".toString());
         }

         var2 = var1.get(var0.getExpandedTypeId());
      }

      return var2;
   }

   public static final ProtoBuf.Type flexibleUpperBound(ProtoBuf.Type var0, TypeTable var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "typeTable");
      if (var0.hasFlexibleUpperBound()) {
         var0 = var0.getFlexibleUpperBound();
      } else if (var0.hasFlexibleUpperBoundId()) {
         var0 = var1.get(var0.getFlexibleUpperBoundId());
      } else {
         var0 = null;
      }

      return var0;
   }

   public static final boolean hasReceiver(ProtoBuf.Function var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (!var0.hasReceiverType() && !var0.hasReceiverTypeId()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static final boolean hasReceiver(ProtoBuf.Property var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (!var0.hasReceiverType() && !var0.hasReceiverTypeId()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static final ProtoBuf.Type inlineClassUnderlyingType(ProtoBuf.Class var0, TypeTable var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "typeTable");
      ProtoBuf.Type var2;
      if (var0.hasInlineClassUnderlyingType()) {
         var2 = var0.getInlineClassUnderlyingType();
      } else if (var0.hasInlineClassUnderlyingTypeId()) {
         var2 = var1.get(var0.getInlineClassUnderlyingTypeId());
      } else {
         var2 = null;
      }

      return var2;
   }

   public static final ProtoBuf.Type outerType(ProtoBuf.Type var0, TypeTable var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "typeTable");
      if (var0.hasOuterType()) {
         var0 = var0.getOuterType();
      } else if (var0.hasOuterTypeId()) {
         var0 = var1.get(var0.getOuterTypeId());
      } else {
         var0 = null;
      }

      return var0;
   }

   public static final ProtoBuf.Type receiverType(ProtoBuf.Function var0, TypeTable var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "typeTable");
      ProtoBuf.Type var2;
      if (var0.hasReceiverType()) {
         var2 = var0.getReceiverType();
      } else if (var0.hasReceiverTypeId()) {
         var2 = var1.get(var0.getReceiverTypeId());
      } else {
         var2 = null;
      }

      return var2;
   }

   public static final ProtoBuf.Type receiverType(ProtoBuf.Property var0, TypeTable var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "typeTable");
      ProtoBuf.Type var2;
      if (var0.hasReceiverType()) {
         var2 = var0.getReceiverType();
      } else if (var0.hasReceiverTypeId()) {
         var2 = var1.get(var0.getReceiverTypeId());
      } else {
         var2 = null;
      }

      return var2;
   }

   public static final ProtoBuf.Type returnType(ProtoBuf.Function var0, TypeTable var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "typeTable");
      ProtoBuf.Type var2;
      if (var0.hasReturnType()) {
         var2 = var0.getReturnType();
         Intrinsics.checkNotNullExpressionValue(var2, "returnType");
      } else {
         if (!var0.hasReturnTypeId()) {
            throw new IllegalStateException("No returnType in ProtoBuf.Function".toString());
         }

         var2 = var1.get(var0.getReturnTypeId());
      }

      return var2;
   }

   public static final ProtoBuf.Type returnType(ProtoBuf.Property var0, TypeTable var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "typeTable");
      ProtoBuf.Type var2;
      if (var0.hasReturnType()) {
         var2 = var0.getReturnType();
         Intrinsics.checkNotNullExpressionValue(var2, "returnType");
      } else {
         if (!var0.hasReturnTypeId()) {
            throw new IllegalStateException("No returnType in ProtoBuf.Property".toString());
         }

         var2 = var1.get(var0.getReturnTypeId());
      }

      return var2;
   }

   public static final List<ProtoBuf.Type> supertypes(ProtoBuf.Class var0, TypeTable var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "typeTable");
      List var2 = var0.getSupertypeList();
      if (!(((Collection)var2).isEmpty() ^ true)) {
         var2 = null;
      }

      List var3 = var2;
      if (var2 == null) {
         List var4 = var0.getSupertypeIdList();
         Intrinsics.checkNotNullExpressionValue(var4, "supertypeIdList");
         Iterable var6 = (Iterable)var4;
         Collection var5 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var6, 10)));
         Iterator var7 = var6.iterator();

         while(var7.hasNext()) {
            Integer var8 = (Integer)var7.next();
            Intrinsics.checkNotNullExpressionValue(var8, "it");
            var5.add(var1.get(var8));
         }

         var3 = (List)var5;
      }

      return var3;
   }

   public static final ProtoBuf.Type type(ProtoBuf.Type.Argument var0, TypeTable var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "typeTable");
      ProtoBuf.Type var2;
      if (var0.hasType()) {
         var2 = var0.getType();
      } else if (var0.hasTypeId()) {
         var2 = var1.get(var0.getTypeId());
      } else {
         var2 = null;
      }

      return var2;
   }

   public static final ProtoBuf.Type type(ProtoBuf.ValueParameter var0, TypeTable var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "typeTable");
      ProtoBuf.Type var2;
      if (var0.hasType()) {
         var2 = var0.getType();
         Intrinsics.checkNotNullExpressionValue(var2, "type");
      } else {
         if (!var0.hasTypeId()) {
            throw new IllegalStateException("No type in ProtoBuf.ValueParameter".toString());
         }

         var2 = var1.get(var0.getTypeId());
      }

      return var2;
   }

   public static final ProtoBuf.Type underlyingType(ProtoBuf.TypeAlias var0, TypeTable var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "typeTable");
      ProtoBuf.Type var2;
      if (var0.hasUnderlyingType()) {
         var2 = var0.getUnderlyingType();
         Intrinsics.checkNotNullExpressionValue(var2, "underlyingType");
      } else {
         if (!var0.hasUnderlyingTypeId()) {
            throw new IllegalStateException("No underlyingType in ProtoBuf.TypeAlias".toString());
         }

         var2 = var1.get(var0.getUnderlyingTypeId());
      }

      return var2;
   }

   public static final List<ProtoBuf.Type> upperBounds(ProtoBuf.TypeParameter var0, TypeTable var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "typeTable");
      List var2 = var0.getUpperBoundList();
      if (!(((Collection)var2).isEmpty() ^ true)) {
         var2 = null;
      }

      List var3 = var2;
      if (var2 == null) {
         List var4 = var0.getUpperBoundIdList();
         Intrinsics.checkNotNullExpressionValue(var4, "upperBoundIdList");
         Iterable var6 = (Iterable)var4;
         Collection var5 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var6, 10)));
         Iterator var7 = var6.iterator();

         while(var7.hasNext()) {
            Integer var8 = (Integer)var7.next();
            Intrinsics.checkNotNullExpressionValue(var8, "it");
            var5.add(var1.get(var8));
         }

         var3 = (List)var5;
      }

      return var3;
   }

   public static final ProtoBuf.Type varargElementType(ProtoBuf.ValueParameter var0, TypeTable var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "typeTable");
      ProtoBuf.Type var2;
      if (var0.hasVarargElementType()) {
         var2 = var0.getVarargElementType();
      } else if (var0.hasVarargElementTypeId()) {
         var2 = var1.get(var0.getVarargElementTypeId());
      } else {
         var2 = null;
      }

      return var2;
   }
}
