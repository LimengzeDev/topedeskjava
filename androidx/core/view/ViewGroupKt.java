package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;

@Metadata(
   d1 = {"\u0000L\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010)\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u0015\u0010\f\u001a\u00020\r*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0086\n\u001a3\u0010\u000f\u001a\u00020\u0010*\u00020\u00032!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00100\u0012H\u0086\bø\u0001\u0000\u001aH\u0010\u0015\u001a\u00020\u0010*\u00020\u000326\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00100\u0016H\u0086\bø\u0001\u0000\u001a\u0015\u0010\u0018\u001a\u00020\u0002*\u00020\u00032\u0006\u0010\u0017\u001a\u00020\tH\u0086\u0002\u001a\r\u0010\u0019\u001a\u00020\r*\u00020\u0003H\u0086\b\u001a\r\u0010\u001a\u001a\u00020\r*\u00020\u0003H\u0086\b\u001a\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001c*\u00020\u0003H\u0086\u0002\u001a\u0015\u0010\u001d\u001a\u00020\u0010*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0086\n\u001a\u0015\u0010\u001e\u001a\u00020\u0010*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0086\n\u001a\u0017\u0010\u001f\u001a\u00020\u0010*\u00020 2\b\b\u0001\u0010\b\u001a\u00020\tH\u0086\b\u001a5\u0010!\u001a\u00020\u0010*\u00020 2\b\b\u0003\u0010\"\u001a\u00020\t2\b\b\u0003\u0010#\u001a\u00020\t2\b\b\u0003\u0010$\u001a\u00020\t2\b\b\u0003\u0010%\u001a\u00020\tH\u0086\b\u001a5\u0010&\u001a\u00020\u0010*\u00020 2\b\b\u0003\u0010'\u001a\u00020\t2\b\b\u0003\u0010#\u001a\u00020\t2\b\b\u0003\u0010(\u001a\u00020\t2\b\b\u0003\u0010%\u001a\u00020\tH\u0087\b\"\u001b\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\"\u001b\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005\"\u0016\u0010\b\u001a\u00020\t*\u00020\u00038Æ\u0002¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006)"},
   d2 = {"children", "Lkotlin/sequences/Sequence;", "Landroid/view/View;", "Landroid/view/ViewGroup;", "getChildren", "(Landroid/view/ViewGroup;)Lkotlin/sequences/Sequence;", "descendants", "getDescendants", "size", "", "getSize", "(Landroid/view/ViewGroup;)I", "contains", "", "view", "forEach", "", "action", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "forEachIndexed", "Lkotlin/Function2;", "index", "get", "isEmpty", "isNotEmpty", "iterator", "", "minusAssign", "plusAssign", "setMargins", "Landroid/view/ViewGroup$MarginLayoutParams;", "updateMargins", "left", "top", "right", "bottom", "updateMarginsRelative", "start", "end", "core-ktx_release"},
   k = 2,
   mv = {1, 5, 1},
   xi = 48
)
public final class ViewGroupKt {
   public static final boolean contains(ViewGroup var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "view");
      boolean var2;
      if (var0.indexOfChild(var1) != -1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static final void forEach(ViewGroup var0, Function1<? super View, Unit> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "action");
      int var4 = var0.getChildCount();
      if (var4 > 0) {
         int var2 = 0;

         while(true) {
            int var3 = var2 + 1;
            View var5 = var0.getChildAt(var2);
            Intrinsics.checkNotNullExpressionValue(var5, "getChildAt(index)");
            var1.invoke(var5);
            if (var3 >= var4) {
               break;
            }

            var2 = var3;
         }
      }

   }

