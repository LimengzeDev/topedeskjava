package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinder;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinderKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.utils.FunctionsKt;

public final class LazyJavaPackageScope extends LazyJavaStaticScope {
   private final MemoizedFunctionToNullable<FindClassRequest, ClassDescriptor> classes;
   private final JavaPackage jPackage;
   private final NullableLazyValue<Set<String>> knownClassNamesInPackage;
   private final LazyJavaPackageFragment ownerDescriptor;

   public LazyJavaPackageScope(LazyJavaResolverContext var1, JavaPackage var2, LazyJavaPackageFragment var3) {
      Intrinsics.checkNotNullParameter(var1, "c");
      Intrinsics.checkNotNullParameter(var2, "jPackage");
      Intrinsics.checkNotNullParameter(var3, "ownerDescriptor");
      super(var1);
      this.jPackage = var2;
      this.ownerDescriptor = var3;
      this.knownClassNamesInPackage = var1.getStorageManager().createNullableLazyValue((Function0)(new Function0<Set<? extends String>>(var1, this) {
         final LazyJavaResolverContext $c;
         final LazyJavaPackageScope this$0;

         {
            this.$c = var1;
            this.this$0 = var2;
         }

         public final Set<String> invoke() {
            return this.$c.getComponents().getFinder().knownClassNamesInPackage(this.this$0.getOwnerDescriptor().getFqName());
         }
      }));
      this.classes = var1.getStorageManager().createMemoizedFunctionWithNullableValues((Function1)(new Function1<FindClassRequest, ClassDescriptor>(this, var1) {
         final LazyJavaResolverContext $c;
         final LazyJavaPackageScope this$0;

         {
            this.this$0 = var1;
            this.$c = var2;
         }

         public final ClassDescriptor invoke(FindClassRequest var1) {
            Intrinsics.checkNotNullParameter(var1, "request");
            ClassId var7 = new ClassId(this.this$0.getOwnerDescriptor().getFqName(), var1.getName());
            KotlinClassFinder.Result var2;
            if (var1.getJavaClass() != null) {
               var2 = this.$c.getComponents().getKotlinClassFinder().findKotlinClassOrContent(var1.getJavaClass());
            } else {
               var2 = this.$c.getComponents().getKotlinClassFinder().findKotlinClassOrContent(var7);
            }

            Object var6 = null;
            Object var5 = null;
            KotlinJvmBinaryClass var3;
            if (var2 != null) {
               var3 = var2.toKotlinJvmBinaryClass();
            } else {
               var3 = null;
            }

            ClassId var4;
            if (var3 != null) {
               var4 = var3.getClassId();
            } else {
               var4 = null;
            }

            if (var4 != null && (var4.isNestedClass() || var4.isLocal())) {
               return null;
            } else {
               KotlinClassLookupResult var14 = this.this$0.resolveKotlinBinaryClass(var3);
               ClassDescriptor var8;
               if (var14 instanceof KotlinClassLookupResult.Found) {
                  var8 = ((KotlinClassLookupResult.Found)var14).getDescriptor();
               } else if (var14 instanceof KotlinClassLookupResult.SyntheticClass) {
                  var8 = (ClassDescriptor)var6;
               } else {
                  if (!(var14 instanceof KotlinClassLookupResult.NotFound)) {
                     throw new NoWhenBranchMatchedException();
                  }

                  JavaClass var16 = var1.getJavaClass();
                  JavaClass var9 = var16;
                  if (var16 == null) {
                     byte[] var13;
                     JavaClassFinder var17;
                     label69: {
                        var17 = this.$c.getComponents().getFinder();
                        if (var2 != null) {
                           KotlinClassFinder.Result var10 = var2;
                           if (!(var2 instanceof KotlinClassFinder.Result.ClassFileContent)) {
                              var10 = null;
                           }

                           KotlinClassFinder.Result.ClassFileContent var12 = (KotlinClassFinder.Result.ClassFileContent)var10;
                           if (var12 != null) {
                              var13 = var12.getContent();
                              break label69;
                           }
                        }

                        var13 = null;
                     }

                     var9 = var17.findClass(new JavaClassFinder.Request(var7, var13, (JavaClass)null, 4, (DefaultConstructorMarker)null));
                  }

                  LightClassOriginKind var11;
                  if (var9 != null) {
                     var11 = var9.getLightClassOriginKind();
                  } else {
                     var11 = null;
                  }

                  if (var11 == LightClassOriginKind.BINARY) {
                     StringBuilder var18 = new StringBuilder();
                     var18.append("Couldn't find kotlin binary class for light class created by kotlin binary file\nJavaClass: ");
                     var18.append(var9);
                     var18.append("\nClassId: ");
                     var18.append(var7);
                     var18.append("\nfindKotlinClass(JavaClass) = ");
                     var18.append(KotlinClassFinderKt.findKotlinClass(this.$c.getComponents().getKotlinClassFinder(), var9));
                     var18.append("\nfindKotlinClass(ClassId) = ");
                     var18.append(KotlinClassFinderKt.findKotlinClass(this.$c.getComponents().getKotlinClassFinder(), var7));
                     var18.append('\n');
                     throw new IllegalStateException(var18.toString());
                  }

                  FqName var15;
                  if (var9 != null) {
                     var15 = var9.getFqName();
                  } else {
                     var15 = null;
                  }

                  LazyJavaClassDescriptor var19 = (LazyJavaClassDescriptor)var5;
                  if (var15 != null) {
                     var19 = (LazyJavaClassDescriptor)var5;
                     if (!var15.isRoot()) {
                        if (!Intrinsics.areEqual(var15.parent(), this.this$0.getOwnerDescriptor().getFqName())) {
                           var19 = (LazyJavaClassDescriptor)var5;
                        } else {
                           var19 = new LazyJavaClassDescriptor(this.$c, (DeclarationDescriptor)this.this$0.getOwnerDescriptor(), var9, (ClassDescriptor)null, 8, (DefaultConstructorMarker)null);
                           this.$c.getComponents().getJavaClassesTracker().reportClass((JavaClassDescriptor)var19);
                        }
                     }
                  }

                  var8 = (ClassDescriptor)var19;
               }

               return var8;
            }
         }
      }));
   }

