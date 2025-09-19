package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationsKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ExtensionReceiver;
import kotlin.reflect.jvm.internal.impl.types.DescriptorSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;

public abstract class FunctionDescriptorImpl extends DeclarationDescriptorNonRootImpl implements FunctionDescriptor {
   private List<ReceiverParameterDescriptor> contextReceiverParameters;
   private ReceiverParameterDescriptor dispatchReceiverParameter;
   private ReceiverParameterDescriptor extensionReceiverParameter;
   private boolean hasStableParameterNames;
   private boolean hasSynthesizedParameterNames;
   private FunctionDescriptor initialSignatureDescriptor;
   private boolean isActual;
   private boolean isExpect;
   private boolean isExternal;
   private boolean isHiddenForResolutionEverywhereBesideSupercalls;
   private boolean isHiddenToOvercomeSignatureClash;
   private boolean isInfix;
   private boolean isInline;
   private boolean isOperator;
   private boolean isSuspend;
   private boolean isTailrec;
   private final CallableMemberDescriptor.Kind kind;
   private volatile Function0<Collection<FunctionDescriptor>> lazyOverriddenFunctionsTask;
   private Modality modality;
   private final FunctionDescriptor original;
   private Collection<? extends FunctionDescriptor> overriddenFunctions;
   private List<TypeParameterDescriptor> typeParameters;
   private KotlinType unsubstitutedReturnType;
   private List<ValueParameterDescriptor> unsubstitutedValueParameters;
   protected Map<CallableDescriptor.UserDataKey<?>, Object> userDataMap;
   private DescriptorVisibility visibility;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      switch (var0) {
         case 9:
         case 13:
         case 14:
         case 15:
         case 16:
         case 18:
         case 19:
         case 20:
         case 21:
         case 23:
         case 26:
         case 27:
            var2 = "@NotNull method %s.%s must not return null";
            break;
         case 10:
         case 11:
         case 12:
         case 17:
         case 22:
         case 24:
         case 25:
         default:
            var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      }

      byte var1;
      switch (var0) {
         case 9:
         case 13:
         case 14:
         case 15:
         case 16:
         case 18:
         case 19:
         case 20:
         case 21:
         case 23:
         case 26:
         case 27:
            var1 = 2;
            break;
         case 10:
         case 11:
         case 12:
         case 17:
         case 22:
         case 24:
         case 25:
         default:
            var1 = 3;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
            var3[0] = "annotations";
            break;
         case 2:
            var3[0] = "name";
            break;
         case 3:
            var3[0] = "kind";
            break;
         case 4:
            var3[0] = "source";
            break;
         case 5:
            var3[0] = "contextReceiverParameters";
            break;
         case 6:
            var3[0] = "typeParameters";
            break;
         case 7:
         case 28:
         case 30:
            var3[0] = "unsubstitutedValueParameters";
            break;
         case 8:
         case 10:
            var3[0] = "visibility";
            break;
         case 9:
         case 13:
         case 14:
         case 15:
         case 16:
         case 18:
         case 19:
         case 20:
         case 21:
         case 23:
         case 26:
         case 27:
            var3[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
            break;
         case 11:
            var3[0] = "unsubstitutedReturnType";
            break;
         case 12:
            var3[0] = "extensionReceiverParameter";
            break;
         case 17:
            var3[0] = "overriddenDescriptors";
            break;
         case 22:
            var3[0] = "originalSubstitutor";
            break;
         case 24:
         case 29:
         case 31:
            var3[0] = "substitutor";
            break;
         case 25:
            var3[0] = "configuration";
            break;
         default:
            var3[0] = "containingDeclaration";
      }

      switch (var0) {
         case 9:
            var3[1] = "initialize";
            break;
         case 10:
         case 11:
         case 12:
         case 17:
         case 22:
         case 24:
         case 25:
         default:
            var3[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
            break;
         case 13:
            var3[1] = "getContextReceiverParameters";
            break;
         case 14:
            var3[1] = "getOverriddenDescriptors";
            break;
         case 15:
            var3[1] = "getModality";
            break;
         case 16:
            var3[1] = "getVisibility";
            break;
         case 18:
            var3[1] = "getTypeParameters";
            break;
         case 19:
            var3[1] = "getValueParameters";
            break;
         case 20:
            var3[1] = "getOriginal";
            break;
         case 21:
            var3[1] = "getKind";
            break;
         case 23:
            var3[1] = "newCopyBuilder";
            break;
         case 26:
            var3[1] = "copy";
            break;
         case 27:
            var3[1] = "getSourceToUseForCopy";
      }

      switch (var0) {
         case 5:
         case 6:
         case 7:
         case 8:
            var3[2] = "initialize";
         case 9:
         case 13:
         case 14:
         case 15:
         case 16:
         case 18:
         case 19:
         case 20:
         case 21:
         case 23:
         case 26:
         case 27:
            break;
         case 10:
            var3[2] = "setVisibility";
            break;
         case 11:
            var3[2] = "setReturnType";
            break;
         case 12:
            var3[2] = "setExtensionReceiverParameter";
            break;
         case 17:
            var3[2] = "setOverriddenDescriptors";
            break;
         case 22:
            var3[2] = "substitute";
            break;
         case 24:
            var3[2] = "newCopyBuilder";
            break;
         case 25:
            var3[2] = "doSubstitute";
            break;
         case 28:
         case 29:
         case 30:
         case 31:
            var3[2] = "getSubstitutedValueParameters";
            break;
         default:
            var3[2] = "<init>";
      }

      var2 = String.format(var2, var3);
      Object var4;
      switch (var0) {
         case 9:
         case 13:
         case 14:
         case 15:
         case 16:
         case 18:
         case 19:
         case 20:
         case 21:
         case 23:
         case 26:
         case 27:
            var4 = new IllegalStateException(var2);
            break;
         case 10:
         case 11:
         case 12:
         case 17:
         case 22:
         case 24:
         case 25:
         default:
            var4 = new IllegalArgumentException(var2);
      }

      throw var4;
   }

   protected FunctionDescriptorImpl(DeclarationDescriptor var1, FunctionDescriptor var2, Annotations var3, Name var4, CallableMemberDescriptor.Kind var5, SourceElement var6) {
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

      if (var6 == null) {
         $$$reportNull$$$0(4);
      }

      super(var1, var3, var4, var6);
      this.visibility = DescriptorVisibilities.UNKNOWN;
      this.isOperator = false;
      this.isInfix = false;
      this.isExternal = false;
      this.isInline = false;
      this.isTailrec = false;
      this.isExpect = false;
      this.isActual = false;
      this.isHiddenToOvercomeSignatureClash = false;
      this.isHiddenForResolutionEverywhereBesideSupercalls = false;
      this.isSuspend = false;
      this.hasStableParameterNames = true;
      this.hasSynthesizedParameterNames = false;
      this.overriddenFunctions = null;
      this.lazyOverriddenFunctionsTask = null;
      this.initialSignatureDescriptor = null;
      this.userDataMap = null;
      Object var7 = var2;
      if (var2 == null) {
         var7 = this;
      }

      this.original = (FunctionDescriptor)var7;
      this.kind = var5;
   }

   private SourceElement getSourceToUseForCopy(boolean var1, FunctionDescriptor var2) {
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
         $$$reportNull$$$0(27);
      }

      return var3;
   }

