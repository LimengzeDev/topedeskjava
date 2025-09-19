package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.List;

public interface LazyStringList extends ProtocolStringList {
   void add(ByteString var1);

   ByteString getByteString(int var1);

   List<?> getUnderlyingElements();

   LazyStringList getUnmodifiableView();
}
