package okio.internal;

import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import okio.BufferedSink;
import okio.FileMetadata;
import okio.FileSystem;
import okio.Okio;
import okio.Path;
import okio.Source;

@Metadata(
   d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aI\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0080@ø\u0001\u0000¢\u0006\u0002\u0010\f\u001a\u001c\u0010\r\u001a\u00020\u0001*\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H\u0000\u001a\u001c\u0010\u0010\u001a\u00020\u0001*\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\nH\u0000\u001a\u001c\u0010\u0013\u001a\u00020\u0001*\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\nH\u0000\u001a\u0014\u0010\u0016\u001a\u00020\n*\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H\u0000\u001a\"\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0018*\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0000\u001a\u0014\u0010\u0019\u001a\u00020\u001a*\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H\u0000\u001a\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u0003*\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"},
   d2 = {"collectRecursively", "", "Lkotlin/sequences/SequenceScope;", "Lokio/Path;", "fileSystem", "Lokio/FileSystem;", "stack", "Lkotlin/collections/ArrayDeque;", "path", "followSymlinks", "", "postorder", "(Lkotlin/sequences/SequenceScope;Lokio/FileSystem;Lkotlin/collections/ArrayDeque;Lokio/Path;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "commonCopy", "source", "target", "commonCreateDirectories", "dir", "mustCreate", "commonDeleteRecursively", "fileOrDirectory", "mustExist", "commonExists", "commonListRecursively", "Lkotlin/sequences/Sequence;", "commonMetadata", "Lokio/FileMetadata;", "symlinkTarget", "okio"},
   k = 2,
   mv = {1, 5, 1},
   xi = 48
)
public final class _FileSystemKt {
   public static final Object collectRecursively(SequenceScope<? super Path> var0, FileSystem var1, ArrayDeque<Path> var2, Path var3, boolean var4, boolean var5, Continuation<? super Unit> var6) {
      boolean var8;
      Object var206;
      label2560: {
         var8 = var5;
         if (var6 instanceof <undefinedtype>) {
            var3 = (<undefinedtype>)var6;
            if ((((<undefinedtype>)var3).label & Integer.MIN_VALUE) != 0) {
               ((<undefinedtype>)var3).label += Integer.MIN_VALUE;
               var206 = var3;
               break label2560;
            }
         }

         var206 = new ContinuationImpl(var6) {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            boolean Z$0;
            boolean Z$1;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return _FileSystemKt.collectRecursively((SequenceScope)null, (FileSystem)null, (ArrayDeque)null, (Path)null, false, false, (Continuation)this);
            }
         };
      }

