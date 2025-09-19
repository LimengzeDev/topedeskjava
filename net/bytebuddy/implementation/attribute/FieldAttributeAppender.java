package net.bytebuddy.implementation.attribute;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.jar.asm.FieldVisitor;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface FieldAttributeAppender {
   void apply(FieldVisitor var1, FieldDescription var2, AnnotationValueFilter var3);

   @HashCodeAndEqualsPlugin.Enhance
   public static class Compound implements FieldAttributeAppender {
      private final List<FieldAttributeAppender> fieldAttributeAppenders;

      public Compound(List<? extends FieldAttributeAppender> var1) {
         this.fieldAttributeAppenders = new ArrayList();
         Iterator var3 = var1.iterator();

         while(var3.hasNext()) {
            FieldAttributeAppender var2 = (FieldAttributeAppender)var3.next();
            if (var2 instanceof Compound) {
               this.fieldAttributeAppenders.addAll(((Compound)var2).fieldAttributeAppenders);
            } else if (!(var2 instanceof NoOp)) {
               this.fieldAttributeAppenders.add(var2);
            }
         }

      }

      public Compound(FieldAttributeAppender... var1) {
         this(Arrays.asList(var1));
      }

      public void apply(FieldVisitor var1, FieldDescription var2, AnnotationValueFilter var3) {
         Iterator var4 = this.fieldAttributeAppenders.iterator();

         while(var4.hasNext()) {
            ((FieldAttributeAppender)var4.next()).apply(var1, var2, var3);
         }

      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.fieldAttributeAppenders.equals(((Compound)var1).fieldAttributeAppenders);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.fieldAttributeAppenders.hashCode();
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Explicit implements FieldAttributeAppender, Factory {
      private final List<? extends AnnotationDescription> annotations;

      public Explicit(List<? extends AnnotationDescription> var1) {
         this.annotations = var1;
      }

      public void apply(FieldVisitor var1, FieldDescription var2, AnnotationValueFilter var3) {
         Object var4 = new AnnotationAppender.Default(new AnnotationAppender.Target.OnField(var1));

         for(Iterator var5 = this.annotations.iterator(); var5.hasNext(); var4 = ((AnnotationAppender)var4).append((AnnotationDescription)var5.next(), var3)) {
         }

      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.annotations.equals(((Explicit)var1).annotations);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.annotations.hashCode();
      }

      public FieldAttributeAppender make(TypeDescription var1) {
         return this;
      }
   }

   public interface Factory {
      FieldAttributeAppender make(TypeDescription var1);

      @HashCodeAndEqualsPlugin.Enhance
      public static class Compound implements Factory {
         private final List<Factory> factories;

         public Compound(List<? extends Factory> var1) {
            this.factories = new ArrayList();
            Iterator var3 = var1.iterator();

            while(var3.hasNext()) {
               Factory var2 = (Factory)var3.next();
               if (var2 instanceof Compound) {
                  this.factories.addAll(((Compound)var2).factories);
               } else if (!(var2 instanceof NoOp)) {
                  this.factories.add(var2);
               }
            }

         }

         public Compound(Factory... var1) {
            this(Arrays.asList(var1));
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.factories.equals(((Compound)var1).factories);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.factories.hashCode();
         }

         public FieldAttributeAppender make(TypeDescription var1) {
            ArrayList var2 = new ArrayList(this.factories.size());
            Iterator var3 = this.factories.iterator();

            while(var3.hasNext()) {
               var2.add(((Factory)var3.next()).make(var1));
            }

            return new Compound(var2);
         }
      }
   }

   public static enum ForInstrumentedField implements FieldAttributeAppender, Factory {
      private static final ForInstrumentedField[] $VALUES;
      INSTANCE;

      static {
         ForInstrumentedField var0 = new ForInstrumentedField("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new ForInstrumentedField[]{var0};
      }

      public void apply(FieldVisitor var1, FieldDescription var2, AnnotationValueFilter var3) {
         AnnotationAppender.Default var4 = new AnnotationAppender.Default(new AnnotationAppender.Target.OnField(var1));
         AnnotationAppender var5 = (AnnotationAppender)var2.getType().accept(AnnotationAppender.ForTypeAnnotations.ofFieldType(var4, var3));

         for(Iterator var6 = var2.getDeclaredAnnotations().iterator(); var6.hasNext(); var5 = var5.append((AnnotationDescription)var6.next(), var3)) {
         }

      }

      public FieldAttributeAppender make(TypeDescription var1) {
         return this;
      }
   }

   public static enum NoOp implements FieldAttributeAppender, Factory {
      private static final NoOp[] $VALUES;
      INSTANCE;

      static {
         NoOp var0 = new NoOp("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new NoOp[]{var0};
      }

      public void apply(FieldVisitor var1, FieldDescription var2, AnnotationValueFilter var3) {
      }

      public FieldAttributeAppender make(TypeDescription var1) {
         return this;
      }
   }
}
