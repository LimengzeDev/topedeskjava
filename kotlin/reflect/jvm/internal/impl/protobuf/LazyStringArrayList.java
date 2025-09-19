package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

public class LazyStringArrayList extends AbstractList<String> implements RandomAccess, LazyStringList {
   public static final LazyStringList EMPTY = (new LazyStringArrayList()).getUnmodifiableView();
   private final List<Object> list;

   public LazyStringArrayList() {
      this.list = new ArrayList();
   }

   public LazyStringArrayList(LazyStringList var1) {
      this.list = new ArrayList(var1.size());
      this.addAll(var1);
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

   public void add(int var1, String var2) {
      this.list.add(var1, var2);
      ++this.modCount;
   }

   public void add(ByteString var1) {
      this.list.add(var1);
      ++this.modCount;
   }

   public boolean addAll(int var1, Collection<? extends String> var2) {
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

   public void clear() {
      this.list.clear();
      ++this.modCount;
   }

   public String get(int var1) {
      Object var2 = this.list.get(var1);
      if (var2 instanceof String) {
         return (String)var2;
      } else if (var2 instanceof ByteString) {
         ByteString var6 = (ByteString)var2;
         String var5 = var6.toStringUtf8();
         if (var6.isValidUtf8()) {
            this.list.set(var1, var5);
         }

         return var5;
      } else {
         byte[] var4 = (byte[])var2;
         String var3 = Internal.toStringUtf8(var4);
         if (Internal.isValidUtf8(var4)) {
            this.list.set(var1, var3);
         }

         return var3;
      }
   }

   public ByteString getByteString(int var1) {
      Object var3 = this.list.get(var1);
      ByteString var2 = asByteString(var3);
      if (var2 != var3) {
         this.list.set(var1, var2);
      }

      return var2;
   }

   public List<?> getUnderlyingElements() {
      return Collections.unmodifiableList(this.list);
   }

   public LazyStringList getUnmodifiableView() {
      return new UnmodifiableLazyStringList(this);
   }

   public String remove(int var1) {
      Object var2 = this.list.remove(var1);
      ++this.modCount;
      return asString(var2);
   }

   public String set(int var1, String var2) {
      return asString(this.list.set(var1, var2));
   }

   public int size() {
      return this.list.size();
   }
}
