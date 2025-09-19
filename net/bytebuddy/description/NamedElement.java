package net.bytebuddy.description;

import net.bytebuddy.utility.nullability.AlwaysNull;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface NamedElement {
   String EMPTY_NAME = "";
   @AlwaysNull
   String NO_NAME;

   String getActualName();

   public interface WithDescriptor extends NamedElement {
      @AlwaysNull
      String NON_GENERIC_SIGNATURE;

      String getDescriptor();

      @MaybeNull
      String getGenericSignature();
   }

   public interface WithGenericName extends WithRuntimeName {
      String toGenericString();
   }

   public interface WithOptionalName extends NamedElement {
      boolean isNamed();
   }

   public interface WithRuntimeName extends NamedElement {
      String getInternalName();

      String getName();
   }
}
