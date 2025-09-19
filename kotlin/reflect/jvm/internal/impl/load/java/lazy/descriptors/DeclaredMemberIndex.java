package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaRecordComponent;
import kotlin.reflect.jvm.internal.impl.name.Name;

public interface DeclaredMemberIndex {
   JavaField findFieldByName(Name var1);

   Collection<JavaMethod> findMethodsByName(Name var1);

   JavaRecordComponent findRecordComponentByName(Name var1);

   Set<Name> getFieldNames();

   Set<Name> getMethodNames();

   Set<Name> getRecordComponentNames();

   public static final class Empty implements DeclaredMemberIndex {
      public static final Empty INSTANCE = new Empty();

      private Empty() {
      }

      public JavaField findFieldByName(Name var1) {
         Intrinsics.checkNotNullParameter(var1, "name");
         return null;
      }

      public List<JavaMethod> findMethodsByName(Name var1) {
         Intrinsics.checkNotNullParameter(var1, "name");
         return CollectionsKt.emptyList();
      }

      public JavaRecordComponent findRecordComponentByName(Name var1) {
         Intrinsics.checkNotNullParameter(var1, "name");
         return null;
      }

      public Set<Name> getFieldNames() {
         return SetsKt.emptySet();
      }

      public Set<Name> getMethodNames() {
         return SetsKt.emptySet();
      }

      public Set<Name> getRecordComponentNames() {
         return SetsKt.emptySet();
      }
   }
}
