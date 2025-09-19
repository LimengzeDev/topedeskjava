package okio;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

@Metadata(
   d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0016J\u0018\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\nH\u0016J\u0018\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0016J\u0018\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u00172\u0006\u0010\u0012\u001a\u00020\bH\u0016J\u0018\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00172\u0006\u0010\u0012\u001a\u00020\bH\u0016J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u001a2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\nH\u0016J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0010\u001a\u00020\bH\u0016J \u0010\u001e\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0016J\u0018\u0010\"\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010#\u001a\u00020$2\u0006\u0010\u0007\u001a\u00020\bH\u0016J \u0010%\u001a\u00020$2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010&\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\nH\u0016J\u0010\u0010\r\u001a\u00020'2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010(\u001a\u00020 H\u0016R\u0013\u0010\u0002\u001a\u00020\u00018\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0004¨\u0006)"},
   d2 = {"Lokio/ForwardingFileSystem;", "Lokio/FileSystem;", "delegate", "(Lokio/FileSystem;)V", "()Lokio/FileSystem;", "appendingSink", "Lokio/Sink;", "file", "Lokio/Path;", "mustExist", "", "atomicMove", "", "source", "target", "canonicalize", "path", "createDirectory", "dir", "mustCreate", "createSymlink", "delete", "list", "", "listOrNull", "listRecursively", "Lkotlin/sequences/Sequence;", "followSymlinks", "metadataOrNull", "Lokio/FileMetadata;", "onPathParameter", "functionName", "", "parameterName", "onPathResult", "openReadOnly", "Lokio/FileHandle;", "openReadWrite", "sink", "Lokio/Source;", "toString", "okio"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public abstract class ForwardingFileSystem extends FileSystem {
   private final FileSystem delegate;

   public ForwardingFileSystem(FileSystem var1) {
      Intrinsics.checkNotNullParameter(var1, "delegate");
      super();
      this.delegate = var1;
   }

   public Sink appendingSink(Path var1, boolean var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "file");
      var1 = this.onPathParameter(var1, "appendingSink", "file");
      return this.delegate.appendingSink(var1, var2);
   }

   public void atomicMove(Path var1, Path var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "source");
      Intrinsics.checkNotNullParameter(var2, "target");
      var1 = this.onPathParameter(var1, "atomicMove", "source");
      var2 = this.onPathParameter(var2, "atomicMove", "target");
      this.delegate.atomicMove(var1, var2);
   }

   public Path canonicalize(Path var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "path");
      var1 = this.onPathParameter(var1, "canonicalize", "path");
      return this.onPathResult(this.delegate.canonicalize(var1), "canonicalize");
   }

   public void createDirectory(Path var1, boolean var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "dir");
      var1 = this.onPathParameter(var1, "createDirectory", "dir");
      this.delegate.createDirectory(var1, var2);
   }

   public void createSymlink(Path var1, Path var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "source");
      Intrinsics.checkNotNullParameter(var2, "target");
      var1 = this.onPathParameter(var1, "createSymlink", "source");
      var2 = this.onPathParameter(var2, "createSymlink", "target");
      this.delegate.createSymlink(var1, var2);
   }

   public final FileSystem delegate() {
      return this.delegate;
   }

   public void delete(Path var1, boolean var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "path");
      var1 = this.onPathParameter(var1, "delete", "path");
      this.delegate.delete(var1, var2);
   }

   public List<Path> list(Path var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "dir");
      var1 = this.onPathParameter(var1, "list", "dir");
      Iterable var2 = (Iterable)this.delegate.list(var1);
      Collection var3 = (Collection)((List)(new ArrayList()));
      Iterator var5 = var2.iterator();

      while(var5.hasNext()) {
         var3.add(this.onPathResult((Path)var5.next(), "list"));
      }

      List var4 = (List)var3;
      CollectionsKt.sort(var4);
      return var4;
   }

   public List<Path> listOrNull(Path var1) {
      Intrinsics.checkNotNullParameter(var1, "dir");
      var1 = this.onPathParameter(var1, "listOrNull", "dir");
      List var3 = this.delegate.listOrNull(var1);
      if (var3 == null) {
         return null;
      } else {
         Iterable var2 = (Iterable)var3;
         Collection var4 = (Collection)((List)(new ArrayList()));
         Iterator var5 = var2.iterator();

         while(var5.hasNext()) {
            var4.add(this.onPathResult((Path)var5.next(), "listOrNull"));
         }

         var3 = (List)var4;
         CollectionsKt.sort(var3);
         return var3;
      }
   }

   public Sequence<Path> listRecursively(Path var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "dir");
      var1 = this.onPathParameter(var1, "listRecursively", "dir");
      return SequencesKt.map(this.delegate.listRecursively(var1, var2), (Function1)(new Function1<Path, Path>(this) {
         final ForwardingFileSystem this$0;

         {
            this.this$0 = var1;
         }

         public final Path invoke(Path var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            return this.this$0.onPathResult(var1, "listRecursively");
         }
      }));
   }

   public FileMetadata metadataOrNull(Path var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "path");
      var1 = this.onPathParameter(var1, "metadataOrNull", "path");
      FileMetadata var2 = this.delegate.metadataOrNull(var1);
      if (var2 == null) {
         return null;
      } else {
         return var2.getSymlinkTarget() == null ? var2 : FileMetadata.copy$default(var2, false, false, this.onPathResult(var2.getSymlinkTarget(), "metadataOrNull"), (Long)null, (Long)null, (Long)null, (Long)null, (Map)null, 251, (Object)null);
      }
   }

   public Path onPathParameter(Path var1, String var2, String var3) {
      Intrinsics.checkNotNullParameter(var1, "path");
      Intrinsics.checkNotNullParameter(var2, "functionName");
      Intrinsics.checkNotNullParameter(var3, "parameterName");
      return var1;
   }

   public Path onPathResult(Path var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "path");
      Intrinsics.checkNotNullParameter(var2, "functionName");
      return var1;
   }

   public FileHandle openReadOnly(Path var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "file");
      var1 = this.onPathParameter(var1, "openReadOnly", "file");
      return this.delegate.openReadOnly(var1);
   }

   public FileHandle openReadWrite(Path var1, boolean var2, boolean var3) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "file");
      var1 = this.onPathParameter(var1, "openReadWrite", "file");
      return this.delegate.openReadWrite(var1, var2, var3);
   }

   public Sink sink(Path var1, boolean var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "file");
      var1 = this.onPathParameter(var1, "sink", "file");
      return this.delegate.sink(var1, var2);
   }

   public Source source(Path var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "file");
      var1 = this.onPathParameter(var1, "source", "file");
      return this.delegate.source(var1);
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(Reflection.getOrCreateKotlinClass(this.getClass()).getSimpleName());
      var1.append('(');
      var1.append(this.delegate);
      var1.append(')');
      return var1.toString();
   }
}
