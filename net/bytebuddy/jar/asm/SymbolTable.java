package net.bytebuddy.jar.asm;

final class SymbolTable {
   private int bootstrapMethodCount;
   private ByteVector bootstrapMethods;
   private String className;
   final ClassWriter classWriter;
   private ByteVector constantPool;
   private int constantPoolCount;
   private Entry[] entries;
   private int entryCount;
   private int majorVersion;
   private final ClassReader sourceClassReader;
   private int typeCount;
   private Entry[] typeTable;

   SymbolTable(ClassWriter var1) {
      this.classWriter = var1;
      this.sourceClassReader = null;
      this.entries = new Entry[256];
      this.constantPoolCount = 1;
      this.constantPool = new ByteVector();
   }

   SymbolTable(ClassWriter var1, ClassReader var2) {
      this.classWriter = var1;
      this.sourceClassReader = var2;
      byte[] var10 = var2.classFileBuffer;
      int var3 = var2.getItem(1) - 1;
      int var4 = var2.header - var3;
      this.constantPoolCount = var2.getItemCount();
      ByteVector var9 = new ByteVector(var4);
      this.constantPool = var9;
      var9.putByteArray(var10, var3, var4);
      this.entries = new Entry[this.constantPoolCount * 2];
      char[] var12 = new char[var2.getMaxStringLength()];
      boolean var11 = false;

      byte var5;
      for(var3 = 1; var3 < this.constantPoolCount; var3 += var5) {
         int var6 = var2.getItem(var3);
         var5 = var10[var6 - 1];
         int var7;
         switch (var5) {
            case 1:
               this.addConstantUtf8(var3, var2.readUtf(var3, var12));
               break;
            case 2:
            case 13:
            case 14:
            default:
               throw new IllegalArgumentException();
            case 3:
            case 4:
               this.addConstantIntegerOrFloat(var3, var5, var2.readInt(var6));
               break;
            case 5:
            case 6:
               this.addConstantLongOrDouble(var3, var5, var2.readLong(var6));
               break;
            case 7:
            case 8:
            case 16:
            case 19:
            case 20:
               this.addConstantUtf8Reference(var3, var5, var2.readUTF8(var6, var12));
               break;
            case 9:
            case 10:
            case 11:
               var7 = var2.getItem(var2.readUnsignedShort(var6 + 2));
               this.addConstantMemberReference(var3, var5, var2.readClass(var6, var12), var2.readUTF8(var7, var12), var2.readUTF8(var7 + 2, var12));
               break;
            case 12:
               this.addConstantNameAndType(var3, var2.readUTF8(var6, var12), var2.readUTF8(var6 + 2, var12));
               break;
            case 15:
               var7 = var2.getItem(var2.readUnsignedShort(var6 + 1));
               int var8 = var2.getItem(var2.readUnsignedShort(var7 + 2));
               this.addConstantMethodHandle(var3, var2.readByte(var6), var2.readClass(var7, var12), var2.readUTF8(var8, var12), var2.readUTF8(var8 + 2, var12));
               break;
            case 17:
            case 18:
               var4 = var2.getItem(var2.readUnsignedShort(var6 + 2));
               this.addConstantDynamicOrInvokeDynamicReference(var5, var3, var2.readUTF8(var4, var12), var2.readUTF8(var4 + 2, var12), var2.readUnsignedShort(var6));
               var11 = true;
         }

         if (var5 != 5 && var5 != 6) {
            var5 = 1;
         } else {
            var5 = 2;
         }
      }

      if (var11) {
         this.copyBootstrapMethods(var2, var12);
      }

   }

   private void add(Entry var1) {
      ++this.entryCount;
      int var2 = var1.hashCode;
      Entry[] var3 = this.entries;
      var2 %= var3.length;
      var1.next = var3[var2];
      this.entries[var2] = var1;
   }

