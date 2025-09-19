package com.squareup.wire;

import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00030\u0002B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0002\u0010\u0005J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016J(\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003H\u0016J\u0016\u0010\u0011\u001a\u00020\u00102\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016J \u0010\u0012\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00102\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003H\u0016J\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"},
   d2 = {"Lcom/squareup/wire/RepeatedProtoAdapter;", "E", "Lcom/squareup/wire/ProtoAdapter;", "", "originalAdapter", "(Lcom/squareup/wire/ProtoAdapter;)V", "decode", "reader", "Lcom/squareup/wire/ProtoReader;", "encode", "", "writer", "Lcom/squareup/wire/ProtoWriter;", "value", "encodeWithTag", "tag", "", "encodedSize", "encodedSizeWithTag", "redact", "wire-runtime"},
   k = 1,
   mv = {1, 4, 0}
)
public final class RepeatedProtoAdapter<E> extends ProtoAdapter<List<? extends E>> {
   private final ProtoAdapter<E> originalAdapter;

   public RepeatedProtoAdapter(ProtoAdapter<E> var1) {
      Intrinsics.checkNotNullParameter(var1, "originalAdapter");
      super(var1.getFieldEncoding$wire_runtime(), (KClass)Reflection.getOrCreateKotlinClass(List.class), (String)null, var1.getSyntax(), CollectionsKt.emptyList());
      this.originalAdapter = var1;
   }

   public List<E> decode(ProtoReader var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "reader");
      return CollectionsKt.listOf(this.originalAdapter.decode(var1));
   }

   public void encode(ProtoWriter var1, List<? extends E> var2) {
      Intrinsics.checkNotNullParameter(var1, "writer");
      Intrinsics.checkNotNullParameter(var2, "value");
      throw (Throwable)(new UnsupportedOperationException("Repeated values can only be encoded with a tag."));
   }

   public void encodeWithTag(ProtoWriter var1, int var2, List<? extends E> var3) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "writer");
      if (var3 != null) {
         int var4 = 0;

         for(int var5 = var3.size(); var4 < var5; ++var4) {
            this.originalAdapter.encodeWithTag(var1, var2, var3.get(var4));
         }

      }
   }

   public int encodedSize(List<? extends E> var1) {
      Intrinsics.checkNotNullParameter(var1, "value");
      throw (Throwable)(new UnsupportedOperationException("Repeated values can only be sized with a tag."));
   }

   public int encodedSizeWithTag(int var1, List<? extends E> var2) {
      int var4 = 0;
      if (var2 == null) {
         return 0;
      } else {
         int var5 = var2.size();

         int var3;
         for(var3 = 0; var4 < var5; ++var4) {
            var3 += this.originalAdapter.encodedSizeWithTag(var1, var2.get(var4));
         }

         return var3;
      }
   }

   public List<E> redact(List<? extends E> var1) {
      Intrinsics.checkNotNullParameter(var1, "value");
      return CollectionsKt.emptyList();
   }
}
