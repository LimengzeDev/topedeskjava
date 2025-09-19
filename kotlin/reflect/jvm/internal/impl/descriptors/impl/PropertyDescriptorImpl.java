package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FieldDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ContextReceiver;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ExtensionReceiver;
import kotlin.reflect.jvm.internal.impl.types.DescriptorSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;

public class PropertyDescriptorImpl extends VariableDescriptorWithInitializerImpl implements PropertyDescriptor {
   private FieldDescriptor backingField;
   private List<ReceiverParameterDescriptor> contextReceiverParameters;
   private FieldDescriptor delegateField;
   private ReceiverParameterDescriptor dispatchReceiverParameter;
   private ReceiverParameterDescriptor extensionReceiverParameter;
   private PropertyGetterDescriptorImpl getter;
   private final boolean isActual;
   private final boolean isConst;
   private final boolean isDelegated;
   private final boolean isExpect;
   private final boolean isExternal;
   private final CallableMemberDescriptor.Kind kind;
   private final boolean lateInit;
   private final Modality modality;
   private final PropertyDescriptor original;
   private Collection<? extends PropertyDescriptor> overriddenProperties;
   private PropertySetterDescriptor setter;
   private boolean setterProjectedOut;
   private List<TypeParameterDescriptor> typeParameters;
   private DescriptorVisibility visibility;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      label124: {
         if (var0 != 28 && var0 != 38 && var0 != 39 && var0 != 41 && var0 != 42) {
            switch (var0) {
               case 21:
               case 22:
               case 23:
               case 24:
               case 25:
               case 26:
                  break;
               default:
                  var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                  break label124;
            }
         }

         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      label113: {
         if (var0 != 28 && var0 != 38 && var0 != 39 && var0 != 41 && var0 != 42) {
            switch (var0) {
               case 21:
               case 22:
               case 23:
               case 24:
               case 25:
               case 26:
                  break;
               default:
                  var1 = 3;
                  break label113;
            }
         }

         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
         case 8:
            var3[0] = "annotations";
            break;
         case 2:
         case 9:
            var3[0] = "modality";
            break;
         case 3:
         case 10:
         case 20:
            var3[0] = "visibility";
            break;
         case 4:
         case 11:
            var3[0] = "name";
            break;
         case 5:
         case 12:
         case 35:
            var3[0] = "kind";
            break;
         case 6:
         case 13:
         case 37:
            var3[0] = "source";
            break;
         case 7:
         default:
            var3[0] = "containingDeclaration";
            break;
         case 14:
            var3[0] = "inType";
            break;
         case 15:
         case 17:
            var3[0] = "outType";
            break;
         case 16:
         case 18:
            var3[0] = "typeParameters";
            break;
         case 19:
            var3[0] = "contextReceiverParameters";
            break;
         case 21:
         case 22:
         case 23:
         case 24:
         case 25:
         case 26:
         case 28:
         case 38:
         case 39:
         case 41:
         case 42:
            var3[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
            break;
         case 27:
            var3[0] = "originalSubstitutor";
            break;
         case 29:
            var3[0] = "copyConfiguration";
            break;
         case 30:
            var3[0] = "substitutor";
            break;
         case 31:
            var3[0] = "accessorDescriptor";
            break;
         case 32:
            var3[0] = "newOwner";
            break;
         case 33:
            var3[0] = "newModality";
            break;
         case 34:
            var3[0] = "newVisibility";
            break;
         case 36:
            var3[0] = "newName";
            break;
         case 40:
            var3[0] = "overriddenDescriptors";
      }

      if (var0 != 28) {
         if (var0 != 38) {
            if (var0 != 39) {
               if (var0 != 41) {
                  if (var0 != 42) {
                     switch (var0) {
                        case 21:
                           var3[1] = "getTypeParameters";
                           break;
                        case 22:
                           var3[1] = "getContextReceiverParameters";
                           break;
                        case 23:
                           var3[1] = "getReturnType";
                           break;
                        case 24:
                           var3[1] = "getModality";
                           break;
                        case 25:
                           var3[1] = "getVisibility";
                           break;
                        case 26:
                           var3[1] = "getAccessors";
                           break;
                        default:
                           var3[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                     }
                  } else {
                     var3[1] = "copy";
                  }
               } else {
                  var3[1] = "getOverriddenDescriptors";
               }
            } else {
               var3[1] = "getKind";
            }
         } else {
            var3[1] = "getOriginal";
         }
      } else {
         var3[1] = "getSourceToUseForCopy";
      }

      switch (var0) {
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
            var3[2] = "create";
            break;
         case 14:
            var3[2] = "setInType";
            break;
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
            var3[2] = "setType";
            break;
         case 20:
            var3[2] = "setVisibility";
         case 21:
         case 22:
         case 23:
         case 24:
         case 25:
         case 26:
         case 28:
         case 38:
         case 39:
         case 41:
         case 42:
            break;
         case 27:
            var3[2] = "substitute";
            break;
         case 29:
            var3[2] = "doSubstitute";
            break;
         case 30:
         case 31:
            var3[2] = "getSubstitutedInitialSignatureDescriptor";
            break;
         case 32:
         case 33:
         case 34:
         case 35:
         case 36:
         case 37:
            var3[2] = "createSubstitutedCopy";
            break;
         case 40:
            var3[2] = "setOverriddenDescriptors";
            break;
         default:
            var3[2] = "<init>";
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 28 && var0 != 38 && var0 != 39 && var0 != 41 && var0 != 42) {
         switch (var0) {
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
               break;
            default:
               var4 = new IllegalArgumentException(var2);
               throw var4;
         }
      }

      var4 = new IllegalStateException(var2);
      throw var4;
   }

   protected PropertyDescriptorImpl(DeclarationDescriptor var1, PropertyDescriptor var2, Annotations var3, Modality var4, DescriptorVisibility var5, boolean var6, Name var7, CallableMemberDescriptor.Kind var8, SourceElement var9, boolean var10, boolean var11, boolean var12, boolean var13, boolean var14, boolean var15) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var3 == null) {
         $$$reportNull$$$0(1);
      }

      if (var4 == null) {
         $$$reportNull$$$0(2);
      }

      if (var5 == null) {
         $$$reportNull$$$0(3);
      }

      if (var7 == null) {
         $$$reportNull$$$0(4);
      }

      if (var8 == null) {
         $$$reportNull$$$0(5);
      }

      if (var9 == null) {
         $$$reportNull$$$0(6);
      }

      super(var1, var3, var7, (KotlinType)null, var6, var9);
      this.overriddenProperties = null;
      this.contextReceiverParameters = Collections.emptyList();
      this.modality = var4;
      this.visibility = var5;
      Object var16;
      if (var2 == null) {
         var16 = this;
      } else {
         var16 = var2;
      }

      this.original = (PropertyDescriptor)var16;
      this.kind = var8;
      this.lateInit = var10;
      this.isConst = var11;
      this.isExpect = var12;
      this.isActual = var13;
      this.isExternal = var14;
      this.isDelegated = var15;
   }

