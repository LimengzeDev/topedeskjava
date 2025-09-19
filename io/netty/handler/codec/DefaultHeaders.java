package io.netty.handler.codec;

import io.netty.util.HashingStrategy;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.ObjectUtil;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

public class DefaultHeaders<K, V, T extends Headers<K, V, T>> implements Headers<K, V, T> {
   static final int HASH_CODE_SEED = -1028477387;
   private final HeaderEntry<K, V>[] entries;
   private final byte hashMask;
   private final HashingStrategy<K> hashingStrategy;
   protected final HeaderEntry<K, V> head;
   private final NameValidator<K> nameValidator;
   int size;
   private final ValueConverter<V> valueConverter;

   public DefaultHeaders(ValueConverter<V> var1) {
      this(HashingStrategy.JAVA_HASHER, var1);
   }

   public DefaultHeaders(ValueConverter<V> var1, NameValidator<K> var2) {
      this(HashingStrategy.JAVA_HASHER, var1, var2);
   }

   public DefaultHeaders(HashingStrategy<K> var1, ValueConverter<V> var2) {
      this(var1, var2, DefaultHeaders.NameValidator.NOT_NULL);
   }

   public DefaultHeaders(HashingStrategy<K> var1, ValueConverter<V> var2, NameValidator<K> var3) {
      this(var1, var2, var3, 16);
   }

   public DefaultHeaders(HashingStrategy<K> var1, ValueConverter<V> var2, NameValidator<K> var3, int var4) {
      this.valueConverter = (ValueConverter)ObjectUtil.checkNotNull(var2, "valueConverter");
      this.nameValidator = (NameValidator)ObjectUtil.checkNotNull(var3, "nameValidator");
      this.hashingStrategy = (HashingStrategy)ObjectUtil.checkNotNull(var1, "nameHashingStrategy");
      HeaderEntry[] var5 = new HeaderEntry[MathUtil.findNextPositivePowerOfTwo(Math.max(2, Math.min(var4, 128)))];
      this.entries = var5;
      this.hashMask = (byte)(var5.length - 1);
      this.head = new HeaderEntry();
   }

   private void add0(int var1, int var2, K var3, V var4) {
      HeaderEntry[] var5 = this.entries;
      var5[var2] = this.newHeaderEntry(var1, var3, var4, var5[var2]);
      ++this.size;
   }

   private int index(int var1) {
      return var1 & this.hashMask;
   }

   private V remove0(int var1, int var2, K var3) {
      HeaderEntry var6 = this.entries[var2];
      Object var4 = null;
      if (var6 == null) {
         return null;
      } else {
         for(HeaderEntry var5 = var6.next; var5 != null; var5 = var6.next) {
            if (var5.hash == var1 && this.hashingStrategy.equals(var3, var5.key)) {
               var4 = var5.value;
               var6.next = var5.next;
               var5.remove();
               --this.size;
            } else {
               var6 = var5;
            }
         }

         var6 = this.entries[var2];
         Object var7 = var4;
         if (var6.hash == var1) {
            var7 = var4;
            if (this.hashingStrategy.equals(var3, var6.key)) {
               var3 = var4;
               if (var4 == null) {
                  var3 = var6.value;
               }

               this.entries[var2] = var6.next;
               var6.remove();
               --this.size;
               var7 = var3;
            }
         }

         return var7;
      }
   }

   private T thisT() {
      return this;
   }

   public T add(Headers<? extends K, ? extends V, ?> var1) {
      if (var1 != this) {
         this.addImpl(var1);
         return this.thisT();
      } else {
         throw new IllegalArgumentException("can't add to itself.");
      }
   }

   public T add(K var1, Iterable<? extends V> var2) {
      this.nameValidator.validateName(var1);
      int var3 = this.hashingStrategy.hashCode(var1);
      int var4 = this.index(var3);
      Iterator var5 = var2.iterator();

      while(var5.hasNext()) {
         this.add0(var3, var4, var1, var5.next());
      }

      return this.thisT();
   }

   public T add(K var1, V var2) {
      this.nameValidator.validateName(var1);
      ObjectUtil.checkNotNull(var2, "value");
      int var3 = this.hashingStrategy.hashCode(var1);
      this.add0(var3, this.index(var3), var1, var2);
      return this.thisT();
   }

