package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaLoadingKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaRecordComponent;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

public class ClassDeclaredMemberIndex implements DeclaredMemberIndex {
   private final Map<Name, JavaRecordComponent> components;
   private final Map<Name, JavaField> fields;
   private final JavaClass jClass;
   private final Function1<JavaMember, Boolean> memberFilter;
   private final Function1<JavaMethod, Boolean> methodFilter;
   private final Map<Name, List<JavaMethod>> methods;

   public ClassDeclaredMemberIndex(JavaClass var1, Function1<? super JavaMember, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "jClass");
      Intrinsics.checkNotNullParameter(var2, "memberFilter");
      super();
      this.jClass = var1;
      this.memberFilter = var2;
      var2 = (Function1)(new Function1<JavaMethod, Boolean>(this) {
         final ClassDeclaredMemberIndex this$0;

         {
            this.this$0 = var1;
         }

         public final Boolean invoke(JavaMethod var1) {
            Intrinsics.checkNotNullParameter(var1, "m");
            boolean var2;
            if ((Boolean)this.this$0.memberFilter.invoke(var1) && !JavaLoadingKt.isObjectMethodInInterface((JavaMember)var1)) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }
      });
      this.methodFilter = var2;
      Sequence var7 = SequencesKt.filter(CollectionsKt.asSequence((Iterable)var1.getMethods()), var2);
      Map var3 = (Map)(new LinkedHashMap());

      Object var6;
      Object var8;
      for(Iterator var4 = var7.iterator(); var4.hasNext(); ((List)var8).add(var6)) {
         var6 = var4.next();
         Name var5 = ((JavaMethod)var6).getName();
         Object var10 = var3.get(var5);
         var8 = var10;
         if (var10 == null) {
            var8 = (List)(new ArrayList());
            var3.put(var5, var8);
         }
      }

      this.methods = var3;
      Sequence var11 = SequencesKt.filter(CollectionsKt.asSequence((Iterable)this.jClass.getFields()), this.memberFilter);
      Map var9 = (Map)(new LinkedHashMap());
      Iterator var13 = var11.iterator();

      Object var14;
      while(var13.hasNext()) {
         var14 = var13.next();
         var9.put(((JavaField)var14).getName(), var14);
      }

      this.fields = var9;
      Iterable var15 = (Iterable)this.jClass.getRecordComponents();
      var2 = this.memberFilter;
      Collection var12 = (Collection)(new ArrayList());
      Iterator var16 = var15.iterator();

      while(var16.hasNext()) {
         Object var18 = var16.next();
         if ((Boolean)var2.invoke(var18)) {
            var12.add(var18);
         }
      }

      Iterable var17 = (Iterable)((List)var12);
      var9 = (Map)(new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var17, 10)), 16)));
      var13 = var17.iterator();

      while(var13.hasNext()) {
         var14 = var13.next();
         var9.put(((JavaRecordComponent)var14).getName(), var14);
      }

      this.components = var9;
   }

   public JavaField findFieldByName(Name var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      return (JavaField)this.fields.get(var1);
   }

   public Collection<JavaMethod> findMethodsByName(Name var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      List var2 = (List)this.methods.get(var1);
      if (var2 == null) {
         var2 = CollectionsKt.emptyList();
      }

      return (Collection)var2;
   }

   public JavaRecordComponent findRecordComponentByName(Name var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      return (JavaRecordComponent)this.components.get(var1);
   }

   public Set<Name> getFieldNames() {
      Sequence var2 = SequencesKt.filter(CollectionsKt.asSequence((Iterable)this.jClass.getFields()), this.memberFilter);
      Collection var1 = (Collection)((Set)(new LinkedHashSet()));
      Iterator var3 = var2.iterator();

      while(var3.hasNext()) {
         var1.add(((JavaField)var3.next()).getName());
      }

      return (Set)var1;
   }

   public Set<Name> getMethodNames() {
      Sequence var2 = SequencesKt.filter(CollectionsKt.asSequence((Iterable)this.jClass.getMethods()), this.methodFilter);
      Collection var1 = (Collection)((Set)(new LinkedHashSet()));
      Iterator var3 = var2.iterator();

      while(var3.hasNext()) {
         var1.add(((JavaMethod)var3.next()).getName());
      }

      return (Set)var1;
   }

   public Set<Name> getRecordComponentNames() {
      return this.components.keySet();
   }
}