   public static PropertyDescriptorImpl create(DeclarationDescriptor var0, Annotations var1, Modality var2, DescriptorVisibility var3, boolean var4, Name var5, CallableMemberDescriptor.Kind var6, SourceElement var7, boolean var8, boolean var9, boolean var10, boolean var11, boolean var12, boolean var13) {
      if (var0 == null) {
         $$$reportNull$$$0(7);
      }

      if (var1 == null) {
         $$$reportNull$$$0(8);
      }

      if (var2 == null) {
         $$$reportNull$$$0(9);
      }

      if (var3 == null) {
         $$$reportNull$$$0(10);
      }

      if (var5 == null) {
         $$$reportNull$$$0(11);
      }

      if (var6 == null) {
         $$$reportNull$$$0(12);
      }

      if (var7 == null) {
         $$$reportNull$$$0(13);
      }

      return new PropertyDescriptorImpl(var0, (PropertyDescriptor)null, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13);
   }

   private SourceElement getSourceToUseForCopy(boolean var1, PropertyDescriptor var2) {
      SourceElement var3;
      if (var1) {
         if (var2 == null) {
            var2 = this.getOriginal();
         }

         var3 = var2.getSource();
      } else {
         var3 = SourceElement.NO_SOURCE;
      }

      if (var3 == null) {
         $$$reportNull$$$0(28);
      }

      return var3;
   }