   public T add(K var1, V... var2) {
      this.nameValidator.validateName(var1);
      int var6 = this.hashingStrategy.hashCode(var1);
      int var4 = this.index(var6);
      int var5 = var2.length;

      for(int var3 = 0; var3 < var5; ++var3) {
         this.add0(var6, var4, var1, var2[var3]);
      }

      return this.thisT();
   }

   public T addBoolean(K var1, boolean var2) {
      return this.add(var1, this.valueConverter.convertBoolean(var2));
   }

   public T addByte(K var1, byte var2) {
      return this.add(var1, this.valueConverter.convertByte(var2));
   }

   public T addChar(K var1, char var2) {
      return this.add(var1, this.valueConverter.convertChar(var2));
   }

   public T addDouble(K var1, double var2) {
      return this.add(var1, this.valueConverter.convertDouble(var2));
   }

   public T addFloat(K var1, float var2) {
      return this.add(var1, this.valueConverter.convertFloat(var2));
   }

   protected void addImpl(Headers<? extends K, ? extends V, ?> var1) {
      if (var1 instanceof DefaultHeaders) {
         DefaultHeaders var3 = (DefaultHeaders)var1;
         HeaderEntry var2 = var3.head.after;
         HeaderEntry var4 = var2;
         if (var3.hashingStrategy == this.hashingStrategy) {
            var4 = var2;
            if (var3.nameValidator == this.nameValidator) {
               while(var2 != var3.head) {
                  this.add0(var2.hash, this.index(var2.hash), var2.key, var2.value);
                  var2 = var2.after;
               }

               return;
            }
         }

         while(var4 != var3.head) {
            this.add(var4.key, var4.value);
            var4 = var4.after;
         }
      } else {
         Iterator var5 = var1.iterator();

         while(var5.hasNext()) {
            Map.Entry var6 = (Map.Entry)var5.next();
            this.add(var6.getKey(), var6.getValue());
         }
      }

   }

   public T addInt(K var1, int var2) {
      return this.add(var1, this.valueConverter.convertInt(var2));
   }

   public T addLong(K var1, long var2) {
      return this.add(var1, this.valueConverter.convertLong(var2));
   }

   public T addObject(K var1, Iterable<?> var2) {
      Iterator var3 = var2.iterator();

      while(var3.hasNext()) {
         this.addObject(var1, var3.next());
      }

      return this.thisT();
   }

   public T addObject(K var1, Object var2) {
      return this.add(var1, this.valueConverter.convertObject(ObjectUtil.checkNotNull(var2, "value")));
   }

   public T addObject(K var1, Object... var2) {
      int var4 = var2.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         this.addObject(var1, var2[var3]);
      }