   private final ClassDescriptor findClassifier(Name var1, JavaClass var2) {
      if (!SpecialNames.INSTANCE.isSafeIdentifier(var1)) {
         return null;
      } else {
         Set var3 = (Set)this.knownClassNamesInPackage.invoke();
         return var2 == null && var3 != null && !var3.contains(var1.asString()) ? null : (ClassDescriptor)this.classes.invoke(new FindClassRequest(var1, var2));
      }
   }

   private final KotlinClassLookupResult resolveKotlinBinaryClass(KotlinJvmBinaryClass var1) {
      KotlinClassLookupResult var2;
      if (var1 == null) {
         var2 = (KotlinClassLookupResult)LazyJavaPackageScope.KotlinClassLookupResult.NotFound.INSTANCE;
      } else if (var1.getClassHeader().getKind() == KotlinClassHeader.Kind.CLASS) {
         ClassDescriptor var3 = this.getC().getComponents().getDeserializedDescriptorResolver().resolveClass(var1);
         if (var3 != null) {
            var2 = (KotlinClassLookupResult)(new KotlinClassLookupResult.Found(var3));
         } else {
            var2 = (KotlinClassLookupResult)LazyJavaPackageScope.KotlinClassLookupResult.NotFound.INSTANCE;
         }
      } else {
         var2 = (KotlinClassLookupResult)LazyJavaPackageScope.KotlinClassLookupResult.SyntheticClass.INSTANCE;
      }

      return var2;
   }

   protected Set<Name> computeClassNames(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      if (!var1.acceptsKinds(DescriptorKindFilter.Companion.getNON_SINGLETON_CLASSIFIERS_MASK())) {
         return SetsKt.emptySet();
      } else {
         Set var4 = (Set)this.knownClassNamesInPackage.invoke();
         if (var4 == null) {
            JavaPackage var3 = this.jPackage;
            Function1 var6 = var2;
            if (var2 == null) {
               var6 = FunctionsKt.alwaysTrue();
            }

            Iterable var9 = (Iterable)var3.getClasses(var6);
            Collection var10 = (Collection)(new LinkedHashSet());
            Iterator var11 = var9.iterator();

            while(var11.hasNext()) {
               JavaClass var12 = (JavaClass)var11.next();
               Name var13;
               if (var12.getLightClassOriginKind() == LightClassOriginKind.SOURCE) {
                  var13 = null;
               } else {
                  var13 = var12.getName();
               }

               if (var13 != null) {
                  var10.add(var13);
               }
            }

            return (Set)var10;
         } else {
            Iterable var7 = (Iterable)var4;
            Collection var5 = (Collection)(new HashSet());
            Iterator var8 = var7.iterator();

            while(var8.hasNext()) {
               var5.add(Name.identifier((String)var8.next()));
            }

            return (Set)var5;
         }
      }
   }