   private static FunctionDescriptor getSubstitutedInitialSignatureDescriptor(TypeSubstitutor var0, PropertyAccessorDescriptor var1) {
      if (var0 == null) {
         $$$reportNull$$$0(30);
      }

      if (var1 == null) {
         $$$reportNull$$$0(31);
      }

      FunctionDescriptor var2;
      if (var1.getInitialSignatureDescriptor() != null) {
         var2 = var1.getInitialSignatureDescriptor().substitute(var0);
      } else {
         var2 = null;
      }

      return var2;
   }

   private static DescriptorVisibility normalizeVisibility(DescriptorVisibility var0, CallableMemberDescriptor.Kind var1) {
      DescriptorVisibility var2 = var0;
      if (var1 == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
         var2 = var0;
         if (DescriptorVisibilities.isPrivate(var0.normalize())) {
            var2 = DescriptorVisibilities.INVISIBLE_FAKE;
         }
      }

      return var2;
   }

   private static ReceiverParameterDescriptor substituteContextParameterDescriptor(TypeSubstitutor var0, PropertyDescriptor var1, ReceiverParameterDescriptor var2) {
      KotlinType var3 = var0.substitute(var2.getType(), Variance.IN_VARIANCE);
      return var3 == null ? null : new ReceiverParameterDescriptorImpl(var1, new ContextReceiver(var1, var3, var2.getValue()), var2.getAnnotations());
   }

   private static ReceiverParameterDescriptor substituteParameterDescriptor(TypeSubstitutor var0, PropertyDescriptor var1, ReceiverParameterDescriptor var2) {
      KotlinType var3 = var0.substitute(var2.getType(), Variance.IN_VARIANCE);
      return var3 == null ? null : new ReceiverParameterDescriptorImpl(var1, new ExtensionReceiver(var1, var3, var2.getValue()), var2.getAnnotations());
   }

   public <R, D> R accept(DeclarationDescriptorVisitor<R, D> var1, D var2) {
      return var1.visitPropertyDescriptor(this, var2);
   }

   public PropertyDescriptor copy(DeclarationDescriptor var1, Modality var2, DescriptorVisibility var3, CallableMemberDescriptor.Kind var4, boolean var5) {
      PropertyDescriptor var6 = this.newCopyBuilder().setOwner(var1).setOriginal((CallableMemberDescriptor)null).setModality(var2).setVisibility(var3).setKind(var4).setCopyOverrides(var5).build();
      if (var6 == null) {
         $$$reportNull$$$0(42);
      }

      return var6;
   }

   protected PropertyDescriptorImpl createSubstitutedCopy(DeclarationDescriptor var1, Modality var2, DescriptorVisibility var3, PropertyDescriptor var4, CallableMemberDescriptor.Kind var5, Name var6, SourceElement var7) {
      if (var1 == null) {
         $$$reportNull$$$0(32);
      }

      if (var2 == null) {
         $$$reportNull$$$0(33);
      }

      if (var3 == null) {
         $$$reportNull$$$0(34);
      }

      if (var5 == null) {
         $$$reportNull$$$0(35);
      }

      if (var6 == null) {
         $$$reportNull$$$0(36);
      }

      if (var7 == null) {
         $$$reportNull$$$0(37);
      }

      return new PropertyDescriptorImpl(var1, var4, this.getAnnotations(), var2, var3, this.isVar(), var6, var5, var7, this.isLateInit(), this.isConst(), this.isExpect(), this.isActual(), this.isExternal(), this.isDelegated());
   }

