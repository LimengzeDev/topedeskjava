package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ClassLiteralValue;

public interface KotlinJvmBinaryClass {
   KotlinClassHeader getClassHeader();

   ClassId getClassId();

   String getLocation();

   void loadClassAnnotations(AnnotationVisitor var1, byte[] var2);

   void visitMembers(MemberVisitor var1, byte[] var2);

   public interface AnnotationArgumentVisitor {
      void visit(Name var1, Object var2);

      AnnotationArgumentVisitor visitAnnotation(Name var1, ClassId var2);

      AnnotationArrayArgumentVisitor visitArray(Name var1);

      void visitClassLiteral(Name var1, ClassLiteralValue var2);

      void visitEnd();

      void visitEnum(Name var1, ClassId var2, Name var3);
   }

   public interface AnnotationArrayArgumentVisitor {
      void visit(Object var1);

      AnnotationArgumentVisitor visitAnnotation(ClassId var1);

      void visitClassLiteral(ClassLiteralValue var1);

      void visitEnd();

      void visitEnum(ClassId var1, Name var2);
   }

   public interface AnnotationVisitor {
      AnnotationArgumentVisitor visitAnnotation(ClassId var1, SourceElement var2);

      void visitEnd();
   }

   public interface MemberVisitor {
      AnnotationVisitor visitField(Name var1, String var2, Object var3);

      MethodAnnotationVisitor visitMethod(Name var1, String var2);
   }

   public interface MethodAnnotationVisitor extends AnnotationVisitor {
      AnnotationArgumentVisitor visitParameterAnnotation(int var1, ClassId var2, SourceElement var3);
   }
}
