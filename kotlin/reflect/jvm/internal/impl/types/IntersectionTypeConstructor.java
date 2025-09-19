package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.model.IntersectionTypeConstructorMarker;

public final class IntersectionTypeConstructor implements TypeConstructor, IntersectionTypeConstructorMarker {
   private KotlinType alternative;
   private final int hashCode;
   private final LinkedHashSet<KotlinType> intersectedTypes;

   public IntersectionTypeConstructor(Collection<? extends KotlinType> var1) {
      Intrinsics.checkNotNullParameter(var1, "typesToIntersect");
      super();
      var1.isEmpty();
      LinkedHashSet var2 = new LinkedHashSet(var1);
      this.intersectedTypes = var2;
      this.hashCode = var2.hashCode();
   }

   private IntersectionTypeConstructor(Collection<? extends KotlinType> var1, KotlinType var2) {
      this(var1);
      this.alternative = var2;
   }

   // $FF: synthetic method
   public static String makeDebugNameForIntersectionType$default(IntersectionTypeConstructor var0, Function1 var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = (Function1)null.INSTANCE;
      }

      return var0.makeDebugNameForIntersectionType(var1);
   }

   public final MemberScope createScopeForKotlinType() {
      return TypeIntersectionScope.Companion.create("member scope for intersection type", (Collection)this.intersectedTypes);
   }

   public final SimpleType createType() {
      return KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(TypeAttributes.Companion.getEmpty(), (TypeConstructor)this, CollectionsKt.emptyList(), false, this.createScopeForKotlinType(), (Function1)(new Function1<KotlinTypeRefiner, SimpleType>(this) {
         final IntersectionTypeConstructor this$0;

         {
            this.this$0 = var1;
         }

         public final SimpleType invoke(KotlinTypeRefiner var1) {
            Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
            return this.this$0.refine(var1).createType();
         }
      }));
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return !(var1 instanceof IntersectionTypeConstructor) ? false : Intrinsics.areEqual(this.intersectedTypes, ((IntersectionTypeConstructor)var1).intersectedTypes);
      }
   }

   public final KotlinType getAlternativeType() {
      return this.alternative;
   }

   public KotlinBuiltIns getBuiltIns() {
      KotlinBuiltIns var1 = ((KotlinType)this.intersectedTypes.iterator().next()).getConstructor().getBuiltIns();
      Intrinsics.checkNotNullExpressionValue(var1, "intersectedTypes.iterato…xt().constructor.builtIns");
      return var1;
   }

   public ClassifierDescriptor getDeclarationDescriptor() {
      return null;
   }

   public List<TypeParameterDescriptor> getParameters() {
      return CollectionsKt.emptyList();
   }

   public Collection<KotlinType> getSupertypes() {
      return (Collection)this.intersectedTypes;
   }

   public int hashCode() {
      return this.hashCode;
   }

   public boolean isDenotable() {
      return false;
   }

   public final String makeDebugNameForIntersectionType(Function1<? super KotlinType, ? extends Object> var1) {
      Intrinsics.checkNotNullParameter(var1, "getProperTypeRelatedToStringify");
      return CollectionsKt.joinToString$default((Iterable)CollectionsKt.sortedWith((Iterable)this.intersectedTypes, (Comparator)(new Comparator(var1) {
         final Function1 $getProperTypeRelatedToStringify$inlined;

         public {
            this.$getProperTypeRelatedToStringify$inlined = var1;
         }

         public final int compare(T var1, T var2) {
            KotlinType var4 = (KotlinType)var1;
            Function1 var3 = this.$getProperTypeRelatedToStringify$inlined;
            Intrinsics.checkNotNullExpressionValue(var4, "it");
            Comparable var5 = (Comparable)var3.invoke(var4).toString();
            KotlinType var6 = (KotlinType)var2;
            var3 = this.$getProperTypeRelatedToStringify$inlined;
            Intrinsics.checkNotNullExpressionValue(var6, "it");
            return ComparisonsKt.compareValues(var5, (Comparable)var3.invoke(var6).toString());
         }
      })), (CharSequence)" & ", (CharSequence)"{", (CharSequence)"}", 0, (CharSequence)null, (Function1)(new Function1<KotlinType, CharSequence>(var1) {
         final Function1<KotlinType, Object> $getProperTypeRelatedToStringify;

         {
            this.$getProperTypeRelatedToStringify = var1;
         }

         public final CharSequence invoke(KotlinType var1) {
            Function1 var2 = this.$getProperTypeRelatedToStringify;
            Intrinsics.checkNotNullExpressionValue(var1, "it");
            return (CharSequence)var2.invoke(var1).toString();
         }
      }), 24, (Object)null);
   }

   public IntersectionTypeConstructor refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      Iterable var4 = (Iterable)this.getSupertypes();
      Collection var3 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10)));
      Iterator var8 = var4.iterator();

      boolean var2;
      for(var2 = false; var8.hasNext(); var2 = true) {
         var3.add(((KotlinType)var8.next()).refine(var1));
      }

      List var5 = (List)var3;
      var4 = null;
      KotlinType var7 = null;
      IntersectionTypeConstructor var6;
      if (!var2) {
         var6 = var4;
      } else {
         KotlinType var10 = this.getAlternativeType();
         if (var10 != null) {
            var7 = var10.refine(var1);
         }

         var6 = (new IntersectionTypeConstructor((Collection)var5)).setAlternative(var7);
      }

      IntersectionTypeConstructor var9 = var6;
      if (var6 == null) {
         var9 = this;
      }

      return var9;
   }

   public final IntersectionTypeConstructor setAlternative(KotlinType var1) {
      return new IntersectionTypeConstructor((Collection)this.intersectedTypes, var1);
   }

   public String toString() {
      return makeDebugNameForIntersectionType$default(this, (Function1)null, 1, (Object)null);
   }
}
