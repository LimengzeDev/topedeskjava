package io.netty.handler.codec;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class EmptyHeaders<K, V, T extends Headers<K, V, T>> implements Headers<K, V, T> {
   private T thisT() {
      return this;
   }

   public T add(Headers<? extends K, ? extends V, ?> var1) {
      throw new UnsupportedOperationException("read only");
   }

   public T add(K var1, Iterable<? extends V> var2) {
      throw new UnsupportedOperationException("read only");
   }

   public T add(K var1, V var2) {
      throw new UnsupportedOperationException("read only");
   }

   public T add(K var1, V... var2) {
      throw new UnsupportedOperationException("read only");
   }

   public T addBoolean(K var1, boolean var2) {
      throw new UnsupportedOperationException("read only");
   }

   public T addByte(K var1, byte var2) {
      throw new UnsupportedOperationException("read only");
   }

   public T addChar(K var1, char var2) {
      throw new UnsupportedOperationException("read only");
   }

   public T addDouble(K var1, double var2) {
      throw new UnsupportedOperationException("read only");
   }

   public T addFloat(K var1, float var2) {
      throw new UnsupportedOperationException("read only");
   }

   public T addInt(K var1, int var2) {
      throw new UnsupportedOperationException("read only");
   }

   public T addLong(K var1, long var2) {
      throw new UnsupportedOperationException("read only");
   }

   public T addObject(K var1, Iterable<?> var2) {
      throw new UnsupportedOperationException("read only");
   }

   public T addObject(K var1, Object var2) {
      throw new UnsupportedOperationException("read only");
   }

   public T addObject(K var1, Object... var2) {
      throw new UnsupportedOperationException("read only");
   }

   public T addShort(K var1, short var2) {
      throw new UnsupportedOperationException("read only");
   }

   public T addTimeMillis(K var1, long var2) {
      throw new UnsupportedOperationException("read only");
   }

   public T clear() {
      return this.thisT();
   }

   public boolean contains(K var1) {
      return false;
   }

   public boolean contains(K var1, V var2) {
      return false;
   }

   public boolean containsBoolean(K var1, boolean var2) {
      return false;
   }

   public boolean containsByte(K var1, byte var2) {
      return false;
   }

   public boolean containsChar(K var1, char var2) {
      return false;
   }

   public boolean containsDouble(K var1, double var2) {
      return false;
   }

   public boolean containsFloat(K var1, float var2) {
      return false;
   }

   public boolean containsInt(K var1, int var2) {
      return false;
   }

   public boolean containsLong(K var1, long var2) {
      return false;
   }

   public boolean containsObject(K var1, Object var2) {
      return false;
   }

   public boolean containsShort(K var1, short var2) {
      return false;
   }

   public boolean containsTimeMillis(K var1, long var2) {
      return false;
   }

   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof Headers;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         Headers var4 = (Headers)var1;
         var2 = var3;
         if (this.isEmpty()) {
            var2 = var3;
            if (var4.isEmpty()) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   public V get(K var1) {
      return null;
   }

   public V get(K var1, V var2) {
      return var2;
   }

   public List<V> getAll(K var1) {
      return Collections.emptyList();
   }

   public List<V> getAllAndRemove(K var1) {
      return Collections.emptyList();
   }

   public V getAndRemove(K var1) {
      return null;
   }

   public V getAndRemove(K var1, V var2) {
      return var2;
   }

   public Boolean getBoolean(K var1) {
      return null;
   }

   public boolean getBoolean(K var1, boolean var2) {
      return var2;
   }

   public Boolean getBooleanAndRemove(K var1) {
      return null;
   }

   public boolean getBooleanAndRemove(K var1, boolean var2) {
      return var2;
   }

   public byte getByte(K var1, byte var2) {
      return var2;
   }

   public Byte getByte(K var1) {
      return null;
   }

   public byte getByteAndRemove(K var1, byte var2) {
      return var2;
   }

   public Byte getByteAndRemove(K var1) {
      return null;
   }

   public char getChar(K var1, char var2) {
      return var2;
   }

   public Character getChar(K var1) {
      return null;
   }

   public char getCharAndRemove(K var1, char var2) {
      return var2;
   }

   public Character getCharAndRemove(K var1) {
      return null;
   }

   public double getDouble(K var1, double var2) {
      return var2;
   }

   public Double getDouble(K var1) {
      return null;
   }

   public double getDoubleAndRemove(K var1, double var2) {
      return var2;
   }

   public Double getDoubleAndRemove(K var1) {
      return null;
   }

   public float getFloat(K var1, float var2) {
      return var2;
   }

   public Float getFloat(K var1) {
      return null;
   }

   public float getFloatAndRemove(K var1, float var2) {
      return var2;
   }

   public Float getFloatAndRemove(K var1) {
      return null;
   }

   public int getInt(K var1, int var2) {
      return var2;
   }

   public Integer getInt(K var1) {
      return null;
   }

   public int getIntAndRemove(K var1, int var2) {
      return var2;
   }

   public Integer getIntAndRemove(K var1) {
      return null;
   }

   public long getLong(K var1, long var2) {
      return var2;
   }

   public Long getLong(K var1) {
      return null;
   }

   public long getLongAndRemove(K var1, long var2) {
      return var2;
   }

   public Long getLongAndRemove(K var1) {
      return null;
   }

   public Short getShort(K var1) {
      return null;
   }

   public short getShort(K var1, short var2) {
      return var2;
   }

   public Short getShortAndRemove(K var1) {
      return null;
   }

   public short getShortAndRemove(K var1, short var2) {
      return var2;
   }

   public long getTimeMillis(K var1, long var2) {
      return var2;
   }

   public Long getTimeMillis(K var1) {
      return null;
   }

   public long getTimeMillisAndRemove(K var1, long var2) {
      return var2;
   }

   public Long getTimeMillisAndRemove(K var1) {
      return null;
   }

   public int hashCode() {
      return -1028477387;
   }

   public boolean isEmpty() {
      return true;
   }

   public Iterator<Map.Entry<K, V>> iterator() {
      return Collections.emptyList().iterator();
   }

   public Set<K> names() {
      return Collections.emptySet();
   }

   public boolean remove(K var1) {
      return false;
   }

   public T set(Headers<? extends K, ? extends V, ?> var1) {
      throw new UnsupportedOperationException("read only");
   }

   public T set(K var1, Iterable<? extends V> var2) {
      throw new UnsupportedOperationException("read only");
   }

   public T set(K var1, V var2) {
      throw new UnsupportedOperationException("read only");
   }

   public T set(K var1, V... var2) {
      throw new UnsupportedOperationException("read only");
   }

   public T setAll(Headers<? extends K, ? extends V, ?> var1) {
      throw new UnsupportedOperationException("read only");
   }

   public T setBoolean(K var1, boolean var2) {
      throw new UnsupportedOperationException("read only");
   }

   public T setByte(K var1, byte var2) {
      throw new UnsupportedOperationException("read only");
   }

   public T setChar(K var1, char var2) {
      throw new UnsupportedOperationException("read only");
   }

   public T setDouble(K var1, double var2) {
      throw new UnsupportedOperationException("read only");
   }

   public T setFloat(K var1, float var2) {
      throw new UnsupportedOperationException("read only");
   }

   public T setInt(K var1, int var2) {
      throw new UnsupportedOperationException("read only");
   }

   public T setLong(K var1, long var2) {
      throw new UnsupportedOperationException("read only");
   }

   public T setObject(K var1, Iterable<?> var2) {
      throw new UnsupportedOperationException("read only");
   }

   public T setObject(K var1, Object var2) {
      throw new UnsupportedOperationException("read only");
   }

   public T setObject(K var1, Object... var2) {
      throw new UnsupportedOperationException("read only");
   }

   public T setShort(K var1, short var2) {
      throw new UnsupportedOperationException("read only");
   }

   public T setTimeMillis(K var1, long var2) {
      throw new UnsupportedOperationException("read only");
   }

   public int size() {
      return 0;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder(this.getClass().getSimpleName());
      var1.append('[');
      var1.append(']');
      return var1.toString();
   }

   public Iterator<V> valueIterator(K var1) {
      return Collections.emptyList().iterator();
   }
}
