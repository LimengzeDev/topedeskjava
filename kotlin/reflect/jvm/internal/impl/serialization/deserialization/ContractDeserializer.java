package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;

public interface ContractDeserializer {
   Companion Companion = ContractDeserializer.Companion.$$INSTANCE;

   Pair<CallableDescriptor.UserDataKey<?>, Object> deserializeContractFromFunction(ProtoBuf.Function var1, FunctionDescriptor var2, TypeTable var3, TypeDeserializer var4);

   public static final class Companion {
      static final Companion $$INSTANCE = new Companion();
      private static final ContractDeserializer DEFAULT = (ContractDeserializer)(new ContractDeserializer() {
         public Pair deserializeContractFromFunction(ProtoBuf.Function var1, FunctionDescriptor var2, TypeTable var3, TypeDeserializer var4) {
            Intrinsics.checkNotNullParameter(var1, "proto");
            Intrinsics.checkNotNullParameter(var2, "ownerFunction");
            Intrinsics.checkNotNullParameter(var3, "typeTable");
            Intrinsics.checkNotNullParameter(var4, "typeDeserializer");
            return null;
         }
      });

      private Companion() {
      }

      public final ContractDeserializer getDEFAULT() {
         return DEFAULT;
      }
   }
}
