package kotlinx.coroutines;

import com.tope.db.tables.ApplicationEntity..ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0081\b\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0018B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\t\u001a\u00020\u0005HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0002H\u0016J\b\u0010\u0016\u001a\u00020\u0002H\u0016J\u0010\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0019"},
   d2 = {"Lkotlinx/coroutines/CoroutineId;", "Lkotlinx/coroutines/ThreadContextElement;", "", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "id", "", "(J)V", "getId", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "restoreThreadContext", "", "context", "Lkotlin/coroutines/CoroutineContext;", "oldState", "toString", "updateThreadContext", "Key", "kotlinx-coroutines-core"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class CoroutineId extends AbstractCoroutineContextElement implements ThreadContextElement<String> {
   public static final Key Key = new Key((DefaultConstructorMarker)null);
   private final long id;

   public CoroutineId(long var1) {
      super((CoroutineContext.Key)Key);
      this.id = var1;
   }

   // $FF: synthetic method
   public static CoroutineId copy$default(CoroutineId var0, long var1, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.id;
      }

      return var0.copy(var1);
   }

   public final long component1() {
      return this.id;
   }

   public final CoroutineId copy(long var1) {
      return new CoroutineId(var1);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof CoroutineId)) {
         return false;
      } else {
         CoroutineId var2 = (CoroutineId)var1;
         return this.id == var2.id;
      }
   }

   public final long getId() {
      return this.id;
   }

   public int hashCode() {
      return ExternalSyntheticBackport0.m(this.id);
   }

   public void restoreThreadContext(CoroutineContext var1, String var2) {
      Thread.currentThread().setName(var2);
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("CoroutineId(");
      var1.append(this.id);
      var1.append(')');
      return var1.toString();
   }

   public String updateThreadContext(CoroutineContext var1) {
      CoroutineName var4 = (CoroutineName)var1.get((CoroutineContext.Key)CoroutineName.Key);
      String var8 = "coroutine";
      String var9;
      if (var4 != null) {
         var9 = var4.getName();
         if (var9 != null) {
            var8 = var9;
         }
      }

      Thread var5 = Thread.currentThread();
      var9 = var5.getName();
      int var3 = StringsKt.lastIndexOf$default((CharSequence)var9, " @", 0, false, 6, (Object)null);
      int var2 = var3;
      if (var3 < 0) {
         var2 = var9.length();
      }

      StringBuilder var7 = new StringBuilder(var8.length() + var2 + 10);
      String var6 = var9.substring(0, var2);
      Intrinsics.checkNotNullExpressionValue(var6, "this as java.lang.String…ing(startIndex, endIndex)");
      var7.append(var6);
      var7.append(" @");
      var7.append(var8);
      var7.append('#');
      var7.append(this.getId());
      var8 = var7.toString();
      Intrinsics.checkNotNullExpressionValue(var8, "StringBuilder(capacity).…builderAction).toString()");
      var5.setName(var8);
      return var9;
   }

   @Metadata(
      d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"},
      d2 = {"Lkotlinx/coroutines/CoroutineId$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lkotlinx/coroutines/CoroutineId;", "()V", "kotlinx-coroutines-core"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Key implements CoroutineContext.Key<CoroutineId> {
      private Key() {
      }

      // $FF: synthetic method
      public Key(DefaultConstructorMarker var1) {
         this();
      }
   }
}