   private Symbol addBootstrapMethod(int var1, int var2, int var3) {
      byte[] var8 = this.bootstrapMethods.data;

      for(Entry var7 = this.get(var3); var7 != null; var7 = var7.next) {
         if (var7.tag == 64 && var7.hashCode == var3) {
            int var6 = (int)var7.data;
            boolean var5 = false;
            int var4 = 0;

            boolean var9;
            while(true) {
               if (var4 >= var2) {
                  var9 = true;
                  break;
               }

               if (var8[var1 + var4] != var8[var6 + var4]) {
                  var9 = var5;
                  break;
               }

               ++var4;
            }

            if (var9) {
               this.bootstrapMethods.length = var1;
               return var7;
            }
         }
      }

      var2 = this.bootstrapMethodCount++;
      return this.put(new Entry(var2, 64, (long)var1, var3));
   }

   private Symbol addConstantDynamicOrInvokeDynamicReference(int var1, String var2, String var3, int var4) {
      int var5 = hash(var1, var2, var3, var4);

      for(Entry var7 = this.get(var5); var7 != null; var7 = var7.next) {
         if (var7.tag == var1 && var7.hashCode == var5 && var7.data == (long)var4 && var7.name.equals(var2) && var7.value.equals(var3)) {
            return var7;
         }
      }

      this.constantPool.put122(var1, var4, this.addConstantNameAndType(var2, var3));
      int var6 = this.constantPoolCount++;
      return this.put(new Entry(var6, var1, (String)null, var2, var3, (long)var4, var5));
   }

   private void addConstantDynamicOrInvokeDynamicReference(int var1, int var2, String var3, String var4, int var5) {
      int var6 = hash(var1, var3, var4, var5);
      this.add(new Entry(var2, var1, (String)null, var3, var4, (long)var5, var6));
   }

   private Symbol addConstantIntegerOrFloat(int var1, int var2) {
      int var4 = hash(var1, var2);

      for(Entry var5 = this.get(var4); var5 != null; var5 = var5.next) {
         if (var5.tag == var1 && var5.hashCode == var4 && var5.data == (long)var2) {
            return var5;
         }
      }

      this.constantPool.putByte(var1).putInt(var2);
      int var3 = this.constantPoolCount++;
      return this.put(new Entry(var3, var1, (long)var2, var4));
   }

   private void addConstantIntegerOrFloat(int var1, int var2, int var3) {
      this.add(new Entry(var1, var2, (long)var3, hash(var2, var3)));
   }

   private Symbol addConstantLongOrDouble(int var1, long var2) {
      int var4 = hash(var1, var2);

      for(Entry var6 = this.get(var4); var6 != null; var6 = var6.next) {
         if (var6.tag == var1 && var6.hashCode == var4 && var6.data == var2) {
            return var6;
         }
      }

      int var5 = this.constantPoolCount;
      this.constantPool.putByte(var1).putLong(var2);
      this.constantPoolCount += 2;
      return this.put(new Entry(var5, var1, var2, var4));
   }

   private void addConstantLongOrDouble(int var1, int var2, long var3) {
      this.add(new Entry(var1, var2, var3, hash(var2, var3)));
   }

   private Entry addConstantMemberReference(int var1, String var2, String var3, String var4) {
      int var5 = hash(var1, var2, var3, var4);

      for(Entry var7 = this.get(var5); var7 != null; var7 = var7.next) {
         if (var7.tag == var1 && var7.hashCode == var5 && var7.owner.equals(var2) && var7.name.equals(var3) && var7.value.equals(var4)) {
            return var7;
         }
      }

      this.constantPool.put122(var1, this.addConstantClass(var2).index, this.addConstantNameAndType(var3, var4));
      int var6 = this.constantPoolCount++;
      return this.put(new Entry(var6, var1, var2, var3, var4, 0L, var5));
   }

   private void addConstantMemberReference(int var1, int var2, String var3, String var4, String var5) {
      this.add(new Entry(var1, var2, var3, var4, var5, 0L, hash(var2, var3, var4, var5)));
   }

   private void addConstantMethodHandle(int var1, int var2, String var3, String var4, String var5) {
      int var6 = hash(15, var3, var4, var5, var2);
      this.add(new Entry(var1, 15, var3, var4, var5, (long)var2, var6));
   }

