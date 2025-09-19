package net.bytebuddy.jar.asm;

public class TypeReference {
   public static final int CAST = 71;
   public static final int CLASS_EXTENDS = 16;
   public static final int CLASS_TYPE_PARAMETER = 0;
   public static final int CLASS_TYPE_PARAMETER_BOUND = 17;
   public static final int CONSTRUCTOR_INVOCATION_TYPE_ARGUMENT = 72;
   public static final int CONSTRUCTOR_REFERENCE = 69;
   public static final int CONSTRUCTOR_REFERENCE_TYPE_ARGUMENT = 74;
   public static final int EXCEPTION_PARAMETER = 66;
   public static final int FIELD = 19;
   public static final int INSTANCEOF = 67;
   public static final int LOCAL_VARIABLE = 64;
   public static final int METHOD_FORMAL_PARAMETER = 22;
   public static final int METHOD_INVOCATION_TYPE_ARGUMENT = 73;
   public static final int METHOD_RECEIVER = 21;
   public static final int METHOD_REFERENCE = 70;
   public static final int METHOD_REFERENCE_TYPE_ARGUMENT = 75;
   public static final int METHOD_RETURN = 20;
   public static final int METHOD_TYPE_PARAMETER = 1;
   public static final int METHOD_TYPE_PARAMETER_BOUND = 18;
   public static final int NEW = 68;
   public static final int RESOURCE_VARIABLE = 65;
   public static final int THROWS = 23;
   private final int targetTypeAndInfo;

   public TypeReference(int var1) {
      this.targetTypeAndInfo = var1;
   }

   public static TypeReference newExceptionReference(int var0) {
      return new TypeReference(var0 << 8 | 385875968);
   }

   public static TypeReference newFormalParameterReference(int var0) {
      return new TypeReference(var0 << 16 | 369098752);
   }

   public static TypeReference newSuperTypeReference(int var0) {
      return new TypeReference((var0 & '\uffff') << 8 | 268435456);
   }

   public static TypeReference newTryCatchReference(int var0) {
      return new TypeReference(var0 << 8 | 1107296256);
   }

   public static TypeReference newTypeArgumentReference(int var0, int var1) {
      return new TypeReference(var0 << 24 | var1);
   }

   public static TypeReference newTypeParameterBoundReference(int var0, int var1, int var2) {
      return new TypeReference(var0 << 24 | var1 << 16 | var2 << 8);
   }

   public static TypeReference newTypeParameterReference(int var0, int var1) {
      return new TypeReference(var0 << 24 | var1 << 16);
   }

   public static TypeReference newTypeReference(int var0) {
      return new TypeReference(var0 << 24);
   }

   static void putTarget(int var0, ByteVector var1) {
      int var2 = var0 >>> 24;
      if (var2 != 0 && var2 != 1) {
         switch (var2) {
            case 19:
            case 20:
            case 21:
               var1.putByte(var2);
               return;
            case 22:
               break;
            default:
               switch (var2) {
                  case 66:
                  case 67:
                  case 68:
                  case 69:
                  case 70:
                     break;
                  case 71:
                  case 72:
                  case 73:
                  case 74:
                  case 75:
                     var1.putInt(var0);
                     return;
                  default:
                     throw new IllegalArgumentException();
               }
            case 16:
            case 17:
            case 18:
            case 23:
               var1.put12(var2, (var0 & 16776960) >> 8);
               return;
         }
      }

      var1.putShort(var0 >>> 16);
   }

   public int getExceptionIndex() {
      return (this.targetTypeAndInfo & 16776960) >> 8;
   }

   public int getFormalParameterIndex() {
      return (this.targetTypeAndInfo & 16711680) >> 16;
   }

   public int getSort() {
      return this.targetTypeAndInfo >>> 24;
   }

   public int getSuperTypeIndex() {
      return (short)((this.targetTypeAndInfo & 16776960) >> 8);
   }

   public int getTryCatchBlockIndex() {
      return (this.targetTypeAndInfo & 16776960) >> 8;
   }

   public int getTypeArgumentIndex() {
      return this.targetTypeAndInfo & 255;
   }

   public int getTypeParameterBoundIndex() {
      return (this.targetTypeAndInfo & '\uff00') >> 8;
   }

   public int getTypeParameterIndex() {
      return (this.targetTypeAndInfo & 16711680) >> 16;
   }

   public int getValue() {
      return this.targetTypeAndInfo;
   }
}
