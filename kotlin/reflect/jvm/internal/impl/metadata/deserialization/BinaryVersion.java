package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public abstract class BinaryVersion {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final int major;
   private final int minor;
   private final int[] numbers;
   private final int patch;
   private final List<Integer> rest;

   public BinaryVersion(int... var1) {
      Intrinsics.checkNotNullParameter(var1, "numbers");
      super();
      this.numbers = var1;
      Integer var4 = ArraysKt.getOrNull(var1, 0);
      byte var3 = -1;
      int var2;
      if (var4 != null) {
         var2 = var4;
      } else {
         var2 = -1;
      }

      this.major = var2;
      var4 = ArraysKt.getOrNull(var1, 1);
      if (var4 != null) {
         var2 = var4;
      } else {
         var2 = -1;
      }

      this.minor = var2;
      var4 = ArraysKt.getOrNull(var1, 2);
      var2 = var3;
      if (var4 != null) {
         var2 = var4;
      }

      this.patch = var2;
      List var5;
      if (var1.length > 3) {
         if (var1.length > 1024) {
            StringBuilder var6 = new StringBuilder();
            var6.append("BinaryVersion with length more than 1024 are not supported. Provided length ");
            var6.append(var1.length);
            var6.append('.');
            throw new IllegalArgumentException(var6.toString());
         }

         var5 = CollectionsKt.toList((Iterable)ArraysKt.asList(var1).subList(3, var1.length));
      } else {
         var5 = CollectionsKt.emptyList();
      }

      this.rest = var5;
   }

   public boolean equals(Object var1) {
      boolean var3;
      if (var1 != null && Intrinsics.areEqual(this.getClass(), var1.getClass())) {
         int var2 = this.major;
         BinaryVersion var4 = (BinaryVersion)var1;
         if (var2 == var4.major && this.minor == var4.minor && this.patch == var4.patch && Intrinsics.areEqual(this.rest, var4.rest)) {
            var3 = true;
            return var3;
         }
      }

      var3 = false;
      return var3;
   }

   public final int getMajor() {
      return this.major;
   }

   public final int getMinor() {
      return this.minor;
   }

   public int hashCode() {
      int var1 = this.major;
      var1 += var1 * 31 + this.minor;
      var1 += var1 * 31 + this.patch;
      return var1 + var1 * 31 + this.rest.hashCode();
   }

   public final boolean isAtLeast(int var1, int var2, int var3) {
      int var4 = this.major;
      boolean var5 = true;
      if (var4 > var1) {
         return true;
      } else if (var4 < var1) {
         return false;
      } else {
         var1 = this.minor;
         if (var1 > var2) {
            return true;
         } else if (var1 < var2) {
            return false;
         } else {
            if (this.patch < var3) {
               var5 = false;
            }

            return var5;
         }
      }
   }

   public final boolean isAtLeast(BinaryVersion var1) {
      Intrinsics.checkNotNullParameter(var1, "version");
      return this.isAtLeast(var1.major, var1.minor, var1.patch);
   }

   public final boolean isAtMost(int var1, int var2, int var3) {
      int var4 = this.major;
      boolean var5 = true;
      if (var4 < var1) {
         return true;
      } else if (var4 > var1) {
         return false;
      } else {
         var1 = this.minor;
         if (var1 < var2) {
            return true;
         } else if (var1 > var2) {
            return false;
         } else {
            if (this.patch > var3) {
               var5 = false;
            }

            return var5;
         }
      }
   }

   protected final boolean isCompatibleTo(BinaryVersion var1) {
      Intrinsics.checkNotNullParameter(var1, "ourVersion");
      int var2 = this.major;
      boolean var3 = true;
      if (var2 == 0) {
         if (var1.major == 0 && this.minor == var1.minor) {
            return var3;
         }
      } else if (var2 == var1.major && this.minor <= var1.minor) {
         return var3;
      }

      var3 = false;
      return var3;
   }

   public final int[] toArray() {
      return this.numbers;
   }

   public String toString() {
      int[] var5 = this.toArray();
      ArrayList var6 = new ArrayList();
      int var3 = var5.length;

      for(int var1 = 0; var1 < var3; ++var1) {
         int var4 = var5[var1];
         boolean var2;
         if (var4 != -1) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (!var2) {
            break;
         }

         var6.add(var4);
      }

      List var7 = (List)var6;
      String var8;
      if (var7.isEmpty()) {
         var8 = "unknown";
      } else {
         var8 = CollectionsKt.joinToString$default((Iterable)var7, (CharSequence)".", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 62, (Object)null);
      }

      return var8;
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }
}
