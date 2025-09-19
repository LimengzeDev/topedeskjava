package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.Collection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;

public abstract class KotlinTypeRefiner extends AbstractTypeRefiner {
   public abstract ClassDescriptor findClassAcrossModuleDependencies(ClassId var1);

   public abstract <S extends MemberScope> S getOrPutScopeForClass(ClassDescriptor var1, Function0<? extends S> var2);

   public abstract boolean isRefinementNeededForModule(ModuleDescriptor var1);

   public abstract boolean isRefinementNeededForTypeConstructor(TypeConstructor var1);

   public abstract ClassifierDescriptor refineDescriptor(DeclarationDescriptor var1);

   public abstract Collection<KotlinType> refineSupertypes(ClassDescriptor var1);

   public abstract KotlinType refineType(KotlinTypeMarker var1);

   public static final class Default extends KotlinTypeRefiner {
      public static final Default INSTANCE = new Default();

      private Default() {
      }

      public ClassDescriptor findClassAcrossModuleDependencies(ClassId var1) {
         Intrinsics.checkNotNullParameter(var1, "classId");
         return null;
      }

      public <S extends MemberScope> S getOrPutScopeForClass(ClassDescriptor var1, Function0<? extends S> var2) {
         Intrinsics.checkNotNullParameter(var1, "classDescriptor");
         Intrinsics.checkNotNullParameter(var2, "compute");
         return (MemberScope)var2.invoke();
      }

      public boolean isRefinementNeededForModule(ModuleDescriptor var1) {
         Intrinsics.checkNotNullParameter(var1, "moduleDescriptor");
         return false;
      }

      public boolean isRefinementNeededForTypeConstructor(TypeConstructor var1) {
         Intrinsics.checkNotNullParameter(var1, "typeConstructor");
         return false;
      }

      public ClassDescriptor refineDescriptor(DeclarationDescriptor var1) {
         Intrinsics.checkNotNullParameter(var1, "descriptor");
         return null;
      }

      public Collection<KotlinType> refineSupertypes(ClassDescriptor var1) {
         Intrinsics.checkNotNullParameter(var1, "classDescriptor");
         Collection var2 = var1.getTypeConstructor().getSupertypes();
         Intrinsics.checkNotNullExpressionValue(var2, "classDescriptor.typeConstructor.supertypes");
         return var2;
      }

      public KotlinType refineType(KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var1, "type");
         return (KotlinType)var1;
      }
   }
}