   public static List<ValueParameterDescriptor> getSubstitutedValueParameters(FunctionDescriptor var0, List<ValueParameterDescriptor> var1, TypeSubstitutor var2) {
      if (var1 == null) {
         $$$reportNull$$$0(28);
      }

      if (var2 == null) {
         $$$reportNull$$$0(29);
      }

      return getSubstitutedValueParameters(var0, var1, var2, false, false, (boolean[])null);
   }

   public static List<ValueParameterDescriptor> getSubstitutedValueParameters(FunctionDescriptor var0, List<ValueParameterDescriptor> var1, TypeSubstitutor var2, boolean var3, boolean var4, boolean[] var5) {
      if (var1 == null) {
         $$$reportNull$$$0(30);
      }

      if (var2 == null) {
         $$$reportNull$$$0(31);
      }

      ArrayList var13 = new ArrayList(var1.size());

      int var6;
      boolean var7;
      boolean var8;
      boolean var9;
      ValueParameterDescriptor var11;
      KotlinType var15;
      Name var16;
      Annotations var17;
      KotlinType var18;
      Function0 var19;
      SourceElement var20;
      for(Iterator var14 = var1.iterator(); var14.hasNext(); var13.add(ValueParameterDescriptorImpl.createWithDestructuringDeclarations(var0, var11, var6, var17, var16, var15, var8, var9, var7, var18, var20, var19))) {
         ValueParameterDescriptor var12 = (ValueParameterDescriptor)var14.next();
         var15 = var2.substitute(var12.getType(), Variance.IN_VARIANCE);
         KotlinType var10 = var12.getVarargElementType();
         if (var10 == null) {
            var18 = null;
         } else {
            var18 = var2.substitute(var10, Variance.IN_VARIANCE);
         }

         if (var15 == null) {
            return null;
         }

         if ((var15 != var12.getType() || var10 != var18) && var5 != null) {
            var5[0] = true;
         }

         if (var12 instanceof ValueParameterDescriptorImpl.WithDestructuringDeclaration) {
            var19 = new Function0<List<VariableDescriptor>>(((ValueParameterDescriptorImpl.WithDestructuringDeclaration)var12).getDestructuringVariables()) {
               final List val$destructuringVariables;

               {
                  this.val$destructuringVariables = var1;
               }

               public List<VariableDescriptor> invoke() {
                  return this.val$destructuringVariables;
               }
            };
         } else {
            var19 = null;
         }

         if (var3) {
            var11 = null;
         } else {
            var11 = var12;
         }

         var6 = var12.getIndex();
         var17 = var12.getAnnotations();
         var16 = var12.getName();
         var8 = var12.declaresDefaultValue();
         var9 = var12.isCrossinline();
         var7 = var12.isNoinline();
         if (var4) {
            var20 = var12.getSource();
         } else {
            var20 = SourceElement.NO_SOURCE;
         }
      }

      return var13;
   }

