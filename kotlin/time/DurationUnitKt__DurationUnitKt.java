package kotlin.time;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0001\u001a\u0010\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0001\u001a\f\u0010\u0007\u001a\u00020\b*\u00020\u0001H\u0001¨\u0006\t"},
   d2 = {"durationUnitByIsoChar", "Lkotlin/time/DurationUnit;", "isoChar", "", "isTimeComponent", "", "durationUnitByShortName", "shortName", "", "kotlin-stdlib"},
   k = 5,
   mv = {1, 7, 1},
   xi = 49,
   xs = "kotlin/time/DurationUnitKt"
)
class DurationUnitKt__DurationUnitKt extends DurationUnitKt__DurationUnitJvmKt {
   public DurationUnitKt__DurationUnitKt() {
   }

   public static final DurationUnit durationUnitByIsoChar(char var0, boolean var1) {
      DurationUnit var2;
      StringBuilder var3;
      if (!var1) {
         if (var0 != 'D') {
            var3 = new StringBuilder();
            var3.append("Invalid or unsupported duration ISO non-time unit: ");
            var3.append(var0);
            throw new IllegalArgumentException(var3.toString());
         }

         var2 = DurationUnit.DAYS;
      } else if (var0 == 'H') {
         var2 = DurationUnit.HOURS;
      } else if (var0 == 'M') {
         var2 = DurationUnit.MINUTES;
      } else {
         if (var0 != 'S') {
            var3 = new StringBuilder();
            var3.append("Invalid duration ISO time unit: ");
            var3.append(var0);
            throw new IllegalArgumentException(var3.toString());
         }

         var2 = DurationUnit.SECONDS;
      }

      return var2;
   }

   public static final DurationUnit durationUnitByShortName(String var0) {
      Intrinsics.checkNotNullParameter(var0, "shortName");
      int var1 = var0.hashCode();
      DurationUnit var3;
      if (var1 != 100) {
         if (var1 != 104) {
            if (var1 != 109) {
               if (var1 != 115) {
                  if (var1 != 3494) {
                     if (var1 != 3525) {
                        if (var1 == 3742 && var0.equals("us")) {
                           var3 = DurationUnit.MICROSECONDS;
                           return var3;
                        }
                     } else if (var0.equals("ns")) {
                        var3 = DurationUnit.NANOSECONDS;
                        return var3;
                     }
                  } else if (var0.equals("ms")) {
                     var3 = DurationUnit.MILLISECONDS;
                     return var3;
                  }
               } else if (var0.equals("s")) {
                  var3 = DurationUnit.SECONDS;
                  return var3;
               }
            } else if (var0.equals("m")) {
               var3 = DurationUnit.MINUTES;
               return var3;
            }
         } else if (var0.equals("h")) {
            var3 = DurationUnit.HOURS;
            return var3;
         }
      } else if (var0.equals("d")) {
         var3 = DurationUnit.DAYS;
         return var3;
      }

      StringBuilder var2 = new StringBuilder();
      var2.append("Unknown duration unit short name: ");
      var2.append(var0);
      throw new IllegalArgumentException(var2.toString());
   }

   public static final String shortName(DurationUnit var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      String var2;
      switch (DurationUnitKt__DurationUnitKt.WhenMappings.$EnumSwitchMapping$0[var0.ordinal()]) {
         case 1:
            var2 = "ns";
            break;
         case 2:
            var2 = "us";
            break;
         case 3:
            var2 = "ms";
            break;
         case 4:
            var2 = "s";
            break;
         case 5:
            var2 = "m";
            break;
         case 6:
            var2 = "h";
            break;
         case 7:
            var2 = "d";
            break;
         default:
            StringBuilder var1 = new StringBuilder();
            var1.append("Unknown unit: ");
            var1.append(var0);
            throw new IllegalStateException(var1.toString().toString());
      }

      return var2;
   }

   // $FF: synthetic class
   @Metadata(
      k = 3,
      mv = {1, 7, 1},
      xi = 48
   )
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[DurationUnit.values().length];

         try {
            var0[DurationUnit.NANOSECONDS.ordinal()] = 1;
         } catch (NoSuchFieldError var8) {
         }

         try {
            var0[DurationUnit.MICROSECONDS.ordinal()] = 2;
         } catch (NoSuchFieldError var7) {
         }

         try {
            var0[DurationUnit.MILLISECONDS.ordinal()] = 3;
         } catch (NoSuchFieldError var6) {
         }

         try {
            var0[DurationUnit.SECONDS.ordinal()] = 4;
         } catch (NoSuchFieldError var5) {
         }

         try {
            var0[DurationUnit.MINUTES.ordinal()] = 5;
         } catch (NoSuchFieldError var4) {
         }

         try {
            var0[DurationUnit.HOURS.ordinal()] = 6;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[DurationUnit.DAYS.ordinal()] = 7;
         } catch (NoSuchFieldError var2) {
         }

         $EnumSwitchMapping$0 = var0;
      }
   }
}
