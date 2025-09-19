package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.ClassTypeConstructorImpl;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public class EnumEntrySyntheticClassDescriptor extends ClassDescriptorBase {
   static final boolean $assertionsDisabled = false;
   private final Annotations annotations;
   private final NotNullLazyValue<Set<Name>> enumMemberNames;
   private final MemberScope scope;
   private final TypeConstructor typeConstructor;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      switch (var0) {
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
         case 20:
         case 21:
         case 22:
         case 23:
            var2 = "@NotNull method %s.%s must not return null";
            break;
         default:
            var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      }

      byte var1;
      switch (var0) {
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
         case 20:
         case 21:
         case 22:
         case 23:
            var1 = 2;
            break;
         default:
            var1 = 3;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
            var3[0] = "enumClass";
            break;
         case 2:
         case 9:
            var3[0] = "name";
            break;
         case 3:
         case 10:
            var3[0] = "enumMemberNames";
            break;
         case 4:
         case 11:
            var3[0] = "annotations";
            break;
         case 5:
         case 12:
            var3[0] = "source";
            break;
         case 6:
         default:
            var3[0] = "storageManager";
            break;
         case 7:
            var3[0] = "containingClass";
            break;
         case 8:
            var3[0] = "supertype";
            break;
         case 13:
            var3[0] = "kotlinTypeRefiner";
            break;
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
         case 20:
         case 21:
         case 22:
         case 23:
            var3[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
      }

      switch (var0) {
         case 14:
            var3[1] = "getUnsubstitutedMemberScope";
            break;
         case 15:
            var3[1] = "getStaticScope";
            break;
         case 16:
            var3[1] = "getConstructors";
            break;
         case 17:
            var3[1] = "getTypeConstructor";
            break;
         case 18:
            var3[1] = "getKind";
            break;
         case 19:
            var3[1] = "getModality";
            break;
         case 20:
            var3[1] = "getVisibility";
            break;
         case 21:
            var3[1] = "getAnnotations";
            break;
         case 22:
            var3[1] = "getDeclaredTypeParameters";
            break;
         case 23:
            var3[1] = "getSealedSubclasses";
            break;
         default:
            var3[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
      }

      switch (var0) {
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
            var3[2] = "<init>";
            break;
         case 13:
            var3[2] = "getUnsubstitutedMemberScope";
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
         case 20:
         case 21:
         case 22:
         case 23:
            break;
         default:
            var3[2] = "create";
      }

      var2 = String.format(var2, var3);
      Object var4;
      switch (var0) {
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
         case 20:
         case 21:
         case 22:
         case 23:
            var4 = new IllegalStateException(var2);
            break;
         default:
            var4 = new IllegalArgumentException(var2);
      }

      throw var4;
   }

   private EnumEntrySyntheticClassDescriptor(StorageManager var1, ClassDescriptor var2, KotlinType var3, Name var4, NotNullLazyValue<Set<Name>> var5, Annotations var6, SourceElement var7) {
      if (var1 == null) {
         $$$reportNull$$$0(6);
      }

      if (var2 == null) {
         $$$reportNull$$$0(7);
      }

      if (var3 == null) {
         $$$reportNull$$$0(8);
      }

      if (var4 == null) {
         $$$reportNull$$$0(9);
      }

      if (var5 == null) {
         $$$reportNull$$$0(10);
      }

      if (var6 == null) {
         $$$reportNull$$$0(11);
      }

      if (var7 == null) {
         $$$reportNull$$$0(12);
      }

      super(var1, var2, var4, var7, false);
      this.annotations = var6;
      this.typeConstructor = new ClassTypeConstructorImpl(this, Collections.emptyList(), Collections.singleton(var3), var1);
      this.scope = new EnumEntryScope(this, var1);
      this.enumMemberNames = var5;
   }

   public static EnumEntrySyntheticClassDescriptor create(StorageManager var0, ClassDescriptor var1, Name var2, NotNullLazyValue<Set<Name>> var3, Annotations var4, SourceElement var5) {
      if (var0 == null) {
         $$$reportNull$$$0(0);
      }

      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      if (var2 == null) {
         $$$reportNull$$$0(2);
      }

      if (var3 == null) {
         $$$reportNull$$$0(3);
      }

      if (var4 == null) {
         $$$reportNull$$$0(4);
      }

      if (var5 == null) {
         $$$reportNull$$$0(5);
      }

      return new EnumEntrySyntheticClassDescriptor(var0, var1, var1.getDefaultType(), var2, var3, var4, var5);
   }

   public Annotations getAnnotations() {
      Annotations var1 = this.annotations;
      if (var1 == null) {
         $$$reportNull$$$0(21);
      }

      return var1;
   }

   public ClassDescriptor getCompanionObjectDescriptor() {
      return null;
   }

   public Collection<ClassConstructorDescriptor> getConstructors() {
      List var1 = Collections.emptyList();
      if (var1 == null) {
         $$$reportNull$$$0(16);
      }

      return var1;
   }

   public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
      List var1 = Collections.emptyList();
      if (var1 == null) {
         $$$reportNull$$$0(22);
      }

      return var1;
   }

   public ClassKind getKind() {
      ClassKind var1 = ClassKind.ENUM_ENTRY;
      if (var1 == null) {
         $$$reportNull$$$0(18);
      }

      return var1;
   }

   public Modality getModality() {
      Modality var1 = Modality.FINAL;
      if (var1 == null) {
         $$$reportNull$$$0(19);
      }

      return var1;
   }

   public Collection<ClassDescriptor> getSealedSubclasses() {
      List var1 = Collections.emptyList();
      if (var1 == null) {
         $$$reportNull$$$0(23);
      }

      return var1;
   }

   public MemberScope getStaticScope() {
      MemberScope.Empty var1 = MemberScope.Empty.INSTANCE;
      if (var1 == null) {
         $$$reportNull$$$0(15);
      }

      return var1;
   }

   public TypeConstructor getTypeConstructor() {
      TypeConstructor var1 = this.typeConstructor;
      if (var1 == null) {
         $$$reportNull$$$0(17);
      }

      return var1;
   }

   public MemberScope getUnsubstitutedMemberScope(KotlinTypeRefiner var1) {
      if (var1 == null) {
         $$$reportNull$$$0(13);
      }

      MemberScope var2 = this.scope;
      if (var2 == null) {
         $$$reportNull$$$0(14);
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
      DescriptorVisibility var1 = DescriptorVisibilities.PUBLIC;
      if (var1 == null) {
         $$$reportNull$$$0(20);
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
      return false;
   }

   public boolean isValue() {
      return false;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("enum entry ");
      var1.append(this.getName());
      return var1.toString();
   }

   private class EnumEntryScope extends MemberScopeImpl {
      static final boolean $assertionsDisabled = false;
      private final NotNullLazyValue<Collection<DeclarationDescriptor>> allDescriptors;
      private final MemoizedFunctionToNotNull<Name, Collection<? extends SimpleFunctionDescriptor>> functions;
      private final MemoizedFunctionToNotNull<Name, Collection<? extends PropertyDescriptor>> properties;
      final EnumEntrySyntheticClassDescriptor this$0;

      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         String var2;
         label99: {
            if (var0 != 3 && var0 != 7 && var0 != 9 && var0 != 12) {
               switch (var0) {
                  case 15:
                  case 16:
                  case 17:
                  case 18:
                  case 19:
                     break;
                  default:
                     var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                     break label99;
               }
            }

            var2 = "@NotNull method %s.%s must not return null";
         }

         byte var1;
         label89: {
            if (var0 != 3 && var0 != 7 && var0 != 9 && var0 != 12) {
               switch (var0) {
                  case 15:
                  case 16:
                  case 17:
                  case 18:
                  case 19:
                     break;
                  default:
                     var1 = 3;
                     break label89;
               }
            }

            var1 = 2;
         }

         Object[] var3 = new Object[var1];
         switch (var0) {
            case 1:
            case 4:
            case 5:
            case 8:
            case 10:
               var3[0] = "name";
               break;
            case 2:
            case 6:
               var3[0] = "location";
               break;
            case 3:
            case 7:
            case 9:
            case 12:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
               var3[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
               break;
            case 11:
               var3[0] = "fromSupertypes";
               break;
            case 13:
               var3[0] = "kindFilter";
               break;
            case 14:
               var3[0] = "nameFilter";
               break;
            case 20:
               var3[0] = "p";
               break;
            default:
               var3[0] = "storageManager";
         }

         if (var0 != 3) {
            if (var0 != 7) {
               if (var0 != 9) {
                  if (var0 != 12) {
                     switch (var0) {
                        case 15:
                           var3[1] = "getContributedDescriptors";
                           break;
                        case 16:
                           var3[1] = "computeAllDeclarations";
                           break;
                        case 17:
                           var3[1] = "getFunctionNames";
                           break;
                        case 18:
                           var3[1] = "getClassifierNames";
                           break;
                        case 19:
                           var3[1] = "getVariableNames";
                           break;
                        default:
                           var3[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                     }
                  } else {
                     var3[1] = "resolveFakeOverrides";
                  }
               } else {
                  var3[1] = "getSupertypeScope";
               }
            } else {
               var3[1] = "getContributedFunctions";
            }
         } else {
            var3[1] = "getContributedVariables";
         }

         switch (var0) {
            case 1:
            case 2:
               var3[2] = "getContributedVariables";
            case 3:
            case 7:
            case 9:
            case 12:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
               break;
            case 4:
               var3[2] = "computeProperties";
               break;
            case 5:
            case 6:
               var3[2] = "getContributedFunctions";
               break;
            case 8:
               var3[2] = "computeFunctions";
               break;
            case 10:
            case 11:
               var3[2] = "resolveFakeOverrides";
               break;
            case 13:
            case 14:
               var3[2] = "getContributedDescriptors";
               break;
            case 20:
               var3[2] = "printScopeStructure";
               break;
            default:
               var3[2] = "<init>";
         }

         var2 = String.format(var2, var3);
         Object var4;
         if (var0 != 3 && var0 != 7 && var0 != 9 && var0 != 12) {
            switch (var0) {
               case 15:
               case 16:
               case 17:
               case 18:
               case 19:
                  break;
               default:
                  var4 = new IllegalArgumentException(var2);
                  throw var4;
            }
         }

         var4 = new IllegalStateException(var2);
         throw var4;
      }

      public EnumEntryScope(EnumEntrySyntheticClassDescriptor var1, StorageManager var2) {
         if (var2 == null) {
            $$$reportNull$$$0(0);
         }

         this.this$0 = var1;
         super();
         this.functions = var2.createMemoizedFunction(new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>(this, var1) {
            final EnumEntryScope this$1;
            final EnumEntrySyntheticClassDescriptor val$this$0;

            {
               this.this$1 = var1;
               this.val$this$0 = var2;
            }

            public Collection<? extends SimpleFunctionDescriptor> invoke(Name var1) {
               return this.this$1.computeFunctions(var1);
            }
         });
         this.properties = var2.createMemoizedFunction(new Function1<Name, Collection<? extends PropertyDescriptor>>(this, var1) {
            final EnumEntryScope this$1;
            final EnumEntrySyntheticClassDescriptor val$this$0;

            {
               this.this$1 = var1;
               this.val$this$0 = var2;
            }

            public Collection<? extends PropertyDescriptor> invoke(Name var1) {
               return this.this$1.computeProperties(var1);
            }
         });
         this.allDescriptors = var2.createLazyValue(new Function0<Collection<DeclarationDescriptor>>(this, var1) {
            final EnumEntryScope this$1;
            final EnumEntrySyntheticClassDescriptor val$this$0;

            {
               this.this$1 = var1;
               this.val$this$0 = var2;
            }

            public Collection<DeclarationDescriptor> invoke() {
               return this.this$1.computeAllDeclarations();
            }
         });
      }

      private Collection<DeclarationDescriptor> computeAllDeclarations() {
         HashSet var3 = new HashSet();
         Iterator var2 = ((Set)this.this$0.enumMemberNames.invoke()).iterator();

         while(var2.hasNext()) {
            Name var1 = (Name)var2.next();
            var3.addAll(this.getContributedFunctions(var1, NoLookupLocation.FOR_NON_TRACKED_SCOPE));
            var3.addAll(this.getContributedVariables(var1, NoLookupLocation.FOR_NON_TRACKED_SCOPE));
         }

         return var3;
      }

      private Collection<? extends SimpleFunctionDescriptor> computeFunctions(Name var1) {
         if (var1 == null) {
            $$$reportNull$$$0(8);
         }

         return this.resolveFakeOverrides(var1, this.getSupertypeScope().getContributedFunctions(var1, NoLookupLocation.FOR_NON_TRACKED_SCOPE));
      }

      private Collection<? extends PropertyDescriptor> computeProperties(Name var1) {
         if (var1 == null) {
            $$$reportNull$$$0(4);
         }

         return this.resolveFakeOverrides(var1, this.getSupertypeScope().getContributedVariables(var1, NoLookupLocation.FOR_NON_TRACKED_SCOPE));
      }

      private MemberScope getSupertypeScope() {
         MemberScope var1 = ((KotlinType)this.this$0.getTypeConstructor().getSupertypes().iterator().next()).getMemberScope();
         if (var1 == null) {
            $$$reportNull$$$0(9);
         }

         return var1;
      }

      private <D extends CallableMemberDescriptor> Collection<? extends D> resolveFakeOverrides(Name var1, Collection<? extends D> var2) {
         if (var1 == null) {
            $$$reportNull$$$0(10);
         }

         if (var2 == null) {
            $$$reportNull$$$0(11);
         }

         LinkedHashSet var3 = new LinkedHashSet();
         OverridingUtil.DEFAULT.generateOverridesInFunctionGroup(var1, var2, Collections.emptySet(), this.this$0, new NonReportingOverrideStrategy(this, var3) {
            final EnumEntryScope this$1;
            final Set val$result;

            // $FF: synthetic method
            private static void $$$reportNull$$$0(int var0) {
               Object[] var1 = new Object[3];
               if (var0 != 1) {
                  if (var0 != 2) {
                     var1[0] = "fakeOverride";
                  } else {
                     var1[0] = "fromCurrent";
                  }
               } else {
                  var1[0] = "fromSuper";
               }

               var1[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope$4";
               if (var0 != 1 && var0 != 2) {
                  var1[2] = "addFakeOverride";
               } else {
                  var1[2] = "conflict";
               }

               throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
            }

            {
               this.this$1 = var1;
               this.val$result = var2;
            }

            public void addFakeOverride(CallableMemberDescriptor var1) {
               if (var1 == null) {
                  $$$reportNull$$$0(0);
               }

               OverridingUtil.resolveUnknownVisibilityForMember(var1, (Function1)null);
               this.val$result.add(var1);
            }

            protected void conflict(CallableMemberDescriptor var1, CallableMemberDescriptor var2) {
               if (var1 == null) {
                  $$$reportNull$$$0(1);
               }

               if (var2 == null) {
                  $$$reportNull$$$0(2);
               }

            }
         });
         return var3;
      }

      public Set<Name> getClassifierNames() {
         Set var1 = Collections.emptySet();
         if (var1 == null) {
            $$$reportNull$$$0(18);
         }

         return var1;
      }

      public Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
         if (var1 == null) {
            $$$reportNull$$$0(13);
         }

         if (var2 == null) {
            $$$reportNull$$$0(14);
         }

         Collection var3 = (Collection)this.allDescriptors.invoke();
         if (var3 == null) {
            $$$reportNull$$$0(15);
         }

         return var3;
      }

      public Collection<? extends SimpleFunctionDescriptor> getContributedFunctions(Name var1, LookupLocation var2) {
         if (var1 == null) {
            $$$reportNull$$$0(5);
         }

         if (var2 == null) {
            $$$reportNull$$$0(6);
         }

         Collection var3 = (Collection)this.functions.invoke(var1);
         if (var3 == null) {
            $$$reportNull$$$0(7);
         }

         return var3;
      }

      public Collection<? extends PropertyDescriptor> getContributedVariables(Name var1, LookupLocation var2) {
         if (var1 == null) {
            $$$reportNull$$$0(1);
         }

         if (var2 == null) {
            $$$reportNull$$$0(2);
         }

         Collection var3 = (Collection)this.properties.invoke(var1);
         if (var3 == null) {
            $$$reportNull$$$0(3);
         }

         return var3;
      }

      public Set<Name> getFunctionNames() {
         Set var1 = (Set)this.this$0.enumMemberNames.invoke();
         if (var1 == null) {
            $$$reportNull$$$0(17);
         }

         return var1;
      }

      public Set<Name> getVariableNames() {
         Set var1 = (Set)this.this$0.enumMemberNames.invoke();
         if (var1 == null) {
            $$$reportNull$$$0(19);
         }

         return var1;
      }
   }
}
