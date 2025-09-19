package org.jsoup.nodes;

import java.io.IOException;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jsoup.SerializationException;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;

public class Attributes implements Iterable<Attribute>, Cloneable {
   private static final String[] Empty = new String[0];
   private static final String EmptyString = "";
   private static final int GrowthFactor = 2;
   private static final int InitialCapacity = 4;
   static final int NotFound = -1;
   protected static final String dataPrefix = "data-";
   String[] keys;
   private int size = 0;
   String[] vals;

   public Attributes() {
      String[] var1 = Empty;
      this.keys = var1;
      this.vals = var1;
   }

   private void add(String var1, String var2) {
      this.checkCapacity(this.size + 1);
      String[] var4 = this.keys;
      int var3 = this.size;
      var4[var3] = var1;
      this.vals[var3] = var2;
      this.size = var3 + 1;
   }

   private void checkCapacity(int var1) {
      boolean var4;
      if (var1 >= this.size) {
         var4 = true;
      } else {
         var4 = false;
      }

      Validate.isTrue(var4);
      String[] var5 = this.keys;
      int var3 = var5.length;
      if (var3 < var1) {
         int var2 = 4;
         if (var3 >= 4) {
            var2 = this.size * 2;
         }

         if (var1 <= var2) {
            var1 = var2;
         }

         this.keys = copyOf(var5, var1);
         this.vals = copyOf(this.vals, var1);
      }
   }

   static String checkNotNull(String var0) {
      String var1 = var0;
      if (var0 == null) {
         var1 = "";
      }

      return var1;
   }

   private static String[] copyOf(String[] var0, int var1) {
      String[] var2 = new String[var1];
      System.arraycopy(var0, 0, var2, 0, Math.min(var0.length, var1));
      return var2;
   }

   private static String dataKey(String var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("data-");
      var1.append(var0);
      return var1.toString();
   }

   private int indexOfKeyIgnoreCase(String var1) {
      Validate.notNull(var1);

      for(int var2 = 0; var2 < this.size; ++var2) {
         if (var1.equalsIgnoreCase(this.keys[var2])) {
            return var2;
         }
      }

      return -1;
   }

   private void remove(int var1) {
      boolean var4;
      if (var1 >= this.size) {
         var4 = true;
      } else {
         var4 = false;
      }

      Validate.isFalse(var4);
      int var2 = this.size - var1 - 1;
      if (var2 > 0) {
         String[] var5 = this.keys;
         int var3 = var1 + 1;
         System.arraycopy(var5, var3, var5, var1, var2);
         var5 = this.vals;
         System.arraycopy(var5, var3, var5, var1, var2);
      }

      var1 = this.size - 1;
      this.size = var1;
      this.keys[var1] = null;
      this.vals[var1] = null;
   }

   public void addAll(Attributes var1) {
      if (var1.size() != 0) {
         this.checkCapacity(this.size + var1.size);
         Iterator var2 = var1.iterator();

         while(var2.hasNext()) {
            this.put((Attribute)var2.next());
         }

      }
   }

   public List<Attribute> asList() {
      ArrayList var3 = new ArrayList(this.size);

      for(int var1 = 0; var1 < this.size; ++var1) {
         Object var2;
         if (this.vals[var1] == null) {
            var2 = new BooleanAttribute(this.keys[var1]);
         } else {
            var2 = new Attribute(this.keys[var1], this.vals[var1], this);
         }

         var3.add(var2);
      }

      return Collections.unmodifiableList(var3);
   }

   public Attributes clone() {
      Attributes var1;
      try {
         var1 = (Attributes)super.clone();
      } catch (CloneNotSupportedException var2) {
         throw new RuntimeException(var2);
      }

      var1.size = this.size;
      this.keys = copyOf(this.keys, this.size);
      this.vals = copyOf(this.vals, this.size);
      return var1;
   }