      SequenceScope var12;
      Object var13;
      Object var212;
      label2553: {
         Throwable var203;
         label2552: {
            ArrayDeque var197;
            Throwable var10000;
            label2551: {
               SequenceScope var199;
               Iterator var10;
               Object var202;
               Object var11;
               ArrayDeque var205;
               FileSystem var207;
               boolean var10001;
               label2565: {
                  var11 = ((<undefinedtype>)var206).result;
                  var13 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var7 = ((<undefinedtype>)var206).label;
                  Object var196;
                  ArrayDeque var198;
                  SequenceScope var201;
                  FileSystem var204;
                  if (var7 != 0) {
                     if (var7 != 1) {
                        if (var7 != 2) {
                           if (var7 != 3) {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           ResultKt.throwOnFailure(var11);
                           return Unit.INSTANCE;
                        }

                        var4 = ((<undefinedtype>)var206).Z$1;
                        var5 = ((<undefinedtype>)var206).Z$0;
                        var10 = (Iterator)((<undefinedtype>)var206).L$4;
                        var202 = (Path)((<undefinedtype>)var206).L$3;
                        var205 = (ArrayDeque)((<undefinedtype>)var206).L$2;
                        var207 = (FileSystem)((<undefinedtype>)var206).L$1;
                        var199 = (SequenceScope)((<undefinedtype>)var206).L$0;
                        var197 = var205;

                        try {
                           ResultKt.throwOnFailure(var11);
                           break label2565;
                        } catch (Throwable var195) {
                           var10000 = var195;
                           var10001 = false;
                           break label2551;
                        }
                     }

                     var4 = ((<undefinedtype>)var206).Z$1;
                     var5 = ((<undefinedtype>)var206).Z$0;
                     var196 = (Path)((<undefinedtype>)var206).L$3;
                     var198 = (ArrayDeque)((<undefinedtype>)var206).L$2;
                     var204 = (FileSystem)((<undefinedtype>)var206).L$1;
                     var201 = (SequenceScope)((<undefinedtype>)var206).L$0;
                     ResultKt.throwOnFailure(var11);
                  } else {
                     ResultKt.throwOnFailure(var11);
                     if (!var5) {
                        ((<undefinedtype>)var206).L$0 = var0;
                        ((<undefinedtype>)var206).L$1 = var1;
                        ((<undefinedtype>)var206).L$2 = var2;
                        ((<undefinedtype>)var206).L$3 = var3;
                        ((<undefinedtype>)var206).Z$0 = var4;
                        ((<undefinedtype>)var206).Z$1 = var5;
                        ((<undefinedtype>)var206).label = 1;
                        if (var0.yield(var3, (Continuation)var206) == var13) {
                           return var13;
                        }
                     }

                     var5 = var4;
                     var201 = var0;
                     var204 = var1;
                     var198 = var2;
                     var4 = var8;
                     var196 = var3;
                  }

                  List var210 = var204.listOrNull((Path)var196);
                  List var208 = var210;
                  if (var210 == null) {
                     var208 = CollectionsKt.emptyList();
                  }

                  var212 = var196;
                  var8 = var4;
                  var12 = var201;
                  if (!(((Collection)var208).isEmpty() ^ true)) {
                     break label2553;
                  }

                  var11 = var196;
                  var7 = 0;

                  while(true) {
                     if (var5 && var198.contains(var11)) {
                        throw new IOException(Intrinsics.stringPlus("symlink cycle at ", var196));
                     }

                     Path var213 = symlinkTarget(var204, (Path)var11);
                     if (var213 == null) {
                        if (!var5) {
                           var212 = var196;
                           var8 = var4;
                           var12 = var201;
                           if (var7 != 0) {
                              break label2553;
                           }
                        }

                        var198.addLast(var11);

                        Iterator var211;
                        try {
                           var211 = var208.iterator();
                        } catch (Throwable var194) {
                           var2 = var198;
                           var203 = var194;
                           break label2552;
                        }

                        var199 = var201;
                        var207 = var204;
                        var205 = var198;
                        var202 = var196;
                        var10 = var211;
                        break;
                     }

                     ++var7;
                     var11 = var213;
                  }
               }

               while(true) {
                  var197 = var205;

                  label2528: {
                     try {
                        if (var10.hasNext()) {
                           break label2528;
                        }
                     } catch (Throwable var193) {
                        var10000 = var193;
                        var10001 = false;
                        break;
                     }

                     var205.removeLast();
                     var212 = var202;
                     var8 = var4;
                     var12 = var199;
                     break label2553;
                  }

                  var197 = var205;

                  Path var214;
                  try {
                     var214 = (Path)var10.next();
                  } catch (Throwable var192) {
                     var10000 = var192;
                     var10001 = false;
                     break;
                  }

                  if (var4) {
                     var8 = true;
                  } else {
                     var8 = false;
                  }

                  var197 = var205;

                  try {
                     ((<undefinedtype>)var206).L$0 = var199;
                  } catch (Throwable var191) {
                     var10000 = var191;
                     var10001 = false;
                     break;
                  }

                  var197 = var205;

                  try {
                     ((<undefinedtype>)var206).L$1 = var207;
                  } catch (Throwable var190) {
                     var10000 = var190;
                     var10001 = false;
                     break;
                  }

                  var197 = var205;

                  try {
                     ((<undefinedtype>)var206).L$2 = var205;
                  } catch (Throwable var189) {
                     var10000 = var189;
                     var10001 = false;
                     break;
                  }

                  var197 = var205;

                  try {
                     ((<undefinedtype>)var206).L$3 = var202;
                  } catch (Throwable var188) {
                     var10000 = var188;
                     var10001 = false;
                     break;
                  }

                  var197 = var205;

                  try {
                     ((<undefinedtype>)var206).L$4 = var10;
                  } catch (Throwable var187) {
                     var10000 = var187;
                     var10001 = false;
                     break;
                  }

                  var197 = var205;

                  try {
                     ((<undefinedtype>)var206).Z$0 = var5;
                  } catch (Throwable var186) {
                     var10000 = var186;
                     var10001 = false;
                     break;
                  }

                  var197 = var205;

                  try {
                     ((<undefinedtype>)var206).Z$1 = var4;
                  } catch (Throwable var185) {
                     var10000 = var185;
                     var10001 = false;
                     break;
                  }

                  var197 = var205;

                  try {
                     ((<undefinedtype>)var206).label = 2;
                  } catch (Throwable var184) {
                     var10000 = var184;
                     var10001 = false;
                     break;
                  }

                  var197 = var205;

                  try {
                     var11 = collectRecursively(var199, var207, var205, var214, var5, var8, (Continuation)var206);
                  } catch (Throwable var183) {
                     var10000 = var183;
                     var10001 = false;
                     break;
                  }

                  if (var11 == var13) {
                     return var13;
                  }
               }
            }

            var203 = var10000;
            var2 = var197;
         }

         var2.removeLast();
         throw var203;
      }

      if (!var8) {
         return Unit.INSTANCE;
      } else {
         ((<undefinedtype>)var206).L$0 = null;
         ((<undefinedtype>)var206).L$1 = null;
         ((<undefinedtype>)var206).L$2 = null;
         ((<undefinedtype>)var206).L$3 = null;
         ((<undefinedtype>)var206).L$4 = null;
         ((<undefinedtype>)var206).label = 3;
         if (var12.yield(var212, (Continuation)var206) == var13) {
            return var13;
         } else {
            return Unit.INSTANCE;
         }
      }
   }

