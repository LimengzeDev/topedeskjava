package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.Iterator;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderKt;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;

public final class ClassDeserializer {
   private static final Set<ClassId> BLACK_LIST;
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final Function1<ClassKey, ClassDescriptor> classes;
   private final DeserializationComponents components;

   static {
      BLACK_LIST = SetsKt.setOf(ClassId.topLevel(StandardNames.FqNames.cloneable.toSafe()));
   }

   public ClassDeserializer(DeserializationComponents var1) {
      Intrinsics.checkNotNullParameter(var1, "components");
      super();
      this.components = var1;
      this.classes = (Function1)var1.getStorageManager().createMemoizedFunctionWithNullableValues((Function1)(new Function1<ClassKey, ClassDescriptor>(this) {
         final ClassDeserializer this$0;

         {
            this.this$0 = var1;
         }

         public final ClassDescriptor invoke(ClassKey var1) {
            Intrinsics.checkNotNullParameter(var1, "key");
            return this.this$0.createClass(var1);
         }
      }));
   }

   private final ClassDescriptor createClass(ClassKey var1) {
      ClassId var7 = var1.getClassId();
      Iterator var3 = this.components.getFictitiousClassDescriptorFactories().iterator();

      while(var3.hasNext()) {
         ClassDescriptor var4 = ((ClassDescriptorFactory)var3.next()).createClass(var7);
         if (var4 != null) {
            return var4;
         }
      }

      if (BLACK_LIST.contains(var7)) {
         return null;
      } else {
         ClassData var15 = var1.getClassData();
         ClassData var11 = var15;
         if (var15 == null) {
            var15 = this.components.getClassDataFinder().findClassData(var7);
            var11 = var15;
            if (var15 == null) {
               return null;
            }
         }

         NameResolver var16 = var11.component1();
         ProtoBuf.Class var18 = var11.component2();
         BinaryVersion var5 = var11.component3();
         SourceElement var6 = var11.component4();
         ClassId var12 = var7.getOuterClassId();
         DeserializationContext var17;
         if (var12 != null) {
            ClassDescriptor var13 = deserializeClass$default(this, var12, (ClassData)null, 2, (Object)null);
            DeserializedClassDescriptor var14;
            if (var13 instanceof DeserializedClassDescriptor) {
               var14 = (DeserializedClassDescriptor)var13;
            } else {
               var14 = null;
            }

            if (var14 == null) {
               return null;
            }

            Name var22 = var7.getShortClassName();
            Intrinsics.checkNotNullExpressionValue(var22, "classId.shortClassName");
            if (!var14.hasNestedClass$deserialization(var22)) {
               return null;
            }

            var17 = var14.getC();
         } else {
            PackageFragmentProvider var19 = this.components.getPackageFragmentProvider();
            FqName var8 = var7.getPackageFqName();
            Intrinsics.checkNotNullExpressionValue(var8, "classId.packageFqName");
            Iterator var24 = ((Iterable)PackageFragmentProviderKt.packageFragments(var19, var8)).iterator();

            boolean var2;
            Object var20;
            do {
               if (!var24.hasNext()) {
                  var20 = null;
                  break;
               }

               var20 = var24.next();
               PackageFragmentDescriptor var9 = (PackageFragmentDescriptor)var20;
               if (var9 instanceof DeserializedPackageFragment) {
                  DeserializedPackageFragment var27 = (DeserializedPackageFragment)var9;
                  Name var10 = var7.getShortClassName();
                  Intrinsics.checkNotNullExpressionValue(var10, "classId.shortClassName");
                  if (!var27.hasTopLevelClass(var10)) {
                     var2 = false;
                     continue;
                  }
               }

               var2 = true;
            } while(!var2);

            PackageFragmentDescriptor var21 = (PackageFragmentDescriptor)var20;
            if (var21 == null) {
               return null;
            }

            DeserializationComponents var23 = this.components;
            ProtoBuf.TypeTable var25 = var18.getTypeTable();
            Intrinsics.checkNotNullExpressionValue(var25, "classProto.typeTable");
            TypeTable var26 = new TypeTable(var25);
            VersionRequirementTable.Companion var29 = VersionRequirementTable.Companion;
            ProtoBuf.VersionRequirementTable var28 = var18.getVersionRequirementTable();
            Intrinsics.checkNotNullExpressionValue(var28, "classProto.versionRequirementTable");
            var17 = var23.createContext(var21, var16, var26, var29.create(var28), var5, (DeserializedContainerSource)null);
         }

         return (ClassDescriptor)(new DeserializedClassDescriptor(var17, var18, var16, var5, var6));
      }
   }

   // $FF: synthetic method
   public static ClassDescriptor deserializeClass$default(ClassDeserializer var0, ClassId var1, ClassData var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      return var0.deserializeClass(var1, var2);
   }

   public final ClassDescriptor deserializeClass(ClassId var1, ClassData var2) {
      Intrinsics.checkNotNullParameter(var1, "classId");
      return (ClassDescriptor)this.classes.invoke(new ClassKey(var1, var2));
   }

   private static final class ClassKey {
      private final ClassData classData;
      private final ClassId classId;

      public ClassKey(ClassId var1, ClassData var2) {
         Intrinsics.checkNotNullParameter(var1, "classId");
         super();
         this.classId = var1;
         this.classData = var2;
      }

      public boolean equals(Object var1) {
         boolean var2;
         if (var1 instanceof ClassKey && Intrinsics.areEqual(this.classId, ((ClassKey)var1).classId)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public final ClassData getClassData() {
         return this.classData;
      }

      public final ClassId getClassId() {
         return this.classId;
      }

      public int hashCode() {
         return this.classId.hashCode();
      }
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final Set<ClassId> getBLACK_LIST() {
         return ClassDeserializer.BLACK_LIST;
      }
   }
}
