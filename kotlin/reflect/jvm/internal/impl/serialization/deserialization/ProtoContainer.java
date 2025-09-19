package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public abstract class ProtoContainer {
   private final NameResolver nameResolver;
   private final SourceElement source;
   private final TypeTable typeTable;

   private ProtoContainer(NameResolver var1, TypeTable var2, SourceElement var3) {
      this.nameResolver = var1;
      this.typeTable = var2;
      this.source = var3;
   }

   // $FF: synthetic method
   public ProtoContainer(NameResolver var1, TypeTable var2, SourceElement var3, DefaultConstructorMarker var4) {
      this(var1, var2, var3);
   }

   public abstract FqName debugFqName();

   public final NameResolver getNameResolver() {
      return this.nameResolver;
   }

   public final SourceElement getSource() {
      return this.source;
   }

   public final TypeTable getTypeTable() {
      return this.typeTable;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getClass().getSimpleName());
      var1.append(": ");
      var1.append(this.debugFqName());
      return var1.toString();
   }

   public static final class Class extends ProtoContainer {
      private final ClassId classId;
      private final ProtoBuf.Class classProto;
      private final boolean isInner;
      private final ProtoBuf.Kind kind;
      private final Class outerClass;

      public Class(ProtoBuf.Class var1, NameResolver var2, TypeTable var3, SourceElement var4, Class var5) {
         Intrinsics.checkNotNullParameter(var1, "classProto");
         Intrinsics.checkNotNullParameter(var2, "nameResolver");
         Intrinsics.checkNotNullParameter(var3, "typeTable");
         super(var2, var3, var4, (DefaultConstructorMarker)null);
         this.classProto = var1;
         this.outerClass = var5;
         this.classId = NameResolverUtilKt.getClassId(var2, var1.getFqName());
         ProtoBuf.Kind var8 = (ProtoBuf.Kind)Flags.CLASS_KIND.get(var1.getFlags());
         ProtoBuf.Kind var7 = var8;
         if (var8 == null) {
            var7 = ProtoBuf.Class.Kind.CLASS;
         }

         this.kind = var7;
         Boolean var6 = Flags.IS_INNER.get(var1.getFlags());
         Intrinsics.checkNotNullExpressionValue(var6, "IS_INNER.get(classProto.flags)");
         this.isInner = var6;
      }

      public FqName debugFqName() {
         FqName var1 = this.classId.asSingleFqName();
         Intrinsics.checkNotNullExpressionValue(var1, "classId.asSingleFqName()");
         return var1;
      }

      public final ClassId getClassId() {
         return this.classId;
      }

      public final ProtoBuf.Class getClassProto() {
         return this.classProto;
      }

      public final ProtoBuf.Kind getKind() {
         return this.kind;
      }

      public final Class getOuterClass() {
         return this.outerClass;
      }

      public final boolean isInner() {
         return this.isInner;
      }
   }

   public static final class Package extends ProtoContainer {
      private final FqName fqName;

      public Package(FqName var1, NameResolver var2, TypeTable var3, SourceElement var4) {
         Intrinsics.checkNotNullParameter(var1, "fqName");
         Intrinsics.checkNotNullParameter(var2, "nameResolver");
         Intrinsics.checkNotNullParameter(var3, "typeTable");
         super(var2, var3, var4, (DefaultConstructorMarker)null);
         this.fqName = var1;
      }

      public FqName debugFqName() {
         return this.fqName;
      }
   }
}
