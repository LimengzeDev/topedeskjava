package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.KotlinMetadataFinder;

public interface KotlinClassFinder extends KotlinMetadataFinder {
   Result findKotlinClassOrContent(JavaClass var1);

   Result findKotlinClassOrContent(ClassId var1);

   public abstract static class Result {
      private Result() {
      }

      // $FF: synthetic method
      public Result(DefaultConstructorMarker var1) {
         this();
      }

      public final KotlinJvmBinaryClass toKotlinJvmBinaryClass() {
         boolean var1 = this instanceof KotlinClass;
         KotlinJvmBinaryClass var3 = null;
         KotlinClass var2;
         if (var1) {
            var2 = (KotlinClass)this;
         } else {
            var2 = null;
         }

         if (var2 != null) {
            var3 = var2.getKotlinJvmBinaryClass();
         }

         return var3;
      }

      public static final class ClassFileContent extends Result {
         private final byte[] content;

         public final byte[] getContent() {
            return this.content;
         }
      }

      public static final class KotlinClass extends Result {
         private final byte[] byteContent;
         private final KotlinJvmBinaryClass kotlinJvmBinaryClass;

         public KotlinClass(KotlinJvmBinaryClass var1, byte[] var2) {
            Intrinsics.checkNotNullParameter(var1, "kotlinJvmBinaryClass");
            super((DefaultConstructorMarker)null);
            this.kotlinJvmBinaryClass = var1;
            this.byteContent = var2;
         }

         // $FF: synthetic method
         public KotlinClass(KotlinJvmBinaryClass var1, byte[] var2, int var3, DefaultConstructorMarker var4) {
            if ((var3 & 2) != 0) {
               var2 = null;
            }

            this(var1, var2);
         }

         public final KotlinJvmBinaryClass getKotlinJvmBinaryClass() {
            return this.kotlinJvmBinaryClass;
         }
      }
   }
}