   public static final void forEachIndexed(ViewGroup var0, Function2<? super Integer, ? super View, Unit> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "action");
      int var4 = var0.getChildCount();
      if (var4 > 0) {
         int var2 = 0;

         while(true) {
            int var3 = var2 + 1;
            View var5 = var0.getChildAt(var2);
            Intrinsics.checkNotNullExpressionValue(var5, "getChildAt(index)");
            var1.invoke(var2, var5);
            if (var3 >= var4) {
               break;
            }

            var2 = var3;
         }
      }

   }

   public static final View get(ViewGroup var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      View var2 = var0.getChildAt(var1);
      if (var2 != null) {
         return var2;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Index: ");
         var3.append(var1);
         var3.append(", Size: ");
         var3.append(var0.getChildCount());
         throw new IndexOutOfBoundsException(var3.toString());
      }
   }

   public static final Sequence<View> getChildren(ViewGroup var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return (Sequence)(new Sequence<View>(var0) {
         final ViewGroup $this_children;

         {
            this.$this_children = var1;
         }

         public Iterator<View> iterator() {
            return ViewGroupKt.iterator(this.$this_children);
         }
      });
   }

   public static final Sequence<View> getDescendants(ViewGroup var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return SequencesKt.sequence((Function2)(new Function2<SequenceScope<? super View>, Continuation<? super Unit>, Object>(var0, (Continuation)null) {
         final ViewGroup $this_descendants;
         int I$0;
         int I$1;
         private Object L$0;
         Object L$1;
         Object L$2;
         int label;

         {
            this.$this_descendants = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$this_descendants, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(SequenceScope<? super View> var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            int var3;
            int var4;
            int var5;
            SequenceScope var6;
            SequenceScope var7;
            ViewGroup var8;
            ViewGroup var10;
            <undefinedtype> var11;
            ViewGroup var12;
            SequenceScope var14;
            View var15;
            Sequence var16;
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var3 = this.I$1;
                  var2 = this.I$0;
                  var8 = (ViewGroup)this.L$1;
                  var7 = (SequenceScope)this.L$0;
                  ResultKt.throwOnFailure(var1);
                  var10 = var8;
                  var14 = var7;
                  var12 = var10;
                  var4 = var2;
                  var11 = this;
                  var6 = var14;
                  var5 = var2;
                  var2 = var3;
                  if (var4 >= var3) {
                     return Unit.INSTANCE;
                  }
               } else {
                  var3 = this.I$1;
                  var2 = this.I$0;
                  var15 = (View)this.L$2;
                  var12 = (ViewGroup)this.L$1;
                  var6 = (SequenceScope)this.L$0;
                  ResultKt.throwOnFailure(var1);
                  var11 = this;
                  if (var15 instanceof ViewGroup) {
                     var16 = ViewGroupKt.getDescendants((ViewGroup)var15);
                     this.L$0 = var6;
                     this.L$1 = var12;
                     this.L$2 = null;
                     this.I$0 = var2;
                     this.I$1 = var3;
                     this.label = 2;
                     if (var6.yieldAll(var16, this) == var9) {
                        return var9;
                     }

                     var12 = var12;
                     var4 = var2;
                     var11 = this;
                     var6 = var6;
                     var5 = var2;
                     var2 = var3;
                     if (var4 >= var3) {
                        return Unit.INSTANCE;
                     }
                  } else {
                     var4 = var2;
                     var5 = var2;
                     var2 = var3;
                     if (var4 >= var3) {
                        return Unit.INSTANCE;
                     }
                  }
               }
            } else {
               ResultKt.throwOnFailure(var1);
               var6 = (SequenceScope)this.L$0;
               var12 = this.$this_descendants;
               var5 = 0;
               var2 = var12.getChildCount();
               if (var2 <= 0) {
                  return Unit.INSTANCE;
               }

               var11 = this;
            }

            while(true) {
               var4 = var5 + 1;
               var15 = var12.getChildAt(var5);
               Intrinsics.checkNotNullExpressionValue(var15, "getChildAt(index)");
               var11.L$0 = var6;
               var11.L$1 = var12;
               var11.L$2 = var15;
               var11.I$0 = var4;
               var11.I$1 = var2;
               var11.label = 1;
               if (var6.yield(var15, var11) == var9) {
                  return var9;
               }

               var3 = var2;
               if (var15 instanceof ViewGroup) {
                  var16 = ViewGroupKt.getDescendants((ViewGroup)var15);
                  var11.L$0 = var6;
                  var11.L$1 = var12;
                  var11.L$2 = null;
                  var11.I$0 = var4;
                  var11.I$1 = var2;
                  var11.label = 2;
                  if (var6.yieldAll(var16, var11) == var9) {
                     return var9;
                  }

                  var8 = var12;
                  var7 = var6;
                  <undefinedtype> var13 = var11;
                  var10 = var8;
                  var14 = var7;
                  var12 = var10;
                  var11 = var13;
                  var6 = var14;
                  var5 = var4;
                  var2 = var2;
                  if (var4 >= var3) {
                     break;
                  }
               } else {
                  var5 = var4;
                  var2 = var2;
                  if (var4 >= var3) {
                     break;
                  }
               }
            }

            return Unit.INSTANCE;
         }
      }));
   }

   public static final int getSize(ViewGroup var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.getChildCount();
   }

   public static final boolean isEmpty(ViewGroup var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (var0.getChildCount() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final boolean isNotEmpty(ViewGroup var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (var0.getChildCount() != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final Iterator<View> iterator(ViewGroup var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return (Iterator)(new Iterator<View>(var0) {
         final ViewGroup $this_iterator;
         private int index;

         {
            this.$this_iterator = var1;
         }

         public boolean hasNext() {
            boolean var1;
            if (this.index < this.$this_iterator.getChildCount()) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public View next() {
            ViewGroup var2 = this.$this_iterator;
            int var1 = this.index++;
            View var3 = var2.getChildAt(var1);
            if (var3 != null) {
               return var3;
            } else {
               throw new IndexOutOfBoundsException();
            }
         }

         public void remove() {
            ViewGroup var2 = this.$this_iterator;
            int var1 = this.index - 1;
            this.index = var1;
            var2.removeViewAt(var1);
         }
      });
   }

   public static final void minusAssign(ViewGroup var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "view");
      var0.removeView(var1);
   }

   public static final void plusAssign(ViewGroup var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "view");
      var0.addView(var1);
   }

   public static final void setMargins(ViewGroup.MarginLayoutParams var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var0.setMargins(var1, var1, var1, var1);
   }

   public static final void updateMargins(ViewGroup.MarginLayoutParams var0, int var1, int var2, int var3, int var4) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var0.setMargins(var1, var2, var3, var4);
   }

   // $FF: synthetic method
   public static void updateMargins$default(ViewGroup.MarginLayoutParams var0, int var1, int var2, int var3, int var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.leftMargin;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.topMargin;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.rightMargin;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.bottomMargin;
      }

      Intrinsics.checkNotNullParameter(var0, "<this>");
      var0.setMargins(var1, var2, var3, var4);
   }

   public static final void updateMarginsRelative(ViewGroup.MarginLayoutParams var0, int var1, int var2, int var3, int var4) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var0.setMarginStart(var1);
      var0.topMargin = var2;
      var0.setMarginEnd(var3);
      var0.bottomMargin = var4;
   }

   // $FF: synthetic method
   public static void updateMarginsRelative$default(ViewGroup.MarginLayoutParams var0, int var1, int var2, int var3, int var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.getMarginStart();
      }

      if ((var5 & 2) != 0) {
         var2 = var0.topMargin;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.getMarginEnd();
      }

      if ((var5 & 8) != 0) {
         var4 = var0.bottomMargin;
      }

      Intrinsics.checkNotNullParameter(var0, "<this>");
      var0.setMarginStart(var1);
      var0.topMargin = var2;
      var0.setMarginEnd(var3);
      var0.bottomMargin = var4;
   }
}
