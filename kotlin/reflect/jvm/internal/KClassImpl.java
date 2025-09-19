package kotlin.reflect.jvm.internal;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KCallable;
import kotlin.reflect.KClass;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KFunction;
import kotlin.reflect.KProperty;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KVisibility;
import kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMapping;
import kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMappingUtilsKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.RuntimeModuleData;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0003\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u00042\u00020\u00052\u00020\u0006:\u0001eB\u0013\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0002\u0010\tJ\u0013\u0010T\u001a\u00020&2\b\u0010U\u001a\u0004\u0018\u00010\u0002H\u0096\u0002J\u0016\u0010V\u001a\b\u0012\u0004\u0012\u00020W0\u00142\u0006\u0010X\u001a\u00020YH\u0016J\u0012\u0010Z\u001a\u0004\u0018\u00010[2\u0006\u0010\\\u001a\u00020]H\u0016J\u0016\u0010^\u001a\b\u0012\u0004\u0012\u00020[0\u00142\u0006\u0010X\u001a\u00020YH\u0016J\b\u0010_\u001a\u00020]H\u0016J\u0012\u0010`\u001a\u00020&2\b\u0010a\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010b\u001a\u00020cH\u0002J\b\u0010d\u001a\u00020AH\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R \u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00190\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0017R3\u0010\u001b\u001a$\u0012 \u0012\u001e \u001e*\u000e\u0018\u00010\u001dR\b\u0012\u0004\u0012\u00028\u00000\u00000\u001dR\b\u0012\u0004\u0012\u00028\u00000\u00000\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010'R\u0014\u0010(\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010'R\u0014\u0010)\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010'R\u0014\u0010*\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010'R\u0014\u0010+\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010'R\u0014\u0010,\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010'R\u0014\u0010-\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010'R\u0014\u0010.\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010'R\u001a\u0010/\u001a\u00020&8VX\u0096\u0004¢\u0006\f\u0012\u0004\b0\u00101\u001a\u0004\b/\u0010'R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0014\u00104\u001a\u0002058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u001e\u00108\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003090\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\u0017R\u001e\u0010;\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010\u0017R\u0016\u0010=\u001a\u0004\u0018\u00018\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0016\u0010@\u001a\u0004\u0018\u00010A8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\"\u0010D\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00040\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bE\u0010\u000eR\u0016\u0010F\u001a\u0004\u0018\u00010A8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010CR\u0014\u0010H\u001a\u0002058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bI\u00107R\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020K0\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010\u000eR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020N0\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u0010\u000eR\u0016\u0010P\u001a\u0004\u0018\u00010Q8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bR\u0010S¨\u0006f"},
   d2 = {"Lkotlin/reflect/jvm/internal/KClassImpl;", "T", "", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "Lkotlin/reflect/KClass;", "Lkotlin/reflect/jvm/internal/KClassifierImpl;", "Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;", "jClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)V", "annotations", "", "", "getAnnotations", "()Ljava/util/List;", "classId", "Lkotlin/reflect/jvm/internal/impl/name/ClassId;", "getClassId", "()Lorg/jetbrains/kotlin/name/ClassId;", "constructorDescriptors", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;", "getConstructorDescriptors", "()Ljava/util/Collection;", "constructors", "Lkotlin/reflect/KFunction;", "getConstructors", "data", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;", "Lkotlin/reflect/jvm/internal/KClassImpl$Data;", "kotlin.jvm.PlatformType", "getData", "()Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", "isAbstract", "", "()Z", "isCompanion", "isData", "isFinal", "isFun", "isInner", "isOpen", "isSealed", "isValue", "isValue$annotations", "()V", "getJClass", "()Ljava/lang/Class;", "memberScope", "Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;", "getMemberScope$kotlin_reflection", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", "members", "Lkotlin/reflect/KCallable;", "getMembers", "nestedClasses", "getNestedClasses", "objectInstance", "getObjectInstance", "()Ljava/lang/Object;", "qualifiedName", "", "getQualifiedName", "()Ljava/lang/String;", "sealedSubclasses", "getSealedSubclasses", "simpleName", "getSimpleName", "staticScope", "getStaticScope$kotlin_reflection", "supertypes", "Lkotlin/reflect/KType;", "getSupertypes", "typeParameters", "Lkotlin/reflect/KTypeParameter;", "getTypeParameters", "visibility", "Lkotlin/reflect/KVisibility;", "getVisibility", "()Lkotlin/reflect/KVisibility;", "equals", "other", "getFunctions", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "name", "Lkotlin/reflect/jvm/internal/impl/name/Name;", "getLocalProperty", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "index", "", "getProperties", "hashCode", "isInstance", "value", "reportUnresolvedClass", "", "toString", "Data", "kotlin-reflection"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class KClassImpl<T> extends KDeclarationContainerImpl implements KClass<T>, KClassifierImpl, KTypeParameterOwnerImpl {
   private final ReflectProperties.LazyVal<KClassImpl<T>.Data> data;
   private final Class<T> jClass;

   public KClassImpl(Class<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "jClass");
      super();
      this.jClass = var1;
      ReflectProperties.LazyVal var2 = ReflectProperties.lazy((Function0)(new Function0<KClassImpl<T>.Data>(this) {
         final KClassImpl<T> this$0;

         {
            this.this$0 = var1;
         }

         public final KClassImpl<T>.Data invoke() {
            return this.this$0.new Data(this.this$0);
         }
      }));
      Intrinsics.checkNotNullExpressionValue(var2, "lazy { Data() }");
      this.data = var2;
   }

   private final ClassId getClassId() {
      return RuntimeTypeMapper.INSTANCE.mapJvmClassToKotlinClassId(this.getJClass());
   }

   private final Void reportUnresolvedClass() {
      KotlinClassHeader.Kind var5;
      label23: {
         ReflectKotlinClass var2 = ReflectKotlinClass.Factory.create(this.getJClass());
         if (var2 != null) {
            KotlinClassHeader var4 = var2.getClassHeader();
            if (var4 != null) {
               var5 = var4.getKind();
               break label23;
            }
         }

         var5 = null;
      }

      int var1;
      if (var5 == null) {
         var1 = -1;
      } else {
         var1 = KClassImpl.WhenMappings.$EnumSwitchMapping$0[var5.ordinal()];
      }

      StringBuilder var6;
      switch (var1) {
         case -1:
         case 6:
            var6 = new StringBuilder();
            var6.append("Unresolved class: ");
            var6.append(this.getJClass());
            throw new KotlinReflectionInternalError(var6.toString());
         case 0:
         default:
            throw new NoWhenBranchMatchedException();
         case 1:
         case 2:
         case 3:
            var6 = new StringBuilder();
            var6.append("Packages and file facades are not yet supported in Kotlin reflection. Meanwhile please use Java reflection to inspect this class: ");
            var6.append(this.getJClass());
            throw new UnsupportedOperationException(var6.toString());
         case 4:
            var6 = new StringBuilder();
            var6.append("This class is an internal synthetic class generated by the Kotlin compiler, such as an anonymous class for a lambda, a SAM wrapper, a callable reference, etc. It's not a Kotlin class or interface, so the reflection library has no idea what declarations it has. Please use Java reflection to inspect this class: ");
            var6.append(this.getJClass());
            throw new UnsupportedOperationException(var6.toString());
         case 5:
            StringBuilder var3 = new StringBuilder();
            var3.append("Unknown class: ");
            var3.append(this.getJClass());
            var3.append(" (kind = ");
            var3.append(var5);
            var3.append(')');
            throw new KotlinReflectionInternalError(var3.toString());
      }
   }

   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof KClassImpl && Intrinsics.areEqual(JvmClassMappingKt.getJavaObjectType((KClass)this), JvmClassMappingKt.getJavaObjectType((KClass)var1))) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public List<Annotation> getAnnotations() {
      return ((Data)this.data.invoke()).getAnnotations();
   }

   public Collection<ConstructorDescriptor> getConstructorDescriptors() {
      ClassDescriptor var1 = this.getDescriptor();
      if (var1.getKind() != ClassKind.INTERFACE && var1.getKind() != ClassKind.OBJECT) {
         Collection var2 = var1.getConstructors();
         Intrinsics.checkNotNullExpressionValue(var2, "descriptor.constructors");
         return var2;
      } else {
         return (Collection)CollectionsKt.emptyList();
      }
   }

   public Collection<KFunction<T>> getConstructors() {
      return ((Data)this.data.invoke()).getConstructors();
   }

   public final ReflectProperties.LazyVal<KClassImpl<T>.Data> getData() {
      return this.data;
   }

   public ClassDescriptor getDescriptor() {
      return ((Data)this.data.invoke()).getDescriptor();
   }

   public Collection<FunctionDescriptor> getFunctions(Name var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      return (Collection)CollectionsKt.plus(this.getMemberScope$kotlin_reflection().getContributedFunctions(var1, (LookupLocation)NoLookupLocation.FROM_REFLECTION), (Iterable)this.getStaticScope$kotlin_reflection().getContributedFunctions(var1, (LookupLocation)NoLookupLocation.FROM_REFLECTION));
   }

   public Class<T> getJClass() {
      return this.jClass;
   }

   public PropertyDescriptor getLocalProperty(int var1) {
      if (Intrinsics.areEqual(this.getJClass().getSimpleName(), "DefaultImpls")) {
         Class var3 = this.getJClass().getDeclaringClass();
         if (var3 != null && var3.isInterface()) {
            KClass var10 = JvmClassMappingKt.getKotlinClass(var3);
            Intrinsics.checkNotNull(var10, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
            return ((KClassImpl)var10).getLocalProperty(var1);
         }
      }

      ClassDescriptor var7 = this.getDescriptor();
      boolean var2 = var7 instanceof DeserializedClassDescriptor;
      Object var5 = null;
      DeserializedClassDescriptor var8;
      if (var2) {
         var8 = (DeserializedClassDescriptor)var7;
      } else {
         var8 = null;
      }

      PropertyDescriptor var4 = (PropertyDescriptor)var5;
      if (var8 != null) {
         GeneratedMessageLite.ExtendableMessage var6 = (GeneratedMessageLite.ExtendableMessage)var8.getClassProto();
         GeneratedMessageLite.GeneratedExtension var9 = JvmProtoBuf.classLocalVariable;
         Intrinsics.checkNotNullExpressionValue(var9, "classLocalVariable");
         ProtoBuf.Property var11 = (ProtoBuf.Property)ProtoBufUtilKt.getExtensionOrNull(var6, var9, var1);
         var4 = (PropertyDescriptor)var5;
         if (var11 != null) {
            var4 = (PropertyDescriptor)UtilKt.deserializeToDescriptor(this.getJClass(), (MessageLite)var11, var8.getC().getNameResolver(), var8.getC().getTypeTable(), var8.getMetadataVersion(), (Function2)null.INSTANCE);
         }
      }

      return var4;
   }

   public final MemberScope getMemberScope$kotlin_reflection() {
      return this.getDescriptor().getDefaultType().getMemberScope();
   }

   public Collection<KCallable<?>> getMembers() {
      return ((Data)this.data.invoke()).getAllMembers();
   }

   public Collection<KClass<?>> getNestedClasses() {
      return ((Data)this.data.invoke()).getNestedClasses();
   }

   public T getObjectInstance() {
      return ((Data)this.data.invoke()).getObjectInstance();
   }

   public Collection<PropertyDescriptor> getProperties(Name var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      return (Collection)CollectionsKt.plus(this.getMemberScope$kotlin_reflection().getContributedVariables(var1, (LookupLocation)NoLookupLocation.FROM_REFLECTION), (Iterable)this.getStaticScope$kotlin_reflection().getContributedVariables(var1, (LookupLocation)NoLookupLocation.FROM_REFLECTION));
   }

   public String getQualifiedName() {
      return ((Data)this.data.invoke()).getQualifiedName();
   }

   public List<KClass<? extends T>> getSealedSubclasses() {
      return ((Data)this.data.invoke()).getSealedSubclasses();
   }

   public String getSimpleName() {
      return ((Data)this.data.invoke()).getSimpleName();
   }

   public final MemberScope getStaticScope$kotlin_reflection() {
      MemberScope var1 = this.getDescriptor().getStaticScope();
      Intrinsics.checkNotNullExpressionValue(var1, "descriptor.staticScope");
      return var1;
   }

   public List<KType> getSupertypes() {
      return ((Data)this.data.invoke()).getSupertypes();
   }

   public List<KTypeParameter> getTypeParameters() {
      return ((Data)this.data.invoke()).getTypeParameters();
   }

   public KVisibility getVisibility() {
      DescriptorVisibility var1 = this.getDescriptor().getVisibility();
      Intrinsics.checkNotNullExpressionValue(var1, "descriptor.visibility");
      return UtilKt.toKVisibility(var1);
   }

   public int hashCode() {
      return JvmClassMappingKt.getJavaObjectType((KClass)this).hashCode();
   }

   public boolean isAbstract() {
      boolean var1;
      if (this.getDescriptor().getModality() == Modality.ABSTRACT) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isCompanion() {
      return this.getDescriptor().isCompanionObject();
   }

   public boolean isData() {
      return this.getDescriptor().isData();
   }

   public boolean isFinal() {
      boolean var1;
      if (this.getDescriptor().getModality() == Modality.FINAL) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isFun() {
      return this.getDescriptor().isFun();
   }

   public boolean isInner() {
      return this.getDescriptor().isInner();
   }

   public boolean isInstance(Object var1) {
      Integer var2 = ReflectClassUtilKt.getFunctionClassArity(this.getJClass());
      if (var2 != null) {
         return TypeIntrinsics.isFunctionOfArity(var1, ((Number)var2).intValue());
      } else {
         Class var3 = ReflectClassUtilKt.getWrapperByPrimitive(this.getJClass());
         Class var4 = var3;
         if (var3 == null) {
            var4 = this.getJClass();
         }

         return var4.isInstance(var1);
      }
   }

   public boolean isOpen() {
      boolean var1;
      if (this.getDescriptor().getModality() == Modality.OPEN) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isSealed() {
      boolean var1;
      if (this.getDescriptor().getModality() == Modality.SEALED) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isValue() {
      return this.getDescriptor().isValue();
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append("class ");
      ClassId var3 = this.getClassId();
      FqName var1 = var3.getPackageFqName();
      Intrinsics.checkNotNullExpressionValue(var1, "classId.packageFqName");
      StringBuilder var4;
      String var5;
      if (var1.isRoot()) {
         var5 = "";
      } else {
         var4 = new StringBuilder();
         var4.append(var1.asString());
         var4.append('.');
         var5 = var4.toString();
      }

      String var6 = var3.getRelativeClassName().asString();
      Intrinsics.checkNotNullExpressionValue(var6, "classId.relativeClassName.asString()");
      var6 = StringsKt.replace$default(var6, '.', '$', false, 4, (Object)null);
      var4 = new StringBuilder();
      var4.append(var5);
      var4.append(var6);
      var2.append(var4.toString());
      return var2.toString();
   }

   @Metadata(
      d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0014\u0010N\u001a\u00020<2\n\u0010O\u001a\u0006\u0012\u0002\b\u00030PH\u0002R%\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR%\u0010\u000b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\f\u0010\bR%\u0010\u000e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u000f\u0010\bR!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\n\u001a\u0004\b\u0014\u0010\u0015R-\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00180\u00058FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\n\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\bR%\u0010\u001d\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\n\u001a\u0004\b\u001e\u0010\bR%\u0010 \u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\n\u001a\u0004\b!\u0010\bR%\u0010#\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\n\u001a\u0004\b$\u0010\bR\u001b\u0010&\u001a\u00020'8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\n\u001a\u0004\b(\u0010)R%\u0010+\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\n\u001a\u0004\b,\u0010\bR%\u0010.\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\n\u001a\u0004\b/\u0010\bR%\u00101\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\n\u001a\u0004\b3\u0010\bR#\u00105\u001a\u0004\u0018\u00018\u00008FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b9\u0010:\u0012\u0004\b6\u0010\u001a\u001a\u0004\b7\u00108R\u001d\u0010;\u001a\u0004\u0018\u00010<8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b?\u0010\n\u001a\u0004\b=\u0010>R)\u0010@\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u0000020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bB\u0010\n\u001a\u0004\bA\u0010\u0015R\u001d\u0010C\u001a\u0004\u0018\u00010<8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bE\u0010\n\u001a\u0004\bD\u0010>R!\u0010F\u001a\b\u0012\u0004\u0012\u00020G0\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bI\u0010\n\u001a\u0004\bH\u0010\u0015R!\u0010J\u001a\b\u0012\u0004\u0012\u00020K0\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bM\u0010\n\u001a\u0004\bL\u0010\u0015¨\u0006Q"},
      d2 = {"Lkotlin/reflect/jvm/internal/KClassImpl$Data;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$Data;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "(Lkotlin/reflect/jvm/internal/KClassImpl;)V", "allMembers", "", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "getAllMembers", "()Ljava/util/Collection;", "allMembers$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "allNonStaticMembers", "getAllNonStaticMembers", "allNonStaticMembers$delegate", "allStaticMembers", "getAllStaticMembers", "allStaticMembers$delegate", "annotations", "", "", "getAnnotations", "()Ljava/util/List;", "annotations$delegate", "constructors", "Lkotlin/reflect/KFunction;", "getConstructors$annotations", "()V", "getConstructors", "constructors$delegate", "declaredMembers", "getDeclaredMembers", "declaredMembers$delegate", "declaredNonStaticMembers", "getDeclaredNonStaticMembers", "declaredNonStaticMembers$delegate", "declaredStaticMembers", "getDeclaredStaticMembers", "declaredStaticMembers$delegate", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", "descriptor$delegate", "inheritedNonStaticMembers", "getInheritedNonStaticMembers", "inheritedNonStaticMembers$delegate", "inheritedStaticMembers", "getInheritedStaticMembers", "inheritedStaticMembers$delegate", "nestedClasses", "Lkotlin/reflect/KClass;", "getNestedClasses", "nestedClasses$delegate", "objectInstance", "getObjectInstance$annotations", "getObjectInstance", "()Ljava/lang/Object;", "objectInstance$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;", "qualifiedName", "", "getQualifiedName", "()Ljava/lang/String;", "qualifiedName$delegate", "sealedSubclasses", "getSealedSubclasses", "sealedSubclasses$delegate", "simpleName", "getSimpleName", "simpleName$delegate", "supertypes", "Lkotlin/reflect/KType;", "getSupertypes", "supertypes$delegate", "typeParameters", "Lkotlin/reflect/KTypeParameter;", "getTypeParameters", "typeParameters$delegate", "calculateLocalClassName", "jClass", "Ljava/lang/Class;", "kotlin-reflection"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public final class Data extends KDeclarationContainerImpl.Data {
      static final KProperty<Object>[] $$delegatedProperties;
      private final ReflectProperties.LazySoftVal allMembers$delegate;
      private final ReflectProperties.LazySoftVal allNonStaticMembers$delegate;
      private final ReflectProperties.LazySoftVal allStaticMembers$delegate;
      private final ReflectProperties.LazySoftVal annotations$delegate;
      private final ReflectProperties.LazySoftVal constructors$delegate;
      private final ReflectProperties.LazySoftVal declaredMembers$delegate;
      private final ReflectProperties.LazySoftVal declaredNonStaticMembers$delegate;
      private final ReflectProperties.LazySoftVal declaredStaticMembers$delegate;
      private final ReflectProperties.LazySoftVal descriptor$delegate;
      private final ReflectProperties.LazySoftVal inheritedNonStaticMembers$delegate;
      private final ReflectProperties.LazySoftVal inheritedStaticMembers$delegate;
      private final ReflectProperties.LazySoftVal nestedClasses$delegate;
      private final ReflectProperties.LazyVal objectInstance$delegate;
      private final ReflectProperties.LazySoftVal qualifiedName$delegate;
      private final ReflectProperties.LazySoftVal sealedSubclasses$delegate;
      private final ReflectProperties.LazySoftVal simpleName$delegate;
      private final ReflectProperties.LazySoftVal supertypes$delegate;
      final KClassImpl<T> this$0;
      private final ReflectProperties.LazySoftVal typeParameters$delegate;

      static {
         Class var0 = Data.class;
         $$delegatedProperties = new KProperty[]{(KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "annotations", "getAnnotations()Ljava/util/List;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "simpleName", "getSimpleName()Ljava/lang/String;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "qualifiedName", "getQualifiedName()Ljava/lang/String;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "constructors", "getConstructors()Ljava/util/Collection;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "nestedClasses", "getNestedClasses()Ljava/util/Collection;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "objectInstance", "getObjectInstance()Ljava/lang/Object;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "typeParameters", "getTypeParameters()Ljava/util/List;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "supertypes", "getSupertypes()Ljava/util/List;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "sealedSubclasses", "getSealedSubclasses()Ljava/util/List;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "declaredNonStaticMembers", "getDeclaredNonStaticMembers()Ljava/util/Collection;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "declaredStaticMembers", "getDeclaredStaticMembers()Ljava/util/Collection;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "inheritedNonStaticMembers", "getInheritedNonStaticMembers()Ljava/util/Collection;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "inheritedStaticMembers", "getInheritedStaticMembers()Ljava/util/Collection;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "allNonStaticMembers", "getAllNonStaticMembers()Ljava/util/Collection;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "allStaticMembers", "getAllStaticMembers()Ljava/util/Collection;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "declaredMembers", "getDeclaredMembers()Ljava/util/Collection;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "allMembers", "getAllMembers()Ljava/util/Collection;")))};
      }

      public Data(KClassImpl var1) {
         super();
         this.this$0 = var1;
         this.descriptor$delegate = ReflectProperties.lazySoft((Function0)(new Function0<ClassDescriptor>(var1) {
            final KClassImpl<T> this$0;

            {
               this.this$0 = var1;
            }

            public final ClassDescriptor invoke() {
               ClassId var1 = this.this$0.getClassId();
               RuntimeModuleData var2 = ((Data)this.this$0.getData().invoke()).getModuleData();
               ClassDescriptor var3;
               if (var1.isLocal()) {
                  var3 = var2.getDeserialization().deserializeClass(var1);
               } else {
                  var3 = FindClassInModuleKt.findClassAcrossModuleDependencies(var2.getModule(), var1);
               }

               if (var3 != null) {
                  return var3;
               } else {
                  this.this$0.reportUnresolvedClass();
                  throw null;
               }
            }
         }));
         this.annotations$delegate = ReflectProperties.lazySoft((Function0)(new Function0<List<? extends Annotation>>(this) {
            final KClassImpl<T>.Data this$0;

            {
               this.this$0 = var1;
            }

            public final List<Annotation> invoke() {
               return UtilKt.computeAnnotations((Annotated)this.this$0.getDescriptor());
            }
         }));
         this.simpleName$delegate = ReflectProperties.lazySoft((Function0)(new Function0<String>(var1, this) {
            final KClassImpl<T> this$0;
            final KClassImpl<T>.Data this$1;

            {
               this.this$0 = var1;
               this.this$1 = var2;
            }

            public final String invoke() {
               if (this.this$0.getJClass().isAnonymousClass()) {
                  return null;
               } else {
                  ClassId var1 = this.this$0.getClassId();
                  String var2;
                  if (var1.isLocal()) {
                     var2 = this.this$1.calculateLocalClassName(this.this$0.getJClass());
                  } else {
                     var2 = var1.getShortClassName().asString();
                     Intrinsics.checkNotNullExpressionValue(var2, "classId.shortClassName.asString()");
                  }

                  return var2;
               }
            }
         }));
         this.qualifiedName$delegate = ReflectProperties.lazySoft((Function0)(new Function0<String>(var1) {
            final KClassImpl<T> this$0;

            {
               this.this$0 = var1;
            }

            public final String invoke() {
               boolean var1 = this.this$0.getJClass().isAnonymousClass();
               String var2 = null;
               if (var1) {
                  return null;
               } else {
                  ClassId var3 = this.this$0.getClassId();
                  if (!var3.isLocal()) {
                     var2 = var3.asSingleFqName().asString();
                  }

                  return var2;
               }
            }
         }));
         this.constructors$delegate = ReflectProperties.lazySoft((Function0)(new Function0<List<? extends KFunction<? extends T>>>(var1) {
            final KClassImpl<T> this$0;

            {
               this.this$0 = var1;
            }

            public final List<KFunction<T>> invoke() {
               Iterable var3 = (Iterable)this.this$0.getConstructorDescriptors();
               KClassImpl var1 = this.this$0;
               Collection var2 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
               Iterator var4 = var3.iterator();

               while(var4.hasNext()) {
                  ConstructorDescriptor var5 = (ConstructorDescriptor)var4.next();
                  var2.add((KFunction)(new KFunctionImpl((KDeclarationContainerImpl)var1, (FunctionDescriptor)var5)));
               }

               return (List)var2;
            }
         }));
         this.nestedClasses$delegate = ReflectProperties.lazySoft((Function0)(new Function0<List<? extends KClassImpl<? extends Object>>>(this) {
            final KClassImpl<T>.Data this$0;

            {
               this.this$0 = var1;
            }

            public final List<KClassImpl<? extends Object>> invoke() {
               MemberScope var1 = this.this$0.getDescriptor().getUnsubstitutedInnerClassesScope();
               Intrinsics.checkNotNullExpressionValue(var1, "descriptor.unsubstitutedInnerClassesScope");
               Iterable var2 = (Iterable)ResolutionScope.DefaultImpls.getContributedDescriptors$default((ResolutionScope)var1, (DescriptorKindFilter)null, (Function1)null, 3, (Object)null);
               Collection var4 = (Collection)(new ArrayList());
               Iterator var3 = var2.iterator();

               while(var3.hasNext()) {
                  Object var7 = var3.next();
                  if (!DescriptorUtils.isEnumEntry((DeclarationDescriptor)var7)) {
                     var4.add(var7);
                  }
               }

               Iterable var5 = (Iterable)((List)var4);
               Collection var9 = (Collection)(new ArrayList());
               var3 = var5.iterator();

               while(var3.hasNext()) {
                  DeclarationDescriptor var6 = (DeclarationDescriptor)var3.next();
                  ClassDescriptor var8;
                  if (var6 instanceof ClassDescriptor) {
                     var8 = (ClassDescriptor)var6;
                  } else {
                     var8 = null;
                  }

                  Class var10;
                  if (var8 != null) {
                     var10 = UtilKt.toJavaClass(var8);
                  } else {
                     var10 = null;
                  }

                  KClassImpl var11;
                  if (var10 != null) {
                     var11 = new KClassImpl(var10);
                  } else {
                     var11 = null;
                  }

                  if (var11 != null) {
                     var9.add(var11);
                  }
               }

               return (List)var9;
            }
         }));
         this.objectInstance$delegate = ReflectProperties.lazy((Function0)(new Function0<T>(this, var1) {
            final KClassImpl<T>.Data this$0;
            final KClassImpl<T> this$1;

            {
               this.this$0 = var1;
               this.this$1 = var2;
            }

            public final T invoke() {
               ClassDescriptor var1 = this.this$0.getDescriptor();
               if (var1.getKind() != ClassKind.OBJECT) {
                  return null;
               } else {
                  Field var2;
                  if (var1.isCompanionObject() && !CompanionObjectMappingUtilsKt.isMappedIntrinsicCompanionObject(CompanionObjectMapping.INSTANCE, var1)) {
                     var2 = this.this$1.getJClass().getEnclosingClass().getDeclaredField(var1.getName().asString());
                  } else {
                     var2 = this.this$1.getJClass().getDeclaredField("INSTANCE");
                  }

                  Object var3 = var2.get((Object)null);
                  Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.KClassImpl");
                  return var3;
               }
            }
         }));
         this.typeParameters$delegate = ReflectProperties.lazySoft((Function0)(new Function0<List<? extends KTypeParameterImpl>>(this, var1) {
            final KClassImpl<T>.Data this$0;
            final KClassImpl<T> this$1;

            {
               this.this$0 = var1;
               this.this$1 = var2;
            }

            public final List<KTypeParameterImpl> invoke() {
               List var1 = this.this$0.getDescriptor().getDeclaredTypeParameters();
               Intrinsics.checkNotNullExpressionValue(var1, "descriptor.declaredTypeParameters");
               Iterable var3 = (Iterable)var1;
               KClassImpl var2 = this.this$1;
               Collection var6 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
               Iterator var7 = var3.iterator();

               while(var7.hasNext()) {
                  TypeParameterDescriptor var4 = (TypeParameterDescriptor)var7.next();
                  KTypeParameterOwnerImpl var5 = (KTypeParameterOwnerImpl)var2;
                  Intrinsics.checkNotNullExpressionValue(var4, "descriptor");
                  var6.add(new KTypeParameterImpl(var5, var4));
               }

               return (List)var6;
            }
         }));
         this.supertypes$delegate = ReflectProperties.lazySoft((Function0)(new Function0<List<? extends KTypeImpl>>(this, var1) {
            final KClassImpl<T>.Data this$0;
            final KClassImpl<T> this$1;

            {
               this.this$0 = var1;
               this.this$1 = var2;
            }

            public final List<KTypeImpl> invoke() {
               Collection var5 = this.this$0.getDescriptor().getTypeConstructor().getSupertypes();
               Intrinsics.checkNotNullExpressionValue(var5, "descriptor.typeConstructor.supertypes");
               ArrayList var4 = new ArrayList(var5.size());
               Iterable var7 = (Iterable)var5;
               Data var10 = this.this$0;
               KClassImpl var6 = this.this$1;
               Iterator var14 = var7.iterator();

               while(var14.hasNext()) {
                  Object var9 = var14.next();
                  Collection var8 = (Collection)var4;
                  KotlinType var16 = (KotlinType)var9;
                  Intrinsics.checkNotNullExpressionValue(var16, "kotlinType");
                  var8.add(new KTypeImpl(var16, (Function0)(new Function0<Type>(var16, var10, var6) {
                     final KotlinType $kotlinType;
                     final KClassImpl<T>.Data this$0;
                     final KClassImpl<T> this$1;

                     {
                        this.$kotlinType = var1;
                        this.this$0 = var2;
                        this.this$1 = var3;
                     }

                     public final Type invoke() {
                        ClassifierDescriptor var2 = this.$kotlinType.getConstructor().getDeclarationDescriptor();
                        StringBuilder var3;
                        if (var2 instanceof ClassDescriptor) {
                           Class var6 = UtilKt.toJavaClass((ClassDescriptor)var2);
                           if (var6 != null) {
                              Type var5;
                              if (Intrinsics.areEqual(this.this$1.getJClass().getSuperclass(), var6)) {
                                 var5 = this.this$1.getJClass().getGenericSuperclass();
                                 Intrinsics.checkNotNullExpressionValue(var5, "{\n                      …ass\n                    }");
                              } else {
                                 Class[] var4 = this.this$1.getJClass().getInterfaces();
                                 Intrinsics.checkNotNullExpressionValue(var4, "jClass.interfaces");
                                 int var1 = ArraysKt.indexOf((Object[])var4, var6);
                                 if (var1 < 0) {
                                    var3 = new StringBuilder();
                                    var3.append("No superclass of ");
                                    var3.append(this.this$0);
                                    var3.append(" in Java reflection for ");
                                    var3.append(var2);
                                    throw new KotlinReflectionInternalError(var3.toString());
                                 }

                                 var5 = this.this$1.getJClass().getGenericInterfaces()[var1];
                                 Intrinsics.checkNotNullExpressionValue(var5, "{\n                      …ex]\n                    }");
                              }

                              return var5;
                           } else {
                              var3 = new StringBuilder();
                              var3.append("Unsupported superclass of ");
                              var3.append(this.this$0);
                              var3.append(": ");
                              var3.append(var2);
                              throw new KotlinReflectionInternalError(var3.toString());
                           }
                        } else {
                           var3 = new StringBuilder();
                           var3.append("Supertype not a class: ");
                           var3.append(var2);
                           throw new KotlinReflectionInternalError(var3.toString());
                        }
                     }
                  })));
               }

               var5 = (Collection)var4;
               if (!KotlinBuiltIns.isSpecialClassWithNoSupertypes(this.this$0.getDescriptor())) {
                  boolean var1;
                  label54: {
                     Iterable var11 = (Iterable)var4;
                     boolean var3 = var11 instanceof Collection;
                     boolean var2 = false;
                     if (!var3 || !((Collection)var11).isEmpty()) {
                        Iterator var12 = var11.iterator();

                        while(var12.hasNext()) {
                           ClassKind var15 = DescriptorUtils.getClassDescriptorForType(((KTypeImpl)var12.next()).getType()).getKind();
                           Intrinsics.checkNotNullExpressionValue(var15, "getClassDescriptorForType(it.type).kind");
                           if (var15 != ClassKind.INTERFACE && var15 != ClassKind.ANNOTATION_CLASS) {
                              var1 = false;
                           } else {
                              var1 = true;
                           }

                           if (!var1) {
                              var1 = var2;
                              break label54;
                           }
                        }
                     }

                     var1 = true;
                  }

                  if (var1) {
                     SimpleType var13 = DescriptorUtilsKt.getBuiltIns((DeclarationDescriptor)this.this$0.getDescriptor()).getAnyType();
                     Intrinsics.checkNotNullExpressionValue(var13, "descriptor.builtIns.anyType");
                     var5.add(new KTypeImpl((KotlinType)var13, (Function0)null.INSTANCE));
                  }
               }

               return kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.compact(var4);
            }
         }));
         this.sealedSubclasses$delegate = ReflectProperties.lazySoft((Function0)(new Function0<List<? extends KClassImpl<? extends T>>>(this) {
            final KClassImpl<T>.Data this$0;

            {
               this.this$0 = var1;
            }

            public final List<KClassImpl<? extends T>> invoke() {
               Collection var1 = this.this$0.getDescriptor().getSealedSubclasses();
               Intrinsics.checkNotNullExpressionValue(var1, "descriptor.sealedSubclasses");
               Iterable var4 = (Iterable)var1;
               Collection var2 = (Collection)(new ArrayList());
               Iterator var3 = var4.iterator();

               while(var3.hasNext()) {
                  ClassDescriptor var5 = (ClassDescriptor)var3.next();
                  Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                  Class var6 = UtilKt.toJavaClass(var5);
                  KClassImpl var7;
                  if (var6 != null) {
                     var7 = new KClassImpl(var6);
                  } else {
                     var7 = null;
                  }

                  if (var7 != null) {
                     var2.add(var7);
                  }
               }

               return (List)var2;
            }
         }));
         this.declaredNonStaticMembers$delegate = ReflectProperties.lazySoft((Function0)(new Function0<Collection<? extends KCallableImpl<?>>>(var1) {
            final KClassImpl<T> this$0;

            {
               this.this$0 = var1;
            }

            public final Collection<KCallableImpl<?>> invoke() {
               KClassImpl var1 = this.this$0;
               return var1.getMembers(var1.getMemberScope$kotlin_reflection(), KDeclarationContainerImpl.MemberBelonginess.DECLARED);
            }
         }));
         this.declaredStaticMembers$delegate = ReflectProperties.lazySoft((Function0)(new Function0<Collection<? extends KCallableImpl<?>>>(var1) {
            final KClassImpl<T> this$0;

            {
               this.this$0 = var1;
            }

            public final Collection<KCallableImpl<?>> invoke() {
               KClassImpl var1 = this.this$0;
               return var1.getMembers(var1.getStaticScope$kotlin_reflection(), KDeclarationContainerImpl.MemberBelonginess.DECLARED);
            }
         }));
         this.inheritedNonStaticMembers$delegate = ReflectProperties.lazySoft((Function0)(new Function0<Collection<? extends KCallableImpl<?>>>(var1) {
            final KClassImpl<T> this$0;

            {
               this.this$0 = var1;
            }

            public final Collection<KCallableImpl<?>> invoke() {
               KClassImpl var1 = this.this$0;
               return var1.getMembers(var1.getMemberScope$kotlin_reflection(), KDeclarationContainerImpl.MemberBelonginess.INHERITED);
            }
         }));
         this.inheritedStaticMembers$delegate = ReflectProperties.lazySoft((Function0)(new Function0<Collection<? extends KCallableImpl<?>>>(var1) {
            final KClassImpl<T> this$0;

            {
               this.this$0 = var1;
            }

            public final Collection<KCallableImpl<?>> invoke() {
               KClassImpl var1 = this.this$0;
               return var1.getMembers(var1.getStaticScope$kotlin_reflection(), KDeclarationContainerImpl.MemberBelonginess.INHERITED);
            }
         }));
         this.allNonStaticMembers$delegate = ReflectProperties.lazySoft((Function0)(new Function0<List<? extends KCallableImpl<?>>>(this) {
            final KClassImpl<T>.Data this$0;

            {
               this.this$0 = var1;
            }

            public final List<KCallableImpl<?>> invoke() {
               return CollectionsKt.plus(this.this$0.getDeclaredNonStaticMembers(), (Iterable)this.this$0.getInheritedNonStaticMembers());
            }
         }));
         this.allStaticMembers$delegate = ReflectProperties.lazySoft((Function0)(new Function0<List<? extends KCallableImpl<?>>>(this) {
            final KClassImpl<T>.Data this$0;

            {
               this.this$0 = var1;
            }

            public final List<KCallableImpl<?>> invoke() {
               return CollectionsKt.plus(this.this$0.getDeclaredStaticMembers(), (Iterable)this.this$0.getInheritedStaticMembers());
            }
         }));
         this.declaredMembers$delegate = ReflectProperties.lazySoft((Function0)(new Function0<List<? extends KCallableImpl<?>>>(this) {
            final KClassImpl<T>.Data this$0;

            {
               this.this$0 = var1;
            }

            public final List<KCallableImpl<?>> invoke() {
               return CollectionsKt.plus(this.this$0.getDeclaredNonStaticMembers(), (Iterable)this.this$0.getDeclaredStaticMembers());
            }
         }));
         this.allMembers$delegate = ReflectProperties.lazySoft((Function0)(new Function0<List<? extends KCallableImpl<?>>>(this) {
            final KClassImpl<T>.Data this$0;

            {
               this.this$0 = var1;
            }

            public final List<KCallableImpl<?>> invoke() {
               return CollectionsKt.plus(this.this$0.getAllNonStaticMembers(), (Iterable)this.this$0.getAllStaticMembers());
            }
         }));
      }

      private final String calculateLocalClassName(Class<?> var1) {
         String var2 = var1.getSimpleName();
         Method var3 = var1.getEnclosingMethod();
         StringBuilder var4;
         if (var3 != null) {
            Intrinsics.checkNotNullExpressionValue(var2, "name");
            var4 = new StringBuilder();
            var4.append(var3.getName());
            var4.append('$');
            return StringsKt.substringAfter$default(var2, var4.toString(), (String)null, 2, (Object)null);
         } else {
            Constructor var5 = var1.getEnclosingConstructor();
            if (var5 != null) {
               Intrinsics.checkNotNullExpressionValue(var2, "name");
               var4 = new StringBuilder();
               var4.append(var5.getName());
               var4.append('$');
               return StringsKt.substringAfter$default(var2, var4.toString(), (String)null, 2, (Object)null);
            } else {
               Intrinsics.checkNotNullExpressionValue(var2, "name");
               return StringsKt.substringAfter$default(var2, '$', (String)null, 2, (Object)null);
            }
         }
      }

      private final Collection<KCallableImpl<?>> getDeclaredStaticMembers() {
         Object var1 = this.declaredStaticMembers$delegate.getValue(this, $$delegatedProperties[11]);
         Intrinsics.checkNotNullExpressionValue(var1, "<get-declaredStaticMembers>(...)");
         return (Collection)var1;
      }

      private final Collection<KCallableImpl<?>> getInheritedNonStaticMembers() {
         Object var1 = this.inheritedNonStaticMembers$delegate.getValue(this, $$delegatedProperties[12]);
         Intrinsics.checkNotNullExpressionValue(var1, "<get-inheritedNonStaticMembers>(...)");
         return (Collection)var1;
      }

      private final Collection<KCallableImpl<?>> getInheritedStaticMembers() {
         Object var1 = this.inheritedStaticMembers$delegate.getValue(this, $$delegatedProperties[13]);
         Intrinsics.checkNotNullExpressionValue(var1, "<get-inheritedStaticMembers>(...)");
         return (Collection)var1;
      }

      public final Collection<KCallableImpl<?>> getAllMembers() {
         Object var1 = this.allMembers$delegate.getValue(this, $$delegatedProperties[17]);
         Intrinsics.checkNotNullExpressionValue(var1, "<get-allMembers>(...)");
         return (Collection)var1;
      }

      public final Collection<KCallableImpl<?>> getAllNonStaticMembers() {
         Object var1 = this.allNonStaticMembers$delegate.getValue(this, $$delegatedProperties[14]);
         Intrinsics.checkNotNullExpressionValue(var1, "<get-allNonStaticMembers>(...)");
         return (Collection)var1;
      }

      public final Collection<KCallableImpl<?>> getAllStaticMembers() {
         Object var1 = this.allStaticMembers$delegate.getValue(this, $$delegatedProperties[15]);
         Intrinsics.checkNotNullExpressionValue(var1, "<get-allStaticMembers>(...)");
         return (Collection)var1;
      }

      public final List<Annotation> getAnnotations() {
         Object var1 = this.annotations$delegate.getValue(this, $$delegatedProperties[1]);
         Intrinsics.checkNotNullExpressionValue(var1, "<get-annotations>(...)");
         return (List)var1;
      }

      public final Collection<KFunction<T>> getConstructors() {
         Object var1 = this.constructors$delegate.getValue(this, $$delegatedProperties[4]);
         Intrinsics.checkNotNullExpressionValue(var1, "<get-constructors>(...)");
         return (Collection)var1;
      }

      public final Collection<KCallableImpl<?>> getDeclaredMembers() {
         Object var1 = this.declaredMembers$delegate.getValue(this, $$delegatedProperties[16]);
         Intrinsics.checkNotNullExpressionValue(var1, "<get-declaredMembers>(...)");
         return (Collection)var1;
      }

      public final Collection<KCallableImpl<?>> getDeclaredNonStaticMembers() {
         Object var1 = this.declaredNonStaticMembers$delegate.getValue(this, $$delegatedProperties[10]);
         Intrinsics.checkNotNullExpressionValue(var1, "<get-declaredNonStaticMembers>(...)");
         return (Collection)var1;
      }

      public final ClassDescriptor getDescriptor() {
         Object var1 = this.descriptor$delegate.getValue(this, $$delegatedProperties[0]);
         Intrinsics.checkNotNullExpressionValue(var1, "<get-descriptor>(...)");
         return (ClassDescriptor)var1;
      }

      public final Collection<KClass<?>> getNestedClasses() {
         Object var1 = this.nestedClasses$delegate.getValue(this, $$delegatedProperties[5]);
         Intrinsics.checkNotNullExpressionValue(var1, "<get-nestedClasses>(...)");
         return (Collection)var1;
      }

      public final T getObjectInstance() {
         return this.objectInstance$delegate.getValue(this, $$delegatedProperties[6]);
      }

      public final String getQualifiedName() {
         return (String)this.qualifiedName$delegate.getValue(this, $$delegatedProperties[3]);
      }

      public final List<KClass<? extends T>> getSealedSubclasses() {
         Object var1 = this.sealedSubclasses$delegate.getValue(this, $$delegatedProperties[9]);
         Intrinsics.checkNotNullExpressionValue(var1, "<get-sealedSubclasses>(...)");
         return (List)var1;
      }

      public final String getSimpleName() {
         return (String)this.simpleName$delegate.getValue(this, $$delegatedProperties[2]);
      }

      public final List<KType> getSupertypes() {
         Object var1 = this.supertypes$delegate.getValue(this, $$delegatedProperties[8]);
         Intrinsics.checkNotNullExpressionValue(var1, "<get-supertypes>(...)");
         return (List)var1;
      }

      public final List<KTypeParameter> getTypeParameters() {
         Object var1 = this.typeParameters$delegate.getValue(this, $$delegatedProperties[7]);
         Intrinsics.checkNotNullExpressionValue(var1, "<get-typeParameters>(...)");
         return (List)var1;
      }
   }

   // $FF: synthetic class
   @Metadata(
      k = 3,
      mv = {1, 7, 1},
      xi = 48
   )
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[KotlinClassHeader.Kind.values().length];
         var0[KotlinClassHeader.Kind.FILE_FACADE.ordinal()] = 1;
         var0[KotlinClassHeader.Kind.MULTIFILE_CLASS.ordinal()] = 2;
         var0[KotlinClassHeader.Kind.MULTIFILE_CLASS_PART.ordinal()] = 3;
         var0[KotlinClassHeader.Kind.SYNTHETIC_CLASS.ordinal()] = 4;
         var0[KotlinClassHeader.Kind.UNKNOWN.ordinal()] = 5;
         var0[KotlinClassHeader.Kind.CLASS.ordinal()] = 6;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
