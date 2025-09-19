package kotlinx.coroutines.flow;

import java.util.Collection;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.internal.CombineKt;

// $FF: synthetic class
@Metadata(
   d1 = {"\u0000d\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u001c\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aq\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0003\u0018\u0001\"\u0004\b\u0001\u0010\u00022\u001e\u0010\u0004\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00010\u0005\"\b\u0012\u0004\u0012\u0002H\u00030\u00012*\b\u0004\u0010\u0006\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\n\u001ae\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0003\u0018\u0001\"\u0004\b\u0001\u0010\u00022\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00010\u000b2*\b\u0004\u0010\u0006\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\f\u001aº\u0001\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u000f\"\u0004\b\u0003\u0010\u0010\"\u0004\b\u0004\u0010\u0011\"\u0004\b\u0005\u0010\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00100\u00012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00110\u00012:\u0010\u0006\u001a6\b\u0001\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0017ø\u0001\u0000¢\u0006\u0002\u0010\u0018\u001a \u0001\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u000f\"\u0004\b\u0003\u0010\u0010\"\u0004\b\u0004\u0010\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00100\u000124\u0010\u0006\u001a0\b\u0001\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u0002H\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0019ø\u0001\u0000¢\u0006\u0002\u0010\u001a\u001a\u0088\u0001\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u000f\"\u0004\b\u0003\u0010\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u000120\b\u0001\u0010\u0006\u001a*\b\u0001\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001bø\u0001\u0000¢\u0006\u0002\u0010\u001c\u001a\u008a\u0001\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012F\u0010\u0006\u001aB\b\u0001\u0012\u0013\u0012\u0011H\r¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\u000e¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(!\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001dø\u0001\u0000¢\u0006\u0002\u0010\"\u001a\u0082\u0001\u0010#\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0003\u0018\u0001\"\u0004\b\u0001\u0010\u00022\u001e\u0010\u0004\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00010\u0005\"\b\u0012\u0004\u0012\u0002H\u00030\u00012;\b\u0005\u0010\u0006\u001a5\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001d¢\u0006\u0002\b&H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010'\u001av\u0010#\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0003\u0018\u0001\"\u0004\b\u0001\u0010\u00022\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00010\u000b2;\b\u0005\u0010\u0006\u001a5\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001d¢\u0006\u0002\b&H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010(\u001aÍ\u0001\u0010#\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u000f\"\u0004\b\u0003\u0010\u0010\"\u0004\b\u0004\u0010\u0011\"\u0004\b\u0005\u0010\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00100\u00012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00110\u00012M\b\u0001\u0010\u0006\u001aG\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020$\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\b\u0012\u0006\u0012\u0004\u0018\u00010\t0)¢\u0006\u0002\b&ø\u0001\u0000¢\u0006\u0002\u0010*\u001a³\u0001\u0010#\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u000f\"\u0004\b\u0003\u0010\u0010\"\u0004\b\u0004\u0010\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00100\u00012G\b\u0001\u0010\u0006\u001aA\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020$\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u0002H\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0017¢\u0006\u0002\b&ø\u0001\u0000¢\u0006\u0002\u0010+\u001a\u0099\u0001\u0010#\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u000f\"\u0004\b\u0003\u0010\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u00012A\b\u0001\u0010\u0006\u001a;\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020$\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0019¢\u0006\u0002\b&ø\u0001\u0000¢\u0006\u0002\u0010,\u001a\u009d\u0001\u0010#\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012Y\b\u0001\u0010\u0006\u001aS\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020$\u0012\u0013\u0012\u0011H\r¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\u000e¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(!\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001b¢\u0006\u0002\b&ø\u0001\u0000¢\u0006\u0002\u0010-\u001a\u0084\u0001\u0010.\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0003\u0018\u0001\"\u0004\b\u0001\u0010\u00022\u001e\u0010\u0004\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00010\u0005\"\b\u0012\u0004\u0012\u0002H\u00030\u00012;\b\u0005\u0010\u0006\u001a5\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001d¢\u0006\u0002\b&H\u0082\bø\u0001\u0000¢\u0006\u0004\b/\u0010'\u001as\u00100\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0003\u0018\u0001\"\u0004\b\u0001\u0010\u00022\u001e\u0010\u0004\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00010\u0005\"\b\u0012\u0004\u0012\u0002H\u00030\u00012*\b\u0004\u0010\u0006\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0082\bø\u0001\u0000¢\u0006\u0004\b1\u0010\n\u001a!\u00102\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u0002H\u0003\u0018\u00010\u000503\"\u0004\b\u0000\u0010\u0003H\u0002¢\u0006\u0002\b4\u001a\u008a\u0001\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u0002*\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012F\u0010\u0006\u001aB\b\u0001\u0012\u0013\u0012\u0011H\r¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\u000e¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(!\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001dH\u0007ø\u0001\u0000¢\u0006\u0004\b5\u0010\"\u001a\u009d\u0001\u0010#\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u0002*\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012Y\b\u0001\u0010\u0006\u001aS\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020$\u0012\u0013\u0012\u0011H\r¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\u000e¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(!\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001b¢\u0006\u0002\b&H\u0007ø\u0001\u0000¢\u0006\u0004\b6\u0010-\u001ah\u00107\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u0002*\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u00108\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012(\u0010\u0006\u001a$\b\u0001\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001dø\u0001\u0000¢\u0006\u0002\u0010\"\u0082\u0002\u0004\n\u0002\b\u0019¨\u00069"},
   d2 = {"combine", "Lkotlinx/coroutines/flow/Flow;", "R", "T", "flows", "", "transform", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "([Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "T1", "T2", "T3", "T4", "T5", "flow", "flow2", "flow3", "flow4", "flow5", "Lkotlin/Function6;", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function6;)Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Function5;", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function5;)Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Function4;", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function4;)Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "a", "b", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "combineTransform", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lkotlin/ExtensionFunctionType;", "([Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Function7;", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function7;)Lkotlinx/coroutines/flow/Flow;", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function6;)Lkotlinx/coroutines/flow/Flow;", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function5;)Lkotlinx/coroutines/flow/Flow;", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function4;)Lkotlinx/coroutines/flow/Flow;", "combineTransformUnsafe", "combineTransformUnsafe$FlowKt__ZipKt", "combineUnsafe", "combineUnsafe$FlowKt__ZipKt", "nullArrayFactory", "Lkotlin/Function0;", "nullArrayFactory$FlowKt__ZipKt", "flowCombine", "flowCombineTransform", "zip", "other", "kotlinx-coroutines-core"},
   k = 5,
   mv = {1, 6, 0},
   xi = 48,
   xs = "kotlinx/coroutines/flow/FlowKt"
)
final class FlowKt__ZipKt {
   // $FF: synthetic method
   public static final <T, R> Flow<R> combine(Iterable<? extends Flow<? extends T>> var0, Function2<? super T[], ? super Continuation<? super R>, ? extends Object> var1) {
      Object[] var2 = ((Collection)CollectionsKt.toList(var0)).toArray(new Flow[0]);
      Objects.requireNonNull(var2, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
      Flow[] var3 = (Flow[])var2;
      Intrinsics.needClassReification();
      return (Flow)(new Flow<R>(var3, var1) {
         final Flow[] $flowArray$inlined;
         final Function2 $transform$inlined;

         public {
            this.$flowArray$inlined = var1;
            this.$transform$inlined = var2;
         }

         public Object collect(FlowCollector<? super R> var1, Continuation<? super Unit> var2) {
            Flow[] var4 = this.$flowArray$inlined;
            Intrinsics.needClassReification();
            Function0 var3 = (Function0)(new Function0<T[]>(this.$flowArray$inlined) {
               final Flow<T>[] $flowArray;

               public {
                  this.$flowArray = var1;
               }

               public final T[] invoke() {
                  int var1 = this.$flowArray.length;
                  Intrinsics.reifiedOperationMarker(0, "T?");
                  return new Object[var1];
               }
            });
            Intrinsics.needClassReification();
            Object var5 = CombineKt.combineInternal(var1, var4, var3, (Function3)(new Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object>(this.$transform$inlined, (Continuation)null) {
               final Function2<T[], Continuation<? super R>, Object> $transform;
               private Object L$0;
               Object L$1;
               int label;

               public {
                  this.$transform = var1;
               }

               public final Object invoke(FlowCollector<? super R> var1, T[] var2, Continuation<? super Unit> var3) {
                  Function3 var4 = new <anonymous constructor>(this.$transform, var3);
                  var4.L$0 = var1;
                  var4.L$1 = var2;
                  return var4.invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var2 = this.label;
                  FlowCollector var3;
                  if (var2 != 0) {
                     if (var2 != 1) {
                        if (var2 != 2) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var1);
                        return Unit.INSTANCE;
                     }

                     var3 = (FlowCollector)this.L$0;
                     ResultKt.throwOnFailure(var1);
                  } else {
                     ResultKt.throwOnFailure(var1);
                     var3 = (FlowCollector)this.L$0;
                     Object[] var4 = (Object[])this.L$1;
                     Function2 var6 = this.$transform;
                     this.L$0 = var3;
                     this.label = 1;
                     Object var7 = var6.invoke(var4, this);
                     var1 = var7;
                     if (var7 == var5) {
                        return var5;
                     }
                  }

                  Continuation var8 = (Continuation)this;
                  this.L$0 = null;
                  this.label = 2;
                  if (var3.emit(var1, var8) == var5) {
                     return var5;
                  } else {
                     return Unit.INSTANCE;
                  }
               }

               public final Object invokeSuspend$$forInline(Object var1) {
                  FlowCollector var4 = (FlowCollector)this.L$0;
                  Object[] var2 = (Object[])this.L$1;
                  Object var5 = this.$transform.invoke(var2, this);
                  Continuation var3 = (Continuation)this;
                  InlineMarker.mark(0);
                  var4.emit(var5, var3);
                  InlineMarker.mark(1);
                  return Unit.INSTANCE;
               }
            }), var2);
            return var5 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var5 : Unit.INSTANCE;
         }

         public Object collect$$forInline(FlowCollector var1, Continuation var2) {
            InlineMarker.mark(4);
            ContinuationImpl var10001 = new ContinuationImpl(this, var2) {
               int label;
               Object result;
               final <undefinedtype> this$0;

               public {
                  this.this$0 = var1;
               }

               public final Object invokeSuspend(Object var1) {
                  this.result = var1;
                  this.label |= Integer.MIN_VALUE;
                  return this.this$0.collect((FlowCollector)null, (Continuation)this);
               }
            };
            InlineMarker.mark(5);
            Flow[] var4 = this.$flowArray$inlined;
            Intrinsics.needClassReification();
            Function0 var3 = (Function0)(new Function0<T[]>(this.$flowArray$inlined) {
               final Flow<T>[] $flowArray;

               public {
                  this.$flowArray = var1;
               }

               public final T[] invoke() {
                  int var1 = this.$flowArray.length;
                  Intrinsics.reifiedOperationMarker(0, "T?");
                  return new Object[var1];
               }
            });
            Intrinsics.needClassReification();
            Function3 var5 = (Function3)(new Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object>(this.$transform$inlined, (Continuation)null) {
               final Function2<T[], Continuation<? super R>, Object> $transform;
               private Object L$0;
               Object L$1;
               int label;

               public {
                  this.$transform = var1;
               }

               public final Object invoke(FlowCollector<? super R> var1, T[] var2, Continuation<? super Unit> var3) {
                  Function3 var4 = new <anonymous constructor>(this.$transform, var3);
                  var4.L$0 = var1;
                  var4.L$1 = var2;
                  return var4.invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var2 = this.label;
                  FlowCollector var3;
                  if (var2 != 0) {
                     if (var2 != 1) {
                        if (var2 != 2) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var1);
                        return Unit.INSTANCE;
                     }

                     var3 = (FlowCollector)this.L$0;
                     ResultKt.throwOnFailure(var1);
                  } else {
                     ResultKt.throwOnFailure(var1);
                     var3 = (FlowCollector)this.L$0;
                     Object[] var4 = (Object[])this.L$1;
                     Function2 var6 = this.$transform;
                     this.L$0 = var3;
                     this.label = 1;
                     Object var7 = var6.invoke(var4, this);
                     var1 = var7;
                     if (var7 == var5) {
                        return var5;
                     }
                  }

                  Continuation var8 = (Continuation)this;
                  this.L$0 = null;
                  this.label = 2;
                  if (var3.emit(var1, var8) == var5) {
                     return var5;
                  } else {
                     return Unit.INSTANCE;
                  }
               }

               public final Object invokeSuspend$$forInline(Object var1) {
                  FlowCollector var4 = (FlowCollector)this.L$0;
                  Object[] var2 = (Object[])this.L$1;
                  Object var5 = this.$transform.invoke(var2, this);
                  Continuation var3 = (Continuation)this;
                  InlineMarker.mark(0);
                  var4.emit(var5, var3);
                  InlineMarker.mark(1);
                  return Unit.INSTANCE;
               }
            });
            InlineMarker.mark(0);
            CombineKt.combineInternal(var1, var4, var3, var5, var2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
         }
      });
   }

