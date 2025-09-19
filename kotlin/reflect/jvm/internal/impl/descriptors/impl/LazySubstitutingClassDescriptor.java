package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.SubstitutingScope;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.ClassTypeConstructorImpl;
import kotlin.reflect.jvm.internal.impl.types.DefaultTypeAttributeTranslator;
import kotlin.reflect.jvm.internal.impl.types.DescriptorSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public class LazySubstitutingClassDescriptor extends ModuleAwareClassDescriptor {
   static final boolean $assertionsDisabled = false;
   private List<TypeParameterDescriptor> declaredTypeParameters;
   private TypeSubstitutor newSubstitutor;
   private final ModuleAwareClassDescriptor original;
   private final TypeSubstitutor originalSubstitutor;
   private TypeConstructor typeConstructor;
   private List<TypeParameterDescriptor> typeConstructorParameters;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      if (var0 != 2 && var0 != 3 && var0 != 5 && var0 != 6 && var0 != 8 && var0 != 10 && var0 != 13 && var0 != 23) {
         var2 = "@NotNull method %s.%s must not return null";
      } else {
         var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      }

      byte var1;
      if (var0 != 2 && var0 != 3 && var0 != 5 && var0 != 6 && var0 != 8 && var0 != 10 && var0 != 13 && var0 != 23) {
         var1 = 2;
      } else {
         var1 = 3;
      }

      Object[] var3;
      label122: {
         label150: {
            var3 = new Object[var1];
            if (var0 != 2) {
               label149: {
                  if (var0 == 3) {
                     break label150;
                  }

                  if (var0 != 5) {
                     if (var0 == 6) {
                        break label150;
                     }

                     if (var0 == 8) {
                        break label149;
                     }

                     if (var0 != 10) {
                        if (var0 != 13) {
                           if (var0 != 23) {
                              var3[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
                           } else {
                              var3[0] = "substitutor";
                           }
                           break label122;
                        }
                        break label150;
                     }
                  }

                  var3[0] = "typeSubstitution";
                  break label122;
               }
            }

            var3[0] = "typeArguments";
            break label122;
         }

         var3[0] = "kotlinTypeRefiner";
      }

      switch (var0) {
         case 2:
         case 3:
         case 5:
         case 6:
         case 8:
         case 10:
         case 13:
         case 23:
            var3[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
            break;
         case 4:
         case 7:
         case 9:
         case 11:
            var3[1] = "getMemberScope";
            break;
         case 12:
         case 14:
            var3[1] = "getUnsubstitutedMemberScope";
            break;
         case 15:
            var3[1] = "getStaticScope";
            break;
         case 16:
            var3[1] = "getDefaultType";
            break;
         case 17:
            var3[1] = "getContextReceivers";
            break;
         case 18:
            var3[1] = "getConstructors";
            break;
         case 19:
            var3[1] = "getAnnotations";
            break;
         case 20:
            var3[1] = "getName";
            break;
         case 21:
            var3[1] = "getOriginal";
            break;
         case 22:
            var3[1] = "getContainingDeclaration";
            break;
         case 24:
            var3[1] = "substitute";
            break;
         case 25:
            var3[1] = "getKind";
            break;
         case 26:
            var3[1] = "getModality";
            break;
         case 27:
            var3[1] = "getVisibility";
            break;
         case 28:
            var3[1] = "getUnsubstitutedInnerClassesScope";
            break;
         case 29:
            var3[1] = "getSource";
            break;
         case 30:
            var3[1] = "getDeclaredTypeParameters";
            break;
         case 31:
            var3[1] = "getSealedSubclasses";
            break;
         default:
            var3[1] = "getTypeConstructor";
      }

      if (var0 != 2 && var0 != 3 && var0 != 5 && var0 != 6 && var0 != 8 && var0 != 10) {
         if (var0 != 13) {
            if (var0 == 23) {
               var3[2] = "substitute";
            }
         } else {
            var3[2] = "getUnsubstitutedMemberScope";
         }
      } else {
         var3[2] = "getMemberScope";
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 2 && var0 != 3 && var0 != 5 && var0 != 6 && var0 != 8 && var0 != 10 && var0 != 13 && var0 != 23) {
         var4 = new IllegalStateException(var2);
      } else {
         var4 = new IllegalArgumentException(var2);
      }

      throw var4;
   }

   public LazySubstitutingClassDescriptor(ModuleAwareClassDescriptor var1, TypeSubstitutor var2) {
      this.original = var1;
      this.originalSubstitutor = var2;
   }

   private TypeSubstitutor getSubstitutor() {
      if (this.newSubstitutor == null) {
         if (this.originalSubstitutor.isEmpty()) {
            this.newSubstitutor = this.originalSubstitutor;
         } else {
            List var1 = this.original.getTypeConstructor().getParameters();
            this.typeConstructorParameters = new ArrayList(var1.size());
            this.newSubstitutor = DescriptorSubstitutor.substituteTypeParameters(var1, this.originalSubstitutor.getSubstitution(), this, this.typeConstructorParameters);
            this.declaredTypeParameters = CollectionsKt.filter(this.typeConstructorParameters, new Function1<TypeParameterDescriptor, Boolean>(this) {
               final LazySubstitutingClassDescriptor this$0;

               {
                  this.this$0 = var1;
               }

               public Boolean invoke(TypeParameterDescriptor var1) {
                  return var1.isCapturedFromOuterDeclaration() ^ true;
               }
            });
         }
      }

      return this.newSubstitutor;
   }

   private SimpleType substituteSimpleType(SimpleType var1) {
      SimpleType var2 = var1;
      if (var1 != null) {
         if (this.originalSubstitutor.isEmpty()) {
            var2 = var1;
         } else {
            var2 = (SimpleType)this.getSubstitutor().substitute(var1, Variance.INVARIANT);
         }
      }

      return var2;
   }

   public <R, D> R accept(DeclarationDescriptorVisitor<R, D> var1, D var2) {
      return var1.visitClassDescriptor(this, var2);
   }

   public Annotations getAnnotations() {
      Annotations var1 = this.original.getAnnotations();
      if (var1 == null) {
         $$$reportNull$$$0(19);
      }

      return var1;
   }

   public ClassDescriptor getCompanionObjectDescriptor() {
      return this.original.getCompanionObjectDescriptor();
   }

   public Collection<ClassConstructorDescriptor> getConstructors() {
      Collection var2 = this.original.getConstructors();
      ArrayList var1 = new ArrayList(var2.size());
      Iterator var3 = var2.iterator();

      while(var3.hasNext()) {
         ClassConstructorDescriptor var4 = (ClassConstructorDescriptor)var3.next();
         var1.add(((ClassConstructorDescriptor)var4.newCopyBuilder().setOriginal(var4.getOriginal()).setModality(var4.getModality()).setVisibility(var4.getVisibility()).setKind(var4.getKind()).setCopyOverrides(false).build()).substitute(this.getSubstitutor()));
      }

      return var1;
   }

   public DeclarationDescriptor getContainingDeclaration() {
      DeclarationDescriptor var1 = this.original.getContainingDeclaration();
      if (var1 == null) {
         $$$reportNull$$$0(22);
      }

      return var1;
   }

   public List<ReceiverParameterDescriptor> getContextReceivers() {
      List var1 = Collections.emptyList();
      if (var1 == null) {
         $$$reportNull$$$0(17);
      }

      return var1;
   }

   public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
      this.getSubstitutor();
      List var1 = this.declaredTypeParameters;
      if (var1 == null) {
         $$$reportNull$$$0(30);
      }

      return var1;
   }

   public SimpleType getDefaultType() {
      List var1 = TypeUtils.getDefaultTypeProjections(this.getTypeConstructor().getParameters());
      SimpleType var2 = KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(DefaultTypeAttributeTranslator.INSTANCE.toAttributes(this.getAnnotations(), (TypeConstructor)null, (DeclarationDescriptor)null), this.getTypeConstructor(), var1, false, this.getUnsubstitutedMemberScope());
      if (var2 == null) {
         $$$reportNull$$$0(16);
      }

      return var2;
   }

   public ClassKind getKind() {
      ClassKind var1 = this.original.getKind();
      if (var1 == null) {
         $$$reportNull$$$0(25);
      }

      return var1;
   }

   public MemberScope getMemberScope(TypeSubstitution var1) {
      if (var1 == null) {
         $$$reportNull$$$0(10);
      }

      MemberScope var2 = this.getMemberScope(var1, DescriptorUtilsKt.getKotlinTypeRefiner(DescriptorUtils.getContainingModule(this)));
      if (var2 == null) {
         $$$reportNull$$$0(11);
      }

      return var2;
   }

   public MemberScope getMemberScope(TypeSubstitution var1, KotlinTypeRefiner var2) {
      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      if (var2 == null) {
         $$$reportNull$$$0(6);
      }

      MemberScope var3 = this.original.getMemberScope(var1, var2);
      if (this.originalSubstitutor.isEmpty()) {
         if (var3 == null) {
            $$$reportNull$$$0(7);
         }

         return var3;
      } else {
         return new SubstitutingScope(var3, this.getSubstitutor());
      }
   }

   public Modality getModality() {
      Modality var1 = this.original.getModality();
      if (var1 == null) {
         $$$reportNull$$$0(26);
      }

      return var1;
   }

   public Name getName() {
      Name var1 = this.original.getName();
      if (var1 == null) {
         $$$reportNull$$$0(20);
      }

      return var1;
   }

   public ClassDescriptor getOriginal() {
      ClassDescriptor var1 = this.original.getOriginal();
      if (var1 == null) {
         $$$reportNull$$$0(21);
      }

      return var1;
   }

   public Collection<ClassDescriptor> getSealedSubclasses() {
      Collection var1 = this.original.getSealedSubclasses();
      if (var1 == null) {
         $$$reportNull$$$0(31);
      }

      return var1;
   }

   public SourceElement getSource() {
      SourceElement var1 = SourceElement.NO_SOURCE;
      if (var1 == null) {
         $$$reportNull$$$0(29);
      }

      return var1;
   }

   public MemberScope getStaticScope() {
      MemberScope var1 = this.original.getStaticScope();
      if (var1 == null) {
         $$$reportNull$$$0(15);
      }

      return var1;
   }

   public ReceiverParameterDescriptor getThisAsReceiverParameter() {
      throw new UnsupportedOperationException();
   }

   public TypeConstructor getTypeConstructor() {
      TypeConstructor var2 = this.original.getTypeConstructor();
      if (this.originalSubstitutor.isEmpty()) {
         if (var2 == null) {
            $$$reportNull$$$0(0);
         }

         return var2;
      } else {
         if (this.typeConstructor == null) {
            TypeSubstitutor var1 = this.getSubstitutor();
            Collection var3 = var2.getSupertypes();
            ArrayList var5 = new ArrayList(var3.size());
            Iterator var6 = var3.iterator();

            while(var6.hasNext()) {
               var5.add(var1.substitute((KotlinType)var6.next(), Variance.INVARIANT));
            }

            this.typeConstructor = new ClassTypeConstructorImpl(this, this.typeConstructorParameters, var5, LockBasedStorageManager.NO_LOCKS);
         }

         TypeConstructor var4 = this.typeConstructor;
         if (var4 == null) {
            $$$reportNull$$$0(1);
         }

         return var4;
      }
   }

   public MemberScope getUnsubstitutedInnerClassesScope() {
      MemberScope var1 = this.original.getUnsubstitutedInnerClassesScope();
      if (var1 == null) {
         $$$reportNull$$$0(28);
      }

      return var1;
   }

   public MemberScope getUnsubstitutedMemberScope() {
      MemberScope var1 = this.getUnsubstitutedMemberScope(DescriptorUtilsKt.getKotlinTypeRefiner(DescriptorUtils.getContainingModule(this.original)));
      if (var1 == null) {
         $$$reportNull$$$0(12);
      }

      return var1;
   }

   public MemberScope getUnsubstitutedMemberScope(KotlinTypeRefiner var1) {
      if (var1 == null) {
         $$$reportNull$$$0(13);
      }

      MemberScope var2 = this.original.getUnsubstitutedMemberScope(var1);
      if (this.originalSubstitutor.isEmpty()) {
         if (var2 == null) {
            $$$reportNull$$$0(14);
         }

         return var2;
      } else {
         return new SubstitutingScope(var2, this.getSubstitutor());
      }
   }

   public ClassConstructorDescriptor getUnsubstitutedPrimaryConstructor() {
      return this.original.getUnsubstitutedPrimaryConstructor();
   }

   public ValueClassRepresentation<SimpleType> getValueClassRepresentation() {
      ValueClassRepresentation var1 = this.original.getValueClassRepresentation();
      return var1 == null ? null : var1.mapUnderlyingType(new Function1<SimpleType, SimpleType>(this) {
         final LazySubstitutingClassDescriptor this$0;

         {
            this.this$0 = var1;
         }

         public SimpleType invoke(SimpleType var1) {
            return this.this$0.substituteSimpleType(var1);
         }
      });
   }

   public DescriptorVisibility getVisibility() {
      DescriptorVisibility var1 = this.original.getVisibility();
      if (var1 == null) {
         $$$reportNull$$$0(27);
      }

      return var1;
   }

   public boolean isActual() {
      return this.original.isActual();
   }

   public boolean isCompanionObject() {
      return this.original.isCompanionObject();
   }

   public boolean isData() {
      return this.original.isData();
   }

   public boolean isExpect() {
      return this.original.isExpect();
   }

   public boolean isExternal() {
      return this.original.isExternal();
   }

   public boolean isFun() {
      return this.original.isFun();
   }

   public boolean isInline() {
      return this.original.isInline();
   }

   public boolean isInner() {
      return this.original.isInner();
   }

   public boolean isValue() {
      return this.original.isValue();
   }

   public ClassDescriptor substitute(TypeSubstitutor var1) {
      if (var1 == null) {
         $$$reportNull$$$0(23);
      }

      return var1.isEmpty() ? this : new LazySubstitutingClassDescriptor(this, TypeSubstitutor.createChainedSubstitutor(var1.getSubstitution(), this.getSubstitutor().getSubstitution()));
   }
}
