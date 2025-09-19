package kotlinx.coroutines;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.sequences.SequencesKt;

@Metadata(
   d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u001a\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0000\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"},
   d2 = {"handlers", "", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "handleCoroutineExceptionImpl", "", "context", "Lkotlin/coroutines/CoroutineContext;", "exception", "", "kotlinx-coroutines-core"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class CoroutineExceptionHandlerImplKt {
   private static final List<CoroutineExceptionHandler> handlers = SequencesKt.toList(SequencesKt.asSequence(ServiceLoader.load(CoroutineExceptionHandler.class, CoroutineExceptionHandler.class.getClassLoader()).iterator()));

   public static final void handleCoroutineExceptionImpl(CoroutineContext var0, Throwable var1) {
      Iterator var2 = handlers.iterator();

      while(var2.hasNext()) {
         CoroutineExceptionHandler var3 = (CoroutineExceptionHandler)var2.next();

         try {
            var3.handleException(var0, var1);
         } catch (Throwable var10) {
            Thread var13 = Thread.currentThread();
            var13.getUncaughtExceptionHandler().uncaughtException(var13, CoroutineExceptionHandlerKt.handlerException(var1, var10));
            continue;
         }
      }

      Thread var12 = Thread.currentThread();

      label71:
      try {
         Result.Companion var14 = Result.Companion;
         DiagnosticCoroutineContextException var15 = new DiagnosticCoroutineContextException(var0);
         kotlin.ExceptionsKt.addSuppressed(var1, (Throwable)var15);
         Result.constructor-impl(Unit.INSTANCE);
      } catch (Throwable var9) {
         Result.Companion var11 = Result.Companion;
         Result.constructor-impl(ResultKt.createFailure(var9));
         break label71;
      }

      var12.getUncaughtExceptionHandler().uncaughtException(var12, var1);
   }
}
