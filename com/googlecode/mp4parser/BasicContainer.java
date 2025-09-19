package com.googlecode.mp4parser;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.Container;
import com.googlecode.mp4parser.util.LazyList;
import com.googlecode.mp4parser.util.Logger;
import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class BasicContainer implements Container, Iterator<Box>, Closeable {
   private static final Box EOF = new AbstractBox("eof ") {
      protected void _parseDetails(ByteBuffer var1) {
      }

      protected void getContent(ByteBuffer var1) {
      }

      protected long getContentSize() {
         return 0L;
      }
   };
   private static Logger LOG = Logger.getLogger(BasicContainer.class);
   protected BoxParser boxParser;
   private List<Box> boxes = new ArrayList();
   protected DataSource dataSource;
   long endPosition = 0L;
   Box lookahead = null;
   long parsePosition = 0L;
   long startPosition = 0L;

   public void addBox(Box var1) {
      if (var1 != null) {
         this.boxes = new ArrayList(this.getBoxes());
         var1.setParent(this);
         this.boxes.add(var1);
      }

   }

   public void close() throws IOException {
      this.dataSource.close();
   }

   public List<Box> getBoxes() {
      return (List)(this.dataSource != null && this.lookahead != EOF ? new LazyList(this.boxes, this) : this.boxes);
   }

   public <T extends Box> List<T> getBoxes(Class<T> var1) {
      List var8 = this.getBoxes();
      ArrayList var3 = null;
      Box var5 = null;

      Box var6;
      for(int var2 = 0; var2 < var8.size(); var5 = var6) {
         Box var7 = (Box)var8.get(var2);
         ArrayList var4 = var3;
         var6 = var5;
         if (var1.isInstance(var7)) {
            if (var5 == null) {
               var6 = var7;
               var4 = var3;
            } else {
               var4 = var3;
               if (var3 == null) {
                  var4 = new ArrayList(2);
                  var4.add(var5);
               }

               var4.add(var7);
               var6 = var5;
            }
         }

         ++var2;
         var3 = var4;
      }

      if (var3 != null) {
         return var3;
      } else if (var5 != null) {
         return Collections.singletonList(var5);
      } else {
         return Collections.emptyList();
      }
   }

   public <T extends Box> List<T> getBoxes(Class<T> var1, boolean var2) {
      ArrayList var4 = new ArrayList(2);
      List var6 = this.getBoxes();

      for(int var3 = 0; var3 < var6.size(); ++var3) {
         Box var5 = (Box)var6.get(var3);
         if (var1.isInstance(var5)) {
            var4.add(var5);
         }

         if (var2 && var5 instanceof Container) {
            var4.addAll(((Container)var5).getBoxes(var1, var2));
         }
      }

      return var4;
   }

   public ByteBuffer getByteBuffer(long param1, long param3) throws IOException {
      // $FF: Couldn't be decompiled
   }

   protected long getContainerSize() {
      long var2 = 0L;

      for(int var1 = 0; var1 < this.getBoxes().size(); ++var1) {
         var2 += ((Box)this.boxes.get(var1)).getSize();
      }

      return var2;
   }

   public boolean hasNext() {
      Box var1 = this.lookahead;
      if (var1 == EOF) {
         return false;
      } else if (var1 != null) {
         return true;
      } else {
         try {
            this.lookahead = this.next();
            return true;
         } catch (NoSuchElementException var2) {
            this.lookahead = EOF;
            return false;
         }
      }
   }

   public void initContainer(DataSource var1, long var2, BoxParser var4) throws IOException {
      this.dataSource = var1;
      long var5 = var1.position();
      this.startPosition = var5;
      this.parsePosition = var5;
      var1.position(var1.position() + var2);
      this.endPosition = var1.position();
      this.boxParser = var4;
   }

   public Box next() {
      // $FF: Couldn't be decompiled
   }

   public void remove() {
      throw new UnsupportedOperationException();
   }

   public void setBoxes(List<Box> var1) {
      this.boxes = new ArrayList(var1);
      this.lookahead = EOF;
      this.dataSource = null;
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.getClass().getSimpleName());
      var2.append("[");

      for(int var1 = 0; var1 < this.boxes.size(); ++var1) {
         if (var1 > 0) {
            var2.append(";");
         }

         var2.append(((Box)this.boxes.get(var1)).toString());
      }

      var2.append("]");
      return var2.toString();
   }

   public final void writeContainer(WritableByteChannel var1) throws IOException {
      Iterator var2 = this.getBoxes().iterator();

      while(var2.hasNext()) {
         ((Box)var2.next()).getBox(var1);
      }

   }
}
