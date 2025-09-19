package com.tpln.core.storage;

import android.text.TextUtils;
import com.tencent.mmkv.MMKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.MdmUtils;
import com.tpln.core.utils.ResourceUtils;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000;\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b'\n\u0002\u0010\u0007\n\u0002\b3\n\u0002\u0010\t\n\u0003\b\u008b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u0007J\u0006\u0010\u000b\u001a\u00020\tJ\u0006\u0010\f\u001a\u00020\u0007J\u0006\u0010\r\u001a\u00020\u0007J\u0006\u0010\u000e\u001a\u00020\tJ\u0006\u0010\u000f\u001a\u00020\u0007J\u0006\u0010\u0010\u001a\u00020\u0007J\u0006\u0010\u0011\u001a\u00020\u0007J\u0006\u0010\u0012\u001a\u00020\u0007J\u0006\u0010\u0013\u001a\u00020\u0007J\u0006\u0010\u0014\u001a\u00020\u0007J\u0006\u0010\u0015\u001a\u00020\u0007J\u0006\u0010\u0016\u001a\u00020\u0007J\u0006\u0010\u0017\u001a\u00020\u0007J\u0006\u0010\u0018\u001a\u00020\u0007J\u0006\u0010\u0019\u001a\u00020\u0007J\u0006\u0010\u001a\u001a\u00020\u0007J\u0006\u0010\u001b\u001a\u00020\u0007J\b\u0010\u001c\u001a\u00020\u0007H\u0002J\b\u0010\u001d\u001a\u00020\u0007H\u0002J\u0006\u0010\u001e\u001a\u00020\u0007J\u0006\u0010\u001f\u001a\u00020\u0007J\u0006\u0010 \u001a\u00020\u0007J\u0006\u0010!\u001a\u00020\"J\u0006\u0010#\u001a\u00020\u0007J\u0006\u0010$\u001a\u00020\tJ\u0006\u0010%\u001a\u00020\"J\u0006\u0010&\u001a\u00020\"J\u0010\u0010'\u001a\u00020\u00072\b\u0010(\u001a\u0004\u0018\u00010\u0007J\u0006\u0010)\u001a\u00020\u0007J\u0006\u0010*\u001a\u00020\u0007J\u0006\u0010+\u001a\u00020\tJ\u0006\u0010,\u001a\u00020\u0007J\u0006\u0010-\u001a\u00020\"J\u0006\u0010.\u001a\u00020\"J\u0006\u0010/\u001a\u00020\u0007J\u0006\u00100\u001a\u00020\u0007J\u0006\u00101\u001a\u00020\tJ\u0006\u00102\u001a\u00020\tJ\u0006\u00103\u001a\u00020\tJ\u0006\u00104\u001a\u00020\"J\u0006\u00105\u001a\u00020\"J\u0006\u00106\u001a\u00020\tJ\u0006\u00107\u001a\u00020\"J\u0006\u00108\u001a\u00020\"J\u0006\u00109\u001a\u00020\"J\u0006\u0010:\u001a\u00020\tJ\u0006\u0010;\u001a\u00020\"J\u0006\u0010<\u001a\u00020\"J\u0006\u0010=\u001a\u00020\"J\u0006\u0010>\u001a\u00020\"J\u0006\u0010?\u001a\u00020\u0007J\u0006\u0010@\u001a\u00020\u0007J\u0006\u0010A\u001a\u00020\"J\u000e\u0010B\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u0007J\u0006\u0010D\u001a\u00020\u0007J\u0006\u0010E\u001a\u00020\u0007J\u0006\u0010F\u001a\u00020\u0007J\u0006\u0010G\u001a\u00020\u0007J\u0006\u0010H\u001a\u00020\u0007J\u0006\u0010I\u001a\u00020JJ\u0006\u0010K\u001a\u00020JJ\u0006\u0010L\u001a\u00020\u0007J\u0006\u0010M\u001a\u00020\u0007J\b\u0010N\u001a\u00020\u0007H\u0007J\u0006\u0010O\u001a\u00020\u0007J\u0006\u0010P\u001a\u00020\tJ\u0006\u0010Q\u001a\u00020\tJ\u0006\u0010R\u001a\u00020\u0007J\u0006\u0010S\u001a\u00020\u0007J\u0006\u0010T\u001a\u00020\u0007J\u0006\u0010U\u001a\u00020\u0007J\u000e\u0010V\u001a\u00020\"2\u0006\u0010W\u001a\u00020\u0007J\u0006\u0010X\u001a\u00020\tJ\u0006\u0010Y\u001a\u00020\u0007J\u0006\u0010Z\u001a\u00020\u0007J\u0006\u0010[\u001a\u00020\u0007J\u0006\u0010\\\u001a\u00020\u0007J\u0006\u0010]\u001a\u00020\tJ\u0006\u0010^\u001a\u00020\u0007J\u0006\u0010_\u001a\u00020\u0007J\u0006\u0010`\u001a\u00020\u0007J\u0006\u0010a\u001a\u00020\"J\u0006\u0010b\u001a\u00020\"J\u0006\u0010c\u001a\u00020\tJ\u0006\u0010d\u001a\u00020\"J\u0006\u0010e\u001a\u00020\u0007J\u0006\u0010f\u001a\u00020\u0007J\u0006\u0010g\u001a\u00020\u0007J\u0006\u0010h\u001a\u00020\u0007J\u0006\u0010i\u001a\u00020\u0007J\u0006\u0010j\u001a\u00020\tJ\u0006\u0010k\u001a\u00020\"J\u0006\u0010l\u001a\u00020\u0007J\u0006\u0010m\u001a\u00020\u0007J\u0006\u0010n\u001a\u00020\tJ\u0006\u0010o\u001a\u00020\"J\u0006\u0010p\u001a\u00020\"J\u0006\u0010q\u001a\u00020\u0007J\u0006\u0010r\u001a\u00020\tJ\u0006\u0010s\u001a\u00020\u0007J\u0006\u0010t\u001a\u00020\u0007J\u0006\u0010u\u001a\u00020\u0007J\u0006\u0010v\u001a\u00020\"J\u0006\u0010w\u001a\u00020\u0007J\u0006\u0010x\u001a\u00020\u0007J\u0006\u0010y\u001a\u00020\u0007J\u0010\u0010z\u001a\u00020\t2\b\u0010{\u001a\u0004\u0018\u00010\u0007J\u0006\u0010|\u001a\u00020\tJ\u0006\u0010}\u001a\u00020~J\u0006\u0010\u007f\u001a\u00020\u0007J\u0007\u0010\u0080\u0001\u001a\u00020\u0007J\u0007\u0010\u0081\u0001\u001a\u00020\u0007J\u0007\u0010\u0082\u0001\u001a\u00020\"J\t\u0010\u0083\u0001\u001a\u00020\"H\u0007J\u0007\u0010\u0084\u0001\u001a\u00020\"J\u0007\u0010\u0085\u0001\u001a\u00020\"J\u0007\u0010\u0086\u0001\u001a\u00020\"J\u0007\u0010\u0087\u0001\u001a\u00020\"J\u0007\u0010\u0088\u0001\u001a\u00020\"J\u0007\u0010\u0089\u0001\u001a\u00020\"J\u0007\u0010\u008a\u0001\u001a\u00020\"J\u0007\u0010\u008b\u0001\u001a\u00020\"J\u0007\u0010\u008c\u0001\u001a\u00020\"J\u0007\u0010\u008d\u0001\u001a\u00020\"J\u0007\u0010\u008e\u0001\u001a\u00020\"J\u0007\u0010\u008f\u0001\u001a\u00020\"J\u0007\u0010\u0090\u0001\u001a\u00020\"J\u0007\u0010\u0091\u0001\u001a\u00020\"J\u0007\u0010\u0092\u0001\u001a\u00020\"J\u0007\u0010\u0093\u0001\u001a\u00020\"J\u0007\u0010\u0094\u0001\u001a\u00020\"J\u0007\u0010\u0095\u0001\u001a\u00020\"J\u0007\u0010\u0096\u0001\u001a\u00020\"J\u0007\u0010\u0097\u0001\u001a\u00020\"J\u0007\u0010\u0098\u0001\u001a\u00020\"J\u0007\u0010\u0099\u0001\u001a\u00020\"J\u0007\u0010\u009a\u0001\u001a\u00020\"J\u0007\u0010\u009b\u0001\u001a\u00020\"J\u0007\u0010\u009c\u0001\u001a\u00020\"J\u0007\u0010\u009d\u0001\u001a\u00020\"J\t\u0010\u009e\u0001\u001a\u00020\"H\u0007J\u0007\u0010\u009f\u0001\u001a\u00020\"J\u0010\u0010 \u0001\u001a\u00020\u00042\u0007\u0010¡\u0001\u001a\u00020\u0007J\u0012\u0010¢\u0001\u001a\u00020\u00042\t\b\u0002\u0010£\u0001\u001a\u00020\"J\u0010\u0010¤\u0001\u001a\u00020\u00042\u0007\u0010¥\u0001\u001a\u00020\tJ\u0012\u0010¦\u0001\u001a\u00020\u00042\t\u0010§\u0001\u001a\u0004\u0018\u00010\u0007J\u0010\u0010¨\u0001\u001a\u00020\u00042\u0007\u0010¥\u0001\u001a\u00020\tJ\u0012\u0010©\u0001\u001a\u00020\u00042\t\u0010ª\u0001\u001a\u0004\u0018\u00010\u0007J\u0010\u0010«\u0001\u001a\u00020\u00042\u0007\u0010¬\u0001\u001a\u00020\u0007J\u0018\u0010\u00ad\u0001\u001a\u00020\u00042\t\u0010®\u0001\u001a\u0004\u0018\u00010\t¢\u0006\u0003\u0010¯\u0001J\u0012\u0010°\u0001\u001a\u00020\u00042\t\u0010±\u0001\u001a\u0004\u0018\u00010\u0007J\u0010\u0010²\u0001\u001a\u00020\u00042\u0007\u0010³\u0001\u001a\u00020\u0007J\u0012\u0010´\u0001\u001a\u00020\u00042\t\u0010µ\u0001\u001a\u0004\u0018\u00010\u0007J\u0012\u0010¶\u0001\u001a\u00020\u00042\t\u0010·\u0001\u001a\u0004\u0018\u00010\u0007J\u0012\u0010¸\u0001\u001a\u00020\u00042\t\u0010¹\u0001\u001a\u0004\u0018\u00010\u0007J\u0010\u0010º\u0001\u001a\u00020\u00042\u0007\u0010»\u0001\u001a\u00020\"J\u0010\u0010¼\u0001\u001a\u00020\u00042\u0007\u0010½\u0001\u001a\u00020\u0007J\u0012\u0010¾\u0001\u001a\u00020\u00042\t\u0010¿\u0001\u001a\u0004\u0018\u00010\u0007J\u0010\u0010À\u0001\u001a\u00020\u00042\u0007\u0010Á\u0001\u001a\u00020\u0007J\u0012\u0010Â\u0001\u001a\u00020\u00042\t\u0010Ã\u0001\u001a\u0004\u0018\u00010\u0007J\u0010\u0010Ä\u0001\u001a\u00020\u00042\u0007\u0010Å\u0001\u001a\u00020\u0007J\u0010\u0010Æ\u0001\u001a\u00020\u00042\u0007\u0010Ç\u0001\u001a\u00020\u0007J\u0010\u0010È\u0001\u001a\u00020\u00042\u0007\u0010É\u0001\u001a\u00020\u0007J\u0010\u0010Ê\u0001\u001a\u00020\u00042\u0007\u0010Ë\u0001\u001a\u00020\tJ\u0010\u0010Ì\u0001\u001a\u00020\u00042\u0007\u0010Ë\u0001\u001a\u00020\tJ\u0012\u0010Í\u0001\u001a\u00020\u00042\t\u0010µ\u0001\u001a\u0004\u0018\u00010\u0007J\u0012\u0010Î\u0001\u001a\u00020\u00042\t\u0010Ï\u0001\u001a\u0004\u0018\u00010\u0007J\u0010\u0010Ð\u0001\u001a\u00020\u00042\u0007\u0010Ñ\u0001\u001a\u00020\"J\u0010\u0010Ò\u0001\u001a\u00020\u00042\u0007\u0010Ó\u0001\u001a\u00020\u0007J\u0010\u0010Ô\u0001\u001a\u00020\u00042\u0007\u0010¡\u0001\u001a\u00020\tJ\u0007\u0010Õ\u0001\u001a\u00020\u0004J\u0012\u0010Ö\u0001\u001a\u00020\u00042\t\b\u0002\u0010×\u0001\u001a\u00020\"J\u0012\u0010Ø\u0001\u001a\u00020\u00042\t\b\u0002\u0010\u008e\u0001\u001a\u00020\"J$\u0010Ù\u0001\u001a\u0004\u0018\u00010\u00042\b\u0010(\u001a\u0004\u0018\u00010\u00072\t\u0010Ú\u0001\u001a\u0004\u0018\u00010\u0007¢\u0006\u0003\u0010Û\u0001J\u0010\u0010Ü\u0001\u001a\u00020\u00042\u0007\u0010Ý\u0001\u001a\u00020\u0007J\u0012\u0010Þ\u0001\u001a\u00020\u00042\t\u0010ß\u0001\u001a\u0004\u0018\u00010\u0007J\u0010\u0010à\u0001\u001a\u00020\u00042\u0007\u0010á\u0001\u001a\u00020\tJ\u0010\u0010â\u0001\u001a\u00020\u00042\u0007\u0010ã\u0001\u001a\u00020\u0007J\u0010\u0010ä\u0001\u001a\u00020\u00042\u0007\u0010å\u0001\u001a\u00020\"J\u0007\u0010æ\u0001\u001a\u00020\u0004J\u0010\u0010ç\u0001\u001a\u00020\u00042\u0007\u0010è\u0001\u001a\u00020\"J\u0012\u0010é\u0001\u001a\u00020\u00042\t\u0010ê\u0001\u001a\u0004\u0018\u00010\u0007J\u0010\u0010ë\u0001\u001a\u00020\u00042\u0007\u0010É\u0001\u001a\u00020\u0007J\u0010\u0010ì\u0001\u001a\u00020\u00042\u0007\u0010¡\u0001\u001a\u00020\tJ\u0018\u0010í\u0001\u001a\u00020\u00042\t\u0010î\u0001\u001a\u0004\u0018\u00010\t¢\u0006\u0003\u0010¯\u0001J\u0010\u0010ï\u0001\u001a\u00020\u00042\u0007\u0010ð\u0001\u001a\u00020\tJ\u0010\u0010ñ\u0001\u001a\u00020\u00042\u0007\u0010ò\u0001\u001a\u00020\"J\u0010\u0010ó\u0001\u001a\u00020\u00042\u0007\u0010ô\u0001\u001a\u00020\"J\u0018\u0010õ\u0001\u001a\u00020\u00042\t\u0010ö\u0001\u001a\u0004\u0018\u00010\t¢\u0006\u0003\u0010¯\u0001J\u0010\u0010÷\u0001\u001a\u00020\u00042\u0007\u0010ø\u0001\u001a\u00020\"J\u0010\u0010ù\u0001\u001a\u00020\u00042\u0007\u0010ú\u0001\u001a\u00020\"J\u0010\u0010û\u0001\u001a\u00020\u00042\u0007\u0010ü\u0001\u001a\u00020\"J\u0010\u0010ý\u0001\u001a\u00020\u00042\u0007\u0010þ\u0001\u001a\u00020\tJ\u0010\u0010ÿ\u0001\u001a\u00020\u00042\u0007\u0010\u0080\u0002\u001a\u00020\"J\u0010\u0010\u0081\u0002\u001a\u00020\u00042\u0007\u0010\u0082\u0002\u001a\u00020\"J\u0018\u0010\u0083\u0002\u001a\u00020\u00042\t\u0010\u0084\u0002\u001a\u0004\u0018\u00010\"¢\u0006\u0003\u0010\u0085\u0002J\u0010\u0010\u0086\u0002\u001a\u00020\u00042\u0007\u0010\u0087\u0002\u001a\u00020\"J\u0010\u0010\u0088\u0002\u001a\u00020\u00042\u0007\u0010¡\u0001\u001a\u00020\u0007J\u0010\u0010\u0089\u0002\u001a\u00020\u00042\u0007\u0010\u008a\u0002\u001a\u00020\u0007J\u0010\u0010\u008b\u0002\u001a\u00020\u00042\u0007\u0010\u008c\u0002\u001a\u00020\"J\u0018\u0010\u008d\u0002\u001a\u00020\u00042\u0006\u0010C\u001a\u00020\u00072\u0007\u0010\u008e\u0002\u001a\u00020\u0007J\u0012\u0010\u008f\u0002\u001a\u00020\u00042\t\u0010\u0090\u0002\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u0091\u0002\u001a\u00020\u00042\u0007\u0010\u0092\u0002\u001a\u00020\u0007J\u0012\u0010\u0093\u0002\u001a\u00020\u00042\t\u0010ê\u0001\u001a\u0004\u0018\u00010\u0007J\u0012\u0010\u0094\u0002\u001a\u00020\u00042\t\u0010\u0095\u0002\u001a\u0004\u0018\u00010\u0007J\u0012\u0010\u0096\u0002\u001a\u00020\u00042\t\u0010\u0097\u0002\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u0098\u0002\u001a\u00020\u00042\u0007\u0010\u0099\u0002\u001a\u00020JJ\u0010\u0010\u009a\u0002\u001a\u00020\u00042\u0007\u0010\u009b\u0002\u001a\u00020JJ\u0012\u0010\u009c\u0002\u001a\u00020\u00042\t\u0010\u009d\u0002\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u009e\u0002\u001a\u00020\u00042\u0007\u0010»\u0001\u001a\u00020\"J\u0010\u0010\u009f\u0002\u001a\u00020\u00042\u0007\u0010»\u0001\u001a\u00020\"J\u0010\u0010 \u0002\u001a\u00020\u00042\u0007\u0010Ý\u0001\u001a\u00020\u0007J\u0014\u0010¡\u0002\u001a\u00020\u00042\t\u0010Ú\u0001\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010¢\u0002\u001a\u00020\u00042\t\u0010Ã\u0001\u001a\u0004\u0018\u00010\u0007J\u0010\u0010£\u0002\u001a\u00020\u00042\u0007\u0010¤\u0002\u001a\u00020\tJ\u0012\u0010¥\u0002\u001a\u00020\u00042\t\b\u0002\u0010\u0098\u0001\u001a\u00020\tJ\u0010\u0010¦\u0002\u001a\u00020\u00042\u0007\u0010§\u0002\u001a\u00020\tJ\u0012\u0010¨\u0002\u001a\u00020\u00042\t\u0010©\u0002\u001a\u0004\u0018\u00010\u0007J\u0010\u0010ª\u0002\u001a\u00020\u00042\u0007\u0010»\u0001\u001a\u00020\"J\u0010\u0010«\u0002\u001a\u00020\u00042\u0007\u0010»\u0001\u001a\u00020\"J\u0012\u0010¬\u0002\u001a\u00020\u00042\t\u0010\u00ad\u0002\u001a\u0004\u0018\u00010\u0007J\u0010\u0010®\u0002\u001a\u00020\u00042\u0007\u0010¯\u0002\u001a\u00020\u0007J\u0010\u0010°\u0002\u001a\u00020\u00042\u0007\u0010±\u0002\u001a\u00020\u0007J\u0018\u0010²\u0002\u001a\u00020\u00042\u0006\u0010W\u001a\u00020\u00072\u0007\u0010³\u0002\u001a\u00020\"J\u0010\u0010´\u0002\u001a\u00020\u00042\u0007\u0010¯\u0002\u001a\u00020\tJ\u0010\u0010µ\u0002\u001a\u00020\u00042\u0007\u0010¡\u0001\u001a\u00020\u0007J\u0010\u0010¶\u0002\u001a\u00020\u00042\u0007\u0010Ó\u0001\u001a\u00020\u0007J\u0012\u0010·\u0002\u001a\u00020\u00042\t\u0010¸\u0002\u001a\u0004\u0018\u00010\u0007J\u0010\u0010¹\u0002\u001a\u00020\u00042\u0007\u0010¡\u0001\u001a\u00020\u0007J\u0018\u0010º\u0002\u001a\u00020\u00042\t\u0010»\u0002\u001a\u0004\u0018\u00010\t¢\u0006\u0003\u0010¯\u0001J\u0012\u0010¼\u0002\u001a\u00020\u00042\t\u0010½\u0002\u001a\u0004\u0018\u00010\u0007J\u0012\u0010¾\u0002\u001a\u00020\u00042\t\u0010¿\u0002\u001a\u0004\u0018\u00010\u0007J\u0012\u0010À\u0002\u001a\u00020\u00042\t\u0010Á\u0002\u001a\u0004\u0018\u00010\u0007J\u0010\u0010Â\u0002\u001a\u00020\u00042\u0007\u0010Ã\u0002\u001a\u00020\u0007J\u0010\u0010Ä\u0002\u001a\u00020\u00042\u0007\u0010Å\u0002\u001a\u00020\"J\u0010\u0010Æ\u0002\u001a\u00020\u00042\u0007\u0010Ç\u0002\u001a\u00020\"J\u0010\u0010È\u0002\u001a\u00020\u00042\u0007\u0010É\u0002\u001a\u00020\tJ\u0010\u0010Ê\u0002\u001a\u00020\u00042\u0007\u0010Ë\u0002\u001a\u00020\"J\u0010\u0010Ì\u0002\u001a\u00020\u00042\u0007\u0010Í\u0002\u001a\u00020\u0007J\u001a\u0010Î\u0002\u001a\u0004\u0018\u00010\u00042\t\u0010Ï\u0001\u001a\u0004\u0018\u00010\u0007¢\u0006\u0003\u0010Ï\u0002J\u0012\u0010Ð\u0002\u001a\u00020\u00042\t\u0010Í\u0002\u001a\u0004\u0018\u00010\u0007J\u0010\u0010Ñ\u0002\u001a\u00020\u00042\u0007\u0010Í\u0002\u001a\u00020\u0007J\u0012\u0010Ò\u0002\u001a\u00020\u00042\t\u0010Ó\u0002\u001a\u0004\u0018\u00010\u0007J\u0018\u0010Ô\u0002\u001a\u00020\u00042\t\u0010Õ\u0002\u001a\u0004\u0018\u00010\t¢\u0006\u0003\u0010¯\u0001J\u0010\u0010Ö\u0002\u001a\u00020\u00042\u0007\u0010×\u0002\u001a\u00020\"J\u0010\u0010Ø\u0002\u001a\u00020\u00042\u0007\u0010Í\u0002\u001a\u00020\u0007J\u0010\u0010Ù\u0002\u001a\u00020\u00042\u0007\u0010Ú\u0002\u001a\u00020\u0007J\u0010\u0010Û\u0002\u001a\u00020\u00042\u0007\u0010Ü\u0002\u001a\u00020\tJ\u0010\u0010Ý\u0002\u001a\u00020\u00042\u0007\u0010Å\u0002\u001a\u00020\"J\u0010\u0010Þ\u0002\u001a\u00020\u00042\u0007\u0010ß\u0002\u001a\u00020\"J\u0010\u0010à\u0002\u001a\u00020\u00042\u0007\u0010á\u0002\u001a\u00020\u0007J\u0010\u0010â\u0002\u001a\u00020\u00042\u0007\u0010ã\u0002\u001a\u00020\tJ\u0012\u0010ä\u0002\u001a\u00020\u00042\t\u0010å\u0002\u001a\u0004\u0018\u00010\u0007J\u0010\u0010æ\u0002\u001a\u00020\u00042\u0007\u0010ç\u0002\u001a\u00020\u0007J\u0012\u0010è\u0002\u001a\u00020\u00042\t\u0010é\u0002\u001a\u0004\u0018\u00010\u0007J\u0010\u0010ê\u0002\u001a\u00020\u00042\u0007\u0010ë\u0002\u001a\u00020\"J\u0012\u0010ì\u0002\u001a\u00020\u00042\t\u0010í\u0002\u001a\u0004\u0018\u00010\u0007J\u0012\u0010î\u0002\u001a\u00020\u00042\t\u0010å\u0002\u001a\u0004\u0018\u00010\u0007J\u0010\u0010ï\u0002\u001a\u00020\u00042\u0007\u0010ð\u0002\u001a\u00020\u0007J\"\u0010ñ\u0002\u001a\u0004\u0018\u00010\u00042\b\u0010{\u001a\u0004\u0018\u00010\u00072\u0007\u0010ò\u0002\u001a\u00020\t¢\u0006\u0003\u0010ó\u0002J\u0010\u0010ô\u0002\u001a\u00020\u00042\u0007\u0010É\u0002\u001a\u00020\tJ\u0010\u0010õ\u0002\u001a\u00020\u00042\u0007\u0010ö\u0002\u001a\u00020~J\u0010\u0010÷\u0002\u001a\u00020\u00042\u0007\u0010ø\u0002\u001a\u00020\u0007J\u0010\u0010ù\u0002\u001a\u00020\u00042\u0007\u0010¡\u0001\u001a\u00020\u0007J\u0010\u0010ú\u0002\u001a\u00020\u00042\u0007\u0010û\u0002\u001a\u00020\u0007J\u0010\u0010ü\u0002\u001a\u00020\u00042\u0007\u0010ß\u0002\u001a\u00020\"J\u000b\u0010ý\u0002\u001a\u00020~*\u00020\u0000J\u000b\u0010þ\u0002\u001a\u00020\u0007*\u00020\u0000J\u000b\u0010ÿ\u0002\u001a\u00020\u0007*\u00020\u0000J\u000b\u0010\u0080\u0003\u001a\u00020\u0007*\u00020\u0000J\u0014\u0010\u0081\u0003\u001a\u00020\u0004*\u00020\u00002\u0007\u0010\u0082\u0003\u001a\u00020~J\u0014\u0010\u0083\u0003\u001a\u00020\u0004*\u00020\u00002\u0007\u0010\u0084\u0003\u001a\u00020\u0007J\u0014\u0010\u0085\u0003\u001a\u00020\u0004*\u00020\u00002\u0007\u0010\u0086\u0003\u001a\u00020\u0007J\u0014\u0010\u0087\u0003\u001a\u00020\u0004*\u00020\u00002\u0007\u0010\u0088\u0003\u001a\u00020\u0007¨\u0006\u0089\u0003"},
   d2 = {"Lcom/tpln/core/storage/TPSKV;", "", "()V", "clearLanguageType", "", "clearTimeZoneAndCountryCode", "get4GState", "", "getAge", "", "getArea", "getAudioVisualAge", "getAudioVisualVersion", "getAutomaticOfflineBean", "getAvLowDialogStatus", "getBaseUrl", "getBaseUrlExtra", "getBirthday", "getBookSource", "getChineseInvalidTime", "getCityName", "getClassId", "getCountryCode", "getCountryName", "getCrashCourseJson", "getCurrPartInfoStr", "getCurrPreloadType", "getDeskTopReservedInformation", "getDeskTopReservedInformation1", "getDeskTopReservedInformation2", "getDeviceId", "getEngInvalidTime", "getEngStudentId", "getEnglish102IsRenew", "", "getFFmpegVersion", "getFaceStatus", "getFirstExchange", "getFirstExchangeBook", "getGameVersion", "moduleCode", "getGateWay", "getGender", "getGoodScope", "getGradeId", "getH5Intercept", "getHasHomeGuide", "getIReaderInfo", "getImei", "getIsBasic", "getIsChild", "getIsCrashCourse", "getIsDialogShowing", "getIsEyeProtection", "getIsGameOpen", "getIsInsure", "getIsMatchJumpDub", "getIsMedEnterAudiovisual", "getIsNewBook", "getIsOpenSensors", "getIsPlannerUser", "getIsTest", "getIsToDub", "getJumpRecommendType", "getLanguage", "getLanguageType", "getLastDayTime", "key", "getLatitude", "getLexiconData", "getLoginInfo", "getLoginName", "getLongitude", "getMixBgVolume", "", "getMixFgVolume", "getMobile", "getNetDetectionUrl", "getNewVersion", "getNextPartInfoStr", "getOpenPage", "getPadType", "getPassword", "getPortraitUrl", "getPowerApp", "getPreloadIds", "getPreloadResAvailable", "audioVisualEpisodeId", "getPrimaryApp", "getProductType", "getPullWordVersion", "getReadModel", "getRecommendJumpToModule", "getRegisterSource", "getSchoolId", "getSendPaymentId", "getShowChangeLevelContent", "getShowHomeChange", "getShowMedSkipGuide", "getSprintVersionType", "getStopGuide", "getStudentBookId", "getStudentId", "getStudentName", "getStudentTaskBookId", "getStudentType", "getStudySection", "getSystemLangSet", "getSystemLoginName", "getSystemRecycleType", "getTaskBookType", "getTaskGuide", "getTestNetworkSwitch", "getTimeZone", "getToLanguageSetType", "getToken", "getTopLevel", "getUpdateVersion", "getUsePreloadRes", "getUserChoiceLanguage", "getUserIdEng", "getUserRole", "getUserSetLanguage", "userId", "getVersionType", "getVideoDuration", "", "getVideoId", "getWordModule", "getWordStage", "getXSEngineLogStatus", "is46LevelOrPostgraduate", "isAVCustomTips", "isCloseSkill", "isEnCloseSkill", "isEnNeedReviewSkill", "isEngSprintHighGradeUser", "isEngSprintMiddleGradeUser", "isEnglish4Level", "isEnglish6Level", "isFrenchFutureClassroom", "isFrenchSeaFutureClassroom", "isFromExamWord", "isFutureBabyUser", "isFutureClassroom", "isIEnSprintSchool", "isIeltsUser", "isLiveBuyUser", "isLiveUser", "isMBA", "isNeedBackToEnglish", "isNeedReviewSkill", "isPadPay", "isPmCloseSkill", "isPmNeedReviewSkill", "isPostgraduate", "isSchoolChannel", "isSmartClassRoomUser", "isSpecialVersionUser", "isToeflUser", "set4GState", "type", "setAVCustomTips", "isCustomTips", "setAge", "age", "setArea", "area", "setAudioVisualAge", "setAudioVisualVersion", "audioVisualVersion", "setAutomaticOfflineBean", "automaticOfflineBean", "setAvLowDialogStatus", "status", "(Ljava/lang/Integer;)V", "setBirthday", "birthday", "setBookSource", "bookSource", "setChineseInvalidTime", "invalidTime", "setCityName", "regionName", "setClassId", "eClassId", "setCloseSkill", "state", "setCountryCode", "code", "setCountryName", "countryName", "setCrashCourseJson", "crashCourseJson", "setCurrPartInfo", "convertPartInfoStr", "setCurrPreloadType", "resourceType", "setDeskTopReservedInformation", "reservedInformation", "setDeviceId", "imei", "setEnIsCloseSkill", "i", "setEnIsNeedReviewSkill", "setEngInvalidTime", "setEngStudentId", "studentId", "setEnglish102IsRenew", "renew", "setFFmpegVersion", "version", "setFaceStatus", "setFirstExchange", "setFirstExchangeBook", "first", "setFromExamWord", "setGameVersion", "newVersion", "(Ljava/lang/String;Ljava/lang/String;)Lkotlin/Unit;", "setGateWay", "url", "setGender", "gender", "setGoodScope", "scope", "setGradeId", "gradeId", "setH5Intercept", "isIntercept", "setHasHomeGuide", "setIEnSprintSchool", "iEnSprintSchool", "setIReaderInfo", "info", "setImei", "setIsBasic", "setIsChild", "isChild", "setIsCrashCourse", "isCrashCourse", "setIsDialogShowing", "isDialogShow", "setIsEyeProtection", "isEyeProtection", "setIsGameOpen", "isGameOpen", "setIsInsure", "isInsure", "setIsMatchJumpDub", "isMatchJumpDub", "setIsMedEnterAudiovisual", "isMedEnterAudiovisual", "setIsNewBook", "isNewBook", "setIsOpenSensors", "isOpenSensors", "setIsPlannerUser", "isPlannerUser", "setIsTest", "isTest", "(Ljava/lang/Boolean;)V", "setIsToDub", "isToDub", "setJumpRecommendType", "setLanguage", "language", "setLanguageType", "isHas", "setLastDayTime", "time", "setLatitude", "latitude", "setLexiconData", "data", "setLoginInfo", "setLoginName", "loginName", "setLongitude", "longitude", "setMixBgVolume", "bgVolume", "setMixFgVolume", "fgVolume", "setMobile", "num", "setNeedBackToEnglish", "setNeedReviewSkill", "setNetDetectionUrl", "setNewVersion", "setNextPartInfo", "setOpenPage", "openPage", "setPadPay", "setPadType", "padType", "setPassword", "password", "setPmCloseSkill", "setPmNeedReviewSkill", "setPortraitUrl", "portraitUrl", "setPowerApp", "app", "setPreloadIds", "audioVisualEpisodeIds", "setPreloadResAvailable", "available", "setPrimaryApp", "setProductType", "setPullWordVersion", "setReadModel", "readModel", "setRecommendJumpToModule", "setRegisterSource", "mRegisterSource", "setReleaseChannel", "releaseChannel", "setSchoolId", "schoolId", "setSendPaymentId", "sendPaymentId", "setShowChangeLevelContent", "content", "setShowHomeChange", "boolean", "setShowMedSkipGuide", "show", "setSprintVersionType", "versionType", "setStopGuide", "isStop", "setStudentBookId", "name", "setStudentId", "(Ljava/lang/String;)Lkotlin/Unit;", "setStudentName", "setStudentTaskBookId", "setStudentType", "studentType", "setStudySection", "studySection", "setSystemLangSet", "set", "setSystemLoginName", "setSystemRecycleType", "systemRecycleType", "setTaskBookType", "taskBookType", "setTaskGuide", "setTestNetworkSwitch", "isOpen", "setTimeZone", "timeZone", "setToLanguageSetType", "toType", "setToken", "token", "setTopLevel", "level", "setUpdateVersion", "updateVersion", "setUsePreloadRes", "isUse", "setUserChoiceLanguage", "mUserChoiceLanguage", "setUserIdEng", "setUserRole", "role", "setUserSetLanguage", "lang", "(Ljava/lang/String;I)Lkotlin/Unit;", "setVersionType", "setVideoDuration", "duration", "setVideoId", "videoId", "setWordModule", "setWordStage", "stage", "setXSEngineLogStatus", "getENGoldNum", "getEnBookReadLog", "getPassBookList", "getRealGradeId", "setENGoldNum", "goldNum", "setEnBookReadLog", "readLog", "setPassBookList", "passbookList", "setRealGradeId", "realGradeId", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class TPSKV {
   public static final TPSKV INSTANCE = new TPSKV();

   private TPSKV() {
   }

   private final String getDeskTopReservedInformation1() {
      String var1 = MMKV.mmkvWithID(SPType.SP_TYPE_USER.getKey(), 2).decodeString("reservedInformation", "");
      Intrinsics.checkNotNullExpressionValue(var1, "mmkvWithID(SPType.SP_TYP…RESERVED_INFORMATION, \"\")");
      return var1;
   }

   private final String getDeskTopReservedInformation2() {
      String var1 = MMKV.mmkvWithID("desktop", 2).decodeString("reservedInformation", "");
      Intrinsics.checkNotNullExpressionValue(var1, "mmkvWithID(DESKTOP_ID, M…RESERVED_INFORMATION, \"\")");
      return var1;
   }

   // $FF: synthetic method
   public static void setAVCustomTips$default(TPSKV var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = false;
      }

      var0.setAVCustomTips(var1);
   }

   // $FF: synthetic method
   public static void setFirstExchangeBook$default(TPSKV var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = false;
      }

      var0.setFirstExchangeBook(var1);
   }

   // $FF: synthetic method
   public static void setFromExamWord$default(TPSKV var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = false;
      }

      var0.setFromExamWord(var1);
   }

   // $FF: synthetic method
   public static void setPadPay$default(TPSKV var0, int var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = 0;
      }

      var0.setPadPay(var1);
   }

   public final void clearLanguageType() {
      TPS.INSTANCE.remove("isHasStudent");
   }

   public final void clearTimeZoneAndCountryCode() {
      TPS.INSTANCE.remove("timeZoneId");
      TPS.INSTANCE.remove("countryCode");
   }

   public final String get4GState() {
      return (String)TPS.INSTANCE.get("is4gWithUs", "1");
   }

   public final int getAge() {
      TPS var1 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("tps_age");
      var2.append(this.getStudentId());
      return ((Number)var1.get(var2.toString(), 0)).intValue();
   }

   public final String getArea() {
      return (String)TPS.INSTANCE.get("tps_area", "");
   }

   public final int getAudioVisualAge() {
      TPS var1 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("tps_audio_visual_age");
      var2.append(this.getStudentId());
      return ((Number)var1.get(var2.toString(), 0)).intValue();
   }

   public final String getAudioVisualVersion() {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var1 = new StringBuilder();
      var1.append("audiovisual_version ");
      var1.append(this.getStudentId());
      return (String)var2.get(var1.toString(), "");
   }

   public final String getAutomaticOfflineBean() {
      return (String)TPS.INSTANCE.get("automaticOffline", "");
   }

   public final int getAvLowDialogStatus() {
      TPS var1 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("audiovisual_low_dialog_status ");
      var2.append(this.getStudentId());
      return ((Number)var1.get(var2.toString(), 0)).intValue();
   }

   public final String getBaseUrl() {
      return (String)TPS.INSTANCE.get("tps_base_url", "");
   }

   public final String getBaseUrlExtra() {
      return (String)TPS.INSTANCE.get("tps_base_url_extra", "");
   }

   public final String getBirthday() {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var1 = new StringBuilder();
      var1.append("birthday");
      var1.append(this.getStudentId());
      return (String)var2.get(var1.toString(), "");
   }

   public final String getBookSource() {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var1 = new StringBuilder();
      var1.append("readBookBookSource_");
      var1.append(this.getStudentId());
      return (String)var2.get(var1.toString(), "0");
   }

   public final String getChineseInvalidTime() {
      return (String)TPS.INSTANCE.get("chineseInvalidTime", "");
   }

   public final String getCityName() {
      return (String)TPS.INSTANCE.get("user_location_countyname", "");
   }

   public final String getClassId() {
      return (String)TPS.INSTANCE.get("classId", "");
   }

   public final String getCountryCode() {
      return (String)TPS.INSTANCE.get("countryCode", "");
   }

   public final String getCountryName() {
      return (String)TPS.INSTANCE.get("user_location_countryname", "");
   }

   public final String getCrashCourseJson() {
      return (String)TPS.INSTANCE.get("crash_course_json", "");
   }

   public final String getCurrPartInfoStr() {
      TPS var1 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append(this.getStudentId());
      var2.append("_currPartResInfo");
      return (String)var1.get(var2.toString(), "");
   }

   public final String getCurrPreloadType() {
      TPS var1 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append(this.getStudentId());
      var2.append("_preload_clear_dir");
      return (String)var1.get(var2.toString(), "");
   }

   public final String getDeskTopReservedInformation() {
      Object var2 = (CharSequence)this.getDeskTopReservedInformation2();
      boolean var1;
      if (((CharSequence)var2).length() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         var2 = INSTANCE.getDeskTopReservedInformation1();
      }

      return (String)var2;
   }

   public final String getDeviceId() {
      return (String)TPS.INSTANCE.get("deviceId", "");
   }

   public final long getENGoldNum(TPSKV var1) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      return ((Number)TPS.INSTANCE.get("gold_num ", 0L)).longValue();
   }

   public final String getEnBookReadLog(TPSKV var1) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      TPS var3 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("EnBookReadLog_ ");
      var2.append(var1.getStudentId());
      return (String)var3.get(var2.toString(), "");
   }

   public final String getEngInvalidTime() {
      return (String)TPS.INSTANCE.get("englishInvalidTime", "");
   }

   public final String getEngStudentId() {
      return (String)TPS.INSTANCE.get(SPType.SP_TYPE_DEVICE, "tps_eng_studentId", "");
   }

   public final boolean getEnglish102IsRenew() {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var1 = new StringBuilder();
      var1.append("english_102_is_renew");
      var1.append(this.getStudentId());
      return (Boolean)var2.get(var1.toString(), false);
   }

   public final String getFFmpegVersion() {
      TPS var1 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("FFmpegVersion");
      var2.append(this.getStudentId());
      return (String)var1.get(var2.toString(), "6");
   }

   public final int getFaceStatus() {
      return ((Number)TPS.INSTANCE.get("face_status", 2)).intValue();
   }

   public final boolean getFirstExchange() {
      return TextUtils.isEmpty((CharSequence)TPS.INSTANCE.get("first_exchange", ""));
   }

   public final boolean getFirstExchangeBook() {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var1 = new StringBuilder();
      var1.append("first_exchange_book");
      var1.append(this.getStudentId());
      return (Boolean)var2.get(var1.toString(), true);
   }

   public final String getGameVersion(String var1) {
      TPS var3 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("newVersion");
      var2.append(this.getStudentId());
      var2.append(var1);
      return (String)var3.get(var2.toString(), "0");
   }

   public final String getGateWay() {
      return (String)TPS.INSTANCE.get("gateway", "");
   }

   public final String getGender() {
      return (String)TPS.INSTANCE.get("tps_gender", "0");
   }

   public final int getGoodScope() {
      return ((Number)TPS.INSTANCE.get("goodScore", 70)).intValue();
   }

   public final String getGradeId() {
      return (String)TPS.INSTANCE.get("gradeId", "");
   }

   public final boolean getH5Intercept() {
      TPS var1 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("H5InterceptThirdParty_");
      var2.append(this.getStudentId());
      return (Boolean)var1.get(var2.toString(), true);
   }

   public final boolean getHasHomeGuide() {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var1 = new StringBuilder();
      var1.append("home_guide");
      var1.append(this.getStudentId());
      return (Boolean)var2.get(var1.toString(), false);
   }

   public final String getIReaderInfo() {
      return (String)TPS.INSTANCE.get("iReader_info", "");
   }

   public final String getImei() {
      return (String)TPS.INSTANCE.get("appImei", "");
   }

   public final int getIsBasic() {
      return ((Number)TPS.INSTANCE.get("is_basic", 0)).intValue();
   }

   public final int getIsChild() {
      return ((Number)TPS.INSTANCE.get("isChild", 0)).intValue();
   }

   public final int getIsCrashCourse() {
      return ((Number)TPS.INSTANCE.get("is_crash_course", 0)).intValue();
   }

   public final boolean getIsDialogShowing() {
      TPS var1 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("tps_isDialogShowing ");
      var2.append(this.getStudentId());
      return (Boolean)var1.get(var2.toString(), false);
   }

   public final boolean getIsEyeProtection() {
      return (Boolean)TPS.INSTANCE.get("isEyeProtection", false);
   }

   public final int getIsGameOpen() {
      return ((Number)TPS.INSTANCE.get("isGameOpen", 0)).intValue();
   }

   public final boolean getIsInsure() {
      return (Boolean)TPS.INSTANCE.get("isInsure", false);
   }

   public final boolean getIsMatchJumpDub() {
      TPS var1 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("isMatchJumpDub");
      var2.append(this.getStudentId());
      return (Boolean)var1.get(var2.toString(), false);
   }

   public final boolean getIsMedEnterAudiovisual() {
      TPS var1 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("is_med_enter_audiovisual");
      var2.append(this.getStudentId());
      return (Boolean)var1.get(var2.toString(), false);
   }

   public final int getIsNewBook() {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var1 = new StringBuilder();
      var1.append("readBookIsNewBook_");
      var1.append(this.getStudentId());
      return ((Number)var2.get(var1.toString(), 1)).intValue();
   }

   public final boolean getIsOpenSensors() {
      TPS var1 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("isOpenSensors");
      var2.append(this.getStudentId());
      return (Boolean)var1.get(var2.toString(), false);
   }

   public final boolean getIsPlannerUser() {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var1 = new StringBuilder();
      var1.append("tps_isPlannerUser ");
      var1.append(this.getStudentId());
      return (Boolean)var2.get(var1.toString(), false);
   }

   public final boolean getIsTest() {
      return (Boolean)TPS.INSTANCE.get("tps_isTest", false);
   }

   public final boolean getIsToDub() {
      TPS var1 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("isToDub");
      var2.append(this.getStudentId());
      return (Boolean)var1.get(var2.toString(), false);
   }

   public final String getJumpRecommendType() {
      return (String)TPS.INSTANCE.get("jump_into_recommend_type", "");
   }

   public final String getLanguage() {
      return (String)TPS.INSTANCE.get("language_country", "zh_CN");
   }

   public final boolean getLanguageType() {
      return (Boolean)TPS.INSTANCE.get("isHasStudent", false);
   }

   public final String getLastDayTime(String var1) {
      Intrinsics.checkNotNullParameter(var1, "key");
      TPS var3 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("lastDayTime");
      var2.append(var1);
      return (String)var3.get(var2.toString(), "");
   }

   public final String getLatitude() {
      return (String)TPS.INSTANCE.get("user_location_latitude", "");
   }

   public final String getLexiconData() {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var1 = new StringBuilder();
      var1.append("lexicon_data ");
      var1.append(this.getStudentId());
      return (String)var2.get(var1.toString(), "");
   }

   public final String getLoginInfo() {
      return (String)TPS.INSTANCE.get("EM_LOGIN_INFO", "");
   }

   public final String getLoginName() {
      return (String)TPS.INSTANCE.get("loginName", "");
   }

   public final String getLongitude() {
      return (String)TPS.INSTANCE.get("user_location_longitude", "");
   }

   public final float getMixBgVolume() {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var1 = new StringBuilder();
      var1.append("MixBgVolume");
      var1.append(this.getStudentId());
      return ((Number)var2.get(var1.toString(), 1.0F)).floatValue();
   }

   public final float getMixFgVolume() {
      TPS var1 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("MixFgVolume");
      var2.append(this.getStudentId());
      return ((Number)var1.get(var2.toString(), 1.0F)).floatValue();
   }

   public final String getMobile() {
      return (String)TPS.INSTANCE.get("mobile", "");
   }

   public final String getNetDetectionUrl() {
      TPS var1 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append(this.getStudentId());
      var2.append("_net_detection_url");
      return (String)var1.get(var2.toString(), "");
   }

   @Deprecated(
      message = "为了兼容之前的方法暂时保留",
      replaceWith = @ReplaceWith(
   expression = "getGameVersion(moduleCode)",
   imports = {}
)
   )
   public final String getNewVersion() {
      return (String)TPS.INSTANCE.get("newVersion", "0");
   }

   public final String getNextPartInfoStr() {
      TPS var1 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append(this.getStudentId());
      var2.append("_nextPartResInfo");
      return (String)var1.get(var2.toString(), "");
   }

   public final int getOpenPage() {
      return ((Number)TPS.INSTANCE.get("openPage", 0)).intValue();
   }

   public final int getPadType() {
      return ((Number)TPS.INSTANCE.get("tps_padType", 0)).intValue();
   }

   public final String getPassBookList(TPSKV var1) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      TPS var3 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("passbookList ");
      var2.append(var1.getStudentId());
      return (String)var3.get(var2.toString(), "");
   }

   public final String getPassword() {
      return (String)TPS.INSTANCE.get("tps_password", "");
   }

   public final String getPortraitUrl() {
      return (String)TPS.INSTANCE.get("portraitUrl", " ");
   }

   public final String getPowerApp() {
      return (String)TPS.INSTANCE.get("powerApp", "");
   }

   public final String getPreloadIds() {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getStudentId());
      var1.append("_preload_ids");
      return (String)var2.get(var1.toString(), "");
   }

   public final boolean getPreloadResAvailable(String var1) {
      Intrinsics.checkNotNullParameter(var1, "audioVisualEpisodeId");
      TPS var2 = TPS.INSTANCE;
      StringBuilder var3 = new StringBuilder();
      var3.append("_res_available_");
      var3.append(var1);
      return (Boolean)var2.get(var3.toString(), false);
   }

   public final int getPrimaryApp() {
      return ((Number)TPS.INSTANCE.get("primaryApp", 1)).intValue();
   }

   public final String getProductType() {
      return (String)TPS.INSTANCE.get("product_type", AppManagerKt.getDefaultProductPower());
   }

   public final String getPullWordVersion() {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var1 = new StringBuilder();
      var1.append("pull_word_version ");
      var1.append(this.getStudentId());
      return (String)var2.get(var1.toString(), "");
   }

   public final String getReadModel() {
      return (String)TPS.INSTANCE.get("readModelEng", "-1");
   }

   public final String getRealGradeId(TPSKV var1) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      TPS var2 = TPS.INSTANCE;
      StringBuilder var3 = new StringBuilder();
      var3.append("realGradeId ");
      var3.append(var1.getStudentId());
      return (String)var2.get(var3.toString(), "");
   }

   public final String getRecommendJumpToModule() {
      return (String)TPS.INSTANCE.get("recommend_jump_into_type", "");
   }

   public final int getRegisterSource() {
      return ((Number)TPS.INSTANCE.get("registerSource ", 1)).intValue();
   }

   public final String getSchoolId() {
      return (String)TPS.INSTANCE.get("tps_school", "");
   }

   public final String getSendPaymentId() {
      return (String)TPS.INSTANCE.get("sendPaymentId", " ");
   }

   public final String getShowChangeLevelContent() {
      return (String)TPS.INSTANCE.get("show_change_level_content", "");
   }

   public final boolean getShowHomeChange() {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var1 = new StringBuilder();
      var1.append("homechange_");
      var1.append(this.getStudentId());
      return (Boolean)var2.get(var1.toString(), false);
   }

   public final boolean getShowMedSkipGuide() {
      TPS var1 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("show_med_skip_guide");
      var2.append(this.getStudentId());
      return (Boolean)var1.get(var2.toString(), false);
   }

   public final int getSprintVersionType() {
      return ((Number)TPS.INSTANCE.get("tps_versionSprintType", -1)).intValue();
   }

   public final boolean getStopGuide() {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var1 = new StringBuilder();
      var1.append("tps_stop_guide");
      var1.append(this.getStudentId());
      return (Boolean)var2.get(var1.toString(), false);
   }

   public final String getStudentBookId() {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var1 = new StringBuilder();
      var1.append("englishBookId_");
      var1.append(this.getStudentId());
      return (String)var2.get(var1.toString(), "");
   }

   public final String getStudentId() {
      String var1;
      if (AppManagerKt.isIEnglish()) {
         var1 = (String)TPS.INSTANCE.get("tps_studentId", "");
      } else if (AppManagerKt.isIChinese()) {
         var1 = (String)TPS.INSTANCE.get("tps_studentId", "");
      } else {
         var1 = (String)TPS.INSTANCE.get("tps_studentId", "");
      }

      return var1;
   }

   public final String getStudentName() {
      return (String)TPS.INSTANCE.get("studentName", " ");
   }

   public final String getStudentTaskBookId() {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var1 = new StringBuilder();
      var1.append("studentTaskBookId_");
      var1.append(this.getStudentId());
      return (String)var2.get(var1.toString(), "");
   }

   public final String getStudentType() {
      return (String)TPS.INSTANCE.get("tps_student_type", "");
   }

   public final int getStudySection() {
      return ((Number)TPS.INSTANCE.get("studySection", 0)).intValue();
   }

   public final boolean getSystemLangSet() {
      return (Boolean)TPS.INSTANCE.get("system_lang_set", false);
   }

   public final String getSystemLoginName() {
      return (String)TPS.INSTANCE.get("systemLoginName", "");
   }

   public final String getSystemRecycleType() {
      return (String)TPS.INSTANCE.get("system_recycle_type", "");
   }

   public final int getTaskBookType() {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var1 = new StringBuilder();
      var1.append("readBookTaskBookType_");
      var1.append(this.getStudentId());
      return ((Number)var2.get(var1.toString(), 1)).intValue();
   }

   public final boolean getTaskGuide() {
      TPS var1 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("task_guide");
      var2.append(this.getStudentId());
      return (Boolean)var1.get(var2.toString(), false);
   }

   public final boolean getTestNetworkSwitch() {
      TPS var1 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("testNetworkSwitch_");
      var2.append(this.getStudentId());
      return (Boolean)var1.get(var2.toString(), true);
   }

   public final String getTimeZone() {
      TPS var3 = TPS.INSTANCE;
      String var1;
      if (!AppManagerKt.isInternationChannel()) {
         var1 = "Asia/Shanghai";
      } else {
         String var2 = MdmUtils.Companion.getINSTANCE().getCurrentTimezone();
         var1 = var2;
         if (var2 == null) {
            var1 = "";
         }
      }

      return (String)var3.get("timeZoneId", var1);
   }

   public final int getToLanguageSetType() {
      return ((Number)TPS.INSTANCE.get("languageSetType", 0)).intValue();
   }

   public final String getToken() {
      return (String)TPS.INSTANCE.get("tps_token", "-1");
   }

   public final String getTopLevel() {
      return (String)TPS.INSTANCE.get("topLevel", "-1");
   }

   public final String getUpdateVersion() {
      return (String)TPS.INSTANCE.get("appVersion", "0");
   }

   public final boolean getUsePreloadRes() {
      TPS var1 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("use_preload_res_");
      var2.append(this.getStudentId());
      return (Boolean)var1.get(var2.toString(), false);
   }

   public final String getUserChoiceLanguage() {
      return (String)TPS.INSTANCE.get("userChoiceLanguage ", "");
   }

   public final String getUserIdEng() {
      return (String)TPS.INSTANCE.get("tps_userId_eng", "");
   }

   public final String getUserRole() {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var1 = new StringBuilder();
      var1.append("user_role");
      var1.append(this.getStudentId());
      return (String)var2.get(var1.toString(), "");
   }

   public final int getUserSetLanguage(String var1) {
      int var2 = 0;
      if (var1 != null) {
         var2 = ((Number)TPS.INSTANCE.get(var1, 0)).intValue();
      }

      return var2;
   }

   public final int getVersionType() {
      try {
         int var1 = Integer.parseInt(this.getProductType());
         return var1;
      } catch (Exception var3) {
         var3.printStackTrace();
         return 1;
      }
   }

   public final long getVideoDuration() {
      return ((Number)TPS.INSTANCE.get("video_duration", 0L)).longValue();
   }

   public final String getVideoId() {
      return (String)TPS.INSTANCE.get("tps_video_id", "");
   }

   public final String getWordModule() {
      TPS var1 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("word_module ");
      var2.append(this.getStudentId());
      return (String)var1.get(var2.toString(), "");
   }

   public final String getWordStage() {
      TPS var1 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("word_stage ");
      var2.append(this.getStudentId());
      return (String)var1.get(var2.toString(), "");
   }

   public final boolean getXSEngineLogStatus() {
      TPS var1 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("xsengine_log_status_");
      var2.append(this.getStudentId());
      return (Boolean)var1.get(var2.toString(), false);
   }

   @Deprecated(
      message = "该方法已过时",
      replaceWith = @ReplaceWith(
   expression = "isSpecialVersionUser()",
   imports = {}
)
   )
   public final boolean is46LevelOrPostgraduate() {
      boolean var1;
      if (!Intrinsics.areEqual(this.getProductType(), "18") && !Intrinsics.areEqual(this.getProductType(), "19") && !Intrinsics.areEqual(this.getProductType(), "20")) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public final boolean isAVCustomTips() {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var1 = new StringBuilder();
      var1.append("av_custom_tips ");
      var1.append(this.getStudentId());
      return (Boolean)var2.get(var1.toString(), false);
   }

   public final boolean isCloseSkill() {
      return (Boolean)TPS.INSTANCE.get("isCloseSkill", true);
   }

   public final boolean isEnCloseSkill() {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var3 = new StringBuilder();
      var3.append("is_close_skill ");
      var3.append(this.getStudentId());
      String var4 = var3.toString();
      boolean var1 = true;
      if (((Number)var2.get(var4, 1)).intValue() != 1) {
         var1 = false;
      }

      return var1;
   }

   public final boolean isEnNeedReviewSkill() {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var3 = new StringBuilder();
      var3.append("is_need_review_skill ");
      var3.append(this.getStudentId());
      String var4 = var3.toString();
      boolean var1 = true;
      if (((Number)var2.get(var4, 1)).intValue() != 1) {
         var1 = false;
      }

      return var1;
   }

   public final boolean isEngSprintHighGradeUser() {
      return Intrinsics.areEqual(this.getProductType(), "111");
   }

   public final boolean isEngSprintMiddleGradeUser() {
      return Intrinsics.areEqual(this.getProductType(), "110");
   }

   public final boolean isEnglish4Level() {
      return Intrinsics.areEqual(this.getProductType(), "18");
   }

   public final boolean isEnglish6Level() {
      return Intrinsics.areEqual(this.getProductType(), "19");
   }

   public final boolean isFrenchFutureClassroom() {
      return Intrinsics.areEqual(this.getProductType(), "3005");
   }

   public final boolean isFrenchSeaFutureClassroom() {
      return Intrinsics.areEqual(this.getProductType(), "3010");
   }

   public final boolean isFromExamWord() {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var1 = new StringBuilder();
      var1.append("isFromExamWord");
      var1.append(this.getStudentId());
      return (Boolean)var2.get(var1.toString(), false);
   }

   public final boolean isFutureBabyUser() {
      return Intrinsics.areEqual(this.getProductType(), "107");
   }

   public final boolean isFutureClassroom() {
      return Intrinsics.areEqual(this.getProductType(), "105");
   }

   public final boolean isIEnSprintSchool() {
      return (Boolean)TPS.INSTANCE.get("isIEnSprintSchool", false);
   }

   public final boolean isIeltsUser() {
      return Intrinsics.areEqual(this.getProductType(), "29");
   }

   public final boolean isLiveBuyUser() {
      return Intrinsics.areEqual(this.getProductType(), "109");
   }

   public final boolean isLiveUser() {
      return Intrinsics.areEqual(this.getProductType(), "108");
   }

   public final boolean isMBA() {
      return Intrinsics.areEqual(this.getProductType(), "23");
   }

   public final boolean isNeedBackToEnglish() {
      return (Boolean)TPS.INSTANCE.get("isCanOpenReadWin", false);
   }

   public final boolean isNeedReviewSkill() {
      return (Boolean)TPS.INSTANCE.get("isNeedReviewSkill", true);
   }

   public final boolean isPadPay() {
      TPS var2 = TPS.INSTANCE;
      boolean var1 = false;
      if (((Number)var2.get("tps_login_is_pad_pay", 0)).intValue() == 1) {
         var1 = true;
      }

      return var1;
   }

   public final boolean isPmCloseSkill() {
      return (Boolean)TPS.INSTANCE.get("isPmCloseSkill", true);
   }

   public final boolean isPmNeedReviewSkill() {
      return (Boolean)TPS.INSTANCE.get("isPmNeedReviewSkill", true);
   }

   public final boolean isPostgraduate() {
      return Intrinsics.areEqual(this.getProductType(), "20");
   }

   public final boolean isSchoolChannel() {
      return ((String)TPS.INSTANCE.get("release_channel", "")).equals("tpschool00");
   }

   public final boolean isSmartClassRoomUser() {
      return Intrinsics.areEqual(this.getProductType(), "106");
   }

   @Deprecated(
      message = "该方法已过时,业务测不再需要调用"
   )
   public final boolean isSpecialVersionUser() {
      boolean var1;
      if (!this.isEnglish4Level() && !this.isEnglish6Level() && !this.isPostgraduate() && !this.isMBA() && !this.isFutureClassroom() && !this.isFrenchFutureClassroom() && !this.isFrenchSeaFutureClassroom() && !this.isToeflUser() && !this.isIeltsUser() && !this.isSmartClassRoomUser() && !this.isFutureBabyUser() && !this.isLiveUser() && !this.isLiveBuyUser() && !this.isEngSprintMiddleGradeUser() && !this.isEngSprintHighGradeUser()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public final boolean isToeflUser() {
      return Intrinsics.areEqual(this.getProductType(), "28");
   }

   public final void set4GState(String var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      TPS.INSTANCE.set("is4gWithUs", var1);
   }

   public final void setAVCustomTips(boolean var1) {
      TPS var3 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("av_custom_tips ");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }

   public final void setAge(int var1) {
      if (this.getAge() != 0 && this.getAge() <= 6 && var1 >= 7) {
         this.setShowHomeChange(true);
      }

      TPS var3 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("tps_age");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }

   public final void setArea(String var1) {
      TPS var3 = TPS.INSTANCE;
      String var2 = var1;
      if (var1 == null) {
         var2 = "";
      }

      var3.set("tps_area", var2);
   }

   public final void setAudioVisualAge(int var1) {
      if (var1 > 0) {
         TPS var3 = TPS.INSTANCE;
         StringBuilder var2 = new StringBuilder();
         var2.append("tps_audio_visual_age");
         var2.append(this.getStudentId());
         var3.set(var2.toString(), var1);
      }

   }

   public final void setAudioVisualVersion(String var1) {
      if (var1 != null) {
         TPS var2 = TPS.INSTANCE;
         StringBuilder var3 = new StringBuilder();
         var3.append("audiovisual_version ");
         var3.append(INSTANCE.getStudentId());
         var2.set(var3.toString(), var1);
      }

   }

   public final void setAutomaticOfflineBean(String var1) {
      Intrinsics.checkNotNullParameter(var1, "automaticOfflineBean");
      TPS.INSTANCE.set("automaticOffline", var1);
   }

   public final void setAvLowDialogStatus(Integer var1) {
      if (var1 != null) {
         int var2 = ((Number)var1).intValue();
         TPS var4 = TPS.INSTANCE;
         StringBuilder var3 = new StringBuilder();
         var3.append("audiovisual_low_dialog_status ");
         var3.append(INSTANCE.getStudentId());
         var4.set(var3.toString(), var2);
      }

   }

   public final void setBirthday(String var1) {
      TPS var3 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("birthday");
      var2.append(this.getStudentId());
      String var4 = var2.toString();
      String var5 = var1;
      if (var1 == null) {
         var5 = "";
      }

      var3.set(var4, var5);
   }

   public final void setBookSource(String var1) {
      Intrinsics.checkNotNullParameter(var1, "bookSource");
      TPS var3 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("readBookBookSource_");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }

   public final void setChineseInvalidTime(String var1) {
      TPS var3 = TPS.INSTANCE;
      String var2 = var1;
      if (var1 == null) {
         var2 = "";
      }

      var3.set("chineseInvalidTime", var2);
   }

   public final void setCityName(String var1) {
      TPS var3 = TPS.INSTANCE;
      String var2 = var1;
      if (var1 == null) {
         var2 = "";
      }

      var3.set("user_location_countyname", var2);
   }

   public final void setClassId(String var1) {
      TPS var3 = TPS.INSTANCE;
      String var2 = var1;
      if (var1 == null) {
         var2 = "";
      }

      var3.set("classId", var2);
   }

   public final void setCloseSkill(boolean var1) {
      TPS.INSTANCE.set("isCloseSkill", var1);
   }

   public final void setCountryCode(String var1) {
      Intrinsics.checkNotNullParameter(var1, "code");
      TPS.INSTANCE.set("countryCode", var1);
   }

   public final void setCountryName(String var1) {
      TPS var3 = TPS.INSTANCE;
      String var2 = var1;
      if (var1 == null) {
         var2 = "";
      }

      var3.set("user_location_countryname", var2);
   }

   public final void setCrashCourseJson(String var1) {
      Intrinsics.checkNotNullParameter(var1, "crashCourseJson");
      TPS.INSTANCE.set("crash_course_json", var1);
   }

   public final void setCurrPartInfo(String var1) {
      if (var1 != null) {
         TPS var2 = TPS.INSTANCE;
         StringBuilder var3 = new StringBuilder();
         var3.append(INSTANCE.getStudentId());
         var3.append("_currPartResInfo");
         var2.set(var3.toString(), var1);
      }

   }

   public final void setCurrPreloadType(String var1) {
      Intrinsics.checkNotNullParameter(var1, "resourceType");
      TPS var3 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append(this.getStudentId());
      var2.append("_preload_clear_dir");
      var3.set(var2.toString(), var1);
   }

   public final void setDeskTopReservedInformation(String var1) {
      Intrinsics.checkNotNullParameter(var1, "reservedInformation");
      TPS.INSTANCE.set(SPType.SP_TYPE_USER, "reservedInformation", var1);
   }

   public final void setDeviceId(String var1) {
      Intrinsics.checkNotNullParameter(var1, "imei");
      TPS.INSTANCE.set("deviceId", var1);
   }

   public final void setENGoldNum(TPSKV var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      TPS.INSTANCE.set("gold_num ", var2);
   }

   public final void setEnBookReadLog(TPSKV var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      Intrinsics.checkNotNullParameter(var2, "readLog");
      TPS var3 = TPS.INSTANCE;
      StringBuilder var4 = new StringBuilder();
      var4.append("EnBookReadLog_ ");
      var4.append(var1.getStudentId());
      var3.set(var4.toString(), var2);
   }

   public final void setEnIsCloseSkill(int var1) {
      TPS var3 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("is_close_skill ");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }

   public final void setEnIsNeedReviewSkill(int var1) {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var3 = new StringBuilder();
      var3.append("is_need_review_skill ");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public final void setEngInvalidTime(String var1) {
      TPS var3 = TPS.INSTANCE;
      String var2 = var1;
      if (var1 == null) {
         var2 = "";
      }

      var3.set("englishInvalidTime", var2);
   }

   public final void setEngStudentId(String var1) {
      TPS var3 = TPS.INSTANCE;
      SPType var4 = SPType.SP_TYPE_DEVICE;
      String var2 = var1;
      if (var1 == null) {
         var2 = "";
      }

      var3.set(var4, "tps_eng_studentId", var2);
   }

   public final void setEnglish102IsRenew(boolean var1) {
      TPS var3 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("english_102_is_renew");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }

   public final void setFFmpegVersion(String var1) {
      Intrinsics.checkNotNullParameter(var1, "version");
      TPS var2 = TPS.INSTANCE;
      StringBuilder var3 = new StringBuilder();
      var3.append("FFmpegVersion");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public final void setFaceStatus(int var1) {
      TPS.INSTANCE.set("face_status", var1);
   }

   public final void setFirstExchange() {
      TPS.INSTANCE.set("first_exchange", "first_exchange");
   }

   public final void setFirstExchangeBook(boolean var1) {
      TPS var3 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("first_exchange_book");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }

   public final void setFromExamWord(boolean var1) {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var3 = new StringBuilder();
      var3.append("isFromExamWord");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public final Unit setGameVersion(String var1, String var2) {
      Unit var5;
      if (var1 != null) {
         TPS var3 = TPS.INSTANCE;
         StringBuilder var4 = new StringBuilder();
         var4.append("newVersion");
         var4.append(INSTANCE.getStudentId());
         var4.append(var1);
         String var6 = var4.toString();
         var1 = var2;
         if (var2 == null) {
            var1 = "";
         }

         var3.set(var6, var1);
         var5 = Unit.INSTANCE;
      } else {
         var5 = null;
      }

      return var5;
   }

   public final void setGateWay(String var1) {
      Intrinsics.checkNotNullParameter(var1, "url");
      TPS.INSTANCE.set("gateway", var1);
   }

   public final void setGender(String var1) {
      TPS var3 = TPS.INSTANCE;
      String var2 = var1;
      if (var1 == null) {
         var2 = "";
      }

      var3.set("tps_gender", var2);
   }

   public final void setGoodScope(int var1) {
      TPS.INSTANCE.set("goodScore", var1);
   }

   public final void setGradeId(String var1) {
      Intrinsics.checkNotNullParameter(var1, "gradeId");
      TPS.INSTANCE.set("gradeId", var1);
   }

   public final void setH5Intercept(boolean var1) {
      TPS var3 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("H5InterceptThirdParty_");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }

   public final void setHasHomeGuide() {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var1 = new StringBuilder();
      var1.append("home_guide");
      var1.append(this.getStudentId());
      var2.set(var1.toString(), true);
   }

   public final void setIEnSprintSchool(boolean var1) {
      TPS.INSTANCE.set("isIEnSprintSchool", var1);
   }

   public final void setIReaderInfo(String var1) {
      TPS var3 = TPS.INSTANCE;
      String var2 = var1;
      if (var1 == null) {
         var2 = "";
      }

      var3.set("iReader_info", var2);
   }

   public final void setImei(String var1) {
      Intrinsics.checkNotNullParameter(var1, "imei");
      TPS.INSTANCE.set("appImei", var1);
   }

   public final void setIsBasic(int var1) {
      TPS.INSTANCE.set("is_basic", var1);
   }

   public final void setIsChild(Integer var1) {
      TPS var3 = TPS.INSTANCE;
      int var2;
      if (var1 != null) {
         var2 = var1;
      } else {
         var2 = -1;
      }

      var3.set("isChild", var2);
   }

   public final void setIsCrashCourse(int var1) {
      TPS.INSTANCE.set("is_crash_course", var1);
   }

   public final void setIsDialogShowing(boolean var1) {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var3 = new StringBuilder();
      var3.append("tps_isDialogShowing ");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public final void setIsEyeProtection(boolean var1) {
      TPS.INSTANCE.set("isEyeProtection", var1);
   }

   public final void setIsGameOpen(Integer var1) {
      TPS var3 = TPS.INSTANCE;
      int var2;
      if (var1 != null) {
         var2 = var1;
      } else {
         var2 = 0;
      }

      var3.set("isGameOpen", var2);
   }

   public final void setIsInsure(boolean var1) {
      TPS.INSTANCE.set("isInsure", var1);
   }

   public final void setIsMatchJumpDub(boolean var1) {
      TPS var3 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("isMatchJumpDub");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }

   public final void setIsMedEnterAudiovisual(boolean var1) {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var3 = new StringBuilder();
      var3.append("is_med_enter_audiovisual");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public final void setIsNewBook(int var1) {
      TPS var3 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("readBookIsNewBook_");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }

   public final void setIsOpenSensors(boolean var1) {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var3 = new StringBuilder();
      var3.append("isOpenSensors");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public final void setIsPlannerUser(boolean var1) {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var3 = new StringBuilder();
      var3.append("tps_isPlannerUser ");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public final void setIsTest(Boolean var1) {
      TPS var3 = TPS.INSTANCE;
      Object var2 = var1;
      if (var1 == null) {
         var2 = "";
      }

      var3.set("tps_isTest", var2);
   }

   public final void setIsToDub(boolean var1) {
      TPS var3 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("isToDub");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }

   public final void setJumpRecommendType(String var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      TPS.INSTANCE.set("jump_into_recommend_type", var1);
   }

   public final void setLanguage(String var1) {
      Intrinsics.checkNotNullParameter(var1, "language");
      TPS.INSTANCE.set("language_country", var1);
      ResourceUtils.INSTANCE.setChange(true);
   }

   public final void setLanguageType(boolean var1) {
      TPS.INSTANCE.set("isHasStudent", var1);
   }

   public final void setLastDayTime(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "key");
      Intrinsics.checkNotNullParameter(var2, "time");
      TPS var4 = TPS.INSTANCE;
      StringBuilder var3 = new StringBuilder();
      var3.append("lastDayTime");
      var3.append(var1);
      var4.set(var3.toString(), var2);
   }

   public final void setLatitude(String var1) {
      TPS var3 = TPS.INSTANCE;
      String var2 = var1;
      if (var1 == null) {
         var2 = "";
      }

      var3.set("user_location_latitude", var2);
   }

   public final void setLexiconData(String var1) {
      Intrinsics.checkNotNullParameter(var1, "data");
      TPS var2 = TPS.INSTANCE;
      StringBuilder var3 = new StringBuilder();
      var3.append("lexicon_data ");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public final void setLoginInfo(String var1) {
      TPS var3 = TPS.INSTANCE;
      String var2 = var1;
      if (var1 == null) {
         var2 = "";
      }

      var3.set("EM_LOGIN_INFO", var2);
   }

   public final void setLoginName(String var1) {
      TPS var3 = TPS.INSTANCE;
      String var2 = var1;
      if (var1 == null) {
         var2 = "";
      }

      var3.set("loginName", var2);
   }

   public final void setLongitude(String var1) {
      TPS var3 = TPS.INSTANCE;
      String var2 = var1;
      if (var1 == null) {
         var2 = "";
      }

      var3.set("user_location_longitude", var2);
   }

   public final void setMixBgVolume(float var1) {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var3 = new StringBuilder();
      var3.append("MixBgVolume");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public final void setMixFgVolume(float var1) {
      TPS var3 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("MixFgVolume");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }

   public final void setMobile(String var1) {
      TPS var3 = TPS.INSTANCE;
      String var2 = var1;
      if (var1 == null) {
         var2 = "";
      }

      var3.set("mobile", var2);
   }

   public final void setNeedBackToEnglish(boolean var1) {
      TPS.INSTANCE.set("isCanOpenReadWin", var1);
   }

   public final void setNeedReviewSkill(boolean var1) {
      TPS.INSTANCE.set("isNeedReviewSkill", var1);
   }

   public final void setNetDetectionUrl(String var1) {
      Intrinsics.checkNotNullParameter(var1, "url");
      TPS var2 = TPS.INSTANCE;
      StringBuilder var3 = new StringBuilder();
      var3.append(this.getStudentId());
      var3.append("_net_detection_url");
      var2.set(var3.toString(), var1);
   }

   @Deprecated(
      message = "为了兼容之前的方法暂时保留",
      replaceWith = @ReplaceWith(
   expression = "setGameVersion(moduleCode,newVersion)",
   imports = {}
)
   )
   public final void setNewVersion(String var1) {
      TPS var3 = TPS.INSTANCE;
      String var2 = var1;
      if (var1 == null) {
         var2 = "";
      }

      var3.set("newVersion", var2);
   }

   public final void setNextPartInfo(String var1) {
      if (var1 != null) {
         TPS var2 = TPS.INSTANCE;
         StringBuilder var3 = new StringBuilder();
         var3.append(INSTANCE.getStudentId());
         var3.append("_nextPartResInfo");
         var2.set(var3.toString(), var1);
      }

   }

   public final void setOpenPage(int var1) {
      TPS.INSTANCE.set("openPage", var1);
   }

   public final void setPadPay(int var1) {
      TPS.INSTANCE.set("tps_login_is_pad_pay", var1);
   }

   public final void setPadType(int var1) {
      TPS.INSTANCE.set("tps_padType", var1);
   }

   public final void setPassBookList(TPSKV var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      Intrinsics.checkNotNullParameter(var2, "passbookList");
      TPS var3 = TPS.INSTANCE;
      StringBuilder var4 = new StringBuilder();
      var4.append("passbookList ");
      var4.append(var1.getStudentId());
      var3.set(var4.toString(), var2);
   }

   public final void setPassword(String var1) {
      TPS var3 = TPS.INSTANCE;
      String var2 = var1;
      if (var1 == null) {
         var2 = "";
      }

      var3.set("tps_password", var2);
   }

   public final void setPmCloseSkill(boolean var1) {
      TPS.INSTANCE.set("isPmCloseSkill", var1);
   }

   public final void setPmNeedReviewSkill(boolean var1) {
      TPS.INSTANCE.set("isPmNeedReviewSkill", var1);
   }

   public final void setPortraitUrl(String var1) {
      TPS var3 = TPS.INSTANCE;
      String var2 = var1;
      if (var1 == null) {
         var2 = "";
      }

      var3.set("portraitUrl", var2);
   }

   public final void setPowerApp(String var1) {
      Intrinsics.checkNotNullParameter(var1, "app");
      TPS.INSTANCE.set("powerApp", var1);
   }

   public final void setPreloadIds(String var1) {
      Intrinsics.checkNotNullParameter(var1, "audioVisualEpisodeIds");
      TPS var2 = TPS.INSTANCE;
      StringBuilder var3 = new StringBuilder();
      var3.append(this.getStudentId());
      var3.append("_preload_ids");
      var2.set(var3.toString(), var1);
   }

   public final void setPreloadResAvailable(String var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "audioVisualEpisodeId");
      TPS var4 = TPS.INSTANCE;
      StringBuilder var3 = new StringBuilder();
      var3.append("_res_available_");
      var3.append(var1);
      var4.set(var3.toString(), var2);
   }

   public final void setPrimaryApp(int var1) {
      TPS.INSTANCE.set("primaryApp", var1);
   }

   public final void setProductType(String var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      TPS.INSTANCE.set("product_type", var1);
   }

   public final void setPullWordVersion(String var1) {
      Intrinsics.checkNotNullParameter(var1, "version");
      TPS var3 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("pull_word_version ");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }

   public final void setReadModel(String var1) {
      TPS var3 = TPS.INSTANCE;
      String var2 = var1;
      if (var1 == null) {
         var2 = "-1";
      }

      var3.set("readModelEng", var2);
   }

   public final void setRealGradeId(TPSKV var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      Intrinsics.checkNotNullParameter(var2, "realGradeId");
      TPS var3 = TPS.INSTANCE;
      StringBuilder var4 = new StringBuilder();
      var4.append("realGradeId ");
      var4.append(var1.getStudentId());
      var3.set(var4.toString(), var2);
   }

   public final void setRecommendJumpToModule(String var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      TPS.INSTANCE.set("recommend_jump_into_type", var1);
   }

   public final void setRegisterSource(Integer var1) {
      TPS var3 = TPS.INSTANCE;
      int var2;
      if (var1 != null) {
         var2 = var1;
      } else {
         var2 = 1;
      }

      var3.set("registerSource ", var2);
   }

   public final void setReleaseChannel(String var1) {
      TPS var3 = TPS.INSTANCE;
      String var2 = var1;
      if (var1 == null) {
         var2 = "";
      }

      var3.set("release_channel", var2);
   }

   public final void setSchoolId(String var1) {
      TPS var3 = TPS.INSTANCE;
      String var2 = var1;
      if (var1 == null) {
         var2 = "";
      }

      var3.set("tps_school", var2);
   }

   public final void setSendPaymentId(String var1) {
      TPS var3 = TPS.INSTANCE;
      String var2 = var1;
      if (var1 == null) {
         var2 = "noSendPaymentId";
      }

      var3.set("sendPaymentId", var2);
   }

   public final void setShowChangeLevelContent(String var1) {
      Intrinsics.checkNotNullParameter(var1, "content");
      TPS.INSTANCE.set("show_change_level_content", var1);
   }

   public final void setShowHomeChange(boolean var1) {
      TPS var3 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("homechange_");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }

   public final void setShowMedSkipGuide(boolean var1) {
      TPS var3 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("show_med_skip_guide");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }

   public final void setSprintVersionType(int var1) {
      TPS.INSTANCE.set("tps_versionSprintType", var1);
   }

   public final void setStopGuide(boolean var1) {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var3 = new StringBuilder();
      var3.append("tps_stop_guide");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public final void setStudentBookId(String var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      TPS var3 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("englishBookId_");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }

   public final Unit setStudentId(String var1) {
      boolean var2 = AppManagerKt.isIEnglish();
      Object var4 = null;
      String var3 = "";
      TPS var5;
      Unit var6;
      if (!var2 && !AppManagerKt.isInternationChannel()) {
         if (AppManagerKt.isIChinese()) {
            var5 = TPS.INSTANCE;
            if (var1 != null) {
               var3 = var1;
            }

            var5.set("tps_studentId", var3);
            var6 = (Unit)var4;
            if (var1 != null) {
               INSTANCE.setEngStudentId(var1);
               var6 = Unit.INSTANCE;
            }
         } else {
            var5 = TPS.INSTANCE;
            if (var1 != null) {
               var3 = var1;
            }

            var5.set("tps_studentId", var3);
            var6 = (Unit)var4;
            if (var1 != null) {
               INSTANCE.setEngStudentId(var1);
               var6 = Unit.INSTANCE;
            }
         }
      } else {
         var5 = TPS.INSTANCE;
         if (var1 != null) {
            var3 = var1;
         }

         var5.set("tps_studentId", var3);
         var6 = (Unit)var4;
         if (var1 != null) {
            INSTANCE.setEngStudentId(var1);
            var6 = Unit.INSTANCE;
         }
      }

      return var6;
   }

   public final void setStudentName(String var1) {
      TPS var3 = TPS.INSTANCE;
      String var2 = var1;
      if (var1 == null) {
         var2 = "";
      }

      var3.set("studentName", var2);
   }

   public final void setStudentTaskBookId(String var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      TPS var2 = TPS.INSTANCE;
      StringBuilder var3 = new StringBuilder();
      var3.append("studentTaskBookId_");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public final void setStudentType(String var1) {
      TPS var3 = TPS.INSTANCE;
      String var2 = var1;
      if (var1 == null) {
         var2 = "";
      }

      var3.set("tps_student_type", var2);
   }

   public final void setStudySection(Integer var1) {
      TPS var3 = TPS.INSTANCE;
      Object var2 = var1;
      if (var1 == null) {
         var2 = "";
      }

      var3.set("studySection", var2);
   }

   public final void setSystemLangSet(boolean var1) {
      TPS.INSTANCE.set("system_lang_set", var1);
   }

   public final void setSystemLoginName(String var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      TPS.INSTANCE.set("systemLoginName", var1);
   }

   public final void setSystemRecycleType(String var1) {
      Intrinsics.checkNotNullParameter(var1, "systemRecycleType");
      TPS.INSTANCE.set("system_recycle_type", var1);
   }

   public final void setTaskBookType(int var1) {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var3 = new StringBuilder();
      var3.append("readBookTaskBookType_");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public final void setTaskGuide(boolean var1) {
      TPS var3 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("task_guide");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }

   public final void setTestNetworkSwitch(boolean var1) {
      TPS var3 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("testNetworkSwitch_");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }

   public final void setTimeZone(String var1) {
      Intrinsics.checkNotNullParameter(var1, "timeZone");
      TPS.INSTANCE.set("timeZoneId", var1);
   }

   public final void setToLanguageSetType(int var1) {
      TPS.INSTANCE.set("languageSetType", var1);
      ResourceUtils.INSTANCE.setChange(true);
   }

   public final void setToken(String var1) {
      TPS var3 = TPS.INSTANCE;
      String var2 = var1;
      if (var1 == null) {
         var2 = "";
      }

      var3.set("tps_token", var2);
   }

   public final void setTopLevel(String var1) {
      Intrinsics.checkNotNullParameter(var1, "level");
      TPS.INSTANCE.set("topLevel", var1);
   }

   public final void setUpdateVersion(String var1) {
      TPS var3 = TPS.INSTANCE;
      String var2 = var1;
      if (var1 == null) {
         var2 = "";
      }

      var3.set("appVersion", var2);
   }

   public final void setUsePreloadRes(boolean var1) {
      TPS var2 = TPS.INSTANCE;
      StringBuilder var3 = new StringBuilder();
      var3.append("use_preload_res_");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public final void setUserChoiceLanguage(String var1) {
      TPS var3 = TPS.INSTANCE;
      String var2 = var1;
      if (var1 == null) {
         var2 = "";
      }

      var3.set("userChoiceLanguage ", var2);
   }

   public final void setUserIdEng(String var1) {
      TPS var3 = TPS.INSTANCE;
      String var2 = var1;
      if (var1 == null) {
         var2 = "";
      }

      var3.set("tps_userId_eng", var2);
   }

   public final void setUserRole(String var1) {
      Intrinsics.checkNotNullParameter(var1, "role");
      TPS var2 = TPS.INSTANCE;
      StringBuilder var3 = new StringBuilder();
      var3.append("user_role");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public final Unit setUserSetLanguage(String var1, int var2) {
      Unit var3;
      if (var1 != null) {
         TPS.INSTANCE.set(var1, var2);
         ResourceUtils.INSTANCE.setChange(true);
         var3 = Unit.INSTANCE;
      } else {
         var3 = null;
      }

      return var3;
   }

   public final void setVersionType(int var1) {
      TPS var3 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("tps_versionType");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }

   public final void setVideoDuration(long var1) {
      TPS.INSTANCE.set("video_duration", var1);
   }

   public final void setVideoId(String var1) {
      Intrinsics.checkNotNullParameter(var1, "videoId");
      TPS.INSTANCE.set("tps_video_id", var1);
   }

   public final void setWordModule(String var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      TPS var2 = TPS.INSTANCE;
      StringBuilder var3 = new StringBuilder();
      var3.append("word_module ");
      var3.append(this.getStudentId());
      var2.set(var3.toString(), var1);
   }

   public final void setWordStage(String var1) {
      Intrinsics.checkNotNullParameter(var1, "stage");
      TPS var3 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("word_stage ");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }

   public final void setXSEngineLogStatus(boolean var1) {
      TPS var3 = TPS.INSTANCE;
      StringBuilder var2 = new StringBuilder();
      var2.append("xsengine_log_status_");
      var2.append(this.getStudentId());
      var3.set(var2.toString(), var1);
   }
}
