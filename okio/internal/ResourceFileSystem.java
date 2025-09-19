package okio.internal;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okio.FileHandle;
import okio.FileMetadata;
import okio.FileSystem;
import okio.Path;
import okio.Sink;
import okio.Source;

@Metadata(
   d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u0000 *2\u00020\u0001:\u0001*B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0005H\u0016J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\nH\u0016J\u0010\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\nH\u0016J\u0010\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\nH\u0002J\u0018\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0005H\u0016J\u0018\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\nH\u0016J\u0018\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0005H\u0016J\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u001b\u001a\u00020\nH\u0016J\u0018\u0010 \u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\b2\u0006\u0010\u001b\u001a\u00020\nH\u0016J\u0012\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0018\u001a\u00020\nH\u0016J\u0010\u0010#\u001a\u00020$2\u0006\u0010\u0011\u001a\u00020\nH\u0016J \u0010%\u001a\u00020$2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0016J\u0018\u0010&\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0005H\u0016J\u0010\u0010\u0015\u001a\u00020'2\u0006\u0010\u0011\u001a\u00020\nH\u0016J\f\u0010(\u001a\u00020)*\u00020\nH\u0002R-\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\n0\t0\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006+"},
   d2 = {"Lokio/internal/ResourceFileSystem;", "Lokio/FileSystem;", "classLoader", "Ljava/lang/ClassLoader;", "indexEagerly", "", "(Ljava/lang/ClassLoader;Z)V", "roots", "", "Lkotlin/Pair;", "Lokio/Path;", "getRoots", "()Ljava/util/List;", "roots$delegate", "Lkotlin/Lazy;", "appendingSink", "Lokio/Sink;", "file", "mustExist", "atomicMove", "", "source", "target", "canonicalize", "path", "canonicalizeInternal", "createDirectory", "dir", "mustCreate", "createSymlink", "delete", "list", "listOrNull", "metadataOrNull", "Lokio/FileMetadata;", "openReadOnly", "Lokio/FileHandle;", "openReadWrite", "sink", "Lokio/Source;", "toRelativePath", "", "Companion", "okio"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class ResourceFileSystem extends FileSystem {
   private static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   @Deprecated
   private static final Path ROOT;
   private final Lazy roots$delegate;

   static {
      ROOT = Path.Companion.get$default(Path.Companion, (String)"/", false, 1, (Object)null);
   }

   public ResourceFileSystem(ClassLoader var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "classLoader");
      super();
      this.roots$delegate = LazyKt.lazy((Function0)(new Function0<List<? extends Pair<? extends FileSystem, ? extends Path>>>(var1) {
         final ClassLoader $classLoader;

         {
            this.$classLoader = var1;
         }

         public final List<Pair<FileSystem, Path>> invoke() {
            return ResourceFileSystem.Companion.toClasspathRoots(this.$classLoader);
         }
      }));
      if (var2) {
         this.getRoots().size();
      }

   }

   private final Path canonicalizeInternal(Path var1) {
      return ROOT.resolve(var1, true);
   }

   private final List<Pair<FileSystem, Path>> getRoots() {
      return (List)this.roots$delegate.getValue();
   }

   private final String toRelativePath(Path var1) {
      return this.canonicalizeInternal(var1).relativeTo(ROOT).toString();
   }

   public Sink appendingSink(Path var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "file");
      StringBuilder var3 = new StringBuilder();
      var3.append(this);
      var3.append(" is read-only");
      throw new IOException(var3.toString());
   }

   public void atomicMove(Path var1, Path var2) {
      Intrinsics.checkNotNullParameter(var1, "source");
      Intrinsics.checkNotNullParameter(var2, "target");
      StringBuilder var3 = new StringBuilder();
      var3.append(this);
      var3.append(" is read-only");
      throw new IOException(var3.toString());
   }

   public Path canonicalize(Path var1) {
      Intrinsics.checkNotNullParameter(var1, "path");
      return this.canonicalizeInternal(var1);
   }

   public void createDirectory(Path var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "dir");
      StringBuilder var3 = new StringBuilder();
      var3.append(this);
      var3.append(" is read-only");
      throw new IOException(var3.toString());
   }

   public void createSymlink(Path var1, Path var2) {
      Intrinsics.checkNotNullParameter(var1, "source");
      Intrinsics.checkNotNullParameter(var2, "target");
      StringBuilder var3 = new StringBuilder();
      var3.append(this);
      var3.append(" is read-only");
      throw new IOException(var3.toString());
   }

   public void delete(Path var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "path");
      StringBuilder var3 = new StringBuilder();
      var3.append(this);
      var3.append(" is read-only");
      throw new IOException(var3.toString());
   }

   public List<Path> list(Path var1) {
      Intrinsics.checkNotNullParameter(var1, "dir");
      String var3 = this.toRelativePath(var1);
      Set var5 = (Set)(new LinkedHashSet());
      Iterator var4 = this.getRoots().iterator();
      boolean var2 = false;

      label67:
      while(var4.hasNext()) {
         Pair var6 = (Pair)var4.next();
         FileSystem var8 = (FileSystem)var6.component1();
         Path var17 = (Path)var6.component2();

         Collection var7;
         Iterable var9;
         boolean var10001;
         ArrayList var18;
         Collection var19;
         Iterator var20;
         try {
            var7 = (Collection)var5;
            var9 = (Iterable)var8.list(var17.resolve(var3));
            var18 = new ArrayList();
            var19 = (Collection)var18;
            var20 = var9.iterator();
         } catch (IOException var15) {
            var10001 = false;
            continue;
         }

         while(true) {
            try {
               if (!var20.hasNext()) {
                  break;
               }

               Object var10 = var20.next();
               Path var11 = (Path)var10;
               if (Companion.keepPath(var11)) {
                  var19.add(var10);
               }
            } catch (IOException var16) {
               var10001 = false;
               continue label67;
            }
         }

         Iterator var22;
         try {
            var9 = (Iterable)((List)var19);
            var18 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var9, 10));
            var19 = (Collection)var18;
            var22 = var9.iterator();
         } catch (IOException var13) {
            var10001 = false;
            continue;
         }

         while(true) {
            try {
               if (!var22.hasNext()) {
                  break;
               }

               Path var21 = (Path)var22.next();
               var19.add(Companion.removeBase(var21, var17));
            } catch (IOException var14) {
               var10001 = false;
               continue label67;
            }
         }

         try {
            CollectionsKt.addAll(var7, (Iterable)((List)var19));
         } catch (IOException var12) {
            var10001 = false;
            continue;
         }

         var2 = true;
      }

      if (var2) {
         return CollectionsKt.toList((Iterable)var5);
      } else {
         throw new FileNotFoundException(Intrinsics.stringPlus("file not found: ", var1));
      }
   }

   public List<Path> listOrNull(Path var1) {
      Intrinsics.checkNotNullParameter(var1, "dir");
      String var7 = this.toRelativePath(var1);
      Set var5 = (Set)(new LinkedHashSet());
      Iterator var6 = this.getRoots().iterator();
      boolean var2 = false;

      while(true) {
         boolean var3 = var6.hasNext();
         Pair var4 = null;
         List var11 = null;
         if (!var3) {
            var11 = var4;
            if (var2) {
               var11 = CollectionsKt.toList((Iterable)var5);
            }

            return var11;
         }

         var4 = (Pair)var6.next();
         FileSystem var8 = (FileSystem)var4.component1();
         Path var13 = (Path)var4.component2();
         List var14 = var8.listOrNull(var13.resolve(var7));
         if (var14 != null) {
            Iterable var15 = (Iterable)var14;
            Collection var12 = (Collection)(new ArrayList());
            Iterator var10 = var15.iterator();

            while(var10.hasNext()) {
               Object var9 = var10.next();
               Path var16 = (Path)var9;
               if (Companion.keepPath(var16)) {
                  var12.add(var9);
               }
            }

            var15 = (Iterable)((List)var12);
            var12 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var15, 10)));
            Iterator var18 = var15.iterator();

            while(var18.hasNext()) {
               Path var17 = (Path)var18.next();
               var12.add(Companion.removeBase(var17, var13));
            }

            var11 = (List)var12;
         }

         if (var11 != null) {
            CollectionsKt.addAll((Collection)var5, (Iterable)var11);
            var2 = true;
         }
      }
   }

   public FileMetadata metadataOrNull(Path var1) {
      Intrinsics.checkNotNullParameter(var1, "path");
      if (!Companion.keepPath(var1)) {
         return null;
      } else {
         String var4 = this.toRelativePath(var1);
         Iterator var2 = this.getRoots().iterator();

         FileMetadata var5;
         do {
            if (!var2.hasNext()) {
               return null;
            }

            Pair var3 = (Pair)var2.next();
            var5 = ((FileSystem)var3.component1()).metadataOrNull(((Path)var3.component2()).resolve(var4));
         } while(var5 == null);

         return var5;
      }
   }

   public FileHandle openReadOnly(Path var1) {
      Intrinsics.checkNotNullParameter(var1, "file");
      if (!Companion.keepPath(var1)) {
         throw new FileNotFoundException(Intrinsics.stringPlus("file not found: ", var1));
      } else {
         String var3 = this.toRelativePath(var1);
         Iterator var2 = this.getRoots().iterator();

         while(var2.hasNext()) {
            Pair var5 = (Pair)var2.next();
            FileSystem var4 = (FileSystem)var5.component1();
            Path var7 = (Path)var5.component2();

            try {
               FileHandle var8 = var4.openReadOnly(var7.resolve(var3));
               return var8;
            } catch (FileNotFoundException var6) {
            }
         }

         throw new FileNotFoundException(Intrinsics.stringPlus("file not found: ", var1));
      }
   }

   public FileHandle openReadWrite(Path var1, boolean var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "file");
      throw new IOException("resources are not writable");
   }

   public Sink sink(Path var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "file");
      StringBuilder var3 = new StringBuilder();
      var3.append(this);
      var3.append(" is read-only");
      throw new IOException(var3.toString());
   }

   public Source source(Path var1) {
      Intrinsics.checkNotNullParameter(var1, "file");
      if (!Companion.keepPath(var1)) {
         throw new FileNotFoundException(Intrinsics.stringPlus("file not found: ", var1));
      } else {
         String var2 = this.toRelativePath(var1);
         Iterator var3 = this.getRoots().iterator();

         while(var3.hasNext()) {
            Pair var5 = (Pair)var3.next();
            FileSystem var4 = (FileSystem)var5.component1();
            Path var7 = (Path)var5.component2();

            try {
               Source var8 = var4.source(var7.resolve(var2));
               return var8;
            } catch (FileNotFoundException var6) {
            }
         }

         throw new FileNotFoundException(Intrinsics.stringPlus("file not found: ", var1));
      }
   }

   @Metadata(
      d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H\u0002J\u0012\u0010\n\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004J\u001c\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00040\u000e0\r*\u00020\u0010J\u0018\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e*\u00020\u0012J\u0018\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e*\u00020\u0012R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0014"},
      d2 = {"Lokio/internal/ResourceFileSystem$Companion;", "", "()V", "ROOT", "Lokio/Path;", "getROOT", "()Lokio/Path;", "keepPath", "", "path", "removeBase", "base", "toClasspathRoots", "", "Lkotlin/Pair;", "Lokio/FileSystem;", "Ljava/lang/ClassLoader;", "toFileRoot", "Ljava/net/URL;", "toJarRoot", "okio"},
      k = 1,
      mv = {1, 5, 1},
      xi = 48
   )
   private static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      private final boolean keepPath(Path var1) {
         return StringsKt.endsWith(var1.name(), ".class", true) ^ true;
      }

      public final Path getROOT() {
         return ResourceFileSystem.ROOT;
      }

      public final Path removeBase(Path var1, Path var2) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         Intrinsics.checkNotNullParameter(var2, "base");
         String var3 = var2.toString();
         return this.getROOT().resolve(StringsKt.replace$default(StringsKt.removePrefix(var1.toString(), (CharSequence)var3), '\\', '/', false, 4, (Object)null));
      }

      public final List<Pair<FileSystem, Path>> toClasspathRoots(ClassLoader var1) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         Enumeration var2 = var1.getResources("");
         Intrinsics.checkNotNullExpressionValue(var2, "getResources(\"\")");
         ArrayList var9 = Collections.list(var2);
         Intrinsics.checkNotNullExpressionValue(var9, "java.util.Collections.list(this)");
         Iterable var3 = (Iterable)((List)var9);
         Collection var10 = (Collection)(new ArrayList());
         Iterator var11 = var3.iterator();

         URL var4;
         Companion var5;
         Pair var12;
         while(var11.hasNext()) {
            var4 = (URL)var11.next();
            var5 = ResourceFileSystem.Companion;
            Intrinsics.checkNotNullExpressionValue(var4, "it");
            var12 = var5.toFileRoot(var4);
            if (var12 != null) {
               var10.add(var12);
            }
         }

         var10 = (Collection)((List)var10);
         Enumeration var6 = var1.getResources("META-INF/MANIFEST.MF");
         Intrinsics.checkNotNullExpressionValue(var6, "getResources(\"META-INF/MANIFEST.MF\")");
         ArrayList var7 = Collections.list(var6);
         Intrinsics.checkNotNullExpressionValue(var7, "java.util.Collections.list(this)");
         var3 = (Iterable)((List)var7);
         Collection var8 = (Collection)(new ArrayList());
         var11 = var3.iterator();

         while(var11.hasNext()) {
            var4 = (URL)var11.next();
            var5 = ResourceFileSystem.Companion;
            Intrinsics.checkNotNullExpressionValue(var4, "it");
            var12 = var5.toJarRoot(var4);
            if (var12 != null) {
               var8.add(var12);
            }
         }

         return CollectionsKt.plus(var10, (Iterable)((List)var8));
      }

      public final Pair<FileSystem, Path> toFileRoot(URL var1) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         return !Intrinsics.areEqual(var1.getProtocol(), "file") ? null : TuplesKt.to(FileSystem.SYSTEM, Path.Companion.get$default(Path.Companion, (File)(new File(var1.toURI())), false, 1, (Object)null));
      }

      public final Pair<FileSystem, Path> toJarRoot(URL var1) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         String var3 = var1.toString();
         Intrinsics.checkNotNullExpressionValue(var3, "toString()");
         if (!StringsKt.startsWith$default(var3, "jar:file:", false, 2, (Object)null)) {
            return null;
         } else {
            int var2 = StringsKt.lastIndexOf$default((CharSequence)var3, "!", 0, false, 6, (Object)null);
            if (var2 == -1) {
               return null;
            } else {
               Path.Companion var4 = Path.Companion;
               var3 = var3.substring(4, var2);
               Intrinsics.checkNotNullExpressionValue(var3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
               return TuplesKt.to(ZipKt.openZip(Path.Companion.get$default(var4, (File)(new File(URI.create(var3))), false, 1, (Object)null), FileSystem.SYSTEM, (Function1)null.INSTANCE), this.getROOT());
            }
         }
      }
   }
}