   public static final void commonCopy(FileSystem var0, Path var1, Path var2) throws IOException {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "source");
      Intrinsics.checkNotNullParameter(var2, "target");
      Closeable var6 = (Closeable)var0.source(var1);
      Object var5 = null;

      Long var65;
      Throwable var63;
      label556: {
         Throwable var10000;
         label560: {
            Source var64;
            Closeable var66;
            boolean var10001;
            try {
               var64 = (Source)var6;
               var66 = (Closeable)Okio.buffer(var0.sink(var2));
            } catch (Throwable var62) {
               var10000 = var62;
               var10001 = false;
               break label560;
            }

            long var3;
            try {
               var3 = ((BufferedSink)var66).writeAll(var64);
            } finally {
               ;
            }

            var65 = var3;
            var63 = null;
            if (var66 != null) {
               label549:
               try {
                  var66.close();
               } catch (Throwable var61) {
                  Throwable var67 = var61;
                  if (var63 == null) {
                     var63 = var61;
                  } else {
                     try {
                        ExceptionsKt.addSuppressed(var63, var67);
                     } catch (Throwable var60) {
                        var10000 = var60;
                        var10001 = false;
                        break label560;
                     }
                  }
                  break label549;
               }
            }

            if (var63 == null) {
               label541: {
                  try {
                     Intrinsics.checkNotNull(var65);
                     var65 = ((Number)var65).longValue();
                  } catch (Throwable var59) {
                     var10000 = var59;
                     var10001 = false;
                     break label541;
                  }

                  var63 = (Throwable)var5;
                  break label556;
               }
            } else {
               label537:
               try {
                  throw var63;
               } catch (Throwable var58) {
                  var10000 = var58;
                  var10001 = false;
                  break label537;
               }
            }
         }

         var63 = var10000;
         var65 = null;
      }

      if (var6 != null) {
         label532:
         try {
            var6.close();
         } catch (Throwable var57) {
            if (var63 == null) {
               var63 = var57;
            } else {
               ExceptionsKt.addSuppressed(var63, var57);
            }
            break label532;
         }
      }

