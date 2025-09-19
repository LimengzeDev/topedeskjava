package kotlin.io.path;

import java.nio.file.FileSystemLoopException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;

@Metadata(
   d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015H\u0002J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015H\u0002J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015H\u0096\u0002JE\u0010\u0018\u001a\u00020\u0019*\b\u0012\u0004\u0012\u00020\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0018\u0010\u001f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0!\u0012\u0004\u0012\u00020\u00190 H\u0082Hø\u0001\u0000¢\u0006\u0002\u0010\"R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000bR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u000e\u0010\u0003\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006#"},
   d2 = {"Lkotlin/io/path/PathTreeWalk;", "Lkotlin/sequences/Sequence;", "Ljava/nio/file/Path;", "start", "options", "", "Lkotlin/io/path/PathWalkOption;", "(Ljava/nio/file/Path;[Lkotlin/io/path/PathWalkOption;)V", "followLinks", "", "getFollowLinks", "()Z", "includeDirectories", "getIncludeDirectories", "isBFS", "linkOptions", "Ljava/nio/file/LinkOption;", "getLinkOptions", "()[Ljava/nio/file/LinkOption;", "[Lkotlin/io/path/PathWalkOption;", "bfsIterator", "", "dfsIterator", "iterator", "yieldIfNeeded", "", "Lkotlin/sequences/SequenceScope;", "node", "Lkotlin/io/path/PathNode;", "entriesReader", "Lkotlin/io/path/DirectoryEntriesReader;", "entriesAction", "Lkotlin/Function1;", "", "(Lkotlin/sequences/SequenceScope;Lkotlin/io/path/PathNode;Lkotlin/io/path/DirectoryEntriesReader;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlin-stdlib-jdk7"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class PathTreeWalk implements Sequence<Path> {
   private final PathWalkOption[] options;
   private final Path start;

   public PathTreeWalk(Path var1, PathWalkOption[] var2) {
      Intrinsics.checkNotNullParameter(var1, "start");
      Intrinsics.checkNotNullParameter(var2, "options");
      super();
      this.start = var1;
      this.options = var2;
   }

   private final Iterator<Path> bfsIterator() {
      return SequencesKt.iterator((Function2)(new Function2<SequenceScope<? super Path>, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         private Object L$0;
         Object L$1;
         Object L$2;
         Object L$3;
         Object L$4;
         Object L$5;
         int label;
         final PathTreeWalk this$0;

         {
            this.this$0 = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.this$0, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(SequenceScope<? super Path> var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var16 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            ArrayDeque var3;
            SequenceScope var4;
            DirectoryEntriesReader var5;
            DirectoryEntriesReader var7;
            Path var8;
            SequenceScope var13;
            ArrayDeque var14;
            DirectoryEntriesReader var15;
            <undefinedtype> var17;
            LinkOption[] var18;
            PathTreeWalk var19;
            SequenceScope var20;
            LinkOption[] var23;
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var5 = (DirectoryEntriesReader)this.L$2;
                  var3 = (ArrayDeque)this.L$1;
                  var4 = (SequenceScope)this.L$0;
                  ResultKt.throwOnFailure(var1);
                  var17 = this;
                  if (!(((Collection)var3).isEmpty() ^ true)) {
                     return Unit.INSTANCE;
                  }
               } else {
                  var8 = (Path)this.L$5;
                  var19 = (PathTreeWalk)this.L$4;
                  PathNode var6 = (PathNode)this.L$3;
                  var7 = (DirectoryEntriesReader)this.L$2;
                  var3 = (ArrayDeque)this.L$1;
                  var20 = (SequenceScope)this.L$0;
                  ResultKt.throwOnFailure(var1);
                  var13 = var20;
                  var14 = var3;
                  var15 = var7;
                  var18 = var19.getLinkOptions();
                  var23 = (LinkOption[])Arrays.copyOf(var18, var18.length);
                  var5 = var15;
                  var3 = var3;
                  var4 = var13;
                  var17 = this;
                  if (Files.isDirectory(var8, (LinkOption[])Arrays.copyOf(var23, var23.length))) {
                     var14.addAll((Collection)var15.readEntries(var6));
                     var5 = var15;
                     var3 = var14;
                     var4 = var13;
                     var17 = this;
                  }

                  if (!(((Collection)var3).isEmpty() ^ true)) {
                     return Unit.INSTANCE;
                  }
               }
            } else {
               ResultKt.throwOnFailure(var1);
               var4 = (SequenceScope)this.L$0;
               var3 = new ArrayDeque();
               var5 = new DirectoryEntriesReader(this.this$0.getFollowLinks());
               var3.addLast(new PathNode(this.this$0.start, PathTreeWalkKt.access$keyOf(this.this$0.start, this.this$0.getLinkOptions()), (PathNode)null));
               var17 = this;
               if (!(((Collection)var3).isEmpty() ^ true)) {
                  return Unit.INSTANCE;
               }
            }

            label80:
            do {
               do {
                  PathNode var9 = (PathNode)var3.removeFirst();
                  PathTreeWalk var25 = var17.this$0;
                  Path var11 = var9.getPath();
                  LinkOption[] var21 = var25.getLinkOptions();
                  var21 = (LinkOption[])Arrays.copyOf(var21, var21.length);
                  Continuation var22;
                  if (Files.isDirectory(var11, (LinkOption[])Arrays.copyOf(var21, var21.length))) {
                     if (PathTreeWalkKt.access$createsCycle(var9)) {
                        throw new FileSystemLoopException(var11.toString());
                     }

                     var15 = var5;
                     var14 = var3;
                     var13 = var4;
                     PathNode var10 = var9;
                     PathTreeWalk var12 = var25;
                     var8 = var11;
                     <undefinedtype> var24 = var17;
                     if (var25.getIncludeDirectories()) {
                        var22 = (Continuation)var17;
                        var17.L$0 = var4;
                        var17.L$1 = var3;
                        var17.L$2 = var5;
                        var17.L$3 = var9;
                        var17.L$4 = var25;
                        var17.L$5 = var11;
                        var17.label = 1;
                        if (var4.yield(var11, var22) == var16) {
                           return var16;
                        }

                        DirectoryEntriesReader var26 = var5;
                        var8 = var11;
                        var20 = var4;
                        var19 = var25;
                        var7 = var26;
                        var10 = var9;
                        var24 = var17;
                        var12 = var19;
                        var13 = var20;
                        var14 = var3;
                        var15 = var7;
                     }

                     var18 = var12.getLinkOptions();
                     var23 = (LinkOption[])Arrays.copyOf(var18, var18.length);
                     var5 = var15;
                     var3 = var14;
                     var4 = var13;
                     var17 = var24;
                     if (Files.isDirectory(var8, (LinkOption[])Arrays.copyOf(var23, var23.length))) {
                        var14.addAll((Collection)var15.readEntries(var10));
                        var5 = var15;
                        var3 = var14;
                        var4 = var13;
                        var17 = var24;
                     }
                     continue label80;
                  }

                  if (Files.exists(var11, (LinkOption[])Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
                     var22 = (Continuation)var17;
                     var17.L$0 = var4;
                     var17.L$1 = var3;
                     var17.L$2 = var5;
                     var17.L$3 = null;
                     var17.L$4 = null;
                     var17.L$5 = null;
                     var17.label = 2;
                     if (var4.yield(var11, var22) == var16) {
                        return var16;
                     }
                  }
               } while(((Collection)var3).isEmpty() ^ true);

               return Unit.INSTANCE;
            } while(((Collection)var3).isEmpty() ^ true);

            return Unit.INSTANCE;
         }
      }));
   }

   private final Iterator<Path> dfsIterator() {
      return SequencesKt.iterator((Function2)(new Function2<SequenceScope<? super Path>, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         private Object L$0;
         Object L$1;
         Object L$2;
         Object L$3;
         Object L$4;
         Object L$5;
         int label;
         final PathTreeWalk this$0;

         {
            this.this$0 = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.this$0, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(SequenceScope<? super Path> var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            SequenceScope var4;
            Path var7;
            Path var12;
            ArrayDeque var14;
            Object var16;
            <undefinedtype> var17;
            LinkOption[] var18;
            ArrayDeque var20;
            PathTreeWalk var21;
            DirectoryEntriesReader var22;
            SequenceScope var23;
            PathNode var25;
            LinkOption[] var26;
            DirectoryEntriesReader var29;
            PathNode var33;
            DirectoryEntriesReader var36;
            SequenceScope var44;
            label109: {
               var16 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var2 = this.label;
               PathTreeWalk var9;
               PathNode var13;
               SequenceScope var24;
               ArrayDeque var28;
               SequenceScope var35;
               ArrayDeque var39;
               if (var2 != 0) {
                  if (var2 != 1) {
                     if (var2 != 2) {
                        if (var2 != 3) {
                           if (var2 != 4) {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           var22 = (DirectoryEntriesReader)this.L$2;
                           var20 = (ArrayDeque)this.L$1;
                           var4 = (SequenceScope)this.L$0;
                           ResultKt.throwOnFailure(var1);
                           var17 = this;
                        } else {
                           Path var31 = (Path)this.L$5;
                           var21 = (PathTreeWalk)this.L$4;
                           var25 = (PathNode)this.L$3;
                           var29 = (DirectoryEntriesReader)this.L$2;
                           var20 = (ArrayDeque)this.L$1;
                           var23 = (SequenceScope)this.L$0;
                           ResultKt.throwOnFailure(var1);
                           var36 = var29;
                           var7 = var31;
                           var33 = var25;
                           var44 = var23;
                           var14 = var20;
                           var18 = var21.getLinkOptions();
                           var26 = (LinkOption[])Arrays.copyOf(var18, var18.length);
                           var22 = var36;
                           var20 = var20;
                           var4 = var44;
                           var17 = this;
                           if (Files.isDirectory(var7, (LinkOption[])Arrays.copyOf(var26, var26.length))) {
                              var33.setContentIterator(var36.readEntries(var33).iterator());
                              var14.addLast(var33);
                              var22 = var36;
                              var20 = var14;
                              var4 = var44;
                              var17 = this;
                           }
                        }
                     } else {
                        var22 = (DirectoryEntriesReader)this.L$2;
                        var20 = (ArrayDeque)this.L$1;
                        var4 = (SequenceScope)this.L$0;
                        ResultKt.throwOnFailure(var1);
                        var17 = this;
                     }
                     break label109;
                  }

                  var7 = (Path)this.L$5;
                  PathTreeWalk var3 = (PathTreeWalk)this.L$4;
                  PathNode var5 = (PathNode)this.L$3;
                  DirectoryEntriesReader var8 = (DirectoryEntriesReader)this.L$2;
                  ArrayDeque var6 = (ArrayDeque)this.L$1;
                  var4 = (SequenceScope)this.L$0;
                  ResultKt.throwOnFailure(var1);
                  var12 = var7;
                  var28 = var6;
                  var9 = var3;
                  var13 = var5;
                  var22 = var8;
                  var24 = var4;
               } else {
                  ResultKt.throwOnFailure(var1);
                  var4 = (SequenceScope)this.L$0;
                  var20 = new ArrayDeque();
                  DirectoryEntriesReader var19 = new DirectoryEntriesReader(this.this$0.getFollowLinks());
                  var33 = new PathNode(this.this$0.start, PathTreeWalkKt.access$keyOf(this.this$0.start, this.this$0.getLinkOptions()), (PathNode)null);
                  PathTreeWalk var10 = this.this$0;
                  Path var11 = var33.getPath();
                  LinkOption[] var27 = var10.getLinkOptions();
                  var27 = (LinkOption[])Arrays.copyOf(var27, var27.length);
                  Continuation var30;
                  if (!Files.isDirectory(var11, (LinkOption[])Arrays.copyOf(var27, var27.length))) {
                     var39 = var20;
                     var35 = var4;
                     var36 = var19;
                     if (Files.exists(var11, (LinkOption[])Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
                        var30 = (Continuation)this;
                        this.L$0 = var4;
                        this.L$1 = var20;
                        this.L$2 = var19;
                        this.label = 2;
                        var39 = var20;
                        var35 = var4;
                        var36 = var19;
                        if (var4.yield(var11, var30) == var16) {
                           return var16;
                        }
                     }

                     var20 = var39;
                     var22 = var36;
                     var4 = var35;
                     var17 = this;
                     break label109;
                  }

                  if (PathTreeWalkKt.access$createsCycle(var33)) {
                     throw new FileSystemLoopException(var11.toString());
                  }

                  var28 = var20;
                  var24 = var4;
                  var22 = var19;
                  var13 = var33;
                  var9 = var10;
                  var12 = var11;
                  if (var10.getIncludeDirectories()) {
                     var30 = (Continuation)this;
                     this.L$0 = var4;
                     this.L$1 = var20;
                     this.L$2 = var19;
                     this.L$3 = var33;
                     this.L$4 = var10;
                     this.L$5 = var11;
                     this.label = 1;
                     if (var4.yield(var11, var30) == var16) {
                        return var16;
                     }

                     var12 = var11;
                     var28 = var20;
                     var9 = var10;
                     var13 = var33;
                     var22 = var19;
                     var24 = var4;
                  }
               }

               var18 = var9.getLinkOptions();
               var18 = (LinkOption[])Arrays.copyOf(var18, var18.length);
               var39 = var28;
               var35 = var24;
               var36 = var22;
               if (Files.isDirectory(var12, (LinkOption[])Arrays.copyOf(var18, var18.length))) {
                  var13.setContentIterator(var22.readEntries(var13).iterator());
                  var28.addLast(var13);
                  var39 = var28;
                  var35 = var24;
                  var36 = var22;
               }

               var20 = var39;
               var22 = var36;
               var4 = var35;
               var17 = this;
            }

            while(((Collection)var20).isEmpty() ^ true) {
               Iterator var32 = ((PathNode)var20.last()).getContentIterator();
               Intrinsics.checkNotNull(var32);
               if (var32.hasNext()) {
                  PathNode var43 = (PathNode)var32.next();
                  PathTreeWalk var34 = var17.this$0;
                  var12 = var43.getPath();
                  LinkOption[] var37 = var34.getLinkOptions();
                  var37 = (LinkOption[])Arrays.copyOf(var37, var37.length);
                  if (Files.isDirectory(var12, (LinkOption[])Arrays.copyOf(var37, var37.length))) {
                     if (PathTreeWalkKt.access$createsCycle(var43)) {
                        throw new FileSystemLoopException(var12.toString());
                     }

                     DirectoryEntriesReader var15 = var22;
                     var14 = var20;
                     var44 = var4;
                     <undefinedtype> var42 = var17;
                     var33 = var43;
                     PathTreeWalk var41 = var34;
                     var7 = var12;
                     if (var34.getIncludeDirectories()) {
                        Continuation var40 = (Continuation)var17;
                        var17.L$0 = var4;
                        var17.L$1 = var20;
                        var17.L$2 = var22;
                        var17.L$3 = var43;
                        var17.L$4 = var34;
                        var17.L$5 = var12;
                        var17.label = 3;
                        if (var4.yield(var12, var40) == var16) {
                           return var16;
                        }

                        var29 = var22;
                        var23 = var4;
                        var21 = var34;
                        var25 = var43;
                        var36 = var29;
                        var7 = var12;
                        var41 = var21;
                        var33 = var25;
                        var42 = var17;
                        var44 = var23;
                        var14 = var20;
                        var15 = var36;
                     }

                     var18 = var41.getLinkOptions();
                     var26 = (LinkOption[])Arrays.copyOf(var18, var18.length);
                     var22 = var15;
                     var20 = var14;
                     var4 = var44;
                     var17 = var42;
                     if (Files.isDirectory(var7, (LinkOption[])Arrays.copyOf(var26, var26.length))) {
                        var33.setContentIterator(var15.readEntries(var33).iterator());
                        var14.addLast(var33);
                        var22 = var15;
                        var20 = var14;
                        var4 = var44;
                        var17 = var42;
                     }
                  } else if (Files.exists(var12, (LinkOption[])Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
                     Continuation var38 = (Continuation)var17;
                     var17.L$0 = var4;
                     var17.L$1 = var20;
                     var17.L$2 = var22;
                     var17.L$3 = null;
                     var17.L$4 = null;
                     var17.L$5 = null;
                     var17.label = 4;
                     if (var4.yield(var12, var38) == var16) {
                        return var16;
                     }
                  }
               } else {
                  var20.removeLast();
               }
            }

            return Unit.INSTANCE;
         }
      }));
   }

   private final boolean getFollowLinks() {
      return ArraysKt.contains(this.options, PathWalkOption.FOLLOW_LINKS);
   }

   private final boolean getIncludeDirectories() {
      return ArraysKt.contains(this.options, PathWalkOption.INCLUDE_DIRECTORIES);
   }

   private final LinkOption[] getLinkOptions() {
      return LinkFollowing.INSTANCE.toLinkOptions(this.getFollowLinks());
   }

   private final boolean isBFS() {
      return ArraysKt.contains(this.options, PathWalkOption.BREADTH_FIRST);
   }

   private final Object yieldIfNeeded(SequenceScope<? super Path> var1, PathNode var2, DirectoryEntriesReader var3, Function1<? super List<PathNode>, Unit> var4, Continuation<? super Unit> var5) {
      Path var6 = var2.getPath();
      LinkOption[] var7 = access$getLinkOptions(this);
      var7 = (LinkOption[])Arrays.copyOf(var7, var7.length);
      if (Files.isDirectory(var6, (LinkOption[])Arrays.copyOf(var7, var7.length))) {
         if (PathTreeWalkKt.access$createsCycle(var2)) {
            throw new FileSystemLoopException(var6.toString());
         }

         if (access$getIncludeDirectories(this)) {
            InlineMarker.mark(0);
            var1.yield(var6, var5);
            InlineMarker.mark(1);
         }

         LinkOption[] var8 = access$getLinkOptions(this);
         var8 = (LinkOption[])Arrays.copyOf(var8, var8.length);
         if (Files.isDirectory(var6, (LinkOption[])Arrays.copyOf(var8, var8.length))) {
            var4.invoke(var3.readEntries(var2));
         }
      } else if (Files.exists(var6, (LinkOption[])Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
         InlineMarker.mark(0);
         var1.yield(var6, var5);
         InlineMarker.mark(1);
         return Unit.INSTANCE;
      }

      return Unit.INSTANCE;
   }

   public Iterator<Path> iterator() {
      Iterator var1;
      if (this.isBFS()) {
         var1 = this.bfsIterator();
      } else {
         var1 = this.dfsIterator();
      }

      return var1;
   }
}
