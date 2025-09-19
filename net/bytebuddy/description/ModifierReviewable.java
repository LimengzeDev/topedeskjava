package net.bytebuddy.description;

import net.bytebuddy.description.modifier.EnumerationState;
import net.bytebuddy.description.modifier.FieldManifestation;
import net.bytebuddy.description.modifier.FieldPersistence;
import net.bytebuddy.description.modifier.MethodManifestation;
import net.bytebuddy.description.modifier.MethodStrictness;
import net.bytebuddy.description.modifier.Ownership;
import net.bytebuddy.description.modifier.ParameterManifestation;
import net.bytebuddy.description.modifier.ProvisioningState;
import net.bytebuddy.description.modifier.SynchronizationState;
import net.bytebuddy.description.modifier.SyntheticState;
import net.bytebuddy.description.modifier.TypeManifestation;
import net.bytebuddy.description.modifier.Visibility;

public interface ModifierReviewable {
   int EMPTY_MASK = 0;

   int getModifiers();

   SyntheticState getSyntheticState();

   boolean isFinal();

   boolean isSynthetic();

   public abstract static class AbstractBase implements ForTypeDefinition, ForFieldDescription, ForMethodDescription, ForParameterDescription {
      private boolean matchesMask(int var1) {
         boolean var2;
         if ((this.getModifiers() & var1) == var1) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public EnumerationState getEnumerationState() {
         EnumerationState var1;
         if (this.isEnum()) {
            var1 = EnumerationState.ENUMERATION;
         } else {
            var1 = EnumerationState.PLAIN;
         }

         return var1;
      }

      public FieldManifestation getFieldManifestation() {
         int var2 = this.getModifiers();
         int var1 = var2 & 80;
         if (var1 != 0) {
            if (var1 != 16) {
               if (var1 == 64) {
                  return FieldManifestation.VOLATILE;
               } else {
                  StringBuilder var3 = new StringBuilder();
                  var3.append("Unexpected modifiers: ");
                  var3.append(var2);
                  throw new IllegalStateException(var3.toString());
               }
            } else {
               return FieldManifestation.FINAL;
            }
         } else {
            return FieldManifestation.PLAIN;
         }
      }

      public FieldPersistence getFieldPersistence() {
         int var1 = this.getModifiers();
         int var2 = var1 & 128;
         if (var2 != 0) {
            if (var2 == 128) {
               return FieldPersistence.TRANSIENT;
            } else {
               StringBuilder var3 = new StringBuilder();
               var3.append("Unexpected modifiers: ");
               var3.append(var1);
               throw new IllegalStateException(var3.toString());
            }
         } else {
            return FieldPersistence.PLAIN;
         }
      }

      public MethodManifestation getMethodManifestation() {
         int var1 = this.getModifiers();
         int var2 = var1 & 1360;
         if (var2 != 0) {
            if (var2 != 16) {
               if (var2 != 64) {
                  if (var2 != 80) {
                     if (var2 != 256) {
                        if (var2 != 272) {
                           if (var2 == 1024) {
                              return MethodManifestation.ABSTRACT;
                           } else {
                              StringBuilder var3 = new StringBuilder();
                              var3.append("Unexpected modifiers: ");
                              var3.append(var1);
                              throw new IllegalStateException(var3.toString());
                           }
                        } else {
                           return MethodManifestation.FINAL_NATIVE;
                        }
                     } else {
                        return MethodManifestation.NATIVE;
                     }
                  } else {
                     return MethodManifestation.FINAL_BRIDGE;
                  }
               } else {
                  return MethodManifestation.BRIDGE;
               }
            } else {
               return MethodManifestation.FINAL;
            }
         } else {
            return MethodManifestation.PLAIN;
         }
      }

      public MethodStrictness getMethodStrictness() {
         MethodStrictness var1;
         if (this.isStrict()) {
            var1 = MethodStrictness.STRICT;
         } else {
            var1 = MethodStrictness.PLAIN;
         }

         return var1;
      }

      public Ownership getOwnership() {
         Ownership var1;
         if (this.isStatic()) {
            var1 = Ownership.STATIC;
         } else {
            var1 = Ownership.MEMBER;
         }

         return var1;
      }

      public ParameterManifestation getParameterManifestation() {
         ParameterManifestation var1;
         if (this.isFinal()) {
            var1 = ParameterManifestation.FINAL;
         } else {
            var1 = ParameterManifestation.PLAIN;
         }

         return var1;
      }

      public ProvisioningState getProvisioningState() {
         ProvisioningState var1;
         if (this.isMandated()) {
            var1 = ProvisioningState.MANDATED;
         } else {
            var1 = ProvisioningState.PLAIN;
         }

         return var1;
      }

      public SynchronizationState getSynchronizationState() {
         SynchronizationState var1;
         if (this.isSynchronized()) {
            var1 = SynchronizationState.SYNCHRONIZED;
         } else {
            var1 = SynchronizationState.PLAIN;
         }

         return var1;
      }

      public SyntheticState getSyntheticState() {
         SyntheticState var1;
         if (this.isSynthetic()) {
            var1 = SyntheticState.SYNTHETIC;
         } else {
            var1 = SyntheticState.PLAIN;
         }

         return var1;
      }

      public TypeManifestation getTypeManifestation() {
         int var2 = this.getModifiers();
         int var1 = var2 & 9744;
         if (var1 != 0) {
            if (var1 != 16) {
               if (var1 != 1024) {
                  if (var1 != 1536) {
                     if (var1 == 9728) {
                        return TypeManifestation.ANNOTATION;
                     } else {
                        StringBuilder var3 = new StringBuilder();
                        var3.append("Unexpected modifiers: ");
                        var3.append(var2);
                        throw new IllegalStateException(var3.toString());
                     }
                  } else {
                     return TypeManifestation.INTERFACE;
                  }
               } else {
                  return TypeManifestation.ABSTRACT;
               }
            } else {
               return TypeManifestation.FINAL;
            }
         } else {
            return TypeManifestation.PLAIN;
         }
      }

      public Visibility getVisibility() {
         int var1 = this.getModifiers();
         int var2 = var1 & 7;
         if (var2 != 0) {
            if (var2 != 1) {
               if (var2 != 2) {
                  if (var2 == 4) {
                     return Visibility.PROTECTED;
                  } else {
                     StringBuilder var3 = new StringBuilder();
                     var3.append("Unexpected modifiers: ");
                     var3.append(var1);
                     throw new IllegalStateException(var3.toString());
                  }
               } else {
                  return Visibility.PRIVATE;
               }
            } else {
               return Visibility.PUBLIC;
            }
         } else {
            return Visibility.PACKAGE_PRIVATE;
         }
      }

      public boolean isAbstract() {
         return this.matchesMask(1024);
      }

      public boolean isAnnotation() {
         return this.matchesMask(8192);
      }

      public boolean isBridge() {
         return this.matchesMask(64);
      }

      public boolean isDeprecated() {
         return this.matchesMask(131072);
      }

      public boolean isEnum() {
         return this.matchesMask(16384);
      }

      public boolean isFinal() {
         return this.matchesMask(16);
      }

      public boolean isInterface() {
         return this.matchesMask(512);
      }

      public boolean isMandated() {
         return this.matchesMask(32768);
      }

      public boolean isNative() {
         return this.matchesMask(256);
      }

      public boolean isPackagePrivate() {
         boolean var1;
         if (!this.isPublic() && !this.isProtected() && !this.isPrivate()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isPrivate() {
         return this.matchesMask(2);
      }

      public boolean isProtected() {
         return this.matchesMask(4);
      }

      public boolean isPublic() {
         return this.matchesMask(1);
      }

      public boolean isStatic() {
         return this.matchesMask(8);
      }

      public boolean isStrict() {
         return this.matchesMask(2048);
      }

      public boolean isSynchronized() {
         return this.matchesMask(32);
      }

      public boolean isSynthetic() {
         return this.matchesMask(4096);
      }

      public boolean isTransient() {
         return this.matchesMask(128);
      }

      public boolean isVarArgs() {
         return this.matchesMask(128);
      }

      public boolean isVolatile() {
         return this.matchesMask(64);
      }
   }

   public interface ForFieldDescription extends OfEnumeration {
      FieldManifestation getFieldManifestation();

      FieldPersistence getFieldPersistence();

      boolean isTransient();

      boolean isVolatile();
   }

   public interface ForMethodDescription extends OfAbstraction {
      MethodManifestation getMethodManifestation();

      MethodStrictness getMethodStrictness();

      SynchronizationState getSynchronizationState();

      boolean isBridge();

      boolean isNative();

      boolean isStrict();

      boolean isSynchronized();

      boolean isVarArgs();
   }

   public interface ForParameterDescription extends ModifierReviewable {
      ParameterManifestation getParameterManifestation();

      ProvisioningState getProvisioningState();

      boolean isMandated();
   }

   public interface ForTypeDefinition extends OfAbstraction, OfEnumeration {
      TypeManifestation getTypeManifestation();

      boolean isAnnotation();

      boolean isInterface();
   }

   public interface OfAbstraction extends OfByteCodeElement {
      boolean isAbstract();
   }

   public interface OfByteCodeElement extends ModifierReviewable {
      Ownership getOwnership();

      Visibility getVisibility();

      boolean isDeprecated();

      boolean isPackagePrivate();

      boolean isPrivate();

      boolean isProtected();

      boolean isPublic();

      boolean isStatic();
   }

   public interface OfEnumeration extends OfByteCodeElement {
      EnumerationState getEnumerationState();

      boolean isEnum();
   }
}
