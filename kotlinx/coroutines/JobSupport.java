package kotlinx.coroutines;

import androidx.concurrent.futures.AbstractResolvableFuture.SafeAtomicHelper..ExternalSyntheticBackportWithForwarding0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.internal.LockFreeLinkedListHead;
import kotlinx.coroutines.internal.LockFreeLinkedListKt;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.OpDescriptor;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.intrinsics.CancellableKt;
import kotlinx.coroutines.intrinsics.UndispatchedKt;
import kotlinx.coroutines.selects.SelectClause0;
import kotlinx.coroutines.selects.SelectInstance;

@Deprecated(
   level = DeprecationLevel.ERROR,
   message = "This is internal API and may be removed in the future releases"
)
@Metadata(
   d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0001\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0017\u0018\u00002\u00020X2\u00020\u00172\u00020\u007f2\u00030Ã\u0001:\u0006Ò\u0001Ó\u0001Ô\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u0004\u0018\u00010\u0005H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u001dJ\u0019\u0010!\u001a\u00020\u00012\b\u0010 \u001a\u0004\u0018\u00010\rH\u0017¢\u0006\u0004\b!\u0010\"J\u001f\u0010!\u001a\u00020\u00112\u000e\u0010 \u001a\n\u0018\u00010#j\u0004\u0018\u0001`$H\u0016¢\u0006\u0004\b!\u0010%J\u0017\u0010&\u001a\u00020\u00012\b\u0010 \u001a\u0004\u0018\u00010\r¢\u0006\u0004\b&\u0010\"J\u0019\u0010)\u001a\u00020\u00012\b\u0010 \u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\rH\u0016¢\u0006\u0004\b*\u0010+J\u001b\u0010,\u001a\u0004\u0018\u00010\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\rH\u0002¢\u0006\u0004\b.\u0010\"J\u000f\u00100\u001a\u00020/H\u0014¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\rH\u0016¢\u0006\u0004\b2\u0010\"J!\u00105\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b5\u00106J)\u0010;\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u0002072\u0006\u00109\u001a\u0002082\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b;\u0010<J\u0019\u0010=\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b=\u0010>J(\u0010C\u001a\u00020@2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010/2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\rH\u0080\b¢\u0006\u0004\bA\u0010BJ#\u0010D\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u0002072\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\bD\u0010EJ\u0019\u0010F\u001a\u0004\u0018\u0001082\u0006\u0010\u0014\u001a\u000203H\u0002¢\u0006\u0004\bF\u0010GJ\u0011\u0010H\u001a\u00060#j\u0002`$¢\u0006\u0004\bH\u0010IJ\u0013\u0010J\u001a\u00060#j\u0002`$H\u0016¢\u0006\u0004\bJ\u0010IJ\u0011\u0010M\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\bK\u0010LJ\u000f\u0010N\u001a\u0004\u0018\u00010\r¢\u0006\u0004\bN\u0010OJ'\u0010P\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0014\u001a\u0002072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0002¢\u0006\u0004\bP\u0010QJ\u0019\u0010R\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0014\u001a\u000203H\u0002¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020\u00012\u0006\u0010T\u001a\u00020\rH\u0014¢\u0006\u0004\bU\u0010\"J\u0017\u0010W\u001a\u00020\u00112\u0006\u0010T\u001a\u00020\rH\u0010¢\u0006\u0004\bV\u0010+J\u0019\u0010Z\u001a\u00020\u00112\b\u0010Y\u001a\u0004\u0018\u00010XH\u0004¢\u0006\u0004\bZ\u0010[JF\u0010d\u001a\u00020c2\u0006\u0010\\\u001a\u00020\u00012\u0006\u0010]\u001a\u00020\u00012'\u0010b\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b_\u0012\b\b`\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00110^j\u0002`a¢\u0006\u0004\bd\u0010eJ6\u0010d\u001a\u00020c2'\u0010b\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b_\u0012\b\b`\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00110^j\u0002`a¢\u0006\u0004\bd\u0010fJ\u0013\u0010g\u001a\u00020\u0011H\u0086@ø\u0001\u0000¢\u0006\u0004\bg\u0010\u001dJ\u000f\u0010h\u001a\u00020\u0001H\u0002¢\u0006\u0004\bh\u0010iJ\u0013\u0010j\u001a\u00020\u0011H\u0082@ø\u0001\u0000¢\u0006\u0004\bj\u0010\u001dJ&\u0010m\u001a\u00020l2\u0014\u0010k\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00110^H\u0082\b¢\u0006\u0004\bm\u0010nJ\u001b\u0010o\u001a\u0004\u0018\u00010\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\bo\u0010-J\u0019\u0010q\u001a\u00020\u00012\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\bp\u0010(J\u001b\u0010s\u001a\u0004\u0018\u00010\u00052\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\br\u0010-J@\u0010t\u001a\u00020\t2'\u0010b\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b_\u0012\b\b`\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00110^j\u0002`a2\u0006\u0010\\\u001a\u00020\u0001H\u0002¢\u0006\u0004\bt\u0010uJ\u000f\u0010w\u001a\u00020/H\u0010¢\u0006\u0004\bv\u00101J\u001f\u0010x\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\rH\u0002¢\u0006\u0004\bx\u0010yJ.\u0010{\u001a\u00020\u0011\"\n\b\u0000\u0010z\u0018\u0001*\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\rH\u0082\b¢\u0006\u0004\b{\u0010yJ\u0019\u0010\\\u001a\u00020\u00112\b\u0010 \u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\\\u0010+J\u0019\u0010|\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b|\u0010\u0016J\u000f\u0010}\u001a\u00020\u0011H\u0014¢\u0006\u0004\b}\u0010~J\u0019\u0010\u0081\u0001\u001a\u00020\u00112\u0007\u0010\u0080\u0001\u001a\u00020\u007f¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001b\u0010\u0084\u0001\u001a\u00020\u00112\u0007\u0010\u0014\u001a\u00030\u0083\u0001H\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001a\u0010\u0086\u0001\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001JI\u0010\u008c\u0001\u001a\u00020\u0011\"\u0005\b\u0000\u0010\u0088\u00012\u000e\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0089\u00012\u001d\u0010k\u001a\u0019\b\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00000\u008b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050^ø\u0001\u0000¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001JX\u0010\u0091\u0001\u001a\u00020\u0011\"\u0004\b\u0000\u0010z\"\u0005\b\u0001\u0010\u0088\u00012\u000e\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u00028\u00010\u0089\u00012$\u0010k\u001a \b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00010\u008b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u008e\u0001H\u0000ø\u0001\u0000¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u001a\u0010\u0093\u0001\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0006\b\u0092\u0001\u0010\u0087\u0001JX\u0010\u0095\u0001\u001a\u00020\u0011\"\u0004\b\u0000\u0010z\"\u0005\b\u0001\u0010\u0088\u00012\u000e\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u00028\u00010\u0089\u00012$\u0010k\u001a \b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00010\u008b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u008e\u0001H\u0000ø\u0001\u0000¢\u0006\u0006\b\u0094\u0001\u0010\u0090\u0001J\u000f\u0010\u0096\u0001\u001a\u00020\u0001¢\u0006\u0005\b\u0096\u0001\u0010iJ\u001d\u0010\u0098\u0001\u001a\u00030\u0097\u00012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u001c\u0010\u009a\u0001\u001a\u00020/2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u0011\u0010\u009c\u0001\u001a\u00020/H\u0007¢\u0006\u0005\b\u009c\u0001\u00101J\u0011\u0010\u009d\u0001\u001a\u00020/H\u0016¢\u0006\u0005\b\u009d\u0001\u00101J$\u0010\u009e\u0001\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\"\u0010 \u0001\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u0002032\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0006\b \u0001\u0010¡\u0001J(\u0010¢\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0006\b¢\u0001\u0010£\u0001J&\u0010¤\u0001\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u0002032\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0006\b¤\u0001\u0010¥\u0001J-\u0010¦\u0001\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u0002072\u0006\u0010\u0018\u001a\u0002082\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0082\u0010¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u0019\u0010©\u0001\u001a\u0004\u0018\u000108*\u00030¨\u0001H\u0002¢\u0006\u0006\b©\u0001\u0010ª\u0001J\u001f\u0010«\u0001\u001a\u00020\u0011*\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0005\b«\u0001\u0010yJ&\u0010¬\u0001\u001a\u00060#j\u0002`$*\u00020\r2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010/H\u0004¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001R\u001b\u0010±\u0001\u001a\t\u0012\u0004\u0012\u00020X0®\u00018F¢\u0006\b\u001a\u0006\b¯\u0001\u0010°\u0001R\u0018\u0010³\u0001\u001a\u0004\u0018\u00010\r8DX\u0084\u0004¢\u0006\u0007\u001a\u0005\b²\u0001\u0010OR\u0016\u0010µ\u0001\u001a\u00020\u00018DX\u0084\u0004¢\u0006\u0007\u001a\u0005\b´\u0001\u0010iR\u0016\u0010·\u0001\u001a\u00020\u00018PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b¶\u0001\u0010iR\u0016\u0010¸\u0001\u001a\u00020\u00018VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¸\u0001\u0010iR\u0013\u0010¹\u0001\u001a\u00020\u00018F¢\u0006\u0007\u001a\u0005\b¹\u0001\u0010iR\u0013\u0010º\u0001\u001a\u00020\u00018F¢\u0006\u0007\u001a\u0005\bº\u0001\u0010iR\u0013\u0010»\u0001\u001a\u00020\u00018F¢\u0006\u0007\u001a\u0005\b»\u0001\u0010iR\u0016\u0010¼\u0001\u001a\u00020\u00018TX\u0094\u0004¢\u0006\u0007\u001a\u0005\b¼\u0001\u0010iR\u0019\u0010À\u0001\u001a\u0007\u0012\u0002\b\u00030½\u00018F¢\u0006\b\u001a\u0006\b¾\u0001\u0010¿\u0001R\u0016\u0010Â\u0001\u001a\u00020\u00018PX\u0090\u0004¢\u0006\u0007\u001a\u0005\bÁ\u0001\u0010iR\u0015\u0010Æ\u0001\u001a\u00030Ã\u00018F¢\u0006\b\u001a\u0006\bÄ\u0001\u0010Å\u0001R.\u0010Ì\u0001\u001a\u0004\u0018\u00010\u00192\t\u0010Ç\u0001\u001a\u0004\u0018\u00010\u00198@@@X\u0080\u000e¢\u0006\u0010\u001a\u0006\bÈ\u0001\u0010É\u0001\"\u0006\bÊ\u0001\u0010Ë\u0001R\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u00058@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bÍ\u0001\u0010LR\u001e\u0010Ï\u0001\u001a\u0004\u0018\u00010\r*\u0004\u0018\u00010\u00058BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÎ\u0001\u0010>R\u001b\u0010Ð\u0001\u001a\u00020\u0001*\u0002038BX\u0082\u0004¢\u0006\b\u001a\u0006\bÐ\u0001\u0010Ñ\u0001\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006Õ\u0001"},
   d2 = {"Lkotlinx/coroutines/JobSupport;", "", "active", "<init>", "(Z)V", "", "expect", "Lkotlinx/coroutines/NodeList;", "list", "Lkotlinx/coroutines/JobNode;", "node", "addLastAtomic", "(Ljava/lang/Object;Lkotlinx/coroutines/NodeList;Lkotlinx/coroutines/JobNode;)Z", "", "rootCause", "", "exceptions", "", "addSuppressedExceptions", "(Ljava/lang/Throwable;Ljava/util/List;)V", "state", "afterCompletion", "(Ljava/lang/Object;)V", "Lkotlinx/coroutines/ChildJob;", "child", "Lkotlinx/coroutines/ChildHandle;", "attachChild", "(Lkotlinx/coroutines/ChildJob;)Lkotlinx/coroutines/ChildHandle;", "awaitInternal$kotlinx_coroutines_core", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitInternal", "awaitSuspend", "cause", "cancel", "(Ljava/lang/Throwable;)Z", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "(Ljava/util/concurrent/CancellationException;)V", "cancelCoroutine", "cancelImpl$kotlinx_coroutines_core", "(Ljava/lang/Object;)Z", "cancelImpl", "cancelInternal", "(Ljava/lang/Throwable;)V", "cancelMakeCompleting", "(Ljava/lang/Object;)Ljava/lang/Object;", "cancelParent", "", "cancellationExceptionMessage", "()Ljava/lang/String;", "childCancelled", "Lkotlinx/coroutines/Incomplete;", "update", "completeStateFinalization", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Object;)V", "Lkotlinx/coroutines/JobSupport$Finishing;", "Lkotlinx/coroutines/ChildHandleNode;", "lastChild", "proposedUpdate", "continueCompleting", "(Lkotlinx/coroutines/JobSupport$Finishing;Lkotlinx/coroutines/ChildHandleNode;Ljava/lang/Object;)V", "createCauseException", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "message", "Lkotlinx/coroutines/JobCancellationException;", "defaultCancellationException$kotlinx_coroutines_core", "(Ljava/lang/String;Ljava/lang/Throwable;)Lkotlinx/coroutines/JobCancellationException;", "defaultCancellationException", "finalizeFinishingState", "(Lkotlinx/coroutines/JobSupport$Finishing;Ljava/lang/Object;)Ljava/lang/Object;", "firstChild", "(Lkotlinx/coroutines/Incomplete;)Lkotlinx/coroutines/ChildHandleNode;", "getCancellationException", "()Ljava/util/concurrent/CancellationException;", "getChildJobCancellationCause", "getCompletedInternal$kotlinx_coroutines_core", "()Ljava/lang/Object;", "getCompletedInternal", "getCompletionExceptionOrNull", "()Ljava/lang/Throwable;", "getFinalRootCause", "(Lkotlinx/coroutines/JobSupport$Finishing;Ljava/util/List;)Ljava/lang/Throwable;", "getOrPromoteCancellingList", "(Lkotlinx/coroutines/Incomplete;)Lkotlinx/coroutines/NodeList;", "exception", "handleJobException", "handleOnCompletionException$kotlinx_coroutines_core", "handleOnCompletionException", "Lkotlinx/coroutines/Job;", "parent", "initParentJob", "(Lkotlinx/coroutines/Job;)V", "onCancelling", "invokeImmediately", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "Lkotlinx/coroutines/CompletionHandler;", "handler", "Lkotlinx/coroutines/DisposableHandle;", "invokeOnCompletion", "(ZZLkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;", "join", "joinInternal", "()Z", "joinSuspend", "block", "", "loopOnState", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Void;", "makeCancelling", "makeCompleting$kotlinx_coroutines_core", "makeCompleting", "makeCompletingOnce$kotlinx_coroutines_core", "makeCompletingOnce", "makeNode", "(Lkotlin/jvm/functions/Function1;Z)Lkotlinx/coroutines/JobNode;", "nameString$kotlinx_coroutines_core", "nameString", "notifyCancelling", "(Lkotlinx/coroutines/NodeList;Ljava/lang/Throwable;)V", "T", "notifyHandlers", "onCompletionInternal", "onStart", "()V", "Lkotlinx/coroutines/ParentJob;", "parentJob", "parentCancelled", "(Lkotlinx/coroutines/ParentJob;)V", "Lkotlinx/coroutines/Empty;", "promoteEmptyToNodeList", "(Lkotlinx/coroutines/Empty;)V", "promoteSingleToNodeList", "(Lkotlinx/coroutines/JobNode;)V", "R", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "Lkotlin/coroutines/Continuation;", "registerSelectClause0", "(Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function2;", "registerSelectClause1Internal$kotlinx_coroutines_core", "(Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;)V", "registerSelectClause1Internal", "removeNode$kotlinx_coroutines_core", "removeNode", "selectAwaitCompletion$kotlinx_coroutines_core", "selectAwaitCompletion", "start", "", "startInternal", "(Ljava/lang/Object;)I", "stateString", "(Ljava/lang/Object;)Ljava/lang/String;", "toDebugString", "toString", "tryFinalizeSimpleState", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Object;)Z", "tryMakeCancelling", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Throwable;)Z", "tryMakeCompleting", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "tryMakeCompletingSlowPath", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Object;)Ljava/lang/Object;", "tryWaitForChild", "(Lkotlinx/coroutines/JobSupport$Finishing;Lkotlinx/coroutines/ChildHandleNode;Ljava/lang/Object;)Z", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "nextChild", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Lkotlinx/coroutines/ChildHandleNode;", "notifyCompletion", "toCancellationException", "(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/util/concurrent/CancellationException;", "Lkotlin/sequences/Sequence;", "getChildren", "()Lkotlin/sequences/Sequence;", "children", "getCompletionCause", "completionCause", "getCompletionCauseHandled", "completionCauseHandled", "getHandlesException$kotlinx_coroutines_core", "handlesException", "isActive", "isCancelled", "isCompleted", "isCompletedExceptionally", "isScopedCoroutine", "Lkotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", "key", "getOnCancelComplete$kotlinx_coroutines_core", "onCancelComplete", "Lkotlinx/coroutines/selects/SelectClause0;", "getOnJoin", "()Lkotlinx/coroutines/selects/SelectClause0;", "onJoin", "value", "getParentHandle$kotlinx_coroutines_core", "()Lkotlinx/coroutines/ChildHandle;", "setParentHandle$kotlinx_coroutines_core", "(Lkotlinx/coroutines/ChildHandle;)V", "parentHandle", "getState$kotlinx_coroutines_core", "getExceptionOrNull", "exceptionOrNull", "isCancelling", "(Lkotlinx/coroutines/Incomplete;)Z", "AwaitContinuation", "ChildCompletion", "Finishing", "kotlinx-coroutines-core"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class JobSupport implements Job, ChildJob, ParentJob, SelectClause0 {
   private static final AtomicReferenceFieldUpdater _state$FU = AtomicReferenceFieldUpdater.newUpdater(JobSupport.class, Object.class, "_state");
   private volatile Object _parentHandle;
   private volatile Object _state;

   public JobSupport(boolean var1) {
      Empty var2;
      if (var1) {
         var2 = JobSupportKt.access$getEMPTY_ACTIVE$p();
      } else {
         var2 = JobSupportKt.access$getEMPTY_NEW$p();
      }

      this._state = var2;
      this._parentHandle = null;
   }

   // $FF: synthetic method
   public static final Object access$awaitSuspend(JobSupport var0, Continuation var1) {
      return var0.awaitSuspend(var1);
   }

   // $FF: synthetic method
   public static final String access$cancellationExceptionMessage(JobSupport var0) {
      return var0.cancellationExceptionMessage();
   }

   // $FF: synthetic method
   public static final Object access$joinSuspend(JobSupport var0, Continuation var1) {
      return var0.joinSuspend(var1);
   }

   private final boolean addLastAtomic(Object var1, NodeList var2, JobNode var3) {
      LockFreeLinkedListNode var7 = (LockFreeLinkedListNode)var2;
      LockFreeLinkedListNode var8 = (LockFreeLinkedListNode)var3;
      LockFreeLinkedListNode.CondAddOp var6 = (LockFreeLinkedListNode.CondAddOp)(new LockFreeLinkedListNode.CondAddOp(var8, this, var1) {
         final Object $expect$inlined;
         final LockFreeLinkedListNode $node;
         final JobSupport this$0;

         public {
            this.$node = var1;
            this.this$0 = var2;
            this.$expect$inlined = var3;
         }

         public Object prepare(LockFreeLinkedListNode var1) {
            boolean var2;
            if (this.this$0.getState$kotlinx_coroutines_core() == this.$expect$inlined) {
               var2 = true;
            } else {
               var2 = false;
            }

            Object var3;
            if (var2) {
               var3 = null;
            } else {
               var3 = LockFreeLinkedListKt.getCONDITION_FALSE();
            }

            return var3;
         }
      });

      boolean var5;
      while(true) {
         int var4 = var7.getPrevNode().tryCondAddNext(var8, var7, var6);
         var5 = true;
         if (var4 == 1) {
            break;
         }

         if (var4 == 2) {
            var5 = false;
            break;
         }
      }

      return var5;
   }

   private final void addSuppressedExceptions(Throwable var1, List<? extends Throwable> var2) {
      if (var2.size() > 1) {
         Set var4 = Collections.newSetFromMap((Map)(new IdentityHashMap(var2.size())));
         Throwable var3;
         if (!DebugKt.getRECOVER_STACK_TRACES()) {
            var3 = var1;
         } else {
            var3 = StackTraceRecoveryKt.unwrapImpl(var1);
         }

         Iterator var5 = var2.iterator();

         while(var5.hasNext()) {
            Throwable var6 = (Throwable)var5.next();
            if (DebugKt.getRECOVER_STACK_TRACES()) {
               var6 = StackTraceRecoveryKt.unwrapImpl(var6);
            }

            if (var6 != var1 && var6 != var3 && !(var6 instanceof CancellationException) && var4.add(var6)) {
               kotlin.ExceptionsKt.addSuppressed(var1, var6);
            }
         }

      }
   }

   private final Object awaitSuspend(Continuation<Object> var1) {
      AwaitContinuation var2 = new AwaitContinuation(IntrinsicsKt.intercepted(var1), this);
      var2.initCancellability();
      CancellableContinuationKt.disposeOnCancellation((CancellableContinuation)var2, this.invokeOnCompletion((Function1)((CompletionHandlerBase)(new ResumeAwaitOnCompletion((CancellableContinuationImpl)var2)))));
      Object var3 = var2.getResult();
      if (var3 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended(var1);
      }

      return var3;
   }

   private final Object cancelMakeCompleting(Object var1) {
      Object var2;
      do {
         var2 = this.getState$kotlinx_coroutines_core();
         if (!(var2 instanceof Incomplete) || var2 instanceof Finishing && ((Finishing)var2).isCompleting()) {
            return JobSupportKt.access$getCOMPLETING_ALREADY$p();
         }

         var2 = this.tryMakeCompleting(var2, new CompletedExceptionally(this.createCauseException(var1), false, 2, (DefaultConstructorMarker)null));
      } while(var2 == JobSupportKt.access$getCOMPLETING_RETRY$p());

      return var2;
   }

   private final boolean cancelParent(Throwable var1) {
      boolean var2 = this.isScopedCoroutine();
      boolean var3 = true;
      if (var2) {
         return true;
      } else {
         boolean var4 = var1 instanceof CancellationException;
         ChildHandle var5 = this.getParentHandle$kotlinx_coroutines_core();
         if (var5 != null && var5 != NonDisposableHandle.INSTANCE) {
            var2 = var3;
            if (!var5.childCancelled(var1)) {
               if (var4) {
                  var2 = var3;
               } else {
                  var2 = false;
               }
            }

            return var2;
         } else {
            return var4;
         }
      }
   }

   private final void completeStateFinalization(Incomplete var1, Object var2) {
      ChildHandle var4 = this.getParentHandle$kotlinx_coroutines_core();
      if (var4 != null) {
         var4.dispose();
         this.setParentHandle$kotlinx_coroutines_core((ChildHandle)NonDisposableHandle.INSTANCE);
      }

      boolean var3 = var2 instanceof CompletedExceptionally;
      var4 = null;
      CompletedExceptionally var8;
      if (var3) {
         var8 = (CompletedExceptionally)var2;
      } else {
         var8 = null;
      }

      Throwable var9;
      if (var8 == null) {
         var9 = var4;
      } else {
         var9 = var8.cause;
      }

      if (var1 instanceof JobNode) {
         try {
            ((JobNode)var1).invoke(var9);
         } catch (Throwable var6) {
            StringBuilder var10 = new StringBuilder();
            var10.append("Exception in completion handler ");
            var10.append(var1);
            var10.append(" for ");
            var10.append(this);
            this.handleOnCompletionException$kotlinx_coroutines_core((Throwable)(new CompletionHandlerException(var10.toString(), var6)));
            return;
         }
      } else {
         NodeList var7 = var1.getList();
         if (var7 != null) {
            this.notifyCompletion(var7, var9);
         }
      }

   }

   private final void continueCompleting(Finishing var1, ChildHandleNode var2, Object var3) {
      if (DebugKt.getASSERTIONS_ENABLED()) {
         boolean var4;
         if (this.getState$kotlinx_coroutines_core() == var1) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (!var4) {
            throw new AssertionError();
         }
      }

      var2 = this.nextChild((LockFreeLinkedListNode)var2);
      if (var2 == null || !this.tryWaitForChild(var1, var2, var3)) {
         this.afterCompletion(this.finalizeFinishingState(var1, var3));
      }
   }

   private final Throwable createCauseException(Object var1) {
      boolean var2;
      if (var1 == null) {
         var2 = true;
      } else {
         var2 = var1 instanceof Throwable;
      }

      Throwable var4;
      if (var2) {
         Throwable var3 = (Throwable)var1;
         var4 = var3;
         if (var3 == null) {
            var4 = (Throwable)(new JobCancellationException(access$cancellationExceptionMessage(this), (Throwable)null, (Job)this));
         }
      } else {
         Objects.requireNonNull(var1, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
         var4 = (Throwable)((ParentJob)var1).getChildJobCancellationCause();
      }

      return var4;
   }

   // $FF: synthetic method
   public static JobCancellationException defaultCancellationException$kotlinx_coroutines_core$default(JobSupport var0, String var1, Throwable var2, int var3, Object var4) {
      if (var4 == null) {
         if ((var3 & 1) != 0) {
            var1 = null;
         }

         if ((var3 & 2) != 0) {
            var2 = null;
         }

         String var5 = var1;
         if (var1 == null) {
            var5 = access$cancellationExceptionMessage(var0);
         }

         return new JobCancellationException(var5, var2, (Job)var0);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: defaultCancellationException");
      }
   }

   private final Object finalizeFinishingState(Finishing var1, Object var2) {
      boolean var5 = DebugKt.getASSERTIONS_ENABLED();
      boolean var4 = true;
      boolean var3;
      if (var5) {
         if (this.getState$kotlinx_coroutines_core() == var1) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (!var3) {
            throw new AssertionError();
         }
      }

      if (DebugKt.getASSERTIONS_ENABLED() && !(var1.isSealed() ^ true)) {
         throw new AssertionError();
      } else if (DebugKt.getASSERTIONS_ENABLED() && !var1.isCompleting()) {
         throw new AssertionError();
      } else {
         CompletedExceptionally var6;
         if (var2 instanceof CompletedExceptionally) {
            var6 = (CompletedExceptionally)var2;
         } else {
            var6 = null;
         }

         Throwable var16;
         if (var6 == null) {
            var16 = null;
         } else {
            var16 = var6.cause;
         }

         synchronized(var1){}

         Throwable var7;
         label257: {
            Throwable var10000;
            label267: {
               List var8;
               boolean var10001;
               try {
                  var5 = var1.isCancelling();
                  var8 = var1.sealLocked(var16);
                  var7 = this.getFinalRootCause(var1, var8);
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label267;
               }

               if (var7 == null) {
                  break label257;
               }

               label252:
               try {
                  this.addSuppressedExceptions(var7, var8);
                  break label257;
               } catch (Throwable var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label252;
               }
            }

            Throwable var15 = var10000;
            throw var15;
         }

         if (var7 != null && var7 != var16) {
            var2 = new CompletedExceptionally(var7, false, 2, (DefaultConstructorMarker)null);
         }

         if (var7 != null) {
            var3 = var4;
            if (!this.cancelParent(var7)) {
               if (this.handleJobException(var7)) {
                  var3 = var4;
               } else {
                  var3 = false;
               }
            }

            if (var3) {
               Objects.requireNonNull(var2, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
               ((CompletedExceptionally)var2).makeHandled();
            }
         }

         if (!var5) {
            this.onCancelling(var7);
         }

         this.onCompletionInternal(var2);
         var5 = ExternalSyntheticBackportWithForwarding0.m(_state$FU, this, var1, JobSupportKt.boxIncomplete(var2));
         if (DebugKt.getASSERTIONS_ENABLED() && !var5) {
            throw new AssertionError();
         } else {
            this.completeStateFinalization((Incomplete)var1, var2);
            return var2;
         }
      }
   }

   private final ChildHandleNode firstChild(Incomplete var1) {
      boolean var2 = var1 instanceof ChildHandleNode;
      Object var4 = null;
      ChildHandleNode var3;
      if (var2) {
         var3 = (ChildHandleNode)var1;
      } else {
         var3 = null;
      }

      ChildHandleNode var6;
      if (var3 == null) {
         NodeList var5 = var1.getList();
         if (var5 == null) {
            var6 = (ChildHandleNode)var4;
         } else {
            var6 = this.nextChild((LockFreeLinkedListNode)var5);
         }
      } else {
         var6 = var3;
      }

      return var6;
   }

   private final Throwable getExceptionOrNull(Object var1) {
      boolean var2 = var1 instanceof CompletedExceptionally;
      Object var3 = null;
      CompletedExceptionally var4;
      if (var2) {
         var4 = (CompletedExceptionally)var1;
      } else {
         var4 = null;
      }

      Throwable var5;
      if (var4 == null) {
         var5 = (Throwable)var3;
      } else {
         var5 = var4.cause;
      }

      return var5;
   }

   private final Throwable getFinalRootCause(Finishing var1, List<? extends Throwable> var2) {
      boolean var4 = var2.isEmpty();
      Object var5 = null;
      if (var4) {
         return var1.isCancelling() ? (Throwable)(new JobCancellationException(access$cancellationExceptionMessage(this), (Throwable)null, (Job)this)) : null;
      } else {
         Iterable var6 = (Iterable)var2;
         Iterator var7 = var6.iterator();

         Object var8;
         do {
            if (!var7.hasNext()) {
               var8 = null;
               break;
            }

            var8 = var7.next();
         } while(!((Throwable)var8 instanceof CancellationException ^ true));

         Throwable var9 = (Throwable)var8;
         if (var9 != null) {
            return var9;
         } else {
            Throwable var10 = (Throwable)var2.get(0);
            if (var10 instanceof TimeoutCancellationException) {
               Iterator var11 = var6.iterator();

               boolean var3;
               do {
                  var8 = var5;
                  if (!var11.hasNext()) {
                     break;
                  }

                  var8 = var11.next();
                  Throwable var12 = (Throwable)var8;
                  if (var12 != var10 && var12 instanceof TimeoutCancellationException) {
                     var3 = true;
                  } else {
                     var3 = false;
                  }
               } while(!var3);

               var9 = (Throwable)var8;
               if (var9 != null) {
                  return var9;
               }
            }

            return var10;
         }
      }
   }

   private final NodeList getOrPromoteCancellingList(Incomplete var1) {
      NodeList var3 = var1.getList();
      NodeList var2 = var3;
      if (var3 == null) {
         if (var1 instanceof Empty) {
            var2 = new NodeList();
         } else {
            if (!(var1 instanceof JobNode)) {
               throw new IllegalStateException(Intrinsics.stringPlus("State should have list: ", var1).toString());
            }

            this.promoteSingleToNodeList((JobNode)var1);
            var2 = null;
            NodeList var4 = (NodeList)null;
         }
      }

      return var2;
   }

   private final boolean isCancelling(Incomplete var1) {
      boolean var2;
      if (var1 instanceof Finishing && ((Finishing)var1).isCancelling()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private final boolean joinInternal() {
      Object var1;
      do {
         var1 = this.getState$kotlinx_coroutines_core();
         if (!(var1 instanceof Incomplete)) {
            return false;
         }
      } while(this.startInternal(var1) < 0);

      return true;
   }

   private final Object joinSuspend(Continuation<? super Unit> var1) {
      CancellableContinuationImpl var2 = new CancellableContinuationImpl(IntrinsicsKt.intercepted(var1), 1);
      var2.initCancellability();
      CancellableContinuation var3 = (CancellableContinuation)var2;
      CancellableContinuationKt.disposeOnCancellation(var3, this.invokeOnCompletion((Function1)((CompletionHandlerBase)(new ResumeOnCompletion((Continuation)var3)))));
      Object var4 = var2.getResult();
      if (var4 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended(var1);
      }

      return var4 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var4 : Unit.INSTANCE;
   }

   private final Void loopOnState(Function1<Object, Unit> var1) {
      while(true) {
         var1.invoke(this.getState$kotlinx_coroutines_core());
      }
   }

   private final Object makeCancelling(Object var1) {
      Object var5 = null;
      Throwable var3 = null;

      while(true) {
         Object var6 = this.getState$kotlinx_coroutines_core();
         Throwable var4;
         if (var6 instanceof Finishing) {
            synchronized(var6){}

            Throwable var38;
            Throwable var10000;
            label555: {
               boolean var10001;
               try {
                  if (((Finishing)var6).isSealed()) {
                     Symbol var39 = JobSupportKt.access$getTOO_LATE_TO_CANCEL$p();
                     return var39;
                  }
               } catch (Throwable var37) {
                  var10000 = var37;
                  var10001 = false;
                  break label555;
               }

               boolean var2;
               try {
                  var2 = ((Finishing)var6).isCancelling();
               } catch (Throwable var36) {
                  var10000 = var36;
                  var10001 = false;
                  break label555;
               }

               if (var1 != null || !var2) {
                  var4 = var3;
                  if (var3 == null) {
                     try {
                        var4 = this.createCauseException(var1);
                     } catch (Throwable var35) {
                        var10000 = var35;
                        var10001 = false;
                        break label555;
                     }
                  }

                  try {
                     ((Finishing)var6).addExceptionLocked(var4);
                  } catch (Throwable var34) {
                     var10000 = var34;
                     var10001 = false;
                     break label555;
                  }
               }

               try {
                  var3 = ((Finishing)var6).getRootCause();
               } catch (Throwable var33) {
                  var10000 = var33;
                  var10001 = false;
                  break label555;
               }

               var38 = (Throwable)var5;
               if (var2 ^ true) {
                  var38 = var3;
               }

               if (var38 != null) {
                  this.notifyCancelling(((Finishing)var6).getList(), var38);
               }

               return JobSupportKt.access$getCOMPLETING_ALREADY$p();
            }

            var38 = var10000;
            throw var38;
         }

         if (!(var6 instanceof Incomplete)) {
            return JobSupportKt.access$getTOO_LATE_TO_CANCEL$p();
         }

         var4 = var3;
         if (var3 == null) {
            var4 = this.createCauseException(var1);
         }

         Incomplete var7 = (Incomplete)var6;
         if (var7.isActive()) {
            var3 = var4;
            if (this.tryMakeCancelling(var7, var4)) {
               return JobSupportKt.access$getCOMPLETING_ALREADY$p();
            }
         } else {
            Object var40 = this.tryMakeCompleting(var6, new CompletedExceptionally(var4, false, 2, (DefaultConstructorMarker)null));
            if (var40 == JobSupportKt.access$getCOMPLETING_ALREADY$p()) {
               throw new IllegalStateException(Intrinsics.stringPlus("Cannot happen in ", var6).toString());
            }

            if (var40 != JobSupportKt.access$getCOMPLETING_RETRY$p()) {
               return var40;
            }

            var3 = var4;
         }
      }
   }

   private final JobNode makeNode(Function1<? super Throwable, Unit> var1, boolean var2) {
      JobNode var4 = null;
      JobCancellingNode var3 = null;
      JobNode var5;
      if (var2) {
         if (var1 instanceof JobCancellingNode) {
            var3 = (JobCancellingNode)var1;
         }

         JobCancellingNode var6 = var3;
         if (var3 == null) {
            var6 = (JobCancellingNode)(new InvokeOnCancelling(var1));
         }

         var5 = (JobNode)var6;
      } else {
         if (var1 instanceof JobNode) {
            var5 = (JobNode)var1;
         } else {
            var5 = null;
         }

         if (var5 != null) {
            if (DebugKt.getASSERTIONS_ENABLED() && !(var5 instanceof JobCancellingNode ^ true)) {
               throw new AssertionError();
            }

            var4 = var5;
         }

         var5 = var4;
         if (var4 == null) {
            var5 = (JobNode)(new InvokeOnCompletion(var1));
         }
      }

      var5.setJob(this);
      return var5;
   }

   private final ChildHandleNode nextChild(LockFreeLinkedListNode var1) {
      while(true) {
         LockFreeLinkedListNode var2 = var1;
         if (!var1.isRemoved()) {
            while(true) {
               while(true) {
                  var1 = var2.getNextNode();
                  if (var1.isRemoved()) {
                     var2 = var1;
                  } else {
                     if (var1 instanceof ChildHandleNode) {
                        return (ChildHandleNode)var1;
                     }

                     var2 = var1;
                     if (var1 instanceof NodeList) {
                        return null;
                     }
                  }
               }
            }
         }

         var1 = var1.getPrevNode();
      }
   }

   private final void notifyCancelling(NodeList var1, Throwable var2) {
      this.onCancelling(var2);
      LockFreeLinkedListHead var6 = (LockFreeLinkedListHead)var1;
      LockFreeLinkedListNode var11 = (LockFreeLinkedListNode)var6.getNext();

      CompletionHandlerException var3;
      CompletionHandlerException var4;
      for(var3 = null; !Intrinsics.areEqual(var11, var6); var3 = var4) {
         var4 = var3;
         if (var11 instanceof JobCancellingNode) {
            label78: {
               JobNode var7 = (JobNode)var11;

               try {
                  var7.invoke(var2);
               } catch (Throwable var10) {
                  Throwable var5 = (Throwable)var3;
                  if (var5 == null) {
                     var5 = null;
                  } else {
                     kotlin.ExceptionsKt.addSuppressed(var5, var10);
                  }

                  var4 = var3;
                  if (var5 == null) {
                     JobSupport var13 = (JobSupport)this;
                     StringBuilder var14 = new StringBuilder();
                     var14.append("Exception in completion handler ");
                     var14.append(var7);
                     var14.append(" for ");
                     var14.append(this);
                     var4 = new CompletionHandlerException(var14.toString(), var10);
                  }
                  break label78;
               }

               var4 = var3;
            }
         }

         var11 = var11.getNextNode();
      }

      Throwable var12 = (Throwable)var3;
      if (var12 != null) {
         this.handleOnCompletionException$kotlinx_coroutines_core(var12);
      }

      this.cancelParent(var2);
   }

   private final void notifyCompletion(NodeList var1, Throwable var2) {
      LockFreeLinkedListHead var6 = (LockFreeLinkedListHead)var1;
      LockFreeLinkedListNode var11 = (LockFreeLinkedListNode)var6.getNext();

      CompletionHandlerException var3;
      CompletionHandlerException var4;
      for(var3 = null; !Intrinsics.areEqual(var11, var6); var3 = var4) {
         var4 = var3;
         if (var11 instanceof JobNode) {
            label78: {
               JobNode var7 = (JobNode)var11;

               try {
                  var7.invoke(var2);
               } catch (Throwable var10) {
                  Throwable var5 = (Throwable)var3;
                  if (var5 == null) {
                     var5 = null;
                  } else {
                     kotlin.ExceptionsKt.addSuppressed(var5, var10);
                  }

                  var4 = var3;
                  if (var5 == null) {
                     JobSupport var13 = (JobSupport)this;
                     StringBuilder var14 = new StringBuilder();
                     var14.append("Exception in completion handler ");
                     var14.append(var7);
                     var14.append(" for ");
                     var14.append(this);
                     var4 = new CompletionHandlerException(var14.toString(), var10);
                  }
                  break label78;
               }

               var4 = var3;
            }
         }

         var11 = var11.getNextNode();
      }

      Throwable var12 = (Throwable)var3;
      if (var12 != null) {
         this.handleOnCompletionException$kotlinx_coroutines_core(var12);
      }

   }

   // $FF: synthetic method
   private final <T extends JobNode> void notifyHandlers(NodeList var1, Throwable var2) {
      LockFreeLinkedListHead var6 = (LockFreeLinkedListHead)var1;
      LockFreeLinkedListNode var11 = (LockFreeLinkedListNode)var6.getNext();

      CompletionHandlerException var3;
      CompletionHandlerException var4;
      for(var3 = null; !Intrinsics.areEqual(var11, var6); var3 = var4) {
         Intrinsics.reifiedOperationMarker(3, "T");
         var4 = var3;
         if (var11 instanceof LockFreeLinkedListNode) {
            label78: {
               JobNode var7 = (JobNode)var11;

               try {
                  var7.invoke(var2);
               } catch (Throwable var10) {
                  Throwable var5 = (Throwable)var3;
                  if (var5 == null) {
                     var5 = null;
                  } else {
                     Throwable var15 = (Throwable)var5;
                     kotlin.ExceptionsKt.addSuppressed(var5, var10);
                  }

                  var4 = var3;
                  if (var5 == null) {
                     JobSupport var13 = (JobSupport)this;
                     StringBuilder var14 = new StringBuilder();
                     var14.append("Exception in completion handler ");
                     var14.append(var7);
                     var14.append(" for ");
                     var14.append(this);
                     var4 = new CompletionHandlerException(var14.toString(), var10);
                  }
                  break label78;
               }

               var4 = var3;
            }
         }

         var11 = var11.getNextNode();
      }

      var2 = (Throwable)var3;
      if (var2 != null) {
         Throwable var12 = (Throwable)var2;
         this.handleOnCompletionException$kotlinx_coroutines_core(var2);
      }

   }

   private final void promoteEmptyToNodeList(Empty var1) {
      NodeList var2 = new NodeList();
      Incomplete var3;
      if (var1.isActive()) {
         var3 = (Incomplete)var2;
      } else {
         var3 = (Incomplete)(new InactiveNodeList(var2));
      }

      ExternalSyntheticBackportWithForwarding0.m(_state$FU, this, var1, var3);
   }

   private final void promoteSingleToNodeList(JobNode var1) {
      var1.addOneIfEmpty((LockFreeLinkedListNode)(new NodeList()));
      LockFreeLinkedListNode var2 = var1.getNextNode();
      ExternalSyntheticBackportWithForwarding0.m(_state$FU, this, var1, var2);
   }

   private final int startInternal(Object var1) {
      if (var1 instanceof Empty) {
         if (((Empty)var1).isActive()) {
            return 0;
         } else if (!ExternalSyntheticBackportWithForwarding0.m(_state$FU, this, var1, JobSupportKt.access$getEMPTY_ACTIVE$p())) {
            return -1;
         } else {
            this.onStart();
            return 1;
         }
      } else if (var1 instanceof InactiveNodeList) {
         if (!ExternalSyntheticBackportWithForwarding0.m(_state$FU, this, var1, ((InactiveNodeList)var1).getList())) {
            return -1;
         } else {
            this.onStart();
            return 1;
         }
      } else {
         return 0;
      }
   }

   private final String stateString(Object var1) {
      boolean var2 = var1 instanceof Finishing;
      String var3 = "Active";
      String var5;
      if (var2) {
         Finishing var4 = (Finishing)var1;
         if (var4.isCancelling()) {
            var5 = "Cancelling";
         } else {
            var5 = var3;
            if (var4.isCompleting()) {
               var5 = "Completing";
            }
         }
      } else if (var1 instanceof Incomplete) {
         if (((Incomplete)var1).isActive()) {
            var5 = var3;
         } else {
            var5 = "New";
         }
      } else if (var1 instanceof CompletedExceptionally) {
         var5 = "Cancelled";
      } else {
         var5 = "Completed";
      }

      return var5;
   }

   // $FF: synthetic method
   public static CancellationException toCancellationException$default(JobSupport var0, Throwable var1, String var2, int var3, Object var4) {
      if (var4 == null) {
         if ((var3 & 1) != 0) {
            var2 = null;
         }

         return var0.toCancellationException(var1, var2);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
      }
   }

   private final boolean tryFinalizeSimpleState(Incomplete var1, Object var2) {
      if (DebugKt.getASSERTIONS_ENABLED()) {
         boolean var3;
         if (!(var1 instanceof Empty) && !(var1 instanceof JobNode)) {
            var3 = false;
         } else {
            var3 = true;
         }

         if (!var3) {
            throw new AssertionError();
         }
      }

      if (DebugKt.getASSERTIONS_ENABLED() && !(var2 instanceof CompletedExceptionally ^ true)) {
         throw new AssertionError();
      } else if (!ExternalSyntheticBackportWithForwarding0.m(_state$FU, this, var1, JobSupportKt.boxIncomplete(var2))) {
         return false;
      } else {
         this.onCancelling((Throwable)null);
         this.onCompletionInternal(var2);
         this.completeStateFinalization(var1, var2);
         return true;
      }
   }

   private final boolean tryMakeCancelling(Incomplete var1, Throwable var2) {
      if (DebugKt.getASSERTIONS_ENABLED() && !(var1 instanceof Finishing ^ true)) {
         throw new AssertionError();
      } else if (DebugKt.getASSERTIONS_ENABLED() && !var1.isActive()) {
         throw new AssertionError();
      } else {
         NodeList var4 = this.getOrPromoteCancellingList(var1);
         if (var4 == null) {
            return false;
         } else {
            Finishing var3 = new Finishing(var4, false, var2);
            if (!ExternalSyntheticBackportWithForwarding0.m(_state$FU, this, var1, var3)) {
               return false;
            } else {
               this.notifyCancelling(var4, var2);
               return true;
            }
         }
      }
   }

   private final Object tryMakeCompleting(Object var1, Object var2) {
      if (!(var1 instanceof Incomplete)) {
         return JobSupportKt.access$getCOMPLETING_ALREADY$p();
      } else if ((var1 instanceof Empty || var1 instanceof JobNode) && !(var1 instanceof ChildHandleNode) && !(var2 instanceof CompletedExceptionally)) {
         return this.tryFinalizeSimpleState((Incomplete)var1, var2) ? var2 : JobSupportKt.access$getCOMPLETING_RETRY$p();
      } else {
         return this.tryMakeCompletingSlowPath((Incomplete)var1, var2);
      }
   }

   private final Object tryMakeCompletingSlowPath(Incomplete var1, Object var2) {
      NodeList var8 = this.getOrPromoteCancellingList(var1);
      if (var8 == null) {
         return JobSupportKt.access$getCOMPLETING_RETRY$p();
      } else {
         boolean var3 = var1 instanceof Finishing;
         Unit var6 = null;
         Finishing var4;
         if (var3) {
            var4 = (Finishing)var1;
         } else {
            var4 = null;
         }

         Finishing var5 = var4;
         if (var4 == null) {
            var5 = new Finishing(var8, false, (Throwable)null);
         }

         synchronized(var5){}

         Throwable var10000;
         label1153: {
            boolean var10001;
            Symbol var99;
            label1142: {
               try {
                  if (!var5.isCompleting()) {
                     break label1142;
                  }

                  var99 = JobSupportKt.access$getCOMPLETING_ALREADY$p();
               } catch (Throwable var98) {
                  var10000 = var98;
                  var10001 = false;
                  break label1153;
               }

               return var99;
            }

            try {
               var5.setCompleting(true);
            } catch (Throwable var97) {
               var10000 = var97;
               var10001 = false;
               break label1153;
            }

            if (var5 != var1) {
               try {
                  if (!ExternalSyntheticBackportWithForwarding0.m(_state$FU, this, var1, var5)) {
                     var99 = JobSupportKt.access$getCOMPLETING_RETRY$p();
                     return var99;
                  }
               } catch (Throwable var96) {
                  var10000 = var96;
                  var10001 = false;
                  break label1153;
               }
            }

            label1157: {
               try {
                  if (DebugKt.getASSERTIONS_ENABLED() && !(var5.isSealed() ^ true)) {
                     break label1157;
                  }
               } catch (Throwable var95) {
                  var10000 = var95;
                  var10001 = false;
                  break label1153;
               }

               CompletedExceptionally var103;
               label1118: {
                  try {
                     var3 = var5.isCancelling();
                     if (var2 instanceof CompletedExceptionally) {
                        var103 = (CompletedExceptionally)var2;
                        break label1118;
                     }
                  } catch (Throwable var94) {
                     var10000 = var94;
                     var10001 = false;
                     break label1153;
                  }

                  var103 = null;
               }

               if (var103 != null) {
                  try {
                     var5.addExceptionLocked(var103.cause);
                  } catch (Throwable var93) {
                     var10000 = var93;
                     var10001 = false;
                     break label1153;
                  }
               }

               Throwable var7;
               try {
                  var7 = var5.getRootCause();
               } catch (Throwable var92) {
                  var10000 = var92;
                  var10001 = false;
                  break label1153;
               }

               Throwable var104 = var6;
               if (true ^ var3) {
                  var104 = var7;
               }

               try {
                  var6 = Unit.INSTANCE;
               } catch (Throwable var91) {
                  var10000 = var91;
                  var10001 = false;
                  break label1153;
               }

               if (var104 != null) {
                  this.notifyCancelling(var8, var104);
               }

               ChildHandleNode var100 = this.firstChild(var1);
               if (var100 != null && this.tryWaitForChild(var5, var100, var2)) {
                  return JobSupportKt.COMPLETING_WAITING_CHILDREN;
               }

               return this.finalizeFinishingState(var5, var2);
            }

            label1100:
            try {
               AssertionError var102 = new AssertionError();
               throw var102;
            } catch (Throwable var90) {
               var10000 = var90;
               var10001 = false;
               break label1100;
            }
         }

         Throwable var101 = var10000;
         throw var101;
      }
   }

   private final boolean tryWaitForChild(Finishing var1, ChildHandleNode var2, Object var3) {
      ChildHandleNode var4;
      do {
         if (Job.DefaultImpls.invokeOnCompletion$default((Job)var2.childJob, false, false, (Function1)((CompletionHandlerBase)(new ChildCompletion(this, var1, var2, var3))), 1, (Object)null) != NonDisposableHandle.INSTANCE) {
            return true;
         }

         var4 = this.nextChild((LockFreeLinkedListNode)var2);
         var2 = var4;
      } while(var4 != null);

      return false;
   }

   protected void afterCompletion(Object var1) {
   }

   public final ChildHandle attachChild(ChildJob var1) {
      return (ChildHandle)Job.DefaultImpls.invokeOnCompletion$default((Job)this, true, false, (Function1)((CompletionHandlerBase)(new ChildHandleNode(var1))), 2, (Object)null);
   }

   public final Object awaitInternal$kotlinx_coroutines_core(Continuation<Object> var1) {
      Object var2;
      do {
         var2 = this.getState$kotlinx_coroutines_core();
         if (!(var2 instanceof Incomplete)) {
            if (var2 instanceof CompletedExceptionally) {
               Throwable var3 = ((CompletedExceptionally)var2).cause;
               if (DebugKt.getRECOVER_STACK_TRACES()) {
                  if (!(var1 instanceof CoroutineStackFrame)) {
                     throw var3;
                  }

                  throw StackTraceRecoveryKt.access$recoverFromStackFrame(var3, (CoroutineStackFrame)var1);
               }

               throw var3;
            }

            return JobSupportKt.unboxState(var2);
         }
      } while(this.startInternal(var2) < 0);

      return this.awaitSuspend(var1);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Since 1.2.0, binary compatibility with versions <= 1.1.x"
   )
   public void cancel() {
      Job.DefaultImpls.cancel((Job)this);
   }

   public void cancel(CancellationException var1) {
      CancellationException var2 = var1;
      if (var1 == null) {
         var2 = (CancellationException)(new JobCancellationException(access$cancellationExceptionMessage(this), (Throwable)null, (Job)this));
      }

      this.cancelInternal((Throwable)var2);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Added since 1.2.0 for binary compatibility with versions <= 1.1.x"
   )
   public boolean cancel(Throwable var1) {
      CancellationException var3;
      if (var1 == null) {
         var3 = null;
      } else {
         var3 = toCancellationException$default(this, var1, (String)null, 1, (Object)null);
      }

      CancellationException var2 = var3;
      if (var3 == null) {
         var2 = (CancellationException)(new JobCancellationException(access$cancellationExceptionMessage(this), (Throwable)null, (Job)this));
      }

      this.cancelInternal((Throwable)var2);
      return true;
   }

   public final boolean cancelCoroutine(Throwable var1) {
      return this.cancelImpl$kotlinx_coroutines_core(var1);
   }

   public final boolean cancelImpl$kotlinx_coroutines_core(Object var1) {
      Object var4 = JobSupportKt.access$getCOMPLETING_ALREADY$p();
      boolean var3 = this.getOnCancelComplete$kotlinx_coroutines_core();
      boolean var2 = true;
      Object var5;
      if (var3) {
         var5 = this.cancelMakeCompleting(var1);
         var4 = var5;
         if (var5 == JobSupportKt.COMPLETING_WAITING_CHILDREN) {
            return true;
         }
      }

      var5 = var4;
      if (var4 == JobSupportKt.access$getCOMPLETING_ALREADY$p()) {
         var5 = this.makeCancelling(var1);
      }

      if (var5 != JobSupportKt.access$getCOMPLETING_ALREADY$p() && var5 != JobSupportKt.COMPLETING_WAITING_CHILDREN) {
         if (var5 == JobSupportKt.access$getTOO_LATE_TO_CANCEL$p()) {
            var2 = false;
         } else {
            this.afterCompletion(var5);
         }
      }

      return var2;
   }

   public void cancelInternal(Throwable var1) {
      this.cancelImpl$kotlinx_coroutines_core(var1);
   }

   protected String cancellationExceptionMessage() {
      return "Job was cancelled";
   }

   public boolean childCancelled(Throwable var1) {
      boolean var3 = var1 instanceof CancellationException;
      boolean var2 = true;
      if (var3) {
         return true;
      } else {
         if (!this.cancelImpl$kotlinx_coroutines_core(var1) || !this.getHandlesException$kotlinx_coroutines_core()) {
            var2 = false;
         }

         return var2;
      }
   }

   public final JobCancellationException defaultCancellationException$kotlinx_coroutines_core(String var1, Throwable var2) {
      String var3 = var1;
      if (var1 == null) {
         var3 = access$cancellationExceptionMessage(this);
      }

      return new JobCancellationException(var3, var2, (Job)this);
   }

   public <R> R fold(R var1, Function2<? super R, ? super CoroutineContext.Element, ? extends R> var2) {
      return Job.DefaultImpls.fold((Job)this, var1, var2);
   }

   public <E extends CoroutineContext.Element> E get(CoroutineContext.Key<E> var1) {
      return Job.DefaultImpls.get((Job)this, var1);
   }

   public final CancellationException getCancellationException() {
      Object var3 = this.getState$kotlinx_coroutines_core();
      boolean var1 = var3 instanceof Finishing;
      CancellationException var2 = null;
      if (var1) {
         Throwable var4 = ((Finishing)var3).getRootCause();
         if (var4 != null) {
            var2 = this.toCancellationException(var4, Intrinsics.stringPlus(DebugStringsKt.getClassSimpleName(this), " is cancelling"));
         }

         if (var2 == null) {
            throw new IllegalStateException(Intrinsics.stringPlus("Job is still new or active: ", this).toString());
         }
      } else {
         if (var3 instanceof Incomplete) {
            throw new IllegalStateException(Intrinsics.stringPlus("Job is still new or active: ", this).toString());
         }

         if (var3 instanceof CompletedExceptionally) {
            var2 = toCancellationException$default(this, ((CompletedExceptionally)var3).cause, (String)null, 1, (Object)null);
         } else {
            var2 = (CancellationException)(new JobCancellationException(Intrinsics.stringPlus(DebugStringsKt.getClassSimpleName(this), " has completed normally"), (Throwable)null, (Job)this));
         }
      }

      return var2;
   }

   public CancellationException getChildJobCancellationCause() {
      Object var5 = this.getState$kotlinx_coroutines_core();
      boolean var1 = var5 instanceof Finishing;
      CancellationException var3 = null;
      Throwable var2;
      if (var1) {
         var2 = ((Finishing)var5).getRootCause();
      } else if (var5 instanceof CompletedExceptionally) {
         var2 = ((CompletedExceptionally)var5).cause;
      } else {
         if (var5 instanceof Incomplete) {
            throw new IllegalStateException(Intrinsics.stringPlus("Cannot be cancelling child in this state: ", var5).toString());
         }

         var2 = null;
      }

      if (var2 instanceof CancellationException) {
         var3 = (CancellationException)var2;
      }

      CancellationException var4 = var3;
      if (var3 == null) {
         var4 = (CancellationException)(new JobCancellationException(Intrinsics.stringPlus("Parent job is ", this.stateString(var5)), var2, (Job)this));
      }

      return var4;
   }

   public final Sequence<Job> getChildren() {
      return SequencesKt.sequence((Function2)(new Function2<SequenceScope<? super Job>, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         private Object L$0;
         Object L$1;
         Object L$2;
         int label;
         final JobSupport this$0;

         {
            this.this$0 = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.this$0, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(SequenceScope<? super Job> var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            LockFreeLinkedListNode var3;
            <undefinedtype> var4;
            LockFreeLinkedListHead var5;
            SequenceScope var6;
            SequenceScope var7;
            LockFreeLinkedListHead var9;
            LockFreeLinkedListNode var12;
            if (var2 != 0) {
               if (var2 == 1) {
                  ResultKt.throwOnFailure(var1);
                  return Unit.INSTANCE;
               }

               if (var2 != 2) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var3 = (LockFreeLinkedListNode)this.L$2;
               var5 = (LockFreeLinkedListHead)this.L$1;
               var7 = (SequenceScope)this.L$0;
               ResultKt.throwOnFailure(var1);
               var12 = var3.getNextNode();
               var9 = var5;
               var6 = var7;
               var4 = this;
            } else {
               ResultKt.throwOnFailure(var1);
               var6 = (SequenceScope)this.L$0;
               var1 = this.this$0.getState$kotlinx_coroutines_core();
               if (var1 instanceof ChildHandleNode) {
                  ChildJob var15 = ((ChildHandleNode)var1).childJob;
                  Continuation var14 = (Continuation)this;
                  this.label = 1;
                  if (var6.yield(var15, var14) == var10) {
                     return var10;
                  }

                  return Unit.INSTANCE;
               }

               if (!(var1 instanceof Incomplete)) {
                  return Unit.INSTANCE;
               }

               NodeList var13 = ((Incomplete)var1).getList();
               if (var13 == null) {
                  return Unit.INSTANCE;
               }

               var9 = (LockFreeLinkedListHead)var13;
               var12 = (LockFreeLinkedListNode)var9.getNext();
               var4 = this;
            }

            while(!Intrinsics.areEqual(var12, var9)) {
               var3 = var12;
               var5 = var9;
               var7 = var6;
               <undefinedtype> var8 = var4;
               if (var12 instanceof ChildHandleNode) {
                  ChildJob var11 = ((ChildHandleNode)var12).childJob;
                  var4.L$0 = var6;
                  var4.L$1 = var9;
                  var4.L$2 = var12;
                  var4.label = 2;
                  var3 = var12;
                  var5 = var9;
                  var7 = var6;
                  var8 = var4;
                  if (var6.yield(var11, var4) == var10) {
                     return var10;
                  }
               }

               var12 = var3.getNextNode();
               var9 = var5;
               var6 = var7;
               var4 = var8;
            }

            return Unit.INSTANCE;
         }
      }));
   }

   public final Object getCompletedInternal$kotlinx_coroutines_core() {
      Object var1 = this.getState$kotlinx_coroutines_core();
      if (var1 instanceof Incomplete ^ true) {
         if (!(var1 instanceof CompletedExceptionally)) {
            return JobSupportKt.unboxState(var1);
         } else {
            throw ((CompletedExceptionally)var1).cause;
         }
      } else {
         throw new IllegalStateException("This job has not completed yet".toString());
      }
   }

   protected final Throwable getCompletionCause() {
      Object var1 = this.getState$kotlinx_coroutines_core();
      Throwable var2;
      if (var1 instanceof Finishing) {
         var2 = ((Finishing)var1).getRootCause();
         if (var2 == null) {
            throw new IllegalStateException(Intrinsics.stringPlus("Job is still new or active: ", this).toString());
         }
      } else {
         if (var1 instanceof Incomplete) {
            throw new IllegalStateException(Intrinsics.stringPlus("Job is still new or active: ", this).toString());
         }

         if (var1 instanceof CompletedExceptionally) {
            var2 = ((CompletedExceptionally)var1).cause;
         } else {
            var2 = null;
         }
      }

      return var2;
   }

   protected final boolean getCompletionCauseHandled() {
      Object var2 = this.getState$kotlinx_coroutines_core();
      boolean var1;
      if (var2 instanceof CompletedExceptionally && ((CompletedExceptionally)var2).getHandled()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final Throwable getCompletionExceptionOrNull() {
      Object var1 = this.getState$kotlinx_coroutines_core();
      if (var1 instanceof Incomplete ^ true) {
         return this.getExceptionOrNull(var1);
      } else {
         throw new IllegalStateException("This job has not completed yet".toString());
      }
   }

   public boolean getHandlesException$kotlinx_coroutines_core() {
      return true;
   }

   public final CoroutineContext.Key<?> getKey() {
      return (CoroutineContext.Key)Job.Key;
   }

   public boolean getOnCancelComplete$kotlinx_coroutines_core() {
      return false;
   }

   public final SelectClause0 getOnJoin() {
      return (SelectClause0)this;
   }

   public final ChildHandle getParentHandle$kotlinx_coroutines_core() {
      return (ChildHandle)this._parentHandle;
   }

   public final Object getState$kotlinx_coroutines_core() {
      while(true) {
         Object var1 = this._state;
         if (!(var1 instanceof OpDescriptor)) {
            return var1;
         }

         ((OpDescriptor)var1).perform(this);
      }
   }

   protected boolean handleJobException(Throwable var1) {
      return false;
   }

   public void handleOnCompletionException$kotlinx_coroutines_core(Throwable var1) {
      throw var1;
   }

   protected final void initParentJob(Job var1) {
      if (DebugKt.getASSERTIONS_ENABLED()) {
         boolean var2;
         if (this.getParentHandle$kotlinx_coroutines_core() == null) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (!var2) {
            throw new AssertionError();
         }
      }

      if (var1 == null) {
         this.setParentHandle$kotlinx_coroutines_core((ChildHandle)NonDisposableHandle.INSTANCE);
      } else {
         var1.start();
         ChildHandle var3 = var1.attachChild((ChildJob)this);
         this.setParentHandle$kotlinx_coroutines_core(var3);
         if (this.isCompleted()) {
            var3.dispose();
            this.setParentHandle$kotlinx_coroutines_core((ChildHandle)NonDisposableHandle.INSTANCE);
         }

      }
   }

   public final DisposableHandle invokeOnCompletion(Function1<? super Throwable, Unit> var1) {
      return this.invokeOnCompletion(false, true, var1);
   }

   public final DisposableHandle invokeOnCompletion(boolean var1, boolean var2, Function1<? super Throwable, Unit> var3) {
      JobNode var8 = this.makeNode(var3, var1);

      while(true) {
         while(true) {
            while(true) {
               Object var10 = this.getState$kotlinx_coroutines_core();
               if (!(var10 instanceof Empty)) {
                  boolean var4 = var10 instanceof Incomplete;
                  NonDisposableHandle var6 = null;
                  Object var9 = null;
                  if (!var4) {
                     if (var2) {
                        CompletedExceptionally var58;
                        if (var10 instanceof CompletedExceptionally) {
                           var58 = (CompletedExceptionally)var10;
                        } else {
                           var58 = null;
                        }

                        Throwable var59;
                        if (var58 == null) {
                           var59 = var6;
                        } else {
                           var59 = var58.cause;
                        }

                        var3.invoke(var59);
                     }

                     return (DisposableHandle)NonDisposableHandle.INSTANCE;
                  }

                  NodeList var11 = ((Incomplete)var10).getList();
                  if (var11 != null) {
                     var6 = NonDisposableHandle.INSTANCE;
                     Throwable var7 = (Throwable)var9;
                     Object var56 = var6;
                     if (var1) {
                        var7 = (Throwable)var9;
                        var56 = var6;
                        if (var10 instanceof Finishing) {
                           label848: {
                              synchronized(var10){}

                              Throwable var10000;
                              label844: {
                                 boolean var10001;
                                 try {
                                    var7 = ((Finishing)var10).getRootCause();
                                 } catch (Throwable var53) {
                                    var10000 = var53;
                                    var10001 = false;
                                    break label844;
                                 }

                                 label845: {
                                    if (var7 != null) {
                                       var56 = var6;

                                       try {
                                          if (!(var3 instanceof ChildHandleNode)) {
                                             break label845;
                                          }
                                       } catch (Throwable var52) {
                                          var10000 = var52;
                                          var10001 = false;
                                          break label844;
                                       }

                                       var56 = var6;

                                       try {
                                          if (((Finishing)var10).isCompleting()) {
                                             break label845;
                                          }
                                       } catch (Throwable var51) {
                                          var10000 = var51;
                                          var10001 = false;
                                          break label844;
                                       }
                                    }

                                    try {
                                       var4 = this.addLastAtomic(var10, var11, var8);
                                    } catch (Throwable var50) {
                                       var10000 = var50;
                                       var10001 = false;
                                       break label844;
                                    }

                                    if (!var4) {
                                       continue;
                                    }

                                    if (var7 == null) {
                                       try {
                                          DisposableHandle var54 = (DisposableHandle)var8;
                                          return var54;
                                       } catch (Throwable var48) {
                                          var10000 = var48;
                                          var10001 = false;
                                          break label844;
                                       }
                                    }

                                    var56 = var8;
                                 }

                                 label809:
                                 try {
                                    Unit var57 = Unit.INSTANCE;
                                    break label848;
                                 } catch (Throwable var49) {
                                    var10000 = var49;
                                    var10001 = false;
                                    break label809;
                                 }
                              }

                              Throwable var55 = var10000;
                              throw var55;
                           }
                        }
                     }

                     if (var7 != null) {
                        if (var2) {
                           var3.invoke(var7);
                        }

                        return (DisposableHandle)var56;
                     }

                     if (this.addLastAtomic(var10, var11, var8)) {
                        return (DisposableHandle)var8;
                     }
                  } else {
                     Objects.requireNonNull(var10, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                     this.promoteSingleToNodeList((JobNode)var10);
                  }
               } else {
                  Empty var5 = (Empty)var10;
                  if (var5.isActive()) {
                     if (ExternalSyntheticBackportWithForwarding0.m(_state$FU, this, var10, var8)) {
                        return (DisposableHandle)var8;
                     }
                  } else {
                     this.promoteEmptyToNodeList(var5);
                  }
               }
            }
         }
      }
   }

   public boolean isActive() {
      Object var2 = this.getState$kotlinx_coroutines_core();
      boolean var1;
      if (var2 instanceof Incomplete && ((Incomplete)var2).isActive()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final boolean isCancelled() {
      Object var2 = this.getState$kotlinx_coroutines_core();
      boolean var1;
      if (var2 instanceof CompletedExceptionally || var2 instanceof Finishing && ((Finishing)var2).isCancelling()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final boolean isCompleted() {
      return this.getState$kotlinx_coroutines_core() instanceof Incomplete ^ true;
   }

   public final boolean isCompletedExceptionally() {
      return this.getState$kotlinx_coroutines_core() instanceof CompletedExceptionally;
   }

   protected boolean isScopedCoroutine() {
      return false;
   }

   public final Object join(Continuation<? super Unit> var1) {
      if (!this.joinInternal()) {
         JobKt.ensureActive(var1.getContext());
         return Unit.INSTANCE;
      } else {
         Object var2 = this.joinSuspend(var1);
         return var2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var2 : Unit.INSTANCE;
      }
   }

   public final boolean makeCompleting$kotlinx_coroutines_core(Object var1) {
      Object var2;
      do {
         var2 = this.tryMakeCompleting(this.getState$kotlinx_coroutines_core(), var1);
         if (var2 == JobSupportKt.access$getCOMPLETING_ALREADY$p()) {
            return false;
         }

         if (var2 == JobSupportKt.COMPLETING_WAITING_CHILDREN) {
            return true;
         }
      } while(var2 == JobSupportKt.access$getCOMPLETING_RETRY$p());

      this.afterCompletion(var2);
      return true;
   }

   public final Object makeCompletingOnce$kotlinx_coroutines_core(Object var1) {
      while(true) {
         Object var2 = this.tryMakeCompleting(this.getState$kotlinx_coroutines_core(), var1);
         if (var2 != JobSupportKt.access$getCOMPLETING_ALREADY$p()) {
            if (var2 == JobSupportKt.access$getCOMPLETING_RETRY$p()) {
               continue;
            }

            return var2;
         }

         StringBuilder var3 = new StringBuilder();
         var3.append("Job ");
         var3.append(this);
         var3.append(" is already complete or completing, but is being completed with ");
         var3.append(var1);
         throw new IllegalStateException(var3.toString(), this.getExceptionOrNull(var1));
      }
   }

   public CoroutineContext minusKey(CoroutineContext.Key<?> var1) {
      return Job.DefaultImpls.minusKey((Job)this, var1);
   }

   public String nameString$kotlinx_coroutines_core() {
      return DebugStringsKt.getClassSimpleName(this);
   }

   protected void onCancelling(Throwable var1) {
   }

   protected void onCompletionInternal(Object var1) {
   }

   protected void onStart() {
   }

   public final void parentCancelled(ParentJob var1) {
      this.cancelImpl$kotlinx_coroutines_core(var1);
   }

   public CoroutineContext plus(CoroutineContext var1) {
      return Job.DefaultImpls.plus((Job)this, var1);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`."
   )
   public Job plus(Job var1) {
      return Job.DefaultImpls.plus((Job)this, var1);
   }

   public final <R> void registerSelectClause0(SelectInstance<? super R> var1, Function1<? super Continuation<? super R>, ? extends Object> var2) {
      Object var3;
      do {
         var3 = this.getState$kotlinx_coroutines_core();
         if (var1.isSelected()) {
            return;
         }

         if (!(var3 instanceof Incomplete)) {
            if (var1.trySelect()) {
               UndispatchedKt.startCoroutineUnintercepted(var2, var1.getCompletion());
            }

            return;
         }
      } while(this.startInternal(var3) != 0);

      var1.disposeOnSelect(this.invokeOnCompletion((Function1)((CompletionHandlerBase)(new SelectJoinOnCompletion(var1, var2)))));
   }

   public final <T, R> void registerSelectClause1Internal$kotlinx_coroutines_core(SelectInstance<? super R> var1, Function2<? super T, ? super Continuation<? super R>, ? extends Object> var2) {
      Object var3;
      do {
         var3 = this.getState$kotlinx_coroutines_core();
         if (var1.isSelected()) {
            return;
         }

         if (!(var3 instanceof Incomplete)) {
            if (var1.trySelect()) {
               if (var3 instanceof CompletedExceptionally) {
                  var1.resumeSelectWithException(((CompletedExceptionally)var3).cause);
               } else {
                  UndispatchedKt.startCoroutineUnintercepted(var2, JobSupportKt.unboxState(var3), var1.getCompletion());
               }
            }

            return;
         }
      } while(this.startInternal(var3) != 0);

      var1.disposeOnSelect(this.invokeOnCompletion((Function1)((CompletionHandlerBase)(new SelectAwaitOnCompletion(var1, var2)))));
   }

   public final void removeNode$kotlinx_coroutines_core(JobNode var1) {
      while(true) {
         Object var2 = this.getState$kotlinx_coroutines_core();
         if (var2 instanceof JobNode) {
            if (var2 != var1) {
               return;
            }

            if (!ExternalSyntheticBackportWithForwarding0.m(_state$FU, this, var2, JobSupportKt.access$getEMPTY_ACTIVE$p())) {
               continue;
            }

            return;
         }

         if (var2 instanceof Incomplete && ((Incomplete)var2).getList() != null) {
            var1.remove();
         }

         return;
      }
   }

   public final <T, R> void selectAwaitCompletion$kotlinx_coroutines_core(SelectInstance<? super R> var1, Function2<? super T, ? super Continuation<? super R>, ? extends Object> var2) {
      Object var3 = this.getState$kotlinx_coroutines_core();
      if (var3 instanceof CompletedExceptionally) {
         var1.resumeSelectWithException(((CompletedExceptionally)var3).cause);
      } else {
         CancellableKt.startCoroutineCancellable$default(var2, JobSupportKt.unboxState(var3), var1.getCompletion(), (Function1)null, 4, (Object)null);
      }

   }

   public final void setParentHandle$kotlinx_coroutines_core(ChildHandle var1) {
      this._parentHandle = var1;
   }

   public final boolean start() {
      while(true) {
         int var1 = this.startInternal(this.getState$kotlinx_coroutines_core());
         if (var1 != 0) {
            if (var1 != 1) {
               continue;
            }

            return true;
         }

         return false;
      }
   }

   protected final CancellationException toCancellationException(Throwable var1, String var2) {
      CancellationException var3;
      if (var1 instanceof CancellationException) {
         var3 = (CancellationException)var1;
      } else {
         var3 = null;
      }

      CancellationException var4 = var3;
      if (var3 == null) {
         String var5 = var2;
         if (var2 == null) {
            var5 = access$cancellationExceptionMessage(this);
         }

         var4 = (CancellationException)(new JobCancellationException(var5, var1, (Job)this));
      }

      return var4;
   }

   public final String toDebugString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.nameString$kotlinx_coroutines_core());
      var1.append('{');
      var1.append(this.stateString(this.getState$kotlinx_coroutines_core()));
      var1.append('}');
      return var1.toString();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.toDebugString());
      var1.append('@');
      var1.append(DebugStringsKt.getHexAddress(this));
      return var1.toString();
   }

   @Metadata(
      d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"},
      d2 = {"Lkotlinx/coroutines/JobSupport$AwaitContinuation;", "T", "Lkotlinx/coroutines/CancellableContinuationImpl;", "delegate", "Lkotlin/coroutines/Continuation;", "job", "Lkotlinx/coroutines/JobSupport;", "(Lkotlin/coroutines/Continuation;Lkotlinx/coroutines/JobSupport;)V", "getContinuationCancellationCause", "", "parent", "Lkotlinx/coroutines/Job;", "nameString", "", "kotlinx-coroutines-core"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private static final class AwaitContinuation<T> extends CancellableContinuationImpl<T> {
      private final JobSupport job;

      public AwaitContinuation(Continuation<? super T> var1, JobSupport var2) {
         super(var1, 1);
         this.job = var2;
      }

      public Throwable getContinuationCancellationCause(Job var1) {
         Object var3 = this.job.getState$kotlinx_coroutines_core();
         if (var3 instanceof Finishing) {
            Throwable var2 = ((Finishing)var3).getRootCause();
            if (var2 != null) {
               return var2;
            }
         }

         return var3 instanceof CompletedExceptionally ? ((CompletedExceptionally)var3).cause : (Throwable)var1.getCancellationException();
      }

      protected String nameString() {
         return "AwaitContinuation";
      }
   }

   @Metadata(
      d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"},
      d2 = {"Lkotlinx/coroutines/JobSupport$ChildCompletion;", "Lkotlinx/coroutines/JobNode;", "parent", "Lkotlinx/coroutines/JobSupport;", "state", "Lkotlinx/coroutines/JobSupport$Finishing;", "child", "Lkotlinx/coroutines/ChildHandleNode;", "proposedUpdate", "", "(Lkotlinx/coroutines/JobSupport;Lkotlinx/coroutines/JobSupport$Finishing;Lkotlinx/coroutines/ChildHandleNode;Ljava/lang/Object;)V", "invoke", "", "cause", "", "kotlinx-coroutines-core"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private static final class ChildCompletion extends JobNode {
      private final ChildHandleNode child;
      private final JobSupport parent;
      private final Object proposedUpdate;
      private final Finishing state;

      public ChildCompletion(JobSupport var1, Finishing var2, ChildHandleNode var3, Object var4) {
         this.parent = var1;
         this.state = var2;
         this.child = var3;
         this.proposedUpdate = var4;
      }

      public void invoke(Throwable var1) {
         this.parent.continueCompleting(this.state, this.child, this.proposedUpdate);
      }
   }

   @Metadata(
      d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b\u0002\u0018\u00002\u00060\u0018j\u0002`,2\u00020-B!\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00050\rj\b\u0012\u0004\u0012\u00020\u0005`\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R(\u0010\u001e\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00188B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0011\u0010!\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b!\u0010 R$\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010 \"\u0004\b\"\u0010#R\u0011\u0010$\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b$\u0010 R\u001a\u0010\u0002\u001a\u00020\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0002\u0010%\u001a\u0004\b&\u0010'R(\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010\f¨\u0006+"},
      d2 = {"Lkotlinx/coroutines/JobSupport$Finishing;", "Lkotlinx/coroutines/NodeList;", "list", "", "isCompleting", "", "rootCause", "<init>", "(Lkotlinx/coroutines/NodeList;ZLjava/lang/Throwable;)V", "exception", "", "addExceptionLocked", "(Ljava/lang/Throwable;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "allocateList", "()Ljava/util/ArrayList;", "proposedException", "", "sealLocked", "(Ljava/lang/Throwable;)Ljava/util/List;", "", "toString", "()Ljava/lang/String;", "", "value", "getExceptionsHolder", "()Ljava/lang/Object;", "setExceptionsHolder", "(Ljava/lang/Object;)V", "exceptionsHolder", "isActive", "()Z", "isCancelling", "setCompleting", "(Z)V", "isSealed", "Lkotlinx/coroutines/NodeList;", "getList", "()Lkotlinx/coroutines/NodeList;", "getRootCause", "()Ljava/lang/Throwable;", "setRootCause", "kotlinx-coroutines-core", "Lkotlinx/coroutines/internal/SynchronizedObject;", "Lkotlinx/coroutines/Incomplete;"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private static final class Finishing implements Incomplete {
      private volatile Object _exceptionsHolder;
      private volatile int _isCompleting;
      private volatile Object _rootCause;
      private final NodeList list;

      public Finishing(NodeList var1, boolean var2, Throwable var3) {
         this.list = var1;
         this._isCompleting = var2;
         this._rootCause = var3;
         this._exceptionsHolder = null;
      }

      private final ArrayList<Throwable> allocateList() {
         return new ArrayList(4);
      }

      private final Object getExceptionsHolder() {
         return this._exceptionsHolder;
      }

      private final void setExceptionsHolder(Object var1) {
         this._exceptionsHolder = var1;
      }

      public final void addExceptionLocked(Throwable var1) {
         Throwable var2 = this.getRootCause();
         if (var2 == null) {
            this.setRootCause(var1);
         } else if (var1 != var2) {
            Object var4 = this.getExceptionsHolder();
            if (var4 == null) {
               this.setExceptionsHolder(var1);
            } else if (var4 instanceof Throwable) {
               if (var1 == var4) {
                  return;
               }

               ArrayList var3 = this.allocateList();
               var3.add(var4);
               var3.add(var1);
               this.setExceptionsHolder(var3);
            } else {
               if (!(var4 instanceof ArrayList)) {
                  throw new IllegalStateException(Intrinsics.stringPlus("State is ", var4).toString());
               }

               ((ArrayList)var4).add(var1);
            }

         }
      }

      public NodeList getList() {
         return this.list;
      }

      public final Throwable getRootCause() {
         return (Throwable)this._rootCause;
      }

      public boolean isActive() {
         boolean var1;
         if (this.getRootCause() == null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public final boolean isCancelling() {
         boolean var1;
         if (this.getRootCause() != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public final boolean isCompleting() {
         return (boolean)this._isCompleting;
      }

      public final boolean isSealed() {
         boolean var1;
         if (this.getExceptionsHolder() == JobSupportKt.access$getSEALED$p()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public final List<Throwable> sealLocked(Throwable var1) {
         Object var3 = this.getExceptionsHolder();
         ArrayList var2;
         if (var3 == null) {
            var2 = this.allocateList();
         } else if (var3 instanceof Throwable) {
            var2 = this.allocateList();
            var2.add(var3);
         } else {
            if (!(var3 instanceof ArrayList)) {
               throw new IllegalStateException(Intrinsics.stringPlus("State is ", var3).toString());
            }

            var2 = (ArrayList)var3;
         }

         Throwable var4 = this.getRootCause();
         if (var4 != null) {
            var2.add(0, var4);
         }

         if (var1 != null && !Intrinsics.areEqual(var1, var4)) {
            var2.add(var1);
         }

         this.setExceptionsHolder(JobSupportKt.access$getSEALED$p());
         return (List)var2;
      }

      public final void setCompleting(boolean var1) {
         this._isCompleting = var1;
      }

      public final void setRootCause(Throwable var1) {
         this._rootCause = var1;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Finishing[cancelling=");
         var1.append(this.isCancelling());
         var1.append(", completing=");
         var1.append(this.isCompleting());
         var1.append(", rootCause=");
         var1.append(this.getRootCause());
         var1.append(", exceptions=");
         var1.append(this.getExceptionsHolder());
         var1.append(", list=");
         var1.append(this.getList());
         var1.append(']');
         return var1.toString();
      }
   }
}
