package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public abstract class AbstractMessageLite implements MessageLite {
   protected int memoizedHashCode = 0;

   UninitializedMessageException newUninitializedMessageException() {
      return new UninitializedMessageException(this);
   }

   public void writeDelimitedTo(OutputStream var1) throws IOException {
      int var2 = this.getSerializedSize();
      CodedOutputStream var3 = CodedOutputStream.newInstance(var1, CodedOutputStream.computePreferredBufferSize(CodedOutputStream.computeRawVarint32Size(var2) + var2));
      var3.writeRawVarint32(var2);
      this.writeTo(var3);
      var3.flush();
   }

   public abstract static class Builder<BuilderType extends Builder> implements MessageLite.Builder {
      protected static UninitializedMessageException newUninitializedMessageException(MessageLite var0) {
         return new UninitializedMessageException(var0);
      }

      public abstract BuilderType clone();

      public abstract BuilderType mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException;

      static final class LimitedInputStream extends FilterInputStream {
         private int limit;

         LimitedInputStream(InputStream var1, int var2) {
            super(var1);
            this.limit = var2;
         }

         public int available() throws IOException {
            return Math.min(super.available(), this.limit);
         }

         public int read() throws IOException {
            if (this.limit <= 0) {
               return -1;
            } else {
               int var1 = super.read();
               if (var1 >= 0) {
                  --this.limit;
               }

               return var1;
            }
         }

         public int read(byte[] var1, int var2, int var3) throws IOException {
            int var4 = this.limit;
            if (var4 <= 0) {
               return -1;
            } else {
               var2 = super.read(var1, var2, Math.min(var3, var4));
               if (var2 >= 0) {
                  this.limit -= var2;
               }

               return var2;
            }
         }

         public long skip(long var1) throws IOException {
            var1 = super.skip(Math.min(var1, (long)this.limit));
            if (var1 >= 0L) {
               this.limit = (int)((long)this.limit - var1);
            }

            return var1;
         }
      }
   }
}
