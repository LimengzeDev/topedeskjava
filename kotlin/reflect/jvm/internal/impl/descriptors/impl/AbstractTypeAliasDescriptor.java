package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public abstract class AbstractTypeAliasDescriptor extends DeclarationDescriptorNonRootImpl implements TypeAliasDescriptor {
   private List<? extends TypeParameterDescriptor> declaredTypeParametersImpl;
   private final <undefinedtype> typeConstructor;
   private final DescriptorVisibility visibilityImpl;

   public AbstractTypeAliasDescriptor(DeclarationDescriptor var1, Annotations var2, Name var3, SourceElement var4, DescriptorVisibility var5) {
      Intrinsics.checkNotNullParameter(var1, "containingDeclaration");
      Intrinsics.checkNotNullParameter(var2, "annotations");
      Intrinsics.checkNotNullParameter(var3, "name");
      Intrinsics.checkNotNullParameter(var4, "sourceElement");
      Intrinsics.checkNotNullParameter(var5, "visibilityImpl");
      super(var1, var2, var3, var4);
      this.visibilityImpl = var5;
      this.typeConstructor = new TypeConstructor(this) {
         final AbstractTypeAliasDescriptor this$0;

         {
            this.this$0 = var1;
         }

         public KotlinBuiltIns getBuiltIns() {
            return DescriptorUtilsKt.getBuiltIns((DeclarationDescriptor)this.getDeclarationDescriptor());
         }

         public TypeAliasDescriptor getDeclarationDescriptor() {
            return (TypeAliasDescriptor)this.this$0;
         }

         public List<TypeParameterDescriptor> getParameters() {
            return this.this$0.getTypeConstructorTypeParameters();
         }

         public Collection<KotlinType> getSupertypes() {
            Collection var1 = this.getDeclarationDescriptor().getUnderlyingType().getConstructor().getSupertypes();
            Intrinsics.checkNotNullExpressionValue(var1, "declarationDescriptor.un…pe.constructor.supertypes");
            return var1;
         }

         public boolean isDenotable() {
            return true;
         }

         public TypeConstructor refine(KotlinTypeRefiner var1) {
            Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
            return (TypeConstructor)this;
         }

         public String toString() {
            StringBuilder var1 = new StringBuilder();
            var1.append("[typealias ");
            var1.append(this.getDeclarationDescriptor().getName().asString());
            var1.append(']');
            return var1.toString();
         }
      };
   }

   public <R, D> R accept(DeclarationDescriptorVisitor<R, D> var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "visitor");
      return var1.visitTypeAliasDescriptor((TypeAliasDescriptor)this, var2);
   }

   protected final SimpleType computeDefaultType() {
      ClassifierDescriptor var3;
      MemberScope var4;
      label11: {
         var3 = (ClassifierDescriptor)this;
         ClassDescriptor var1 = this.getClassDescriptor();
         if (var1 != null) {
            MemberScope var2 = var1.getUnsubstitutedMemberScope();
            var4 = var2;
            if (var2 != null) {
               break label11;
            }
         }

         var4 = (MemberScope)MemberScope.Empty.INSTANCE;
      }

      SimpleType var5 = TypeUtils.makeUnsubstitutedType(var3, var4, (Function1)(new Function1<KotlinTypeRefiner, SimpleType>(this) {
         final AbstractTypeAliasDescriptor this$0;

         {
            this.this$0 = var1;
         }

         public final SimpleType invoke(KotlinTypeRefiner var1) {
            ClassifierDescriptor var2 = var1.refineDescriptor((DeclarationDescriptor)this.this$0);
            SimpleType var3;
            if (var2 != null) {
               var3 = var2.getDefaultType();
            } else {
               var3 = null;
            }

            return var3;
         }
      }));
      Intrinsics.checkNotNullExpressionValue(var5, "@OptIn(TypeRefinement::c…s)?.defaultType\n        }");
      return var5;
   }

   public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
      List var2 = this.declaredTypeParametersImpl;
      List var1 = var2;
      if (var2 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("declaredTypeParametersImpl");
         var1 = null;
      }

      return var1;
   }

   public Modality getModality() {
      return Modality.FINAL;
   }

   public TypeAliasDescriptor getOriginal() {
      DeclarationDescriptorWithSource var1 = super.getOriginal();
      Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeAliasDescriptor");
      return (TypeAliasDescriptor)var1;
   }

   protected abstract StorageManager getStorageManager();

   public final Collection<TypeAliasConstructorDescriptor> getTypeAliasConstructors() {
      ClassDescriptor var1 = this.getClassDescriptor();
      if (var1 == null) {
         return (Collection)CollectionsKt.emptyList();
      } else {
         Collection var7 = var1.getConstructors();
         Intrinsics.checkNotNullExpressionValue(var7, "classDescriptor.constructors");
         Iterable var2 = (Iterable)var7;
         var7 = (Collection)(new ArrayList());
         Iterator var8 = var2.iterator();

         while(var8.hasNext()) {
            ClassConstructorDescriptor var3 = (ClassConstructorDescriptor)var8.next();
            TypeAliasConstructorDescriptorImpl.Companion var4 = TypeAliasConstructorDescriptorImpl.Companion;
            StorageManager var6 = this.getStorageManager();
            TypeAliasDescriptor var5 = (TypeAliasDescriptor)this;
            Intrinsics.checkNotNullExpressionValue(var3, "it");
            TypeAliasConstructorDescriptor var9 = var4.createIfAvailable(var6, var5, var3);
            if (var9 != null) {
               var7.add(var9);
            }
         }

         return (Collection)((List)var7);
      }
   }

   public TypeConstructor getTypeConstructor() {
      return (TypeConstructor)this.typeConstructor;
   }

   protected abstract List<TypeParameterDescriptor> getTypeConstructorTypeParameters();

   public DescriptorVisibility getVisibility() {
      return this.visibilityImpl;
   }

   public final void initialize(List<? extends TypeParameterDescriptor> var1) {
      Intrinsics.checkNotNullParameter(var1, "declaredTypeParameters");
      this.declaredTypeParametersImpl = var1;
   }

   public boolean isActual() {
      return false;
   }

   public boolean isExpect() {
      return false;
   }

   public boolean isExternal() {
      return false;
   }

   public boolean isInner() {
      return TypeUtils.contains((KotlinType)this.getUnderlyingType(), (Function1)(new Function1<UnwrappedType, Boolean>(this) {
         final AbstractTypeAliasDescriptor this$0;

         {
            this.this$0 = var1;
         }

         public final Boolean invoke(UnwrappedType var1) {
            Intrinsics.checkNotNullExpressionValue(var1, "type");
            boolean var4 = KotlinTypeKt.isError((KotlinType)var1);
            boolean var3 = true;
            if (!var4) {
               AbstractTypeAliasDescriptor var5 = this.this$0;
               ClassifierDescriptor var6 = var1.getConstructor().getDeclarationDescriptor();
               boolean var2;
               if (var6 instanceof TypeParameterDescriptor && !Intrinsics.areEqual(((TypeParameterDescriptor)var6).getContainingDeclaration(), var5)) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               if (var2) {
                  return var3;
               }
            }

            var3 = false;
            return var3;
         }
      }));
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("typealias ");
      var1.append(this.getName().asString());
      return var1.toString();
   }
}
