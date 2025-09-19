package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public final class TypeAliasConstructorDescriptorImpl extends FunctionDescriptorImpl implements TypeAliasConstructorDescriptor {
   static final KProperty<Object>[] $$delegatedProperties = new KProperty[]{(KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(TypeAliasConstructorDescriptorImpl.class), "withDispatchReceiver", "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;")))};
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final StorageManager storageManager;
   private final TypeAliasDescriptor typeAliasDescriptor;
   private ClassConstructorDescriptor underlyingConstructorDescriptor;
   private final NullableLazyValue withDispatchReceiver$delegate;

   private TypeAliasConstructorDescriptorImpl(StorageManager var1, TypeAliasDescriptor var2, ClassConstructorDescriptor var3, TypeAliasConstructorDescriptor var4, Annotations var5, CallableMemberDescriptor.Kind var6, SourceElement var7) {
      super((DeclarationDescriptor)var2, (FunctionDescriptor)var4, var5, SpecialNames.INIT, var6, var7);
      this.storageManager = var1;
      this.typeAliasDescriptor = var2;
      this.setActual(this.getTypeAliasDescriptor().isActual());
      this.withDispatchReceiver$delegate = var1.createNullableLazyValue((Function0)(new Function0<TypeAliasConstructorDescriptorImpl>(this, var3) {
         final ClassConstructorDescriptor $underlyingConstructorDescriptor;
         final TypeAliasConstructorDescriptorImpl this$0;

         {
            this.this$0 = var1;
            this.$underlyingConstructorDescriptor = var2;
         }

         public final TypeAliasConstructorDescriptorImpl invoke() {
            StorageManager var3 = this.this$0.getStorageManager();
            TypeAliasDescriptor var7 = this.this$0.getTypeAliasDescriptor();
            ClassConstructorDescriptor var1 = this.$underlyingConstructorDescriptor;
            TypeAliasConstructorDescriptor var6 = (TypeAliasConstructorDescriptor)this.this$0;
            Annotations var5 = var1.getAnnotations();
            CallableMemberDescriptor.Kind var4 = this.$underlyingConstructorDescriptor.getKind();
            Intrinsics.checkNotNullExpressionValue(var4, "underlyingConstructorDescriptor.kind");
            SourceElement var2 = this.this$0.getTypeAliasDescriptor().getSource();
            Intrinsics.checkNotNullExpressionValue(var2, "typeAliasDescriptor.source");
            TypeAliasConstructorDescriptorImpl var11 = new TypeAliasConstructorDescriptorImpl(var3, var7, var1, var6, var5, var4, var2, (DefaultConstructorMarker)null);
            TypeAliasConstructorDescriptorImpl var10 = this.this$0;
            ClassConstructorDescriptor var12 = this.$underlyingConstructorDescriptor;
            TypeSubstitutor var9 = TypeAliasConstructorDescriptorImpl.Companion.getTypeSubstitutorForUnderlyingClass(var10.getTypeAliasDescriptor());
            ReceiverParameterDescriptor var8 = null;
            if (var9 == null) {
               return null;
            } else {
               ReceiverParameterDescriptor var15 = var12.getDispatchReceiverParameter();
               if (var15 != null) {
                  var8 = var15.substitute(var9);
               }

               List var13 = var12.getContextReceiverParameters();
               Intrinsics.checkNotNullExpressionValue(var13, "underlyingConstructorDes…contextReceiverParameters");
               Iterable var16 = (Iterable)var13;
               Collection var14 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var16, 10)));
               Iterator var17 = var16.iterator();

               while(var17.hasNext()) {
                  var14.add(((ReceiverParameterDescriptor)var17.next()).substitute(var9));
               }

               var11.initialize((ReceiverParameterDescriptor)null, var8, (List)var14, var10.getTypeAliasDescriptor().getDeclaredTypeParameters(), var10.getValueParameters(), var10.getReturnType(), Modality.FINAL, var10.getTypeAliasDescriptor().getVisibility());
               return var11;
            }
         }
      }));
      this.underlyingConstructorDescriptor = var3;
   }

   // $FF: synthetic method
   public TypeAliasConstructorDescriptorImpl(StorageManager var1, TypeAliasDescriptor var2, ClassConstructorDescriptor var3, TypeAliasConstructorDescriptor var4, Annotations var5, CallableMemberDescriptor.Kind var6, SourceElement var7, DefaultConstructorMarker var8) {
      this(var1, var2, var3, var4, var5, var6, var7);
   }

   public TypeAliasConstructorDescriptor copy(DeclarationDescriptor var1, Modality var2, DescriptorVisibility var3, CallableMemberDescriptor.Kind var4, boolean var5) {
      Intrinsics.checkNotNullParameter(var1, "newOwner");
      Intrinsics.checkNotNullParameter(var2, "modality");
      Intrinsics.checkNotNullParameter(var3, "visibility");
      Intrinsics.checkNotNullParameter(var4, "kind");
      FunctionDescriptor var6 = this.newCopyBuilder().setOwner(var1).setModality(var2).setVisibility(var3).setKind(var4).setCopyOverrides(var5).build();
      Intrinsics.checkNotNull(var6, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
      return (TypeAliasConstructorDescriptor)var6;
   }

   protected TypeAliasConstructorDescriptorImpl createSubstitutedCopy(DeclarationDescriptor var1, FunctionDescriptor var2, CallableMemberDescriptor.Kind var3, Name var4, Annotations var5, SourceElement var6) {
      Intrinsics.checkNotNullParameter(var1, "newOwner");
      Intrinsics.checkNotNullParameter(var3, "kind");
      Intrinsics.checkNotNullParameter(var5, "annotations");
      Intrinsics.checkNotNullParameter(var6, "source");
      if (var3 != CallableMemberDescriptor.Kind.DECLARATION) {
         CallableMemberDescriptor.Kind var7 = CallableMemberDescriptor.Kind.SYNTHESIZED;
      }

      return new TypeAliasConstructorDescriptorImpl(this.storageManager, this.getTypeAliasDescriptor(), this.getUnderlyingConstructorDescriptor(), (TypeAliasConstructorDescriptor)this, var5, CallableMemberDescriptor.Kind.DECLARATION, var6);
   }

   public ClassDescriptor getConstructedClass() {
      ClassDescriptor var1 = this.getUnderlyingConstructorDescriptor().getConstructedClass();
      Intrinsics.checkNotNullExpressionValue(var1, "underlyingConstructorDescriptor.constructedClass");
      return var1;
   }

   public TypeAliasDescriptor getContainingDeclaration() {
      return this.getTypeAliasDescriptor();
   }

   public TypeAliasConstructorDescriptor getOriginal() {
      FunctionDescriptor var1 = super.getOriginal();
      Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
      return (TypeAliasConstructorDescriptor)var1;
   }

   public KotlinType getReturnType() {
      KotlinType var1 = super.getReturnType();
      Intrinsics.checkNotNull(var1);
      return var1;
   }

   public final StorageManager getStorageManager() {
      return this.storageManager;
   }

   public TypeAliasDescriptor getTypeAliasDescriptor() {
      return this.typeAliasDescriptor;
   }

   public ClassConstructorDescriptor getUnderlyingConstructorDescriptor() {
      return this.underlyingConstructorDescriptor;
   }

   public boolean isPrimary() {
      return this.getUnderlyingConstructorDescriptor().isPrimary();
   }

   public TypeAliasConstructorDescriptor substitute(TypeSubstitutor var1) {
      Intrinsics.checkNotNullParameter(var1, "substitutor");
      FunctionDescriptor var3 = super.substitute(var1);
      Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl");
      TypeAliasConstructorDescriptorImpl var4 = (TypeAliasConstructorDescriptorImpl)var3;
      TypeSubstitutor var2 = TypeSubstitutor.create(var4.getReturnType());
      Intrinsics.checkNotNullExpressionValue(var2, "create(substitutedTypeAliasConstructor.returnType)");
      ClassConstructorDescriptor var5 = this.getUnderlyingConstructorDescriptor().getOriginal().substitute(var2);
      if (var5 == null) {
         return null;
      } else {
         var4.underlyingConstructorDescriptor = var5;
         return (TypeAliasConstructorDescriptor)var4;
      }
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      private final TypeSubstitutor getTypeSubstitutorForUnderlyingClass(TypeAliasDescriptor var1) {
         return var1.getClassDescriptor() == null ? null : TypeSubstitutor.create((KotlinType)var1.getExpandedType());
      }

      public final TypeAliasConstructorDescriptor createIfAvailable(StorageManager var1, TypeAliasDescriptor var2, ClassConstructorDescriptor var3) {
         Intrinsics.checkNotNullParameter(var1, "storageManager");
         Intrinsics.checkNotNullParameter(var2, "typeAliasDescriptor");
         Intrinsics.checkNotNullParameter(var3, "constructor");
         TypeSubstitutor var5 = this.getTypeSubstitutorForUnderlyingClass(var2);
         ClassDescriptor var4 = null;
         if (var5 == null) {
            return null;
         } else {
            ClassConstructorDescriptor var8 = var3.substitute(var5);
            if (var8 == null) {
               return null;
            } else {
               Annotations var9 = var3.getAnnotations();
               CallableMemberDescriptor.Kind var7 = var3.getKind();
               Intrinsics.checkNotNullExpressionValue(var7, "constructor.kind");
               SourceElement var6 = var2.getSource();
               Intrinsics.checkNotNullExpressionValue(var6, "typeAliasDescriptor.source");
               TypeAliasConstructorDescriptorImpl var15 = new TypeAliasConstructorDescriptorImpl(var1, var2, var8, (TypeAliasConstructorDescriptor)null, var9, var7, var6, (DefaultConstructorMarker)null);
               List var14 = FunctionDescriptorImpl.getSubstitutedValueParameters((FunctionDescriptor)var15, var3.getValueParameters(), var5);
               if (var14 == null) {
                  return null;
               } else {
                  SimpleType var16 = FlexibleTypesKt.lowerIfFlexible((KotlinType)var8.getReturnType().unwrap());
                  SimpleType var10 = var2.getDefaultType();
                  Intrinsics.checkNotNullExpressionValue(var10, "typeAliasDescriptor.defaultType");
                  var16 = SpecialTypesKt.withAbbreviation(var16, var10);
                  ReceiverParameterDescriptor var17 = var3.getDispatchReceiverParameter();
                  ReceiverParameterDescriptor var11 = var4;
                  if (var17 != null) {
                     var11 = DescriptorFactory.createExtensionReceiverParameterForCallable((CallableDescriptor)var15, var5.safeSubstitute(var17.getType(), Variance.INVARIANT), Annotations.Companion.getEMPTY());
                  }

                  var4 = var2.getClassDescriptor();
                  List var12;
                  if (var4 != null) {
                     var12 = var3.getContextReceiverParameters();
                     Intrinsics.checkNotNullExpressionValue(var12, "constructor.contextReceiverParameters");
                     Iterable var18 = (Iterable)var12;
                     Collection var13 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var18, 10)));
                     Iterator var19 = var18.iterator();

                     while(var19.hasNext()) {
                        var13.add(DescriptorFactory.createContextReceiverParameterForClass(var4, var5.safeSubstitute(((ReceiverParameterDescriptor)var19.next()).getType(), Variance.INVARIANT), Annotations.Companion.getEMPTY()));
                     }

                     var12 = (List)var13;
                  } else {
                     var12 = CollectionsKt.emptyList();
                  }

                  var15.initialize(var11, (ReceiverParameterDescriptor)null, var12, var2.getDeclaredTypeParameters(), var14, (KotlinType)var16, Modality.FINAL, var2.getVisibility());
                  return (TypeAliasConstructorDescriptor)var15;
               }
            }
         }
      }
   }
}
