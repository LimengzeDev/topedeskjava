package net.bytebuddy.jar.asm.commons;

import java.util.List;
import net.bytebuddy.jar.asm.AnnotationVisitor;
import net.bytebuddy.jar.asm.Attribute;
import net.bytebuddy.jar.asm.ClassVisitor;
import net.bytebuddy.jar.asm.FieldVisitor;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.jar.asm.ModuleVisitor;
import net.bytebuddy.jar.asm.RecordComponentVisitor;
import net.bytebuddy.jar.asm.TypePath;

public class ClassRemapper extends ClassVisitor {
   protected String className;
   protected final Remapper remapper;

   protected ClassRemapper(int var1, ClassVisitor var2, Remapper var3) {
      super(var1, var2);
      this.remapper = var3;
   }

   public ClassRemapper(ClassVisitor var1, Remapper var2) {
      this(589824, var1, var2);
   }

   protected AnnotationVisitor createAnnotationRemapper(String var1, AnnotationVisitor var2) {
      return (new AnnotationRemapper(this.api, var1, var2, this.remapper)).orDeprecatedValue(this.createAnnotationRemapper(var2));
   }

   @Deprecated
   protected AnnotationVisitor createAnnotationRemapper(AnnotationVisitor var1) {
      return new AnnotationRemapper(this.api, (String)null, var1, this.remapper);
   }

   protected FieldVisitor createFieldRemapper(FieldVisitor var1) {
      return new FieldRemapper(this.api, var1, this.remapper);
   }

   protected MethodVisitor createMethodRemapper(MethodVisitor var1) {
      return new MethodRemapper(this.api, var1, this.remapper);
   }

   protected ModuleVisitor createModuleRemapper(ModuleVisitor var1) {
      return new ModuleRemapper(this.api, var1, this.remapper);
   }

   protected RecordComponentVisitor createRecordComponentRemapper(RecordComponentVisitor var1) {
      return new RecordComponentRemapper(this.api, var1, this.remapper);
   }

   public void visit(int var1, int var2, String var3, String var4, String var5, String[] var6) {
      this.className = var3;
      String var7 = this.remapper.mapType(var3);
      var4 = this.remapper.mapSignature(var4, false);
      var5 = this.remapper.mapType(var5);
      String[] var8;
      if (var6 == null) {
         var8 = null;
      } else {
         var8 = this.remapper.mapTypes(var6);
      }

      super.visit(var1, var2, var7, var4, var5, var8);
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

   public void visitAttribute(Attribute var1) {
      if (var1 instanceof ModuleHashesAttribute) {
         List var3 = ((ModuleHashesAttribute)var1).modules;

         for(int var2 = 0; var2 < var3.size(); ++var2) {
            var3.set(var2, this.remapper.mapModuleName((String)var3.get(var2)));
         }
      }

      super.visitAttribute(var1);
   }

   public FieldVisitor visitField(int var1, String var2, String var3, String var4, Object var5) {
      String var6 = this.remapper.mapFieldName(this.className, var2, var3);
      String var7 = this.remapper.mapDesc(var3);
      var4 = this.remapper.mapSignature(var4, true);
      var3 = null;
      Object var8;
      if (var5 == null) {
         var8 = null;
      } else {
         var8 = this.remapper.mapValue(var5);
      }

      FieldVisitor var9 = super.visitField(var1, var6, var7, var4, var8);
      if (var9 == null) {
         var9 = var3;
      } else {
         var9 = this.createFieldRemapper(var9);
      }

      return var9;
   }

   public void visitInnerClass(String var1, String var2, String var3, int var4) {
      String var7 = this.remapper.mapType(var1);
      Object var6 = null;
      String var5;
      if (var2 == null) {
         var5 = null;
      } else {
         var5 = this.remapper.mapType(var2);
      }

      if (var3 == null) {
         var1 = (String)var6;
      } else {
         var1 = this.remapper.mapInnerClassName(var1, var2, var3);
      }

      super.visitInnerClass(var7, var5, var1, var4);
   }

   public MethodVisitor visitMethod(int var1, String var2, String var3, String var4, String[] var5) {
      String var6 = this.remapper.mapMethodDesc(var3);
      String var7 = this.remapper.mapMethodName(this.className, var2, var3);
      var4 = this.remapper.mapSignature(var4, false);
      var3 = null;
      String[] var8;
      if (var5 == null) {
         var8 = null;
      } else {
         var8 = this.remapper.mapTypes(var5);
      }

      MethodVisitor var9 = super.visitMethod(var1, var7, var6, var4, var8);
      if (var9 == null) {
         var9 = var3;
      } else {
         var9 = this.createMethodRemapper(var9);
      }

      return var9;
   }

   public ModuleVisitor visitModule(String var1, int var2, String var3) {
      ModuleVisitor var4 = super.visitModule(this.remapper.mapModuleName(var1), var2, var3);
      if (var4 == null) {
         var4 = null;
      } else {
         var4 = this.createModuleRemapper(var4);
      }

      return var4;
   }

   public void visitNestHost(String var1) {
      super.visitNestHost(this.remapper.mapType(var1));
   }

   public void visitNestMember(String var1) {
      super.visitNestMember(this.remapper.mapType(var1));
   }

   public void visitOuterClass(String var1, String var2, String var3) {
      String var5 = this.remapper.mapType(var1);
      Object var4 = null;
      if (var2 == null) {
         var1 = null;
      } else {
         var1 = this.remapper.mapMethodName(var1, var2, var3);
      }

      if (var3 == null) {
         var2 = (String)var4;
      } else {
         var2 = this.remapper.mapMethodDesc(var3);
      }

      super.visitOuterClass(var5, var1, var2);
   }

   public void visitPermittedSubclass(String var1) {
      super.visitPermittedSubclass(this.remapper.mapType(var1));
   }

   public RecordComponentVisitor visitRecordComponent(String var1, String var2, String var3) {
      RecordComponentVisitor var4 = super.visitRecordComponent(this.remapper.mapRecordComponentName(this.className, var1, var2), this.remapper.mapDesc(var2), this.remapper.mapSignature(var3, true));
      if (var4 == null) {
         var4 = null;
      } else {
         var4 = this.createRecordComponentRemapper(var4);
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