      return this.thisT();
   }

   public T addShort(K var1, short var2) {
      return this.add(var1, this.valueConverter.convertShort(var2));
   }

   public T addTimeMillis(K var1, long var2) {
      return this.add(var1, this.valueConverter.convertTimeMillis(var2));
   }

   public T clear() {
      Arrays.fill(this.entries, (Object)null);
      HeaderEntry var1 = this.head;
      var1.after = var1;
      var1.before = var1;
      this.size = 0;
      return this.thisT();
   }

   public boolean contains(K var1) {
      boolean var2;
      if (this.get(var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean contains(K var1, V var2) {
      return this.contains(var1, var2, HashingStrategy.JAVA_HASHER);
   }

   public final boolean contains(K var1, V var2, HashingStrategy<? super V> var3) {
      ObjectUtil.checkNotNull(var1, "name");
      int var4 = this.hashingStrategy.hashCode(var1);
      int var5 = this.index(var4);

      for(HeaderEntry var6 = this.entries[var5]; var6 != null; var6 = var6.next) {
         if (var6.hash == var4 && this.hashingStrategy.equals(var1, var6.key) && var3.equals(var2, var6.value)) {
            return true;
         }
      }

      return false;
   }

   public boolean containsBoolean(K var1, boolean var2) {
      return this.contains(var1, this.valueConverter.convertBoolean(var2));
   }

   public boolean containsByte(K var1, byte var2) {
      return this.contains(var1, this.valueConverter.convertByte(var2));
   }

   public boolean containsChar(K var1, char var2) {
      return this.contains(var1, this.valueConverter.convertChar(var2));
   }

   public boolean containsDouble(K var1, double var2) {
      return this.contains(var1, this.valueConverter.convertDouble(var2));
   }

   public boolean containsFloat(K var1, float var2) {
      return this.contains(var1, this.valueConverter.convertFloat(var2));
   }

   public boolean containsInt(K var1, int var2) {
      return this.contains(var1, this.valueConverter.convertInt(var2));
   }

   public boolean containsLong(K var1, long var2) {
      return this.contains(var1, this.valueConverter.convertLong(var2));
   }

   public boolean containsObject(K var1, Object var2) {
      return this.contains(var1, this.valueConverter.convertObject(ObjectUtil.checkNotNull(var2, "value")));
   }

   public boolean containsShort(K var1, short var2) {
      return this.contains(var1, this.valueConverter.convertShort(var2));
   }

   public boolean containsTimeMillis(K var1, long var2) {
      return this.contains(var1, this.valueConverter.convertTimeMillis(var2));
   }

   public DefaultHeaders<K, V, T> copy() {
      DefaultHeaders var1 = new DefaultHeaders(this.hashingStrategy, this.valueConverter, this.nameValidator, this.entries.length);
      var1.addImpl(this);
      return var1;
   }

   public final boolean equals(Headers<K, V, ?> var1, HashingStrategy<V> var2) {
      if (var1.size() != this.size()) {
         return false;
      } else if (this == var1) {
         return true;
      } else {
         Iterator var4 = this.names().iterator();

         while(var4.hasNext()) {
            Object var6 = var4.next();
            List var5 = var1.getAll(var6);
            List var7 = this.getAll(var6);
            if (var5.size() != var7.size()) {
               return false;
            }

            for(int var3 = 0; var3 < var5.size(); ++var3) {
               if (!var2.equals(var5.get(var3), var7.get(var3))) {
                  return false;
               }
            }
         }

         return true;
      }
   }

   public boolean equals(Object var1) {
      return !(var1 instanceof Headers) ? false : this.equals((Headers)var1, HashingStrategy.JAVA_HASHER);
   }

   public V get(K var1) {
      ObjectUtil.checkNotNull(var1, "name");
      int var3 = this.hashingStrategy.hashCode(var1);
      int var2 = this.index(var3);
      HeaderEntry var5 = this.entries[var2];

      Object var4;
      Object var6;
      for(var6 = null; var5 != null; var6 = var4) {
         var4 = var6;
         if (var5.hash == var3) {
            var4 = var6;
            if (this.hashingStrategy.equals(var1, var5.key)) {
               var4 = var5.value;
            }
         }

         var5 = var5.next;
      }

      return var6;
   }

   public V get(K var1, V var2) {
      var1 = this.get(var1);
      return var1 == null ? var2 : var1;
   }

   public List<V> getAll(K var1) {
      ObjectUtil.checkNotNull(var1, "name");
      LinkedList var5 = new LinkedList();
      int var3 = this.hashingStrategy.hashCode(var1);
      int var2 = this.index(var3);

      for(HeaderEntry var4 = this.entries[var2]; var4 != null; var4 = var4.next) {
         if (var4.hash == var3 && this.hashingStrategy.equals(var1, var4.key)) {
            var5.addFirst(var4.getValue());
         }
      }

      return var5;
   }

   public List<V> getAllAndRemove(K var1) {
      List var2 = this.getAll(var1);
      this.remove(var1);
      return var2;
   }

   public V getAndRemove(K var1) {
      int var2 = this.hashingStrategy.hashCode(var1);
      return this.remove0(var2, this.index(var2), ObjectUtil.checkNotNull(var1, "name"));
   }

   public V getAndRemove(K var1, V var2) {
      var1 = this.getAndRemove(var1);
      return var1 == null ? var2 : var1;
   }

   public Boolean getBoolean(K var1) {
      Object var3 = this.get(var1);
      Object var2 = null;
      Boolean var5 = (Boolean)var2;
      if (var3 != null) {
         try {
            var5 = this.valueConverter.convertToBoolean(var3);
         } catch (RuntimeException var4) {
            var5 = (Boolean)var2;
         }
      }

      return var5;
   }

   public boolean getBoolean(K var1, boolean var2) {
      Boolean var3 = this.getBoolean(var1);
      if (var3 != null) {
         var2 = var3;
      }

      return var2;
   }

   public Boolean getBooleanAndRemove(K var1) {
      Object var3 = this.getAndRemove(var1);
      Object var2 = null;
      Boolean var5 = (Boolean)var2;
      if (var3 != null) {
         try {
            var5 = this.valueConverter.convertToBoolean(var3);
         } catch (RuntimeException var4) {
            var5 = (Boolean)var2;
         }
      }

      return var5;
   }

   public boolean getBooleanAndRemove(K var1, boolean var2) {
      Boolean var3 = this.getBooleanAndRemove(var1);
      if (var3 != null) {
         var2 = var3;
      }

      return var2;
   }

   public byte getByte(K var1, byte var2) {
      Byte var3 = this.getByte(var1);
      if (var3 != null) {
         var2 = var3;
      }

      return var2;
   }

   public Byte getByte(K var1) {
      Object var3 = this.get(var1);
      Object var2 = null;
      Byte var5 = (Byte)var2;
      if (var3 != null) {
         try {
            var5 = this.valueConverter.convertToByte(var3);
         } catch (RuntimeException var4) {
            var5 = (Byte)var2;
         }
      }

      return var5;
   }

   public byte getByteAndRemove(K var1, byte var2) {
      Byte var3 = this.getByteAndRemove(var1);
      if (var3 != null) {
         var2 = var3;
      }

      return var2;
   }

   public Byte getByteAndRemove(K var1) {
      Object var3 = this.getAndRemove(var1);
      Object var2 = null;
      Byte var5 = (Byte)var2;
      if (var3 != null) {
         try {
            var5 = this.valueConverter.convertToByte(var3);
         } catch (RuntimeException var4) {
            var5 = (Byte)var2;
         }
      }

      return var5;
   }

   public char getChar(K var1, char var2) {
      Character var3 = this.getChar(var1);
      if (var3 != null) {
         var2 = var3;
      }

      return var2;
   }

   public Character getChar(K var1) {
      Object var3 = this.get(var1);
      Object var2 = null;
      Character var5 = (Character)var2;
      if (var3 != null) {
         try {
            var5 = this.valueConverter.convertToChar(var3);
         } catch (RuntimeException var4) {
            var5 = (Character)var2;
         }
      }

      return var5;
   }

   public char getCharAndRemove(K var1, char var2) {
      Character var3 = this.getCharAndRemove(var1);
      if (var3 != null) {
         var2 = var3;
      }

      return var2;
   }

   public Character getCharAndRemove(K var1) {
      Object var3 = this.getAndRemove(var1);
      Object var2 = null;
      Character var5 = (Character)var2;
      if (var3 != null) {
         try {
            var5 = this.valueConverter.convertToChar(var3);
         } catch (RuntimeException var4) {
            var5 = (Character)var2;
         }
      }

      return var5;
   }

   public double getDouble(K var1, double var2) {
      Double var4 = this.getDouble(var1);
      if (var4 != null) {
         var2 = var4;
      }

      return var2;
   }

   public Double getDouble(K var1) {
      Object var3 = this.get(var1);
      Object var2 = null;
      Double var5 = (Double)var2;
      if (var3 != null) {
         try {
            var5 = this.valueConverter.convertToDouble(var3);
         } catch (RuntimeException var4) {
            var5 = (Double)var2;
         }
      }

      return var5;
   }

   public double getDoubleAndRemove(K var1, double var2) {
      Double var4 = this.getDoubleAndRemove(var1);
      if (var4 != null) {
         var2 = var4;
      }

      return var2;
   }

   public Double getDoubleAndRemove(K var1) {
      Object var3 = this.getAndRemove(var1);
      Object var2 = null;
      Double var5 = (Double)var2;
      if (var3 != null) {
         try {
            var5 = this.valueConverter.convertToDouble(var3);
         } catch (RuntimeException var4) {
            var5 = (Double)var2;
         }
      }

      return var5;
   }

   public float getFloat(K var1, float var2) {
      Float var3 = this.getFloat(var1);
      if (var3 != null) {
         var2 = var3;
      }

      return var2;
   }

   public Float getFloat(K var1) {
      Object var3 = this.get(var1);
      Object var2 = null;
      Float var5 = (Float)var2;
      if (var3 != null) {
         try {
            var5 = this.valueConverter.convertToFloat(var3);
         } catch (RuntimeException var4) {
            var5 = (Float)var2;
         }
      }

      return var5;
   }

   public float getFloatAndRemove(K var1, float var2) {
      Float var3 = this.getFloatAndRemove(var1);
      if (var3 != null) {
         var2 = var3;
      }

      return var2;
   }

   public Float getFloatAndRemove(K var1) {
      Object var3 = this.getAndRemove(var1);
      Object var2 = null;
      Float var5 = (Float)var2;
      if (var3 != null) {
         try {
            var5 = this.valueConverter.convertToFloat(var3);
         } catch (RuntimeException var4) {
            var5 = (Float)var2;
         }
      }

      return var5;
   }

   public int getInt(K var1, int var2) {
      Integer var3 = this.getInt(var1);
      if (var3 != null) {
         var2 = var3;
      }

      return var2;
   }

   public Integer getInt(K var1) {
      Object var3 = this.get(var1);
      Object var2 = null;
      Integer var5 = (Integer)var2;
      if (var3 != null) {
         try {
            var5 = this.valueConverter.convertToInt(var3);
         } catch (RuntimeException var4) {
            var5 = (Integer)var2;
         }
      }

      return var5;
   }

   public int getIntAndRemove(K var1, int var2) {
      Integer var3 = this.getIntAndRemove(var1);
      if (var3 != null) {
         var2 = var3;
      }

      return var2;
   }

   public Integer getIntAndRemove(K var1) {
      Object var3 = this.getAndRemove(var1);
      Object var2 = null;
      Integer var5 = (Integer)var2;
      if (var3 != null) {
         try {
            var5 = this.valueConverter.convertToInt(var3);
         } catch (RuntimeException var4) {
            var5 = (Integer)var2;
         }
      }

      return var5;
   }

   public long getLong(K var1, long var2) {
      Long var4 = this.getLong(var1);
      if (var4 != null) {
         var2 = var4;
      }

      return var2;
   }

   public Long getLong(K var1) {
      Object var3 = this.get(var1);
      Object var2 = null;
      Long var5 = (Long)var2;
      if (var3 != null) {
         try {
            var5 = this.valueConverter.convertToLong(var3);
         } catch (RuntimeException var4) {
            var5 = (Long)var2;
         }
      }

      return var5;
   }

   public long getLongAndRemove(K var1, long var2) {
      Long var4 = this.getLongAndRemove(var1);
      if (var4 != null) {
         var2 = var4;
      }

      return var2;
   }

   public Long getLongAndRemove(K var1) {
      Object var3 = this.getAndRemove(var1);
      Object var2 = null;
      Long var5 = (Long)var2;
      if (var3 != null) {
         try {
            var5 = this.valueConverter.convertToLong(var3);
         } catch (RuntimeException var4) {
            var5 = (Long)var2;
         }
      }

      return var5;
   }

   public Short getShort(K var1) {
      Object var3 = this.get(var1);
      Object var2 = null;
      Short var5 = (Short)var2;
      if (var3 != null) {
         try {
            var5 = this.valueConverter.convertToShort(var3);
         } catch (RuntimeException var4) {
            var5 = (Short)var2;
         }
      }

      return var5;
   }

   public short getShort(K var1, short var2) {
      Short var3 = this.getShort(var1);
      if (var3 != null) {
         var2 = var3;
      }

      return var2;
   }

   public Short getShortAndRemove(K var1) {
      Object var3 = this.getAndRemove(var1);
      Object var2 = null;
      Short var5 = (Short)var2;
      if (var3 != null) {
         try {
            var5 = this.valueConverter.convertToShort(var3);
         } catch (RuntimeException var4) {
            var5 = (Short)var2;
         }
      }

      return var5;
   }

   public short getShortAndRemove(K var1, short var2) {
      Short var3 = this.getShortAndRemove(var1);
      if (var3 != null) {
         var2 = var3;
      }

      return var2;
   }

   public long getTimeMillis(K var1, long var2) {
      Long var4 = this.getTimeMillis(var1);
      if (var4 != null) {
         var2 = var4;
      }

      return var2;
   }

   public Long getTimeMillis(K var1) {
      Object var3 = this.get(var1);
      Object var2 = null;
      Long var5 = (Long)var2;
      if (var3 != null) {
         try {
            var5 = this.valueConverter.convertToTimeMillis(var3);
         } catch (RuntimeException var4) {
            var5 = (Long)var2;
         }
      }

      return var5;
   }

   public long getTimeMillisAndRemove(K var1, long var2) {
      Long var4 = this.getTimeMillisAndRemove(var1);
      if (var4 != null) {
         var2 = var4;
      }

      return var2;
   }

   public Long getTimeMillisAndRemove(K var1) {
      Object var3 = this.getAndRemove(var1);
      Object var2 = null;
      Long var5 = (Long)var2;
      if (var3 != null) {
         try {
            var5 = this.valueConverter.convertToTimeMillis(var3);
         } catch (RuntimeException var4) {
            var5 = (Long)var2;
         }
      }

      return var5;
   }

   public int hashCode() {
      return this.hashCode(HashingStrategy.JAVA_HASHER);
   }

   public final int hashCode(HashingStrategy<V> var1) {
      Iterator var5 = this.names().iterator();
      int var4 = -1028477387;

      while(var5.hasNext()) {
         Object var6 = var5.next();
         int var2 = var4 * 31 + this.hashingStrategy.hashCode(var6);
         List var7 = this.getAll(var6);
         int var3 = 0;

         while(true) {
            var4 = var2;
            if (var3 >= var7.size()) {
               break;
            }

            var2 = var2 * 31 + var1.hashCode(var7.get(var3));
            ++var3;
         }
      }

      return var4;
   }

   public boolean isEmpty() {
      HeaderEntry var2 = this.head;
      boolean var1;
      if (var2 == var2.after) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public Iterator<Map.Entry<K, V>> iterator() {
      return new HeaderIterator(this);
   }

   public Set<K> names() {
      if (this.isEmpty()) {
         return Collections.emptySet();
      } else {
         LinkedHashSet var2 = new LinkedHashSet(this.size());

         for(HeaderEntry var1 = this.head.after; var1 != this.head; var1 = var1.after) {
            var2.add(var1.getKey());
         }

         return var2;
      }
   }

   protected HeaderEntry<K, V> newHeaderEntry(int var1, K var2, V var3, HeaderEntry<K, V> var4) {
      return new HeaderEntry(var1, var2, var3, var4, this.head);
   }

   public boolean remove(K var1) {
      boolean var2;
      if (this.getAndRemove(var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public T set(Headers<? extends K, ? extends V, ?> var1) {
      if (var1 != this) {
         this.clear();
         this.addImpl(var1);
      }

      return this.thisT();
   }

   public T set(K var1, Iterable<? extends V> var2) {
      this.nameValidator.validateName(var1);
      ObjectUtil.checkNotNull(var2, "values");
      int var3 = this.hashingStrategy.hashCode(var1);
      int var4 = this.index(var3);
      this.remove0(var3, var4, var1);
      Iterator var6 = var2.iterator();

      while(var6.hasNext()) {
         Object var5 = var6.next();
         if (var5 == null) {
            break;
         }

         this.add0(var3, var4, var1, var5);
      }

      return this.thisT();
   }

   public T set(K var1, V var2) {
      this.nameValidator.validateName(var1);
      ObjectUtil.checkNotNull(var2, "value");
      int var3 = this.hashingStrategy.hashCode(var1);
      int var4 = this.index(var3);
      this.remove0(var3, var4, var1);
      this.add0(var3, var4, var1, var2);
      return this.thisT();
   }

   public T set(K var1, V... var2) {
      this.nameValidator.validateName(var1);
      ObjectUtil.checkNotNull(var2, "values");
      int var5 = this.hashingStrategy.hashCode(var1);
      int var4 = this.index(var5);
      this.remove0(var5, var4, var1);
      int var6 = var2.length;

      for(int var3 = 0; var3 < var6; ++var3) {
         Object var7 = var2[var3];
         if (var7 == null) {
            break;
         }

         this.add0(var5, var4, var1, var7);
      }

      return this.thisT();
   }

   public T setAll(Headers<? extends K, ? extends V, ?> var1) {
      if (var1 != this) {
         Iterator var2 = var1.names().iterator();

         while(var2.hasNext()) {
            this.remove(var2.next());
         }

         this.addImpl(var1);
      }

      return this.thisT();
   }

   public T setBoolean(K var1, boolean var2) {
      return this.set(var1, this.valueConverter.convertBoolean(var2));
   }

   public T setByte(K var1, byte var2) {
      return this.set(var1, this.valueConverter.convertByte(var2));
   }

   public T setChar(K var1, char var2) {
      return this.set(var1, this.valueConverter.convertChar(var2));
   }

   public T setDouble(K var1, double var2) {
      return this.set(var1, this.valueConverter.convertDouble(var2));
   }

   public T setFloat(K var1, float var2) {
      return this.set(var1, this.valueConverter.convertFloat(var2));
   }

   public T setInt(K var1, int var2) {
      return this.set(var1, this.valueConverter.convertInt(var2));
   }

   public T setLong(K var1, long var2) {
      return this.set(var1, this.valueConverter.convertLong(var2));
   }

   public T setObject(K var1, Iterable<?> var2) {
      this.nameValidator.validateName(var1);
      int var4 = this.hashingStrategy.hashCode(var1);
      int var3 = this.index(var4);
      this.remove0(var4, var3, var1);
      Iterator var6 = var2.iterator();

      while(var6.hasNext()) {
         Object var5 = var6.next();
         if (var5 == null) {
            break;
         }

         this.add0(var4, var3, var1, this.valueConverter.convertObject(var5));
      }

      return this.thisT();
   }

   public T setObject(K var1, Object var2) {
      ObjectUtil.checkNotNull(var2, "value");
      return this.set(var1, ObjectUtil.checkNotNull(this.valueConverter.convertObject(var2), "convertedValue"));
   }

   public T setObject(K var1, Object... var2) {
      this.nameValidator.validateName(var1);
      int var5 = this.hashingStrategy.hashCode(var1);
      int var4 = this.index(var5);
      this.remove0(var5, var4, var1);
      int var6 = var2.length;

      for(int var3 = 0; var3 < var6; ++var3) {
         Object var7 = var2[var3];
         if (var7 == null) {
            break;
         }

         this.add0(var5, var4, var1, this.valueConverter.convertObject(var7));
      }

      return this.thisT();
   }

   public T setShort(K var1, short var2) {
      return this.set(var1, this.valueConverter.convertShort(var2));
   }

   public T setTimeMillis(K var1, long var2) {
      return this.set(var1, this.valueConverter.convertTimeMillis(var2));
   }

   public int size() {
      return this.size;
   }

   public String toString() {
      return HeadersUtils.toString(this.getClass(), this.iterator(), this.size());
   }

   protected ValueConverter<V> valueConverter() {
      return this.valueConverter;
   }

   public Iterator<V> valueIterator(K var1) {
      return new ValueIterator(this, var1);
   }

   protected static class HeaderEntry<K, V> implements Map.Entry<K, V> {
      protected HeaderEntry<K, V> after;
      protected HeaderEntry<K, V> before;
      protected final int hash;
      protected final K key;
      protected HeaderEntry<K, V> next;
      protected V value;

      HeaderEntry() {
         this.hash = -1;
         this.key = null;
         this.after = this;
         this.before = this;
      }

      protected HeaderEntry(int var1, K var2) {
         this.hash = var1;
         this.key = var2;
      }

      HeaderEntry(int var1, K var2, V var3, HeaderEntry<K, V> var4, HeaderEntry<K, V> var5) {
         this.hash = var1;
         this.key = var2;
         this.value = var3;
         this.next = var4;
         this.after = var5;
         this.before = var5.before;
         this.pointNeighborsToThis();
      }

      public final HeaderEntry<K, V> after() {
         return this.after;
      }

      public final HeaderEntry<K, V> before() {
         return this.before;
      }

      public boolean equals(Object var1) {
         boolean var2 = var1 instanceof Map.Entry;
         boolean var3 = false;
         if (!var2) {
            return false;
         } else {
            Map.Entry var4 = (Map.Entry)var1;
            if (this.getKey() == null) {
               var2 = var3;
               if (var4.getKey() != null) {
                  return var2;
               }
            } else {
               var2 = var3;
               if (!this.getKey().equals(var4.getKey())) {
                  return var2;
               }
            }

            if (this.getValue() == null) {
               var2 = var3;
               if (var4.getValue() != null) {
                  return var2;
               }
            } else {
               var2 = var3;
               if (!this.getValue().equals(var4.getValue())) {
                  return var2;
               }
            }

            var2 = true;
            return var2;
         }
      }

      public final K getKey() {
         return this.key;
      }

      public final V getValue() {
         return this.value;
      }

      public int hashCode() {
         Object var3 = this.key;
         int var2 = 0;
         int var1;
         if (var3 == null) {
            var1 = 0;
         } else {
            var1 = var3.hashCode();
         }

         var3 = this.value;
         if (var3 != null) {
            var2 = var3.hashCode();
         }

         return var1 ^ var2;
      }

      protected final void pointNeighborsToThis() {
         this.before.after = this;
         this.after.before = this;
      }

      protected void remove() {
         HeaderEntry var1 = this.before;
         var1.after = this.after;
         this.after.before = var1;
      }

      public final V setValue(V var1) {
         ObjectUtil.checkNotNull(var1, "value");
         Object var2 = this.value;
         this.value = var1;
         return var2;
      }

      public final String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.key.toString());
         var1.append('=');
         var1.append(this.value.toString());
         return var1.toString();
      }
   }

   private final class HeaderIterator implements Iterator<Map.Entry<K, V>> {
      private HeaderEntry<K, V> current;
      final DefaultHeaders this$0;

      private HeaderIterator(DefaultHeaders var1) {
         this.this$0 = var1;
         this.current = var1.head;
      }

      // $FF: synthetic method
      HeaderIterator(DefaultHeaders var1, Object var2) {
         this(var1);
      }

      public boolean hasNext() {
         boolean var1;
         if (this.current.after != this.this$0.head) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public Map.Entry<K, V> next() {
         HeaderEntry var1 = this.current.after;
         this.current = var1;
         if (var1 != this.this$0.head) {
            return this.current;
         } else {
            throw new NoSuchElementException();
         }
      }

      public void remove() {
         throw new UnsupportedOperationException("read only");
      }
   }

   public interface NameValidator<K> {
      NameValidator NOT_NULL = new NameValidator() {
         public void validateName(Object var1) {
            ObjectUtil.checkNotNull(var1, "name");
         }
      };

      void validateName(K var1);
   }

   private final class ValueIterator implements Iterator<V> {
      private final int hash;
      private final K name;
      private HeaderEntry<K, V> next;
      final DefaultHeaders this$0;

      ValueIterator(DefaultHeaders var1, Object var2) {
         this.this$0 = var1;
         this.name = ObjectUtil.checkNotNull(var2, "name");
         int var3 = var1.hashingStrategy.hashCode(var2);
         this.hash = var3;
         this.calculateNext(var1.entries[var1.index(var3)]);
      }

      private void calculateNext(HeaderEntry<K, V> var1) {
         while(var1 != null) {
            if (var1.hash == this.hash && this.this$0.hashingStrategy.equals(this.name, var1.key)) {
               this.next = var1;
               return;
            }

            var1 = var1.next;
         }

         this.next = null;
      }

      public boolean hasNext() {
         boolean var1;
         if (this.next != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public V next() {
         if (this.hasNext()) {
            HeaderEntry var1 = this.next;
            this.calculateNext(var1.next);
            return var1.value;
         } else {
            throw new NoSuchElementException();
         }
      }

      public void remove() {
         throw new UnsupportedOperationException("read only");
      }
   }
}
