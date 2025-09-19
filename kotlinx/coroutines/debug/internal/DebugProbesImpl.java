package kotlinx.coroutines.debug.internal;

import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineId;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.internal.ScopeCoroutine;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;

@Metadata(
   d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\bÀ\u0002\u0018\u00002\u00020\u0014:\u0002\u0095\u0001B\t\b\u0002¢\u0006\u0004\b\u0001\u0010\u0002J3\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0015\u0010\u0016J@\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\b\b\u0000\u0010\u0017*\u00020\u00142\u001e\b\u0004\u0010\u001b\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0019\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00028\u00000\u0018H\u0082\b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u000eJ\u0013\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u000f¢\u0006\u0004\b \u0010\u0012J)\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0\u000f2\u0006\u0010!\u001a\u00020\u00102\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u000f¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020&2\u0006\u0010!\u001a\u00020\u0010¢\u0006\u0004\b'\u0010(J5\u0010,\u001a\b\u0012\u0004\u0012\u00020\"0\u000f2\u0006\u0010)\u001a\u00020&2\b\u0010+\u001a\u0004\u0018\u00010*2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u000fH\u0002¢\u0006\u0004\b,\u0010-J?\u00102\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.012\u0006\u0010/\u001a\u00020.2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\"0\u00132\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u000fH\u0002¢\u0006\u0004\b2\u00103J3\u00105\u001a\u00020.2\u0006\u00104\u001a\u00020.2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\"0\u00132\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u000fH\u0002¢\u0006\u0004\b5\u00106J\u001d\u00109\u001a\u0010\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\f\u0018\u000107H\u0002¢\u0006\u0004\b9\u0010:J\u0015\u0010=\u001a\u00020&2\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\f¢\u0006\u0004\b?\u0010\u0002J%\u0010A\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\"0\u000fH\u0002¢\u0006\u0004\bA\u0010BJ\u001b\u0010D\u001a\u00020\f2\n\u0010C\u001a\u0006\u0012\u0002\b\u00030\u0019H\u0002¢\u0006\u0004\bD\u0010EJ)\u0010H\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0000¢\u0006\u0004\bF\u0010GJ\u001b\u0010K\u001a\u00020\f2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0000¢\u0006\u0004\bI\u0010JJ\u001b\u0010M\u001a\u00020\f2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0000¢\u0006\u0004\bL\u0010JJ'\u0010P\u001a\b\u0012\u0004\u0012\u00020\"0\u000f\"\b\b\u0000\u0010\u0003*\u00020N2\u0006\u0010O\u001a\u00028\u0000H\u0002¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\fH\u0002¢\u0006\u0004\bR\u0010\u0002J\u000f\u0010S\u001a\u00020\fH\u0002¢\u0006\u0004\bS\u0010\u0002J\r\u0010T\u001a\u00020\f¢\u0006\u0004\bT\u0010\u0002J\u001f\u0010V\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020U2\u0006\u0010)\u001a\u00020&H\u0002¢\u0006\u0004\bV\u0010WJ#\u0010X\u001a\u00020\f2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010)\u001a\u00020&H\u0002¢\u0006\u0004\bX\u0010YJ/\u0010X\u001a\u00020\f2\n\u0010C\u001a\u0006\u0012\u0002\b\u00030\u00192\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010)\u001a\u00020&H\u0002¢\u0006\u0004\bX\u0010ZJ;\u0010b\u001a\u00020\f*\u00020;2\u0012\u0010]\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\\0[2\n\u0010`\u001a\u00060^j\u0002`_2\u0006\u0010a\u001a\u00020&H\u0002¢\u0006\u0004\bb\u0010cJ\u0017\u0010d\u001a\u000208*\u0006\u0012\u0002\b\u00030\u0019H\u0002¢\u0006\u0004\bd\u0010eJ\u001d\u0010C\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0019*\u0006\u0012\u0002\b\u00030\u0004H\u0002¢\u0006\u0004\bC\u0010fJ\u001a\u0010C\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0019*\u00020UH\u0082\u0010¢\u0006\u0004\bC\u0010gJ\u0016\u0010h\u001a\u0004\u0018\u00010U*\u00020UH\u0082\u0010¢\u0006\u0004\bh\u0010iJ\u001b\u0010j\u001a\u0004\u0018\u00010\u0006*\b\u0012\u0004\u0012\u00020\"0\u000fH\u0002¢\u0006\u0004\bj\u0010kJ\u0013\u0010l\u001a\u00020&*\u00020\u0014H\u0002¢\u0006\u0004\bl\u0010mR\u0014\u0010n\u001a\u00020&8\u0002X\u0082T¢\u0006\u0006\n\u0004\bn\u0010oR \u0010q\u001a\u000e\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u00020\\0p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u001e\u0010v\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00190s8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bt\u0010uR$\u0010w\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0019\u0012\u0004\u0012\u0002080p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010rR\u0014\u0010y\u001a\u00020x8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010zR\u0014\u0010|\u001a\u00020{8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010}R\"\u0010~\u001a\u0010\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\f\u0018\u0001078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR)\u0010\u0080\u0001\u001a\u0002088\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0019\u0010\u0086\u0001\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0017\u0010\u0089\u0001\u001a\u0002088@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0088\u0001\u0010\u0083\u0001R)\u0010\u008a\u0001\u001a\u0002088\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008a\u0001\u0010\u0081\u0001\u001a\u0006\b\u008b\u0001\u0010\u0083\u0001\"\u0006\b\u008c\u0001\u0010\u0085\u0001R\u001b\u0010\u008d\u0001\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\"\u0010\u0092\u0001\u001a\u00020&*\u00020;8BX\u0082\u0004¢\u0006\u000f\u0012\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0005\b\u008f\u0001\u0010>R\u001b\u0010\u0093\u0001\u001a\u000208*\u00020\"8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001¨\u0006\u0096\u0001"},
   d2 = {"Lkotlinx/coroutines/debug/internal/DebugProbesImpl;", "<init>", "()V", "T", "Lkotlin/coroutines/Continuation;", "completion", "Lkotlinx/coroutines/debug/internal/StackTraceFrame;", "frame", "createOwner", "(Lkotlin/coroutines/Continuation;Lkotlinx/coroutines/debug/internal/StackTraceFrame;)Lkotlin/coroutines/Continuation;", "Ljava/io/PrintStream;", "out", "", "dumpCoroutines", "(Ljava/io/PrintStream;)V", "", "Lkotlinx/coroutines/debug/internal/DebugCoroutineInfo;", "dumpCoroutinesInfo", "()Ljava/util/List;", "", "", "dumpCoroutinesInfoAsJsonAndReferences", "()[Ljava/lang/Object;", "R", "Lkotlin/Function2;", "Lkotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;", "Lkotlin/coroutines/CoroutineContext;", "create", "dumpCoroutinesInfoImpl", "(Lkotlin/jvm/functions/Function2;)Ljava/util/List;", "dumpCoroutinesSynchronized", "Lkotlinx/coroutines/debug/internal/DebuggerInfo;", "dumpDebuggerInfo", "info", "Ljava/lang/StackTraceElement;", "coroutineTrace", "enhanceStackTraceWithThreadDump", "(Lkotlinx/coroutines/debug/internal/DebugCoroutineInfo;Ljava/util/List;)Ljava/util/List;", "", "enhanceStackTraceWithThreadDumpAsJson", "(Lkotlinx/coroutines/debug/internal/DebugCoroutineInfo;)Ljava/lang/String;", "state", "Ljava/lang/Thread;", "thread", "enhanceStackTraceWithThreadDumpImpl", "(Ljava/lang/String;Ljava/lang/Thread;Ljava/util/List;)Ljava/util/List;", "", "indexOfResumeWith", "actualTrace", "Lkotlin/Pair;", "findContinuationStartIndex", "(I[Ljava/lang/StackTraceElement;Ljava/util/List;)Lkotlin/Pair;", "frameIndex", "findIndexOfFrame", "(I[Ljava/lang/StackTraceElement;Ljava/util/List;)I", "Lkotlin/Function1;", "", "getDynamicAttach", "()Lkotlin/jvm/functions/Function1;", "Lkotlinx/coroutines/Job;", "job", "hierarchyToString", "(Lkotlinx/coroutines/Job;)Ljava/lang/String;", "install", "frames", "printStackTrace", "(Ljava/io/PrintStream;Ljava/util/List;)V", "owner", "probeCoroutineCompleted", "(Lkotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;)V", "probeCoroutineCreated$kotlinx_coroutines_core", "(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;", "probeCoroutineCreated", "probeCoroutineResumed$kotlinx_coroutines_core", "(Lkotlin/coroutines/Continuation;)V", "probeCoroutineResumed", "probeCoroutineSuspended$kotlinx_coroutines_core", "probeCoroutineSuspended", "", "throwable", "sanitizeStackTrace", "(Ljava/lang/Throwable;)Ljava/util/List;", "startWeakRefCleanerThread", "stopWeakRefCleanerThread", "uninstall", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "updateRunningState", "(Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;Ljava/lang/String;)V", "updateState", "(Lkotlin/coroutines/Continuation;Ljava/lang/String;)V", "(Lkotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;Lkotlin/coroutines/Continuation;Ljava/lang/String;)V", "", "Lkotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;", "map", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "builder", "indent", "build", "(Lkotlinx/coroutines/Job;Ljava/util/Map;Ljava/lang/StringBuilder;Ljava/lang/String;)V", "isFinished", "(Lkotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;)Z", "(Lkotlin/coroutines/Continuation;)Lkotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;", "(Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;)Lkotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;", "realCaller", "(Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;)Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "toStackTraceFrame", "(Ljava/util/List;)Lkotlinx/coroutines/debug/internal/StackTraceFrame;", "toStringWithQuotes", "(Ljava/lang/Object;)Ljava/lang/String;", "ARTIFICIAL_FRAME_MESSAGE", "Ljava/lang/String;", "Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap;", "callerInfoCache", "Lkotlinx/coroutines/debug/internal/ConcurrentWeakMap;", "", "getCapturedCoroutines", "()Ljava/util/Set;", "capturedCoroutines", "capturedCoroutinesMap", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "coroutineStateLock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "Ljava/text/SimpleDateFormat;", "dateFormat", "Ljava/text/SimpleDateFormat;", "dynamicAttach", "Lkotlin/jvm/functions/Function1;", "enableCreationStackTraces", "Z", "getEnableCreationStackTraces", "()Z", "setEnableCreationStackTraces", "(Z)V", "installations", "I", "isInstalled$kotlinx_coroutines_core", "isInstalled", "sanitizeStackTraces", "getSanitizeStackTraces", "setSanitizeStackTraces", "weakRefCleanerThread", "Ljava/lang/Thread;", "getDebugString", "getDebugString$annotations", "(Lkotlinx/coroutines/Job;)V", "debugString", "isInternalMethod", "(Ljava/lang/StackTraceElement;)Z", "CoroutineOwner", "kotlinx-coroutines-core"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class DebugProbesImpl {
   private static final String ARTIFICIAL_FRAME_MESSAGE = "Coroutine creation stacktrace";
   public static final DebugProbesImpl INSTANCE;
   private static final ConcurrentWeakMap<CoroutineStackFrame, DebugCoroutineInfoImpl> callerInfoCache;
   private static final ConcurrentWeakMap<CoroutineOwner<?>, Boolean> capturedCoroutinesMap;
   private static final ReentrantReadWriteLock coroutineStateLock;
   private static final SimpleDateFormat dateFormat;
   private static final DebugProbesImpl$SequenceNumberRefVolatile debugProbesImpl$SequenceNumberRefVolatile;
   private static final Function1<Boolean, Unit> dynamicAttach;
   private static boolean enableCreationStackTraces;
   private static volatile int installations;
   private static boolean sanitizeStackTraces;
   private static final AtomicLongFieldUpdater sequenceNumber$FU;
   private static Thread weakRefCleanerThread;

   static {
      DebugProbesImpl var0 = new DebugProbesImpl();
      INSTANCE = var0;
      dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
      capturedCoroutinesMap = new ConcurrentWeakMap(false, 1, (DefaultConstructorMarker)null);
      debugProbesImpl$SequenceNumberRefVolatile = new DebugProbesImpl$SequenceNumberRefVolatile(0L);
      coroutineStateLock = new ReentrantReadWriteLock();
      sanitizeStackTraces = true;
      enableCreationStackTraces = true;
      dynamicAttach = var0.getDynamicAttach();
      callerInfoCache = new ConcurrentWeakMap(true);
      sequenceNumber$FU = AtomicLongFieldUpdater.newUpdater(DebugProbesImpl$SequenceNumberRefVolatile.class, "sequenceNumber");
   }

   private DebugProbesImpl() {
   }

   private final void build(Job var1, Map<Job, DebugCoroutineInfoImpl> var2, StringBuilder var3, String var4) {
      DebugCoroutineInfoImpl var6 = (DebugCoroutineInfoImpl)var2.get(var1);
      String var5;
      if (var6 == null) {
         var5 = var4;
         if (!(var1 instanceof ScopeCoroutine)) {
            StringBuilder var9 = new StringBuilder();
            var9.append(var4);
            var9.append(this.getDebugString(var1));
            var9.append('\n');
            var3.append(var9.toString());
            var5 = Intrinsics.stringPlus(var4, "\t");
         }
      } else {
         StackTraceElement var10 = (StackTraceElement)CollectionsKt.firstOrNull(var6.lastObservedStackTrace());
         String var7 = var6.getState();
         StringBuilder var11 = new StringBuilder();
         var11.append(var4);
         var11.append(this.getDebugString(var1));
         var11.append(", continuation is ");
         var11.append(var7);
         var11.append(" at line ");
         var11.append(var10);
         var11.append('\n');
         var3.append(var11.toString());
         var5 = Intrinsics.stringPlus(var4, "\t");
      }

      Iterator var8 = var1.getChildren().iterator();

      while(var8.hasNext()) {
         this.build((Job)var8.next(), var2, var3, var5);
      }

   }

   private final <T> Continuation<T> createOwner(Continuation<? super T> var1, StackTraceFrame var2) {
      if (!this.isInstalled$kotlinx_coroutines_core()) {
         return var1;
      } else {
         CoroutineOwner var3 = new CoroutineOwner(var1, new DebugCoroutineInfoImpl(var1.getContext(), var2, sequenceNumber$FU.incrementAndGet(debugProbesImpl$SequenceNumberRefVolatile)), (CoroutineStackFrame)var2);
         ConcurrentWeakMap var4 = capturedCoroutinesMap;
         ((Map)var4).put(var3, true);
         if (!this.isInstalled$kotlinx_coroutines_core()) {
            var4.clear();
         }

         return (Continuation)var3;
      }
   }

   private final <R> List<R> dumpCoroutinesInfoImpl(Function2<? super CoroutineOwner<?>, ? super CoroutineContext, ? extends R> var1) {
      ReentrantReadWriteLock var7 = coroutineStateLock;
      ReentrantReadWriteLock.ReadLock var6 = var7.readLock();
      int var2 = var7.getWriteHoldCount();
      byte var5 = 0;
      byte var4 = 0;
      if (var2 == 0) {
         var2 = var7.getReadHoldCount();
      } else {
         var2 = 0;
      }

      int var3 = 0;

      while(var3 < var2) {
         ++var3;
         var6.unlock();
      }

      ReentrantReadWriteLock.WriteLock var15 = var7.writeLock();
      var15.lock();
      boolean var11 = false;

      List var13;
      try {
         var11 = true;
         DebugProbesImpl var8 = INSTANCE;
         if (!var8.isInstalled$kotlinx_coroutines_core()) {
            IllegalStateException var14 = new IllegalStateException("Debug probes are not installed".toString());
            throw var14;
         }

         Sequence var9 = CollectionsKt.asSequence((Iterable)var8.getCapturedCoroutines());
         Comparator var16 = new Comparator() {
            public final int compare(T var1, T var2) {
               return ComparisonsKt.compareValues((Comparable)((CoroutineOwner)var1).info.sequenceNumber, (Comparable)((CoroutineOwner)var2).info.sequenceNumber);
            }
         };
         var9 = SequencesKt.sortedWith(var9, (Comparator)var16);
         Function1 var17 = new Function1<CoroutineOwner<?>, R>(var1) {
            final Function2<CoroutineOwner<?>, CoroutineContext, R> $create;

            public {
               this.$create = var1;
            }

            public final R invoke(CoroutineOwner<?> var1) {
               boolean var2 = DebugProbesImpl.INSTANCE.isFinished(var1);
               Object var3 = null;
               Object var5;
               if (var2) {
                  var5 = var3;
               } else {
                  CoroutineContext var4 = var1.info.getContext();
                  if (var4 == null) {
                     var5 = var3;
                  } else {
                     var5 = this.$create.invoke(var1, var4);
                  }
               }

               return var5;
            }
         };
         var13 = SequencesKt.toList(SequencesKt.mapNotNull(var9, (Function1)var17));
         var11 = false;
      } finally {
         if (var11) {
            InlineMarker.finallyStart(1);
            var3 = var5;

            while(var3 < var2) {
               ++var3;
               var6.lock();
            }

            var15.unlock();
            InlineMarker.finallyEnd(1);
         }
      }

      InlineMarker.finallyStart(1);
      var3 = var4;

      while(var3 < var2) {
         ++var3;
         var6.lock();
      }

      var15.unlock();
      InlineMarker.finallyEnd(1);
      return var13;
   }

   private final void dumpCoroutinesSynchronized(PrintStream var1) {
      ReentrantReadWriteLock var6 = coroutineStateLock;
      ReentrantReadWriteLock.ReadLock var7 = var6.readLock();
      int var2 = var6.getWriteHoldCount();
      byte var5 = 0;
      byte var4 = 0;
      if (var2 == 0) {
         var2 = var6.getReadHoldCount();
      } else {
         var2 = 0;
      }

      int var3 = 0;

      while(var3 < var2) {
         ++var3;
         var7.unlock();
      }

      ReentrantReadWriteLock.WriteLock var8 = var6.writeLock();
      var8.lock();

      Throwable var10000;
      label962: {
         boolean var10001;
         label972: {
            Iterator var11;
            try {
               DebugProbesImpl var91 = INSTANCE;
               if (!var91.isInstalled$kotlinx_coroutines_core()) {
                  break label972;
               }

               var1.print(Intrinsics.stringPlus("Coroutines dump ", dateFormat.format(System.currentTimeMillis())));
               Sequence var9 = SequencesKt.filter(CollectionsKt.asSequence((Iterable)var91.getCapturedCoroutines()), (Function1)null.INSTANCE);
               Comparator var92 = new Comparator() {
                  public final int compare(T var1, T var2) {
                     return ComparisonsKt.compareValues((Comparable)((CoroutineOwner)var1).info.sequenceNumber, (Comparable)((CoroutineOwner)var2).info.sequenceNumber);
                  }
               };
               var11 = SequencesKt.sortedWith(var9, (Comparator)var92).iterator();
            } catch (Throwable var87) {
               var10000 = var87;
               var10001 = false;
               break label962;
            }

            while(true) {
               DebugProbesImpl var10;
               CoroutineOwner var12;
               DebugCoroutineInfoImpl var13;
               List var14;
               String var93;
               List var94;
               label953: {
                  label952: {
                     try {
                        if (!var11.hasNext()) {
                           break;
                        }

                        var12 = (CoroutineOwner)var11.next();
                        var13 = var12.info;
                        var94 = var13.lastObservedStackTrace();
                        var10 = INSTANCE;
                        var14 = var10.enhanceStackTraceWithThreadDumpImpl(var13.getState(), var13.lastObservedThread, var94);
                        if (!Intrinsics.areEqual(var13.getState(), "RUNNING")) {
                           break label952;
                        }
                     } catch (Throwable var86) {
                        var10000 = var86;
                        var10001 = false;
                        break label962;
                     }

                     if (var14 == var94) {
                        try {
                           var93 = Intrinsics.stringPlus(var13.getState(), " (Last suspension stacktrace, not an actual stacktrace)");
                           break label953;
                        } catch (Throwable var84) {
                           var10000 = var84;
                           var10001 = false;
                           break label962;
                        }
                     }
                  }

                  try {
                     var93 = var13.getState();
                  } catch (Throwable var83) {
                     var10000 = var83;
                     var10001 = false;
                     break label962;
                  }
               }

               try {
                  StringBuilder var15 = new StringBuilder();
                  var15.append("\n\nCoroutine ");
                  var15.append(var12.delegate);
                  var15.append(", state: ");
                  var15.append(var93);
                  var1.print(var15.toString());
                  if (var94.isEmpty()) {
                     var1.print(Intrinsics.stringPlus("\n\tat ", StackTraceRecoveryKt.artificialFrame("Coroutine creation stacktrace")));
                     var10.printStackTrace(var1, var13.getCreationStackTrace());
                     continue;
                  }
               } catch (Throwable var85) {
                  var10000 = var85;
                  var10001 = false;
                  break label962;
               }

               try {
                  var10.printStackTrace(var1, var14);
               } catch (Throwable var82) {
                  var10000 = var82;
                  var10001 = false;
                  break label962;
               }
            }

            try {
               Unit var88 = Unit.INSTANCE;
            } catch (Throwable var80) {
               var10000 = var80;
               var10001 = false;
               break label962;
            }

            var3 = var4;

            while(var3 < var2) {
               ++var3;
               var7.lock();
            }

            var8.unlock();
            return;
         }

         label928:
         try {
            IllegalStateException var90 = new IllegalStateException("Debug probes are not installed".toString());
            throw var90;
         } catch (Throwable var81) {
            var10000 = var81;
            var10001 = false;
            break label928;
         }
      }

      Throwable var89 = var10000;
      var3 = var5;

      while(var3 < var2) {
         ++var3;
         var7.lock();
      }

      var8.unlock();
      throw var89;
   }

   private final List<StackTraceElement> enhanceStackTraceWithThreadDumpImpl(String var1, Thread var2, List<StackTraceElement> var3) {
      if (Intrinsics.areEqual(var1, "RUNNING") && var2 != null) {
         Object var11;
         label141:
         try {
            Result.Companion var12 = Result.Companion;
            DebugProbesImpl var13 = (DebugProbesImpl)this;
            var11 = Result.constructor-impl(var2.getStackTrace());
         } catch (Throwable var10) {
            Result.Companion var14 = Result.Companion;
            var11 = Result.constructor-impl(ResultKt.createFailure(var10));
            break label141;
         }

         Object var15 = var11;
         if (Result.isFailure-impl(var11)) {
            var15 = null;
         }

         StackTraceElement[] var16 = (StackTraceElement[])var15;
         if (var16 == null) {
            return var3;
         } else {
            int var7 = var16.length;
            byte var6 = 0;
            int var4 = 0;

            while(true) {
               if (var4 >= var7) {
                  var4 = -1;
                  break;
               }

               StackTraceElement var17 = var16[var4];
               boolean var5;
               if (Intrinsics.areEqual(var17.getClassName(), "kotlin.coroutines.jvm.internal.BaseContinuationImpl") && Intrinsics.areEqual(var17.getMethodName(), "resumeWith") && Intrinsics.areEqual(var17.getFileName(), "ContinuationImpl.kt")) {
                  var5 = true;
               } else {
                  var5 = false;
               }

               if (var5) {
                  break;
               }

               ++var4;
            }

            Pair var18 = this.findContinuationStartIndex(var4, var16, var3);
            int var8 = ((Number)var18.component1()).intValue();
            var7 = ((Number)var18.component2()).intValue();
            if (var8 == -1) {
               return var3;
            } else {
               ArrayList var19 = new ArrayList(var3.size() + var4 - var8 - 1 - var7);

               int var20;
               for(var20 = var6; var20 < var4 - var7; ++var20) {
                  ((Collection)var19).add(var16[var20]);
               }

               var4 = var8 + 1;

               for(var20 = var3.size(); var4 < var20; ++var4) {
                  ((Collection)var19).add(var3.get(var4));
               }

               return (List)var19;
            }
         }
      } else {
         return var3;
      }
   }

   private final Pair<Integer, Integer> findContinuationStartIndex(int var1, StackTraceElement[] var2, List<StackTraceElement> var3) {
      for(int var4 = 0; var4 < 3; ++var4) {
         int var5 = INSTANCE.findIndexOfFrame(var1 - 1 - var4, var2, var3);
         if (var5 != -1) {
            return TuplesKt.to(var5, var4);
         }
      }

      return TuplesKt.to(-1, 0);
   }

   private final int findIndexOfFrame(int var1, StackTraceElement[] var2, List<StackTraceElement> var3) {
      StackTraceElement var7 = (StackTraceElement)ArraysKt.getOrNull(var2, var1);
      byte var5 = -1;
      if (var7 == null) {
         return -1;
      } else {
         Iterator var8 = var3.iterator();
         var1 = 0;

         int var4;
         while(true) {
            var4 = var5;
            if (!var8.hasNext()) {
               break;
            }

            StackTraceElement var6 = (StackTraceElement)var8.next();
            boolean var9;
            if (Intrinsics.areEqual(var6.getFileName(), var7.getFileName()) && Intrinsics.areEqual(var6.getClassName(), var7.getClassName()) && Intrinsics.areEqual(var6.getMethodName(), var7.getMethodName())) {
               var9 = true;
            } else {
               var9 = false;
            }

            if (var9) {
               var4 = var1;
               break;
            }

            ++var1;
         }

         return var4;
      }
   }

   private final Set<CoroutineOwner<?>> getCapturedCoroutines() {
      return capturedCoroutinesMap.keySet();
   }

   private final String getDebugString(Job var1) {
      String var2;
      if (var1 instanceof JobSupport) {
         var2 = ((JobSupport)var1).toDebugString();
      } else {
         var2 = var1.toString();
      }

      return var2;
   }

   // $FF: synthetic method
   private static void getDebugString$annotations(Job var0) {
   }

   private final Function1<Boolean, Unit> getDynamicAttach() {
      Object var16;
      label115: {
         Throwable var10000;
         Result.Companion var1;
         label114: {
            boolean var10001;
            try {
               var1 = Result.Companion;
               DebugProbesImpl var15 = (DebugProbesImpl)this;
               var16 = Class.forName("kotlinx.coroutines.debug.internal.ByteBuddyDynamicAttach").getConstructors()[0].newInstance();
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label114;
            }

            if (var16 != null) {
               label110:
               try {
                  var16 = Result.constructor-impl((Function1)TypeIntrinsics.beforeCheckcastToFunctionOfArity(var16, 1));
                  break label115;
               } catch (Throwable var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label110;
               }
            } else {
               label107:
               try {
                  NullPointerException var18 = new NullPointerException("null cannot be cast to non-null type kotlin.Function1<kotlin.Boolean, kotlin.Unit>");
                  throw var18;
               } catch (Throwable var12) {
                  var10000 = var12;
                  var10001 = false;
                  break label107;
               }
            }
         }

         Throwable var2 = var10000;
         var1 = Result.Companion;
         var16 = Result.constructor-impl(ResultKt.createFailure(var2));
      }

      Object var17 = var16;
      if (Result.isFailure-impl(var16)) {
         var17 = null;
      }

      return (Function1)var17;
   }

   private final boolean isFinished(CoroutineOwner<?> var1) {
      CoroutineContext var2 = var1.info.getContext();
      Job var3;
      if (var2 == null) {
         var3 = null;
      } else {
         var3 = (Job)var2.get((CoroutineContext.Key)Job.Key);
      }

      if (var3 == null) {
         return false;
      } else if (!var3.isCompleted()) {
         return false;
      } else {
         capturedCoroutinesMap.remove(var1);
         return true;
      }
   }

   private final boolean isInternalMethod(StackTraceElement var1) {
      return StringsKt.startsWith$default(var1.getClassName(), "kotlinx.coroutines", false, 2, (Object)null);
   }

   private final CoroutineOwner<?> owner(Continuation<?> var1) {
      boolean var2 = var1 instanceof CoroutineStackFrame;
      Object var3 = null;
      CoroutineStackFrame var4;
      if (var2) {
         var4 = (CoroutineStackFrame)var1;
      } else {
         var4 = null;
      }

      CoroutineOwner var5;
      if (var4 == null) {
         var5 = (CoroutineOwner)var3;
      } else {
         var5 = this.owner(var4);
      }

      return var5;
   }

   private final CoroutineOwner<?> owner(CoroutineStackFrame var1) {
      while(true) {
         CoroutineOwner var3;
         if (var1 instanceof CoroutineOwner) {
            var3 = (CoroutineOwner)var1;
         } else {
            CoroutineStackFrame var2 = var1.getCallerFrame();
            var1 = var2;
            if (var2 != null) {
               continue;
            }

            var3 = null;
         }

         return var3;
      }
   }

   private final void printStackTrace(PrintStream var1, List<StackTraceElement> var2) {
      Iterator var3 = ((Iterable)var2).iterator();

      while(var3.hasNext()) {
         var1.print(Intrinsics.stringPlus("\n\tat ", (StackTraceElement)var3.next()));
      }

   }

   private final void probeCoroutineCompleted(CoroutineOwner<?> var1) {
      capturedCoroutinesMap.remove(var1);
      CoroutineStackFrame var2 = var1.info.getLastObservedFrame$kotlinx_coroutines_core();
      if (var2 == null) {
         var2 = null;
      } else {
         var2 = this.realCaller(var2);
      }

      if (var2 != null) {
         callerInfoCache.remove(var2);
      }
   }

   private final CoroutineStackFrame realCaller(CoroutineStackFrame var1) {
      CoroutineStackFrame var2;
      do {
         var2 = var1.getCallerFrame();
         if (var2 == null) {
            return null;
         }

         var1 = var2;
      } while(var2.getStackTraceElement() == null);

      return var2;
   }

   private final <T extends Throwable> List<StackTraceElement> sanitizeStackTrace(T var1) {
      StackTraceElement[] var7 = var1.getStackTrace();
      int var6 = var7.length;
      int var2 = var7.length;
      int var3 = -1;
      int var4 = var2 - 1;
      var2 = var3;
      if (var4 >= 0) {
         var2 = var4;

         while(true) {
            var4 = var2 - 1;
            if (Intrinsics.areEqual(var7[var2].getClassName(), "kotlin.coroutines.jvm.internal.DebugProbesKt")) {
               break;
            }

            if (var4 < 0) {
               var2 = var3;
               break;
            }

            var2 = var4;
         }
      }

      if (!sanitizeStackTraces) {
         var4 = var6 - var2;
         ArrayList var11 = new ArrayList(var4);

         for(var3 = 0; var3 < var4; ++var3) {
            StackTraceElement var10;
            if (var3 == 0) {
               var10 = StackTraceRecoveryKt.artificialFrame("Coroutine creation stacktrace");
            } else {
               var10 = var7[var3 + var2];
            }

            var11.add(var10);
         }

         return (List)var11;
      } else {
         ArrayList var9 = new ArrayList(var6 - var2 + 1);
         Collection var8 = (Collection)var9;
         var8.add(StackTraceRecoveryKt.artificialFrame("Coroutine creation stacktrace"));

         label72:
         while(true) {
            ++var2;

            while(var2 < var6) {
               if (!this.isInternalMethod(var7[var2])) {
                  var8.add(var7[var2]);
                  continue label72;
               }

               var8.add(var7[var2]);

               for(var3 = var2 + 1; var3 < var6 && this.isInternalMethod(var7[var3]); ++var3) {
               }

               int var5 = var3 - 1;

               for(var4 = var5; var4 > var2 && var7[var4].getFileName() == null; --var4) {
               }

               if (var4 > var2 && var4 < var5) {
                  var8.add(var7[var4]);
               }

               var8.add(var7[var5]);
               var2 = var3;
            }

            return (List)var9;
         }
      }
   }

   private final void startWeakRefCleanerThread() {
      weakRefCleanerThread = ThreadsKt.thread$default(false, true, (ClassLoader)null, "Coroutines Debugger Cleaner", 0, (Function0)null.INSTANCE, 21, (Object)null);
   }

   private final void stopWeakRefCleanerThread() {
      Thread var1 = weakRefCleanerThread;
      if (var1 != null) {
         weakRefCleanerThread = null;
         var1.interrupt();
         var1.join();
      }
   }

   private final StackTraceFrame toStackTraceFrame(List<StackTraceElement> var1) {
      boolean var2 = var1.isEmpty();
      StackTraceFrame var3 = null;
      Object var4 = null;
      if (!var2) {
         ListIterator var5 = var1.listIterator(var1.size());
         StackTraceFrame var6 = (StackTraceFrame)var4;

         while(true) {
            var3 = var6;
            if (!var5.hasPrevious()) {
               break;
            }

            StackTraceElement var7 = (StackTraceElement)var5.previous();
            var6 = new StackTraceFrame((CoroutineStackFrame)var6, var7);
         }
      }

      return var3;
   }

   private final String toStringWithQuotes(Object var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append('"');
      var2.append(var1);
      var2.append('"');
      return var2.toString();
   }

   private final void updateRunningState(CoroutineStackFrame var1, String var2) {
      ReentrantReadWriteLock.ReadLock var7 = coroutineStateLock.readLock();
      var7.lock();

      Throwable var10000;
      label771: {
         boolean var3;
         DebugProbesImpl var9;
         boolean var10001;
         try {
            var9 = INSTANCE;
            var3 = var9.isInstalled$kotlinx_coroutines_core();
         } catch (Throwable var99) {
            var10000 = var99;
            var10001 = false;
            break label771;
         }

         if (!var3) {
            var7.unlock();
            return;
         }

         DebugCoroutineInfoImpl var5;
         ConcurrentWeakMap var8;
         try {
            var8 = callerInfoCache;
            var5 = (DebugCoroutineInfoImpl)var8.remove(var1);
         } catch (Throwable var98) {
            var10000 = var98;
            var10001 = false;
            break label771;
         }

         if (var5 == null) {
            CoroutineOwner var4;
            try {
               var4 = var9.owner(var1);
            } catch (Throwable var97) {
               var10000 = var97;
               var10001 = false;
               break label771;
            }

            CoroutineStackFrame var6 = null;
            DebugCoroutineInfoImpl var102;
            if (var4 == null) {
               var102 = null;
            } else {
               try {
                  var102 = var4.info;
               } catch (Throwable var96) {
                  var10000 = var96;
                  var10001 = false;
                  break label771;
               }
            }

            if (var102 == null) {
               var7.unlock();
               return;
            }

            CoroutineStackFrame var103;
            try {
               var103 = var102.getLastObservedFrame$kotlinx_coroutines_core();
            } catch (Throwable var95) {
               var10000 = var95;
               var10001 = false;
               break label771;
            }

            if (var103 != null) {
               try {
                  var6 = var9.realCaller(var103);
               } catch (Throwable var94) {
                  var10000 = var94;
                  var10001 = false;
                  break label771;
               }
            }

            var5 = var102;
            if (var6 != null) {
               try {
                  var8.remove(var6);
               } catch (Throwable var93) {
                  var10000 = var93;
                  var10001 = false;
                  break label771;
               }

               var5 = var102;
            }
         }

         try {
            var5.updateState$kotlinx_coroutines_core(var2, (Continuation)var1);
            var1 = var9.realCaller(var1);
         } catch (Throwable var92) {
            var10000 = var92;
            var10001 = false;
            break label771;
         }

         if (var1 == null) {
            var7.unlock();
            return;
         }

         try {
            ((Map)var8).put(var1, var5);
            Unit var101 = Unit.INSTANCE;
         } catch (Throwable var91) {
            var10000 = var91;
            var10001 = false;
            break label771;
         }

         var7.unlock();
         return;
      }

      Throwable var100 = var10000;
      var7.unlock();
      throw var100;
   }

   private final void updateState(Continuation<?> var1, String var2) {
      if (this.isInstalled$kotlinx_coroutines_core()) {
         if (Intrinsics.areEqual(var2, "RUNNING") && KotlinVersion.CURRENT.isAtLeast(1, 3, 30)) {
            CoroutineStackFrame var4;
            if (var1 instanceof CoroutineStackFrame) {
               var4 = (CoroutineStackFrame)var1;
            } else {
               var4 = null;
            }

            if (var4 != null) {
               this.updateRunningState(var4, var2);
            }
         } else {
            CoroutineOwner var3 = this.owner(var1);
            if (var3 != null) {
               this.updateState(var3, var1, var2);
            }
         }
      }
   }

   private final void updateState(CoroutineOwner<?> var1, Continuation<?> var2, String var3) {
      ReentrantReadWriteLock.ReadLock var5 = coroutineStateLock.readLock();
      var5.lock();

      Throwable var10000;
      label78: {
         boolean var10001;
         boolean var4;
         try {
            var4 = INSTANCE.isInstalled$kotlinx_coroutines_core();
         } catch (Throwable var11) {
            var10000 = var11;
            var10001 = false;
            break label78;
         }

         if (!var4) {
            var5.unlock();
            return;
         }

         try {
            var1.info.updateState$kotlinx_coroutines_core(var3, var2);
            Unit var13 = Unit.INSTANCE;
         } catch (Throwable var10) {
            var10000 = var10;
            var10001 = false;
            break label78;
         }

         var5.unlock();
         return;
      }

      Throwable var12 = var10000;
      var5.unlock();
      throw var12;
   }

   public final void dumpCoroutines(PrintStream var1) {
      synchronized(var1){}

      try {
         INSTANCE.dumpCoroutinesSynchronized(var1);
         Unit var2 = Unit.INSTANCE;
      } finally {
         ;
      }

   }

   public final List<DebugCoroutineInfo> dumpCoroutinesInfo() {
      ReentrantReadWriteLock var6 = coroutineStateLock;
      ReentrantReadWriteLock.ReadLock var5 = var6.readLock();
      int var1 = var6.getWriteHoldCount();
      byte var3 = 0;
      byte var4 = 0;
      if (var1 == 0) {
         var1 = var6.getReadHoldCount();
      } else {
         var1 = 0;
      }

      int var2 = 0;

      while(var2 < var1) {
         ++var2;
         var5.unlock();
      }

      ReentrantReadWriteLock.WriteLock var12 = var6.writeLock();
      var12.lock();
      boolean var10 = false;

      List var14;
      try {
         var10 = true;
         DebugProbesImpl var7 = INSTANCE;
         if (!var7.isInstalled$kotlinx_coroutines_core()) {
            IllegalStateException var15 = new IllegalStateException("Debug probes are not installed".toString());
            throw var15;
         }

         Sequence var13 = CollectionsKt.asSequence((Iterable)var7.getCapturedCoroutines());
         Comparator var8 = new Comparator() {
            public final int compare(T var1, T var2) {
               return ComparisonsKt.compareValues((Comparable)((CoroutineOwner)var1).info.sequenceNumber, (Comparable)((CoroutineOwner)var2).info.sequenceNumber);
            }
         };
         var13 = SequencesKt.sortedWith(var13, (Comparator)var8);
         Function1 var16 = new Function1<CoroutineOwner<?>, DebugCoroutineInfo>() {
            public final DebugCoroutineInfo invoke(CoroutineOwner<?> var1) {
               boolean var2 = DebugProbesImpl.INSTANCE.isFinished(var1);
               Object var3 = null;
               DebugCoroutineInfo var5;
               if (var2) {
                  var5 = (DebugCoroutineInfo)var3;
               } else {
                  CoroutineContext var4 = var1.info.getContext();
                  if (var4 == null) {
                     var5 = (DebugCoroutineInfo)var3;
                  } else {
                     var5 = new DebugCoroutineInfo(var1.info, var4);
                  }
               }

               return var5;
            }
         };
         var14 = SequencesKt.toList(SequencesKt.mapNotNull(var13, (Function1)var16));
         var10 = false;
      } finally {
         if (var10) {
            var2 = var3;

            while(var2 < var1) {
               ++var2;
               var5.lock();
            }

            var12.unlock();
         }
      }

      var2 = var4;

      while(var2 < var1) {
         ++var2;
         var5.lock();
      }

      var12.unlock();
      return var14;
   }

   public final Object[] dumpCoroutinesInfoAsJsonAndReferences() {
      List var5 = this.dumpCoroutinesInfo();
      int var1 = var5.size();
      ArrayList var7 = new ArrayList(var1);
      ArrayList var6 = new ArrayList(var1);
      ArrayList var8 = new ArrayList(var1);
      Iterator var9 = var5.iterator();

      Object[] var4;
      String var13;
      while(var9.hasNext()) {
         DebugCoroutineInfo var10;
         CoroutineContext var11;
         label27: {
            var10 = (DebugCoroutineInfo)var9.next();
            var11 = var10.getContext();
            CoroutineName var2 = (CoroutineName)var11.get((CoroutineContext.Key)CoroutineName.Key);
            var4 = null;
            if (var2 != null) {
               var13 = var2.getName();
               if (var13 != null) {
                  var13 = this.toStringWithQuotes(var13);
                  break label27;
               }
            }

            var13 = null;
         }

         CoroutineDispatcher var3 = (CoroutineDispatcher)var11.get((CoroutineContext.Key)CoroutineDispatcher.Key);
         String var14;
         if (var3 == null) {
            var14 = null;
         } else {
            var14 = this.toStringWithQuotes(var3);
         }

         StringBuilder var12 = new StringBuilder();
         var12.append("\n                {\n                    \"name\": ");
         var12.append(var13);
         var12.append(",\n                    \"id\": ");
         CoroutineId var15 = (CoroutineId)var11.get((CoroutineContext.Key)CoroutineId.Key);
         Long var16;
         if (var15 == null) {
            var16 = var4;
         } else {
            var16 = var15.getId();
         }

         var12.append(var16);
         var12.append(",\n                    \"dispatcher\": ");
         var12.append(var14);
         var12.append(",\n                    \"sequenceNumber\": ");
         var12.append(var10.getSequenceNumber());
         var12.append(",\n                    \"state\": \"");
         var12.append(var10.getState());
         var12.append("\"\n                } \n                ");
         var8.add(StringsKt.trimIndent(var12.toString()));
         var6.add(var10.getLastObservedFrame());
         var7.add(var10.getLastObservedThread());
      }

      StringBuilder var18 = new StringBuilder();
      var18.append('[');
      var18.append(CollectionsKt.joinToString$default((Iterable)var8, (CharSequence)null, (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 63, (Object)null));
      var18.append(']');
      var13 = var18.toString();
      Object[] var17 = ((Collection)var7).toArray(new Thread[0]);
      Objects.requireNonNull(var17, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
      var4 = ((Collection)var6).toArray(new CoroutineStackFrame[0]);
      Objects.requireNonNull(var4, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
      Object[] var19 = ((Collection)var5).toArray(new DebugCoroutineInfo[0]);
      Objects.requireNonNull(var19, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
      return new Object[]{var13, var17, var4, var19};
   }

   public final List<DebuggerInfo> dumpDebuggerInfo() {
      ReentrantReadWriteLock var6 = coroutineStateLock;
      ReentrantReadWriteLock.ReadLock var5 = var6.readLock();
      int var1 = var6.getWriteHoldCount();
      byte var3 = 0;
      byte var4 = 0;
      if (var1 == 0) {
         var1 = var6.getReadHoldCount();
      } else {
         var1 = 0;
      }

      int var2 = 0;

      while(var2 < var1) {
         ++var2;
         var5.unlock();
      }

      ReentrantReadWriteLock.WriteLock var12 = var6.writeLock();
      var12.lock();
      boolean var10 = false;

      List var15;
      try {
         var10 = true;
         DebugProbesImpl var7 = INSTANCE;
         if (!var7.isInstalled$kotlinx_coroutines_core()) {
            IllegalStateException var16 = new IllegalStateException("Debug probes are not installed".toString());
            throw var16;
         }

         Sequence var8 = CollectionsKt.asSequence((Iterable)var7.getCapturedCoroutines());
         Comparator var13 = new Comparator() {
            public final int compare(T var1, T var2) {
               return ComparisonsKt.compareValues((Comparable)((CoroutineOwner)var1).info.sequenceNumber, (Comparable)((CoroutineOwner)var2).info.sequenceNumber);
            }
         };
         var8 = SequencesKt.sortedWith(var8, (Comparator)var13);
         Function1 var14 = new Function1<CoroutineOwner<?>, DebuggerInfo>() {
            public final DebuggerInfo invoke(CoroutineOwner<?> var1) {
               boolean var2 = DebugProbesImpl.INSTANCE.isFinished(var1);
               Object var3 = null;
               DebuggerInfo var5;
               if (var2) {
                  var5 = (DebuggerInfo)var3;
               } else {
                  CoroutineContext var4 = var1.info.getContext();
                  if (var4 == null) {
                     var5 = (DebuggerInfo)var3;
                  } else {
                     var5 = new DebuggerInfo(var1.info, var4);
                  }
               }

               return var5;
            }
         };
         var15 = SequencesKt.toList(SequencesKt.mapNotNull(var8, (Function1)var14));
         var10 = false;
      } finally {
         if (var10) {
            var2 = var3;

            while(var2 < var1) {
               ++var2;
               var5.lock();
            }

            var12.unlock();
         }
      }

      var2 = var4;

      while(var2 < var1) {
         ++var2;
         var5.lock();
      }

      var12.unlock();
      return var15;
   }

   public final List<StackTraceElement> enhanceStackTraceWithThreadDump(DebugCoroutineInfo var1, List<StackTraceElement> var2) {
      return this.enhanceStackTraceWithThreadDumpImpl(var1.getState(), var1.getLastObservedThread(), var2);
   }

   public final String enhanceStackTraceWithThreadDumpAsJson(DebugCoroutineInfo var1) {
      List var6 = this.enhanceStackTraceWithThreadDump(var1, var1.lastObservedStackTrace());
      List var2 = (List)(new ArrayList());
      Iterator var4 = var6.iterator();

      while(var4.hasNext()) {
         StackTraceElement var5 = (StackTraceElement)var4.next();
         StringBuilder var3 = new StringBuilder();
         var3.append("\n                {\n                    \"declaringClass\": \"");
         var3.append(var5.getClassName());
         var3.append("\",\n                    \"methodName\": \"");
         var3.append(var5.getMethodName());
         var3.append("\",\n                    \"fileName\": ");
         String var7 = var5.getFileName();
         if (var7 == null) {
            var7 = null;
         } else {
            var7 = this.toStringWithQuotes(var7);
         }

         var3.append(var7);
         var3.append(",\n                    \"lineNumber\": ");
         var3.append(var5.getLineNumber());
         var3.append("\n                }\n                ");
         var2.add(StringsKt.trimIndent(var3.toString()));
      }

      StringBuilder var8 = new StringBuilder();
      var8.append('[');
      var8.append(CollectionsKt.joinToString$default((Iterable)var2, (CharSequence)null, (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 63, (Object)null));
      var8.append(']');
      return var8.toString();
   }

   public final boolean getEnableCreationStackTraces() {
      return enableCreationStackTraces;
   }

   public final boolean getSanitizeStackTraces() {
      return sanitizeStackTraces;
   }

   public final String hierarchyToString(Job var1) {
      ReentrantReadWriteLock var7 = coroutineStateLock;
      ReentrantReadWriteLock.ReadLock var6 = var7.readLock();
      int var2 = var7.getWriteHoldCount();
      byte var4 = 0;
      byte var5 = 0;
      if (var2 == 0) {
         var2 = var7.getReadHoldCount();
      } else {
         var2 = 0;
      }

      int var3 = 0;

      while(var3 < var2) {
         ++var3;
         var6.unlock();
      }

      ReentrantReadWriteLock.WriteLock var71 = var7.writeLock();
      var71.lock();

      Throwable var10000;
      label823: {
         Iterable var9;
         Collection var73;
         Iterator var75;
         boolean var10001;
         label822: {
            try {
               DebugProbesImpl var8 = INSTANCE;
               if (var8.isInstalled$kotlinx_coroutines_core()) {
                  var9 = (Iterable)var8.getCapturedCoroutines();
                  ArrayList var72 = new ArrayList();
                  var73 = (Collection)var72;
                  var75 = var9.iterator();
                  break label822;
               }
            } catch (Throwable var66) {
               var10000 = var66;
               var10001 = false;
               break label823;
            }

            try {
               IllegalStateException var67 = new IllegalStateException("Debug probes are not installed".toString());
               throw var67;
            } catch (Throwable var63) {
               var10000 = var63;
               var10001 = false;
               break label823;
            }
         }

         label816:
         while(true) {
            boolean var70;
            Object var10;
            label833: {
               label813: {
                  label812: {
                     try {
                        if (!var75.hasNext()) {
                           break label813;
                        }

                        var10 = var75.next();
                        if (((CoroutineOwner)var10).delegate.getContext().get((CoroutineContext.Key)Job.Key) != null) {
                           break label812;
                        }
                     } catch (Throwable var65) {
                        var10000 = var65;
                        var10001 = false;
                        break;
                     }

                     var70 = false;
                     break label833;
                  }

                  var70 = true;
                  break label833;
               }

               Map var76;
               Iterator var78;
               try {
                  var9 = (Iterable)((List)var73);
                  var3 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var9, 10)), 16);
                  LinkedHashMap var74 = new LinkedHashMap(var3);
                  var76 = (Map)var74;
                  var78 = var9.iterator();
               } catch (Throwable var61) {
                  var10000 = var61;
                  var10001 = false;
                  break;
               }

               while(true) {
                  try {
                     if (!var78.hasNext()) {
                        break;
                     }

                     Object var77 = var78.next();
                     var76.put(JobKt.getJob(((CoroutineOwner)var77).delegate.getContext()), ((CoroutineOwner)var77).info);
                  } catch (Throwable var62) {
                     var10000 = var62;
                     var10001 = false;
                     break label816;
                  }
               }

               String var69;
               try {
                  StringBuilder var79 = new StringBuilder();
                  INSTANCE.build(var1, var76, var79, "");
                  var69 = var79.toString();
                  Intrinsics.checkNotNullExpressionValue(var69, "StringBuilder().apply(builderAction).toString()");
               } catch (Throwable var60) {
                  var10000 = var60;
                  var10001 = false;
                  break;
               }

               var3 = var5;

               while(var3 < var2) {
                  ++var3;
                  var6.lock();
               }

               var71.unlock();
               return var69;
            }

            if (var70) {
               try {
                  var73.add(var10);
               } catch (Throwable var64) {
                  var10000 = var64;
                  var10001 = false;
                  break;
               }
            }
         }
      }

      Throwable var68 = var10000;
      var3 = var4;

      while(var3 < var2) {
         ++var3;
         var6.lock();
      }

      var71.unlock();
      throw var68;
   }

   public final void install() {
      ReentrantReadWriteLock var9 = coroutineStateLock;
      ReentrantReadWriteLock.ReadLock var8 = var9.readLock();
      int var1 = var9.getWriteHoldCount();
      byte var3 = 0;
      byte var5 = 0;
      byte var4 = 0;
      byte var6 = 0;
      if (var1 == 0) {
         var1 = var9.getReadHoldCount();
      } else {
         var1 = 0;
      }

      int var2 = 0;

      while(var2 < var1) {
         ++var2;
         var8.unlock();
      }

      ReentrantReadWriteLock.WriteLock var41 = var9.writeLock();
      var41.lock();

      Throwable var10000;
      label593: {
         DebugProbesImpl var10;
         boolean var10001;
         try {
            var10 = INSTANCE;
            ++installations;
            var2 = installations;
         } catch (Throwable var40) {
            var10000 = var40;
            var10001 = false;
            break label593;
         }

         if (var2 > 1) {
            var2 = var6;

            while(var2 < var1) {
               ++var2;
               var8.lock();
            }

            var41.unlock();
            return;
         }

         boolean var7;
         try {
            var10.startWeakRefCleanerThread();
            var7 = AgentInstallationType.INSTANCE.isInstalledStatically$kotlinx_coroutines_core();
         } catch (Throwable var39) {
            var10000 = var39;
            var10001 = false;
            break label593;
         }

         if (var7) {
            var2 = var3;

            while(var2 < var1) {
               ++var2;
               var8.lock();
            }

            var41.unlock();
            return;
         }

         Function1 var42;
         try {
            var42 = dynamicAttach;
         } catch (Throwable var38) {
            var10000 = var38;
            var10001 = false;
            break label593;
         }

         if (var42 != null) {
            try {
               var42.invoke(true);
            } catch (Throwable var37) {
               var10000 = var37;
               var10001 = false;
               break label593;
            }
         }

         try {
            Unit var44 = Unit.INSTANCE;
         } catch (Throwable var36) {
            var10000 = var36;
            var10001 = false;
            break label593;
         }

         var2 = var5;

         while(var2 < var1) {
            ++var2;
            var8.lock();
         }

         var41.unlock();
         return;
      }

      Throwable var43 = var10000;
      var2 = var4;

      while(var2 < var1) {
         ++var2;
         var8.lock();
      }

      var41.unlock();
      throw var43;
   }

   public final boolean isInstalled$kotlinx_coroutines_core() {
      boolean var1;
      if (installations > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final <T> Continuation<T> probeCoroutineCreated$kotlinx_coroutines_core(Continuation<? super T> var1) {
      if (!this.isInstalled$kotlinx_coroutines_core()) {
         return var1;
      } else if (this.owner(var1) != null) {
         return var1;
      } else {
         StackTraceFrame var2;
         if (enableCreationStackTraces) {
            var2 = this.toStackTraceFrame(this.sanitizeStackTrace((Throwable)(new Exception())));
         } else {
            var2 = null;
            StackTraceFrame var3 = (StackTraceFrame)null;
         }

         return this.createOwner(var1, var2);
      }
   }

   public final void probeCoroutineResumed$kotlinx_coroutines_core(Continuation<?> var1) {
      this.updateState(var1, "RUNNING");
   }

   public final void probeCoroutineSuspended$kotlinx_coroutines_core(Continuation<?> var1) {
      this.updateState(var1, "SUSPENDED");
   }

   public final void setEnableCreationStackTraces(boolean var1) {
      enableCreationStackTraces = var1;
   }

   public final void setSanitizeStackTraces(boolean var1) {
      sanitizeStackTraces = var1;
   }

   public final void uninstall() {
      ReentrantReadWriteLock var9 = coroutineStateLock;
      ReentrantReadWriteLock.ReadLock var8 = var9.readLock();
      int var1 = var9.getWriteHoldCount();
      byte var4 = 0;
      byte var3 = 0;
      byte var5 = 0;
      byte var6 = 0;
      if (var1 == 0) {
         var1 = var9.getReadHoldCount();
      } else {
         var1 = 0;
      }

      int var2 = 0;

      while(var2 < var1) {
         ++var2;
         var8.unlock();
      }

      ReentrantReadWriteLock.WriteLock var53 = var9.writeLock();
      var53.lock();

      Throwable var10000;
      label761: {
         DebugProbesImpl var10;
         boolean var10001;
         label750: {
            try {
               var10 = INSTANCE;
               if (var10.isInstalled$kotlinx_coroutines_core()) {
                  --installations;
                  var2 = installations;
                  break label750;
               }
            } catch (Throwable var52) {
               var10000 = var52;
               var10001 = false;
               break label761;
            }

            try {
               IllegalStateException var54 = new IllegalStateException("Agent was not installed".toString());
               throw var54;
            } catch (Throwable var51) {
               var10000 = var51;
               var10001 = false;
               break label761;
            }
         }

         if (var2 != 0) {
            var2 = var6;

            while(var2 < var1) {
               ++var2;
               var8.lock();
            }

            var53.unlock();
            return;
         }

         boolean var7;
         try {
            var10.stopWeakRefCleanerThread();
            capturedCoroutinesMap.clear();
            callerInfoCache.clear();
            var7 = AgentInstallationType.INSTANCE.isInstalledStatically$kotlinx_coroutines_core();
         } catch (Throwable var50) {
            var10000 = var50;
            var10001 = false;
            break label761;
         }

         if (var7) {
            var2 = var4;

            while(var2 < var1) {
               ++var2;
               var8.lock();
            }

            var53.unlock();
            return;
         }

         Function1 var55;
         try {
            var55 = dynamicAttach;
         } catch (Throwable var49) {
            var10000 = var49;
            var10001 = false;
            break label761;
         }

         if (var55 != null) {
            try {
               var55.invoke(false);
            } catch (Throwable var48) {
               var10000 = var48;
               var10001 = false;
               break label761;
            }
         }

         try {
            Unit var57 = Unit.INSTANCE;
         } catch (Throwable var47) {
            var10000 = var47;
            var10001 = false;
            break label761;
         }

         var2 = var3;

         while(var2 < var1) {
            ++var2;
            var8.lock();
         }

         var53.unlock();
         return;
      }

      Throwable var56 = var10000;
      var2 = var5;

      while(var2 < var1) {
         ++var2;
         var8.lock();
      }

      var53.unlock();
      throw var56;
   }

   @Metadata(
      d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00020\u0003B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u001e\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0016ø\u0001\u0000¢\u0006\u0002\u0010\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\rX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"},
      d2 = {"Lkotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;", "T", "Lkotlin/coroutines/Continuation;", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "delegate", "info", "Lkotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;", "frame", "(Lkotlin/coroutines/Continuation;Lkotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;)V", "callerFrame", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "context", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "getStackTraceElement", "Ljava/lang/StackTraceElement;", "resumeWith", "", "result", "Lkotlin/Result;", "(Ljava/lang/Object;)V", "toString", "", "kotlinx-coroutines-core"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private static final class CoroutineOwner<T> implements Continuation<T>, CoroutineStackFrame {
      public final Continuation<T> delegate;
      private final CoroutineStackFrame frame;
      public final DebugCoroutineInfoImpl info;

      public CoroutineOwner(Continuation<? super T> var1, DebugCoroutineInfoImpl var2, CoroutineStackFrame var3) {
         this.delegate = var1;
         this.info = var2;
         this.frame = var3;
      }

      public CoroutineStackFrame getCallerFrame() {
         CoroutineStackFrame var1 = this.frame;
         if (var1 == null) {
            var1 = null;
         } else {
            var1 = var1.getCallerFrame();
         }

         return var1;
      }

      public CoroutineContext getContext() {
         return this.delegate.getContext();
      }

      public StackTraceElement getStackTraceElement() {
         CoroutineStackFrame var1 = this.frame;
         StackTraceElement var2;
         if (var1 == null) {
            var2 = null;
         } else {
            var2 = var1.getStackTraceElement();
         }

         return var2;
      }

      public void resumeWith(Object var1) {
         DebugProbesImpl.INSTANCE.probeCoroutineCompleted(this);
         this.delegate.resumeWith(var1);
      }

      public String toString() {
         return this.delegate.toString();
      }
   }
}
