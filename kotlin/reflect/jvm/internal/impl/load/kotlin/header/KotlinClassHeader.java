package kotlin.reflect.jvm.internal.impl.load.kotlin.header;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;

public final class KotlinClassHeader {
   private final String[] data;
   private final int extraInt;
   private final String extraString;
   private final String[] incompatibleData;
   private final Kind kind;
   private final JvmMetadataVersion metadataVersion;
   private final String packageName;
   private final byte[] serializedIr;
   private final String[] strings;

   public KotlinClassHeader(Kind var1, JvmMetadataVersion var2, String[] var3, String[] var4, String[] var5, String var6, int var7, String var8, byte[] var9) {
      Intrinsics.checkNotNullParameter(var1, "kind");
      Intrinsics.checkNotNullParameter(var2, "metadataVersion");
      super();
      this.kind = var1;
      this.metadataVersion = var2;
      this.data = var3;
      this.incompatibleData = var4;
      this.strings = var5;
      this.extraString = var6;
      this.extraInt = var7;
      this.packageName = var8;
      this.serializedIr = var9;
   }

   private final boolean has(int var1, int var2) {
      boolean var3;
      if ((var1 & var2) != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public final String[] getData() {
      return this.data;
   }

   public final String[] getIncompatibleData() {
      return this.incompatibleData;
   }

   public final Kind getKind() {
      return this.kind;
   }

   public final JvmMetadataVersion getMetadataVersion() {
      return this.metadataVersion;
   }

   public final String getMultifileClassName() {
      String var2 = this.extraString;
      boolean var1;
      if (this.kind == KotlinClassHeader.Kind.MULTIFILE_CLASS_PART) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (!var1) {
         var2 = null;
      }

      return var2;
   }

   public final List<String> getMultifilePartNames() {
      String[] var3 = this.data;
      boolean var1;
      if (this.kind == KotlinClassHeader.Kind.MULTIFILE_CLASS) {
         var1 = true;
      } else {
         var1 = false;
      }

      List var2 = null;
      if (!var1) {
         var3 = null;
      }

      if (var3 != null) {
         var2 = ArraysKt.asList(var3);
      }

      List var4 = var2;
      if (var2 == null) {
         var4 = CollectionsKt.emptyList();
      }

      return var4;
   }

   public final String[] getStrings() {
      return this.strings;
   }

   public final boolean isPreRelease() {
      return this.has(this.extraInt, 2);
   }

   public final boolean isUnstableFirBinary() {
      boolean var1;
      if (this.has(this.extraInt, 64) && !this.has(this.extraInt, 32)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final boolean isUnstableJvmIrBinary() {
      boolean var1;
      if (this.has(this.extraInt, 16) && !this.has(this.extraInt, 32)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.kind);
      var1.append(" version=");
      var1.append(this.metadataVersion);
      return var1.toString();
   }

   public static enum Kind {
      private static final Kind[] $VALUES;
      CLASS;

      public static final Companion Companion;
      FILE_FACADE,
      MULTIFILE_CLASS,
      MULTIFILE_CLASS_PART,
      SYNTHETIC_CLASS,
      UNKNOWN;

      private static final Map<Integer, Kind> entryById;
      private final int id;

      // $FF: synthetic method
      private static final Kind[] $values() {
         return new Kind[]{UNKNOWN, CLASS, FILE_FACADE, SYNTHETIC_CLASS, MULTIFILE_CLASS, MULTIFILE_CLASS_PART};
      }

      static {
         int var0 = 0;
         UNKNOWN = new Kind("UNKNOWN", 0, 0);
         CLASS = new Kind("CLASS", 1, 1);
         FILE_FACADE = new Kind("FILE_FACADE", 2, 2);
         SYNTHETIC_CLASS = new Kind("SYNTHETIC_CLASS", 3, 3);
         MULTIFILE_CLASS = new Kind("MULTIFILE_CLASS", 4, 4);
         MULTIFILE_CLASS_PART = new Kind("MULTIFILE_CLASS_PART", 5, 5);
         $VALUES = $values();
         Companion = new Companion((DefaultConstructorMarker)null);
         Kind[] var3 = values();
         Map var4 = (Map)(new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(var3.length), 16)));

         for(int var1 = var3.length; var0 < var1; ++var0) {
            Kind var2 = var3[var0];
            var4.put(var2.id, var2);
         }

         entryById = var4;
      }

      private Kind(int var3) {
         this.id = var3;
      }

      @JvmStatic
      public static final Kind getById(int var0) {
         return Companion.getById(var0);
      }

      public static final class Companion {
         private Companion() {
         }

         // $FF: synthetic method
         public Companion(DefaultConstructorMarker var1) {
            this();
         }

         @JvmStatic
         public final Kind getById(int var1) {
            Kind var3 = (Kind)KotlinClassHeader.Kind.entryById.get(var1);
            Kind var2 = var3;
            if (var3 == null) {
               var2 = KotlinClassHeader.Kind.UNKNOWN;
            }

            return var2;
         }
      }
   }
}
