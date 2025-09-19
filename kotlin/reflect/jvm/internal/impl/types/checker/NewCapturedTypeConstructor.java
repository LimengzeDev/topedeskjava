package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class NewCapturedTypeConstructor implements CapturedTypeConstructor {
   private final Lazy _supertypes$delegate;
   private final NewCapturedTypeConstructor original;
   private final TypeProjection projection;
   private Function0<? extends List<? extends UnwrappedType>> supertypesComputation;
   private final TypeParameterDescriptor typeParameter;

   public NewCapturedTypeConstructor(TypeProjection var1, List<? extends UnwrappedType> var2, NewCapturedTypeConstructor var3) {
      Intrinsics.checkNotNullParameter(var1, "projection");
      Intrinsics.checkNotNullParameter(var2, "supertypes");
      this(var1, (Function0)(new Function0<List<? extends UnwrappedType>>(var2) {
         final List<UnwrappedType> $supertypes;

         {
            this.$supertypes = var1;
         }

         public final List<UnwrappedType> invoke() {
            return this.$supertypes;
         }
      }), var3, (TypeParameterDescriptor)null, 8, (DefaultConstructorMarker)null);
   }

   // $FF: synthetic method
   public NewCapturedTypeConstructor(TypeProjection var1, List var2, NewCapturedTypeConstructor var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 4) != 0) {
         var3 = null;
      }

      this(var1, var2, var3);
   }

   public NewCapturedTypeConstructor(TypeProjection var1, Function0<? extends List<? extends UnwrappedType>> var2, NewCapturedTypeConstructor var3, TypeParameterDescriptor var4) {
      Intrinsics.checkNotNullParameter(var1, "projection");
      super();
      this.projection = var1;
      this.supertypesComputation = var2;
      this.original = var3;
      this.typeParameter = var4;
      this._supertypes$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0)(new Function0<List<? extends UnwrappedType>>(this) {
         final NewCapturedTypeConstructor this$0;

         {
            this.this$0 = var1;
         }

         public final List<UnwrappedType> invoke() {
            Function0 var1 = this.this$0.supertypesComputation;
            List var2;
            if (var1 != null) {
               var2 = (List)var1.invoke();
            } else {
               var2 = null;
            }

            return var2;
         }
      }));
   }

   // $FF: synthetic method
   public NewCapturedTypeConstructor(TypeProjection var1, Function0 var2, NewCapturedTypeConstructor var3, TypeParameterDescriptor var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 4) != 0) {
         var3 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = null;
      }

      this(var1, var2, var3, var4);
   }

   private final List<UnwrappedType> get_supertypes() {
      return (List)this._supertypes$delegate.getValue();
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else {
         Class var4 = this.getClass();
         Class var3;
         if (var1 != null) {
            var3 = var1.getClass();
         } else {
            var3 = null;
         }

         if (!Intrinsics.areEqual(var4, var3)) {
            return false;
         } else {
            Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedTypeConstructor");
            NewCapturedTypeConstructor var6 = (NewCapturedTypeConstructor)var1;
            NewCapturedTypeConstructor var7 = this.original;
            NewCapturedTypeConstructor var5 = var7;
            if (var7 == null) {
               var5 = this;
            }

            var7 = var6.original;
            if (var7 != null) {
               var6 = var7;
            }

            if (var5 != var6) {
               var2 = false;
            }

            return var2;
         }
      }
   }

   public KotlinBuiltIns getBuiltIns() {
      KotlinType var1 = this.getProjection().getType();
      Intrinsics.checkNotNullExpressionValue(var1, "projection.type");
      return TypeUtilsKt.getBuiltIns(var1);
   }

   public ClassifierDescriptor getDeclarationDescriptor() {
      return null;
   }

   public List<TypeParameterDescriptor> getParameters() {
      return CollectionsKt.emptyList();
   }

   public TypeProjection getProjection() {
      return this.projection;
   }

   public List<UnwrappedType> getSupertypes() {
      List var2 = this.get_supertypes();
      List var1 = var2;
      if (var2 == null) {
         var1 = CollectionsKt.emptyList();
      }

      return var1;
   }

   public int hashCode() {
      NewCapturedTypeConstructor var2 = this.original;
      int var1;
      if (var2 != null) {
         var1 = var2.hashCode();
      } else {
         var1 = super.hashCode();
      }

      return var1;
   }

   public final void initializeSupertypes(List<? extends UnwrappedType> var1) {
      Intrinsics.checkNotNullParameter(var1, "supertypes");
      this.supertypesComputation = (Function0)(new Function0<List<? extends UnwrappedType>>(var1) {
         final List<UnwrappedType> $supertypes;

         {
            this.$supertypes = var1;
         }

         public final List<UnwrappedType> invoke() {
            return this.$supertypes;
         }
      });
   }

   public boolean isDenotable() {
      return false;
   }

   public NewCapturedTypeConstructor refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      TypeProjection var4 = this.getProjection().refine(var1);
      Intrinsics.checkNotNullExpressionValue(var4, "projection.refine(kotlinTypeRefiner)");
      Function0 var5;
      if (this.supertypesComputation != null) {
         var5 = (Function0)(new Function0<List<? extends UnwrappedType>>(this, var1) {
            final KotlinTypeRefiner $kotlinTypeRefiner;
            final NewCapturedTypeConstructor this$0;

            {
               this.this$0 = var1;
               this.$kotlinTypeRefiner = var2;
            }

            public final List<UnwrappedType> invoke() {
               Iterable var3 = (Iterable)this.this$0.getSupertypes();
               KotlinTypeRefiner var1 = this.$kotlinTypeRefiner;
               Collection var2 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
               Iterator var4 = var3.iterator();

               while(var4.hasNext()) {
                  var2.add(((UnwrappedType)var4.next()).refine(var1));
               }

               return (List)var2;
            }
         });
      } else {
         var5 = null;
      }

      NewCapturedTypeConstructor var3 = this.original;
      NewCapturedTypeConstructor var2 = var3;
      if (var3 == null) {
         var2 = this;
      }

      return new NewCapturedTypeConstructor(var4, var5, var2, this.typeParameter);
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("CapturedType(");
      var1.append(this.getProjection());
      var1.append(')');
      return var1.toString();
   }
}