   private void performOverriddenLazyCalculationIfNeeded() {
      Function0 var1 = this.lazyOverriddenFunctionsTask;
      if (var1 != null) {
         this.overriddenFunctions = (Collection)var1.invoke();
         this.lazyOverriddenFunctionsTask = null;
      }

   }

   private void setHiddenForResolutionEverywhereBesideSupercalls(boolean var1) {
      this.isHiddenForResolutionEverywhereBesideSupercalls = var1;
   }

   private void setHiddenToOvercomeSignatureClash(boolean var1) {
      this.isHiddenToOvercomeSignatureClash = var1;
   }

   private void setInitialSignatureDescriptor(FunctionDescriptor var1) {
      this.initialSignatureDescriptor = var1;
   }

   public <R, D> R accept(DeclarationDescriptorVisitor<R, D> var1, D var2) {
      return var1.visitFunctionDescriptor(this, var2);
   }

   public FunctionDescriptor copy(DeclarationDescriptor var1, Modality var2, DescriptorVisibility var3, CallableMemberDescriptor.Kind var4, boolean var5) {
      FunctionDescriptor var6 = this.newCopyBuilder().setOwner(var1).setModality(var2).setVisibility(var3).setKind(var4).setCopyOverrides(var5).build();
      if (var6 == null) {
         $$$reportNull$$$0(26);
      }

      return var6;
   }

   protected abstract FunctionDescriptorImpl createSubstitutedCopy(DeclarationDescriptor var1, FunctionDescriptor var2, CallableMemberDescriptor.Kind var3, Name var4, Annotations var5, SourceElement var6);

