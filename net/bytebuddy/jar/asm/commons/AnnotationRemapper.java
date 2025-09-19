package net.bytebuddy.jar.asm.commons;

import net.bytebuddy.jar.asm.AnnotationVisitor;

public class AnnotationRemapper extends AnnotationVisitor {
   protected final String descriptor;
   protected final Remapper remapper;

   protected AnnotationRemapper(int var1, String var2, AnnotationVisitor var3, Remapper var4) {
      super(var1, var3);
      this.descriptor = var2;
      this.remapper = var4;
   }

   @Deprecated
   protected AnnotationRemapper(int var1, AnnotationVisitor var2, Remapper var3) {
      this(var1, (String)null, var2, var3);
   }

   public AnnotationRemapper(String var1, AnnotationVisitor var2, Remapper var3) {
      this(589824, var1, var2, var3);
   }

   @Deprecated
   public AnnotationRemapper(AnnotationVisitor var1, Remapper var2) {
      this((String)null, var1, var2);
   }

   private String mapAnnotationAttributeName(String var1) {
      String var2 = this.descriptor;
      return var2 == null ? var1 : this.remapper.mapAnnotationAttributeName(var2, var1);
   }

   protected AnnotationVisitor createAnnotationRemapper(String var1, AnnotationVisitor var2) {
      return (new AnnotationRemapper(this.api, var1, var2, this.remapper)).orDeprecatedValue(this.createAnnotationRemapper(var2));
   }

   @Deprecated
   protected AnnotationVisitor createAnnotationRemapper(AnnotationVisitor var1) {
      return new AnnotationRemapper(this.api, (String)null, var1, this.remapper);
   }

   final AnnotationVisitor orDeprecatedValue(AnnotationVisitor var1) {
      if (var1.getClass() == this.getClass()) {
         AnnotationRemapper var2 = (AnnotationRemapper)var1;
         if (var2.api == this.api && var2.av == this.av && var2.remapper == this.remapper) {
            return this;
         }
      }

      return var1;
   }

   public void visit(String var1, Object var2) {
      super.visit(this.mapAnnotationAttributeName(var1), this.remapper.mapValue(var2));
   }

   public AnnotationVisitor visitAnnotation(String var1, String var2) {
      AnnotationVisitor var3 = super.visitAnnotation(this.mapAnnotationAttributeName(var1), this.remapper.mapDesc(var2));
      if (var3 == null) {
         return null;
      } else {
         Object var4;
         if (var3 == this.av) {
            var4 = this;
         } else {
            var4 = this.createAnnotationRemapper(var2, var3);
         }

         return (AnnotationVisitor)var4;
      }
   }

   public AnnotationVisitor visitArray(String var1) {
      AnnotationVisitor var2 = super.visitArray(this.mapAnnotationAttributeName(var1));
      if (var2 == null) {
         return null;
      } else {
         Object var3;
         if (var2 == this.av) {
            var3 = this;
         } else {
            var3 = this.createAnnotationRemapper((String)null, var2);
         }

         return (AnnotationVisitor)var3;
      }
   }

   public void visitEnum(String var1, String var2, String var3) {
      super.visitEnum(this.mapAnnotationAttributeName(var1), this.remapper.mapDesc(var2), var3);
   }
}
