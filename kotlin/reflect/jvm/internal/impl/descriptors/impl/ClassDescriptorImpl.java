package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.ClassTypeConstructorImpl;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public class ClassDescriptorImpl extends ClassDescriptorBase {
   static final boolean $assertionsDisabled = false;
   private Set<ClassConstructorDescriptor> constructors;
   private final ClassKind kind;
   private final Modality modality;
   private ClassConstructorDescriptor primaryConstructor;
   private final TypeConstructor typeConstructor;
   private MemberScope unsubstitutedMemberScope;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      switch (var0) {
         case 9:
         case 10:
         case 11:
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
            var2 = "@NotNull method %s.%s must not return null";
            break;
         case 12:
         default:
            var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      }

      byte var1;
      switch (var0) {
         case 9:
         case 10:
         case 11:
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
            var1 = 2;
            break;
         case 12:
         default:
            var1 = 3;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
            var3[0] = "name";
            break;
         case 2:
            var3[0] = "modality";
            break;
         case 3:
            var3[0] = "kind";
            break;
         case 4:
            var3[0] = "supertypes";
            break;
         case 5:
            var3[0] = "source";
            break;
         case 6:
            var3[0] = "storageManager";
            break;
         case 7:
            var3[0] = "unsubstitutedMemberScope";
            break;
         case 8:
            var3[0] = "constructors";
            break;
         case 9:
         case 10:
         case 11:
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
            var3[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
            break;
         case 12:
            var3[0] = "kotlinTypeRefiner";
            break;
         default:
            var3[0] = "containingDeclaration";
      }

      switch (var0) {
         case 9:
            var3[1] = "getAnnotations";
            break;
         case 10:
            var3[1] = "getTypeConstructor";
            break;
         case 11:
            var3[1] = "getConstructors";
            break;
         case 12:
         default:
            var3[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
            break;
         case 13:
            var3[1] = "getUnsubstitutedMemberScope";
            break;
         case 14:
            var3[1] = "getStaticScope";
            break;
         case 15:
            var3[1] = "getKind";
            break;
         case 16:
            var3[1] = "getModality";
            break;
         case 17:
            var3[1] = "getVisibility";
            break;
         case 18:
            var3[1] = "getDeclaredTypeParameters";
            break;
         case 19:
            var3[1] = "getSealedSubclasses";
      }

      switch (var0) {
         case 7:
         case 8:
            var3[2] = "initialize";
         case 9:
         case 10:
         case 11:
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
            break;
         case 12:
            var3[2] = "getUnsubstitutedMemberScope";
            break;
         default:
            var3[2] = "<init>";
      }

      var2 = String.format(var2, var3);
      Object var4;
      switch (var0) {
         case 9:
         case 10:
         case 11:
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
            var4 = new IllegalStateException(var2);
            break;
         case 12:
         default:
            var4 = new IllegalArgumentException(var2);
      }

      throw var4;
   }

   public ClassDescriptorImpl(DeclarationDescriptor var1, Name var2, Modality var3, ClassKind var4, Collection<KotlinType> var5, SourceElement var6, boolean var7, StorageManager var8) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      if (var3 == null) {
         $$$reportNull$$$0(2);
      }

      if (var4 == null) {
         $$$reportNull$$$0(3);
      }

      if (var5 == null) {
         $$$reportNull$$$0(4);
      }

      if (var6 == null) {
         $$$reportNull$$$0(5);
      }

      if (var8 == null) {
         $$$reportNull$$$0(6);
      }

      super(var8, var1, var2, var6, var7);
      this.modality = var3;
      this.kind = var4;
      this.typeConstructor = new ClassTypeConstructorImpl(this, Collections.emptyList(), var5, var8);
   }

   public Annotations getAnnotations() {
      Annotations var1 = Annotations.Companion.getEMPTY();
      if (var1 == null) {
         $$$reportNull$$$0(9);
      }

      return var1;
   }

   public ClassDescriptor getCompanionObjectDescriptor() {
      return null;
   }

   public Collection<ClassConstructorDescriptor> getConstructors() {
      Set var1 = this.constructors;
      if (var1 == null) {
         $$$reportNull$$$0(11);
      }

      return var1;
   }

   public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
      List var1 = Collections.emptyList();
      if (var1 == null) {
         $$$reportNull$$$0(18);
      }

      return var1;
   }

   public ClassKind getKind() {
      ClassKind var1 = this.kind;
      if (var1 == null) {
         $$$reportNull$$$0(15);
      }

      return var1;
   }

   public Modality getModality() {
      Modality var1 = this.modality;
      if (var1 == null) {
         $$$reportNull$$$0(16);
      }

      return var1;
   }

   public Collection<ClassDescriptor> getSealedSubclasses() {
      List var1 = Collections.emptyList();
      if (var1 == null) {
         $$$reportNull$$$0(19);
      }

      return var1;
   }

   public MemberScope getStaticScope() {
      MemberScope.Empty var1 = MemberScope.Empty.INSTANCE;
      if (var1 == null) {
         $$$reportNull$$$0(14);
      }

      return var1;
   }

   public TypeConstructor getTypeConstructor() {
      TypeConstructor var1 = this.typeConstructor;
      if (var1 == null) {
         $$$reportNull$$$0(10);
      }

      return var1;
   }

   public MemberScope getUnsubstitutedMemberScope(KotlinTypeRefiner var1) {
      if (var1 == null) {
         $$$reportNull$$$0(12);
      }

      MemberScope var2 = this.unsubstitutedMemberScope;
      if (var2 == null) {
         $$$reportNull$$$0(13);
      }

      return var2;
   }

   public ClassConstructorDescriptor getUnsubstitutedPrimaryConstructor() {
      return this.primaryConstructor;
   }

   public ValueClassRepresentation<SimpleType> getValueClassRepresentation() {
      return null;
   }

   public DescriptorVisibility getVisibility() {
      DescriptorVisibility var1 = DescriptorVisibilities.PUBLIC;
      if (var1 == null) {
         $$$reportNull$$$0(17);
      }

      return var1;
   }

   public final void initialize(MemberScope var1, Set<ClassConstructorDescriptor> var2, ClassConstructorDescriptor var3) {
      if (var1 == null) {
         $$$reportNull$$$0(7);
      }

      if (var2 == null) {
         $$$reportNull$$$0(8);
      }

      this.unsubstitutedMemberScope = var1;
      this.constructors = var2;
      this.primaryConstructor = var3;
   }

   public boolean isActual() {
      return false;
   }

   public boolean isCompanionObject() {
      return false;
   }

   public boolean isData() {
      return false;
   }

   public boolean isExpect() {
      return false;
   }

   public boolean isFun() {
      return false;
   }

   public boolean isInline() {
      return false;
   }

   public boolean isInner() {
      return false;
   }

   public boolean isValue() {
      return false;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("class ");
      var1.append(this.getName());
      return var1.toString();
   }
}
