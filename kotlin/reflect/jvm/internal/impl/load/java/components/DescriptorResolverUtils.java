package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;

public final class DescriptorResolverUtils {
   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      if (var0 != 18) {
         var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      } else {
         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      if (var0 != 18) {
         var1 = 3;
      } else {
         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
         case 7:
         case 13:
            var3[0] = "membersFromSupertypes";
            break;
         case 2:
         case 8:
         case 14:
            var3[0] = "membersFromCurrent";
            break;
         case 3:
         case 9:
         case 15:
            var3[0] = "classDescriptor";
            break;
         case 4:
         case 10:
         case 16:
            var3[0] = "errorReporter";
            break;
         case 5:
         case 11:
         case 17:
            var3[0] = "overridingUtil";
            break;
         case 6:
         case 12:
         case 19:
         default:
            var3[0] = "name";
            break;
         case 18:
            var3[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
            break;
         case 20:
            var3[0] = "annotationClass";
      }

      if (var0 != 18) {
         var3[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
      } else {
         var3[1] = "resolveOverrides";
      }

      switch (var0) {
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
            var3[2] = "resolveOverridesForStaticMembers";
            break;
         case 12:
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
            var3[2] = "resolveOverrides";
         case 18:
            break;
         case 19:
         case 20:
            var3[2] = "getAnnotationParameterByName";
            break;
         default:
            var3[2] = "resolveOverridesForNonStaticMembers";
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 18) {
         var4 = new IllegalArgumentException(var2);
      } else {
         var4 = new IllegalStateException(var2);
      }

      throw var4;
   }

   public static ValueParameterDescriptor getAnnotationParameterByName(Name var0, ClassDescriptor var1) {
      if (var0 == null) {
         $$$reportNull$$$0(19);
      }

      if (var1 == null) {
         $$$reportNull$$$0(20);
      }

      Collection var3 = var1.getConstructors();
      if (var3.size() != 1) {
         return null;
      } else {
         Iterator var2 = ((ClassConstructorDescriptor)var3.iterator().next()).getValueParameters().iterator();

         ValueParameterDescriptor var4;
         do {
            if (!var2.hasNext()) {
               return null;
            }

            var4 = (ValueParameterDescriptor)var2.next();
         } while(!var4.getName().equals(var0));

         return var4;
      }
   }

   private static <D extends CallableMemberDescriptor> Collection<D> resolveOverrides(Name var0, Collection<D> var1, Collection<D> var2, ClassDescriptor var3, ErrorReporter var4, OverridingUtil var5, boolean var6) {
      if (var0 == null) {
         $$$reportNull$$$0(12);
      }

      if (var1 == null) {
         $$$reportNull$$$0(13);
      }

      if (var2 == null) {
         $$$reportNull$$$0(14);
      }

      if (var3 == null) {
         $$$reportNull$$$0(15);
      }

      if (var4 == null) {
         $$$reportNull$$$0(16);
      }

      if (var5 == null) {
         $$$reportNull$$$0(17);
      }

      LinkedHashSet var7 = new LinkedHashSet();
      var5.generateOverridesInFunctionGroup(var0, var1, var2, var3, new NonReportingOverrideStrategy(var4, var7, var6) {
         final ErrorReporter val$errorReporter;
         final boolean val$isStaticContext;
         final Set val$result;

         // $FF: synthetic method
         private static void $$$reportNull$$$0(int var0) {
            Object[] var1 = new Object[3];
            if (var0 != 1) {
               if (var0 != 2) {
                  if (var0 != 3) {
                     if (var0 != 4) {
                        var1[0] = "fakeOverride";
                     } else {
                        var1[0] = "overridden";
                     }
                  } else {
                     var1[0] = "member";
                  }
               } else {
                  var1[0] = "fromCurrent";
               }
            } else {
               var1[0] = "fromSuper";
            }

            var1[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1";
            if (var0 != 1 && var0 != 2) {
               if (var0 != 3 && var0 != 4) {
                  var1[2] = "addFakeOverride";
               } else {
                  var1[2] = "setOverriddenDescriptors";
               }
            } else {
               var1[2] = "conflict";
            }

            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
         }

         {
            this.val$errorReporter = var1;
            this.val$result = var2;
            this.val$isStaticContext = var3;
         }

         public void addFakeOverride(CallableMemberDescriptor var1) {
            if (var1 == null) {
               $$$reportNull$$$0(0);
            }

            OverridingUtil.resolveUnknownVisibilityForMember(var1, new Function1<CallableMemberDescriptor, Unit>(this) {
               final <undefinedtype> this$0;

               // $FF: synthetic method
               private static void $$$reportNull$$$0(int var0) {
                  throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "descriptor", "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1$1", "invoke"));
               }

               {
                  this.this$0 = var1;
               }

               public Unit invoke(CallableMemberDescriptor var1) {
                  if (var1 == null) {
                     $$$reportNull$$$0(0);
                  }

                  this.this$0.val$errorReporter.reportCannotInferVisibility(var1);
                  return Unit.INSTANCE;
               }
            });
            this.val$result.add(var1);
         }

         public void conflict(CallableMemberDescriptor var1, CallableMemberDescriptor var2) {
            if (var1 == null) {
               $$$reportNull$$$0(1);
            }

            if (var2 == null) {
               $$$reportNull$$$0(2);
            }

         }

         public void setOverriddenDescriptors(CallableMemberDescriptor var1, Collection<? extends CallableMemberDescriptor> var2) {
            if (var1 == null) {
               $$$reportNull$$$0(3);
            }

            if (var2 == null) {
               $$$reportNull$$$0(4);
            }

            if (!this.val$isStaticContext || var1.getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
               super.setOverriddenDescriptors(var1, var2);
            }
         }
      });
      return var7;
   }

   public static <D extends CallableMemberDescriptor> Collection<D> resolveOverridesForNonStaticMembers(Name var0, Collection<D> var1, Collection<D> var2, ClassDescriptor var3, ErrorReporter var4, OverridingUtil var5) {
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

      return resolveOverrides(var0, var1, var2, var3, var4, var5, false);
   }

   public static <D extends CallableMemberDescriptor> Collection<D> resolveOverridesForStaticMembers(Name var0, Collection<D> var1, Collection<D> var2, ClassDescriptor var3, ErrorReporter var4, OverridingUtil var5) {
      if (var0 == null) {
         $$$reportNull$$$0(6);
      }

      if (var1 == null) {
         $$$reportNull$$$0(7);
      }

      if (var2 == null) {
         $$$reportNull$$$0(8);
      }

      if (var3 == null) {
         $$$reportNull$$$0(9);
      }

      if (var4 == null) {
         $$$reportNull$$$0(10);
      }

      if (var5 == null) {
         $$$reportNull$$$0(11);
      }

      return resolveOverrides(var0, var1, var2, var3, var4, var5, true);
   }
}
