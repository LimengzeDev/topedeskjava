package kotlin.reflect.jvm.internal.impl.types.error;

public enum ErrorEntity {
   private static final ErrorEntity[] $VALUES = $values();
   ERROR_CLASS("<Error class: %s>"),
   ERROR_FUNCTION("<Error function>"),
   ERROR_MODULE("<Error module>"),
   ERROR_PROPERTY("<Error property>"),
   ERROR_SCOPE("<Error scope>"),
   ERROR_TYPE("[Error type: %s]"),
   PARENT_OF_ERROR_SCOPE("<Fake parent for error lexical scope>");

   private final String debugText;

   // $FF: synthetic method
   private static final ErrorEntity[] $values() {
      return new ErrorEntity[]{ERROR_CLASS, ERROR_FUNCTION, ERROR_SCOPE, ERROR_MODULE, ERROR_PROPERTY, ERROR_TYPE, PARENT_OF_ERROR_SCOPE};
   }

   private ErrorEntity(String var3) {
      this.debugText = var3;
   }

   public final String getDebugText() {
      return this.debugText;
   }
}
