package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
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

public class MutableClassDescriptor extends ClassDescriptorBase {
   static final boolean $assertionsDisabled = false;
   private final boolean isInner;
   private final ClassKind kind;
   private Modality modality;
   private final StorageManager storageManager;
   private final Collection<KotlinType> supertypes;
   private TypeConstructor typeConstructor;
   private List<TypeParameterDescriptor> typeParameters;
   private DescriptorVisibility visibility;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      switch (var0) {
         case 5:
         case 7:
         case 8:
         case 10:
         case 11:
         case 13:
         case 15:
         case 17:
         case 18:
         case 19:
            var2 = "@NotNull method %s.%s must not return null";
            break;
         case 6:
         case 9:
         case 12:
         case 14:
         case 16:
         default:
            var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      }

      byte var1;
      switch (var0) {
         case 5:
         case 7:
         case 8:
         case 10:
         case 11:
         case 13:
         case 15:
         case 17:
         case 18:
         case 19:
            var1 = 2;
            break;
         case 6:
         case 9:
         case 12:
         case 14:
         case 16:
         default:
            var1 = 3;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
            var3[0] = "kind";
            break;
         case 2:
            var3[0] = "name";
            break;
         case 3:
            var3[0] = "source";
            break;
         case 4:
            var3[0] = "storageManager";
            break;
         case 5:
         case 7:
         case 8:
         case 10:
         case 11:
         case 13:
         case 15:
         case 17:
         case 18:
         case 19:
            var3[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
            break;
         case 6:
            var3[0] = "modality";
            break;
         case 9:
            var3[0] = "visibility";
            break;
         case 12:
            var3[0] = "supertype";
            break;
         case 14:
            var3[0] = "typeParameters";
            break;
         case 16:
            var3[0] = "kotlinTypeRefiner";
            break;
         default:
            var3[0] = "containingDeclaration";
      }

      switch (var0) {
         case 5:
            var3[1] = "getAnnotations";
            break;
         case 6:
         case 9:
         case 12:
         case 14:
         case 16:
         default:
            var3[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
            break;
         case 7:
            var3[1] = "getModality";
            break;
         case 8:
            var3[1] = "getKind";
            break;
         case 10:
            var3[1] = "getVisibility";
            break;
         case 11:
            var3[1] = "getTypeConstructor";
            break;
         case 13:
            var3[1] = "getConstructors";
            break;
         case 15:
            var3[1] = "getDeclaredTypeParameters";
            break;
         case 17:
            var3[1] = "getUnsubstitutedMemberScope";
            break;
         case 18:
            var3[1] = "getStaticScope";
            break;
         case 19:
            var3[1] = "getSealedSubclasses";
      }

      switch (var0) {
         case 5:
         case 7:
         case 8:
         case 10:
         case 11:
         case 13:
         case 15:
         case 17:
         case 18:
         case 19:
            break;
         case 6:
            var3[2] = "setModality";
            break;
         case 9:
            var3[2] = "setVisibility";
            break;
         case 12:
            var3[2] = "addSupertype";
            break;
         case 14:
            var3[2] = "setTypeParameterDescriptors";
            break;
         case 16:
            var3[2] = "getUnsubstitutedMemberScope";
            break;
         default:
            var3[2] = "<init>";
      }

      var2 = String.format(var2, var3);
      Object var4;
      switch (var0) {
         case 5:
         case 7:
         case 8:
         case 10:
         case 11:
         case 13:
         case 15:
         case 17:
         case 18:
         case 19:
            var4 = new IllegalStateException(var2);
            break;
         case 6:
         case 9:
         case 12:
         case 14:
         case 16:
         default:
            var4 = new IllegalArgumentException(var2);
      }

      throw var4;
   }

   public MutableClassDescriptor(DeclarationDescriptor var1, ClassKind var2, boolean var3, boolean var4, Name var5, SourceElement var6, StorageManager var7) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      if (var5 == null) {
         $$$reportNull$$$0(2);
      }

      if (var6 == null) {
         $$$reportNull$$$0(3);
      }

      if (var7 == null) {
         $$$reportNull$$$0(4);
      }

      super(var7, var1, var5, var6, var4);
      this.supertypes = new ArrayList();
      this.storageManager = var7;
      this.kind = var2;
      this.isInner = var3;
   }

   public void createTypeConstructor() {
      this.typeConstructor = new ClassTypeConstructorImpl(this, this.typeParameters, this.supertypes, this.storageManager);
      Iterator var1 = this.getConstructors().iterator();

      while(var1.hasNext()) {
         ((ClassConstructorDescriptorImpl)((ClassConstructorDescriptor)var1.next())).setReturnType(this.getDefaultType());
      }

   }

   public Annotations getAnnotations() {
      Annotations var1 = Annotations.Companion.getEMPTY();
      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      return var1;
   }

   public ClassDescriptor getCompanionObjectDescriptor() {
      return null;
   }

   public Set<ClassConstructorDescriptor> getConstructors() {
      Set var1 = Collections.emptySet();
      if (var1 == null) {
         $$$reportNull$$$0(13);
      }

      return var1;
   }

   public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
      List var1 = this.typeParameters;
      if (var1 == null) {
         $$$reportNull$$$0(15);
      }

      return var1;
   }

   public ClassKind getKind() {
      ClassKind var1 = this.kind;
      if (var1 == null) {
         $$$reportNull$$$0(8);
      }

      return var1;
   }

   public Modality getModality() {
      Modality var1 = this.modality;
      if (var1 == null) {
         $$$reportNull$$$0(7);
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
         $$$reportNull$$$0(18);
      }

      return var1;
   }

   public TypeConstructor getTypeConstructor() {
      TypeConstructor var1 = this.typeConstructor;
      if (var1 == null) {
         $$$reportNull$$$0(11);
      }

      return var1;
   }

   public MemberScope getUnsubstitutedMemberScope(KotlinTypeRefiner var1) {
      if (var1 == null) {
         $$$reportNull$$$0(16);
      }

      MemberScope.Empty var2 = MemberScope.Empty.INSTANCE;
      if (var2 == null) {
         $$$reportNull$$$0(17);
      }

      return var2;
   }

   public ClassConstructorDescriptor getUnsubstitutedPrimaryConstructor() {
      return null;
   }

   public ValueClassRepresentation<SimpleType> getValueClassRepresentation() {
      return null;
   }

   public DescriptorVisibility getVisibility() {
      DescriptorVisibility var1 = this.visibility;
      if (var1 == null) {
         $$$reportNull$$$0(10);
      }

      return var1;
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
      return this.isInner;
   }

   public boolean isValue() {
      return false;
   }

   public void setModality(Modality var1) {
      if (var1 == null) {
         $$$reportNull$$$0(6);
      }

      this.modality = var1;
   }

   public void setTypeParameterDescriptors(List<TypeParameterDescriptor> var1) {
      if (var1 == null) {
         $$$reportNull$$$0(14);
      }

      if (this.typeParameters == null) {
         this.typeParameters = new ArrayList(var1);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Type parameters are already set for ");
         var2.append(this.getName());
         throw new IllegalStateException(var2.toString());
      }
   }

   public void setVisibility(DescriptorVisibility var1) {
      if (var1 == null) {
         $$$reportNull$$$0(9);
      }

      this.visibility = var1;
   }

   public String toString() {
      return DeclarationDescriptorImpl.toString(this);
   }
}
