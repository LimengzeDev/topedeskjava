package net.bytebuddy.dynamic.scaffold;

import java.util.Iterator;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.field.FieldList;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface FieldLocator {
   Resolution locate(String var1);

   Resolution locate(String var1, TypeDescription var2);

   @HashCodeAndEqualsPlugin.Enhance
   public abstract static class AbstractBase implements FieldLocator {
      protected final TypeDescription accessingType;

      protected AbstractBase(TypeDescription var1) {
         this.accessingType = var1;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.accessingType.equals(((AbstractBase)var1).accessingType);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.accessingType.hashCode();
      }

      protected abstract FieldList<?> locate(ElementMatcher<? super FieldDescription> var1);

      public Resolution locate(String var1) {
         FieldList var2 = this.locate((ElementMatcher)ElementMatchers.named(var1).and(ElementMatchers.isVisibleTo(this.accessingType)));
         Object var3;
         if (var2.size() == 1) {
            var3 = new Resolution.Simple((FieldDescription)var2.getOnly());
         } else {
            var3 = FieldLocator.Resolution.Illegal.INSTANCE;
         }

         return (Resolution)var3;
      }

      public Resolution locate(String var1, TypeDescription var2) {
         FieldList var3 = this.locate((ElementMatcher)ElementMatchers.named(var1).and(ElementMatchers.fieldType(var2)).and(ElementMatchers.isVisibleTo(this.accessingType)));
         Object var4;
         if (var3.size() == 1) {
            var4 = new Resolution.Simple((FieldDescription)var3.getOnly());
         } else {
            var4 = FieldLocator.Resolution.Illegal.INSTANCE;
         }

         return (Resolution)var4;
      }
   }

   public interface Factory {
      FieldLocator make(TypeDescription var1);
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class ForClassHierarchy extends AbstractBase {
      private final TypeDescription typeDescription;

      public ForClassHierarchy(TypeDescription var1) {
         this(var1, var1);
      }

      public ForClassHierarchy(TypeDescription var1, TypeDescription var2) {
         super(var2);
         this.typeDescription = var1;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (!super.equals(var1)) {
            return false;
         } else if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.typeDescription.equals(((ForClassHierarchy)var1).typeDescription);
         }
      }

      public int hashCode() {
         return super.hashCode() * 31 + this.typeDescription.hashCode();
      }

      protected FieldList<?> locate(ElementMatcher<? super FieldDescription> var1) {
         Iterator var2 = this.typeDescription.iterator();

         FieldList var3;
         do {
            if (!var2.hasNext()) {
               return new FieldList.Empty();
            }

            var3 = (FieldList)((TypeDefinition)var2.next()).getDeclaredFields().filter(var1);
         } while(var3.isEmpty());

         return var3;
      }

      public static enum Factory implements Factory {
         private static final Factory[] $VALUES;
         INSTANCE;

         static {
            Factory var0 = new Factory("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new Factory[]{var0};
         }

         public FieldLocator make(TypeDescription var1) {
            return new ForClassHierarchy(var1);
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class ForExactType extends AbstractBase {
      private final TypeDescription typeDescription;

      public ForExactType(TypeDescription var1) {
         this(var1, var1);
      }

      public ForExactType(TypeDescription var1, TypeDescription var2) {
         super(var2);
         this.typeDescription = var1;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (!super.equals(var1)) {
            return false;
         } else if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.typeDescription.equals(((ForExactType)var1).typeDescription);
         }
      }

      public int hashCode() {
         return super.hashCode() * 31 + this.typeDescription.hashCode();
      }

      protected FieldList<?> locate(ElementMatcher<? super FieldDescription> var1) {
         return (FieldList)this.typeDescription.getDeclaredFields().filter(var1);
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class Factory implements Factory {
         private final TypeDescription typeDescription;

         public Factory(TypeDescription var1) {
            this.typeDescription = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.typeDescription.equals(((Factory)var1).typeDescription);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
         }

         public FieldLocator make(TypeDescription var1) {
            return new ForExactType(this.typeDescription, var1);
         }
      }
   }

   public static class ForTopLevelType extends AbstractBase {
      protected ForTopLevelType(TypeDescription var1) {
         super(var1);
      }

      protected FieldList<?> locate(ElementMatcher<? super FieldDescription> var1) {
         return (FieldList)this.accessingType.getDeclaredFields().filter(var1);
      }

      public static enum Factory implements Factory {
         private static final Factory[] $VALUES;
         INSTANCE;

         static {
            Factory var0 = new Factory("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new Factory[]{var0};
         }

         public FieldLocator make(TypeDescription var1) {
            return new ForTopLevelType(var1);
         }
      }
   }

   public static enum NoOp implements FieldLocator, Factory {
      private static final NoOp[] $VALUES;
      INSTANCE;

      static {
         NoOp var0 = new NoOp("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new NoOp[]{var0};
      }

      public Resolution locate(String var1) {
         return FieldLocator.Resolution.Illegal.INSTANCE;
      }

      public Resolution locate(String var1, TypeDescription var2) {
         return FieldLocator.Resolution.Illegal.INSTANCE;
      }

      public FieldLocator make(TypeDescription var1) {
         return this;
      }
   }

   public interface Resolution {
      FieldDescription getField();

      boolean isResolved();

      public static enum Illegal implements Resolution {
         private static final Illegal[] $VALUES;
         INSTANCE;

         static {
            Illegal var0 = new Illegal("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new Illegal[]{var0};
         }

         public FieldDescription getField() {
            throw new IllegalStateException("Could not locate field");
         }

         public boolean isResolved() {
            return false;
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class Simple implements Resolution {
         private final FieldDescription fieldDescription;

         protected Simple(FieldDescription var1) {
            this.fieldDescription = var1;
         }

         public static Resolution ofBeanAccessor(FieldLocator var0, MethodDescription var1) {
            boolean var3 = ElementMatchers.isSetter().matches(var1);
            byte var2 = 3;
            String var5;
            if (var3) {
               var5 = var1.getInternalName().substring(3);
            } else {
               if (!ElementMatchers.isGetter().matches(var1)) {
                  return FieldLocator.Resolution.Illegal.INSTANCE;
               }

               String var4 = var1.getInternalName();
               if (var1.getInternalName().startsWith("is")) {
                  var2 = 2;
               }

               var5 = var4.substring(var2);
            }

            StringBuilder var6 = new StringBuilder();
            var6.append(Character.toLowerCase(var5.charAt(0)));
            var6.append(var5.substring(1));
            return var0.locate(var6.toString());
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.fieldDescription.equals(((Simple)var1).fieldDescription);
            }
         }

         public FieldDescription getField() {
            return this.fieldDescription;
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.fieldDescription.hashCode();
         }

         public boolean isResolved() {
            return true;
         }
      }
   }
}
