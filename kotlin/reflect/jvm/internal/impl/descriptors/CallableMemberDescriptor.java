package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;

public interface CallableMemberDescriptor extends CallableDescriptor, MemberDescriptor {
   CallableMemberDescriptor copy(DeclarationDescriptor var1, Modality var2, DescriptorVisibility var3, Kind var4, boolean var5);

   Kind getKind();

   CallableMemberDescriptor getOriginal();

   Collection<? extends CallableMemberDescriptor> getOverriddenDescriptors();

   void setOverriddenDescriptors(Collection<? extends CallableMemberDescriptor> var1);

   public static enum Kind {
      private static final Kind[] $VALUES;
      DECLARATION,
      DELEGATION,
      FAKE_OVERRIDE,
      SYNTHESIZED;

      static {
         Kind var2 = new Kind("DECLARATION", 0);
         DECLARATION = var2;
         Kind var0 = new Kind("FAKE_OVERRIDE", 1);
         FAKE_OVERRIDE = var0;
         Kind var3 = new Kind("DELEGATION", 2);
         DELEGATION = var3;
         Kind var1 = new Kind("SYNTHESIZED", 3);
         SYNTHESIZED = var1;
         $VALUES = new Kind[]{var2, var0, var3, var1};
      }

      public boolean isReal() {
         boolean var1;
         if (this != FAKE_OVERRIDE) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }
   }
}
