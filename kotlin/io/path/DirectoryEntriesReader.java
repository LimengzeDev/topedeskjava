package kotlin.io.path;

import java.nio.file.FileVisitResult;
import java.nio.file.FileVisitor;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00122\u0006\u0010\u0006\u001a\u00020\u0007J\u0018\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"},
   d2 = {"Lkotlin/io/path/DirectoryEntriesReader;", "Ljava/nio/file/SimpleFileVisitor;", "Ljava/nio/file/Path;", "followLinks", "", "(Z)V", "directoryNode", "Lkotlin/io/path/PathNode;", "entries", "Lkotlin/collections/ArrayDeque;", "getFollowLinks", "()Z", "preVisitDirectory", "Ljava/nio/file/FileVisitResult;", "dir", "attrs", "Ljava/nio/file/attribute/BasicFileAttributes;", "readEntries", "", "visitFile", "file", "kotlin-stdlib-jdk7"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
final class DirectoryEntriesReader extends SimpleFileVisitor<Path> {
   private PathNode directoryNode;
   private ArrayDeque<PathNode> entries;
   private final boolean followLinks;

   public DirectoryEntriesReader(boolean var1) {
      this.followLinks = var1;
      this.entries = new ArrayDeque();
   }

   public final boolean getFollowLinks() {
      return this.followLinks;
   }

   public FileVisitResult preVisitDirectory(Path var1, BasicFileAttributes var2) {
      Intrinsics.checkNotNullParameter(var1, "dir");
      Intrinsics.checkNotNullParameter(var2, "attrs");
      PathNode var3 = new PathNode(var1, var2.fileKey(), this.directoryNode);
      this.entries.add(var3);
      FileVisitResult var4 = super.preVisitDirectory(var1, var2);
      Intrinsics.checkNotNullExpressionValue(var4, "super.preVisitDirectory(dir, attrs)");
      return var4;
   }

   public final List<PathNode> readEntries(PathNode var1) {
      Intrinsics.checkNotNullParameter(var1, "directoryNode");
      this.directoryNode = var1;
      Files.walkFileTree(var1.getPath(), LinkFollowing.INSTANCE.toVisitOptions(this.followLinks), 1, (FileVisitor)this);
      this.entries.removeFirst();
      ArrayDeque var2 = this.entries;
      this.entries = new ArrayDeque();
      return (List)var2;
   }

   public FileVisitResult visitFile(Path var1, BasicFileAttributes var2) {
      Intrinsics.checkNotNullParameter(var1, "file");
      Intrinsics.checkNotNullParameter(var2, "attrs");
      PathNode var3 = new PathNode(var1, (Object)null, this.directoryNode);
      this.entries.add(var3);
      FileVisitResult var4 = super.visitFile(var1, var2);
      Intrinsics.checkNotNullExpressionValue(var4, "super.visitFile(file, attrs)");
      return var4;
   }
}
