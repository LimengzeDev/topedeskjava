package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;

public abstract class TypeConstructorSubstitution extends TypeSubstitution {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);

   @JvmStatic
   public static final TypeSubstitution create(TypeConstructor var0, List<? extends TypeProjection> var1) {
      return Companion.create(var0, var1);
   }

   @JvmStatic
   public static final TypeConstructorSubstitution createByConstructorsMap(Map<TypeConstructor, ? extends TypeProjection> var0) {
      return Companion.createByConstructorsMap(var0);
   }

   public TypeProjection get(KotlinType var1) {
      Intrinsics.checkNotNullParameter(var1, "key");
      return this.get(var1.getConstructor());
   }

   public abstract TypeProjection get(TypeConstructor var1);

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      // $FF: synthetic method
      public static TypeConstructorSubstitution createByConstructorsMap$default(Companion var0, Map var1, boolean var2, int var3, Object var4) {
         if ((var3 & 2) != 0) {
            var2 = false;
         }

         return var0.createByConstructorsMap(var1, var2);
      }

      @JvmStatic
      public final TypeSubstitution create(KotlinType var1) {
         Intrinsics.checkNotNullParameter(var1, "kotlinType");
         return this.create(var1.getConstructor(), var1.getArguments());
      }

      @JvmStatic
      public final TypeSubstitution create(TypeConstructor var1, List<? extends TypeProjection> var2) {
         Intrinsics.checkNotNullParameter(var1, "typeConstructor");
         Intrinsics.checkNotNullParameter(var2, "arguments");
         List var4 = var1.getParameters();
         Intrinsics.checkNotNullExpressionValue(var4, "typeConstructor.parameters");
         TypeParameterDescriptor var5 = (TypeParameterDescriptor)CollectionsKt.lastOrNull(var4);
         boolean var3 = true;
         if (var5 == null || !var5.isCapturedFromOuterDeclaration()) {
            var3 = false;
         }

         if (!var3) {
            return (TypeSubstitution)(new IndexedParametersSubstitution(var4, var2));
         } else {
            List var6 = var1.getParameters();
            Intrinsics.checkNotNullExpressionValue(var6, "typeConstructor.parameters");
            Iterable var8 = (Iterable)var6;
            Collection var7 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var8, 10)));
            Iterator var9 = var8.iterator();

            while(var9.hasNext()) {
               var7.add(((TypeParameterDescriptor)var9.next()).getTypeConstructor());
            }

            return (TypeSubstitution)createByConstructorsMap$default(this, MapsKt.toMap((Iterable)CollectionsKt.zip((Iterable)((List)var7), (Iterable)var2)), false, 2, (Object)null);
         }
      }

      @JvmStatic
      public final TypeConstructorSubstitution createByConstructorsMap(Map<TypeConstructor, ? extends TypeProjection> var1) {
         Intrinsics.checkNotNullParameter(var1, "map");
         return createByConstructorsMap$default(this, var1, false, 2, (Object)null);
      }

      @JvmStatic
      public final TypeConstructorSubstitution createByConstructorsMap(Map<TypeConstructor, ? extends TypeProjection> var1, boolean var2) {
         Intrinsics.checkNotNullParameter(var1, "map");
         return (TypeConstructorSubstitution)(new TypeConstructorSubstitution(var1, var2) {
            final boolean $approximateCapturedTypes;
            final Map<TypeConstructor, TypeProjection> $map;

            {
               this.$map = var1;
               this.$approximateCapturedTypes = var2;
            }

            public boolean approximateCapturedTypes() {
               return this.$approximateCapturedTypes;
            }

            public TypeProjection get(TypeConstructor var1) {
               Intrinsics.checkNotNullParameter(var1, "key");
               return (TypeProjection)this.$map.get(var1);
            }

            public boolean isEmpty() {
               return this.$map.isEmpty();
            }
         });
      }
   }
}
