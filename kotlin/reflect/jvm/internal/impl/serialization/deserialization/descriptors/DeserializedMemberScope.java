package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;
import kotlin.reflect.jvm.internal.impl.resolve.MemberComparator;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.sequences.SequencesKt;

public abstract class DeserializedMemberScope extends MemberScopeImpl {
   static final KProperty<Object>[] $$delegatedProperties;
   private final DeserializationContext c;
   private final NotNullLazyValue classNames$delegate;
   private final NullableLazyValue classifierNamesLazy$delegate;
   private final Implementation impl;

   static {
      Class var0 = DeserializedMemberScope.class;
      $$delegatedProperties = new KProperty[]{(KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "classNames", "getClassNames$deserialization()Ljava/util/Set;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "classifierNamesLazy", "getClassifierNamesLazy()Ljava/util/Set;")))};
   }

   protected DeserializedMemberScope(DeserializationContext var1, List<ProtoBuf.Function> var2, List<ProtoBuf.Property> var3, List<ProtoBuf.TypeAlias> var4, Function0<? extends Collection<Name>> var5) {
      Intrinsics.checkNotNullParameter(var1, "c");
      Intrinsics.checkNotNullParameter(var2, "functionList");
      Intrinsics.checkNotNullParameter(var3, "propertyList");
      Intrinsics.checkNotNullParameter(var4, "typeAliasList");
      Intrinsics.checkNotNullParameter(var5, "classNames");
      super();
      this.c = var1;
      this.impl = this.createImplementation(var2, var3, var4);
      this.classNames$delegate = var1.getStorageManager().createLazyValue((Function0)(new Function0<Set<? extends Name>>(var5) {
         final Function0<Collection<Name>> $classNames;

         {
            this.$classNames = var1;
         }

         public final Set<Name> invoke() {
            return CollectionsKt.toSet((Iterable)this.$classNames.invoke());
         }
      }));
      this.classifierNamesLazy$delegate = var1.getStorageManager().createNullableLazyValue((Function0)(new Function0<Set<? extends Name>>(this) {
         final DeserializedMemberScope this$0;

         {
            this.this$0 = var1;
         }

         public final Set<Name> invoke() {
            Set var1 = this.this$0.getNonDeclaredClassifierNames();
            return var1 == null ? null : SetsKt.plus(SetsKt.plus(this.this$0.getClassNames$deserialization(), (Iterable)this.this$0.impl.getTypeAliasNames()), (Iterable)var1);
         }
      }));
   }

   private final Implementation createImplementation(List<ProtoBuf.Function> var1, List<ProtoBuf.Property> var2, List<ProtoBuf.TypeAlias> var3) {
      Implementation var4;
      if (this.c.getComponents().getConfiguration().getPreserveDeclarationsOrdering()) {
         var4 = (Implementation)(new NoReorderImplementation(this, var1, var2, var3));
      } else {
         var4 = (Implementation)(new OptimizedImplementation(this, var1, var2, var3));
      }

      return var4;
   }

   private final ClassDescriptor deserializeClass(Name var1) {
      return this.c.getComponents().deserializeClass(this.createClassId(var1));
   }

   private final Set<Name> getClassifierNamesLazy() {
      return (Set)StorageKt.getValue((NullableLazyValue)this.classifierNamesLazy$delegate, this, $$delegatedProperties[1]);
   }

   private final TypeAliasDescriptor getTypeAliasByName(Name var1) {
      return this.impl.getTypeAliasByName(var1);
   }

   protected abstract void addEnumEntryDescriptors(Collection<DeclarationDescriptor> var1, Function1<? super Name, Boolean> var2);

   protected final Collection<DeclarationDescriptor> computeDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2, LookupLocation var3) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      Intrinsics.checkNotNullParameter(var3, "location");
      ArrayList var5 = new ArrayList(0);
      if (var1.acceptsKinds(DescriptorKindFilter.Companion.getSINGLETON_CLASSIFIERS_MASK())) {
         this.addEnumEntryDescriptors((Collection)var5, var2);
      }

      Implementation var6 = this.impl;
      Collection var4 = (Collection)var5;
      var6.addFunctionsAndPropertiesTo(var4, var1, var2, var3);
      Name var8;
      if (var1.acceptsKinds(DescriptorKindFilter.Companion.getCLASSIFIERS_MASK())) {
         Iterator var9 = this.getClassNames$deserialization().iterator();

         while(var9.hasNext()) {
            var8 = (Name)var9.next();
            if ((Boolean)var2.invoke(var8)) {
               kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.addIfNotNull(var4, this.deserializeClass(var8));
            }
         }
      }

      if (var1.acceptsKinds(DescriptorKindFilter.Companion.getTYPE_ALIASES_MASK())) {
         Iterator var7 = this.impl.getTypeAliasNames().iterator();

         while(var7.hasNext()) {
            var8 = (Name)var7.next();
            if ((Boolean)var2.invoke(var8)) {
               kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.addIfNotNull(var4, this.impl.getTypeAliasByName(var8));
            }
         }
      }

      return (Collection)kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.compact(var5);
   }