   protected PropertyDescriptor doSubstitute(CopyConfiguration var1) {
      if (var1 == null) {
         $$$reportNull$$$0(29);
      }

      PropertyDescriptorImpl var7 = this.createSubstitutedCopy(var1.owner, var1.modality, var1.visibility, var1.original, var1.kind, var1.name, this.getSourceToUseForCopy(var1.preserveSourceElement, var1.original));
      List var2;
      if (var1.newTypeParameters == null) {
         var2 = this.getTypeParameters();
      } else {
         var2 = var1.newTypeParameters;
      }

      ArrayList var4 = new ArrayList(var2.size());
      TypeSubstitutor var8 = DescriptorSubstitutor.substituteTypeParameters(var2, var1.substitution, var7, var4);
      KotlinType var13 = var1.returnType;
      KotlinType var6 = var8.substitute(var13, Variance.OUT_VARIANCE);
      FieldDescriptorImpl var5 = null;
      if (var6 == null) {
         return null;
      } else {
         var13 = var8.substitute(var13, Variance.IN_VARIANCE);
         if (var13 != null) {
            var7.setInType(var13);
         }

         ReceiverParameterDescriptor var14 = var1.dispatchReceiverParameter;
         if (var14 != null) {
            var14 = var14.substitute(var8);
            if (var14 == null) {
               return null;
            }
         } else {
            var14 = null;
         }

         ReceiverParameterDescriptor var3 = this.extensionReceiverParameter;
         if (var3 != null) {
            var3 = substituteParameterDescriptor(var8, var7, var3);
         } else {
            var3 = null;
         }

         ArrayList var10 = new ArrayList();
         Iterator var11 = this.contextReceiverParameters.iterator();

         while(var11.hasNext()) {
            ReceiverParameterDescriptor var9 = substituteContextParameterDescriptor(var8, var7, (ReceiverParameterDescriptor)var11.next());
            if (var9 != null) {
               var10.add(var9);
            }
         }

         var7.setType(var6, var4, var14, var3, var10);
         PropertyGetterDescriptorImpl var17;
         if (this.getter == null) {
            var17 = null;
         } else {
            var17 = new PropertyGetterDescriptorImpl(var7, this.getter.getAnnotations(), var1.modality, normalizeVisibility(this.getter.getVisibility(), var1.kind), this.getter.isDefault(), this.getter.isExternal(), this.getter.isInline(), var1.kind, var1.getOriginalGetter(), SourceElement.NO_SOURCE);
         }

         if (var17 != null) {
            KotlinType var15 = this.getter.getReturnType();
            var17.setInitialSignatureDescriptor(getSubstitutedInitialSignatureDescriptor(var8, this.getter));
            if (var15 != null) {
               var15 = var8.substitute(var15, Variance.OUT_VARIANCE);
            } else {
               var15 = null;
            }

            var17.initialize(var15);
         }

         PropertySetterDescriptorImpl var19;
         if (this.setter == null) {
            var19 = null;
         } else {
            var19 = new PropertySetterDescriptorImpl(var7, this.setter.getAnnotations(), var1.modality, normalizeVisibility(this.setter.getVisibility(), var1.kind), this.setter.isDefault(), this.setter.isExternal(), this.setter.isInline(), var1.kind, var1.getOriginalSetter(), SourceElement.NO_SOURCE);
         }

         if (var19 != null) {
            List var22 = FunctionDescriptorImpl.getSubstitutedValueParameters(var19, this.setter.getValueParameters(), var8, false, false, (boolean[])null);
            List var16 = var22;
            if (var22 == null) {
               var7.setSetterProjectedOut(true);
               var16 = Collections.singletonList(PropertySetterDescriptorImpl.createSetterParameter(var19, DescriptorUtilsKt.getBuiltIns(var1.owner).getNothingType(), ((ValueParameterDescriptor)this.setter.getValueParameters().get(0)).getAnnotations()));
            }

            if (var16.size() != 1) {
               throw new IllegalStateException();
            }

            var19.setInitialSignatureDescriptor(getSubstitutedInitialSignatureDescriptor(var8, this.setter));
            var19.initialize((ValueParameterDescriptor)var16.get(0));
         }

         FieldDescriptor var18 = this.backingField;
         FieldDescriptorImpl var20;
         if (var18 == null) {
            var20 = null;
         } else {
            var20 = new FieldDescriptorImpl(var18.getAnnotations(), var7);
         }

         FieldDescriptor var23 = this.delegateField;
         if (var23 != null) {
            var5 = new FieldDescriptorImpl(var23.getAnnotations(), var7);
         }

         var7.initialize(var17, var19, var20, var5);
         if (var1.copyOverrides) {
            SmartSet var12 = SmartSet.create();
            Iterator var21 = this.getOverriddenDescriptors().iterator();

            while(var21.hasNext()) {
               var12.add(((PropertyDescriptor)var21.next()).substitute(var8));
            }

            var7.setOverriddenDescriptors(var12);
         }

         if (this.isConst() && this.compileTimeInitializerFactory != null) {
            var7.setCompileTimeInitializer(this.compileTimeInitializer, this.compileTimeInitializerFactory);
         }

         return var7;
      }
   }