   protected FunctionDescriptor doSubstitute(CopyConfiguration var1) {
      if (var1 == null) {
         $$$reportNull$$$0(25);
      }

      boolean[] var8 = new boolean[1];
      Annotations var4;
      if (var1.additionalAnnotations != null) {
         var4 = AnnotationsKt.composeAnnotations(this.getAnnotations(), var1.additionalAnnotations);
      } else {
         var4 = this.getAnnotations();
      }

      FunctionDescriptorImpl var6 = this.createSubstitutedCopy(var1.newOwner, var1.original, var1.kind, var1.name, var4, this.getSourceToUseForCopy(var1.preserveSourceElement, var1.original));
      List var14;
      if (var1.newTypeParameters == null) {
         var14 = this.getTypeParameters();
      } else {
         var14 = var1.newTypeParameters;
      }

      var8[0] |= var14.isEmpty() ^ true;
      ArrayList var9 = new ArrayList(var14.size());
      TypeSubstitutor var7 = DescriptorSubstitutor.substituteTypeParameters(var14, var1.substitution, var6, var9, var8);
      if (var7 == null) {
         return null;
      } else {
         ArrayList var10 = new ArrayList();
         boolean var2;
         boolean var3;
         KotlinType var5;
         if (!var1.newContextReceiverParameters.isEmpty()) {
            for(Iterator var11 = var1.newContextReceiverParameters.iterator(); var11.hasNext(); var8[0] = var2 | var3) {
               ReceiverParameterDescriptor var16 = (ReceiverParameterDescriptor)var11.next();
               var5 = var7.substitute(var16.getType(), Variance.IN_VARIANCE);
               if (var5 == null) {
                  return null;
               }

               var10.add(DescriptorFactory.createContextReceiverParameterForCallable(var6, var5, var16.getAnnotations()));
               var3 = var8[0];
               if (var5 != var16.getType()) {
                  var2 = true;
               } else {
                  var2 = false;
               }
            }
         }

         ReceiverParameterDescriptorImpl var17;
         if (var1.newExtensionReceiverParameter != null) {
            var5 = var7.substitute(var1.newExtensionReceiverParameter.getType(), Variance.IN_VARIANCE);
            if (var5 == null) {
               return null;
            }

            var17 = new ReceiverParameterDescriptorImpl(var6, new ExtensionReceiver(var6, var5, var1.newExtensionReceiverParameter.getValue()), var1.newExtensionReceiverParameter.getAnnotations());
            var3 = var8[0];
            if (var5 != var1.newExtensionReceiverParameter.getType()) {
               var2 = true;
            } else {
               var2 = false;
            }

            var8[0] = var2 | var3;
         } else {
            var17 = null;
         }

         ReceiverParameterDescriptor var15;
         if (var1.dispatchReceiverParameter != null) {
            var15 = var1.dispatchReceiverParameter.substitute(var7);
            if (var15 == null) {
               return null;
            }

            var3 = var8[0];
            if (var15 != var1.dispatchReceiverParameter) {
               var2 = true;
            } else {
               var2 = false;
            }

            var8[0] = var3 | var2;
         } else {
            var15 = null;
         }

         List var23 = getSubstitutedValueParameters(var6, var1.newValueParameterDescriptors, var7, var1.dropOriginalInContainingParts, var1.preserveSourceElement, var8);
         if (var23 == null) {
            return null;
         } else {
            KotlinType var12 = var7.substitute(var1.newReturnType, Variance.OUT_VARIANCE);
            if (var12 == null) {
               return null;
            } else {
               var3 = var8[0];
               if (var12 != var1.newReturnType) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               var8[0] = var3 | var2;
               if (!var8[0] && var1.justForTypeSubstitution) {
                  return this;
               } else {
                  var6.initialize(var17, var15, var10, var9, var23, var12, var1.newModality, var1.newVisibility);
                  var6.setOperator(this.isOperator);
                  var6.setInfix(this.isInfix);
                  var6.setExternal(this.isExternal);
                  var6.setInline(this.isInline);
                  var6.setTailrec(this.isTailrec);
                  var6.setSuspend(this.isSuspend);
                  var6.setExpect(this.isExpect);
                  var6.setActual(this.isActual);
                  var6.setHasStableParameterNames(this.hasStableParameterNames);
                  var6.setHiddenToOvercomeSignatureClash(var1.isHiddenToOvercomeSignatureClash);
                  var6.setHiddenForResolutionEverywhereBesideSupercalls(var1.isHiddenForResolutionEverywhereBesideSupercalls);
                  if (var1.newHasSynthesizedParameterNames != null) {
                     var3 = var1.newHasSynthesizedParameterNames;
                  } else {
                     var3 = this.hasSynthesizedParameterNames;
                  }

                  var6.setHasSynthesizedParameterNames(var3);
                  if (!var1.userDataMap.isEmpty() || this.userDataMap != null) {
                     Map var20 = var1.userDataMap;
                     Map var18 = this.userDataMap;
                     if (var18 != null) {
                        Iterator var22 = var18.entrySet().iterator();

                        while(var22.hasNext()) {
                           Map.Entry var19 = (Map.Entry)var22.next();
                           if (!var20.containsKey(var19.getKey())) {
                              var20.put(var19.getKey(), var19.getValue());
                           }
                        }
                     }

                     if (var20.size() == 1) {
                        var6.userDataMap = Collections.singletonMap(var20.keySet().iterator().next(), var20.values().iterator().next());
                     } else {
                        var6.userDataMap = var20;
                     }
                  }

                  if (var1.signatureChange || this.getInitialSignatureDescriptor() != null) {
                     Object var21;
                     if (this.getInitialSignatureDescriptor() != null) {
                        var21 = this.getInitialSignatureDescriptor();
                     } else {
                        var21 = this;
                     }

                     var6.setInitialSignatureDescriptor(((FunctionDescriptor)var21).substitute(var7));
                  }

                  if (var1.copyOverrides && !this.getOriginal().getOverriddenDescriptors().isEmpty()) {
                     if (var1.substitution.isEmpty()) {
                        Function0 var13 = this.lazyOverriddenFunctionsTask;
                        if (var13 != null) {
                           var6.lazyOverriddenFunctionsTask = var13;
                        } else {
                           var6.setOverriddenDescriptors(this.getOverriddenDescriptors());
                        }
                     } else {
                        var6.lazyOverriddenFunctionsTask = new Function0<Collection<FunctionDescriptor>>(this, var7) {
                           final FunctionDescriptorImpl this$0;
                           final TypeSubstitutor val$substitutor;

                           {
                              this.this$0 = var1;
                              this.val$substitutor = var2;
                           }

                           public Collection<FunctionDescriptor> invoke() {
                              SmartList var2 = new SmartList();
                              Iterator var1 = this.this$0.getOverriddenDescriptors().iterator();

                              while(var1.hasNext()) {
                                 var2.add(((FunctionDescriptor)var1.next()).substitute(this.val$substitutor));
                              }

                              return var2;
                           }
                        };
                     }
                  }

                  return var6;
               }
            }
         }
      }
   }

   public List<ReceiverParameterDescriptor> getContextReceiverParameters() {
      List var1 = this.contextReceiverParameters;
      if (var1 == null) {
         $$$reportNull$$$0(13);
      }

      return var1;
   }

   public ReceiverParameterDescriptor getDispatchReceiverParameter() {
      return this.dispatchReceiverParameter;
   }

   public ReceiverParameterDescriptor getExtensionReceiverParameter() {
      return this.extensionReceiverParameter;
   }

   public FunctionDescriptor getInitialSignatureDescriptor() {
      return this.initialSignatureDescriptor;
   }

   public CallableMemberDescriptor.Kind getKind() {
      CallableMemberDescriptor.Kind var1 = this.kind;
      if (var1 == null) {
         $$$reportNull$$$0(21);
      }

      return var1;
   }

