package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.InnerClassesScopeWrapper;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.SubstitutingScope;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public abstract class AbstractClassDescriptor extends ModuleAwareClassDescriptor {
   static final boolean $assertionsDisabled = false;
   protected final NotNullLazyValue<SimpleType> defaultType;
   private final Name name;
   private final NotNullLazyValue<ReceiverParameterDescriptor> thisAsReceiverParameter;
   private final NotNullLazyValue<MemberScope> unsubstitutedInnerClassesScope;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      if (var0 != 2 && var0 != 3 && var0 != 4 && var0 != 5 && var0 != 6 && var0 != 9 && var0 != 12 && var0 != 14 && var0 != 16 && var0 != 17 && var0 != 19 && var0 != 20) {
         var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      } else {
         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      if (var0 != 2 && var0 != 3 && var0 != 4 && var0 != 5 && var0 != 6 && var0 != 9 && var0 != 12 && var0 != 14 && var0 != 16 && var0 != 17 && var0 != 19 && var0 != 20) {
         var1 = 3;
      } else {
         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
            var3[0] = "name";
            break;
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 9:
         case 12:
         case 14:
         case 16:
         case 17:
         case 19:
         case 20:
            var3[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
            break;
         case 7:
         case 13:
            var3[0] = "typeArguments";
            break;
         case 8:
         case 11:
            var3[0] = "kotlinTypeRefiner";
            break;
         case 10:
         case 15:
            var3[0] = "typeSubstitution";
            break;
         case 18:
            var3[0] = "substitutor";
            break;
         default:
            var3[0] = "storageManager";
      }

      if (var0 != 2) {
         if (var0 != 3) {
            if (var0 != 4) {
               if (var0 != 5) {
                  if (var0 != 6) {
                     if (var0 != 9 && var0 != 12 && var0 != 14 && var0 != 16) {
                        if (var0 != 17) {
                           if (var0 != 19) {
                              if (var0 != 20) {
                                 var3[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                              } else {
                                 var3[1] = "getDefaultType";
                              }
                           } else {
                              var3[1] = "substitute";
                           }
                        } else {
                           var3[1] = "getUnsubstitutedMemberScope";
                        }
                     } else {
                        var3[1] = "getMemberScope";
                     }
                  } else {
                     var3[1] = "getContextReceivers";
                  }
               } else {
                  var3[1] = "getThisAsReceiverParameter";
               }
            } else {
               var3[1] = "getUnsubstitutedInnerClassesScope";
            }
         } else {
            var3[1] = "getOriginal";
         }
      } else {
         var3[1] = "getName";
      }

      switch (var0) {
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 9:
         case 12:
         case 14:
         case 16:
         case 17:
         case 19:
         case 20:
            break;
         case 7:
         case 8:
         case 10:
         case 11:
         case 13:
         case 15:
            var3[2] = "getMemberScope";
            break;
         case 18:
            var3[2] = "substitute";
            break;
         default:
            var3[2] = "<init>";
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 2 && var0 != 3 && var0 != 4 && var0 != 5 && var0 != 6 && var0 != 9 && var0 != 12 && var0 != 14 && var0 != 16 && var0 != 17 && var0 != 19 && var0 != 20) {
         var4 = new IllegalArgumentException(var2);
      } else {
         var4 = new IllegalStateException(var2);
      }

      throw var4;
   }

   public AbstractClassDescriptor(StorageManager var1, Name var2) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      super();
      this.name = var2;
      this.defaultType = var1.createLazyValue(new Function0<SimpleType>(this) {
         final AbstractClassDescriptor this$0;

         {
            this.this$0 = var1;
         }

         public SimpleType invoke() {
            AbstractClassDescriptor var1 = this.this$0;
            return TypeUtils.makeUnsubstitutedType((ClassifierDescriptor)var1, var1.getUnsubstitutedMemberScope(), new Function1<KotlinTypeRefiner, SimpleType>(this) {
               final <undefinedtype> this$1;

               {
                  this.this$1 = var1;
               }

               public SimpleType invoke(KotlinTypeRefiner var1) {
                  ClassifierDescriptor var2 = var1.refineDescriptor(this.this$1.this$0);
                  if (var2 == null) {
                     return (SimpleType)this.this$1.this$0.defaultType.invoke();
                  } else if (var2 instanceof TypeAliasDescriptor) {
                     return KotlinTypeFactory.computeExpandedType((TypeAliasDescriptor)var2, TypeUtils.getDefaultTypeProjections(var2.getTypeConstructor().getParameters()));
                  } else {
                     return var2 instanceof ModuleAwareClassDescriptor ? TypeUtils.makeUnsubstitutedType((TypeConstructor)var2.getTypeConstructor().refine(var1), ((ModuleAwareClassDescriptor)var2).getUnsubstitutedMemberScope(var1), this) : var2.getDefaultType();
                  }
               }
            });
         }
      });
      this.unsubstitutedInnerClassesScope = var1.createLazyValue(new Function0<MemberScope>(this) {
         final AbstractClassDescriptor this$0;

         {
            this.this$0 = var1;
         }

         public MemberScope invoke() {
            return new InnerClassesScopeWrapper(this.this$0.getUnsubstitutedMemberScope());
         }
      });
      this.thisAsReceiverParameter = var1.createLazyValue(new Function0<ReceiverParameterDescriptor>(this) {
         final AbstractClassDescriptor this$0;

         {
            this.this$0 = var1;
         }

         public ReceiverParameterDescriptor invoke() {
            return new LazyClassReceiverParameterDescriptor(this.this$0);
         }
      });
   }

   public <R, D> R accept(DeclarationDescriptorVisitor<R, D> var1, D var2) {
      return var1.visitClassDescriptor(this, var2);
   }

   public List<ReceiverParameterDescriptor> getContextReceivers() {
      List var1 = Collections.emptyList();
      if (var1 == null) {
         $$$reportNull$$$0(6);
      }

      return var1;
   }

   public SimpleType getDefaultType() {
      SimpleType var1 = (SimpleType)this.defaultType.invoke();
      if (var1 == null) {
         $$$reportNull$$$0(20);
      }

      return var1;
   }

   public MemberScope getMemberScope(TypeSubstitution var1) {
      if (var1 == null) {
         $$$reportNull$$$0(15);
      }

      MemberScope var2 = this.getMemberScope(var1, DescriptorUtilsKt.getKotlinTypeRefiner(DescriptorUtils.getContainingModule(this)));
      if (var2 == null) {
         $$$reportNull$$$0(16);
      }

      return var2;
   }

   public MemberScope getMemberScope(TypeSubstitution var1, KotlinTypeRefiner var2) {
      if (var1 == null) {
         $$$reportNull$$$0(10);
      }

      if (var2 == null) {
         $$$reportNull$$$0(11);
      }

      if (var1.isEmpty()) {
         MemberScope var4 = this.getUnsubstitutedMemberScope(var2);
         if (var4 == null) {
            $$$reportNull$$$0(12);
         }

         return var4;
      } else {
         TypeSubstitutor var3 = TypeSubstitutor.create(var1);
         return new SubstitutingScope(this.getUnsubstitutedMemberScope(var2), var3);
      }
   }

   public Name getName() {
      Name var1 = this.name;
      if (var1 == null) {
         $$$reportNull$$$0(2);
      }

      return var1;
   }

   public ClassDescriptor getOriginal() {
      return this;
   }

   public ReceiverParameterDescriptor getThisAsReceiverParameter() {
      ReceiverParameterDescriptor var1 = (ReceiverParameterDescriptor)this.thisAsReceiverParameter.invoke();
      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      return var1;
   }

   public MemberScope getUnsubstitutedInnerClassesScope() {
      MemberScope var1 = (MemberScope)this.unsubstitutedInnerClassesScope.invoke();
      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      return var1;
   }

   public MemberScope getUnsubstitutedMemberScope() {
      MemberScope var1 = this.getUnsubstitutedMemberScope(DescriptorUtilsKt.getKotlinTypeRefiner(DescriptorUtils.getContainingModule(this)));
      if (var1 == null) {
         $$$reportNull$$$0(17);
      }

      return var1;
   }

   public ClassDescriptor substitute(TypeSubstitutor var1) {
      if (var1 == null) {
         $$$reportNull$$$0(18);
      }

      return (ClassDescriptor)(var1.isEmpty() ? this : new LazySubstitutingClassDescriptor(this, var1));
   }
}
