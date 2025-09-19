package kotlin.reflect.jvm.internal;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KCallable;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmNameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001,B\u001d\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0096\u0002J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\b2\u0006\u0010#\u001a\u00020$H\u0016J\u0012\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020(H\u0016J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020&0\b2\u0006\u0010#\u001a\u00020$H\u0016J\b\u0010*\u001a\u00020(H\u0016J\b\u0010+\u001a\u00020\u0005H\u0016R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u0018\u0012\u0014\u0012\u0012 \u000f*\b\u0018\u00010\u000eR\u00020\u00000\u000eR\u00020\u00000\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000bR\u0018\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00038TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0011R\u0014\u0010\u0017\u001a\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006-"},
   d2 = {"Lkotlin/reflect/jvm/internal/KPackageImpl;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "jClass", "Ljava/lang/Class;", "usageModuleName", "", "(Ljava/lang/Class;Ljava/lang/String;)V", "constructorDescriptors", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;", "getConstructorDescriptors", "()Ljava/util/Collection;", "data", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;", "Lkotlin/reflect/jvm/internal/KPackageImpl$Data;", "kotlin.jvm.PlatformType", "getJClass", "()Ljava/lang/Class;", "members", "Lkotlin/reflect/KCallable;", "getMembers", "methodOwner", "getMethodOwner", "scope", "Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;", "getScope", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", "getUsageModuleName", "()Ljava/lang/String;", "equals", "", "other", "", "getFunctions", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "name", "Lkotlin/reflect/jvm/internal/impl/name/Name;", "getLocalProperty", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "index", "", "getProperties", "hashCode", "toString", "Data", "kotlin-reflection"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class KPackageImpl extends KDeclarationContainerImpl {
   private final ReflectProperties.LazyVal<Data> data;
   private final Class<?> jClass;
   private final String usageModuleName;

   public KPackageImpl(Class<?> var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "jClass");
      super();
      this.jClass = var1;
      this.usageModuleName = var2;
      ReflectProperties.LazyVal var3 = ReflectProperties.lazy((Function0)(new Function0<Data>(this) {
         final KPackageImpl this$0;

         {
            this.this$0 = var1;
         }

         public final Data invoke() {
            return this.this$0.new Data(this.this$0);
         }
      }));
      Intrinsics.checkNotNullExpressionValue(var3, "lazy { Data() }");
      this.data = var3;
   }

   // $FF: synthetic method
   public KPackageImpl(Class var1, String var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      this(var1, var2);
   }

   private final MemberScope getScope() {
      return ((Data)this.data.invoke()).getScope();
   }

   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof KPackageImpl && Intrinsics.areEqual(this.getJClass(), ((KPackageImpl)var1).getJClass())) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public Collection<ConstructorDescriptor> getConstructorDescriptors() {
      return (Collection)CollectionsKt.emptyList();
   }

   public Collection<FunctionDescriptor> getFunctions(Name var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      return this.getScope().getContributedFunctions(var1, (LookupLocation)NoLookupLocation.FROM_REFLECTION);
   }

   public Class<?> getJClass() {
      return this.jClass;
   }

   public PropertyDescriptor getLocalProperty(int var1) {
      Triple var4 = ((Data)this.data.invoke()).getMetadata();
      MessageLite var3 = null;
      PropertyDescriptor var2 = var3;
      if (var4 != null) {
         JvmNameResolver var6 = (JvmNameResolver)var4.component1();
         ProtoBuf.Package var5 = (ProtoBuf.Package)var4.component2();
         JvmMetadataVersion var10 = (JvmMetadataVersion)var4.component3();
         GeneratedMessageLite.ExtendableMessage var7 = (GeneratedMessageLite.ExtendableMessage)var5;
         GeneratedMessageLite.GeneratedExtension var8 = JvmProtoBuf.packageLocalVariable;
         Intrinsics.checkNotNullExpressionValue(var8, "packageLocalVariable");
         ProtoBuf.Property var13 = (ProtoBuf.Property)ProtoBufUtilKt.getExtensionOrNull(var7, var8, var1);
         var2 = var3;
         if (var13 != null) {
            Class var9 = this.getJClass();
            var3 = (MessageLite)var13;
            NameResolver var12 = (NameResolver)var6;
            ProtoBuf.TypeTable var11 = var5.getTypeTable();
            Intrinsics.checkNotNullExpressionValue(var11, "packageProto.typeTable");
            var2 = (PropertyDescriptor)UtilKt.deserializeToDescriptor(var9, var3, var12, new TypeTable(var11), (BinaryVersion)var10, (Function2)null.INSTANCE);
         }
      }

      return var2;
   }

   public Collection<KCallable<?>> getMembers() {
      return ((Data)this.data.invoke()).getMembers();
   }

   protected Class<?> getMethodOwner() {
      Class var2 = ((Data)this.data.invoke()).getMultifileFacade();
      Class var1 = var2;
      if (var2 == null) {
         var1 = this.getJClass();
      }

      return var1;
   }

   public Collection<PropertyDescriptor> getProperties(Name var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      return this.getScope().getContributedVariables(var1, (LookupLocation)NoLookupLocation.FROM_REFLECTION);
   }

   public int hashCode() {
      return this.getJClass().hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("file class ");
      var1.append(ReflectClassUtilKt.getClassId(this.getJClass()).asSingleFqName());
      return var1.toString();
   }

   @Metadata(
      d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003R\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R%\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f0\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\r\u0010\u000eR/\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R!\u0010\u0019\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001e\u001a\u00020\u001f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\t\u001a\u0004\b \u0010!¨\u0006#"},
      d2 = {"Lkotlin/reflect/jvm/internal/KPackageImpl$Data;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$Data;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "(Lkotlin/reflect/jvm/internal/KPackageImpl;)V", "kotlinClass", "Lkotlin/reflect/jvm/internal/impl/descriptors/runtime/components/ReflectKotlinClass;", "getKotlinClass", "()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;", "kotlinClass$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "members", "", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "getMembers", "()Ljava/util/Collection;", "members$delegate", "metadata", "Lkotlin/Triple;", "Lkotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolver;", "Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package;", "Lkotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMetadataVersion;", "getMetadata", "()Lkotlin/Triple;", "metadata$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;", "multifileFacade", "Ljava/lang/Class;", "getMultifileFacade", "()Ljava/lang/Class;", "multifileFacade$delegate", "scope", "Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;", "getScope", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", "scope$delegate", "kotlin-reflection"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   private final class Data extends KDeclarationContainerImpl.Data {
      static final KProperty<Object>[] $$delegatedProperties;
      private final ReflectProperties.LazySoftVal kotlinClass$delegate;
      private final ReflectProperties.LazySoftVal members$delegate;
      private final ReflectProperties.LazyVal metadata$delegate;
      private final ReflectProperties.LazyVal multifileFacade$delegate;
      private final ReflectProperties.LazySoftVal scope$delegate;
      final KPackageImpl this$0;

      static {
         Class var0 = Data.class;
         $$delegatedProperties = new KProperty[]{(KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "kotlinClass", "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "scope", "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "multifileFacade", "getMultifileFacade()Ljava/lang/Class;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "metadata", "getMetadata()Lkotlin/Triple;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "members", "getMembers()Ljava/util/Collection;")))};
      }

      public Data(KPackageImpl var1) {
         super();
         this.this$0 = var1;
         this.kotlinClass$delegate = ReflectProperties.lazySoft((Function0)(new Function0<ReflectKotlinClass>(var1) {
            final KPackageImpl this$0;

            {
               this.this$0 = var1;
            }

            public final ReflectKotlinClass invoke() {
               return ReflectKotlinClass.Factory.create(this.this$0.getJClass());
            }
         }));
         this.scope$delegate = ReflectProperties.lazySoft((Function0)(new Function0<MemberScope>(this) {
            final Data this$0;

            {
               this.this$0 = var1;
            }

            public final MemberScope invoke() {
               ReflectKotlinClass var1 = this.this$0.getKotlinClass();
               MemberScope var2;
               if (var1 != null) {
                  var2 = this.this$0.getModuleData().getPackagePartScopeCache().getPackagePartScope(var1);
               } else {
                  var2 = (MemberScope)MemberScope.Empty.INSTANCE;
               }

               return var2;
            }
         }));
         this.multifileFacade$delegate = ReflectProperties.lazy((Function0)(new Function0<Class<?>>(this, var1) {
            final Data this$0;
            final KPackageImpl this$1;

            {
               this.this$0 = var1;
               this.this$1 = var2;
            }

            public final Class<?> invoke() {
               String var3;
               Object var4;
               label23: {
                  ReflectKotlinClass var2 = this.this$0.getKotlinClass();
                  var4 = null;
                  if (var2 != null) {
                     KotlinClassHeader var5 = var2.getClassHeader();
                     if (var5 != null) {
                        var3 = var5.getMultifileClassName();
                        break label23;
                     }
                  }

                  var3 = null;
               }

               Class var6 = (Class)var4;
               if (var3 != null) {
                  boolean var1;
                  if (((CharSequence)var3).length() > 0) {
                     var1 = true;
                  } else {
                     var1 = false;
                  }

                  var6 = (Class)var4;
                  if (var1) {
                     var6 = this.this$1.getJClass().getClassLoader().loadClass(StringsKt.replace$default(var3, '/', '.', false, 4, (Object)null));
                  }
               }

               return var6;
            }
         }));
         this.metadata$delegate = ReflectProperties.lazy((Function0)(new Function0<Triple<? extends JvmNameResolver, ? extends ProtoBuf.Package, ? extends JvmMetadataVersion>>(this) {
            final Data this$0;

            {
               this.this$0 = var1;
            }

            public final Triple<JvmNameResolver, ProtoBuf.Package, JvmMetadataVersion> invoke() {
               ReflectKotlinClass var3 = this.this$0.getKotlinClass();
               Object var2 = null;
               Triple var1 = (Triple)var2;
               if (var3 != null) {
                  KotlinClassHeader var7 = var3.getClassHeader();
                  var1 = (Triple)var2;
                  if (var7 != null) {
                     String[] var5 = var7.getData();
                     String[] var4 = var7.getStrings();
                     var1 = (Triple)var2;
                     if (var5 != null) {
                        var1 = (Triple)var2;
                        if (var4 != null) {
                           Pair var6 = JvmProtoBufUtil.readPackageDataFrom(var5, var4);
                           var1 = new Triple((JvmNameResolver)var6.component1(), (ProtoBuf.Package)var6.component2(), var7.getMetadataVersion());
                        }
                     }
                  }
               }

               return var1;
            }
         }));
         this.members$delegate = ReflectProperties.lazySoft((Function0)(new Function0<Collection<? extends KCallableImpl<?>>>(var1, this) {
            final KPackageImpl this$0;
            final Data this$1;

            {
               this.this$0 = var1;
               this.this$1 = var2;
            }

            public final Collection<KCallableImpl<?>> invoke() {
               return this.this$0.getMembers(this.this$1.getScope(), KDeclarationContainerImpl.MemberBelonginess.DECLARED);
            }
         }));
      }

      private final ReflectKotlinClass getKotlinClass() {
         return (ReflectKotlinClass)this.kotlinClass$delegate.getValue(this, $$delegatedProperties[0]);
      }

      public final Collection<KCallableImpl<?>> getMembers() {
         Object var1 = this.members$delegate.getValue(this, $$delegatedProperties[4]);
         Intrinsics.checkNotNullExpressionValue(var1, "<get-members>(...)");
         return (Collection)var1;
      }

      public final Triple<JvmNameResolver, ProtoBuf.Package, JvmMetadataVersion> getMetadata() {
         return (Triple)this.metadata$delegate.getValue(this, $$delegatedProperties[3]);
      }

      public final Class<?> getMultifileFacade() {
         return (Class)this.multifileFacade$delegate.getValue(this, $$delegatedProperties[2]);
      }

      public final MemberScope getScope() {
         Object var1 = this.scope$delegate.getValue(this, $$delegatedProperties[1]);
         Intrinsics.checkNotNullExpressionValue(var1, "<get-scope>(...)");
         return (MemberScope)var1;
      }
   }
}
