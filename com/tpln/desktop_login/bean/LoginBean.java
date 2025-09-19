package com.tpln.desktop_login.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.readapp.bean.LoginSeaSwitchModel;
import com.tope.db.tables.ApplicationEntity..ExternalSyntheticBackport0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000}\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0003\b\u009b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u008d\u00032\u00020\u0001:\u0002\u008d\u0003B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004Bã\u0007\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0015\u001a\u00020\t\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0006\u0012\b\u0010!\u001a\u0004\u0018\u00010\"\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010$\u001a\u00020\t\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010)\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010*\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010+\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010,\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010-\u001a\u00020\t\u0012\b\b\u0002\u0010.\u001a\u00020\t\u0012\b\b\u0002\u0010/\u001a\u00020\t\u0012\b\u00100\u001a\u0004\u0018\u00010\u0006\u0012\b\u00101\u001a\u0004\u0018\u00010\u0006\u0012\b\u00102\u001a\u0004\u0018\u00010\u0006\u0012\b\u00103\u001a\u0004\u0018\u00010\u0006\u0012\b\u00104\u001a\u0004\u0018\u00010\u0006\u0012\b\u00105\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u00106\u001a\u00020\t\u0012\b\u00107\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u00108\u001a\u00020\t\u0012\b\b\u0002\u00109\u001a\u00020\t\u0012\b\u0010:\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010;\u001a\u00020\t\u0012\b\b\u0002\u0010<\u001a\u00020\t\u0012\b\u0010=\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010>\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010?\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010@\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010A\u001a\u00020\t\u0012\b\u0010B\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010C\u001a\u00020\t\u0012\b\b\u0002\u0010D\u001a\u00020\t\u0012\b\b\u0002\u0010E\u001a\u00020\t\u0012\b\b\u0002\u0010F\u001a\u00020\t\u0012\b\b\u0002\u0010G\u001a\u00020\t\u0012\b\b\u0002\u0010H\u001a\u00020\t\u0012\b\b\u0002\u0010I\u001a\u00020\t\u0012\b\u0010J\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010K\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010L\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010M\u001a\u00020\t\u0012\b\u0010N\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010O\u001a\u00020\f\u0012\b\b\u0002\u0010P\u001a\u00020\t\u0012\b\u0010Q\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010R\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010S\u001a\u00020T\u0012\b\b\u0002\u0010U\u001a\u00020\t\u0012\u0010\b\u0002\u0010V\u001a\n\u0012\u0004\u0012\u00020X\u0018\u00010W\u0012\b\b\u0002\u0010Y\u001a\u00020\t\u0012\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010[\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010\u0006\u0012\u0012\b\u0002\u0010]\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010^\u0018\u00010W\u0012\u0012\b\u0002\u0010_\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010`\u0018\u00010W\u0012\b\b\u0002\u0010a\u001a\u00020\t\u0012\b\b\u0002\u0010b\u001a\u00020\t\u0012\u0010\b\u0002\u0010c\u001a\n\u0012\u0004\u0012\u00020d\u0018\u00010W\u0012\n\b\u0002\u0010e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010g\u001a\u0004\u0018\u00010\u0006\u0012\u001c\b\u0002\u0010h\u001a\u0016\u0012\u0004\u0012\u00020j\u0018\u00010ij\n\u0012\u0004\u0012\u00020j\u0018\u0001`k\u0012\n\b\u0002\u0010l\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010m\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010nJ\f\u0010¦\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010§\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010¨\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010©\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010ª\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\n\u0010«\u0002\u001a\u00020\tHÆ\u0003J\f\u0010¬\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010\u00ad\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010®\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010¯\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010°\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010±\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010²\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010³\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010´\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010µ\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010¶\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010·\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010¸\u0002\u001a\u0004\u0018\u00010\"HÆ\u0003J\f\u0010¹\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\n\u0010º\u0002\u001a\u00020\tHÆ\u0003J\f\u0010»\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\n\u0010¼\u0002\u001a\u00020\tHÆ\u0003J\f\u0010½\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010¾\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010¿\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010À\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010Á\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010Â\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010Ã\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\n\u0010Ä\u0002\u001a\u00020\tHÆ\u0003J\n\u0010Å\u0002\u001a\u00020\tHÆ\u0003J\n\u0010Æ\u0002\u001a\u00020\tHÆ\u0003J\f\u0010Ç\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010È\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010É\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010Ê\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010Ë\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010Ì\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010Í\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\n\u0010Î\u0002\u001a\u00020\tHÆ\u0003J\f\u0010Ï\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\n\u0010Ð\u0002\u001a\u00020\tHÆ\u0003J\n\u0010Ñ\u0002\u001a\u00020\tHÆ\u0003J\n\u0010Ò\u0002\u001a\u00020\fHÆ\u0003J\f\u0010Ó\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\n\u0010Ô\u0002\u001a\u00020\tHÆ\u0003J\n\u0010Õ\u0002\u001a\u00020\tHÆ\u0003J\f\u0010Ö\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010×\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010Ø\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010Ù\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\n\u0010Ú\u0002\u001a\u00020\tHÆ\u0003J\f\u0010Û\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\n\u0010Ü\u0002\u001a\u00020\tHÆ\u0003J\n\u0010Ý\u0002\u001a\u00020\fHÆ\u0003J\n\u0010Þ\u0002\u001a\u00020\tHÆ\u0003J\n\u0010ß\u0002\u001a\u00020\tHÆ\u0003J\n\u0010à\u0002\u001a\u00020\tHÆ\u0003J\n\u0010á\u0002\u001a\u00020\tHÆ\u0003J\n\u0010â\u0002\u001a\u00020\tHÆ\u0003J\n\u0010ã\u0002\u001a\u00020\tHÆ\u0003J\f\u0010ä\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010å\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010æ\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\n\u0010ç\u0002\u001a\u00020\tHÆ\u0003J\n\u0010è\u0002\u001a\u00020\tHÆ\u0003J\f\u0010é\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\n\u0010ê\u0002\u001a\u00020\fHÆ\u0003J\n\u0010ë\u0002\u001a\u00020\tHÆ\u0003J\f\u0010ì\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010í\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\n\u0010î\u0002\u001a\u00020THÆ\u0003J\n\u0010ï\u0002\u001a\u00020\tHÆ\u0003J\u0012\u0010ð\u0002\u001a\n\u0012\u0004\u0012\u00020X\u0018\u00010WHÆ\u0003J\n\u0010ñ\u0002\u001a\u00020\tHÆ\u0003J\f\u0010ò\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\n\u0010ó\u0002\u001a\u00020\tHÆ\u0003J\f\u0010ô\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010õ\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0014\u0010ö\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010^\u0018\u00010WHÆ\u0003J\u0014\u0010÷\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010`\u0018\u00010WHÆ\u0003J\n\u0010ø\u0002\u001a\u00020\tHÆ\u0003J\n\u0010ù\u0002\u001a\u00020\tHÆ\u0003J\u0012\u0010ú\u0002\u001a\n\u0012\u0004\u0012\u00020d\u0018\u00010WHÆ\u0003J\f\u0010û\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010ü\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\f\u0010ý\u0002\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\n\u0010þ\u0002\u001a\u00020\tHÆ\u0003J\u001e\u0010ÿ\u0002\u001a\u0016\u0012\u0004\u0012\u00020j\u0018\u00010ij\n\u0012\u0004\u0012\u00020j\u0018\u0001`kHÆ\u0003J\u0012\u0010\u0080\u0003\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0003\u0010Ã\u0001J\u0012\u0010\u0081\u0003\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0003\u0010Ã\u0001JÎ\b\u0010\u0082\u0003\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0015\u001a\u00020\t2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010$\u001a\u00020\t2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010-\u001a\u00020\t2\b\b\u0002\u0010.\u001a\u00020\t2\b\b\u0002\u0010/\u001a\u00020\t2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u00106\u001a\u00020\t2\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u00108\u001a\u00020\t2\b\b\u0002\u00109\u001a\u00020\t2\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010;\u001a\u00020\t2\b\b\u0002\u0010<\u001a\u00020\t2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010A\u001a\u00020\t2\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010C\u001a\u00020\t2\b\b\u0002\u0010D\u001a\u00020\t2\b\b\u0002\u0010E\u001a\u00020\t2\b\b\u0002\u0010F\u001a\u00020\t2\b\b\u0002\u0010G\u001a\u00020\t2\b\b\u0002\u0010H\u001a\u00020\t2\b\b\u0002\u0010I\u001a\u00020\t2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010K\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010L\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010M\u001a\u00020\t2\n\b\u0002\u0010N\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010O\u001a\u00020\f2\b\b\u0002\u0010P\u001a\u00020\t2\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010R\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010S\u001a\u00020T2\b\b\u0002\u0010U\u001a\u00020\t2\u0010\b\u0002\u0010V\u001a\n\u0012\u0004\u0012\u00020X\u0018\u00010W2\b\b\u0002\u0010Y\u001a\u00020\t2\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010[\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010\u00062\u0012\b\u0002\u0010]\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010^\u0018\u00010W2\u0012\b\u0002\u0010_\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010`\u0018\u00010W2\b\b\u0002\u0010a\u001a\u00020\t2\b\b\u0002\u0010b\u001a\u00020\t2\u0010\b\u0002\u0010c\u001a\n\u0012\u0004\u0012\u00020d\u0018\u00010W2\n\b\u0002\u0010e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010g\u001a\u0004\u0018\u00010\u00062\u001c\b\u0002\u0010h\u001a\u0016\u0012\u0004\u0012\u00020j\u0018\u00010ij\n\u0012\u0004\u0012\u00020j\u0018\u0001`k2\n\b\u0002\u0010l\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010m\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0003\u0010\u0083\u0003J\t\u0010\u0084\u0003\u001a\u00020\tH\u0016J\u0016\u0010\u0085\u0003\u001a\u00020T2\n\u0010\u0086\u0003\u001a\u0005\u0018\u00010\u0087\u0003HÖ\u0003J\n\u0010\u0088\u0003\u001a\u00020\tHÖ\u0001J\n\u0010\u0089\u0003\u001a\u00020\u0006HÖ\u0001J\u001b\u0010\u008a\u0003\u001a\u00030\u008b\u00032\u0006\u0010\u0002\u001a\u00020\u00032\u0007\u0010\u008c\u0003\u001a\u00020\tH\u0016R\u001a\u0010/\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\u001a\u0010.\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bs\u0010p\"\u0004\bt\u0010rR\u001c\u00103\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\u001a\u0010H\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\by\u0010p\"\u0004\bz\u0010rR\u001a\u0010G\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b{\u0010p\"\u0004\b|\u0010rR#\u0010V\u001a\n\u0012\u0004\u0012\u00020X\u0018\u00010WX\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R\u001e\u0010,\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0081\u0001\u0010v\"\u0005\b\u0082\u0001\u0010xR\u001e\u0010f\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0083\u0001\u0010v\"\u0005\b\u0084\u0001\u0010xR\u001e\u0010\u001e\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0085\u0001\u0010v\"\u0005\b\u0086\u0001\u0010xR'\u0010_\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010`\u0018\u00010WX\u0086\u000e¢\u0006\u0011\n\u0000\u001a\u0005\b\u0087\u0001\u0010~\"\u0006\b\u0088\u0001\u0010\u0080\u0001R\u001e\u0010'\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0089\u0001\u0010v\"\u0005\b\u008a\u0001\u0010xR\u001e\u0010R\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008b\u0001\u0010v\"\u0005\b\u008c\u0001\u0010xR\u001c\u0010\u000f\u001a\u00020\tX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008d\u0001\u0010p\"\u0005\b\u008e\u0001\u0010rR\u001e\u0010(\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008f\u0001\u0010v\"\u0005\b\u0090\u0001\u0010xR\u001e\u00104\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0091\u0001\u0010v\"\u0005\b\u0092\u0001\u0010xR\u001e\u0010[\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0093\u0001\u0010v\"\u0005\b\u0094\u0001\u0010xR\u001c\u0010\u0010\u001a\u00020\tX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0095\u0001\u0010p\"\u0005\b\u0096\u0001\u0010rR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0097\u0001\u0010v\"\u0005\b\u0098\u0001\u0010xR\u001e\u0010O\u001a\u00020\fX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001e\u0010+\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009d\u0001\u0010v\"\u0005\b\u009e\u0001\u0010xR\u001e\u0010&\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009f\u0001\u0010v\"\u0005\b \u0001\u0010xR\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¡\u0001\u0010v\"\u0005\b¢\u0001\u0010xR\u001c\u0010U\u001a\u00020\tX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b£\u0001\u0010p\"\u0005\b¤\u0001\u0010rR\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¥\u0001\u0010v\"\u0005\b¦\u0001\u0010xR\u001e\u0010e\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b§\u0001\u0010v\"\u0005\b¨\u0001\u0010xR\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b©\u0001\u0010v\"\u0005\bª\u0001\u0010xR\u001e\u0010 \u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b«\u0001\u0010v\"\u0005\b¬\u0001\u0010xR\u001e\u0010*\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u00ad\u0001\u0010v\"\u0005\b®\u0001\u0010xR\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¯\u0001\u0010v\"\u0005\b°\u0001\u0010xR\u001e\u0010>\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b±\u0001\u0010v\"\u0005\b²\u0001\u0010xR\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b³\u0001\u0010v\"\u0005\b´\u0001\u0010xR\u001e\u00100\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bµ\u0001\u0010v\"\u0005\b¶\u0001\u0010xR\u001b\u0010\u0015\u001a\u00020\tX\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b\u0015\u0010p\"\u0005\b·\u0001\u0010rR\u001b\u0010D\u001a\u00020\tX\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\bD\u0010p\"\u0005\b¸\u0001\u0010rR\u001b\u0010I\u001a\u00020\tX\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\bI\u0010p\"\u0005\b¹\u0001\u0010rR\u001b\u0010Y\u001a\u00020\tX\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\bY\u0010p\"\u0005\bº\u0001\u0010rR\u001b\u0010C\u001a\u00020\tX\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\bC\u0010p\"\u0005\b»\u0001\u0010rR\u001b\u0010M\u001a\u00020\tX\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\bM\u0010p\"\u0005\b¼\u0001\u0010rR\u001d\u0010S\u001a\u00020TX\u0086\u000e¢\u0006\u0011\n\u0000\u001a\u0005\bS\u0010½\u0001\"\u0006\b¾\u0001\u0010¿\u0001R\u001b\u0010-\u001a\u00020\tX\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b-\u0010p\"\u0005\bÀ\u0001\u0010rR\u001b\u0010F\u001a\u00020\tX\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\bF\u0010p\"\u0005\bÁ\u0001\u0010rR\u001d\u0010N\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\bN\u0010v\"\u0005\bÂ\u0001\u0010xR\"\u0010l\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0014\n\u0003\u0010Æ\u0001\u001a\u0005\bl\u0010Ã\u0001\"\u0006\bÄ\u0001\u0010Å\u0001R\u001b\u00108\u001a\u00020\tX\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b8\u0010p\"\u0005\bÇ\u0001\u0010rR\u001b\u0010;\u001a\u00020\tX\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b;\u0010p\"\u0005\bÈ\u0001\u0010rR\u0011\u0010b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bb\u0010pR\u0011\u0010a\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\ba\u0010pR\u001b\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b\b\u0010p\"\u0005\bÉ\u0001\u0010rR\u001e\u0010\u001b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÊ\u0001\u0010v\"\u0005\bË\u0001\u0010xR\u001c\u0010E\u001a\u00020\tX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÌ\u0001\u0010p\"\u0005\bÍ\u0001\u0010rR\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÎ\u0001\u0010v\"\u0005\bÏ\u0001\u0010xR\u001e\u0010#\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÐ\u0001\u0010v\"\u0005\bÑ\u0001\u0010xR\u001e\u0010L\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÒ\u0001\u0010v\"\u0005\bÓ\u0001\u0010xR\u001e\u0010\r\u001a\u00020\fX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÔ\u0001\u0010\u009a\u0001\"\u0006\bÕ\u0001\u0010\u009c\u0001R\u001e\u00105\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÖ\u0001\u0010v\"\u0005\b×\u0001\u0010xR\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bØ\u0001\u0010v\"\u0005\bÙ\u0001\u0010xR\u001c\u00106\u001a\u00020\tX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÚ\u0001\u0010p\"\u0005\bÛ\u0001\u0010rR\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÜ\u0001\u0010v\"\u0005\bÝ\u0001\u0010xR\u001e\u0010:\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÞ\u0001\u0010v\"\u0005\bß\u0001\u0010xR\u001e\u0010Q\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bà\u0001\u0010v\"\u0005\bá\u0001\u0010xR\u001c\u0010P\u001a\u00020\tX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bâ\u0001\u0010p\"\u0005\bã\u0001\u0010rR'\u0010]\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010^\u0018\u00010WX\u0086\u000e¢\u0006\u0011\n\u0000\u001a\u0005\bä\u0001\u0010~\"\u0006\bå\u0001\u0010\u0080\u0001R\u001c\u0010\u000e\u001a\u00020\tX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bæ\u0001\u0010p\"\u0005\bç\u0001\u0010rR\u001e\u0010%\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bè\u0001\u0010v\"\u0005\bé\u0001\u0010xR\u001e\u0010?\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bê\u0001\u0010v\"\u0005\bë\u0001\u0010xR\u001e\u0010@\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bì\u0001\u0010v\"\u0005\bí\u0001\u0010xR\u001e\u0010B\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bî\u0001\u0010v\"\u0005\bï\u0001\u0010xR\u001e\u0010)\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bð\u0001\u0010v\"\u0005\bñ\u0001\u0010xR2\u0010h\u001a\u0016\u0012\u0004\u0012\u00020j\u0018\u00010ij\n\u0012\u0004\u0012\u00020j\u0018\u0001`kX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bò\u0001\u0010ó\u0001\"\u0006\bô\u0001\u0010õ\u0001R#\u0010m\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0015\n\u0003\u0010Æ\u0001\u001a\u0006\bö\u0001\u0010Ã\u0001\"\u0006\b÷\u0001\u0010Å\u0001R\u001e\u0010K\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bø\u0001\u0010v\"\u0005\bù\u0001\u0010xR\u001e\u0010\n\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bú\u0001\u0010v\"\u0005\bû\u0001\u0010xR%\u0010c\u001a\n\u0012\u0004\u0012\u00020d\u0018\u00010WX\u0086\u000e¢\u0006\u0011\n\u0000\u001a\u0005\bü\u0001\u0010~\"\u0006\bý\u0001\u0010\u0080\u0001R\u001e\u0010=\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bþ\u0001\u0010v\"\u0005\bÿ\u0001\u0010xR\u001c\u0010<\u001a\u00020\tX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0080\u0002\u0010p\"\u0005\b\u0081\u0002\u0010rR\u001e\u0010\\\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0082\u0002\u0010v\"\u0005\b\u0083\u0002\u0010xR\u001c\u0010A\u001a\u00020\tX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0084\u0002\u0010p\"\u0005\b\u0085\u0002\u0010rR\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0086\u0002\u0010v\"\u0005\b\u0087\u0002\u0010xR\u001e\u0010J\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0088\u0002\u0010v\"\u0005\b\u0089\u0002\u0010xR\u001e\u00107\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008a\u0002\u0010v\"\u0005\b\u008b\u0002\u0010xR\u001e\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u008c\u0002\u0010\u009a\u0001\"\u0006\b\u008d\u0002\u0010\u009c\u0001R\u001e\u00102\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008e\u0002\u0010v\"\u0005\b\u008f\u0002\u0010xR\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0090\u0002\u0010v\"\u0005\b\u0091\u0002\u0010xR\u001e\u0010\u0018\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0092\u0002\u0010v\"\u0005\b\u0093\u0002\u0010xR\u001c\u0010$\u001a\u00020\tX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0094\u0002\u0010p\"\u0005\b\u0095\u0002\u0010rR\u001c\u00109\u001a\u00020\tX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0096\u0002\u0010p\"\u0005\b\u0097\u0002\u0010rR\u001e\u00101\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0098\u0002\u0010v\"\u0005\b\u0099\u0002\u0010xR\u001e\u0010Z\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009a\u0002\u0010v\"\u0005\b\u009b\u0002\u0010xR \u0010!\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u009c\u0002\u0010\u009d\u0002\"\u0006\b\u009e\u0002\u0010\u009f\u0002R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b \u0002\u0010v\"\u0005\b¡\u0002\u0010xR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¢\u0002\u0010v\"\u0005\b£\u0002\u0010xR\u001e\u0010g\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¤\u0002\u0010v\"\u0005\b¥\u0002\u0010x¨\u0006\u008e\u0003"},
   d2 = {"Lcom/tpln/desktop_login/bean/LoginBean;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "createTime", "", "updateTime", "isValid", "", "remarks", "studentId", "", "newChineseStudentId", "provinceId", "cityId", "countyId", "townshipId", "schoolId", "gradeId", "eclassId", "is4G", "paymentModeId", "equipmentModelId", "studentNumber", "englishInvalidTime", "loginPwd", "lastRepair", "studentName", "headerPic", "birthday", "phoneNumber", "gender", "tokenVo", "Lcom/tpln/desktop_login/bean/TokenInfoBean;", "mail", "studentType", "questionId", "deviceNumber", "capacity", "className", "region", "genderName", "deviceName", "appVersion", "isLogined", "IS_LOGINED_YES", "IS_LOGINED_NO", "invalidTime", "systemLoginName", "studentLoginName", "InternetProtocol", "companyProtocol", "payProtocol", "paymentType", "sendPriceId", "isSend", "studySection", "portraitUrl", "isSendPayment", "repairStatus", "repairContent", "gradeInitTime", "realGradeId", "realGradeName", "reviewFlag", "realSchoolName", "isCloseHttpDns", "isAllowSecurityQuestionLogin", "loginAnswerStatus", "isPadPay", "PAD_PAY_YES", "PAD_PAY_NO", "isChild", "sendPaymentId", "releaseChannel", "mobile", "isExcitation", "isRefuseStranger", "currentTime", "primary", "power", "chineseInvalidTime", "isInsure", "", "engine", "agreementInfoList", "", "Lcom/tpln/desktop_login/bean/AgreementInfoList;", "isChooseBasic", "timeZoneId", "countryCode", "reservedInformation", "productPowerVOS", "Lcom/tpln/desktop_login/bean/ProductPowerVOSBean;", "blackFunctionSwitchStatus", "Lcom/readapp/bean/LoginSeaSwitchModel;", "isShowPlan", "isShowHabitAlarm", "renewalPopUpInfo", "Lcom/tpln/desktop_login/bean/RenewalPopUpInfoBean;", "englishParentQrCodeUrl", "audioVisualVersion", "userChoiceLanguage", "regionalVersionList", "Ljava/util/ArrayList;", "Lcom/tpln/desktop_login/bean/RegionalVersionBean;", "Lkotlin/collections/ArrayList;", "isSelectedVersion", "registerSource", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;JJIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tpln/desktop_login/bean/TokenInfoBean;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IILjava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IIIIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;JILjava/lang/String;Ljava/lang/String;ZILjava/util/List;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;IILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getIS_LOGINED_NO", "()I", "setIS_LOGINED_NO", "(I)V", "getIS_LOGINED_YES", "setIS_LOGINED_YES", "getInternetProtocol", "()Ljava/lang/String;", "setInternetProtocol", "(Ljava/lang/String;)V", "getPAD_PAY_NO", "setPAD_PAY_NO", "getPAD_PAY_YES", "setPAD_PAY_YES", "getAgreementInfoList", "()Ljava/util/List;", "setAgreementInfoList", "(Ljava/util/List;)V", "getAppVersion", "setAppVersion", "getAudioVisualVersion", "setAudioVisualVersion", "getBirthday", "setBirthday", "getBlackFunctionSwitchStatus", "setBlackFunctionSwitchStatus", "getCapacity", "setCapacity", "getChineseInvalidTime", "setChineseInvalidTime", "getCityId", "setCityId", "getClassName", "setClassName", "getCompanyProtocol", "setCompanyProtocol", "getCountryCode", "setCountryCode", "getCountyId", "setCountyId", "getCreateTime", "setCreateTime", "getCurrentTime", "()J", "setCurrentTime", "(J)V", "getDeviceName", "setDeviceName", "getDeviceNumber", "setDeviceNumber", "getEclassId", "setEclassId", "getEngine", "setEngine", "getEnglishInvalidTime", "setEnglishInvalidTime", "getEnglishParentQrCodeUrl", "setEnglishParentQrCodeUrl", "getEquipmentModelId", "setEquipmentModelId", "getGender", "setGender", "getGenderName", "setGenderName", "getGradeId", "setGradeId", "getGradeInitTime", "setGradeInitTime", "getHeaderPic", "setHeaderPic", "getInvalidTime", "setInvalidTime", "set4G", "setAllowSecurityQuestionLogin", "setChild", "setChooseBasic", "setCloseHttpDns", "setExcitation", "()Z", "setInsure", "(Z)V", "setLogined", "setPadPay", "setRefuseStranger", "()Ljava/lang/Integer;", "setSelectedVersion", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "setSend", "setSendPayment", "setValid", "getLastRepair", "setLastRepair", "getLoginAnswerStatus", "setLoginAnswerStatus", "getLoginPwd", "setLoginPwd", "getMail", "setMail", "getMobile", "setMobile", "getNewChineseStudentId", "setNewChineseStudentId", "getPayProtocol", "setPayProtocol", "getPaymentModeId", "setPaymentModeId", "getPaymentType", "setPaymentType", "getPhoneNumber", "setPhoneNumber", "getPortraitUrl", "setPortraitUrl", "getPower", "setPower", "getPrimary", "setPrimary", "getProductPowerVOS", "setProductPowerVOS", "getProvinceId", "setProvinceId", "getQuestionId", "setQuestionId", "getRealGradeId", "setRealGradeId", "getRealGradeName", "setRealGradeName", "getRealSchoolName", "setRealSchoolName", "getRegion", "setRegion", "getRegionalVersionList", "()Ljava/util/ArrayList;", "setRegionalVersionList", "(Ljava/util/ArrayList;)V", "getRegisterSource", "setRegisterSource", "getReleaseChannel", "setReleaseChannel", "getRemarks", "setRemarks", "getRenewalPopUpInfo", "setRenewalPopUpInfo", "getRepairContent", "setRepairContent", "getRepairStatus", "setRepairStatus", "getReservedInformation", "setReservedInformation", "getReviewFlag", "setReviewFlag", "getSchoolId", "setSchoolId", "getSendPaymentId", "setSendPaymentId", "getSendPriceId", "setSendPriceId", "getStudentId", "setStudentId", "getStudentLoginName", "setStudentLoginName", "getStudentName", "setStudentName", "getStudentNumber", "setStudentNumber", "getStudentType", "setStudentType", "getStudySection", "setStudySection", "getSystemLoginName", "setSystemLoginName", "getTimeZoneId", "setTimeZoneId", "getTokenVo", "()Lcom/tpln/desktop_login/bean/TokenInfoBean;", "setTokenVo", "(Lcom/tpln/desktop_login/bean/TokenInfoBean;)V", "getTownshipId", "setTownshipId", "getUpdateTime", "setUpdateTime", "getUserChoiceLanguage", "setUserChoiceLanguage", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component4", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "component47", "component48", "component49", "component5", "component50", "component51", "component52", "component53", "component54", "component55", "component56", "component57", "component58", "component59", "component6", "component60", "component61", "component62", "component63", "component64", "component65", "component66", "component67", "component68", "component69", "component7", "component70", "component71", "component72", "component73", "component74", "component75", "component76", "component77", "component78", "component79", "component8", "component80", "component81", "component82", "component83", "component84", "component85", "component86", "component87", "component88", "component89", "component9", "component90", "component91", "component92", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;JJIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tpln/desktop_login/bean/TokenInfoBean;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IILjava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IIIIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;JILjava/lang/String;Ljava/lang/String;ZILjava/util/List;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;IILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tpln/desktop_login/bean/LoginBean;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "flags", "CREATOR", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class LoginBean implements Parcelable {
   public static final CREATOR CREATOR = new CREATOR((DefaultConstructorMarker)null);
   private int IS_LOGINED_NO;
   private int IS_LOGINED_YES;
   private String InternetProtocol;
   private int PAD_PAY_NO;
   private int PAD_PAY_YES;
   private List<AgreementInfoList> agreementInfoList;
   private String appVersion;
   private String audioVisualVersion;
   private String birthday;
   private List<LoginSeaSwitchModel> blackFunctionSwitchStatus;
   private String capacity;
   private String chineseInvalidTime;
   private int cityId;
   private String className;
   private String companyProtocol;
   private String countryCode;
   private int countyId;
   private String createTime;
   private long currentTime;
   private String deviceName;
   private String deviceNumber;
   private String eclassId;
   private int engine;
   private String englishInvalidTime;
   private String englishParentQrCodeUrl;
   private String equipmentModelId;
   private String gender;
   private String genderName;
   private String gradeId;
   private String gradeInitTime;
   private String headerPic;
   private String invalidTime;
   private int is4G;
   private int isAllowSecurityQuestionLogin;
   private int isChild;
   private int isChooseBasic;
   private int isCloseHttpDns;
   private int isExcitation;
   private boolean isInsure;
   private int isLogined;
   private int isPadPay;
   private String isRefuseStranger;
   private Integer isSelectedVersion;
   private int isSend;
   private int isSendPayment;
   private final int isShowHabitAlarm;
   private final int isShowPlan;
   private int isValid;
   private String lastRepair;
   private int loginAnswerStatus;
   private String loginPwd;
   private String mail;
   private String mobile;
   private long newChineseStudentId;
   private String payProtocol;
   private String paymentModeId;
   private int paymentType;
   private String phoneNumber;
   private String portraitUrl;
   private String power;
   private int primary;
   private List<ProductPowerVOSBean> productPowerVOS;
   private int provinceId;
   private String questionId;
   private String realGradeId;
   private String realGradeName;
   private String realSchoolName;
   private String region;
   private ArrayList<RegionalVersionBean> regionalVersionList;
   private Integer registerSource;
   private String releaseChannel;
   private String remarks;
   private List<RenewalPopUpInfoBean> renewalPopUpInfo;
   private String repairContent;
   private int repairStatus;
   private String reservedInformation;
   private int reviewFlag;
   private String schoolId;
   private String sendPaymentId;
   private String sendPriceId;
   private long studentId;
   private String studentLoginName;
   private String studentName;
   private String studentNumber;
   private int studentType;
   private int studySection;
   private String systemLoginName;
   private String timeZoneId;
   private TokenInfoBean tokenVo;
   private String townshipId;
   private String updateTime;
   private String userChoiceLanguage;

   public LoginBean(Parcel var1) {
      Intrinsics.checkNotNullParameter(var1, "parcel");
      String var53 = var1.readString();
      String var35 = var1.readString();
      int var6 = var1.readInt();
      String var70 = var1.readString();
      long var31 = var1.readLong();
      long var29 = var1.readLong();
      int var19 = var1.readInt();
      int var2 = var1.readInt();
      int var14 = var1.readInt();
      String var72 = var1.readString();
      String var44 = var1.readString();
      String var78 = var1.readString();
      String var64 = var1.readString();
      int var25 = var1.readInt();
      String var57 = var1.readString();
      String var46 = var1.readString();
      String var48 = var1.readString();
      String var45 = var1.readString();
      String var50 = var1.readString();
      String var40 = var1.readString();
      String var41 = var1.readString();
      String var37 = var1.readString();
      String var56 = var1.readString();
      String var63 = var1.readString();
      String var68 = var1.readString();
      TokenInfoBean var49 = (TokenInfoBean)var1.readParcelable(TokenInfoBean.class.getClassLoader());
      String var43 = var1.readString();
      int var3 = var1.readInt();
      String var58 = var1.readString();
      String var65 = var1.readString();
      String var47 = var1.readString();
      String var71 = var1.readString();
      String var66 = var1.readString();
      String var36 = var1.readString();
      String var52 = var1.readString();
      String var69 = var1.readString();
      int var7 = var1.readInt();
      int var5 = var1.readInt();
      int var22 = var1.readInt();
      String var55 = var1.readString();
      String var76 = var1.readString();
      String var61 = var1.readString();
      String var38 = var1.readString();
      String var42 = var1.readString();
      String var79 = var1.readString();
      int var15 = var1.readInt();
      String var34 = var1.readString();
      int var12 = var1.readInt();
      int var11 = var1.readInt();
      String var73 = var1.readString();
      int var24 = var1.readInt();
      int var20 = var1.readInt();
      String var67 = var1.readString();
      String var59 = var1.readString();
      String var39 = var1.readString();
      String var60 = var1.readString();
      int var21 = var1.readInt();
      String var77 = var1.readString();
      int var23 = var1.readInt();
      int var16 = var1.readInt();
      int var10 = var1.readInt();
      int var8 = var1.readInt();
      int var17 = var1.readInt();
      int var9 = var1.readInt();
      int var4 = var1.readInt();
      String var62 = var1.readString();
      String var51 = var1.readString();
      String var74 = var1.readString();
      int var18 = var1.readInt();
      String var75 = var1.readString();
      long var27 = var1.readLong();
      int var13 = var1.readInt();
      String var54 = var1.readString();
      String var33 = var1.readString();
      boolean var26;
      if (var1.readByte() != 0) {
         var26 = true;
      } else {
         var26 = false;
      }

      this(var53, var35, var6, var70, var31, var29, var19, var2, var14, var72, var44, var78, var64, var25, var57, var46, var48, var45, var50, var40, var41, var37, var56, var63, var68, var49, var43, var3, var58, var65, var47, var71, var66, var36, var52, var69, var7, var5, var22, var55, var76, var61, var38, var42, var79, var15, var34, var12, var11, var73, var24, var20, var67, var59, var39, var60, var21, var77, var23, var16, var10, var8, var17, var9, var4, var62, var51, var74, var18, var75, var27, var13, var54, var33, var26, var1.readInt(), (List)var1.createTypedArrayList((Parcelable.Creator)AgreementInfoList.CREATOR), var1.readInt(), var1.readString(), var1.readString(), var1.readString(), (List)var1.createTypedArrayList((Parcelable.Creator)ProductPowerVOSBean.CREATOR), (List)var1.createTypedArrayList((Parcelable.Creator)LoginSeaSwitchModel.CREATOR), var1.readInt(), var1.readInt(), (List)var1.createTypedArrayList((Parcelable.Creator)RenewalPopUpInfoBean.CREATOR), var1.readString(), var1.readString(), var1.readString(), var1.createTypedArrayList((Parcelable.Creator)RegionalVersionBean.CREATOR), var1.readInt(), var1.readInt());
   }

   public LoginBean(String var1, String var2, int var3, String var4, long var5, long var7, int var9, int var10, int var11, String var12, String var13, String var14, String var15, int var16, String var17, String var18, String var19, String var20, String var21, String var22, String var23, String var24, String var25, String var26, String var27, TokenInfoBean var28, String var29, int var30, String var31, String var32, String var33, String var34, String var35, String var36, String var37, String var38, int var39, int var40, int var41, String var42, String var43, String var44, String var45, String var46, String var47, int var48, String var49, int var50, int var51, String var52, int var53, int var54, String var55, String var56, String var57, String var58, int var59, String var60, int var61, int var62, int var63, int var64, int var65, int var66, int var67, String var68, String var69, String var70, int var71, String var72, long var73, int var75, String var76, String var77, boolean var78, int var79, List<AgreementInfoList> var80, int var81, String var82, String var83, String var84, List<ProductPowerVOSBean> var85, List<LoginSeaSwitchModel> var86, int var87, int var88, List<RenewalPopUpInfoBean> var89, String var90, String var91, String var92, ArrayList<RegionalVersionBean> var93, Integer var94, Integer var95) {
      this.createTime = var1;
      this.updateTime = var2;
      this.isValid = var3;
      this.remarks = var4;
      this.studentId = var5;
      this.newChineseStudentId = var7;
      this.provinceId = var9;
      this.cityId = var10;
      this.countyId = var11;
      this.townshipId = var12;
      this.schoolId = var13;
      this.gradeId = var14;
      this.eclassId = var15;
      this.is4G = var16;
      this.paymentModeId = var17;
      this.equipmentModelId = var18;
      this.studentNumber = var19;
      this.englishInvalidTime = var20;
      this.loginPwd = var21;
      this.lastRepair = var22;
      this.studentName = var23;
      this.headerPic = var24;
      this.birthday = var25;
      this.phoneNumber = var26;
      this.gender = var27;
      this.tokenVo = var28;
      this.mail = var29;
      this.studentType = var30;
      this.questionId = var31;
      this.deviceNumber = var32;
      this.capacity = var33;
      this.className = var34;
      this.region = var35;
      this.genderName = var36;
      this.deviceName = var37;
      this.appVersion = var38;
      this.isLogined = var39;
      this.IS_LOGINED_YES = var40;
      this.IS_LOGINED_NO = var41;
      this.invalidTime = var42;
      this.systemLoginName = var43;
      this.studentLoginName = var44;
      this.InternetProtocol = var45;
      this.companyProtocol = var46;
      this.payProtocol = var47;
      this.paymentType = var48;
      this.sendPriceId = var49;
      this.isSend = var50;
      this.studySection = var51;
      this.portraitUrl = var52;
      this.isSendPayment = var53;
      this.repairStatus = var54;
      this.repairContent = var55;
      this.gradeInitTime = var56;
      this.realGradeId = var57;
      this.realGradeName = var58;
      this.reviewFlag = var59;
      this.realSchoolName = var60;
      this.isCloseHttpDns = var61;
      this.isAllowSecurityQuestionLogin = var62;
      this.loginAnswerStatus = var63;
      this.isPadPay = var64;
      this.PAD_PAY_YES = var65;
      this.PAD_PAY_NO = var66;
      this.isChild = var67;
      this.sendPaymentId = var68;
      this.releaseChannel = var69;
      this.mobile = var70;
      this.isExcitation = var71;
      this.isRefuseStranger = var72;
      this.currentTime = var73;
      this.primary = var75;
      this.power = var76;
      this.chineseInvalidTime = var77;
      this.isInsure = var78;
      this.engine = var79;
      this.agreementInfoList = var80;
      this.isChooseBasic = var81;
      this.timeZoneId = var82;
      this.countryCode = var83;
      this.reservedInformation = var84;
      this.productPowerVOS = var85;
      this.blackFunctionSwitchStatus = var86;
      this.isShowPlan = var87;
      this.isShowHabitAlarm = var88;
      this.renewalPopUpInfo = var89;
      this.englishParentQrCodeUrl = var90;
      this.audioVisualVersion = var91;
      this.userChoiceLanguage = var92;
      this.regionalVersionList = var93;
      this.isSelectedVersion = var94;
      this.registerSource = var95;
   }

   // $FF: synthetic method
   public LoginBean(String var1, String var2, int var3, String var4, long var5, long var7, int var9, int var10, int var11, String var12, String var13, String var14, String var15, int var16, String var17, String var18, String var19, String var20, String var21, String var22, String var23, String var24, String var25, String var26, String var27, TokenInfoBean var28, String var29, int var30, String var31, String var32, String var33, String var34, String var35, String var36, String var37, String var38, int var39, int var40, int var41, String var42, String var43, String var44, String var45, String var46, String var47, int var48, String var49, int var50, int var51, String var52, int var53, int var54, String var55, String var56, String var57, String var58, int var59, String var60, int var61, int var62, int var63, int var64, int var65, int var66, int var67, String var68, String var69, String var70, int var71, String var72, long var73, int var75, String var76, String var77, boolean var78, int var79, List var80, int var81, String var82, String var83, String var84, List var85, List var86, int var87, int var88, List var89, String var90, String var91, String var92, ArrayList var93, Integer var94, Integer var95, int var96, int var97, int var98, DefaultConstructorMarker var99) {
      if ((var96 & 4) != 0) {
         var3 = 0;
      }

      if ((var96 & 16) != 0) {
         var5 = 0L;
      }

      if ((var96 & 32) != 0) {
         var7 = 0L;
      }

      if ((var96 & 64) != 0) {
         var9 = 0;
      }

      if ((var96 & 128) != 0) {
         var10 = 0;
      }

      if ((var96 & 256) != 0) {
         var11 = 0;
      }

      if ((var96 & 8192) != 0) {
         var16 = 0;
      }

      if ((var96 & 134217728) != 0) {
         var30 = 0;
      }

      if ((var97 & 16) != 0) {
         var39 = 0;
      }

      if ((var97 & 32) != 0) {
         var40 = 0;
      }

      if ((var97 & 64) != 0) {
         var41 = 0;
      }

      if ((var97 & 8192) != 0) {
         var48 = 0;
      }

      if ((var97 & '耀') != 0) {
         var50 = 0;
      }

      if ((var97 & 65536) != 0) {
         var51 = 0;
      }

      if ((var97 & 262144) != 0) {
         var53 = 0;
      }

      if ((var97 & 524288) != 0) {
         var54 = 0;
      }

      if ((var97 & 16777216) != 0) {
         var59 = 0;
      }

      if ((var97 & 67108864) != 0) {
         var61 = 0;
      }

      if ((var97 & 134217728) != 0) {
         var62 = 0;
      }

      if ((var97 & 268435456) != 0) {
         var63 = 0;
      }

      if ((var97 & 536870912) != 0) {
         var64 = 0;
      }

      if ((var97 & 1073741824) != 0) {
         var65 = 0;
      }

      if ((var97 & Integer.MIN_VALUE) != 0) {
         var66 = 0;
      }

      if ((var98 & 1) != 0) {
         var67 = 0;
      }

      if ((var98 & 16) != 0) {
         var71 = 0;
      }

      if ((var98 & 128) != 0) {
         var75 = 0;
      }

      if ((var98 & 1024) != 0) {
         var78 = false;
      }

      if ((var98 & 2048) != 0) {
         var79 = 0;
      }

      if ((var98 & 4096) != 0) {
         var80 = null;
      }

      if ((var98 & 8192) != 0) {
         var81 = 0;
      }

      if ((var98 & 16384) != 0) {
         var82 = null;
      }

      if (('耀' & var98) != 0) {
         var83 = null;
      }

      if ((var98 & 65536) != 0) {
         var84 = null;
      }

      if ((131072 & var98) != 0) {
         var85 = null;
      }

      if ((var98 & 262144) != 0) {
         var86 = null;
      }

      if ((var98 & 524288) != 0) {
         var87 = 1;
      }

      if ((1048576 & var98) != 0) {
         var88 = 1;
      }

      if ((2097152 & var98) != 0) {
         var89 = null;
      }

      if ((4194304 & var98) != 0) {
         var90 = null;
      }

      if ((8388608 & var98) != 0) {
         var91 = null;
      }

      if ((var98 & 16777216) != 0) {
         var92 = null;
      }

      if ((33554432 & var98) != 0) {
         var93 = null;
      }

      if ((var98 & 67108864) != 0) {
         var94 = 1;
      }

      if ((var98 & 134217728) != 0) {
         var95 = 1;
      }

      this(var1, var2, var3, var4, var5, var7, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19, var20, var21, var22, var23, var24, var25, var26, var27, var28, var29, var30, var31, var32, var33, var34, var35, var36, var37, var38, var39, var40, var41, var42, var43, var44, var45, var46, var47, var48, var49, var50, var51, var52, var53, var54, var55, var56, var57, var58, var59, var60, var61, var62, var63, var64, var65, var66, var67, var68, var69, var70, var71, var72, var73, var75, var76, var77, var78, var79, var80, var81, var82, var83, var84, var85, var86, var87, var88, var89, var90, var91, var92, var93, var94, var95);
   }

   // $FF: synthetic method
   public static LoginBean copy$default(LoginBean var0, String var1, String var2, int var3, String var4, long var5, long var7, int var9, int var10, int var11, String var12, String var13, String var14, String var15, int var16, String var17, String var18, String var19, String var20, String var21, String var22, String var23, String var24, String var25, String var26, String var27, TokenInfoBean var28, String var29, int var30, String var31, String var32, String var33, String var34, String var35, String var36, String var37, String var38, int var39, int var40, int var41, String var42, String var43, String var44, String var45, String var46, String var47, int var48, String var49, int var50, int var51, String var52, int var53, int var54, String var55, String var56, String var57, String var58, int var59, String var60, int var61, int var62, int var63, int var64, int var65, int var66, int var67, String var68, String var69, String var70, int var71, String var72, long var73, int var75, String var76, String var77, boolean var78, int var79, List var80, int var81, String var82, String var83, String var84, List var85, List var86, int var87, int var88, List var89, String var90, String var91, String var92, ArrayList var93, Integer var94, Integer var95, int var96, int var97, int var98, Object var99) {
      if ((var96 & 1) != 0) {
         var1 = var0.createTime;
      }

      if ((var96 & 2) != 0) {
         var2 = var0.updateTime;
      }

      if ((var96 & 4) != 0) {
         var3 = var0.isValid;
      }

      if ((var96 & 8) != 0) {
         var4 = var0.remarks;
      }

      if ((var96 & 16) != 0) {
         var5 = var0.studentId;
      }

      if ((var96 & 32) != 0) {
         var7 = var0.newChineseStudentId;
      }

      if ((var96 & 64) != 0) {
         var9 = var0.provinceId;
      }

      if ((var96 & 128) != 0) {
         var10 = var0.cityId;
      }

      if ((var96 & 256) != 0) {
         var11 = var0.countyId;
      }

      if ((var96 & 512) != 0) {
         var12 = var0.townshipId;
      }

      if ((var96 & 1024) != 0) {
         var13 = var0.schoolId;
      }

      if ((var96 & 2048) != 0) {
         var14 = var0.gradeId;
      }

      if ((var96 & 4096) != 0) {
         var15 = var0.eclassId;
      }

      if ((var96 & 8192) != 0) {
         var16 = var0.is4G;
      }

      if ((var96 & 16384) != 0) {
         var17 = var0.paymentModeId;
      }

      if ((var96 & '耀') != 0) {
         var18 = var0.equipmentModelId;
      }

      if ((var96 & 65536) != 0) {
         var19 = var0.studentNumber;
      }

      if ((var96 & 131072) != 0) {
         var20 = var0.englishInvalidTime;
      }

      if ((var96 & 262144) != 0) {
         var21 = var0.loginPwd;
      }

      if ((var96 & 524288) != 0) {
         var22 = var0.lastRepair;
      }

      if ((var96 & 1048576) != 0) {
         var23 = var0.studentName;
      }

      if ((var96 & 2097152) != 0) {
         var24 = var0.headerPic;
      }

      if ((var96 & 4194304) != 0) {
         var25 = var0.birthday;
      }

      if ((var96 & 8388608) != 0) {
         var26 = var0.phoneNumber;
      }

      if ((var96 & 16777216) != 0) {
         var27 = var0.gender;
      }

      if ((var96 & 33554432) != 0) {
         var28 = var0.tokenVo;
      }

      if ((var96 & 67108864) != 0) {
         var29 = var0.mail;
      }

      if ((var96 & 134217728) != 0) {
         var30 = var0.studentType;
      }

      if ((var96 & 268435456) != 0) {
         var31 = var0.questionId;
      }

      if ((var96 & 536870912) != 0) {
         var32 = var0.deviceNumber;
      }

      if ((var96 & 1073741824) != 0) {
         var33 = var0.capacity;
      }

      if ((var96 & Integer.MIN_VALUE) != 0) {
         var34 = var0.className;
      }

      if ((var97 & 1) != 0) {
         var35 = var0.region;
      }

      if ((var97 & 2) != 0) {
         var36 = var0.genderName;
      }

      if ((var97 & 4) != 0) {
         var37 = var0.deviceName;
      }

      if ((var97 & 8) != 0) {
         var38 = var0.appVersion;
      }

      if ((var97 & 16) != 0) {
         var39 = var0.isLogined;
      }

      if ((var97 & 32) != 0) {
         var40 = var0.IS_LOGINED_YES;
      }

      if ((var97 & 64) != 0) {
         var41 = var0.IS_LOGINED_NO;
      }

      if ((var97 & 128) != 0) {
         var42 = var0.invalidTime;
      }

      if ((var97 & 256) != 0) {
         var43 = var0.systemLoginName;
      }

      if ((var97 & 512) != 0) {
         var44 = var0.studentLoginName;
      }

      if ((var97 & 1024) != 0) {
         var45 = var0.InternetProtocol;
      }

      if ((var97 & 2048) != 0) {
         var46 = var0.companyProtocol;
      }

      if ((var97 & 4096) != 0) {
         var47 = var0.payProtocol;
      }

      if ((var97 & 8192) != 0) {
         var48 = var0.paymentType;
      }

      if ((var97 & 16384) != 0) {
         var49 = var0.sendPriceId;
      }

      if ((var97 & '耀') != 0) {
         var50 = var0.isSend;
      }

      if ((var97 & 65536) != 0) {
         var51 = var0.studySection;
      }

      if ((var97 & 131072) != 0) {
         var52 = var0.portraitUrl;
      }

      if ((var97 & 262144) != 0) {
         var53 = var0.isSendPayment;
      }

      if ((var97 & 524288) != 0) {
         var54 = var0.repairStatus;
      }

      if ((var97 & 1048576) != 0) {
         var55 = var0.repairContent;
      }

      if ((var97 & 2097152) != 0) {
         var56 = var0.gradeInitTime;
      }

      if ((var97 & 4194304) != 0) {
         var57 = var0.realGradeId;
      }

      if ((var97 & 8388608) != 0) {
         var58 = var0.realGradeName;
      }

      if ((var97 & 16777216) != 0) {
         var59 = var0.reviewFlag;
      }

      if ((var97 & 33554432) != 0) {
         var60 = var0.realSchoolName;
      }

      if ((var97 & 67108864) != 0) {
         var61 = var0.isCloseHttpDns;
      }

      if ((var97 & 134217728) != 0) {
         var62 = var0.isAllowSecurityQuestionLogin;
      }

      if ((var97 & 268435456) != 0) {
         var63 = var0.loginAnswerStatus;
      }

      if ((var97 & 536870912) != 0) {
         var64 = var0.isPadPay;
      }

      if ((var97 & 1073741824) != 0) {
         var65 = var0.PAD_PAY_YES;
      }

      if ((var97 & Integer.MIN_VALUE) != 0) {
         var66 = var0.PAD_PAY_NO;
      }

      if ((var98 & 1) != 0) {
         var67 = var0.isChild;
      }

      if ((var98 & 2) != 0) {
         var68 = var0.sendPaymentId;
      }

      if ((var98 & 4) != 0) {
         var69 = var0.releaseChannel;
      }

      if ((var98 & 8) != 0) {
         var70 = var0.mobile;
      }

      if ((var98 & 16) != 0) {
         var71 = var0.isExcitation;
      }

      if ((var98 & 32) != 0) {
         var72 = var0.isRefuseStranger;
      }

      if ((var98 & 64) != 0) {
         var73 = var0.currentTime;
      }

      if ((var98 & 128) != 0) {
         var75 = var0.primary;
      }

      if ((var98 & 256) != 0) {
         var76 = var0.power;
      }

      if ((var98 & 512) != 0) {
         var77 = var0.chineseInvalidTime;
      }

      if ((var98 & 1024) != 0) {
         var78 = var0.isInsure;
      }

      if ((var98 & 2048) != 0) {
         var79 = var0.engine;
      }

      if ((var98 & 4096) != 0) {
         var80 = var0.agreementInfoList;
      }

      if ((var98 & 8192) != 0) {
         var81 = var0.isChooseBasic;
      }

      if ((var98 & 16384) != 0) {
         var82 = var0.timeZoneId;
      }

      if ((var98 & '耀') != 0) {
         var83 = var0.countryCode;
      }

      if ((var98 & 65536) != 0) {
         var84 = var0.reservedInformation;
      }

      if ((var98 & 131072) != 0) {
         var85 = var0.productPowerVOS;
      }

      if ((var98 & 262144) != 0) {
         var86 = var0.blackFunctionSwitchStatus;
      }

      if ((var98 & 524288) != 0) {
         var87 = var0.isShowPlan;
      }

      if ((var98 & 1048576) != 0) {
         var88 = var0.isShowHabitAlarm;
      }

      if ((var98 & 2097152) != 0) {
         var89 = var0.renewalPopUpInfo;
      }

      if ((var98 & 4194304) != 0) {
         var90 = var0.englishParentQrCodeUrl;
      }

      if ((var98 & 8388608) != 0) {
         var91 = var0.audioVisualVersion;
      }

      if ((var98 & 16777216) != 0) {
         var92 = var0.userChoiceLanguage;
      }

      if ((var98 & 33554432) != 0) {
         var93 = var0.regionalVersionList;
      }

      if ((var98 & 67108864) != 0) {
         var94 = var0.isSelectedVersion;
      }

      if ((var98 & 134217728) != 0) {
         var95 = var0.registerSource;
      }

      return var0.copy(var1, var2, var3, var4, var5, var7, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19, var20, var21, var22, var23, var24, var25, var26, var27, var28, var29, var30, var31, var32, var33, var34, var35, var36, var37, var38, var39, var40, var41, var42, var43, var44, var45, var46, var47, var48, var49, var50, var51, var52, var53, var54, var55, var56, var57, var58, var59, var60, var61, var62, var63, var64, var65, var66, var67, var68, var69, var70, var71, var72, var73, var75, var76, var77, var78, var79, var80, var81, var82, var83, var84, var85, var86, var87, var88, var89, var90, var91, var92, var93, var94, var95);
   }

   public final String component1() {
      return this.createTime;
   }

   public final String component10() {
      return this.townshipId;
   }

   public final String component11() {
      return this.schoolId;
   }

   public final String component12() {
      return this.gradeId;
   }

   public final String component13() {
      return this.eclassId;
   }

   public final int component14() {
      return this.is4G;
   }

   public final String component15() {
      return this.paymentModeId;
   }

   public final String component16() {
      return this.equipmentModelId;
   }

   public final String component17() {
      return this.studentNumber;
   }

   public final String component18() {
      return this.englishInvalidTime;
   }

   public final String component19() {
      return this.loginPwd;
   }

   public final String component2() {
      return this.updateTime;
   }

   public final String component20() {
      return this.lastRepair;
   }

   public final String component21() {
      return this.studentName;
   }

   public final String component22() {
      return this.headerPic;
   }

   public final String component23() {
      return this.birthday;
   }

   public final String component24() {
      return this.phoneNumber;
   }

   public final String component25() {
      return this.gender;
   }

   public final TokenInfoBean component26() {
      return this.tokenVo;
   }

   public final String component27() {
      return this.mail;
   }

   public final int component28() {
      return this.studentType;
   }

   public final String component29() {
      return this.questionId;
   }

   public final int component3() {
      return this.isValid;
   }

   public final String component30() {
      return this.deviceNumber;
   }

   public final String component31() {
      return this.capacity;
   }

   public final String component32() {
      return this.className;
   }

   public final String component33() {
      return this.region;
   }

   public final String component34() {
      return this.genderName;
   }

   public final String component35() {
      return this.deviceName;
   }

   public final String component36() {
      return this.appVersion;
   }

   public final int component37() {
      return this.isLogined;
   }

   public final int component38() {
      return this.IS_LOGINED_YES;
   }

   public final int component39() {
      return this.IS_LOGINED_NO;
   }

   public final String component4() {
      return this.remarks;
   }

   public final String component40() {
      return this.invalidTime;
   }

   public final String component41() {
      return this.systemLoginName;
   }

   public final String component42() {
      return this.studentLoginName;
   }

   public final String component43() {
      return this.InternetProtocol;
   }

   public final String component44() {
      return this.companyProtocol;
   }

   public final String component45() {
      return this.payProtocol;
   }

   public final int component46() {
      return this.paymentType;
   }

   public final String component47() {
      return this.sendPriceId;
   }

   public final int component48() {
      return this.isSend;
   }

   public final int component49() {
      return this.studySection;
   }

   public final long component5() {
      return this.studentId;
   }

   public final String component50() {
      return this.portraitUrl;
   }

   public final int component51() {
      return this.isSendPayment;
   }

   public final int component52() {
      return this.repairStatus;
   }

   public final String component53() {
      return this.repairContent;
   }

   public final String component54() {
      return this.gradeInitTime;
   }

   public final String component55() {
      return this.realGradeId;
   }

   public final String component56() {
      return this.realGradeName;
   }

   public final int component57() {
      return this.reviewFlag;
   }

   public final String component58() {
      return this.realSchoolName;
   }

   public final int component59() {
      return this.isCloseHttpDns;
   }

   public final long component6() {
      return this.newChineseStudentId;
   }

   public final int component60() {
      return this.isAllowSecurityQuestionLogin;
   }

   public final int component61() {
      return this.loginAnswerStatus;
   }

   public final int component62() {
      return this.isPadPay;
   }

   public final int component63() {
      return this.PAD_PAY_YES;
   }

   public final int component64() {
      return this.PAD_PAY_NO;
   }

   public final int component65() {
      return this.isChild;
   }

   public final String component66() {
      return this.sendPaymentId;
   }

   public final String component67() {
      return this.releaseChannel;
   }

   public final String component68() {
      return this.mobile;
   }

   public final int component69() {
      return this.isExcitation;
   }

   public final int component7() {
      return this.provinceId;
   }

   public final String component70() {
      return this.isRefuseStranger;
   }

   public final long component71() {
      return this.currentTime;
   }

   public final int component72() {
      return this.primary;
   }

   public final String component73() {
      return this.power;
   }

   public final String component74() {
      return this.chineseInvalidTime;
   }

   public final boolean component75() {
      return this.isInsure;
   }

   public final int component76() {
      return this.engine;
   }

   public final List<AgreementInfoList> component77() {
      return this.agreementInfoList;
   }

   public final int component78() {
      return this.isChooseBasic;
   }

   public final String component79() {
      return this.timeZoneId;
   }

   public final int component8() {
      return this.cityId;
   }

   public final String component80() {
      return this.countryCode;
   }

   public final String component81() {
      return this.reservedInformation;
   }

   public final List<ProductPowerVOSBean> component82() {
      return this.productPowerVOS;
   }

   public final List<LoginSeaSwitchModel> component83() {
      return this.blackFunctionSwitchStatus;
   }

   public final int component84() {
      return this.isShowPlan;
   }

   public final int component85() {
      return this.isShowHabitAlarm;
   }

   public final List<RenewalPopUpInfoBean> component86() {
      return this.renewalPopUpInfo;
   }

   public final String component87() {
      return this.englishParentQrCodeUrl;
   }

   public final String component88() {
      return this.audioVisualVersion;
   }

   public final String component89() {
      return this.userChoiceLanguage;
   }

   public final int component9() {
      return this.countyId;
   }

   public final ArrayList<RegionalVersionBean> component90() {
      return this.regionalVersionList;
   }

   public final Integer component91() {
      return this.isSelectedVersion;
   }

   public final Integer component92() {
      return this.registerSource;
   }

   public final LoginBean copy(String var1, String var2, int var3, String var4, long var5, long var7, int var9, int var10, int var11, String var12, String var13, String var14, String var15, int var16, String var17, String var18, String var19, String var20, String var21, String var22, String var23, String var24, String var25, String var26, String var27, TokenInfoBean var28, String var29, int var30, String var31, String var32, String var33, String var34, String var35, String var36, String var37, String var38, int var39, int var40, int var41, String var42, String var43, String var44, String var45, String var46, String var47, int var48, String var49, int var50, int var51, String var52, int var53, int var54, String var55, String var56, String var57, String var58, int var59, String var60, int var61, int var62, int var63, int var64, int var65, int var66, int var67, String var68, String var69, String var70, int var71, String var72, long var73, int var75, String var76, String var77, boolean var78, int var79, List<AgreementInfoList> var80, int var81, String var82, String var83, String var84, List<ProductPowerVOSBean> var85, List<LoginSeaSwitchModel> var86, int var87, int var88, List<RenewalPopUpInfoBean> var89, String var90, String var91, String var92, ArrayList<RegionalVersionBean> var93, Integer var94, Integer var95) {
      return new LoginBean(var1, var2, var3, var4, var5, var7, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19, var20, var21, var22, var23, var24, var25, var26, var27, var28, var29, var30, var31, var32, var33, var34, var35, var36, var37, var38, var39, var40, var41, var42, var43, var44, var45, var46, var47, var48, var49, var50, var51, var52, var53, var54, var55, var56, var57, var58, var59, var60, var61, var62, var63, var64, var65, var66, var67, var68, var69, var70, var71, var72, var73, var75, var76, var77, var78, var79, var80, var81, var82, var83, var84, var85, var86, var87, var88, var89, var90, var91, var92, var93, var94, var95);
   }

   public int describeContents() {
      return 0;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof LoginBean)) {
         return false;
      } else {
         LoginBean var2 = (LoginBean)var1;
         if (!Intrinsics.areEqual(this.createTime, var2.createTime)) {
            return false;
         } else if (!Intrinsics.areEqual(this.updateTime, var2.updateTime)) {
            return false;
         } else if (this.isValid != var2.isValid) {
            return false;
         } else if (!Intrinsics.areEqual(this.remarks, var2.remarks)) {
            return false;
         } else if (this.studentId != var2.studentId) {
            return false;
         } else if (this.newChineseStudentId != var2.newChineseStudentId) {
            return false;
         } else if (this.provinceId != var2.provinceId) {
            return false;
         } else if (this.cityId != var2.cityId) {
            return false;
         } else if (this.countyId != var2.countyId) {
            return false;
         } else if (!Intrinsics.areEqual(this.townshipId, var2.townshipId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.schoolId, var2.schoolId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.gradeId, var2.gradeId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.eclassId, var2.eclassId)) {
            return false;
         } else if (this.is4G != var2.is4G) {
            return false;
         } else if (!Intrinsics.areEqual(this.paymentModeId, var2.paymentModeId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.equipmentModelId, var2.equipmentModelId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.studentNumber, var2.studentNumber)) {
            return false;
         } else if (!Intrinsics.areEqual(this.englishInvalidTime, var2.englishInvalidTime)) {
            return false;
         } else if (!Intrinsics.areEqual(this.loginPwd, var2.loginPwd)) {
            return false;
         } else if (!Intrinsics.areEqual(this.lastRepair, var2.lastRepair)) {
            return false;
         } else if (!Intrinsics.areEqual(this.studentName, var2.studentName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.headerPic, var2.headerPic)) {
            return false;
         } else if (!Intrinsics.areEqual(this.birthday, var2.birthday)) {
            return false;
         } else if (!Intrinsics.areEqual(this.phoneNumber, var2.phoneNumber)) {
            return false;
         } else if (!Intrinsics.areEqual(this.gender, var2.gender)) {
            return false;
         } else if (!Intrinsics.areEqual(this.tokenVo, var2.tokenVo)) {
            return false;
         } else if (!Intrinsics.areEqual(this.mail, var2.mail)) {
            return false;
         } else if (this.studentType != var2.studentType) {
            return false;
         } else if (!Intrinsics.areEqual(this.questionId, var2.questionId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.deviceNumber, var2.deviceNumber)) {
            return false;
         } else if (!Intrinsics.areEqual(this.capacity, var2.capacity)) {
            return false;
         } else if (!Intrinsics.areEqual(this.className, var2.className)) {
            return false;
         } else if (!Intrinsics.areEqual(this.region, var2.region)) {
            return false;
         } else if (!Intrinsics.areEqual(this.genderName, var2.genderName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.deviceName, var2.deviceName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.appVersion, var2.appVersion)) {
            return false;
         } else if (this.isLogined != var2.isLogined) {
            return false;
         } else if (this.IS_LOGINED_YES != var2.IS_LOGINED_YES) {
            return false;
         } else if (this.IS_LOGINED_NO != var2.IS_LOGINED_NO) {
            return false;
         } else if (!Intrinsics.areEqual(this.invalidTime, var2.invalidTime)) {
            return false;
         } else if (!Intrinsics.areEqual(this.systemLoginName, var2.systemLoginName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.studentLoginName, var2.studentLoginName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.InternetProtocol, var2.InternetProtocol)) {
            return false;
         } else if (!Intrinsics.areEqual(this.companyProtocol, var2.companyProtocol)) {
            return false;
         } else if (!Intrinsics.areEqual(this.payProtocol, var2.payProtocol)) {
            return false;
         } else if (this.paymentType != var2.paymentType) {
            return false;
         } else if (!Intrinsics.areEqual(this.sendPriceId, var2.sendPriceId)) {
            return false;
         } else if (this.isSend != var2.isSend) {
            return false;
         } else if (this.studySection != var2.studySection) {
            return false;
         } else if (!Intrinsics.areEqual(this.portraitUrl, var2.portraitUrl)) {
            return false;
         } else if (this.isSendPayment != var2.isSendPayment) {
            return false;
         } else if (this.repairStatus != var2.repairStatus) {
            return false;
         } else if (!Intrinsics.areEqual(this.repairContent, var2.repairContent)) {
            return false;
         } else if (!Intrinsics.areEqual(this.gradeInitTime, var2.gradeInitTime)) {
            return false;
         } else if (!Intrinsics.areEqual(this.realGradeId, var2.realGradeId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.realGradeName, var2.realGradeName)) {
            return false;
         } else if (this.reviewFlag != var2.reviewFlag) {
            return false;
         } else if (!Intrinsics.areEqual(this.realSchoolName, var2.realSchoolName)) {
            return false;
         } else if (this.isCloseHttpDns != var2.isCloseHttpDns) {
            return false;
         } else if (this.isAllowSecurityQuestionLogin != var2.isAllowSecurityQuestionLogin) {
            return false;
         } else if (this.loginAnswerStatus != var2.loginAnswerStatus) {
            return false;
         } else if (this.isPadPay != var2.isPadPay) {
            return false;
         } else if (this.PAD_PAY_YES != var2.PAD_PAY_YES) {
            return false;
         } else if (this.PAD_PAY_NO != var2.PAD_PAY_NO) {
            return false;
         } else if (this.isChild != var2.isChild) {
            return false;
         } else if (!Intrinsics.areEqual(this.sendPaymentId, var2.sendPaymentId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.releaseChannel, var2.releaseChannel)) {
            return false;
         } else if (!Intrinsics.areEqual(this.mobile, var2.mobile)) {
            return false;
         } else if (this.isExcitation != var2.isExcitation) {
            return false;
         } else if (!Intrinsics.areEqual(this.isRefuseStranger, var2.isRefuseStranger)) {
            return false;
         } else if (this.currentTime != var2.currentTime) {
            return false;
         } else if (this.primary != var2.primary) {
            return false;
         } else if (!Intrinsics.areEqual(this.power, var2.power)) {
            return false;
         } else if (!Intrinsics.areEqual(this.chineseInvalidTime, var2.chineseInvalidTime)) {
            return false;
         } else if (this.isInsure != var2.isInsure) {
            return false;
         } else if (this.engine != var2.engine) {
            return false;
         } else if (!Intrinsics.areEqual(this.agreementInfoList, var2.agreementInfoList)) {
            return false;
         } else if (this.isChooseBasic != var2.isChooseBasic) {
            return false;
         } else if (!Intrinsics.areEqual(this.timeZoneId, var2.timeZoneId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.countryCode, var2.countryCode)) {
            return false;
         } else if (!Intrinsics.areEqual(this.reservedInformation, var2.reservedInformation)) {
            return false;
         } else if (!Intrinsics.areEqual(this.productPowerVOS, var2.productPowerVOS)) {
            return false;
         } else if (!Intrinsics.areEqual(this.blackFunctionSwitchStatus, var2.blackFunctionSwitchStatus)) {
            return false;
         } else if (this.isShowPlan != var2.isShowPlan) {
            return false;
         } else if (this.isShowHabitAlarm != var2.isShowHabitAlarm) {
            return false;
         } else if (!Intrinsics.areEqual(this.renewalPopUpInfo, var2.renewalPopUpInfo)) {
            return false;
         } else if (!Intrinsics.areEqual(this.englishParentQrCodeUrl, var2.englishParentQrCodeUrl)) {
            return false;
         } else if (!Intrinsics.areEqual(this.audioVisualVersion, var2.audioVisualVersion)) {
            return false;
         } else if (!Intrinsics.areEqual(this.userChoiceLanguage, var2.userChoiceLanguage)) {
            return false;
         } else if (!Intrinsics.areEqual(this.regionalVersionList, var2.regionalVersionList)) {
            return false;
         } else if (!Intrinsics.areEqual(this.isSelectedVersion, var2.isSelectedVersion)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.registerSource, var2.registerSource);
         }
      }
   }

   public final List<AgreementInfoList> getAgreementInfoList() {
      return this.agreementInfoList;
   }

   public final String getAppVersion() {
      return this.appVersion;
   }

   public final String getAudioVisualVersion() {
      return this.audioVisualVersion;
   }

   public final String getBirthday() {
      return this.birthday;
   }

   public final List<LoginSeaSwitchModel> getBlackFunctionSwitchStatus() {
      return this.blackFunctionSwitchStatus;
   }

   public final String getCapacity() {
      return this.capacity;
   }

   public final String getChineseInvalidTime() {
      return this.chineseInvalidTime;
   }

   public final int getCityId() {
      return this.cityId;
   }

   public final String getClassName() {
      return this.className;
   }

   public final String getCompanyProtocol() {
      return this.companyProtocol;
   }

   public final String getCountryCode() {
      return this.countryCode;
   }

   public final int getCountyId() {
      return this.countyId;
   }

   public final String getCreateTime() {
      return this.createTime;
   }

   public final long getCurrentTime() {
      return this.currentTime;
   }

   public final String getDeviceName() {
      return this.deviceName;
   }

   public final String getDeviceNumber() {
      return this.deviceNumber;
   }

   public final String getEclassId() {
      return this.eclassId;
   }

   public final int getEngine() {
      return this.engine;
   }

   public final String getEnglishInvalidTime() {
      return this.englishInvalidTime;
   }

   public final String getEnglishParentQrCodeUrl() {
      return this.englishParentQrCodeUrl;
   }

   public final String getEquipmentModelId() {
      return this.equipmentModelId;
   }

   public final String getGender() {
      return this.gender;
   }

   public final String getGenderName() {
      return this.genderName;
   }

   public final String getGradeId() {
      return this.gradeId;
   }

   public final String getGradeInitTime() {
      return this.gradeInitTime;
   }

   public final String getHeaderPic() {
      return this.headerPic;
   }

   public final int getIS_LOGINED_NO() {
      return this.IS_LOGINED_NO;
   }

   public final int getIS_LOGINED_YES() {
      return this.IS_LOGINED_YES;
   }

   public final String getInternetProtocol() {
      return this.InternetProtocol;
   }

   public final String getInvalidTime() {
      return this.invalidTime;
   }

   public final String getLastRepair() {
      return this.lastRepair;
   }

   public final int getLoginAnswerStatus() {
      return this.loginAnswerStatus;
   }

   public final String getLoginPwd() {
      return this.loginPwd;
   }

   public final String getMail() {
      return this.mail;
   }

   public final String getMobile() {
      return this.mobile;
   }

   public final long getNewChineseStudentId() {
      return this.newChineseStudentId;
   }

   public final int getPAD_PAY_NO() {
      return this.PAD_PAY_NO;
   }

   public final int getPAD_PAY_YES() {
      return this.PAD_PAY_YES;
   }

   public final String getPayProtocol() {
      return this.payProtocol;
   }

   public final String getPaymentModeId() {
      return this.paymentModeId;
   }

   public final int getPaymentType() {
      return this.paymentType;
   }

   public final String getPhoneNumber() {
      return this.phoneNumber;
   }

   public final String getPortraitUrl() {
      return this.portraitUrl;
   }

   public final String getPower() {
      return this.power;
   }

   public final int getPrimary() {
      return this.primary;
   }

   public final List<ProductPowerVOSBean> getProductPowerVOS() {
      return this.productPowerVOS;
   }

   public final int getProvinceId() {
      return this.provinceId;
   }

   public final String getQuestionId() {
      return this.questionId;
   }

   public final String getRealGradeId() {
      return this.realGradeId;
   }

   public final String getRealGradeName() {
      return this.realGradeName;
   }

   public final String getRealSchoolName() {
      return this.realSchoolName;
   }

   public final String getRegion() {
      return this.region;
   }

   public final ArrayList<RegionalVersionBean> getRegionalVersionList() {
      return this.regionalVersionList;
   }

   public final Integer getRegisterSource() {
      return this.registerSource;
   }

   public final String getReleaseChannel() {
      return this.releaseChannel;
   }

   public final String getRemarks() {
      return this.remarks;
   }

   public final List<RenewalPopUpInfoBean> getRenewalPopUpInfo() {
      return this.renewalPopUpInfo;
   }

   public final String getRepairContent() {
      return this.repairContent;
   }

   public final int getRepairStatus() {
      return this.repairStatus;
   }

   public final String getReservedInformation() {
      return this.reservedInformation;
   }

   public final int getReviewFlag() {
      return this.reviewFlag;
   }

   public final String getSchoolId() {
      return this.schoolId;
   }

   public final String getSendPaymentId() {
      return this.sendPaymentId;
   }

   public final String getSendPriceId() {
      return this.sendPriceId;
   }

   public final long getStudentId() {
      return this.studentId;
   }

   public final String getStudentLoginName() {
      return this.studentLoginName;
   }

   public final String getStudentName() {
      return this.studentName;
   }

   public final String getStudentNumber() {
      return this.studentNumber;
   }

   public final int getStudentType() {
      return this.studentType;
   }

   public final int getStudySection() {
      return this.studySection;
   }

   public final String getSystemLoginName() {
      return this.systemLoginName;
   }

   public final String getTimeZoneId() {
      return this.timeZoneId;
   }

   public final TokenInfoBean getTokenVo() {
      return this.tokenVo;
   }

   public final String getTownshipId() {
      return this.townshipId;
   }

   public final String getUpdateTime() {
      return this.updateTime;
   }

   public final String getUserChoiceLanguage() {
      return this.userChoiceLanguage;
   }

   public int hashCode() {
      String var93 = this.createTime;
      int var61 = 0;
      int var1;
      if (var93 == null) {
         var1 = 0;
      } else {
         var1 = var93.hashCode();
      }

      var93 = this.updateTime;
      int var2;
      if (var93 == null) {
         var2 = 0;
      } else {
         var2 = var93.hashCode();
      }

      int var62 = this.isValid;
      var93 = this.remarks;
      int var3;
      if (var93 == null) {
         var3 = 0;
      } else {
         var3 = var93.hashCode();
      }

      int var65 = ExternalSyntheticBackport0.m(this.studentId);
      int var66 = ExternalSyntheticBackport0.m(this.newChineseStudentId);
      int var64 = this.provinceId;
      int var63 = this.cityId;
      int var67 = this.countyId;
      var93 = this.townshipId;
      int var4;
      if (var93 == null) {
         var4 = 0;
      } else {
         var4 = var93.hashCode();
      }

      var93 = this.schoolId;
      int var5;
      if (var93 == null) {
         var5 = 0;
      } else {
         var5 = var93.hashCode();
      }

      var93 = this.gradeId;
      int var6;
      if (var93 == null) {
         var6 = 0;
      } else {
         var6 = var93.hashCode();
      }

      var93 = this.eclassId;
      int var7;
      if (var93 == null) {
         var7 = 0;
      } else {
         var7 = var93.hashCode();
      }

      int var68 = this.is4G;
      var93 = this.paymentModeId;
      int var8;
      if (var93 == null) {
         var8 = 0;
      } else {
         var8 = var93.hashCode();
      }

      var93 = this.equipmentModelId;
      int var9;
      if (var93 == null) {
         var9 = 0;
      } else {
         var9 = var93.hashCode();
      }

      var93 = this.studentNumber;
      int var10;
      if (var93 == null) {
         var10 = 0;
      } else {
         var10 = var93.hashCode();
      }

      var93 = this.englishInvalidTime;
      int var11;
      if (var93 == null) {
         var11 = 0;
      } else {
         var11 = var93.hashCode();
      }

      var93 = this.loginPwd;
      int var12;
      if (var93 == null) {
         var12 = 0;
      } else {
         var12 = var93.hashCode();
      }

      var93 = this.lastRepair;
      int var13;
      if (var93 == null) {
         var13 = 0;
      } else {
         var13 = var93.hashCode();
      }

      var93 = this.studentName;
      int var14;
      if (var93 == null) {
         var14 = 0;
      } else {
         var14 = var93.hashCode();
      }

      var93 = this.headerPic;
      int var15;
      if (var93 == null) {
         var15 = 0;
      } else {
         var15 = var93.hashCode();
      }

      var93 = this.birthday;
      int var16;
      if (var93 == null) {
         var16 = 0;
      } else {
         var16 = var93.hashCode();
      }

      var93 = this.phoneNumber;
      int var17;
      if (var93 == null) {
         var17 = 0;
      } else {
         var17 = var93.hashCode();
      }

      var93 = this.gender;
      int var18;
      if (var93 == null) {
         var18 = 0;
      } else {
         var18 = var93.hashCode();
      }

      TokenInfoBean var94 = this.tokenVo;
      int var19;
      if (var94 == null) {
         var19 = 0;
      } else {
         var19 = var94.hashCode();
      }

      var93 = this.mail;
      int var20;
      if (var93 == null) {
         var20 = 0;
      } else {
         var20 = var93.hashCode();
      }

      int var69 = this.studentType;
      var93 = this.questionId;
      int var21;
      if (var93 == null) {
         var21 = 0;
      } else {
         var21 = var93.hashCode();
      }

      var93 = this.deviceNumber;
      int var22;
      if (var93 == null) {
         var22 = 0;
      } else {
         var22 = var93.hashCode();
      }

      var93 = this.capacity;
      int var23;
      if (var93 == null) {
         var23 = 0;
      } else {
         var23 = var93.hashCode();
      }

      var93 = this.className;
      int var24;
      if (var93 == null) {
         var24 = 0;
      } else {
         var24 = var93.hashCode();
      }

      var93 = this.region;
      int var25;
      if (var93 == null) {
         var25 = 0;
      } else {
         var25 = var93.hashCode();
      }

      var93 = this.genderName;
      int var26;
      if (var93 == null) {
         var26 = 0;
      } else {
         var26 = var93.hashCode();
      }

      var93 = this.deviceName;
      int var27;
      if (var93 == null) {
         var27 = 0;
      } else {
         var27 = var93.hashCode();
      }

      var93 = this.appVersion;
      int var28;
      if (var93 == null) {
         var28 = 0;
      } else {
         var28 = var93.hashCode();
      }

      int var71 = this.isLogined;
      int var70 = this.IS_LOGINED_YES;
      int var72 = this.IS_LOGINED_NO;
      var93 = this.invalidTime;
      int var29;
      if (var93 == null) {
         var29 = 0;
      } else {
         var29 = var93.hashCode();
      }

      var93 = this.systemLoginName;
      int var30;
      if (var93 == null) {
         var30 = 0;
      } else {
         var30 = var93.hashCode();
      }

      var93 = this.studentLoginName;
      int var31;
      if (var93 == null) {
         var31 = 0;
      } else {
         var31 = var93.hashCode();
      }

      var93 = this.InternetProtocol;
      int var32;
      if (var93 == null) {
         var32 = 0;
      } else {
         var32 = var93.hashCode();
      }

      var93 = this.companyProtocol;
      int var33;
      if (var93 == null) {
         var33 = 0;
      } else {
         var33 = var93.hashCode();
      }

      var93 = this.payProtocol;
      int var34;
      if (var93 == null) {
         var34 = 0;
      } else {
         var34 = var93.hashCode();
      }

      int var73 = this.paymentType;
      var93 = this.sendPriceId;
      int var35;
      if (var93 == null) {
         var35 = 0;
      } else {
         var35 = var93.hashCode();
      }

      int var75 = this.isSend;
      int var74 = this.studySection;
      var93 = this.portraitUrl;
      int var36;
      if (var93 == null) {
         var36 = 0;
      } else {
         var36 = var93.hashCode();
      }

      int var76 = this.isSendPayment;
      int var77 = this.repairStatus;
      var93 = this.repairContent;
      int var37;
      if (var93 == null) {
         var37 = 0;
      } else {
         var37 = var93.hashCode();
      }

      var93 = this.gradeInitTime;
      int var38;
      if (var93 == null) {
         var38 = 0;
      } else {
         var38 = var93.hashCode();
      }

      var93 = this.realGradeId;
      int var39;
      if (var93 == null) {
         var39 = 0;
      } else {
         var39 = var93.hashCode();
      }

      var93 = this.realGradeName;
      int var40;
      if (var93 == null) {
         var40 = 0;
      } else {
         var40 = var93.hashCode();
      }

      int var78 = this.reviewFlag;
      var93 = this.realSchoolName;
      int var41;
      if (var93 == null) {
         var41 = 0;
      } else {
         var41 = var93.hashCode();
      }

      int var83 = this.isCloseHttpDns;
      int var80 = this.isAllowSecurityQuestionLogin;
      int var82 = this.loginAnswerStatus;
      int var79 = this.isPadPay;
      int var85 = this.PAD_PAY_YES;
      int var84 = this.PAD_PAY_NO;
      int var81 = this.isChild;
      var93 = this.sendPaymentId;
      int var42;
      if (var93 == null) {
         var42 = 0;
      } else {
         var42 = var93.hashCode();
      }

      var93 = this.releaseChannel;
      int var43;
      if (var93 == null) {
         var43 = 0;
      } else {
         var43 = var93.hashCode();
      }

      var93 = this.mobile;
      int var44;
      if (var93 == null) {
         var44 = 0;
      } else {
         var44 = var93.hashCode();
      }

      int var86 = this.isExcitation;
      var93 = this.isRefuseStranger;
      int var45;
      if (var93 == null) {
         var45 = 0;
      } else {
         var45 = var93.hashCode();
      }

      int var87 = ExternalSyntheticBackport0.m(this.currentTime);
      int var88 = this.primary;
      var93 = this.power;
      int var46;
      if (var93 == null) {
         var46 = 0;
      } else {
         var46 = var93.hashCode();
      }

      var93 = this.chineseInvalidTime;
      int var47;
      if (var93 == null) {
         var47 = 0;
      } else {
         var47 = var93.hashCode();
      }

      int var49 = this.isInsure;
      byte var48 = (byte)var49;
      if (var49 != 0) {
         var48 = 1;
      }

      int var89 = this.engine;
      List var95 = this.agreementInfoList;
      if (var95 == null) {
         var49 = 0;
      } else {
         var49 = var95.hashCode();
      }

      int var90 = this.isChooseBasic;
      var93 = this.timeZoneId;
      int var50;
      if (var93 == null) {
         var50 = 0;
      } else {
         var50 = var93.hashCode();
      }

      var93 = this.countryCode;
      int var51;
      if (var93 == null) {
         var51 = 0;
      } else {
         var51 = var93.hashCode();
      }

      var93 = this.reservedInformation;
      int var52;
      if (var93 == null) {
         var52 = 0;
      } else {
         var52 = var93.hashCode();
      }

      var95 = this.productPowerVOS;
      int var53;
      if (var95 == null) {
         var53 = 0;
      } else {
         var53 = var95.hashCode();
      }

      var95 = this.blackFunctionSwitchStatus;
      int var54;
      if (var95 == null) {
         var54 = 0;
      } else {
         var54 = var95.hashCode();
      }

      int var91 = this.isShowPlan;
      int var92 = this.isShowHabitAlarm;
      var95 = this.renewalPopUpInfo;
      int var55;
      if (var95 == null) {
         var55 = 0;
      } else {
         var55 = var95.hashCode();
      }

      var93 = this.englishParentQrCodeUrl;
      int var56;
      if (var93 == null) {
         var56 = 0;
      } else {
         var56 = var93.hashCode();
      }

      var93 = this.audioVisualVersion;
      int var57;
      if (var93 == null) {
         var57 = 0;
      } else {
         var57 = var93.hashCode();
      }

      var93 = this.userChoiceLanguage;
      int var58;
      if (var93 == null) {
         var58 = 0;
      } else {
         var58 = var93.hashCode();
      }

      ArrayList var96 = this.regionalVersionList;
      int var59;
      if (var96 == null) {
         var59 = 0;
      } else {
         var59 = var96.hashCode();
      }

      Integer var97 = this.isSelectedVersion;
      int var60;
      if (var97 == null) {
         var60 = 0;
      } else {
         var60 = var97.hashCode();
      }

      var97 = this.registerSource;
      if (var97 != null) {
         var61 = var97.hashCode();
      }

      return ((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((var1 * 31 + var2) * 31 + var62) * 31 + var3) * 31 + var65) * 31 + var66) * 31 + var64) * 31 + var63) * 31 + var67) * 31 + var4) * 31 + var5) * 31 + var6) * 31 + var7) * 31 + var68) * 31 + var8) * 31 + var9) * 31 + var10) * 31 + var11) * 31 + var12) * 31 + var13) * 31 + var14) * 31 + var15) * 31 + var16) * 31 + var17) * 31 + var18) * 31 + var19) * 31 + var20) * 31 + var69) * 31 + var21) * 31 + var22) * 31 + var23) * 31 + var24) * 31 + var25) * 31 + var26) * 31 + var27) * 31 + var28) * 31 + var71) * 31 + var70) * 31 + var72) * 31 + var29) * 31 + var30) * 31 + var31) * 31 + var32) * 31 + var33) * 31 + var34) * 31 + var73) * 31 + var35) * 31 + var75) * 31 + var74) * 31 + var36) * 31 + var76) * 31 + var77) * 31 + var37) * 31 + var38) * 31 + var39) * 31 + var40) * 31 + var78) * 31 + var41) * 31 + var83) * 31 + var80) * 31 + var82) * 31 + var79) * 31 + var85) * 31 + var84) * 31 + var81) * 31 + var42) * 31 + var43) * 31 + var44) * 31 + var86) * 31 + var45) * 31 + var87) * 31 + var88) * 31 + var46) * 31 + var47) * 31 + var48) * 31 + var89) * 31 + var49) * 31 + var90) * 31 + var50) * 31 + var51) * 31 + var52) * 31 + var53) * 31 + var54) * 31 + var91) * 31 + var92) * 31 + var55) * 31 + var56) * 31 + var57) * 31 + var58) * 31 + var59) * 31 + var60) * 31 + var61;
   }

   public final int is4G() {
      return this.is4G;
   }

   public final int isAllowSecurityQuestionLogin() {
      return this.isAllowSecurityQuestionLogin;
   }

   public final int isChild() {
      return this.isChild;
   }

   public final int isChooseBasic() {
      return this.isChooseBasic;
   }

   public final int isCloseHttpDns() {
      return this.isCloseHttpDns;
   }

   public final int isExcitation() {
      return this.isExcitation;
   }

   public final boolean isInsure() {
      return this.isInsure;
   }

   public final int isLogined() {
      return this.isLogined;
   }

   public final int isPadPay() {
      return this.isPadPay;
   }

   public final String isRefuseStranger() {
      return this.isRefuseStranger;
   }

   public final Integer isSelectedVersion() {
      return this.isSelectedVersion;
   }

   public final int isSend() {
      return this.isSend;
   }

   public final int isSendPayment() {
      return this.isSendPayment;
   }

   public final int isShowHabitAlarm() {
      return this.isShowHabitAlarm;
   }

   public final int isShowPlan() {
      return this.isShowPlan;
   }

   public final int isValid() {
      return this.isValid;
   }

   public final void set4G(int var1) {
      this.is4G = var1;
   }

   public final void setAgreementInfoList(List<AgreementInfoList> var1) {
      this.agreementInfoList = var1;
   }

   public final void setAllowSecurityQuestionLogin(int var1) {
      this.isAllowSecurityQuestionLogin = var1;
   }

   public final void setAppVersion(String var1) {
      this.appVersion = var1;
   }

   public final void setAudioVisualVersion(String var1) {
      this.audioVisualVersion = var1;
   }

   public final void setBirthday(String var1) {
      this.birthday = var1;
   }

   public final void setBlackFunctionSwitchStatus(List<LoginSeaSwitchModel> var1) {
      this.blackFunctionSwitchStatus = var1;
   }

   public final void setCapacity(String var1) {
      this.capacity = var1;
   }

   public final void setChild(int var1) {
      this.isChild = var1;
   }

   public final void setChineseInvalidTime(String var1) {
      this.chineseInvalidTime = var1;
   }

   public final void setChooseBasic(int var1) {
      this.isChooseBasic = var1;
   }

   public final void setCityId(int var1) {
      this.cityId = var1;
   }

   public final void setClassName(String var1) {
      this.className = var1;
   }

   public final void setCloseHttpDns(int var1) {
      this.isCloseHttpDns = var1;
   }

   public final void setCompanyProtocol(String var1) {
      this.companyProtocol = var1;
   }

   public final void setCountryCode(String var1) {
      this.countryCode = var1;
   }

   public final void setCountyId(int var1) {
      this.countyId = var1;
   }

   public final void setCreateTime(String var1) {
      this.createTime = var1;
   }

   public final void setCurrentTime(long var1) {
      this.currentTime = var1;
   }

   public final void setDeviceName(String var1) {
      this.deviceName = var1;
   }

   public final void setDeviceNumber(String var1) {
      this.deviceNumber = var1;
   }

   public final void setEclassId(String var1) {
      this.eclassId = var1;
   }

   public final void setEngine(int var1) {
      this.engine = var1;
   }

   public final void setEnglishInvalidTime(String var1) {
      this.englishInvalidTime = var1;
   }

   public final void setEnglishParentQrCodeUrl(String var1) {
      this.englishParentQrCodeUrl = var1;
   }

   public final void setEquipmentModelId(String var1) {
      this.equipmentModelId = var1;
   }

   public final void setExcitation(int var1) {
      this.isExcitation = var1;
   }

   public final void setGender(String var1) {
      this.gender = var1;
   }

   public final void setGenderName(String var1) {
      this.genderName = var1;
   }

   public final void setGradeId(String var1) {
      this.gradeId = var1;
   }

   public final void setGradeInitTime(String var1) {
      this.gradeInitTime = var1;
   }

   public final void setHeaderPic(String var1) {
      this.headerPic = var1;
   }

   public final void setIS_LOGINED_NO(int var1) {
      this.IS_LOGINED_NO = var1;
   }

   public final void setIS_LOGINED_YES(int var1) {
      this.IS_LOGINED_YES = var1;
   }

   public final void setInsure(boolean var1) {
      this.isInsure = var1;
   }

   public final void setInternetProtocol(String var1) {
      this.InternetProtocol = var1;
   }

   public final void setInvalidTime(String var1) {
      this.invalidTime = var1;
   }

   public final void setLastRepair(String var1) {
      this.lastRepair = var1;
   }

   public final void setLoginAnswerStatus(int var1) {
      this.loginAnswerStatus = var1;
   }

   public final void setLoginPwd(String var1) {
      this.loginPwd = var1;
   }

   public final void setLogined(int var1) {
      this.isLogined = var1;
   }

   public final void setMail(String var1) {
      this.mail = var1;
   }

   public final void setMobile(String var1) {
      this.mobile = var1;
   }

   public final void setNewChineseStudentId(long var1) {
      this.newChineseStudentId = var1;
   }

   public final void setPAD_PAY_NO(int var1) {
      this.PAD_PAY_NO = var1;
   }

   public final void setPAD_PAY_YES(int var1) {
      this.PAD_PAY_YES = var1;
   }

   public final void setPadPay(int var1) {
      this.isPadPay = var1;
   }

   public final void setPayProtocol(String var1) {
      this.payProtocol = var1;
   }

   public final void setPaymentModeId(String var1) {
      this.paymentModeId = var1;
   }

   public final void setPaymentType(int var1) {
      this.paymentType = var1;
   }

   public final void setPhoneNumber(String var1) {
      this.phoneNumber = var1;
   }

   public final void setPortraitUrl(String var1) {
      this.portraitUrl = var1;
   }

   public final void setPower(String var1) {
      this.power = var1;
   }

   public final void setPrimary(int var1) {
      this.primary = var1;
   }

   public final void setProductPowerVOS(List<ProductPowerVOSBean> var1) {
      this.productPowerVOS = var1;
   }

   public final void setProvinceId(int var1) {
      this.provinceId = var1;
   }

   public final void setQuestionId(String var1) {
      this.questionId = var1;
   }

   public final void setRealGradeId(String var1) {
      this.realGradeId = var1;
   }

   public final void setRealGradeName(String var1) {
      this.realGradeName = var1;
   }

   public final void setRealSchoolName(String var1) {
      this.realSchoolName = var1;
   }

   public final void setRefuseStranger(String var1) {
      this.isRefuseStranger = var1;
   }

   public final void setRegion(String var1) {
      this.region = var1;
   }

   public final void setRegionalVersionList(ArrayList<RegionalVersionBean> var1) {
      this.regionalVersionList = var1;
   }

   public final void setRegisterSource(Integer var1) {
      this.registerSource = var1;
   }

   public final void setReleaseChannel(String var1) {
      this.releaseChannel = var1;
   }

   public final void setRemarks(String var1) {
      this.remarks = var1;
   }

   public final void setRenewalPopUpInfo(List<RenewalPopUpInfoBean> var1) {
      this.renewalPopUpInfo = var1;
   }

   public final void setRepairContent(String var1) {
      this.repairContent = var1;
   }

   public final void setRepairStatus(int var1) {
      this.repairStatus = var1;
   }

   public final void setReservedInformation(String var1) {
      this.reservedInformation = var1;
   }

   public final void setReviewFlag(int var1) {
      this.reviewFlag = var1;
   }

   public final void setSchoolId(String var1) {
      this.schoolId = var1;
   }

   public final void setSelectedVersion(Integer var1) {
      this.isSelectedVersion = var1;
   }

   public final void setSend(int var1) {
      this.isSend = var1;
   }

   public final void setSendPayment(int var1) {
      this.isSendPayment = var1;
   }

   public final void setSendPaymentId(String var1) {
      this.sendPaymentId = var1;
   }

   public final void setSendPriceId(String var1) {
      this.sendPriceId = var1;
   }

   public final void setStudentId(long var1) {
      this.studentId = var1;
   }

   public final void setStudentLoginName(String var1) {
      this.studentLoginName = var1;
   }

   public final void setStudentName(String var1) {
      this.studentName = var1;
   }

   public final void setStudentNumber(String var1) {
      this.studentNumber = var1;
   }

   public final void setStudentType(int var1) {
      this.studentType = var1;
   }

   public final void setStudySection(int var1) {
      this.studySection = var1;
   }

   public final void setSystemLoginName(String var1) {
      this.systemLoginName = var1;
   }

   public final void setTimeZoneId(String var1) {
      this.timeZoneId = var1;
   }

   public final void setTokenVo(TokenInfoBean var1) {
      this.tokenVo = var1;
   }

   public final void setTownshipId(String var1) {
      this.townshipId = var1;
   }

   public final void setUpdateTime(String var1) {
      this.updateTime = var1;
   }

   public final void setUserChoiceLanguage(String var1) {
      this.userChoiceLanguage = var1;
   }

   public final void setValid(int var1) {
      this.isValid = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("LoginBean(createTime=");
      var1.append(this.createTime);
      var1.append(", updateTime=");
      var1.append(this.updateTime);
      var1.append(", isValid=");
      var1.append(this.isValid);
      var1.append(", remarks=");
      var1.append(this.remarks);
      var1.append(", studentId=");
      var1.append(this.studentId);
      var1.append(", newChineseStudentId=");
      var1.append(this.newChineseStudentId);
      var1.append(", provinceId=");
      var1.append(this.provinceId);
      var1.append(", cityId=");
      var1.append(this.cityId);
      var1.append(", countyId=");
      var1.append(this.countyId);
      var1.append(", townshipId=");
      var1.append(this.townshipId);
      var1.append(", schoolId=");
      var1.append(this.schoolId);
      var1.append(", gradeId=");
      var1.append(this.gradeId);
      var1.append(", eclassId=");
      var1.append(this.eclassId);
      var1.append(", is4G=");
      var1.append(this.is4G);
      var1.append(", paymentModeId=");
      var1.append(this.paymentModeId);
      var1.append(", equipmentModelId=");
      var1.append(this.equipmentModelId);
      var1.append(", studentNumber=");
      var1.append(this.studentNumber);
      var1.append(", englishInvalidTime=");
      var1.append(this.englishInvalidTime);
      var1.append(", loginPwd=");
      var1.append(this.loginPwd);
      var1.append(", lastRepair=");
      var1.append(this.lastRepair);
      var1.append(", studentName=");
      var1.append(this.studentName);
      var1.append(", headerPic=");
      var1.append(this.headerPic);
      var1.append(", birthday=");
      var1.append(this.birthday);
      var1.append(", phoneNumber=");
      var1.append(this.phoneNumber);
      var1.append(", gender=");
      var1.append(this.gender);
      var1.append(", tokenVo=");
      var1.append(this.tokenVo);
      var1.append(", mail=");
      var1.append(this.mail);
      var1.append(", studentType=");
      var1.append(this.studentType);
      var1.append(", questionId=");
      var1.append(this.questionId);
      var1.append(", deviceNumber=");
      var1.append(this.deviceNumber);
      var1.append(", capacity=");
      var1.append(this.capacity);
      var1.append(", className=");
      var1.append(this.className);
      var1.append(", region=");
      var1.append(this.region);
      var1.append(", genderName=");
      var1.append(this.genderName);
      var1.append(", deviceName=");
      var1.append(this.deviceName);
      var1.append(", appVersion=");
      var1.append(this.appVersion);
      var1.append(", isLogined=");
      var1.append(this.isLogined);
      var1.append(", IS_LOGINED_YES=");
      var1.append(this.IS_LOGINED_YES);
      var1.append(", IS_LOGINED_NO=");
      var1.append(this.IS_LOGINED_NO);
      var1.append(", invalidTime=");
      var1.append(this.invalidTime);
      var1.append(", systemLoginName=");
      var1.append(this.systemLoginName);
      var1.append(", studentLoginName=");
      var1.append(this.studentLoginName);
      var1.append(", InternetProtocol=");
      var1.append(this.InternetProtocol);
      var1.append(", companyProtocol=");
      var1.append(this.companyProtocol);
      var1.append(", payProtocol=");
      var1.append(this.payProtocol);
      var1.append(", paymentType=");
      var1.append(this.paymentType);
      var1.append(", sendPriceId=");
      var1.append(this.sendPriceId);
      var1.append(", isSend=");
      var1.append(this.isSend);
      var1.append(", studySection=");
      var1.append(this.studySection);
      var1.append(", portraitUrl=");
      var1.append(this.portraitUrl);
      var1.append(", isSendPayment=");
      var1.append(this.isSendPayment);
      var1.append(", repairStatus=");
      var1.append(this.repairStatus);
      var1.append(", repairContent=");
      var1.append(this.repairContent);
      var1.append(", gradeInitTime=");
      var1.append(this.gradeInitTime);
      var1.append(", realGradeId=");
      var1.append(this.realGradeId);
      var1.append(", realGradeName=");
      var1.append(this.realGradeName);
      var1.append(", reviewFlag=");
      var1.append(this.reviewFlag);
      var1.append(", realSchoolName=");
      var1.append(this.realSchoolName);
      var1.append(", isCloseHttpDns=");
      var1.append(this.isCloseHttpDns);
      var1.append(", isAllowSecurityQuestionLogin=");
      var1.append(this.isAllowSecurityQuestionLogin);
      var1.append(", loginAnswerStatus=");
      var1.append(this.loginAnswerStatus);
      var1.append(", isPadPay=");
      var1.append(this.isPadPay);
      var1.append(", PAD_PAY_YES=");
      var1.append(this.PAD_PAY_YES);
      var1.append(", PAD_PAY_NO=");
      var1.append(this.PAD_PAY_NO);
      var1.append(", isChild=");
      var1.append(this.isChild);
      var1.append(", sendPaymentId=");
      var1.append(this.sendPaymentId);
      var1.append(", releaseChannel=");
      var1.append(this.releaseChannel);
      var1.append(", mobile=");
      var1.append(this.mobile);
      var1.append(", isExcitation=");
      var1.append(this.isExcitation);
      var1.append(", isRefuseStranger=");
      var1.append(this.isRefuseStranger);
      var1.append(", currentTime=");
      var1.append(this.currentTime);
      var1.append(", primary=");
      var1.append(this.primary);
      var1.append(", power=");
      var1.append(this.power);
      var1.append(", chineseInvalidTime=");
      var1.append(this.chineseInvalidTime);
      var1.append(", isInsure=");
      var1.append(this.isInsure);
      var1.append(", engine=");
      var1.append(this.engine);
      var1.append(", agreementInfoList=");
      var1.append(this.agreementInfoList);
      var1.append(", isChooseBasic=");
      var1.append(this.isChooseBasic);
      var1.append(", timeZoneId=");
      var1.append(this.timeZoneId);
      var1.append(", countryCode=");
      var1.append(this.countryCode);
      var1.append(", reservedInformation=");
      var1.append(this.reservedInformation);
      var1.append(", productPowerVOS=");
      var1.append(this.productPowerVOS);
      var1.append(", blackFunctionSwitchStatus=");
      var1.append(this.blackFunctionSwitchStatus);
      var1.append(", isShowPlan=");
      var1.append(this.isShowPlan);
      var1.append(", isShowHabitAlarm=");
      var1.append(this.isShowHabitAlarm);
      var1.append(", renewalPopUpInfo=");
      var1.append(this.renewalPopUpInfo);
      var1.append(", englishParentQrCodeUrl=");
      var1.append(this.englishParentQrCodeUrl);
      var1.append(", audioVisualVersion=");
      var1.append(this.audioVisualVersion);
      var1.append(", userChoiceLanguage=");
      var1.append(this.userChoiceLanguage);
      var1.append(", regionalVersionList=");
      var1.append(this.regionalVersionList);
      var1.append(", isSelectedVersion=");
      var1.append(this.isSelectedVersion);
      var1.append(", registerSource=");
      var1.append(this.registerSource);
      var1.append(')');
      return var1.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "parcel");
      var1.writeString(this.createTime);
      var1.writeString(this.updateTime);
      var1.writeInt(this.isValid);
      var1.writeString(this.remarks);
      var1.writeLong(this.studentId);
      var1.writeLong(this.newChineseStudentId);
      var1.writeInt(this.provinceId);
      var1.writeInt(this.cityId);
      var1.writeInt(this.countyId);
      var1.writeString(this.townshipId);
      var1.writeString(this.schoolId);
      var1.writeString(this.gradeId);
      var1.writeString(this.eclassId);
      var1.writeInt(this.is4G);
      var1.writeString(this.paymentModeId);
      var1.writeString(this.equipmentModelId);
      var1.writeString(this.studentNumber);
      var1.writeString(this.englishInvalidTime);
      var1.writeString(this.loginPwd);
      var1.writeString(this.lastRepair);
      var1.writeString(this.studentName);
      var1.writeString(this.headerPic);
      var1.writeString(this.birthday);
      var1.writeString(this.phoneNumber);
      var1.writeString(this.gender);
      var1.writeParcelable((Parcelable)this.tokenVo, var2);
      var1.writeString(this.mail);
      var1.writeInt(this.studentType);
      var1.writeString(this.questionId);
      var1.writeString(this.deviceNumber);
      var1.writeString(this.capacity);
      var1.writeString(this.className);
      var1.writeString(this.region);
      var1.writeString(this.genderName);
      var1.writeString(this.deviceName);
      var1.writeString(this.appVersion);
      var1.writeInt(this.isLogined);
      var1.writeInt(this.IS_LOGINED_YES);
      var1.writeInt(this.IS_LOGINED_NO);
      var1.writeString(this.invalidTime);
      var1.writeString(this.systemLoginName);
      var1.writeString(this.studentLoginName);
      var1.writeString(this.InternetProtocol);
      var1.writeString(this.companyProtocol);
      var1.writeString(this.payProtocol);
      var1.writeInt(this.paymentType);
      var1.writeString(this.sendPriceId);
      var1.writeInt(this.isSend);
      var1.writeInt(this.studySection);
      var1.writeString(this.portraitUrl);
      var1.writeInt(this.isSendPayment);
      var1.writeInt(this.repairStatus);
      var1.writeString(this.repairContent);
      var1.writeString(this.gradeInitTime);
      var1.writeString(this.realGradeId);
      var1.writeString(this.realGradeName);
      var1.writeInt(this.reviewFlag);
      var1.writeString(this.realSchoolName);
      var1.writeInt(this.isCloseHttpDns);
      var1.writeInt(this.isAllowSecurityQuestionLogin);
      var1.writeInt(this.loginAnswerStatus);
      var1.writeInt(this.isPadPay);
      var1.writeInt(this.PAD_PAY_YES);
      var1.writeInt(this.PAD_PAY_NO);
      var1.writeInt(this.isChild);
      var1.writeString(this.sendPaymentId);
      var1.writeString(this.releaseChannel);
      var1.writeString(this.mobile);
      var1.writeInt(this.isExcitation);
      var1.writeString(this.isRefuseStranger);
      var1.writeLong(this.currentTime);
      var1.writeInt(this.primary);
      var1.writeString(this.power);
      var1.writeString(this.chineseInvalidTime);
      var1.writeByte(this.isInsure);
      var1.writeInt(this.engine);
      var1.writeTypedList(this.agreementInfoList);
      var1.writeInt(this.isChooseBasic);
      var1.writeString(this.timeZoneId);
      var1.writeString(this.countryCode);
      var1.writeString(this.reservedInformation);
      var1.writeTypedList(this.productPowerVOS);
      var1.writeTypedList(this.blackFunctionSwitchStatus);
      var1.writeInt(this.isShowPlan);
      var1.writeInt(this.isShowHabitAlarm);
      var1.writeTypedList(this.renewalPopUpInfo);
      var1.writeString(this.englishParentQrCodeUrl);
      var1.writeString(this.audioVisualVersion);
      var1.writeString(this.userChoiceLanguage);
      var1.writeTypedList((List)this.regionalVersionList);
      Integer var4 = this.isSelectedVersion;
      byte var3 = 1;
      if (var4 != null) {
         var2 = var4;
      } else {
         var2 = 1;
      }

      var1.writeInt(var2);
      var4 = this.registerSource;
      var2 = var3;
      if (var4 != null) {
         var2 = var4;
      }

      var1.writeInt(var2);
   }

   @Metadata(
      d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"},
      d2 = {"Lcom/tpln/desktop_login/bean/LoginBean$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/tpln/desktop_login/bean/LoginBean;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/tpln/desktop_login/bean/LoginBean;", "desktop_login_release"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class CREATOR implements Parcelable.Creator<LoginBean> {
      private CREATOR() {
      }

      // $FF: synthetic method
      public CREATOR(DefaultConstructorMarker var1) {
         this();
      }

      public LoginBean createFromParcel(Parcel var1) {
         Intrinsics.checkNotNullParameter(var1, "parcel");
         return new LoginBean(var1);
      }

      public LoginBean[] newArray(int var1) {
         return new LoginBean[var1];
      }
   }
}
