package kotlin.io.path;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001Bw\u0012\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0002\u0010\u000bJ\u001a\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0016J\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J\u0018\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J\u0018\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\tH\u0016R$\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"},
   d2 = {"Lkotlin/io/path/FileVisitorImpl;", "Ljava/nio/file/SimpleFileVisitor;", "Ljava/nio/file/Path;", "onPreVisitDirectory", "Lkotlin/Function2;", "Ljava/nio/file/attribute/BasicFileAttributes;", "Ljava/nio/file/FileVisitResult;", "onVisitFile", "onVisitFileFailed", "Ljava/io/IOException;", "onPostVisitDirectory", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "postVisitDirectory", "dir", "exc", "preVisitDirectory", "attrs", "visitFile", "file", "visitFileFailed", "kotlin-stdlib-jdk7"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
final class FileVisitorImpl extends SimpleFileVisitor<Path> {
   private final Function2<Path, IOException, FileVisitResult> onPostVisitDirectory;
   private final Function2<Path, BasicFileAttributes, FileVisitResult> onPreVisitDirectory;
   private final Function2<Path, BasicFileAttributes, FileVisitResult> onVisitFile;
   private final Function2<Path, IOException, FileVisitResult> onVisitFileFailed;

   public FileVisitorImpl(Function2<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> var1, Function2<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> var2, Function2<? super Path, ? super IOException, ? extends FileVisitResult> var3, Function2<? super Path, ? super IOException, ? extends FileVisitResult> var4) {
      this.onPreVisitDirectory = var1;
      this.onVisitFile = var2;
      this.onVisitFileFailed = var3;
      this.onPostVisitDirectory = var4;
   }

   public FileVisitResult postVisitDirectory(Path var1, IOException var2) {
      Intrinsics.checkNotNullParameter(var1, "dir");
      Function2 var3 = this.onPostVisitDirectory;
      FileVisitResult var5;
      if (var3 != null) {
         FileVisitResult var4 = (FileVisitResult)var3.invoke(var1, var2);
         var5 = var4;
         if (var4 != null) {
            return var5;
         }
      }

      var5 = super.postVisitDirectory(var1, var2);
      Intrinsics.checkNotNullExpressionValue(var5, "super.postVisitDirectory(dir, exc)");
      return var5;
   }

   public FileVisitResult preVisitDirectory(Path var1, BasicFileAttributes var2) {
      Intrinsics.checkNotNullParameter(var1, "dir");
      Intrinsics.checkNotNullParameter(var2, "attrs");
      Function2 var3 = this.onPreVisitDirectory;
      FileVisitResult var5;
      if (var3 != null) {
         FileVisitResult var4 = (FileVisitResult)var3.invoke(var1, var2);
         var5 = var4;
         if (var4 != null) {
            return var5;
         }
      }

      var5 = super.preVisitDirectory(var1, var2);
      Intrinsics.checkNotNullExpressionValue(var5, "super.preVisitDirectory(dir, attrs)");
      return var5;
   }

   public FileVisitResult visitFile(Path var1, BasicFileAttributes var2) {
      Intrinsics.checkNotNullParameter(var1, "file");
      Intrinsics.checkNotNullParameter(var2, "attrs");
      Function2 var3 = this.onVisitFile;
      FileVisitResult var5;
      if (var3 != null) {
         FileVisitResult var4 = (FileVisitResult)var3.invoke(var1, var2);
         var5 = var4;
         if (var4 != null) {
            return var5;
         }
      }

      var5 = super.visitFile(var1, var2);
      Intrinsics.checkNotNullExpressionValue(var5, "super.visitFile(file, attrs)");
      return var5;
   }

   public FileVisitResult visitFileFailed(Path var1, IOException var2) {
      Intrinsics.checkNotNullParameter(var1, "file");
      Intrinsics.checkNotNullParameter(var2, "exc");
      Function2 var3 = this.onVisitFileFailed;
      FileVisitResult var5;
      if (var3 != null) {
         FileVisitResult var4 = (FileVisitResult)var3.invoke(var1, var2);
         var5 = var4;
         if (var4 != null) {
            return var5;
         }
      }

      var5 = super.visitFileFailed(var1, var2);
      Intrinsics.checkNotNullExpressionValue(var5, "super.visitFileFailed(file, exc)");
      return var5;
   }
}
