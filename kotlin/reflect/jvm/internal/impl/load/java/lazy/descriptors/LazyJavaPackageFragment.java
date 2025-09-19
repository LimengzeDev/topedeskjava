package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassOrPackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PackageFragmentDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotationsKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameterListOwner;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinderKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryPackageSourceElement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.PackagePartProvider;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;

public final class LazyJavaPackageFragment extends PackageFragmentDescriptorImpl {
   static final KProperty<Object>[] $$delegatedProperties;
   private final Annotations annotations;
   private final NotNullLazyValue binaryClasses$delegate;
   private final LazyJavaResolverContext c;
   private final JavaPackage jPackage;
   private final NotNullLazyValue partToFacade$delegate;
   private final JvmPackageScope scope;
   private final NotNullLazyValue<List<FqName>> subPackages;

   static {
      Class var0 = LazyJavaPackageFragment.class;
      $$delegatedProperties = new KProperty[]{(KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "binaryClasses", "getBinaryClasses$descriptors_jvm()Ljava/util/Map;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "partToFacade", "getPartToFacade()Ljava/util/HashMap;")))};
   }

   public LazyJavaPackageFragment(LazyJavaResolverContext var1, JavaPackage var2) {
      Intrinsics.checkNotNullParameter(var1, "outerContext");
      Intrinsics.checkNotNullParameter(var2, "jPackage");
      super(var1.getModule(), var2.getFqName());
      this.jPackage = var2;
      LazyJavaResolverContext var3 = ContextKt.childForClassOrPackage$default(var1, (ClassOrPackageFragmentDescriptor)this, (JavaTypeParameterListOwner)null, 0, 6, (Object)null);
      this.c = var3;
      this.binaryClasses$delegate = var3.getStorageManager().createLazyValue((Function0)(new Function0<Map<String, ? extends KotlinJvmBinaryClass>>(this) {
         final LazyJavaPackageFragment this$0;

         {
            this.this$0 = var1;
         }

         public final Map<String, KotlinJvmBinaryClass> invoke() {
            PackagePartProvider var1 = this.this$0.c.getComponents().getPackagePartProvider();
            String var2 = this.this$0.getFqName().asString();
            Intrinsics.checkNotNullExpressionValue(var2, "fqName.asString()");
            Iterable var7 = (Iterable)var1.findPackageParts(var2);
            LazyJavaPackageFragment var3 = this.this$0;
            Collection var10 = (Collection)(new ArrayList());
            Iterator var4 = var7.iterator();

            while(var4.hasNext()) {
               String var8 = (String)var4.next();
               ClassId var5 = ClassId.topLevel(JvmClassName.byInternalName(var8).getFqNameForTopLevelClassMaybeWithDollars());
               Intrinsics.checkNotNullExpressionValue(var5, "topLevel(JvmClassName.by…velClassMaybeWithDollars)");
               KotlinJvmBinaryClass var6 = KotlinClassFinderKt.findKotlinClass(var3.c.getComponents().getKotlinClassFinder(), var5);
               Pair var9;
               if (var6 != null) {
                  var9 = TuplesKt.to(var8, var6);
               } else {
                  var9 = null;
               }

               if (var9 != null) {
                  var10.add(var9);
               }
            }

            return MapsKt.toMap((Iterable)((List)var10));
         }
      }));
      this.scope = new JvmPackageScope(var3, var2, this);
      this.subPackages = var3.getStorageManager().createRecursionTolerantLazyValue((Function0)(new Function0<List<? extends FqName>>(this) {
         final LazyJavaPackageFragment this$0;

         {
            this.this$0 = var1;
         }

         public final List<FqName> invoke() {
            Iterable var2 = (Iterable)this.this$0.jPackage.getSubPackages();
            Collection var1 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
            Iterator var3 = var2.iterator();

            while(var3.hasNext()) {
               var1.add(((JavaPackage)var3.next()).getFqName());
            }

            return (List)var1;
         }
      }), CollectionsKt.emptyList());
      Annotations var4;
      if (var3.getComponents().getJavaTypeEnhancementState().getDisabledDefaultAnnotations()) {
         var4 = Annotations.Companion.getEMPTY();
      } else {
         var4 = LazyJavaAnnotationsKt.resolveAnnotations(var3, (JavaAnnotationOwner)var2);
      }

      this.annotations = var4;
      this.partToFacade$delegate = var3.getStorageManager().createLazyValue((Function0)(new Function0<HashMap<JvmClassName, JvmClassName>>(this) {
         final LazyJavaPackageFragment this$0;

         {
            this.this$0 = var1;
         }

         public final HashMap<JvmClassName, JvmClassName> invoke() {
            HashMap var3 = new HashMap();
            Iterator var2 = this.this$0.getBinaryClasses$descriptors_jvm().entrySet().iterator();

            while(var2.hasNext()) {
               Map.Entry var5 = (Map.Entry)var2.next();
               String var4 = (String)var5.getKey();
               KotlinJvmBinaryClass var8 = (KotlinJvmBinaryClass)var5.getValue();
               JvmClassName var7 = JvmClassName.byInternalName(var4);
               Intrinsics.checkNotNullExpressionValue(var7, "byInternalName(partInternalName)");
               KotlinClassHeader var6 = var8.getClassHeader();
               KotlinClassHeader.Kind var9 = var6.getKind();
               int var1 = null.WhenMappings.$EnumSwitchMapping$0[var9.ordinal()];
               if (var1 != 1) {
                  if (var1 == 2) {
                     ((Map)var3).put(var7, var7);
                  }
               } else {
                  Map var10 = (Map)var3;
                  String var11 = var6.getMultifileClassName();
                  if (var11 != null) {
                     JvmClassName var12 = JvmClassName.byInternalName(var11);
                     Intrinsics.checkNotNullExpressionValue(var12, "byInternalName(header.mu…: continue@kotlinClasses)");
                     var10.put(var7, var12);
                  }
               }
            }

            return var3;
         }

         // $FF: synthetic class
         public final class WhenMappings {
            public static final int[] $EnumSwitchMapping$0;

            static {
               int[] var0 = new int[KotlinClassHeader.Kind.values().length];
               var0[KotlinClassHeader.Kind.MULTIFILE_CLASS_PART.ordinal()] = 1;
               var0[KotlinClassHeader.Kind.FILE_FACADE.ordinal()] = 2;
               $EnumSwitchMapping$0 = var0;
            }
         }
      }));
   }

   public final ClassDescriptor findClassifierByJavaClass$descriptors_jvm(JavaClass var1) {
      Intrinsics.checkNotNullParameter(var1, "jClass");
      return this.scope.getJavaScope$descriptors_jvm().findClassifierByJavaClass$descriptors_jvm(var1);
   }

   public Annotations getAnnotations() {
      return this.annotations;
   }

   public final Map<String, KotlinJvmBinaryClass> getBinaryClasses$descriptors_jvm() {
      return (Map)StorageKt.getValue((NotNullLazyValue)this.binaryClasses$delegate, this, $$delegatedProperties[0]);
   }

   public JvmPackageScope getMemberScope() {
      return this.scope;
   }

   public SourceElement getSource() {
      return (SourceElement)(new KotlinJvmBinaryPackageSourceElement(this));
   }

   public final List<FqName> getSubPackageFqNames$descriptors_jvm() {
      return (List)this.subPackages.invoke();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Lazy Java package fragment: ");
      var1.append(this.getFqName());
      var1.append(" of module ");
      var1.append(this.c.getComponents().getModule());
      return var1.toString();
   }
}
