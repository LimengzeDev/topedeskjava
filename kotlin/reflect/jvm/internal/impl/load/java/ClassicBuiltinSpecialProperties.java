package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

public final class ClassicBuiltinSpecialProperties {
   public static final ClassicBuiltinSpecialProperties INSTANCE = new ClassicBuiltinSpecialProperties();

   private ClassicBuiltinSpecialProperties() {
   }

   private final boolean hasBuiltinSpecialPropertyFqNameImpl(CallableMemberDescriptor var1) {
      Iterable var5 = (Iterable)BuiltinSpecialProperties.INSTANCE.getSPECIAL_FQ_NAMES();
      DeclarationDescriptor var4 = (DeclarationDescriptor)var1;
      boolean var3 = CollectionsKt.contains(var5, DescriptorUtilsKt.fqNameOrNull(var4));
      boolean var2 = true;
      if (var3 && var1.getValueParameters().isEmpty()) {
         return true;
      } else if (!KotlinBuiltIns.isBuiltIn(var4)) {
         return false;
      } else {
         Collection var6 = var1.getOverriddenDescriptors();
         Intrinsics.checkNotNullExpressionValue(var6, "overriddenDescriptors");
         Iterable var7 = (Iterable)var6;
         if (!((Collection)var7).isEmpty()) {
            Iterator var8 = var7.iterator();

            while(var8.hasNext()) {
               CallableMemberDescriptor var10 = (CallableMemberDescriptor)var8.next();
               ClassicBuiltinSpecialProperties var9 = INSTANCE;
               Intrinsics.checkNotNullExpressionValue(var10, "it");
               if (var9.hasBuiltinSpecialPropertyFqName(var10)) {
                  return var2;
               }
            }
         }

         var2 = false;
         return var2;
      }
   }

   public final String getBuiltinSpecialPropertyGetterName(CallableMemberDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      KotlinBuiltIns.isBuiltIn((DeclarationDescriptor)var1);
      CallableMemberDescriptor var3 = DescriptorUtilsKt.getPropertyIfAccessor(var1);
      Function1 var2 = (Function1)null.INSTANCE;
      String var4 = null;
      CallableMemberDescriptor var5 = DescriptorUtilsKt.firstOverridden$default(var3, false, var2, 1, (Object)null);
      if (var5 == null) {
         return null;
      } else {
         Name var6 = (Name)BuiltinSpecialProperties.INSTANCE.getPROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP().get(DescriptorUtilsKt.getFqNameSafe((DeclarationDescriptor)var5));
         if (var6 != null) {
            var4 = var6.asString();
         }

         return var4;
      }
   }

   public final boolean hasBuiltinSpecialPropertyFqName(CallableMemberDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "callableMemberDescriptor");
      return !BuiltinSpecialProperties.INSTANCE.getSPECIAL_SHORT_NAMES().contains(var1.getName()) ? false : this.hasBuiltinSpecialPropertyFqNameImpl(var1);
   }
}
