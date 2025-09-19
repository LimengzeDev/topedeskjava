package kotlin.reflect.jvm.internal.impl.types.error;

public enum ErrorScopeKind {
   private static final ErrorScopeKind[] $VALUES = $values();
   CAPTURED_TYPE_SCOPE("No member resolution should be done on captured type, it used only during constraint system resolution"),
   ERASED_RECEIVER_TYPE_SCOPE("Error scope for erased receiver type"),
   ERROR_TYPE_SCOPE("Scope for error type %s"),
   INTEGER_LITERAL_TYPE_SCOPE("Scope for integer literal type (%s)"),
   NON_CLASSIFIER_SUPER_TYPE_SCOPE("A scope for common supertype which is not a normal classifier"),
   SCOPE_FOR_ABBREVIATION_TYPE("Scope for abbreviation %s"),
   SCOPE_FOR_ERROR_CLASS("Error scope for class %s with arguments: %s"),
   SCOPE_FOR_ERROR_RESOLUTION_CANDIDATE("Error resolution candidate for call %s"),
   STUB_TYPE_SCOPE("Scope for stub type %s"),
   UNSUPPORTED_TYPE_SCOPE("Scope for unsupported type %s");

   private final String debugMessage;

   // $FF: synthetic method
   private static final ErrorScopeKind[] $values() {
      return new ErrorScopeKind[]{CAPTURED_TYPE_SCOPE, INTEGER_LITERAL_TYPE_SCOPE, ERASED_RECEIVER_TYPE_SCOPE, SCOPE_FOR_ABBREVIATION_TYPE, STUB_TYPE_SCOPE, NON_CLASSIFIER_SUPER_TYPE_SCOPE, ERROR_TYPE_SCOPE, UNSUPPORTED_TYPE_SCOPE, SCOPE_FOR_ERROR_CLASS, SCOPE_FOR_ERROR_RESOLUTION_CANDIDATE};
   }

   private ErrorScopeKind(String var3) {
      this.debugMessage = var3;
   }

   public final String getDebugMessage() {
      return this.debugMessage;
   }
}