   public Modality getModality() {
      Modality var1 = this.modality;
      if (var1 == null) {
         $$$reportNull$$$0(15);
      }

      return var1;
   }

   public FunctionDescriptor getOriginal() {
      FunctionDescriptor var1 = this.original;
      Object var2;
      if (var1 == this) {
         var2 = this;
      } else {
         var2 = var1.getOriginal();
      }

      if (var2 == null) {
         $$$reportNull$$$0(20);
      }

      return (FunctionDescriptor)var2;
   }

   public Collection<? extends FunctionDescriptor> getOverriddenDescriptors() {
      this.performOverriddenLazyCalculationIfNeeded();
      Object var1 = this.overriddenFunctions;
      if (var1 == null) {
         var1 = Collections.emptyList();
      }

      if (var1 == null) {
         $$$reportNull$$$0(14);
      }

      return (Collection)var1;
   }

   public KotlinType getReturnType() {
      return this.unsubstitutedReturnType;
   }

   public List<TypeParameterDescriptor> getTypeParameters() {
      List var1 = this.typeParameters;
      if (var1 != null) {
         if (var1 == null) {
            $$$reportNull$$$0(18);
         }

         return var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("typeParameters == null for ");
         var2.append(this);
         throw new IllegalStateException(var2.toString());
      }
   }

   public <V> V getUserData(CallableDescriptor.UserDataKey<V> var1) {
      Map var2 = this.userDataMap;
      return var2 == null ? null : var2.get(var1);
   }

   public List<ValueParameterDescriptor> getValueParameters() {
      List var1 = this.unsubstitutedValueParameters;
      if (var1 == null) {
         $$$reportNull$$$0(19);
      }

      return var1;
   }

   public DescriptorVisibility getVisibility() {
      DescriptorVisibility var1 = this.visibility;
      if (var1 == null) {
         $$$reportNull$$$0(16);
      }

      return var1;
   }

   public boolean hasStableParameterNames() {
      return this.hasStableParameterNames;
   }

   public boolean hasSynthesizedParameterNames() {
      return this.hasSynthesizedParameterNames;
   }

   public FunctionDescriptorImpl initialize(ReceiverParameterDescriptor var1, ReceiverParameterDescriptor var2, List<ReceiverParameterDescriptor> var3, List<? extends TypeParameterDescriptor> var4, List<ValueParameterDescriptor> var5, KotlinType var6, Modality var7, DescriptorVisibility var8) {
      if (var3 == null) {
         $$$reportNull$$$0(5);
      }

      if (var4 == null) {
         $$$reportNull$$$0(6);
      }

      if (var5 == null) {
         $$$reportNull$$$0(7);
      }

      if (var8 == null) {
         $$$reportNull$$$0(8);
      }

      this.typeParameters = CollectionsKt.toList(var4);
      this.unsubstitutedValueParameters = CollectionsKt.toList(var5);
      this.unsubstitutedReturnType = var6;
      this.modality = var7;
      this.visibility = var8;
      this.extensionReceiverParameter = var1;
      this.dispatchReceiverParameter = var2;
      this.contextReceiverParameters = var3;
      byte var11 = 0;
      int var9 = 0;

      while(true) {
         int var10 = var11;
         StringBuilder var14;
         if (var9 >= var4.size()) {
            while(var10 < var5.size()) {
               ValueParameterDescriptor var13 = (ValueParameterDescriptor)var5.get(var10);
               if (var13.getIndex() != var10 + 0) {
                  var14 = new StringBuilder();
                  var14.append(var13);
                  var14.append("index is ");
                  var14.append(var13.getIndex());
                  var14.append(" but position is ");
                  var14.append(var10);
                  throw new IllegalStateException(var14.toString());
               }

               ++var10;
            }

            return this;
         }

         TypeParameterDescriptor var12 = (TypeParameterDescriptor)var4.get(var9);
         if (var12.getIndex() != var9) {
            var14 = new StringBuilder();
            var14.append(var12);
            var14.append(" index is ");
            var14.append(var12.getIndex());
            var14.append(" but position is ");
            var14.append(var9);
            throw new IllegalStateException(var14.toString());
         }

         ++var9;
      }
   }

   public boolean isActual() {
      return this.isActual;
   }

   public boolean isExpect() {
      return this.isExpect;
   }

   public boolean isExternal() {
      return this.isExternal;
   }

   public boolean isHiddenForResolutionEverywhereBesideSupercalls() {
      return this.isHiddenForResolutionEverywhereBesideSupercalls;
   }

   public boolean isHiddenToOvercomeSignatureClash() {
      return this.isHiddenToOvercomeSignatureClash;
   }

   public boolean isInfix() {
      if (this.isInfix) {
         return true;
      } else {
         Iterator var1 = this.getOriginal().getOverriddenDescriptors().iterator();

         do {
            if (!var1.hasNext()) {
               return false;
            }
         } while(!((FunctionDescriptor)var1.next()).isInfix());

         return true;
      }
   }

   public boolean isInline() {
      return this.isInline;
   }

