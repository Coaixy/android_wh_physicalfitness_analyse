package com.angcyo.tablayout;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.TextView;
import androidx.core.view.GestureDetectorCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.fasterxml.jackson.core.JsonPointer;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.igexin.push.core.b;
import com.kuaishou.weapon.p0.t;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0098\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001:\u0002°\u0002B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u001a\u0010Ì\u0001\u001a\u00030Í\u00012\u0007\u0010Î\u0001\u001a\u00020\b2\u0007\u0010Ï\u0001\u001a\u00020\bJ\u0007\u0010Ð\u0001\u001a\u00020\bJ\u0007\u0010Ñ\u0001\u001a\u00020\bJ\b\u0010Ò\u0001\u001a\u00030Í\u0001J\u0012\u0010Ó\u0001\u001a\u00030Í\u00012\b\u0010\u0093\u0001\u001a\u00030Ô\u0001J\u001a\u0010Õ\u0001\u001a\u00030Í\u00012\u0007\u0010\u0087\u0001\u001a\u00020\b2\u0007\u0010Ö\u0001\u001a\u00020BJ\n\u0010×\u0001\u001a\u00030Í\u0001H\u0016J(\u0010Ø\u0001\u001a\u00030Í\u00012\u001e\b\u0002\u0010Ù\u0001\u001a\u0017\u0012\u0005\u0012\u00030Æ\u0001\u0012\u0005\u0012\u00030Í\u00010Ú\u0001¢\u0006\u0003\bÛ\u0001J\u0014\u0010Ü\u0001\u001a\u00030Í\u00012\b\u0010Ý\u0001\u001a\u00030Þ\u0001H\u0016J&\u0010ß\u0001\u001a\u00020B2\b\u0010Ý\u0001\u001a\u00030Þ\u00012\u0007\u0010\u0084\u0001\u001a\u00020>2\b\u0010à\u0001\u001a\u00030Á\u0001H\u0014J\n\u0010á\u0001\u001a\u00030â\u0001H\u0014J\u0015\u0010ã\u0001\u001a\u00030â\u00012\t\u0010ä\u0001\u001a\u0004\u0018\u00010\u0005H\u0016J\u0016\u0010ã\u0001\u001a\u00030â\u00012\n\u0010å\u0001\u001a\u0005\u0018\u00010â\u0001H\u0014J\u0011\u0010æ\u0001\u001a\u00030\u0088\u00012\u0007\u0010\u0087\u0001\u001a\u00020\bJ\u0007\u0010ç\u0001\u001a\u00020BJ5\u0010è\u0001\u001a\u00030Í\u00012\u0007\u0010é\u0001\u001a\u00020B2\u0007\u0010ê\u0001\u001a\u00020\b2\u0007\u0010ë\u0001\u001a\u00020\b2\u0007\u0010ì\u0001\u001a\u00020\b2\u0007\u0010í\u0001\u001a\u00020\bJ5\u0010î\u0001\u001a\u00030Í\u00012\u0007\u0010é\u0001\u001a\u00020B2\u0007\u0010ê\u0001\u001a\u00020\b2\u0007\u0010ë\u0001\u001a\u00020\b2\u0007\u0010ì\u0001\u001a\u00020\b2\u0007\u0010í\u0001\u001a\u00020\bJ\u001a\u0010ï\u0001\u001a\u00030Í\u00012\u0007\u0010ð\u0001\u001a\u00020\b2\u0007\u0010ñ\u0001\u001a\u00020\bJ\u001a\u0010ò\u0001\u001a\u00030Í\u00012\u0007\u0010ð\u0001\u001a\u00020\b2\u0007\u0010ñ\u0001\u001a\u00020\bJ\u0099\u0001\u0010ó\u0001\u001a\u00030Í\u00012\u001e\b\u0002\u0010Ù\u0001\u001a\u0017\u0012\u0005\u0012\u00030Æ\u0001\u0012\u0005\u0012\u00030Í\u00010Ú\u0001¢\u0006\u0003\bÛ\u00012o\u0010ô\u0001\u001aj\u0012\u0016\u0012\u00140\b¢\u0006\u000f\b\u0082\u0001\u0012\n\b\u0083\u0001\u0012\u0005\b\b(Î\u0001\u0012\u0016\u0012\u00140\b¢\u0006\u000f\b\u0082\u0001\u0012\n\b\u0083\u0001\u0012\u0005\b\b(Ï\u0001\u0012\u0016\u0012\u00140B¢\u0006\u000f\b\u0082\u0001\u0012\n\b\u0083\u0001\u0012\u0005\b\b(ö\u0001\u0012\u0016\u0012\u00140B¢\u0006\u000f\b\u0082\u0001\u0012\n\b\u0083\u0001\u0012\u0005\b\b(÷\u0001\u0012\u0005\u0012\u00030Í\u00010õ\u0001J\n\u0010ø\u0001\u001a\u00030Í\u0001H\u0014J\n\u0010ù\u0001\u001a\u00030Í\u0001H\u0014J\u0014\u0010ú\u0001\u001a\u00030Í\u00012\b\u0010Ý\u0001\u001a\u00030Þ\u0001H\u0014J\n\u0010û\u0001\u001a\u00030Í\u0001H\u0014J\u0014\u0010ü\u0001\u001a\u00030Í\u00012\b\u0010ý\u0001\u001a\u00030Ô\u0001H\u0016J\u0013\u0010þ\u0001\u001a\u00020B2\b\u0010ÿ\u0001\u001a\u00030\u0080\u0002H\u0016J7\u0010\u0081\u0002\u001a\u00030Í\u00012\u0007\u0010é\u0001\u001a\u00020B2\u0007\u0010ê\u0001\u001a\u00020\b2\u0007\u0010ë\u0001\u001a\u00020\b2\u0007\u0010ì\u0001\u001a\u00020\b2\u0007\u0010í\u0001\u001a\u00020\bH\u0014J\u001c\u0010\u0082\u0002\u001a\u00030Í\u00012\u0007\u0010ð\u0001\u001a\u00020\b2\u0007\u0010ñ\u0001\u001a\u00020\bH\u0014J\u0011\u0010\u0083\u0002\u001a\u00030Í\u00012\u0007\u0010\u0084\u0002\u001a\u00020\bJ$\u0010\u0085\u0002\u001a\u00030Í\u00012\u0007\u0010\u0086\u0002\u001a\u00020\b2\b\u0010\u0087\u0002\u001a\u00030Ô\u00012\u0007\u0010\u0088\u0002\u001a\u00020\bJ\u0011\u0010\u0089\u0002\u001a\u00030Í\u00012\u0007\u0010\u0086\u0002\u001a\u00020\bJ\u0016\u0010\u008a\u0002\u001a\u00030Í\u00012\n\u0010\u0084\u0002\u001a\u0005\u0018\u00010\u008b\u0002H\u0014J\u0013\u0010\u008c\u0002\u001a\u00030Í\u00012\u0007\u0010\u008d\u0002\u001a\u00020\bH\u0016J\f\u0010\u008e\u0002\u001a\u0005\u0018\u00010\u008b\u0002H\u0014J\u0013\u0010\u008f\u0002\u001a\u00020B2\b\u0010\u0090\u0002\u001a\u00030Ô\u0001H\u0016J.\u0010\u0091\u0002\u001a\u00030Í\u00012\u0007\u0010\u0092\u0002\u001a\u00020\b2\u0007\u0010\u0093\u0002\u001a\u00020\b2\u0007\u0010\u0094\u0002\u001a\u00020\b2\u0007\u0010\u0095\u0002\u001a\u00020\bH\u0014J\u0013\u0010\u0096\u0002\u001a\u00020B2\b\u0010\u0097\u0002\u001a\u00030\u0080\u0002H\u0016J\u0015\u0010\u0098\u0002\u001a\u00030Í\u00012\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010>H\u0016J\u0015\u0010\u0099\u0002\u001a\u00030Í\u00012\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010>H\u0016J\b\u0010\u009a\u0002\u001a\u00030Í\u0001J\u001c\u0010\u009b\u0002\u001a\u00030Í\u00012\u0007\u0010\u009c\u0002\u001a\u00020\b2\u0007\u0010\u009d\u0002\u001a\u00020\bH\u0016J'\u0010\u009e\u0002\u001a\u00030Í\u00012\u0007\u0010\u0087\u0001\u001a\u00020\b2\t\b\u0002\u0010\u009f\u0002\u001a\u00020B2\t\b\u0002\u0010÷\u0001\u001a\u00020BJ4\u0010Ê\u0001\u001a\u00030Í\u00012\n\b\u0002\u0010Ù\u0001\u001a\u00030Æ\u00012\u001e\b\u0002\u0010 \u0002\u001a\u0017\u0012\u0005\u0012\u00030Æ\u0001\u0012\u0005\u0012\u00030Í\u00010Ú\u0001¢\u0006\u0003\bÛ\u0001J\u0011\u0010¡\u0002\u001a\u00030Í\u00012\u0007\u0010¢\u0002\u001a\u000201J#\u0010£\u0002\u001a\u00030Í\u00012\u0007\u0010ý\u0001\u001a\u00020\b2\u0007\u0010¤\u0002\u001a\u00020\b2\u0007\u0010¥\u0002\u001a\u00020\bJ\u0011\u0010¦\u0002\u001a\u00030Í\u00012\u0007\u0010§\u0002\u001a\u00020\bJ/\u0010¨\u0002\u001a\u00030Í\u00012\u0007\u0010\u0087\u0001\u001a\u00020\b2\u001c\u0010Ù\u0001\u001a\u0017\u0012\u0005\u0012\u00030\u0088\u0001\u0012\u0005\u0012\u00030Í\u00010Ú\u0001¢\u0006\u0003\bÛ\u0001J\u001d\u0010¨\u0002\u001a\u00030Í\u00012\u0007\u0010\u0087\u0001\u001a\u00020\b2\n\u0010©\u0002\u001a\u0005\u0018\u00010ª\u0002J\n\u0010«\u0002\u001a\u00030Í\u0001H\u0016J\u0013\u0010¬\u0002\u001a\u00020B2\b\u0010\u00ad\u0002\u001a\u00030£\u0001H\u0014J\u001e\u0010®\u0002\u001a\u00030Í\u0001*\u00030Þ\u00012\u000f\u0010ô\u0001\u001a\n\u0012\u0005\u0012\u00030Í\u00010¯\u0002R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001b\u0010\r\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\fR\u001a\u0010\u0016\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\n\"\u0004\b\u0018\u0010\fR\u001a\u0010\u0019\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\n\"\u0004\b\u001b\u0010\fR\u001a\u0010\u001c\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\n\"\u0004\b\u001e\u0010\fR\u001b\u0010\u001f\u001a\u00020 8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0012\u001a\u0004\b!\u0010\"R\u001b\u0010$\u001a\u00020%8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u0012\u001a\u0004\b&\u0010'R\u0011\u0010)\u001a\u00020*¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u001a\u0010-\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\n\"\u0004\b/\u0010\fR\u001c\u00100\u001a\u0004\u0018\u000101X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001a\u00106\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\n\"\u0004\b8\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0011\u0010;\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b<\u0010\nR\u0013\u0010=\u001a\u0004\u0018\u00010>8F¢\u0006\u0006\u001a\u0004\b?\u0010@R\u001a\u0010A\u001a\u00020BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001a\u0010G\u001a\u00020BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010D\"\u0004\bI\u0010FR\u001a\u0010J\u001a\u00020BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010D\"\u0004\bL\u0010FR\u001a\u0010M\u001a\u00020BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010D\"\u0004\bO\u0010FR\u001a\u0010P\u001a\u00020BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010D\"\u0004\bR\u0010FR\u001b\u0010S\u001a\u00020T8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bW\u0010\u0012\u001a\u0004\bU\u0010VR\u0011\u0010X\u001a\u00020B8F¢\u0006\u0006\u001a\u0004\bX\u0010DR\u0011\u0010Y\u001a\u00020B8F¢\u0006\u0006\u001a\u0004\bY\u0010DR\u001a\u0010Z\u001a\u00020BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010D\"\u0004\b\\\u0010FR\u001a\u0010]\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010\n\"\u0004\b_\u0010\fR\u001a\u0010`\u001a\u00020BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010D\"\u0004\bb\u0010FR\u001c\u0010c\u001a\u0004\u0018\u00010dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\u001a\u0010i\u001a\u00020BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010D\"\u0004\bk\u0010FR\u001a\u0010l\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u0010\n\"\u0004\bn\u0010\fR\u001a\u0010o\u001a\u00020BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u0010D\"\u0004\bq\u0010FR\u0011\u0010r\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\bs\u0010\nR\u0011\u0010t\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\bu\u0010\nR\u0011\u0010v\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\bw\u0010\nR\u0011\u0010x\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\by\u0010\nR\u0011\u0010z\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b{\u0010\nR\u0011\u0010|\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b}\u0010\nR\u0011\u0010~\u001a\u00020B8F¢\u0006\u0006\u001a\u0004\b\u007f\u0010DRr\u0010\u0080\u0001\u001aU\u0012\u0016\u0012\u00140>¢\u0006\u000f\b\u0082\u0001\u0012\n\b\u0083\u0001\u0012\u0005\b\b(\u0084\u0001\u0012\u0017\u0012\u00150\u0085\u0001¢\u0006\u000f\b\u0082\u0001\u0012\n\b\u0083\u0001\u0012\u0005\b\b(\u0086\u0001\u0012\u0016\u0012\u00140\b¢\u0006\u000f\b\u0082\u0001\u0012\n\b\u0083\u0001\u0012\u0005\b\b(\u0087\u0001\u0012\u0007\u0012\u0005\u0018\u00010\u0088\u00010\u0081\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001d\u0010\u008d\u0001\u001a\u00020\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008e\u0001\u0010\n\"\u0005\b\u008f\u0001\u0010\fR\u001d\u0010\u0090\u0001\u001a\u00020\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0091\u0001\u0010\n\"\u0005\b\u0092\u0001\u0010\fR0\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0085\u00012\n\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0085\u0001@FX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R\"\u0010\u0098\u0001\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0005\u0012\u00030\u0088\u00010\u0099\u0001¢\u0006\n\n\u0000\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R0\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009c\u00012\n\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u009c\u0001@FX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R\"\u0010¢\u0001\u001a\u0005\u0018\u00010£\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R\u001d\u0010¨\u0001\u001a\u00020\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b©\u0001\u0010\n\"\u0005\bª\u0001\u0010\fR0\u0010¬\u0001\u001a\u0005\u0018\u00010«\u00012\n\u0010\u0093\u0001\u001a\u0005\u0018\u00010«\u0001@FX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u00ad\u0001\u0010®\u0001\"\u0006\b¯\u0001\u0010°\u0001R\u001d\u0010±\u0001\u001a\u00020BX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b²\u0001\u0010D\"\u0005\b³\u0001\u0010FR0\u0010µ\u0001\u001a\u0005\u0018\u00010´\u00012\n\u0010\u0093\u0001\u001a\u0005\u0018\u00010´\u0001@FX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010¹\u0001R,\u0010»\u0001\u001a\u00030º\u00012\b\u0010\u0093\u0001\u001a\u00030º\u0001@FX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¼\u0001\u0010½\u0001\"\u0006\b¾\u0001\u0010¿\u0001R \u0010À\u0001\u001a\u00030Á\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÂ\u0001\u0010Ã\u0001\"\u0006\bÄ\u0001\u0010Å\u0001R0\u0010Ç\u0001\u001a\u0005\u0018\u00010Æ\u00012\n\u0010\u0093\u0001\u001a\u0005\u0018\u00010Æ\u0001@FX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÈ\u0001\u0010É\u0001\"\u0006\bÊ\u0001\u0010Ë\u0001¨\u0006±\u0002"}, d2 = {"Lcom/angcyo/tablayout/DslTabLayout;", "Landroid/view/ViewGroup;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "_childAllWidthSum", "", "get_childAllWidthSum", "()I", "set_childAllWidthSum", "(I)V", "_gestureDetector", "Landroidx/core/view/GestureDetectorCompat;", "get_gestureDetector", "()Landroidx/core/view/GestureDetectorCompat;", "_gestureDetector$delegate", "Lkotlin/Lazy;", "_layoutDirection", "get_layoutDirection", "set_layoutDirection", "_maxConvexHeight", "get_maxConvexHeight", "set_maxConvexHeight", "_maxFlingVelocity", "get_maxFlingVelocity", "set_maxFlingVelocity", "_minFlingVelocity", "get_minFlingVelocity", "set_minFlingVelocity", "_overScroller", "Landroid/widget/OverScroller;", "get_overScroller", "()Landroid/widget/OverScroller;", "_overScroller$delegate", "_scrollAnimator", "Landroid/animation/ValueAnimator;", "get_scrollAnimator", "()Landroid/animation/ValueAnimator;", "_scrollAnimator$delegate", "_tempRect", "Landroid/graphics/Rect;", "get_tempRect", "()Landroid/graphics/Rect;", "_touchSlop", "get_touchSlop", "set_touchSlop", "_viewPagerDelegate", "Lcom/angcyo/tablayout/ViewPagerDelegate;", "get_viewPagerDelegate", "()Lcom/angcyo/tablayout/ViewPagerDelegate;", "set_viewPagerDelegate", "(Lcom/angcyo/tablayout/ViewPagerDelegate;)V", "_viewPagerScrollState", "get_viewPagerScrollState", "set_viewPagerScrollState", "getAttributeSet", "()Landroid/util/AttributeSet;", "currentItemIndex", "getCurrentItemIndex", "currentItemView", "Landroid/view/View;", "getCurrentItemView", "()Landroid/view/View;", "drawBadge", "", "getDrawBadge", "()Z", "setDrawBadge", "(Z)V", "drawBorder", "getDrawBorder", "setDrawBorder", "drawDivider", "getDrawDivider", "setDrawDivider", "drawHighlight", "getDrawHighlight", "setDrawHighlight", "drawIndicator", "getDrawIndicator", "setDrawIndicator", "dslSelector", "Lcom/angcyo/tablayout/DslSelector;", "getDslSelector", "()Lcom/angcyo/tablayout/DslSelector;", "dslSelector$delegate", "isAnimatorStart", "isLayoutRtl", "itemAutoEquWidth", "getItemAutoEquWidth", "setItemAutoEquWidth", "itemDefaultHeight", "getItemDefaultHeight", "setItemDefaultHeight", "itemEnableSelector", "getItemEnableSelector", "setItemEnableSelector", "itemEquWidthCountRange", "Lkotlin/ranges/IntRange;", "getItemEquWidthCountRange", "()Lkotlin/ranges/IntRange;", "setItemEquWidthCountRange", "(Lkotlin/ranges/IntRange;)V", "itemIsEquWidth", "getItemIsEquWidth", "setItemIsEquWidth", "itemWidth", "getItemWidth", "setItemWidth", "layoutScrollAnim", "getLayoutScrollAnim", "setLayoutScrollAnim", "maxHeight", "getMaxHeight", "maxScrollX", "getMaxScrollX", "maxScrollY", "getMaxScrollY", "maxWidth", "getMaxWidth", "minScrollX", "getMinScrollX", "minScrollY", "getMinScrollY", "needScroll", "getNeedScroll", "onTabBadgeConfig", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "child", "Lcom/angcyo/tablayout/DslTabBadge;", "tabBadge", "index", "Lcom/angcyo/tablayout/TabBadgeConfig;", "getOnTabBadgeConfig", "()Lkotlin/jvm/functions/Function3;", "setOnTabBadgeConfig", "(Lkotlin/jvm/functions/Function3;)V", "orientation", "getOrientation", "setOrientation", "scrollAnimDuration", "getScrollAnimDuration", "setScrollAnimDuration", "value", "getTabBadge", "()Lcom/angcyo/tablayout/DslTabBadge;", "setTabBadge", "(Lcom/angcyo/tablayout/DslTabBadge;)V", "tabBadgeConfigMap", "", "getTabBadgeConfigMap", "()Ljava/util/Map;", "Lcom/angcyo/tablayout/DslTabBorder;", "tabBorder", "getTabBorder", "()Lcom/angcyo/tablayout/DslTabBorder;", "setTabBorder", "(Lcom/angcyo/tablayout/DslTabBorder;)V", "tabConvexBackgroundDrawable", "Landroid/graphics/drawable/Drawable;", "getTabConvexBackgroundDrawable", "()Landroid/graphics/drawable/Drawable;", "setTabConvexBackgroundDrawable", "(Landroid/graphics/drawable/Drawable;)V", "tabDefaultIndex", "getTabDefaultIndex", "setTabDefaultIndex", "Lcom/angcyo/tablayout/DslTabDivider;", "tabDivider", "getTabDivider", "()Lcom/angcyo/tablayout/DslTabDivider;", "setTabDivider", "(Lcom/angcyo/tablayout/DslTabDivider;)V", "tabEnableSelectorMode", "getTabEnableSelectorMode", "setTabEnableSelectorMode", "Lcom/angcyo/tablayout/DslTabHighlight;", "tabHighlight", "getTabHighlight", "()Lcom/angcyo/tablayout/DslTabHighlight;", "setTabHighlight", "(Lcom/angcyo/tablayout/DslTabHighlight;)V", "Lcom/angcyo/tablayout/DslTabIndicator;", "tabIndicator", "getTabIndicator", "()Lcom/angcyo/tablayout/DslTabIndicator;", "setTabIndicator", "(Lcom/angcyo/tablayout/DslTabIndicator;)V", "tabIndicatorAnimationDuration", "", "getTabIndicatorAnimationDuration", "()J", "setTabIndicatorAnimationDuration", "(J)V", "Lcom/angcyo/tablayout/DslTabLayoutConfig;", "tabLayoutConfig", "getTabLayoutConfig", "()Lcom/angcyo/tablayout/DslTabLayoutConfig;", "setTabLayoutConfig", "(Lcom/angcyo/tablayout/DslTabLayoutConfig;)V", "_animateToItem", "", "fromIndex", "toIndex", "_getViewTargetX", "_getViewTargetY", "_onAnimateEnd", "_onAnimateValue", "", "_scrollToTarget", "scrollAnim", "computeScroll", "configTabLayoutConfig", b.X, "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", MediationConstant.RIT_TYPE_DRAW, "canvas", "Landroid/graphics/Canvas;", "drawChild", "drawingTime", "generateDefaultLayoutParams", "Landroid/view/ViewGroup$LayoutParams;", "generateLayoutParams", "attrs", "p", "getBadgeConfig", "isHorizontal", "layoutHorizontal", "changed", "l", "t", t.k, "b", "layoutVertical", "measureHorizontal", "widthMeasureSpec", "heightMeasureSpec", "measureVertical", "observeIndexChange", "action", "Lkotlin/Function4;", "reselect", "fromUser", "onAttachedToWindow", "onDetachedFromWindow", "onDraw", "onFinishInflate", "onFlingChange", "velocity", "onInterceptTouchEvent", "ev", "Landroid/view/MotionEvent;", "onLayout", "onMeasure", "onPageScrollStateChanged", CommonConstant.ReqAccessTokenParam.STATE_LABEL, "onPageScrolled", "position", "positionOffset", "positionOffsetPixels", "onPageSelected", "onRestoreInstanceState", "Landroid/os/Parcelable;", "onRtlPropertiesChanged", "layoutDirection", "onSaveInstanceState", "onScrollChange", "distance", "onSizeChanged", IAdInterListener.AdReqParam.WIDTH, "h", "oldw", "oldh", "onTouchEvent", "event", "onViewAdded", "onViewRemoved", "restoreScroll", "scrollTo", "x", "y", "setCurrentItem", "notify", "doIt", "setupViewPager", "viewPagerDelegate", "startFling", "min", "max", "startScroll", "dv", "updateTabBadge", "badgeText", "", "updateTabLayout", "verifyDrawable", "who", "holdLocation", "Lkotlin/Function0;", "LayoutParams", "TabLayout_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class DslTabLayout extends ViewGroup {
    private int _childAllWidthSum;

    /* renamed from: _gestureDetector$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy _gestureDetector;
    private int _layoutDirection;
    private int _maxConvexHeight;
    private int _maxFlingVelocity;
    private int _minFlingVelocity;

    /* renamed from: _overScroller$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy _overScroller;

    /* renamed from: _scrollAnimator$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy _scrollAnimator;

    @NotNull
    private final Rect _tempRect;
    private int _touchSlop;

    @Nullable
    private ViewPagerDelegate _viewPagerDelegate;
    private int _viewPagerScrollState;

    @Nullable
    private final AttributeSet attributeSet;
    private boolean drawBadge;
    private boolean drawBorder;
    private boolean drawDivider;
    private boolean drawHighlight;
    private boolean drawIndicator;

    /* renamed from: dslSelector$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy dslSelector;
    private boolean itemAutoEquWidth;
    private int itemDefaultHeight;
    private boolean itemEnableSelector;

    @Nullable
    private IntRange itemEquWidthCountRange;
    private boolean itemIsEquWidth;
    private int itemWidth;
    private boolean layoutScrollAnim;

    @NotNull
    private Function3<? super View, ? super DslTabBadge, ? super Integer, TabBadgeConfig> onTabBadgeConfig;
    private int orientation;
    private int scrollAnimDuration;

    @Nullable
    private DslTabBadge tabBadge;

    @NotNull
    private final Map<Integer, TabBadgeConfig> tabBadgeConfigMap;

    @Nullable
    private DslTabBorder tabBorder;

    @Nullable
    private Drawable tabConvexBackgroundDrawable;
    private int tabDefaultIndex;

    @Nullable
    private DslTabDivider tabDivider;
    private boolean tabEnableSelectorMode;

    @Nullable
    private DslTabHighlight tabHighlight;

    @NotNull
    private DslTabIndicator tabIndicator;
    private long tabIndicatorAnimationDuration;

    @Nullable
    private DslTabLayoutConfig tabLayoutConfig;

    public /* synthetic */ DslTabLayout(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void configTabLayoutConfig$default(DslTabLayout dslTabLayout, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: configTabLayoutConfig");
        }
        if ((i & 1) != 0) {
            function1 = new Function1<DslTabLayoutConfig, Unit>() { // from class: com.angcyo.tablayout.DslTabLayout$configTabLayoutConfig$1
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull DslTabLayoutConfig dslTabLayoutConfig) {
                    Intrinsics.checkNotNullParameter(dslTabLayoutConfig, "$this$null");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(DslTabLayoutConfig dslTabLayoutConfig) {
                    invoke2(dslTabLayoutConfig);
                    return Unit.INSTANCE;
                }
            };
        }
        dslTabLayout.configTabLayoutConfig(function1);
    }

    private static final void measureHorizontal$measureChild(DslTabLayout dslTabLayout, Ref.IntRef intRef, Ref.IntRef intRef2, int i, int i2, Ref.IntRef intRef3, Ref.IntRef intRef4, View view, Integer num) {
        int exactlyMeasure;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.angcyo.tablayout.DslTabLayout.LayoutParams");
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        int[] calcLayoutWidthHeight = LibExKt.calcLayoutWidthHeight(dslTabLayout, layoutParams2.getLayoutWidth(), layoutParams2.getLayoutHeight(), intRef.element, intRef2.element, 0, 0);
        if (i == 1073741824) {
            exactlyMeasure = LibExKt.exactlyMeasure((((intRef2.element - dslTabLayout.getPaddingTop()) - dslTabLayout.getPaddingBottom()) - ((FrameLayout.LayoutParams) layoutParams2).topMargin) - ((FrameLayout.LayoutParams) layoutParams2).bottomMargin);
        } else {
            int i3 = calcLayoutWidthHeight[1];
            if (i3 > 0) {
                intRef2.element = i3;
                exactlyMeasure = LibExKt.exactlyMeasure(i3);
                intRef2.element += dslTabLayout.getPaddingTop() + dslTabLayout.getPaddingBottom();
            } else {
                exactlyMeasure = ((FrameLayout.LayoutParams) layoutParams2).height == -1 ? LibExKt.exactlyMeasure(i2) : LibExKt.atmostMeasure(Integer.MAX_VALUE);
            }
        }
        int layoutConvexHeight = layoutParams2.getLayoutConvexHeight();
        int i4 = intRef3.element;
        if (num != null) {
            view.measure(i4, num.intValue());
        } else {
            view.measure(i4, exactlyMeasure);
        }
        if (layoutConvexHeight > 0) {
            dslTabLayout._maxConvexHeight = Math.max(dslTabLayout._maxConvexHeight, layoutConvexHeight);
            view.measure(intRef3.element, LibExKt.exactlyMeasure(view.getMeasuredHeight() + layoutConvexHeight));
        }
        intRef4.element = Math.max(intRef4.element, view.getMeasuredHeight());
    }

    public static /* synthetic */ void measureHorizontal$measureChild$default(DslTabLayout dslTabLayout, Ref.IntRef intRef, Ref.IntRef intRef2, int i, int i2, Ref.IntRef intRef3, Ref.IntRef intRef4, View view, Integer num, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: measureHorizontal$measureChild");
        }
        measureHorizontal$measureChild(dslTabLayout, intRef, intRef2, i, i2, intRef3, intRef4, view, (i3 & 256) != 0 ? null : num);
    }

    private static final void measureVertical$measureChild$22(DslTabLayout dslTabLayout, Ref.IntRef intRef, Ref.IntRef intRef2, Ref.BooleanRef booleanRef, Ref.IntRef intRef3, Ref.IntRef intRef4, View view) {
        int i;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.angcyo.tablayout.DslTabLayout.LayoutParams");
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        layoutParams2.setMarginStart(0);
        layoutParams2.setMarginEnd(0);
        int layoutConvexHeight = layoutParams2.getLayoutConvexHeight();
        dslTabLayout._maxConvexHeight = Math.max(dslTabLayout._maxConvexHeight, layoutConvexHeight);
        int[] calcLayoutWidthHeight = LibExKt.calcLayoutWidthHeight(dslTabLayout, layoutParams2.getLayoutWidth(), layoutParams2.getLayoutHeight(), intRef.element, intRef2.element, 0, 0);
        booleanRef.element = false;
        if (intRef3.element == -1 && (i = calcLayoutWidthHeight[0]) > 0) {
            intRef.element = i;
            intRef3.element = LibExKt.exactlyMeasure(i);
            intRef.element += dslTabLayout.getPaddingStart() + dslTabLayout.getPaddingEnd();
        }
        if (intRef3.element == -1) {
            if (((FrameLayout.LayoutParams) layoutParams2).width == -1) {
                int suggestedMinimumWidth = dslTabLayout.getSuggestedMinimumWidth() > 0 ? dslTabLayout.getSuggestedMinimumWidth() : dslTabLayout.itemDefaultHeight;
                intRef.element = suggestedMinimumWidth;
                intRef3.element = LibExKt.exactlyMeasure(suggestedMinimumWidth);
                intRef.element += dslTabLayout.getPaddingStart() + dslTabLayout.getPaddingEnd();
            } else {
                intRef3.element = LibExKt.atmostMeasure(intRef.element);
                booleanRef.element = true;
            }
        }
        int i2 = intRef4.element;
        if (layoutConvexHeight > 0) {
            view.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(intRef3.element) + layoutConvexHeight, View.MeasureSpec.getMode(intRef3.element)), intRef4.element);
        } else {
            view.measure(intRef3.element, i2);
        }
        if (booleanRef.element) {
            int measuredWidth = view.getMeasuredWidth();
            intRef.element = measuredWidth;
            intRef3.element = LibExKt.exactlyMeasure(measuredWidth);
            intRef.element += dslTabLayout.getPaddingStart() + dslTabLayout.getPaddingEnd();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void observeIndexChange$default(DslTabLayout dslTabLayout, Function1 function1, Function4 function4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: observeIndexChange");
        }
        if ((i & 1) != 0) {
            function1 = new Function1<DslTabLayoutConfig, Unit>() { // from class: com.angcyo.tablayout.DslTabLayout$observeIndexChange$1
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull DslTabLayoutConfig dslTabLayoutConfig) {
                    Intrinsics.checkNotNullParameter(dslTabLayoutConfig, "$this$null");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(DslTabLayoutConfig dslTabLayoutConfig) {
                    invoke2(dslTabLayoutConfig);
                    return Unit.INSTANCE;
                }
            };
        }
        dslTabLayout.observeIndexChange(function1, function4);
    }

    public static /* synthetic */ void setCurrentItem$default(DslTabLayout dslTabLayout, int i, boolean z, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setCurrentItem");
        }
        if ((i2 & 2) != 0) {
            z = true;
        }
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        dslTabLayout.setCurrentItem(i, z, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setTabLayoutConfig$default(DslTabLayout dslTabLayout, DslTabLayoutConfig dslTabLayoutConfig, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setTabLayoutConfig");
        }
        if ((i & 1) != 0) {
            dslTabLayoutConfig = new DslTabLayoutConfig(dslTabLayout);
        }
        if ((i & 2) != 0) {
            function1 = new Function1<DslTabLayoutConfig, Unit>() { // from class: com.angcyo.tablayout.DslTabLayout$setTabLayoutConfig$1
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull DslTabLayoutConfig dslTabLayoutConfig2) {
                    Intrinsics.checkNotNullParameter(dslTabLayoutConfig2, "$this$null");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(DslTabLayoutConfig dslTabLayoutConfig2) {
                    invoke2(dslTabLayoutConfig2);
                    return Unit.INSTANCE;
                }
            };
        }
        dslTabLayout.setTabLayoutConfig(dslTabLayoutConfig, function1);
    }

    private static final int startFling$velocity(DslTabLayout dslTabLayout, int i) {
        return i > 0 ? LibExKt.clamp(i, dslTabLayout._minFlingVelocity, dslTabLayout._maxFlingVelocity) : LibExKt.clamp(i, -dslTabLayout._maxFlingVelocity, -dslTabLayout._minFlingVelocity);
    }

    public final void _animateToItem(int fromIndex, int toIndex) {
        if (toIndex == fromIndex) {
            return;
        }
        get_scrollAnimator().cancel();
        if (!this.tabIndicator.getIndicatorAnim()) {
            _onAnimateEnd();
            return;
        }
        if (fromIndex < 0) {
            this.tabIndicator.setCurrentIndex(toIndex);
        } else {
            this.tabIndicator.setCurrentIndex(fromIndex);
        }
        this.tabIndicator.set_targetIndex(toIndex);
        if (isInEditMode()) {
            this.tabIndicator.setCurrentIndex(toIndex);
        } else {
            if (this.tabIndicator.getCurrentIndex() == this.tabIndicator.get_targetIndex()) {
                return;
            }
            get_scrollAnimator().setFloatValues(this.tabIndicator.getPositionOffset(), 1.0f);
            get_scrollAnimator().start();
        }
    }

    public final int _getViewTargetX() {
        int indicatorGravity = this.tabIndicator.getIndicatorGravity();
        return indicatorGravity != 1 ? indicatorGravity != 2 ? getPaddingStart() + (LibExKt.getViewDrawWidth(this) / 2) : getMeasuredWidth() - getPaddingEnd() : getPaddingStart();
    }

    public final int _getViewTargetY() {
        int indicatorGravity = this.tabIndicator.getIndicatorGravity();
        return indicatorGravity != 1 ? indicatorGravity != 2 ? getPaddingTop() + (LibExKt.getViewDrawHeight(this) / 2) : getMeasuredHeight() - getPaddingBottom() : getPaddingTop();
    }

    public final void _onAnimateEnd() {
        this.tabIndicator.setCurrentIndex(getDslSelector().getDslSelectIndex());
        DslTabIndicator dslTabIndicator = this.tabIndicator;
        dslTabIndicator.set_targetIndex(dslTabIndicator.getCurrentIndex());
        this.tabIndicator.setPositionOffset(0.0f);
    }

    public final void _onAnimateValue(float value) {
        this.tabIndicator.setPositionOffset(value);
        DslTabLayoutConfig dslTabLayoutConfig = this.tabLayoutConfig;
        if (dslTabLayoutConfig != null) {
            dslTabLayoutConfig.onPageIndexScrolled(this.tabIndicator.getCurrentIndex(), this.tabIndicator.get_targetIndex(), value);
        }
        DslTabLayoutConfig dslTabLayoutConfig2 = this.tabLayoutConfig;
        if (dslTabLayoutConfig2 != null) {
            List<View> visibleViewList = getDslSelector().getVisibleViewList();
            View view = (View) CollectionsKt.getOrNull(visibleViewList, this.tabIndicator.get_targetIndex());
            if (view != null) {
                dslTabLayoutConfig2.onPageViewScrolled((View) CollectionsKt.getOrNull(visibleViewList, this.tabIndicator.getCurrentIndex()), view, value);
            }
        }
    }

    public final void _scrollToTarget(int index, boolean scrollAnim) {
        int scrollY;
        int i;
        int scrollY2;
        int i2;
        if (getNeedScroll()) {
            View view = (View) CollectionsKt.getOrNull(getDslSelector().getVisibleViewList(), index);
            if (view == null || ViewCompat.isLaidOut(view)) {
                if (isHorizontal()) {
                    int childTargetX$default = DslTabIndicator.getChildTargetX$default(this.tabIndicator, index, 0, 2, null);
                    int _getViewTargetX = _getViewTargetX();
                    if (this.tabEnableSelectorMode) {
                        i = childTargetX$default - (getMeasuredWidth() / 2);
                        scrollY2 = getScrollX();
                    } else if (isLayoutRtl()) {
                        if (childTargetX$default < _getViewTargetX) {
                            i = childTargetX$default - _getViewTargetX;
                            scrollY2 = getScrollX();
                        } else {
                            scrollY = getScrollX();
                            i2 = -scrollY;
                        }
                    } else if (childTargetX$default > _getViewTargetX) {
                        i = childTargetX$default - _getViewTargetX;
                        scrollY2 = getScrollX();
                    } else {
                        scrollY = getScrollX();
                        i2 = -scrollY;
                    }
                    i2 = i - scrollY2;
                } else {
                    int childTargetY$default = DslTabIndicator.getChildTargetY$default(this.tabIndicator, index, 0, 2, null);
                    int _getViewTargetY = _getViewTargetY();
                    if (this.tabEnableSelectorMode) {
                        i = childTargetY$default - (getMeasuredHeight() / 2);
                        scrollY2 = getScrollY();
                    } else if (childTargetY$default > _getViewTargetY) {
                        i = childTargetY$default - _getViewTargetY;
                        scrollY2 = getScrollY();
                    } else if (this.tabIndicator.getIndicatorGravity() != 2 || childTargetY$default >= _getViewTargetY) {
                        scrollY = getScrollY();
                        i2 = -scrollY;
                    } else {
                        i = childTargetY$default - _getViewTargetY;
                        scrollY2 = getScrollY();
                    }
                    i2 = i - scrollY2;
                }
                if (isHorizontal()) {
                    if (!isInEditMode() && scrollAnim) {
                        startScroll(i2);
                        return;
                    } else {
                        get_overScroller().abortAnimation();
                        scrollBy(i2, 0);
                        return;
                    }
                }
                if (!isInEditMode() && scrollAnim) {
                    startScroll(i2);
                } else {
                    get_overScroller().abortAnimation();
                    scrollBy(0, i2);
                }
            }
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (get_overScroller().computeScrollOffset()) {
            scrollTo(get_overScroller().getCurrX(), get_overScroller().getCurrY());
            invalidate();
            if (get_overScroller().getCurrX() < getMinScrollX() || get_overScroller().getCurrX() > getMaxScrollX()) {
                get_overScroller().abortAnimation();
            }
        }
    }

    public final void configTabLayoutConfig(@NotNull Function1<? super DslTabLayoutConfig, Unit> config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.tabLayoutConfig == null) {
            setTabLayoutConfig(new DslTabLayoutConfig(this));
        }
        DslTabLayoutConfig dslTabLayoutConfig = this.tabLayoutConfig;
        if (dslTabLayoutConfig != null) {
            config.invoke(dslTabLayoutConfig);
        }
        getDslSelector().updateStyle();
    }

    @Override // android.view.View
    public void draw(@NotNull final Canvas canvas) {
        DslTabBadge dslTabBadge;
        int left;
        int top2;
        int right;
        int bottom;
        DslTabHighlight dslTabHighlight;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int i = 0;
        if (this.drawIndicator) {
            this.tabIndicator.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
        }
        final Drawable drawable = this.tabConvexBackgroundDrawable;
        if (drawable != null) {
            if (isHorizontal()) {
                drawable.setBounds(0, this._maxConvexHeight, getRight() - getLeft(), getBottom() - getTop());
            } else {
                drawable.setBounds(0, 0, getMeasuredWidth() - this._maxConvexHeight, getBottom() - getTop());
            }
            if ((getScrollX() | getScrollY()) == 0) {
                drawable.draw(canvas);
            } else {
                holdLocation(canvas, new Function0<Unit>() { // from class: com.angcyo.tablayout.DslTabLayout$draw$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        drawable.draw(canvas);
                    }
                });
            }
        }
        super.draw(canvas);
        if (this.drawHighlight && (dslTabHighlight = this.tabHighlight) != null) {
            dslTabHighlight.draw(canvas);
        }
        int size = getDslSelector().getVisibleViewList().size();
        if (this.drawDivider) {
            if (!isHorizontal()) {
                DslTabDivider dslTabDivider = this.tabDivider;
                if (dslTabDivider != null) {
                    int paddingStart = getPaddingStart() + dslTabDivider.getDividerMarginLeft();
                    int measuredWidth = (getMeasuredWidth() - getPaddingEnd()) - dslTabDivider.getDividerMarginRight();
                    int i2 = 0;
                    for (Object obj : getDslSelector().getVisibleViewList()) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        View view = (View) obj;
                        if (dslTabDivider.haveBeforeDivider(i2, size)) {
                            int top3 = (view.getTop() - dslTabDivider.getDividerMarginBottom()) - dslTabDivider.getDividerHeight();
                            dslTabDivider.setBounds(paddingStart, top3, measuredWidth, dslTabDivider.getDividerHeight() + top3);
                            dslTabDivider.draw(canvas);
                        }
                        if (dslTabDivider.haveAfterDivider(i2, size)) {
                            int bottom2 = view.getBottom() + dslTabDivider.getDividerMarginTop();
                            dslTabDivider.setBounds(paddingStart, bottom2, measuredWidth, dslTabDivider.getDividerHeight() + bottom2);
                            dslTabDivider.draw(canvas);
                        }
                        i2 = i3;
                    }
                }
            } else if (isLayoutRtl()) {
                DslTabDivider dslTabDivider2 = this.tabDivider;
                if (dslTabDivider2 != null) {
                    int paddingTop = dslTabDivider2.getPaddingTop() + dslTabDivider2.getDividerMarginTop();
                    int measuredHeight = (getMeasuredHeight() - dslTabDivider2.getPaddingBottom()) - dslTabDivider2.getDividerMarginBottom();
                    int i4 = 0;
                    for (Object obj2 : getDslSelector().getVisibleViewList()) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        View view2 = (View) obj2;
                        if (dslTabDivider2.haveBeforeDivider(i4, size)) {
                            int right2 = view2.getRight() + dslTabDivider2.getDividerMarginLeft() + dslTabDivider2.getDividerWidth();
                            dslTabDivider2.setBounds(right2 - dslTabDivider2.getDividerWidth(), paddingTop, right2, measuredHeight);
                            dslTabDivider2.draw(canvas);
                        }
                        if (dslTabDivider2.haveAfterDivider(i4, size)) {
                            int right3 = (view2.getRight() - view2.getMeasuredWidth()) - dslTabDivider2.getDividerMarginRight();
                            dslTabDivider2.setBounds(right3 - dslTabDivider2.getDividerWidth(), paddingTop, right3, measuredHeight);
                            dslTabDivider2.draw(canvas);
                        }
                        i4 = i5;
                    }
                }
            } else {
                DslTabDivider dslTabDivider3 = this.tabDivider;
                if (dslTabDivider3 != null) {
                    int paddingTop2 = dslTabDivider3.getPaddingTop() + dslTabDivider3.getDividerMarginTop();
                    int measuredHeight2 = (getMeasuredHeight() - dslTabDivider3.getPaddingBottom()) - dslTabDivider3.getDividerMarginBottom();
                    int i6 = 0;
                    for (Object obj3 : getDslSelector().getVisibleViewList()) {
                        int i7 = i6 + 1;
                        if (i6 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        View view3 = (View) obj3;
                        if (dslTabDivider3.haveBeforeDivider(i6, size)) {
                            int left2 = (view3.getLeft() - dslTabDivider3.getDividerMarginRight()) - dslTabDivider3.getDividerWidth();
                            dslTabDivider3.setBounds(left2, paddingTop2, dslTabDivider3.getDividerWidth() + left2, measuredHeight2);
                            dslTabDivider3.draw(canvas);
                        }
                        if (dslTabDivider3.haveAfterDivider(i6, size)) {
                            int right4 = view3.getRight() + dslTabDivider3.getDividerMarginLeft();
                            dslTabDivider3.setBounds(right4, paddingTop2, dslTabDivider3.getDividerWidth() + right4, measuredHeight2);
                            dslTabDivider3.draw(canvas);
                        }
                        i6 = i7;
                    }
                }
            }
        }
        if (this.drawBorder) {
            holdLocation(canvas, new Function0<Unit>() { // from class: com.angcyo.tablayout.DslTabLayout$draw$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    DslTabBorder tabBorder = DslTabLayout.this.getTabBorder();
                    if (tabBorder != null) {
                        tabBorder.draw(canvas);
                    }
                }
            });
        }
        if (this.drawIndicator && LibExKt.have(this.tabIndicator.getIndicatorStyle(), 4096)) {
            this.tabIndicator.draw(canvas);
        }
        if (!this.drawBadge || (dslTabBadge = this.tabBadge) == null) {
            return;
        }
        for (Object obj4 : getDslSelector().getVisibleViewList()) {
            int i8 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            View view4 = (View) obj4;
            TabBadgeConfig invoke = this.onTabBadgeConfig.invoke(view4, dslTabBadge, Integer.valueOf(i));
            if (invoke == null || invoke.getBadgeAnchorChildIndex() < 0) {
                left = view4.getLeft();
                top2 = view4.getTop();
                right = view4.getRight();
                bottom = view4.getBottom();
            } else {
                View childOrNull = LibExKt.getChildOrNull(view4, invoke.getBadgeAnchorChildIndex());
                if (childOrNull != null) {
                    view4 = childOrNull;
                }
                LibExKt.getLocationInParent(view4, this, this._tempRect);
                Rect rect = this._tempRect;
                left = rect.left;
                top2 = rect.top;
                right = rect.right;
                bottom = rect.bottom;
            }
            if (invoke != null && invoke.getBadgeIgnoreChildPadding()) {
                left += view4.getPaddingStart();
                top2 += view4.getPaddingTop();
                right -= view4.getPaddingEnd();
                bottom -= view4.getPaddingBottom();
            }
            dslTabBadge.setBounds(left, top2, right, bottom);
            dslTabBadge.updateOriginDrawable();
            if (dslTabBadge.isInEditMode()) {
                dslTabBadge.setBadgeText(i == size + (-1) ? "" : dslTabBadge.getXmlBadgeText());
            }
            dslTabBadge.draw(canvas);
            i = i8;
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(@NotNull Canvas canvas, @NotNull View child, long drawingTime) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(child, "child");
        return super.drawChild(canvas, child, drawingTime);
    }

    @Override // android.view.ViewGroup
    @NotNull
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2, 17);
    }

    @Override // android.view.ViewGroup
    @NotNull
    public ViewGroup.LayoutParams generateLayoutParams(@Nullable AttributeSet attrs) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return new LayoutParams(context, attrs);
    }

    @Nullable
    public final AttributeSet getAttributeSet() {
        return this.attributeSet;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0018, code lost:
    
        r1 = r2.copy((r39 & 1) != 0 ? r2.badgeText : null, (r39 & 2) != 0 ? r2.badgeGravity : 0, (r39 & 4) != 0 ? r2.badgeSolidColor : 0, (r39 & 8) != 0 ? r2.badgeStrokeColor : 0, (r39 & 16) != 0 ? r2.badgeStrokeWidth : 0, (r39 & 32) != 0 ? r2.badgeTextColor : 0, (r39 & 64) != 0 ? r2.badgeTextSize : 0.0f, (r39 & 128) != 0 ? r2.badgeCircleRadius : 0, (r39 & 256) != 0 ? r2.badgeRadius : 0, (r39 & 512) != 0 ? r2.badgeOffsetX : 0, (r39 & 1024) != 0 ? r2.badgeOffsetY : 0, (r39 & 2048) != 0 ? r2.badgeCircleOffsetX : 0, (r39 & 4096) != 0 ? r2.badgeCircleOffsetY : 0, (r39 & 8192) != 0 ? r2.badgePaddingLeft : 0, (r39 & 16384) != 0 ? r2.badgePaddingRight : 0, (r39 & 32768) != 0 ? r2.badgePaddingTop : 0, (r39 & 65536) != 0 ? r2.badgePaddingBottom : 0, (r39 & 131072) != 0 ? r2.badgeAnchorChildIndex : 0, (r39 & 262144) != 0 ? r2.badgeIgnoreChildPadding : false, (r39 & 524288) != 0 ? r2.badgeMinHeight : 0, (r39 & 1048576) != 0 ? r2.badgeMinWidth : 0);
     */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.angcyo.tablayout.TabBadgeConfig getBadgeConfig(int r27) {
        /*
            r26 = this;
            r0 = r26
            java.util.Map<java.lang.Integer, com.angcyo.tablayout.TabBadgeConfig> r1 = r0.tabBadgeConfigMap
            java.lang.Integer r2 = java.lang.Integer.valueOf(r27)
            java.lang.Object r1 = r1.get(r2)
            if (r1 != 0) goto L68
            com.angcyo.tablayout.DslTabBadge r1 = r0.tabBadge
            if (r1 == 0) goto L40
            com.angcyo.tablayout.TabBadgeConfig r2 = r1.getDefaultBadgeConfig()
            if (r2 == 0) goto L40
            r24 = 2097151(0x1fffff, float:2.938734E-39)
            r25 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            com.angcyo.tablayout.TabBadgeConfig r1 = com.angcyo.tablayout.TabBadgeConfig.copy$default(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            if (r1 != 0) goto L68
        L40:
            com.angcyo.tablayout.TabBadgeConfig r1 = new com.angcyo.tablayout.TabBadgeConfig
            r2 = r1
            r24 = 2097151(0x1fffff, float:2.938734E-39)
            r25 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
        L68:
            com.angcyo.tablayout.TabBadgeConfig r1 = (com.angcyo.tablayout.TabBadgeConfig) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.angcyo.tablayout.DslTabLayout.getBadgeConfig(int):com.angcyo.tablayout.TabBadgeConfig");
    }

    public final int getCurrentItemIndex() {
        return getDslSelector().getDslSelectIndex();
    }

    @Nullable
    public final View getCurrentItemView() {
        return (View) CollectionsKt.getOrNull(getDslSelector().getVisibleViewList(), getCurrentItemIndex());
    }

    public final boolean getDrawBadge() {
        return this.drawBadge;
    }

    public final boolean getDrawBorder() {
        return this.drawBorder;
    }

    public final boolean getDrawDivider() {
        return this.drawDivider;
    }

    public final boolean getDrawHighlight() {
        return this.drawHighlight;
    }

    public final boolean getDrawIndicator() {
        return this.drawIndicator;
    }

    @NotNull
    public final DslSelector getDslSelector() {
        return (DslSelector) this.dslSelector.getValue();
    }

    public final boolean getItemAutoEquWidth() {
        return this.itemAutoEquWidth;
    }

    public final int getItemDefaultHeight() {
        return this.itemDefaultHeight;
    }

    public final boolean getItemEnableSelector() {
        return this.itemEnableSelector;
    }

    @Nullable
    public final IntRange getItemEquWidthCountRange() {
        return this.itemEquWidthCountRange;
    }

    public final boolean getItemIsEquWidth() {
        return this.itemIsEquWidth;
    }

    public final int getItemWidth() {
        return this.itemWidth;
    }

    public final boolean getLayoutScrollAnim() {
        return this.layoutScrollAnim;
    }

    public final int getMaxHeight() {
        return this._childAllWidthSum + getPaddingTop() + getPaddingBottom();
    }

    public final int getMaxScrollX() {
        if (!isLayoutRtl() || !isHorizontal()) {
            return Math.max((getMaxWidth() - getMeasuredWidth()) + (this.tabEnableSelectorMode ? LibExKt.getViewDrawWidth(this) / 2 : 0), 0);
        }
        if (this.tabEnableSelectorMode) {
            return LibExKt.getViewDrawWidth(this) / 2;
        }
        return 0;
    }

    public final int getMaxScrollY() {
        return Math.max((getMaxHeight() - getMeasuredHeight()) + (this.tabEnableSelectorMode ? LibExKt.getViewDrawHeight(this) / 2 : 0), 0);
    }

    public final int getMaxWidth() {
        return this._childAllWidthSum + getPaddingStart() + getPaddingEnd();
    }

    public final int getMinScrollX() {
        if (isLayoutRtl() && isHorizontal()) {
            return Math.min(-((getMaxWidth() - getMeasuredWidth()) + (this.tabEnableSelectorMode ? LibExKt.getViewDrawWidth(this) / 2 : 0)), 0);
        }
        if (this.tabEnableSelectorMode) {
            return (-LibExKt.getViewDrawWidth(this)) / 2;
        }
        return 0;
    }

    public final int getMinScrollY() {
        if (this.tabEnableSelectorMode) {
            return (-LibExKt.getViewDrawHeight(this)) / 2;
        }
        return 0;
    }

    public final boolean getNeedScroll() {
        if (this.tabEnableSelectorMode) {
            return true;
        }
        if (isHorizontal()) {
            if (isLayoutRtl()) {
                if (getMinScrollX() < 0) {
                    return true;
                }
            } else if (getMaxScrollX() > 0) {
                return true;
            }
        } else if (getMaxScrollY() > 0) {
            return true;
        }
        return false;
    }

    @NotNull
    public final Function3<View, DslTabBadge, Integer, TabBadgeConfig> getOnTabBadgeConfig() {
        return this.onTabBadgeConfig;
    }

    public final int getOrientation() {
        return this.orientation;
    }

    public final int getScrollAnimDuration() {
        return this.scrollAnimDuration;
    }

    @Nullable
    public final DslTabBadge getTabBadge() {
        return this.tabBadge;
    }

    @NotNull
    public final Map<Integer, TabBadgeConfig> getTabBadgeConfigMap() {
        return this.tabBadgeConfigMap;
    }

    @Nullable
    public final DslTabBorder getTabBorder() {
        return this.tabBorder;
    }

    @Nullable
    public final Drawable getTabConvexBackgroundDrawable() {
        return this.tabConvexBackgroundDrawable;
    }

    public final int getTabDefaultIndex() {
        return this.tabDefaultIndex;
    }

    @Nullable
    public final DslTabDivider getTabDivider() {
        return this.tabDivider;
    }

    public final boolean getTabEnableSelectorMode() {
        return this.tabEnableSelectorMode;
    }

    @Nullable
    public final DslTabHighlight getTabHighlight() {
        return this.tabHighlight;
    }

    @NotNull
    public final DslTabIndicator getTabIndicator() {
        return this.tabIndicator;
    }

    public final long getTabIndicatorAnimationDuration() {
        return this.tabIndicatorAnimationDuration;
    }

    @Nullable
    public final DslTabLayoutConfig getTabLayoutConfig() {
        return this.tabLayoutConfig;
    }

    public final int get_childAllWidthSum() {
        return this._childAllWidthSum;
    }

    @NotNull
    public final GestureDetectorCompat get_gestureDetector() {
        return (GestureDetectorCompat) this._gestureDetector.getValue();
    }

    public final int get_layoutDirection() {
        return this._layoutDirection;
    }

    public final int get_maxConvexHeight() {
        return this._maxConvexHeight;
    }

    public final int get_maxFlingVelocity() {
        return this._maxFlingVelocity;
    }

    public final int get_minFlingVelocity() {
        return this._minFlingVelocity;
    }

    @NotNull
    public final OverScroller get_overScroller() {
        return (OverScroller) this._overScroller.getValue();
    }

    @NotNull
    public final ValueAnimator get_scrollAnimator() {
        return (ValueAnimator) this._scrollAnimator.getValue();
    }

    @NotNull
    public final Rect get_tempRect() {
        return this._tempRect;
    }

    public final int get_touchSlop() {
        return this._touchSlop;
    }

    @Nullable
    public final ViewPagerDelegate get_viewPagerDelegate() {
        return this._viewPagerDelegate;
    }

    public final int get_viewPagerScrollState() {
        return this._viewPagerScrollState;
    }

    public final void holdLocation(@NotNull Canvas canvas, @NotNull Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(canvas, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        canvas.translate(getScrollX(), getScrollY());
        action.invoke();
        canvas.translate(-getScrollX(), -getScrollY());
    }

    public final boolean isAnimatorStart() {
        return get_scrollAnimator().isStarted();
    }

    public final boolean isHorizontal() {
        return LibExKt.isHorizontal(this.orientation);
    }

    public final boolean isLayoutRtl() {
        return ViewCompat.getLayoutDirection(this) == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void layoutHorizontal(boolean r9, int r10, int r11, int r12, int r13) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.angcyo.tablayout.DslTabLayout.layoutHorizontal(boolean, int, int, int, int):void");
    }

    public final void layoutVertical(boolean changed, int l, int t, int r, int b) {
        int paddingStart;
        int measuredWidth;
        int i;
        DslTabDivider dslTabDivider;
        DslTabDivider dslTabDivider2;
        int paddingTop = getPaddingTop();
        getPaddingStart();
        int dividerHeight = (!this.drawDivider || (dslTabDivider2 = this.tabDivider) == null) ? 0 : dslTabDivider2.getDividerHeight() + dslTabDivider2.getDividerMarginTop() + dslTabDivider2.getDividerMarginBottom();
        List<View> visibleViewList = getDslSelector().getVisibleViewList();
        int i2 = 0;
        for (Object obj : visibleViewList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            View view = (View) obj;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.angcyo.tablayout.DslTabLayout.LayoutParams");
            LayoutParams layoutParams2 = (LayoutParams) layoutParams;
            int absoluteGravity = GravityCompat.getAbsoluteGravity(((FrameLayout.LayoutParams) layoutParams2).gravity, 0) & 7;
            int i4 = paddingTop + ((FrameLayout.LayoutParams) layoutParams2).topMargin;
            if (this.drawDivider && (dslTabDivider = this.tabDivider) != null && dslTabDivider.haveBeforeDivider(i2, visibleViewList.size())) {
                i4 += dividerHeight;
            }
            if (absoluteGravity == 1) {
                paddingStart = getPaddingStart();
                measuredWidth = ((((getMeasuredWidth() - getPaddingStart()) - getPaddingEnd()) - this._maxConvexHeight) / 2) - (view.getMeasuredWidth() / 2);
            } else if (absoluteGravity != 5) {
                paddingStart = getPaddingLeft();
                measuredWidth = ((FrameLayout.LayoutParams) layoutParams2).leftMargin;
            } else {
                i = ((getMeasuredWidth() - getPaddingRight()) - view.getMeasuredWidth()) - ((FrameLayout.LayoutParams) layoutParams2).rightMargin;
                view.layout(i, i4, view.getMeasuredWidth() + i, view.getMeasuredHeight() + i4);
                paddingTop = i4 + view.getMeasuredHeight() + ((FrameLayout.LayoutParams) layoutParams2).bottomMargin;
                i2 = i3;
            }
            i = paddingStart + measuredWidth;
            view.layout(i, i4, view.getMeasuredWidth() + i, view.getMeasuredHeight() + i4);
            paddingTop = i4 + view.getMeasuredHeight() + ((FrameLayout.LayoutParams) layoutParams2).bottomMargin;
            i2 = i3;
        }
    }

    public final void measureHorizontal(int widthMeasureSpec, int heightMeasureSpec) {
        Ref.IntRef intRef;
        int i;
        int i2;
        int i3;
        List<View> list;
        Ref.IntRef intRef2;
        Ref.IntRef intRef3;
        char c;
        int exactlyMeasure;
        Ref.IntRef intRef4;
        String str;
        int i4;
        Ref.IntRef intRef5;
        int i5;
        int i6;
        Ref.IntRef intRef6;
        Ref.IntRef intRef7;
        int marginStart;
        int marginEnd;
        boolean z;
        int i7;
        int exactlyMeasure2;
        Iterator it;
        int i8;
        boolean z2;
        boolean z3;
        DslTabDivider dslTabDivider;
        int i9 = widthMeasureSpec;
        getDslSelector().updateVisibleList();
        List<View> visibleViewList = getDslSelector().getVisibleViewList();
        int size = visibleViewList.size();
        int suggestedMinimumHeight = getSuggestedMinimumHeight() > 0 ? getSuggestedMinimumHeight() : this.itemDefaultHeight;
        if (size == 0) {
            setMeasuredDimension(View.getDefaultSize(getSuggestedMinimumWidth(), i9), View.getDefaultSize(suggestedMinimumHeight, heightMeasureSpec));
            return;
        }
        Ref.IntRef intRef8 = new Ref.IntRef();
        intRef8.element = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        Ref.IntRef intRef9 = new Ref.IntRef();
        intRef9.element = View.MeasureSpec.getSize(heightMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        int i10 = 0;
        this._maxConvexHeight = 0;
        Ref.IntRef intRef10 = new Ref.IntRef();
        intRef10.element = -1;
        Ref.IntRef intRef11 = new Ref.IntRef();
        intRef11.element = suggestedMinimumHeight;
        if (mode2 == 0 && intRef9.element == 0) {
            intRef9.element = Integer.MAX_VALUE;
        }
        if (mode == 0 && intRef8.element == 0) {
            intRef8.element = Integer.MAX_VALUE;
        }
        int dividerWidth = (!this.drawDivider || (dslTabDivider = this.tabDivider) == null) ? 0 : dslTabDivider.getDividerWidth() + dslTabDivider.getDividerMarginLeft() + dslTabDivider.getDividerMarginRight();
        String str2 = "null cannot be cast to non-null type com.angcyo.tablayout.DslTabLayout.LayoutParams";
        if (this.itemAutoEquWidth) {
            Iterator it2 = visibleViewList.iterator();
            int i11 = 0;
            while (it2.hasNext()) {
                Object next = it2.next();
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Iterator it3 = it2;
                View view = (View) next;
                Ref.IntRef intRef12 = intRef11;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.angcyo.tablayout.DslTabLayout.LayoutParams");
                LayoutParams layoutParams2 = (LayoutParams) layoutParams;
                measureChild(view, i9, heightMeasureSpec);
                i10 += layoutParams2.getMarginStart() + layoutParams2.getMarginEnd() + view.getMeasuredWidth();
                if (this.drawDivider) {
                    DslTabDivider dslTabDivider2 = this.tabDivider;
                    if (dslTabDivider2 != null) {
                        z3 = true;
                        if (dslTabDivider2.haveBeforeDivider(i11, visibleViewList.size())) {
                            i10 += dividerWidth;
                        }
                    } else {
                        z3 = true;
                    }
                    DslTabDivider dslTabDivider3 = this.tabDivider;
                    if (dslTabDivider3 != null && dslTabDivider3.haveAfterDivider(i11, visibleViewList.size()) == z3) {
                        i10 += dividerWidth;
                    }
                }
                i9 = widthMeasureSpec;
                intRef11 = intRef12;
                i11 = i12;
                it2 = it3;
            }
            intRef = intRef11;
            this.itemIsEquWidth = i10 <= intRef8.element;
        } else {
            intRef = intRef11;
        }
        IntRange intRange = this.itemEquWidthCountRange;
        if (intRange != null) {
            this.itemIsEquWidth = intRange.contains(size);
        }
        if (this.itemIsEquWidth) {
            int i13 = this.itemWidth;
            if (i13 <= 0) {
                int paddingStart = getPaddingStart() + getPaddingEnd();
                Iterator it4 = visibleViewList.iterator();
                int i14 = 0;
                while (it4.hasNext()) {
                    Object next2 = it4.next();
                    int i15 = i14 + 1;
                    if (i14 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    View view2 = (View) next2;
                    if (this.drawDivider) {
                        DslTabDivider dslTabDivider4 = this.tabDivider;
                        it = it4;
                        if (dslTabDivider4 != null) {
                            boolean haveBeforeDivider = dslTabDivider4.haveBeforeDivider(i14, visibleViewList.size());
                            z2 = true;
                            if (haveBeforeDivider) {
                                paddingStart += dividerWidth;
                            }
                        } else {
                            z2 = true;
                        }
                        DslTabDivider dslTabDivider5 = this.tabDivider;
                        i8 = i15;
                        if (dslTabDivider5 != null && dslTabDivider5.haveAfterDivider(i14, visibleViewList.size()) == z2) {
                            paddingStart += dividerWidth;
                        }
                    } else {
                        it = it4;
                        i8 = i15;
                    }
                    ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type com.angcyo.tablayout.DslTabLayout.LayoutParams");
                    LayoutParams layoutParams4 = (LayoutParams) layoutParams3;
                    paddingStart += layoutParams4.getMarginStart() + layoutParams4.getMarginEnd();
                    it4 = it;
                    i14 = i8;
                }
                i13 = (intRef8.element - paddingStart) / size;
            }
            i2 = LibExKt.exactlyMeasure(i13);
            i = 0;
        } else {
            i = 0;
            i2 = -1;
        }
        this._childAllWidthSum = i;
        List<View> list2 = visibleViewList;
        int i16 = 0;
        int i17 = 0;
        for (Object obj : list2) {
            int i18 = i16 + 1;
            if (i16 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            View view3 = (View) obj;
            ViewGroup.LayoutParams layoutParams5 = view3.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams5, str2);
            LayoutParams layoutParams6 = (LayoutParams) layoutParams5;
            if (layoutParams6.getWeight() < 0.0f) {
                str = str2;
                intRef6 = intRef;
                i4 = i16;
                i6 = mode;
                int[] calcLayoutWidthHeight = LibExKt.calcLayoutWidthHeight(this, layoutParams6.getLayoutWidth(), layoutParams6.getLayoutHeight(), intRef8.element, intRef9.element, 0, 0);
                if (this.itemIsEquWidth) {
                    exactlyMeasure2 = i2;
                } else {
                    int i19 = calcLayoutWidthHeight[0];
                    if (i19 > 0) {
                        exactlyMeasure2 = LibExKt.exactlyMeasure(i19);
                    } else {
                        int i20 = ((FrameLayout.LayoutParams) layoutParams6).width;
                        exactlyMeasure2 = i20 == -1 ? LibExKt.exactlyMeasure((intRef8.element - getPaddingStart()) - getPaddingEnd()) : i20 > 0 ? LibExKt.exactlyMeasure(i20) : LibExKt.atmostMeasure((intRef8.element - getPaddingStart()) - getPaddingEnd());
                    }
                }
                intRef10.element = exactlyMeasure2;
                intRef5 = intRef10;
                i5 = mode2;
                intRef7 = intRef9;
                measureHorizontal$measureChild$default(this, intRef8, intRef9, mode2, suggestedMinimumHeight, intRef10, intRef6, view3, null, 256, null);
                marginStart = view3.getMeasuredWidth() + layoutParams6.getMarginStart();
                marginEnd = layoutParams6.getMarginEnd();
            } else {
                str = str2;
                i4 = i16;
                intRef5 = intRef10;
                i5 = mode2;
                i6 = mode;
                intRef6 = intRef;
                intRef7 = intRef9;
                marginStart = layoutParams6.getMarginStart();
                marginEnd = layoutParams6.getMarginEnd();
            }
            int i21 = marginStart + marginEnd;
            if (this.drawDivider) {
                DslTabDivider dslTabDivider6 = this.tabDivider;
                if (dslTabDivider6 != null) {
                    i7 = i4;
                    z = true;
                    if (dslTabDivider6.haveBeforeDivider(i7, visibleViewList.size())) {
                        i21 += dividerWidth;
                    }
                } else {
                    i7 = i4;
                    z = true;
                }
                DslTabDivider dslTabDivider7 = this.tabDivider;
                if (dslTabDivider7 != null && dslTabDivider7.haveAfterDivider(i7, visibleViewList.size()) == z) {
                    i21 += dividerWidth;
                }
            } else {
                z = true;
            }
            Ref.IntRef intRef13 = intRef6;
            intRef13.element = Math.max(intRef13.element, view3.getMeasuredHeight());
            i17 += i21;
            this._childAllWidthSum += i21;
            mode2 = i5;
            intRef = intRef13;
            intRef9 = intRef7;
            i16 = i18;
            mode = i6;
            str2 = str;
            intRef10 = intRef5;
        }
        String str3 = str2;
        Ref.IntRef intRef14 = intRef10;
        int i22 = mode2;
        int i23 = mode;
        Ref.IntRef intRef15 = intRef9;
        Ref.IntRef intRef16 = intRef;
        int i24 = intRef8.element - i17;
        for (View view4 : list2) {
            ViewGroup.LayoutParams layoutParams7 = view4.getLayoutParams();
            String str4 = str3;
            Intrinsics.checkNotNull(layoutParams7, str4);
            LayoutParams layoutParams8 = (LayoutParams) layoutParams7;
            if (layoutParams8.getWeight() > 0.0f) {
                int[] calcLayoutWidthHeight2 = LibExKt.calcLayoutWidthHeight(this, layoutParams8.getLayoutWidth(), layoutParams8.getLayoutHeight(), intRef8.element, intRef15.element, 0, 0);
                if (this.itemIsEquWidth) {
                    exactlyMeasure = i2;
                } else if (i24 > 0) {
                    exactlyMeasure = LibExKt.exactlyMeasure(i24 * layoutParams8.getWeight());
                } else if (calcLayoutWidthHeight2[0] > 0) {
                    exactlyMeasure = LibExKt.exactlyMeasure(i17);
                } else {
                    int i25 = ((FrameLayout.LayoutParams) layoutParams8).width;
                    c = 65535;
                    exactlyMeasure = i25 == -1 ? LibExKt.exactlyMeasure((intRef8.element - getPaddingStart()) - getPaddingEnd()) : i25 > 0 ? LibExKt.exactlyMeasure(i25) : LibExKt.atmostMeasure((intRef8.element - getPaddingStart()) - getPaddingEnd());
                    intRef4 = intRef14;
                    intRef4.element = exactlyMeasure;
                    intRef2 = intRef4;
                    str3 = str4;
                    i3 = i24;
                    list = visibleViewList;
                    intRef3 = intRef16;
                    measureHorizontal$measureChild$default(this, intRef8, intRef15, i22, suggestedMinimumHeight, intRef4, intRef16, view4, null, 256, null);
                    intRef3.element = Math.max(intRef3.element, view4.getMeasuredHeight());
                    this._childAllWidthSum += view4.getMeasuredWidth();
                }
                intRef4 = intRef14;
                c = 65535;
                intRef4.element = exactlyMeasure;
                intRef2 = intRef4;
                str3 = str4;
                i3 = i24;
                list = visibleViewList;
                intRef3 = intRef16;
                measureHorizontal$measureChild$default(this, intRef8, intRef15, i22, suggestedMinimumHeight, intRef4, intRef16, view4, null, 256, null);
                intRef3.element = Math.max(intRef3.element, view4.getMeasuredHeight());
                this._childAllWidthSum += view4.getMeasuredWidth();
            } else {
                str3 = str4;
                i3 = i24;
                list = visibleViewList;
                intRef2 = intRef14;
                intRef3 = intRef16;
            }
            intRef16 = intRef3;
            visibleViewList = list;
            i24 = i3;
            intRef14 = intRef2;
        }
        List<View> list3 = visibleViewList;
        Ref.IntRef intRef17 = intRef14;
        Ref.IntRef intRef18 = intRef16;
        if (i22 == Integer.MIN_VALUE) {
            int exactlyMeasure3 = LibExKt.exactlyMeasure(Math.max(intRef18.element - this._maxConvexHeight, (getSuggestedMinimumHeight() - getPaddingTop()) - getPaddingBottom()));
            Iterator<T> it5 = list2.iterator();
            while (it5.hasNext()) {
                measureHorizontal$measureChild(this, intRef8, intRef15, i22, suggestedMinimumHeight, intRef17, intRef18, (View) it5.next(), Integer.valueOf(exactlyMeasure3));
            }
        }
        if (i23 != 1073741824) {
            intRef8.element = Math.min(this._childAllWidthSum + getPaddingStart() + getPaddingEnd(), intRef8.element);
        }
        if (list3.isEmpty()) {
            intRef15.element = getSuggestedMinimumHeight() > 0 ? getSuggestedMinimumHeight() : this.itemDefaultHeight;
        } else if (i22 != 1073741824) {
            intRef15.element = Math.max((intRef18.element - this._maxConvexHeight) + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight());
        }
        setMeasuredDimension(intRef8.element, intRef15.element + this._maxConvexHeight);
    }

    public final void measureVertical(int widthMeasureSpec, int heightMeasureSpec) {
        boolean z;
        int i;
        int i2;
        String str;
        char c;
        int exactlyMeasure;
        int i3;
        String str2;
        int i4;
        boolean z2;
        int i5;
        int i6;
        int i7;
        int exactlyMeasure2;
        Iterator it;
        boolean z3;
        boolean z4;
        DslTabDivider dslTabDivider;
        int i8 = widthMeasureSpec;
        getDslSelector().updateVisibleList();
        List<View> visibleViewList = getDslSelector().getVisibleViewList();
        int size = visibleViewList.size();
        if (size == 0) {
            setMeasuredDimension(View.getDefaultSize(getSuggestedMinimumHeight() > 0 ? getSuggestedMinimumHeight() : this.itemDefaultHeight, i8), View.getDefaultSize(getSuggestedMinimumHeight(), heightMeasureSpec));
            return;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = View.MeasureSpec.getSize(heightMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        this._maxConvexHeight = 0;
        Ref.IntRef intRef3 = new Ref.IntRef();
        intRef3.element = -1;
        Ref.IntRef intRef4 = new Ref.IntRef();
        intRef4.element = -1;
        if (mode2 == 0 && intRef2.element == 0) {
            intRef2.element = Integer.MAX_VALUE;
        }
        if (mode != 0) {
            if (mode == 1073741824) {
                intRef4.element = LibExKt.exactlyMeasure((intRef.element - getPaddingStart()) - getPaddingEnd());
            }
        } else if (intRef.element == 0) {
            intRef.element = Integer.MAX_VALUE;
        }
        int dividerHeight = (!this.drawDivider || (dslTabDivider = this.tabDivider) == null) ? 0 : dslTabDivider.getDividerHeight() + dslTabDivider.getDividerMarginTop() + dslTabDivider.getDividerMarginBottom();
        String str3 = "null cannot be cast to non-null type com.angcyo.tablayout.DslTabLayout.LayoutParams";
        if (this.itemAutoEquWidth) {
            int i9 = 0;
            int i10 = 0;
            for (Object obj : visibleViewList) {
                int i11 = i9 + 1;
                if (i9 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                View view = (View) obj;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.angcyo.tablayout.DslTabLayout.LayoutParams");
                LayoutParams layoutParams2 = (LayoutParams) layoutParams;
                measureChild(view, i8, heightMeasureSpec);
                i10 += ((FrameLayout.LayoutParams) layoutParams2).topMargin + ((FrameLayout.LayoutParams) layoutParams2).bottomMargin + view.getMeasuredHeight();
                if (this.drawDivider) {
                    DslTabDivider dslTabDivider2 = this.tabDivider;
                    if (dslTabDivider2 != null) {
                        z4 = true;
                        if (dslTabDivider2.haveBeforeDivider(i9, visibleViewList.size())) {
                            i10 += dividerHeight;
                        }
                    } else {
                        z4 = true;
                    }
                    DslTabDivider dslTabDivider3 = this.tabDivider;
                    if (dslTabDivider3 != null && dslTabDivider3.haveAfterDivider(i9, visibleViewList.size()) == z4) {
                        i10 += dividerHeight;
                    }
                }
                i8 = widthMeasureSpec;
                i9 = i11;
            }
            this.itemIsEquWidth = i10 <= intRef2.element;
        }
        IntRange intRange = this.itemEquWidthCountRange;
        if (intRange != null) {
            this.itemIsEquWidth = intRange.contains(size);
        }
        if (this.itemIsEquWidth) {
            int i12 = this.itemWidth;
            if (i12 > 0) {
                z = true;
            } else {
                int paddingTop = getPaddingTop() + getPaddingBottom();
                Iterator it2 = visibleViewList.iterator();
                int i13 = 0;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i14 = i13 + 1;
                    if (i13 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    View view2 = (View) next;
                    if (this.drawDivider) {
                        DslTabDivider dslTabDivider4 = this.tabDivider;
                        if (dslTabDivider4 != null) {
                            z3 = true;
                            if (dslTabDivider4.haveBeforeDivider(i13, visibleViewList.size())) {
                                paddingTop += dividerHeight;
                            }
                        } else {
                            z3 = true;
                        }
                        DslTabDivider dslTabDivider5 = this.tabDivider;
                        it = it2;
                        if (dslTabDivider5 != null && dslTabDivider5.haveAfterDivider(i13, visibleViewList.size()) == z3) {
                            paddingTop += dividerHeight;
                        }
                    } else {
                        it = it2;
                    }
                    ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type com.angcyo.tablayout.DslTabLayout.LayoutParams");
                    LayoutParams layoutParams4 = (LayoutParams) layoutParams3;
                    paddingTop += ((FrameLayout.LayoutParams) layoutParams4).topMargin + ((FrameLayout.LayoutParams) layoutParams4).bottomMargin;
                    it2 = it;
                    i13 = i14;
                }
                z = true;
                i12 = (intRef2.element - paddingTop) / size;
            }
            i2 = LibExKt.exactlyMeasure(i12);
            i = 0;
        } else {
            z = true;
            i = 0;
            i2 = -1;
        }
        this._childAllWidthSum = i;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        List<View> list = visibleViewList;
        int i15 = i;
        int i16 = i15;
        for (Object obj2 : list) {
            int i17 = i15 + 1;
            if (i15 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            View view3 = (View) obj2;
            ViewGroup.LayoutParams layoutParams5 = view3.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams5, str3);
            LayoutParams layoutParams6 = (LayoutParams) layoutParams5;
            if (layoutParams6.getWeight() < 0.0f) {
                i3 = i15;
                i4 = i2;
                z2 = true;
                str2 = str3;
                int[] calcLayoutWidthHeight = LibExKt.calcLayoutWidthHeight(this, layoutParams6.getLayoutWidth(), layoutParams6.getLayoutHeight(), intRef.element, intRef2.element, 0, 0);
                if (this.itemIsEquWidth) {
                    exactlyMeasure2 = i4;
                } else {
                    int i18 = calcLayoutWidthHeight[1];
                    if (i18 > 0) {
                        exactlyMeasure2 = LibExKt.exactlyMeasure(i18);
                    } else {
                        int i19 = ((FrameLayout.LayoutParams) layoutParams6).height;
                        exactlyMeasure2 = i19 == -1 ? LibExKt.exactlyMeasure((intRef2.element - getPaddingTop()) - getPaddingBottom()) : i19 > 0 ? LibExKt.exactlyMeasure(i19) : LibExKt.atmostMeasure((intRef2.element - getPaddingTop()) - getPaddingBottom());
                    }
                }
                intRef3.element = exactlyMeasure2;
                measureVertical$measureChild$22(this, intRef, intRef2, booleanRef, intRef4, intRef3, view3);
                i5 = view3.getMeasuredHeight() + ((FrameLayout.LayoutParams) layoutParams6).topMargin;
                i6 = ((FrameLayout.LayoutParams) layoutParams6).bottomMargin;
            } else {
                i3 = i15;
                str2 = str3;
                i4 = i2;
                z2 = z;
                i5 = ((FrameLayout.LayoutParams) layoutParams6).topMargin;
                i6 = ((FrameLayout.LayoutParams) layoutParams6).bottomMargin;
            }
            int i20 = i5 + i6;
            if (this.drawDivider) {
                DslTabDivider dslTabDivider6 = this.tabDivider;
                if (dslTabDivider6 != null) {
                    i7 = i3;
                    if (dslTabDivider6.haveBeforeDivider(i7, visibleViewList.size()) == z2) {
                        i20 += dividerHeight;
                    }
                } else {
                    i7 = i3;
                }
                DslTabDivider dslTabDivider7 = this.tabDivider;
                if (dslTabDivider7 != null && dslTabDivider7.haveAfterDivider(i7, visibleViewList.size()) == z2) {
                    i20 += dividerHeight;
                }
            }
            i16 += i20;
            this._childAllWidthSum += i20;
            z = z2;
            i15 = i17;
            str3 = str2;
            i2 = i4;
        }
        String str4 = str3;
        int i21 = i2;
        boolean z5 = z;
        int i22 = intRef2.element - i16;
        for (View view4 : list) {
            ViewGroup.LayoutParams layoutParams7 = view4.getLayoutParams();
            String str5 = str4;
            Intrinsics.checkNotNull(layoutParams7, str5);
            LayoutParams layoutParams8 = (LayoutParams) layoutParams7;
            if (layoutParams8.getWeight() > 0.0f) {
                str = str5;
                int[] calcLayoutWidthHeight2 = LibExKt.calcLayoutWidthHeight(this, layoutParams8.getLayoutWidth(), layoutParams8.getLayoutHeight(), intRef.element, intRef2.element, 0, 0);
                if (this.itemIsEquWidth) {
                    exactlyMeasure = i21;
                } else if (i22 > 0) {
                    exactlyMeasure = LibExKt.exactlyMeasure(i22 * layoutParams8.getWeight());
                } else if (calcLayoutWidthHeight2[z5 ? 1 : 0] > 0) {
                    exactlyMeasure = LibExKt.exactlyMeasure(i16);
                } else {
                    int i23 = ((FrameLayout.LayoutParams) layoutParams8).height;
                    c = 65535;
                    exactlyMeasure = i23 == -1 ? LibExKt.exactlyMeasure((intRef2.element - getPaddingTop()) - getPaddingBottom()) : i23 > 0 ? LibExKt.exactlyMeasure(i23) : LibExKt.atmostMeasure((intRef2.element - getPaddingTop()) - getPaddingBottom());
                    intRef3.element = exactlyMeasure;
                    measureVertical$measureChild$22(this, intRef, intRef2, booleanRef, intRef4, intRef3, view4);
                    this._childAllWidthSum += view4.getMeasuredHeight();
                }
                c = 65535;
                intRef3.element = exactlyMeasure;
                measureVertical$measureChild$22(this, intRef, intRef2, booleanRef, intRef4, intRef3, view4);
                this._childAllWidthSum += view4.getMeasuredHeight();
            } else {
                str = str5;
            }
            str4 = str;
        }
        if (mode2 != 1073741824) {
            intRef2.element = Math.min(this._childAllWidthSum + getPaddingTop() + getPaddingBottom(), intRef2.element);
        }
        if (visibleViewList.isEmpty()) {
            intRef.element = getSuggestedMinimumWidth() > 0 ? getSuggestedMinimumWidth() : this.itemDefaultHeight;
        }
        setMeasuredDimension(intRef.element + this._maxConvexHeight, intRef2.element);
    }

    public final void observeIndexChange(@NotNull final Function1<? super DslTabLayoutConfig, Unit> config, @NotNull final Function4<? super Integer, ? super Integer, ? super Boolean, ? super Boolean, Unit> action) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(action, "action");
        configTabLayoutConfig(new Function1<DslTabLayoutConfig, Unit>() { // from class: com.angcyo.tablayout.DslTabLayout$observeIndexChange$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DslTabLayoutConfig dslTabLayoutConfig) {
                invoke2(dslTabLayoutConfig);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull DslTabLayoutConfig configTabLayoutConfig) {
                Intrinsics.checkNotNullParameter(configTabLayoutConfig, "$this$configTabLayoutConfig");
                config.invoke(configTabLayoutConfig);
                final Function4<Integer, Integer, Boolean, Boolean, Unit> function4 = action;
                configTabLayoutConfig.setOnSelectIndexChange(new Function4<Integer, List<? extends Integer>, Boolean, Boolean, Unit>() { // from class: com.angcyo.tablayout.DslTabLayout$observeIndexChange$2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num, List<? extends Integer> list, Boolean bool, Boolean bool2) {
                        invoke(num.intValue(), (List<Integer>) list, bool.booleanValue(), bool2.booleanValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(int i, @NotNull List<Integer> selectIndexList, boolean z, boolean z2) {
                        Intrinsics.checkNotNullParameter(selectIndexList, "selectIndexList");
                        Function4<Integer, Integer, Boolean, Boolean, Unit> function42 = function4;
                        Integer valueOf = Integer.valueOf(i);
                        Integer num = (Integer) CollectionsKt.firstOrNull((List) selectIndexList);
                        function42.invoke(valueOf, Integer.valueOf(num != null ? num.intValue() : -1), Boolean.valueOf(z), Boolean.valueOf(z2));
                    }
                });
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(@NotNull final Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.drawBorder) {
            holdLocation(canvas, new Function0<Unit>() { // from class: com.angcyo.tablayout.DslTabLayout$onDraw$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    DslTabBorder tabBorder = DslTabLayout.this.getTabBorder();
                    if (tabBorder != null) {
                        tabBorder.drawBorderBackground(canvas);
                    }
                }
            });
        }
        if (!this.drawIndicator || LibExKt.have(this.tabIndicator.getIndicatorStyle(), 4096)) {
            return;
        }
        this.tabIndicator.draw(canvas);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
    }

    public void onFlingChange(float velocity) {
        if (getNeedScroll()) {
            if (!this.tabEnableSelectorMode) {
                if (!isHorizontal()) {
                    startFling(-((int) velocity), 0, getMaxHeight());
                    return;
                } else if (isLayoutRtl()) {
                    startFling(-((int) velocity), getMinScrollX(), 0);
                    return;
                } else {
                    startFling(-((int) velocity), 0, getMaxScrollX());
                    return;
                }
            }
            if (isHorizontal() && isLayoutRtl()) {
                if (velocity < 0.0f) {
                    setCurrentItem$default(this, getDslSelector().getDslSelectIndex() - 1, false, false, 6, null);
                    return;
                } else {
                    if (velocity > 0.0f) {
                        setCurrentItem$default(this, getDslSelector().getDslSelectIndex() + 1, false, false, 6, null);
                        return;
                    }
                    return;
                }
            }
            if (velocity < 0.0f) {
                setCurrentItem$default(this, getDslSelector().getDslSelectIndex() + 1, false, false, 6, null);
            } else if (velocity > 0.0f) {
                setCurrentItem$default(this, getDslSelector().getDslSelectIndex() - 1, false, false, 6, null);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@NotNull MotionEvent ev) {
        boolean onInterceptTouchEvent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (getNeedScroll()) {
            if (ev.getActionMasked() == 0) {
                get_overScroller().abortAnimation();
                get_scrollAnimator().cancel();
            }
            if (isEnabled() && (super.onInterceptTouchEvent(ev) || get_gestureDetector().onTouchEvent(ev))) {
                onInterceptTouchEvent = true;
            }
            onInterceptTouchEvent = false;
        } else {
            if (isEnabled()) {
                onInterceptTouchEvent = super.onInterceptTouchEvent(ev);
            }
            onInterceptTouchEvent = false;
        }
        if (!isEnabled()) {
            return false;
        }
        if (this.itemEnableSelector) {
            return onInterceptTouchEvent;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l, int t, int r, int b) {
        if (isHorizontal()) {
            layoutHorizontal(changed, l, t, r, b);
        } else {
            layoutVertical(changed, l, t, r, b);
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (getDslSelector().getDslSelectIndex() < 0) {
            setCurrentItem$default(this, this.tabDefaultIndex, false, false, 6, null);
        }
        if (isHorizontal()) {
            measureHorizontal(widthMeasureSpec, heightMeasureSpec);
        } else {
            measureVertical(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public final void onPageScrollStateChanged(int state) {
        this._viewPagerScrollState = state;
        if (state == 0) {
            _onAnimateEnd();
            getDslSelector().updateStyle();
        }
    }

    public final void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        if (isAnimatorStart()) {
            return;
        }
        ViewPagerDelegate viewPagerDelegate = this._viewPagerDelegate;
        if (position < (viewPagerDelegate != null ? viewPagerDelegate.onGetCurrentItem() : 0)) {
            if (this._viewPagerScrollState == 1) {
                this.tabIndicator.setCurrentIndex(position + 1);
                this.tabIndicator.set_targetIndex(position);
            }
            _onAnimateValue(1 - positionOffset);
            return;
        }
        if (this._viewPagerScrollState == 1) {
            this.tabIndicator.setCurrentIndex(position);
            this.tabIndicator.set_targetIndex(position + 1);
        }
        _onAnimateValue(positionOffset);
    }

    public final void onPageSelected(int position) {
        setCurrentItem(position, true, false);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(@Nullable Parcelable state) {
        if (!(state instanceof Bundle)) {
            super.onRestoreInstanceState(state);
            return;
        }
        Bundle bundle = (Bundle) state;
        super.onRestoreInstanceState(bundle.getParcelable("old"));
        this.tabDefaultIndex = bundle.getInt("defaultIndex", this.tabDefaultIndex);
        int i = bundle.getInt("currentIndex", -1);
        getDslSelector().setDslSelectIndex(-1);
        if (i > 0) {
            setCurrentItem(i, true, false);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int layoutDirection) {
        super.onRtlPropertiesChanged(layoutDirection);
        if (layoutDirection != this._layoutDirection) {
            this._layoutDirection = layoutDirection;
            if (this.orientation == 0) {
                requestLayout();
            }
        }
    }

    @Override // android.view.View
    @Nullable
    public Parcelable onSaveInstanceState() {
        Parcelable onSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable("old", onSaveInstanceState);
        bundle.putInt("defaultIndex", this.tabDefaultIndex);
        bundle.putInt("currentIndex", getCurrentItemIndex());
        return bundle;
    }

    public boolean onScrollChange(float distance) {
        if (!getNeedScroll()) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        if (!this.tabEnableSelectorMode) {
            if (isHorizontal()) {
                scrollBy((int) distance, 0);
            } else {
                scrollBy(0, (int) distance);
            }
        }
        return true;
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        restoreScroll();
        if (getDslSelector().getDslSelectIndex() < 0) {
            setCurrentItem$default(this, this.tabDefaultIndex, false, false, 6, null);
        } else if (get_overScroller().isFinished()) {
            _scrollToTarget(getDslSelector().getDslSelectIndex(), this.layoutScrollAnim);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!isEnabled()) {
            return false;
        }
        if (!getNeedScroll()) {
            return isEnabled() && super.onTouchEvent(event);
        }
        get_gestureDetector().onTouchEvent(event);
        if (event.getActionMasked() == 3 || event.getActionMasked() == 1) {
            getParent().requestDisallowInterceptTouchEvent(false);
        } else if (event.getActionMasked() == 0) {
            get_overScroller().abortAnimation();
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(@Nullable View child) {
        super.onViewAdded(child);
        updateTabLayout();
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(@Nullable View child) {
        super.onViewRemoved(child);
        updateTabLayout();
    }

    public final void restoreScroll() {
        if (this.itemIsEquWidth || !getNeedScroll()) {
            if (getScrollX() == 0 && getScrollY() == 0) {
                return;
            }
            scrollTo(0, 0);
        }
    }

    @Override // android.view.View
    public void scrollTo(int x, int y) {
        if (isHorizontal()) {
            if (x > getMaxScrollX()) {
                super.scrollTo(getMaxScrollX(), 0);
                return;
            } else if (x < getMinScrollX()) {
                super.scrollTo(getMinScrollX(), 0);
                return;
            } else {
                super.scrollTo(x, 0);
                return;
            }
        }
        if (y > getMaxScrollY()) {
            super.scrollTo(0, getMaxScrollY());
        } else if (y < getMinScrollY()) {
            super.scrollTo(0, getMinScrollY());
        } else {
            super.scrollTo(0, y);
        }
    }

    public final void setCurrentItem(int index, boolean notify, boolean fromUser) {
        if (getCurrentItemIndex() == index) {
            _scrollToTarget(index, this.tabIndicator.getIndicatorAnim());
        } else {
            DslSelector.selector$default(getDslSelector(), index, true, notify, fromUser, false, 16, null);
        }
    }

    public final void setDrawBadge(boolean z) {
        this.drawBadge = z;
    }

    public final void setDrawBorder(boolean z) {
        this.drawBorder = z;
    }

    public final void setDrawDivider(boolean z) {
        this.drawDivider = z;
    }

    public final void setDrawHighlight(boolean z) {
        this.drawHighlight = z;
    }

    public final void setDrawIndicator(boolean z) {
        this.drawIndicator = z;
    }

    public final void setItemAutoEquWidth(boolean z) {
        this.itemAutoEquWidth = z;
    }

    public final void setItemDefaultHeight(int i) {
        this.itemDefaultHeight = i;
    }

    public final void setItemEnableSelector(boolean z) {
        this.itemEnableSelector = z;
    }

    public final void setItemEquWidthCountRange(@Nullable IntRange intRange) {
        this.itemEquWidthCountRange = intRange;
    }

    public final void setItemIsEquWidth(boolean z) {
        this.itemIsEquWidth = z;
    }

    public final void setItemWidth(int i) {
        this.itemWidth = i;
    }

    public final void setLayoutScrollAnim(boolean z) {
        this.layoutScrollAnim = z;
    }

    public final void setOnTabBadgeConfig(@NotNull Function3<? super View, ? super DslTabBadge, ? super Integer, TabBadgeConfig> function3) {
        Intrinsics.checkNotNullParameter(function3, "<set-?>");
        this.onTabBadgeConfig = function3;
    }

    public final void setOrientation(int i) {
        this.orientation = i;
    }

    public final void setScrollAnimDuration(int i) {
        this.scrollAnimDuration = i;
    }

    public final void setTabBadge(@Nullable DslTabBadge dslTabBadge) {
        this.tabBadge = dslTabBadge;
        if (dslTabBadge != null) {
            dslTabBadge.setCallback(this);
        }
        DslTabBadge dslTabBadge2 = this.tabBadge;
        if (dslTabBadge2 != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            dslTabBadge2.initAttribute(context, this.attributeSet);
        }
    }

    public final void setTabBorder(@Nullable DslTabBorder dslTabBorder) {
        this.tabBorder = dslTabBorder;
        if (dslTabBorder != null) {
            dslTabBorder.setCallback(this);
        }
        DslTabBorder dslTabBorder2 = this.tabBorder;
        if (dslTabBorder2 != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            dslTabBorder2.initAttribute(context, this.attributeSet);
        }
    }

    public final void setTabConvexBackgroundDrawable(@Nullable Drawable drawable) {
        this.tabConvexBackgroundDrawable = drawable;
    }

    public final void setTabDefaultIndex(int i) {
        this.tabDefaultIndex = i;
    }

    public final void setTabDivider(@Nullable DslTabDivider dslTabDivider) {
        this.tabDivider = dslTabDivider;
        if (dslTabDivider != null) {
            dslTabDivider.setCallback(this);
        }
        DslTabDivider dslTabDivider2 = this.tabDivider;
        if (dslTabDivider2 != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            dslTabDivider2.initAttribute(context, this.attributeSet);
        }
    }

    public final void setTabEnableSelectorMode(boolean z) {
        this.tabEnableSelectorMode = z;
    }

    public final void setTabHighlight(@Nullable DslTabHighlight dslTabHighlight) {
        this.tabHighlight = dslTabHighlight;
        if (dslTabHighlight != null) {
            dslTabHighlight.setCallback(this);
        }
        DslTabHighlight dslTabHighlight2 = this.tabHighlight;
        if (dslTabHighlight2 != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            dslTabHighlight2.initAttribute(context, this.attributeSet);
        }
    }

    public final void setTabIndicator(@NotNull DslTabIndicator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.tabIndicator = value;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        value.initAttribute(context, this.attributeSet);
    }

    public final void setTabIndicatorAnimationDuration(long j) {
        this.tabIndicatorAnimationDuration = j;
    }

    public final void setTabLayoutConfig(@Nullable DslTabLayoutConfig dslTabLayoutConfig) {
        this.tabLayoutConfig = dslTabLayoutConfig;
        if (dslTabLayoutConfig != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            dslTabLayoutConfig.initAttribute(context, this.attributeSet);
        }
    }

    public final void set_childAllWidthSum(int i) {
        this._childAllWidthSum = i;
    }

    public final void set_layoutDirection(int i) {
        this._layoutDirection = i;
    }

    public final void set_maxConvexHeight(int i) {
        this._maxConvexHeight = i;
    }

    public final void set_maxFlingVelocity(int i) {
        this._maxFlingVelocity = i;
    }

    public final void set_minFlingVelocity(int i) {
        this._minFlingVelocity = i;
    }

    public final void set_touchSlop(int i) {
        this._touchSlop = i;
    }

    public final void set_viewPagerDelegate(@Nullable ViewPagerDelegate viewPagerDelegate) {
        this._viewPagerDelegate = viewPagerDelegate;
    }

    public final void set_viewPagerScrollState(int i) {
        this._viewPagerScrollState = i;
    }

    public final void setupViewPager(@NotNull ViewPagerDelegate viewPagerDelegate) {
        Intrinsics.checkNotNullParameter(viewPagerDelegate, "viewPagerDelegate");
        this._viewPagerDelegate = viewPagerDelegate;
    }

    public final void startFling(int velocity, int min, int max) {
        int startFling$velocity = startFling$velocity(this, velocity);
        get_overScroller().abortAnimation();
        if (isHorizontal()) {
            get_overScroller().fling(getScrollX(), getScrollY(), startFling$velocity, 0, min, max, 0, 0, getMeasuredWidth(), 0);
        } else {
            get_overScroller().fling(getScrollX(), getScrollY(), 0, startFling$velocity, 0, 0, min, max, 0, getMeasuredHeight());
        }
        postInvalidate();
    }

    public final void startScroll(int dv) {
        get_overScroller().abortAnimation();
        if (isHorizontal()) {
            get_overScroller().startScroll(getScrollX(), getScrollY(), dv, 0, this.scrollAnimDuration);
        } else {
            get_overScroller().startScroll(getScrollX(), getScrollY(), 0, dv, this.scrollAnimDuration);
        }
        ViewCompat.postInvalidateOnAnimation(this);
    }

    public final void updateTabBadge(int index, @Nullable final String badgeText) {
        updateTabBadge(index, new Function1<TabBadgeConfig, Unit>() { // from class: com.angcyo.tablayout.DslTabLayout$updateTabBadge$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TabBadgeConfig tabBadgeConfig) {
                invoke2(tabBadgeConfig);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull TabBadgeConfig updateTabBadge) {
                Intrinsics.checkNotNullParameter(updateTabBadge, "$this$updateTabBadge");
                updateTabBadge.setBadgeText(badgeText);
            }
        });
    }

    public void updateTabLayout() {
        getDslSelector().updateVisibleList();
        getDslSelector().updateStyle();
        getDslSelector().updateClickListener();
    }

    @Override // android.view.View
    public boolean verifyDrawable(@NotNull Drawable who) {
        Intrinsics.checkNotNullParameter(who, "who");
        return super.verifyDrawable(who) || Intrinsics.areEqual(who, this.tabIndicator);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DslTabLayout(@NotNull final Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        Intrinsics.checkNotNullParameter(context, "context");
        this.attributeSet = attributeSet;
        this.itemDefaultHeight = LibExKt.getDpi(this) * 40;
        this.itemEnableSelector = true;
        this.itemWidth = -3;
        this.drawIndicator = true;
        this.tabIndicator = new DslTabIndicator(this);
        this.tabIndicatorAnimationDuration = 240L;
        this.tabBadgeConfigMap = new LinkedHashMap();
        this.onTabBadgeConfig = new Function3<View, DslTabBadge, Integer, TabBadgeConfig>() { // from class: com.angcyo.tablayout.DslTabLayout$onTabBadgeConfig$1
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ TabBadgeConfig invoke(View view, DslTabBadge dslTabBadge, Integer num) {
                return invoke(view, dslTabBadge, num.intValue());
            }

            @NotNull
            public final TabBadgeConfig invoke(@NotNull View view, @NotNull DslTabBadge tabBadge, int i) {
                Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(tabBadge, "tabBadge");
                TabBadgeConfig badgeConfig = DslTabLayout.this.getBadgeConfig(i);
                if (!DslTabLayout.this.isInEditMode()) {
                    tabBadge.updateBadgeConfig(badgeConfig);
                }
                return badgeConfig;
            }
        };
        this.scrollAnimDuration = 250;
        this._tempRect = new Rect();
        this.dslSelector = LazyKt.lazy(new Function0<DslSelector>() { // from class: com.angcyo.tablayout.DslTabLayout$dslSelector$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final DslSelector invoke() {
                DslSelector dslSelector = new DslSelector();
                final DslTabLayout dslTabLayout = DslTabLayout.this;
                return dslSelector.install(dslTabLayout, new Function1<DslSelectorConfig, Unit>() { // from class: com.angcyo.tablayout.DslTabLayout$dslSelector$2.1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(DslSelectorConfig dslSelectorConfig) {
                        invoke2(dslSelectorConfig);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull DslSelectorConfig install) {
                        Intrinsics.checkNotNullParameter(install, "$this$install");
                        final DslTabLayout dslTabLayout2 = DslTabLayout.this;
                        install.setOnStyleItemView(new Function3<View, Integer, Boolean, Unit>() { // from class: com.angcyo.tablayout.DslTabLayout.dslSelector.2.1.1
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(View view, Integer num, Boolean bool) {
                                invoke(view, num.intValue(), bool.booleanValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(@NotNull View itemView, int i, boolean z) {
                                Function3<View, Integer, Boolean, Unit> onStyleItemView;
                                Intrinsics.checkNotNullParameter(itemView, "itemView");
                                DslTabLayoutConfig tabLayoutConfig = DslTabLayout.this.getTabLayoutConfig();
                                if (tabLayoutConfig == null || (onStyleItemView = tabLayoutConfig.getOnStyleItemView()) == null) {
                                    return;
                                }
                                onStyleItemView.invoke(itemView, Integer.valueOf(i), Boolean.valueOf(z));
                            }
                        });
                        final DslTabLayout dslTabLayout3 = DslTabLayout.this;
                        install.setOnSelectItemView(new Function4<View, Integer, Boolean, Boolean, Boolean>() { // from class: com.angcyo.tablayout.DslTabLayout.dslSelector.2.1.2
                            {
                                super(4);
                            }

                            @Override // kotlin.jvm.functions.Function4
                            public /* bridge */ /* synthetic */ Boolean invoke(View view, Integer num, Boolean bool, Boolean bool2) {
                                return invoke(view, num.intValue(), bool.booleanValue(), bool2.booleanValue());
                            }

                            @NotNull
                            public final Boolean invoke(@NotNull View itemView, int i, boolean z, boolean z2) {
                                Function4<View, Integer, Boolean, Boolean, Boolean> onSelectItemView;
                                Intrinsics.checkNotNullParameter(itemView, "itemView");
                                DslTabLayoutConfig tabLayoutConfig = DslTabLayout.this.getTabLayoutConfig();
                                return Boolean.valueOf((tabLayoutConfig == null || (onSelectItemView = tabLayoutConfig.getOnSelectItemView()) == null) ? false : onSelectItemView.invoke(itemView, Integer.valueOf(i), Boolean.valueOf(z), Boolean.valueOf(z2)).booleanValue());
                            }
                        });
                        final DslTabLayout dslTabLayout4 = DslTabLayout.this;
                        install.setOnSelectViewChange(new Function4<View, List<? extends View>, Boolean, Boolean, Unit>() { // from class: com.angcyo.tablayout.DslTabLayout.dslSelector.2.1.3
                            {
                                super(4);
                            }

                            @Override // kotlin.jvm.functions.Function4
                            public /* bridge */ /* synthetic */ Unit invoke(View view, List<? extends View> list, Boolean bool, Boolean bool2) {
                                invoke(view, list, bool.booleanValue(), bool2.booleanValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(@Nullable View view, @NotNull List<? extends View> selectViewList, boolean z, boolean z2) {
                                Function4<View, List<? extends View>, Boolean, Boolean, Unit> onSelectViewChange;
                                Intrinsics.checkNotNullParameter(selectViewList, "selectViewList");
                                DslTabLayoutConfig tabLayoutConfig = DslTabLayout.this.getTabLayoutConfig();
                                if (tabLayoutConfig == null || (onSelectViewChange = tabLayoutConfig.getOnSelectViewChange()) == null) {
                                    return;
                                }
                                onSelectViewChange.invoke(view, selectViewList, Boolean.valueOf(z), Boolean.valueOf(z2));
                            }
                        });
                        final DslTabLayout dslTabLayout5 = DslTabLayout.this;
                        install.setOnSelectIndexChange(new Function4<Integer, List<? extends Integer>, Boolean, Boolean, Unit>() { // from class: com.angcyo.tablayout.DslTabLayout.dslSelector.2.1.4
                            {
                                super(4);
                            }

                            @Override // kotlin.jvm.functions.Function4
                            public /* bridge */ /* synthetic */ Unit invoke(Integer num, List<? extends Integer> list, Boolean bool, Boolean bool2) {
                                invoke(num.intValue(), (List<Integer>) list, bool.booleanValue(), bool2.booleanValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(int i, @NotNull List<Integer> selectList, boolean z, boolean z2) {
                                Function4<Integer, List<Integer>, Boolean, Boolean, Unit> onSelectIndexChange;
                                Intrinsics.checkNotNullParameter(selectList, "selectList");
                                if (DslTabLayout.this.getTabLayoutConfig() == null) {
                                    LibExKt.logi("选择:[" + i + "]->" + selectList + " reselect:" + z + " fromUser:" + z2);
                                }
                                Integer num = (Integer) CollectionsKt.lastOrNull((List) selectList);
                                int intValue = num != null ? num.intValue() : -1;
                                DslTabLayout.this._animateToItem(i, intValue);
                                DslTabLayout dslTabLayout6 = DslTabLayout.this;
                                dslTabLayout6._scrollToTarget(intValue, dslTabLayout6.getTabIndicator().getIndicatorAnim());
                                DslTabLayout.this.postInvalidate();
                                DslTabLayoutConfig tabLayoutConfig = DslTabLayout.this.getTabLayoutConfig();
                                if (tabLayoutConfig != null && (onSelectIndexChange = tabLayoutConfig.getOnSelectIndexChange()) != null) {
                                    onSelectIndexChange.invoke(Integer.valueOf(i), selectList, Boolean.valueOf(z), Boolean.valueOf(z2));
                                    return;
                                }
                                ViewPagerDelegate viewPagerDelegate = DslTabLayout.this.get_viewPagerDelegate();
                                if (viewPagerDelegate != null) {
                                    viewPagerDelegate.onSetCurrentItem(i, intValue, z, z2);
                                }
                            }
                        });
                    }
                });
            }
        });
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.DslTabLayout);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "context.obtainStyledAttr…R.styleable.DslTabLayout)");
        this.itemIsEquWidth = obtainStyledAttributes.getBoolean(R.styleable.DslTabLayout_tab_item_is_equ_width, this.itemIsEquWidth);
        int i = obtainStyledAttributes.getInt(R.styleable.DslTabLayout_tab_item_equ_width_count, -1);
        int i2 = Integer.MAX_VALUE;
        if (i >= 0) {
            this.itemEquWidthCountRange = new IntRange(i, Integer.MAX_VALUE);
        }
        if (obtainStyledAttributes.hasValue(R.styleable.DslTabLayout_tab_item_equ_width_count_range)) {
            String string = obtainStyledAttributes.getString(R.styleable.DslTabLayout_tab_item_equ_width_count_range);
            if (string == null || StringsKt.isBlank(string)) {
                this.itemEquWidthCountRange = null;
            } else {
                List split$default = StringsKt.split$default((CharSequence) string, new String[]{Constants.WAVE_SEPARATOR}, false, 0, 6, (Object) null);
                if (LibExKt.size(split$default) >= 2) {
                    String str = (String) CollectionsKt.getOrNull(split$default, 0);
                    int intValue = (str == null || (intOrNull3 = StringsKt.toIntOrNull(str)) == null) ? 0 : intOrNull3.intValue();
                    String str2 = (String) CollectionsKt.getOrNull(split$default, 1);
                    if (str2 != null && (intOrNull2 = StringsKt.toIntOrNull(str2)) != null) {
                        i2 = intOrNull2.intValue();
                    }
                    this.itemEquWidthCountRange = new IntRange(intValue, i2);
                } else {
                    String str3 = (String) CollectionsKt.getOrNull(split$default, 0);
                    this.itemEquWidthCountRange = new IntRange((str3 == null || (intOrNull = StringsKt.toIntOrNull(str3)) == null) ? Integer.MAX_VALUE : intOrNull.intValue(), Integer.MAX_VALUE);
                }
            }
        }
        this.itemAutoEquWidth = obtainStyledAttributes.getBoolean(R.styleable.DslTabLayout_tab_item_auto_equ_width, this.itemAutoEquWidth);
        this.itemWidth = obtainStyledAttributes.getDimensionPixelOffset(R.styleable.DslTabLayout_tab_item_width, this.itemWidth);
        this.itemDefaultHeight = obtainStyledAttributes.getDimensionPixelOffset(R.styleable.DslTabLayout_tab_item_default_height, this.itemDefaultHeight);
        this.tabDefaultIndex = obtainStyledAttributes.getInt(R.styleable.DslTabLayout_tab_default_index, this.tabDefaultIndex);
        this.drawIndicator = obtainStyledAttributes.getBoolean(R.styleable.DslTabLayout_tab_draw_indicator, this.drawIndicator);
        this.drawDivider = obtainStyledAttributes.getBoolean(R.styleable.DslTabLayout_tab_draw_divider, this.drawDivider);
        this.drawBorder = obtainStyledAttributes.getBoolean(R.styleable.DslTabLayout_tab_draw_border, this.drawBorder);
        this.drawBadge = obtainStyledAttributes.getBoolean(R.styleable.DslTabLayout_tab_draw_badge, this.drawBadge);
        this.drawHighlight = obtainStyledAttributes.getBoolean(R.styleable.DslTabLayout_tab_draw_highlight, this.drawHighlight);
        this.tabEnableSelectorMode = obtainStyledAttributes.getBoolean(R.styleable.DslTabLayout_tab_enable_selector_mode, this.tabEnableSelectorMode);
        this.tabConvexBackgroundDrawable = obtainStyledAttributes.getDrawable(R.styleable.DslTabLayout_tab_convex_background);
        this.orientation = obtainStyledAttributes.getInt(R.styleable.DslTabLayout_tab_orientation, this.orientation);
        this.layoutScrollAnim = obtainStyledAttributes.getBoolean(R.styleable.DslTabLayout_tab_layout_scroll_anim, this.layoutScrollAnim);
        this.scrollAnimDuration = obtainStyledAttributes.getInt(R.styleable.DslTabLayout_tab_scroll_anim_duration, this.scrollAnimDuration);
        if (isInEditMode()) {
            int resourceId = obtainStyledAttributes.getResourceId(R.styleable.DslTabLayout_tab_preview_item_layout_id, -1);
            int i3 = obtainStyledAttributes.getInt(R.styleable.DslTabLayout_tab_preview_item_count, 3);
            if (resourceId != -1) {
                for (int i4 = 0; i4 < i3; i4++) {
                    View inflate = LibExKt.inflate(this, resourceId, true);
                    if (inflate instanceof TextView) {
                        TextView textView = (TextView) inflate;
                        CharSequence text = textView.getText();
                        if (text == null || text.length() == 0) {
                            textView.setText("Item " + i4);
                        } else {
                            StringBuilder sb = new StringBuilder();
                            sb.append((Object) textView.getText());
                            sb.append(JsonPointer.SEPARATOR);
                            sb.append(i4);
                            textView.setText(sb.toString());
                        }
                    }
                }
            }
        }
        obtainStyledAttributes.recycle();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this._minFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this._maxFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        if (this.drawIndicator) {
            this.tabIndicator.initAttribute(context, this.attributeSet);
        }
        if (this.drawBorder) {
            setTabBorder(new DslTabBorder());
        }
        if (this.drawDivider) {
            setTabDivider(new DslTabDivider());
        }
        if (this.drawBadge) {
            setTabBadge(new DslTabBadge());
        }
        if (this.drawHighlight) {
            setTabHighlight(new DslTabHighlight(this));
        }
        setTabLayoutConfig(new DslTabLayoutConfig(this));
        setWillNotDraw(false);
        this._layoutDirection = -1;
        this._overScroller = LazyKt.lazy(new Function0<OverScroller>() { // from class: com.angcyo.tablayout.DslTabLayout$_overScroller$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final OverScroller invoke() {
                return new OverScroller(context);
            }
        });
        this._gestureDetector = LazyKt.lazy(new Function0<GestureDetectorCompat>() { // from class: com.angcyo.tablayout.DslTabLayout$_gestureDetector$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final GestureDetectorCompat invoke() {
                Context context2 = context;
                final DslTabLayout dslTabLayout = this;
                return new GestureDetectorCompat(context2, new GestureDetector.SimpleOnGestureListener() { // from class: com.angcyo.tablayout.DslTabLayout$_gestureDetector$2.1
                    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                    public boolean onFling(@Nullable MotionEvent e1, @Nullable MotionEvent e2, float velocityX, float velocityY) {
                        if (DslTabLayout.this.isHorizontal()) {
                            if (Math.abs(velocityX) <= DslTabLayout.this.get_minFlingVelocity()) {
                                return true;
                            }
                            DslTabLayout.this.onFlingChange(velocityX);
                            return true;
                        }
                        if (Math.abs(velocityY) <= DslTabLayout.this.get_minFlingVelocity()) {
                            return true;
                        }
                        DslTabLayout.this.onFlingChange(velocityY);
                        return true;
                    }

                    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                    public boolean onScroll(@Nullable MotionEvent e1, @Nullable MotionEvent e2, float distanceX, float distanceY) {
                        if (DslTabLayout.this.isHorizontal()) {
                            if (Math.abs(distanceX) > DslTabLayout.this.get_touchSlop()) {
                                return DslTabLayout.this.onScrollChange(distanceX);
                            }
                        } else if (Math.abs(distanceY) > DslTabLayout.this.get_touchSlop()) {
                            return DslTabLayout.this.onScrollChange(distanceY);
                        }
                        return false;
                    }
                });
            }
        });
        this._scrollAnimator = LazyKt.lazy(new DslTabLayout$_scrollAnimator$2(this));
    }

    @Override // android.view.ViewGroup
    @NotNull
    public ViewGroup.LayoutParams generateLayoutParams(@Nullable ViewGroup.LayoutParams p) {
        return p != null ? new LayoutParams(p) : generateDefaultLayoutParams();
    }

    public final void updateTabBadge(int index, @NotNull Function1<? super TabBadgeConfig, Unit> config) {
        Intrinsics.checkNotNullParameter(config, "config");
        TabBadgeConfig badgeConfig = getBadgeConfig(index);
        this.tabBadgeConfigMap.put(Integer.valueOf(index), badgeConfig);
        config.invoke(badgeConfig);
        postInvalidate();
    }

    public final void setTabLayoutConfig(@NotNull DslTabLayoutConfig config, @NotNull Function1<? super DslTabLayoutConfig, Unit> doIt) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(doIt, "doIt");
        setTabLayoutConfig(config);
        configTabLayoutConfig(doIt);
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006B\u000f\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tB\u0017\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0002\u0010\rB\u001f\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0002\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\u001a\u0010\u001e\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010'\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R\u001a\u0010*\u001a\u00020+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00060"}, d2 = {"Lcom/angcyo/tablayout/DslTabLayout$LayoutParams;", "Landroid/widget/FrameLayout$LayoutParams;", "c", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "source", "Landroid/view/ViewGroup$LayoutParams;", "(Landroid/view/ViewGroup$LayoutParams;)V", "width", "", "height", "(II)V", "gravity", "(III)V", "highlightDrawable", "Landroid/graphics/drawable/Drawable;", "getHighlightDrawable", "()Landroid/graphics/drawable/Drawable;", "setHighlightDrawable", "(Landroid/graphics/drawable/Drawable;)V", "indicatorContentId", "getIndicatorContentId", "()I", "setIndicatorContentId", "(I)V", "indicatorContentIndex", "getIndicatorContentIndex", "setIndicatorContentIndex", "layoutConvexHeight", "getLayoutConvexHeight", "setLayoutConvexHeight", "layoutHeight", "", "getLayoutHeight", "()Ljava/lang/String;", "setLayoutHeight", "(Ljava/lang/String;)V", "layoutWidth", "getLayoutWidth", "setLayoutWidth", "weight", "", "getWeight", "()F", "setWeight", "(F)V", "TabLayout_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class LayoutParams extends FrameLayout.LayoutParams {

        @Nullable
        private Drawable highlightDrawable;
        private int indicatorContentId;
        private int indicatorContentIndex;
        private int layoutConvexHeight;

        @Nullable
        private String layoutHeight;

        @Nullable
        private String layoutWidth;
        private float weight;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LayoutParams(@NotNull Context c, @Nullable AttributeSet attributeSet) {
            super(c, attributeSet);
            Intrinsics.checkNotNullParameter(c, "c");
            this.indicatorContentIndex = -1;
            this.indicatorContentId = -1;
            this.weight = -1.0f;
            TypedArray obtainStyledAttributes = c.obtainStyledAttributes(attributeSet, R.styleable.DslTabLayout_Layout);
            Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "c.obtainStyledAttributes…able.DslTabLayout_Layout)");
            this.layoutWidth = obtainStyledAttributes.getString(R.styleable.DslTabLayout_Layout_layout_tab_width);
            this.layoutHeight = obtainStyledAttributes.getString(R.styleable.DslTabLayout_Layout_layout_tab_height);
            this.layoutConvexHeight = obtainStyledAttributes.getDimensionPixelOffset(R.styleable.DslTabLayout_Layout_layout_tab_convex_height, this.layoutConvexHeight);
            this.indicatorContentIndex = obtainStyledAttributes.getInt(R.styleable.DslTabLayout_Layout_layout_tab_indicator_content_index, this.indicatorContentIndex);
            this.indicatorContentId = obtainStyledAttributes.getResourceId(R.styleable.DslTabLayout_Layout_layout_tab_indicator_content_id, this.indicatorContentId);
            this.weight = obtainStyledAttributes.getFloat(R.styleable.DslTabLayout_Layout_layout_tab_weight, this.weight);
            this.highlightDrawable = obtainStyledAttributes.getDrawable(R.styleable.DslTabLayout_Layout_layout_highlight_drawable);
            obtainStyledAttributes.recycle();
            if (((FrameLayout.LayoutParams) this).gravity == -1) {
                ((FrameLayout.LayoutParams) this).gravity = this.layoutConvexHeight > 0 ? 80 : 17;
            }
        }

        @Nullable
        public final Drawable getHighlightDrawable() {
            return this.highlightDrawable;
        }

        public final int getIndicatorContentId() {
            return this.indicatorContentId;
        }

        public final int getIndicatorContentIndex() {
            return this.indicatorContentIndex;
        }

        public final int getLayoutConvexHeight() {
            return this.layoutConvexHeight;
        }

        @Nullable
        public final String getLayoutHeight() {
            return this.layoutHeight;
        }

        @Nullable
        public final String getLayoutWidth() {
            return this.layoutWidth;
        }

        public final float getWeight() {
            return this.weight;
        }

        public final void setHighlightDrawable(@Nullable Drawable drawable) {
            this.highlightDrawable = drawable;
        }

        public final void setIndicatorContentId(int i) {
            this.indicatorContentId = i;
        }

        public final void setIndicatorContentIndex(int i) {
            this.indicatorContentIndex = i;
        }

        public final void setLayoutConvexHeight(int i) {
            this.layoutConvexHeight = i;
        }

        public final void setLayoutHeight(@Nullable String str) {
            this.layoutHeight = str;
        }

        public final void setLayoutWidth(@Nullable String str) {
            this.layoutWidth = str;
        }

        public final void setWeight(float f) {
            this.weight = f;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LayoutParams(@NotNull ViewGroup.LayoutParams source) {
            super(source);
            Intrinsics.checkNotNullParameter(source, "source");
            this.indicatorContentIndex = -1;
            this.indicatorContentId = -1;
            this.weight = -1.0f;
            if (source instanceof LayoutParams) {
                LayoutParams layoutParams = (LayoutParams) source;
                this.layoutWidth = layoutParams.layoutWidth;
                this.layoutHeight = layoutParams.layoutHeight;
                this.layoutConvexHeight = layoutParams.layoutConvexHeight;
                this.weight = layoutParams.weight;
                this.highlightDrawable = layoutParams.highlightDrawable;
            }
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.indicatorContentIndex = -1;
            this.indicatorContentId = -1;
            this.weight = -1.0f;
        }

        public LayoutParams(int i, int i2, int i3) {
            super(i, i2, i3);
            this.indicatorContentIndex = -1;
            this.indicatorContentId = -1;
            this.weight = -1.0f;
        }
    }
}
