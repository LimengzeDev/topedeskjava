package kotlin.reflect.jvm.internal.impl.load.kotlin.header;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.BitEncoding;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ClassLiteralValue;

public class ReadKotlinClassHeaderAnnotationVisitor implements KotlinJvmBinaryClass.AnnotationVisitor {
   private static final Map<ClassId, KotlinClassHeader.Kind> HEADER_KINDS;
   private static final boolean IGNORE_OLD_METADATA = "true".equals(System.getProperty("kotlin.ignore.old.metadata"));
   private String[] data = null;
   private int extraInt = 0;
   private String extraString = null;
   private KotlinClassHeader.Kind headerKind = null;
   private String[] incompatibleData = null;
   private int[] metadataVersionArray = null;
   private String packageName = null;
   private String[] serializedIrFields = null;
   private String[] strings = null;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      Object[] var1 = new Object[3];
      if (var0 != 1) {
         var1[0] = "classId";
      } else {
         var1[0] = "source";
      }

      var1[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor";
      var1[2] = "visitAnnotation";
      throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
   }

   static {
      HashMap var0 = new HashMap();
      HEADER_KINDS = var0;
      var0.put(ClassId.topLevel(new FqName("kotlin.jvm.internal.KotlinClass")), KotlinClassHeader.Kind.CLASS);
      var0.put(ClassId.topLevel(new FqName("kotlin.jvm.internal.KotlinFileFacade")), KotlinClassHeader.Kind.FILE_FACADE);
      var0.put(ClassId.topLevel(new FqName("kotlin.jvm.internal.KotlinMultifileClass")), KotlinClassHeader.Kind.MULTIFILE_CLASS);
      var0.put(ClassId.topLevel(new FqName("kotlin.jvm.internal.KotlinMultifileClassPart")), KotlinClassHeader.Kind.MULTIFILE_CLASS_PART);
      var0.put(ClassId.topLevel(new FqName("kotlin.jvm.internal.KotlinSyntheticClass")), KotlinClassHeader.Kind.SYNTHETIC_CLASS);
   }

   private boolean shouldHaveData() {
      boolean var1;
      if (this.headerKind != KotlinClassHeader.Kind.CLASS && this.headerKind != KotlinClassHeader.Kind.FILE_FACADE && this.headerKind != KotlinClassHeader.Kind.MULTIFILE_CLASS_PART) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public KotlinClassHeader createHeader() {
      KotlinClassHeader.Kind var3 = this.headerKind;
      byte[] var2 = null;
      if (var3 != null && this.metadataVersionArray != null) {
         int[] var5 = this.metadataVersionArray;
         boolean var1;
         if ((this.extraInt & 8) != 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         JvmMetadataVersion var6 = new JvmMetadataVersion(var5, var1);
         if (!var6.isCompatible()) {
            this.incompatibleData = this.data;
            this.data = null;
         } else if (this.shouldHaveData() && this.data == null) {
            return null;
         }

         String[] var4 = this.serializedIrFields;
         if (var4 != null) {
            var2 = BitEncoding.decodeBytes(var4);
         }

         return new KotlinClassHeader(this.headerKind, var6, this.data, this.incompatibleData, this.strings, this.extraString, this.extraInt, this.packageName, var2);
      } else {
         return null;
      }
   }

   public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation(ClassId var1, SourceElement var2) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      FqName var4 = var1.asSingleFqName();
      if (var4.equals(JvmAnnotationNames.METADATA_FQ_NAME)) {
         return new KotlinMetadataArgumentVisitor(this);
      } else if (var4.equals(JvmAnnotationNames.SERIALIZED_IR_FQ_NAME)) {
         return new KotlinSerializedIrArgumentVisitor(this);
      } else if (IGNORE_OLD_METADATA) {
         return null;
      } else if (this.headerKind != null) {
         return null;
      } else {
         KotlinClassHeader.Kind var3 = (KotlinClassHeader.Kind)HEADER_KINDS.get(var1);
         if (var3 != null) {
            this.headerKind = var3;
            return new OldDeprecatedAnnotationArgumentVisitor(this);
         } else {
            return null;
         }
      }
   }

   public void visitEnd() {
   }

   private abstract static class CollectStringArrayAnnotationVisitor implements KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor {
      private final List<String> strings = new ArrayList();

      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         Object[] var1 = new Object[3];
         if (var0 != 1) {
            if (var0 != 2) {
               if (var0 != 3) {
                  var1[0] = "enumClassId";
               } else {
                  var1[0] = "classId";
               }
            } else {
               var1[0] = "classLiteralValue";
            }
         } else {
            var1[0] = "enumEntryName";
         }

         var1[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$CollectStringArrayAnnotationVisitor";
         if (var0 != 2) {
            if (var0 != 3) {
               var1[2] = "visitEnum";
            } else {
               var1[2] = "visitAnnotation";
            }
         } else {
            var1[2] = "visitClassLiteral";
         }

         throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
      }

      public CollectStringArrayAnnotationVisitor() {
      }

      public void visit(Object var1) {
         if (var1 instanceof String) {
            this.strings.add((String)var1);
         }

      }

      public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation(ClassId var1) {
         if (var1 == null) {
            $$$reportNull$$$0(3);
         }

         return null;
      }

      public void visitClassLiteral(ClassLiteralValue var1) {
         if (var1 == null) {
            $$$reportNull$$$0(2);
         }

      }

      public void visitEnd() {
         this.visitEnd((String[])this.strings.toArray(new String[0]));
      }

      protected abstract void visitEnd(String[] var1);

      public void visitEnum(ClassId var1, Name var2) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         if (var2 == null) {
            $$$reportNull$$$0(1);
         }

      }
   }

