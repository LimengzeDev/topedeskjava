package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorBase;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EmptyPackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.ClassTypeConstructorImpl;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public final class NotFoundClasses {
   private final MemoizedFunctionToNotNull<ClassRequest, ClassDescriptor> classes;
   private final ModuleDescriptor module;
   private final MemoizedFunctionToNotNull<FqName, PackageFragmentDescriptor> packageFragments;
   private final StorageManager storageManager;

   public NotFoundClasses(StorageManager var1, ModuleDescriptor var2) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "module");
      super();
      this.storageManager = var1;
      this.module = var2;
      this.packageFragments = var1.createMemoizedFunction((Function1)(new Function1<FqName, PackageFragmentDescriptor>(this) {
         final NotFoundClasses this$0;

         {
            this.this$0 = var1;
         }

         public final PackageFragmentDescriptor invoke(FqName var1) {
            Intrinsics.checkNotNullParameter(var1, "fqName");
            return (PackageFragmentDescriptor)(new EmptyPackageFragmentDescriptor(this.this$0.module, var1));
         }
      }));
      this.classes = var1.createMemoizedFunction((Function1)(new Function1<ClassRequest, ClassDescriptor>(this) {
         final NotFoundClasses this$0;

         {
            this.this$0 = var1;
         }

         public final ClassDescriptor invoke(ClassRequest var1) {
            Intrinsics.checkNotNullParameter(var1, "<name for destructuring parameter 0>");
            ClassId var4 = var1.component1();
            List var5 = var1.component2();
            if (var4.isLocal()) {
               StringBuilder var12 = new StringBuilder();
               var12.append("Unresolved local class: ");
               var12.append(var4);
               throw new UnsupportedOperationException(var12.toString());
            } else {
               ClassOrPackageFragmentDescriptor var10;
               label20: {
                  ClassId var7 = var4.getOuterClassId();
                  if (var7 != null) {
                     ClassDescriptor var8 = this.this$0.getClass(var7, CollectionsKt.drop((Iterable)var5, 1));
                     if (var8 != null) {
                        var10 = (ClassOrPackageFragmentDescriptor)var8;
                        break label20;
                     }
                  }

                  MemoizedFunctionToNotNull var6 = this.this$0.packageFragments;
                  FqName var9 = var4.getPackageFqName();
                  Intrinsics.checkNotNullExpressionValue(var9, "classId.packageFqName");
                  var10 = (ClassOrPackageFragmentDescriptor)var6.invoke(var9);
               }

               boolean var3 = var4.isNestedClass();
               StorageManager var15 = this.this$0.storageManager;
               DeclarationDescriptor var11 = (DeclarationDescriptor)var10;
               Name var13 = var4.getShortClassName();
               Intrinsics.checkNotNullExpressionValue(var13, "classId.shortClassName");
               Integer var14 = (Integer)CollectionsKt.firstOrNull(var5);
               int var2;
               if (var14 != null) {
                  var2 = var14;
               } else {
                  var2 = 0;
               }

               return (ClassDescriptor)(new MockClassDescriptor(var15, var11, var13, var3, var2));
            }
         }
      }));
   }

   public final ClassDescriptor getClass(ClassId var1, List<Integer> var2) {
      Intrinsics.checkNotNullParameter(var1, "classId");
      Intrinsics.checkNotNullParameter(var2, "typeParametersCount");
      return (ClassDescriptor)this.classes.invoke(new ClassRequest(var1, var2));
   }

   private static final class ClassRequest {
      private final ClassId classId;
      private final List<Integer> typeParametersCount;

      public ClassRequest(ClassId var1, List<Integer> var2) {
         Intrinsics.checkNotNullParameter(var1, "classId");
         Intrinsics.checkNotNullParameter(var2, "typeParametersCount");
         super();
         this.classId = var1;
         this.typeParametersCount = var2;
      }

      public final ClassId component1() {
         return this.classId;
      }

      public final List<Integer> component2() {
         return this.typeParametersCount;
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof ClassRequest)) {
            return false;
         } else {
            ClassRequest var2 = (ClassRequest)var1;
            if (!Intrinsics.areEqual(this.classId, var2.classId)) {
               return false;
            } else {
               return Intrinsics.areEqual(this.typeParametersCount, var2.typeParametersCount);
            }
         }
      }

      public int hashCode() {
         return this.classId.hashCode() * 31 + this.typeParametersCount.hashCode();
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("ClassRequest(classId=");
         var1.append(this.classId);
         var1.append(", typeParametersCount=");
         var1.append(this.typeParametersCount);
         var1.append(')');
         return var1.toString();
      }
   }

   public static final class MockClassDescriptor extends ClassDescriptorBase {
      private final List<TypeParameterDescriptor> declaredTypeParameters;
      private final boolean isInner;
      private final ClassTypeConstructorImpl typeConstructor;

      public MockClassDescriptor(StorageManager var1, DeclarationDescriptor var2, Name var3, boolean var4, int var5) {
         Intrinsics.checkNotNullParameter(var1, "storageManager");
         Intrinsics.checkNotNullParameter(var2, "container");
         Intrinsics.checkNotNullParameter(var3, "name");
         super(var1, var2, var3, SourceElement.NO_SOURCE, false);
         this.isInner = var4;
         Iterable var11 = (Iterable)RangesKt.until(0, var5);
         Collection var10 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var11, 10)));
         Iterator var7 = var11.iterator();

         while(var7.hasNext()) {
            var5 = ((IntIterator)var7).nextInt();
            DeclarationDescriptor var12 = (DeclarationDescriptor)this;
            Annotations var8 = Annotations.Companion.getEMPTY();
            Variance var6 = Variance.INVARIANT;
            StringBuilder var9 = new StringBuilder();
            var9.append('T');
            var9.append(var5);
            var10.add(TypeParameterDescriptorImpl.createWithDefaultBound(var12, var8, false, var6, Name.identifier(var9.toString()), var5, var1));
         }

         this.declaredTypeParameters = (List)var10;
         this.typeConstructor = new ClassTypeConstructorImpl((ClassDescriptor)this, TypeParameterUtilsKt.computeConstructorTypeParameters((ClassifierDescriptorWithTypeParameters)this), (Collection)SetsKt.setOf(DescriptorUtilsKt.getModule((DeclarationDescriptor)this).getBuiltIns().getAnyType()), var1);
      }

      public Annotations getAnnotations() {
         return Annotations.Companion.getEMPTY();
      }

      public ClassDescriptor getCompanionObjectDescriptor() {
         return null;
      }

      public Collection<ClassConstructorDescriptor> getConstructors() {
         return (Collection)SetsKt.emptySet();
      }

      public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
         return this.declaredTypeParameters;
      }

      public ClassKind getKind() {
         return ClassKind.CLASS;
      }

      public Modality getModality() {
         return Modality.FINAL;
      }

      public Collection<ClassDescriptor> getSealedSubclasses() {
         return (Collection)CollectionsKt.emptyList();
      }

      public MemberScope.Empty getStaticScope() {
         return MemberScope.Empty.INSTANCE;
      }

      public ClassTypeConstructorImpl getTypeConstructor() {
         return this.typeConstructor;
      }

      protected MemberScope.Empty getUnsubstitutedMemberScope(KotlinTypeRefiner var1) {
         Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
         return MemberScope.Empty.INSTANCE;
      }

      public ClassConstructorDescriptor getUnsubstitutedPrimaryConstructor() {
         return null;
      }

      public ValueClassRepresentation<SimpleType> getValueClassRepresentation() {
         return null;
      }

      public DescriptorVisibility getVisibility() {
         DescriptorVisibility var1 = DescriptorVisibilities.PUBLIC;
         Intrinsics.checkNotNullExpressionValue(var1, "PUBLIC");
         return var1;
      }

      public boolean isActual() {
         return false;
      }

      public boolean isCompanionObject() {
         return false;
      }

      public boolean isData() {
         return false;
      }

      public boolean isExpect() {
         return false;
      }

      public boolean isExternal() {
         return false;
      }

      public boolean isFun() {
         return false;
      }

      public boolean isInline() {
         return false;
      }

      public boolean isInner() {
         return this.isInner;
      }

      public boolean isValue() {
         return false;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("class ");
         var1.append(this.getName());
         var1.append(" (not found)");
         return var1.toString();
      }
   }
}
