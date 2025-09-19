package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087@\u0018\u0000 %*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0003$%&B\u0016\b\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0010\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0019\u0010\u0005J\r\u0010\u001a\u001a\u00028\u0000¢\u0006\u0004\b\u001b\u0010\u0005J\u0010\u0010\u001c\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000b\u0088\u0001\u0003\u0092\u0001\u0004\u0018\u00010\u0002ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006'"},
   d2 = {"Lkotlinx/coroutines/channels/ChannelResult;", "T", "", "holder", "constructor-impl", "(Ljava/lang/Object;)Ljava/lang/Object;", "getHolder$annotations", "()V", "isClosed", "", "isClosed-impl", "(Ljava/lang/Object;)Z", "isFailure", "isFailure-impl", "isSuccess", "isSuccess-impl", "equals", "other", "equals-impl", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "exceptionOrNull", "", "exceptionOrNull-impl", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "getOrNull", "getOrNull-impl", "getOrThrow", "getOrThrow-impl", "hashCode", "", "hashCode-impl", "(Ljava/lang/Object;)I", "toString", "", "toString-impl", "(Ljava/lang/Object;)Ljava/lang/String;", "Closed", "Companion", "Failed", "kotlinx-coroutines-core"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
@JvmInline
public final class ChannelResult<T> {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final Failed failed = new Failed();
   private final Object holder;

   // $FF: synthetic method
   private ChannelResult(Object var1) {
      this.holder = var1;
   }

   // $FF: synthetic method
   public static final ChannelResult box_impl/* $FF was: box-impl*/(Object var0) {
      return new ChannelResult(var0);
   }

   public static <T> Object constructor_impl/* $FF was: constructor-impl*/(Object var0) {
      return var0;
   }

   public static boolean equals_impl/* $FF was: equals-impl*/(Object var0, Object var1) {
      if (!(var1 instanceof ChannelResult)) {
         return false;
      } else {
         return Intrinsics.areEqual(var0, ((ChannelResult)var1).unbox-impl());
      }
   }

   public static final boolean equals_impl0/* $FF was: equals-impl0*/(Object var0, Object var1) {
      return Intrinsics.areEqual(var0, var1);
   }

   public static final Throwable exceptionOrNull_impl/* $FF was: exceptionOrNull-impl*/(Object var0) {
      boolean var1 = var0 instanceof Closed;
      Object var2 = null;
      Closed var3;
      if (var1) {
         var3 = (Closed)var0;
      } else {
         var3 = null;
      }

      Throwable var4;
      if (var3 == null) {
         var4 = (Throwable)var2;
      } else {
         var4 = var3.cause;
      }

      return var4;
   }

   // $FF: synthetic method
   public static void getHolder$annotations() {
   }

   public static final T getOrNull_impl/* $FF was: getOrNull-impl*/(Object var0) {
      if (var0 instanceof Failed) {
         var0 = null;
      }

      return var0;
   }

   public static final T getOrThrow_impl/* $FF was: getOrThrow-impl*/(Object var0) {
      if (!(var0 instanceof Failed)) {
         return var0;
      } else {
         if (var0 instanceof Closed) {
            Closed var1 = (Closed)var0;
            if (var1.cause != null) {
               throw var1.cause;
            }
         }

         throw new IllegalStateException(Intrinsics.stringPlus("Trying to call 'getOrThrow' on a failed channel result: ", var0).toString());
      }
   }

   public static int hashCode_impl/* $FF was: hashCode-impl*/(Object var0) {
      int var1;
      if (var0 == null) {
         var1 = 0;
      } else {
         var1 = var0.hashCode();
      }

      return var1;
   }

   public static final boolean isClosed_impl/* $FF was: isClosed-impl*/(Object var0) {
      return var0 instanceof Closed;
   }

   public static final boolean isFailure_impl/* $FF was: isFailure-impl*/(Object var0) {
      return var0 instanceof Failed;
   }

   public static final boolean isSuccess_impl/* $FF was: isSuccess-impl*/(Object var0) {
      return var0 instanceof Failed ^ true;
   }

   public static String toString_impl/* $FF was: toString-impl*/(Object var0) {
      String var2;
      if (var0 instanceof Closed) {
         var2 = ((Closed)var0).toString();
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Value(");
         var1.append(var0);
         var1.append(')');
         var2 = var1.toString();
      }

      return var2;
   }

   public boolean equals(Object var1) {
      return equals-impl(this.holder, var1);
   }

   public int hashCode() {
      return hashCode-impl(this.holder);
   }

   public String toString() {
      return toString-impl(this.holder);
   }

   // $FF: synthetic method
   public final Object unbox_impl/* $FF was: unbox-impl*/() {
      return this.holder;
   }

   @Metadata(
      d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0096\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\r"},
      d2 = {"Lkotlinx/coroutines/channels/ChannelResult$Closed;", "Lkotlinx/coroutines/channels/ChannelResult$Failed;", "cause", "", "(Ljava/lang/Throwable;)V", "equals", "", "other", "", "hashCode", "", "toString", "", "kotlinx-coroutines-core"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Closed extends Failed {
      public final Throwable cause;

      public Closed(Throwable var1) {
         this.cause = var1;
      }

      public boolean equals(Object var1) {
         boolean var2;
         if (var1 instanceof Closed && Intrinsics.areEqual(this.cause, ((Closed)var1).cause)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public int hashCode() {
         Throwable var2 = this.cause;
         int var1;
         if (var2 == null) {
            var1 = 0;
         } else {
            var1 = var2.hashCode();
         }

         return var1;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Closed(");
         var1.append(this.cause);
         var1.append(')');
         return var1.toString();
      }
   }

   @Metadata(
      d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\n\b\u0087\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0006\"\u0004\b\u0001\u0010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0006\"\u0004\b\u0001\u0010\u0007H\u0007ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\r\u0010\u000eJ,\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0006\"\u0004\b\u0001\u0010\u00072\u0006\u0010\u0010\u001a\u0002H\u0007H\u0007ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0013"},
      d2 = {"Lkotlinx/coroutines/channels/ChannelResult$Companion;", "", "()V", "failed", "Lkotlinx/coroutines/channels/ChannelResult$Failed;", "closed", "Lkotlinx/coroutines/channels/ChannelResult;", "E", "cause", "", "closed-JP2dKIU", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "failure", "failure-PtdJZtk", "()Ljava/lang/Object;", "success", "value", "success-JP2dKIU", "(Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx-coroutines-core"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final <E> Object closed_JP2dKIU/* $FF was: closed-JP2dKIU*/(Throwable var1) {
         return ChannelResult.constructor-impl(new Closed(var1));
      }

      public final <E> Object failure_PtdJZtk/* $FF was: failure-PtdJZtk*/() {
         return ChannelResult.constructor-impl(ChannelResult.failed);
      }

      public final <E> Object success_JP2dKIU/* $FF was: success-JP2dKIU*/(E var1) {
         return ChannelResult.constructor-impl(var1);
      }
   }

   @Metadata(
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0010\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"},
      d2 = {"Lkotlinx/coroutines/channels/ChannelResult$Failed;", "", "()V", "toString", "", "kotlinx-coroutines-core"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static class Failed {
      public String toString() {
         return "Failed";
      }
   }
}