   private class KotlinMetadataArgumentVisitor implements KotlinJvmBinaryClass.AnnotationArgumentVisitor {
      final ReadKotlinClassHeaderAnnotationVisitor this$0;

      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         Object[] var1 = new Object[3];
         if (var0 != 1) {
            if (var0 != 2) {
               if (var0 != 3) {
                  var1[0] = "classLiteralValue";
               } else {
                  var1[0] = "classId";
               }
            } else {
               var1[0] = "enumEntryName";
            }
         } else {
            var1[0] = "enumClassId";
         }

         var1[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor";
         if (var0 != 1 && var0 != 2) {
            if (var0 != 3) {
               var1[2] = "visitClassLiteral";
            } else {
               var1[2] = "visitAnnotation";
            }
         } else {
            var1[2] = "visitEnum";
         }

         throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
      }

      private KotlinMetadataArgumentVisitor(ReadKotlinClassHeaderAnnotationVisitor var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      KotlinMetadataArgumentVisitor(ReadKotlinClassHeaderAnnotationVisitor var1, Object var2) {
         this(var1);
      }

      private KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor dataArrayVisitor() {
         return new CollectStringArrayAnnotationVisitor(this) {
            final KotlinMetadataArgumentVisitor this$1;

            // $FF: synthetic method
            private static void $$$reportNull$$$0(int var0) {
               throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$1", "visitEnd"));
            }

            {
               this.this$1 = var1;
            }

            protected void visitEnd(String[] var1) {
               if (var1 == null) {
                  $$$reportNull$$$0(0);
               }

               this.this$1.this$0.data = var1;
            }
         };
      }

      private KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor stringsArrayVisitor() {
         return new CollectStringArrayAnnotationVisitor(this) {
            final KotlinMetadataArgumentVisitor this$1;

            // $FF: synthetic method
            private static void $$$reportNull$$$0(int var0) {
               throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$2", "visitEnd"));
            }

            {
               this.this$1 = var1;
            }

            protected void visitEnd(String[] var1) {
               if (var1 == null) {
                  $$$reportNull$$$0(0);
               }

               this.this$1.this$0.strings = var1;
            }
         };
      }

      public void visit(Name var1, Object var2) {
         if (var1 != null) {
            String var3 = var1.asString();
            if ("k".equals(var3)) {
               if (var2 instanceof Integer) {
                  this.this$0.headerKind = KotlinClassHeader.Kind.getById((Integer)var2);
               }
            } else if ("mv".equals(var3)) {
               if (var2 instanceof int[]) {
                  this.this$0.metadataVersionArray = (int[])var2;
               }
            } else if ("xs".equals(var3)) {
               if (var2 instanceof String) {
                  this.this$0.extraString = (String)var2;
               }
            } else if ("xi".equals(var3)) {
               if (var2 instanceof Integer) {
                  this.this$0.extraInt = (Integer)var2;
               }
            } else if ("pn".equals(var3) && var2 instanceof String) {
               this.this$0.packageName = (String)var2;
            }

         }
      }

      public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation(Name var1, ClassId var2) {
         if (var2 == null) {
            $$$reportNull$$$0(3);
         }

         return null;
      }

      public KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor visitArray(Name var1) {
         String var2;
         if (var1 != null) {
            var2 = var1.asString();
         } else {
            var2 = null;
         }

         if ("d1".equals(var2)) {
            return this.dataArrayVisitor();
         } else {
            return "d2".equals(var2) ? this.stringsArrayVisitor() : null;
         }
      }

      public void visitClassLiteral(Name var1, ClassLiteralValue var2) {
         if (var2 == null) {
            $$$reportNull$$$0(0);
         }

      }

      public void visitEnd() {
      }

      public void visitEnum(Name var1, ClassId var2, Name var3) {
         if (var2 == null) {
            $$$reportNull$$$0(1);
         }

         if (var3 == null) {
            $$$reportNull$$$0(2);
         }

      }
   }

