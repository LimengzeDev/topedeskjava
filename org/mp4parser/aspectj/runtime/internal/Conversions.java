package org.mp4parser.aspectj.runtime.internal;

public final class Conversions {
   private Conversions() {
   }

   public static Object booleanObject(boolean var0) {
      return new Boolean(var0);
   }

   public static boolean booleanValue(Object var0) {
      if (var0 == null) {
         return false;
      } else if (var0 instanceof Boolean) {
         return (Boolean)var0;
      } else {
         StringBuffer var1 = new StringBuffer();
         var1.append(var0.getClass().getName());
         var1.append(" can not be converted to boolean");
         throw new ClassCastException(var1.toString());
      }
   }

   public static Object byteObject(byte var0) {
      return new Byte(var0);
   }

   public static byte byteValue(Object var0) {
      if (var0 == null) {
         return 0;
      } else if (var0 instanceof Number) {
         return ((Number)var0).byteValue();
      } else {
         StringBuffer var1 = new StringBuffer();
         var1.append(var0.getClass().getName());
         var1.append(" can not be converted to byte");
         throw new ClassCastException(var1.toString());
      }
   }

   public static Object charObject(char var0) {
      return new Character(var0);
   }

   public static char charValue(Object var0) {
      if (var0 == null) {
         return '\u0000';
      } else if (var0 instanceof Character) {
         return (Character)var0;
      } else {
         StringBuffer var1 = new StringBuffer();
         var1.append(var0.getClass().getName());
         var1.append(" can not be converted to char");
         throw new ClassCastException(var1.toString());
      }
   }

   public static Object doubleObject(double var0) {
      return new Double(var0);
   }

   public static double doubleValue(Object var0) {
      if (var0 == null) {
         return 0.0;
      } else if (var0 instanceof Number) {
         return ((Number)var0).doubleValue();
      } else {
         StringBuffer var1 = new StringBuffer();
         var1.append(var0.getClass().getName());
         var1.append(" can not be converted to double");
         throw new ClassCastException(var1.toString());
      }
   }

   public static Object floatObject(float var0) {
      return new Float(var0);
   }

   public static float floatValue(Object var0) {
      if (var0 == null) {
         return 0.0F;
      } else if (var0 instanceof Number) {
         return ((Number)var0).floatValue();
      } else {
         StringBuffer var1 = new StringBuffer();
         var1.append(var0.getClass().getName());
         var1.append(" can not be converted to float");
         throw new ClassCastException(var1.toString());
      }
   }

   public static Object intObject(int var0) {
      return new Integer(var0);
   }

   public static int intValue(Object var0) {
      if (var0 == null) {
         return 0;
      } else if (var0 instanceof Number) {
         return ((Number)var0).intValue();
      } else {
         StringBuffer var1 = new StringBuffer();
         var1.append(var0.getClass().getName());
         var1.append(" can not be converted to int");
         throw new ClassCastException(var1.toString());
      }
   }

   public static Object longObject(long var0) {
      return new Long(var0);
   }

   public static long longValue(Object var0) {
      if (var0 == null) {
         return 0L;
      } else if (var0 instanceof Number) {
         return ((Number)var0).longValue();
      } else {
         StringBuffer var1 = new StringBuffer();
         var1.append(var0.getClass().getName());
         var1.append(" can not be converted to long");
         throw new ClassCastException(var1.toString());
      }
   }

   public static Object shortObject(short var0) {
      return new Short(var0);
   }

   public static short shortValue(Object var0) {
      if (var0 == null) {
         return 0;
      } else if (var0 instanceof Number) {
         return ((Number)var0).shortValue();
      } else {
         StringBuffer var1 = new StringBuffer();
         var1.append(var0.getClass().getName());
         var1.append(" can not be converted to short");
         throw new ClassCastException(var1.toString());
      }
   }

   public static Object voidObject() {
      return null;
   }

   public static Object voidValue(Object var0) {
      return var0;
   }
}
