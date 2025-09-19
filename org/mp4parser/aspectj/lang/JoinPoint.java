package org.mp4parser.aspectj.lang;

import org.mp4parser.aspectj.lang.reflect.SourceLocation;

public interface JoinPoint {
   String ADVICE_EXECUTION = "adviceexecution";
   String CONSTRUCTOR_CALL = "constructor-call";
   String CONSTRUCTOR_EXECUTION = "constructor-execution";
   String EXCEPTION_HANDLER = "exception-handler";
   String FIELD_GET = "field-get";
   String FIELD_SET = "field-set";
   String INITIALIZATION = "initialization";
   String METHOD_CALL = "method-call";
   String METHOD_EXECUTION = "method-execution";
   String PREINITIALIZATION = "preinitialization";
   String STATICINITIALIZATION = "staticinitialization";
   String SYNCHRONIZATION_LOCK = "lock";
   String SYNCHRONIZATION_UNLOCK = "unlock";

   Object[] getArgs();

   String getKind();

   Signature getSignature();

   SourceLocation getSourceLocation();

   StaticPart getStaticPart();

   Object getTarget();

   Object getThis();

   String toLongString();

   String toShortString();

   String toString();

   public interface EnclosingStaticPart extends StaticPart {
   }

   public interface StaticPart {
      int getId();

      String getKind();

      Signature getSignature();

      SourceLocation getSourceLocation();

      String toLongString();

      String toShortString();

      String toString();
   }
}