   public boolean isOperator() {
      if (this.isOperator) {
         return true;
      } else {
         Iterator var1 = this.getOriginal().getOverriddenDescriptors().iterator();

         do {
            if (!var1.hasNext()) {
               return false;
            }
         } while(!((FunctionDescriptor)var1.next()).isOperator());

         return true;
      }
   }

   public boolean isSuspend() {
      return this.isSuspend;
   }

   public boolean isTailrec() {
      return this.isTailrec;
   }

   public FunctionDescriptor.CopyBuilder<? extends FunctionDescriptor> newCopyBuilder() {
      CopyConfiguration var1 = this.newCopyBuilder(TypeSubstitutor.EMPTY);
      if (var1 == null) {
         $$$reportNull$$$0(23);
      }

      return var1;
   }

   protected CopyConfiguration newCopyBuilder(TypeSubstitutor var1) {
      if (var1 == null) {
         $$$reportNull$$$0(24);
      }

      return new CopyConfiguration(this, var1.getSubstitution(), this.getContainingDeclaration(), this.getModality(), this.getVisibility(), this.getKind(), this.getValueParameters(), this.getContextReceiverParameters(), this.getExtensionReceiverParameter(), this.getReturnType(), (Name)null);
   }

   public <V> void putInUserDataMap(CallableDescriptor.UserDataKey<V> var1, Object var2) {
      if (this.userDataMap == null) {
         this.userDataMap = new LinkedHashMap();
      }

      this.userDataMap.put(var1, var2);
   }

   public void setActual(boolean var1) {
      this.isActual = var1;
   }

   public void setExpect(boolean var1) {
      this.isExpect = var1;
   }

   public void setExternal(boolean var1) {
      this.isExternal = var1;
   }

   public void setHasStableParameterNames(boolean var1) {
      this.hasStableParameterNames = var1;
   }

   public void setHasSynthesizedParameterNames(boolean var1) {
      this.hasSynthesizedParameterNames = var1;
   }

   public void setInfix(boolean var1) {
      this.isInfix = var1;
   }

   public void setInline(boolean var1) {
      this.isInline = var1;
   }

   public void setOperator(boolean var1) {
      this.isOperator = var1;
   }

   public void setOverriddenDescriptors(Collection<? extends CallableMemberDescriptor> var1) {
      if (var1 == null) {
         $$$reportNull$$$0(17);
      }

      this.overriddenFunctions = var1;
      Iterator var2 = var1.iterator();

      while(var2.hasNext()) {
         if (((FunctionDescriptor)var2.next()).isHiddenForResolutionEverywhereBesideSupercalls()) {
            this.isHiddenForResolutionEverywhereBesideSupercalls = true;
            break;
         }
      }

   }

   public void setReturnType(KotlinType var1) {
      if (var1 == null) {
         $$$reportNull$$$0(11);
      }

      this.unsubstitutedReturnType = var1;
   }

   public void setSuspend(boolean var1) {
      this.isSuspend = var1;
   }

   public void setTailrec(boolean var1) {
      this.isTailrec = var1;
   }

   public void setVisibility(DescriptorVisibility var1) {
      if (var1 == null) {
         $$$reportNull$$$0(10);
      }

      this.visibility = var1;
   }

   public FunctionDescriptor substitute(TypeSubstitutor var1) {
      if (var1 == null) {
         $$$reportNull$$$0(22);
      }

      return (FunctionDescriptor)(var1.isEmpty() ? this : this.newCopyBuilder(var1).setOriginal(this.getOriginal()).setPreserveSourceElement().setJustForTypeSubstitution(true).build());
   }

   public class CopyConfiguration implements FunctionDescriptor.CopyBuilder<FunctionDescriptor> {
      private Annotations additionalAnnotations;
      protected boolean copyOverrides;
      protected ReceiverParameterDescriptor dispatchReceiverParameter;
      protected boolean dropOriginalInContainingParts;
      private boolean isHiddenForResolutionEverywhereBesideSupercalls;
      private boolean isHiddenToOvercomeSignatureClash;
      protected boolean justForTypeSubstitution;
      protected CallableMemberDescriptor.Kind kind;
      protected Name name;
      protected List<ReceiverParameterDescriptor> newContextReceiverParameters;
      protected ReceiverParameterDescriptor newExtensionReceiverParameter;
      private Boolean newHasSynthesizedParameterNames;
      protected Modality newModality;
      protected DeclarationDescriptor newOwner;
      protected KotlinType newReturnType;
      private List<TypeParameterDescriptor> newTypeParameters;
      protected List<ValueParameterDescriptor> newValueParameterDescriptors;
      protected DescriptorVisibility newVisibility;
      protected FunctionDescriptor original;
      protected boolean preserveSourceElement;
      protected boolean signatureChange;
      protected TypeSubstitution substitution;
      final FunctionDescriptorImpl this$0;
      private Map<CallableDescriptor.UserDataKey<?>, Object> userDataMap;

      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         String var2;
         switch (var0) {
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
               var2 = "@NotNull method %s.%s must not return null";
               break;
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
               var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
         }

