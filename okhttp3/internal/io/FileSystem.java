package okhttp3.internal.io;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.Okio;
import okio.Sink;
import okio.Source;

@Metadata(
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H&J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0015"},
   d2 = {"Lokhttp3/internal/io/FileSystem;", "", "appendingSink", "Lokio/Sink;", "file", "Ljava/io/File;", "delete", "", "deleteContents", "directory", "exists", "", "rename", "from", "to", "sink", "size", "", "source", "Lokio/Source;", "Companion", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface FileSystem {
   Companion Companion = FileSystem.Companion.$$INSTANCE;
   FileSystem SYSTEM = (FileSystem)(new Companion.SystemFileSystem());

   Sink appendingSink(File var1) throws FileNotFoundException;

   void delete(File var1) throws IOException;

   void deleteContents(File var1) throws IOException;

   boolean exists(File var1);

   void rename(File var1, File var2) throws IOException;

   Sink sink(File var1) throws FileNotFoundException;

   long size(File var1);

   Source source(File var1) throws FileNotFoundException;

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0001¨\u0006\u0006"},
      d2 = {"Lokhttp3/internal/io/FileSystem$Companion;", "", "()V", "SYSTEM", "Lokhttp3/internal/io/FileSystem;", "SystemFileSystem", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      static final Companion $$INSTANCE = new Companion();

      private Companion() {
      }

      @Metadata(
         d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0006H\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0016J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016¨\u0006\u0017"},
         d2 = {"Lokhttp3/internal/io/FileSystem$Companion$SystemFileSystem;", "Lokhttp3/internal/io/FileSystem;", "()V", "appendingSink", "Lokio/Sink;", "file", "Ljava/io/File;", "delete", "", "deleteContents", "directory", "exists", "", "rename", "from", "to", "sink", "size", "", "source", "Lokio/Source;", "toString", "", "okhttp"},
         k = 1,
         mv = {1, 6, 0},
         xi = 48
      )
      private static final class SystemFileSystem implements FileSystem {
         public SystemFileSystem() {
         }

         public Sink appendingSink(File var1) throws FileNotFoundException {
            Intrinsics.checkNotNullParameter(var1, "file");

            Sink var2;
            Sink var4;
            try {
               var2 = Okio.appendingSink(var1);
            } catch (FileNotFoundException var3) {
               var1.getParentFile().mkdirs();
               var4 = Okio.appendingSink(var1);
               return var4;
            }

            var4 = var2;
            return var4;
         }

         public void delete(File var1) throws IOException {
            Intrinsics.checkNotNullParameter(var1, "file");
            if (!var1.delete() && var1.exists()) {
               throw new IOException(Intrinsics.stringPlus("failed to delete ", var1));
            }
         }

         public void deleteContents(File var1) throws IOException {
            Intrinsics.checkNotNullParameter(var1, "directory");
            File[] var4 = var1.listFiles();
            if (var4 != null) {
               int var2 = 0;
               int var3 = var4.length;

               do {
                  if (var2 >= var3) {
                     return;
                  }

                  var1 = var4[var2];
                  ++var2;
                  if (var1.isDirectory()) {
                     Intrinsics.checkNotNullExpressionValue(var1, "file");
                     this.deleteContents(var1);
                  }
               } while(var1.delete());

               throw new IOException(Intrinsics.stringPlus("failed to delete ", var1));
            } else {
               throw new IOException(Intrinsics.stringPlus("not a readable directory: ", var1));
            }
         }

         public boolean exists(File var1) {
            Intrinsics.checkNotNullParameter(var1, "file");
            return var1.exists();
         }

         public void rename(File var1, File var2) throws IOException {
            Intrinsics.checkNotNullParameter(var1, "from");
            Intrinsics.checkNotNullParameter(var2, "to");
            this.delete(var2);
            if (!var1.renameTo(var2)) {
               StringBuilder var3 = new StringBuilder();
               var3.append("failed to rename ");
               var3.append(var1);
               var3.append(" to ");
               var3.append(var2);
               throw new IOException(var3.toString());
            }
         }

         public Sink sink(File var1) throws FileNotFoundException {
            Intrinsics.checkNotNullParameter(var1, "file");

            Sink var2;
            Sink var4;
            try {
               var2 = Okio.sink$default(var1, false, 1, (Object)null);
            } catch (FileNotFoundException var3) {
               var1.getParentFile().mkdirs();
               var4 = Okio.sink$default(var1, false, 1, (Object)null);
               return var4;
            }

            var4 = var2;
            return var4;
         }

         public long size(File var1) {
            Intrinsics.checkNotNullParameter(var1, "file");
            return var1.length();
         }

         public Source source(File var1) throws FileNotFoundException {
            Intrinsics.checkNotNullParameter(var1, "file");
            return Okio.source(var1);
         }

         public String toString() {
            return "FileSystem.SYSTEM";
         }
      }
   }
}
