package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;

public final class TypeAliasExpansion {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final List<TypeProjection> arguments;
   private final TypeAliasDescriptor descriptor;
   private final Map<TypeParameterDescriptor, TypeProjection> mapping;
   private final TypeAliasExpansion parent;

   private TypeAliasExpansion(TypeAliasExpansion var1, TypeAliasDescriptor var2, List<? extends TypeProjection> var3, Map<TypeParameterDescriptor, ? extends TypeProjection> var4) {
      this.parent = var1;
      this.descriptor = var2;
      this.arguments = var3;
      this.mapping = var4;
   }

   // $FF: synthetic method
   public TypeAliasExpansion(TypeAliasExpansion var1, TypeAliasDescriptor var2, List var3, Map var4, DefaultConstructorMarker var5) {
      this(var1, var2, var3, var4);
   }

   public final List<TypeProjection> getArguments() {
      return this.arguments;
   }

   public final TypeAliasDescriptor getDescriptor() {
      return this.descriptor;
   }

   public final TypeProjection getReplacement(TypeConstructor var1) {
      Intrinsics.checkNotNullParameter(var1, "constructor");
      ClassifierDescriptor var2 = var1.getDeclarationDescriptor();
      TypeProjection var3;
      if (var2 instanceof TypeParameterDescriptor) {
         var3 = (TypeProjection)this.mapping.get(var2);
      } else {
         var3 = null;
      }

      return var3;
   }

   public final boolean isRecursion(TypeAliasDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "descriptor");
      boolean var2 = Intrinsics.areEqual(this.descriptor, var1);
      boolean var3 = false;
      if (!var2) {
         TypeAliasExpansion var4 = this.parent;
         if (var4 != null) {
            var2 = var4.isRecursion(var1);
         } else {
            var2 = false;
         }

         if (!var2) {
            return var3;
         }
      }

      var3 = true;
      return var3;
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final TypeAliasExpansion create(TypeAliasExpansion var1, TypeAliasDescriptor var2, List<? extends TypeProjection> var3) {
         Intrinsics.checkNotNullParameter(var2, "typeAliasDescriptor");
         Intrinsics.checkNotNullParameter(var3, "arguments");
         List var4 = var2.getTypeConstructor().getParameters();
         Intrinsics.checkNotNullExpressionValue(var4, "typeAliasDescriptor.typeConstructor.parameters");
         Iterable var5 = (Iterable)var4;
         Collection var7 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var5, 10)));
         Iterator var6 = var5.iterator();

         while(var6.hasNext()) {
            var7.add(((TypeParameterDescriptor)var6.next()).getOriginal());
         }

         return new TypeAliasExpansion(var1, var2, var3, MapsKt.toMap((Iterable)CollectionsKt.zip((Iterable)((List)var7), (Iterable)var3)), (DefaultConstructorMarker)null);
      }
   }
}
