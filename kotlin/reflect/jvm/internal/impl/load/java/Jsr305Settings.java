package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public final class Jsr305Settings {
   private final Lazy description$delegate;
   private final ReportLevel globalLevel;
   private final boolean isDisabled;
   private final ReportLevel migrationLevel;
   private final Map<FqName, ReportLevel> userDefinedLevelForSpecificAnnotation;

   public Jsr305Settings(ReportLevel var1, ReportLevel var2, Map<FqName, ? extends ReportLevel> var3) {
      Intrinsics.checkNotNullParameter(var1, "globalLevel");
      Intrinsics.checkNotNullParameter(var3, "userDefinedLevelForSpecificAnnotation");
      super();
      this.globalLevel = var1;
      this.migrationLevel = var2;
      this.userDefinedLevelForSpecificAnnotation = var3;
      this.description$delegate = LazyKt.lazy((Function0)(new Function0<String[]>(this) {
         final Jsr305Settings this$0;

         {
            this.this$0 = var1;
         }

         public final String[] invoke() {
            Jsr305Settings var2 = this.this$0;
            List var1 = CollectionsKt.createListBuilder();
            var1.add(var2.getGlobalLevel().getDescription());
            ReportLevel var4 = var2.getMigrationLevel();
            if (var4 != null) {
               StringBuilder var3 = new StringBuilder();
               var3.append("under-migration:");
               var3.append(var4.getDescription());
               var1.add(var3.toString());
            }

            Iterator var7 = var2.getUserDefinedLevelForSpecificAnnotation().entrySet().iterator();

            while(var7.hasNext()) {
               Map.Entry var6 = (Map.Entry)var7.next();
               StringBuilder var8 = new StringBuilder();
               var8.append('@');
               var8.append(var6.getKey());
               var8.append(':');
               var8.append(((ReportLevel)var6.getValue()).getDescription());
               var1.add(var8.toString());
            }

            Object[] var5 = ((Collection)CollectionsKt.build(var1)).toArray(new String[0]);
            Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            return (String[])var5;
         }
      }));
      boolean var4;
      if (var1 == ReportLevel.IGNORE && var2 == ReportLevel.IGNORE && var3.isEmpty()) {
         var4 = true;
      } else {
         var4 = false;
      }

      this.isDisabled = var4;
   }

   // $FF: synthetic method
   public Jsr305Settings(ReportLevel var1, ReportLevel var2, Map var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = MapsKt.emptyMap();
      }

      this(var1, var2, var3);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof Jsr305Settings)) {
         return false;
      } else {
         Jsr305Settings var2 = (Jsr305Settings)var1;
         if (this.globalLevel != var2.globalLevel) {
            return false;
         } else if (this.migrationLevel != var2.migrationLevel) {
            return false;
         } else {
            return Intrinsics.areEqual(this.userDefinedLevelForSpecificAnnotation, var2.userDefinedLevelForSpecificAnnotation);
         }
      }
   }

   public final ReportLevel getGlobalLevel() {
      return this.globalLevel;
   }

   public final ReportLevel getMigrationLevel() {
      return this.migrationLevel;
   }

   public final Map<FqName, ReportLevel> getUserDefinedLevelForSpecificAnnotation() {
      return this.userDefinedLevelForSpecificAnnotation;
   }

   public int hashCode() {
      int var2 = this.globalLevel.hashCode();
      ReportLevel var3 = this.migrationLevel;
      int var1;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.hashCode();
      }

      return (var2 * 31 + var1) * 31 + this.userDefinedLevelForSpecificAnnotation.hashCode();
   }

   public final boolean isDisabled() {
      return this.isDisabled;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Jsr305Settings(globalLevel=");
      var1.append(this.globalLevel);
      var1.append(", migrationLevel=");
      var1.append(this.migrationLevel);
      var1.append(", userDefinedLevelForSpecificAnnotation=");
      var1.append(this.userDefinedLevelForSpecificAnnotation);
      var1.append(')');
      return var1.toString();
   }
}
