package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

public final class VersionRequirementTable {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final VersionRequirementTable EMPTY = new VersionRequirementTable(CollectionsKt.emptyList());
   private final List<ProtoBuf.VersionRequirement> infos;

   private VersionRequirementTable(List<ProtoBuf.VersionRequirement> var1) {
      this.infos = var1;
   }

   // $FF: synthetic method
   public VersionRequirementTable(List var1, DefaultConstructorMarker var2) {
      this(var1);
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final VersionRequirementTable create(ProtoBuf.VersionRequirementTable var1) {
         Intrinsics.checkNotNullParameter(var1, "table");
         VersionRequirementTable var2;
         if (var1.getRequirementCount() == 0) {
            var2 = this.getEMPTY();
         } else {
            List var3 = var1.getRequirementList();
            Intrinsics.checkNotNullExpressionValue(var3, "table.requirementList");
            var2 = new VersionRequirementTable(var3, (DefaultConstructorMarker)null);
         }

         return var2;
      }

      public final VersionRequirementTable getEMPTY() {
         return VersionRequirementTable.EMPTY;
      }
   }
}