   public List<PropertyAccessorDescriptor> getAccessors() {
      ArrayList var1 = new ArrayList(2);
      PropertyGetterDescriptorImpl var2 = this.getter;
      if (var2 != null) {
         var1.add(var2);
      }

      PropertySetterDescriptor var3 = this.setter;
      if (var3 != null) {
         var1.add(var3);
      }

      return var1;
   }

   public FieldDescriptor getBackingField() {
      return this.backingField;
   }

   public List<ReceiverParameterDescriptor> getContextReceiverParameters() {
      List var1 = this.contextReceiverParameters;
      if (var1 == null) {
         $$$reportNull$$$0(22);
      }

      return var1;
   }

   public FieldDescriptor getDelegateField() {
      return this.delegateField;
   }

   public ReceiverParameterDescriptor getDispatchReceiverParameter() {
      return this.dispatchReceiverParameter;
   }

   public ReceiverParameterDescriptor getExtensionReceiverParameter() {
      return this.extensionReceiverParameter;
   }

   public PropertyGetterDescriptorImpl getGetter() {
      return this.getter;
   }

   public CallableMemberDescriptor.Kind getKind() {
      CallableMemberDescriptor.Kind var1 = this.kind;
      if (var1 == null) {
         $$$reportNull$$$0(39);
      }

      return var1;
   }

   public Modality getModality() {
      Modality var1 = this.modality;
      if (var1 == null) {
         $$$reportNull$$$0(24);
      }

      return var1;
   }

   public PropertyDescriptor getOriginal() {
      PropertyDescriptor var1 = this.original;
      Object var2;
      if (var1 == this) {
         var2 = this;
      } else {
         var2 = var1.getOriginal();
      }

      if (var2 == null) {
         $$$reportNull$$$0(38);
      }

      return (PropertyDescriptor)var2;
   }

   public Collection<? extends PropertyDescriptor> getOverriddenDescriptors() {
      Object var1 = this.overriddenProperties;
      if (var1 == null) {
         var1 = Collections.emptyList();
      }

      if (var1 == null) {
         $$$reportNull$$$0(41);
      }

      return (Collection)var1;
   }

   public KotlinType getReturnType() {
      KotlinType var1 = this.getType();
      if (var1 == null) {
         $$$reportNull$$$0(23);
      }

      return var1;
   }

   public PropertySetterDescriptor getSetter() {
      return this.setter;
   }

   public List<TypeParameterDescriptor> getTypeParameters() {
      List var1 = this.typeParameters;
      if (var1 != null) {
         if (var1 == null) {
            $$$reportNull$$$0(21);
         }

         return var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("typeParameters == null for ");
         var2.append(this.toString());
         throw new IllegalStateException(var2.toString());
      }
   }

   public <V> V getUserData(CallableDescriptor.UserDataKey<V> var1) {
      return null;
   }

   public DescriptorVisibility getVisibility() {
      DescriptorVisibility var1 = this.visibility;
      if (var1 == null) {
         $$$reportNull$$$0(25);
      }

      return var1;
   }

   public void initialize(PropertyGetterDescriptorImpl var1, PropertySetterDescriptor var2) {
      this.initialize(var1, var2, (FieldDescriptor)null, (FieldDescriptor)null);
   }

   public void initialize(PropertyGetterDescriptorImpl var1, PropertySetterDescriptor var2, FieldDescriptor var3, FieldDescriptor var4) {
      this.getter = var1;
      this.setter = var2;
      this.backingField = var3;
      this.delegateField = var4;
   }

   public boolean isActual() {
      return this.isActual;
   }

   public boolean isConst() {
      return this.isConst;
   }

   public boolean isDelegated() {
      return this.isDelegated;
   }

   public boolean isExpect() {
      return this.isExpect;
   }