   private void addConstantNameAndType(int var1, String var2, String var3) {
      this.add(new Entry(var1, 12, var2, var3, hash(12, var2, var3)));
   }

   private void addConstantUtf8(int var1, String var2) {
      this.add(new Entry(var1, 1, var2, hash(1, var2)));
   }

   private Symbol addConstantUtf8Reference(int var1, String var2) {
      int var3 = hash(var1, var2);

      for(Entry var5 = this.get(var3); var5 != null; var5 = var5.next) {
         if (var5.tag == var1 && var5.hashCode == var3 && var5.value.equals(var2)) {
            return var5;
         }
      }

      this.constantPool.put12(var1, this.addConstantUtf8(var2));
      int var4 = this.constantPoolCount++;
      return this.put(new Entry(var4, var1, var2, var3));
   }

   private void addConstantUtf8Reference(int var1, int var2, String var3) {
      this.add(new Entry(var1, var2, var3, hash(var2, var3)));
   }

   private int addTypeInternal(Entry var1) {
      if (this.typeTable == null) {
         this.typeTable = new Entry[16];
      }

      int var2 = this.typeCount;
      Entry[] var4 = this.typeTable;
      Entry[] var3;
      if (var2 == var4.length) {
         var3 = new Entry[var4.length * 2];
         System.arraycopy(var4, 0, var3, 0, var4.length);
         this.typeTable = var3;
      }

      var3 = this.typeTable;
      var2 = this.typeCount++;
      var3[var2] = var1;
      return this.put(var1).index;
   }

   private void copyBootstrapMethods(ClassReader var1, char[] var2) {
      byte[] var11 = var1.classFileBuffer;
      int var4 = var1.getFirstAttributeOffset();

      int var3;
      for(var3 = var1.readUnsignedShort(var4 - 2); var3 > 0; --var3) {
         if ("BootstrapMethods".equals(var1.readUTF8(var4, var2))) {
            this.bootstrapMethodCount = var1.readUnsignedShort(var4 + 6);
            break;
         }

         var4 += var1.readInt(var4 + 2) + 6;
      }

      if (this.bootstrapMethodCount > 0) {
         int var7 = var4 + 8;
         var3 = var1.readInt(var4 + 2) - 2;
         ByteVector var10 = new ByteVector(var3);
         this.bootstrapMethods = var10;
         var10.putByteArray(var11, var7, var3);
         var4 = 0;
         var3 = var7;

         while(true) {
            int var8 = var3;
            if (var4 >= this.bootstrapMethodCount) {
               break;
            }

            int var6 = var1.readUnsignedShort(var3);
            var3 += 2;
            int var5 = var1.readUnsignedShort(var3);
            var3 += 2;

            for(var6 = var1.readConst(var6, var2).hashCode(); var5 > 0; --var5) {
               int var9 = var1.readUnsignedShort(var3);
               var3 += 2;
               var6 ^= var1.readConst(var9, var2).hashCode();
            }

            this.add(new Entry(var4, 64, (long)(var8 - var7), var6 & Integer.MAX_VALUE));
            ++var4;
         }
      }

   }

   private Entry get(int var1) {
      Entry[] var2 = this.entries;
      return var2[var1 % var2.length];
   }

   private static int hash(int var0, int var1) {
      return var0 + var1 & Integer.MAX_VALUE;
   }

   private static int hash(int var0, long var1) {
      return var0 + (int)var1 + (int)(var1 >>> 32) & Integer.MAX_VALUE;
   }

   private static int hash(int var0, String var1) {
      return var0 + var1.hashCode() & Integer.MAX_VALUE;
   }

   private static int hash(int var0, String var1, int var2) {
      return var0 + var1.hashCode() + var2 & Integer.MAX_VALUE;
   }

   private static int hash(int var0, String var1, String var2) {
      return var0 + var1.hashCode() * var2.hashCode() & Integer.MAX_VALUE;
   }

   private static int hash(int var0, String var1, String var2, int var3) {
      return var0 + var1.hashCode() * var2.hashCode() * (var3 + 1) & Integer.MAX_VALUE;
   }