   protected Set<Name> computeFunctionNames(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      return SetsKt.emptySet();
   }

   protected DeclaredMemberIndex computeMemberIndex() {
      return (DeclaredMemberIndex)DeclaredMemberIndex.Empty.INSTANCE;
   }

   protected void computeNonDeclaredFunctions(Collection<SimpleFunctionDescriptor> var1, Name var2) {
      Intrinsics.checkNotNullParameter(var1, "result");
      Intrinsics.checkNotNullParameter(var2, "name");
   }

   protected Set<Name> computePropertyNames(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      return SetsKt.emptySet();
   }

   public final ClassDescriptor findClassifierByJavaClass$descriptors_jvm(JavaClass var1) {
      Intrinsics.checkNotNullParameter(var1, "javaClass");
      return this.findClassifier(var1.getName(), var1);
   }

   public ClassDescriptor getContributedClassifier(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      return this.findClassifier(var1, (JavaClass)null);
   }

   public Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      Collection var7;
      if (!var1.acceptsKinds(DescriptorKindFilter.Companion.getCLASSIFIERS_MASK() | DescriptorKindFilter.Companion.getNON_SINGLETON_CLASSIFIERS_MASK())) {
         var7 = (Collection)CollectionsKt.emptyList();
      } else {
         Iterable var4 = (Iterable)this.getAllDescriptors().invoke();
         var7 = (Collection)(new ArrayList());
         Iterator var5 = var4.iterator();

         while(var5.hasNext()) {
            boolean var3;
            Object var8;
            label22: {
               var8 = var5.next();
               DeclarationDescriptor var6 = (DeclarationDescriptor)var8;
               if (var6 instanceof ClassDescriptor) {
                  Name var9 = ((ClassDescriptor)var6).getName();
                  Intrinsics.checkNotNullExpressionValue(var9, "it.name");
                  if ((Boolean)var2.invoke(var9)) {
                     var3 = true;
                     break label22;
                  }
               }

               var3 = false;
            }

            if (var3) {
               var7.add(var8);
            }
         }

         var7 = (Collection)((List)var7);
      }

      return var7;
   }

   public Collection<PropertyDescriptor> getContributedVariables(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      return (Collection)CollectionsKt.emptyList();
   }

   protected LazyJavaPackageFragment getOwnerDescriptor() {
      return this.ownerDescriptor;
   }

   private static final class FindClassRequest {
      private final JavaClass javaClass;
      private final Name name;

      public FindClassRequest(Name var1, JavaClass var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         super();
         this.name = var1;
         this.javaClass = var2;
      }

      public boolean equals(Object var1) {
         boolean var2;
         if (var1 instanceof FindClassRequest && Intrinsics.areEqual(this.name, ((FindClassRequest)var1).name)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public final JavaClass getJavaClass() {
         return this.javaClass;
      }

      public final Name getName() {
         return this.name;
      }

      public int hashCode() {
         return this.name.hashCode();
      }
   }

   private abstract static class KotlinClassLookupResult {
      private KotlinClassLookupResult() {
      }

      // $FF: synthetic method
      public KotlinClassLookupResult(DefaultConstructorMarker var1) {
         this();
      }

      public static final class Found extends KotlinClassLookupResult {
         private final ClassDescriptor descriptor;

         public Found(ClassDescriptor var1) {
            Intrinsics.checkNotNullParameter(var1, "descriptor");
            super((DefaultConstructorMarker)null);
            this.descriptor = var1;
         }

         public final ClassDescriptor getDescriptor() {
            return this.descriptor;
         }
      }

      public static final class NotFound extends KotlinClassLookupResult {
         public static final NotFound INSTANCE = new NotFound();

         private NotFound() {
            super((DefaultConstructorMarker)null);
         }
      }

      public static final class SyntheticClass extends KotlinClassLookupResult {
         public static final SyntheticClass INSTANCE = new SyntheticClass();

         private SyntheticClass() {
            super((DefaultConstructorMarker)null);
         }
      }
   }
}
