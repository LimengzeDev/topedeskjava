package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolverImpl;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPackageMemberScope;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public abstract class DeserializedPackageFragmentImpl extends DeserializedPackageFragment {
   private MemberScope _memberScope;
   private ProtoBuf.PackageFragment _proto;
   private final ProtoBasedClassDataFinder classDataFinder;
   private final DeserializedContainerSource containerSource;
   private final BinaryVersion metadataVersion;
   private final NameResolverImpl nameResolver;

   public DeserializedPackageFragmentImpl(FqName var1, StorageManager var2, ModuleDescriptor var3, ProtoBuf.PackageFragment var4, BinaryVersion var5, DeserializedContainerSource var6) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      Intrinsics.checkNotNullParameter(var2, "storageManager");
      Intrinsics.checkNotNullParameter(var3, "module");
      Intrinsics.checkNotNullParameter(var4, "proto");
      Intrinsics.checkNotNullParameter(var5, "metadataVersion");
      super(var1, var2, var3);
      this.metadataVersion = var5;
      this.containerSource = var6;
      ProtoBuf.StringTable var9 = var4.getStrings();
      Intrinsics.checkNotNullExpressionValue(var9, "proto.strings");
      ProtoBuf.QualifiedNameTable var7 = var4.getQualifiedNames();
      Intrinsics.checkNotNullExpressionValue(var7, "proto.qualifiedNames");
      NameResolverImpl var8 = new NameResolverImpl(var9, var7);
      this.nameResolver = var8;
      this.classDataFinder = new ProtoBasedClassDataFinder(var4, (NameResolver)var8, var5, (Function1)(new Function1<ClassId, SourceElement>(this) {
         final DeserializedPackageFragmentImpl this$0;

         {
            this.this$0 = var1;
         }

         public final SourceElement invoke(ClassId var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            DeserializedContainerSource var2 = this.this$0.containerSource;
            SourceElement var3;
            if (var2 != null) {
               var3 = (SourceElement)var2;
            } else {
               var3 = SourceElement.NO_SOURCE;
               Intrinsics.checkNotNullExpressionValue(var3, "NO_SOURCE");
            }

            return var3;
         }
      }));
      this._proto = var4;
   }

   public ProtoBasedClassDataFinder getClassDataFinder() {
      return this.classDataFinder;
   }

   public MemberScope getMemberScope() {
      MemberScope var2 = this._memberScope;
      MemberScope var1 = var2;
      if (var2 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("_memberScope");
         var1 = null;
      }

      return var1;
   }

   public void initialize(DeserializationComponents var1) {
      Intrinsics.checkNotNullParameter(var1, "components");
      ProtoBuf.PackageFragment var3 = this._proto;
      if (var3 != null) {
         this._proto = null;
         PackageFragmentDescriptor var2 = (PackageFragmentDescriptor)this;
         ProtoBuf.Package var4 = var3.getPackage();
         Intrinsics.checkNotNullExpressionValue(var4, "proto.`package`");
         NameResolver var5 = (NameResolver)this.nameResolver;
         BinaryVersion var8 = this.metadataVersion;
         DeserializedContainerSource var6 = this.containerSource;
         StringBuilder var7 = new StringBuilder();
         var7.append("scope of ");
         var7.append(this);
         this._memberScope = (MemberScope)(new DeserializedPackageMemberScope(var2, var4, var5, var8, var6, var1, var7.toString(), (Function0)(new Function0<Collection<? extends Name>>(this) {
            final DeserializedPackageFragmentImpl this$0;

            {
               this.this$0 = var1;
            }

            public final Collection<Name> invoke() {
               Iterable var3 = (Iterable)this.this$0.getClassDataFinder().getAllClassIds();
               Collection var2 = (Collection)(new ArrayList());
               Iterator var6 = var3.iterator();

               while(var6.hasNext()) {
                  Object var5 = var6.next();
                  ClassId var4 = (ClassId)var5;
                  boolean var1;
                  if (!var4.isNestedClass() && !ClassDeserializer.Companion.getBLACK_LIST().contains(var4)) {
                     var1 = true;
                  } else {
                     var1 = false;
                  }

                  if (var1) {
                     var2.add(var5);
                  }
               }

               var3 = (Iterable)((List)var2);
               var2 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
               var6 = var3.iterator();

               while(var6.hasNext()) {
                  var2.add(((ClassId)var6.next()).getShortClassName());
               }

               return (Collection)((List)var2);
            }
         })));
      } else {
         throw new IllegalStateException("Repeated call to DeserializedPackageFragmentImpl::initialize".toString());
      }
   }
}
