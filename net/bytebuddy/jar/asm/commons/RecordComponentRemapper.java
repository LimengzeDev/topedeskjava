package net.bytebuddy.jar.asm.commons;

import net.bytebuddy.jar.asm.AnnotationVisitor;
import net.bytebuddy.jar.asm.RecordComponentVisitor;
import net.bytebuddy.jar.asm.TypePath;

public class RecordComponentRemapper extends RecordComponentVisitor {
   protected final Remapper remapper;

   protected RecordComponentRemapper(int var1, RecordComponentVisitor var2, Remapper var3) {
      super(var1, var2);
      this.remapper = var3;
   }

   public RecordComponentRemapper(RecordComponentVisitor var1, Remapper var2) {
      this(589824, var1, var2);
   }

   protected AnnotationVisitor createAnnotationRemapper(String var1, AnnotationVisitor var2) {
      return (new AnnotationRemapper(this.api, var1, var2, this.remapper)).orDeprecatedValue(this.createAnnotationRemapper(var2));
   }

   @Deprecated
   protected AnnotationVisitor createAnnotationRemapper(AnnotationVisitor var1) {
      return new AnnotationRemapper(this.api, (String)null, var1, this.remapper);
   }

   public AnnotationVisitor visitAnnotation(String var1, boolean var2) {
      AnnotationVisitor var3 = super.visitAnnotation(this.remapper.mapDesc(var1), var2);
      AnnotationVisitor var4;
      if (var3 == null) {
         var4 = null;
      } else {
         var4 = this.createAnnotationRemapper(var1, var3);
      }

      return var4;
   }

   public AnnotationVisitor visitTypeAnnotation(int var1, TypePath var2, String var3, boolean var4) {
      AnnotationVisitor var5 = super.visitTypeAnnotation(var1, var2, this.remapper.mapDesc(var3), var4);
      if (var5 == null) {
         var5 = null;
      } else {
         var5 = this.createAnnotationRemapper(var3, var5);
      }

      return var5;
   }
}
