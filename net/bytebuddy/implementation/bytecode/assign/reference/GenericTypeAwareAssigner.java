package net.bytebuddy.implementation.bytecode.assign.reference;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Queue;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeList;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.implementation.bytecode.assign.TypeCasting;
import net.bytebuddy.utility.QueueFactory;
import net.bytebuddy.utility.nullability.MaybeNull;

public enum GenericTypeAwareAssigner implements Assigner {
   private static final GenericTypeAwareAssigner[] $VALUES;
   INSTANCE;

   static {
      GenericTypeAwareAssigner var0 = new GenericTypeAwareAssigner("INSTANCE", 0);
      INSTANCE = var0;
      $VALUES = new GenericTypeAwareAssigner[]{var0};
   }

   public StackManipulation assign(TypeDescription.Generic var1, TypeDescription.Generic var2, Assigner.Typing var3) {
      Object var4;
      if (!var1.isPrimitive() && !var2.isPrimitive()) {
         if ((Boolean)var1.accept(new IsAssignableToVisitor(var2))) {
            return StackManipulation.Trivial.INSTANCE;
         } else if (var3.isDynamic()) {
            if (var1.asErasure().isAssignableTo(var2.asErasure())) {
               var4 = StackManipulation.Trivial.INSTANCE;
            } else {
               var4 = TypeCasting.to(var2);
            }

            return (StackManipulation)var4;
         } else {
            return StackManipulation.Illegal.INSTANCE;
         }
      } else {
         if (var1.equals(var2)) {
            var4 = StackManipulation.Trivial.INSTANCE;
         } else {
            var4 = StackManipulation.Illegal.INSTANCE;
         }

         return (StackManipulation)var4;
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class IsAssignableToVisitor implements TypeDescription.Generic.Visitor<Boolean> {
      private final boolean polymorphic;
      private final TypeDescription.Generic typeDescription;

      public IsAssignableToVisitor(TypeDescription.Generic var1) {
         this(var1, true);
      }

      protected IsAssignableToVisitor(TypeDescription.Generic var1, boolean var2) {
         this.typeDescription = var1;
         this.polymorphic = var2;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            boolean var2 = this.polymorphic;
            IsAssignableToVisitor var3 = (IsAssignableToVisitor)var1;
            if (var2 != var3.polymorphic) {
               return false;
            } else {
               return this.typeDescription.equals(var3.typeDescription);
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.typeDescription.hashCode()) * 31 + this.polymorphic;
      }

      public Boolean onGenericArray(TypeDescription.Generic var1) {
         return (Boolean)this.typeDescription.accept(new OfGenericArray(var1, this.polymorphic));
      }

      public Boolean onNonGenericType(TypeDescription.Generic var1) {
         return (Boolean)this.typeDescription.accept(new OfNonGenericType(var1, this.polymorphic));
      }

      public Boolean onParameterizedType(TypeDescription.Generic var1) {
         return (Boolean)this.typeDescription.accept(new OfParameterizedType(var1, this.polymorphic));
      }

      public Boolean onTypeVariable(TypeDescription.Generic var1) {
         if (!var1.getTypeVariableSource().isInferrable()) {
            if (var1.equals(this.typeDescription)) {
               return true;
            } else if (this.polymorphic) {
               Queue var3 = QueueFactory.make(var1.getUpperBounds());

               while(!var3.isEmpty()) {
                  TypeDescription.Generic var2 = (TypeDescription.Generic)var3.remove();
                  if ((Boolean)var2.accept(new IsAssignableToVisitor(this.typeDescription))) {
                     return true;
                  }

                  if (var2.getSort().isTypeVariable()) {
                     var3.addAll(var2.getUpperBounds());
                  }
               }

               return false;
            } else {
               return false;
            }
         } else {
            throw new UnsupportedOperationException("Assignability checks for type variables declared by methods are not currently supported");
         }
      }

      public Boolean onWildcard(TypeDescription.Generic var1) {
         return (Boolean)this.typeDescription.accept(new OfWildcard(var1));
      }

      protected static class OfGenericArray extends OfManifestType {
         protected OfGenericArray(TypeDescription.Generic var1, boolean var2) {
            super(var1, var2);
         }

         public Boolean onGenericArray(TypeDescription.Generic var1) {
            TypeDescription.Generic var3 = this.typeDescription.getComponentType();

            for(var1 = var1.getComponentType(); var3.getSort().isGenericArray() && var1.getSort().isGenericArray(); var1 = var1.getComponentType()) {
               var3 = var3.getComponentType();
            }

            boolean var2;
            if (!var3.getSort().isGenericArray() && !var1.getSort().isGenericArray() && (Boolean)var3.accept(new IsAssignableToVisitor(var1))) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }

         public Boolean onNonGenericType(TypeDescription.Generic var1) {
            boolean var2;
            if (this.polymorphic) {
               var2 = this.typeDescription.asErasure().isAssignableTo(var1.asErasure());
            } else {
               var2 = this.typeDescription.asErasure().equals(var1.asErasure());
            }

            return var2;
         }

         public Boolean onParameterizedType(TypeDescription.Generic var1) {
            return false;
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected abstract static class OfManifestType implements TypeDescription.Generic.Visitor<Boolean> {
         protected final boolean polymorphic;
         protected final TypeDescription.Generic typeDescription;

         protected OfManifestType(TypeDescription.Generic var1, boolean var2) {
            this.typeDescription = var1;
            this.polymorphic = var2;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               boolean var2 = this.polymorphic;
               OfManifestType var3 = (OfManifestType)var1;
               if (var2 != var3.polymorphic) {
                  return false;
               } else {
                  return this.typeDescription.equals(var3.typeDescription);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.typeDescription.hashCode()) * 31 + this.polymorphic;
         }

         public Boolean onTypeVariable(TypeDescription.Generic var1) {
            if (!var1.getTypeVariableSource().isInferrable()) {
               return false;
            } else {
               throw new UnsupportedOperationException("Assignability checks for type variables declared by methods arel not currently supported");
            }
         }

         public Boolean onWildcard(TypeDescription.Generic var1) {
            Iterator var2 = var1.getUpperBounds().iterator();

            TypeDescription.Generic var3;
            do {
               if (!var2.hasNext()) {
                  Iterator var4 = var1.getLowerBounds().iterator();

                  do {
                     if (!var4.hasNext()) {
                        return true;
                     }
                  } while((Boolean)((TypeDescription.Generic)var4.next()).accept(new IsAssignableToVisitor(this.typeDescription)));

                  return false;
               }

               var3 = (TypeDescription.Generic)var2.next();
            } while((Boolean)this.typeDescription.accept(new IsAssignableToVisitor(var3)));

            return false;
         }
      }

      protected static class OfNonGenericType extends OfSimpleType {
         protected OfNonGenericType(TypeDescription.Generic var1, boolean var2) {
            super(var1, var2);
         }

         public Boolean onGenericArray(TypeDescription.Generic var1) {
            boolean var2;
            if (this.polymorphic) {
               var2 = this.typeDescription.asErasure().isAssignableTo(var1.asErasure());
            } else {
               var2 = this.typeDescription.asErasure().equals(var1.asErasure());
            }

            return var2;
         }
      }

      protected static class OfParameterizedType extends OfSimpleType {
         protected OfParameterizedType(TypeDescription.Generic var1, boolean var2) {
            super(var1, var2);
         }

         public Boolean onGenericArray(TypeDescription.Generic var1) {
            return false;
         }
      }

      protected abstract static class OfSimpleType extends OfManifestType {
         protected OfSimpleType(TypeDescription.Generic var1, boolean var2) {
            super(var1, var2);
         }

         public Boolean onNonGenericType(TypeDescription.Generic var1) {
            boolean var2;
            if (this.polymorphic) {
               var2 = this.typeDescription.asErasure().isAssignableTo(var1.asErasure());
            } else {
               var2 = this.typeDescription.asErasure().equals(var1.asErasure());
            }

            return var2;
         }

         public Boolean onParameterizedType(TypeDescription.Generic var1) {
            Queue var7 = QueueFactory.make(Collections.singleton(this.typeDescription));
            HashSet var6 = new HashSet(Collections.singleton(this.typeDescription.asErasure()));

            do {
               TypeDescription.Generic var8 = (TypeDescription.Generic)var7.remove();
               boolean var5 = var8.asErasure().equals(var1.asErasure());
               boolean var4 = false;
               if (var5) {
                  if (var8.getSort().isNonGeneric()) {
                     return true;
                  }

                  TypeList.Generic var11 = var8.getTypeArguments();
                  TypeList.Generic var10 = var1.getTypeArguments();
                  int var3 = var10.size();
                  if (var11.size() != var3) {
                     return false;
                  }

                  for(int var2 = 0; var2 < var3; ++var2) {
                     if (!(Boolean)((TypeDescription.Generic)var11.get(var2)).accept(new IsAssignableToVisitor((TypeDescription.Generic)var10.get(var2), false))) {
                        return false;
                     }
                  }

                  var1 = var1.getOwnerType();
                  if (var1 == null || (Boolean)var1.accept(new IsAssignableToVisitor(var1))) {
                     var4 = true;
                  }

                  return var4;
               }

               if (this.polymorphic) {
                  TypeDescription.Generic var9 = var8.getSuperClass();
                  if (var9 != null && var6.add(var9.asErasure())) {
                     var7.add(var9);
                  }

                  Iterator var12 = var8.getInterfaces().iterator();

                  while(var12.hasNext()) {
                     var9 = (TypeDescription.Generic)var12.next();
                     if (var6.add(var9.asErasure())) {
                        var7.add(var9);
                     }
                  }
               }
            } while(!var7.isEmpty());

            return false;
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class OfWildcard implements TypeDescription.Generic.Visitor<Boolean> {
         private final TypeDescription.Generic wildcard;

         protected OfWildcard(TypeDescription.Generic var1) {
            this.wildcard = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.wildcard.equals(((OfWildcard)var1).wildcard);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.wildcard.hashCode();
         }

         public Boolean onGenericArray(TypeDescription.Generic var1) {
            return false;
         }

         public Boolean onNonGenericType(TypeDescription.Generic var1) {
            return false;
         }

         public Boolean onParameterizedType(TypeDescription.Generic var1) {
            return false;
         }

         public Boolean onTypeVariable(TypeDescription.Generic var1) {
            return false;
         }

         public Boolean onWildcard(TypeDescription.Generic var1) {
            Iterator var7 = var1.getUpperBounds().iterator();
            boolean var5 = false;
            Boolean var6 = false;

            label67:
            while(true) {
               boolean var2;
               for(var2 = false; var7.hasNext(); var2 = true) {
                  TypeDescription.Generic var8 = (TypeDescription.Generic)var7.next();
                  Iterator var9 = this.wildcard.getUpperBounds().iterator();

                  while(var9.hasNext()) {
                     if (!(Boolean)((TypeDescription.Generic)var9.next()).accept(new IsAssignableToVisitor(var8))) {
                        return var6;
                     }
                  }

                  if (!var2 && var8.represents(Object.class)) {
                     continue label67;
                  }
               }

               Iterator var11 = var1.getLowerBounds().iterator();

               boolean var3;
               for(var3 = false; var11.hasNext(); var3 = true) {
                  var1 = (TypeDescription.Generic)var11.next();
                  var7 = this.wildcard.getLowerBounds().iterator();

                  while(var7.hasNext()) {
                     if (!(Boolean)var1.accept(new IsAssignableToVisitor((TypeDescription.Generic)var7.next()))) {
                        return var6;
                     }
                  }
               }

               if (var2) {
                  return this.wildcard.getLowerBounds().isEmpty();
               }

               if (!var3) {
                  return true;
               }

               TypeList.Generic var10 = this.wildcard.getUpperBounds();
               boolean var4;
               if (var10.size() != 0) {
                  var4 = var5;
                  if (var10.size() != 1) {
                     return var4;
                  }

                  var4 = var5;
                  if (!((TypeDescription.Generic)var10.getOnly()).represents(Object.class)) {
                     return var4;
                  }
               }

               var4 = true;
               return var4;
            }
         }
      }
   }
}
