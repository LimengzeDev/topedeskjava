package net.bytebuddy.description;

import javax.annotation.Nonnull;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface DeclaredByType {
   @MaybeNull
   TypeDefinition getDeclaringType();

   public interface WithMandatoryDeclaration extends DeclaredByType {
      @Nonnull
      TypeDefinition getDeclaringType();
   }
}