      if (var63 == null) {
         Intrinsics.checkNotNull(var65);
      } else {
         throw var63;
      }
   }

   public static final void commonCreateDirectories(FileSystem var0, Path var1, boolean var2) throws IOException {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "dir");
      ArrayDeque var4 = new ArrayDeque();

      for(Path var3 = var1; var3 != null && !var0.exists(var3); var3 = var3.parent()) {
         var4.addFirst(var3);
      }

      if (var2 && var4.isEmpty()) {
         StringBuilder var5 = new StringBuilder();
         var5.append(var1);
         var5.append(" already exist.");
         throw new IOException(var5.toString());
      } else {
         Iterator var6 = var4.iterator();

         while(var6.hasNext()) {
            var0.createDirectory((Path)var6.next());
         }

      }
   }

   public static final void commonDeleteRecursively(FileSystem var0, Path var1, boolean var2) throws IOException {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "fileOrDirectory");

      boolean var3;
      Path var4;
      for(Iterator var5 = SequencesKt.sequence((Function2)(new Function2<SequenceScope<? super Path>, Continuation<? super Unit>, Object>(var0, var1, (Continuation)null) {
         final Path $fileOrDirectory;
         final FileSystem $this_commonDeleteRecursively;
         private Object L$0;
         int label;

         {
            this.$this_commonDeleteRecursively = var1;
            this.$fileOrDirectory = var2;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$this_commonDeleteRecursively, this.$fileOrDirectory, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(SequenceScope<? super Path> var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               SequenceScope var4 = (SequenceScope)this.L$0;
               FileSystem var7 = this.$this_commonDeleteRecursively;
               ArrayDeque var6 = new ArrayDeque();
               Path var8 = this.$fileOrDirectory;
               Continuation var5 = (Continuation)this;
               this.label = 1;
               if (_FileSystemKt.collectRecursively(var4, var7, var6, var8, false, true, var5) == var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }
      })).iterator(); var5.hasNext(); var0.delete(var4, var3)) {
         var4 = (Path)var5.next();
         if (var2 && !var5.hasNext()) {
            var3 = true;
         } else {
            var3 = false;
         }
      }

   }

   public static final boolean commonExists(FileSystem var0, Path var1) throws IOException {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "path");
      boolean var2;
      if (var0.metadataOrNull(var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static final Sequence<Path> commonListRecursively(FileSystem var0, Path var1, boolean var2) throws IOException {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "dir");
      return SequencesKt.sequence((Function2)(new Function2<SequenceScope<? super Path>, Continuation<? super Unit>, Object>(var1, var0, var2, (Continuation)null) {
         final Path $dir;
         final boolean $followSymlinks;
         final FileSystem $this_commonListRecursively;
         private Object L$0;
         Object L$1;
         Object L$2;
         int label;

         {
            this.$dir = var1;
            this.$this_commonListRecursively = var2;
            this.$followSymlinks = var3;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$dir, this.$this_commonListRecursively, this.$followSymlinks, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(SequenceScope<? super Path> var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            ArrayDeque var4;
            SequenceScope var5;
            Iterator var10;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               Iterator var6 = (Iterator)this.L$2;
               var4 = (ArrayDeque)this.L$1;
               var5 = (SequenceScope)this.L$0;
               ResultKt.throwOnFailure(var1);
               var10 = var6;
            } else {
               ResultKt.throwOnFailure(var1);
               var5 = (SequenceScope)this.L$0;
               var4 = new ArrayDeque();
               var4.addLast(this.$dir);
               var10 = this.$this_commonListRecursively.list(this.$dir).iterator();
            }

            boolean var3;
            Path var8;
            Continuation var9;
            FileSystem var11;
            do {
               if (!var10.hasNext()) {
                  return Unit.INSTANCE;
               }

               var8 = (Path)var10.next();
               var11 = this.$this_commonListRecursively;
               var3 = this.$followSymlinks;
               var9 = (Continuation)this;
               this.L$0 = var5;
               this.L$1 = var4;
               this.L$2 = var10;
               this.label = 1;
            } while(_FileSystemKt.collectRecursively(var5, var11, var4, var8, var3, false, var9) != var7);

            return var7;
         }
      }));
   }

   public static final FileMetadata commonMetadata(FileSystem var0, Path var1) throws IOException {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "path");
      FileMetadata var2 = var0.metadataOrNull(var1);
      if (var2 != null) {
         return var2;
      } else {
         throw new FileNotFoundException(Intrinsics.stringPlus("no such file: ", var1));
      }
   }

   public static final Path symlinkTarget(FileSystem var0, Path var1) throws IOException {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "path");
      Path var2 = var0.metadata(var1).getSymlinkTarget();
      if (var2 == null) {
         return null;
      } else {
         var1 = var1.parent();
         Intrinsics.checkNotNull(var1);
         return var1.resolve(var2);
      }
   }
}