         byte var1;
         switch (var0) {
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
               var1 = 2;
               break;
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
               var1 = 3;
         }

         Object[] var3 = new Object[var1];
         switch (var0) {
            case 1:
               var3[0] = "newOwner";
               break;
            case 2:
               var3[0] = "newModality";
               break;
            case 3:
               var3[0] = "newVisibility";
               break;
            case 4:
            case 14:
               var3[0] = "kind";
               break;
            case 5:
               var3[0] = "newValueParameterDescriptors";
               break;
            case 6:
               var3[0] = "newContextReceiverParameters";
               break;
            case 7:
               var3[0] = "newReturnType";
               break;
            case 8:
               var3[0] = "owner";
               break;
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
               var3[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
               break;
            case 10:
               var3[0] = "modality";
               break;
            case 12:
               var3[0] = "visibility";
               break;
            case 17:
               var3[0] = "name";
               break;
            case 19:
            case 21:
               var3[0] = "parameters";
               break;
            case 23:
               var3[0] = "type";
               break;
            case 25:
               var3[0] = "contextReceiverParameters";
               break;
            case 35:
               var3[0] = "additionalAnnotations";
               break;
            case 37:
            default:
               var3[0] = "substitution";
               break;
            case 39:
               var3[0] = "userDataKey";
         }

         switch (var0) {
            case 9:
               var3[1] = "setOwner";
               break;
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
               var3[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
               break;
            case 11:
               var3[1] = "setModality";
               break;
            case 13:
               var3[1] = "setVisibility";
               break;
            case 15:
               var3[1] = "setKind";
               break;
            case 16:
               var3[1] = "setCopyOverrides";
               break;
            case 18:
               var3[1] = "setName";
               break;
            case 20:
               var3[1] = "setValueParameters";
               break;
            case 22:
               var3[1] = "setTypeParameters";
               break;
            case 24:
               var3[1] = "setReturnType";
               break;
            case 26:
               var3[1] = "setContextReceiverParameters";
               break;
            case 27:
               var3[1] = "setExtensionReceiverParameter";
               break;
            case 28:
               var3[1] = "setDispatchReceiverParameter";
               break;
            case 29:
               var3[1] = "setOriginal";
               break;
            case 30:
               var3[1] = "setSignatureChange";
               break;
            case 31:
               var3[1] = "setPreserveSourceElement";
               break;
            case 32:
               var3[1] = "setDropOriginalInContainingParts";
               break;
            case 33:
               var3[1] = "setHiddenToOvercomeSignatureClash";
               break;
            case 34:
               var3[1] = "setHiddenForResolutionEverywhereBesideSupercalls";
               break;
            case 36:
               var3[1] = "setAdditionalAnnotations";
               break;
            case 38:
               var3[1] = "setSubstitution";
               break;
            case 40:
               var3[1] = "putUserData";
               break;
            case 41:
               var3[1] = "getSubstitution";
               break;
            case 42:
               var3[1] = "setJustForTypeSubstitution";
         }

         switch (var0) {
            case 8:
               var3[2] = "setOwner";
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
               break;
            case 10:
               var3[2] = "setModality";
               break;
            case 12:
               var3[2] = "setVisibility";
               break;
            case 14:
               var3[2] = "setKind";
               break;
            case 17:
               var3[2] = "setName";
               break;
            case 19:
               var3[2] = "setValueParameters";
               break;
            case 21:
               var3[2] = "setTypeParameters";
               break;
            case 23:
               var3[2] = "setReturnType";
               break;
            case 25:
               var3[2] = "setContextReceiverParameters";
               break;
            case 35:
               var3[2] = "setAdditionalAnnotations";
               break;
            case 37:
               var3[2] = "setSubstitution";
               break;
            case 39:
               var3[2] = "putUserData";
               break;
            default:
               var3[2] = "<init>";
         }

         var2 = String.format(var2, var3);
         Object var4;
         switch (var0) {
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
               var4 = new IllegalStateException(var2);
               break;
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
               var4 = new IllegalArgumentException(var2);
         }

         throw var4;
      }

      public CopyConfiguration(FunctionDescriptorImpl var1, TypeSubstitution var2, DeclarationDescriptor var3, Modality var4, DescriptorVisibility var5, CallableMemberDescriptor.Kind var6, List var7, List var8, ReceiverParameterDescriptor var9, KotlinType var10, Name var11) {
         if (var2 == null) {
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

         if (var6 == null) {
            $$$reportNull$$$0(4);
         }

         if (var7 == null) {
            $$$reportNull$$$0(5);
         }

         if (var8 == null) {
            $$$reportNull$$$0(6);
         }

         if (var10 == null) {
            $$$reportNull$$$0(7);
         }

         this.this$0 = var1;
         super();
         this.original = null;
         this.dispatchReceiverParameter = var1.dispatchReceiverParameter;
         this.copyOverrides = true;
         this.signatureChange = false;
         this.preserveSourceElement = false;
         this.dropOriginalInContainingParts = false;
         this.isHiddenToOvercomeSignatureClash = var1.isHiddenToOvercomeSignatureClash();
         this.newTypeParameters = null;
         this.additionalAnnotations = null;
         this.isHiddenForResolutionEverywhereBesideSupercalls = var1.isHiddenForResolutionEverywhereBesideSupercalls();
         this.userDataMap = new LinkedHashMap();
         this.newHasSynthesizedParameterNames = null;
         this.justForTypeSubstitution = false;
         this.substitution = var2;
         this.newOwner = var3;
         this.newModality = var4;
         this.newVisibility = var5;
         this.kind = var6;
         this.newValueParameterDescriptors = var7;
         this.newContextReceiverParameters = var8;
         this.newExtensionReceiverParameter = var9;
         this.newReturnType = var10;
         this.name = var11;
      }

      public FunctionDescriptor build() {
         return this.this$0.doSubstitute(this);
      }

      public <V> FunctionDescriptor.CopyBuilder<FunctionDescriptor> putUserData(CallableDescriptor.UserDataKey<V> var1, V var2) {
         if (var1 == null) {
            $$$reportNull$$$0(39);
         }

         this.userDataMap.put(var1, var2);
         return this;
      }

      public CopyConfiguration setAdditionalAnnotations(Annotations var1) {
         if (var1 == null) {
            $$$reportNull$$$0(35);
         }

         this.additionalAnnotations = var1;
         return this;
      }

      public CopyConfiguration setCopyOverrides(boolean var1) {
         this.copyOverrides = var1;
         return this;
      }

      public CopyConfiguration setDispatchReceiverParameter(ReceiverParameterDescriptor var1) {
         this.dispatchReceiverParameter = var1;
         return this;
      }

      public CopyConfiguration setDropOriginalInContainingParts() {
         this.dropOriginalInContainingParts = true;
         return this;
      }

      public CopyConfiguration setExtensionReceiverParameter(ReceiverParameterDescriptor var1) {
         this.newExtensionReceiverParameter = var1;
         return this;
      }

      public CopyConfiguration setHasSynthesizedParameterNames(boolean var1) {
         this.newHasSynthesizedParameterNames = var1;
         return this;
      }

      public CopyConfiguration setHiddenForResolutionEverywhereBesideSupercalls() {
         this.isHiddenForResolutionEverywhereBesideSupercalls = true;
         return this;
      }

      public CopyConfiguration setHiddenToOvercomeSignatureClash() {
         this.isHiddenToOvercomeSignatureClash = true;
         return this;
      }

      public CopyConfiguration setJustForTypeSubstitution(boolean var1) {
         this.justForTypeSubstitution = var1;
         return this;
      }

      public CopyConfiguration setKind(CallableMemberDescriptor.Kind var1) {
         if (var1 == null) {
            $$$reportNull$$$0(14);
         }

         this.kind = var1;
         return this;
      }

      public CopyConfiguration setModality(Modality var1) {
         if (var1 == null) {
            $$$reportNull$$$0(10);
         }

         this.newModality = var1;
         return this;
      }

      public CopyConfiguration setName(Name var1) {
         if (var1 == null) {
            $$$reportNull$$$0(17);
         }

         this.name = var1;
         return this;
      }

      public CopyConfiguration setOriginal(CallableMemberDescriptor var1) {
         this.original = (FunctionDescriptor)var1;
         return this;
      }

      public CopyConfiguration setOwner(DeclarationDescriptor var1) {
         if (var1 == null) {
            $$$reportNull$$$0(8);
         }

         this.newOwner = var1;
         return this;
      }

      public CopyConfiguration setPreserveSourceElement() {
         this.preserveSourceElement = true;
         return this;
      }

      public CopyConfiguration setReturnType(KotlinType var1) {
         if (var1 == null) {
            $$$reportNull$$$0(23);
         }

         this.newReturnType = var1;
         return this;
      }

      public CopyConfiguration setSignatureChange() {
         this.signatureChange = true;
         return this;
      }

      public CopyConfiguration setSubstitution(TypeSubstitution var1) {
         if (var1 == null) {
            $$$reportNull$$$0(37);
         }

         this.substitution = var1;
         return this;
      }

      public CopyConfiguration setTypeParameters(List<TypeParameterDescriptor> var1) {
         if (var1 == null) {
            $$$reportNull$$$0(21);
         }

         this.newTypeParameters = var1;
         return this;
      }

      public CopyConfiguration setValueParameters(List<ValueParameterDescriptor> var1) {
         if (var1 == null) {
            $$$reportNull$$$0(19);
         }

         this.newValueParameterDescriptors = var1;
         return this;
      }

      public CopyConfiguration setVisibility(DescriptorVisibility var1) {
         if (var1 == null) {
            $$$reportNull$$$0(12);
         }

         this.newVisibility = var1;
         return this;
      }
   }
}