   public static final <T1, T2, R> Flow<R> combine(Flow<? extends T1> var0, Flow<? extends T2> var1, Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> var2) {
      return FlowKt.flowCombine(var0, var1, var2);
   }

   public static final <T1, T2, T3, R> Flow<R> combine(Flow<? extends T1> var0, Flow<? extends T2> var1, Flow<? extends T3> var2, Function4<? super T1, ? super T2, ? super T3, ? super Continuation<? super R>, ? extends Object> var3) {
      return (Flow)(new Flow<R>(new Flow[]{var0, var1, var2}, var3) {
         final Flow[] $flows$inlined;
         final Function4 $transform$inlined$1;

         public {
            this.$flows$inlined = var1;
            this.$transform$inlined$1 = var2;
         }

         public Object collect(FlowCollector var1, Continuation var2) {
            Object var3 = CombineKt.combineInternal(var1, this.$flows$inlined, FlowKt__ZipKt.nullArrayFactory$FlowKt__ZipKt(), (Function3)(new Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object>((Continuation)null, this.$transform$inlined$1) {
               final Function4 $transform$inlined;
               private Object L$0;
               Object L$1;
               int label;

               public {
                  this.$transform$inlined = var2;
               }

               public final Object invoke(FlowCollector<? super R> var1, Object[] var2, Continuation<? super Unit> var3) {
                  Function3 var4 = new <anonymous constructor>(var3, this.$transform$inlined);
                  var4.L$0 = var1;
                  var4.L$1 = var2;
                  return var4.invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var2 = this.label;
                  FlowCollector var3;
                  Continuation var4;
                  if (var2 != 0) {
                     if (var2 != 1) {
                        if (var2 != 2) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var1);
                        return Unit.INSTANCE;
                     }

                     var3 = (FlowCollector)this.L$0;
                     ResultKt.throwOnFailure(var1);
                  } else {
                     ResultKt.throwOnFailure(var1);
                     var3 = (FlowCollector)this.L$0;
                     Object[] var8 = (Object[])this.L$1;
                     var4 = (Continuation)this;
                     Function4 var9 = this.$transform$inlined;
                     Object var7 = var8[0];
                     Object var6 = var8[1];
                     var1 = var8[2];
                     this.L$0 = var3;
                     this.label = 1;
                     InlineMarker.mark(6);
                     Object var10 = var9.invoke(var7, var6, var1, this);
                     InlineMarker.mark(7);
                     var1 = var10;
                     if (var10 == var5) {
                        return var5;
                     }
                  }

                  var4 = (Continuation)this;
                  this.L$0 = null;
                  this.label = 2;
                  if (var3.emit(var1, var4) == var5) {
                     return var5;
                  } else {
                     return Unit.INSTANCE;
                  }
               }
            }), var2);
            return var3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var3 : Unit.INSTANCE;
         }
      });
   }

   public static final <T1, T2, T3, T4, R> Flow<R> combine(Flow<? extends T1> var0, Flow<? extends T2> var1, Flow<? extends T3> var2, Flow<? extends T4> var3, Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super Continuation<? super R>, ? extends Object> var4) {
      return (Flow)(new Flow<R>(new Flow[]{var0, var1, var2, var3}, var4) {
         final Flow[] $flows$inlined;
         final Function5 $transform$inlined$1;

         public {
            this.$flows$inlined = var1;
            this.$transform$inlined$1 = var2;
         }

         public Object collect(FlowCollector var1, Continuation var2) {
            Object var3 = CombineKt.combineInternal(var1, this.$flows$inlined, FlowKt__ZipKt.nullArrayFactory$FlowKt__ZipKt(), (Function3)(new Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object>((Continuation)null, this.$transform$inlined$1) {
               final Function5 $transform$inlined;
               private Object L$0;
               Object L$1;
               int label;

               public {
                  this.$transform$inlined = var2;
               }

               public final Object invoke(FlowCollector<? super R> var1, Object[] var2, Continuation<? super Unit> var3) {
                  Function3 var4 = new <anonymous constructor>(var3, this.$transform$inlined);
                  var4.L$0 = var1;
                  var4.L$1 = var2;
                  return var4.invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var2 = this.label;
                  FlowCollector var3;
                  if (var2 != 0) {
                     if (var2 != 1) {
                        if (var2 != 2) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var1);
                        return Unit.INSTANCE;
                     }

                     var3 = (FlowCollector)this.L$0;
                     ResultKt.throwOnFailure(var1);
                  } else {
                     ResultKt.throwOnFailure(var1);
                     var3 = (FlowCollector)this.L$0;
                     Object[] var6 = (Object[])this.L$1;
                     Continuation var9 = (Continuation)this;
                     Function5 var8 = this.$transform$inlined;
                     Object var4 = var6[0];
                     var1 = var6[1];
                     Object var7 = var6[2];
                     Object var11 = var6[3];
                     this.L$0 = var3;
                     this.label = 1;
                     InlineMarker.mark(6);
                     var4 = var8.invoke(var4, var1, var7, var11, this);
                     InlineMarker.mark(7);
                     var1 = var4;
                     if (var4 == var5) {
                        return var5;
                     }
                  }

                  Continuation var10 = (Continuation)this;
                  this.L$0 = null;
                  this.label = 2;
                  if (var3.emit(var1, var10) == var5) {
                     return var5;
                  } else {
                     return Unit.INSTANCE;
                  }
               }
            }), var2);
            return var3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var3 : Unit.INSTANCE;
         }
      });
   }

   public static final <T1, T2, T3, T4, T5, R> Flow<R> combine(Flow<? extends T1> var0, Flow<? extends T2> var1, Flow<? extends T3> var2, Flow<? extends T4> var3, Flow<? extends T5> var4, Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super Continuation<? super R>, ? extends Object> var5) {
      return (Flow)(new Flow<R>(new Flow[]{var0, var1, var2, var3, var4}, var5) {
         final Flow[] $flows$inlined;
         final Function6 $transform$inlined$1;

         public {
            this.$flows$inlined = var1;
            this.$transform$inlined$1 = var2;
         }

         public Object collect(FlowCollector var1, Continuation var2) {
            Object var3 = CombineKt.combineInternal(var1, this.$flows$inlined, FlowKt__ZipKt.nullArrayFactory$FlowKt__ZipKt(), (Function3)(new Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object>((Continuation)null, this.$transform$inlined$1) {
               final Function6 $transform$inlined;
               private Object L$0;
               Object L$1;
               int label;

               public {
                  this.$transform$inlined = var2;
               }

               public final Object invoke(FlowCollector<? super R> var1, Object[] var2, Continuation<? super Unit> var3) {
                  Function3 var4 = new <anonymous constructor>(var3, this.$transform$inlined);
                  var4.L$0 = var1;
                  var4.L$1 = var2;
                  return var4.invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var2 = this.label;
                  FlowCollector var3;
                  if (var2 != 0) {
                     if (var2 != 1) {
                        if (var2 != 2) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var1);
                        return Unit.INSTANCE;
                     }

                     var3 = (FlowCollector)this.L$0;
                     ResultKt.throwOnFailure(var1);
                  } else {
                     ResultKt.throwOnFailure(var1);
                     var3 = (FlowCollector)this.L$0;
                     Object[] var9 = (Object[])this.L$1;
                     Continuation var10 = (Continuation)this;
                     Function6 var11 = this.$transform$inlined;
                     Object var4 = var9[0];
                     Object var7 = var9[1];
                     Object var6 = var9[2];
                     Object var8 = var9[3];
                     Object var13 = var9[4];
                     this.L$0 = var3;
                     this.label = 1;
                     InlineMarker.mark(6);
                     var4 = var11.invoke(var4, var7, var6, var8, var13, this);
                     InlineMarker.mark(7);
                     var1 = var4;
                     if (var4 == var5) {
                        return var5;
                     }
                  }

                  Continuation var12 = (Continuation)this;
                  this.L$0 = null;
                  this.label = 2;
                  if (var3.emit(var1, var12) == var5) {
                     return var5;
                  } else {
                     return Unit.INSTANCE;
                  }
               }
            }), var2);
            return var3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var3 : Unit.INSTANCE;
         }
      });
   }

   // $FF: synthetic method
   public static final <T, R> Flow<R> combine(Flow<? extends T>[] var0, Function2<? super T[], ? super Continuation<? super R>, ? extends Object> var1) {
      Intrinsics.needClassReification();
      return (Flow)(new Flow<R>(var0, var1) {
         final Flow[] $flows$inlined;
         final Function2 $transform$inlined;

         public {
            this.$flows$inlined = var1;
            this.$transform$inlined = var2;
         }

         public Object collect(FlowCollector<? super R> var1, Continuation<? super Unit> var2) {
            Flow[] var3 = this.$flows$inlined;
            Intrinsics.needClassReification();
            Function0 var4 = (Function0)(new Function0<T[]>(this.$flows$inlined) {
               final Flow<T>[] $flows;

               public {
                  this.$flows = var1;
               }

               public final T[] invoke() {
                  int var1 = this.$flows.length;
                  Intrinsics.reifiedOperationMarker(0, "T?");
                  return new Object[var1];
               }
            });
            Intrinsics.needClassReification();
            Object var5 = CombineKt.combineInternal(var1, var3, var4, (Function3)(new Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object>(this.$transform$inlined, (Continuation)null) {
               final Function2<T[], Continuation<? super R>, Object> $transform;
               private Object L$0;
               Object L$1;
               int label;

               public {
                  this.$transform = var1;
               }

               public final Object invoke(FlowCollector<? super R> var1, T[] var2, Continuation<? super Unit> var3) {
                  Function3 var4 = new <anonymous constructor>(this.$transform, var3);
                  var4.L$0 = var1;
                  var4.L$1 = var2;
                  return var4.invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var2 = this.label;
                  FlowCollector var3;
                  if (var2 != 0) {
                     if (var2 != 1) {
                        if (var2 != 2) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var1);
                        return Unit.INSTANCE;
                     }

                     var3 = (FlowCollector)this.L$0;
                     ResultKt.throwOnFailure(var1);
                  } else {
                     ResultKt.throwOnFailure(var1);
                     var3 = (FlowCollector)this.L$0;
                     Object[] var4 = (Object[])this.L$1;
                     Function2 var6 = this.$transform;
                     this.L$0 = var3;
                     this.label = 1;
                     Object var7 = var6.invoke(var4, this);
                     var1 = var7;
                     if (var7 == var5) {
                        return var5;
                     }
                  }

                  Continuation var8 = (Continuation)this;
                  this.L$0 = null;
                  this.label = 2;
                  if (var3.emit(var1, var8) == var5) {
                     return var5;
                  } else {
                     return Unit.INSTANCE;
                  }
               }

               public final Object invokeSuspend$$forInline(Object var1) {
                  FlowCollector var4 = (FlowCollector)this.L$0;
                  Object[] var2 = (Object[])this.L$1;
                  Object var3 = this.$transform.invoke(var2, this);
                  Continuation var5 = (Continuation)this;
                  InlineMarker.mark(0);
                  var4.emit(var3, var5);
                  InlineMarker.mark(1);
                  return Unit.INSTANCE;
               }
            }), var2);
            return var5 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var5 : Unit.INSTANCE;
         }

         public Object collect$$forInline(FlowCollector var1, Continuation var2) {
            InlineMarker.mark(4);
            ContinuationImpl var10001 = new ContinuationImpl(this, var2) {
               int label;
               Object result;
               final <undefinedtype> this$0;

               public {
                  this.this$0 = var1;
               }

               public final Object invokeSuspend(Object var1) {
                  this.result = var1;
                  this.label |= Integer.MIN_VALUE;
                  return this.this$0.collect((FlowCollector)null, (Continuation)this);
               }
            };
            InlineMarker.mark(5);
            Flow[] var3 = this.$flows$inlined;
            Intrinsics.needClassReification();
            Function0 var4 = (Function0)(new Function0<T[]>(this.$flows$inlined) {
               final Flow<T>[] $flows;

               public {
                  this.$flows = var1;
               }

               public final T[] invoke() {
                  int var1 = this.$flows.length;
                  Intrinsics.reifiedOperationMarker(0, "T?");
                  return new Object[var1];
               }
            });
            Intrinsics.needClassReification();
            Function3 var5 = (Function3)(new Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object>(this.$transform$inlined, (Continuation)null) {
               final Function2<T[], Continuation<? super R>, Object> $transform;
               private Object L$0;
               Object L$1;
               int label;

               public {
                  this.$transform = var1;
               }

               public final Object invoke(FlowCollector<? super R> var1, T[] var2, Continuation<? super Unit> var3) {
                  Function3 var4 = new <anonymous constructor>(this.$transform, var3);
                  var4.L$0 = var1;
                  var4.L$1 = var2;
                  return var4.invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var2 = this.label;
                  FlowCollector var3;
                  if (var2 != 0) {
                     if (var2 != 1) {
                        if (var2 != 2) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var1);
                        return Unit.INSTANCE;
                     }

                     var3 = (FlowCollector)this.L$0;
                     ResultKt.throwOnFailure(var1);
                  } else {
                     ResultKt.throwOnFailure(var1);
                     var3 = (FlowCollector)this.L$0;
                     Object[] var4 = (Object[])this.L$1;
                     Function2 var6 = this.$transform;
                     this.L$0 = var3;
                     this.label = 1;
                     Object var7 = var6.invoke(var4, this);
                     var1 = var7;
                     if (var7 == var5) {
                        return var5;
                     }
                  }

                  Continuation var8 = (Continuation)this;
                  this.L$0 = null;
                  this.label = 2;
                  if (var3.emit(var1, var8) == var5) {
                     return var5;
                  } else {
                     return Unit.INSTANCE;
                  }
               }

               public final Object invokeSuspend$$forInline(Object var1) {
                  FlowCollector var4 = (FlowCollector)this.L$0;
                  Object[] var2 = (Object[])this.L$1;
                  Object var3 = this.$transform.invoke(var2, this);
                  Continuation var5 = (Continuation)this;
                  InlineMarker.mark(0);
                  var4.emit(var3, var5);
                  InlineMarker.mark(1);
                  return Unit.INSTANCE;
               }
            });
            InlineMarker.mark(0);
            CombineKt.combineInternal(var1, var3, var4, var5, var2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
         }
      });
   }

   // $FF: synthetic method
   public static final <T, R> Flow<R> combineTransform(Iterable<? extends Flow<? extends T>> var0, Function3<? super FlowCollector<? super R>, ? super T[], ? super Continuation<? super Unit>, ? extends Object> var1) {
      Object[] var2 = ((Collection)CollectionsKt.toList(var0)).toArray(new Flow[0]);
      Objects.requireNonNull(var2, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
      Flow[] var3 = (Flow[])var2;
      Intrinsics.needClassReification();
      return FlowKt.flow((Function2)(new Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object>(var3, var1, (Continuation)null) {
         final Flow<T>[] $flowArray;
         final Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object> $transform;
         private Object L$0;
         int label;

         public {
            this.$flowArray = var1;
            this.$transform = var2;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$flowArray, this.$transform, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(FlowCollector<? super R> var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               FlowCollector var4 = (FlowCollector)this.L$0;
               Flow[] var8 = this.$flowArray;
               Intrinsics.needClassReification();
               Function0 var6 = (Function0)(new Function0<T[]>(this.$flowArray) {
                  final Flow<T>[] $flowArray;

                  public {
                     this.$flowArray = var1;
                  }

                  public final T[] invoke() {
                     int var1 = this.$flowArray.length;
                     Intrinsics.reifiedOperationMarker(0, "T?");
                     return new Object[var1];
                  }
               });
               Intrinsics.needClassReification();
               Function3 var5 = (Function3)(new Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object>(this.$transform, (Continuation)null) {
                  final Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object> $transform;
                  private Object L$0;
                  Object L$1;
                  int label;

                  public {
                     this.$transform = var1;
                  }

                  public final Object invoke(FlowCollector<? super R> var1, T[] var2, Continuation<? super Unit> var3) {
                     Function3 var4 = new <anonymous constructor>(this.$transform, var3);
                     var4.L$0 = var1;
                     var4.L$1 = var2;
                     return var4.invokeSuspend(Unit.INSTANCE);
                  }

                  public final Object invokeSuspend(Object var1) {
                     Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     int var2 = this.label;
                     if (var2 != 0) {
                        if (var2 != 1) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var1);
                     } else {
                        ResultKt.throwOnFailure(var1);
                        FlowCollector var4 = (FlowCollector)this.L$0;
                        Object[] var6 = (Object[])this.L$1;
                        Function3 var5 = this.$transform;
                        this.L$0 = null;
                        this.label = 1;
                        if (var5.invoke(var4, var6, this) == var3) {
                           return var3;
                        }
                     }

                     return Unit.INSTANCE;
                  }

                  public final Object invokeSuspend$$forInline(Object var1) {
                     FlowCollector var3 = (FlowCollector)this.L$0;
                     Object[] var2 = (Object[])this.L$1;
                     this.$transform.invoke(var3, var2, this);
                     return Unit.INSTANCE;
                  }
               });
               Continuation var7 = (Continuation)this;
               this.label = 1;
               if (CombineKt.combineInternal(var4, var8, var6, var5, var7) == var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }

         public final Object invokeSuspend$$forInline(Object var1) {
            FlowCollector var6 = (FlowCollector)this.L$0;
            Flow[] var4 = this.$flowArray;
            Intrinsics.needClassReification();
            Function0 var5 = (Function0)(new Function0<T[]>(this.$flowArray) {
               final Flow<T>[] $flowArray;

               public {
                  this.$flowArray = var1;
               }

               public final T[] invoke() {
                  int var1 = this.$flowArray.length;
                  Intrinsics.reifiedOperationMarker(0, "T?");
                  return new Object[var1];
               }
            });
            Intrinsics.needClassReification();
            Function3 var3 = (Function3)(new Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object>(this.$transform, (Continuation)null) {
               final Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object> $transform;
               private Object L$0;
               Object L$1;
               int label;

               public {
                  this.$transform = var1;
               }

               public final Object invoke(FlowCollector<? super R> var1, T[] var2, Continuation<? super Unit> var3) {
                  Function3 var4 = new <anonymous constructor>(this.$transform, var3);
                  var4.L$0 = var1;
                  var4.L$1 = var2;
                  return var4.invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var2 = this.label;
                  if (var2 != 0) {
                     if (var2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     ResultKt.throwOnFailure(var1);
                  } else {
                     ResultKt.throwOnFailure(var1);
                     FlowCollector var4 = (FlowCollector)this.L$0;
                     Object[] var6 = (Object[])this.L$1;
                     Function3 var5 = this.$transform;
                     this.L$0 = null;
                     this.label = 1;
                     if (var5.invoke(var4, var6, this) == var3) {
                        return var3;
                     }
                  }

                  return Unit.INSTANCE;
               }

               public final Object invokeSuspend$$forInline(Object var1) {
                  FlowCollector var3 = (FlowCollector)this.L$0;
                  Object[] var2 = (Object[])this.L$1;
                  this.$transform.invoke(var3, var2, this);
                  return Unit.INSTANCE;
               }
            });
            Continuation var2 = (Continuation)this;
            InlineMarker.mark(0);
            CombineKt.combineInternal(var6, var4, var5, var3, var2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
         }
      }));
   }

   public static final <T1, T2, R> Flow<R> combineTransform(Flow<? extends T1> var0, Flow<? extends T2> var1, Function4<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super Continuation<? super Unit>, ? extends Object> var2) {
      return FlowKt.flow((Function2)(new Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object>(new Flow[]{var0, var1}, (Continuation)null, var2) {
         final Flow[] $flows;
         final Function4 $transform$inlined;
         private Object L$0;
         int label;

         public {
            this.$flows = var1;
            this.$transform$inlined = var3;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$flows, var2, this.$transform$inlined);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(FlowCollector<? super R> var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               FlowCollector var6 = (FlowCollector)this.L$0;
               Flow[] var5 = this.$flows;
               Function0 var8 = FlowKt__ZipKt.nullArrayFactory$FlowKt__ZipKt();
               Function3 var7 = (Function3)(new Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object>((Continuation)null, this.$transform$inlined) {
                  final Function4 $transform$inlined;
                  private Object L$0;
                  Object L$1;
                  int label;

                  public {
                     this.$transform$inlined = var2;
                  }

                  public final Object invoke(FlowCollector<? super R> var1, Object[] var2, Continuation<? super Unit> var3) {
                     Function3 var4 = new <anonymous constructor>(var3, this.$transform$inlined);
                     var4.L$0 = var1;
                     var4.L$1 = var2;
                     return var4.invokeSuspend(Unit.INSTANCE);
                  }

                  public final Object invokeSuspend(Object var1) {
                     Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     int var2 = this.label;
                     if (var2 != 0) {
                        if (var2 != 1) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var1);
                     } else {
                        ResultKt.throwOnFailure(var1);
                        FlowCollector var7 = (FlowCollector)this.L$0;
                        Object[] var5 = (Object[])this.L$1;
                        Continuation var4 = (Continuation)this;
                        Function4 var8 = this.$transform$inlined;
                        Object var6 = var5[0];
                        Object var9 = var5[1];
                        this.label = 1;
                        InlineMarker.mark(6);
                        var1 = var8.invoke(var7, var6, var9, this);
                        InlineMarker.mark(7);
                        if (var1 == var3) {
                           return var3;
                        }
                     }

                     return Unit.INSTANCE;
                  }
               });
               Continuation var4 = (Continuation)this;
               this.label = 1;
               if (CombineKt.combineInternal(var6, var5, var8, var7, var4) == var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }
      }));
   }

   public static final <T1, T2, T3, R> Flow<R> combineTransform(Flow<? extends T1> var0, Flow<? extends T2> var1, Flow<? extends T3> var2, Function5<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super T3, ? super Continuation<? super Unit>, ? extends Object> var3) {
      return FlowKt.flow((Function2)(new Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object>(new Flow[]{var0, var1, var2}, (Continuation)null, var3) {
         final Flow[] $flows;
         final Function5 $transform$inlined;
         private Object L$0;
         int label;

         public {
            this.$flows = var1;
            this.$transform$inlined = var3;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$flows, var2, this.$transform$inlined);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(FlowCollector<? super R> var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               FlowCollector var4 = (FlowCollector)this.L$0;
               Flow[] var6 = this.$flows;
               Function0 var7 = FlowKt__ZipKt.nullArrayFactory$FlowKt__ZipKt();
               Function3 var5 = (Function3)(new Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object>((Continuation)null, this.$transform$inlined) {
                  final Function5 $transform$inlined;
                  private Object L$0;
                  Object L$1;
                  int label;

                  public {
                     this.$transform$inlined = var2;
                  }

                  public final Object invoke(FlowCollector<? super R> var1, Object[] var2, Continuation<? super Unit> var3) {
                     Function3 var4 = new <anonymous constructor>(var3, this.$transform$inlined);
                     var4.L$0 = var1;
                     var4.L$1 = var2;
                     return var4.invokeSuspend(Unit.INSTANCE);
                  }

                  public final Object invokeSuspend(Object var1) {
                     Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     int var2 = this.label;
                     if (var2 != 0) {
                        if (var2 != 1) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var1);
                     } else {
                        ResultKt.throwOnFailure(var1);
                        FlowCollector var8 = (FlowCollector)this.L$0;
                        Object[] var4 = (Object[])this.L$1;
                        Continuation var5 = (Continuation)this;
                        Function5 var10 = this.$transform$inlined;
                        Object var6 = var4[0];
                        Object var7 = var4[1];
                        Object var9 = var4[2];
                        this.label = 1;
                        InlineMarker.mark(6);
                        var1 = var10.invoke(var8, var6, var7, var9, this);
                        InlineMarker.mark(7);
                        if (var1 == var3) {
                           return var3;
                        }
                     }

                     return Unit.INSTANCE;
                  }
               });
               Continuation var8 = (Continuation)this;
               this.label = 1;
               if (CombineKt.combineInternal(var4, var6, var7, var5, var8) == var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }
      }));
   }

   public static final <T1, T2, T3, T4, R> Flow<R> combineTransform(Flow<? extends T1> var0, Flow<? extends T2> var1, Flow<? extends T3> var2, Flow<? extends T4> var3, Function6<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super T3, ? super T4, ? super Continuation<? super Unit>, ? extends Object> var4) {
      return FlowKt.flow((Function2)(new Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object>(new Flow[]{var0, var1, var2, var3}, (Continuation)null, var4) {
         final Flow[] $flows;
         final Function6 $transform$inlined;
         private Object L$0;
         int label;

         public {
            this.$flows = var1;
            this.$transform$inlined = var3;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$flows, var2, this.$transform$inlined);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(FlowCollector<? super R> var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               FlowCollector var6 = (FlowCollector)this.L$0;
               Flow[] var5 = this.$flows;
               Function0 var8 = FlowKt__ZipKt.nullArrayFactory$FlowKt__ZipKt();
               Function3 var7 = (Function3)(new Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object>((Continuation)null, this.$transform$inlined) {
                  final Function6 $transform$inlined;
                  private Object L$0;
                  Object L$1;
                  int label;

                  public {
                     this.$transform$inlined = var2;
                  }

                  public final Object invoke(FlowCollector<? super R> var1, Object[] var2, Continuation<? super Unit> var3) {
                     Function3 var4 = new <anonymous constructor>(var3, this.$transform$inlined);
                     var4.L$0 = var1;
                     var4.L$1 = var2;
                     return var4.invokeSuspend(Unit.INSTANCE);
                  }

                  public final Object invokeSuspend(Object var1) {
                     Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     int var2 = this.label;
                     if (var2 != 0) {
                        if (var2 != 1) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var1);
                     } else {
                        ResultKt.throwOnFailure(var1);
                        FlowCollector var9 = (FlowCollector)this.L$0;
                        Object[] var5 = (Object[])this.L$1;
                        Continuation var4 = (Continuation)this;
                        Function6 var8 = this.$transform$inlined;
                        Object var7 = var5[0];
                        Object var6 = var5[1];
                        Object var10 = var5[2];
                        Object var11 = var5[3];
                        this.label = 1;
                        InlineMarker.mark(6);
                        var1 = var8.invoke(var9, var7, var6, var10, var11, this);
                        InlineMarker.mark(7);
                        if (var1 == var3) {
                           return var3;
                        }
                     }

                     return Unit.INSTANCE;
                  }
               });
               Continuation var4 = (Continuation)this;
               this.label = 1;
               if (CombineKt.combineInternal(var6, var5, var8, var7, var4) == var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }
      }));
   }

   public static final <T1, T2, T3, T4, T5, R> Flow<R> combineTransform(Flow<? extends T1> var0, Flow<? extends T2> var1, Flow<? extends T3> var2, Flow<? extends T4> var3, Flow<? extends T5> var4, Function7<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super Continuation<? super Unit>, ? extends Object> var5) {
      return FlowKt.flow((Function2)(new Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object>(new Flow[]{var0, var1, var2, var3, var4}, (Continuation)null, var5) {
         final Flow[] $flows;
         final Function7 $transform$inlined;
         private Object L$0;
         int label;

         public {
            this.$flows = var1;
            this.$transform$inlined = var3;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$flows, var2, this.$transform$inlined);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(FlowCollector<? super R> var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               FlowCollector var7 = (FlowCollector)this.L$0;
               Flow[] var5 = this.$flows;
               Function0 var8 = FlowKt__ZipKt.nullArrayFactory$FlowKt__ZipKt();
               Function3 var4 = (Function3)(new Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object>((Continuation)null, this.$transform$inlined) {
                  final Function7 $transform$inlined;
                  private Object L$0;
                  Object L$1;
                  int label;

                  public {
                     this.$transform$inlined = var2;
                  }

                  public final Object invoke(FlowCollector<? super R> var1, Object[] var2, Continuation<? super Unit> var3) {
                     Function3 var4 = new <anonymous constructor>(var3, this.$transform$inlined);
                     var4.L$0 = var1;
                     var4.L$1 = var2;
                     return var4.invokeSuspend(Unit.INSTANCE);
                  }

                  public final Object invokeSuspend(Object var1) {
                     Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     int var2 = this.label;
                     if (var2 != 0) {
                        if (var2 != 1) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var1);
                     } else {
                        ResultKt.throwOnFailure(var1);
                        FlowCollector var10 = (FlowCollector)this.L$0;
                        Object[] var4 = (Object[])this.L$1;
                        Continuation var5 = (Continuation)this;
                        Function7 var9 = this.$transform$inlined;
                        Object var12 = var4[0];
                        Object var6 = var4[1];
                        Object var8 = var4[2];
                        Object var7 = var4[3];
                        Object var11 = var4[4];
                        this.label = 1;
                        InlineMarker.mark(6);
                        var1 = var9.invoke(var10, var12, var6, var8, var7, var11, this);
                        InlineMarker.mark(7);
                        if (var1 == var3) {
                           return var3;
                        }
                     }

                     return Unit.INSTANCE;
                  }
               });
               Continuation var6 = (Continuation)this;
               this.label = 1;
               if (CombineKt.combineInternal(var7, var5, var8, var4, var6) == var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }
      }));
   }

   // $FF: synthetic method
   public static final <T, R> Flow<R> combineTransform(Flow<? extends T>[] var0, Function3<? super FlowCollector<? super R>, ? super T[], ? super Continuation<? super Unit>, ? extends Object> var1) {
      Intrinsics.needClassReification();
      return FlowKt.flow((Function2)(new Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object>(var0, var1, (Continuation)null) {
         final Flow<T>[] $flows;
         final Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object> $transform;
         private Object L$0;
         int label;

         public {
            this.$flows = var1;
            this.$transform = var2;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$flows, this.$transform, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(FlowCollector<? super R> var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               FlowCollector var4 = (FlowCollector)this.L$0;
               Flow[] var5 = this.$flows;
               Intrinsics.needClassReification();
               Function0 var7 = (Function0)(new Function0<T[]>(this.$flows) {
                  final Flow<T>[] $flows;

                  public {
                     this.$flows = var1;
                  }

                  public final T[] invoke() {
                     int var1 = this.$flows.length;
                     Intrinsics.reifiedOperationMarker(0, "T?");
                     return new Object[var1];
                  }
               });
               Intrinsics.needClassReification();
               Function3 var6 = (Function3)(new Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object>(this.$transform, (Continuation)null) {
                  final Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object> $transform;
                  private Object L$0;
                  Object L$1;
                  int label;

                  public {
                     this.$transform = var1;
                  }

                  public final Object invoke(FlowCollector<? super R> var1, T[] var2, Continuation<? super Unit> var3) {
                     Function3 var4 = new <anonymous constructor>(this.$transform, var3);
                     var4.L$0 = var1;
                     var4.L$1 = var2;
                     return var4.invokeSuspend(Unit.INSTANCE);
                  }

                  public final Object invokeSuspend(Object var1) {
                     Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     int var2 = this.label;
                     if (var2 != 0) {
                        if (var2 != 1) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var1);
                     } else {
                        ResultKt.throwOnFailure(var1);
                        FlowCollector var6 = (FlowCollector)this.L$0;
                        Object[] var5 = (Object[])this.L$1;
                        Function3 var4 = this.$transform;
                        this.L$0 = null;
                        this.label = 1;
                        if (var4.invoke(var6, var5, this) == var3) {
                           return var3;
                        }
                     }

                     return Unit.INSTANCE;
                  }

                  public final Object invokeSuspend$$forInline(Object var1) {
                     FlowCollector var2 = (FlowCollector)this.L$0;
                     Object[] var3 = (Object[])this.L$1;
                     this.$transform.invoke(var2, var3, this);
                     return Unit.INSTANCE;
                  }
               });
               Continuation var8 = (Continuation)this;
               this.label = 1;
               if (CombineKt.combineInternal(var4, var5, var7, var6, var8) == var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }

         public final Object invokeSuspend$$forInline(Object var1) {
            FlowCollector var6 = (FlowCollector)this.L$0;
            Flow[] var5 = this.$flows;
            Intrinsics.needClassReification();
            Function0 var4 = (Function0)(new Function0<T[]>(this.$flows) {
               final Flow<T>[] $flows;

               public {
                  this.$flows = var1;
               }

               public final T[] invoke() {
                  int var1 = this.$flows.length;
                  Intrinsics.reifiedOperationMarker(0, "T?");
                  return new Object[var1];
               }
            });
            Intrinsics.needClassReification();
            Function3 var3 = (Function3)(new Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object>(this.$transform, (Continuation)null) {
               final Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object> $transform;
               private Object L$0;
               Object L$1;
               int label;

               public {
                  this.$transform = var1;
               }

               public final Object invoke(FlowCollector<? super R> var1, T[] var2, Continuation<? super Unit> var3) {
                  Function3 var4 = new <anonymous constructor>(this.$transform, var3);
                  var4.L$0 = var1;
                  var4.L$1 = var2;
                  return var4.invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var2 = this.label;
                  if (var2 != 0) {
                     if (var2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     ResultKt.throwOnFailure(var1);
                  } else {
                     ResultKt.throwOnFailure(var1);
                     FlowCollector var6 = (FlowCollector)this.L$0;
                     Object[] var5 = (Object[])this.L$1;
                     Function3 var4 = this.$transform;
                     this.L$0 = null;
                     this.label = 1;
                     if (var4.invoke(var6, var5, this) == var3) {
                        return var3;
                     }
                  }

                  return Unit.INSTANCE;
               }

               public final Object invokeSuspend$$forInline(Object var1) {
                  FlowCollector var2 = (FlowCollector)this.L$0;
                  Object[] var3 = (Object[])this.L$1;
                  this.$transform.invoke(var2, var3, this);
                  return Unit.INSTANCE;
               }
            });
            Continuation var2 = (Continuation)this;
            InlineMarker.mark(0);
            CombineKt.combineInternal(var6, var5, var4, var3, var2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
         }
      }));
   }

   // $FF: synthetic method
   private static final <T, R> Flow<R> combineTransformUnsafe$FlowKt__ZipKt(Flow<? extends T>[] var0, Function3<? super FlowCollector<? super R>, ? super T[], ? super Continuation<? super Unit>, ? extends Object> var1) {
      Intrinsics.needClassReification();
      return FlowKt.flow((Function2)(new Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object>(var0, var1, (Continuation)null) {
         final Flow<T>[] $flows;
         final Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object> $transform;
         private Object L$0;
         int label;

         public {
            this.$flows = var1;
            this.$transform = var2;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$flows, this.$transform, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(FlowCollector<? super R> var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               FlowCollector var5 = (FlowCollector)this.L$0;
               Flow[] var8 = this.$flows;
               Function0 var6 = FlowKt__ZipKt.nullArrayFactory$FlowKt__ZipKt();
               Intrinsics.needClassReification();
               Function3 var7 = (Function3)(new Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object>(this.$transform, (Continuation)null) {
                  final Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object> $transform;
                  private Object L$0;
                  Object L$1;
                  int label;

                  public {
                     this.$transform = var1;
                  }

                  public final Object invoke(FlowCollector<? super R> var1, T[] var2, Continuation<? super Unit> var3) {
                     Function3 var4 = new <anonymous constructor>(this.$transform, var3);
                     var4.L$0 = var1;
                     var4.L$1 = var2;
                     return var4.invokeSuspend(Unit.INSTANCE);
                  }

                  public final Object invokeSuspend(Object var1) {
                     Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     int var2 = this.label;
                     if (var2 != 0) {
                        if (var2 != 1) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var1);
                     } else {
                        ResultKt.throwOnFailure(var1);
                        FlowCollector var5 = (FlowCollector)this.L$0;
                        Object[] var6 = (Object[])this.L$1;
                        Function3 var4 = this.$transform;
                        this.L$0 = null;
                        this.label = 1;
                        if (var4.invoke(var5, var6, this) == var3) {
                           return var3;
                        }
                     }

                     return Unit.INSTANCE;
                  }

                  public final Object invokeSuspend$$forInline(Object var1) {
                     FlowCollector var2 = (FlowCollector)this.L$0;
                     Object[] var3 = (Object[])this.L$1;
                     this.$transform.invoke(var2, var3, this);
                     return Unit.INSTANCE;
                  }
               });
               Continuation var4 = (Continuation)this;
               this.label = 1;
               if (CombineKt.combineInternal(var5, var8, var6, var7, var4) == var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }

         public final Object invokeSuspend$$forInline(Object var1) {
            FlowCollector var4 = (FlowCollector)this.L$0;
            Flow[] var5 = this.$flows;
            Function0 var6 = FlowKt__ZipKt.nullArrayFactory$FlowKt__ZipKt();
            Intrinsics.needClassReification();
            Function3 var3 = (Function3)(new Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object>(this.$transform, (Continuation)null) {
               final Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object> $transform;
               private Object L$0;
               Object L$1;
               int label;

               public {
                  this.$transform = var1;
               }

               public final Object invoke(FlowCollector<? super R> var1, T[] var2, Continuation<? super Unit> var3) {
                  Function3 var4 = new <anonymous constructor>(this.$transform, var3);
                  var4.L$0 = var1;
                  var4.L$1 = var2;
                  return var4.invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var2 = this.label;
                  if (var2 != 0) {
                     if (var2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     ResultKt.throwOnFailure(var1);
                  } else {
                     ResultKt.throwOnFailure(var1);
                     FlowCollector var5 = (FlowCollector)this.L$0;
                     Object[] var6 = (Object[])this.L$1;
                     Function3 var4 = this.$transform;
                     this.L$0 = null;
                     this.label = 1;
                     if (var4.invoke(var5, var6, this) == var3) {
                        return var3;
                     }
                  }

                  return Unit.INSTANCE;
               }

               public final Object invokeSuspend$$forInline(Object var1) {
                  FlowCollector var2 = (FlowCollector)this.L$0;
                  Object[] var3 = (Object[])this.L$1;
                  this.$transform.invoke(var2, var3, this);
                  return Unit.INSTANCE;
               }
            });
            Continuation var2 = (Continuation)this;
            InlineMarker.mark(0);
            CombineKt.combineInternal(var4, var5, var6, var3, var2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
         }
      }));
   }

   // $FF: synthetic method
   private static final <T, R> Flow<R> combineUnsafe$FlowKt__ZipKt(Flow<? extends T>[] var0, Function2<? super T[], ? super Continuation<? super R>, ? extends Object> var1) {
      Intrinsics.needClassReification();
      return (Flow)(new Flow<R>(var0, var1) {
         final Flow[] $flows$inlined;
         final Function2 $transform$inlined;

         public {
            this.$flows$inlined = var1;
            this.$transform$inlined = var2;
         }

         public Object collect(FlowCollector<? super R> var1, Continuation<? super Unit> var2) {
            Flow[] var3 = this.$flows$inlined;
            Function0 var4 = FlowKt__ZipKt.nullArrayFactory$FlowKt__ZipKt();
            Intrinsics.needClassReification();
            Object var5 = CombineKt.combineInternal(var1, var3, var4, (Function3)(new Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object>(this.$transform$inlined, (Continuation)null) {
               final Function2<T[], Continuation<? super R>, Object> $transform;
               private Object L$0;
               Object L$1;
               int label;

               public {
                  this.$transform = var1;
               }

               public final Object invoke(FlowCollector<? super R> var1, T[] var2, Continuation<? super Unit> var3) {
                  Function3 var4 = new <anonymous constructor>(this.$transform, var3);
                  var4.L$0 = var1;
                  var4.L$1 = var2;
                  return var4.invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var2 = this.label;
                  FlowCollector var3;
                  if (var2 != 0) {
                     if (var2 != 1) {
                        if (var2 != 2) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var1);
                        return Unit.INSTANCE;
                     }

                     var3 = (FlowCollector)this.L$0;
                     ResultKt.throwOnFailure(var1);
                  } else {
                     ResultKt.throwOnFailure(var1);
                     var3 = (FlowCollector)this.L$0;
                     Object[] var4 = (Object[])this.L$1;
                     Function2 var6 = this.$transform;
                     this.L$0 = var3;
                     this.label = 1;
                     Object var7 = var6.invoke(var4, this);
                     var1 = var7;
                     if (var7 == var5) {
                        return var5;
                     }
                  }

                  Continuation var8 = (Continuation)this;
                  this.L$0 = null;
                  this.label = 2;
                  if (var3.emit(var1, var8) == var5) {
                     return var5;
                  } else {
                     return Unit.INSTANCE;
                  }
               }

               public final Object invokeSuspend$$forInline(Object var1) {
                  FlowCollector var4 = (FlowCollector)this.L$0;
                  Object[] var2 = (Object[])this.L$1;
                  Object var3 = this.$transform.invoke(var2, this);
                  Continuation var5 = (Continuation)this;
                  InlineMarker.mark(0);
                  var4.emit(var3, var5);
                  InlineMarker.mark(1);
                  return Unit.INSTANCE;
               }
            }), var2);
            return var5 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var5 : Unit.INSTANCE;
         }

         public Object collect$$forInline(FlowCollector var1, Continuation var2) {
            InlineMarker.mark(4);
            ContinuationImpl var10001 = new ContinuationImpl(this, var2) {
               int label;
               Object result;
               final <undefinedtype> this$0;

               public {
                  this.this$0 = var1;
               }

               public final Object invokeSuspend(Object var1) {
                  this.result = var1;
                  this.label |= Integer.MIN_VALUE;
                  return this.this$0.collect((FlowCollector)null, (Continuation)this);
               }
            };
            InlineMarker.mark(5);
            Flow[] var3 = this.$flows$inlined;
            Function0 var4 = FlowKt__ZipKt.nullArrayFactory$FlowKt__ZipKt();
            Intrinsics.needClassReification();
            Function3 var5 = (Function3)(new Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object>(this.$transform$inlined, (Continuation)null) {
               final Function2<T[], Continuation<? super R>, Object> $transform;
               private Object L$0;
               Object L$1;
               int label;

               public {
                  this.$transform = var1;
               }

               public final Object invoke(FlowCollector<? super R> var1, T[] var2, Continuation<? super Unit> var3) {
                  Function3 var4 = new <anonymous constructor>(this.$transform, var3);
                  var4.L$0 = var1;
                  var4.L$1 = var2;
                  return var4.invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var2 = this.label;
                  FlowCollector var3;
                  if (var2 != 0) {
                     if (var2 != 1) {
                        if (var2 != 2) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var1);
                        return Unit.INSTANCE;
                     }

                     var3 = (FlowCollector)this.L$0;
                     ResultKt.throwOnFailure(var1);
                  } else {
                     ResultKt.throwOnFailure(var1);
                     var3 = (FlowCollector)this.L$0;
                     Object[] var4 = (Object[])this.L$1;
                     Function2 var6 = this.$transform;
                     this.L$0 = var3;
                     this.label = 1;
                     Object var7 = var6.invoke(var4, this);
                     var1 = var7;
                     if (var7 == var5) {
                        return var5;
                     }
                  }

                  Continuation var8 = (Continuation)this;
                  this.L$0 = null;
                  this.label = 2;
                  if (var3.emit(var1, var8) == var5) {
                     return var5;
                  } else {
                     return Unit.INSTANCE;
                  }
               }

               public final Object invokeSuspend$$forInline(Object var1) {
                  FlowCollector var4 = (FlowCollector)this.L$0;
                  Object[] var2 = (Object[])this.L$1;
                  Object var3 = this.$transform.invoke(var2, this);
                  Continuation var5 = (Continuation)this;
                  InlineMarker.mark(0);
                  var4.emit(var3, var5);
                  InlineMarker.mark(1);
                  return Unit.INSTANCE;
               }
            });
            InlineMarker.mark(0);
            CombineKt.combineInternal(var1, var3, var4, var5, var2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
         }
      });
   }

   public static final <T1, T2, R> Flow<R> flowCombine(Flow<? extends T1> var0, Flow<? extends T2> var1, Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> var2) {
      return (Flow)(new Flow<R>(var0, var1, var2) {
         final Flow $flow$inlined;
         final Flow $this_combine$inlined;
         final Function3 $transform$inlined;

         public {
            this.$this_combine$inlined = var1;
            this.$flow$inlined = var2;
            this.$transform$inlined = var3;
         }

         public Object collect(FlowCollector<? super R> var1, Continuation<? super Unit> var2) {
            Flow var5 = this.$this_combine$inlined;
            Flow var3 = this.$flow$inlined;
            Function0 var4 = FlowKt__ZipKt.nullArrayFactory$FlowKt__ZipKt();
            Function3 var6 = (Function3)(new Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object>(this.$transform$inlined, (Continuation)null) {
               final Function3<T1, T2, Continuation<? super R>, Object> $transform;
               private Object L$0;
               Object L$1;
               int label;

               {
                  this.$transform = var1;
               }

               public final Object invoke(FlowCollector<? super R> var1, Object[] var2, Continuation<? super Unit> var3) {
                  Function3 var4 = new <anonymous constructor>(this.$transform, var3);
                  var4.L$0 = var1;
                  var4.L$1 = var2;
                  return var4.invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var2 = this.label;
                  FlowCollector var3;
                  if (var2 != 0) {
                     if (var2 != 1) {
                        if (var2 != 2) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var1);
                        return Unit.INSTANCE;
                     }

                     var3 = (FlowCollector)this.L$0;
                     ResultKt.throwOnFailure(var1);
                  } else {
                     ResultKt.throwOnFailure(var1);
                     var3 = (FlowCollector)this.L$0;
                     Object[] var6 = (Object[])this.L$1;
                     Function3 var4 = this.$transform;
                     var1 = var6[0];
                     Object var9 = var6[1];
                     this.L$0 = var3;
                     this.label = 1;
                     Object var7 = var4.invoke(var1, var9, this);
                     var1 = var7;
                     if (var7 == var5) {
                        return var5;
                     }
                  }

                  Continuation var8 = (Continuation)this;
                  this.L$0 = null;
                  this.label = 2;
                  if (var3.emit(var1, var8) == var5) {
                     return var5;
                  } else {
                     return Unit.INSTANCE;
                  }
               }
            });
            Object var7 = CombineKt.combineInternal(var1, new Flow[]{var5, var3}, var4, var6, var2);
            return var7 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var7 : Unit.INSTANCE;
         }
      });
   }

   public static final <T1, T2, R> Flow<R> flowCombineTransform(Flow<? extends T1> var0, Flow<? extends T2> var1, Function4<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super Continuation<? super Unit>, ? extends Object> var2) {
      return FlowKt.flow((Function2)(new Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object>(new Flow[]{var0, var1}, (Continuation)null, var2) {
         final Flow[] $flows;
         final Function4 $transform$inlined;
         private Object L$0;
         int label;

         public {
            this.$flows = var1;
            this.$transform$inlined = var3;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$flows, var2, this.$transform$inlined);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(FlowCollector<? super R> var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               FlowCollector var7 = (FlowCollector)this.L$0;
               Flow[] var4 = this.$flows;
               Function0 var8 = FlowKt__ZipKt.nullArrayFactory$FlowKt__ZipKt();
               Function3 var5 = (Function3)(new Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object>((Continuation)null, this.$transform$inlined) {
                  final Function4 $transform$inlined;
                  private Object L$0;
                  Object L$1;
                  int label;

                  public {
                     this.$transform$inlined = var2;
                  }

                  public final Object invoke(FlowCollector<? super R> var1, Object[] var2, Continuation<? super Unit> var3) {
                     Function3 var4 = new <anonymous constructor>(var3, this.$transform$inlined);
                     var4.L$0 = var1;
                     var4.L$1 = var2;
                     return var4.invokeSuspend(Unit.INSTANCE);
                  }

                  public final Object invokeSuspend(Object var1) {
                     Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     int var2 = this.label;
                     if (var2 != 0) {
                        if (var2 != 1) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var1);
                     } else {
                        ResultKt.throwOnFailure(var1);
                        FlowCollector var7 = (FlowCollector)this.L$0;
                        Object[] var4 = (Object[])this.L$1;
                        Continuation var5 = (Continuation)this;
                        Function4 var9 = this.$transform$inlined;
                        Object var6 = var4[0];
                        Object var8 = var4[1];
                        this.label = 1;
                        InlineMarker.mark(6);
                        var1 = var9.invoke(var7, var6, var8, this);
                        InlineMarker.mark(7);
                        if (var1 == var3) {
                           return var3;
                        }
                     }

                     return Unit.INSTANCE;
                  }
               });
               Continuation var6 = (Continuation)this;
               this.label = 1;
               if (CombineKt.combineInternal(var7, var4, var8, var5, var6) == var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }
      }));
   }

   private static final <T> Function0<T[]> nullArrayFactory$FlowKt__ZipKt() {
      return (Function0)null.INSTANCE;
   }

   public static final <T1, T2, R> Flow<R> zip(Flow<? extends T1> var0, Flow<? extends T2> var1, Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> var2) {
      return CombineKt.zipImpl(var0, var1, var2);
   }
}
