package kotlinx.coroutines.channels;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

// $FF: synthetic class
@Metadata(
   d1 = {"\u0000 \u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aJ\u0010\u0000\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\u00060\u0001j\u0002`\u00072\u001a\u0010\b\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\n0\t\"\u0006\u0012\u0002\b\u00030\nH\u0001¢\u0006\u0002\u0010\u000b\u001a!\u0010\f\u001a\u00020\r\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\nH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u000f\u001a1\u0010\u0010\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\u00060\u0001j\u0002`\u0007*\u0006\u0012\u0002\b\u00030\nH\u0001\u001a!\u0010\u0011\u001a\u00020\u0012\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\nH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u000f\u001a\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u000e0\n\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\nH\u0007\u001aZ\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u000e0\n\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u0015*\b\u0012\u0004\u0012\u0002H\u000e0\n2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\"\u0010\u0018\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00150\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0019H\u0001ø\u0001\u0000¢\u0006\u0002\u0010\u001c\u001a0\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u000e0\n\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\n2\u0006\u0010\u001e\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u0007\u001aT\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H\u000e0\n\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\n2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\"\u0010 \u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0019H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u001c\u001a)\u0010!\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\n2\u0006\u0010\"\u001a\u00020\u0012H\u0087@ø\u0001\u0000¢\u0006\u0002\u0010#\u001a+\u0010$\u001a\u0004\u0018\u0001H\u000e\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\n2\u0006\u0010\"\u001a\u00020\u0012H\u0087@ø\u0001\u0000¢\u0006\u0002\u0010#\u001aT\u0010%\u001a\b\u0012\u0004\u0012\u0002H\u000e0\n\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\n2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\"\u0010 \u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0019H\u0001ø\u0001\u0000¢\u0006\u0002\u0010\u001c\u001ai\u0010&\u001a\b\u0012\u0004\u0012\u0002H\u000e0\n\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\n2\b\b\u0002\u0010\u0016\u001a\u00020\u001727\u0010 \u001a3\b\u0001\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\"\u0012\u0004\u0012\u0002H\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b0'H\u0007ø\u0001\u0000¢\u0006\u0002\u0010(\u001aT\u0010)\u001a\b\u0012\u0004\u0012\u0002H\u000e0\n\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\n2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\"\u0010 \u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0019H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u001c\u001a$\u0010*\u001a\b\u0012\u0004\u0012\u0002H\u000e0\n\"\b\b\u0000\u0010\u000e*\u00020\u001b*\n\u0012\u0006\u0012\u0004\u0018\u0001H\u000e0\nH\u0001\u001aA\u0010+\u001a\u0002H,\"\b\b\u0000\u0010\u000e*\u00020\u001b\"\u0010\b\u0001\u0010,*\n\u0012\u0006\b\u0000\u0012\u0002H\u000e0-*\n\u0012\u0006\u0012\u0004\u0018\u0001H\u000e0\n2\u0006\u0010.\u001a\u0002H,H\u0087@ø\u0001\u0000¢\u0006\u0002\u0010/\u001a?\u0010+\u001a\u0002H,\"\b\b\u0000\u0010\u000e*\u00020\u001b\"\u000e\b\u0001\u0010,*\b\u0012\u0004\u0012\u0002H\u000e00*\n\u0012\u0006\u0012\u0004\u0018\u0001H\u000e0\n2\u0006\u0010.\u001a\u0002H,H\u0087@ø\u0001\u0000¢\u0006\u0002\u00101\u001a!\u00102\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\nH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u000f\u001a#\u00103\u001a\u0004\u0018\u0001H\u000e\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\nH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u000f\u001a`\u00104\u001a\b\u0012\u0004\u0012\u0002H50\n\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u00105*\b\u0012\u0004\u0012\u0002H\u000e0\n2\b\b\u0002\u0010\u0016\u001a\u00020\u00172(\u00106\u001a$\b\u0001\u0012\u0004\u0012\u0002H\u000e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H50\n0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0019H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u001c\u001a)\u00107\u001a\u00020\u0012\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\n2\u0006\u00108\u001a\u0002H\u000eH\u0087@ø\u0001\u0000¢\u0006\u0002\u00109\u001a!\u0010:\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\nH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u000f\u001a)\u0010;\u001a\u00020\u0012\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\n2\u0006\u00108\u001a\u0002H\u000eH\u0087@ø\u0001\u0000¢\u0006\u0002\u00109\u001a#\u0010<\u001a\u0004\u0018\u0001H\u000e\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\nH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u000f\u001aZ\u0010=\u001a\b\u0012\u0004\u0012\u0002H50\n\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u00105*\b\u0012\u0004\u0012\u0002H\u000e0\n2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\"\u00106\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H50\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0019H\u0001ø\u0001\u0000¢\u0006\u0002\u0010\u001c\u001ao\u0010>\u001a\b\u0012\u0004\u0012\u0002H50\n\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u00105*\b\u0012\u0004\u0012\u0002H\u000e0\n2\b\b\u0002\u0010\u0016\u001a\u00020\u001727\u00106\u001a3\b\u0001\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\"\u0012\u0004\u0012\u0002H\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H50\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b0'H\u0001ø\u0001\u0000¢\u0006\u0002\u0010(\u001au\u0010?\u001a\b\u0012\u0004\u0012\u0002H50\n\"\u0004\b\u0000\u0010\u000e\"\b\b\u0001\u00105*\u00020\u001b*\b\u0012\u0004\u0012\u0002H\u000e0\n2\b\b\u0002\u0010\u0016\u001a\u00020\u001729\u00106\u001a5\b\u0001\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\"\u0012\u0004\u0012\u0002H\u000e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H50\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b0'H\u0007ø\u0001\u0000¢\u0006\u0002\u0010(\u001a`\u0010@\u001a\b\u0012\u0004\u0012\u0002H50\n\"\u0004\b\u0000\u0010\u000e\"\b\b\u0001\u00105*\u00020\u001b*\b\u0012\u0004\u0012\u0002H\u000e0\n2\b\b\u0002\u0010\u0016\u001a\u00020\u00172$\u00106\u001a \b\u0001\u0012\u0004\u0012\u0002H\u000e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H50\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0019H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u001c\u001a?\u0010A\u001a\u0004\u0018\u0001H\u000e\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\n2\u001a\u0010B\u001a\u0016\u0012\u0006\b\u0000\u0012\u0002H\u000e0Cj\n\u0012\u0006\b\u0000\u0012\u0002H\u000e`DH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010E\u001a?\u0010F\u001a\u0004\u0018\u0001H\u000e\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\n2\u001a\u0010B\u001a\u0016\u0012\u0006\b\u0000\u0012\u0002H\u000e0Cj\n\u0012\u0006\b\u0000\u0012\u0002H\u000e`DH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010E\u001a!\u0010G\u001a\u00020\r\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\nH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u000f\u001a$\u0010H\u001a\b\u0012\u0004\u0012\u0002H\u000e0\n\"\b\b\u0000\u0010\u000e*\u00020\u001b*\n\u0012\u0006\u0012\u0004\u0018\u0001H\u000e0\nH\u0007\u001a!\u0010I\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\nH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u000f\u001a#\u0010J\u001a\u0004\u0018\u0001H\u000e\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\nH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u000f\u001a0\u0010K\u001a\b\u0012\u0004\u0012\u0002H\u000e0\n\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\n2\u0006\u0010\u001e\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u0007\u001aT\u0010L\u001a\b\u0012\u0004\u0012\u0002H\u000e0\n\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\n2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\"\u0010 \u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0019H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u001c\u001a9\u0010M\u001a\u0002H,\"\u0004\b\u0000\u0010\u000e\"\u000e\b\u0001\u0010,*\b\u0012\u0004\u0012\u0002H\u000e00*\b\u0012\u0004\u0012\u0002H\u000e0\n2\u0006\u0010.\u001a\u0002H,H\u0081@ø\u0001\u0000¢\u0006\u0002\u00101\u001a;\u0010N\u001a\u0002H,\"\u0004\b\u0000\u0010\u000e\"\u0010\b\u0001\u0010,*\n\u0012\u0006\b\u0000\u0012\u0002H\u000e0-*\b\u0012\u0004\u0012\u0002H\u000e0\n2\u0006\u0010.\u001a\u0002H,H\u0081@ø\u0001\u0000¢\u0006\u0002\u0010/\u001a?\u0010O\u001a\u000e\u0012\u0004\u0012\u0002H\u0015\u0012\u0004\u0012\u0002HQ0P\"\u0004\b\u0000\u0010\u0015\"\u0004\b\u0001\u0010Q*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0015\u0012\u0004\u0012\u0002HQ0R0\nH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u000f\u001aU\u0010O\u001a\u0002HS\"\u0004\b\u0000\u0010\u0015\"\u0004\b\u0001\u0010Q\"\u0018\b\u0002\u0010S*\u0012\u0012\u0006\b\u0000\u0012\u0002H\u0015\u0012\u0006\b\u0000\u0012\u0002HQ0T*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0015\u0012\u0004\u0012\u0002HQ0R0\n2\u0006\u0010.\u001a\u0002HSH\u0081@ø\u0001\u0000¢\u0006\u0002\u0010U\u001a'\u0010V\u001a\b\u0012\u0004\u0012\u0002H\u000e0W\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\nH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u000f\u001a'\u0010X\u001a\b\u0012\u0004\u0012\u0002H\u000e0Y\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\nH\u0081@ø\u0001\u0000¢\u0006\u0002\u0010\u000f\u001a'\u0010Z\u001a\b\u0012\u0004\u0012\u0002H\u000e0[\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\nH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u000f\u001a.\u0010\\\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000e0]0\n\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\n2\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u0007\u001a?\u0010^\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u000e\u0012\u0004\u0012\u0002H50R0\n\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u00105*\b\u0012\u0004\u0012\u0002H\u000e0\n2\f\u0010_\u001a\b\u0012\u0004\u0012\u0002H50\nH\u0087\u0004\u001az\u0010^\u001a\b\u0012\u0004\u0012\u0002HQ0\n\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u00105\"\u0004\b\u0002\u0010Q*\b\u0012\u0004\u0012\u0002H\u000e0\n2\f\u0010_\u001a\b\u0012\u0004\u0012\u0002H50\n2\b\b\u0002\u0010\u0016\u001a\u00020\u001726\u00106\u001a2\u0012\u0013\u0012\u0011H\u000e¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(`\u0012\u0013\u0012\u0011H5¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(a\u0012\u0004\u0012\u0002HQ0\u0019H\u0001\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006b"},
   d2 = {"consumesAll", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "cause", "", "Lkotlinx/coroutines/CompletionHandler;", "channels", "", "Lkotlinx/coroutines/channels/ReceiveChannel;", "([Lkotlinx/coroutines/channels/ReceiveChannel;)Lkotlin/jvm/functions/Function1;", "any", "", "E", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "consumes", "count", "", "distinct", "distinctBy", "K", "context", "Lkotlin/coroutines/CoroutineContext;", "selector", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/channels/ReceiveChannel;", "drop", "n", "dropWhile", "predicate", "elementAt", "index", "(Lkotlinx/coroutines/channels/ReceiveChannel;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "elementAtOrNull", "filter", "filterIndexed", "Lkotlin/Function3;", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/channels/ReceiveChannel;", "filterNot", "filterNotNull", "filterNotNullTo", "C", "", "destination", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/util/Collection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/SendChannel;", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlinx/coroutines/channels/SendChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "first", "firstOrNull", "flatMap", "R", "transform", "indexOf", "element", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "last", "lastIndexOf", "lastOrNull", "map", "mapIndexed", "mapIndexedNotNull", "mapNotNull", "maxWith", "comparator", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/util/Comparator;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "minWith", "none", "requireNoNulls", "single", "singleOrNull", "take", "takeWhile", "toChannel", "toCollection", "toMap", "", "V", "Lkotlin/Pair;", "M", "", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toMutableList", "", "toMutableSet", "", "toSet", "", "withIndex", "Lkotlin/collections/IndexedValue;", "zip", "other", "a", "b", "kotlinx-coroutines-core"},
   k = 5,
   mv = {1, 6, 0},
   xi = 48,
   xs = "kotlinx/coroutines/channels/ChannelsKt"
)
final class ChannelsKt__DeprecatedKt {
   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object any(ReceiveChannel var0, Continuation var1) {
      Object var3;
      label469: {
         if (var1 instanceof <undefinedtype>) {
            var3 = (<undefinedtype>)var1;
            if ((((<undefinedtype>)var3).label & Integer.MIN_VALUE) != 0) {
               ((<undefinedtype>)var3).label += Integer.MIN_VALUE;
               break label469;
            }
         }

         var3 = new ContinuationImpl(var1) {
            Object L$0;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return ChannelsKt.any((ReceiveChannel)null, (Continuation)this);
            }
         };
      }

      Object var50;
      label472: {
         Object var4 = ((<undefinedtype>)var3).result;
         Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         int var2 = ((<undefinedtype>)var3).label;
         Throwable var10000;
         ReceiveChannel var49;
         boolean var10001;
         if (var2 != 0) {
            label473: {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var0 = (ReceiveChannel)((<undefinedtype>)var3).L$0;
               var49 = var0;

               try {
                  ResultKt.throwOnFailure(var4);
               } catch (Throwable var43) {
                  var10000 = var43;
                  var10001 = false;
                  break label473;
               }

               var50 = var4;
               break label472;
            }
         } else {
            label474: {
               ResultKt.throwOnFailure(var4);
               var49 = var0;

               ChannelIterator var51;
               try {
                  var51 = var0.iterator();
               } catch (Throwable var47) {
                  var10000 = var47;
                  var10001 = false;
                  break label474;
               }

               var49 = var0;

               try {
                  ((<undefinedtype>)var3).L$0 = var0;
               } catch (Throwable var46) {
                  var10000 = var46;
                  var10001 = false;
                  break label474;
               }

               var49 = var0;

               try {
                  ((<undefinedtype>)var3).label = 1;
               } catch (Throwable var45) {
                  var10000 = var45;
                  var10001 = false;
                  break label474;
               }

               var49 = var0;

               try {
                  var3 = var51.hasNext((Continuation)var3);
               } catch (Throwable var44) {
                  var10000 = var44;
                  var10001 = false;
                  break label474;
               }

               var50 = var3;
               if (var3 == var5) {
                  return var5;
               }
               break label472;
            }
         }

         Throwable var48 = var10000;

         try {
            throw var48;
         } finally {
            ChannelsKt.cancelConsumed(var49, var48);
         }
      }

      ChannelsKt.cancelConsumed(var0, (Throwable)null);
      return var50;
   }

   public static final Function1<Throwable, Unit> consumes(ReceiveChannel<?> var0) {
      return (Function1)(new Function1<Throwable, Unit>(var0) {
         final ReceiveChannel<?> $this_consumes;

         {
            this.$this_consumes = var1;
         }

         public final void invoke(Throwable var1) {
            ChannelsKt.cancelConsumed(this.$this_consumes, var1);
         }
      });
   }

   public static final Function1<Throwable, Unit> consumesAll(ReceiveChannel<?>... var0) {
      return (Function1)(new Function1<Throwable, Unit>(var0) {
         final ReceiveChannel<?>[] $channels;

         {
            this.$channels = var1;
         }

         public final void invoke(Throwable var1) {
            ReceiveChannel[] var6 = this.$channels;
            int var3 = var6.length;
            Throwable var4 = null;
            int var2 = 0;

            while(var2 < var3) {
               ReceiveChannel var5 = var6[var2];
               ++var2;

               try {
                  ChannelsKt.cancelConsumed(var5, var1);
               } catch (Throwable var8) {
                  if (var4 == null) {
                     var4 = var8;
                  } else {
                     ExceptionsKt.addSuppressed(var4, var8);
                  }
                  continue;
               }
            }

            if (var4 != null) {
               throw var4;
            }
         }
      });
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object count(ReceiveChannel var0, Continuation var1) {
      Object var108;
      label1035: {
         if (var1 instanceof <undefinedtype>) {
            <undefinedtype> var3 = (<undefinedtype>)var1;
            if ((var3.label & Integer.MIN_VALUE) != 0) {
               var3.label += Integer.MIN_VALUE;
               var108 = var3;
               break label1035;
            }
         }

         var108 = new ContinuationImpl(var1) {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return ChannelsKt.count((ReceiveChannel)null, (Continuation)this);
            }
         };
      }

      Throwable var107;
      ReceiveChannel var110;
      label1030: {
         Throwable var10000;
         label1038: {
            Ref.IntRef var4;
            boolean var10001;
            label1028: {
               Object var6 = ((<undefinedtype>)var108).result;
               Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var2 = ((<undefinedtype>)var108).label;
               ChannelIterator var5;
               ChannelIterator var111;
               if (var2 != 0) {
                  if (var2 != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var5 = (ChannelIterator)((<undefinedtype>)var108).L$2;
                  var0 = (ReceiveChannel)((<undefinedtype>)var108).L$1;
                  var4 = (Ref.IntRef)((<undefinedtype>)var108).L$0;
                  var110 = var0;

                  try {
                     ResultKt.throwOnFailure(var6);
                  } catch (Throwable var102) {
                     var10000 = var102;
                     var10001 = false;
                     break label1038;
                  }

                  var110 = var0;

                  try {
                     if (!(Boolean)var6) {
                        break label1028;
                     }
                  } catch (Throwable var103) {
                     var10000 = var103;
                     var10001 = false;
                     break label1038;
                  }

                  var110 = var0;

                  try {
                     var5.next();
                  } catch (Throwable var101) {
                     var10000 = var101;
                     var10001 = false;
                     break label1038;
                  }

                  var110 = var0;

                  try {
                     ++var4.element;
                  } catch (Throwable var100) {
                     var10000 = var100;
                     var10001 = false;
                     break label1038;
                  }

                  var111 = var5;
               } else {
                  ResultKt.throwOnFailure(var6);
                  var4 = new Ref.IntRef();

                  try {
                     var111 = var0.iterator();
                  } catch (Throwable var99) {
                     var110 = var0;
                     var107 = var99;
                     break label1030;
                  }
               }

               while(true) {
                  try {
                     ((<undefinedtype>)var108).L$0 = var4;
                     ((<undefinedtype>)var108).L$1 = var0;
                     ((<undefinedtype>)var108).L$2 = var111;
                     ((<undefinedtype>)var108).label = 1;
                     var6 = var111.hasNext((Continuation)var108);
                  } catch (Throwable var98) {
                     var110 = var0;
                     var107 = var98;
                     break label1030;
                  }

                  if (var6 == var7) {
                     return var7;
                  }

                  var5 = var111;
                  var110 = var0;

                  try {
                     if (!(Boolean)var6) {
                        break;
                     }
                  } catch (Throwable var104) {
                     var10000 = var104;
                     var10001 = false;
                     break label1038;
                  }

                  var110 = var0;

                  try {
                     var5.next();
                  } catch (Throwable var105) {
                     var10000 = var105;
                     var10001 = false;
                     break label1038;
                  }

                  var110 = var0;

                  try {
                     ++var4.element;
                  } catch (Throwable var106) {
                     var10000 = var106;
                     var10001 = false;
                     break label1038;
                  }

                  var111 = var111;
               }
            }

            var110 = var0;

            try {
               Unit var109 = Unit.INSTANCE;
            } catch (Throwable var97) {
               var10000 = var97;
               var10001 = false;
               break label1038;
            }

            ChannelsKt.cancelConsumed(var0, (Throwable)null);
            return Boxing.boxInt(var4.element);
         }

         var107 = var10000;
      }

      try {
         throw var107;
      } finally {
         ChannelsKt.cancelConsumed(var110, var107);
      }
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final ReceiveChannel distinct(ReceiveChannel var0) {
      return ChannelsKt.distinctBy$default(var0, (CoroutineContext)null, (Function2)(new Function2<E, Continuation<? super E>, Object>((Continuation)null) {
         Object L$0;
         int label;

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(E var1, Continuation<? super E> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
               ResultKt.throwOnFailure(var1);
               return this.L$0;
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }), 1, (Object)null);
   }

   public static final <E, K> ReceiveChannel<E> distinctBy(ReceiveChannel<? extends E> var0, CoroutineContext var1, Function2<? super E, ? super Continuation<? super K>, ? extends Object> var2) {
      return ProduceKt.produce$default((CoroutineScope)GlobalScope.INSTANCE, var1, 0, (CoroutineStart)null, ChannelsKt.consumes(var0), (Function2)(new Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object>(var0, var2, (Continuation)null) {
         final Function2<E, Continuation<? super K>, Object> $selector;
         final ReceiveChannel<E> $this_distinctBy;
         private Object L$0;
         Object L$1;
         Object L$2;
         Object L$3;
         int label;

         {
            this.$this_distinctBy = var1;
            this.$selector = var2;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$this_distinctBy, this.$selector, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(ProducerScope<? super E> var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            HashSet var4;
            ChannelIterator var5;
            <undefinedtype> var6;
            Object var8;
            ChannelIterator var9;
            ProducerScope var10;
            ChannelIterator var11;
            Function2 var12;
            ChannelIterator var13;
            ProducerScope var14;
            ProducerScope var15;
            Object var16;
            HashSet var17;
            ProducerScope var18;
            ChannelIterator var19;
            Object var20;
            Continuation var25;
            HashSet var26;
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     if (var2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     var8 = this.L$3;
                     var5 = (ChannelIterator)this.L$2;
                     var4 = (HashSet)this.L$1;
                     ProducerScope var7 = (ProducerScope)this.L$0;
                     ResultKt.throwOnFailure(var1);
                     var6 = this;
                     var10 = var7;
                     ((Collection)var4).add(var8);
                     var19 = var5;
                     var15 = var10;
                     var11 = var19;
                  } else {
                     var8 = this.L$3;
                     var9 = (ChannelIterator)this.L$2;
                     var17 = (HashSet)this.L$1;
                     var14 = (ProducerScope)this.L$0;
                     ResultKt.throwOnFailure(var1);
                     var16 = var3;
                     var13 = var9;
                     if (!var17.contains(var1)) {
                        var25 = (Continuation)this;
                        this.L$0 = var14;
                        this.L$1 = var17;
                        this.L$2 = var13;
                        this.L$3 = var1;
                        this.label = 3;
                        if (var14.send(var8, var25) == var16) {
                           return var16;
                        }

                        var26 = var17;
                        var8 = var1;
                        var6 = this;
                        var20 = var16;
                        var10 = var14;
                        var4 = var26;
                        var5 = var13;
                        var3 = var20;
                        ((Collection)var26).add(var8);
                        var19 = var5;
                        var15 = var10;
                        var11 = var19;
                     } else {
                        var8 = var16;
                        var11 = var9;
                        var15 = var14;
                        var3 = var8;
                        var4 = var17;
                        var6 = this;
                     }
                  }
               } else {
                  ChannelIterator var22 = (ChannelIterator)this.L$2;
                  var4 = (HashSet)this.L$1;
                  var18 = (ProducerScope)this.L$0;
                  ResultKt.throwOnFailure(var1);
                  var16 = var3;
                  var13 = var22;
                  if (!(Boolean)var1) {
                     return Unit.INSTANCE;
                  }

                  var8 = var22.next();
                  var12 = this.$selector;
                  this.L$0 = var18;
                  this.L$1 = var4;
                  this.L$2 = var13;
                  this.L$3 = var8;
                  this.label = 2;
                  var1 = var12.invoke(var8, this);
                  if (var1 == var16) {
                     return var16;
                  }

                  var26 = var4;
                  var14 = var18;
                  var17 = var26;
                  if (!var26.contains(var1)) {
                     var25 = (Continuation)this;
                     this.L$0 = var14;
                     this.L$1 = var17;
                     this.L$2 = var13;
                     this.L$3 = var1;
                     this.label = 3;
                     if (var14.send(var8, var25) == var16) {
                        return var16;
                     }

                     var26 = var17;
                     var8 = var1;
                     var6 = this;
                     var20 = var16;
                     var10 = var14;
                     var4 = var26;
                     var5 = var13;
                     var3 = var20;
                     ((Collection)var26).add(var8);
                     var19 = var5;
                     var15 = var10;
                     var11 = var19;
                  } else {
                     var8 = var16;
                     var11 = var13;
                     var15 = var14;
                     var3 = var8;
                     var4 = var26;
                     var6 = this;
                  }
               }
            } else {
               ResultKt.throwOnFailure(var1);
               var15 = (ProducerScope)this.L$0;
               var4 = new HashSet();
               var11 = this.$this_distinctBy.iterator();
               var6 = this;
            }

            while(true) {
               Continuation var21 = (Continuation)var6;
               var6.L$0 = var15;
               var6.L$1 = var4;
               var6.L$2 = var11;
               var6.L$3 = null;
               var6.label = 1;
               var8 = var11.hasNext(var21);
               if (var8 == var3) {
                  return var3;
               }

               <undefinedtype> var23 = var6;
               Object var24 = var8;
               var9 = var11;
               var8 = var3;
               var1 = var24;
               var18 = var15;
               var13 = var9;
               var16 = var8;
               if (!(Boolean)var1) {
                  return Unit.INSTANCE;
               }

               var8 = var9.next();
               var12 = var23.$selector;
               var23.L$0 = var18;
               var23.L$1 = var4;
               var23.L$2 = var9;
               var23.L$3 = var8;
               var23.label = 2;
               var1 = var12.invoke(var8, var23);
               if (var1 == var16) {
                  return var16;
               }

               var26 = var4;
               var14 = var18;
               var17 = var26;
               if (!var26.contains(var1)) {
                  var25 = (Continuation)var23;
                  var23.L$0 = var14;
                  var23.L$1 = var17;
                  var23.L$2 = var13;
                  var23.L$3 = var1;
                  var23.label = 3;
                  if (var14.send(var8, var25) == var16) {
                     return var16;
                  }

                  var26 = var17;
                  var8 = var1;
                  var6 = var23;
                  var20 = var16;
                  var10 = var14;
                  var4 = var26;
                  var5 = var13;
                  var3 = var20;
                  ((Collection)var26).add(var8);
                  var19 = var5;
                  var15 = var10;
                  var11 = var19;
               } else {
                  var8 = var16;
                  var11 = var13;
                  var15 = var14;
                  var3 = var8;
                  var4 = var26;
                  var6 = var23;
               }
            }
         }
      }), 6, (Object)null);
   }

   // $FF: synthetic method
   public static ReceiveChannel distinctBy$default(ReceiveChannel var0, CoroutineContext var1, Function2 var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = (CoroutineContext)Dispatchers.getUnconfined();
      }

      return ChannelsKt.distinctBy(var0, var1, var2);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final ReceiveChannel drop(ReceiveChannel var0, int var1, CoroutineContext var2) {
      return ProduceKt.produce$default((CoroutineScope)GlobalScope.INSTANCE, var2, 0, (CoroutineStart)null, ChannelsKt.consumes(var0), (Function2)(new Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object>(var1, var0, (Continuation)null) {
         final int $n;
         final ReceiveChannel<E> $this_drop;
         int I$0;
         private Object L$0;
         Object L$1;
         int label;

         {
            this.$n = var1;
            this.$this_drop = var2;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$n, this.$this_drop, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(ProducerScope<? super E> var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Continuation var8;
            ProducerScope var9;
            <undefinedtype> var12;
            Object var14;
            ChannelIterator var16;
            Continuation var19;
            label99: {
               Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var2 = this.label;
               <undefinedtype> var5;
               ProducerScope var6;
               ChannelIterator var7;
               Object var21;
               if (var2 != 0) {
                  if (var2 != 1) {
                     if (var2 != 2) {
                        if (var2 != 3) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        var16 = (ChannelIterator)this.L$1;
                        ProducerScope var13 = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure(var1);
                        var9 = var13;
                        var14 = var4;
                        var12 = this;
                     } else {
                        var16 = (ChannelIterator)this.L$1;
                        ProducerScope var18 = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure(var1);
                        var14 = var4;
                        var12 = this;
                        if (!(Boolean)var1) {
                           return Unit.INSTANCE;
                        }

                        var1 = var16.next();
                        var8 = (Continuation)this;
                        this.L$0 = var18;
                        this.L$1 = var16;
                        this.label = 3;
                        if (var18.send(var1, var8) == var4) {
                           return var4;
                        }

                        var9 = var18;
                     }
                     break label99;
                  }

                  var2 = this.I$0;
                  var7 = (ChannelIterator)this.L$1;
                  var6 = (ProducerScope)this.L$0;
                  ResultKt.throwOnFailure(var1);
                  var5 = this;
               } else {
                  ResultKt.throwOnFailure(var1);
                  var9 = (ProducerScope)this.L$0;
                  int var3 = this.$n;
                  boolean var10;
                  if (var3 >= 0) {
                     var10 = true;
                  } else {
                     var10 = false;
                  }

                  if (!var10) {
                     StringBuilder var15 = new StringBuilder();
                     var15.append("Requested element count ");
                     var15.append(var3);
                     var15.append(" is less than zero.");
                     throw new IllegalArgumentException(var15.toString().toString());
                  }

                  if (var3 <= 0) {
                     var16 = this.$this_drop.iterator();
                     var14 = var4;
                     var12 = this;
                     break label99;
                  }

                  var7 = this.$this_drop.iterator();
                  var2 = var3;
                  var19 = (Continuation)this;
                  this.L$0 = var9;
                  this.L$1 = var7;
                  this.I$0 = var3;
                  this.label = 1;
                  var21 = var7.hasNext(var19);
                  if (var21 == var4) {
                     return var4;
                  }

                  var7 = var7;
                  var1 = var21;
                  var6 = var9;
                  var5 = this;
               }

               while(true) {
                  if (!(Boolean)var1) {
                     var9 = var6;
                     var16 = var5.$this_drop.iterator();
                     var14 = var4;
                     var12 = var5;
                     break;
                  }

                  var7.next();
                  --var2;
                  if (var2 == 0) {
                     var9 = var6;
                     var16 = var5.$this_drop.iterator();
                     var14 = var4;
                     var12 = var5;
                     break;
                  }

                  var19 = (Continuation)var5;
                  var5.L$0 = var6;
                  var5.L$1 = var7;
                  var5.I$0 = var2;
                  var5.label = 1;
                  var21 = var7.hasNext(var19);
                  if (var21 == var4) {
                     return var4;
                  }

                  var7 = var7;
                  var1 = var21;
                  var6 = var6;
                  var5 = var5;
               }
            }

            while(true) {
               var19 = (Continuation)var12;
               var12.L$0 = var9;
               var12.L$1 = var16;
               var12.label = 2;
               Object var23 = var16.hasNext(var19);
               if (var23 == var14) {
                  return var14;
               }

               if (!(Boolean)var23) {
                  return Unit.INSTANCE;
               }

               var1 = var16.next();
               var8 = (Continuation)var12;
               var12.L$0 = var9;
               var12.L$1 = var16;
               var12.label = 3;
               if (var9.send(var1, var8) == var14) {
                  return var14;
               }

               var9 = var9;
            }
         }
      }), 6, (Object)null);
   }

   // $FF: synthetic method
   public static ReceiveChannel drop$default(ReceiveChannel var0, int var1, CoroutineContext var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = (CoroutineContext)Dispatchers.getUnconfined();
      }

      return ChannelsKt.drop(var0, var1, var2);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final ReceiveChannel dropWhile(ReceiveChannel var0, CoroutineContext var1, Function2 var2) {
      return ProduceKt.produce$default((CoroutineScope)GlobalScope.INSTANCE, var1, 0, (CoroutineStart)null, ChannelsKt.consumes(var0), (Function2)(new Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object>(var0, var2, (Continuation)null) {
         final Function2<E, Continuation<? super Boolean>, Object> $predicate;
         final ReceiveChannel<E> $this_dropWhile;
         private Object L$0;
         Object L$1;
         Object L$2;
         int label;

         {
            this.$this_dropWhile = var1;
            this.$predicate = var2;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$this_dropWhile, this.$predicate, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(ProducerScope<? super E> var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            ProducerScope var5;
            Object var7;
            ChannelIterator var10;
            Continuation var11;
            <undefinedtype> var12;
            Object var13;
            Continuation var17;
            Object var18;
            ChannelIterator var19;
            ProducerScope var20;
            label126: {
               Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var2 = this.label;
               ProducerScope var4;
               ChannelIterator var6;
               Object var16;
               if (var2 != 0) {
                  if (var2 != 1) {
                     if (var2 != 2) {
                        if (var2 != 3) {
                           if (var2 != 4) {
                              if (var2 != 5) {
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }

                              ChannelIterator var15 = (ChannelIterator)this.L$1;
                              var5 = (ProducerScope)this.L$0;
                              ResultKt.throwOnFailure(var1);
                              var10 = var15;
                              var13 = var3;
                              var12 = this;
                           } else {
                              var19 = (ChannelIterator)this.L$1;
                              var20 = (ProducerScope)this.L$0;
                              ResultKt.throwOnFailure(var1);
                              var13 = var3;
                              var12 = this;
                              if (!(Boolean)var1) {
                                 return Unit.INSTANCE;
                              }

                              var7 = var19.next();
                              var11 = (Continuation)this;
                              this.L$0 = var20;
                              this.L$1 = var19;
                              this.label = 5;
                              if (var20.send(var7, var11) == var13) {
                                 return var13;
                              }

                              var10 = var19;
                              var5 = var20;
                           }
                        } else {
                           var4 = (ProducerScope)this.L$0;
                           ResultKt.throwOnFailure(var1);
                           var10 = this.$this_dropWhile.iterator();
                           var5 = var4;
                           var13 = var3;
                           var12 = this;
                        }
                        break label126;
                     }

                     var7 = this.L$2;
                     var6 = (ChannelIterator)this.L$1;
                     var5 = (ProducerScope)this.L$0;
                     ResultKt.throwOnFailure(var1);
                     if (!(Boolean)var1) {
                        var17 = (Continuation)this;
                        this.L$0 = var5;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 3;
                        if (var5.send(var7, var17) == var3) {
                           return var3;
                        }

                        var10 = this.$this_dropWhile.iterator();
                        var5 = var5;
                        var13 = var3;
                        var12 = this;
                        break label126;
                     }

                     var10 = var6;
                     var4 = var5;
                     var17 = (Continuation)this;
                     this.L$0 = var5;
                     this.L$1 = var10;
                     this.L$2 = null;
                     this.label = 1;
                     var18 = var10.hasNext(var17);
                     if (var18 == var3) {
                        return var3;
                     }

                     var16 = var18;
                     var6 = var10;
                     var1 = var16;
                     var5 = var4;
                     var13 = var3;
                     var12 = this;
                  } else {
                     var6 = (ChannelIterator)this.L$1;
                     var5 = (ProducerScope)this.L$0;
                     ResultKt.throwOnFailure(var1);
                     var13 = var3;
                     var12 = this;
                  }
               } else {
                  ResultKt.throwOnFailure(var1);
                  var4 = (ProducerScope)this.L$0;
                  var10 = this.$this_dropWhile.iterator();
                  var17 = (Continuation)this;
                  this.L$0 = var4;
                  this.L$1 = var10;
                  this.L$2 = null;
                  this.label = 1;
                  var18 = var10.hasNext(var17);
                  if (var18 == var3) {
                     return var3;
                  }

                  var16 = var18;
                  var6 = var10;
                  var1 = var16;
                  var5 = var4;
                  var13 = var3;
                  var12 = this;
               }

               while(true) {
                  if (!(Boolean)var1) {
                     var10 = var12.$this_dropWhile.iterator();
                     var5 = var5;
                     var13 = var13;
                     var12 = var12;
                     break;
                  }

                  var7 = var6.next();
                  Function2 var14 = var12.$predicate;
                  var12.L$0 = var5;
                  var12.L$1 = var6;
                  var12.L$2 = var7;
                  var12.label = 2;
                  var1 = var14.invoke(var7, var12);
                  if (var1 == var13) {
                     return var13;
                  }

                  if (!(Boolean)var1) {
                     var17 = (Continuation)var12;
                     var12.L$0 = var5;
                     var12.L$1 = null;
                     var12.L$2 = null;
                     var12.label = 3;
                     if (var5.send(var7, var17) == var13) {
                        return var13;
                     }

                     var10 = var12.$this_dropWhile.iterator();
                     var5 = var5;
                     var13 = var13;
                     var12 = var12;
                     break;
                  }

                  <undefinedtype> var21 = var12;
                  var3 = var13;
                  var10 = var6;
                  var4 = var5;
                  var17 = (Continuation)var21;
                  var21.L$0 = var5;
                  var21.L$1 = var10;
                  var21.L$2 = null;
                  var21.label = 1;
                  var18 = var10.hasNext(var17);
                  if (var18 == var3) {
                     return var3;
                  }

                  var16 = var18;
                  var6 = var10;
                  var1 = var16;
                  var5 = var4;
                  var13 = var3;
                  var12 = var21;
               }
            }

            while(true) {
               var17 = (Continuation)var12;
               var12.L$0 = var5;
               var12.L$1 = var10;
               var12.label = 4;
               var18 = var10.hasNext(var17);
               if (var18 == var13) {
                  return var13;
               }

               ChannelIterator var22 = var10;
               var1 = var18;
               var20 = var5;
               var19 = var22;
               if (!(Boolean)var1) {
                  return Unit.INSTANCE;
               }

               var7 = var22.next();
               var11 = (Continuation)var12;
               var12.L$0 = var20;
               var12.L$1 = var19;
               var12.label = 5;
               if (var20.send(var7, var11) == var13) {
                  return var13;
               }

               var10 = var19;
               var5 = var20;
            }
         }
      }), 6, (Object)null);
   }

   // $FF: synthetic method
   public static ReceiveChannel dropWhile$default(ReceiveChannel var0, CoroutineContext var1, Function2 var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = (CoroutineContext)Dispatchers.getUnconfined();
      }

      return ChannelsKt.dropWhile(var0, var1, var2);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object elementAt(ReceiveChannel var0, int var1, Continuation var2) {
      Object var821;
      label7050: {
         if (var2 instanceof <undefinedtype>) {
            <undefinedtype> var4 = (<undefinedtype>)var2;
            if ((var4.label & Integer.MIN_VALUE) != 0) {
               var4.label += Integer.MIN_VALUE;
               var821 = var4;
               break label7050;
            }
         }

         var821 = new ContinuationImpl(var2) {
            int I$0;
            int I$1;
            Object L$0;
            Object L$1;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return ChannelsKt.elementAt((ReceiveChannel)null, 0, (Continuation)this);
            }
         };
      }

      Throwable var820;
      ReceiveChannel var823;
      label7044: {
         Throwable var10000;
         label7043: {
            label7053: {
               boolean var10001;
               IndexOutOfBoundsException var822;
               StringBuilder var824;
               label7041: {
                  Object var6 = ((<undefinedtype>)var821).result;
                  Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var3 = ((<undefinedtype>)var821).label;
                  ChannelIterator var5;
                  if (var3 != 0) {
                     if (var3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     var3 = ((<undefinedtype>)var821).I$1;
                     var1 = ((<undefinedtype>)var821).I$0;
                     var5 = (ChannelIterator)((<undefinedtype>)var821).L$1;
                     var0 = (ReceiveChannel)((<undefinedtype>)var821).L$0;
                     var823 = var0;

                     try {
                        ResultKt.throwOnFailure(var6);
                     } catch (Throwable var816) {
                        var10000 = var816;
                        var10001 = false;
                        break label7053;
                     }

                     var823 = var0;

                     try {
                        if (!(Boolean)var6) {
                           break label7041;
                        }
                     } catch (Throwable var817) {
                        var10000 = var817;
                        var10001 = false;
                        break label7053;
                     }

                     var823 = var0;

                     try {
                        var6 = var5.next();
                     } catch (Throwable var815) {
                        var10000 = var815;
                        var10001 = false;
                        break label7053;
                     }

                     if (var1 == var3) {
                        ChannelsKt.cancelConsumed(var0, (Throwable)null);
                        return var6;
                     }

                     ++var3;
                  } else {
                     ResultKt.throwOnFailure(var6);
                     if (var1 < 0) {
                        var823 = var0;

                        try {
                           var822 = new IndexOutOfBoundsException;
                        } catch (Throwable var807) {
                           var10000 = var807;
                           var10001 = false;
                           break label7043;
                        }

                        var823 = var0;

                        try {
                           var824 = new StringBuilder;
                        } catch (Throwable var806) {
                           var10000 = var806;
                           var10001 = false;
                           break label7043;
                        }

                        var823 = var0;

                        try {
                           var824.<init>();
                        } catch (Throwable var805) {
                           var10000 = var805;
                           var10001 = false;
                           break label7043;
                        }

                        var823 = var0;

                        try {
                           var824.append("ReceiveChannel doesn't contain element at index ");
                        } catch (Throwable var804) {
                           var10000 = var804;
                           var10001 = false;
                           break label7043;
                        }

                        var823 = var0;

                        try {
                           var824.append(var1);
                        } catch (Throwable var803) {
                           var10000 = var803;
                           var10001 = false;
                           break label7043;
                        }

                        var823 = var0;

                        try {
                           var824.append('.');
                        } catch (Throwable var802) {
                           var10000 = var802;
                           var10001 = false;
                           break label7043;
                        }

                        var823 = var0;

                        try {
                           var822.<init>(var824.toString());
                        } catch (Throwable var801) {
                           var10000 = var801;
                           var10001 = false;
                           break label7043;
                        }

                        var823 = var0;

                        try {
                           throw var822;
                        } catch (Throwable var793) {
                           var10000 = var793;
                           var10001 = false;
                           break label7043;
                        }
                     }

                     var3 = 0;
                     var823 = var0;

                     try {
                        var5 = var0.iterator();
                     } catch (Throwable var814) {
                        var10000 = var814;
                        var10001 = false;
                        break label7043;
                     }
                  }

                  while(true) {
                     var823 = var0;

                     try {
                        ((<undefinedtype>)var821).L$0 = var0;
                     } catch (Throwable var813) {
                        var10000 = var813;
                        var10001 = false;
                        break label7043;
                     }

                     var823 = var0;

                     try {
                        ((<undefinedtype>)var821).L$1 = var5;
                     } catch (Throwable var812) {
                        var10000 = var812;
                        var10001 = false;
                        break label7043;
                     }

                     var823 = var0;

                     try {
                        ((<undefinedtype>)var821).I$0 = var1;
                     } catch (Throwable var811) {
                        var10000 = var811;
                        var10001 = false;
                        break label7043;
                     }

                     var823 = var0;

                     try {
                        ((<undefinedtype>)var821).I$1 = var3;
                     } catch (Throwable var810) {
                        var10000 = var810;
                        var10001 = false;
                        break label7043;
                     }

                     var823 = var0;

                     try {
                        ((<undefinedtype>)var821).label = 1;
                     } catch (Throwable var809) {
                        var10000 = var809;
                        var10001 = false;
                        break label7043;
                     }

                     var823 = var0;

                     try {
                        var6 = var5.hasNext((Continuation)var821);
                     } catch (Throwable var808) {
                        var10000 = var808;
                        var10001 = false;
                        break label7043;
                     }

                     if (var6 == var7) {
                        return var7;
                     }

                     var823 = var0;

                     try {
                        if (!(Boolean)var6) {
                           break;
                        }
                     } catch (Throwable var818) {
                        var10000 = var818;
                        var10001 = false;
                        break label7053;
                     }

                     var823 = var0;

                     try {
                        var6 = var5.next();
                     } catch (Throwable var819) {
                        var10000 = var819;
                        var10001 = false;
                        break label7053;
                     }

                     if (var1 == var3) {
                        ChannelsKt.cancelConsumed(var0, (Throwable)null);
                        return var6;
                     }

                     ++var3;
                  }
               }

               var823 = var0;

               try {
                  var822 = new IndexOutOfBoundsException;
               } catch (Throwable var800) {
                  var10000 = var800;
                  var10001 = false;
                  break label7053;
               }

               var823 = var0;

               try {
                  var824 = new StringBuilder;
               } catch (Throwable var799) {
                  var10000 = var799;
                  var10001 = false;
                  break label7053;
               }

               var823 = var0;

               try {
                  var824.<init>();
               } catch (Throwable var798) {
                  var10000 = var798;
                  var10001 = false;
                  break label7053;
               }

               var823 = var0;

               try {
                  var824.append("ReceiveChannel doesn't contain element at index ");
               } catch (Throwable var797) {
                  var10000 = var797;
                  var10001 = false;
                  break label7053;
               }

               var823 = var0;

               try {
                  var824.append(var1);
               } catch (Throwable var796) {
                  var10000 = var796;
                  var10001 = false;
                  break label7053;
               }

               var823 = var0;

               try {
                  var824.append('.');
               } catch (Throwable var795) {
                  var10000 = var795;
                  var10001 = false;
                  break label7053;
               }

               var823 = var0;

               try {
                  var822.<init>(var824.toString());
               } catch (Throwable var794) {
                  var10000 = var794;
                  var10001 = false;
                  break label7053;
               }

               var823 = var0;

               label6911:
               try {
                  throw var822;
               } catch (Throwable var792) {
                  var10000 = var792;
                  var10001 = false;
                  break label6911;
               }
            }

            var820 = var10000;
            break label7044;
         }

         var820 = var10000;
      }

      try {
         throw var820;
      } finally {
         ChannelsKt.cancelConsumed(var823, var820);
      }
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object elementAtOrNull(ReceiveChannel var0, int var1, Continuation var2) {
      Object var4;
      label1640: {
         if (var2 instanceof <undefinedtype>) {
            var4 = (<undefinedtype>)var2;
            if ((((<undefinedtype>)var4).label & Integer.MIN_VALUE) != 0) {
               ((<undefinedtype>)var4).label += Integer.MIN_VALUE;
               break label1640;
            }
         }

         var4 = new ContinuationImpl(var2) {
            int I$0;
            int I$1;
            Object L$0;
            Object L$1;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return ChannelsKt.elementAtOrNull((ReceiveChannel)null, 0, (Continuation)this);
            }
         };
      }

      label1635: {
         Throwable var165;
         ReceiveChannel var166;
         label1634: {
            Throwable var10000;
            label1633: {
               Object var6 = ((<undefinedtype>)var4).result;
               Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var3 = ((<undefinedtype>)var4).label;
               ChannelIterator var5;
               boolean var10001;
               if (var3 != 0) {
                  if (var3 != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var3 = ((<undefinedtype>)var4).I$1;
                  var1 = ((<undefinedtype>)var4).I$0;
                  var5 = (ChannelIterator)((<undefinedtype>)var4).L$1;
                  var0 = (ReceiveChannel)((<undefinedtype>)var4).L$0;

                  try {
                     ResultKt.throwOnFailure(var6);
                  } catch (Throwable var153) {
                     var166 = var0;
                     var165 = var153;
                     break label1634;
                  }

                  var166 = var0;

                  try {
                     if (!(Boolean)var6) {
                        break label1635;
                     }
                  } catch (Throwable var163) {
                     var10000 = var163;
                     var10001 = false;
                     break label1633;
                  }

                  var166 = var0;

                  try {
                     var6 = var5.next();
                  } catch (Throwable var164) {
                     var10000 = var164;
                     var10001 = false;
                     break label1633;
                  }

                  if (var1 == var3) {
                     ChannelsKt.cancelConsumed(var0, (Throwable)null);
                     return var6;
                  }

                  ++var3;
               } else {
                  ResultKt.throwOnFailure(var6);
                  if (var1 < 0) {
                     ChannelsKt.cancelConsumed(var0, (Throwable)null);
                     return null;
                  }

                  var3 = 0;
                  var166 = var0;

                  try {
                     var5 = var0.iterator();
                  } catch (Throwable var162) {
                     var10000 = var162;
                     var10001 = false;
                     break label1633;
                  }
               }

               while(true) {
                  var166 = var0;

                  try {
                     ((<undefinedtype>)var4).L$0 = var0;
                  } catch (Throwable var161) {
                     var10000 = var161;
                     var10001 = false;
                     break;
                  }

                  var166 = var0;

                  try {
                     ((<undefinedtype>)var4).L$1 = var5;
                  } catch (Throwable var160) {
                     var10000 = var160;
                     var10001 = false;
                     break;
                  }

                  var166 = var0;

                  try {
                     ((<undefinedtype>)var4).I$0 = var1;
                  } catch (Throwable var159) {
                     var10000 = var159;
                     var10001 = false;
                     break;
                  }

                  var166 = var0;

                  try {
                     ((<undefinedtype>)var4).I$1 = var3;
                  } catch (Throwable var158) {
                     var10000 = var158;
                     var10001 = false;
                     break;
                  }

                  var166 = var0;

                  try {
                     ((<undefinedtype>)var4).label = 1;
                  } catch (Throwable var157) {
                     var10000 = var157;
                     var10001 = false;
                     break;
                  }

                  var166 = var0;

                  Object var7;
                  try {
                     var7 = var5.hasNext((Continuation)var4);
                  } catch (Throwable var156) {
                     var10000 = var156;
                     var10001 = false;
                     break;
                  }

                  var6 = var7;
                  if (var7 == var8) {
                     return var8;
                  }

                  var166 = var0;

                  try {
                     if (!(Boolean)var6) {
                        break label1635;
                     }
                  } catch (Throwable var155) {
                     var10000 = var155;
                     var10001 = false;
                     break;
                  }

                  var166 = var0;

                  try {
                     var6 = var5.next();
                  } catch (Throwable var154) {
                     var10000 = var154;
                     var10001 = false;
                     break;
                  }

                  if (var1 == var3) {
                     ChannelsKt.cancelConsumed(var0, (Throwable)null);
                     return var6;
                  }

                  ++var3;
               }
            }

            var165 = var10000;
         }

         try {
            throw var165;
         } finally {
            ChannelsKt.cancelConsumed(var166, var165);
         }
      }

      ChannelsKt.cancelConsumed(var0, (Throwable)null);
      return null;
   }

   public static final <E> ReceiveChannel<E> filter(ReceiveChannel<? extends E> var0, CoroutineContext var1, Function2<? super E, ? super Continuation<? super Boolean>, ? extends Object> var2) {
      return ProduceKt.produce$default((CoroutineScope)GlobalScope.INSTANCE, var1, 0, (CoroutineStart)null, ChannelsKt.consumes(var0), (Function2)(new Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object>(var0, var2, (Continuation)null) {
         final Function2<E, Continuation<? super Boolean>, Object> $predicate;
         final ReceiveChannel<E> $this_filter;
         private Object L$0;
         Object L$1;
         Object L$2;
         int label;

         {
            this.$this_filter = var1;
            this.$predicate = var2;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$this_filter, this.$predicate, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(ProducerScope<? super E> var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            ProducerScope var4;
            Object var7;
            ChannelIterator var9;
            Continuation var10;
            Function2 var11;
            <undefinedtype> var12;
            if (var2 != 0) {
               ChannelIterator var5;
               ProducerScope var6;
               if (var2 != 1) {
                  if (var2 != 2) {
                     if (var2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     var5 = (ChannelIterator)this.L$1;
                     var4 = (ProducerScope)this.L$0;
                     ResultKt.throwOnFailure(var1);
                     var9 = var5;
                     var12 = this;
                  } else {
                     var7 = this.L$2;
                     var5 = (ChannelIterator)this.L$1;
                     var6 = (ProducerScope)this.L$0;
                     ResultKt.throwOnFailure(var1);
                     if ((Boolean)var1) {
                        var10 = (Continuation)this;
                        this.L$0 = var6;
                        this.L$1 = var5;
                        this.L$2 = null;
                        this.label = 3;
                        if (var6.send(var7, var10) == var3) {
                           return var3;
                        }
                     }

                     var3 = var3;
                     var9 = var5;
                     var4 = var6;
                     var12 = this;
                  }
               } else {
                  var5 = (ChannelIterator)this.L$1;
                  var6 = (ProducerScope)this.L$0;
                  ResultKt.throwOnFailure(var1);
                  if (!(Boolean)var1) {
                     return Unit.INSTANCE;
                  }

                  var7 = var5.next();
                  var11 = this.$predicate;
                  this.L$0 = var6;
                  this.L$1 = var5;
                  this.L$2 = var7;
                  this.label = 2;
                  var1 = var11.invoke(var7, this);
                  if (var1 == var3) {
                     return var3;
                  }

                  if ((Boolean)var1) {
                     var10 = (Continuation)this;
                     this.L$0 = var6;
                     this.L$1 = var5;
                     this.L$2 = null;
                     this.label = 3;
                     if (var6.send(var7, var10) == var3) {
                        return var3;
                     }
                  }

                  var3 = var3;
                  var9 = var5;
                  var4 = var6;
                  var12 = this;
               }
            } else {
               ResultKt.throwOnFailure(var1);
               var4 = (ProducerScope)this.L$0;
               var9 = this.$this_filter.iterator();
               var12 = this;
            }

            while(true) {
               Continuation var13 = (Continuation)var12;
               var12.L$0 = var4;
               var12.L$1 = var9;
               var12.L$2 = null;
               var12.label = 1;
               Object var14 = var9.hasNext(var13);
               if (var14 == var3) {
                  return var3;
               }

               ChannelIterator var8 = var9;
               if (!(Boolean)var14) {
                  return Unit.INSTANCE;
               }

               var7 = var9.next();
               var11 = var12.$predicate;
               var12.L$0 = var4;
               var12.L$1 = var8;
               var12.L$2 = var7;
               var12.label = 2;
               var1 = var11.invoke(var7, var12);
               if (var1 == var3) {
                  return var3;
               }

               if ((Boolean)var1) {
                  var10 = (Continuation)var12;
                  var12.L$0 = var4;
                  var12.L$1 = var8;
                  var12.L$2 = null;
                  var12.label = 3;
                  if (var4.send(var7, var10) == var3) {
                     return var3;
                  }
               }

               var3 = var3;
               var9 = var8;
               var4 = var4;
               var12 = var12;
            }
         }
      }), 6, (Object)null);
   }

   // $FF: synthetic method
   public static ReceiveChannel filter$default(ReceiveChannel var0, CoroutineContext var1, Function2 var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = (CoroutineContext)Dispatchers.getUnconfined();
      }

      return ChannelsKt.filter(var0, var1, var2);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final ReceiveChannel filterIndexed(ReceiveChannel var0, CoroutineContext var1, Function3 var2) {
      return ProduceKt.produce$default((CoroutineScope)GlobalScope.INSTANCE, var1, 0, (CoroutineStart)null, ChannelsKt.consumes(var0), (Function2)(new Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object>(var0, var2, (Continuation)null) {
         final Function3<Integer, E, Continuation<? super Boolean>, Object> $predicate;
         final ReceiveChannel<E> $this_filterIndexed;
         int I$0;
         private Object L$0;
         Object L$1;
         Object L$2;
         int label;

         {
            this.$this_filterIndexed = var1;
            this.$predicate = var2;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$this_filterIndexed, this.$predicate, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(ProducerScope<? super E> var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            ProducerScope var5;
            Object var7;
            ChannelIterator var8;
            ProducerScope var9;
            ChannelIterator var10;
            ProducerScope var13;
            Object var14;
            <undefinedtype> var15;
            Continuation var16;
            ChannelIterator var17;
            Object var18;
            Continuation var19;
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     if (var2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     var2 = this.I$0;
                     ChannelIterator var6 = (ChannelIterator)this.L$1;
                     var5 = (ProducerScope)this.L$0;
                     ResultKt.throwOnFailure(var1);
                     var10 = var6;
                     var15 = this;
                  } else {
                     var2 = this.I$0;
                     var7 = this.L$2;
                     var8 = (ChannelIterator)this.L$1;
                     var9 = (ProducerScope)this.L$0;
                     ResultKt.throwOnFailure(var1);
                     var14 = var4;
                     var15 = this;
                     ChannelIterator var12 = var8;
                     var18 = var1;
                     var10 = var12;
                     if ((Boolean)var18) {
                        var19 = (Continuation)this;
                        this.L$0 = var9;
                        this.L$1 = var12;
                        this.L$2 = null;
                        this.I$0 = var2;
                        this.label = 3;
                        if (var9.send(var7, var19) == var14) {
                           return var14;
                        }
                     }

                     var7 = var14;
                     var5 = var9;
                     var4 = var7;
                  }

                  var16 = (Continuation)var15;
                  var15.L$0 = var5;
                  var15.L$1 = var10;
                  var15.L$2 = null;
                  var15.I$0 = var2;
                  var15.label = 1;
                  var7 = var10.hasNext(var16);
                  if (var7 == var4) {
                     return var4;
                  }

                  var9 = var5;
                  var8 = var10;
                  var14 = var4;
                  var1 = var7;
                  var13 = var9;
                  var17 = var8;
               } else {
                  var2 = this.I$0;
                  var17 = (ChannelIterator)this.L$1;
                  ProducerScope var20 = (ProducerScope)this.L$0;
                  ResultKt.throwOnFailure(var1);
                  var15 = this;
                  var14 = var4;
                  var13 = var20;
               }
            } else {
               ResultKt.throwOnFailure(var1);
               var5 = (ProducerScope)this.L$0;
               var2 = 0;
               var10 = this.$this_filterIndexed.iterator();
               var15 = this;
               var16 = (Continuation)this;
               this.L$0 = var5;
               this.L$1 = var10;
               this.L$2 = null;
               this.I$0 = var2;
               this.label = 1;
               var7 = var10.hasNext(var16);
               if (var7 == var4) {
                  return var4;
               }

               var9 = var5;
               var8 = var10;
               var14 = var4;
               var1 = var7;
               var13 = var9;
               var17 = var8;
            }

            while((Boolean)var1) {
               var18 = var17.next();
               Function3 var11 = var15.$predicate;
               int var3 = var2 + 1;
               Integer var21 = Boxing.boxInt(var2);
               var15.L$0 = var13;
               var15.L$1 = var17;
               var15.L$2 = var18;
               var15.I$0 = var3;
               var15.label = 2;
               Object var22 = var11.invoke(var21, var18, var15);
               if (var22 == var14) {
                  return var14;
               }

               var10 = var17;
               var7 = var18;
               var2 = var3;
               if ((Boolean)var22) {
                  var19 = (Continuation)var15;
                  var15.L$0 = var13;
                  var15.L$1 = var10;
                  var15.L$2 = null;
                  var15.I$0 = var3;
                  var15.label = 3;
                  if (var13.send(var7, var19) == var14) {
                     return var14;
                  }
               }

               var7 = var14;
               var5 = var13;
               var4 = var7;
               var16 = (Continuation)var15;
               var15.L$0 = var5;
               var15.L$1 = var10;
               var15.L$2 = null;
               var15.I$0 = var3;
               var15.label = 1;
               var7 = var10.hasNext(var16);
               if (var7 == var4) {
                  return var4;
               }

               var9 = var5;
               var8 = var10;
               var14 = var4;
               var1 = var7;
               var13 = var9;
               var17 = var8;
            }

            return Unit.INSTANCE;
         }
      }), 6, (Object)null);
   }

   // $FF: synthetic method
   public static ReceiveChannel filterIndexed$default(ReceiveChannel var0, CoroutineContext var1, Function3 var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = (CoroutineContext)Dispatchers.getUnconfined();
      }

      return ChannelsKt.filterIndexed(var0, var1, var2);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final ReceiveChannel filterNot(ReceiveChannel var0, CoroutineContext var1, Function2 var2) {
      return ChannelsKt.filter(var0, var1, (Function2)(new Function2<E, Continuation<? super Boolean>, Object>(var2, (Continuation)null) {
         final Function2<E, Continuation<? super Boolean>, Object> $predicate;
         Object L$0;
         int label;

         {
            this.$predicate = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$predicate, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(E var1, Continuation<? super Boolean> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               var1 = this.L$0;
               Function2 var3 = this.$predicate;
               this.label = 1;
               Object var5 = var3.invoke(var1, this);
               var1 = var5;
               if (var5 == var4) {
                  return var4;
               }
            }

            return Boxing.boxBoolean((Boolean)var1 ^ true);
         }
      }));
   }

   // $FF: synthetic method
   public static ReceiveChannel filterNot$default(ReceiveChannel var0, CoroutineContext var1, Function2 var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = (CoroutineContext)Dispatchers.getUnconfined();
      }

      return ChannelsKt.filterNot(var0, var1, var2);
   }

   public static final <E> ReceiveChannel<E> filterNotNull(ReceiveChannel<? extends E> var0) {
      return ChannelsKt.filter$default(var0, (CoroutineContext)null, (Function2)(new Function2<E, Continuation<? super Boolean>, Object>((Continuation)null) {
         Object L$0;
         int label;

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(E var1, Continuation<? super Boolean> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
               ResultKt.throwOnFailure(var1);
               boolean var2;
               if (this.L$0 != null) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               return Boxing.boxBoolean(var2);
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }), 1, (Object)null);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object filterNotNullTo(ReceiveChannel var0, Collection var1, Continuation var2) {
      Object var205;
      label1961: {
         if (var2 instanceof <undefinedtype>) {
            <undefinedtype> var4 = (<undefinedtype>)var2;
            if ((var4.label & Integer.MIN_VALUE) != 0) {
               var4.label += Integer.MIN_VALUE;
               var205 = var4;
               break label1961;
            }
         }

         var205 = new ContinuationImpl(var2) {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return ChannelsKt.filterNotNullTo((ReceiveChannel)null, (Collection)null, (Continuation)this);
            }
         };
      }

      label1956: {
         Throwable var10000;
         label1964: {
            ReceiveChannel var204;
            Collection var206;
            boolean var10001;
            label1954: {
               Object var7 = ((<undefinedtype>)var205).result;
               Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var3 = ((<undefinedtype>)var205).label;
               Object var5;
               ChannelIterator var207;
               Collection var208;
               Object var210;
               ChannelIterator var211;
               if (var3 != 0) {
                  if (var3 != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var207 = (ChannelIterator)((<undefinedtype>)var205).L$2;
                  var204 = (ReceiveChannel)((<undefinedtype>)var205).L$1;
                  Collection var6 = (Collection)((<undefinedtype>)var205).L$0;
                  var0 = var204;

                  try {
                     ResultKt.throwOnFailure(var7);
                  } catch (Throwable var199) {
                     var10000 = var199;
                     var10001 = false;
                     break label1964;
                  }

                  var5 = var205;
                  var206 = var6;
                  var0 = var204;

                  try {
                     if (!(Boolean)var7) {
                        break label1954;
                     }
                  } catch (Throwable var200) {
                     var10000 = var200;
                     var10001 = false;
                     break label1964;
                  }

                  var0 = var204;

                  try {
                     var210 = var207.next();
                  } catch (Throwable var198) {
                     var10000 = var198;
                     var10001 = false;
                     break label1964;
                  }

                  if (var210 != null) {
                     var0 = var204;

                     try {
                        var206.add(var210);
                     } catch (Throwable var197) {
                        var10000 = var197;
                        var10001 = false;
                        break label1964;
                     }
                  }

                  var211 = var207;
                  var208 = var206;
               } else {
                  ResultKt.throwOnFailure(var7);

                  try {
                     var211 = var0.iterator();
                  } finally {
                     break label1956;
                  }

               }

               while(true) {
                  var0 = var204;

                  try {
                     ((<undefinedtype>)var5).L$0 = var208;
                  } catch (Throwable var196) {
                     var10000 = var196;
                     var10001 = false;
                     break label1964;
                  }

                  var0 = var204;

                  try {
                     ((<undefinedtype>)var5).L$1 = var204;
                  } catch (Throwable var195) {
                     var10000 = var195;
                     var10001 = false;
                     break label1964;
                  }

                  var0 = var204;

                  try {
                     ((<undefinedtype>)var5).L$2 = var211;
                  } catch (Throwable var194) {
                     var10000 = var194;
                     var10001 = false;
                     break label1964;
                  }

                  var0 = var204;

                  try {
                     ((<undefinedtype>)var5).label = 1;
                  } catch (Throwable var193) {
                     var10000 = var193;
                     var10001 = false;
                     break label1964;
                  }

                  var0 = var204;

                  try {
                     var7 = var211.hasNext((Continuation)var5);
                  } catch (Throwable var192) {
                     var10000 = var192;
                     var10001 = false;
                     break label1964;
                  }

                  if (var7 == var8) {
                     return var8;
                  }

                  var206 = var208;
                  var207 = var211;
                  var0 = var204;

                  try {
                     if (!(Boolean)var7) {
                        break;
                     }
                  } catch (Throwable var201) {
                     var10000 = var201;
                     var10001 = false;
                     break label1964;
                  }

                  var0 = var204;

                  try {
                     var210 = var207.next();
                  } catch (Throwable var202) {
                     var10000 = var202;
                     var10001 = false;
                     break label1964;
                  }

                  if (var210 != null) {
                     var0 = var204;

                     try {
                        var206.add(var210);
                     } catch (Throwable var203) {
                        var10000 = var203;
                        var10001 = false;
                        break label1964;
                     }
                  }

                  var211 = var207;
                  var208 = var206;
               }
            }

            var0 = var204;

            try {
               Unit var209 = Unit.INSTANCE;
            } catch (Throwable var190) {
               var10000 = var190;
               var10001 = false;
               break label1964;
            }

            ChannelsKt.cancelConsumed(var204, (Throwable)null);
            return var206;
         }

         var1 = var10000;
      }

      try {
         throw var1;
      } finally {
         ChannelsKt.cancelConsumed(var0, (Throwable)var1);
      }
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object filterNotNullTo(ReceiveChannel var0, SendChannel var1, Continuation var2) {
      Object var4;
      label4123: {
         if (var2 instanceof <undefinedtype>) {
            var4 = (<undefinedtype>)var2;
            if ((((<undefinedtype>)var4).label & Integer.MIN_VALUE) != 0) {
               ((<undefinedtype>)var4).label += Integer.MIN_VALUE;
               break label4123;
            }
         }

         var4 = new ContinuationImpl(var2) {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return ChannelsKt.filterNotNullTo((ReceiveChannel)null, (SendChannel)null, (Continuation)this);
            }
         };
      }

      Throwable var451;
      label4117: {
         ReceiveChannel var453;
         Throwable var10000;
         label4126: {
            boolean var10001;
            label4115: {
               label4114: {
                  Object var7 = ((<undefinedtype>)var4).result;
                  Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var3 = ((<undefinedtype>)var4).label;
                  ChannelIterator var5;
                  if (var3 != 0) {
                     ReceiveChannel var450;
                     SendChannel var452;
                     if (var3 != 1) {
                        if (var3 != 2) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        var5 = (ChannelIterator)((<undefinedtype>)var4).L$2;
                        var450 = (ReceiveChannel)((<undefinedtype>)var4).L$1;
                        var452 = (SendChannel)((<undefinedtype>)var4).L$0;
                        var0 = var450;

                        try {
                           ResultKt.throwOnFailure(var7);
                        } catch (Throwable var441) {
                           var10000 = var441;
                           var10001 = false;
                           break label4114;
                        }

                        var0 = var450;
                        var1 = var452;
                     } else {
                        var5 = (ChannelIterator)((<undefinedtype>)var4).L$2;
                        var450 = (ReceiveChannel)((<undefinedtype>)var4).L$1;
                        var452 = (SendChannel)((<undefinedtype>)var4).L$0;
                        var0 = var450;

                        try {
                           ResultKt.throwOnFailure(var7);
                        } catch (Throwable var442) {
                           var10000 = var442;
                           var10001 = false;
                           break label4114;
                        }

                        var0 = var450;
                        var1 = var452;
                        var453 = var0;

                        try {
                           if (!(Boolean)var7) {
                              break label4115;
                           }
                        } catch (Throwable var440) {
                           var10000 = var440;
                           var10001 = false;
                           break label4126;
                        }

                        var453 = var0;

                        try {
                           var7 = var5.next();
                        } catch (Throwable var438) {
                           var10000 = var438;
                           var10001 = false;
                           break label4126;
                        }

                        if (var7 != null) {
                           var453 = var0;

                           try {
                              ((<undefinedtype>)var4).L$0 = var1;
                           } catch (Throwable var437) {
                              var10000 = var437;
                              var10001 = false;
                              break label4126;
                           }

                           var453 = var0;

                           try {
                              ((<undefinedtype>)var4).L$1 = var0;
                           } catch (Throwable var436) {
                              var10000 = var436;
                              var10001 = false;
                              break label4126;
                           }

                           var453 = var0;

                           try {
                              ((<undefinedtype>)var4).L$2 = var5;
                           } catch (Throwable var435) {
                              var10000 = var435;
                              var10001 = false;
                              break label4126;
                           }

                           var453 = var0;

                           try {
                              ((<undefinedtype>)var4).label = 2;
                           } catch (Throwable var434) {
                              var10000 = var434;
                              var10001 = false;
                              break label4126;
                           }

                           var453 = var0;

                           try {
                              if (var1.send(var7, (Continuation)var4) == var6) {
                                 return var6;
                              }
                           } catch (Throwable var433) {
                              var10000 = var433;
                              var10001 = false;
                              break label4126;
                           }
                        }
                     }
                  } else {
                     ResultKt.throwOnFailure(var7);
                     var453 = var0;

                     try {
                        var5 = var0.iterator();
                     } catch (Throwable var439) {
                        var10000 = var439;
                        var10001 = false;
                        break label4126;
                     }
                  }

                  while(true) {
                     var453 = var0;

                     try {
                        ((<undefinedtype>)var4).L$0 = var1;
                     } catch (Throwable var432) {
                        var10000 = var432;
                        var10001 = false;
                        break label4126;
                     }

                     var453 = var0;

                     try {
                        ((<undefinedtype>)var4).L$1 = var0;
                     } catch (Throwable var431) {
                        var10000 = var431;
                        var10001 = false;
                        break label4126;
                     }

                     var453 = var0;

                     try {
                        ((<undefinedtype>)var4).L$2 = var5;
                     } catch (Throwable var430) {
                        var10000 = var430;
                        var10001 = false;
                        break label4126;
                     }

                     var453 = var0;

                     try {
                        ((<undefinedtype>)var4).label = 1;
                     } catch (Throwable var429) {
                        var10000 = var429;
                        var10001 = false;
                        break label4126;
                     }

                     var453 = var0;

                     try {
                        var7 = var5.hasNext((Continuation)var4);
                     } catch (Throwable var428) {
                        var10000 = var428;
                        var10001 = false;
                        break label4126;
                     }

                     if (var7 == var6) {
                        return var6;
                     }

                     var453 = var0;

                     try {
                        if (!(Boolean)var7) {
                           break label4115;
                        }
                     } catch (Throwable var443) {
                        var10000 = var443;
                        var10001 = false;
                        break label4126;
                     }

                     var453 = var0;

                     try {
                        var7 = var5.next();
                     } catch (Throwable var444) {
                        var10000 = var444;
                        var10001 = false;
                        break label4126;
                     }

                     if (var7 != null) {
                        var453 = var0;

                        try {
                           ((<undefinedtype>)var4).L$0 = var1;
                        } catch (Throwable var445) {
                           var10000 = var445;
                           var10001 = false;
                           break label4126;
                        }

                        var453 = var0;

                        try {
                           ((<undefinedtype>)var4).L$1 = var0;
                        } catch (Throwable var446) {
                           var10000 = var446;
                           var10001 = false;
                           break label4126;
                        }

                        var453 = var0;

                        try {
                           ((<undefinedtype>)var4).L$2 = var5;
                        } catch (Throwable var447) {
                           var10000 = var447;
                           var10001 = false;
                           break label4126;
                        }

                        var453 = var0;

                        try {
                           ((<undefinedtype>)var4).label = 2;
                        } catch (Throwable var448) {
                           var10000 = var448;
                           var10001 = false;
                           break label4126;
                        }

                        var453 = var0;

                        try {
                           if (var1.send(var7, (Continuation)var4) == var6) {
                              return var6;
                           }
                        } catch (Throwable var449) {
                           var10000 = var449;
                           var10001 = false;
                           break label4126;
                        }
                     }
                  }
               }

               var451 = var10000;
               break label4117;
            }

            var453 = var0;

            try {
               Unit var454 = Unit.INSTANCE;
            } catch (Throwable var427) {
               var10000 = var427;
               var10001 = false;
               break label4126;
            }

            ChannelsKt.cancelConsumed(var0, (Throwable)null);
            return var1;
         }

         var451 = var10000;
         var0 = var453;
      }

      try {
         throw var451;
      } finally {
         ChannelsKt.cancelConsumed(var0, var451);
      }
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object first(ReceiveChannel param0, Continuation param1) {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object firstOrNull(ReceiveChannel var0, Continuation var1) {
      Object var38;
      label410: {
         if (var1 instanceof <undefinedtype>) {
            <undefinedtype> var4 = (<undefinedtype>)var1;
            if ((var4.label & Integer.MIN_VALUE) != 0) {
               var4.label += Integer.MIN_VALUE;
               var38 = var4;
               break label410;
            }
         }

         var38 = new ContinuationImpl(var1) {
            Object L$0;
            Object L$1;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return ChannelsKt.firstOrNull((ReceiveChannel)null, (Continuation)this);
            }
         };
      }

      Throwable var37;
      ReceiveChannel var39;
      label404: {
         Throwable var10000;
         label413: {
            Object var40 = ((<undefinedtype>)var38).result;
            Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = ((<undefinedtype>)var38).label;
            ChannelIterator var5;
            boolean var10001;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var5 = (ChannelIterator)((<undefinedtype>)var38).L$1;
               var39 = (ReceiveChannel)((<undefinedtype>)var38).L$0;
               var0 = var39;

               try {
                  ResultKt.throwOnFailure(var40);
               } catch (Throwable var36) {
                  var10000 = var36;
                  var10001 = false;
                  break label413;
               }
            } else {
               ResultKt.throwOnFailure(var40);

               try {
                  var5 = var0.iterator();
                  ((<undefinedtype>)var38).L$0 = var0;
                  ((<undefinedtype>)var38).L$1 = var5;
                  ((<undefinedtype>)var38).label = 1;
                  var40 = var5.hasNext((Continuation)var38);
               } catch (Throwable var34) {
                  var39 = var0;
                  var37 = var34;
                  break label404;
               }

               if (var40 == var6) {
                  return var6;
               }

               var39 = var0;
            }

            var0 = var39;

            boolean var3;
            try {
               var3 = (Boolean)var40;
            } catch (Throwable var35) {
               var10000 = var35;
               var10001 = false;
               break label413;
            }

            if (!var3) {
               ChannelsKt.cancelConsumed(var39, (Throwable)null);
               return null;
            }

            var0 = var39;

            try {
               var40 = var5.next();
            } catch (Throwable var33) {
               var10000 = var33;
               var10001 = false;
               break label413;
            }

            ChannelsKt.cancelConsumed(var39, (Throwable)null);
            return var40;
         }

         Throwable var41 = var10000;
         var39 = var0;
         var37 = var41;
      }

      try {
         throw var37;
      } finally {
         ChannelsKt.cancelConsumed(var39, var37);
      }
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final ReceiveChannel flatMap(ReceiveChannel var0, CoroutineContext var1, Function2 var2) {
      return ProduceKt.produce$default((CoroutineScope)GlobalScope.INSTANCE, var1, 0, (CoroutineStart)null, ChannelsKt.consumes(var0), (Function2)(new Function2<ProducerScope<? super R>, Continuation<? super Unit>, Object>(var0, var2, (Continuation)null) {
         final ReceiveChannel<E> $this_flatMap;
         final Function2<E, Continuation<? super ReceiveChannel<? extends R>>, Object> $transform;
         private Object L$0;
         Object L$1;
         int label;

         {
            this.$this_flatMap = var1;
            this.$transform = var2;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$this_flatMap, this.$transform, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(ProducerScope<? super R> var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            ProducerScope var4;
            ProducerScope var6;
            ChannelIterator var7;
            ReceiveChannel var8;
            ChannelIterator var9;
            SendChannel var10;
            Continuation var11;
            Object var13;
            <undefinedtype> var14;
            Continuation var15;
            Object var16;
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     if (var2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     ChannelIterator var5 = (ChannelIterator)this.L$1;
                     var4 = (ProducerScope)this.L$0;
                     ResultKt.throwOnFailure(var1);
                     var9 = var5;
                     var14 = this;
                  } else {
                     var7 = (ChannelIterator)this.L$1;
                     var6 = (ProducerScope)this.L$0;
                     ResultKt.throwOnFailure(var1);
                     var14 = this;
                     var13 = var3;
                     var8 = (ReceiveChannel)var1;
                     var10 = (SendChannel)var6;
                     var11 = (Continuation)this;
                     this.L$0 = var6;
                     this.L$1 = var7;
                     this.label = 3;
                     if (ChannelsKt.toChannel(var8, var10, var11) == var13) {
                        return var13;
                     }

                     var3 = var13;
                     var9 = var7;
                     var4 = var6;
                  }

                  var15 = (Continuation)var14;
                  var14.L$0 = var4;
                  var14.L$1 = var9;
                  var14.label = 1;
                  var16 = var9.hasNext(var15);
                  if (var16 == var3) {
                     return var3;
                  }

                  var7 = var9;
                  var1 = var16;
                  var6 = var4;
               } else {
                  var7 = (ChannelIterator)this.L$1;
                  var6 = (ProducerScope)this.L$0;
                  ResultKt.throwOnFailure(var1);
                  var14 = this;
               }
            } else {
               ResultKt.throwOnFailure(var1);
               var4 = (ProducerScope)this.L$0;
               var9 = this.$this_flatMap.iterator();
               var14 = this;
               var15 = (Continuation)this;
               this.L$0 = var4;
               this.L$1 = var9;
               this.label = 1;
               var16 = var9.hasNext(var15);
               if (var16 == var3) {
                  return var3;
               }

               var7 = var9;
               var1 = var16;
               var6 = var4;
            }

            while((Boolean)var1) {
               var13 = var7.next();
               Function2 var12 = var14.$transform;
               var14.L$0 = var6;
               var14.L$1 = var7;
               var14.label = 2;
               Object var17 = var12.invoke(var13, var14);
               var13 = var3;
               if (var17 == var3) {
                  return var3;
               }

               var8 = (ReceiveChannel)var17;
               var10 = (SendChannel)var6;
               var11 = (Continuation)var14;
               var14.L$0 = var6;
               var14.L$1 = var7;
               var14.label = 3;
               if (ChannelsKt.toChannel(var8, var10, var11) == var13) {
                  return var13;
               }

               var3 = var13;
               var4 = var6;
               var15 = (Continuation)var14;
               var14.L$0 = var4;
               var14.L$1 = var7;
               var14.label = 1;
               var16 = var7.hasNext(var15);
               if (var16 == var3) {
                  return var3;
               }

               var7 = var7;
               var1 = var16;
               var6 = var4;
            }

            return Unit.INSTANCE;
         }
      }), 6, (Object)null);
   }

   // $FF: synthetic method
   public static ReceiveChannel flatMap$default(ReceiveChannel var0, CoroutineContext var1, Function2 var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = (CoroutineContext)Dispatchers.getUnconfined();
      }

      return ChannelsKt.flatMap(var0, var1, var2);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object indexOf(ReceiveChannel param0, Object param1, Continuation param2) {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object last(ReceiveChannel var0, Continuation var1) {
      Object var513;
      label4677: {
         if (var1 instanceof <undefinedtype>) {
            <undefinedtype> var3 = (<undefinedtype>)var1;
            if ((var3.label & Integer.MIN_VALUE) != 0) {
               var3.label += Integer.MIN_VALUE;
               var513 = var3;
               break label4677;
            }
         }

         var513 = new ContinuationImpl(var1) {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return ChannelsKt.last((ReceiveChannel)null, (Continuation)this);
            }
         };
      }

      Throwable var514;
      ReceiveChannel var516;
      label4672: {
         Throwable var10000;
         label4680: {
            boolean var10001;
            label4686: {
               Object var7;
               label4668: {
                  label4667: {
                     label4666: {
                        Object var5 = ((<undefinedtype>)var513).result;
                        Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int var2 = ((<undefinedtype>)var513).label;
                        ChannelIterator var4;
                        Object var517;
                        Object var6;
                        ChannelIterator var518;
                        if (var2 != 0) {
                           if (var2 != 1) {
                              if (var2 != 2) {
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }

                              var7 = ((<undefinedtype>)var513).L$2;
                              var4 = (ChannelIterator)((<undefinedtype>)var513).L$1;
                              var0 = (ReceiveChannel)((<undefinedtype>)var513).L$0;
                              var516 = var0;

                              try {
                                 ResultKt.throwOnFailure(var5);
                              } catch (Throwable var508) {
                                 var10000 = var508;
                                 var10001 = false;
                                 break label4666;
                              }

                              var6 = var5;
                              var516 = var0;

                              try {
                                 if (!(Boolean)var6) {
                                    break label4668;
                                 }
                              } catch (Throwable var507) {
                                 var10000 = var507;
                                 var10001 = false;
                                 break label4666;
                              }

                              var516 = var0;

                              try {
                                 var6 = var4.next();
                              } catch (Throwable var506) {
                                 var10000 = var506;
                                 var10001 = false;
                                 break label4666;
                              }

                              var518 = var4;
                              var517 = var6;
                           } else {
                              var4 = (ChannelIterator)((<undefinedtype>)var513).L$1;
                              var0 = (ReceiveChannel)((<undefinedtype>)var513).L$0;
                              var516 = var0;

                              try {
                                 ResultKt.throwOnFailure(var5);
                              } catch (Throwable var494) {
                                 var10000 = var494;
                                 var10001 = false;
                                 break label4680;
                              }

                              var516 = var0;

                              try {
                                 if (!(Boolean)var5) {
                                    break label4686;
                                 }
                              } catch (Throwable var509) {
                                 var10000 = var509;
                                 var10001 = false;
                                 break label4680;
                              }

                              var516 = var0;

                              try {
                                 var6 = var4.next();
                              } catch (Throwable var510) {
                                 var10000 = var510;
                                 var10001 = false;
                                 break label4680;
                              }

                              var518 = var4;
                              var517 = var6;
                           }
                        } else {
                           ResultKt.throwOnFailure(var5);
                           var516 = var0;

                           try {
                              var4 = var0.iterator();
                           } catch (Throwable var505) {
                              var10000 = var505;
                              var10001 = false;
                              break label4667;
                           }

                           var516 = var0;

                           try {
                              ((<undefinedtype>)var513).L$0 = var0;
                           } catch (Throwable var504) {
                              var10000 = var504;
                              var10001 = false;
                              break label4667;
                           }

                           var516 = var0;

                           try {
                              ((<undefinedtype>)var513).L$1 = var4;
                           } catch (Throwable var503) {
                              var10000 = var503;
                              var10001 = false;
                              break label4667;
                           }

                           var516 = var0;

                           try {
                              ((<undefinedtype>)var513).label = 1;
                           } catch (Throwable var502) {
                              var10000 = var502;
                              var10001 = false;
                              break label4667;
                           }

                           var516 = var0;

                           try {
                              var5 = var4.hasNext((Continuation)var513);
                           } catch (Throwable var501) {
                              var10000 = var501;
                              var10001 = false;
                              break label4667;
                           }

                           if (var5 == var8) {
                              return var8;
                           }

                           var516 = var0;

                           try {
                              if (!(Boolean)var5) {
                                 break label4686;
                              }
                           } catch (Throwable var495) {
                              var10000 = var495;
                              var10001 = false;
                              break label4680;
                           }

                           var516 = var0;

                           try {
                              var6 = var4.next();
                           } catch (Throwable var491) {
                              var10000 = var491;
                              var10001 = false;
                              break label4680;
                           }

                           var518 = var4;
                           var517 = var6;
                        }

                        while(true) {
                           var516 = var0;

                           try {
                              ((<undefinedtype>)var513).L$0 = var0;
                           } catch (Throwable var500) {
                              var10000 = var500;
                              var10001 = false;
                              break label4667;
                           }

                           var516 = var0;

                           try {
                              ((<undefinedtype>)var513).L$1 = var518;
                           } catch (Throwable var499) {
                              var10000 = var499;
                              var10001 = false;
                              break label4667;
                           }

                           var516 = var0;

                           try {
                              ((<undefinedtype>)var513).L$2 = var517;
                           } catch (Throwable var498) {
                              var10000 = var498;
                              var10001 = false;
                              break label4667;
                           }

                           var516 = var0;

                           try {
                              ((<undefinedtype>)var513).label = 2;
                           } catch (Throwable var497) {
                              var10000 = var497;
                              var10001 = false;
                              break label4667;
                           }

                           var516 = var0;

                           try {
                              var6 = var518.hasNext((Continuation)var513);
                           } catch (Throwable var496) {
                              var10000 = var496;
                              var10001 = false;
                              break label4667;
                           }

                           if (var6 == var8) {
                              return var8;
                           }

                           var7 = var517;
                           var4 = var518;
                           var516 = var0;

                           try {
                              if (!(Boolean)var6) {
                                 break label4668;
                              }
                           } catch (Throwable var511) {
                              var10000 = var511;
                              var10001 = false;
                              break;
                           }

                           var516 = var0;

                           try {
                              var6 = var4.next();
                           } catch (Throwable var512) {
                              var10000 = var512;
                              var10001 = false;
                              break;
                           }

                           var518 = var518;
                           var517 = var6;
                        }
                     }

                     var514 = var10000;
                     break label4672;
                  }

                  var514 = var10000;
                  break label4672;
               }

               ChannelsKt.cancelConsumed(var0, (Throwable)null);
               return var7;
            }

            var516 = var0;

            NoSuchElementException var515;
            try {
               var515 = new NoSuchElementException;
            } catch (Throwable var493) {
               var10000 = var493;
               var10001 = false;
               break label4680;
            }

            var516 = var0;

            try {
               var515.<init>("ReceiveChannel is empty.");
            } catch (Throwable var492) {
               var10000 = var492;
               var10001 = false;
               break label4680;
            }

            var516 = var0;

            label4551:
            try {
               throw var515;
            } catch (Throwable var490) {
               var10000 = var490;
               var10001 = false;
               break label4551;
            }
         }

         var514 = var10000;
      }

      try {
         throw var514;
      } finally {
         ChannelsKt.cancelConsumed(var516, var514);
      }
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object lastIndexOf(ReceiveChannel var0, Object var1, Continuation var2) {
      Object var316;
      label2888: {
         if (var2 instanceof <undefinedtype>) {
            <undefinedtype> var4 = (<undefinedtype>)var2;
            if ((var4.label & Integer.MIN_VALUE) != 0) {
               var4.label += Integer.MIN_VALUE;
               var316 = var4;
               break label2888;
            }
         }

         var316 = new ContinuationImpl(var2) {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return ChannelsKt.lastIndexOf((ReceiveChannel)null, (Object)null, (Continuation)this);
            }
         };
      }

      label2882: {
         Throwable var10000;
         label2891: {
            Ref.IntRef var7;
            boolean var10001;
            ReceiveChannel var315;
            label2880: {
               Object var318 = ((<undefinedtype>)var316).result;
               Object var10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var3 = ((<undefinedtype>)var316).label;
               Ref.IntRef var5;
               Object var6;
               ChannelIterator var8;
               Object var9;
               if (var3 != 0) {
                  if (var3 != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var8 = (ChannelIterator)((<undefinedtype>)var316).L$4;
                  var315 = (ReceiveChannel)((<undefinedtype>)var316).L$3;
                  var5 = (Ref.IntRef)((<undefinedtype>)var316).L$2;
                  var7 = (Ref.IntRef)((<undefinedtype>)var316).L$1;
                  var9 = ((<undefinedtype>)var316).L$0;
                  var0 = var315;

                  try {
                     ResultKt.throwOnFailure(var318);
                  } catch (Throwable var308) {
                     var10000 = var308;
                     var10001 = false;
                     break label2891;
                  }

                  var6 = var316;
                  var316 = var9;
                  var0 = var315;

                  try {
                     if (!(Boolean)var318) {
                        break label2880;
                     }
                  } catch (Throwable var310) {
                     var10000 = var310;
                     var10001 = false;
                     break label2891;
                  }

                  var0 = var315;

                  label2893: {
                     try {
                        if (!Intrinsics.areEqual(var316, var8.next())) {
                           break label2893;
                        }
                     } catch (Throwable var309) {
                        var10000 = var309;
                        var10001 = false;
                        break label2891;
                     }

                     var0 = var315;

                     try {
                        var7.element = var5.element;
                     } catch (Throwable var307) {
                        var10000 = var307;
                        var10001 = false;
                        break label2891;
                     }
                  }

                  var0 = var315;

                  try {
                     ++var5.element;
                  } catch (Throwable var306) {
                     var10000 = var306;
                     var10001 = false;
                     break label2891;
                  }

                  var318 = var9;
               } else {
                  ResultKt.throwOnFailure(var318);
                  var7 = new Ref.IntRef();
                  var7.element = -1;
                  new Ref.IntRef();

                  try {
                     var8 = var0.iterator();
                  } finally {
                     break label2882;
                  }

               }

               while(true) {
                  var0 = var315;

                  try {
                     ((<undefinedtype>)var6).L$0 = var318;
                  } catch (Throwable var305) {
                     var10000 = var305;
                     var10001 = false;
                     break label2891;
                  }

                  var0 = var315;

                  try {
                     ((<undefinedtype>)var6).L$1 = var7;
                  } catch (Throwable var304) {
                     var10000 = var304;
                     var10001 = false;
                     break label2891;
                  }

                  var0 = var315;

                  try {
                     ((<undefinedtype>)var6).L$2 = var5;
                  } catch (Throwable var303) {
                     var10000 = var303;
                     var10001 = false;
                     break label2891;
                  }

                  var0 = var315;

                  try {
                     ((<undefinedtype>)var6).L$3 = var315;
                  } catch (Throwable var302) {
                     var10000 = var302;
                     var10001 = false;
                     break label2891;
                  }

                  var0 = var315;

                  try {
                     ((<undefinedtype>)var6).L$4 = var8;
                  } catch (Throwable var301) {
                     var10000 = var301;
                     var10001 = false;
                     break label2891;
                  }

                  var0 = var315;

                  try {
                     ((<undefinedtype>)var6).label = 1;
                  } catch (Throwable var300) {
                     var10000 = var300;
                     var10001 = false;
                     break label2891;
                  }

                  var0 = var315;

                  try {
                     var9 = var8.hasNext((Continuation)var6);
                  } catch (Throwable var299) {
                     var10000 = var299;
                     var10001 = false;
                     break label2891;
                  }

                  if (var9 == var10) {
                     return var10;
                  }

                  var316 = var318;
                  var318 = var9;
                  var0 = var315;

                  try {
                     if (!(Boolean)var318) {
                        break;
                     }
                  } catch (Throwable var311) {
                     var10000 = var311;
                     var10001 = false;
                     break label2891;
                  }

                  var0 = var315;

                  label2896: {
                     try {
                        if (!Intrinsics.areEqual(var316, var8.next())) {
                           break label2896;
                        }
                     } catch (Throwable var312) {
                        var10000 = var312;
                        var10001 = false;
                        break label2891;
                     }

                     var0 = var315;

                     try {
                        var7.element = var5.element;
                     } catch (Throwable var313) {
                        var10000 = var313;
                        var10001 = false;
                        break label2891;
                     }
                  }

                  var0 = var315;

                  try {
                     ++var5.element;
                  } catch (Throwable var314) {
                     var10000 = var314;
                     var10001 = false;
                     break label2891;
                  }

                  var318 = var316;
               }
            }

            var0 = var315;

            try {
               Unit var317 = Unit.INSTANCE;
            } catch (Throwable var297) {
               var10000 = var297;
               var10001 = false;
               break label2891;
            }

            ChannelsKt.cancelConsumed(var315, (Throwable)null);
            return Boxing.boxInt(var7.element);
         }

         var1 = var10000;
      }

      try {
         throw var1;
      } finally {
         ChannelsKt.cancelConsumed(var0, (Throwable)var1);
      }
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object lastOrNull(ReceiveChannel var0, Continuation var1) {
      Object var352;
      label3350: {
         if (var1 instanceof <undefinedtype>) {
            <undefinedtype> var4 = (<undefinedtype>)var1;
            if ((var4.label & Integer.MIN_VALUE) != 0) {
               var4.label += Integer.MIN_VALUE;
               var352 = var4;
               break label3350;
            }
         }

         var352 = new ContinuationImpl(var1) {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return ChannelsKt.lastOrNull((ReceiveChannel)null, (Continuation)this);
            }
         };
      }

      Throwable var353;
      ReceiveChannel var354;
      label3344: {
         Throwable var10000;
         label3343: {
            Object var8;
            label3342: {
               label3341: {
                  label3340: {
                     ChannelIterator var5;
                     Object var7;
                     Object var9;
                     boolean var10001;
                     Object var355;
                     ChannelIterator var356;
                     label3353: {
                        Object var6 = ((<undefinedtype>)var352).result;
                        var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int var2 = ((<undefinedtype>)var352).label;
                        if (var2 != 0) {
                           if (var2 != 1) {
                              if (var2 != 2) {
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }

                              var8 = ((<undefinedtype>)var352).L$2;
                              var5 = (ChannelIterator)((<undefinedtype>)var352).L$1;
                              var0 = (ReceiveChannel)((<undefinedtype>)var352).L$0;
                              var354 = var0;

                              try {
                                 ResultKt.throwOnFailure(var6);
                              } catch (Throwable var349) {
                                 var10000 = var349;
                                 var10001 = false;
                                 break label3340;
                              }

                              var7 = var6;
                              var354 = var0;

                              try {
                                 if (!(Boolean)var7) {
                                    break label3342;
                                 }
                              } catch (Throwable var348) {
                                 var10000 = var348;
                                 var10001 = false;
                                 break label3340;
                              }

                              var354 = var0;

                              try {
                                 var7 = var5.next();
                              } catch (Throwable var347) {
                                 var10000 = var347;
                                 var10001 = false;
                                 break label3340;
                              }

                              var356 = var5;
                              var355 = var7;
                              break label3353;
                           }

                           var5 = (ChannelIterator)((<undefinedtype>)var352).L$1;
                           var0 = (ReceiveChannel)((<undefinedtype>)var352).L$0;
                           var354 = var0;

                           try {
                              ResultKt.throwOnFailure(var6);
                           } catch (Throwable var336) {
                              var10000 = var336;
                              var10001 = false;
                              break label3343;
                           }
                        } else {
                           ResultKt.throwOnFailure(var6);
                           var354 = var0;

                           try {
                              var5 = var0.iterator();
                           } catch (Throwable var346) {
                              var10000 = var346;
                              var10001 = false;
                              break label3341;
                           }

                           var354 = var0;

                           try {
                              ((<undefinedtype>)var352).L$0 = var0;
                           } catch (Throwable var345) {
                              var10000 = var345;
                              var10001 = false;
                              break label3341;
                           }

                           var354 = var0;

                           try {
                              ((<undefinedtype>)var352).L$1 = var5;
                           } catch (Throwable var344) {
                              var10000 = var344;
                              var10001 = false;
                              break label3341;
                           }

                           var354 = var0;

                           try {
                              ((<undefinedtype>)var352).label = 1;
                           } catch (Throwable var343) {
                              var10000 = var343;
                              var10001 = false;
                              break label3341;
                           }

                           var354 = var0;

                           try {
                              var6 = var5.hasNext((Continuation)var352);
                           } catch (Throwable var342) {
                              var10000 = var342;
                              var10001 = false;
                              break label3341;
                           }

                           if (var6 == var9) {
                              return var9;
                           }
                        }

                        var354 = var0;

                        boolean var3;
                        try {
                           var3 = (Boolean)var6;
                        } catch (Throwable var335) {
                           var10000 = var335;
                           var10001 = false;
                           break label3343;
                        }

                        if (!var3) {
                           ChannelsKt.cancelConsumed(var0, (Throwable)null);
                           return null;
                        }

                        var354 = var0;

                        try {
                           var7 = var5.next();
                        } catch (Throwable var334) {
                           var10000 = var334;
                           var10001 = false;
                           break label3343;
                        }

                        var356 = var5;
                        var355 = var7;
                     }

                     while(true) {
                        var354 = var0;

                        try {
                           ((<undefinedtype>)var352).L$0 = var0;
                        } catch (Throwable var341) {
                           var10000 = var341;
                           var10001 = false;
                           break label3341;
                        }

                        var354 = var0;

                        try {
                           ((<undefinedtype>)var352).L$1 = var356;
                        } catch (Throwable var340) {
                           var10000 = var340;
                           var10001 = false;
                           break label3341;
                        }

                        var354 = var0;

                        try {
                           ((<undefinedtype>)var352).L$2 = var355;
                        } catch (Throwable var339) {
                           var10000 = var339;
                           var10001 = false;
                           break label3341;
                        }

                        var354 = var0;

                        try {
                           ((<undefinedtype>)var352).label = 2;
                        } catch (Throwable var338) {
                           var10000 = var338;
                           var10001 = false;
                           break label3341;
                        }

                        var354 = var0;

                        try {
                           var7 = var356.hasNext((Continuation)var352);
                        } catch (Throwable var337) {
                           var10000 = var337;
                           var10001 = false;
                           break label3341;
                        }

                        if (var7 == var9) {
                           return var9;
                        }

                        var8 = var355;
                        var5 = var356;
                        var354 = var0;

                        try {
                           if (!(Boolean)var7) {
                              break label3342;
                           }
                        } catch (Throwable var350) {
                           var10000 = var350;
                           var10001 = false;
                           break;
                        }

                        var354 = var0;

                        try {
                           var7 = var5.next();
                        } catch (Throwable var351) {
                           var10000 = var351;
                           var10001 = false;
                           break;
                        }

                        var356 = var356;
                        var355 = var7;
                     }
                  }

                  var353 = var10000;
                  break label3344;
               }

               var353 = var10000;
               break label3344;
            }

            ChannelsKt.cancelConsumed(var0, (Throwable)null);
            return var8;
         }

         var353 = var10000;
      }

      try {
         throw var353;
      } finally {
         ChannelsKt.cancelConsumed(var354, var353);
      }
   }

   public static final <E, R> ReceiveChannel<R> map(ReceiveChannel<? extends E> var0, CoroutineContext var1, Function2<? super E, ? super Continuation<? super R>, ? extends Object> var2) {
      return ProduceKt.produce$default((CoroutineScope)GlobalScope.INSTANCE, var1, 0, (CoroutineStart)null, ChannelsKt.consumes(var0), (Function2)(new Function2<ProducerScope<? super R>, Continuation<? super Unit>, Object>(var0, var2, (Continuation)null) {
         final ReceiveChannel<E> $this_map;
         final Function2<E, Continuation<? super R>, Object> $transform;
         private Object L$0;
         Object L$1;
         Object L$2;
         Object L$3;
         Object L$4;
         int label;

         {
            this.$this_map = var1;
            this.$transform = var2;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$this_map, this.$transform, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(ProducerScope<? super R> var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            ReceiveChannel var3;
            Throwable var1376;
            label12229: {
               Throwable var10000;
               label12232: {
                  ReceiveChannel var5;
                  boolean var10001;
                  label12227: {
                     ReceiveChannel var1382;
                     label12226: {
                        Object var11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int var2 = this.label;
                        ChannelIterator var4;
                        <undefinedtype> var6;
                        ProducerScope var7;
                        ProducerScope var9;
                        ReceiveChannel var1375;
                        <undefinedtype> var1377;
                        Function2 var1378;
                        ProducerScope var1379;
                        Function2 var1381;
                        ChannelIterator var1383;
                        <undefinedtype> var1384;
                        Object var1385;
                        if (var2 != 0) {
                           if (var2 != 1) {
                              if (var2 != 2) {
                                 if (var2 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                 }

                                 var4 = (ChannelIterator)this.L$3;
                                 var5 = (ReceiveChannel)this.L$2;
                                 Function2 var8 = (Function2)this.L$1;
                                 var7 = (ProducerScope)this.L$0;
                                 var3 = var5;

                                 try {
                                    ResultKt.throwOnFailure(var1);
                                 } catch (Throwable var1345) {
                                    var10000 = var1345;
                                    var10001 = false;
                                    break label12232;
                                 }

                                 var6 = this;
                                 var1375 = var5;
                                 var1378 = var8;
                              } else {
                                 var9 = (ProducerScope)this.L$4;
                                 var1383 = (ChannelIterator)this.L$3;
                                 var3 = (ReceiveChannel)this.L$2;
                                 var1381 = (Function2)this.L$1;
                                 var1379 = (ProducerScope)this.L$0;
                                 var1382 = var3;

                                 try {
                                    ResultKt.throwOnFailure(var1);
                                 } catch (Throwable var1355) {
                                    var10000 = var1355;
                                    var10001 = false;
                                    break label12226;
                                 }

                                 var1377 = this;
                                 var1382 = var3;

                                 try {
                                    var1377.L$0 = var1379;
                                 } catch (Throwable var1354) {
                                    var10000 = var1354;
                                    var10001 = false;
                                    break label12226;
                                 }

                                 var1382 = var3;

                                 try {
                                    var1377.L$1 = var1381;
                                 } catch (Throwable var1353) {
                                    var10000 = var1353;
                                    var10001 = false;
                                    break label12226;
                                 }

                                 var1382 = var3;

                                 try {
                                    var1377.L$2 = var3;
                                 } catch (Throwable var1352) {
                                    var10000 = var1352;
                                    var10001 = false;
                                    break label12226;
                                 }

                                 var1382 = var3;

                                 try {
                                    var1377.L$3 = var1383;
                                 } catch (Throwable var1351) {
                                    var10000 = var1351;
                                    var10001 = false;
                                    break label12226;
                                 }

                                 var1382 = var3;

                                 try {
                                    var1377.L$4 = null;
                                 } catch (Throwable var1350) {
                                    var10000 = var1350;
                                    var10001 = false;
                                    break label12226;
                                 }

                                 var1382 = var3;

                                 try {
                                    var1377.label = 3;
                                 } catch (Throwable var1349) {
                                    var10000 = var1349;
                                    var10001 = false;
                                    break label12226;
                                 }

                                 var1382 = var3;

                                 try {
                                    var1 = var9.send(var1, var1377);
                                 } catch (Throwable var1348) {
                                    var10000 = var1348;
                                    var10001 = false;
                                    break label12226;
                                 }

                                 if (var1 == var11) {
                                    return var11;
                                 }

                                 var1375 = var3;
                                 var7 = var1379;
                                 var4 = var1383;
                                 var1378 = var1381;
                                 var6 = this;
                              }

                              var3 = var1375;

                              try {
                                 var6.L$0 = var7;
                              } catch (Throwable var1335) {
                                 var10000 = var1335;
                                 var10001 = false;
                                 break label12232;
                              }

                              var3 = var1375;

                              try {
                                 var6.L$1 = var1378;
                              } catch (Throwable var1334) {
                                 var10000 = var1334;
                                 var10001 = false;
                                 break label12232;
                              }

                              var3 = var1375;

                              try {
                                 var6.L$2 = var1375;
                              } catch (Throwable var1333) {
                                 var10000 = var1333;
                                 var10001 = false;
                                 break label12232;
                              }

                              var3 = var1375;

                              try {
                                 var6.L$3 = var4;
                              } catch (Throwable var1332) {
                                 var10000 = var1332;
                                 var10001 = false;
                                 break label12232;
                              }

                              var3 = var1375;

                              try {
                                 var6.label = 1;
                              } catch (Throwable var1331) {
                                 var10000 = var1331;
                                 var10001 = false;
                                 break label12232;
                              }

                              var3 = var1375;

                              try {
                                 var1385 = var4.hasNext(var6);
                              } catch (Throwable var1330) {
                                 var10000 = var1330;
                                 var10001 = false;
                                 break label12232;
                              }

                              if (var1385 == var11) {
                                 return var11;
                              }

                              var1384 = var6;
                              var1381 = var1378;
                              var5 = var1375;
                           } else {
                              var4 = (ChannelIterator)this.L$3;
                              var5 = (ReceiveChannel)this.L$2;
                              var1381 = (Function2)this.L$1;
                              var7 = (ProducerScope)this.L$0;
                              var3 = var5;

                              try {
                                 ResultKt.throwOnFailure(var1);
                              } catch (Throwable var1346) {
                                 var10000 = var1346;
                                 var10001 = false;
                                 break label12232;
                              }

                              var1384 = this;
                              var1385 = var1;
                           }
                        } else {
                           ResultKt.throwOnFailure(var1);
                           var7 = (ProducerScope)this.L$0;
                           var1375 = this.$this_map;
                           var1378 = this.$transform;
                           var3 = var1375;

                           try {
                              var4 = var1375.iterator();
                           } catch (Throwable var1344) {
                              var10000 = var1344;
                              var10001 = false;
                              break label12232;
                           }

                           var6 = this;
                           var3 = var1375;

                           try {
                              var6.L$0 = var7;
                           } catch (Throwable var1363) {
                              var10000 = var1363;
                              var10001 = false;
                              break label12232;
                           }

                           var3 = var1375;

                           try {
                              var6.L$1 = var1378;
                           } catch (Throwable var1364) {
                              var10000 = var1364;
                              var10001 = false;
                              break label12232;
                           }

                           var3 = var1375;

                           try {
                              var6.L$2 = var1375;
                           } catch (Throwable var1365) {
                              var10000 = var1365;
                              var10001 = false;
                              break label12232;
                           }

                           var3 = var1375;

                           try {
                              var6.L$3 = var4;
                           } catch (Throwable var1366) {
                              var10000 = var1366;
                              var10001 = false;
                              break label12232;
                           }

                           var3 = var1375;

                           try {
                              var6.label = 1;
                           } catch (Throwable var1367) {
                              var10000 = var1367;
                              var10001 = false;
                              break label12232;
                           }

                           var3 = var1375;

                           try {
                              var1385 = var4.hasNext(var6);
                           } catch (Throwable var1368) {
                              var10000 = var1368;
                              var10001 = false;
                              break label12232;
                           }

                           if (var1385 == var11) {
                              return var11;
                           }

                           var1384 = this;
                           var1381 = var1378;
                           var5 = var1375;
                        }

                        while(true) {
                           var3 = var5;

                           try {
                              if (!(Boolean)var1385) {
                                 break label12227;
                              }
                           } catch (Throwable var1347) {
                              var10000 = var1347;
                              var10001 = false;
                              break label12232;
                           }

                           var3 = var5;

                           try {
                              var1 = var4.next();
                           } catch (Throwable var1343) {
                              var10000 = var1343;
                              var10001 = false;
                              break label12232;
                           }

                           var3 = var5;

                           try {
                              var1384.L$0 = var7;
                           } catch (Throwable var1342) {
                              var10000 = var1342;
                              var10001 = false;
                              break label12232;
                           }

                           var3 = var5;

                           try {
                              var1384.L$1 = var1381;
                           } catch (Throwable var1341) {
                              var10000 = var1341;
                              var10001 = false;
                              break label12232;
                           }

                           var3 = var5;

                           try {
                              var1384.L$2 = var5;
                           } catch (Throwable var1340) {
                              var10000 = var1340;
                              var10001 = false;
                              break label12232;
                           }

                           var3 = var5;

                           try {
                              var1384.L$3 = var4;
                           } catch (Throwable var1339) {
                              var10000 = var1339;
                              var10001 = false;
                              break label12232;
                           }

                           var3 = var5;

                           try {
                              var1384.L$4 = var7;
                           } catch (Throwable var1338) {
                              var10000 = var1338;
                              var10001 = false;
                              break label12232;
                           }

                           var3 = var5;

                           try {
                              var1384.label = 2;
                           } catch (Throwable var1337) {
                              var10000 = var1337;
                              var10001 = false;
                              break label12232;
                           }

                           var3 = var5;

                           try {
                              var1 = var1381.invoke(var1, var1384);
                           } catch (Throwable var1336) {
                              var10000 = var1336;
                              var10001 = false;
                              break label12232;
                           }

                           if (var1 == var11) {
                              return var11;
                           }

                           var3 = var5;
                           ChannelIterator var10 = var4;
                           var9 = var7;
                           var1377 = var1384;
                           var1379 = var7;
                           var1383 = var10;
                           var1382 = var3;

                           try {
                              var1377.L$0 = var1379;
                           } catch (Throwable var1356) {
                              var10000 = var1356;
                              var10001 = false;
                              break;
                           }

                           var1382 = var3;

                           try {
                              var1377.L$1 = var1381;
                           } catch (Throwable var1357) {
                              var10000 = var1357;
                              var10001 = false;
                              break;
                           }

                           var1382 = var3;

                           try {
                              var1377.L$2 = var3;
                           } catch (Throwable var1358) {
                              var10000 = var1358;
                              var10001 = false;
                              break;
                           }

                           var1382 = var3;

                           try {
                              var1377.L$3 = var1383;
                           } catch (Throwable var1359) {
                              var10000 = var1359;
                              var10001 = false;
                              break;
                           }

                           var1382 = var3;

                           try {
                              var1377.L$4 = null;
                           } catch (Throwable var1360) {
                              var10000 = var1360;
                              var10001 = false;
                              break;
                           }

                           var1382 = var3;

                           try {
                              var1377.label = 3;
                           } catch (Throwable var1361) {
                              var10000 = var1361;
                              var10001 = false;
                              break;
                           }

                           var1382 = var3;

                           try {
                              var1 = var9.send(var1, var1377);
                           } catch (Throwable var1362) {
                              var10000 = var1362;
                              var10001 = false;
                              break;
                           }

                           if (var1 == var11) {
                              return var11;
                           }

                           var1375 = var3;
                           var7 = var1379;
                           <undefinedtype> var1386 = var1377;
                           var4 = var10;
                           var1378 = var1381;
                           var6 = var1386;
                           var3 = var1375;

                           try {
                              var6.L$0 = var7;
                           } catch (Throwable var1369) {
                              var10000 = var1369;
                              var10001 = false;
                              break label12232;
                           }

                           var3 = var1375;

                           try {
                              var6.L$1 = var1378;
                           } catch (Throwable var1370) {
                              var10000 = var1370;
                              var10001 = false;
                              break label12232;
                           }

                           var3 = var1375;

                           try {
                              var6.L$2 = var1375;
                           } catch (Throwable var1371) {
                              var10000 = var1371;
                              var10001 = false;
                              break label12232;
                           }

                           var3 = var1375;

                           try {
                              var6.L$3 = var4;
                           } catch (Throwable var1372) {
                              var10000 = var1372;
                              var10001 = false;
                              break label12232;
                           }

                           var3 = var1375;

                           try {
                              var6.label = 1;
                           } catch (Throwable var1373) {
                              var10000 = var1373;
                              var10001 = false;
                              break label12232;
                           }

                           var3 = var1375;

                           try {
                              var1385 = var4.hasNext(var6);
                           } catch (Throwable var1374) {
                              var10000 = var1374;
                              var10001 = false;
                              break label12232;
                           }

                           if (var1385 == var11) {
                              return var11;
                           }

                           var1384 = var6;
                           var1381 = var1378;
                           var5 = var1375;
                        }
                     }

                     var1376 = var10000;
                     var3 = var1382;
                     break label12229;
                  }

                  var3 = var5;

                  try {
                     Unit var1380 = Unit.INSTANCE;
                  } catch (Throwable var1329) {
                     var10000 = var1329;
                     var10001 = false;
                     break label12232;
                  }

                  ChannelsKt.cancelConsumed(var5, (Throwable)null);
                  return Unit.INSTANCE;
               }

               var1376 = var10000;
            }

            try {
               throw var1376;
            } finally {
               ChannelsKt.cancelConsumed(var3, var1376);
            }
         }
      }), 6, (Object)null);
   }

   // $FF: synthetic method
   public static ReceiveChannel map$default(ReceiveChannel var0, CoroutineContext var1, Function2 var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = (CoroutineContext)Dispatchers.getUnconfined();
      }

      return ChannelsKt.map(var0, var1, var2);
   }

   public static final <E, R> ReceiveChannel<R> mapIndexed(ReceiveChannel<? extends E> var0, CoroutineContext var1, Function3<? super Integer, ? super E, ? super Continuation<? super R>, ? extends Object> var2) {
      return ProduceKt.produce$default((CoroutineScope)GlobalScope.INSTANCE, var1, 0, (CoroutineStart)null, ChannelsKt.consumes(var0), (Function2)(new Function2<ProducerScope<? super R>, Continuation<? super Unit>, Object>(var0, var2, (Continuation)null) {
         final ReceiveChannel<E> $this_mapIndexed;
         final Function3<Integer, E, Continuation<? super R>, Object> $transform;
         int I$0;
         private Object L$0;
         Object L$1;
         Object L$2;
         int label;

         {
            this.$this_mapIndexed = var1;
            this.$transform = var2;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$this_mapIndexed, this.$transform, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(ProducerScope<? super R> var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            ChannelIterator var4;
            ProducerScope var5;
            ChannelIterator var6;
            Continuation var8;
            <undefinedtype> var10;
            Continuation var13;
            Object var14;
            <undefinedtype> var15;
            <undefinedtype> var16;
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     if (var2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     var2 = this.I$0;
                     var4 = (ChannelIterator)this.L$1;
                     var5 = (ProducerScope)this.L$0;
                     ResultKt.throwOnFailure(var1);
                     var10 = this;
                  } else {
                     var2 = this.I$0;
                     ProducerScope var7 = (ProducerScope)this.L$2;
                     var6 = (ChannelIterator)this.L$1;
                     var5 = (ProducerScope)this.L$0;
                     ResultKt.throwOnFailure(var1);
                     var8 = (Continuation)this;
                     this.L$0 = var5;
                     this.L$1 = var6;
                     this.L$2 = null;
                     this.I$0 = var2;
                     this.label = 3;
                     if (var7.send(var1, var8) == var9) {
                        return var9;
                     }

                     var10 = this;
                     var4 = var6;
                  }

                  var13 = (Continuation)var10;
                  var10.L$0 = var5;
                  var10.L$1 = var4;
                  var10.I$0 = var2;
                  var10.label = 1;
                  var14 = var4.hasNext(var13);
                  if (var14 == var9) {
                     return var9;
                  }

                  var16 = var10;
                  var1 = var14;
                  var15 = var16;
               } else {
                  var2 = this.I$0;
                  var4 = (ChannelIterator)this.L$1;
                  var5 = (ProducerScope)this.L$0;
                  ResultKt.throwOnFailure(var1);
                  var15 = this;
               }
            } else {
               ResultKt.throwOnFailure(var1);
               var5 = (ProducerScope)this.L$0;
               var2 = 0;
               var4 = this.$this_mapIndexed.iterator();
               var13 = (Continuation)this;
               this.L$0 = var5;
               this.L$1 = var4;
               this.I$0 = var2;
               this.label = 1;
               var14 = var4.hasNext(var13);
               if (var14 == var9) {
                  return var9;
               }

               var1 = var14;
               var15 = this;
            }

            while((Boolean)var1) {
               Object var18 = var4.next();
               Function3 var11 = var15.$transform;
               int var3 = var2 + 1;
               Integer var17 = Boxing.boxInt(var2);
               var15.L$0 = var5;
               var15.L$1 = var4;
               var15.L$2 = var5;
               var15.I$0 = var3;
               var15.label = 2;
               var1 = var11.invoke(var17, var18, var15);
               if (var1 == var9) {
                  return var9;
               }

               var2 = var3;
               ChannelIterator var19 = var4;
               <undefinedtype> var12 = var15;
               var6 = var19;
               var8 = (Continuation)var12;
               var12.L$0 = var5;
               var12.L$1 = var6;
               var12.L$2 = null;
               var12.I$0 = var3;
               var12.label = 3;
               if (var5.send(var1, var8) == var9) {
                  return var9;
               }

               var10 = var12;
               var4 = var6;
               var13 = (Continuation)var10;
               var10.L$0 = var5;
               var10.L$1 = var4;
               var10.I$0 = var3;
               var10.label = 1;
               var14 = var4.hasNext(var13);
               if (var14 == var9) {
                  return var9;
               }

               var16 = var10;
               var1 = var14;
               var15 = var16;
            }

            return Unit.INSTANCE;
         }
      }), 6, (Object)null);
   }

   // $FF: synthetic method
   public static ReceiveChannel mapIndexed$default(ReceiveChannel var0, CoroutineContext var1, Function3 var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = (CoroutineContext)Dispatchers.getUnconfined();
      }

      return ChannelsKt.mapIndexed(var0, var1, var2);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final ReceiveChannel mapIndexedNotNull(ReceiveChannel var0, CoroutineContext var1, Function3 var2) {
      return ChannelsKt.filterNotNull(ChannelsKt.mapIndexed(var0, var1, var2));
   }

   // $FF: synthetic method
   public static ReceiveChannel mapIndexedNotNull$default(ReceiveChannel var0, CoroutineContext var1, Function3 var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = (CoroutineContext)Dispatchers.getUnconfined();
      }

      return ChannelsKt.mapIndexedNotNull(var0, var1, var2);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final ReceiveChannel mapNotNull(ReceiveChannel var0, CoroutineContext var1, Function2 var2) {
      return ChannelsKt.filterNotNull(ChannelsKt.map(var0, var1, var2));
   }

   // $FF: synthetic method
   public static ReceiveChannel mapNotNull$default(ReceiveChannel var0, CoroutineContext var1, Function2 var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = (CoroutineContext)Dispatchers.getUnconfined();
      }

      return ChannelsKt.mapNotNull(var0, var1, var2);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object maxWith(ReceiveChannel var0, Comparator var1, Continuation var2) {
      Object var540;
      label4977: {
         if (var2 instanceof <undefinedtype>) {
            <undefinedtype> var5 = (<undefinedtype>)var2;
            if ((var5.label & Integer.MIN_VALUE) != 0) {
               var5.label += Integer.MIN_VALUE;
               var540 = var5;
               break label4977;
            }
         }

         var540 = new ContinuationImpl(var2) {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return ChannelsKt.maxWith((ReceiveChannel)null, (Comparator)null, (Continuation)this);
            }
         };
      }

      Object var6;
      label4972: {
         Throwable var536;
         ReceiveChannel var538;
         label4971: {
            label4970: {
               Throwable var10000;
               ReceiveChannel var542;
               label4969: {
                  label4968: {
                     Object var8 = ((<undefinedtype>)var540).result;
                     Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     int var3 = ((<undefinedtype>)var540).label;
                     boolean var4;
                     Comparator var9;
                     Object var10;
                     boolean var10001;
                     Object var539;
                     ChannelIterator var543;
                     Comparator var544;
                     ChannelIterator var546;
                     if (var3 != 0) {
                        if (var3 != 1) {
                           if (var3 != 2) {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           var6 = ((<undefinedtype>)var540).L$3;
                           ChannelIterator var537 = (ChannelIterator)((<undefinedtype>)var540).L$2;
                           var0 = (ReceiveChannel)((<undefinedtype>)var540).L$1;
                           var9 = (Comparator)((<undefinedtype>)var540).L$0;

                           try {
                              ResultKt.throwOnFailure(var8);
                           } catch (Throwable var512) {
                              ReceiveChannel var541 = var0;
                              var536 = var512;
                              var538 = var541;
                              break label4971;
                           }

                           var10 = var8;
                           var546 = var537;
                           var539 = var7;
                           var542 = var0;

                           try {
                              if (!(Boolean)var10) {
                                 break label4972;
                              }
                           } catch (Throwable var533) {
                              var10000 = var533;
                              var10001 = false;
                              break label4969;
                           }

                           var542 = var0;

                           try {
                              var7 = var546.next();
                           } catch (Throwable var534) {
                              var10000 = var534;
                              var10001 = false;
                              break label4969;
                           }

                           var542 = var0;

                           try {
                              var3 = var9.compare(var6, var7);
                           } catch (Throwable var535) {
                              var10000 = var535;
                              var10001 = false;
                              break label4969;
                           }

                           if (var3 < 0) {
                              var6 = var7;
                           }
                        } else {
                           var543 = (ChannelIterator)((<undefinedtype>)var540).L$2;
                           var0 = (ReceiveChannel)((<undefinedtype>)var540).L$1;
                           var544 = (Comparator)((<undefinedtype>)var540).L$0;
                           var538 = var0;

                           try {
                              ResultKt.throwOnFailure(var8);
                           } catch (Throwable var530) {
                              var10000 = var530;
                              var10001 = false;
                              break label4968;
                           }

                           var538 = var0;

                           try {
                              var4 = (Boolean)var8;
                           } catch (Throwable var529) {
                              var10000 = var529;
                              var10001 = false;
                              break label4968;
                           }

                           if (!var4) {
                              break label4970;
                           }

                           var538 = var0;

                           try {
                              var8 = var543.next();
                           } catch (Throwable var528) {
                              var10000 = var528;
                              var10001 = false;
                              break label4968;
                           }

                           var9 = var544;
                           var6 = var8;
                           var546 = var543;
                           var539 = var7;
                        }
                     } else {
                        ResultKt.throwOnFailure(var8);
                        var542 = var0;

                        ChannelIterator var545;
                        try {
                           var545 = var0.iterator();
                        } catch (Throwable var527) {
                           var10000 = var527;
                           var10001 = false;
                           break label4969;
                        }

                        var542 = var0;

                        try {
                           ((<undefinedtype>)var540).L$0 = var1;
                        } catch (Throwable var526) {
                           var10000 = var526;
                           var10001 = false;
                           break label4969;
                        }

                        var542 = var0;

                        try {
                           ((<undefinedtype>)var540).L$1 = var0;
                        } catch (Throwable var525) {
                           var10000 = var525;
                           var10001 = false;
                           break label4969;
                        }

                        var542 = var0;

                        try {
                           ((<undefinedtype>)var540).L$2 = var545;
                        } catch (Throwable var524) {
                           var10000 = var524;
                           var10001 = false;
                           break label4969;
                        }

                        var542 = var0;

                        try {
                           ((<undefinedtype>)var540).label = 1;
                        } catch (Throwable var523) {
                           var10000 = var523;
                           var10001 = false;
                           break label4969;
                        }

                        var542 = var0;

                        try {
                           var8 = var545.hasNext((Continuation)var540);
                        } catch (Throwable var522) {
                           var10000 = var522;
                           var10001 = false;
                           break label4969;
                        }

                        if (var8 == var7) {
                           return var7;
                        }

                        var543 = var545;
                        var544 = var1;
                        var538 = var0;

                        try {
                           var4 = (Boolean)var8;
                        } catch (Throwable var531) {
                           var10000 = var531;
                           var10001 = false;
                           break label4968;
                        }

                        if (!var4) {
                           break label4970;
                        }

                        var538 = var0;

                        try {
                           var8 = var543.next();
                        } catch (Throwable var532) {
                           var10000 = var532;
                           var10001 = false;
                           break label4968;
                        }

                        var9 = var544;
                        var6 = var8;
                        var546 = var543;
                        var539 = var7;
                     }

                     while(true) {
                        var542 = var0;

                        try {
                           ((<undefinedtype>)var540).L$0 = var9;
                        } catch (Throwable var521) {
                           var10000 = var521;
                           var10001 = false;
                           break label4969;
                        }

                        var542 = var0;

                        try {
                           ((<undefinedtype>)var540).L$1 = var0;
                        } catch (Throwable var520) {
                           var10000 = var520;
                           var10001 = false;
                           break label4969;
                        }

                        var542 = var0;

                        try {
                           ((<undefinedtype>)var540).L$2 = var546;
                        } catch (Throwable var519) {
                           var10000 = var519;
                           var10001 = false;
                           break label4969;
                        }

                        var542 = var0;

                        try {
                           ((<undefinedtype>)var540).L$3 = var6;
                        } catch (Throwable var518) {
                           var10000 = var518;
                           var10001 = false;
                           break label4969;
                        }

                        var542 = var0;

                        try {
                           ((<undefinedtype>)var540).label = 2;
                        } catch (Throwable var517) {
                           var10000 = var517;
                           var10001 = false;
                           break label4969;
                        }

                        var542 = var0;

                        try {
                           var10 = var546.hasNext((Continuation)var540);
                        } catch (Throwable var516) {
                           var10000 = var516;
                           var10001 = false;
                           break label4969;
                        }

                        if (var10 == var539) {
                           return var539;
                        }

                        var542 = var0;

                        try {
                           if (!(Boolean)var10) {
                              break label4972;
                           }
                        } catch (Throwable var515) {
                           var10000 = var515;
                           var10001 = false;
                           break label4969;
                        }

                        var542 = var0;

                        try {
                           var7 = var546.next();
                        } catch (Throwable var514) {
                           var10000 = var514;
                           var10001 = false;
                           break label4969;
                        }

                        var542 = var0;

                        try {
                           var3 = var9.compare(var6, var7);
                        } catch (Throwable var513) {
                           var10000 = var513;
                           var10001 = false;
                           break label4969;
                        }

                        if (var3 < 0) {
                           var6 = var7;
                        }
                     }
                  }

                  var536 = var10000;
                  break label4971;
               }

               var536 = var10000;
               var538 = var542;
               break label4971;
            }

            ChannelsKt.cancelConsumed(var0, (Throwable)null);
            return null;
         }

         try {
            throw var536;
         } finally {
            ChannelsKt.cancelConsumed(var538, var536);
         }
      }

      ChannelsKt.cancelConsumed(var0, (Throwable)null);
      return var6;
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object minWith(ReceiveChannel var0, Comparator var1, Continuation var2) {
      Object var540;
      label4977: {
         if (var2 instanceof <undefinedtype>) {
            <undefinedtype> var5 = (<undefinedtype>)var2;
            if ((var5.label & Integer.MIN_VALUE) != 0) {
               var5.label += Integer.MIN_VALUE;
               var540 = var5;
               break label4977;
            }
         }

         var540 = new ContinuationImpl(var2) {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return ChannelsKt.minWith((ReceiveChannel)null, (Comparator)null, (Continuation)this);
            }
         };
      }

      Object var6;
      label4972: {
         Throwable var536;
         ReceiveChannel var538;
         label4971: {
            label4970: {
               Throwable var10000;
               ReceiveChannel var541;
               label4969: {
                  label4968: {
                     Object var8 = ((<undefinedtype>)var540).result;
                     Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     int var3 = ((<undefinedtype>)var540).label;
                     boolean var4;
                     Comparator var9;
                     Object var10;
                     boolean var10001;
                     Object var539;
                     ChannelIterator var542;
                     Comparator var543;
                     ChannelIterator var545;
                     if (var3 != 0) {
                        if (var3 != 1) {
                           if (var3 != 2) {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           var6 = ((<undefinedtype>)var540).L$3;
                           ChannelIterator var537 = (ChannelIterator)((<undefinedtype>)var540).L$2;
                           var0 = (ReceiveChannel)((<undefinedtype>)var540).L$1;
                           var9 = (Comparator)((<undefinedtype>)var540).L$0;

                           try {
                              ResultKt.throwOnFailure(var8);
                           } catch (Throwable var512) {
                              var538 = var0;
                              var536 = var512;
                              break label4971;
                           }

                           var10 = var8;
                           var545 = var537;
                           var539 = var7;
                           var541 = var0;

                           try {
                              if (!(Boolean)var10) {
                                 break label4972;
                              }
                           } catch (Throwable var533) {
                              var10000 = var533;
                              var10001 = false;
                              break label4969;
                           }

                           var541 = var0;

                           try {
                              var7 = var545.next();
                           } catch (Throwable var534) {
                              var10000 = var534;
                              var10001 = false;
                              break label4969;
                           }

                           var541 = var0;

                           try {
                              var3 = var9.compare(var6, var7);
                           } catch (Throwable var535) {
                              var10000 = var535;
                              var10001 = false;
                              break label4969;
                           }

                           if (var3 > 0) {
                              var6 = var7;
                           }
                        } else {
                           var542 = (ChannelIterator)((<undefinedtype>)var540).L$2;
                           var0 = (ReceiveChannel)((<undefinedtype>)var540).L$1;
                           var543 = (Comparator)((<undefinedtype>)var540).L$0;
                           var538 = var0;

                           try {
                              ResultKt.throwOnFailure(var8);
                           } catch (Throwable var530) {
                              var10000 = var530;
                              var10001 = false;
                              break label4968;
                           }

                           var538 = var0;

                           try {
                              var4 = (Boolean)var8;
                           } catch (Throwable var529) {
                              var10000 = var529;
                              var10001 = false;
                              break label4968;
                           }

                           if (!var4) {
                              break label4970;
                           }

                           var538 = var0;

                           try {
                              var8 = var542.next();
                           } catch (Throwable var528) {
                              var10000 = var528;
                              var10001 = false;
                              break label4968;
                           }

                           var9 = var543;
                           var6 = var8;
                           var545 = var542;
                           var539 = var7;
                        }
                     } else {
                        ResultKt.throwOnFailure(var8);
                        var541 = var0;

                        ChannelIterator var544;
                        try {
                           var544 = var0.iterator();
                        } catch (Throwable var527) {
                           var10000 = var527;
                           var10001 = false;
                           break label4969;
                        }

                        var541 = var0;

                        try {
                           ((<undefinedtype>)var540).L$0 = var1;
                        } catch (Throwable var526) {
                           var10000 = var526;
                           var10001 = false;
                           break label4969;
                        }

                        var541 = var0;

                        try {
                           ((<undefinedtype>)var540).L$1 = var0;
                        } catch (Throwable var525) {
                           var10000 = var525;
                           var10001 = false;
                           break label4969;
                        }

                        var541 = var0;

                        try {
                           ((<undefinedtype>)var540).L$2 = var544;
                        } catch (Throwable var524) {
                           var10000 = var524;
                           var10001 = false;
                           break label4969;
                        }

                        var541 = var0;

                        try {
                           ((<undefinedtype>)var540).label = 1;
                        } catch (Throwable var523) {
                           var10000 = var523;
                           var10001 = false;
                           break label4969;
                        }

                        var541 = var0;

                        try {
                           var8 = var544.hasNext((Continuation)var540);
                        } catch (Throwable var522) {
                           var10000 = var522;
                           var10001 = false;
                           break label4969;
                        }

                        if (var8 == var7) {
                           return var7;
                        }

                        var542 = var544;
                        var543 = var1;
                        var538 = var0;

                        try {
                           var4 = (Boolean)var8;
                        } catch (Throwable var531) {
                           var10000 = var531;
                           var10001 = false;
                           break label4968;
                        }

                        if (!var4) {
                           break label4970;
                        }

                        var538 = var0;

                        try {
                           var8 = var542.next();
                        } catch (Throwable var532) {
                           var10000 = var532;
                           var10001 = false;
                           break label4968;
                        }

                        var9 = var543;
                        var6 = var8;
                        var545 = var542;
                        var539 = var7;
                     }

                     while(true) {
                        var541 = var0;

                        try {
                           ((<undefinedtype>)var540).L$0 = var9;
                        } catch (Throwable var521) {
                           var10000 = var521;
                           var10001 = false;
                           break label4969;
                        }

                        var541 = var0;

                        try {
                           ((<undefinedtype>)var540).L$1 = var0;
                        } catch (Throwable var520) {
                           var10000 = var520;
                           var10001 = false;
                           break label4969;
                        }

                        var541 = var0;

                        try {
                           ((<undefinedtype>)var540).L$2 = var545;
                        } catch (Throwable var519) {
                           var10000 = var519;
                           var10001 = false;
                           break label4969;
                        }

                        var541 = var0;

                        try {
                           ((<undefinedtype>)var540).L$3 = var6;
                        } catch (Throwable var518) {
                           var10000 = var518;
                           var10001 = false;
                           break label4969;
                        }

                        var541 = var0;

                        try {
                           ((<undefinedtype>)var540).label = 2;
                        } catch (Throwable var517) {
                           var10000 = var517;
                           var10001 = false;
                           break label4969;
                        }

                        var541 = var0;

                        try {
                           var10 = var545.hasNext((Continuation)var540);
                        } catch (Throwable var516) {
                           var10000 = var516;
                           var10001 = false;
                           break label4969;
                        }

                        if (var10 == var539) {
                           return var539;
                        }

                        var541 = var0;

                        try {
                           if (!(Boolean)var10) {
                              break label4972;
                           }
                        } catch (Throwable var515) {
                           var10000 = var515;
                           var10001 = false;
                           break label4969;
                        }

                        var541 = var0;

                        try {
                           var7 = var545.next();
                        } catch (Throwable var514) {
                           var10000 = var514;
                           var10001 = false;
                           break label4969;
                        }

                        var541 = var0;

                        try {
                           var3 = var9.compare(var6, var7);
                        } catch (Throwable var513) {
                           var10000 = var513;
                           var10001 = false;
                           break label4969;
                        }

                        if (var3 > 0) {
                           var6 = var7;
                        }
                     }
                  }

                  var536 = var10000;
                  break label4971;
               }

               var536 = var10000;
               var538 = var541;
               break label4971;
            }

            ChannelsKt.cancelConsumed(var0, (Throwable)null);
            return null;
         }

         try {
            throw var536;
         } finally {
            ChannelsKt.cancelConsumed(var538, var536);
         }
      }

      ChannelsKt.cancelConsumed(var0, (Throwable)null);
      return var6;
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object none(ReceiveChannel var0, Continuation var1) {
      Object var4;
      label767: {
         if (var1 instanceof <undefinedtype>) {
            var4 = (<undefinedtype>)var1;
            if ((((<undefinedtype>)var4).label & Integer.MIN_VALUE) != 0) {
               ((<undefinedtype>)var4).label += Integer.MIN_VALUE;
               break label767;
            }
         }

         var4 = new ContinuationImpl(var1) {
            Object L$0;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return ChannelsKt.none((ReceiveChannel)null, (Continuation)this);
            }
         };
      }

      ReceiveChannel var79;
      Throwable var10000;
      label770: {
         Object var5 = ((<undefinedtype>)var4).result;
         Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         int var2 = ((<undefinedtype>)var4).label;
         boolean var3 = true;
         boolean var10001;
         if (var2 != 0) {
            if (var2 != 1) {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            var0 = (ReceiveChannel)((<undefinedtype>)var4).L$0;
            var79 = var0;

            try {
               ResultKt.throwOnFailure(var5);
            } catch (Throwable var78) {
               var10000 = var78;
               var10001 = false;
               break label770;
            }

            var4 = var5;
         } else {
            ResultKt.throwOnFailure(var5);
            var79 = var0;

            ChannelIterator var80;
            try {
               var80 = var0.iterator();
            } catch (Throwable var77) {
               var10000 = var77;
               var10001 = false;
               break label770;
            }

            var79 = var0;

            try {
               ((<undefinedtype>)var4).L$0 = var0;
            } catch (Throwable var76) {
               var10000 = var76;
               var10001 = false;
               break label770;
            }

            var79 = var0;

            try {
               ((<undefinedtype>)var4).label = 1;
            } catch (Throwable var75) {
               var10000 = var75;
               var10001 = false;
               break label770;
            }

            var79 = var0;

            try {
               var5 = var80.hasNext((Continuation)var4);
            } catch (Throwable var74) {
               var10000 = var74;
               var10001 = false;
               break label770;
            }

            var4 = var5;
            if (var5 == var6) {
               return var6;
            }
         }

         var79 = var0;

         label740: {
            try {
               if (!(Boolean)var4) {
                  break label740;
               }
            } catch (Throwable var73) {
               var10000 = var73;
               var10001 = false;
               break label770;
            }

            var3 = false;
         }

         var79 = var0;

         Boolean var82;
         try {
            var82 = Boxing.boxBoolean(var3);
         } catch (Throwable var72) {
            var10000 = var72;
            var10001 = false;
            break label770;
         }

         ChannelsKt.cancelConsumed(var0, (Throwable)null);
         return var82;
      }

      Throwable var81 = var10000;

      try {
         throw var81;
      } finally {
         ChannelsKt.cancelConsumed(var79, var81);
      }
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Left for binary compatibility"
   )
   public static final ReceiveChannel requireNoNulls(ReceiveChannel var0) {
      return ChannelsKt.map$default(var0, (CoroutineContext)null, (Function2)(new Function2<E, Continuation<? super E>, Object>(var0, (Continuation)null) {
         final ReceiveChannel<E> $this_requireNoNulls;
         Object L$0;
         int label;

         {
            this.$this_requireNoNulls = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$this_requireNoNulls, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(E var1, Continuation<? super E> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
               ResultKt.throwOnFailure(var1);
               var1 = this.L$0;
               if (var1 != null) {
                  return var1;
               } else {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("null element found in ");
                  var2.append(this.$this_requireNoNulls);
                  var2.append('.');
                  throw new IllegalArgumentException(var2.toString());
               }
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }), 1, (Object)null);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object single(ReceiveChannel var0, Continuation var1) {
      Object var4;
      label2975: {
         if (var1 instanceof <undefinedtype>) {
            var4 = (<undefinedtype>)var1;
            if ((((<undefinedtype>)var4).label & Integer.MIN_VALUE) != 0) {
               ((<undefinedtype>)var4).label += Integer.MIN_VALUE;
               break label2975;
            }
         }

         var4 = new ContinuationImpl(var1) {
            Object L$0;
            Object L$1;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return ChannelsKt.single((ReceiveChannel)null, (Continuation)this);
            }
         };
      }

      Throwable var315;
      ReceiveChannel var316;
      label2968: {
         Throwable var10000;
         label2967: {
            label2978: {
               boolean var10001;
               label2979: {
                  Object var5;
                  label2980: {
                     var5 = ((<undefinedtype>)var4).result;
                     Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     int var2 = ((<undefinedtype>)var4).label;
                     ChannelIterator var6;
                     if (var2 != 0) {
                        if (var2 != 1) {
                           if (var2 != 2) {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           Object var319 = ((<undefinedtype>)var4).L$1;
                           var316 = (ReceiveChannel)((<undefinedtype>)var4).L$0;
                           var0 = var316;

                           try {
                              ResultKt.throwOnFailure(var5);
                           } catch (Throwable var307) {
                              var10000 = var307;
                              var10001 = false;
                              break label2967;
                           }

                           var4 = var319;
                           break label2980;
                        }

                        var6 = (ChannelIterator)((<undefinedtype>)var4).L$1;
                        var0 = (ReceiveChannel)((<undefinedtype>)var4).L$0;
                        var316 = var0;

                        try {
                           ResultKt.throwOnFailure(var5);
                        } catch (Throwable var313) {
                           var10000 = var313;
                           var10001 = false;
                           break label2978;
                        }
                     } else {
                        ResultKt.throwOnFailure(var5);

                        try {
                           var6 = var0.iterator();
                           ((<undefinedtype>)var4).L$0 = var0;
                           ((<undefinedtype>)var4).L$1 = var6;
                           ((<undefinedtype>)var4).label = 1;
                           var5 = var6.hasNext((Continuation)var4);
                        } catch (Throwable var301) {
                           var316 = var0;
                           var315 = var301;
                           break label2968;
                        }

                        if (var5 == var8) {
                           return var8;
                        }
                     }

                     var316 = var0;

                     try {
                        if (!(Boolean)var5) {
                           break label2979;
                        }
                     } catch (Throwable var314) {
                        var10000 = var314;
                        var10001 = false;
                        break label2978;
                     }

                     var316 = var0;

                     Object var7;
                     try {
                        var7 = var6.next();
                     } catch (Throwable var312) {
                        var10000 = var312;
                        var10001 = false;
                        break label2978;
                     }

                     var316 = var0;

                     try {
                        ((<undefinedtype>)var4).L$0 = var0;
                     } catch (Throwable var311) {
                        var10000 = var311;
                        var10001 = false;
                        break label2978;
                     }

                     var316 = var0;

                     try {
                        ((<undefinedtype>)var4).L$1 = var7;
                     } catch (Throwable var310) {
                        var10000 = var310;
                        var10001 = false;
                        break label2978;
                     }

                     var316 = var0;

                     try {
                        ((<undefinedtype>)var4).label = 2;
                     } catch (Throwable var309) {
                        var10000 = var309;
                        var10001 = false;
                        break label2978;
                     }

                     var316 = var0;

                     try {
                        var5 = var6.hasNext((Continuation)var4);
                     } catch (Throwable var308) {
                        var10000 = var308;
                        var10001 = false;
                        break label2978;
                     }

                     if (var5 == var8) {
                        return var8;
                     }

                     var4 = var7;
                     var316 = var0;
                  }

                  var0 = var316;

                  boolean var3;
                  try {
                     var3 = (Boolean)var5;
                  } catch (Throwable var304) {
                     var10000 = var304;
                     var10001 = false;
                     break label2967;
                  }

                  if (!var3) {
                     ChannelsKt.cancelConsumed(var316, (Throwable)null);
                     return var4;
                  }

                  var0 = var316;

                  IllegalArgumentException var317;
                  try {
                     var317 = new IllegalArgumentException;
                  } catch (Throwable var303) {
                     var10000 = var303;
                     var10001 = false;
                     break label2967;
                  }

                  var0 = var316;

                  try {
                     var317.<init>("ReceiveChannel has more than one element.");
                  } catch (Throwable var302) {
                     var10000 = var302;
                     var10001 = false;
                     break label2967;
                  }

                  var0 = var316;

                  try {
                     throw var317;
                  } catch (Throwable var299) {
                     var10000 = var299;
                     var10001 = false;
                     break label2967;
                  }
               }

               var316 = var0;

               NoSuchElementException var320;
               try {
                  var320 = new NoSuchElementException;
               } catch (Throwable var306) {
                  var10000 = var306;
                  var10001 = false;
                  break label2978;
               }

               var316 = var0;

               try {
                  var320.<init>("ReceiveChannel is empty.");
               } catch (Throwable var305) {
                  var10000 = var305;
                  var10001 = false;
                  break label2978;
               }

               var316 = var0;

               label2901:
               try {
                  throw var320;
               } catch (Throwable var300) {
                  var10000 = var300;
                  var10001 = false;
                  break label2901;
               }
            }

            var315 = var10000;
            break label2968;
         }

         Throwable var318 = var10000;
         var316 = var0;
         var315 = var318;
      }

      try {
         throw var315;
      } finally {
         ChannelsKt.cancelConsumed(var316, var315);
      }
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object singleOrNull(ReceiveChannel var0, Continuation var1) {
      Object var4;
      label1589: {
         if (var1 instanceof <undefinedtype>) {
            var4 = (<undefinedtype>)var1;
            if ((((<undefinedtype>)var4).label & Integer.MIN_VALUE) != 0) {
               ((<undefinedtype>)var4).label += Integer.MIN_VALUE;
               break label1589;
            }
         }

         var4 = new ContinuationImpl(var1) {
            Object L$0;
            Object L$1;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return ChannelsKt.singleOrNull((ReceiveChannel)null, (Continuation)this);
            }
         };
      }

      Throwable var141;
      ReceiveChannel var142;
      label1583: {
         Throwable var10000;
         label1601: {
            boolean var3;
            Object var5;
            boolean var10001;
            label1594: {
               Object var7;
               Object var8;
               label1579: {
                  label1595: {
                     var5 = ((<undefinedtype>)var4).result;
                     var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     int var2 = ((<undefinedtype>)var4).label;
                     ChannelIterator var6;
                     if (var2 != 0) {
                        if (var2 != 1) {
                           if (var2 != 2) {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           Object var144 = ((<undefinedtype>)var4).L$1;
                           var142 = (ReceiveChannel)((<undefinedtype>)var4).L$0;
                           var0 = var142;

                           try {
                              ResultKt.throwOnFailure(var5);
                           } catch (Throwable var133) {
                              var10000 = var133;
                              var10001 = false;
                              break label1601;
                           }

                           var4 = var144;
                           break label1594;
                        }

                        var6 = (ChannelIterator)((<undefinedtype>)var4).L$1;
                        var0 = (ReceiveChannel)((<undefinedtype>)var4).L$0;
                        var142 = var0;

                        try {
                           ResultKt.throwOnFailure(var5);
                        } catch (Throwable var140) {
                           var10000 = var140;
                           var10001 = false;
                           break label1595;
                        }
                     } else {
                        ResultKt.throwOnFailure(var5);

                        try {
                           var6 = var0.iterator();
                           ((<undefinedtype>)var4).L$0 = var0;
                           ((<undefinedtype>)var4).L$1 = var6;
                           ((<undefinedtype>)var4).label = 1;
                           var5 = var6.hasNext((Continuation)var4);
                        } catch (Throwable var132) {
                           var142 = var0;
                           var141 = var132;
                           break label1583;
                        }

                        if (var5 == var8) {
                           return var8;
                        }
                     }

                     var142 = var0;

                     try {
                        var3 = (Boolean)var5;
                     } catch (Throwable var139) {
                        var10000 = var139;
                        var10001 = false;
                        break label1595;
                     }

                     if (!var3) {
                        ChannelsKt.cancelConsumed(var0, (Throwable)null);
                        return null;
                     }

                     var142 = var0;

                     try {
                        var7 = var6.next();
                     } catch (Throwable var138) {
                        var10000 = var138;
                        var10001 = false;
                        break label1595;
                     }

                     var142 = var0;

                     try {
                        ((<undefinedtype>)var4).L$0 = var0;
                     } catch (Throwable var137) {
                        var10000 = var137;
                        var10001 = false;
                        break label1595;
                     }

                     var142 = var0;

                     try {
                        ((<undefinedtype>)var4).L$1 = var7;
                     } catch (Throwable var136) {
                        var10000 = var136;
                        var10001 = false;
                        break label1595;
                     }

                     var142 = var0;

                     try {
                        ((<undefinedtype>)var4).label = 2;
                     } catch (Throwable var135) {
                        var10000 = var135;
                        var10001 = false;
                        break label1595;
                     }

                     var142 = var0;

                     label1552:
                     try {
                        var5 = var6.hasNext((Continuation)var4);
                        break label1579;
                     } catch (Throwable var134) {
                        var10000 = var134;
                        var10001 = false;
                        break label1552;
                     }
                  }

                  var141 = var10000;
                  break label1583;
               }

               if (var5 == var8) {
                  return var8;
               }

               var4 = var7;
               var142 = var0;
            }

            var0 = var142;

            try {
               var3 = (Boolean)var5;
            } catch (Throwable var131) {
               var10000 = var131;
               var10001 = false;
               break label1601;
            }

            if (var3) {
               ChannelsKt.cancelConsumed(var142, (Throwable)null);
               return null;
            }

            ChannelsKt.cancelConsumed(var142, (Throwable)null);
            return var4;
         }

         Throwable var143 = var10000;
         var142 = var0;
         var141 = var143;
      }

      try {
         throw var141;
      } finally {
         ChannelsKt.cancelConsumed(var142, var141);
      }
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final ReceiveChannel take(ReceiveChannel var0, int var1, CoroutineContext var2) {
      return ProduceKt.produce$default((CoroutineScope)GlobalScope.INSTANCE, var2, 0, (CoroutineStart)null, ChannelsKt.consumes(var0), (Function2)(new Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object>(var1, var0, (Continuation)null) {
         final int $n;
         final ReceiveChannel<E> $this_take;
         int I$0;
         private Object L$0;
         Object L$1;
         int label;

         {
            this.$n = var1;
            this.$this_take = var2;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$n, this.$this_take, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(ProducerScope<? super E> var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            int var3;
            ChannelIterator var4;
            ProducerScope var5;
            ProducerScope var6;
            Continuation var7;
            ChannelIterator var9;
            <undefinedtype> var13;
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var2 = this.I$0;
                  var4 = (ChannelIterator)this.L$1;
                  var5 = (ProducerScope)this.L$0;
                  ResultKt.throwOnFailure(var1);
                  var9 = var4;
                  var3 = var2 - 1;
                  var2 = var3;
                  var13 = this;
                  if (var3 == 0) {
                     return Unit.INSTANCE;
                  }
               } else {
                  var2 = this.I$0;
                  var4 = (ChannelIterator)this.L$1;
                  var6 = (ProducerScope)this.L$0;
                  ResultKt.throwOnFailure(var1);
                  if (!(Boolean)var1) {
                     return Unit.INSTANCE;
                  }

                  var1 = var4.next();
                  var7 = (Continuation)this;
                  this.L$0 = var6;
                  this.L$1 = var4;
                  this.I$0 = var2;
                  this.label = 2;
                  if (var6.send(var1, var7) == var8) {
                     return var8;
                  }

                  var5 = var6;
                  var9 = var4;
                  var3 = var2 - 1;
                  var2 = var3;
                  var13 = this;
                  if (var3 == 0) {
                     return Unit.INSTANCE;
                  }
               }
            } else {
               ResultKt.throwOnFailure(var1);
               var5 = (ProducerScope)this.L$0;
               var3 = this.$n;
               if (var3 == 0) {
                  return Unit.INSTANCE;
               }

               boolean var11;
               if (var3 >= 0) {
                  var11 = true;
               } else {
                  var11 = false;
               }

               if (!var11) {
                  StringBuilder var12 = new StringBuilder();
                  var12.append("Requested element count ");
                  var12.append(var3);
                  var12.append(" is less than zero.");
                  throw new IllegalArgumentException(var12.toString().toString());
               }

               var9 = this.$this_take.iterator();
               var13 = this;
               var2 = var3;
            }

            do {
               Continuation var14 = (Continuation)var13;
               var13.L$0 = var5;
               var13.L$1 = var9;
               var13.I$0 = var2;
               var13.label = 1;
               Object var17 = var9.hasNext(var14);
               if (var17 == var8) {
                  return var8;
               }

               var6 = var5;
               <undefinedtype> var15 = var13;
               var4 = var9;
               if (!(Boolean)var17) {
                  return Unit.INSTANCE;
               }

               var1 = var9.next();
               var7 = (Continuation)var15;
               var15.L$0 = var6;
               var15.L$1 = var4;
               var15.I$0 = var2;
               var15.label = 2;
               if (var6.send(var1, var7) == var8) {
                  return var8;
               }

               <undefinedtype> var10 = var15;
               var5 = var6;
               <undefinedtype> var16 = var10;
               var9 = var4;
               var3 = var2 - 1;
               var2 = var3;
               var13 = var16;
            } while(var3 != 0);

            return Unit.INSTANCE;
         }
      }), 6, (Object)null);
   }

   // $FF: synthetic method
   public static ReceiveChannel take$default(ReceiveChannel var0, int var1, CoroutineContext var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = (CoroutineContext)Dispatchers.getUnconfined();
      }

      return ChannelsKt.take(var0, var1, var2);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final ReceiveChannel takeWhile(ReceiveChannel var0, CoroutineContext var1, Function2 var2) {
      return ProduceKt.produce$default((CoroutineScope)GlobalScope.INSTANCE, var1, 0, (CoroutineStart)null, ChannelsKt.consumes(var0), (Function2)(new Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object>(var0, var2, (Continuation)null) {
         final Function2<E, Continuation<? super Boolean>, Object> $predicate;
         final ReceiveChannel<E> $this_takeWhile;
         private Object L$0;
         Object L$1;
         Object L$2;
         int label;

         {
            this.$this_takeWhile = var1;
            this.$predicate = var2;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$this_takeWhile, this.$predicate, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(ProducerScope<? super E> var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            ProducerScope var4;
            ChannelIterator var5;
            ChannelIterator var6;
            Object var7;
            ChannelIterator var9;
            Continuation var10;
            <undefinedtype> var11;
            Object var12;
            ProducerScope var14;
            Continuation var15;
            Object var16;
            ProducerScope var17;
            <undefinedtype> var18;
            if (var2 != 0) {
               if (var2 != 1) {
                  <undefinedtype> var13;
                  if (var2 != 2) {
                     if (var2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     var5 = (ChannelIterator)this.L$1;
                     var4 = (ProducerScope)this.L$0;
                     ResultKt.throwOnFailure(var1);
                     var9 = var5;
                     var13 = this;
                  } else {
                     var7 = this.L$2;
                     var6 = (ChannelIterator)this.L$1;
                     var14 = (ProducerScope)this.L$0;
                     ResultKt.throwOnFailure(var1);
                     if (!(Boolean)var1) {
                        return Unit.INSTANCE;
                     }

                     var10 = (Continuation)this;
                     this.L$0 = var14;
                     this.L$1 = var6;
                     this.L$2 = null;
                     this.label = 3;
                     if (var14.send(var7, var10) == var3) {
                        return var3;
                     }

                     var3 = var3;
                     var9 = var6;
                     var4 = var14;
                     var13 = this;
                  }

                  var15 = (Continuation)var13;
                  var13.L$0 = var4;
                  var13.L$1 = var9;
                  var13.label = 1;
                  var16 = var9.hasNext(var15);
                  if (var16 == var3) {
                     return var3;
                  }

                  var18 = var13;
                  var5 = var9;
                  var1 = var16;
                  var17 = var4;
                  var12 = var3;
                  var11 = var18;
               } else {
                  var5 = (ChannelIterator)this.L$1;
                  var17 = (ProducerScope)this.L$0;
                  ResultKt.throwOnFailure(var1);
                  var12 = var3;
                  var11 = this;
               }
            } else {
               ResultKt.throwOnFailure(var1);
               var4 = (ProducerScope)this.L$0;
               var9 = this.$this_takeWhile.iterator();
               var15 = (Continuation)this;
               this.L$0 = var4;
               this.L$1 = var9;
               this.label = 1;
               var16 = var9.hasNext(var15);
               if (var16 == var3) {
                  return var3;
               }

               var5 = var9;
               var1 = var16;
               var17 = var4;
               var12 = var3;
               var11 = this;
            }

            while((Boolean)var1) {
               var1 = var5.next();
               Function2 var19 = var11.$predicate;
               var11.L$0 = var17;
               var11.L$1 = var5;
               var11.L$2 = var1;
               var11.label = 2;
               Object var8 = var19.invoke(var1, var11);
               if (var8 == var12) {
                  return var12;
               }

               ChannelIterator var20 = var5;
               var14 = var17;
               var6 = var20;
               var7 = var1;
               if (!(Boolean)var8) {
                  return Unit.INSTANCE;
               }

               var10 = (Continuation)var11;
               var11.L$0 = var14;
               var11.L$1 = var6;
               var11.L$2 = null;
               var11.label = 3;
               if (var14.send(var7, var10) == var12) {
                  return var12;
               }

               var18 = var11;
               var3 = var12;
               var9 = var6;
               var4 = var14;
               var15 = (Continuation)var18;
               var18.L$0 = var14;
               var18.L$1 = var9;
               var18.label = 1;
               var16 = var9.hasNext(var15);
               if (var16 == var3) {
                  return var3;
               }

               var5 = var9;
               var1 = var16;
               var17 = var4;
               var12 = var3;
               var11 = var18;
            }

            return Unit.INSTANCE;
         }
      }), 6, (Object)null);
   }

   // $FF: synthetic method
   public static ReceiveChannel takeWhile$default(ReceiveChannel var0, CoroutineContext var1, Function2 var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = (CoroutineContext)Dispatchers.getUnconfined();
      }

      return ChannelsKt.takeWhile(var0, var1, var2);
   }

   public static final <E, C extends SendChannel<? super E>> Object toChannel(ReceiveChannel<? extends E> var0, C var1, Continuation<? super C> var2) {
      Object var444;
      label4005: {
         if (var2 instanceof <undefinedtype>) {
            <undefinedtype> var4 = (<undefinedtype>)var2;
            if ((var4.label & Integer.MIN_VALUE) != 0) {
               var4.label += Integer.MIN_VALUE;
               var444 = var4;
               break label4005;
            }
         }

         var444 = new ContinuationImpl(var2) {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return ChannelsKt.toChannel((ReceiveChannel)null, (SendChannel)null, (Continuation)this);
            }
         };
      }

      Throwable var445;
      label4000: {
         Throwable var10000;
         label4008: {
            boolean var10001;
            ReceiveChannel var443;
            SendChannel var446;
            label3998: {
               ReceiveChannel var447;
               label3997: {
                  Object var6 = ((<undefinedtype>)var444).result;
                  Object var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var3 = ((<undefinedtype>)var444).label;
                  ChannelIterator var449;
                  Object var10;
                  if (var3 != 0) {
                     if (var3 != 1) {
                        if (var3 != 2) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ChannelIterator var8 = (ChannelIterator)((<undefinedtype>)var444).L$2;
                        ReceiveChannel var5 = (ReceiveChannel)((<undefinedtype>)var444).L$1;
                        SendChannel var7 = (SendChannel)((<undefinedtype>)var444).L$0;
                        var0 = var5;

                        try {
                           ResultKt.throwOnFailure(var6);
                        } catch (Throwable var427) {
                           var10000 = var427;
                           var10001 = false;
                           break label4008;
                        }

                        var0 = var5;
                        var1 = var7;
                        var444 = var444;
                        var449 = var8;
                     } else {
                        var449 = (ChannelIterator)((<undefinedtype>)var444).L$2;
                        var443 = (ReceiveChannel)((<undefinedtype>)var444).L$1;
                        var446 = (SendChannel)((<undefinedtype>)var444).L$0;
                        var0 = var443;

                        try {
                           ResultKt.throwOnFailure(var6);
                        } catch (Throwable var428) {
                           var10000 = var428;
                           var10001 = false;
                           break label4008;
                        }

                        var0 = var443;

                        try {
                           if (!(Boolean)var6) {
                              break label3998;
                           }
                        } catch (Throwable var436) {
                           var10000 = var436;
                           var10001 = false;
                           break label4008;
                        }

                        var0 = var443;

                        try {
                           var10 = var449.next();
                        } catch (Throwable var437) {
                           var10000 = var437;
                           var10001 = false;
                           break label4008;
                        }

                        var0 = var443;

                        try {
                           ((<undefinedtype>)var444).L$0 = var446;
                        } catch (Throwable var438) {
                           var10000 = var438;
                           var10001 = false;
                           break label4008;
                        }

                        var0 = var443;

                        try {
                           ((<undefinedtype>)var444).L$1 = var443;
                        } catch (Throwable var439) {
                           var10000 = var439;
                           var10001 = false;
                           break label4008;
                        }

                        var0 = var443;

                        try {
                           ((<undefinedtype>)var444).L$2 = var449;
                        } catch (Throwable var440) {
                           var10000 = var440;
                           var10001 = false;
                           break label4008;
                        }

                        var0 = var443;

                        try {
                           ((<undefinedtype>)var444).label = 2;
                        } catch (Throwable var441) {
                           var10000 = var441;
                           var10001 = false;
                           break label4008;
                        }

                        var0 = var443;

                        try {
                           if (var446.send(var10, (Continuation)var444) == var9) {
                              return var9;
                           }
                        } catch (Throwable var442) {
                           var10000 = var442;
                           var10001 = false;
                           break label4008;
                        }

                        var0 = var443;
                        var1 = var446;
                        var444 = var444;
                        var449 = var449;
                     }
                  } else {
                     ResultKt.throwOnFailure(var6);
                     var447 = var0;

                     try {
                        var449 = var0.iterator();
                     } catch (Throwable var435) {
                        var10000 = var435;
                        var10001 = false;
                        break label3997;
                     }
                  }

                  while(true) {
                     var447 = var0;

                     try {
                        ((<undefinedtype>)var444).L$0 = var1;
                     } catch (Throwable var434) {
                        var10000 = var434;
                        var10001 = false;
                        break;
                     }

                     var447 = var0;

                     try {
                        ((<undefinedtype>)var444).L$1 = var0;
                     } catch (Throwable var433) {
                        var10000 = var433;
                        var10001 = false;
                        break;
                     }

                     var447 = var0;

                     try {
                        ((<undefinedtype>)var444).L$2 = var449;
                     } catch (Throwable var432) {
                        var10000 = var432;
                        var10001 = false;
                        break;
                     }

                     var447 = var0;

                     try {
                        ((<undefinedtype>)var444).label = 1;
                     } catch (Throwable var431) {
                        var10000 = var431;
                        var10001 = false;
                        break;
                     }

                     var447 = var0;

                     try {
                        var6 = var449.hasNext((Continuation)var444);
                     } catch (Throwable var430) {
                        var10000 = var430;
                        var10001 = false;
                        break;
                     }

                     if (var6 == var9) {
                        return var9;
                     }

                     var446 = var1;
                     var443 = var0;
                     var0 = var0;

                     try {
                        if (!(Boolean)var6) {
                           break label3998;
                        }
                     } catch (Throwable var429) {
                        var10000 = var429;
                        var10001 = false;
                        break label4008;
                     }

                     var0 = var443;

                     try {
                        var10 = var449.next();
                     } catch (Throwable var426) {
                        var10000 = var426;
                        var10001 = false;
                        break label4008;
                     }

                     var0 = var443;

                     try {
                        ((<undefinedtype>)var444).L$0 = var446;
                     } catch (Throwable var425) {
                        var10000 = var425;
                        var10001 = false;
                        break label4008;
                     }

                     var0 = var443;

                     try {
                        ((<undefinedtype>)var444).L$1 = var443;
                     } catch (Throwable var424) {
                        var10000 = var424;
                        var10001 = false;
                        break label4008;
                     }

                     var0 = var443;

                     try {
                        ((<undefinedtype>)var444).L$2 = var449;
                     } catch (Throwable var423) {
                        var10000 = var423;
                        var10001 = false;
                        break label4008;
                     }

                     var0 = var443;

                     try {
                        ((<undefinedtype>)var444).label = 2;
                     } catch (Throwable var422) {
                        var10000 = var422;
                        var10001 = false;
                        break label4008;
                     }

                     var0 = var443;

                     try {
                        if (var446.send(var10, (Continuation)var444) == var9) {
                           return var9;
                        }
                     } catch (Throwable var421) {
                        var10000 = var421;
                        var10001 = false;
                        break label4008;
                     }

                     var0 = var443;
                     var1 = var446;
                     var444 = var444;
                     var449 = var449;
                  }
               }

               var445 = var10000;
               var0 = var447;
               break label4000;
            }

            var0 = var443;

            try {
               Unit var448 = Unit.INSTANCE;
            } catch (Throwable var420) {
               var10000 = var420;
               var10001 = false;
               break label4008;
            }

            ChannelsKt.cancelConsumed(var443, (Throwable)null);
            return var446;
         }

         var445 = var10000;
      }

      try {
         throw var445;
      } finally {
         ChannelsKt.cancelConsumed(var0, var445);
      }
   }

   public static final <E, C extends Collection<? super E>> Object toCollection(ReceiveChannel<? extends E> var0, C var1, Continuation<? super C> var2) {
      Object var166;
      label1574: {
         if (var2 instanceof <undefinedtype>) {
            <undefinedtype> var4 = (<undefinedtype>)var2;
            if ((var4.label & Integer.MIN_VALUE) != 0) {
               var4.label += Integer.MIN_VALUE;
               var166 = var4;
               break label1574;
            }
         }

         var166 = new ContinuationImpl(var2) {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return ChannelsKt.toCollection((ReceiveChannel)null, (Collection)null, (Continuation)this);
            }
         };
      }

      label1568: {
         Throwable var10000;
         label1577: {
            boolean var10001;
            ReceiveChannel var165;
            Collection var167;
            label1566: {
               Object var168 = ((<undefinedtype>)var166).result;
               Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var3 = ((<undefinedtype>)var166).label;
               Object var5;
               ChannelIterator var6;
               Collection var169;
               if (var3 != 0) {
                  if (var3 != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var6 = (ChannelIterator)((<undefinedtype>)var166).L$2;
                  var165 = (ReceiveChannel)((<undefinedtype>)var166).L$1;
                  Collection var7 = (Collection)((<undefinedtype>)var166).L$0;
                  var0 = var165;

                  try {
                     ResultKt.throwOnFailure(var168);
                  } catch (Throwable var161) {
                     var10000 = var161;
                     var10001 = false;
                     break label1577;
                  }

                  var5 = var166;
                  var167 = var7;
                  var0 = var165;

                  try {
                     if (!(Boolean)var168) {
                        break label1566;
                     }
                  } catch (Throwable var162) {
                     var10000 = var162;
                     var10001 = false;
                     break label1577;
                  }

                  var0 = var165;

                  try {
                     var167.add(var6.next());
                  } catch (Throwable var160) {
                     var10000 = var160;
                     var10001 = false;
                     break label1577;
                  }

                  var169 = var7;
               } else {
                  ResultKt.throwOnFailure(var168);

                  try {
                     var6 = var0.iterator();
                  } finally {
                     break label1568;
                  }

               }

               while(true) {
                  var0 = var165;

                  try {
                     ((<undefinedtype>)var5).L$0 = var169;
                  } catch (Throwable var159) {
                     var10000 = var159;
                     var10001 = false;
                     break label1577;
                  }

                  var0 = var165;

                  try {
                     ((<undefinedtype>)var5).L$1 = var165;
                  } catch (Throwable var158) {
                     var10000 = var158;
                     var10001 = false;
                     break label1577;
                  }

                  var0 = var165;

                  try {
                     ((<undefinedtype>)var5).L$2 = var6;
                  } catch (Throwable var157) {
                     var10000 = var157;
                     var10001 = false;
                     break label1577;
                  }

                  var0 = var165;

                  try {
                     ((<undefinedtype>)var5).label = 1;
                  } catch (Throwable var156) {
                     var10000 = var156;
                     var10001 = false;
                     break label1577;
                  }

                  var0 = var165;

                  Object var171;
                  try {
                     var171 = var6.hasNext((Continuation)var5);
                  } catch (Throwable var155) {
                     var10000 = var155;
                     var10001 = false;
                     break label1577;
                  }

                  if (var171 == var8) {
                     return var8;
                  }

                  var167 = var169;
                  var168 = var171;
                  var0 = var165;

                  try {
                     if (!(Boolean)var168) {
                        break;
                     }
                  } catch (Throwable var163) {
                     var10000 = var163;
                     var10001 = false;
                     break label1577;
                  }

                  var0 = var165;

                  try {
                     var167.add(var6.next());
                  } catch (Throwable var164) {
                     var10000 = var164;
                     var10001 = false;
                     break label1577;
                  }

                  var169 = var167;
               }
            }

            var0 = var165;

            try {
               Unit var170 = Unit.INSTANCE;
            } catch (Throwable var153) {
               var10000 = var153;
               var10001 = false;
               break label1577;
            }

            ChannelsKt.cancelConsumed(var165, (Throwable)null);
            return var167;
         }

         var1 = var10000;
      }

      try {
         throw var1;
      } finally {
         ChannelsKt.cancelConsumed(var0, (Throwable)var1);
      }
   }

   public static final <K, V, M extends Map<? super K, ? super V>> Object toMap(ReceiveChannel<? extends Pair<? extends K, ? extends V>> var0, M var1, Continuation<? super M> var2) {
      Object var205;
      label1896: {
         if (var2 instanceof <undefinedtype>) {
            <undefinedtype> var4 = (<undefinedtype>)var2;
            if ((var4.label & Integer.MIN_VALUE) != 0) {
               var4.label += Integer.MIN_VALUE;
               var205 = var4;
               break label1896;
            }
         }

         var205 = new ContinuationImpl(var2) {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return ChannelsKt.toMap((ReceiveChannel)null, (Map)null, (Continuation)this);
            }
         };
      }

      label1891: {
         Throwable var10000;
         label1899: {
            ReceiveChannel var204;
            Map var206;
            boolean var10001;
            label1889: {
               Object var207 = ((<undefinedtype>)var205).result;
               Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var3 = ((<undefinedtype>)var205).label;
               Object var5;
               ChannelIterator var6;
               Pair var208;
               Map var209;
               if (var3 != 0) {
                  if (var3 != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var6 = (ChannelIterator)((<undefinedtype>)var205).L$2;
                  var204 = (ReceiveChannel)((<undefinedtype>)var205).L$1;
                  Map var7 = (Map)((<undefinedtype>)var205).L$0;
                  var0 = var204;

                  try {
                     ResultKt.throwOnFailure(var207);
                  } catch (Throwable var199) {
                     var10000 = var199;
                     var10001 = false;
                     break label1899;
                  }

                  var5 = var205;
                  var206 = var7;
                  var0 = var204;

                  try {
                     if (!(Boolean)var207) {
                        break label1889;
                     }
                  } catch (Throwable var200) {
                     var10000 = var200;
                     var10001 = false;
                     break label1899;
                  }

                  var0 = var204;

                  try {
                     var208 = (Pair)var6.next();
                  } catch (Throwable var198) {
                     var10000 = var198;
                     var10001 = false;
                     break label1899;
                  }

                  var0 = var204;

                  try {
                     var206.put(var208.getFirst(), var208.getSecond());
                  } catch (Throwable var197) {
                     var10000 = var197;
                     var10001 = false;
                     break label1899;
                  }

                  var209 = var7;
               } else {
                  ResultKt.throwOnFailure(var207);

                  try {
                     var6 = var0.iterator();
                  } finally {
                     break label1891;
                  }

               }

               while(true) {
                  var0 = var204;

                  try {
                     ((<undefinedtype>)var5).L$0 = var209;
                  } catch (Throwable var196) {
                     var10000 = var196;
                     var10001 = false;
                     break label1899;
                  }

                  var0 = var204;

                  try {
                     ((<undefinedtype>)var5).L$1 = var204;
                  } catch (Throwable var195) {
                     var10000 = var195;
                     var10001 = false;
                     break label1899;
                  }

                  var0 = var204;

                  try {
                     ((<undefinedtype>)var5).L$2 = var6;
                  } catch (Throwable var194) {
                     var10000 = var194;
                     var10001 = false;
                     break label1899;
                  }

                  var0 = var204;

                  try {
                     ((<undefinedtype>)var5).label = 1;
                  } catch (Throwable var193) {
                     var10000 = var193;
                     var10001 = false;
                     break label1899;
                  }

                  var0 = var204;

                  Object var211;
                  try {
                     var211 = var6.hasNext((Continuation)var5);
                  } catch (Throwable var192) {
                     var10000 = var192;
                     var10001 = false;
                     break label1899;
                  }

                  if (var211 == var8) {
                     return var8;
                  }

                  var206 = var209;
                  var207 = var211;
                  var0 = var204;

                  try {
                     if (!(Boolean)var207) {
                        break;
                     }
                  } catch (Throwable var201) {
                     var10000 = var201;
                     var10001 = false;
                     break label1899;
                  }

                  var0 = var204;

                  try {
                     var208 = (Pair)var6.next();
                  } catch (Throwable var202) {
                     var10000 = var202;
                     var10001 = false;
                     break label1899;
                  }

                  var0 = var204;

                  try {
                     var206.put(var208.getFirst(), var208.getSecond());
                  } catch (Throwable var203) {
                     var10000 = var203;
                     var10001 = false;
                     break label1899;
                  }

                  var209 = var206;
               }
            }

            var0 = var204;

            try {
               Unit var210 = Unit.INSTANCE;
            } catch (Throwable var190) {
               var10000 = var190;
               var10001 = false;
               break label1899;
            }

            ChannelsKt.cancelConsumed(var204, (Throwable)null);
            return var206;
         }

         var1 = var10000;
      }

      try {
         throw var1;
      } finally {
         ChannelsKt.cancelConsumed(var0, (Throwable)var1);
      }
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object toMap(ReceiveChannel var0, Continuation var1) {
      return ChannelsKt.toMap(var0, (Map)(new LinkedHashMap()), var1);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object toMutableList(ReceiveChannel var0, Continuation var1) {
      return ChannelsKt.toCollection(var0, (Collection)(new ArrayList()), var1);
   }

   public static final <E> Object toMutableSet(ReceiveChannel<? extends E> var0, Continuation<? super Set<E>> var1) {
      return ChannelsKt.toCollection(var0, (Collection)(new LinkedHashSet()), var1);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object toSet(ReceiveChannel var0, Continuation var1) {
      return ChannelsKt.toMutableSet(var0, var1);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final ReceiveChannel withIndex(ReceiveChannel var0, CoroutineContext var1) {
      return ProduceKt.produce$default((CoroutineScope)GlobalScope.INSTANCE, var1, 0, (CoroutineStart)null, ChannelsKt.consumes(var0), (Function2)(new Function2<ProducerScope<? super IndexedValue<? extends E>>, Continuation<? super Unit>, Object>(var0, (Continuation)null) {
         final ReceiveChannel<E> $this_withIndex;
         int I$0;
         private Object L$0;
         Object L$1;
         int label;

         {
            this.$this_withIndex = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$this_withIndex, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(ProducerScope<? super IndexedValue<? extends E>> var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            int var3;
            ProducerScope var4;
            ChannelIterator var5;
            ChannelIterator var6;
            IndexedValue var7;
            <undefinedtype> var9;
            Continuation var10;
            ProducerScope var11;
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var2 = this.I$0;
                  var5 = (ChannelIterator)this.L$1;
                  var4 = (ProducerScope)this.L$0;
                  ResultKt.throwOnFailure(var1);
                  var9 = this;
                  var6 = var5;
               } else {
                  var2 = this.I$0;
                  var6 = (ChannelIterator)this.L$1;
                  var11 = (ProducerScope)this.L$0;
                  ResultKt.throwOnFailure(var1);
                  if (!(Boolean)var1) {
                     return Unit.INSTANCE;
                  }

                  var1 = var6.next();
                  var3 = var2 + 1;
                  var7 = new IndexedValue(var2, var1);
                  var10 = (Continuation)this;
                  this.L$0 = var11;
                  this.L$1 = var6;
                  this.I$0 = var3;
                  this.label = 2;
                  if (var11.send(var7, var10) == var8) {
                     return var8;
                  }

                  var9 = this;
                  var2 = var3;
                  var4 = var11;
               }
            } else {
               ResultKt.throwOnFailure(var1);
               var4 = (ProducerScope)this.L$0;
               var2 = 0;
               var5 = this.$this_withIndex.iterator();
               var9 = this;
               var6 = var5;
            }

            while(true) {
               Continuation var14 = (Continuation)var9;
               var9.L$0 = var4;
               var9.L$1 = var6;
               var9.I$0 = var2;
               var9.label = 1;
               Object var15 = var6.hasNext(var14);
               if (var15 == var8) {
                  return var8;
               }

               var11 = var4;
               Object var12 = var15;
               <undefinedtype> var16 = var9;
               var1 = var12;
               <undefinedtype> var13 = var16;
               if (!(Boolean)var1) {
                  return Unit.INSTANCE;
               }

               var1 = var6.next();
               var3 = var2 + 1;
               var7 = new IndexedValue(var2, var1);
               var10 = (Continuation)var13;
               var13.L$0 = var11;
               var13.L$1 = var6;
               var13.I$0 = var3;
               var13.label = 2;
               if (var11.send(var7, var10) == var8) {
                  return var8;
               }

               var9 = var13;
               var2 = var3;
               var4 = var11;
            }
         }
      }), 6, (Object)null);
   }

   // $FF: synthetic method
   public static ReceiveChannel withIndex$default(ReceiveChannel var0, CoroutineContext var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = (CoroutineContext)Dispatchers.getUnconfined();
      }

      return ChannelsKt.withIndex(var0, var1);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final ReceiveChannel zip(ReceiveChannel var0, ReceiveChannel var1) {
      return ChannelsKt.zip$default(var0, var1, (CoroutineContext)null, (Function2)null.INSTANCE, 2, (Object)null);
   }

   public static final <E, R, V> ReceiveChannel<V> zip(ReceiveChannel<? extends E> var0, ReceiveChannel<? extends R> var1, CoroutineContext var2, Function2<? super E, ? super R, ? extends V> var3) {
      return ProduceKt.produce$default((CoroutineScope)GlobalScope.INSTANCE, var2, 0, (CoroutineStart)null, ChannelsKt.consumesAll(var0, var1), (Function2)(new Function2<ProducerScope<? super V>, Continuation<? super Unit>, Object>(var1, var0, var3, (Continuation)null) {
         final ReceiveChannel<R> $other;
         final ReceiveChannel<E> $this_zip;
         final Function2<E, R, V> $transform;
         private Object L$0;
         Object L$1;
         Object L$2;
         Object L$3;
         Object L$4;
         Object L$5;
         int label;

         {
            this.$other = var1;
            this.$this_zip = var2;
            this.$transform = var3;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$other, this.$this_zip, this.$transform, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(ProducerScope<? super V> var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            ReceiveChannel var3;
            Throwable var1094;
            label9722: {
               Throwable var10000;
               ReceiveChannel var1102;
               label9712: {
                  boolean var10001;
                  label9707: {
                     label9706: {
                        label9705: {
                           Object var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           int var2 = this.label;
                           ChannelIterator var4;
                           ChannelIterator var6;
                           ProducerScope var7;
                           <undefinedtype> var8;
                           Object var11;
                           ProducerScope var12;
                           ReceiveChannel var1093;
                           <undefinedtype> var1095;
                           Function2 var1096;
                           Object var1098;
                           Function2 var1100;
                           ChannelIterator var1103;
                           Function2 var1104;
                           ChannelIterator var1105;
                           Object var1106;
                           ProducerScope var1107;
                           Function2 var1108;
                           Object var1111;
                           if (var2 != 0) {
                              if (var2 != 1) {
                                 Function2 var10;
                                 if (var2 != 2) {
                                    if (var2 != 3) {
                                       throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }

                                    var4 = (ChannelIterator)this.L$4;
                                    ReceiveChannel var5 = (ReceiveChannel)this.L$3;
                                    var10 = (Function2)this.L$2;
                                    var6 = (ChannelIterator)this.L$1;
                                    var7 = (ProducerScope)this.L$0;
                                    var3 = var5;

                                    try {
                                       ResultKt.throwOnFailure(var1);
                                    } catch (Throwable var1076) {
                                       var10000 = var1076;
                                       var10001 = false;
                                       break label9705;
                                    }

                                    var8 = this;
                                    var1093 = var5;
                                    var1096 = var10;
                                 } else {
                                    var11 = this.L$5;
                                    var6 = (ChannelIterator)this.L$4;
                                    var3 = (ReceiveChannel)this.L$3;
                                    var10 = (Function2)this.L$2;
                                    var4 = (ChannelIterator)this.L$1;
                                    var7 = (ProducerScope)this.L$0;
                                    var1102 = var3;

                                    try {
                                       ResultKt.throwOnFailure(var1);
                                    } catch (Throwable var1064) {
                                       var10000 = var1064;
                                       var10001 = false;
                                       break label9712;
                                    }

                                    var1103 = var4;
                                    var1098 = var9;
                                    var1095 = this;
                                    var1104 = var10;
                                    var1106 = var1;

                                    label9715: {
                                       try {
                                          if (!(Boolean)var1106) {
                                             break label9715;
                                          }
                                       } catch (Throwable var1079) {
                                          var10000 = var1079;
                                          var10001 = false;
                                          break label9706;
                                       }

                                       try {
                                          var1 = var1104.invoke(var11, var1103.next());
                                          var1095.L$0 = var7;
                                          var1095.L$1 = var1103;
                                          var1095.L$2 = var1104;
                                          var1095.L$3 = var3;
                                          var1095.L$4 = var6;
                                          var1095.L$5 = null;
                                          var1095.label = 3;
                                          var1 = var7.send(var1, var1095);
                                       } catch (Throwable var1080) {
                                          var10000 = var1080;
                                          var10001 = false;
                                          break label9706;
                                       }

                                       if (var1 == var1098) {
                                          return var1098;
                                       }
                                    }

                                    var11 = var1098;
                                    var4 = var6;
                                    var1093 = var3;
                                    var1096 = var1104;
                                    var6 = var1103;
                                    var9 = var11;
                                    var8 = this;
                                 }
                              } else {
                                 var6 = (ChannelIterator)this.L$4;
                                 ReceiveChannel var1097 = (ReceiveChannel)this.L$3;
                                 var1100 = (Function2)this.L$2;
                                 var1103 = (ChannelIterator)this.L$1;
                                 var1107 = (ProducerScope)this.L$0;
                                 var3 = var1097;

                                 try {
                                    ResultKt.throwOnFailure(var1);
                                 } catch (Throwable var1077) {
                                    var10000 = var1077;
                                    var10001 = false;
                                    break label9705;
                                 }

                                 var3 = var1097;
                                 var1098 = var9;
                                 var1095 = this;
                                 var1105 = var1103;
                                 var1102 = var3;

                                 try {
                                    if (!(Boolean)var1) {
                                       break label9707;
                                    }
                                 } catch (Throwable var1065) {
                                    var10000 = var1065;
                                    var10001 = false;
                                    break label9712;
                                 }

                                 var1102 = var3;

                                 try {
                                    var1 = var6.next();
                                 } catch (Throwable var1063) {
                                    var10000 = var1063;
                                    var10001 = false;
                                    break label9712;
                                 }

                                 var1102 = var3;

                                 try {
                                    var1095.L$0 = var1107;
                                 } catch (Throwable var1062) {
                                    var10000 = var1062;
                                    var10001 = false;
                                    break label9712;
                                 }

                                 var1102 = var3;

                                 try {
                                    var1095.L$1 = var1105;
                                 } catch (Throwable var1061) {
                                    var10000 = var1061;
                                    var10001 = false;
                                    break label9712;
                                 }

                                 var1102 = var3;

                                 try {
                                    var1095.L$2 = var1100;
                                 } catch (Throwable var1060) {
                                    var10000 = var1060;
                                    var10001 = false;
                                    break label9712;
                                 }

                                 var1102 = var3;

                                 try {
                                    var1095.L$3 = var3;
                                 } catch (Throwable var1059) {
                                    var10000 = var1059;
                                    var10001 = false;
                                    break label9712;
                                 }

                                 var1102 = var3;

                                 try {
                                    var1095.L$4 = var6;
                                 } catch (Throwable var1058) {
                                    var10000 = var1058;
                                    var10001 = false;
                                    break label9712;
                                 }

                                 var1102 = var3;

                                 try {
                                    var1095.L$5 = var1;
                                 } catch (Throwable var1057) {
                                    var10000 = var1057;
                                    var10001 = false;
                                    break label9712;
                                 }

                                 var1102 = var3;

                                 try {
                                    var1095.label = 2;
                                 } catch (Throwable var1056) {
                                    var10000 = var1056;
                                    var10001 = false;
                                    break label9712;
                                 }

                                 var1102 = var3;

                                 try {
                                    var11 = var1105.hasNext(var1095);
                                 } catch (Throwable var1055) {
                                    var10000 = var1055;
                                    var10001 = false;
                                    break label9712;
                                 }

                                 if (var11 == var1098) {
                                    return var1098;
                                 }

                                 var1111 = var11;
                                 var12 = var1107;
                                 var1108 = var1100;
                                 var1106 = var1111;
                                 var7 = var12;
                                 var1103 = var1105;
                                 var1104 = var1108;
                                 var11 = var1;

                                 label9717: {
                                    try {
                                       if (!(Boolean)var1106) {
                                          break label9717;
                                       }
                                    } catch (Throwable var1078) {
                                       var10000 = var1078;
                                       var10001 = false;
                                       break label9706;
                                    }

                                    try {
                                       var1 = var1104.invoke(var11, var1103.next());
                                       var1095.L$0 = var7;
                                       var1095.L$1 = var1103;
                                       var1095.L$2 = var1104;
                                       var1095.L$3 = var3;
                                       var1095.L$4 = var6;
                                       var1095.L$5 = null;
                                       var1095.label = 3;
                                       var1 = var7.send(var1, var1095);
                                    } catch (Throwable var1066) {
                                       var10000 = var1066;
                                       var10001 = false;
                                       break label9706;
                                    }

                                    if (var1 == var1098) {
                                       return var1098;
                                    }
                                 }

                                 var11 = var1098;
                                 var4 = var6;
                                 var1093 = var3;
                                 var1096 = var1104;
                                 var6 = var1103;
                                 var9 = var11;
                                 var8 = this;
                              }
                           } else {
                              ResultKt.throwOnFailure(var1);
                              var7 = (ProducerScope)this.L$0;
                              var6 = this.$other.iterator();
                              var1093 = this.$this_zip;
                              var1096 = this.$transform;
                              var3 = var1093;

                              try {
                                 var4 = var1093.iterator();
                              } catch (Throwable var1075) {
                                 var10000 = var1075;
                                 var10001 = false;
                                 break label9705;
                              }

                              var8 = this;
                           }

                           while(true) {
                              var3 = var1093;

                              try {
                                 var8.L$0 = var7;
                              } catch (Throwable var1074) {
                                 var10000 = var1074;
                                 var10001 = false;
                                 break;
                              }

                              var3 = var1093;

                              try {
                                 var8.L$1 = var6;
                              } catch (Throwable var1073) {
                                 var10000 = var1073;
                                 var10001 = false;
                                 break;
                              }

                              var3 = var1093;

                              try {
                                 var8.L$2 = var1096;
                              } catch (Throwable var1072) {
                                 var10000 = var1072;
                                 var10001 = false;
                                 break;
                              }

                              var3 = var1093;

                              try {
                                 var8.L$3 = var1093;
                              } catch (Throwable var1071) {
                                 var10000 = var1071;
                                 var10001 = false;
                                 break;
                              }

                              var3 = var1093;

                              try {
                                 var8.L$4 = var4;
                              } catch (Throwable var1070) {
                                 var10000 = var1070;
                                 var10001 = false;
                                 break;
                              }

                              var3 = var1093;

                              try {
                                 var8.L$5 = null;
                              } catch (Throwable var1069) {
                                 var10000 = var1069;
                                 var10001 = false;
                                 break;
                              }

                              var3 = var1093;

                              try {
                                 var8.label = 1;
                              } catch (Throwable var1068) {
                                 var10000 = var1068;
                                 var10001 = false;
                                 break;
                              }

                              var3 = var1093;

                              try {
                                 var1106 = var4.hasNext(var8);
                              } catch (Throwable var1067) {
                                 var10000 = var1067;
                                 var10001 = false;
                                 break;
                              }

                              if (var1106 == var9) {
                                 return var9;
                              }

                              Object var1099 = var1106;
                              var1107 = var7;
                              var1100 = var1096;
                              ReceiveChannel var1110 = var1093;
                              var1098 = var9;
                              var1 = var1099;
                              var1105 = var6;
                              var3 = var1110;
                              var6 = var4;
                              var1095 = var8;
                              var1102 = var1110;

                              try {
                                 if (!(Boolean)var1) {
                                    break label9707;
                                 }
                              } catch (Throwable var1081) {
                                 var10000 = var1081;
                                 var10001 = false;
                                 break label9712;
                              }

                              var1102 = var1110;

                              try {
                                 var1 = var6.next();
                              } catch (Throwable var1082) {
                                 var10000 = var1082;
                                 var10001 = false;
                                 break label9712;
                              }

                              var1102 = var1110;

                              try {
                                 var1095.L$0 = var1107;
                              } catch (Throwable var1083) {
                                 var10000 = var1083;
                                 var10001 = false;
                                 break label9712;
                              }

                              var1102 = var1110;

                              try {
                                 var1095.L$1 = var1105;
                              } catch (Throwable var1084) {
                                 var10000 = var1084;
                                 var10001 = false;
                                 break label9712;
                              }

                              var1102 = var1110;

                              try {
                                 var1095.L$2 = var1100;
                              } catch (Throwable var1085) {
                                 var10000 = var1085;
                                 var10001 = false;
                                 break label9712;
                              }

                              var1102 = var1110;

                              try {
                                 var1095.L$3 = var3;
                              } catch (Throwable var1086) {
                                 var10000 = var1086;
                                 var10001 = false;
                                 break label9712;
                              }

                              var1102 = var1110;

                              try {
                                 var1095.L$4 = var6;
                              } catch (Throwable var1087) {
                                 var10000 = var1087;
                                 var10001 = false;
                                 break label9712;
                              }

                              var1102 = var1110;

                              try {
                                 var1095.L$5 = var1;
                              } catch (Throwable var1088) {
                                 var10000 = var1088;
                                 var10001 = false;
                                 break label9712;
                              }

                              var1102 = var1110;

                              try {
                                 var1095.label = 2;
                              } catch (Throwable var1089) {
                                 var10000 = var1089;
                                 var10001 = false;
                                 break label9712;
                              }

                              var1102 = var1110;

                              try {
                                 var11 = var1105.hasNext(var1095);
                              } catch (Throwable var1090) {
                                 var10000 = var1090;
                                 var10001 = false;
                                 break label9712;
                              }

                              if (var11 == var1098) {
                                 return var1098;
                              }

                              var1111 = var11;
                              var12 = var1107;
                              var1108 = var1100;
                              var1106 = var1111;
                              var7 = var12;
                              var1103 = var1105;
                              var1104 = var1108;
                              var11 = var1;

                              label9720: {
                                 try {
                                    if (!(Boolean)var1106) {
                                       break label9720;
                                    }
                                 } catch (Throwable var1091) {
                                    var10000 = var1091;
                                    var10001 = false;
                                    break label9706;
                                 }

                                 try {
                                    var1 = var1104.invoke(var11, var1103.next());
                                    var1095.L$0 = var7;
                                    var1095.L$1 = var1103;
                                    var1095.L$2 = var1104;
                                    var1095.L$3 = var3;
                                    var1095.L$4 = var6;
                                    var1095.L$5 = null;
                                    var1095.label = 3;
                                    var1 = var7.send(var1, var1095);
                                 } catch (Throwable var1092) {
                                    var10000 = var1092;
                                    var10001 = false;
                                    break label9706;
                                 }

                                 if (var1 == var1098) {
                                    return var1098;
                                 }
                              }

                              <undefinedtype> var1109 = var1095;
                              var11 = var1098;
                              var4 = var6;
                              var1093 = var3;
                              var1096 = var1104;
                              var6 = var1103;
                              var9 = var11;
                              var8 = var1109;
                           }
                        }

                        var1094 = var10000;
                        break label9722;
                     }

                     var1094 = var10000;
                     break label9722;
                  }

                  var1102 = var3;

                  try {
                     Unit var1101 = Unit.INSTANCE;
                  } catch (Throwable var1054) {
                     var10000 = var1054;
                     var10001 = false;
                     break label9712;
                  }

                  ChannelsKt.cancelConsumed(var3, (Throwable)null);
                  return Unit.INSTANCE;
               }

               var1094 = var10000;
               var3 = var1102;
            }

            try {
               throw var1094;
            } finally {
               ChannelsKt.cancelConsumed(var3, var1094);
            }
         }
      }), 6, (Object)null);
   }

   // $FF: synthetic method
   public static ReceiveChannel zip$default(ReceiveChannel var0, ReceiveChannel var1, CoroutineContext var2, Function2 var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = (CoroutineContext)Dispatchers.getUnconfined();
      }

      return ChannelsKt.zip(var0, var1, var2, var3);
   }
}