   private class KotlinSerializedIrArgumentVisitor implements KotlinJvmBinaryClass.AnnotationArgumentVisitor {
      final ReadKotlinClassHeaderAnnotationVisitor this$0;

      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         Object[] var1 = new Object[3];
         if (var0 != 1) {
            if (var0 != 2) {
               if (var0 != 3) {
                  var1[0] = "classLiteralValue";
               } else {
                  var1[0] = "classId";
               }
            } else {
               var1[0] = "enumEntryName";
            }
         } else {
            var1[0] = "enumClassId";
         }

         var1[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor";
         if (var0 != 1 && var0 != 2) {
            if (var0 != 3) {
               var1[2] = "visitClassLiteral";
            } else {
               var1[2] = "visitAnnotation";
            }
         } else {
            var1[2] = "visitEnum";
         }

         throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
      }

      private KotlinSerializedIrArgumentVisitor(ReadKotlinClassHeaderAnnotationVisitor var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      KotlinSerializedIrArgumentVisitor(ReadKotlinClassHeaderAnnotationVisitor var1, Object var2) {
         this(var1);
      }

      private KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor serializedIrArrayVisitor() {
         return new CollectStringArrayAnnotationVisitor(this) {
            final KotlinSerializedIrArgumentVisitor this$1;

            // $FF: synthetic method
            private static void $$$reportNull$$$0(int var0) {
               throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor$1", "visitEnd"));
            }

            {
               this.this$1 = var1;
            }

            protected void visitEnd(String[] var1) {
               if (var1 == null) {
                  $$$reportNull$$$0(0);
               }

               this.this$1.this$0.serializedIrFields = var1;
            }
         };
      }

      public void visit(Name var1, Object var2) {
      }

      public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation(Name var1, ClassId var2) {
         if (var2 == null) {
            $$$reportNull$$$0(3);
         }

         return null;
      }

      public KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor visitArray(Name var1) {
         String var2;
         if (var1 != null) {
            var2 = var1.asString();
         } else {
            var2 = null;
         }

         return "b".equals(var2) ? this.serializedIrArrayVisitor() : null;
      }

      public void visitClassLiteral(Name var1, ClassLiteralValue var2) {
         if (var2 == null) {
            $$$reportNull$$$0(0);
         }

      }

      public void visitEnd() {
      }

      public void visitEnum(Name var1, ClassId var2, Name var3) {
         if (var2 == null) {
            $$$reportNull$$$0(1);
         }

         if (var3 == null) {
            $$$reportNull$$$0(2);
         }

      }
   }

