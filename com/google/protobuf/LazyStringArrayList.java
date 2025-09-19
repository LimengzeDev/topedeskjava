package com.google.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

public class LazyStringArrayList extends AbstractProtobufList<String> implements LazyStringList, RandomAccess {
   public static final LazyStringList EMPTY;
   private static final LazyStringArrayList EMPTY_LIST;
   private final List<Object> list;

   static {
      LazyStringArrayList var0 = new LazyStringArrayList();
      EMPTY_LIST = var0;
      var0.makeImmutable();
      EMPTY = var0;
   }

   public LazyStringArrayList() {
      this(10);
   }

   public LazyStringArrayList(int var1) {
      this(new ArrayList(var1));
   }

   public LazyStringArrayList(LazyStringList var1) {
      this.list = new ArrayList(var1.size());
      this.addAll(var1);
   }

   private LazyStringArrayList(ArrayList<Object> var1) {
      this.list = var1;
   }

   public LazyStringArrayList(List<String> var1) {
      this(new ArrayList(var1));
   }

   private void add(int var1, ByteString var2) {
      this.ensureIsMutable();
      this.list.add(var1, var2);
      ++this.modCount;
   }

   private void add(int var1, byte[] var2) {
      this.ensureIsMutable();
      this.list.add(var1, var2);
      ++this.modCount;
   }

   private static byte[] asByteArray(Object var0) {
      if (var0 instanceof byte[]) {
         return (byte[])var0;
      } else {
         return var0 instanceof String ? Internal.toByteArray((String)var0) : ((ByteString)var0).toByteArray();
      }
   }

   private static ByteString asByteString(Object var0) {
      if (var0 instanceof ByteString) {
         return (ByteString)var0;
      } else {
         return var0 instanceof String ? ByteString.copyFromUtf8((String)var0) : ByteString.copyFrom((byte[])var0);
      }
   }

   private static String asString(Object var0) {
      if (var0 instanceof String) {
         return (String)var0;
      } else {
         return var0 instanceof ByteString ? ((ByteString)var0).toStringUtf8() : Internal.toStringUtf8((byte[])var0);
      }
   }

   static LazyStringArrayList emptyList() {
      return EMPTY_LIST;
   }

   private Object setAndReturn(int var1, ByteString var2) {
      this.ensureIsMutable();
      return this.list.set(var1, var2);
   }

   private Object setAndReturn(int var1, byte[] var2) {
      this.ensureIsMutable();
      return this.list.set(var1, var2);
   }

   public void add(int var1, String var2) {
      this.ensureIsMutable();
      this.list.add(var1, var2);
      ++this.modCount;
   }

   public void add(ByteString var1) {
      this.ensureIsMutable();
      this.list.add(var1);
      ++this.modCount;
   }

   public void add(byte[] var1) {
      this.ensureIsMutable();
      this.list.add(var1);
      ++this.modCount;
   }

   public boolean addAll(int var1, Collection<? extends String> var2) {
      this.ensureIsMutable();
      Object var4 = var2;
      if (var2 instanceof LazyStringList) {
         var4 = ((LazyStringList)var2).getUnderlyingElements();
      }

      boolean var3 = this.list.addAll(var1, (Collection)var4);
      ++this.modCount;
      return var3;
   }

   public boolean addAll(Collection<? extends String> var1) {
      return this.addAll(this.size(), var1);
   }

   public boolean addAllByteArray(Collection<byte[]> var1) {
      this.ensureIsMutable();
      boolean var2 = this.list.addAll(var1);
      ++this.modCount;
      return var2;
   }

   public boolean addAllByteString(Collection<? extends ByteString> var1) {
      this.ensureIsMutable();
      boolean var2 = this.list.addAll(var1);
      ++this.modCount;
      return var2;
   }

   public List<byte[]> asByteArrayList() {
      return new ByteArrayListView(this);
   }

   public List<ByteString> asByteStringList() {
      return new ByteStringListView(this);
   }

   public void clear() {
      this.ensureIsMutable();
      this.list.clear();
      ++this.modCount;
   }

