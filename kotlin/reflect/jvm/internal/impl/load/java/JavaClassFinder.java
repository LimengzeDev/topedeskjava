package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Arrays;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public interface JavaClassFinder {
   JavaClass findClass(Request var1);

   JavaPackage findPackage(FqName var1, boolean var2);

   Set<String> knownClassNamesInPackage(FqName var1);

   public static final class DefaultImpls {
      // $FF: synthetic method
      public static JavaPackage findPackage$default(JavaClassFinder var0, FqName var1, boolean var2, int var3, Object var4) {
         if (var4 == null) {
            if ((var3 & 2) != 0) {
               var2 = true;
            }

            return var0.findPackage(var1, var2);
         } else {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findPackage");
         }
      }
   }

   public static final class Request {
      private final ClassId classId;
      private final JavaClass outerClass;
      private final byte[] previouslyFoundClassFileContent;

      public Request(ClassId var1, byte[] var2, JavaClass var3) {
         Intrinsics.checkNotNullParameter(var1, "classId");
         super();
         this.classId = var1;
         this.previouslyFoundClassFileContent = var2;
         this.outerClass = var3;
      }

      // $FF: synthetic method
      public Request(ClassId var1, byte[] var2, JavaClass var3, int var4, DefaultConstructorMarker var5) {
         if ((var4 & 2) != 0) {
            var2 = null;
         }

         if ((var4 & 4) != 0) {
            var3 = null;
         }

         this(var1, var2, var3);
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof Request)) {
            return false;
         } else {
            Request var2 = (Request)var1;
            if (!Intrinsics.areEqual(this.classId, var2.classId)) {
               return false;
            } else if (!Intrinsics.areEqual(this.previouslyFoundClassFileContent, var2.previouslyFoundClassFileContent)) {
               return false;
            } else {
               return Intrinsics.areEqual(this.outerClass, var2.outerClass);
            }
         }
      }

      public final ClassId getClassId() {
         return this.classId;
      }

      public int hashCode() {
         int var3 = this.classId.hashCode();
         byte[] var4 = this.previouslyFoundClassFileContent;
         int var2 = 0;
         int var1;
         if (var4 == null) {
            var1 = 0;
         } else {
            var1 = Arrays.hashCode(var4);
         }

         JavaClass var5 = this.outerClass;
         if (var5 != null) {
            var2 = var5.hashCode();
         }

         return (var3 * 31 + var1) * 31 + var2;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Request(classId=");
         var1.append(this.classId);
         var1.append(", previouslyFoundClassFileContent=");
         var1.append(Arrays.toString(this.previouslyFoundClassFileContent));
         var1.append(", outerClass=");
         var1.append(this.outerClass);
         var1.append(')');
         return var1.toString();
      }
   }
}
