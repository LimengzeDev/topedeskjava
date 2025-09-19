package com.squareup.wire;

import com.squareup.wire.internal.Internal;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B'\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\tB\u0015\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0002\u0010\nB\u001d\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\u000bB\u0015\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0002\u0010\rB\u001d\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\f\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\u000eB'\b\u0004\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\f\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u000fJ\u0015\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u0012H\u0016¢\u0006\u0002\u0010\u0013J\u001d\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001cJ\u0017\u0010\u001d\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0018\u001a\u00020\u001bH$¢\u0006\u0002\u0010\u001eJ\u0015\u0010\u001f\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010 ¨\u0006!"},
   d2 = {"Lcom/squareup/wire/EnumAdapter;", "E", "Lcom/squareup/wire/WireEnum;", "Lcom/squareup/wire/ProtoAdapter;", "type", "Ljava/lang/Class;", "syntax", "Lcom/squareup/wire/Syntax;", "identity", "(Ljava/lang/Class;Lcom/squareup/wire/Syntax;Lcom/squareup/wire/WireEnum;)V", "(Ljava/lang/Class;)V", "(Ljava/lang/Class;Lcom/squareup/wire/Syntax;)V", "Lkotlin/reflect/KClass;", "(Lkotlin/reflect/KClass;)V", "(Lkotlin/reflect/KClass;Lcom/squareup/wire/Syntax;)V", "(Lkotlin/reflect/KClass;Lcom/squareup/wire/Syntax;Lcom/squareup/wire/WireEnum;)V", "decode", "reader", "Lcom/squareup/wire/ProtoReader;", "(Lcom/squareup/wire/ProtoReader;)Lcom/squareup/wire/WireEnum;", "encode", "", "writer", "Lcom/squareup/wire/ProtoWriter;", "value", "(Lcom/squareup/wire/ProtoWriter;Lcom/squareup/wire/WireEnum;)V", "encodedSize", "", "(Lcom/squareup/wire/WireEnum;)I", "fromValue", "(I)Lcom/squareup/wire/WireEnum;", "redact", "(Lcom/squareup/wire/WireEnum;)Lcom/squareup/wire/WireEnum;", "wire-runtime"},
   k = 1,
   mv = {1, 4, 0}
)
public abstract class EnumAdapter<E extends WireEnum> extends ProtoAdapter<E> {
   public EnumAdapter(Class<E> var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      this(JvmClassMappingKt.getKotlinClass(var1), Syntax.PROTO_2, Internal.getIdentityOrNull(var1));
   }

   public EnumAdapter(Class<E> var1, Syntax var2) {
      Intrinsics.checkNotNullParameter(var1, "type");
      Intrinsics.checkNotNullParameter(var2, "syntax");
      this(JvmClassMappingKt.getKotlinClass(var1), var2, Internal.getIdentityOrNull(var1));
   }

   public EnumAdapter(Class<E> var1, Syntax var2, E var3) {
      Intrinsics.checkNotNullParameter(var1, "type");
      Intrinsics.checkNotNullParameter(var2, "syntax");
      this(JvmClassMappingKt.getKotlinClass(var1), var2, var3);
   }

   public EnumAdapter(KClass<E> var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      this(var1, Syntax.PROTO_2, Internal.getIdentityOrNull(JvmClassMappingKt.getJavaClass(var1)));
   }

   public EnumAdapter(KClass<E> var1, Syntax var2) {
      Intrinsics.checkNotNullParameter(var1, "type");
      Intrinsics.checkNotNullParameter(var2, "syntax");
      this(var1, var2, Internal.getIdentityOrNull(JvmClassMappingKt.getJavaClass(var1)));
   }

   protected EnumAdapter(KClass<E> var1, Syntax var2, E var3) {
      Intrinsics.checkNotNullParameter(var1, "type");
      Intrinsics.checkNotNullParameter(var2, "syntax");
      super(FieldEncoding.VARINT, (KClass)var1, (String)null, var2, var3);
   }

   public E decode(ProtoReader var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "reader");
      int var2 = var1.readVarint32();
      EnumAdapter var3 = (EnumAdapter)this;
      WireEnum var4 = this.fromValue(var2);
      if (var4 != null) {
         return var4;
      } else {
         throw (Throwable)(new ProtoAdapter.EnumConstantNotFoundException(var2, this.getType()));
      }
   }

   public void encode(ProtoWriter var1, E var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "writer");
      Intrinsics.checkNotNullParameter(var2, "value");
      var1.writeVarint32(var2.getValue());
   }

   public int encodedSize(E var1) {
      Intrinsics.checkNotNullParameter(var1, "value");
      return ProtoWriter.Companion.varint32Size$wire_runtime(var1.getValue());
   }

   protected abstract E fromValue(int var1);

   public E redact(E var1) {
      Intrinsics.checkNotNullParameter(var1, "value");
      throw (Throwable)(new UnsupportedOperationException());
   }
}
