package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.Internal;

public class Flags {
   public static final FlagField<ProtoBuf.Class.Kind> CLASS_KIND;
   public static final BooleanFlagField DECLARES_DEFAULT_VALUE;
   public static final BooleanFlagField DEFINITELY_NOT_NULL_TYPE;
   public static final BooleanFlagField HAS_ANNOTATIONS;
   public static final BooleanFlagField HAS_CONSTANT;
   public static final BooleanFlagField HAS_GETTER;
   public static final BooleanFlagField HAS_SETTER;
   public static final BooleanFlagField IS_CONST;
   public static final BooleanFlagField IS_CONSTRUCTOR_WITH_NON_STABLE_PARAMETER_NAMES;
   public static final BooleanFlagField IS_CROSSINLINE;
   public static final BooleanFlagField IS_DATA;
   public static final BooleanFlagField IS_DELEGATED;
   public static final BooleanFlagField IS_EXPECT_CLASS;
   public static final BooleanFlagField IS_EXPECT_FUNCTION;
   public static final BooleanFlagField IS_EXPECT_PROPERTY;
   public static final BooleanFlagField IS_EXTERNAL_ACCESSOR;
   public static final BooleanFlagField IS_EXTERNAL_CLASS;
   public static final BooleanFlagField IS_EXTERNAL_FUNCTION;
   public static final BooleanFlagField IS_EXTERNAL_PROPERTY;
   public static final BooleanFlagField IS_FUNCTION_WITH_NON_STABLE_PARAMETER_NAMES;
   public static final BooleanFlagField IS_FUN_INTERFACE;
   public static final BooleanFlagField IS_INFIX;
   public static final BooleanFlagField IS_INLINE;
   public static final BooleanFlagField IS_INLINE_ACCESSOR;
   public static final BooleanFlagField IS_INNER;
   public static final BooleanFlagField IS_LATEINIT;
   public static final BooleanFlagField IS_NEGATED;
   public static final BooleanFlagField IS_NOINLINE;
   public static final BooleanFlagField IS_NOT_DEFAULT;
   public static final BooleanFlagField IS_NULL_CHECK_PREDICATE;
   public static final BooleanFlagField IS_OPERATOR;
   public static final BooleanFlagField IS_SECONDARY;
   public static final BooleanFlagField IS_SUSPEND;
   public static final BooleanFlagField IS_TAILREC;
   public static final BooleanFlagField IS_UNSIGNED;
   public static final BooleanFlagField IS_VALUE_CLASS;
   public static final BooleanFlagField IS_VAR;
   public static final FlagField<ProtoBuf.MemberKind> MEMBER_KIND;
   public static final FlagField<ProtoBuf.Modality> MODALITY;
   public static final BooleanFlagField SUSPEND_TYPE;
   public static final FlagField<ProtoBuf.Visibility> VISIBILITY;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      Object[] var1;
      label37: {
         label36: {
            var1 = new Object[3];
            if (var0 != 1) {
               if (var0 == 2) {
                  var1[0] = "kind";
                  break label37;
               }

               if (var0 != 5) {
                  if (var0 == 6) {
                     break label36;
                  }

                  if (var0 != 8) {
                     if (var0 == 9) {
                        break label36;
                     }

                     if (var0 != 11) {
                        var1[0] = "visibility";
                        break label37;
                     }
                  }
               }
            }

            var1[0] = "modality";
            break label37;
         }

         var1[0] = "memberKind";
      }

      var1[1] = "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags";
      switch (var0) {
         case 3:
            var1[2] = "getConstructorFlags";
            break;
         case 4:
         case 5:
         case 6:
            var1[2] = "getFunctionFlags";
            break;
         case 7:
         case 8:
         case 9:
            var1[2] = "getPropertyFlags";
            break;
         case 10:
         case 11:
            var1[2] = "getAccessorFlags";
            break;
         default:
            var1[2] = "getClassFlags";
      }

      throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
   }

   static {
      BooleanFlagField var0 = Flags.FlagField.booleanFirst();
      SUSPEND_TYPE = var0;
      DEFINITELY_NOT_NULL_TYPE = Flags.FlagField.booleanAfter(var0);
      BooleanFlagField var1 = Flags.FlagField.booleanFirst();
      HAS_ANNOTATIONS = var1;
      FlagField var2 = Flags.FlagField.after(var1, ProtoBuf.Visibility.values());
      VISIBILITY = var2;
      FlagField var4 = Flags.FlagField.after(var2, ProtoBuf.Modality.values());
      MODALITY = var4;
      FlagField var3 = Flags.FlagField.after(var4, ProtoBuf.Class.Kind.values());
      CLASS_KIND = var3;
      BooleanFlagField var6 = Flags.FlagField.booleanAfter(var3);
      IS_INNER = var6;
      var6 = Flags.FlagField.booleanAfter(var6);
      IS_DATA = var6;
      var6 = Flags.FlagField.booleanAfter(var6);
      IS_EXTERNAL_CLASS = var6;
      var6 = Flags.FlagField.booleanAfter(var6);
      IS_EXPECT_CLASS = var6;
      var6 = Flags.FlagField.booleanAfter(var6);
      IS_VALUE_CLASS = var6;
      IS_FUN_INTERFACE = Flags.FlagField.booleanAfter(var6);
      BooleanFlagField var5 = Flags.FlagField.booleanAfter(var2);
      IS_SECONDARY = var5;
      IS_CONSTRUCTOR_WITH_NON_STABLE_PARAMETER_NAMES = Flags.FlagField.booleanAfter(var5);
      var2 = Flags.FlagField.after(var4, ProtoBuf.MemberKind.values());
      MEMBER_KIND = var2;
      var6 = Flags.FlagField.booleanAfter(var2);
      IS_OPERATOR = var6;
      var6 = Flags.FlagField.booleanAfter(var6);
      IS_INFIX = var6;
      var6 = Flags.FlagField.booleanAfter(var6);
      IS_INLINE = var6;
      var6 = Flags.FlagField.booleanAfter(var6);
      IS_TAILREC = var6;
      var6 = Flags.FlagField.booleanAfter(var6);
      IS_EXTERNAL_FUNCTION = var6;
      var6 = Flags.FlagField.booleanAfter(var6);
      IS_SUSPEND = var6;
      var6 = Flags.FlagField.booleanAfter(var6);
      IS_EXPECT_FUNCTION = var6;
      IS_FUNCTION_WITH_NON_STABLE_PARAMETER_NAMES = Flags.FlagField.booleanAfter(var6);
      var5 = Flags.FlagField.booleanAfter(var2);
      IS_VAR = var5;
      var5 = Flags.FlagField.booleanAfter(var5);
      HAS_GETTER = var5;
      var5 = Flags.FlagField.booleanAfter(var5);
      HAS_SETTER = var5;
      var5 = Flags.FlagField.booleanAfter(var5);
      IS_CONST = var5;
      var5 = Flags.FlagField.booleanAfter(var5);
      IS_LATEINIT = var5;
      var5 = Flags.FlagField.booleanAfter(var5);
      HAS_CONSTANT = var5;
      var5 = Flags.FlagField.booleanAfter(var5);
      IS_EXTERNAL_PROPERTY = var5;
      var5 = Flags.FlagField.booleanAfter(var5);
      IS_DELEGATED = var5;
      IS_EXPECT_PROPERTY = Flags.FlagField.booleanAfter(var5);
      var1 = Flags.FlagField.booleanAfter(var1);
      DECLARES_DEFAULT_VALUE = var1;
      var1 = Flags.FlagField.booleanAfter(var1);
      IS_CROSSINLINE = var1;
      IS_NOINLINE = Flags.FlagField.booleanAfter(var1);
      var0 = Flags.FlagField.booleanAfter(var4);
      IS_NOT_DEFAULT = var0;
      var0 = Flags.FlagField.booleanAfter(var0);
      IS_EXTERNAL_ACCESSOR = var0;
      IS_INLINE_ACCESSOR = Flags.FlagField.booleanAfter(var0);
      var0 = Flags.FlagField.booleanFirst();
      IS_NEGATED = var0;
      IS_NULL_CHECK_PREDICATE = Flags.FlagField.booleanAfter(var0);
      IS_UNSIGNED = Flags.FlagField.booleanFirst();
   }

   public static int getAccessorFlags(boolean var0, ProtoBuf.Visibility var1, ProtoBuf.Modality var2, boolean var3, boolean var4, boolean var5) {
      if (var1 == null) {
         $$$reportNull$$$0(10);
      }

      if (var2 == null) {
         $$$reportNull$$$0(11);
      }

      return HAS_ANNOTATIONS.toFlags(var0) | MODALITY.toFlags(var2) | VISIBILITY.toFlags(var1) | IS_NOT_DEFAULT.toFlags(var3) | IS_EXTERNAL_ACCESSOR.toFlags(var4) | IS_INLINE_ACCESSOR.toFlags(var5);
   }

   public static class BooleanFlagField extends FlagField<Boolean> {
      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField", "get"));
      }

      public BooleanFlagField(int var1) {
         super(var1, 1, null);
      }

      public Boolean get(int var1) {
         int var2 = this.offset;
         boolean var3 = true;
         if ((var1 & 1 << var2) == 0) {
            var3 = false;
         }

         Boolean var4 = var3;
         if (var4 == null) {
            $$$reportNull$$$0(0);
         }

         return var4;
      }

      public int toFlags(Boolean var1) {
         int var2;
         if (var1) {
            var2 = 1 << this.offset;
         } else {
            var2 = 0;
         }

         return var2;
      }
   }

   private static class EnumLiteFlagField<E extends Internal.EnumLite> extends FlagField<E> {
      private final E[] values;

      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "enumEntries", "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField", "bitWidth"));
      }

      public EnumLiteFlagField(int var1, E[] var2) {
         super(var1, bitWidth(var2), null);
         this.values = var2;
      }

      private static <E> int bitWidth(E[] var0) {
         if (var0 == null) {
            $$$reportNull$$$0(0);
         }

         int var2 = var0.length - 1;
         if (var2 == 0) {
            return 1;
         } else {
            for(int var1 = 31; var1 >= 0; --var1) {
               if ((1 << var1 & var2) != 0) {
                  return var1 + 1;
               }
            }

            StringBuilder var3 = new StringBuilder();
            var3.append("Empty enum: ");
            var3.append(var0.getClass());
            throw new IllegalStateException(var3.toString());
         }
      }

      public E get(int var1) {
         int var5 = this.bitWidth;
         int var6 = this.offset;
         int var3 = this.offset;
         Internal.EnumLite[] var7 = this.values;
         int var4 = var7.length;

         for(int var2 = 0; var2 < var4; ++var2) {
            Internal.EnumLite var8 = var7[var2];
            if (var8.getNumber() == (var1 & (1 << var5) - 1 << var6) >> var3) {
               return var8;
            }
         }

         return null;
      }

      public int toFlags(E var1) {
         return var1.getNumber() << this.offset;
      }
   }

   public abstract static class FlagField<E> {
      public final int bitWidth;
      public final int offset;

      private FlagField(int var1, int var2) {
         this.offset = var1;
         this.bitWidth = var2;
      }

      // $FF: synthetic method
      FlagField(int var1, int var2, Object var3) {
         this(var1, var2);
      }

      public static <E extends Internal.EnumLite> FlagField<E> after(FlagField<?> var0, E[] var1) {
         return new EnumLiteFlagField(var0.offset + var0.bitWidth, var1);
      }

      public static BooleanFlagField booleanAfter(FlagField<?> var0) {
         return new BooleanFlagField(var0.offset + var0.bitWidth);
      }

      public static BooleanFlagField booleanFirst() {
         return new BooleanFlagField(0);
      }

      public abstract E get(int var1);

      public abstract int toFlags(E var1);
   }
}