   public boolean isExternal() {
      return this.isExternal;
   }

   public boolean isLateInit() {
      return this.lateInit;
   }

   public boolean isSetterProjectedOut() {
      return this.setterProjectedOut;
   }

   public CopyConfiguration newCopyBuilder() {
      return new CopyConfiguration(this);
   }

   public void setInType(KotlinType var1) {
      if (var1 == null) {
         $$$reportNull$$$0(14);
      }

   }

   public void setOverriddenDescriptors(Collection<? extends CallableMemberDescriptor> var1) {
      if (var1 == null) {
         $$$reportNull$$$0(40);
      }

      this.overriddenProperties = var1;
   }

   public void setSetterProjectedOut(boolean var1) {
      this.setterProjectedOut = var1;
   }

   public void setType(KotlinType var1, List<? extends TypeParameterDescriptor> var2, ReceiverParameterDescriptor var3, ReceiverParameterDescriptor var4, List<ReceiverParameterDescriptor> var5) {
      if (var1 == null) {
         $$$reportNull$$$0(17);
      }

      if (var2 == null) {
         $$$reportNull$$$0(18);
      }

      if (var5 == null) {
         $$$reportNull$$$0(19);
      }

      this.setOutType(var1);
      this.typeParameters = new ArrayList(var2);
      this.extensionReceiverParameter = var4;
      this.dispatchReceiverParameter = var3;
      this.contextReceiverParameters = var5;
   }

   public void setVisibility(DescriptorVisibility var1) {
      if (var1 == null) {
         $$$reportNull$$$0(20);
      }

      this.visibility = var1;
   }

   public PropertyDescriptor substitute(TypeSubstitutor var1) {
      if (var1 == null) {
         $$$reportNull$$$0(27);
      }

      return (PropertyDescriptor)(var1.isEmpty() ? this : this.newCopyBuilder().setSubstitution(var1.getSubstitution()).setOriginal(this.getOriginal()).build());
   }

   public class CopyConfiguration {
      private boolean copyOverrides;
      private ReceiverParameterDescriptor dispatchReceiverParameter;
      private CallableMemberDescriptor.Kind kind;
      private Modality modality;
      private Name name;
      private List<TypeParameterDescriptor> newTypeParameters;
      private PropertyDescriptor original;
      private DeclarationDescriptor owner;
      private boolean preserveSourceElement;
      private KotlinType returnType;
      private TypeSubstitution substitution;
      final PropertyDescriptorImpl this$0;
      private DescriptorVisibility visibility;

      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         String var2;
         if (var0 != 1 && var0 != 2 && var0 != 3 && var0 != 5 && var0 != 7 && var0 != 9 && var0 != 11 && var0 != 19 && var0 != 13 && var0 != 14 && var0 != 16 && var0 != 17) {
            var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
         } else {
            var2 = "@NotNull method %s.%s must not return null";
         }

         byte var1;
         if (var0 != 1 && var0 != 2 && var0 != 3 && var0 != 5 && var0 != 7 && var0 != 9 && var0 != 11 && var0 != 19 && var0 != 13 && var0 != 14 && var0 != 16 && var0 != 17) {
            var1 = 3;
         } else {
            var1 = 2;
         }

         Object[] var3 = new Object[var1];
         switch (var0) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 7:
            case 9:
            case 11:
            case 13:
            case 14:
            case 16:
            case 17:
            case 19:
               var3[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
               break;
            case 4:
               var3[0] = "type";
               break;
            case 6:
               var3[0] = "modality";
               break;
            case 8:
               var3[0] = "visibility";
               break;
            case 10:
               var3[0] = "kind";
               break;
            case 12:
               var3[0] = "typeParameters";
               break;
            case 15:
               var3[0] = "substitution";
               break;
            case 18:
               var3[0] = "name";
               break;
            default:
               var3[0] = "owner";
         }