   protected void computeNonDeclaredFunctions(Name var1, List<SimpleFunctionDescriptor> var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "functions");
   }

   protected void computeNonDeclaredProperties(Name var1, List<PropertyDescriptor> var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "descriptors");
   }

   protected abstract ClassId createClassId(Name var1);

   protected final DeserializationContext getC() {
      return this.c;
   }

   public final Set<Name> getClassNames$deserialization() {
      return (Set)StorageKt.getValue((NotNullLazyValue)this.classNames$delegate, this, $$delegatedProperties[0]);
   }

   public Set<Name> getClassifierNames() {
      return this.getClassifierNamesLazy();
   }

   public ClassifierDescriptor getContributedClassifier(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      ClassifierDescriptor var3;
      if (this.hasClass(var1)) {
         var3 = (ClassifierDescriptor)this.deserializeClass(var1);
      } else if (this.impl.getTypeAliasNames().contains(var1)) {
         var3 = (ClassifierDescriptor)this.getTypeAliasByName(var1);
      } else {
         var3 = null;
      }

      return var3;
   }

   public Collection<SimpleFunctionDescriptor> getContributedFunctions(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      return this.impl.getContributedFunctions(var1, var2);
   }

   public Collection<PropertyDescriptor> getContributedVariables(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      return this.impl.getContributedVariables(var1, var2);
   }

   public Set<Name> getFunctionNames() {
      return this.impl.getFunctionNames();
   }

   protected abstract Set<Name> getNonDeclaredClassifierNames();

   protected abstract Set<Name> getNonDeclaredFunctionNames();

   protected abstract Set<Name> getNonDeclaredVariableNames();

   public Set<Name> getVariableNames() {
      return this.impl.getVariableNames();
   }

   protected boolean hasClass(Name var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      return this.getClassNames$deserialization().contains(var1);
   }

   protected boolean isDeclaredFunctionAvailable(SimpleFunctionDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "function");
      return true;
   }

   private interface Implementation {
      void addFunctionsAndPropertiesTo(Collection<DeclarationDescriptor> var1, DescriptorKindFilter var2, Function1<? super Name, Boolean> var3, LookupLocation var4);

      Collection<SimpleFunctionDescriptor> getContributedFunctions(Name var1, LookupLocation var2);

      Collection<PropertyDescriptor> getContributedVariables(Name var1, LookupLocation var2);

      Set<Name> getFunctionNames();

      TypeAliasDescriptor getTypeAliasByName(Name var1);

      Set<Name> getTypeAliasNames();

      Set<Name> getVariableNames();
   }

   private final class NoReorderImplementation implements Implementation {
      static final KProperty<Object>[] $$delegatedProperties;
      private final NotNullLazyValue allFunctions$delegate;
      private final NotNullLazyValue allProperties$delegate;
      private final NotNullLazyValue allTypeAliases$delegate;
      private final NotNullLazyValue declaredFunctions$delegate;
      private final NotNullLazyValue declaredProperties$delegate;
      private final List<ProtoBuf.Function> functionList;
      private final NotNullLazyValue functionNames$delegate;
      private final NotNullLazyValue functionsByName$delegate;
      private final NotNullLazyValue propertiesByName$delegate;
      private final List<ProtoBuf.Property> propertyList;
      final DeserializedMemberScope this$0;
      private final List<ProtoBuf.TypeAlias> typeAliasList;
      private final NotNullLazyValue typeAliasesByName$delegate;
      private final NotNullLazyValue variableNames$delegate;

      static {
         Class var0 = NoReorderImplementation.class;
         $$delegatedProperties = new KProperty[]{(KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "declaredFunctions", "getDeclaredFunctions()Ljava/util/List;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "declaredProperties", "getDeclaredProperties()Ljava/util/List;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "allTypeAliases", "getAllTypeAliases()Ljava/util/List;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "allFunctions", "getAllFunctions()Ljava/util/List;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "allProperties", "getAllProperties()Ljava/util/List;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "typeAliasesByName", "getTypeAliasesByName()Ljava/util/Map;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "functionsByName", "getFunctionsByName()Ljava/util/Map;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "propertiesByName", "getPropertiesByName()Ljava/util/Map;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "functionNames", "getFunctionNames()Ljava/util/Set;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "variableNames", "getVariableNames()Ljava/util/Set;")))};
      }

      public NoReorderImplementation(DeserializedMemberScope var1, List var2, List var3, List var4) {
         Intrinsics.checkNotNullParameter(var2, "functionList");
         Intrinsics.checkNotNullParameter(var3, "propertyList");
         Intrinsics.checkNotNullParameter(var4, "typeAliasList");
         this.this$0 = var1;
         super();
         this.functionList = var2;
         this.propertyList = var3;
         if (!var1.getC().getComponents().getConfiguration().getTypeAliasesAllowed()) {
            var4 = CollectionsKt.emptyList();
         }

         this.typeAliasList = var4;
         this.declaredFunctions$delegate = var1.getC().getStorageManager().createLazyValue((Function0)(new Function0<List<? extends SimpleFunctionDescriptor>>(this) {
            final NoReorderImplementation this$0;

            {
               this.this$0 = var1;
            }

            public final List<SimpleFunctionDescriptor> invoke() {
               return this.this$0.computeFunctions();
            }
         }));
         this.declaredProperties$delegate = var1.getC().getStorageManager().createLazyValue((Function0)(new Function0<List<? extends PropertyDescriptor>>(this) {
            final NoReorderImplementation this$0;

            {
               this.this$0 = var1;
            }

            public final List<PropertyDescriptor> invoke() {
               return this.this$0.computeProperties();
            }
         }));
         this.allTypeAliases$delegate = var1.getC().getStorageManager().createLazyValue((Function0)(new Function0<List<? extends TypeAliasDescriptor>>(this) {
            final NoReorderImplementation this$0;

            {
               this.this$0 = var1;
            }

            public final List<TypeAliasDescriptor> invoke() {
               return this.this$0.computeTypeAliases();
            }
         }));
         this.allFunctions$delegate = var1.getC().getStorageManager().createLazyValue((Function0)(new Function0<List<? extends SimpleFunctionDescriptor>>(this) {
            final NoReorderImplementation this$0;

            {
               this.this$0 = var1;
            }

            public final List<SimpleFunctionDescriptor> invoke() {
               return CollectionsKt.plus((Collection)this.this$0.getDeclaredFunctions(), (Iterable)this.this$0.computeAllNonDeclaredFunctions());
            }
         }));
         this.allProperties$delegate = var1.getC().getStorageManager().createLazyValue((Function0)(new Function0<List<? extends PropertyDescriptor>>(this) {
            final NoReorderImplementation this$0;

            {
               this.this$0 = var1;
            }

            public final List<PropertyDescriptor> invoke() {
               return CollectionsKt.plus((Collection)this.this$0.getDeclaredProperties(), (Iterable)this.this$0.computeAllNonDeclaredProperties());
            }
         }));
         this.typeAliasesByName$delegate = var1.getC().getStorageManager().createLazyValue((Function0)(new Function0<Map<Name, ? extends TypeAliasDescriptor>>(this) {
            final NoReorderImplementation this$0;

            {
               this.this$0 = var1;
            }

            public final Map<Name, TypeAliasDescriptor> invoke() {
               Iterable var2 = (Iterable)this.this$0.getAllTypeAliases();
               Map var1 = (Map)(new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var2, 10)), 16)));
               Iterator var4 = var2.iterator();

               while(var4.hasNext()) {
                  Object var3 = var4.next();
                  Name var5 = ((TypeAliasDescriptor)var3).getName();
                  Intrinsics.checkNotNullExpressionValue(var5, "it.name");
                  var1.put(var5, var3);
               }

               return var1;
            }
         }));
         this.functionsByName$delegate = var1.getC().getStorageManager().createLazyValue((Function0)(new Function0<Map<Name, ? extends List<? extends SimpleFunctionDescriptor>>>(this) {
            final NoReorderImplementation this$0;

            {
               this.this$0 = var1;
            }

            public final Map<Name, List<SimpleFunctionDescriptor>> invoke() {
               Iterable var1 = (Iterable)this.this$0.getAllFunctions();
               Map var3 = (Map)(new LinkedHashMap());

               Object var5;
               Object var7;
               for(Iterator var6 = var1.iterator(); var6.hasNext(); ((List)var7).add(var5)) {
                  var5 = var6.next();
                  Name var4 = ((SimpleFunctionDescriptor)var5).getName();
                  Intrinsics.checkNotNullExpressionValue(var4, "it.name");
                  Object var2 = var3.get(var4);
                  var7 = var2;
                  if (var2 == null) {
                     var7 = (List)(new ArrayList());
                     var3.put(var4, var7);
                  }
               }

               return var3;
            }
         }));
         this.propertiesByName$delegate = var1.getC().getStorageManager().createLazyValue((Function0)(new Function0<Map<Name, ? extends List<? extends PropertyDescriptor>>>(this) {
            final NoReorderImplementation this$0;

            {
               this.this$0 = var1;
            }

            public final Map<Name, List<PropertyDescriptor>> invoke() {
               Iterable var1 = (Iterable)this.this$0.getAllProperties();
               Map var3 = (Map)(new LinkedHashMap());

               Object var5;
               Object var7;
               for(Iterator var4 = var1.iterator(); var4.hasNext(); ((List)var7).add(var5)) {
                  var5 = var4.next();
                  Name var6 = ((PropertyDescriptor)var5).getName();
                  Intrinsics.checkNotNullExpressionValue(var6, "it.name");
                  Object var2 = var3.get(var6);
                  var7 = var2;
                  if (var2 == null) {
                     var7 = (List)(new ArrayList());
                     var3.put(var6, var7);
                  }
               }

               return var3;
            }
         }));
         this.functionNames$delegate = var1.getC().getStorageManager().createLazyValue((Function0)(new Function0<Set<? extends Name>>(this, var1) {
            final NoReorderImplementation this$0;
            final DeserializedMemberScope this$1;

            {
               this.this$0 = var1;
               this.this$1 = var2;
            }

            public final Set<Name> invoke() {
               NoReorderImplementation var2 = this.this$0;
               Iterable var3 = (Iterable)var2.functionList;
               Collection var1 = (Collection)((Set)(new LinkedHashSet()));
               DeserializedMemberScope var5 = var2.this$0;
               Iterator var6 = var3.iterator();

               while(var6.hasNext()) {
                  MessageLite var4 = (MessageLite)var6.next();
                  var1.add(NameResolverUtilKt.getName(var5.getC().getNameResolver(), ((ProtoBuf.Function)var4).getName()));
               }

               return SetsKt.plus((Set)var1, (Iterable)this.this$1.getNonDeclaredFunctionNames());
            }
         }));
         this.variableNames$delegate = var1.getC().getStorageManager().createLazyValue((Function0)(new Function0<Set<? extends Name>>(this, var1) {
            final NoReorderImplementation this$0;
            final DeserializedMemberScope this$1;

            {
               this.this$0 = var1;
               this.this$1 = var2;
            }

            public final Set<Name> invoke() {
               NoReorderImplementation var2 = this.this$0;
               Iterable var3 = (Iterable)var2.propertyList;
               Collection var1 = (Collection)((Set)(new LinkedHashSet()));
               DeserializedMemberScope var5 = var2.this$0;
               Iterator var4 = var3.iterator();

               while(var4.hasNext()) {
                  MessageLite var6 = (MessageLite)var4.next();
                  var1.add(NameResolverUtilKt.getName(var5.getC().getNameResolver(), ((ProtoBuf.Property)var6).getName()));
               }

               return SetsKt.plus((Set)var1, (Iterable)this.this$1.getNonDeclaredVariableNames());
            }
         }));
      }

      private final List<SimpleFunctionDescriptor> computeAllNonDeclaredFunctions() {
         Iterable var2 = (Iterable)this.this$0.getNonDeclaredFunctionNames();
         Collection var1 = (Collection)(new ArrayList());
         Iterator var3 = var2.iterator();

         while(var3.hasNext()) {
            CollectionsKt.addAll(var1, (Iterable)this.computeNonDeclaredFunctionsForName((Name)var3.next()));
         }

         return (List)var1;
      }

      private final List<PropertyDescriptor> computeAllNonDeclaredProperties() {
         Iterable var2 = (Iterable)this.this$0.getNonDeclaredVariableNames();
         Collection var1 = (Collection)(new ArrayList());
         Iterator var3 = var2.iterator();

         while(var3.hasNext()) {
            CollectionsKt.addAll(var1, (Iterable)this.computeNonDeclaredPropertiesForName((Name)var3.next()));
         }

         return (List)var1;
      }

      private final List<SimpleFunctionDescriptor> computeFunctions() {
         List var1 = this.functionList;
         DeserializedMemberScope var2 = this.this$0;
         Iterable var5 = (Iterable)var1;
         Collection var3 = (Collection)(new ArrayList());
         Iterator var4 = var5.iterator();

         while(var4.hasNext()) {
            MessageLite var6 = (MessageLite)var4.next();
            SimpleFunctionDescriptor var7 = var2.getC().getMemberDeserializer().loadFunction((ProtoBuf.Function)var6);
            if (!var2.isDeclaredFunctionAvailable(var7)) {
               var7 = null;
            }

            MemberDescriptor var8 = (MemberDescriptor)var7;
            if (var8 != null) {
               var3.add(var8);
            }
         }

         return (List)var3;
      }

      private final List<SimpleFunctionDescriptor> computeNonDeclaredFunctionsForName(Name var1) {
         List var4 = this.getDeclaredFunctions();
         DeserializedMemberScope var3 = this.this$0;
         Iterable var5 = (Iterable)var4;
         Collection var8 = (Collection)((List)(new ArrayList()));
         Iterator var6 = var5.iterator();

         while(var6.hasNext()) {
            Object var7 = var6.next();
            if (Intrinsics.areEqual(((DeclarationDescriptor)var7).getName(), var1)) {
               var8.add(var7);
            }
         }

         var4 = (List)var8;
         int var2 = var4.size();
         var3.computeNonDeclaredFunctions(var1, var4);
         return var4.subList(var2, var4.size());
      }

      private final List<PropertyDescriptor> computeNonDeclaredPropertiesForName(Name var1) {
         List var4 = this.getDeclaredProperties();
         DeserializedMemberScope var3 = this.this$0;
         Iterable var5 = (Iterable)var4;
         Collection var8 = (Collection)((List)(new ArrayList()));
         Iterator var6 = var5.iterator();

         while(var6.hasNext()) {
            Object var7 = var6.next();
            if (Intrinsics.areEqual(((DeclarationDescriptor)var7).getName(), var1)) {
               var8.add(var7);
            }
         }

         var4 = (List)var8;
         int var2 = var4.size();
         var3.computeNonDeclaredProperties(var1, var4);
         return var4.subList(var2, var4.size());
      }

      private final List<PropertyDescriptor> computeProperties() {
         Iterable var3 = (Iterable)this.propertyList;
         DeserializedMemberScope var1 = this.this$0;
         Collection var2 = (Collection)(new ArrayList());
         Iterator var5 = var3.iterator();

         while(var5.hasNext()) {
            MessageLite var4 = (MessageLite)var5.next();
            MemberDescriptor var6 = (MemberDescriptor)var1.getC().getMemberDeserializer().loadProperty((ProtoBuf.Property)var4);
            if (var6 != null) {
               var2.add(var6);
            }
         }

         return (List)var2;
      }

      private final List<TypeAliasDescriptor> computeTypeAliases() {
         Iterable var3 = (Iterable)this.typeAliasList;
         DeserializedMemberScope var2 = this.this$0;
         Collection var1 = (Collection)(new ArrayList());
         Iterator var5 = var3.iterator();

         while(var5.hasNext()) {
            MessageLite var4 = (MessageLite)var5.next();
            MemberDescriptor var6 = (MemberDescriptor)var2.getC().getMemberDeserializer().loadTypeAlias((ProtoBuf.TypeAlias)var4);
            if (var6 != null) {
               var1.add(var6);
            }
         }

         return (List)var1;
      }

      private final List<SimpleFunctionDescriptor> getAllFunctions() {
         return (List)StorageKt.getValue((NotNullLazyValue)this.allFunctions$delegate, this, $$delegatedProperties[3]);
      }

      private final List<PropertyDescriptor> getAllProperties() {
         return (List)StorageKt.getValue((NotNullLazyValue)this.allProperties$delegate, this, $$delegatedProperties[4]);
      }

      private final List<TypeAliasDescriptor> getAllTypeAliases() {
         return (List)StorageKt.getValue((NotNullLazyValue)this.allTypeAliases$delegate, this, $$delegatedProperties[2]);
      }

      private final List<SimpleFunctionDescriptor> getDeclaredFunctions() {
         return (List)StorageKt.getValue((NotNullLazyValue)this.declaredFunctions$delegate, this, $$delegatedProperties[0]);
      }

      private final List<PropertyDescriptor> getDeclaredProperties() {
         return (List)StorageKt.getValue((NotNullLazyValue)this.declaredProperties$delegate, this, $$delegatedProperties[1]);
      }

      private final Map<Name, Collection<SimpleFunctionDescriptor>> getFunctionsByName() {
         return (Map)StorageKt.getValue((NotNullLazyValue)this.functionsByName$delegate, this, $$delegatedProperties[6]);
      }

      private final Map<Name, Collection<PropertyDescriptor>> getPropertiesByName() {
         return (Map)StorageKt.getValue((NotNullLazyValue)this.propertiesByName$delegate, this, $$delegatedProperties[7]);
      }

      private final Map<Name, TypeAliasDescriptor> getTypeAliasesByName() {
         return (Map)StorageKt.getValue((NotNullLazyValue)this.typeAliasesByName$delegate, this, $$delegatedProperties[5]);
      }

      public void addFunctionsAndPropertiesTo(Collection<DeclarationDescriptor> var1, DescriptorKindFilter var2, Function1<? super Name, Boolean> var3, LookupLocation var4) {
         Intrinsics.checkNotNullParameter(var1, "result");
         Intrinsics.checkNotNullParameter(var2, "kindFilter");
         Intrinsics.checkNotNullParameter(var3, "nameFilter");
         Intrinsics.checkNotNullParameter(var4, "location");
         if (var2.acceptsKinds(DescriptorKindFilter.Companion.getVARIABLES_MASK())) {
            Iterator var6 = ((Iterable)this.getAllProperties()).iterator();

            while(var6.hasNext()) {
               Object var8 = var6.next();
               Name var5 = ((PropertyDescriptor)var8).getName();
               Intrinsics.checkNotNullExpressionValue(var5, "it.name");
               if ((Boolean)var3.invoke(var5)) {
                  var1.add(var8);
               }
            }
         }

         if (var2.acceptsKinds(DescriptorKindFilter.Companion.getFUNCTIONS_MASK())) {
            Iterator var7 = ((Iterable)this.getAllFunctions()).iterator();

            while(var7.hasNext()) {
               Object var10 = var7.next();
               Name var9 = ((SimpleFunctionDescriptor)var10).getName();
               Intrinsics.checkNotNullExpressionValue(var9, "it.name");
               if ((Boolean)var3.invoke(var9)) {
                  var1.add(var10);
               }
            }
         }

      }

      public Collection<SimpleFunctionDescriptor> getContributedFunctions(Name var1, LookupLocation var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "location");
         if (!this.getFunctionNames().contains(var1)) {
            return (Collection)CollectionsKt.emptyList();
         } else {
            Collection var4 = (Collection)this.getFunctionsByName().get(var1);
            Collection var3 = var4;
            if (var4 == null) {
               var3 = (Collection)CollectionsKt.emptyList();
            }

            return var3;
         }
      }

      public Collection<PropertyDescriptor> getContributedVariables(Name var1, LookupLocation var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "location");
         if (!this.getVariableNames().contains(var1)) {
            return (Collection)CollectionsKt.emptyList();
         } else {
            Collection var4 = (Collection)this.getPropertiesByName().get(var1);
            Collection var3 = var4;
            if (var4 == null) {
               var3 = (Collection)CollectionsKt.emptyList();
            }

            return var3;
         }
      }

      public Set<Name> getFunctionNames() {
         return (Set)StorageKt.getValue((NotNullLazyValue)this.functionNames$delegate, this, $$delegatedProperties[8]);
      }

      public TypeAliasDescriptor getTypeAliasByName(Name var1) {
         Intrinsics.checkNotNullParameter(var1, "name");
         return (TypeAliasDescriptor)this.getTypeAliasesByName().get(var1);
      }

      public Set<Name> getTypeAliasNames() {
         Iterable var3 = (Iterable)this.typeAliasList;
         Collection var2 = (Collection)((Set)(new LinkedHashSet()));
         DeserializedMemberScope var1 = this.this$0;
         Iterator var4 = var3.iterator();

         while(var4.hasNext()) {
            MessageLite var5 = (MessageLite)var4.next();
            var2.add(NameResolverUtilKt.getName(var1.getC().getNameResolver(), ((ProtoBuf.TypeAlias)var5).getName()));
         }

         return (Set)var2;
      }

      public Set<Name> getVariableNames() {
         return (Set)StorageKt.getValue((NotNullLazyValue)this.variableNames$delegate, this, $$delegatedProperties[9]);
      }
   }

   private final class OptimizedImplementation implements Implementation {
      static final KProperty<Object>[] $$delegatedProperties;
      private final NotNullLazyValue functionNames$delegate;
      private final Map<Name, byte[]> functionProtosBytes;
      private final MemoizedFunctionToNotNull<Name, Collection<SimpleFunctionDescriptor>> functions;
      private final MemoizedFunctionToNotNull<Name, Collection<PropertyDescriptor>> properties;
      private final Map<Name, byte[]> propertyProtosBytes;
      final DeserializedMemberScope this$0;
      private final MemoizedFunctionToNullable<Name, TypeAliasDescriptor> typeAliasByName;
      private final Map<Name, byte[]> typeAliasBytes;
      private final NotNullLazyValue variableNames$delegate;

      static {
         Class var0 = OptimizedImplementation.class;
         $$delegatedProperties = new KProperty[]{(KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "functionNames", "getFunctionNames()Ljava/util/Set;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "variableNames", "getVariableNames()Ljava/util/Set;")))};
      }

      public OptimizedImplementation(DeserializedMemberScope var1, List var2, List var3, List var4) {
         Intrinsics.checkNotNullParameter(var2, "functionList");
         Intrinsics.checkNotNullParameter(var3, "propertyList");
         Intrinsics.checkNotNullParameter(var4, "typeAliasList");
         this.this$0 = var1;
         super();
         Iterable var13 = (Iterable)((Collection)var2);
         Map var6 = (Map)(new LinkedHashMap());

         Object var7;
         Object var15;
         for(Iterator var8 = var13.iterator(); var8.hasNext(); ((List)var15).add(var7)) {
            var7 = var8.next();
            MessageLite var14 = (MessageLite)var7;
            Name var9 = NameResolverUtilKt.getName(var1.getC().getNameResolver(), ((ProtoBuf.Function)var14).getName());
            Object var5 = var6.get(var9);
            var15 = var5;
            if (var5 == null) {
               var15 = (List)(new ArrayList());
               var6.put(var9, var15);
            }
         }

         this.functionProtosBytes = this.packToByteArray(var6);
         Iterable var10 = (Iterable)((Collection)var3);
         DeserializedMemberScope var16 = this.this$0;
         Map var19 = (Map)(new LinkedHashMap());

         MessageLite var11;
         Object var12;
         Object var21;
         for(Iterator var22 = var10.iterator(); var22.hasNext(); ((List)var12).add(var21)) {
            var21 = var22.next();
            var11 = (MessageLite)var21;
            Name var24 = NameResolverUtilKt.getName(var16.getC().getNameResolver(), ((ProtoBuf.Property)var11).getName());
            var15 = var19.get(var24);
            var12 = var15;
            if (var15 == null) {
               var12 = (List)(new ArrayList());
               var19.put(var24, var12);
            }
         }

         this.propertyProtosBytes = this.packToByteArray(var19);
         Map var18;
         if (this.this$0.getC().getComponents().getConfiguration().getTypeAliasesAllowed()) {
            var10 = (Iterable)((Collection)var4);
            var16 = this.this$0;
            Map var17 = (Map)(new LinkedHashMap());

            for(Iterator var20 = var10.iterator(); var20.hasNext(); ((List)var12).add(var21)) {
               var21 = var20.next();
               var11 = (MessageLite)var21;
               Name var23 = NameResolverUtilKt.getName(var16.getC().getNameResolver(), ((ProtoBuf.TypeAlias)var11).getName());
               var15 = var17.get(var23);
               var12 = var15;
               if (var15 == null) {
                  var12 = (List)(new ArrayList());
                  var17.put(var23, var12);
               }
            }

            var18 = this.packToByteArray(var17);
         } else {
            var18 = MapsKt.emptyMap();
         }

         this.typeAliasBytes = var18;
         this.functions = this.this$0.getC().getStorageManager().createMemoizedFunction((Function1)(new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>(this) {
            final OptimizedImplementation this$0;

            {
               this.this$0 = var1;
            }

            public final Collection<SimpleFunctionDescriptor> invoke(Name var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               return this.this$0.computeFunctions(var1);
            }
         }));
         this.properties = this.this$0.getC().getStorageManager().createMemoizedFunction((Function1)(new Function1<Name, Collection<? extends PropertyDescriptor>>(this) {
            final OptimizedImplementation this$0;

            {
               this.this$0 = var1;
            }

            public final Collection<PropertyDescriptor> invoke(Name var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               return this.this$0.computeProperties(var1);
            }
         }));
         this.typeAliasByName = this.this$0.getC().getStorageManager().createMemoizedFunctionWithNullableValues((Function1)(new Function1<Name, TypeAliasDescriptor>(this) {
            final OptimizedImplementation this$0;

            {
               this.this$0 = var1;
            }

            public final TypeAliasDescriptor invoke(Name var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               return this.this$0.createTypeAlias(var1);
            }
         }));
         this.functionNames$delegate = this.this$0.getC().getStorageManager().createLazyValue((Function0)(new Function0<Set<? extends Name>>(this, this.this$0) {
            final OptimizedImplementation this$0;
            final DeserializedMemberScope this$1;

            {
               this.this$0 = var1;
               this.this$1 = var2;
            }

            public final Set<Name> invoke() {
               return SetsKt.plus(this.this$0.functionProtosBytes.keySet(), (Iterable)this.this$1.getNonDeclaredFunctionNames());
            }
         }));
         this.variableNames$delegate = this.this$0.getC().getStorageManager().createLazyValue((Function0)(new Function0<Set<? extends Name>>(this, this.this$0) {
            final OptimizedImplementation this$0;
            final DeserializedMemberScope this$1;

            {
               this.this$0 = var1;
               this.this$1 = var2;
            }

            public final Set<Name> invoke() {
               return SetsKt.plus(this.this$0.propertyProtosBytes.keySet(), (Iterable)this.this$1.getNonDeclaredVariableNames());
            }
         }));
      }

      private final Collection<SimpleFunctionDescriptor> computeFunctions(Name var1) {
         DeserializedMemberScope var3;
         Collection var8;
         label26: {
            Map var4 = this.functionProtosBytes;
            Parser var2 = ProtoBuf.Function.PARSER;
            Intrinsics.checkNotNullExpressionValue(var2, "PARSER");
            var3 = this.this$0;
            byte[] var11 = (byte[])var4.get(var1);
            if (var11 != null) {
               DeserializedMemberScope var5 = this.this$0;
               List var7 = SequencesKt.toList(SequencesKt.generateSequence((Function0)(new Function0<M>(var2, new ByteArrayInputStream(var11), var5) {
                  final ByteArrayInputStream $inputStream;
                  final Parser<M> $parser;
                  final DeserializedMemberScope this$0;

                  public {
                     this.$parser = var1;
                     this.$inputStream = var2;
                     this.this$0 = var3;
                  }

                  public final M invoke() {
                     return (MessageLite)this.$parser.parseDelimitedFrom((InputStream)this.$inputStream, this.this$0.getC().getComponents().getExtensionRegistryLite());
                  }
               })));
               if (var7 != null) {
                  var8 = (Collection)var7;
                  break label26;
               }
            }

            var8 = (Collection)CollectionsKt.emptyList();
         }

         Iterable var14 = (Iterable)var8;
         Collection var12 = (Collection)(new ArrayList(var8.size()));
         Iterator var15 = var14.iterator();

         while(var15.hasNext()) {
            ProtoBuf.Function var6 = (ProtoBuf.Function)var15.next();
            MemberDeserializer var9 = var3.getC().getMemberDeserializer();
            Intrinsics.checkNotNullExpressionValue(var6, "it");
            SimpleFunctionDescriptor var10 = var9.loadFunction(var6);
            if (!var3.isDeclaredFunctionAvailable(var10)) {
               var10 = null;
            }

            if (var10 != null) {
               var12.add(var10);
            }
         }

         ArrayList var13 = (ArrayList)var12;
         var3.computeNonDeclaredFunctions(var1, (List)var13);
         return (Collection)kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.compact(var13);
      }

      private final Collection<PropertyDescriptor> computeProperties(Name var1) {
         DeserializedMemberScope var3;
         Collection var8;
         label21: {
            Map var4 = this.propertyProtosBytes;
            Parser var2 = ProtoBuf.Property.PARSER;
            Intrinsics.checkNotNullExpressionValue(var2, "PARSER");
            var3 = this.this$0;
            byte[] var5 = (byte[])var4.get(var1);
            if (var5 != null) {
               DeserializedMemberScope var10 = this.this$0;
               List var7 = SequencesKt.toList(SequencesKt.generateSequence((Function0)(new Function0<M>(var2, new ByteArrayInputStream(var5), var10) {
                  final ByteArrayInputStream $inputStream;
                  final Parser<M> $parser;
                  final DeserializedMemberScope this$0;

                  public {
                     this.$parser = var1;
                     this.$inputStream = var2;
                     this.this$0 = var3;
                  }

                  public final M invoke() {
                     return (MessageLite)this.$parser.parseDelimitedFrom((InputStream)this.$inputStream, this.this$0.getC().getComponents().getExtensionRegistryLite());
                  }
               })));
               if (var7 != null) {
                  var8 = (Collection)var7;
                  break label21;
               }
            }

            var8 = (Collection)CollectionsKt.emptyList();
         }

         Iterable var11 = (Iterable)var8;
         var8 = (Collection)(new ArrayList(var8.size()));
         Iterator var12 = var11.iterator();

         while(var12.hasNext()) {
            ProtoBuf.Property var13 = (ProtoBuf.Property)var12.next();
            MemberDeserializer var6 = var3.getC().getMemberDeserializer();
            Intrinsics.checkNotNullExpressionValue(var13, "it");
            PropertyDescriptor var14 = var6.loadProperty(var13);
            if (var14 != null) {
               var8.add(var14);
            }
         }

         ArrayList var9 = (ArrayList)var8;
         var3.computeNonDeclaredProperties(var1, (List)var9);
         return (Collection)kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.compact(var9);
      }

      private final TypeAliasDescriptor createTypeAlias(Name var1) {
         byte[] var2 = (byte[])this.typeAliasBytes.get(var1);
         if (var2 == null) {
            return null;
         } else {
            ProtoBuf.TypeAlias var3 = ProtoBuf.TypeAlias.parseDelimitedFrom((InputStream)(new ByteArrayInputStream(var2)), this.this$0.getC().getComponents().getExtensionRegistryLite());
            return var3 == null ? null : this.this$0.getC().getMemberDeserializer().loadTypeAlias(var3);
         }
      }

      private final Map<Name, byte[]> packToByteArray(Map<Name, ? extends Collection<? extends AbstractMessageLite>> var1) {
         Map var2 = (Map)(new LinkedHashMap(MapsKt.mapCapacity(var1.size())));
         Iterator var7 = ((Iterable)var1.entrySet()).iterator();

         while(var7.hasNext()) {
            Map.Entry var5 = (Map.Entry)var7.next();
            Object var3 = var5.getKey();
            ByteArrayOutputStream var4 = new ByteArrayOutputStream();
            Iterable var6 = (Iterable)var5.getValue();
            Collection var8 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var6, 10)));
            Iterator var10 = var6.iterator();

            while(var10.hasNext()) {
               ((AbstractMessageLite)var10.next()).writeDelimitedTo((OutputStream)var4);
               var8.add(Unit.INSTANCE);
            }

            List var9 = (List)var8;
            var2.put(var3, var4.toByteArray());
         }

         return var2;
      }

      public void addFunctionsAndPropertiesTo(Collection<DeclarationDescriptor> var1, DescriptorKindFilter var2, Function1<? super Name, Boolean> var3, LookupLocation var4) {
         Intrinsics.checkNotNullParameter(var1, "result");
         Intrinsics.checkNotNullParameter(var2, "kindFilter");
         Intrinsics.checkNotNullParameter(var3, "nameFilter");
         Intrinsics.checkNotNullParameter(var4, "location");
         if (var2.acceptsKinds(DescriptorKindFilter.Companion.getVARIABLES_MASK())) {
            Collection var6 = (Collection)this.getVariableNames();
            ArrayList var5 = new ArrayList();
            Iterator var13 = var6.iterator();

            while(var13.hasNext()) {
               Name var7 = (Name)var13.next();
               if ((Boolean)var3.invoke(var7)) {
                  var5.addAll(this.getContributedVariables(var7, var4));
               }
            }

            List var16 = (List)var5;
            MemberComparator.NameAndTypeMemberComparator var14 = MemberComparator.NameAndTypeMemberComparator.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(var14, "INSTANCE");
            CollectionsKt.sortWith(var16, (Comparator)var14);
            var1.addAll((Collection)var5);
         }

         if (var2.acceptsKinds(DescriptorKindFilter.Companion.getFUNCTIONS_MASK())) {
            Collection var11 = (Collection)this.getFunctionNames();
            ArrayList var8 = new ArrayList();
            Iterator var12 = var11.iterator();

            while(var12.hasNext()) {
               Name var15 = (Name)var12.next();
               if ((Boolean)var3.invoke(var15)) {
                  var8.addAll(this.getContributedFunctions(var15, var4));
               }
            }

            List var9 = (List)var8;
            MemberComparator.NameAndTypeMemberComparator var10 = MemberComparator.NameAndTypeMemberComparator.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(var10, "INSTANCE");
            CollectionsKt.sortWith(var9, (Comparator)var10);
            var1.addAll((Collection)var8);
         }

      }

      public Collection<SimpleFunctionDescriptor> getContributedFunctions(Name var1, LookupLocation var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "location");
         return !this.getFunctionNames().contains(var1) ? (Collection)CollectionsKt.emptyList() : (Collection)this.functions.invoke(var1);
      }

      public Collection<PropertyDescriptor> getContributedVariables(Name var1, LookupLocation var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "location");
         return !this.getVariableNames().contains(var1) ? (Collection)CollectionsKt.emptyList() : (Collection)this.properties.invoke(var1);
      }

      public Set<Name> getFunctionNames() {
         return (Set)StorageKt.getValue((NotNullLazyValue)this.functionNames$delegate, this, $$delegatedProperties[0]);
      }

      public TypeAliasDescriptor getTypeAliasByName(Name var1) {
         Intrinsics.checkNotNullParameter(var1, "name");
         return (TypeAliasDescriptor)this.typeAliasByName.invoke(var1);
      }

      public Set<Name> getTypeAliasNames() {
         return this.typeAliasBytes.keySet();
      }

      public Set<Name> getVariableNames() {
         return (Set)StorageKt.getValue((NotNullLazyValue)this.variableNames$delegate, this, $$delegatedProperties[1]);
      }
   }
}
