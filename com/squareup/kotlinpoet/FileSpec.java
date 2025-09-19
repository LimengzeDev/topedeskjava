package com.squareup.kotlinpoet;

import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.net.URI;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import javax.annotation.processing.Filer;
import javax.lang.model.element.Element;
import javax.tools.FileObject;
import javax.tools.JavaFileManager;
import javax.tools.JavaFileObject;
import javax.tools.SimpleJavaFileObject;
import javax.tools.StandardLocation;
import javax.tools.JavaFileObject.Kind;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 H2\u00020\u0001:\u0002GHB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u001aH\u0002J\u0013\u00100\u001a\u00020\u001a2\b\u00101\u001a\u0004\u0018\u00010 H\u0096\u0002J\b\u00102\u001a\u000203H\u0016J(\u00104\u001a\u0004\u0018\u0001H5\"\b\b\u0000\u00105*\u00020 2\f\u00106\u001a\b\u0012\u0004\u0012\u0002H507H\u0096\u0001¢\u0006\u0002\u00108J(\u00104\u001a\u0004\u0018\u0001H5\"\b\b\u0000\u00105*\u00020 2\f\u00106\u001a\b\u0012\u0004\u0012\u0002H50(H\u0096\u0001¢\u0006\u0002\u00109J\u001c\u0010:\u001a\u00020\u00032\b\b\u0002\u0010%\u001a\u00020\u00142\b\b\u0002\u0010\"\u001a\u00020\u0014H\u0007J\u0006\u0010;\u001a\u00020<J\b\u0010=\u001a\u00020\u0014H\u0016J\u000e\u0010>\u001a\u00020,2\u0006\u0010?\u001a\u00020@J\u000e\u0010>\u001a\u00020,2\u0006\u0010?\u001a\u00020AJ\u000e\u0010>\u001a\u00020,2\u0006\u0010B\u001a\u00020CJ\u0012\u0010>\u001a\u00020,2\n\u0010D\u001a\u00060Ej\u0002`FR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001bR\u001a\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u000bR\u0011\u0010\"\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010%\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010'\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030(\u0012\u0004\u0012\u00020 0\u001d8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006I"},
   d2 = {"Lcom/squareup/kotlinpoet/FileSpec;", "Lcom/squareup/kotlinpoet/Taggable;", "builder", "Lcom/squareup/kotlinpoet/FileSpec$Builder;", "tagMap", "Lcom/squareup/kotlinpoet/TagMap;", "(Lcom/squareup/kotlinpoet/FileSpec$Builder;Lcom/squareup/kotlinpoet/TagMap;)V", "annotations", "", "Lcom/squareup/kotlinpoet/AnnotationSpec;", "getAnnotations", "()Ljava/util/List;", "body", "Lcom/squareup/kotlinpoet/CodeBlock;", "getBody", "()Lcom/squareup/kotlinpoet/CodeBlock;", "comment", "getComment", "defaultImports", "", "", "getDefaultImports", "()Ljava/util/Set;", "extension", "indent", "isScript", "", "()Z", "memberImports", "", "Lcom/squareup/kotlinpoet/Import;", "members", "", "getMembers", "name", "getName", "()Ljava/lang/String;", "packageName", "getPackageName", "tags", "Lkotlin/reflect/KClass;", "getTags", "()Ljava/util/Map;", "emit", "", "codeWriter", "Lcom/squareup/kotlinpoet/CodeWriter;", "collectingImports", "equals", "other", "hashCode", "", "tag", "T", "type", "Ljava/lang/Class;", "(Ljava/lang/Class;)Ljava/lang/Object;", "(Lkotlin/reflect/KClass;)Ljava/lang/Object;", "toBuilder", "toJavaFileObject", "Ljavax/tools/JavaFileObject;", "toString", "writeTo", "directory", "Ljava/io/File;", "Ljava/nio/file/Path;", "filer", "Ljavax/annotation/processing/Filer;", "out", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "Builder", "Companion", "kotlinpoet"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class FileSpec implements Taggable {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final List<AnnotationSpec> annotations;
   private final CodeBlock body;
   private final CodeBlock comment;
   private final Set<String> defaultImports;
   private final String extension;
   private final String indent;
   private final boolean isScript;
   private final Map<String, Import> memberImports;
   private final List<Object> members;
   private final String name;
   private final String packageName;
   private final TagMap tagMap;

   private FileSpec(Builder var1, TagMap var2) {
      this.tagMap = var2;
      this.annotations = UtilKt.toImmutableList((Collection)var1.getAnnotations());
      this.comment = var1.getComment$kotlinpoet().build();
      this.packageName = var1.getPackageName();
      this.name = var1.getName();
      this.members = CollectionsKt.toList((Iterable)var1.getMembers());
      this.defaultImports = CollectionsKt.toSet((Iterable)var1.getDefaultImports());
      this.body = var1.getBody$kotlinpoet().build();
      this.isScript = var1.isScript();
      Iterable var3 = (Iterable)var1.getMemberImports$kotlinpoet();
      Map var6 = (Map)(new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var3, 10)), 16)));
      Iterator var7 = var3.iterator();

      while(var7.hasNext()) {
         Object var4 = var7.next();
         var6.put(((Import)var4).getQualifiedName(), var4);
      }

      this.memberImports = var6;
      this.indent = var1.getIndent$kotlinpoet();
      String var5;
      if (this.isScript) {
         var5 = "kts";
      } else {
         var5 = "kt";
      }

      this.extension = var5;
   }

   // $FF: synthetic method
   FileSpec(Builder var1, TagMap var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 2) != 0) {
         var2 = TaggableKt.buildTagMap((Taggable.Builder)var1);
      }

      this(var1, var2);
   }

   @JvmStatic
   public static final Builder builder(String var0, String var1) {
      return Companion.builder(var0, var1);
   }

   private final void emit(CodeWriter var1, boolean var2) {
      if (this.comment.isNotEmpty()) {
         var1.emitComment(this.comment);
      }

      if (((Collection)this.annotations).isEmpty() ^ true) {
         var1.emitAnnotations(this.annotations, false);
         CodeWriter.emit$default(var1, "\n", false, 2, (Object)null);
      }

      var1.pushPackage(this.packageName);
      String var4 = UtilKt.escapeSegmentsIfNecessary$default(this.packageName, '\u0000', 1, (Object)null);
      boolean var3;
      if (((CharSequence)var4).length() > 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         var1.emitCode("package·%L\n", var4);
         CodeWriter.emit$default(var1, "\n", false, 2, (Object)null);
      }

      Iterable var5 = (Iterable)var1.getImportedTypes().values();
      Collection var11 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var5, 10)));
      Iterator var14 = var5.iterator();

      while(var14.hasNext()) {
         var11.add(((ClassName)var14.next()).getCanonicalName());
      }

      List var6 = (List)var11;
      var5 = (Iterable)var1.getImportedMembers().values();
      var11 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var5, 10)));
      var14 = var5.iterator();

      while(var14.hasNext()) {
         var11.add(((MemberName)var14.next()).getCanonicalName());
      }

      List var7 = (List)var11;
      Function1 var15 = (Function1)null.INSTANCE;
      Function1 var12 = var15;
      if (!var2) {
         var12 = var15;
         if (((Collection)this.defaultImports).isEmpty() ^ true) {
            var5 = (Iterable)this.defaultImports;
            var11 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var5, 10)));
            var14 = var5.iterator();

            while(var14.hasNext()) {
               var11.add(UtilKt.escapeSegmentsIfNecessary$default((String)var14.next(), '\u0000', 1, (Object)null));
            }

            var12 = (Function1)(new Function1<String, Boolean>((List)var11) {
               final List<String> $defaultImports;

               {
                  this.$defaultImports = var1;
               }

               public final Boolean invoke(String var1) {
                  Intrinsics.checkNotNullParameter(var1, "importName");
                  return this.$defaultImports.contains(StringsKt.substringBeforeLast$default(var1, ".", (String)null, 2, (Object)null));
               }
            });
         }
      }

      Iterable var9 = (Iterable)this.memberImports.values();
      ArrayList var8 = new ArrayList();
      ArrayList var19 = new ArrayList();
      Iterator var10 = var9.iterator();

      while(var10.hasNext()) {
         Object var26 = var10.next();
         if (((Import)var26).getAlias() != null) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3) {
            var8.add(var26);
         } else {
            var19.add(var26);
         }
      }

      Pair var23 = new Pair(var8, var19);
      List var21 = (List)var23.component1();
      List var25 = (List)var23.component2();
      Set var17 = (Set)SequencesKt.toSortedSet(SequencesKt.filterNot(SequencesKt.plus(SequencesKt.map(SequencesKt.filterNot(CollectionsKt.asSequence((Iterable)CollectionsKt.plus((Collection)var6, (Iterable)var7)), (Function1)(new Function1<String, Boolean>(this) {
         final FileSpec this$0;

         {
            this.this$0 = var1;
         }

         public final Boolean invoke(String var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            return this.this$0.memberImports.keySet().contains(var1);
         }
      })), (Function1)null.INSTANCE), SequencesKt.map(CollectionsKt.asSequence((Iterable)var25), (Function1)null.INSTANCE)), var12));
      Iterable var16 = (Iterable)var21;
      Collection var22 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var16, 10)));
      Iterator var18 = var16.iterator();

      while(var18.hasNext()) {
         var22.add(((Import)var18.next()).toString());
      }

      var17 = SetsKt.plus(var17, (Iterable)CollectionsKt.toSortedSet((Iterable)((List)var22)));
      Iterator var20;
      if (((Collection)var17).isEmpty() ^ true) {
         var20 = var17.iterator();

         while(var20.hasNext()) {
            var1.emitCode("import·%L", (String)var20.next());
            CodeWriter.emit$default(var1, "\n", false, 2, (Object)null);
         }

         CodeWriter.emit$default(var1, "\n", false, 2, (Object)null);
      }

      if (this.isScript) {
         CodeWriter.emitCode$default(var1, this.body, false, false, 6, (Object)null);
      } else {
         var20 = ((Iterable)this.members).iterator();

         for(int var13 = 0; var20.hasNext(); ++var13) {
            Object var24 = var20.next();
            if (var13 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            if (var13 > 0) {
               CodeWriter.emit$default(var1, "\n", false, 2, (Object)null);
            }

            if (var24 instanceof TypeSpec) {
               TypeSpec.emit$kotlinpoet$default((TypeSpec)var24, var1, (String)null, (Set)null, false, 12, (Object)null);
            } else if (var24 instanceof FunSpec) {
               ((FunSpec)var24).emit$kotlinpoet(var1, (String)null, SetsKt.setOf(KModifier.PUBLIC), true);
            } else if (var24 instanceof PropertySpec) {
               PropertySpec.emit$kotlinpoet$default((PropertySpec)var24, var1, SetsKt.setOf(KModifier.PUBLIC), false, false, false, false, 60, (Object)null);
            } else {
               if (!(var24 instanceof TypeAliasSpec)) {
                  throw new AssertionError();
               }

               ((TypeAliasSpec)var24).emit$kotlinpoet(var1);
            }
         }
      }

      var1.popPackage();
   }

   @JvmStatic
   public static final FileSpec get(String var0, TypeSpec var1) {
      return Companion.get(var0, var1);
   }

   @JvmStatic
   public static final Builder scriptBuilder(String var0, String var1) {
      return Companion.scriptBuilder(var0, var1);
   }

   // $FF: synthetic method
   public static Builder toBuilder$default(FileSpec var0, String var1, String var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.packageName;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.name;
      }

      return var0.toBuilder(var1, var2);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.getClass(), var1.getClass()) ? false : Intrinsics.areEqual(this.toString(), var1.toString());
      }
   }

   public final List<AnnotationSpec> getAnnotations() {
      return this.annotations;
   }

   public final CodeBlock getBody() {
      return this.body;
   }

   public final CodeBlock getComment() {
      return this.comment;
   }

   public final Set<String> getDefaultImports() {
      return this.defaultImports;
   }

   public final List<Object> getMembers() {
      return this.members;
   }

   public final String getName() {
      return this.name;
   }

   public final String getPackageName() {
      return this.packageName;
   }

   public Map<KClass<?>, Object> getTags() {
      return this.tagMap.getTags();
   }

   public int hashCode() {
      return this.toString().hashCode();
   }

   public final boolean isScript() {
      return this.isScript;
   }

   public <T> T tag(Class<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      return this.tagMap.tag(var1);
   }

   public <T> T tag(KClass<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      return this.tagMap.tag(var1);
   }

   public final Builder toBuilder() {
      return toBuilder$default(this, (String)null, (String)null, 3, (Object)null);
   }

   public final Builder toBuilder(String var1) {
      Intrinsics.checkNotNullParameter(var1, "packageName");
      return toBuilder$default(this, var1, (String)null, 2, (Object)null);
   }

   public final Builder toBuilder(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "packageName");
      Intrinsics.checkNotNullParameter(var2, "name");
      Builder var3 = new Builder(var1, var2, this.isScript);
      var3.getAnnotations().addAll((Collection)this.annotations);
      var3.getComment$kotlinpoet().add(this.comment);
      var3.getMembers().addAll((Collection)this.members);
      var3.setIndent$kotlinpoet(this.indent);
      var3.getMemberImports$kotlinpoet().addAll(this.memberImports.values());
      var3.getDefaultImports().addAll((Collection)this.defaultImports);
      var3.getTags().putAll(this.tagMap.getTags());
      var3.getBody$kotlinpoet().add(this.body);
      return var3;
   }

   public final JavaFileObject toJavaFileObject() {
      StringBuilder var3 = new StringBuilder();
      boolean var1;
      if (((CharSequence)this.packageName).length() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      String var2;
      if (var1) {
         var2 = this.name;
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append(StringsKt.replace$default(this.packageName, '.', '/', false, 4, (Object)null));
         var4.append('/');
         var4.append(this.name);
         var2 = var4.toString();
      }

      var3.append(var2);
      var3.append('.');
      var3.append(this.extension);
      return (JavaFileObject)(new SimpleJavaFileObject(URI.create(var3.toString()), this, Kind.SOURCE) {
         private final long lastModified;
         final FileSpec this$0;

         {
            this.this$0 = var2;
            this.lastModified = System.currentTimeMillis();
         }

         public String getCharContent(boolean var1) {
            return this.this$0.toString();
         }

         public long getLastModified() {
            return this.lastModified;
         }

         public InputStream openInputStream() {
            String var2 = this.getCharContent(true);
            Charset var1 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(var1, "UTF_8");
            byte[] var3 = var2.getBytes(var1);
            Intrinsics.checkNotNullExpressionValue(var3, "this as java.lang.String).getBytes(charset)");
            return (InputStream)(new ByteArrayInputStream(var3));
         }
      });
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      this.writeTo((Appendable)var1);
      String var2 = var1.toString();
      Intrinsics.checkNotNullExpressionValue(var2, "StringBuilder().apply(builderAction).toString()");
      return var2;
   }

   public final void writeTo(File var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "directory");
      Path var2 = var1.toPath();
      Intrinsics.checkNotNullExpressionValue(var2, "directory.toPath()");
      this.writeTo(var2);
   }

   public final void writeTo(Appendable var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "out");
      CodeWriter var2 = new CodeWriter((Appendable)NullAppendable.INSTANCE, this.indent, this.memberImports, (Map)null, (Map)null, Integer.MAX_VALUE, 24, (DefaultConstructorMarker)null);
      this.emit(var2, true);
      Map var3 = var2.suggestedTypeImports();
      Map var4 = var2.suggestedMemberImports();
      var2.close();
      CodeWriter var5 = new CodeWriter(var1, this.indent, this.memberImports, var3, var4, 0, 32, (DefaultConstructorMarker)null);
      this.emit(var5, false);
      var5.close();
   }

   public final void writeTo(Path var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "directory");
      boolean var2;
      if (!Files.notExists(var1, new LinkOption[0]) && !Files.isDirectory(var1, new LinkOption[0])) {
         var2 = false;
      } else {
         var2 = true;
      }

      if (var2) {
         if (((CharSequence)this.packageName).length() > 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         Path var13 = var1;
         if (var2) {
            List var15;
            label193: {
               List var4 = StringsKt.split$default((CharSequence)this.packageName, new char[]{'.'}, false, 0, 6, (Object)null);
               if (!var4.isEmpty()) {
                  ListIterator var14 = var4.listIterator(var4.size());

                  while(var14.hasPrevious()) {
                     if (((CharSequence)((String)var14.previous())).length() == 0) {
                        var2 = true;
                     } else {
                        var2 = false;
                     }

                     if (!var2) {
                        var15 = CollectionsKt.take((Iterable)var4, var14.nextIndex() + 1);
                        break label193;
                     }
                  }
               }

               var15 = CollectionsKt.emptyList();
            }

            Iterator var16 = var15.iterator();

            while(true) {
               var13 = var1;
               if (!var16.hasNext()) {
                  break;
               }

               var1 = var1.resolve((String)var16.next());
               Intrinsics.checkNotNullExpressionValue(var1, "outputDirectory.resolve(packageComponent)");
            }
         }

         Files.createDirectories(var13);
         StringBuilder var11 = new StringBuilder();
         var11.append(this.name);
         var11.append('.');
         var11.append(this.extension);
         Closeable var12 = (Closeable)(new OutputStreamWriter(Files.newOutputStream(var13.resolve(var11.toString())), StandardCharsets.UTF_8));

         try {
            this.writeTo((Appendable)((OutputStreamWriter)var12));
            Unit var18 = Unit.INSTANCE;
         } catch (Throwable var10) {
            Throwable var17 = var10;

            try {
               throw var17;
            } finally {
               CloseableKt.closeFinally(var12, var10);
            }
         }

         CloseableKt.closeFinally(var12, (Throwable)null);
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("path ");
         var3.append(var1);
         var3.append(" exists but is not a directory.");
         throw new IllegalArgumentException(var3.toString().toString());
      }
   }

   public final void writeTo(Filer var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "filer");
      Sequence var2 = SequencesKt.filter(CollectionsKt.asSequence((Iterable)this.members), (Function1)null.INSTANCE);
      Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
      Set var5 = SequencesKt.toSet(SequencesKt.flatMap(var2, (Function1)null.INSTANCE));
      JavaFileManager.Location var3 = (JavaFileManager.Location)StandardLocation.SOURCE_OUTPUT;
      CharSequence var25 = (CharSequence)this.packageName;
      StringBuilder var4 = new StringBuilder();
      var4.append(this.name);
      var4.append('.');
      var4.append(this.extension);
      CharSequence var31 = (CharSequence)var4.toString();
      Object[] var32 = ((Collection)var5).toArray(new Element[0]);
      Intrinsics.checkNotNull(var32, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
      Element[] var33 = (Element[])var32;
      FileObject var24 = var1.createResource(var3, var25, var31, (Element[])Arrays.copyOf(var33, var33.length));

      Exception var10000;
      label128: {
         boolean var10001;
         Closeable var26;
         try {
            var26 = (Closeable)var24.openWriter();
         } catch (Exception var23) {
            var10000 = var23;
            var10001 = false;
            break label128;
         }

         try {
            Writer var29 = (Writer)var26;
            Intrinsics.checkNotNullExpressionValue(var29, "writer");
            this.writeTo((Appendable)var29);
            Unit var30 = Unit.INSTANCE;
         } catch (Throwable var22) {
            Throwable var28 = var22;

            try {
               throw var28;
            } finally {
               try {
                  CloseableKt.closeFinally(var26, var28);
               } catch (Exception var19) {
                  var10000 = var19;
                  var10001 = false;
                  break label128;
               }
            }
         }

         try {
            CloseableKt.closeFinally(var26, (Throwable)null);
            return;
         } catch (Exception var21) {
            var10000 = var21;
            var10001 = false;
         }
      }

      Exception var27 = var10000;

      try {
         var24.delete();
      } catch (Exception var18) {
      }

      throw var27;
   }

   @Metadata(
      d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b\u0003\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0016\u0010/\u001a\u00020\u00002\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u0003J\u001e\u0010/\u001a\u00020\u00002\u0006\u00100\u001a\u0002012\u0006\u00103\u001a\u00020\u00032\u0006\u00102\u001a\u00020\u0003J\u0016\u0010/\u001a\u00020\u00002\u0006\u00103\u001a\u0002042\u0006\u00102\u001a\u00020\u0003J\u001a\u0010/\u001a\u00020\u00002\n\u00105\u001a\u0006\u0012\u0002\b\u0003062\u0006\u00102\u001a\u00020\u0003J\u001a\u0010/\u001a\u00020\u00002\n\u00105\u001a\u0006\u0012\u0002\b\u00030,2\u0006\u00102\u001a\u00020\u0003J\u000e\u00107\u001a\u00020\u00002\u0006\u00108\u001a\u00020\nJ\u000e\u00107\u001a\u00020\u00002\u0006\u00109\u001a\u000201J\u0012\u00107\u001a\u00020\u00002\n\u00109\u001a\u0006\u0012\u0002\b\u000306J\u0012\u00107\u001a\u00020\u00002\n\u00109\u001a\u0006\u0012\u0002\b\u00030,J'\u0010:\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00032\u0012\u0010<\u001a\n\u0012\u0006\b\u0001\u0012\u00020&0=\"\u00020&¢\u0006\u0002\u0010>J\u000e\u0010?\u001a\u00020\u00002\u0006\u0010@\u001a\u00020AJ+\u0010?\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00032\u0016\u0010<\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010&0=\"\u0004\u0018\u00010&¢\u0006\u0002\u0010>J)\u0010B\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00032\u0012\u0010<\u001a\n\u0012\u0006\b\u0001\u0012\u00020&0=\"\u00020&H\u0007¢\u0006\u0002\u0010>J\u000e\u0010C\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003J'\u0010D\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00032\u0012\u0010<\u001a\n\u0012\u0006\b\u0001\u0012\u00020&0=\"\u00020&¢\u0006\u0002\u0010>J\u000e\u0010E\u001a\u00020\u00002\u0006\u0010F\u001a\u00020GJ'\u0010H\u001a\u00020\u00002\u0006\u00100\u001a\u0002012\u0012\u0010I\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030=\"\u00020\u0003¢\u0006\u0002\u0010JJ\u001c\u0010H\u001a\u00020\u00002\u0006\u00100\u001a\u0002012\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00030KJ\u000e\u0010H\u001a\u00020\u00002\u0006\u0010L\u001a\u00020\u0019J+\u0010H\u001a\u00020\u00002\n\u00105\u001a\u0006\u0012\u0002\b\u0003062\u0012\u0010I\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030=\"\u00020\u0003¢\u0006\u0002\u0010MJ \u0010H\u001a\u00020\u00002\n\u00105\u001a\u0006\u0012\u0002\b\u0003062\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00030KJ\u0012\u0010H\u001a\u00020\u00002\n\u0010N\u001a\u0006\u0012\u0002\b\u00030OJ'\u0010H\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010I\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030=\"\u00020\u0003¢\u0006\u0002\u0010PJ\u001c\u0010H\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00030KJ+\u0010H\u001a\u00020\u00002\n\u00105\u001a\u0006\u0012\u0002\b\u00030,2\u0012\u0010I\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030=\"\u00020\u0003¢\u0006\u0002\u0010QJ \u0010H\u001a\u00020\u00002\n\u00105\u001a\u0006\u0012\u0002\b\u00030,2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00030KJ\u001a\u0010R\u001a\u00020\u00002\b\b\u0002\u0010S\u001a\u00020\u00062\b\b\u0002\u0010T\u001a\u00020\u0006J \u0010U\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00032\u0010\u0010<\u001a\f\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u00030VJ\u000e\u0010W\u001a\u00020\u00002\u0006\u0010X\u001a\u00020YJ'\u0010Z\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00032\u0012\u0010<\u001a\n\u0012\u0006\b\u0001\u0012\u00020&0=\"\u00020&¢\u0006\u0002\u0010>J\u000e\u0010[\u001a\u00020\u00002\u0006\u0010\\\u001a\u00020]J\u000e\u0010^\u001a\u00020\u00002\u0006\u0010_\u001a\u00020`J'\u0010a\u001a\u00020\u00002\u0006\u0010b\u001a\u00020\u00032\u0012\u0010<\u001a\n\u0012\u0006\b\u0001\u0012\u00020&0=\"\u00020&¢\u0006\u0002\u0010>J\u0006\u0010c\u001a\u00020dJ\u0006\u0010e\u001a\u00020\u0000J\u0006\u0010f\u001a\u00020\u0000J\u0006\u0010g\u001a\u00020\u0000J\u0006\u0010h\u001a\u00020\u0000J\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0003J'\u0010i\u001a\u00020\u00002\u0006\u0010b\u001a\u00020\u00032\u0012\u0010<\u001a\n\u0012\u0006\b\u0001\u0012\u00020&0=\"\u00020&¢\u0006\u0002\u0010>R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\fR\u001a\u0010\u001b\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010 R\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00190\"X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\t¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001dR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001dR$\u0010*\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030,\u0012\u0004\u0012\u00020&0+X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.¨\u0006j"},
      d2 = {"Lcom/squareup/kotlinpoet/FileSpec$Builder;", "Lcom/squareup/kotlinpoet/Taggable$Builder;", "packageName", "", "name", "isScript", "", "(Ljava/lang/String;Ljava/lang/String;Z)V", "annotations", "", "Lcom/squareup/kotlinpoet/AnnotationSpec;", "getAnnotations", "()Ljava/util/List;", "body", "Lcom/squareup/kotlinpoet/CodeBlock$Builder;", "getBody$kotlinpoet", "()Lcom/squareup/kotlinpoet/CodeBlock$Builder;", "comment", "getComment$kotlinpoet", "defaultImports", "", "getDefaultImports", "()Ljava/util/Set;", "imports", "", "Lcom/squareup/kotlinpoet/Import;", "getImports", "indent", "getIndent$kotlinpoet", "()Ljava/lang/String;", "setIndent$kotlinpoet", "(Ljava/lang/String;)V", "()Z", "memberImports", "Ljava/util/TreeSet;", "getMemberImports$kotlinpoet", "()Ljava/util/TreeSet;", "members", "", "getMembers", "getName", "getPackageName", "tags", "", "Lkotlin/reflect/KClass;", "getTags", "()Ljava/util/Map;", "addAliasedImport", "className", "Lcom/squareup/kotlinpoet/ClassName;", "as", "memberName", "Lcom/squareup/kotlinpoet/MemberName;", "class", "Ljava/lang/Class;", "addAnnotation", "annotationSpec", "annotation", "addBodyComment", "format", "args", "", "(Ljava/lang/String;[Ljava/lang/Object;)Lcom/squareup/kotlinpoet/FileSpec$Builder;", "addCode", "codeBlock", "Lcom/squareup/kotlinpoet/CodeBlock;", "addComment", "addDefaultPackageImport", "addFileComment", "addFunction", "funSpec", "Lcom/squareup/kotlinpoet/FunSpec;", "addImport", "names", "(Lcom/squareup/kotlinpoet/ClassName;[Ljava/lang/String;)Lcom/squareup/kotlinpoet/FileSpec$Builder;", "", "import", "(Ljava/lang/Class;[Ljava/lang/String;)Lcom/squareup/kotlinpoet/FileSpec$Builder;", "constant", "", "(Ljava/lang/String;[Ljava/lang/String;)Lcom/squareup/kotlinpoet/FileSpec$Builder;", "(Lkotlin/reflect/KClass;[Ljava/lang/String;)Lcom/squareup/kotlinpoet/FileSpec$Builder;", "addKotlinDefaultImports", "includeJvm", "includeJs", "addNamedCode", "", "addProperty", "propertySpec", "Lcom/squareup/kotlinpoet/PropertySpec;", "addStatement", "addType", "typeSpec", "Lcom/squareup/kotlinpoet/TypeSpec;", "addTypeAlias", "typeAliasSpec", "Lcom/squareup/kotlinpoet/TypeAliasSpec;", "beginControlFlow", "controlFlow", "build", "Lcom/squareup/kotlinpoet/FileSpec;", "clearBody", "clearComment", "clearImports", "endControlFlow", "nextControlFlow", "kotlinpoet"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Builder implements Taggable.Builder<Builder> {
      private final List<AnnotationSpec> annotations;
      private final CodeBlock.Builder body;
      private final CodeBlock.Builder comment;
      private final Set<String> defaultImports;
      private String indent;
      private final boolean isScript;
      private final TreeSet<Import> memberImports;
      private final List<Object> members;
      private final String name;
      private final String packageName;
      private final Map<KClass<?>, Object> tags;

      public Builder(String var1, String var2, boolean var3) {
         Intrinsics.checkNotNullParameter(var1, "packageName");
         Intrinsics.checkNotNullParameter(var2, "name");
         super();
         this.packageName = var1;
         this.name = var2;
         this.isScript = var3;
         this.comment = CodeBlock.Companion.builder();
         this.memberImports = SetsKt.sortedSetOf(new Import[0]);
         this.indent = "  ";
         this.tags = (Map)(new LinkedHashMap());
         this.defaultImports = (Set)(new LinkedHashSet());
         this.members = (List)(new ArrayList());
         this.annotations = (List)(new ArrayList());
         this.body = CodeBlock.Companion.builder();
      }

      // $FF: synthetic method
      public static Builder addKotlinDefaultImports$default(Builder var0, boolean var1, boolean var2, int var3, Object var4) {
         if ((var3 & 1) != 0) {
            var1 = true;
         }

         if ((var3 & 2) != 0) {
            var2 = true;
         }

         return var0.addKotlinDefaultImports(var1, var2);
      }

      public final Builder addAliasedImport(ClassName var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "className");
         Intrinsics.checkNotNullParameter(var2, "as");
         Builder var3 = (Builder)this;
         ((Collection)this.memberImports).add(new Import(var1.getCanonicalName(), var2));
         return this;
      }

      public final Builder addAliasedImport(ClassName var1, String var2, String var3) {
         Intrinsics.checkNotNullParameter(var1, "className");
         Intrinsics.checkNotNullParameter(var2, "memberName");
         Intrinsics.checkNotNullParameter(var3, "as");
         Builder var4 = (Builder)this;
         Collection var6 = (Collection)this.memberImports;
         StringBuilder var5 = new StringBuilder();
         var5.append(var1.getCanonicalName());
         var5.append('.');
         var5.append(var2);
         var6.add(new Import(var5.toString(), var3));
         return this;
      }

      public final Builder addAliasedImport(MemberName var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "memberName");
         Intrinsics.checkNotNullParameter(var2, "as");
         Builder var3 = (Builder)this;
         ((Collection)this.memberImports).add(new Import(var1.getCanonicalName(), var2));
         return this;
      }

      public final Builder addAliasedImport(Class<?> var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "class");
         Intrinsics.checkNotNullParameter(var2, "as");
         return this.addAliasedImport(ClassNames.get(var1), var2);
      }

      public final Builder addAliasedImport(KClass<?> var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "class");
         Intrinsics.checkNotNullParameter(var2, "as");
         return this.addAliasedImport(ClassNames.get(var1), var2);
      }

      public final Builder addAnnotation(AnnotationSpec var1) {
         Intrinsics.checkNotNullParameter(var1, "annotationSpec");
         Builder var3 = (Builder)this;
         AnnotationSpec.UseSiteTarget var4 = var1.getUseSiteTarget();
         int var2;
         if (var4 == null) {
            var2 = -1;
         } else {
            var2 = FileSpec.Builder.WhenMappings.$EnumSwitchMapping$0[var4.ordinal()];
         }

         if (var2 != -1) {
            if (var2 != 1) {
               StringBuilder var5 = new StringBuilder();
               var5.append("Use-site target ");
               var5.append(var1.getUseSiteTarget());
               var5.append(" not supported for file annotations.");
               throw new IllegalStateException(var5.toString().toString());
            }
         } else {
            var1 = var1.toBuilder().useSiteTarget(AnnotationSpec.UseSiteTarget.FILE).build();
         }

         ((Collection)this.annotations).add(var1);
         return this;
      }

      public final Builder addAnnotation(ClassName var1) {
         Intrinsics.checkNotNullParameter(var1, "annotation");
         return this.addAnnotation(AnnotationSpec.Companion.builder(var1).build());
      }

      public final Builder addAnnotation(Class<?> var1) {
         Intrinsics.checkNotNullParameter(var1, "annotation");
         return this.addAnnotation(ClassNames.get(var1));
      }

      public final Builder addAnnotation(KClass<?> var1) {
         Intrinsics.checkNotNullParameter(var1, "annotation");
         return this.addAnnotation(ClassNames.get(var1));
      }

      public final Builder addBodyComment(String var1, Object... var2) {
         Intrinsics.checkNotNullParameter(var1, "format");
         Intrinsics.checkNotNullParameter(var2, "args");
         Builder var3 = (Builder)this;
         if (this.isScript) {
            CodeBlock.Builder var5 = this.body;
            StringBuilder var4 = new StringBuilder();
            var4.append("//·");
            var4.append(StringsKt.replace$default(var1, ' ', '·', false, 4, (Object)null));
            var4.append('\n');
            var5.add(var4.toString(), Arrays.copyOf(var2, var2.length));
            return this;
         } else {
            throw new IllegalStateException("addBodyComment() is only allowed in script files".toString());
         }
      }

      public final Builder addCode(CodeBlock var1) {
         Intrinsics.checkNotNullParameter(var1, "codeBlock");
         Builder var2 = (Builder)this;
         if (this.isScript) {
            this.body.add(var1);
            return this;
         } else {
            throw new IllegalStateException("addCode() is only allowed in script files".toString());
         }
      }

      public final Builder addCode(String var1, Object... var2) {
         Intrinsics.checkNotNullParameter(var1, "format");
         Intrinsics.checkNotNullParameter(var2, "args");
         Builder var3 = (Builder)this;
         if (this.isScript) {
            this.body.add(var1, Arrays.copyOf(var2, var2.length));
            return this;
         } else {
            throw new IllegalStateException("addCode() is only allowed in script files".toString());
         }
      }

      @Deprecated(
         level = DeprecationLevel.ERROR,
         message = "Use addFileComment() instead.",
         replaceWith = @ReplaceWith(
   expression = "addFileComment(format, args)",
   imports = {}
)
      )
      public final Builder addComment(String var1, Object... var2) {
         Intrinsics.checkNotNullParameter(var1, "format");
         Intrinsics.checkNotNullParameter(var2, "args");
         return this.addFileComment(var1, Arrays.copyOf(var2, var2.length));
      }

      public final Builder addDefaultPackageImport(String var1) {
         Intrinsics.checkNotNullParameter(var1, "packageName");
         Builder var2 = (Builder)this;
         ((Collection)this.defaultImports).add(var1);
         return this;
      }

      public final Builder addFileComment(String var1, Object... var2) {
         Intrinsics.checkNotNullParameter(var1, "format");
         Intrinsics.checkNotNullParameter(var2, "args");
         Builder var3 = (Builder)this;
         this.comment.add(StringsKt.replace$default(var1, ' ', '·', false, 4, (Object)null), Arrays.copyOf(var2, var2.length));
         return this;
      }

      public final Builder addFunction(FunSpec var1) {
         Intrinsics.checkNotNullParameter(var1, "funSpec");
         Builder var3 = (Builder)this;
         boolean var2;
         if (!var1.isConstructor() && !var1.isAccessor()) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2) {
            if (this.isScript) {
               this.body.add("%L", var1);
            } else {
               ((Collection)this.members).add(var1);
            }

            return this;
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append("cannot add ");
            var4.append(var1.getName());
            var4.append(" to file ");
            var4.append(this.name);
            throw new IllegalArgumentException(var4.toString().toString());
         }
      }

      public final Builder addImport(ClassName var1, Iterable<String> var2) {
         Intrinsics.checkNotNullParameter(var1, "className");
         Intrinsics.checkNotNullParameter(var2, "names");
         Builder var3 = (Builder)this;
         if (!(CollectionsKt.contains(var2, "*") ^ true)) {
            throw new IllegalArgumentException("Wildcard imports are not allowed".toString());
         } else {
            Iterator var5 = var2.iterator();

            while(var5.hasNext()) {
               String var7 = (String)var5.next();
               Collection var6 = (Collection)this.memberImports;
               StringBuilder var4 = new StringBuilder();
               var4.append(var1.getCanonicalName());
               var4.append('.');
               var4.append(var7);
               var6.add(new Import(var4.toString(), (String)null, 2, (DefaultConstructorMarker)null));
            }

            return this;
         }
      }

      public final Builder addImport(ClassName var1, String... var2) {
         Intrinsics.checkNotNullParameter(var1, "className");
         Intrinsics.checkNotNullParameter(var2, "names");
         Builder var4 = (Builder)this;
         boolean var3;
         if (var2.length == 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3 ^ true) {
            this.addImport(var1, (Iterable)ArraysKt.toList(var2));
            return this;
         } else {
            throw new IllegalArgumentException("names array is empty".toString());
         }
      }

      public final Builder addImport(Import var1) {
         Intrinsics.checkNotNullParameter(var1, "import");
         Builder var2 = (Builder)this;
         ((Collection)this.memberImports).add(var1);
         return this;
      }

      public final Builder addImport(Class<?> var1, Iterable<String> var2) {
         Intrinsics.checkNotNullParameter(var1, "class");
         Intrinsics.checkNotNullParameter(var2, "names");
         return this.addImport(ClassNames.get(var1), var2);
      }

      public final Builder addImport(Class<?> var1, String... var2) {
         Intrinsics.checkNotNullParameter(var1, "class");
         Intrinsics.checkNotNullParameter(var2, "names");
         Builder var4 = (Builder)this;
         boolean var3;
         if (var2.length == 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3 ^ true) {
            this.addImport(ClassNames.get(var1), (Iterable)ArraysKt.toList(var2));
            return this;
         } else {
            throw new IllegalArgumentException("names array is empty".toString());
         }
      }

      public final Builder addImport(Enum<?> var1) {
         Intrinsics.checkNotNullParameter(var1, "constant");
         Class var2 = var1.getDeclaringClass();
         Intrinsics.checkNotNullExpressionValue(var2, "constant as java.lang.Enum<*>).declaringClass");
         return this.addImport(ClassNames.get(var2), var1.name());
      }

      public final Builder addImport(String var1, Iterable<String> var2) {
         Intrinsics.checkNotNullParameter(var1, "packageName");
         Intrinsics.checkNotNullParameter(var2, "names");
         Builder var4 = (Builder)this;
         if (CollectionsKt.contains(var2, "*") ^ true) {
            Import var8;
            Collection var9;
            for(Iterator var5 = var2.iterator(); var5.hasNext(); var9.add(var8)) {
               String var6 = (String)var5.next();
               var9 = (Collection)this.memberImports;
               boolean var3;
               if (((CharSequence)var1).length() > 0) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               if (var3) {
                  StringBuilder var7 = new StringBuilder();
                  var7.append(var1);
                  var7.append('.');
                  var7.append(var6);
                  var8 = new Import(var7.toString(), (String)null, 2, (DefaultConstructorMarker)null);
               } else {
                  var8 = new Import(var6, (String)null, 2, (DefaultConstructorMarker)null);
               }
            }

            return this;
         } else {
            throw new IllegalArgumentException("Wildcard imports are not allowed".toString());
         }
      }

      public final Builder addImport(String var1, String... var2) {
         Intrinsics.checkNotNullParameter(var1, "packageName");
         Intrinsics.checkNotNullParameter(var2, "names");
         Builder var4 = (Builder)this;
         boolean var3;
         if (var2.length == 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3 ^ true) {
            this.addImport(var1, (Iterable)ArraysKt.toList(var2));
            return this;
         } else {
            throw new IllegalArgumentException("names array is empty".toString());
         }
      }

      public final Builder addImport(KClass<?> var1, Iterable<String> var2) {
         Intrinsics.checkNotNullParameter(var1, "class");
         Intrinsics.checkNotNullParameter(var2, "names");
         return this.addImport(ClassNames.get(var1), var2);
      }

      public final Builder addImport(KClass<?> var1, String... var2) {
         Intrinsics.checkNotNullParameter(var1, "class");
         Intrinsics.checkNotNullParameter(var2, "names");
         Builder var4 = (Builder)this;
         boolean var3;
         if (var2.length == 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3 ^ true) {
            this.addImport(ClassNames.get(var1), (Iterable)ArraysKt.toList(var2));
            return this;
         } else {
            throw new IllegalArgumentException("names array is empty".toString());
         }
      }

      public final Builder addKotlinDefaultImports(boolean var1, boolean var2) {
         Builder var3 = (Builder)this;
         CollectionsKt.addAll((Collection)this.defaultImports, (Iterable)FileSpecKt.access$getKOTLIN_DEFAULT_IMPORTS$p());
         if (var1) {
            CollectionsKt.addAll((Collection)this.defaultImports, (Iterable)FileSpecKt.access$getKOTLIN_DEFAULT_JVM_IMPORTS$p());
         }

         if (var2) {
            CollectionsKt.addAll((Collection)this.defaultImports, (Iterable)FileSpecKt.access$getKOTLIN_DEFAULT_JS_IMPORTS$p());
         }

         return this;
      }

      public final Builder addNamedCode(String var1, Map<String, ?> var2) {
         Intrinsics.checkNotNullParameter(var1, "format");
         Intrinsics.checkNotNullParameter(var2, "args");
         Builder var3 = (Builder)this;
         if (this.isScript) {
            this.body.addNamed(var1, var2);
            return this;
         } else {
            throw new IllegalStateException("addNamedCode() is only allowed in script files".toString());
         }
      }

      public final Builder addProperty(PropertySpec var1) {
         Intrinsics.checkNotNullParameter(var1, "propertySpec");
         Builder var2 = (Builder)this;
         if (this.isScript) {
            this.body.add("%L", var1);
         } else {
            ((Collection)this.members).add(var1);
         }

         return this;
      }

      public final Builder addStatement(String var1, Object... var2) {
         Intrinsics.checkNotNullParameter(var1, "format");
         Intrinsics.checkNotNullParameter(var2, "args");
         Builder var3 = (Builder)this;
         if (this.isScript) {
            this.body.addStatement(var1, Arrays.copyOf(var2, var2.length));
            return this;
         } else {
            throw new IllegalStateException("addStatement() is only allowed in script files".toString());
         }
      }

      public final Builder addType(TypeSpec var1) {
         Intrinsics.checkNotNullParameter(var1, "typeSpec");
         Builder var2 = (Builder)this;
         if (this.isScript) {
            this.body.add("%L", var1);
         } else {
            ((Collection)this.members).add(var1);
         }

         return this;
      }

      public final Builder addTypeAlias(TypeAliasSpec var1) {
         Intrinsics.checkNotNullParameter(var1, "typeAliasSpec");
         Builder var2 = (Builder)this;
         if (this.isScript) {
            this.body.add("%L", var1);
         } else {
            ((Collection)this.members).add(var1);
         }

         return this;
      }

      public final Builder beginControlFlow(String var1, Object... var2) {
         Intrinsics.checkNotNullParameter(var1, "controlFlow");
         Intrinsics.checkNotNullParameter(var2, "args");
         Builder var3 = (Builder)this;
         if (this.isScript) {
            this.body.beginControlFlow(var1, Arrays.copyOf(var2, var2.length));
            return this;
         } else {
            throw new IllegalStateException("beginControlFlow() is only allowed in script files".toString());
         }
      }

      public final FileSpec build() {
         Iterator var2 = this.annotations.iterator();

         AnnotationSpec var1;
         do {
            if (!var2.hasNext()) {
               return new FileSpec(this, (TagMap)null, 2, (DefaultConstructorMarker)null);
            }

            var1 = (AnnotationSpec)var2.next();
         } while(var1.getUseSiteTarget() == AnnotationSpec.UseSiteTarget.FILE);

         StringBuilder var3 = new StringBuilder();
         var3.append("Use-site target ");
         var3.append(var1.getUseSiteTarget());
         var3.append(" not supported for file annotations.");
         throw new IllegalStateException(var3.toString().toString());
      }

      public final Builder clearBody() {
         Builder var1 = (Builder)this;
         if (this.isScript) {
            this.body.clear();
            return this;
         } else {
            throw new IllegalStateException("clearBody() is only allowed in script files".toString());
         }
      }

      public final Builder clearComment() {
         Builder var1 = (Builder)this;
         this.comment.clear();
         return this;
      }

      public final Builder clearImports() {
         Builder var1 = (Builder)this;
         this.memberImports.clear();
         return this;
      }

      public final Builder endControlFlow() {
         Builder var1 = (Builder)this;
         if (this.isScript) {
            this.body.endControlFlow();
            return this;
         } else {
            throw new IllegalStateException("endControlFlow() is only allowed in script files".toString());
         }
      }

      public final List<AnnotationSpec> getAnnotations() {
         return this.annotations;
      }

      public final CodeBlock.Builder getBody$kotlinpoet() {
         return this.body;
      }

      public final CodeBlock.Builder getComment$kotlinpoet() {
         return this.comment;
      }

      public final Set<String> getDefaultImports() {
         return this.defaultImports;
      }

      public final List<Import> getImports() {
         return CollectionsKt.toList((Iterable)this.memberImports);
      }

      public final String getIndent$kotlinpoet() {
         return this.indent;
      }

      public final TreeSet<Import> getMemberImports$kotlinpoet() {
         return this.memberImports;
      }

      public final List<Object> getMembers() {
         return this.members;
      }

      public final String getName() {
         return this.name;
      }

      public final String getPackageName() {
         return this.packageName;
      }

      public Map<KClass<?>, Object> getTags() {
         return this.tags;
      }

      public final Builder indent(String var1) {
         Intrinsics.checkNotNullParameter(var1, "indent");
         Builder var2 = (Builder)this;
         this.indent = var1;
         return this;
      }

      public final boolean isScript() {
         return this.isScript;
      }

      public final Builder nextControlFlow(String var1, Object... var2) {
         Intrinsics.checkNotNullParameter(var1, "controlFlow");
         Intrinsics.checkNotNullParameter(var2, "args");
         Builder var3 = (Builder)this;
         if (this.isScript) {
            this.body.nextControlFlow(var1, Arrays.copyOf(var2, var2.length));
            return this;
         } else {
            throw new IllegalStateException("nextControlFlow() is only allowed in script files".toString());
         }
      }

      public final void setIndent$kotlinpoet(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.indent = var1;
      }

      public Builder tag(Class<?> var1, Object var2) {
         return (Builder)Taggable.Builder.DefaultImpls.tag(this, (Class)var1, var2);
      }

      public Builder tag(KClass<?> var1, Object var2) {
         return (Builder)Taggable.Builder.DefaultImpls.tag(this, (KClass)var1, var2);
      }

      // $FF: synthetic class
      @Metadata(
         k = 3,
         mv = {1, 7, 1},
         xi = 48
      )
      public final class WhenMappings {
         public static final int[] $EnumSwitchMapping$0;

         static {
            int[] var0 = new int[AnnotationSpec.UseSiteTarget.values().length];
            var0[AnnotationSpec.UseSiteTarget.FILE.ordinal()] = 1;
            $EnumSwitchMapping$0 = var0;
         }
      }
   }

   @Metadata(
      d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u001a\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\r"},
      d2 = {"Lcom/squareup/kotlinpoet/FileSpec$Companion;", "", "()V", "builder", "Lcom/squareup/kotlinpoet/FileSpec$Builder;", "packageName", "", "fileName", "get", "Lcom/squareup/kotlinpoet/FileSpec;", "typeSpec", "Lcom/squareup/kotlinpoet/TypeSpec;", "scriptBuilder", "kotlinpoet"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      // $FF: synthetic method
      public static Builder scriptBuilder$default(Companion var0, String var1, String var2, int var3, Object var4) {
         if ((var3 & 2) != 0) {
            var2 = "";
         }

         return var0.scriptBuilder(var1, var2);
      }

      @JvmStatic
      public final Builder builder(String var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "packageName");
         Intrinsics.checkNotNullParameter(var2, "fileName");
         return new Builder(var1, var2, false);
      }

      @JvmStatic
      public final FileSpec get(String var1, TypeSpec var2) {
         Intrinsics.checkNotNullParameter(var1, "packageName");
         Intrinsics.checkNotNullParameter(var2, "typeSpec");
         String var3 = var2.getName();
         if (var3 != null) {
            return this.builder(var1, var3).addType(var2).build();
         } else {
            throw new IllegalArgumentException("file name required but type has no name");
         }
      }

      @JvmStatic
      public final Builder scriptBuilder(String var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "fileName");
         Intrinsics.checkNotNullParameter(var2, "packageName");
         return new Builder(var2, var1, true);
      }
   }
}