   private static int hash(int var0, String var1, String var2, String var3) {
      return var0 + var1.hashCode() * var2.hashCode() * var3.hashCode() & Integer.MAX_VALUE;
   }

   private static int hash(int var0, String var1, String var2, String var3, int var4) {
      return var0 + var1.hashCode() * var2.hashCode() * var3.hashCode() * var4 & Integer.MAX_VALUE;
   }

   private Entry put(Entry var1) {
      int var2 = this.entryCount;
      Entry[] var5 = this.entries;
      if (var2 > var5.length * 3 / 4) {
         var2 = var5.length;
         int var3 = var2 * 2 + 1;
         Entry[] var7 = new Entry[var3];
         --var2;

         while(var2 >= 0) {
            Entry var6;
            for(Entry var8 = this.entries[var2]; var8 != null; var8 = var6) {
               int var4 = var8.hashCode % var3;
               var6 = var8.next;
               var8.next = var7[var4];
               var7[var4] = var8;
            }

            --var2;
         }

         this.entries = var7;
      }

      ++this.entryCount;
      var2 = var1.hashCode;
      var5 = this.entries;
      var2 %= var5.length;
      var1.next = var5[var2];
      this.entries[var2] = var1;
      return var1;
   }

   Symbol addBootstrapMethod(Handle var1, Object... var2) {
      ByteVector var10 = this.bootstrapMethods;
      ByteVector var9 = var10;
      if (var10 == null) {
         var9 = new ByteVector();
         this.bootstrapMethods = var9;
      }

      int var4 = var2.length;
      int[] var11 = new int[var4];
      byte var5 = 0;

      int var3;
      for(var3 = 0; var3 < var4; ++var3) {
         var11[var3] = this.addConstant(var2[var3]).index;
      }

      int var6 = var9.length;
      var9.putShort(this.addConstantMethodHandle(var1.getTag(), var1.getOwner(), var1.getName(), var1.getDesc(), var1.isInterface()).index);
      var9.putShort(var4);

      for(var3 = 0; var3 < var4; ++var3) {
         var9.putShort(var11[var3]);
      }

      int var7 = var9.length;
      var4 = var1.hashCode();
      int var8 = var2.length;

      for(var3 = var5; var3 < var8; ++var3) {
         var4 ^= var2[var3].hashCode();
      }

      return this.addBootstrapMethod(var6, var7 - var6, var4 & Integer.MAX_VALUE);
   }

   Symbol addConstant(Object var1) {
      if (var1 instanceof Integer) {
         return this.addConstantInteger((Integer)var1);
      } else if (var1 instanceof Byte) {
         return this.addConstantInteger(((Byte)var1).intValue());
      } else if (var1 instanceof Character) {
         return this.addConstantInteger((Character)var1);
      } else if (var1 instanceof Short) {
         return this.addConstantInteger(((Short)var1).intValue());
      } else if (var1 instanceof Boolean) {
         return this.addConstantInteger((Boolean)var1);
      } else if (var1 instanceof Float) {
         return this.addConstantFloat((Float)var1);
      } else if (var1 instanceof Long) {
         return this.addConstantLong((Long)var1);
      } else if (var1 instanceof Double) {
         return this.addConstantDouble((Double)var1);
      } else if (var1 instanceof String) {
         return this.addConstantString((String)var1);
      } else if (var1 instanceof Type) {
         Type var6 = (Type)var1;
         int var2 = var6.getSort();
         if (var2 == 10) {
            return this.addConstantClass(var6.getInternalName());
         } else {
            return var2 == 11 ? this.addConstantMethodType(var6.getDescriptor()) : this.addConstantClass(var6.getDescriptor());
         }
      } else if (var1 instanceof Handle) {
         Handle var5 = (Handle)var1;
         return this.addConstantMethodHandle(var5.getTag(), var5.getOwner(), var5.getName(), var5.getDesc(), var5.isInterface());
      } else if (var1 instanceof ConstantDynamic) {
         ConstantDynamic var4 = (ConstantDynamic)var1;
         return this.addConstantDynamic(var4.getName(), var4.getDescriptor(), var4.getBootstrapMethod(), var4.getBootstrapMethodArgumentsUnsafe());
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("value ");
         var3.append(var1);
         throw new IllegalArgumentException(var3.toString());
      }
   }