         if (var0 != 1) {
            if (var0 != 2) {
               if (var0 != 3) {
                  if (var0 != 5) {
                     if (var0 != 7) {
                        if (var0 != 9) {
                           if (var0 != 11) {
                              if (var0 != 19) {
                                 if (var0 != 13) {
                                    if (var0 != 14) {
                                       if (var0 != 16) {
                                          if (var0 != 17) {
                                             var3[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
                                          } else {
                                             var3[1] = "setCopyOverrides";
                                          }
                                       } else {
                                          var3[1] = "setSubstitution";
                                       }
                                    } else {
                                       var3[1] = "setDispatchReceiverParameter";
                                    }
                                 } else {
                                    var3[1] = "setTypeParameters";
                                 }
                              } else {
                                 var3[1] = "setName";
                              }
                           } else {
                              var3[1] = "setKind";
                           }
                        } else {
                           var3[1] = "setVisibility";
                        }
                     } else {
                        var3[1] = "setModality";
                     }
                  } else {
                     var3[1] = "setReturnType";
                  }
               } else {
                  var3[1] = "setPreserveSourceElement";
               }
            } else {
               var3[1] = "setOriginal";
            }
         } else {
            var3[1] = "setOwner";
         }

         switch (var0) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 7:
            case 9:
            case 11:
            case 13:
            case 14:
            case 16:
            case 17:
            case 19:
               break;
            case 4:
               var3[2] = "setReturnType";
               break;
            case 6:
               var3[2] = "setModality";
               break;
            case 8:
               var3[2] = "setVisibility";
               break;
            case 10:
               var3[2] = "setKind";
               break;
            case 12:
               var3[2] = "setTypeParameters";
               break;
            case 15:
               var3[2] = "setSubstitution";
               break;
            case 18:
               var3[2] = "setName";
               break;
            default:
               var3[2] = "setOwner";
         }

         var2 = String.format(var2, var3);
         Object var4;
         if (var0 != 1 && var0 != 2 && var0 != 3 && var0 != 5 && var0 != 7 && var0 != 9 && var0 != 11 && var0 != 19 && var0 != 13 && var0 != 14 && var0 != 16 && var0 != 17) {
            var4 = new IllegalArgumentException(var2);
         } else {
            var4 = new IllegalStateException(var2);
         }

         throw var4;
      }

      public CopyConfiguration(PropertyDescriptorImpl var1) {
         this.this$0 = var1;
         this.owner = var1.getContainingDeclaration();
         this.modality = var1.getModality();
         this.visibility = var1.getVisibility();
         this.original = null;
         this.preserveSourceElement = false;
         this.kind = var1.getKind();
         this.substitution = TypeSubstitution.EMPTY;
         this.copyOverrides = true;
         this.dispatchReceiverParameter = var1.dispatchReceiverParameter;
         this.newTypeParameters = null;
         this.name = var1.getName();
         this.returnType = var1.getType();
      }

      public PropertyDescriptor build() {
         return this.this$0.doSubstitute(this);
      }

      PropertyGetterDescriptor getOriginalGetter() {
         PropertyDescriptor var1 = this.original;
         return var1 == null ? null : var1.getGetter();
      }

      PropertySetterDescriptor getOriginalSetter() {
         PropertyDescriptor var1 = this.original;
         return var1 == null ? null : var1.getSetter();
      }

      public CopyConfiguration setCopyOverrides(boolean var1) {
         this.copyOverrides = var1;
         return this;
      }

      public CopyConfiguration setKind(CallableMemberDescriptor.Kind var1) {
         if (var1 == null) {
            $$$reportNull$$$0(10);
         }

         this.kind = var1;
         return this;
      }

      public CopyConfiguration setModality(Modality var1) {
         if (var1 == null) {
            $$$reportNull$$$0(6);
         }

         this.modality = var1;
         return this;
      }

      public CopyConfiguration setOriginal(CallableMemberDescriptor var1) {
         this.original = (PropertyDescriptor)var1;
         return this;
      }

      public CopyConfiguration setOwner(DeclarationDescriptor var1) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         this.owner = var1;
         return this;
      }

      public CopyConfiguration setSubstitution(TypeSubstitution var1) {
         if (var1 == null) {
            $$$reportNull$$$0(15);
         }

         this.substitution = var1;
         return this;
      }

      public CopyConfiguration setVisibility(DescriptorVisibility var1) {
         if (var1 == null) {
            $$$reportNull$$$0(8);
         }

         this.visibility = var1;
         return this;
      }
   }
}