   private class OldDeprecatedAnnotationArgumentVisitor implements KotlinJvmBinaryClass.AnnotationArgumentVisitor {
      final ReadKotlinClassHeaderAnnotationVisitor this$0;

      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         Object[] var1 = new Object[3];
         if (var0 != 1) {
            if (var0 != 2) {
               if (var0 != 3) {
                  var1[0] = "classLiteralValue";
               } else {
                  var1[0] = "classId";
               }
            } else {
               var1[0] = "enumEntryName";
            }
         } else {
            var1[0] = "enumClassId";
         }

         var1[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor";
         if (var0 != 1 && var0 != 2) {
            if (var0 != 3) {
               var1[2] = "visitClassLiteral";
            } else {
               var1[2] = "visitAnnotation";
            }
         } else {
            var1[2] = "visitEnum";
         }

         throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
      }

      private OldDeprecatedAnnotationArgumentVisitor(ReadKotlinClassHeaderAnnotationVisitor var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      OldDeprecatedAnnotationArgumentVisitor(ReadKotlinClassHeaderAnnotationVisitor var1, Object var2) {
         this(var1);
      }

      private KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor dataArrayVisitor() {
         return new CollectStringArrayAnnotationVisitor(this) {
            final OldDeprecatedAnnotationArgumentVisitor this$1;

            // $FF: synthetic method
            private static void $$$reportNull$$$0(int var0) {
               throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "data", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$1", "visitEnd"));
            }

            {
               this.this$1 = var1;
            }

            protected void visitEnd(String[] var1) {
               if (var1 == null) {
                  $$$reportNull$$$0(0);
               }

               this.this$1.this$0.data = var1;
            }
         };
      }

      private KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor stringsArrayVisitor() {
         return new CollectStringArrayAnnotationVisitor(this) {
            final OldDeprecatedAnnotationArgumentVisitor this$1;

            // $FF: synthetic method
            private static void $$$reportNull$$$0(int var0) {
               throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "data", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$2", "visitEnd"));
            }

            {
               this.this$1 = var1;
            }

            protected void visitEnd(String[] var1) {
               if (var1 == null) {
                  $$$reportNull$$$0(0);
               }

               this.this$1.this$0.strings = var1;
            }
         };
      }

      public void visit(Name var1, Object var2) {
         if (var1 != null) {
            String var4 = var1.asString();
            if ("version".equals(var4)) {
               if (var2 instanceof int[]) {
                  this.this$0.metadataVersionArray = (int[])var2;
               }
            } else if ("multifileClassName".equals(var4)) {
               ReadKotlinClassHeaderAnnotationVisitor var3 = this.this$0;
               if (var2 instanceof String) {
                  var4 = (String)var2;
               } else {
                  var4 = null;
               }

               var3.extraString = var4;
            }

         }
      }

      public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation(Name var1, ClassId var2) {
         if (var2 == null) {
            $$$reportNull$$$0(3);
         }

         return null;
      }

      public KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor visitArray(Name var1) {
         String var2;
         if (var1 != null) {
            var2 = var1.asString();
         } else {
            var2 = null;
         }

         if (!"data".equals(var2) && !"filePartClassNames".equals(var2)) {
            return "strings".equals(var2) ? this.stringsArrayVisitor() : null;
         } else {
            return this.dataArrayVisitor();
         }
      }

      public void visitClassLiteral(Name var1, ClassLiteralValue var2) {
         if (var2 == null) {
            $$$reportNull$$$0(0);
         }

      }

      public void visitEnd() {
      }

      public void visitEnum(Name var1, ClassId var2, Name var3) {
         if (var2 == null) {
            $$$reportNull$$$0(1);
         }

         if (var3 == null) {
            $$$reportNull$$$0(2);
         }

      }
   }
}