   Symbol addConstantClass(String var1) {
      return this.addConstantUtf8Reference(7, var1);
   }

   Symbol addConstantDouble(double var1) {
      return this.addConstantLongOrDouble(6, Double.doubleToRawLongBits(var1));
   }

   Symbol addConstantDynamic(String var1, String var2, Handle var3, Object... var4) {
      return this.addConstantDynamicOrInvokeDynamicReference(17, var1, var2, this.addBootstrapMethod(var3, var4).index);
   }

   Symbol addConstantFieldref(String var1, String var2, String var3) {
      return this.addConstantMemberReference(9, var1, var2, var3);
   }

   Symbol addConstantFloat(float var1) {
      return this.addConstantIntegerOrFloat(4, Float.floatToRawIntBits(var1));
   }

   Symbol addConstantInteger(int var1) {
      return this.addConstantIntegerOrFloat(3, var1);
   }

   Symbol addConstantInvokeDynamic(String var1, String var2, Handle var3, Object... var4) {
      return this.addConstantDynamicOrInvokeDynamicReference(18, var1, var2, this.addBootstrapMethod(var3, var4).index);
   }

   Symbol addConstantLong(long var1) {
      return this.addConstantLongOrDouble(5, var1);
   }

   Symbol addConstantMethodHandle(int var1, String var2, String var3, String var4, boolean var5) {
      int var6 = hash(15, var2, var3, var4, var1);

      for(Entry var8 = this.get(var6); var8 != null; var8 = var8.next) {
         if (var8.tag == 15 && var8.hashCode == var6 && var8.data == (long)var1 && var8.owner.equals(var2) && var8.name.equals(var3) && var8.value.equals(var4)) {
            return var8;
         }
      }

      if (var1 <= 4) {
         this.constantPool.put112(15, var1, this.addConstantFieldref(var2, var3, var4).index);
      } else {
         this.constantPool.put112(15, var1, this.addConstantMethodref(var2, var3, var4, var5).index);
      }

      int var7 = this.constantPoolCount++;
      return this.put(new Entry(var7, 15, var2, var3, var4, (long)var1, var6));
   }

   Symbol addConstantMethodType(String var1) {
      return this.addConstantUtf8Reference(16, var1);
   }

   Symbol addConstantMethodref(String var1, String var2, String var3, boolean var4) {
      byte var5;
      if (var4) {
         var5 = 11;
      } else {
         var5 = 10;
      }

      return this.addConstantMemberReference(var5, var1, var2, var3);
   }

   Symbol addConstantModule(String var1) {
      return this.addConstantUtf8Reference(19, var1);
   }

   int addConstantNameAndType(String var1, String var2) {
      int var4 = hash(12, var1, var2);

      for(Entry var5 = this.get(var4); var5 != null; var5 = var5.next) {
         if (var5.tag == 12 && var5.hashCode == var4 && var5.name.equals(var1) && var5.value.equals(var2)) {
            return var5.index;
         }
      }

      this.constantPool.put122(12, this.addConstantUtf8(var1), this.addConstantUtf8(var2));
      int var3 = this.constantPoolCount++;
      return this.put(new Entry(var3, 12, var1, var2, var4)).index;
   }

   Symbol addConstantPackage(String var1) {
      return this.addConstantUtf8Reference(20, var1);
   }

   Symbol addConstantString(String var1) {
      return this.addConstantUtf8Reference(8, var1);
   }

   int addConstantUtf8(String var1) {
      int var2 = hash(1, var1);

      for(Entry var4 = this.get(var2); var4 != null; var4 = var4.next) {
         if (var4.tag == 1 && var4.hashCode == var2 && var4.value.equals(var1)) {
            return var4.index;
         }
      }

      this.constantPool.putByte(1).putUTF8(var1);
      int var3 = this.constantPoolCount++;
      return this.put(new Entry(var3, 1, var1, var2)).index;
   }

