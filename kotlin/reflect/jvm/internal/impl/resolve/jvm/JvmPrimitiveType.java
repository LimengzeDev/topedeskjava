package kotlin.reflect.jvm.internal.impl.resolve.jvm;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public enum JvmPrimitiveType {
   private static final JvmPrimitiveType[] $VALUES;
   BOOLEAN,
   BYTE,
   CHAR,
   DOUBLE,
   FLOAT,
   INT,
   LONG,
   SHORT;

   private static final Map<String, JvmPrimitiveType> TYPE_BY_DESC;
   private static final Map<String, JvmPrimitiveType> TYPE_BY_NAME;
   private static final Map<PrimitiveType, JvmPrimitiveType> TYPE_BY_PRIMITIVE_TYPE;
   private static final Set<FqName> WRAPPERS_CLASS_NAMES;
   private final String desc;
   private final String name;
   private final PrimitiveType primitiveType;
   private final FqName wrapperFqName;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      label76: {
         if (var0 != 2 && var0 != 4) {
            switch (var0) {
               case 10:
               case 11:
               case 12:
               case 13:
                  break;
               default:
                  var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                  break label76;
            }
         }

         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      label68: {
         if (var0 != 2 && var0 != 4) {
            switch (var0) {
               case 10:
               case 11:
               case 12:
               case 13:
                  break;
               default:
                  var1 = 3;
                  break label68;
            }
         }

         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
         case 7:
            var3[0] = "name";
            break;
         case 2:
         case 4:
         case 10:
         case 11:
         case 12:
         case 13:
            var3[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
            break;
         case 3:
            var3[0] = "type";
            break;
         case 5:
         case 8:
            var3[0] = "desc";
            break;
         case 6:
            var3[0] = "primitiveType";
            break;
         case 9:
            var3[0] = "wrapperClassName";
            break;
         default:
            var3[0] = "className";
      }

      if (var0 != 2 && var0 != 4) {
         switch (var0) {
            case 10:
               var3[1] = "getPrimitiveType";
               break;
            case 11:
               var3[1] = "getJavaKeywordName";
               break;
            case 12:
               var3[1] = "getDesc";
               break;
            case 13:
               var3[1] = "getWrapperFqName";
               break;
            default:
               var3[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
         }
      } else {
         var3[1] = "get";
      }

      switch (var0) {
         case 1:
         case 3:
            var3[2] = "get";
         case 2:
         case 4:
         case 10:
         case 11:
         case 12:
         case 13:
            break;
         case 5:
            var3[2] = "getByDesc";
            break;
         case 6:
         case 7:
         case 8:
         case 9:
            var3[2] = "<init>";
            break;
         default:
            var3[2] = "isWrapperClassName";
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 2 && var0 != 4) {
         switch (var0) {
            case 10:
            case 11:
            case 12:
            case 13:
               break;
            default:
               var4 = new IllegalArgumentException(var2);
               throw var4;
         }
      }

      var4 = new IllegalStateException(var2);
      throw var4;
   }

   static {
      JvmPrimitiveType var5 = new JvmPrimitiveType("BOOLEAN", 0, PrimitiveType.BOOLEAN, "boolean", "Z", "java.lang.Boolean");
      BOOLEAN = var5;
      JvmPrimitiveType var6 = new JvmPrimitiveType("CHAR", 1, PrimitiveType.CHAR, "char", "C", "java.lang.Character");
      CHAR = var6;
      JvmPrimitiveType var9 = new JvmPrimitiveType("BYTE", 2, PrimitiveType.BYTE, "byte", "B", "java.lang.Byte");
      BYTE = var9;
      JvmPrimitiveType var7 = new JvmPrimitiveType("SHORT", 3, PrimitiveType.SHORT, "short", "S", "java.lang.Short");
      SHORT = var7;
      JvmPrimitiveType var2 = new JvmPrimitiveType("INT", 4, PrimitiveType.INT, "int", "I", "java.lang.Integer");
      INT = var2;
      JvmPrimitiveType var4 = new JvmPrimitiveType("FLOAT", 5, PrimitiveType.FLOAT, "float", "F", "java.lang.Float");
      FLOAT = var4;
      JvmPrimitiveType var8 = new JvmPrimitiveType("LONG", 6, PrimitiveType.LONG, "long", "J", "java.lang.Long");
      LONG = var8;
      JvmPrimitiveType var3 = new JvmPrimitiveType("DOUBLE", 7, PrimitiveType.DOUBLE, "double", "D", "java.lang.Double");
      DOUBLE = var3;
      int var0 = 0;
      $VALUES = new JvmPrimitiveType[]{var5, var6, var9, var7, var2, var4, var8, var3};
      WRAPPERS_CLASS_NAMES = new HashSet();
      TYPE_BY_NAME = new HashMap();
      TYPE_BY_PRIMITIVE_TYPE = new EnumMap(PrimitiveType.class);
      TYPE_BY_DESC = new HashMap();
      JvmPrimitiveType[] var10 = values();

      for(int var1 = var10.length; var0 < var1; ++var0) {
         var3 = var10[var0];
         WRAPPERS_CLASS_NAMES.add(var3.getWrapperFqName());
         TYPE_BY_NAME.put(var3.getJavaKeywordName(), var3);
         TYPE_BY_PRIMITIVE_TYPE.put(var3.getPrimitiveType(), var3);
         TYPE_BY_DESC.put(var3.getDesc(), var3);
      }

   }

   private JvmPrimitiveType(PrimitiveType var3, String var4, String var5, String var6) {
      if (var3 == null) {
         $$$reportNull$$$0(6);
      }

      if (var4 == null) {
         $$$reportNull$$$0(7);
      }

      if (var5 == null) {
         $$$reportNull$$$0(8);
      }

      if (var6 == null) {
         $$$reportNull$$$0(9);
      }

      super(var1, var2);
      this.primitiveType = var3;
      this.name = var4;
      this.desc = var5;
      this.wrapperFqName = new FqName(var6);
   }

   public static JvmPrimitiveType get(String var0) {
      if (var0 == null) {
         $$$reportNull$$$0(1);
      }

      JvmPrimitiveType var1 = (JvmPrimitiveType)TYPE_BY_NAME.get(var0);
      if (var1 != null) {
         if (var1 == null) {
            $$$reportNull$$$0(2);
         }

         return var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Non-primitive type name passed: ");
         var2.append(var0);
         throw new AssertionError(var2.toString());
      }
   }

   public static JvmPrimitiveType get(PrimitiveType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(3);
      }

      JvmPrimitiveType var1 = (JvmPrimitiveType)TYPE_BY_PRIMITIVE_TYPE.get(var0);
      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      return var1;
   }

   public String getDesc() {
      String var1 = this.desc;
      if (var1 == null) {
         $$$reportNull$$$0(12);
      }

      return var1;
   }

   public String getJavaKeywordName() {
      String var1 = this.name;
      if (var1 == null) {
         $$$reportNull$$$0(11);
      }

      return var1;
   }

   public PrimitiveType getPrimitiveType() {
      PrimitiveType var1 = this.primitiveType;
      if (var1 == null) {
         $$$reportNull$$$0(10);
      }

      return var1;
   }

   public FqName getWrapperFqName() {
      FqName var1 = this.wrapperFqName;
      if (var1 == null) {
         $$$reportNull$$$0(13);
      }

      return var1;
   }
}
