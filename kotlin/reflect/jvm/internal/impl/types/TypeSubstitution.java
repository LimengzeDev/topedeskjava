package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

public abstract class TypeSubstitution {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final TypeSubstitution EMPTY = (TypeSubstitution)(new TypeSubstitution() {
      public Void get(KotlinType var1) {
         Intrinsics.checkNotNullParameter(var1, "key");
         return null;
      }

      public boolean isEmpty() {
         return true;
      }

      public String toString() {
         return "Empty TypeSubstitution";
      }
   });

   public boolean approximateCapturedTypes() {
      return false;
   }

   public boolean approximateContravariantCapturedTypes() {
      return false;
   }

   public final TypeSubstitutor buildSubstitutor() {
      TypeSubstitutor var1 = TypeSubstitutor.create(this);
      Intrinsics.checkNotNullExpressionValue(var1, "create(this)");
      return var1;
   }

   public Annotations filterAnnotations(Annotations var1) {
      Intrinsics.checkNotNullParameter(var1, "annotations");
      return var1;
   }

   public abstract TypeProjection get(KotlinType var1);

   public boolean isEmpty() {
      return false;
   }

   public KotlinType prepareTopLevelType(KotlinType var1, Variance var2) {
      Intrinsics.checkNotNullParameter(var1, "topLevelType");
      Intrinsics.checkNotNullParameter(var2, "position");
      return var1;
   }

   public final TypeSubstitution replaceWithNonApproximating() {
      return (TypeSubstitution)(new TypeSubstitution(this) {
         final TypeSubstitution this$0;

         {
            this.this$0 = var1;
         }

         public boolean approximateCapturedTypes() {
            return false;
         }

         public boolean approximateContravariantCapturedTypes() {
            return false;
         }

         public Annotations filterAnnotations(Annotations var1) {
            Intrinsics.checkNotNullParameter(var1, "annotations");
            return this.this$0.filterAnnotations(var1);
         }

         public TypeProjection get(KotlinType var1) {
            Intrinsics.checkNotNullParameter(var1, "key");
            return this.this$0.get(var1);
         }

         public boolean isEmpty() {
            return this.this$0.isEmpty();
         }

         public KotlinType prepareTopLevelType(KotlinType var1, Variance var2) {
            Intrinsics.checkNotNullParameter(var1, "topLevelType");
            Intrinsics.checkNotNullParameter(var2, "position");
            return this.this$0.prepareTopLevelType(var1, var2);
         }
      });
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }
}
