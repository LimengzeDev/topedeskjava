package kotlin.reflect.jvm.internal.impl.metadata.builtins;

import java.io.Closeable;
import java.io.InputStream;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;

public final class ReadPackageFragmentKt {
   public static final Pair<ProtoBuf.PackageFragment, BuiltInsBinaryVersion> readBuiltinsPackageFragment(InputStream var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Closeable var1 = (Closeable)var0;

      Pair var18;
      label135: {
         Throwable var10000;
         label130: {
            ProtoBuf.PackageFragment var16;
            boolean var10001;
            BuiltInsBinaryVersion var2;
            label129: {
               try {
                  var0 = (InputStream)var1;
                  var2 = BuiltInsBinaryVersion.Companion.readFrom(var0);
                  if (var2.isCompatible()) {
                     ExtensionRegistryLite var3 = ExtensionRegistryLite.newInstance();
                     BuiltInsProtoBuf.registerAllExtensions(var3);
                     var16 = ProtoBuf.PackageFragment.parseFrom(var0, var3);
                     break label129;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label130;
               }

               var16 = null;
            }

            label122:
            try {
               var18 = TuplesKt.to(var16, var2);
               break label135;
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label122;
            }
         }

         Throwable var17 = var10000;

         try {
            throw var17;
         } finally {
            CloseableKt.closeFinally(var1, var17);
         }
      }

      CloseableKt.closeFinally(var1, (Throwable)null);
      return var18;
   }
}
