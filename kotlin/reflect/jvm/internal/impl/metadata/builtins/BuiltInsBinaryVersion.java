package kotlin.reflect.jvm.internal.impl.metadata.builtins;

import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;

public final class BuiltInsBinaryVersion extends BinaryVersion {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final BuiltInsBinaryVersion INSTANCE = new BuiltInsBinaryVersion(new int[]{1, 0, 7});
   public static final BuiltInsBinaryVersion INVALID_VERSION = new BuiltInsBinaryVersion(new int[0]);

   public BuiltInsBinaryVersion(int... var1) {
      Intrinsics.checkNotNullParameter(var1, "numbers");
      super(Arrays.copyOf(var1, var1.length));
   }

   public boolean isCompatible() {
      return this.isCompatibleTo((BinaryVersion)INSTANCE);
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final BuiltInsBinaryVersion readFrom(InputStream var1) {
         Intrinsics.checkNotNullParameter(var1, "stream");
         DataInputStream var4 = new DataInputStream(var1);
         Iterable var3 = (Iterable)(new IntRange(1, var4.readInt()));
         Collection var2 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
         Iterator var6 = var3.iterator();

         while(var6.hasNext()) {
            ((IntIterator)var6).nextInt();
            var2.add(var4.readInt());
         }

         int[] var5 = CollectionsKt.toIntArray((Collection)((List)var2));
         return new BuiltInsBinaryVersion(Arrays.copyOf(var5, var5.length));
      }
   }
}
