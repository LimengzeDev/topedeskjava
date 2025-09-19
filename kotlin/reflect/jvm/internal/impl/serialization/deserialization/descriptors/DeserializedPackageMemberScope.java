package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.incremental.UtilsKt;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;

public class DeserializedPackageMemberScope extends DeserializedMemberScope {
   private final String debugName;
   private final PackageFragmentDescriptor packageDescriptor;
   private final FqName packageFqName;

   public DeserializedPackageMemberScope(PackageFragmentDescriptor var1, ProtoBuf.Package var2, NameResolver var3, BinaryVersion var4, DeserializedContainerSource var5, DeserializationComponents var6, String var7, Function0<? extends Collection<Name>> var8) {
      Intrinsics.checkNotNullParameter(var1, "packageDescriptor");
      Intrinsics.checkNotNullParameter(var2, "proto");
      Intrinsics.checkNotNullParameter(var3, "nameResolver");
      Intrinsics.checkNotNullParameter(var4, "metadataVersion");
      Intrinsics.checkNotNullParameter(var6, "components");
      Intrinsics.checkNotNullParameter(var7, "debugName");
      Intrinsics.checkNotNullParameter(var8, "classNames");
      ProtoBuf.TypeTable var9 = var2.getTypeTable();
      Intrinsics.checkNotNullExpressionValue(var9, "proto.typeTable");
      TypeTable var11 = new TypeTable(var9);
      VersionRequirementTable.Companion var16 = VersionRequirementTable.Companion;
      ProtoBuf.VersionRequirementTable var10 = var2.getVersionRequirementTable();
      Intrinsics.checkNotNullExpressionValue(var10, "proto.versionRequirementTable");
      DeserializationContext var14 = var6.createContext(var1, var3, var11, var16.create(var10), var4, var5);
      List var15 = var2.getFunctionList();
      Intrinsics.checkNotNullExpressionValue(var15, "proto.functionList");
      List var13 = var2.getPropertyList();
      Intrinsics.checkNotNullExpressionValue(var13, "proto.propertyList");
      List var12 = var2.getTypeAliasList();
      Intrinsics.checkNotNullExpressionValue(var12, "proto.typeAliasList");
      super(var14, var15, var13, var12, var8);
      this.packageDescriptor = var1;
      this.debugName = var7;
      this.packageFqName = var1.getFqName();
   }

   protected void addEnumEntryDescriptors(Collection<DeclarationDescriptor> var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "result");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
   }

   protected ClassId createClassId(Name var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      return new ClassId(this.packageFqName, var1);
   }

   public ClassifierDescriptor getContributedClassifier(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      this.recordLookup(var1, var2);
      return super.getContributedClassifier(var1, var2);
   }

   public List<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      Collection var5 = this.computeDescriptors(var1, var2, (LookupLocation)NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS);
      Iterable var3 = this.getC().getComponents().getFictitiousClassDescriptorFactories();
      Collection var4 = (Collection)(new ArrayList());
      Iterator var6 = var3.iterator();

      while(var6.hasNext()) {
         CollectionsKt.addAll(var4, (Iterable)((ClassDescriptorFactory)var6.next()).getAllContributedClassesIfPossible(this.packageFqName));
      }

      return CollectionsKt.plus(var5, (Iterable)((List)var4));
   }

   protected Set<Name> getNonDeclaredClassifierNames() {
      return SetsKt.emptySet();
   }

   protected Set<Name> getNonDeclaredFunctionNames() {
      return SetsKt.emptySet();
   }

   protected Set<Name> getNonDeclaredVariableNames() {
      return SetsKt.emptySet();
   }

   protected boolean hasClass(Name var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      boolean var5 = super.hasClass(var1);
      boolean var4 = true;
      boolean var3 = var4;
      if (!var5) {
         boolean var2;
         label34: {
            Iterable var6 = this.getC().getComponents().getFictitiousClassDescriptorFactories();
            if (!(var6 instanceof Collection) || !((Collection)var6).isEmpty()) {
               Iterator var7 = var6.iterator();

               while(var7.hasNext()) {
                  if (((ClassDescriptorFactory)var7.next()).shouldCreateClass(this.packageFqName, var1)) {
                     var2 = true;
                     break label34;
                  }
               }
            }

            var2 = false;
         }

         if (var2) {
            var3 = var4;
         } else {
            var3 = false;
         }
      }

      return var3;
   }

   public void recordLookup(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      UtilsKt.record(this.getC().getComponents().getLookupTracker(), var2, this.packageDescriptor, var1);
   }

   public String toString() {
      return this.debugName;
   }
}
