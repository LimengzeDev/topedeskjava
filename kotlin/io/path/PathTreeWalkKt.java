package kotlin.io.path;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a%\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0002\u0010\u0007\u001a\f\u0010\b\u001a\u00020\t*\u00020\nH\u0002¨\u0006\u000b"},
   d2 = {"keyOf", "", "path", "Ljava/nio/file/Path;", "linkOptions", "", "Ljava/nio/file/LinkOption;", "(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Ljava/lang/Object;", "createsCycle", "", "Lkotlin/io/path/PathNode;", "kotlin-stdlib-jdk7"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class PathTreeWalkKt {
   // $FF: synthetic method
   public static final boolean access$createsCycle(PathNode var0) {
      return createsCycle(var0);
   }

   // $FF: synthetic method
   public static final Object access$keyOf(Path var0, LinkOption[] var1) {
      return keyOf(var0, var1);
   }

   private static final boolean createsCycle(PathNode var0) {
      for(PathNode var2 = var0.getParent(); var2 != null; var2 = var2.getParent()) {
         if (var2.getKey() != null && var0.getKey() != null) {
            if (Intrinsics.areEqual(var2.getKey(), var0.getKey())) {
               return true;
            }
         } else {
            boolean var1;
            try {
               var1 = Files.isSameFile(var2.getPath(), var0.getPath());
            } catch (SecurityException | IOException var4) {
               continue;
            }

            if (var1) {
               return true;
            }
         }
      }

      return false;
   }

   private static final Object keyOf(Path var0, LinkOption[] var1) {
      Object var5;
      try {
         var1 = (LinkOption[])Arrays.copyOf(var1, var1.length);
         BasicFileAttributes var4 = Files.readAttributes(var0, BasicFileAttributes.class, (LinkOption[])Arrays.copyOf(var1, var1.length));
         Intrinsics.checkNotNullExpressionValue(var4, "readAttributes(this, A::class.java, *options)");
         var5 = var4.fileKey();
      } finally {
         ;
      }

      return var5;
   }
}