   int addMergedType(int var1, int var2) {
      long var4;
      long var6;
      if (var1 < var2) {
         var4 = (long)var1;
         var6 = (long)var2;
      } else {
         var4 = (long)var2;
         var6 = (long)var1;
      }

      var4 |= var6 << 32;
      int var3 = hash(130, var1 + var2);

      for(Entry var8 = this.get(var3); var8 != null; var8 = var8.next) {
         if (var8.tag == 130 && var8.hashCode == var3 && var8.data == var4) {
            return var8.info;
         }
      }

      String var9 = this.typeTable[var1].value;
      String var10 = this.typeTable[var2].value;
      var1 = this.addType(this.classWriter.getCommonSuperClass(var9, var10));
      this.put(new Entry(this.typeCount, 130, var4, var3)).info = var1;
      return var1;
   }

   int addType(String var1) {
      int var2 = hash(128, var1);

      for(Entry var3 = this.get(var2); var3 != null; var3 = var3.next) {
         if (var3.tag == 128 && var3.hashCode == var2 && var3.value.equals(var1)) {
            return var3.index;
         }
      }

      return this.addTypeInternal(new Entry(this.typeCount, 128, var1, var2));
   }

   int addUninitializedType(String var1, int var2) {
      int var3 = hash(129, var1, var2);

      for(Entry var4 = this.get(var3); var4 != null; var4 = var4.next) {
         if (var4.tag == 129 && var4.hashCode == var3 && var4.data == (long)var2 && var4.value.equals(var1)) {
            return var4.index;
         }
      }

      return this.addTypeInternal(new Entry(this.typeCount, 129, var1, (long)var2, var3));
   }

   int computeBootstrapMethodsSize() {
      if (this.bootstrapMethods != null) {
         this.addConstantUtf8("BootstrapMethods");
         return this.bootstrapMethods.length + 8;
      } else {
         return 0;
      }
   }

   String getClassName() {
      return this.className;
   }

   int getConstantPoolCount() {
      return this.constantPoolCount;
   }

   int getConstantPoolLength() {
      return this.constantPool.length;
   }

   int getMajorVersion() {
      return this.majorVersion;
   }

   ClassReader getSource() {
      return this.sourceClassReader;
   }

   Symbol getType(int var1) {
      return this.typeTable[var1];
   }

   void putBootstrapMethods(ByteVector var1) {
      if (this.bootstrapMethods != null) {
         var1.putShort(this.addConstantUtf8("BootstrapMethods")).putInt(this.bootstrapMethods.length + 2).putShort(this.bootstrapMethodCount).putByteArray(this.bootstrapMethods.data, 0, this.bootstrapMethods.length);
      }

   }

   void putConstantPool(ByteVector var1) {
      var1.putShort(this.constantPoolCount).putByteArray(this.constantPool.data, 0, this.constantPool.length);
   }

   int setMajorVersionAndClassName(int var1, String var2) {
      this.majorVersion = var1;
      this.className = var2;
      return this.addConstantClass(var2).index;
   }

   private static class Entry extends Symbol {
      final int hashCode;
      Entry next;

      Entry(int var1, int var2, long var3, int var5) {
         super(var1, var2, (String)null, (String)null, (String)null, var3);
         this.hashCode = var5;
      }

      Entry(int var1, int var2, String var3, int var4) {
         super(var1, var2, (String)null, (String)null, var3, 0L);
         this.hashCode = var4;
      }

      Entry(int var1, int var2, String var3, long var4, int var6) {
         super(var1, var2, (String)null, (String)null, var3, var4);
         this.hashCode = var6;
      }

      Entry(int var1, int var2, String var3, String var4, int var5) {
         super(var1, var2, (String)null, var3, var4, 0L);
         this.hashCode = var5;
      }

      Entry(int var1, int var2, String var3, String var4, String var5, long var6, int var8) {
         super(var1, var2, var3, var4, var5, var6);
         this.hashCode = var8;
      }
   }
}
