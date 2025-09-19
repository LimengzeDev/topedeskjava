package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeAliasConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.SuperCallReceiverValue;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ThisClassReceiver;
import kotlin.reflect.jvm.internal.impl.types.DynamicTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.util.ModuleVisibilityHelper;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;

public class DescriptorVisibilities {
   public static final ReceiverValue ALWAYS_SUITABLE_RECEIVER;
   public static final DescriptorVisibility DEFAULT_VISIBILITY;
   @Deprecated
   public static final ReceiverValue FALSE_IF_PROTECTED;
   public static final DescriptorVisibility INHERITED;
   public static final DescriptorVisibility INTERNAL;
   public static final DescriptorVisibility INVISIBLE_FAKE;
   public static final Set<DescriptorVisibility> INVISIBLE_FROM_OTHER_MODULES;
   private static final ReceiverValue IRRELEVANT_RECEIVER;
   public static final DescriptorVisibility LOCAL;
   private static final ModuleVisibilityHelper MODULE_VISIBILITY_HELPER;
   private static final Map<DescriptorVisibility, Integer> ORDERED_VISIBILITIES;
   public static final DescriptorVisibility PRIVATE;
   public static final DescriptorVisibility PRIVATE_TO_THIS;
   public static final DescriptorVisibility PROTECTED;
   public static final DescriptorVisibility PUBLIC;
   public static final DescriptorVisibility UNKNOWN;
   private static final Map<Visibility, DescriptorVisibility> visibilitiesMapping;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      if (var0 != 16) {
         var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      } else {
         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      if (var0 != 16) {
         var1 = 3;
      } else {
         var1 = 2;
      }

      Object[] var3;
      label57: {
         var3 = new Object[var1];
         if (var0 != 1 && var0 != 3 && var0 != 5 && var0 != 7) {
            switch (var0) {
               case 9:
                  break;
               case 10:
               case 12:
                  var3[0] = "first";
                  break label57;
               case 11:
               case 13:
                  var3[0] = "second";
                  break label57;
               case 14:
               case 15:
                  var3[0] = "visibility";
                  break label57;
               case 16:
                  var3[0] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
                  break label57;
               default:
                  var3[0] = "what";
                  break label57;
            }
         }

         var3[0] = "from";
      }

      if (var0 != 16) {
         var3[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
      } else {
         var3[1] = "toDescriptorVisibility";
      }

      switch (var0) {
         case 2:
         case 3:
            var3[2] = "isVisibleIgnoringReceiver";
            break;
         case 4:
         case 5:
            var3[2] = "isVisibleWithAnyReceiver";
            break;
         case 6:
         case 7:
            var3[2] = "inSameFile";
            break;
         case 8:
         case 9:
            var3[2] = "findInvisibleMember";
            break;
         case 10:
         case 11:
            var3[2] = "compareLocal";
            break;
         case 12:
         case 13:
            var3[2] = "compare";
            break;
         case 14:
            var3[2] = "isPrivate";
            break;
         case 15:
            var3[2] = "toDescriptorVisibility";
         case 16:
            break;
         default:
            var3[2] = "isVisible";
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 16) {
         var4 = new IllegalArgumentException(var2);
      } else {
         var4 = new IllegalStateException(var2);
      }

      throw var4;
   }

   static {
      DelegatedDescriptorVisibility var5 = new DelegatedDescriptorVisibility(Visibilities.Private.INSTANCE) {
         // $FF: synthetic method
         private static void $$$reportNull$$$0(int var0) {
            Object[] var1 = new Object[3];
            if (var0 != 1) {
               if (var0 != 2) {
                  var1[0] = "descriptor";
               } else {
                  var1[0] = "from";
               }
            } else {
               var1[0] = "what";
            }

            var1[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$1";
            if (var0 != 1 && var0 != 2) {
               var1[2] = "hasContainingSourceFile";
            } else {
               var1[2] = "isVisible";
            }

            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
         }

         private boolean hasContainingSourceFile(DeclarationDescriptor var1) {
            boolean var2 = false;
            if (var1 == null) {
               $$$reportNull$$$0(0);
            }

            if (DescriptorUtils.getContainingSourceFile(var1) != SourceFile.NO_SOURCE_FILE) {
               var2 = true;
            }

            return var2;
         }

         public boolean isVisible(ReceiverValue var1, DeclarationDescriptorWithVisibility var2, DeclarationDescriptor var3, boolean var4) {
            boolean var5 = true;
            if (var2 == null) {
               $$$reportNull$$$0(1);
            }

            if (var3 == null) {
               $$$reportNull$$$0(2);
            }

            if (DescriptorUtils.isTopLevelDeclaration(var2) && this.hasContainingSourceFile(var3)) {
               return DescriptorVisibilities.inSameFile(var2, var3);
            } else {
               Object var7 = var2;
               if (var2 instanceof ConstructorDescriptor) {
                  ClassifierDescriptorWithTypeParameters var6 = ((ConstructorDescriptor)var2).getContainingDeclaration();
                  var7 = var2;
                  if (var4) {
                     var7 = var2;
                     if (DescriptorUtils.isSealedClass(var6)) {
                        var7 = var2;
                        if (DescriptorUtils.isTopLevelDeclaration(var6)) {
                           var7 = var2;
                           if (var3 instanceof ConstructorDescriptor) {
                              var7 = var2;
                              if (DescriptorUtils.isTopLevelDeclaration(var3.getContainingDeclaration())) {
                                 var7 = var2;
                                 if (DescriptorVisibilities.inSameFile(var2, var3)) {
                                    return true;
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               Object var8;
               while(true) {
                  var8 = var7;
                  if (var7 == null) {
                     break;
                  }

                  DeclarationDescriptor var9 = ((DeclarationDescriptor)var7).getContainingDeclaration();
                  if (var9 instanceof ClassDescriptor) {
                     var8 = var9;
                     if (!DescriptorUtils.isCompanionObject(var9)) {
                        break;
                     }
                  }

                  var7 = var9;
                  if (var9 instanceof PackageFragmentDescriptor) {
                     var8 = var9;
                     break;
                  }
               }

               if (var8 == null) {
                  return false;
               } else {
                  while(var3 != null) {
                     if (var8 == var3) {
                        return true;
                     }

                     if (var3 instanceof PackageFragmentDescriptor) {
                        if (var8 instanceof PackageFragmentDescriptor && ((PackageFragmentDescriptor)var8).getFqName().equals(((PackageFragmentDescriptor)var3).getFqName()) && DescriptorUtils.areInSameModule(var3, (DeclarationDescriptor)var8)) {
                           var4 = var5;
                        } else {
                           var4 = false;
                        }

                        return var4;
                     }

                     var3 = var3.getContainingDeclaration();
                  }

                  return false;
               }
            }
         }
      };
      PRIVATE = var5;
      DelegatedDescriptorVisibility var4 = new DelegatedDescriptorVisibility(Visibilities.PrivateToThis.INSTANCE) {
         // $FF: synthetic method
         private static void $$$reportNull$$$0(int var0) {
            Object[] var1 = new Object[3];
            if (var0 != 1) {
               var1[0] = "what";
            } else {
               var1[0] = "from";
            }

            var1[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$2";
            var1[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
         }

         public boolean isVisible(ReceiverValue var1, DeclarationDescriptorWithVisibility var2, DeclarationDescriptor var3, boolean var4) {
            if (var2 == null) {
               $$$reportNull$$$0(0);
            }

            if (var3 == null) {
               $$$reportNull$$$0(1);
            }

            if (DescriptorVisibilities.PRIVATE.isVisible(var1, var2, var3, var4)) {
               if (var1 == DescriptorVisibilities.ALWAYS_SUITABLE_RECEIVER) {
                  return true;
               }

               if (var1 == DescriptorVisibilities.IRRELEVANT_RECEIVER) {
                  return false;
               }

               DeclarationDescriptor var5 = DescriptorUtils.getParentOfType(var2, ClassDescriptor.class);
               if (var5 != null && var1 instanceof ThisClassReceiver) {
                  return ((ThisClassReceiver)var1).getClassDescriptor().getOriginal().equals(var5.getOriginal());
               }
            }

            return false;
         }
      };
      PRIVATE_TO_THIS = var4;
      DelegatedDescriptorVisibility var6 = new DelegatedDescriptorVisibility(Visibilities.Protected.INSTANCE) {
         // $FF: synthetic method
         private static void $$$reportNull$$$0(int var0) {
            Object[] var1 = new Object[3];
            if (var0 != 1) {
               if (var0 != 2) {
                  if (var0 != 3) {
                     var1[0] = "what";
                  } else {
                     var1[0] = "fromClass";
                  }
               } else {
                  var1[0] = "whatDeclaration";
               }
            } else {
               var1[0] = "from";
            }

            var1[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$3";
            if (var0 != 2 && var0 != 3) {
               var1[2] = "isVisible";
            } else {
               var1[2] = "doesReceiverFitForProtectedVisibility";
            }

            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
         }

         private boolean doesReceiverFitForProtectedVisibility(ReceiverValue var1, DeclarationDescriptorWithVisibility var2, ClassDescriptor var3) {
            if (var2 == null) {
               $$$reportNull$$$0(2);
            }

            if (var3 == null) {
               $$$reportNull$$$0(3);
            }

            ReceiverValue var6 = DescriptorVisibilities.FALSE_IF_PROTECTED;
            boolean var5 = false;
            if (var1 == var6) {
               return false;
            } else if (!(var2 instanceof CallableMemberDescriptor)) {
               return true;
            } else if (var2 instanceof ConstructorDescriptor) {
               return true;
            } else if (var1 == DescriptorVisibilities.ALWAYS_SUITABLE_RECEIVER) {
               return true;
            } else {
               boolean var4 = var5;
               if (var1 != DescriptorVisibilities.IRRELEVANT_RECEIVER) {
                  if (var1 == null) {
                     var4 = var5;
                  } else {
                     KotlinType var7;
                     if (var1 instanceof SuperCallReceiverValue) {
                        var7 = ((SuperCallReceiverValue)var1).getThisType();
                     } else {
                        var7 = var1.getType();
                     }

                     if (!DescriptorUtils.isSubtypeOfClass(var7, var3)) {
                        var4 = var5;
                        if (!DynamicTypesKt.isDynamic(var7)) {
                           return var4;
                        }
                     }

                     var4 = true;
                  }
               }

               return var4;
            }
         }

         public boolean isVisible(ReceiverValue var1, DeclarationDescriptorWithVisibility var2, DeclarationDescriptor var3, boolean var4) {
            if (var2 == null) {
               $$$reportNull$$$0(0);
            }

            if (var3 == null) {
               $$$reportNull$$$0(1);
            }

            ClassDescriptor var5 = (ClassDescriptor)DescriptorUtils.getParentOfType(var2, ClassDescriptor.class);
            ClassDescriptor var7 = (ClassDescriptor)DescriptorUtils.getParentOfType(var3, ClassDescriptor.class, false);
            if (var7 == null) {
               return false;
            } else {
               if (var5 != null && DescriptorUtils.isCompanionObject(var5)) {
                  var5 = (ClassDescriptor)DescriptorUtils.getParentOfType(var5, ClassDescriptor.class);
                  if (var5 != null && DescriptorUtils.isSubclass(var7, var5)) {
                     return true;
                  }
               }

               DeclarationDescriptorWithVisibility var8 = DescriptorUtils.unwrapFakeOverrideToAnyDeclaration(var2);
               ClassDescriptor var6 = (ClassDescriptor)DescriptorUtils.getParentOfType(var8, ClassDescriptor.class);
               if (var6 == null) {
                  return false;
               } else {
                  return DescriptorUtils.isSubclass(var7, var6) && this.doesReceiverFitForProtectedVisibility(var1, var8, var7) ? true : this.isVisible(var1, var2, var7.getContainingDeclaration(), var4);
               }
            }
         }
      };
      PROTECTED = var6;
      DelegatedDescriptorVisibility var3 = new DelegatedDescriptorVisibility(Visibilities.Internal.INSTANCE) {
         // $FF: synthetic method
         private static void $$$reportNull$$$0(int var0) {
            Object[] var1 = new Object[3];
            if (var0 != 1) {
               var1[0] = "what";
            } else {
               var1[0] = "from";
            }

            var1[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$4";
            var1[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
         }

         public boolean isVisible(ReceiverValue var1, DeclarationDescriptorWithVisibility var2, DeclarationDescriptor var3, boolean var4) {
            if (var2 == null) {
               $$$reportNull$$$0(0);
            }

            if (var3 == null) {
               $$$reportNull$$$0(1);
            }

            ModuleDescriptor var5 = DescriptorUtils.getContainingModule(var2);
            return !DescriptorUtils.getContainingModule(var3).shouldSeeInternalsOf(var5) ? false : DescriptorVisibilities.MODULE_VISIBILITY_HELPER.isInFriendModule(var2, var3);
         }
      };
      INTERNAL = var3;
      DelegatedDescriptorVisibility var1 = new DelegatedDescriptorVisibility(Visibilities.Public.INSTANCE) {
         // $FF: synthetic method
         private static void $$$reportNull$$$0(int var0) {
            Object[] var1 = new Object[3];
            if (var0 != 1) {
               var1[0] = "what";
            } else {
               var1[0] = "from";
            }

            var1[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$5";
            var1[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
         }

         public boolean isVisible(ReceiverValue var1, DeclarationDescriptorWithVisibility var2, DeclarationDescriptor var3, boolean var4) {
            if (var2 == null) {
               $$$reportNull$$$0(0);
            }

            if (var3 == null) {
               $$$reportNull$$$0(1);
            }

            return true;
         }
      };
      PUBLIC = var1;
      DelegatedDescriptorVisibility var8 = new DelegatedDescriptorVisibility(Visibilities.Local.INSTANCE) {
         // $FF: synthetic method
         private static void $$$reportNull$$$0(int var0) {
            Object[] var1 = new Object[3];
            if (var0 != 1) {
               var1[0] = "what";
            } else {
               var1[0] = "from";
            }

            var1[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$6";
            var1[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
         }

         public boolean isVisible(ReceiverValue var1, DeclarationDescriptorWithVisibility var2, DeclarationDescriptor var3, boolean var4) {
            if (var2 == null) {
               $$$reportNull$$$0(0);
            }

            if (var3 == null) {
               $$$reportNull$$$0(1);
            }

            throw new IllegalStateException("This method shouldn't be invoked for LOCAL visibility");
         }
      };
      LOCAL = var8;
      DelegatedDescriptorVisibility var7 = new DelegatedDescriptorVisibility(Visibilities.Inherited.INSTANCE) {
         // $FF: synthetic method
         private static void $$$reportNull$$$0(int var0) {
            Object[] var1 = new Object[3];
            if (var0 != 1) {
               var1[0] = "what";
            } else {
               var1[0] = "from";
            }

            var1[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$7";
            var1[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
         }

         public boolean isVisible(ReceiverValue var1, DeclarationDescriptorWithVisibility var2, DeclarationDescriptor var3, boolean var4) {
            if (var2 == null) {
               $$$reportNull$$$0(0);
            }

            if (var3 == null) {
               $$$reportNull$$$0(1);
            }

            throw new IllegalStateException("Visibility is unknown yet");
         }
      };
      INHERITED = var7;
      DelegatedDescriptorVisibility var9 = new DelegatedDescriptorVisibility(Visibilities.InvisibleFake.INSTANCE) {
         // $FF: synthetic method
         private static void $$$reportNull$$$0(int var0) {
            Object[] var1 = new Object[3];
            if (var0 != 1) {
               var1[0] = "what";
            } else {
               var1[0] = "from";
            }

            var1[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$8";
            var1[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
         }

         public boolean isVisible(ReceiverValue var1, DeclarationDescriptorWithVisibility var2, DeclarationDescriptor var3, boolean var4) {
            if (var2 == null) {
               $$$reportNull$$$0(0);
            }

            if (var3 == null) {
               $$$reportNull$$$0(1);
            }

            return false;
         }
      };
      INVISIBLE_FAKE = var9;
      DelegatedDescriptorVisibility var2 = new DelegatedDescriptorVisibility(Visibilities.Unknown.INSTANCE) {
         // $FF: synthetic method
         private static void $$$reportNull$$$0(int var0) {
            Object[] var1 = new Object[3];
            if (var0 != 1) {
               var1[0] = "what";
            } else {
               var1[0] = "from";
            }

            var1[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$9";
            var1[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
         }

         public boolean isVisible(ReceiverValue var1, DeclarationDescriptorWithVisibility var2, DeclarationDescriptor var3, boolean var4) {
            if (var2 == null) {
               $$$reportNull$$$0(0);
            }

            if (var3 == null) {
               $$$reportNull$$$0(1);
            }

            return false;
         }
      };
      UNKNOWN = var2;
      Integer var0 = 0;
      Integer var10 = 1;
      INVISIBLE_FROM_OTHER_MODULES = Collections.unmodifiableSet(SetsKt.setOf(new DescriptorVisibility[]{var5, var4, var3, var8}));
      HashMap var11 = CollectionsKt.newHashMapWithExpectedSize(4);
      var11.put(var4, var0);
      var11.put(var5, var0);
      var11.put(var3, var10);
      var11.put(var6, var10);
      var11.put(var1, 2);
      ORDERED_VISIBILITIES = Collections.unmodifiableMap(var11);
      DEFAULT_VISIBILITY = var1;
      IRRELEVANT_RECEIVER = new ReceiverValue() {
         public KotlinType getType() {
            throw new IllegalStateException("This method should not be called");
         }
      };
      ALWAYS_SUITABLE_RECEIVER = new ReceiverValue() {
         public KotlinType getType() {
            throw new IllegalStateException("This method should not be called");
         }
      };
      FALSE_IF_PROTECTED = new ReceiverValue() {
         public KotlinType getType() {
            throw new IllegalStateException("This method should not be called");
         }
      };
      Iterator var12 = ServiceLoader.load(ModuleVisibilityHelper.class, ModuleVisibilityHelper.class.getClassLoader()).iterator();
      Object var13;
      if (var12.hasNext()) {
         var13 = (ModuleVisibilityHelper)var12.next();
      } else {
         var13 = ModuleVisibilityHelper.EMPTY.INSTANCE;
      }

      MODULE_VISIBILITY_HELPER = (ModuleVisibilityHelper)var13;
      visibilitiesMapping = new HashMap();
      recordVisibilityMapping(var5);
      recordVisibilityMapping(var4);
      recordVisibilityMapping(var6);
      recordVisibilityMapping(var3);
      recordVisibilityMapping(var1);
      recordVisibilityMapping(var8);
      recordVisibilityMapping(var7);
      recordVisibilityMapping(var9);
      recordVisibilityMapping(var2);
   }

   public static Integer compare(DescriptorVisibility var0, DescriptorVisibility var1) {
      if (var0 == null) {
         $$$reportNull$$$0(12);
      }

      if (var1 == null) {
         $$$reportNull$$$0(13);
      }

      Integer var2 = var0.compareTo(var1);
      if (var2 != null) {
         return var2;
      } else {
         Integer var3 = var1.compareTo(var0);
         return var3 != null ? -var3 : null;
      }
   }

   public static DeclarationDescriptorWithVisibility findInvisibleMember(ReceiverValue var0, DeclarationDescriptorWithVisibility var1, DeclarationDescriptor var2, boolean var3) {
      if (var1 == null) {
         $$$reportNull$$$0(8);
      }

      if (var2 == null) {
         $$$reportNull$$$0(9);
      }

      for(DeclarationDescriptorWithVisibility var4 = (DeclarationDescriptorWithVisibility)var1.getOriginal(); var4 != null && var4.getVisibility() != LOCAL; var4 = (DeclarationDescriptorWithVisibility)DescriptorUtils.getParentOfType(var4, DeclarationDescriptorWithVisibility.class)) {
         if (!var4.getVisibility().isVisible(var0, var4, var2, var3)) {
            return var4;
         }
      }

      if (var1 instanceof TypeAliasConstructorDescriptor) {
         DeclarationDescriptorWithVisibility var5 = findInvisibleMember(var0, ((TypeAliasConstructorDescriptor)var1).getUnderlyingConstructorDescriptor(), var2, var3);
         if (var5 != null) {
            return var5;
         }
      }

      return null;
   }

   public static boolean inSameFile(DeclarationDescriptor var0, DeclarationDescriptor var1) {
      if (var0 == null) {
         $$$reportNull$$$0(6);
      }

      if (var1 == null) {
         $$$reportNull$$$0(7);
      }

      SourceFile var2 = DescriptorUtils.getContainingSourceFile(var1);
      return var2 != SourceFile.NO_SOURCE_FILE ? var2.equals(DescriptorUtils.getContainingSourceFile(var0)) : false;
   }

   public static boolean isPrivate(DescriptorVisibility var0) {
      if (var0 == null) {
         $$$reportNull$$$0(14);
      }

      boolean var1;
      if (var0 != PRIVATE && var0 != PRIVATE_TO_THIS) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static boolean isVisibleIgnoringReceiver(DeclarationDescriptorWithVisibility var0, DeclarationDescriptor var1, boolean var2) {
      if (var0 == null) {
         $$$reportNull$$$0(2);
      }

      if (var1 == null) {
         $$$reportNull$$$0(3);
      }

      if (findInvisibleMember(ALWAYS_SUITABLE_RECEIVER, var0, var1, var2) == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private static void recordVisibilityMapping(DescriptorVisibility var0) {
      visibilitiesMapping.put(var0.getDelegate(), var0);
   }

   public static DescriptorVisibility toDescriptorVisibility(Visibility var0) {
      if (var0 == null) {
         $$$reportNull$$$0(15);
      }

      DescriptorVisibility var1 = (DescriptorVisibility)visibilitiesMapping.get(var0);
      if (var1 != null) {
         if (var1 == null) {
            $$$reportNull$$$0(16);
         }

         return var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Inapplicable visibility: ");
         var2.append(var0);
         throw new IllegalArgumentException(var2.toString());
      }
   }
}
