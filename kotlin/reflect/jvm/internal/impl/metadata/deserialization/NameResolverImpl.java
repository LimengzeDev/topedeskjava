package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.LinkedList;
import java.util.List;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

public final class NameResolverImpl implements NameResolver {
   private final ProtoBuf.QualifiedNameTable qualifiedNames;
   private final ProtoBuf.StringTable strings;

   public NameResolverImpl(ProtoBuf.StringTable var1, ProtoBuf.QualifiedNameTable var2) {
      Intrinsics.checkNotNullParameter(var1, "strings");
      Intrinsics.checkNotNullParameter(var2, "qualifiedNames");
      super();
      this.strings = var1;
      this.qualifiedNames = var2;
   }

   private final Triple<List<String>, List<String>, Boolean> traverseIds(int var1) {
      LinkedList var5 = new LinkedList();
      LinkedList var4 = new LinkedList();

      boolean var2;
      ProtoBuf.QualifiedNameTable.QualifiedName var3;
      for(var2 = false; var1 != -1; var1 = var3.getParentQualifiedName()) {
         var3 = this.qualifiedNames.getQualifiedName(var1);
         String var7 = this.strings.getString(var3.getShortName());
         ProtoBuf.QualifiedNameTable.QualifiedName.Kind var6 = var3.getKind();
         Intrinsics.checkNotNull(var6);
         var1 = NameResolverImpl.WhenMappings.$EnumSwitchMapping$0[var6.ordinal()];
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 == 3) {
                  var4.addFirst(var7);
                  var2 = true;
               }
            } else {
               var5.addFirst(var7);
            }
         } else {
            var4.addFirst(var7);
         }
      }

      return new Triple(var5, var4, var2);
   }

   public String getQualifiedClassName(int var1) {
      Triple var2 = this.traverseIds(var1);
      List var3 = (List)var2.component1();
      String var5 = CollectionsKt.joinToString$default((Iterable)((List)var2.component2()), (CharSequence)".", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 62, (Object)null);
      if (!var3.isEmpty()) {
         StringBuilder var4 = new StringBuilder();
         var4.append(CollectionsKt.joinToString$default((Iterable)var3, (CharSequence)"/", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 62, (Object)null));
         var4.append('/');
         var4.append(var5);
         var5 = var4.toString();
      }

      return var5;
   }

   public String getString(int var1) {
      String var2 = this.strings.getString(var1);
      Intrinsics.checkNotNullExpressionValue(var2, "strings.getString(index)");
      return var2;
   }

   public boolean isLocalClassName(int var1) {
      return (Boolean)this.traverseIds(var1).getThird();
   }

   // $FF: synthetic class
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[ProtoBuf.QualifiedNameTable.QualifiedName.Kind.values().length];
         var0[ProtoBuf.QualifiedNameTable.QualifiedName.Kind.CLASS.ordinal()] = 1;
         var0[ProtoBuf.QualifiedNameTable.QualifiedName.Kind.PACKAGE.ordinal()] = 2;
         var0[ProtoBuf.QualifiedNameTable.QualifiedName.Kind.LOCAL.ordinal()] = 3;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