   public String get(int var1) {
      Object var2 = this.list.get(var1);
      if (var2 instanceof String) {
         return (String)var2;
      } else if (var2 instanceof ByteString) {
         ByteString var5 = (ByteString)var2;
         String var6 = var5.toStringUtf8();
         if (var5.isValidUtf8()) {
            this.list.set(var1, var6);
         }

         return var6;
      } else {
         byte[] var3 = (byte[])var2;
         String var4 = Internal.toStringUtf8(var3);
         if (Internal.isValidUtf8(var3)) {
            this.list.set(var1, var4);
         }

         return var4;
      }
   }

   public byte[] getByteArray(int var1) {
      Object var3 = this.list.get(var1);
      byte[] var2 = asByteArray(var3);
      if (var2 != var3) {
         this.list.set(var1, var2);
      }

      return var2;
   }

   public ByteString getByteString(int var1) {
      Object var2 = this.list.get(var1);
      ByteString var3 = asByteString(var2);
      if (var3 != var2) {
         this.list.set(var1, var3);
      }

      return var3;
   }

   public Object getRaw(int var1) {
      return this.list.get(var1);
   }

   public List<?> getUnderlyingElements() {
      return Collections.unmodifiableList(this.list);
   }

   public LazyStringList getUnmodifiableView() {
      return (LazyStringList)(this.isModifiable() ? new UnmodifiableLazyStringList(this) : this);
   }

   public void mergeFrom(LazyStringList var1) {
      this.ensureIsMutable();
      Iterator var3 = var1.getUnderlyingElements().iterator();

      while(var3.hasNext()) {
         Object var2 = var3.next();
         if (var2 instanceof byte[]) {
            byte[] var4 = (byte[])var2;
            this.list.add(Arrays.copyOf(var4, var4.length));
         } else {
            this.list.add(var2);
         }
      }

   }

   public LazyStringArrayList mutableCopyWithCapacity(int var1) {
      if (var1 >= this.size()) {
         ArrayList var2 = new ArrayList(var1);
         var2.addAll(this.list);
         return new LazyStringArrayList(var2);
      } else {
         throw new IllegalArgumentException();
      }
   }

   public String remove(int var1) {
      this.ensureIsMutable();
      Object var2 = this.list.remove(var1);
      ++this.modCount;
      return asString(var2);
   }

   public String set(int var1, String var2) {
      this.ensureIsMutable();
      return asString(this.list.set(var1, var2));
   }

   public void set(int var1, ByteString var2) {
      this.setAndReturn(var1, var2);
   }

   public void set(int var1, byte[] var2) {
      this.setAndReturn(var1, var2);
   }

   public int size() {
      return this.list.size();
   }

   private static class ByteArrayListView extends AbstractList<byte[]> implements RandomAccess {
      private final LazyStringArrayList list;

      ByteArrayListView(LazyStringArrayList var1) {
         this.list = var1;
      }

      public void add(int var1, byte[] var2) {
         this.list.add(var1, var2);
         ++this.modCount;
      }

      public byte[] get(int var1) {
         return this.list.getByteArray(var1);
      }

      public byte[] remove(int var1) {
         String var2 = this.list.remove(var1);
         ++this.modCount;
         return LazyStringArrayList.asByteArray(var2);
      }

      public byte[] set(int var1, byte[] var2) {
         Object var3 = this.list.setAndReturn(var1, var2);
         ++this.modCount;
         return LazyStringArrayList.asByteArray(var3);
      }

      public int size() {
         return this.list.size();
      }
   }

   private static class ByteStringListView extends AbstractList<ByteString> implements RandomAccess {
      private final LazyStringArrayList list;

      ByteStringListView(LazyStringArrayList var1) {
         this.list = var1;
      }

      public void add(int var1, ByteString var2) {
         this.list.add(var1, var2);
         ++this.modCount;
      }

      public ByteString get(int var1) {
         return this.list.getByteString(var1);
      }

      public ByteString remove(int var1) {
         String var2 = this.list.remove(var1);
         ++this.modCount;
         return LazyStringArrayList.asByteString(var2);
      }

      public ByteString set(int var1, ByteString var2) {
         Object var3 = this.list.setAndReturn(var1, var2);
         ++this.modCount;
         return LazyStringArrayList.asByteString(var3);
      }

      public int size() {
         return this.list.size();
      }
   }
}
