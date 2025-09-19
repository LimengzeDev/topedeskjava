package io.sentry;

public interface MeasurementUnit {
   String NONE = "none";

   String apiName();

   String name();

   public static final class Custom implements MeasurementUnit {
      private final String name;

      public Custom(String var1) {
         this.name = var1;
      }

      // $FF: synthetic method
      public String apiName() {
         return MeasurementUnit$-CC.$default$apiName(this);
      }

      public String name() {
         return this.name;
      }
   }

   public static enum Duration implements MeasurementUnit {
      private static final Duration[] $VALUES;
      DAY,
      HOUR,
      MICROSECOND,
      MILLISECOND,
      MINUTE,
      NANOSECOND,
      SECOND,
      WEEK;

      static {
         Duration var4 = new Duration("NANOSECOND", 0);
         NANOSECOND = var4;
         Duration var6 = new Duration("MICROSECOND", 1);
         MICROSECOND = var6;
         Duration var1 = new Duration("MILLISECOND", 2);
         MILLISECOND = var1;
         Duration var5 = new Duration("SECOND", 3);
         SECOND = var5;
         Duration var3 = new Duration("MINUTE", 4);
         MINUTE = var3;
         Duration var0 = new Duration("HOUR", 5);
         HOUR = var0;
         Duration var2 = new Duration("DAY", 6);
         DAY = var2;
         Duration var7 = new Duration("WEEK", 7);
         WEEK = var7;
         $VALUES = new Duration[]{var4, var6, var1, var5, var3, var0, var2, var7};
      }

      // $FF: synthetic method
      public String apiName() {
         return MeasurementUnit$-CC.$default$apiName(this);
      }
   }

   public static enum Fraction implements MeasurementUnit {
      private static final Fraction[] $VALUES;
      PERCENT,
      RATIO;

      static {
         Fraction var1 = new Fraction("RATIO", 0);
         RATIO = var1;
         Fraction var0 = new Fraction("PERCENT", 1);
         PERCENT = var0;
         $VALUES = new Fraction[]{var1, var0};
      }

      // $FF: synthetic method
      public String apiName() {
         return MeasurementUnit$-CC.$default$apiName(this);
      }
   }

   public static enum Information implements MeasurementUnit {
      private static final Information[] $VALUES;
      BIT,
      BYTE,
      EXABYTE,
      EXBIBYTE,
      GIBIBYTE,
      GIGABYTE,
      KIBIBYTE,
      KILOBYTE,
      MEBIBYTE,
      MEGABYTE,
      PEBIBYTE,
      PETABYTE,
      TEBIBYTE,
      TERABYTE;

      static {
         Information var13 = new Information("BIT", 0);
         BIT = var13;
         Information var11 = new Information("BYTE", 1);
         BYTE = var11;
         Information var1 = new Information("KILOBYTE", 2);
         KILOBYTE = var1;
         Information var7 = new Information("KIBIBYTE", 3);
         KIBIBYTE = var7;
         Information var2 = new Information("MEGABYTE", 4);
         MEGABYTE = var2;
         Information var3 = new Information("MEBIBYTE", 5);
         MEBIBYTE = var3;
         Information var12 = new Information("GIGABYTE", 6);
         GIGABYTE = var12;
         Information var0 = new Information("GIBIBYTE", 7);
         GIBIBYTE = var0;
         Information var4 = new Information("TERABYTE", 8);
         TERABYTE = var4;
         Information var9 = new Information("TEBIBYTE", 9);
         TEBIBYTE = var9;
         Information var6 = new Information("PETABYTE", 10);
         PETABYTE = var6;
         Information var10 = new Information("PEBIBYTE", 11);
         PEBIBYTE = var10;
         Information var8 = new Information("EXABYTE", 12);
         EXABYTE = var8;
         Information var5 = new Information("EXBIBYTE", 13);
         EXBIBYTE = var5;
         $VALUES = new Information[]{var13, var11, var1, var7, var2, var3, var12, var0, var4, var9, var6, var10, var8, var5};
      }

      // $FF: synthetic method
      public String apiName() {
         return MeasurementUnit$-CC.$default$apiName(this);
      }
   }
}
