package com.tpln.view.adapter.adapterHelper;

import android.animation.Animator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ListUpdateCallback;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tpln.core.exts.ViewKt;
import com.tpln.view.adapter.adapterHelper.animation.AlphaInAnimation;
import com.tpln.view.adapter.adapterHelper.animation.BaseAnimation;
import com.tpln.view.adapter.adapterHelper.animation.ScaleInAnimation;
import com.tpln.view.adapter.adapterHelper.animation.SlideInBottomAnimation;
import com.tpln.view.adapter.adapterHelper.animation.SlideInLeftAnimation;
import com.tpln.view.adapter.adapterHelper.animation.SlideInRightAnimation;
import com.tpln.view.adapter.adapterHelper.diff.BrvahAsyncDiffer;
import com.tpln.view.adapter.adapterHelper.diff.BrvahAsyncDifferConfig;
import com.tpln.view.adapter.adapterHelper.diff.BrvahListUpdateCallback;
import com.tpln.view.adapter.adapterHelper.listener.BaseListenerImp;
import com.tpln.view.adapter.adapterHelper.listener.GridSpanSizeLookup;
import com.tpln.view.adapter.adapterHelper.listener.OnItemChildClickListener;
import com.tpln.view.adapter.adapterHelper.listener.OnItemChildLongClickListener;
import com.tpln.view.adapter.adapterHelper.listener.OnItemClickListener;
import com.tpln.view.adapter.adapterHelper.listener.OnItemLongClickListener;
import com.tpln.view.adapter.adapterHelper.module.BaseDraggableModule;
import com.tpln.view.adapter.adapterHelper.module.BaseLoadMoreModule;
import com.tpln.view.adapter.adapterHelper.module.BaseUpFetchModule;
import com.tpln.view.adapter.adapterHelper.module.DraggableModule;
import com.tpln.view.adapter.adapterHelper.module.LoadMoreModule;
import com.tpln.view.adapter.adapterHelper.module.UpFetchModule;
import com.tpln.view.adapter.adapterHelper.util.AdapterUtilsKt;
import com.tpln.view.adapter.adapterHelper.viewholder.BaseViewHolder;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericSignatureFormatError;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.MalformedParameterizedTypeException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u0098\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000 ü\u0001*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00020\u00042\u00020\u00052\u00020\u0006:\u0004û\u0001ü\u0001B#\b\u0007\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u0010\u0010{\u001a\u00020|2\u0006\u0010}\u001a\u00020~H\u0002J\u0016\u0010\u007f\u001a\u00020|2\u000e\b\u0001\u0010\u0080\u0001\u001a\u00030\u0081\u0001\"\u00020\bJ\u0017\u0010\u0082\u0001\u001a\u00020|2\u000e\b\u0001\u0010\u0080\u0001\u001a\u00030\u0081\u0001\"\u00020\bJ\u0019\u0010\u0083\u0001\u001a\u00020|2\b\b\u0001\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0003\u0010\u0084\u0001J\"\u0010\u0083\u0001\u001a\u00020|2\t\b\u0001\u0010\u0085\u0001\u001a\u00020\b2\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0003\u0010\u0086\u0001J$\u0010\u0083\u0001\u001a\u00020|2\t\b\u0001\u0010\u0085\u0001\u001a\u00020\b2\u000e\u0010\u0087\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0088\u0001H\u0016J\u001b\u0010\u0083\u0001\u001a\u00020|2\u0010\b\u0001\u0010\u0087\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0088\u0001H\u0016J)\u0010\u0089\u0001\u001a\u00020\b2\b\u0010\u008a\u0001\u001a\u00030\u008b\u00012\t\b\u0002\u0010\u008c\u0001\u001a\u00020\b2\t\b\u0002\u0010\u008d\u0001\u001a\u00020\bH\u0007J)\u0010\u008e\u0001\u001a\u00020\b2\b\u0010\u008a\u0001\u001a\u00030\u008b\u00012\t\b\u0002\u0010\u008c\u0001\u001a\u00020\b2\t\b\u0002\u0010\u008d\u0001\u001a\u00020\bH\u0007J!\u0010\u008f\u0001\u001a\u00020|2\u0007\u0010\u0090\u0001\u001a\u00028\u00012\u0007\u0010\u0091\u0001\u001a\u00020\bH\u0014¢\u0006\u0003\u0010\u0092\u0001J\t\u0010\u0093\u0001\u001a\u00020|H\u0002J\u0012\u0010\u0094\u0001\u001a\u00020|2\u0007\u0010\u0095\u0001\u001a\u00020\bH\u0004J)\u0010\u0096\u0001\u001a\u00020|2\u0006\u0010}\u001a\u00028\u00012\u0007\u0010\u0097\u0001\u001a\u00028\u00002\u0007\u0010\u0085\u0001\u001a\u00020\bH$¢\u0006\u0003\u0010\u0098\u0001J1\u0010\u0096\u0001\u001a\u00020|2\u0006\u0010}\u001a\u00028\u00012\u0007\u0010\u0097\u0001\u001a\u00028\u00002\u000f\u0010\u0099\u0001\u001a\n\u0012\u0005\u0012\u00030\u009b\u00010\u009a\u0001H\u0014¢\u0006\u0003\u0010\u009c\u0001J)\u0010\u009d\u0001\u001a\u0004\u0018\u00018\u00012\f\u0010\u009e\u0001\u001a\u0007\u0012\u0002\b\u00030\u009f\u00012\b\u0010\u008a\u0001\u001a\u00030\u008b\u0001H\u0002¢\u0006\u0003\u0010 \u0001J\u0019\u0010¡\u0001\u001a\u00028\u00012\b\u0010\u008a\u0001\u001a\u00030\u008b\u0001H\u0014¢\u0006\u0003\u0010¢\u0001J#\u0010¡\u0001\u001a\u00028\u00012\b\u0010£\u0001\u001a\u00030¤\u00012\b\b\u0001\u0010\u0007\u001a\u00020\bH\u0014¢\u0006\u0003\u0010¥\u0001J\r\u0010¦\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u001aJ\r\u0010§\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u001aJ\t\u0010¨\u0001\u001a\u00020\bH\u0016J\t\u0010©\u0001\u001a\u00020\bH\u0014J\u0012\u0010ª\u0001\u001a\u00020\b2\u0007\u0010\u0085\u0001\u001a\u00020\bH\u0014J\u000f\u0010«\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000QH\u0007J\r\u0010¬\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000QJ\u001e\u0010\u00ad\u0001\u001a\t\u0012\u0002\b\u0003\u0018\u00010\u009f\u00012\f\u0010\u009e\u0001\u001a\u0007\u0012\u0002\b\u00030\u009f\u0001H\u0002J\u001a\u0010®\u0001\u001a\u00028\u00002\t\b\u0001\u0010\u0085\u0001\u001a\u00020\bH\u0016¢\u0006\u0003\u0010¯\u0001J\t\u0010°\u0001\u001a\u00020\bH\u0016J\u0013\u0010±\u0001\u001a\u00030²\u00012\u0007\u0010\u0085\u0001\u001a\u00020\bH\u0016J\u001c\u0010³\u0001\u001a\u0004\u0018\u00018\u00002\t\b\u0001\u0010\u0085\u0001\u001a\u00020\bH\u0016¢\u0006\u0003\u0010¯\u0001J\u001a\u0010´\u0001\u001a\u00020\b2\t\u0010\u0097\u0001\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0003\u0010µ\u0001J\u0012\u0010¶\u0001\u001a\u00020\b2\u0007\u0010\u0085\u0001\u001a\u00020\bH\u0016J\t\u0010·\u0001\u001a\u0004\u0018\u00010\\J\t\u0010¸\u0001\u001a\u0004\u0018\u00010^J\t\u0010¹\u0001\u001a\u0004\u0018\u00010`J\t\u0010º\u0001\u001a\u0004\u0018\u00010bJ\u001e\u0010»\u0001\u001a\u0005\u0018\u00010\u008b\u00012\u0007\u0010\u0085\u0001\u001a\u00020\b2\t\b\u0001\u0010¼\u0001\u001a\u00020\bJ\u0007\u0010½\u0001\u001a\u00020\u0014J\u0007\u0010¾\u0001\u001a\u00020\u0014J\u0007\u0010¿\u0001\u001a\u00020\u0014J\t\u0010À\u0001\u001a\u00020\u0014H\u0016J\u0012\u0010Á\u0001\u001a\u00020\u00142\u0007\u0010Â\u0001\u001a\u00020\bH\u0014J\u0011\u0010Ã\u0001\u001a\u00020|2\u0006\u0010m\u001a\u00020dH\u0016J \u0010Ä\u0001\u001a\u00020|2\u0006\u0010}\u001a\u00028\u00012\u0007\u0010\u0085\u0001\u001a\u00020\bH\u0016¢\u0006\u0003\u0010\u0092\u0001J0\u0010Ä\u0001\u001a\u00020|2\u0006\u0010}\u001a\u00028\u00012\u0007\u0010\u0085\u0001\u001a\u00020\b2\u000e\u0010\u0099\u0001\u001a\t\u0012\u0005\u0012\u00030\u009b\u00010\nH\u0016¢\u0006\u0003\u0010Å\u0001J\"\u0010Æ\u0001\u001a\u00028\u00012\b\u0010£\u0001\u001a\u00030¤\u00012\u0007\u0010\u0091\u0001\u001a\u00020\bH\u0014¢\u0006\u0003\u0010¥\u0001J\"\u0010Ç\u0001\u001a\u00028\u00012\b\u0010£\u0001\u001a\u00030¤\u00012\u0007\u0010\u0091\u0001\u001a\u00020\bH\u0016¢\u0006\u0003\u0010¥\u0001J\u0011\u0010È\u0001\u001a\u00020|2\u0006\u0010m\u001a\u00020dH\u0016J!\u0010É\u0001\u001a\u00020|2\u0007\u0010\u0090\u0001\u001a\u00028\u00012\u0007\u0010\u0091\u0001\u001a\u00020\bH\u0014¢\u0006\u0003\u0010\u0092\u0001J\u0017\u0010Ê\u0001\u001a\u00020|2\u0006\u0010}\u001a\u00028\u0001H\u0016¢\u0006\u0003\u0010Ë\u0001J\u0017\u0010Ì\u0001\u001a\u00020|2\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0003\u0010\u0084\u0001J\u0014\u0010Ì\u0001\u001a\u00020|2\t\b\u0001\u0010\u0085\u0001\u001a\u00020\bH\u0017J\u0007\u0010Í\u0001\u001a\u00020|J\u0007\u0010Î\u0001\u001a\u00020|J\u0014\u0010Ï\u0001\u001a\u00020|2\t\b\u0001\u0010\u0085\u0001\u001a\u00020\bH\u0016J\u0007\u0010Ð\u0001\u001a\u00020|J\u0011\u0010Ñ\u0001\u001a\u00020|2\b\u0010Ò\u0001\u001a\u00030\u008b\u0001J\u0011\u0010Ó\u0001\u001a\u00020|2\b\u0010Ô\u0001\u001a\u00030\u008b\u0001J\u0019\u0010Õ\u0001\u001a\u00020|2\u000e\u0010\u0087\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0088\u0001H\u0017J\u0011\u0010Ö\u0001\u001a\u00020|2\b\u0010×\u0001\u001a\u00030Ø\u0001J\"\u0010Ù\u0001\u001a\u00020|2\t\b\u0001\u0010\u008c\u0001\u001a\u00020\b2\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0003\u0010\u0086\u0001J\u0017\u0010Ú\u0001\u001a\u00020|2\u000e\u0010Û\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000Ü\u0001J\u0017\u0010Ý\u0001\u001a\u00020|2\u000e\u0010Þ\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000ß\u0001J$\u0010à\u0001\u001a\u00020|2\n\b\u0001\u0010á\u0001\u001a\u00030â\u00012\r\u0010ã\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016J\u001a\u0010à\u0001\u001a\u00020|2\u000f\u0010ã\u0001\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\nH\u0016J\u0011\u0010ä\u0001\u001a\u00020|2\b\u0010å\u0001\u001a\u00030\u008b\u0001J\u000f\u0010ä\u0001\u001a\u00020|2\u0006\u0010\u0007\u001a\u00020\bJ)\u0010æ\u0001\u001a\u00020\b2\b\u0010\u008a\u0001\u001a\u00030\u008b\u00012\t\b\u0002\u0010\u008c\u0001\u001a\u00020\b2\t\b\u0002\u0010\u008d\u0001\u001a\u00020\bH\u0007J\u0011\u0010ç\u0001\u001a\u00020|2\u0006\u0010}\u001a\u00020~H\u0014J\u0014\u0010è\u0001\u001a\u00020|2\t\u0010é\u0001\u001a\u0004\u0018\u00010jH\u0016J)\u0010ê\u0001\u001a\u00020\b2\b\u0010\u008a\u0001\u001a\u00030\u008b\u00012\t\b\u0002\u0010\u008c\u0001\u001a\u00020\b2\t\b\u0002\u0010\u008d\u0001\u001a\u00020\bH\u0007J\u001b\u0010ë\u0001\u001a\u00020|2\u0010\u0010ã\u0001\u001a\u000b\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0088\u0001H\u0016J\u0019\u0010ì\u0001\u001a\u00020|2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\nH\u0017J\u001a\u0010í\u0001\u001a\u00020|2\u000f\u0010ã\u0001\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\nH\u0016J\u001c\u0010î\u0001\u001a\u00020|2\b\u0010ï\u0001\u001a\u00030\u008b\u00012\u0007\u0010\u0085\u0001\u001a\u00020\bH\u0014J\u0014\u0010ð\u0001\u001a\u00020|2\t\u0010ñ\u0001\u001a\u0004\u0018\u00010\\H\u0016J\u001c\u0010ò\u0001\u001a\u00020\u00142\b\u0010ï\u0001\u001a\u00030\u008b\u00012\u0007\u0010\u0085\u0001\u001a\u00020\bH\u0014J\u0014\u0010ó\u0001\u001a\u00020|2\t\u0010ñ\u0001\u001a\u0004\u0018\u00010^H\u0016J\u001c\u0010ô\u0001\u001a\u00020|2\b\u0010ï\u0001\u001a\u00030\u008b\u00012\u0007\u0010\u0085\u0001\u001a\u00020\bH\u0014J\u0014\u0010õ\u0001\u001a\u00020|2\t\u0010ñ\u0001\u001a\u0004\u0018\u00010`H\u0016J\u001c\u0010ö\u0001\u001a\u00020\u00142\b\u0010ï\u0001\u001a\u00030\u008b\u00012\u0007\u0010\u0085\u0001\u001a\u00020\bH\u0014J\u0014\u0010÷\u0001\u001a\u00020|2\t\u0010ñ\u0001\u001a\u0004\u0018\u00010bH\u0016J\u001c\u0010ø\u0001\u001a\u00020|2\b\u0010ù\u0001\u001a\u00030ú\u00012\u0007\u0010\u008c\u0001\u001a\u00020\bH\u0014R(\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\r@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001c\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR0\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\n@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0011\u0010%\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0013\u0010)\u001a\u0004\u0018\u00010*8F¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0013\u0010-\u001a\u0004\u0018\u00010.8F¢\u0006\u0006\u001a\u0004\b/\u00100R\u0011\u00101\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b2\u00103R\u001a\u00104\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0016\"\u0004\b6\u0010\u0018R\u0011\u00107\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b8\u00103R\u001a\u00109\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0016\"\u0004\b;\u0010\u0018R\u0013\u0010<\u001a\u0004\u0018\u00010.8F¢\u0006\u0006\u001a\u0004\b=\u00100R\u0011\u0010>\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b?\u00103R\u001a\u0010@\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0016\"\u0004\bB\u0010\u0018R\u0011\u0010C\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\bD\u00103R\u001a\u0010E\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\u0016\"\u0004\bG\u0010\u0018R\u001a\u0010H\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\u0016\"\u0004\bI\u0010\u0018R\u001a\u0010J\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u0016\"\u0004\bK\u0010\u0018R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010L\u001a\u00020M8F¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0016\u0010P\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010QX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010R\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020*X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010W\u001a\u0004\u0018\u00010MX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010O\"\u0004\bY\u0010ZR\u0010\u0010[\u001a\u0004\u0018\u00010\\X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010]\u001a\u0004\u0018\u00010^X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010_\u001a\u0004\u0018\u00010`X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010a\u001a\u0004\u0018\u00010bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010c\u001a\u0004\u0018\u00010dX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\u0010\u0010i\u001a\u0004\u0018\u00010jX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010k\u001a\u0004\u0018\u00010lX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010m\u001a\u00020d2\u0006\u0010\f\u001a\u00020d8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bn\u0010f\"\u0004\bo\u0010hR\u0011\u0010p\u001a\u00020l8F¢\u0006\u0006\u001a\u0004\bq\u0010rR*\u0010s\u001a\b\u0012\u0004\u0012\u00020d0t8\u0006@\u0006X\u0087.¢\u0006\u0014\n\u0000\u0012\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010z¨\u0006ý\u0001"},
   d2 = {"Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter;", "T", "VH", "Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapterModuleImp;", "Lcom/tpln/view/adapter/adapterHelper/listener/BaseListenerImp;", "layoutResId", "", "data", "", "(ILjava/util/List;)V", "value", "Lcom/tpln/view/adapter/adapterHelper/animation/BaseAnimation;", "adapterAnimation", "getAdapterAnimation", "()Lcom/tpln/view/adapter/adapterHelper/animation/BaseAnimation;", "setAdapterAnimation", "(Lcom/tpln/view/adapter/adapterHelper/animation/BaseAnimation;)V", "animationEnable", "", "getAnimationEnable", "()Z", "setAnimationEnable", "(Z)V", "childClickViewIds", "Ljava/util/LinkedHashSet;", "childLongClickViewIds", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "<set-?>", "getData", "()Ljava/util/List;", "setData$view_release", "(Ljava/util/List;)V", "draggableModule", "Lcom/tpln/view/adapter/adapterHelper/module/BaseDraggableModule;", "getDraggableModule", "()Lcom/tpln/view/adapter/adapterHelper/module/BaseDraggableModule;", "emptyLayout", "Landroid/widget/FrameLayout;", "getEmptyLayout", "()Landroid/widget/FrameLayout;", "footerLayout", "Landroid/widget/LinearLayout;", "getFooterLayout", "()Landroid/widget/LinearLayout;", "footerLayoutCount", "getFooterLayoutCount", "()I", "footerViewAsFlow", "getFooterViewAsFlow", "setFooterViewAsFlow", "footerViewPosition", "getFooterViewPosition", "footerWithEmptyEnable", "getFooterWithEmptyEnable", "setFooterWithEmptyEnable", "headerLayout", "getHeaderLayout", "headerLayoutCount", "getHeaderLayoutCount", "headerViewAsFlow", "getHeaderViewAsFlow", "setHeaderViewAsFlow", "headerViewPosition", "getHeaderViewPosition", "headerWithEmptyEnable", "getHeaderWithEmptyEnable", "setHeaderWithEmptyEnable", "isAnimationFirstOnly", "setAnimationFirstOnly", "isUseEmpty", "setUseEmpty", "loadMoreModule", "Lcom/tpln/view/adapter/adapterHelper/module/BaseLoadMoreModule;", "getLoadMoreModule", "()Lcom/tpln/view/adapter/adapterHelper/module/BaseLoadMoreModule;", "mDiffHelper", "Lcom/tpln/view/adapter/adapterHelper/diff/BrvahAsyncDiffer;", "mDraggableModule", "mEmptyLayout", "mFooterLayout", "mHeaderLayout", "mLastPosition", "mLoadMoreModule", "getMLoadMoreModule$view_release", "setMLoadMoreModule$view_release", "(Lcom/tpln/view/adapter/adapterHelper/module/BaseLoadMoreModule;)V", "mOnItemChildClickListener", "Lcom/tpln/view/adapter/adapterHelper/listener/OnItemChildClickListener;", "mOnItemChildLongClickListener", "Lcom/tpln/view/adapter/adapterHelper/listener/OnItemChildLongClickListener;", "mOnItemClickListener", "Lcom/tpln/view/adapter/adapterHelper/listener/OnItemClickListener;", "mOnItemLongClickListener", "Lcom/tpln/view/adapter/adapterHelper/listener/OnItemLongClickListener;", "mRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getMRecyclerView$view_release", "()Landroidx/recyclerview/widget/RecyclerView;", "setMRecyclerView$view_release", "(Landroidx/recyclerview/widget/RecyclerView;)V", "mSpanSizeLookup", "Lcom/tpln/view/adapter/adapterHelper/listener/GridSpanSizeLookup;", "mUpFetchModule", "Lcom/tpln/view/adapter/adapterHelper/module/BaseUpFetchModule;", "recyclerView", "getRecyclerView", "setRecyclerView", "upFetchModule", "getUpFetchModule", "()Lcom/tpln/view/adapter/adapterHelper/module/BaseUpFetchModule;", "weakRecyclerView", "Ljava/lang/ref/WeakReference;", "getWeakRecyclerView$annotations", "()V", "getWeakRecyclerView", "()Ljava/lang/ref/WeakReference;", "setWeakRecyclerView", "(Ljava/lang/ref/WeakReference;)V", "addAnimation", "", "holder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "addChildClickViewIds", "viewIds", "", "addChildLongClickViewIds", "addData", "(Ljava/lang/Object;)V", "position", "(ILjava/lang/Object;)V", "newData", "", "addFooterView", "view", "Landroid/view/View;", "index", "orientation", "addHeaderView", "bindViewClickListener", "viewHolder", "viewType", "(Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;I)V", "checkModule", "compatibilityDataSizeChanged", "size", "convert", "item", "(Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;Ljava/lang/Object;I)V", "payloads", "", "", "(Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;Ljava/lang/Object;Ljava/util/List;)V", "createBaseGenericKInstance", "z", "Ljava/lang/Class;", "(Ljava/lang/Class;Landroid/view/View;)Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;", "createBaseViewHolder", "(Landroid/view/View;)Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;", "parent", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;I)Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;", "getChildClickViewIds", "getChildLongClickViewIds", "getClickDelayTime", "getDefItemCount", "getDefItemViewType", "getDiffHelper", "getDiffer", "getInstancedGenericKClass", "getItem", "(I)Ljava/lang/Object;", "getItemCount", "getItemId", "", "getItemOrNull", "getItemPosition", "(Ljava/lang/Object;)I", "getItemViewType", "getOnItemChildClickListener", "getOnItemChildLongClickListener", "getOnItemClickListener", "getOnItemLongClickListener", "getViewByPosition", "viewId", "hasEmptyView", "hasFooterLayout", "hasHeaderLayout", "isClickShowTips", "isFixedViewType", "type", "onAttachedToRecyclerView", "onBindViewHolder", "(Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;ILjava/util/List;)V", "onCreateDefViewHolder", "onCreateViewHolder", "onDetachedFromRecyclerView", "onItemViewHolderCreated", "onViewAttachedToWindow", "(Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;)V", "remove", "removeAllFooterView", "removeAllHeaderView", "removeAt", "removeEmptyView", "removeFooterView", "footer", "removeHeaderView", "header", "replaceData", "setAnimationWithDefault", "animationType", "Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter$AnimationType;", "setData", "setDiffCallback", "diffCallback", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "setDiffConfig", "config", "Lcom/tpln/view/adapter/adapterHelper/diff/BrvahAsyncDifferConfig;", "setDiffNewData", "diffResult", "Landroidx/recyclerview/widget/DiffUtil$DiffResult;", "list", "setEmptyView", "emptyView", "setFooterView", "setFullSpan", "setGridSpanSizeLookup", "spanSizeLookup", "setHeaderView", "setList", "setNewData", "setNewInstance", "setOnItemChildClick", "v", "setOnItemChildClickListener", "listener", "setOnItemChildLongClick", "setOnItemChildLongClickListener", "setOnItemClick", "setOnItemClickListener", "setOnItemLongClick", "setOnItemLongClickListener", "startAnim", "anim", "Landroid/animation/Animator;", "AnimationType", "Companion", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class BaseQuickAdapter<T, VH extends BaseViewHolder> extends RecyclerView.Adapter<VH> implements BaseQuickAdapterModuleImp, BaseListenerImp {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final int EMPTY_VIEW = 268436821;
   public static final int FOOTER_VIEW = 268436275;
   public static final int HEADER_VIEW = 268435729;
   public static final int LOAD_MORE_VIEW = 268436002;
   private BaseAnimation adapterAnimation;
   private boolean animationEnable;
   private final LinkedHashSet<Integer> childClickViewIds;
   private final LinkedHashSet<Integer> childLongClickViewIds;
   private List<T> data;
   private boolean footerViewAsFlow;
   private boolean footerWithEmptyEnable;
   private boolean headerViewAsFlow;
   private boolean headerWithEmptyEnable;
   private boolean isAnimationFirstOnly;
   private boolean isUseEmpty;
   private final int layoutResId;
   private BrvahAsyncDiffer<T> mDiffHelper;
   private BaseDraggableModule mDraggableModule;
   private FrameLayout mEmptyLayout;
   private LinearLayout mFooterLayout;
   private LinearLayout mHeaderLayout;
   private int mLastPosition;
   private BaseLoadMoreModule mLoadMoreModule;
   private OnItemChildClickListener mOnItemChildClickListener;
   private OnItemChildLongClickListener mOnItemChildLongClickListener;
   private OnItemClickListener mOnItemClickListener;
   private OnItemLongClickListener mOnItemLongClickListener;
   private RecyclerView mRecyclerView;
   private GridSpanSizeLookup mSpanSizeLookup;
   private BaseUpFetchModule mUpFetchModule;
   public WeakReference<RecyclerView> weakRecyclerView;

   // $FF: synthetic method
   public static boolean $r8$lambda$_ZmoinmHDWnJ9nYtzdiizYC5rJk/* $FF was: $r8$lambda$-ZmoinmHDWnJ9nYtzdiizYC5rJk*/(BaseViewHolder var0, BaseQuickAdapter var1, View var2) {
      return bindViewClickListener$lambda-13$lambda-12$lambda-11(var0, var1, var2);
   }

   // $FF: synthetic method
   public static boolean $r8$lambda$yvShgH_ztcLgmtIq3xH9D6X1g88/* $FF was: $r8$lambda$yvShgH-ztcLgmtIq3xH9D6X1g88*/(BaseViewHolder var0, BaseQuickAdapter var1, View var2) {
      return bindViewClickListener$lambda-8$lambda-7(var0, var1, var2);
   }

   public BaseQuickAdapter(int var1) {
      this(var1, (List)null, 2, (DefaultConstructorMarker)null);
   }

   public BaseQuickAdapter(int var1, List<T> var2) {
      this.layoutResId = var1;
      List var3 = var2;
      if (var2 == null) {
         var3 = (List)(new ArrayList());
      }

      this.data = var3;
      this.isUseEmpty = true;
      this.isAnimationFirstOnly = true;
      this.mLastPosition = -1;
      this.checkModule();
      this.childClickViewIds = new LinkedHashSet();
      this.childLongClickViewIds = new LinkedHashSet();
   }

   // $FF: synthetic method
   public BaseQuickAdapter(int var1, List var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      this(var1, var2);
   }

   private final void addAnimation(RecyclerView.ViewHolder var1) {
      if (this.animationEnable && (!this.isAnimationFirstOnly || var1.getLayoutPosition() > this.mLastPosition)) {
         BaseAnimation var5 = this.adapterAnimation;
         BaseAnimation var4 = var5;
         if (var5 == null) {
            var4 = (BaseAnimation)(new AlphaInAnimation(0.0F, 1, (DefaultConstructorMarker)null));
         }

         View var7 = var1.itemView;
         Intrinsics.checkNotNullExpressionValue(var7, "holder.itemView");
         Animator[] var6 = var4.animators(var7);
         int var2 = 0;

         for(int var3 = var6.length; var2 < var3; ++var2) {
            this.startAnim(var6[var2], var1.getLayoutPosition());
         }

         this.mLastPosition = var1.getLayoutPosition();
      }

   }

   // $FF: synthetic method
   public static int addFooterView$default(BaseQuickAdapter var0, View var1, int var2, int var3, int var4, Object var5) {
      if (var5 == null) {
         if ((var4 & 2) != 0) {
            var2 = -1;
         }

         if ((var4 & 4) != 0) {
            var3 = 1;
         }

         return var0.addFooterView(var1, var2, var3);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addFooterView");
      }
   }

   // $FF: synthetic method
   public static int addHeaderView$default(BaseQuickAdapter var0, View var1, int var2, int var3, int var4, Object var5) {
      if (var5 == null) {
         if ((var4 & 2) != 0) {
            var2 = -1;
         }

         if ((var4 & 4) != 0) {
            var3 = 1;
         }

         return var0.addHeaderView(var1, var2, var3);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addHeaderView");
      }
   }

   private static final boolean bindViewClickListener$lambda_13$lambda_12$lambda_11/* $FF was: bindViewClickListener$lambda-13$lambda-12$lambda-11*/(BaseViewHolder var0, BaseQuickAdapter var1, View var2) {
      Intrinsics.checkNotNullParameter(var0, "$viewHolder");
      Intrinsics.checkNotNullParameter(var1, "this$0");
      int var3 = var0.getAdapterPosition();
      if (var3 == -1) {
         return false;
      } else {
         int var4 = var1.getHeaderLayoutCount();
         Intrinsics.checkNotNullExpressionValue(var2, "v");
         return var1.setOnItemChildLongClick(var2, var3 - var4);
      }
   }

   private static final boolean bindViewClickListener$lambda_8$lambda_7/* $FF was: bindViewClickListener$lambda-8$lambda-7*/(BaseViewHolder var0, BaseQuickAdapter var1, View var2) {
      Intrinsics.checkNotNullParameter(var0, "$viewHolder");
      Intrinsics.checkNotNullParameter(var1, "this$0");
      int var3 = var0.getAdapterPosition();
      if (var3 == -1) {
         return false;
      } else {
         int var4 = var1.getHeaderLayoutCount();
         Intrinsics.checkNotNullExpressionValue(var2, "v");
         return var1.setOnItemLongClick(var2, var3 - var4);
      }
   }

   private final void checkModule() {
      if (this instanceof LoadMoreModule) {
         this.mLoadMoreModule = this.addLoadMoreModule(this);
      }

      if (this instanceof UpFetchModule) {
         this.mUpFetchModule = this.addUpFetchModule(this);
      }

      if (this instanceof DraggableModule) {
         this.mDraggableModule = this.addDraggableModule(this);
      }

   }

   private final VH createBaseGenericKInstance(Class<?> var1, View var2) {
      NoSuchMethodException var46;
      label131: {
         IllegalAccessException var45;
         label132: {
            InstantiationException var44;
            label133: {
               InvocationTargetException var10000;
               label118: {
                  boolean var3;
                  boolean var10001;
                  try {
                     var3 = var1.isMemberClass();
                  } catch (NoSuchMethodException var32) {
                     var46 = var32;
                     var10001 = false;
                     break label131;
                  } catch (IllegalAccessException var33) {
                     var45 = var33;
                     var10001 = false;
                     break label132;
                  } catch (InstantiationException var34) {
                     var44 = var34;
                     var10001 = false;
                     break label133;
                  } catch (InvocationTargetException var35) {
                     var10000 = var35;
                     var10001 = false;
                     break label118;
                  }

                  BaseViewHolder var38;
                  label119: {
                     Object var37;
                     NullPointerException var39;
                     label120: {
                        Constructor var36;
                        if (var3) {
                           try {
                              if (!Modifier.isStatic(var1.getModifiers())) {
                                 var36 = var1.getDeclaredConstructor(this.getClass(), View.class);
                                 Intrinsics.checkNotNullExpressionValue(var36, "z.getDeclaredConstructor…aClass, View::class.java)");
                                 var36.setAccessible(true);
                                 var37 = var36.newInstance(this, var2);
                                 break label120;
                              }
                           } catch (NoSuchMethodException var28) {
                              var46 = var28;
                              var10001 = false;
                              break label131;
                           } catch (IllegalAccessException var29) {
                              var45 = var29;
                              var10001 = false;
                              break label132;
                           } catch (InstantiationException var30) {
                              var44 = var30;
                              var10001 = false;
                              break label133;
                           } catch (InvocationTargetException var31) {
                              var10000 = var31;
                              var10001 = false;
                              break label118;
                           }
                        }

                        try {
                           var36 = var1.getDeclaredConstructor(View.class);
                           Intrinsics.checkNotNullExpressionValue(var36, "z.getDeclaredConstructor(View::class.java)");
                           var36.setAccessible(true);
                           var37 = var36.newInstance(var2);
                        } catch (NoSuchMethodException var24) {
                           var46 = var24;
                           var10001 = false;
                           break label131;
                        } catch (IllegalAccessException var25) {
                           var45 = var25;
                           var10001 = false;
                           break label132;
                        } catch (InstantiationException var26) {
                           var44 = var26;
                           var10001 = false;
                           break label133;
                        } catch (InvocationTargetException var27) {
                           var10000 = var27;
                           var10001 = false;
                           break label118;
                        }

                        if (var37 == null) {
                           try {
                              var39 = new NullPointerException("null cannot be cast to non-null type VH of com.tpln.view.adapter.adapterHelper.BaseQuickAdapter");
                              throw var39;
                           } catch (NoSuchMethodException var12) {
                              var46 = var12;
                              var10001 = false;
                              break label131;
                           } catch (IllegalAccessException var13) {
                              var45 = var13;
                              var10001 = false;
                              break label132;
                           } catch (InstantiationException var14) {
                              var44 = var14;
                              var10001 = false;
                              break label133;
                           } catch (InvocationTargetException var15) {
                              var10000 = var15;
                              var10001 = false;
                              break label118;
                           }
                        }

                        try {
                           var38 = (BaseViewHolder)var37;
                           break label119;
                        } catch (NoSuchMethodException var16) {
                           var46 = var16;
                           var10001 = false;
                           break label131;
                        } catch (IllegalAccessException var17) {
                           var45 = var17;
                           var10001 = false;
                           break label132;
                        } catch (InstantiationException var18) {
                           var44 = var18;
                           var10001 = false;
                           break label133;
                        } catch (InvocationTargetException var19) {
                           var10000 = var19;
                           var10001 = false;
                           break label118;
                        }
                     }

                     if (var37 == null) {
                        try {
                           var39 = new NullPointerException("null cannot be cast to non-null type VH of com.tpln.view.adapter.adapterHelper.BaseQuickAdapter");
                           throw var39;
                        } catch (NoSuchMethodException var4) {
                           var46 = var4;
                           var10001 = false;
                           break label131;
                        } catch (IllegalAccessException var5) {
                           var45 = var5;
                           var10001 = false;
                           break label132;
                        } catch (InstantiationException var6) {
                           var44 = var6;
                           var10001 = false;
                           break label133;
                        } catch (InvocationTargetException var7) {
                           var10000 = var7;
                           var10001 = false;
                           break label118;
                        }
                     }

                     try {
                        var38 = (BaseViewHolder)var37;
                     } catch (NoSuchMethodException var20) {
                        var46 = var20;
                        var10001 = false;
                        break label131;
                     } catch (IllegalAccessException var21) {
                        var45 = var21;
                        var10001 = false;
                        break label132;
                     } catch (InstantiationException var22) {
                        var44 = var22;
                        var10001 = false;
                        break label133;
                     } catch (InvocationTargetException var23) {
                        var10000 = var23;
                        var10001 = false;
                        break label118;
                     }
                  }

                  try {
                     return var38;
                  } catch (NoSuchMethodException var8) {
                     var46 = var8;
                     var10001 = false;
                     break label131;
                  } catch (InstantiationException var9) {
                     var44 = var9;
                     var10001 = false;
                     break label133;
                  } catch (InvocationTargetException var10) {
                     var10000 = var10;
                     var10001 = false;
                  } catch (IllegalAccessException var11) {
                     var45 = var11;
                     var10001 = false;
                     break label132;
                  }
               }

               InvocationTargetException var40 = var10000;
               var40.printStackTrace();
               return null;
            }

            InstantiationException var41 = var44;
            var41.printStackTrace();
            return null;
         }

         IllegalAccessException var42 = var45;
         var42.printStackTrace();
         return null;
      }

      NoSuchMethodException var43 = var46;
      var43.printStackTrace();
      return null;
   }

   private final Class<?> getInstancedGenericKClass(Class<?> var1) {
      MalformedParameterizedTypeException var10000;
      label94: {
         GenericSignatureFormatError var23;
         label95: {
            TypeNotPresentException var22;
            label81: {
               boolean var10001;
               Type[] var18;
               try {
                  Type var17 = var1.getGenericSuperclass();
                  if (!(var17 instanceof ParameterizedType)) {
                     return null;
                  }

                  var18 = ((ParameterizedType)var17).getActualTypeArguments();
                  Intrinsics.checkNotNullExpressionValue(var18, "types");
               } catch (GenericSignatureFormatError var14) {
                  var23 = var14;
                  var10001 = false;
                  break label95;
               } catch (TypeNotPresentException var15) {
                  var22 = var15;
                  var10001 = false;
                  break label81;
               } catch (MalformedParameterizedTypeException var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label94;
               }

               int var2 = 0;

               int var3;
               try {
                  var3 = var18.length;
               } catch (GenericSignatureFormatError var11) {
                  var23 = var11;
                  var10001 = false;
                  break label95;
               } catch (TypeNotPresentException var12) {
                  var22 = var12;
                  var10001 = false;
                  break label81;
               } catch (MalformedParameterizedTypeException var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label94;
               }

               while(true) {
                  if (var2 >= var3) {
                     return null;
                  }

                  Type var4 = var18[var2];

                  label66: {
                     try {
                        if (var4 instanceof Class) {
                           if (BaseViewHolder.class.isAssignableFrom((Class)var4)) {
                              return (Class)var4;
                           }
                           break label66;
                        }
                     } catch (GenericSignatureFormatError var8) {
                        var23 = var8;
                        var10001 = false;
                        break label95;
                     } catch (TypeNotPresentException var9) {
                        var22 = var9;
                        var10001 = false;
                        break;
                     } catch (MalformedParameterizedTypeException var10) {
                        var10000 = var10;
                        var10001 = false;
                        break label94;
                     }

                     try {
                        if (var4 instanceof ParameterizedType) {
                           var4 = ((ParameterizedType)var4).getRawType();
                           if (var4 instanceof Class && BaseViewHolder.class.isAssignableFrom((Class)var4)) {
                              var1 = (Class)var4;
                              return var1;
                           }
                        }
                     } catch (GenericSignatureFormatError var5) {
                        var23 = var5;
                        var10001 = false;
                        break label95;
                     } catch (TypeNotPresentException var6) {
                        var22 = var6;
                        var10001 = false;
                        break;
                     } catch (MalformedParameterizedTypeException var7) {
                        var10000 = var7;
                        var10001 = false;
                        break label94;
                     }
                  }

                  ++var2;
               }
            }

            TypeNotPresentException var20 = var22;
            var20.printStackTrace();
            return null;
         }

         GenericSignatureFormatError var21 = var23;
         var21.printStackTrace();
         return null;
      }

      MalformedParameterizedTypeException var19 = var10000;
      var19.printStackTrace();
      return null;
   }

   // $FF: synthetic method
   @Deprecated(
      message = "Please use recyclerView",
      replaceWith = @ReplaceWith(
   expression = "recyclerView",
   imports = {}
)
   )
   public static void getWeakRecyclerView$annotations() {
   }

   // $FF: synthetic method
   public static int setFooterView$default(BaseQuickAdapter var0, View var1, int var2, int var3, int var4, Object var5) {
      if (var5 == null) {
         if ((var4 & 2) != 0) {
            var2 = 0;
         }

         if ((var4 & 4) != 0) {
            var3 = 1;
         }

         return var0.setFooterView(var1, var2, var3);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setFooterView");
      }
   }

   // $FF: synthetic method
   public static int setHeaderView$default(BaseQuickAdapter var0, View var1, int var2, int var3, int var4, Object var5) {
      if (var5 == null) {
         if ((var4 & 2) != 0) {
            var2 = 0;
         }

         if ((var4 & 4) != 0) {
            var3 = 1;
         }

         return var0.setHeaderView(var1, var2, var3);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setHeaderView");
      }
   }

   public final void addChildClickViewIds(int... var1) {
      Intrinsics.checkNotNullParameter(var1, "viewIds");
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         int var4 = var1[var2];
         this.childClickViewIds.add(var4);
      }

   }

   public final void addChildLongClickViewIds(int... var1) {
      Intrinsics.checkNotNullParameter(var1, "viewIds");
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         int var4 = var1[var2];
         this.childLongClickViewIds.add(var4);
      }

   }

   public void addData(int var1, T var2) {
      this.data.add(var1, var2);
      this.notifyItemInserted(var1 + this.getHeaderLayoutCount());
      this.compatibilityDataSizeChanged(1);
   }

   public void addData(int var1, Collection<? extends T> var2) {
      Intrinsics.checkNotNullParameter(var2, "newData");
      this.data.addAll(var1, var2);
      this.notifyItemRangeInserted(var1 + this.getHeaderLayoutCount(), var2.size());
      this.compatibilityDataSizeChanged(var2.size());
   }

   public void addData(T var1) {
      this.data.add(var1);
      this.notifyItemInserted(this.data.size() + this.getHeaderLayoutCount());
      this.compatibilityDataSizeChanged(1);
   }

   public void addData(Collection<? extends T> var1) {
      Intrinsics.checkNotNullParameter(var1, "newData");
      this.data.addAll(var1);
      this.notifyItemRangeInserted(this.data.size() - var1.size() + this.getHeaderLayoutCount(), var1.size());
      this.compatibilityDataSizeChanged(var1.size());
   }

   public BaseDraggableModule addDraggableModule(BaseQuickAdapter<?, ?> var1) {
      return BaseQuickAdapterModuleImp.DefaultImpls.addDraggableModule(this, var1);
   }

   public final int addFooterView(View var1) {
      Intrinsics.checkNotNullParameter(var1, "view");
      return addFooterView$default(this, var1, 0, 0, 6, (Object)null);
   }

   public final int addFooterView(View var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "view");
      return addFooterView$default(this, var1, var2, 0, 4, (Object)null);
   }

   public final int addFooterView(View var1, int var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "view");
      LinearLayout var5 = this.mFooterLayout;
      Object var7 = null;
      LinearLayout var6;
      if (var5 == null) {
         var5 = new LinearLayout(var1.getContext());
         this.mFooterLayout = var5;
         var5.setOrientation(var3);
         var6 = this.mFooterLayout;
         var5 = var6;
         if (var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
            var5 = null;
         }

         ViewGroup.LayoutParams var9;
         if (var3 == 1) {
            var9 = (ViewGroup.LayoutParams)(new RecyclerView.LayoutParams(-1, -2));
         } else {
            var9 = (ViewGroup.LayoutParams)(new RecyclerView.LayoutParams(-2, -1));
         }

         var5.setLayoutParams(var9);
      }

      var6 = this.mFooterLayout;
      var5 = var6;
      if (var6 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
         var5 = null;
      }

      label39: {
         int var4 = var5.getChildCount();
         if (var2 >= 0) {
            var3 = var2;
            if (var2 <= var4) {
               break label39;
            }
         }

         var3 = var4;
      }

      var6 = this.mFooterLayout;
      var5 = var6;
      if (var6 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
         var5 = null;
      }

      var5.addView(var1, var3);
      LinearLayout var8 = this.mFooterLayout;
      if (var8 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
         var8 = (LinearLayout)var7;
      }

      if (var8.getChildCount() == 1) {
         var2 = this.getFooterViewPosition();
         if (var2 != -1) {
            this.notifyItemInserted(var2);
         }
      }

      return var3;
   }

   public final int addHeaderView(View var1) {
      Intrinsics.checkNotNullParameter(var1, "view");
      return addHeaderView$default(this, var1, 0, 0, 6, (Object)null);
   }

   public final int addHeaderView(View var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "view");
      return addHeaderView$default(this, var1, var2, 0, 4, (Object)null);
   }

   public final int addHeaderView(View var1, int var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "view");
      LinearLayout var5 = this.mHeaderLayout;
      Object var7 = null;
      LinearLayout var6;
      if (var5 == null) {
         var5 = new LinearLayout(var1.getContext());
         this.mHeaderLayout = var5;
         var5.setOrientation(var3);
         var6 = this.mHeaderLayout;
         var5 = var6;
         if (var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
            var5 = null;
         }

         ViewGroup.LayoutParams var9;
         if (var3 == 1) {
            var9 = (ViewGroup.LayoutParams)(new RecyclerView.LayoutParams(-1, -2));
         } else {
            var9 = (ViewGroup.LayoutParams)(new RecyclerView.LayoutParams(-2, -1));
         }

         var5.setLayoutParams(var9);
      }

      var6 = this.mHeaderLayout;
      var5 = var6;
      if (var6 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
         var5 = null;
      }

      label39: {
         int var4 = var5.getChildCount();
         if (var2 >= 0) {
            var3 = var2;
            if (var2 <= var4) {
               break label39;
            }
         }

         var3 = var4;
      }

      var6 = this.mHeaderLayout;
      var5 = var6;
      if (var6 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
         var5 = null;
      }

      var5.addView(var1, var3);
      LinearLayout var8 = this.mHeaderLayout;
      if (var8 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
         var8 = (LinearLayout)var7;
      }

      if (var8.getChildCount() == 1) {
         var2 = this.getHeaderViewPosition();
         if (var2 != -1) {
            this.notifyItemInserted(var2);
         }
      }

      return var3;
   }

   public BaseLoadMoreModule addLoadMoreModule(BaseQuickAdapter<?, ?> var1) {
      return BaseQuickAdapterModuleImp.DefaultImpls.addLoadMoreModule(this, var1);
   }

   public BaseUpFetchModule addUpFetchModule(BaseQuickAdapter<?, ?> var1) {
      return BaseQuickAdapterModuleImp.DefaultImpls.addUpFetchModule(this, var1);
   }

   protected void bindViewClickListener(VH var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "viewHolder");
      if (this.mOnItemClickListener != null) {
         ViewKt.clickDelay$default(var1.itemView, (Function1)(new Function1<View, Unit>(var1, this) {
            final VH $viewHolder;
            final BaseQuickAdapter<T, VH> this$0;

            {
               this.$viewHolder = var1;
               this.this$0 = var2;
            }

            public final void invoke(View var1) {
               Intrinsics.checkNotNullParameter(var1, "v");
               int var2 = this.$viewHolder.getAdapterPosition();
               if (var2 != -1) {
                  int var3 = this.this$0.getHeaderLayoutCount();
                  this.this$0.setOnItemClick(var1, var2 - var3);
               }

            }
         }), this.getClickDelayTime(), 0, this.isClickShowTips(), 4, (Object)null);
      }

      if (this.mOnItemLongClickListener != null) {
         var1.itemView.setOnLongClickListener(new BaseQuickAdapter$$ExternalSyntheticLambda1(var1, this));
      }

      Iterator var3;
      View var4;
      if (this.mOnItemChildClickListener != null) {
         var3 = this.getChildClickViewIds().iterator();

         while(var3.hasNext()) {
            Integer var5 = (Integer)var3.next();
            var4 = var1.itemView;
            Intrinsics.checkNotNullExpressionValue(var5, "id");
            var4 = var4.findViewById(var5);
            if (var4 != null) {
               Intrinsics.checkNotNullExpressionValue(var4, "findViewById<View>(id)");
               if (!var4.isClickable()) {
                  var4.setClickable(true);
               }

               ViewKt.clickDelay$default(var4, (Function1)(new Function1<View, Unit>(var1, this) {
                  final VH $viewHolder;
                  final BaseQuickAdapter<T, VH> this$0;

                  {
                     this.$viewHolder = var1;
                     this.this$0 = var2;
                  }

                  public final void invoke(View var1) {
                     Intrinsics.checkNotNullParameter(var1, "v");
                     int var3 = this.$viewHolder.getAdapterPosition();
                     if (var3 != -1) {
                        int var2 = this.this$0.getHeaderLayoutCount();
                        this.this$0.setOnItemChildClick(var1, var3 - var2);
                     }

                  }
               }), this.getClickDelayTime(), 0, this.isClickShowTips(), 4, (Object)null);
            }
         }
      }

      if (this.mOnItemChildLongClickListener != null) {
         var3 = this.getChildLongClickViewIds().iterator();

         while(var3.hasNext()) {
            Integer var6 = (Integer)var3.next();
            View var7 = var1.itemView;
            Intrinsics.checkNotNullExpressionValue(var6, "id");
            var4 = var7.findViewById(var6);
            if (var4 != null) {
               Intrinsics.checkNotNullExpressionValue(var4, "findViewById<View>(id)");
               if (!var4.isLongClickable()) {
                  var4.setLongClickable(true);
               }

               var4.setOnLongClickListener(new BaseQuickAdapter$$ExternalSyntheticLambda0(var1, this));
            }
         }
      }

   }

   protected final void compatibilityDataSizeChanged(int var1) {
      if (this.data.size() == var1) {
         this.notifyDataSetChanged();
      }

   }

   protected abstract void convert(VH var1, T var2, int var3);

   protected void convert(VH var1, T var2, List<? extends Object> var3) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      Intrinsics.checkNotNullParameter(var3, "payloads");
   }

   protected VH createBaseViewHolder(View var1) {
      Intrinsics.checkNotNullParameter(var1, "view");
      Class var3 = this.getClass();

      Class var2;
      for(var2 = null; var2 == null && var3 != null; var3 = var3.getSuperclass()) {
         var2 = this.getInstancedGenericKClass(var3);
      }

      BaseViewHolder var4;
      if (var2 == null) {
         var4 = new BaseViewHolder(var1);
      } else {
         var4 = this.createBaseGenericKInstance(var2, var1);
      }

      BaseViewHolder var5 = var4;
      if (var4 == null) {
         var5 = new BaseViewHolder(var1);
      }

      return var5;
   }

   protected VH createBaseViewHolder(ViewGroup var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "parent");
      return this.createBaseViewHolder(AdapterUtilsKt.getItemView(var1, var2));
   }

   public final BaseAnimation getAdapterAnimation() {
      return this.adapterAnimation;
   }

   public final boolean getAnimationEnable() {
      return this.animationEnable;
   }

   public final LinkedHashSet<Integer> getChildClickViewIds() {
      return this.childClickViewIds;
   }

   public final LinkedHashSet<Integer> getChildLongClickViewIds() {
      return this.childLongClickViewIds;
   }

   public int getClickDelayTime() {
      return 300;
   }

   public final Context getContext() {
      Context var1 = this.getRecyclerView().getContext();
      Intrinsics.checkNotNullExpressionValue(var1, "recyclerView.context");
      return var1;
   }

   public final List<T> getData() {
      return this.data;
   }

   protected int getDefItemCount() {
      return this.data.size();
   }

   protected int getDefItemViewType(int var1) {
      return super.getItemViewType(var1);
   }

   @Deprecated(
      message = "User getDiffer()",
      replaceWith = @ReplaceWith(
   expression = "getDiffer()",
   imports = {}
)
   )
   public final BrvahAsyncDiffer<T> getDiffHelper() {
      return this.getDiffer();
   }

   public final BrvahAsyncDiffer<T> getDiffer() {
      BrvahAsyncDiffer var1 = this.mDiffHelper;
      if (var1 != null) {
         Intrinsics.checkNotNull(var1);
         return var1;
      } else {
         throw new IllegalStateException("Please use setDiffCallback() or setDiffConfig() first!".toString());
      }
   }

   public final BaseDraggableModule getDraggableModule() {
      BaseDraggableModule var1 = this.mDraggableModule;
      if (var1 != null) {
         Intrinsics.checkNotNull(var1);
         return var1;
      } else {
         throw new IllegalStateException("Please first implements DraggableModule".toString());
      }
   }

   public final FrameLayout getEmptyLayout() {
      FrameLayout var2 = this.mEmptyLayout;
      FrameLayout var1;
      if (var2 != null) {
         var1 = var2;
         if (var2 != null) {
            return var1;
         }

         Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
      } else {
         var1 = (FrameLayout)null;
      }

      var1 = null;
      return var1;
   }

   public final LinearLayout getFooterLayout() {
      LinearLayout var2 = this.mFooterLayout;
      LinearLayout var1;
      if (var2 != null) {
         var1 = var2;
         if (var2 != null) {
            return var1;
         }

         Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
      } else {
         var1 = (LinearLayout)null;
      }

      var1 = null;
      return var1;
   }

   public final int getFooterLayoutCount() {
      return this.hasFooterLayout();
   }

   public final boolean getFooterViewAsFlow() {
      return this.footerViewAsFlow;
   }

   public final int getFooterViewPosition() {
      if (this.hasEmptyView()) {
         byte var2 = 1;
         byte var1 = var2;
         if (this.headerWithEmptyEnable) {
            var1 = var2;
            if (this.hasHeaderLayout()) {
               var1 = 2;
            }
         }

         return this.footerWithEmptyEnable ? var1 : -1;
      } else {
         return this.getHeaderLayoutCount() + this.data.size();
      }
   }

   public final boolean getFooterWithEmptyEnable() {
      return this.footerWithEmptyEnable;
   }

   public final LinearLayout getHeaderLayout() {
      LinearLayout var2 = this.mHeaderLayout;
      LinearLayout var1;
      if (var2 != null) {
         var1 = var2;
         if (var2 != null) {
            return var1;
         }

         Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
      } else {
         var1 = (LinearLayout)null;
      }

      var1 = null;
      return var1;
   }

   public final int getHeaderLayoutCount() {
      return this.hasHeaderLayout();
   }

   public final boolean getHeaderViewAsFlow() {
      return this.headerViewAsFlow;
   }

   public final int getHeaderViewPosition() {
      if (this.hasEmptyView()) {
         return this.headerWithEmptyEnable ? 0 : -1;
      } else {
         return 0;
      }
   }

   public final boolean getHeaderWithEmptyEnable() {
      return this.headerWithEmptyEnable;
   }

   public T getItem(int var1) {
      return this.data.get(var1);
   }

   public int getItemCount() {
      boolean var3 = this.hasEmptyView();
      byte var1 = 1;
      int var2 = 1;
      if (var3) {
         var1 = (byte)var2;
         if (this.headerWithEmptyEnable) {
            var1 = (byte)var2;
            if (this.hasHeaderLayout()) {
               var1 = 2;
            }
         }

         var2 = var1;
         if (this.footerWithEmptyEnable) {
            var2 = var1;
            if (this.hasFooterLayout()) {
               var2 = var1 + 1;
            }
         }

         return var2;
      } else {
         BaseLoadMoreModule var4 = this.mLoadMoreModule;
         if (var4 == null || !var4.hasLoadMoreView()) {
            var1 = 0;
         }

         return this.getHeaderLayoutCount() + this.getDefItemCount() + this.getFooterLayoutCount() + var1;
      }
   }

   public long getItemId(int var1) {
      return (long)var1;
   }

   public T getItemOrNull(int var1) {
      return CollectionsKt.getOrNull(this.data, var1);
   }

   public int getItemPosition(T var1) {
      int var2;
      if (var1 != null && ((Collection)this.data).isEmpty() ^ true) {
         var2 = this.data.indexOf(var1);
      } else {
         var2 = -1;
      }

      return var2;
   }

   public int getItemViewType(int var1) {
      boolean var5 = this.hasEmptyView();
      int var3 = 268435729;
      int var4 = 268436275;
      if (!var5) {
         var5 = this.hasHeaderLayout();
         if (var5 && var1 == 0) {
            return 268435729;
         } else {
            int var6 = var1;
            if (var5) {
               var6 = var1 - 1;
            }

            var1 = this.data.size();
            if (var6 < var1) {
               var1 = this.getDefItemViewType(var6);
            } else if (var6 - var1 < this.hasFooterLayout()) {
               var1 = var4;
            } else {
               var1 = 268436002;
            }

            return var1;
         }
      } else {
         boolean var2;
         if (this.headerWithEmptyEnable && this.hasHeaderLayout()) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var1 != 0) {
            label69: {
               if (var1 != 1) {
                  if (var1 != 2) {
                     break label69;
                  }
               } else if (var2) {
                  break label69;
               }

               var1 = 268436275;
               return var1;
            }
         } else if (var2) {
            var1 = var3;
            return var1;
         }

         var1 = 268436821;
         return var1;
      }
   }

   public final BaseLoadMoreModule getLoadMoreModule() {
      BaseLoadMoreModule var1 = this.mLoadMoreModule;
      if (var1 != null) {
         Intrinsics.checkNotNull(var1);
         return var1;
      } else {
         throw new IllegalStateException("Please first implements LoadMoreModule".toString());
      }
   }

   public final BaseLoadMoreModule getMLoadMoreModule$view_release() {
      return this.mLoadMoreModule;
   }

   public final RecyclerView getMRecyclerView$view_release() {
      return this.mRecyclerView;
   }

   public final OnItemChildClickListener getOnItemChildClickListener() {
      return this.mOnItemChildClickListener;
   }

   public final OnItemChildLongClickListener getOnItemChildLongClickListener() {
      return this.mOnItemChildLongClickListener;
   }

   public final OnItemClickListener getOnItemClickListener() {
      return this.mOnItemClickListener;
   }

   public final OnItemLongClickListener getOnItemLongClickListener() {
      return this.mOnItemLongClickListener;
   }

   public final RecyclerView getRecyclerView() {
      RecyclerView var1 = this.mRecyclerView;
      if (var1 != null) {
         Intrinsics.checkNotNull(var1);
         return var1;
      } else {
         throw new IllegalStateException("Please get it after onAttachedToRecyclerView()".toString());
      }
   }

   public final BaseUpFetchModule getUpFetchModule() {
      BaseUpFetchModule var1 = this.mUpFetchModule;
      if (var1 != null) {
         Intrinsics.checkNotNull(var1);
         return var1;
      } else {
         throw new IllegalStateException("Please first implements UpFetchModule".toString());
      }
   }

   public final View getViewByPosition(int var1, int var2) {
      RecyclerView var3 = this.mRecyclerView;
      if (var3 == null) {
         return null;
      } else {
         BaseViewHolder var4 = (BaseViewHolder)var3.findViewHolderForLayoutPosition(var1);
         return var4 == null ? null : var4.getViewOrNull(var2);
      }
   }

   public final WeakReference<RecyclerView> getWeakRecyclerView() {
      WeakReference var1 = this.weakRecyclerView;
      if (var1 != null) {
         return var1;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("weakRecyclerView");
         return null;
      }
   }

   public final boolean hasEmptyView() {
      FrameLayout var2 = this.mEmptyLayout;
      if (var2 != null) {
         FrameLayout var1 = var2;
         if (var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
            var1 = null;
         }

         if (var1.getChildCount() != 0) {
            if (!this.isUseEmpty) {
               return false;
            }

            return this.data.isEmpty();
         }
      }

      return false;
   }

   public final boolean hasFooterLayout() {
      LinearLayout var2 = this.mFooterLayout;
      if (var2 != null) {
         LinearLayout var1 = var2;
         if (var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
            var1 = null;
         }

         if (var1.getChildCount() > 0) {
            return true;
         }
      }

      return false;
   }

   public final boolean hasHeaderLayout() {
      LinearLayout var2 = this.mHeaderLayout;
      if (var2 != null) {
         LinearLayout var1 = var2;
         if (var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
            var1 = null;
         }

         if (var1.getChildCount() > 0) {
            return true;
         }
      }

      return false;
   }

   public final boolean isAnimationFirstOnly() {
      return this.isAnimationFirstOnly;
   }

   public boolean isClickShowTips() {
      return false;
   }

   protected boolean isFixedViewType(int var1) {
      boolean var2;
      if (var1 != 268436821 && var1 != 268435729 && var1 != 268436275 && var1 != 268436002) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public final boolean isUseEmpty() {
      return this.isUseEmpty;
   }

   public void onAttachedToRecyclerView(RecyclerView var1) {
      Intrinsics.checkNotNullParameter(var1, "recyclerView");
      super.onAttachedToRecyclerView(var1);
      this.setWeakRecyclerView(new WeakReference(var1));
      this.mRecyclerView = var1;
      BaseDraggableModule var2 = this.mDraggableModule;
      if (var2 != null) {
         var2.attachToRecyclerView(var1);
      }

      RecyclerView.LayoutManager var3 = var1.getLayoutManager();
      if (var3 instanceof GridLayoutManager) {
         GridLayoutManager var4 = (GridLayoutManager)var3;
         var4.setSpanSizeLookup((GridLayoutManager.SpanSizeLookup)(new GridLayoutManager.SpanSizeLookup(this, var3, var4.getSpanSizeLookup()) {
            final GridLayoutManager.SpanSizeLookup $defSpanSizeLookup;
            final RecyclerView.LayoutManager $manager;
            final BaseQuickAdapter<T, VH> this$0;

            {
               this.this$0 = var1;
               this.$manager = var2;
               this.$defSpanSizeLookup = var3;
            }

            public int getSpanSize(int var1) {
               int var2 = this.this$0.getItemViewType(var1);
               if (var2 == 268435729 && this.this$0.getHeaderViewAsFlow()) {
                  return 1;
               } else if (var2 == 268436275 && this.this$0.getFooterViewAsFlow()) {
                  return 1;
               } else {
                  if (this.this$0.mSpanSizeLookup == null) {
                     if (this.this$0.isFixedViewType(var2)) {
                        var1 = ((GridLayoutManager)this.$manager).getSpanCount();
                     } else {
                        var1 = this.$defSpanSizeLookup.getSpanSize(var1);
                     }
                  } else if (this.this$0.isFixedViewType(var2)) {
                     var1 = ((GridLayoutManager)this.$manager).getSpanCount();
                  } else {
                     GridSpanSizeLookup var3 = this.this$0.mSpanSizeLookup;
                     Intrinsics.checkNotNull(var3);
                     var1 = var3.getSpanSize((GridLayoutManager)this.$manager, var2, var1 - this.this$0.getHeaderLayoutCount());
                  }

                  return var1;
               }
            }
         }));
      }

   }

   public void onBindViewHolder(VH var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      BaseUpFetchModule var3 = this.mUpFetchModule;
      if (var3 != null) {
         var3.autoUpFetch$view_release(var2);
      }

      BaseLoadMoreModule var4 = this.mLoadMoreModule;
      if (var4 != null) {
         var4.autoLoadMore$view_release(var2);
      }

      switch (var1.getItemViewType()) {
         case 268435729:
         case 268436275:
         case 268436821:
            break;
         case 268436002:
            var4 = this.mLoadMoreModule;
            if (var4 != null) {
               var4.getLoadMoreView().convert(var1, var2, var4.getLoadMoreStatus());
            }
            break;
         default:
            this.convert(var1, this.getItem(var2 - this.getHeaderLayoutCount()), var2);
      }

   }

   public void onBindViewHolder(VH var1, int var2, List<Object> var3) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      Intrinsics.checkNotNullParameter(var3, "payloads");
      if (var3.isEmpty()) {
         this.onBindViewHolder(var1, var2);
      } else {
         BaseUpFetchModule var4 = this.mUpFetchModule;
         if (var4 != null) {
            var4.autoUpFetch$view_release(var2);
         }

         BaseLoadMoreModule var6 = this.mLoadMoreModule;
         if (var6 != null) {
            var6.autoLoadMore$view_release(var2);
         }

         switch (var1.getItemViewType()) {
            case 268435729:
            case 268436275:
            case 268436821:
               break;
            case 268436002:
               BaseLoadMoreModule var5 = this.mLoadMoreModule;
               if (var5 != null) {
                  var5.getLoadMoreView().convert(var1, var2, var5.getLoadMoreStatus());
               }
               break;
            default:
               this.convert(var1, this.getItem(var2 - this.getHeaderLayoutCount()), var3);
         }

      }
   }

   protected VH onCreateDefViewHolder(ViewGroup var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "parent");
      return this.createBaseViewHolder(var1, this.layoutResId);
   }

   public VH onCreateViewHolder(ViewGroup var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "parent");
      FrameLayout var4 = null;
      ViewGroup var5 = null;
      LinearLayout var3 = null;
      ViewParent var7;
      BaseViewHolder var9;
      LinearLayout var10;
      switch (var2) {
         case 268435729:
            var3 = this.mHeaderLayout;
            var10 = var3;
            if (var3 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
               var10 = null;
            }

            var7 = var10.getParent();
            if (var7 instanceof ViewGroup) {
               ViewGroup var11 = (ViewGroup)var7;
               var3 = this.mHeaderLayout;
               var10 = var3;
               if (var3 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
                  var10 = null;
               }

               var11.removeView((View)var10);
            }

            var10 = this.mHeaderLayout;
            if (var10 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
               var10 = var5;
            }

            var9 = this.createBaseViewHolder((View)var10);
            break;
         case 268436002:
            BaseLoadMoreModule var8 = this.mLoadMoreModule;
            Intrinsics.checkNotNull(var8);
            var9 = this.createBaseViewHolder(var8.getLoadMoreView().getRootView(var1));
            var8 = this.mLoadMoreModule;
            Intrinsics.checkNotNull(var8);
            var8.setupViewHolder$view_release(var9);
            break;
         case 268436275:
            var3 = this.mFooterLayout;
            var10 = var3;
            if (var3 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
               var10 = null;
            }

            var7 = var10.getParent();
            if (var7 instanceof ViewGroup) {
               var5 = (ViewGroup)var7;
               var3 = this.mFooterLayout;
               var10 = var3;
               if (var3 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
                  var10 = null;
               }

               var5.removeView((View)var10);
            }

            var10 = this.mFooterLayout;
            if (var10 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
               var10 = var4;
            }

            var9 = this.createBaseViewHolder((View)var10);
            break;
         case 268436821:
            var4 = this.mEmptyLayout;
            FrameLayout var6 = var4;
            if (var4 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
               var6 = null;
            }

            var7 = var6.getParent();
            if (var7 instanceof ViewGroup) {
               var5 = (ViewGroup)var7;
               var4 = this.mEmptyLayout;
               var6 = var4;
               if (var4 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
                  var6 = null;
               }

               var5.removeView((View)var6);
            }

            var6 = this.mEmptyLayout;
            if (var6 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
               var6 = var3;
            }

            var9 = this.createBaseViewHolder((View)var6);
            break;
         default:
            var9 = this.onCreateDefViewHolder(var1, var2);
            this.bindViewClickListener(var9, var2);
            BaseDraggableModule var12 = this.mDraggableModule;
            if (var12 != null) {
               var12.initView$view_release(var9);
            }

            this.onItemViewHolderCreated(var9, var2);
      }

      return var9;
   }

   public void onDetachedFromRecyclerView(RecyclerView var1) {
      Intrinsics.checkNotNullParameter(var1, "recyclerView");
      super.onDetachedFromRecyclerView(var1);
      this.mRecyclerView = null;
   }

   protected void onItemViewHolderCreated(VH var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "viewHolder");
   }

   public void onViewAttachedToWindow(VH var1) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      RecyclerView.ViewHolder var2 = (RecyclerView.ViewHolder)var1;
      super.onViewAttachedToWindow(var2);
      if (this.isFixedViewType(var1.getItemViewType())) {
         this.setFullSpan(var2);
      } else {
         this.addAnimation(var2);
      }

   }

   @Deprecated(
      message = "Please use removeAt()",
      replaceWith = @ReplaceWith(
   expression = "removeAt(position)",
   imports = {}
)
   )
   public void remove(int var1) {
      this.removeAt(var1);
   }

   public void remove(T var1) {
      int var2 = this.data.indexOf(var1);
      if (var2 != -1) {
         this.removeAt(var2);
      }
   }

   public final void removeAllFooterView() {
      if (this.hasFooterLayout()) {
         LinearLayout var3 = this.mFooterLayout;
         LinearLayout var2 = var3;
         if (var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
            var2 = null;
         }

         var2.removeAllViews();
         int var1 = this.getFooterViewPosition();
         if (var1 != -1) {
            this.notifyItemRemoved(var1);
         }

      }
   }

   public final void removeAllHeaderView() {
      if (this.hasHeaderLayout()) {
         LinearLayout var3 = this.mHeaderLayout;
         LinearLayout var2 = var3;
         if (var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
            var2 = null;
         }

         var2.removeAllViews();
         int var1 = this.getHeaderViewPosition();
         if (var1 != -1) {
            this.notifyItemRemoved(var1);
         }

      }
   }

   public void removeAt(int var1) {
      if (var1 < this.data.size()) {
         this.data.remove(var1);
         var1 += this.getHeaderLayoutCount();
         this.notifyItemRemoved(var1);
         this.compatibilityDataSizeChanged(0);
         this.notifyItemRangeChanged(var1, this.data.size() - var1);
      }
   }

   public final void removeEmptyView() {
      FrameLayout var2 = this.mEmptyLayout;
      if (var2 != null) {
         FrameLayout var1 = var2;
         if (var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
            var1 = null;
         }

         var1.removeAllViews();
      }

   }

   public final void removeFooterView(View var1) {
      Intrinsics.checkNotNullParameter(var1, "footer");
      if (this.hasFooterLayout()) {
         LinearLayout var5 = this.mFooterLayout;
         Object var4 = null;
         LinearLayout var3 = var5;
         if (var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
            var3 = null;
         }

         var3.removeView(var1);
         LinearLayout var6 = this.mFooterLayout;
         if (var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
            var6 = (LinearLayout)var4;
         }

         if (var6.getChildCount() == 0) {
            int var2 = this.getFooterViewPosition();
            if (var2 != -1) {
               this.notifyItemRemoved(var2);
            }
         }

      }
   }

   public final void removeHeaderView(View var1) {
      Intrinsics.checkNotNullParameter(var1, "header");
      if (this.hasHeaderLayout()) {
         LinearLayout var5 = this.mHeaderLayout;
         Object var4 = null;
         LinearLayout var3 = var5;
         if (var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
            var3 = null;
         }

         var3.removeView(var1);
         LinearLayout var6 = this.mHeaderLayout;
         if (var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
            var6 = (LinearLayout)var4;
         }

         if (var6.getChildCount() == 0) {
            int var2 = this.getHeaderViewPosition();
            if (var2 != -1) {
               this.notifyItemRemoved(var2);
            }
         }

      }
   }

   @Deprecated(
      message = "Please use setData()",
      replaceWith = @ReplaceWith(
   expression = "setData(newData)",
   imports = {}
)
   )
   public void replaceData(Collection<? extends T> var1) {
      Intrinsics.checkNotNullParameter(var1, "newData");
      this.setList(var1);
   }

   public final void setAdapterAnimation(BaseAnimation var1) {
      this.animationEnable = true;
      this.adapterAnimation = var1;
   }

   public final void setAnimationEnable(boolean var1) {
      this.animationEnable = var1;
   }

   public final void setAnimationFirstOnly(boolean var1) {
      this.isAnimationFirstOnly = var1;
   }

   public final void setAnimationWithDefault(AnimationType var1) {
      Intrinsics.checkNotNullParameter(var1, "animationType");
      int var2 = BaseQuickAdapter.WhenMappings.$EnumSwitchMapping$0[var1.ordinal()];
      BaseAnimation var3;
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 != 3) {
               if (var2 != 4) {
                  if (var2 != 5) {
                     throw new NoWhenBranchMatchedException();
                  }

                  var3 = (BaseAnimation)(new SlideInRightAnimation());
               } else {
                  var3 = (BaseAnimation)(new SlideInLeftAnimation());
               }
            } else {
               var3 = (BaseAnimation)(new SlideInBottomAnimation());
            }
         } else {
            var3 = (BaseAnimation)(new ScaleInAnimation(0.0F, 1, (DefaultConstructorMarker)null));
         }
      } else {
         var3 = (BaseAnimation)(new AlphaInAnimation(0.0F, 1, (DefaultConstructorMarker)null));
      }

      this.setAdapterAnimation(var3);
   }

   public void setData(int var1, T var2) {
      if (var1 < this.data.size()) {
         this.data.set(var1, var2);
         this.notifyItemChanged(var1 + this.getHeaderLayoutCount());
      }
   }

   public final void setData$view_release(List<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.data = var1;
   }

   public final void setDiffCallback(DiffUtil.ItemCallback<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "diffCallback");
      this.setDiffConfig((new BrvahAsyncDifferConfig.Builder(var1)).build());
   }

   public final void setDiffConfig(BrvahAsyncDifferConfig<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "config");
      this.mDiffHelper = new BrvahAsyncDiffer(this, var1);
   }

   public void setDiffNewData(DiffUtil.DiffResult var1, List<T> var2) {
      Intrinsics.checkNotNullParameter(var1, "diffResult");
      Intrinsics.checkNotNullParameter(var2, "list");
      if (this.hasEmptyView()) {
         this.setNewInstance(var2);
      } else {
         var1.dispatchUpdatesTo((ListUpdateCallback)(new BrvahListUpdateCallback(this)));
         this.data = var2;
      }
   }

   public void setDiffNewData(List<T> var1) {
      if (this.hasEmptyView()) {
         this.setNewInstance(var1);
      } else {
         BrvahAsyncDiffer var2 = this.mDiffHelper;
         if (var2 != null) {
            BrvahAsyncDiffer.submitList$default(var2, var1, (Runnable)null, 2, (Object)null);
         }

      }
   }

   public final void setEmptyView(int var1) {
      RecyclerView var2 = this.mRecyclerView;
      if (var2 != null) {
         View var3 = LayoutInflater.from(var2.getContext()).inflate(var1, (ViewGroup)var2, false);
         Intrinsics.checkNotNullExpressionValue(var3, "view");
         this.setEmptyView(var3);
      }

   }

   public final void setEmptyView(View var1) {
      Intrinsics.checkNotNullParameter(var1, "emptyView");
      int var4 = this.getItemCount();
      FrameLayout var5 = this.mEmptyLayout;
      byte var3 = 0;
      Object var6 = null;
      boolean var2;
      FrameLayout var7;
      if (var5 == null) {
         var7 = new FrameLayout(var1.getContext());
         this.mEmptyLayout = var7;
         ViewGroup.LayoutParams var11 = var1.getLayoutParams();
         if (var11 != null) {
            var11 = new ViewGroup.LayoutParams(var11.width, var11.height);
         } else {
            var11 = new ViewGroup.LayoutParams(-1, -1);
         }

         var7.setLayoutParams(var11);
         var2 = true;
      } else {
         ViewGroup.LayoutParams var8 = var1.getLayoutParams();
         if (var8 != null) {
            var7 = this.mEmptyLayout;
            var5 = var7;
            if (var7 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
               var5 = null;
            }

            ViewGroup.LayoutParams var9 = var5.getLayoutParams();
            var9.width = var8.width;
            var9.height = var8.height;
            var7 = this.mEmptyLayout;
            var5 = var7;
            if (var7 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
               var5 = null;
            }

            var5.setLayoutParams(var9);
         }

         var2 = false;
      }

      var7 = this.mEmptyLayout;
      var5 = var7;
      if (var7 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
         var5 = null;
      }

      var5.removeAllViews();
      var5 = this.mEmptyLayout;
      if (var5 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mEmptyLayout");
         var5 = (FrameLayout)var6;
      }

      var5.addView(var1);
      this.isUseEmpty = true;
      if (var2 && this.hasEmptyView()) {
         byte var10 = var3;
         if (this.headerWithEmptyEnable) {
            var10 = var3;
            if (this.hasHeaderLayout()) {
               var10 = 1;
            }
         }

         if (this.getItemCount() > var4) {
            this.notifyItemInserted(var10);
         } else {
            this.notifyDataSetChanged();
         }
      }

   }

   public final int setFooterView(View var1) {
      Intrinsics.checkNotNullParameter(var1, "view");
      return setFooterView$default(this, var1, 0, 0, 6, (Object)null);
   }

   public final int setFooterView(View var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "view");
      return setFooterView$default(this, var1, var2, 0, 4, (Object)null);
   }

   public final int setFooterView(View var1, int var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "view");
      LinearLayout var6 = this.mFooterLayout;
      if (var6 != null) {
         Object var5 = null;
         LinearLayout var4 = var6;
         if (var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
            var4 = null;
         }

         if (var4.getChildCount() > var2) {
            var6 = this.mFooterLayout;
            var4 = var6;
            if (var6 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
               var4 = null;
            }

            var4.removeViewAt(var2);
            var4 = this.mFooterLayout;
            if (var4 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mFooterLayout");
               var4 = (LinearLayout)var5;
            }

            var4.addView(var1, var2);
            return var2;
         }
      }

      var2 = this.addFooterView(var1, var2, var3);
      return var2;
   }

   public final void setFooterViewAsFlow(boolean var1) {
      this.footerViewAsFlow = var1;
   }

   public final void setFooterWithEmptyEnable(boolean var1) {
      this.footerWithEmptyEnable = var1;
   }

   protected void setFullSpan(RecyclerView.ViewHolder var1) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      ViewGroup.LayoutParams var2 = var1.itemView.getLayoutParams();
      if (var2 instanceof StaggeredGridLayoutManager.LayoutParams) {
         ((StaggeredGridLayoutManager.LayoutParams)var2).setFullSpan(true);
      }

   }

   public void setGridSpanSizeLookup(GridSpanSizeLookup var1) {
      this.mSpanSizeLookup = var1;
   }

   public final int setHeaderView(View var1) {
      Intrinsics.checkNotNullParameter(var1, "view");
      return setHeaderView$default(this, var1, 0, 0, 6, (Object)null);
   }

   public final int setHeaderView(View var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "view");
      return setHeaderView$default(this, var1, var2, 0, 4, (Object)null);
   }

   public final int setHeaderView(View var1, int var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "view");
      LinearLayout var6 = this.mHeaderLayout;
      if (var6 != null) {
         Object var5 = null;
         LinearLayout var4 = var6;
         if (var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
            var4 = null;
         }

         if (var4.getChildCount() > var2) {
            var6 = this.mHeaderLayout;
            var4 = var6;
            if (var6 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
               var4 = null;
            }

            var4.removeViewAt(var2);
            var4 = this.mHeaderLayout;
            if (var4 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mHeaderLayout");
               var4 = (LinearLayout)var5;
            }

            var4.addView(var1, var2);
            return var2;
         }
      }

      var2 = this.addHeaderView(var1, var2, var3);
      return var2;
   }

   public final void setHeaderViewAsFlow(boolean var1) {
      this.headerViewAsFlow = var1;
   }

   public final void setHeaderWithEmptyEnable(boolean var1) {
      this.headerWithEmptyEnable = var1;
   }

   public void setList(Collection<? extends T> var1) {
      List var4 = this.data;
      boolean var2 = false;
      boolean var3 = false;
      if (var1 != var4) {
         label30: {
            var4.clear();
            if (var1 != null) {
               var2 = var3;
               if (!var1.isEmpty()) {
                  break label30;
               }
            }

            var2 = true;
         }

         if (!var2) {
            this.data.addAll(var1);
         }
      } else {
         if (var1 == null || var1.isEmpty()) {
            var2 = true;
         }

         if (!var2) {
            ArrayList var5 = new ArrayList(var1);
            this.data.clear();
            this.data.addAll((Collection)var5);
         } else {
            this.data.clear();
         }
      }

      BaseLoadMoreModule var6 = this.mLoadMoreModule;
      if (var6 != null) {
         var6.reset$view_release();
      }

      this.mLastPosition = -1;
      this.notifyDataSetChanged();
      var6 = this.mLoadMoreModule;
      if (var6 != null) {
         var6.checkDisableLoadMoreIfNotFullPage();
      }

   }

   public final void setMLoadMoreModule$view_release(BaseLoadMoreModule var1) {
      this.mLoadMoreModule = var1;
   }

   public final void setMRecyclerView$view_release(RecyclerView var1) {
      this.mRecyclerView = var1;
   }

   @Deprecated(
      message = "Please use setNewInstance(), This method will be removed in the next version",
      replaceWith = @ReplaceWith(
   expression = "setNewInstance(data)",
   imports = {}
)
   )
   public void setNewData(List<T> var1) {
      this.setNewInstance(var1);
   }

   public void setNewInstance(List<T> var1) {
      if (var1 != this.data) {
         List var2 = var1;
         if (var1 == null) {
            var2 = (List)(new ArrayList());
         }

         this.data = var2;
         BaseLoadMoreModule var3 = this.mLoadMoreModule;
         if (var3 != null) {
            var3.reset$view_release();
         }

         this.mLastPosition = -1;
         this.notifyDataSetChanged();
         var3 = this.mLoadMoreModule;
         if (var3 != null) {
            var3.checkDisableLoadMoreIfNotFullPage();
         }

      }
   }

   protected void setOnItemChildClick(View var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "v");
      OnItemChildClickListener var3 = this.mOnItemChildClickListener;
      if (var3 != null) {
         var3.onItemChildClick(this, var1, var2);
      }

   }

   public void setOnItemChildClickListener(OnItemChildClickListener var1) {
      this.mOnItemChildClickListener = var1;
   }

   protected boolean setOnItemChildLongClick(View var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "v");
      OnItemChildLongClickListener var4 = this.mOnItemChildLongClickListener;
      boolean var3;
      if (var4 != null) {
         var3 = var4.onItemChildLongClick(this, var1, var2);
      } else {
         var3 = false;
      }

      return var3;
   }

   public void setOnItemChildLongClickListener(OnItemChildLongClickListener var1) {
      this.mOnItemChildLongClickListener = var1;
   }

   protected void setOnItemClick(View var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "v");
      OnItemClickListener var3 = this.mOnItemClickListener;
      if (var3 != null) {
         var3.onItemClick(this, var1, var2);
      }

   }

   public void setOnItemClickListener(OnItemClickListener var1) {
      this.mOnItemClickListener = var1;
   }

   protected boolean setOnItemLongClick(View var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "v");
      OnItemLongClickListener var4 = this.mOnItemLongClickListener;
      boolean var3;
      if (var4 != null) {
         var3 = var4.onItemLongClick(this, var1, var2);
      } else {
         var3 = false;
      }

      return var3;
   }

   public void setOnItemLongClickListener(OnItemLongClickListener var1) {
      this.mOnItemLongClickListener = var1;
   }

   public final void setRecyclerView(RecyclerView var1) {
      Intrinsics.checkNotNullParameter(var1, "value");
      this.mRecyclerView = var1;
   }

   public final void setUseEmpty(boolean var1) {
      this.isUseEmpty = var1;
   }

   public final void setWeakRecyclerView(WeakReference<RecyclerView> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.weakRecyclerView = var1;
   }

   protected void startAnim(Animator var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "anim");
      var1.start();
   }

   @Metadata(
      d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"},
      d2 = {"Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter$AnimationType;", "", "(Ljava/lang/String;I)V", "AlphaIn", "ScaleIn", "SlideInBottom", "SlideInLeft", "SlideInRight", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static enum AnimationType {
      private static final AnimationType[] $VALUES = $values();
      AlphaIn,
      ScaleIn,
      SlideInBottom,
      SlideInLeft,
      SlideInRight;

      // $FF: synthetic method
      private static final AnimationType[] $values() {
         return new AnimationType[]{AlphaIn, ScaleIn, SlideInBottom, SlideInLeft, SlideInRight};
      }
   }

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"},
      d2 = {"Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter$Companion;", "", "()V", "EMPTY_VIEW", "", "FOOTER_VIEW", "HEADER_VIEW", "LOAD_MORE_VIEW", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }

   // $FF: synthetic class
   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[BaseQuickAdapter.AnimationType.values().length];
         var0[BaseQuickAdapter.AnimationType.AlphaIn.ordinal()] = 1;
         var0[BaseQuickAdapter.AnimationType.ScaleIn.ordinal()] = 2;
         var0[BaseQuickAdapter.AnimationType.SlideInBottom.ordinal()] = 3;
         var0[BaseQuickAdapter.AnimationType.SlideInLeft.ordinal()] = 4;
         var0[BaseQuickAdapter.AnimationType.SlideInRight.ordinal()] = 5;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
