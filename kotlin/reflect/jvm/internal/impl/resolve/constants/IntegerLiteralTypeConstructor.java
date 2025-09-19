package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public final class IntegerLiteralTypeConstructor implements TypeConstructor {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final ModuleDescriptor module;
   private final Set<KotlinType> possibleTypes;
   private final Lazy supertypes$delegate;
   private final SimpleType type;
   private final long value;

   private IntegerLiteralTypeConstructor(long var1, ModuleDescriptor var3, Set<? extends KotlinType> var4) {
      this.type = KotlinTypeFactory.integerLiteralType(TypeAttributes.Companion.getEmpty(), this, false);
      this.supertypes$delegate = LazyKt.lazy((Function0)(new Function0<List<SimpleType>>(this) {
         final IntegerLiteralTypeConstructor this$0;

         {
            this.this$0 = var1;
         }

         public final List<SimpleType> invoke() {
            SimpleType var1 = this.this$0.getBuiltIns().getComparable().getDefaultType();
            Intrinsics.checkNotNullExpressionValue(var1, "builtIns.comparable.defaultType");
            List var2 = CollectionsKt.mutableListOf(new SimpleType[]{TypeSubstitutionKt.replace$default(var1, CollectionsKt.listOf(new TypeProjectionImpl(Variance.IN_VARIANCE, (KotlinType)this.this$0.type)), (TypeAttributes)null, 2, (Object)null)});
            if (!this.this$0.isContainsOnlyUnsignedTypes()) {
               ((Collection)var2).add(this.this$0.getBuiltIns().getNumberType());
            }

            return var2;
         }
      }));
      this.value = var1;
      this.module = var3;
      this.possibleTypes = var4;
   }

   // $FF: synthetic method
   public IntegerLiteralTypeConstructor(long var1, ModuleDescriptor var3, Set var4, DefaultConstructorMarker var5) {
      this(var1, var3, var4);
   }

   private final List<KotlinType> getSupertypes() {
      return (List)this.supertypes$delegate.getValue();
   }

   private final boolean isContainsOnlyUnsignedTypes() {
      Iterable var3 = (Iterable)PrimitiveTypeUtilKt.getAllSignedLiteralTypes(this.module);
      boolean var1 = var3 instanceof Collection;
      boolean var2 = true;
      if (var1 && ((Collection)var3).isEmpty()) {
         var1 = var2;
      } else {
         Iterator var5 = var3.iterator();

         while(true) {
            var1 = var2;
            if (!var5.hasNext()) {
               break;
            }

            KotlinType var4 = (KotlinType)var5.next();
            if (!(this.possibleTypes.contains(var4) ^ true)) {
               var1 = false;
               break;
            }
         }
      }

      return var1;
   }

   private final String valueToString() {
      StringBuilder var1 = new StringBuilder();
      var1.append('[');
      var1.append(CollectionsKt.joinToString$default((Iterable)this.possibleTypes, (CharSequence)",", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null.INSTANCE, 30, (Object)null));
      var1.append(']');
      return var1.toString();
   }

   public KotlinBuiltIns getBuiltIns() {
      return this.module.getBuiltIns();
   }

   public ClassifierDescriptor getDeclarationDescriptor() {
      return null;
   }

   public List<TypeParameterDescriptor> getParameters() {
      return CollectionsKt.emptyList();
   }

   public final Set<KotlinType> getPossibleTypes() {
      return this.possibleTypes;
   }

   public Collection<KotlinType> getSupertypes() {
      return (Collection)this.getSupertypes();
   }

   public boolean isDenotable() {
      return false;
   }

   public TypeConstructor refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      return (TypeConstructor)this;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("IntegerLiteralType");
      var1.append(this.valueToString());
      return var1.toString();
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      private final SimpleType findCommonSuperTypeOrIntersectionType(Collection<? extends SimpleType> var1, Mode var2) {
         if (var1.isEmpty()) {
            return null;
         } else {
            Iterator var3 = ((Iterable)var1).iterator();
            if (!var3.hasNext()) {
               throw new UnsupportedOperationException("Empty collection can't be reduced.");
            } else {
               SimpleType var4;
               Object var5;
               SimpleType var6;
               for(var5 = var3.next(); var3.hasNext(); var5 = IntegerLiteralTypeConstructor.Companion.fold(var6, var4, var2)) {
                  var4 = (SimpleType)var3.next();
                  var6 = (SimpleType)var5;
               }

               return (SimpleType)var5;
            }
         }
      }

      private final SimpleType fold(IntegerLiteralTypeConstructor var1, IntegerLiteralTypeConstructor var2, Mode var3) {
         int var4 = IntegerLiteralTypeConstructor.Companion.WhenMappings.$EnumSwitchMapping$0[var3.ordinal()];
         Set var5;
         if (var4 != 1) {
            if (var4 != 2) {
               throw new NoWhenBranchMatchedException();
            }

            var5 = CollectionsKt.union((Iterable)var1.getPossibleTypes(), (Iterable)var2.getPossibleTypes());
         } else {
            var5 = CollectionsKt.intersect((Iterable)var1.getPossibleTypes(), (Iterable)var2.getPossibleTypes());
         }

         var1 = new IntegerLiteralTypeConstructor(var1.value, var1.module, var5, (DefaultConstructorMarker)null);
         return KotlinTypeFactory.integerLiteralType(TypeAttributes.Companion.getEmpty(), var1, false);
      }

      private final SimpleType fold(IntegerLiteralTypeConstructor var1, SimpleType var2) {
         if (!var1.getPossibleTypes().contains(var2)) {
            var2 = null;
         }

         return var2;
      }

      private final SimpleType fold(SimpleType var1, SimpleType var2, Mode var3) {
         Object var6 = null;
         SimpleType var5 = (SimpleType)var6;
         if (var1 != null) {
            if (var2 == null) {
               var5 = (SimpleType)var6;
            } else {
               TypeConstructor var8 = var1.getConstructor();
               TypeConstructor var7 = var2.getConstructor();
               boolean var4 = var8 instanceof IntegerLiteralTypeConstructor;
               if (var4 && var7 instanceof IntegerLiteralTypeConstructor) {
                  var5 = this.fold((IntegerLiteralTypeConstructor)var8, (IntegerLiteralTypeConstructor)var7, var3);
               } else if (var4) {
                  var5 = this.fold((IntegerLiteralTypeConstructor)var8, var2);
               } else {
                  var5 = (SimpleType)var6;
                  if (var7 instanceof IntegerLiteralTypeConstructor) {
                     var5 = this.fold((IntegerLiteralTypeConstructor)var7, var1);
                  }
               }
            }
         }

         return var5;
      }

      public final SimpleType findIntersectionType(Collection<? extends SimpleType> var1) {
         Intrinsics.checkNotNullParameter(var1, "types");
         return this.findCommonSuperTypeOrIntersectionType(var1, IntegerLiteralTypeConstructor.Companion.Mode.INTERSECTION_TYPE);
      }

      private static enum Mode {
         private static final Mode[] $VALUES = $values();
         COMMON_SUPER_TYPE,
         INTERSECTION_TYPE;

         // $FF: synthetic method
         private static final Mode[] $values() {
            return new Mode[]{COMMON_SUPER_TYPE, INTERSECTION_TYPE};
         }
      }

      // $FF: synthetic class
      public final class WhenMappings {
         public static final int[] $EnumSwitchMapping$0;

         static {
            int[] var0 = new int[IntegerLiteralTypeConstructor.Companion.Mode.values().length];
            var0[IntegerLiteralTypeConstructor.Companion.Mode.COMMON_SUPER_TYPE.ordinal()] = 1;
            var0[IntegerLiteralTypeConstructor.Companion.Mode.INTERSECTION_TYPE.ordinal()] = 2;
            $EnumSwitchMapping$0 = var0;
         }
      }
   }
}
