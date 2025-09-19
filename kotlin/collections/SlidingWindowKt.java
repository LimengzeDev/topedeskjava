package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;

@Metadata(
   d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0000\u001aH\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\b0\u00070\u0006\"\u0004\b\u0000\u0010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\b0\u00062\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0000\u001aD\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\b0\u00070\u000e\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u0002H\b0\u000e2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0000¨\u0006\u000f"},
   d2 = {"checkWindowSizeStep", "", "size", "", "step", "windowedIterator", "", "", "T", "iterator", "partialWindows", "", "reuseBuffer", "windowedSequence", "Lkotlin/sequences/Sequence;", "kotlin-stdlib"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class SlidingWindowKt {
   public static final void checkWindowSizeStep(int var0, int var1) {
      boolean var2;
      if (var0 > 0 && var1 > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (!var2) {
         StringBuilder var3;
         String var4;
         if (var0 != var1) {
            var3 = new StringBuilder();
            var3.append("Both size ");
            var3.append(var0);
            var3.append(" and step ");
            var3.append(var1);
            var3.append(" must be greater than zero.");
            var4 = var3.toString();
         } else {
            var3 = new StringBuilder();
            var3.append("size ");
            var3.append(var0);
            var3.append(" must be greater than zero.");
            var4 = var3.toString();
         }

         throw new IllegalArgumentException(var4.toString());
      }
   }

   public static final <T> Iterator<List<T>> windowedIterator(Iterator<? extends T> var0, int var1, int var2, boolean var3, boolean var4) {
      Intrinsics.checkNotNullParameter(var0, "iterator");
      return !var0.hasNext() ? (Iterator)EmptyIterator.INSTANCE : SequencesKt.iterator((Function2)(new Function2<SequenceScope<? super List<? extends T>>, Continuation<? super Unit>, Object>(var1, var2, var0, var4, var3, (Continuation)null) {
         final Iterator<T> $iterator;
         final boolean $partialWindows;
         final boolean $reuseBuffer;
         final int $size;
         final int $step;
         int I$0;
         private Object L$0;
         Object L$1;
         Object L$2;
         int label;

         {
            this.$size = var1;
            this.$step = var2;
            this.$iterator = var3;
            this.$reuseBuffer = var4;
            this.$partialWindows = var5;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$size, this.$step, this.$iterator, this.$reuseBuffer, this.$partialWindows, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(SequenceScope<? super List<? extends T>> var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var9;
            SequenceScope var13;
            <undefinedtype> var14;
            RingBuffer var17;
            label128: {
               int var2;
               int var3;
               Continuation var10;
               RingBuffer var12;
               SequenceScope var18;
               Iterator var20;
               label151: {
                  var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  var2 = this.label;
                  Iterator var5;
                  SequenceScope var6;
                  <undefinedtype> var7;
                  ArrayList var11;
                  if (var2 != 0) {
                     if (var2 != 1) {
                        if (var2 == 2) {
                           ResultKt.throwOnFailure(var1);
                           return Unit.INSTANCE;
                        }

                        if (var2 != 3) {
                           if (var2 != 4) {
                              if (var2 != 5) {
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }

                              ResultKt.throwOnFailure(var1);
                              return Unit.INSTANCE;
                           }

                           var17 = (RingBuffer)this.L$1;
                           var6 = (SequenceScope)this.L$0;
                           ResultKt.throwOnFailure(var1);
                           var14 = this;
                           var17.removeFirst(this.$step);
                           var13 = var6;
                           break label128;
                        }

                        var20 = (Iterator)this.L$2;
                        var17 = (RingBuffer)this.L$1;
                        SequenceScope var21 = (SequenceScope)this.L$0;
                        ResultKt.throwOnFailure(var1);
                        var14 = this;
                        var12 = var17;
                        var17.removeFirst(this.$step);
                        var18 = var21;
                        break label151;
                     }

                     var2 = this.I$0;
                     var5 = (Iterator)this.L$2;
                     ArrayList var4 = (ArrayList)this.L$1;
                     SequenceScope var8 = (SequenceScope)this.L$0;
                     ResultKt.throwOnFailure(var1);
                     var7 = this;
                     if (this.$reuseBuffer) {
                        var4.clear();
                        var11 = var4;
                     } else {
                        var11 = new ArrayList(this.$size);
                     }

                     var3 = var2;
                     var6 = var8;
                  } else {
                     ResultKt.throwOnFailure(var1);
                     var18 = (SequenceScope)this.L$0;
                     var3 = RangesKt.coerceAtMost(this.$size, 1024);
                     var2 = this.$step - this.$size;
                     if (var2 < 0) {
                        var12 = new RingBuffer(var3);
                        var20 = this.$iterator;
                        var14 = this;
                        break label151;
                     }

                     var11 = new ArrayList(var3);
                     var3 = 0;
                     Iterator var15 = this.$iterator;
                     var6 = var18;
                     var7 = this;
                     var5 = var15;
                  }

                  while(var5.hasNext()) {
                     Object var16 = var5.next();
                     if (var3 > 0) {
                        --var3;
                     } else {
                        var11.add(var16);
                        if (var11.size() == var7.$size) {
                           var10 = (Continuation)var7;
                           var7.L$0 = var6;
                           var7.L$1 = var11;
                           var7.L$2 = var5;
                           var7.I$0 = var2;
                           var7.label = 1;
                           if (var6.yield(var11, var10) == var9) {
                              return var9;
                           }

                           if (var7.$reuseBuffer) {
                              var11.clear();
                              var11 = var11;
                           } else {
                              var11 = new ArrayList(var7.$size);
                           }

                           var3 = var2;
                           var6 = var6;
                        }
                     }
                  }

                  if (((Collection)var11).isEmpty() ^ true && (var7.$partialWindows || var11.size() == var7.$size)) {
                     Continuation var19 = (Continuation)var7;
                     var7.L$0 = null;
                     var7.L$1 = null;
                     var7.L$2 = null;
                     var7.label = 2;
                     if (var6.yield(var11, var19) == var9) {
                        return var9;
                     }
                  }

                  return Unit.INSTANCE;
               }

               while(true) {
                  if (!var20.hasNext()) {
                     if (!var14.$partialWindows) {
                        return Unit.INSTANCE;
                     }

                     var13 = var18;
                     var17 = var12;
                     break;
                  }

                  var12.add(var20.next());
                  if (var12.isFull()) {
                     var2 = var12.size();
                     var3 = var14.$size;
                     if (var2 < var3) {
                        var12 = var12.expanded(var3);
                     } else {
                        List var22;
                        if (var14.$reuseBuffer) {
                           var22 = (List)var12;
                        } else {
                           var22 = (List)(new ArrayList((Collection)var12));
                        }

                        var10 = (Continuation)var14;
                        var14.L$0 = var18;
                        var14.L$1 = var12;
                        var14.L$2 = var20;
                        var14.label = 3;
                        if (var18.yield(var22, var10) == var9) {
                           return var9;
                        }

                        var12.removeFirst(var14.$step);
                        var18 = var18;
                     }
                  }
               }
            }

            while(true) {
               if (var17.size() <= var14.$step) {
                  if (((Collection)var17).isEmpty() ^ true) {
                     Continuation var25 = (Continuation)var14;
                     var14.L$0 = null;
                     var14.L$1 = null;
                     var14.L$2 = null;
                     var14.label = 5;
                     if (var13.yield(var17, var25) == var9) {
                        return var9;
                     }
                  }
                  break;
               }

               List var23;
               if (var14.$reuseBuffer) {
                  var23 = (List)var17;
               } else {
                  var23 = (List)(new ArrayList((Collection)var17));
               }

               Continuation var26 = (Continuation)var14;
               var14.L$0 = var13;
               var14.L$1 = var17;
               var14.L$2 = null;
               var14.label = 4;
               if (var13.yield(var23, var26) == var9) {
                  return var9;
               }

               var17.removeFirst(var14.$step);
               var13 = var13;
            }

            return Unit.INSTANCE;
         }
      }));
   }

   public static final <T> Sequence<List<T>> windowedSequence(Sequence<? extends T> var0, int var1, int var2, boolean var3, boolean var4) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      checkWindowSizeStep(var1, var2);
      return (Sequence)(new Sequence<List<? extends T>>(var0, var1, var2, var3, var4) {
         final boolean $partialWindows$inlined;
         final boolean $reuseBuffer$inlined;
         final int $size$inlined;
         final int $step$inlined;
         final Sequence $this_windowedSequence$inlined;

         public {
            this.$this_windowedSequence$inlined = var1;
            this.$size$inlined = var2;
            this.$step$inlined = var3;
            this.$partialWindows$inlined = var4;
            this.$reuseBuffer$inlined = var5;
         }

         public Iterator<List<? extends T>> iterator() {
            return SlidingWindowKt.windowedIterator(this.$this_windowedSequence$inlined.iterator(), this.$size$inlined, this.$step$inlined, this.$partialWindows$inlined, this.$reuseBuffer$inlined);
         }
      });
   }
}