   public Map<String, String> dataset() {
      return new Dataset(this);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         Attributes var2 = (Attributes)var1;
         if (this.size != var2.size) {
            return false;
         } else {
            return !Arrays.equals(this.keys, var2.keys) ? false : Arrays.equals(this.vals, var2.vals);
         }
      } else {
         return false;
      }
   }

   public String get(String var1) {
      int var2 = this.indexOfKey(var1);
      if (var2 == -1) {
         var1 = "";
      } else {
         var1 = checkNotNull(this.vals[var2]);
      }

      return var1;
   }

   public String getIgnoreCase(String var1) {
      int var2 = this.indexOfKeyIgnoreCase(var1);
      if (var2 == -1) {
         var1 = "";
      } else {
         var1 = checkNotNull(this.vals[var2]);
      }

      return var1;
   }

   public boolean hasKey(String var1) {
      boolean var2;
      if (this.indexOfKey(var1) != -1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean hasKeyIgnoreCase(String var1) {
      boolean var2;
      if (this.indexOfKeyIgnoreCase(var1) != -1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public int hashCode() {
      return (this.size * 31 + Arrays.hashCode(this.keys)) * 31 + Arrays.hashCode(this.vals);
   }

   public String html() {
      StringBuilder var1 = new StringBuilder();

      try {
         Document var2 = new Document("");
         this.html(var1, var2.outputSettings());
      } catch (IOException var3) {
         throw new SerializationException(var3);
      }

      return var1.toString();
   }

   final void html(Appendable var1, Document.OutputSettings var2) throws IOException {
      int var4 = this.size;

      for(int var3 = 0; var3 < var4; ++var3) {
         String var5 = this.keys[var3];
         String var6 = this.vals[var3];
         var1.append(' ').append(var5);
         if (!Attribute.shouldCollapseAttribute(var5, var6, var2)) {
            var1.append("=\"");
            var5 = var6;
            if (var6 == null) {
               var5 = "";
            }

            Entities.escape(var1, var5, var2, true, false, false);
            var1.append('"');
         }
      }

   }

   int indexOfKey(String var1) {
      Validate.notNull(var1);

      for(int var2 = 0; var2 < this.size; ++var2) {
         if (var1.equals(this.keys[var2])) {
            return var2;
         }
      }

      return -1;
   }

   public Iterator<Attribute> iterator() {
      return new Iterator<Attribute>(this) {
         int i;
         final Attributes this$0;

         {
            this.this$0 = var1;
            this.i = 0;
         }

         public boolean hasNext() {
            boolean var1;
            if (this.i < this.this$0.size) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public Attribute next() {
            Attribute var1 = new Attribute(this.this$0.keys[this.i], this.this$0.vals[this.i], this.this$0);
            ++this.i;
            return var1;
         }

         public void remove() {
            Attributes var2 = this.this$0;
            int var1 = this.i - 1;
            this.i = var1;
            var2.remove(var1);
         }
      };
   }

   public void normalize() {
      for(int var1 = 0; var1 < this.size; ++var1) {
         String[] var2 = this.keys;
         var2[var1] = Normalizer.lowerCase(var2[var1]);
      }

   }

   public Attributes put(String var1, String var2) {
      int var3 = this.indexOfKey(var1);
      if (var3 != -1) {
         this.vals[var3] = var2;
      } else {
         this.add(var1, var2);
      }

      return this;
   }

   public Attributes put(String var1, boolean var2) {
      if (var2) {
         this.putIgnoreCase(var1, (String)null);
      } else {
         this.remove(var1);
      }

      return this;
   }

   public Attributes put(Attribute var1) {
      Validate.notNull(var1);
      this.put(var1.getKey(), var1.getValue());
      var1.parent = this;
      return this;
   }

   void putIgnoreCase(String var1, String var2) {
      int var3 = this.indexOfKeyIgnoreCase(var1);
      if (var3 != -1) {
         this.vals[var3] = var2;
         if (!this.keys[var3].equals(var1)) {
            this.keys[var3] = var1;
         }
      } else {
         this.add(var1, var2);
      }

   }

   public void remove(String var1) {
      int var2 = this.indexOfKey(var1);
      if (var2 != -1) {
         this.remove(var2);
      }

   }

   public void removeIgnoreCase(String var1) {
      int var2 = this.indexOfKeyIgnoreCase(var1);
      if (var2 != -1) {
         this.remove(var2);
      }

   }

   public int size() {
      return this.size;
   }

   public String toString() {
      return this.html();
   }

   private static class Dataset extends AbstractMap<String, String> {
      private final Attributes attributes;

      private Dataset(Attributes var1) {
         this.attributes = var1;
      }

      // $FF: synthetic method
      Dataset(Attributes var1, Object var2) {
         this(var1);
      }

      public Set<Map.Entry<String, String>> entrySet() {
         return new EntrySet(this);
      }

      public String put(String var1, String var2) {
         String var3 = Attributes.dataKey(var1);
         if (this.attributes.hasKey(var3)) {
            var1 = this.attributes.get(var3);
         } else {
            var1 = null;
         }

         this.attributes.put(var3, var2);
         return var1;
      }

      private class DatasetIterator implements Iterator<Map.Entry<String, String>> {
         private Attribute attr;
         private Iterator<Attribute> attrIter;
         final Dataset this$0;

         private DatasetIterator(Dataset var1) {
            this.this$0 = var1;
            this.attrIter = var1.attributes.iterator();
         }

         // $FF: synthetic method
         DatasetIterator(Dataset var1, Object var2) {
            this(var1);
         }

         public boolean hasNext() {
            while(true) {
               if (this.attrIter.hasNext()) {
                  Attribute var1 = (Attribute)this.attrIter.next();
                  this.attr = var1;
                  if (!var1.isDataAttribute()) {
                     continue;
                  }

                  return true;
               }

               return false;
            }
         }

         public Map.Entry<String, String> next() {
            return new Attribute(this.attr.getKey().substring(5), this.attr.getValue());
         }

         public void remove() {
            this.this$0.attributes.remove(this.attr.getKey());
         }
      }

      private class EntrySet extends AbstractSet<Map.Entry<String, String>> {
         final Dataset this$0;

         private EntrySet(Dataset var1) {
            this.this$0 = var1;
         }

         // $FF: synthetic method
         EntrySet(Dataset var1, Object var2) {
            this(var1);
         }

         public Iterator<Map.Entry<String, String>> iterator() {
            return this.this$0.new DatasetIterator(this.this$0);
         }

         public int size() {
            DatasetIterator var2 = this.this$0.new DatasetIterator(this.this$0);

            int var1;
            for(var1 = 0; var2.hasNext(); ++var1) {
            }

            return var1;
         }
      }
   }
}
