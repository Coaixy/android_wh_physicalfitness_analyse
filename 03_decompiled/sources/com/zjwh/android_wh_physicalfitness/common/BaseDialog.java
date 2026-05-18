package com.zjwh.android_wh_physicalfitness.common;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.app.AppCompatDialog;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.amap.api.navi.AmapRouteActivity;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.openalliance.ad.constant.br;
import com.umeng.socialize.net.dplus.CommonNetImpl;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.common.action.ActivityAction;
import com.zjwh.android_wh_physicalfitness.common.action.AnimAction;
import com.zjwh.android_wh_physicalfitness.common.action.HandlerAction;
import com.zjwh.android_wh_physicalfitness.common.action.KeyboardAction;
import com.zjwh.android_wh_physicalfitness.common.action.ResourcesAction;
import com.zjwh.android_wh_physicalfitness.entity.sport.HomeDialogBean;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n:\u0011NOPQRSTUVWXYZ[\\]^B\u0017\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0003\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\u0012\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0012H\u0016J\u001e\u0010 \u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0012\u0010!\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010\"\u001a\u00020\u001eH\u0016J\n\u0010#\u001a\u0004\u0018\u00010$H\u0016J\b\u0010%\u001a\u00020\u000eH\u0016J\b\u0010&\u001a\u00020\u000eH\u0016J\u0012\u0010'\u001a\u00020\u001e2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\u0012\u0010*\u001a\u00020\u001e2\b\u0010+\u001a\u0004\u0018\u00010,H\u0014J\u0012\u0010-\u001a\u00020\u001e2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\u0012\u0010.\u001a\u00020\u001e2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\b\u0010/\u001a\u00020\u001eH\u0014J\b\u00100\u001a\u00020\u001eH\u0014J\u0012\u00101\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0012H\u0016J\u0012\u00102\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u00103\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001cH\u0016J\u0012\u00104\u001a\u00020\u001e2\b\b\u0001\u00105\u001a\u000206H\u0016J\u0010\u00107\u001a\u00020\u001e2\u0006\u00108\u001a\u000209H\u0016J\u0010\u0010:\u001a\u00020\u001e2\u0006\u0010;\u001a\u00020\u000eH\u0016J\u0010\u0010<\u001a\u00020\u001e2\u0006\u0010=\u001a\u00020\u000eH\u0016J\u0012\u0010>\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\tH\u0017J\u001a\u0010?\u001a\u00020\u001e2\u0010\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u0011H\u0002J\u0012\u0010@\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0017J\u001a\u0010A\u001a\u00020\u001e2\u0010\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0011H\u0002J\u0012\u0010B\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010CH\u0017J\u0012\u0010B\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010DH\u0016J\u0012\u0010E\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\bH\u0017J\u001a\u0010F\u001a\u00020\u001e2\u0010\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\u0011H\u0002J\u0010\u0010G\u001a\u00020\u001e2\u0006\u0010H\u001a\u00020\u000eH\u0016J\u0012\u0010I\u001a\u00020\u001e2\b\b\u0001\u0010J\u001a\u00020\u000eH\u0016J\u0010\u0010K\u001a\u00020\u001e2\u0006\u0010L\u001a\u00020\u000eH\u0016J\u0010\u0010M\u001a\u00020\u001e2\u0006\u0010L\u001a\u00020\u000eH\u0016R\u0018\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00000\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u001b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006_"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "Landroidx/appcompat/app/AppCompatDialog;", "Landroidx/lifecycle/LifecycleOwner;", "Lcom/zjwh/android_wh_physicalfitness/common/action/ActivityAction;", "Lcom/zjwh/android_wh_physicalfitness/common/action/ResourcesAction;", "Lcom/zjwh/android_wh_physicalfitness/common/action/HandlerAction;", "Lcom/zjwh/android_wh_physicalfitness/common/action/AnimAction;", "Lcom/zjwh/android_wh_physicalfitness/common/action/KeyboardAction;", "Landroid/content/DialogInterface$OnShowListener;", "Landroid/content/DialogInterface$OnCancelListener;", "Landroid/content/DialogInterface$OnDismissListener;", "context", "Landroid/content/Context;", "themeResId", "", "(Landroid/content/Context;I)V", "cancelListeners", "", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnCancelListener;", "dismissListeners", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnDismissListener;", "homeDialogBean", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/HomeDialogBean;", "lifecycleRegistry", "Landroidx/lifecycle/LifecycleRegistry;", "listeners", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$ListenersWrapper;", "showListeners", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnShowListener;", "addOnCancelListener", "", br.f.s, "addOnDismissListener", "addOnShowListener", br.b.C, "getContentView", "Landroid/view/View;", "getGravity", "getWindowAnimations", "onCancel", "dialog", "Landroid/content/DialogInterface;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDismiss", "onShow", "onStart", "onStop", "removeOnCancelListener", "removeOnDismissListener", "removeOnShowListener", "setBackgroundDimAmount", "dimAmount", "", "setBackgroundDimEnabled", "enabled", "", "setGravity", "gravity", "setHeight", "height", "setOnCancelListener", "setOnCancelListeners", "setOnDismissListener", "setOnDismissListeners", "setOnKeyListener", "Landroid/content/DialogInterface$OnKeyListener;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnKeyListener;", "setOnShowListener", "setOnShowListeners", "setWidth", "width", "setWindowAnimations", "id", "setXOffset", "offset", "setYOffset", "Builder", "CancelListenerWrapper", "DialogLifecycle", "DismissListenerWrapper", "KeyListenerWrapper", "ListenersWrapper", "OnCancelListener", "OnClickListener", "OnCreateListener", "OnDismissListener", "OnKeyListener", "OnShowListener", "ShowListenerWrapper", "ShowPostAtTimeWrapper", "ShowPostDelayedWrapper", "ShowPostWrapper", "ViewClickWrapper", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class BaseDialog extends AppCompatDialog implements LifecycleOwner, ActivityAction, ResourcesAction, HandlerAction, AnimAction, KeyboardAction, DialogInterface.OnShowListener, DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    @Nullable
    private List<OnCancelListener> cancelListeners;

    @Nullable
    private List<OnDismissListener> dismissListeners;

    @Nullable
    private HomeDialogBean homeDialogBean;

    @NotNull
    private final LifecycleRegistry lifecycleRegistry;

    @NotNull
    private final ListenersWrapper<BaseDialog> listeners;

    @Nullable
    private List<OnShowListener> showListeners;

    @Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\r\n\u0002\b\u0015\b\u0016\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00002\u00020\u00022\u00020\u00032\u00020\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0015\u00102\u001a\u00028\u00002\u0006\u00103\u001a\u00020\u0010H\u0016¢\u0006\u0002\u00104J\u0015\u00105\u001a\u00028\u00002\u0006\u00103\u001a\u00020#H\u0016¢\u0006\u0002\u00106J\u0015\u00107\u001a\u00028\u00002\u0006\u00103\u001a\u00020+H\u0016¢\u0006\u0002\u00108J\b\u00109\u001a\u00020!H\u0016J\u001a\u0010:\u001a\u00020!2\u0006\u0010;\u001a\u00020\u00062\b\b\u0001\u0010.\u001a\u00020\tH\u0014J\b\u0010<\u001a\u00020=H\u0016J%\u0010>\u001a\u0004\u0018\u0001H?\"\n\b\u0001\u0010?*\u0004\u0018\u00010\u001a2\b\b\u0001\u0010@\u001a\u00020\tH\u0016¢\u0006\u0002\u0010AJ\n\u0010B\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010C\u001a\u00020\u0006H\u0016J\n\u0010D\u001a\u0004\u0018\u00010!H\u0016J\b\u0010E\u001a\u00020\rH\u0016J\b\u0010F\u001a\u00020\rH\u0016J\u0010\u0010G\u001a\u00020=2\u0006\u0010H\u001a\u00020IH\u0016J\u0018\u0010J\u001a\u00020=2\u0006\u0010H\u001a\u00020I2\u0006\u0010K\u001a\u00020LH\u0016J\u0018\u0010M\u001a\u00020=2\u0006\u0010H\u001a\u00020I2\u0006\u0010N\u001a\u00020LH\u0016J\u0017\u0010O\u001a\u00028\u00002\b\b\u0001\u0010@\u001a\u00020\tH\u0016¢\u0006\u0002\u0010PJ!\u0010Q\u001a\u00028\u00002\b\b\u0001\u0010@\u001a\u00020\t2\b\u0010R\u001a\u0004\u0018\u00010SH\u0016¢\u0006\u0002\u0010TJ!\u0010Q\u001a\u00028\u00002\b\b\u0001\u0010U\u001a\u00020\t2\b\b\u0001\u0010V\u001a\u00020\tH\u0016¢\u0006\u0002\u0010WJ\u0017\u0010X\u001a\u00028\u00002\b\b\u0001\u0010Y\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010ZJ\u0015\u0010[\u001a\u00028\u00002\u0006\u0010\\\u001a\u00020\rH\u0016¢\u0006\u0002\u0010]J\u0015\u0010^\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\rH\u0016¢\u0006\u0002\u0010]J\u0015\u0010_\u001a\u00028\u00002\u0006\u0010`\u001a\u00020\rH\u0016¢\u0006\u0002\u0010]J\u0017\u0010a\u001a\u00028\u00002\b\u0010b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0002\u0010cJ\u0017\u0010a\u001a\u00028\u00002\b\b\u0001\u0010@\u001a\u00020\tH\u0016¢\u0006\u0002\u0010PJ\u0015\u0010d\u001a\u00028\u00002\u0006\u0010&\u001a\u00020\tH\u0016¢\u0006\u0002\u0010PJ\u0015\u0010e\u001a\u00028\u00002\u0006\u0010'\u001a\u00020\tH\u0016¢\u0006\u0002\u0010PJ!\u0010f\u001a\u00028\u00002\b\b\u0001\u0010@\u001a\u00020\t2\b\u0010g\u001a\u0004\u0018\u00010hH\u0016¢\u0006\u0002\u0010iJ!\u0010f\u001a\u00028\u00002\b\b\u0001\u0010U\u001a\u00020\t2\b\b\u0001\u0010j\u001a\u00020\tH\u0016¢\u0006\u0002\u0010WJ!\u0010k\u001a\u00028\u00002\b\b\u0001\u0010@\u001a\u00020\t2\b\u0010R\u001a\u0004\u0018\u00010SH\u0016¢\u0006\u0002\u0010TJ!\u0010k\u001a\u00028\u00002\b\b\u0001\u0010U\u001a\u00020\t2\b\b\u0001\u0010V\u001a\u00020\tH\u0016¢\u0006\u0002\u0010WJ'\u0010l\u001a\u00028\u00002\b\b\u0001\u0010@\u001a\u00020\t2\u000e\u00103\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001a0\u0019H\u0016¢\u0006\u0002\u0010mJ\u0015\u0010n\u001a\u00028\u00002\u0006\u00103\u001a\u00020\u001fH\u0016¢\u0006\u0002\u0010oJ\u0015\u0010p\u001a\u00028\u00002\u0006\u00103\u001a\u00020)H\u0016¢\u0006\u0002\u0010qJ!\u0010r\u001a\u00028\u00002\b\b\u0001\u0010@\u001a\u00020\t2\b\u0010g\u001a\u0004\u0018\u00010hH\u0016¢\u0006\u0002\u0010iJ!\u0010r\u001a\u00028\u00002\b\b\u0001\u0010U\u001a\u00020\t2\b\b\u0001\u0010j\u001a\u00020\tH\u0016¢\u0006\u0002\u0010WJ!\u0010s\u001a\u00028\u00002\b\b\u0001\u0010@\u001a\u00020\t2\b\b\u0001\u0010t\u001a\u00020\tH\u0016¢\u0006\u0002\u0010WJ\u0017\u0010u\u001a\u00028\u00002\b\b\u0001\u0010@\u001a\u00020\tH\u0016¢\u0006\u0002\u0010PJ\u001f\u0010v\u001a\u00028\u00002\b\b\u0001\u0010@\u001a\u00020\t2\u0006\u0010w\u001a\u00020\tH\u0016¢\u0006\u0002\u0010WJ\u0015\u0010x\u001a\u00028\u00002\u0006\u0010/\u001a\u00020\tH\u0016¢\u0006\u0002\u0010PJ\u0015\u0010y\u001a\u00028\u00002\u0006\u0010z\u001a\u00020\tH\u0016¢\u0006\u0002\u0010PJ\u0015\u0010{\u001a\u00028\u00002\u0006\u0010z\u001a\u00020\tH\u0016¢\u0006\u0002\u0010PJ\b\u0010|\u001a\u00020=H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0015\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0017\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0014\u001a\u0004\b$\u0010\u0012R\u000e\u0010&\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\u0014\u001a\u0004\b,\u0010\u0012R\u000e\u0010.\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006}"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "B", "Lcom/zjwh/android_wh_physicalfitness/common/action/ActivityAction;", "Lcom/zjwh/android_wh_physicalfitness/common/action/ResourcesAction;", "Lcom/zjwh/android_wh_physicalfitness/common/action/KeyboardAction;", "contextBuilder", "Landroid/content/Context;", "(Landroid/content/Context;)V", "animStyle", "", "backgroundDimAmount", "", "backgroundDimEnabled", "", "cancelListeners", "", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnCancelListener;", "getCancelListeners", "()Ljava/util/List;", "cancelListeners$delegate", "Lkotlin/Lazy;", "cancelable", "canceledOnTouchOutside", "clickArray", "Landroid/util/SparseArray;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnClickListener;", "Landroid/view/View;", "contentView", "getContextBuilder", "()Landroid/content/Context;", "createListener", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnCreateListener;", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "dismissListeners", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnDismissListener;", "getDismissListeners", "dismissListeners$delegate", "gravity", "height", "keyListener", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnKeyListener;", "showListeners", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnShowListener;", "getShowListeners", "showListeners$delegate", AmapRouteActivity.THEME_ID, "width", "xOffset", "yOffset", "addOnCancelListener", br.f.s, "(Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnCancelListener;)Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "addOnDismissListener", "(Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnDismissListener;)Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "addOnShowListener", "(Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnShowListener;)Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "create", "createDialog", "context", br.b.C, "", "findViewById", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "id", "(I)Landroid/view/View;", "getContentView", "getContext", "getDialog", "isCreated", "isShowing", "post", "runnable", "Ljava/lang/Runnable;", "postAtTime", "uptimeMillis", "", "postDelayed", "delayMillis", "setAnimStyle", "(I)Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "setBackground", "drawable", "Landroid/graphics/drawable/Drawable;", "(ILandroid/graphics/drawable/Drawable;)Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "viewId", "drawableId", "(II)Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "setBackgroundDimAmount", "dimAmount", "(F)Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "setBackgroundDimEnabled", "enabled", "(Z)Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "setCancelable", "setCanceledOnTouchOutside", CommonNetImpl.CANCEL, "setContentView", "view", "(Landroid/view/View;)Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "setGravity", "setHeight", "setHint", "text", "", "(ILjava/lang/CharSequence;)Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "stringId", "setImageDrawable", "setOnClickListener", "(ILcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnClickListener;)Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "setOnCreateListener", "(Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnCreateListener;)Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "setOnKeyListener", "(Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnKeyListener;)Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "setText", "setTextColor", "color", "setThemeStyle", "setVisibility", RemoteMessageConst.Notification.VISIBILITY, "setWidth", "setXOffset", "offset", "setYOffset", br.b.V, "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static class Builder<B extends Builder<B>> implements ActivityAction, ResourcesAction, KeyboardAction {
        private int animStyle;
        private float backgroundDimAmount;
        private boolean backgroundDimEnabled;

        /* renamed from: cancelListeners$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy cancelListeners;
        private boolean cancelable;
        private boolean canceledOnTouchOutside;

        @Nullable
        private SparseArray<OnClickListener<View>> clickArray;

        @Nullable
        private View contentView;

        @NotNull
        private final Context contextBuilder;

        @Nullable
        private OnCreateListener createListener;

        @Nullable
        private BaseDialog dialog;

        /* renamed from: dismissListeners$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy dismissListeners;
        private int gravity;
        private int height;

        @Nullable
        private OnKeyListener keyListener;

        /* renamed from: showListeners$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy showListeners;
        private int themeId;
        private int width;
        private int xOffset;
        private int yOffset;

        public Builder(@NotNull Context contextBuilder) {
            Intrinsics.checkNotNullParameter(contextBuilder, "contextBuilder");
            this.contextBuilder = contextBuilder;
            this.themeId = R.style.BaseDialogTheme;
            this.animStyle = -1;
            this.width = -2;
            this.height = -2;
            this.cancelable = true;
            this.canceledOnTouchOutside = true;
            this.backgroundDimEnabled = true;
            this.backgroundDimAmount = 0.5f;
            this.showListeners = LazyKt.lazy(new Function0<ArrayList<OnShowListener>>() { // from class: com.zjwh.android_wh_physicalfitness.common.BaseDialog$Builder$showListeners$2
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ArrayList<BaseDialog.OnShowListener> invoke() {
                    return new ArrayList<>();
                }
            });
            this.cancelListeners = LazyKt.lazy(new Function0<ArrayList<OnCancelListener>>() { // from class: com.zjwh.android_wh_physicalfitness.common.BaseDialog$Builder$cancelListeners$2
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ArrayList<BaseDialog.OnCancelListener> invoke() {
                    return new ArrayList<>();
                }
            });
            this.dismissListeners = LazyKt.lazy(new Function0<ArrayList<OnDismissListener>>() { // from class: com.zjwh.android_wh_physicalfitness.common.BaseDialog$Builder$dismissListeners$2
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ArrayList<BaseDialog.OnDismissListener> invoke() {
                    return new ArrayList<>();
                }
            });
        }

        private final List<OnCancelListener> getCancelListeners() {
            return (List) this.cancelListeners.getValue();
        }

        private final List<OnDismissListener> getDismissListeners() {
            return (List) this.dismissListeners.getValue();
        }

        private final List<OnShowListener> getShowListeners() {
            return (List) this.showListeners.getValue();
        }

        @NotNull
        public B addOnCancelListener(@NotNull OnCancelListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            getCancelListeners().add(listener);
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.zjwh.android_wh_physicalfitness.common.BaseDialog.Builder");
            return this;
        }

        @NotNull
        public B addOnDismissListener(@NotNull OnDismissListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            getDismissListeners().add(listener);
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.zjwh.android_wh_physicalfitness.common.BaseDialog.Builder");
            return this;
        }

        @NotNull
        public B addOnShowListener(@NotNull OnShowListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            getShowListeners().add(listener);
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.zjwh.android_wh_physicalfitness.common.BaseDialog.Builder");
            return this;
        }

        @NotNull
        public BaseDialog create() {
            if (this.contentView == null) {
                throw new IllegalArgumentException("are you ok?");
            }
            if (isShowing()) {
                dismiss();
            }
            if (this.gravity == 0) {
                this.gravity = 17;
            }
            int i = -1;
            if (this.animStyle == -1) {
                int i2 = this.gravity;
                if (i2 == 3) {
                    i = AnimAction.INSTANCE.getANIM_LEFT();
                } else if (i2 == 5) {
                    i = AnimAction.INSTANCE.getANIM_RIGHT();
                } else if (i2 == 48) {
                    i = AnimAction.INSTANCE.getANIM_TOP();
                } else if (i2 == 80) {
                    i = AnimAction.INSTANCE.getANIM_BOTTOM();
                }
                this.animStyle = i;
            }
            BaseDialog createDialog = createDialog(this.contextBuilder, this.themeId);
            this.dialog = createDialog;
            Intrinsics.checkNotNull(createDialog);
            View view = this.contentView;
            Intrinsics.checkNotNull(view);
            createDialog.setContentView(view);
            createDialog.setCancelable(this.cancelable);
            if (this.cancelable) {
                createDialog.setCanceledOnTouchOutside(this.canceledOnTouchOutside);
            }
            createDialog.setOnShowListeners(getShowListeners());
            createDialog.setOnCancelListeners(getCancelListeners());
            createDialog.setOnDismissListeners(getDismissListeners());
            createDialog.setOnKeyListener(this.keyListener);
            Window window = createDialog.getWindow();
            if (window != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                Intrinsics.checkNotNullExpressionValue(attributes, "getAttributes(...)");
                attributes.width = this.width;
                attributes.height = this.height;
                attributes.gravity = this.gravity;
                attributes.x = this.xOffset;
                attributes.y = this.yOffset;
                attributes.windowAnimations = this.animStyle;
                if (this.backgroundDimEnabled) {
                    window.addFlags(2);
                    window.setDimAmount(this.backgroundDimAmount);
                } else {
                    window.clearFlags(2);
                }
                window.setAttributes(attributes);
            }
            SparseArray<OnClickListener<View>> sparseArray = this.clickArray;
            if (sparseArray != null) {
                for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                    View view2 = this.contentView;
                    Intrinsics.checkNotNull(view2);
                    View findViewById = view2.findViewById(sparseArray.keyAt(i3));
                    if (findViewById != null) {
                        findViewById.setOnClickListener(new ViewClickWrapper(createDialog, sparseArray.valueAt(i3)));
                    }
                }
            }
            Activity activity = getActivity();
            if (activity != null) {
                DialogLifecycle.INSTANCE.with(activity, createDialog);
            }
            OnCreateListener onCreateListener = this.createListener;
            if (onCreateListener != null) {
                onCreateListener.onCreate(createDialog);
            }
            BaseDialog baseDialog = this.dialog;
            Intrinsics.checkNotNull(baseDialog);
            return baseDialog;
        }

        @NotNull
        public BaseDialog createDialog(@NotNull Context context, @StyleRes int themeId) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new BaseDialog(context, themeId);
        }

        public void dismiss() {
            BaseDialog baseDialog;
            Activity activity = getActivity();
            if (activity == null || activity.isFinishing() || activity.isDestroyed() || (baseDialog = this.dialog) == null) {
                return;
            }
            baseDialog.dismiss();
        }

        @Nullable
        public <V extends View> V findViewById(@IdRes int id) {
            View view = this.contentView;
            if (view == null) {
                throw new IllegalStateException("are you ok?");
            }
            Intrinsics.checkNotNull(view);
            return (V) view.findViewById(id);
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.action.ActivityAction
        @Nullable
        public Activity getActivity() {
            return ActivityAction.DefaultImpls.getActivity(this);
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.action.ResourcesAction
        @ColorInt
        public int getColor(@ColorRes int i) {
            return ResourcesAction.DefaultImpls.getColor(this, i);
        }

        @Nullable
        public View getContentView() {
            return this.contentView;
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.action.ActivityAction, com.zjwh.android_wh_physicalfitness.common.action.ResourcesAction
        @NotNull
        /* renamed from: getContext, reason: from getter */
        public Context getContextBuilder() {
            return this.contextBuilder;
        }

        @NotNull
        public final Context getContextBuilder() {
            return this.contextBuilder;
        }

        @Nullable
        public BaseDialog getDialog() {
            return this.dialog;
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.action.ResourcesAction
        @Nullable
        public Drawable getDrawable(@DrawableRes int i) {
            return ResourcesAction.DefaultImpls.getDrawable(this, i);
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.action.ResourcesAction
        @NotNull
        public Resources getResources() {
            return ResourcesAction.DefaultImpls.getResources(this);
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.action.ResourcesAction
        @Nullable
        public String getString(@StringRes int i) {
            return ResourcesAction.DefaultImpls.getString(this, i);
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.action.ResourcesAction
        public <S> S getSystemService(@NotNull Class<S> cls) {
            return (S) ResourcesAction.DefaultImpls.getSystemService(this, cls);
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.action.KeyboardAction
        public void hideKeyboard(@Nullable View view) {
            KeyboardAction.DefaultImpls.hideKeyboard(this, view);
        }

        public boolean isCreated() {
            return this.dialog != null;
        }

        public boolean isShowing() {
            if (isCreated()) {
                BaseDialog baseDialog = this.dialog;
                Intrinsics.checkNotNull(baseDialog);
                if (baseDialog.isShowing()) {
                    return true;
                }
            }
            return false;
        }

        public void post(@NotNull Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            if (!isShowing()) {
                addOnShowListener(new ShowPostWrapper(runnable));
                return;
            }
            BaseDialog baseDialog = this.dialog;
            if (baseDialog != null) {
                baseDialog.post(runnable);
            }
        }

        public void postAtTime(@NotNull Runnable runnable, long uptimeMillis) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            if (!isShowing()) {
                addOnShowListener(new ShowPostAtTimeWrapper(runnable, uptimeMillis));
                return;
            }
            BaseDialog baseDialog = this.dialog;
            if (baseDialog != null) {
                baseDialog.postAtTime(runnable, uptimeMillis);
            }
        }

        public void postDelayed(@NotNull Runnable runnable, long delayMillis) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            if (!isShowing()) {
                addOnShowListener(new ShowPostDelayedWrapper(runnable, delayMillis));
                return;
            }
            BaseDialog baseDialog = this.dialog;
            if (baseDialog != null) {
                baseDialog.postDelayed(runnable, delayMillis);
            }
        }

        @NotNull
        public B setAnimStyle(@StyleRes int id) {
            BaseDialog baseDialog;
            this.animStyle = id;
            if (isCreated() && (baseDialog = this.dialog) != null) {
                baseDialog.setWindowAnimations(id);
            }
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.zjwh.android_wh_physicalfitness.common.BaseDialog.Builder");
            return this;
        }

        @NotNull
        public B setBackground(@IdRes int viewId, @DrawableRes int drawableId) {
            return setBackground(viewId, ContextCompat.getDrawable(this.contextBuilder, drawableId));
        }

        @NotNull
        public B setBackgroundDimAmount(@FloatRange(from = 0.0d, to = 1.0d) float dimAmount) {
            BaseDialog baseDialog;
            this.backgroundDimAmount = dimAmount;
            if (isCreated() && (baseDialog = this.dialog) != null) {
                baseDialog.setBackgroundDimAmount(dimAmount);
            }
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.zjwh.android_wh_physicalfitness.common.BaseDialog.Builder");
            return this;
        }

        @NotNull
        public B setBackgroundDimEnabled(boolean enabled) {
            BaseDialog baseDialog;
            this.backgroundDimEnabled = enabled;
            if (isCreated() && (baseDialog = this.dialog) != null) {
                baseDialog.setBackgroundDimEnabled(enabled);
            }
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.zjwh.android_wh_physicalfitness.common.BaseDialog.Builder");
            return this;
        }

        @NotNull
        public B setCancelable(boolean cancelable) {
            BaseDialog baseDialog;
            this.cancelable = cancelable;
            if (isCreated() && (baseDialog = this.dialog) != null) {
                baseDialog.setCancelable(cancelable);
            }
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.zjwh.android_wh_physicalfitness.common.BaseDialog.Builder");
            return this;
        }

        @NotNull
        public B setCanceledOnTouchOutside(boolean cancel) {
            BaseDialog baseDialog;
            this.canceledOnTouchOutside = cancel;
            if (isCreated() && this.cancelable && (baseDialog = this.dialog) != null) {
                baseDialog.setCanceledOnTouchOutside(cancel);
            }
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.zjwh.android_wh_physicalfitness.common.BaseDialog.Builder");
            return this;
        }

        @NotNull
        public B setContentView(@LayoutRes int id) {
            return setContentView(LayoutInflater.from(this.contextBuilder).inflate(id, (ViewGroup) new FrameLayout(this.contextBuilder), false));
        }

        @NotNull
        public B setGravity(int gravity) {
            BaseDialog baseDialog;
            this.gravity = Gravity.getAbsoluteGravity(gravity, getResources().getConfiguration().getLayoutDirection());
            if (isCreated() && (baseDialog = this.dialog) != null) {
                baseDialog.setGravity(gravity);
            }
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.zjwh.android_wh_physicalfitness.common.BaseDialog.Builder");
            return this;
        }

        @NotNull
        public B setHeight(int height) {
            this.height = height;
            if (isCreated()) {
                BaseDialog baseDialog = this.dialog;
                if (baseDialog != null) {
                    baseDialog.setHeight(height);
                }
                Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.zjwh.android_wh_physicalfitness.common.BaseDialog.Builder");
                return this;
            }
            View view = this.contentView;
            ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
            if (layoutParams != null) {
                layoutParams.height = height;
                View view2 = this.contentView;
                if (view2 != null) {
                    view2.setLayoutParams(layoutParams);
                }
            }
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.zjwh.android_wh_physicalfitness.common.BaseDialog.Builder");
            return this;
        }

        @NotNull
        public B setHint(@IdRes int viewId, @StringRes int stringId) {
            return setHint(viewId, getString(stringId));
        }

        @NotNull
        public B setImageDrawable(@IdRes int viewId, @DrawableRes int drawableId) {
            return setBackground(viewId, ContextCompat.getDrawable(this.contextBuilder, drawableId));
        }

        @NotNull
        public B setOnClickListener(@IdRes int id, @NotNull OnClickListener<? extends View> listener) {
            BaseDialog baseDialog;
            View findViewById;
            Intrinsics.checkNotNullParameter(listener, "listener");
            if (this.clickArray == null) {
                this.clickArray = new SparseArray<>();
            }
            SparseArray<OnClickListener<View>> sparseArray = this.clickArray;
            Intrinsics.checkNotNull(sparseArray);
            sparseArray.put(id, listener);
            if (isCreated() && (baseDialog = this.dialog) != null && (findViewById = baseDialog.findViewById(id)) != null) {
                findViewById.setOnClickListener(new ViewClickWrapper(this.dialog, listener));
            }
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.zjwh.android_wh_physicalfitness.common.BaseDialog.Builder");
            return this;
        }

        @NotNull
        public B setOnCreateListener(@NotNull OnCreateListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.createListener = listener;
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.zjwh.android_wh_physicalfitness.common.BaseDialog.Builder");
            return this;
        }

        @NotNull
        public B setOnKeyListener(@NotNull OnKeyListener listener) {
            BaseDialog baseDialog;
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.keyListener = listener;
            if (isCreated() && (baseDialog = this.dialog) != null) {
                baseDialog.setOnKeyListener(listener);
            }
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.zjwh.android_wh_physicalfitness.common.BaseDialog.Builder");
            return this;
        }

        @NotNull
        public B setText(@IdRes int viewId, @StringRes int stringId) {
            return setText(viewId, getString(stringId));
        }

        @NotNull
        public B setTextColor(@IdRes int id, @ColorInt int color) {
            TextView textView = (TextView) findViewById(id);
            if (textView != null) {
                textView.setTextColor(color);
            }
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.zjwh.android_wh_physicalfitness.common.BaseDialog.Builder");
            return this;
        }

        @NotNull
        public B setThemeStyle(@StyleRes int id) {
            this.themeId = id;
            if (isCreated()) {
                throw new IllegalStateException("are you ok?");
            }
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.zjwh.android_wh_physicalfitness.common.BaseDialog.Builder");
            return this;
        }

        @NotNull
        public B setVisibility(@IdRes int id, int visibility) {
            View findViewById = findViewById(id);
            if (findViewById != null) {
                findViewById.setVisibility(visibility);
            }
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.zjwh.android_wh_physicalfitness.common.BaseDialog.Builder");
            return this;
        }

        @NotNull
        public B setWidth(int width) {
            this.width = width;
            if (isCreated()) {
                BaseDialog baseDialog = this.dialog;
                if (baseDialog != null) {
                    baseDialog.setWidth(width);
                }
                Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.zjwh.android_wh_physicalfitness.common.BaseDialog.Builder");
                return this;
            }
            View view = this.contentView;
            ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
            if (layoutParams != null) {
                layoutParams.width = width;
                View view2 = this.contentView;
                if (view2 != null) {
                    view2.setLayoutParams(layoutParams);
                }
            }
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.zjwh.android_wh_physicalfitness.common.BaseDialog.Builder");
            return this;
        }

        @NotNull
        public B setXOffset(int offset) {
            BaseDialog baseDialog;
            this.xOffset = offset;
            if (isCreated() && (baseDialog = this.dialog) != null) {
                baseDialog.setXOffset(offset);
            }
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.zjwh.android_wh_physicalfitness.common.BaseDialog.Builder");
            return this;
        }

        @NotNull
        public B setYOffset(int offset) {
            BaseDialog baseDialog;
            this.yOffset = offset;
            if (isCreated() && (baseDialog = this.dialog) != null) {
                baseDialog.setYOffset(offset);
            }
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.zjwh.android_wh_physicalfitness.common.BaseDialog.Builder");
            return this;
        }

        public void show() {
            BaseDialog baseDialog;
            Activity activity = getActivity();
            if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
            if (!isCreated()) {
                create();
            }
            if (isShowing() || (baseDialog = this.dialog) == null) {
                return;
            }
            baseDialog.show();
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.action.KeyboardAction
        public void showKeyboard(@Nullable View view) {
            KeyboardAction.DefaultImpls.showKeyboard(this, view);
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.action.ActivityAction
        public void startActivity(@NotNull Intent intent) {
            ActivityAction.DefaultImpls.startActivity(this, intent);
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.action.KeyboardAction
        public void toggleSoftInput(@Nullable View view) {
            KeyboardAction.DefaultImpls.toggleSoftInput(this, view);
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.action.ResourcesAction
        @Nullable
        public String getString(@StringRes int i, @NotNull Object... objArr) {
            return ResourcesAction.DefaultImpls.getString(this, i, objArr);
        }

        @NotNull
        public B setBackground(@IdRes int id, @Nullable Drawable drawable) {
            View findViewById = findViewById(id);
            if (findViewById != null) {
                findViewById.setBackground(drawable);
            }
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.zjwh.android_wh_physicalfitness.common.BaseDialog.Builder");
            return this;
        }

        @NotNull
        public B setHint(@IdRes int id, @Nullable CharSequence text) {
            TextView textView = (TextView) findViewById(id);
            if (textView != null) {
                textView.setHint(text);
            }
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.zjwh.android_wh_physicalfitness.common.BaseDialog.Builder");
            return this;
        }

        @NotNull
        public B setImageDrawable(@IdRes int id, @Nullable Drawable drawable) {
            ImageView imageView = (ImageView) findViewById(id);
            if (imageView != null) {
                imageView.setImageDrawable(drawable);
            }
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.zjwh.android_wh_physicalfitness.common.BaseDialog.Builder");
            return this;
        }

        @NotNull
        public B setText(@IdRes int id, @Nullable CharSequence text) {
            TextView textView = (TextView) findViewById(id);
            if (textView != null) {
                textView.setText(text);
            }
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.zjwh.android_wh_physicalfitness.common.BaseDialog.Builder");
            return this;
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.action.ActivityAction
        public void startActivity(@NotNull Class<? extends Activity> cls) {
            ActivityAction.DefaultImpls.startActivity(this, cls);
        }

        @NotNull
        public B setContentView(@Nullable View view) {
            int i;
            if (view != null) {
                this.contentView = view;
                if (isCreated()) {
                    BaseDialog baseDialog = this.dialog;
                    if (baseDialog != null) {
                        baseDialog.setContentView(view);
                    }
                    Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.zjwh.android_wh_physicalfitness.common.BaseDialog.Builder");
                    return this;
                }
                View view2 = this.contentView;
                ViewGroup.LayoutParams layoutParams = view2 != null ? view2.getLayoutParams() : null;
                if (layoutParams != null && this.width == -2 && this.height == -2) {
                    setWidth(layoutParams.width);
                    setHeight(layoutParams.height);
                }
                if (this.gravity == 0) {
                    if (layoutParams instanceof FrameLayout.LayoutParams) {
                        int i2 = ((FrameLayout.LayoutParams) layoutParams).gravity;
                        if (i2 != -1) {
                            setGravity(i2);
                        }
                    } else if ((layoutParams instanceof LinearLayout.LayoutParams) && (i = ((LinearLayout.LayoutParams) layoutParams).gravity) != 0) {
                        setGravity(i);
                    }
                    if (this.gravity == 0) {
                        setGravity(17);
                    }
                }
                Intrinsics.checkNotNull(this, "null cannot be cast to non-null type B of com.zjwh.android_wh_physicalfitness.common.BaseDialog.Builder");
                return this;
            }
            throw new IllegalArgumentException("are you ok?");
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003B\u000f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$CancelListenerWrapper;", "Ljava/lang/ref/SoftReference;", "Landroid/content/DialogInterface$OnCancelListener;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnCancelListener;", "referent", "(Landroid/content/DialogInterface$OnCancelListener;)V", "onCancel", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class CancelListenerWrapper extends SoftReference<DialogInterface.OnCancelListener> implements OnCancelListener {
        public CancelListenerWrapper(@Nullable DialogInterface.OnCancelListener onCancelListener) {
            super(onCancelListener);
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.BaseDialog.OnCancelListener
        public void onCancel(@Nullable BaseDialog dialog) {
            DialogInterface.OnCancelListener onCancelListener = get();
            if (onCancelListener != null) {
                onCancelListener.onCancel(dialog);
            }
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u0000 \u001a2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u001aB\u0019\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u001a\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u000eH\u0016J\u0010\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0012\u0010\u0016\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\u0017\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\u0018\u001a\u00020\fH\u0002J\b\u0010\u0019\u001a\u00020\fH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$DialogLifecycle;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnShowListener;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnDismissListener;", "activity", "Landroid/app/Activity;", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "(Landroid/app/Activity;Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;)V", "dialogAnim", "", "onActivityCreated", "", "savedInstanceState", "Landroid/os/Bundle;", "onActivityDestroyed", "onActivityPaused", "onActivityResumed", "onActivitySaveInstanceState", "outState", "onActivityStarted", "onActivityStopped", "onDismiss", "onShow", "registerActivityLifecycleCallbacks", "unregisterActivityLifecycleCallbacks", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class DialogLifecycle implements Application.ActivityLifecycleCallbacks, OnShowListener, OnDismissListener {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @Nullable
        private Activity activity;

        @Nullable
        private BaseDialog dialog;
        private int dialogAnim;

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$DialogLifecycle$Companion;", "", "()V", JsonPOJOBuilder.DEFAULT_WITH_PREFIX, "", "activity", "Landroid/app/Activity;", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final void with(@NotNull Activity activity, @Nullable BaseDialog dialog) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                new DialogLifecycle(activity, dialog);
            }

            private Companion() {
            }
        }

        public DialogLifecycle(@Nullable Activity activity, @Nullable BaseDialog baseDialog) {
            this.activity = activity;
            this.dialog = baseDialog;
            if (baseDialog != null) {
                baseDialog.addOnShowListener(this);
            }
            BaseDialog baseDialog2 = this.dialog;
            if (baseDialog2 != null) {
                BaseDialog.addOnDismissListener$default(baseDialog2, this, null, 2, null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onActivityResumed$lambda$1$lambda$0(BaseDialog it, DialogLifecycle this$0) {
            Intrinsics.checkNotNullParameter(it, "$it");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            if (it.isShowing()) {
                it.setWindowAnimations(this$0.dialogAnim);
            }
        }

        private final void registerActivityLifecycleCallbacks() {
            Activity activity = this.activity;
            if (activity != null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    activity.registerActivityLifecycleCallbacks(this);
                } else {
                    activity.getApplication().registerActivityLifecycleCallbacks(this);
                }
            }
        }

        private final void unregisterActivityLifecycleCallbacks() {
            Activity activity = this.activity;
            if (activity != null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    activity.unregisterActivityLifecycleCallbacks(this);
                } else {
                    activity.getApplication().unregisterActivityLifecycleCallbacks(this);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (this.activity != activity) {
                return;
            }
            unregisterActivityLifecycleCallbacks();
            this.activity = null;
            BaseDialog baseDialog = this.dialog;
            if (baseDialog != null) {
                baseDialog.removeOnShowListener(this);
                baseDialog.removeOnDismissListener(this);
                if (baseDialog.isShowing()) {
                    baseDialog.dismiss();
                }
            }
            this.dialog = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@NotNull Activity activity) {
            BaseDialog baseDialog;
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (this.activity == activity && (baseDialog = this.dialog) != null && baseDialog.isShowing()) {
                this.dialogAnim = baseDialog.getWindowAnimations();
                baseDialog.setWindowAnimations(0);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            final BaseDialog baseDialog = this.dialog;
            if (baseDialog == null || !baseDialog.isShowing()) {
                return;
            }
            baseDialog.postDelayed(new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.common.OooO00o
                @Override // java.lang.Runnable
                public final void run() {
                    BaseDialog.DialogLifecycle.onActivityResumed$lambda$1$lambda$0(BaseDialog.this, this);
                }
            }, 100L);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.BaseDialog.OnDismissListener
        public void onDismiss(@Nullable BaseDialog dialog) {
            this.dialog = null;
            unregisterActivityLifecycleCallbacks();
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.BaseDialog.OnShowListener
        public void onShow(@Nullable BaseDialog dialog) {
            this.dialog = dialog;
            registerActivityLifecycleCallbacks();
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003B\u000f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$DismissListenerWrapper;", "Ljava/lang/ref/SoftReference;", "Landroid/content/DialogInterface$OnDismissListener;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnDismissListener;", "referent", "(Landroid/content/DialogInterface$OnDismissListener;)V", "onDismiss", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class DismissListenerWrapper extends SoftReference<DialogInterface.OnDismissListener> implements OnDismissListener {
        public DismissListenerWrapper(@Nullable DialogInterface.OnDismissListener onDismissListener) {
            super(onDismissListener);
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.BaseDialog.OnDismissListener
        public void onDismiss(@Nullable BaseDialog dialog) {
            DialogInterface.OnDismissListener onDismissListener = get();
            if (onDismissListener != null) {
                onDismissListener.onDismiss(dialog);
            }
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J$\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$KeyListenerWrapper;", "Landroid/content/DialogInterface$OnKeyListener;", br.f.s, "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnKeyListener;", "(Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnKeyListener;)V", "onKey", "", "dialog", "Landroid/content/DialogInterface;", "keyCode", "", "event", "Landroid/view/KeyEvent;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class KeyListenerWrapper implements DialogInterface.OnKeyListener {

        @Nullable
        private final OnKeyListener listener;

        public KeyListenerWrapper(@Nullable OnKeyListener onKeyListener) {
            this.listener = onKeyListener;
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(@Nullable DialogInterface dialog, int keyCode, @Nullable KeyEvent event) {
            OnKeyListener onKeyListener = this.listener;
            if (onKeyListener == null || !(dialog instanceof BaseDialog)) {
                return false;
            }
            return onKeyListener.onKey((BaseDialog) dialog, event);
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0010\b\u0000\u0010\u0001*\u00020\u0002*\u00020\u0003*\u00020\u00042\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00010\u00052\u00020\u00022\u00020\u00032\u00020\u0004B\u000f\u0012\b\u0010\u0006\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0007J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\f\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\r\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\u000e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$ListenersWrapper;", ExifInterface.GPS_DIRECTION_TRUE, "Landroid/content/DialogInterface$OnShowListener;", "Landroid/content/DialogInterface$OnCancelListener;", "Landroid/content/DialogInterface$OnDismissListener;", "Ljava/lang/ref/SoftReference;", "referent", "(Landroid/content/DialogInterface$OnShowListener;)V", "onCancel", "", "dialog", "Landroid/content/DialogInterface;", "onDismiss", "onShow", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ListenersWrapper<T extends DialogInterface.OnShowListener & DialogInterface.OnCancelListener & DialogInterface.OnDismissListener> extends SoftReference<T> implements DialogInterface.OnShowListener, DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
        public ListenersWrapper(@Nullable T t) {
            super(t);
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(@Nullable DialogInterface dialog) {
            DialogInterface.OnShowListener onShowListener = (DialogInterface.OnShowListener) get();
            if (onShowListener != null) {
                ((DialogInterface.OnCancelListener) onShowListener).onCancel(dialog);
            }
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(@Nullable DialogInterface dialog) {
            DialogInterface.OnShowListener onShowListener = (DialogInterface.OnShowListener) get();
            if (onShowListener != null) {
                ((DialogInterface.OnDismissListener) onShowListener).onDismiss(dialog);
            }
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(@Nullable DialogInterface dialog) {
            DialogInterface.OnShowListener onShowListener = (DialogInterface.OnShowListener) get();
            if (onShowListener != null) {
                onShowListener.onShow(dialog);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnCancelListener;", "", "onCancel", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnCancelListener {
        void onCancel(@Nullable BaseDialog dialog);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u001f\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00028\u0000H&¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnClickListener;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Landroid/view/View;", "", "onClick", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "view", "(Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;Landroid/view/View;)V", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnClickListener<V extends View> {
        void onClick(@Nullable BaseDialog dialog, @NotNull V view);
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnCreateListener;", "", "onCreate", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnCreateListener {
        void onCreate(@Nullable BaseDialog dialog);
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnDismissListener;", "", "onDismiss", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnDismissListener {
        void onDismiss(@Nullable BaseDialog dialog);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnKeyListener;", "", "onKey", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "event", "Landroid/view/KeyEvent;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnKeyListener {
        boolean onKey(@Nullable BaseDialog dialog, @Nullable KeyEvent event);
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnShowListener;", "", "onShow", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnShowListener {
        void onShow(@Nullable BaseDialog dialog);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003B\u000f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$ShowListenerWrapper;", "Ljava/lang/ref/SoftReference;", "Landroid/content/DialogInterface$OnShowListener;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnShowListener;", "referent", "(Landroid/content/DialogInterface$OnShowListener;)V", "onShow", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ShowListenerWrapper extends SoftReference<DialogInterface.OnShowListener> implements OnShowListener {
        public ShowListenerWrapper(@Nullable DialogInterface.OnShowListener onShowListener) {
            super(onShowListener);
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.BaseDialog.OnShowListener
        public void onShow(@Nullable BaseDialog dialog) {
            DialogInterface.OnShowListener onShowListener = get();
            if (onShowListener != null) {
                onShowListener.onShow(dialog);
            }
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$ShowPostAtTimeWrapper;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnShowListener;", "runnable", "Ljava/lang/Runnable;", "uptimeMillis", "", "(Ljava/lang/Runnable;J)V", "onShow", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ShowPostAtTimeWrapper implements OnShowListener {

        @NotNull
        private final Runnable runnable;
        private final long uptimeMillis;

        public ShowPostAtTimeWrapper(@NotNull Runnable runnable, long j) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            this.runnable = runnable;
            this.uptimeMillis = j;
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.BaseDialog.OnShowListener
        public void onShow(@Nullable BaseDialog dialog) {
            if (dialog != null) {
                dialog.removeOnShowListener(this);
            }
            if (dialog != null) {
                dialog.postAtTime(this.runnable, this.uptimeMillis);
            }
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$ShowPostDelayedWrapper;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnShowListener;", "runnable", "Ljava/lang/Runnable;", "delayMillis", "", "(Ljava/lang/Runnable;J)V", "onShow", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ShowPostDelayedWrapper implements OnShowListener {
        private final long delayMillis;

        @Nullable
        private final Runnable runnable;

        public ShowPostDelayedWrapper(@Nullable Runnable runnable, long j) {
            this.runnable = runnable;
            this.delayMillis = j;
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.BaseDialog.OnShowListener
        public void onShow(@Nullable BaseDialog dialog) {
            if (this.runnable == null) {
                return;
            }
            if (dialog != null) {
                dialog.removeOnShowListener(this);
            }
            if (dialog != null) {
                dialog.postDelayed(this.runnable, this.delayMillis);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$ShowPostWrapper;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnShowListener;", "runnable", "Ljava/lang/Runnable;", "(Ljava/lang/Runnable;)V", "onShow", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ShowPostWrapper implements OnShowListener {

        @Nullable
        private final Runnable runnable;

        public ShowPostWrapper(@Nullable Runnable runnable) {
            this.runnable = runnable;
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.BaseDialog.OnShowListener
        public void onShow(@Nullable BaseDialog dialog) {
            if (this.runnable == null) {
                return;
            }
            if (dialog != null) {
                dialog.removeOnShowListener(this);
            }
            if (dialog != null) {
                dialog.post(this.runnable);
            }
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$ViewClickWrapper;", "Landroid/view/View$OnClickListener;", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", br.f.s, "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnClickListener;", "Landroid/view/View;", "(Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnClickListener;)V", "onClick", "", "view", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ViewClickWrapper implements View.OnClickListener {

        @Nullable
        private final BaseDialog dialog;

        @Nullable
        private final OnClickListener<View> listener;

        public ViewClickWrapper(@Nullable BaseDialog baseDialog, @Nullable OnClickListener<View> onClickListener) {
            this.dialog = baseDialog;
            this.listener = onClickListener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            OnClickListener<View> onClickListener = this.listener;
            if (onClickListener != null) {
                onClickListener.onClick(this.dialog, view);
            }
        }
    }

    public /* synthetic */ BaseDialog(Context context, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? R.style.BaseDialogTheme : i);
    }

    public static /* synthetic */ void addOnDismissListener$default(BaseDialog baseDialog, OnDismissListener onDismissListener, HomeDialogBean homeDialogBean, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addOnDismissListener");
        }
        if ((i & 2) != 0) {
            homeDialogBean = null;
        }
        baseDialog.addOnDismissListener(onDismissListener, homeDialogBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setOnCancelListeners(List<OnCancelListener> listeners) {
        super.setOnCancelListener(this.listeners);
        this.cancelListeners = listeners;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setOnDismissListeners(List<OnDismissListener> listeners) {
        super.setOnDismissListener(this.listeners);
        this.dismissListeners = listeners;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setOnShowListeners(List<OnShowListener> listeners) {
        super.setOnShowListener(this.listeners);
        this.showListeners = listeners;
    }

    public void addOnCancelListener(@Nullable OnCancelListener listener) {
        if (this.cancelListeners == null) {
            this.cancelListeners = new ArrayList();
            super.setOnCancelListener(this.listeners);
        }
        List<OnCancelListener> list = this.cancelListeners;
        if (list != null) {
            list.add(listener);
        }
    }

    public void addOnDismissListener(@Nullable OnDismissListener listener, @Nullable HomeDialogBean homeDialogBean) {
        if (this.dismissListeners == null) {
            this.dismissListeners = new ArrayList();
            super.setOnDismissListener(this.listeners);
        }
        List<OnDismissListener> list = this.dismissListeners;
        if (list != null) {
            list.add(listener);
        }
    }

    public void addOnShowListener(@Nullable OnShowListener listener) {
        if (this.showListeners == null) {
            this.showListeners = new ArrayList();
            super.setOnShowListener(this.listeners);
        }
        List<OnShowListener> list = this.showListeners;
        if (list != null) {
            list.add(listener);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        removeCallbacks();
        View currentFocus = getCurrentFocus();
        if (currentFocus != null) {
            ((InputMethodManager) getSystemService(InputMethodManager.class)).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
        super.dismiss();
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.ActivityAction
    @Nullable
    public Activity getActivity() {
        return ActivityAction.DefaultImpls.getActivity(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.ResourcesAction
    @ColorInt
    public int getColor(@ColorRes int i) {
        return ResourcesAction.DefaultImpls.getColor(this, i);
    }

    @Nullable
    public View getContentView() {
        View findViewById = findViewById(android.R.id.content);
        if (!(findViewById instanceof ViewGroup)) {
            return findViewById;
        }
        ViewGroup viewGroup = (ViewGroup) findViewById;
        return viewGroup.getChildCount() == 1 ? viewGroup.getChildAt(0) : findViewById;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.ResourcesAction
    @Nullable
    public Drawable getDrawable(@DrawableRes int i) {
        return ResourcesAction.DefaultImpls.getDrawable(this, i);
    }

    public int getGravity() {
        WindowManager.LayoutParams attributes;
        Window window = getWindow();
        if (window == null || (attributes = window.getAttributes()) == null) {
            return 0;
        }
        return attributes.gravity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.HandlerAction
    @NotNull
    public Handler getHandler() {
        return HandlerAction.DefaultImpls.getHandler(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.ResourcesAction
    @NotNull
    public Resources getResources() {
        return ResourcesAction.DefaultImpls.getResources(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.ResourcesAction
    @Nullable
    public String getString(@StringRes int i) {
        return ResourcesAction.DefaultImpls.getString(this, i);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.ResourcesAction
    public <S> S getSystemService(@NotNull Class<S> cls) {
        return (S) ResourcesAction.DefaultImpls.getSystemService(this, cls);
    }

    public int getWindowAnimations() {
        Window window = getWindow();
        if (window == null) {
            return -1;
        }
        return window.getAttributes().windowAnimations;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.KeyboardAction
    public void hideKeyboard(@Nullable View view) {
        KeyboardAction.DefaultImpls.hideKeyboard(this, view);
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(@Nullable DialogInterface dialog) {
        List<OnCancelListener> list = this.cancelListeners;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                OnCancelListener onCancelListener = list.get(i);
                if (onCancelListener != null) {
                    onCancelListener.onCancel(this);
                }
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(@Nullable DialogInterface dialog) {
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        List<OnDismissListener> list = this.dismissListeners;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                OnDismissListener onDismissListener = list.get(i);
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(this);
                }
            }
        }
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(@Nullable DialogInterface dialog) {
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        List<OnShowListener> list = this.showListeners;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                OnShowListener onShowListener = list.get(i);
                if (onShowListener != null) {
                    onShowListener.onShow(this);
                }
            }
        }
    }

    @Override // androidx.activity.ComponentDialog, android.app.Dialog
    public void onStart() {
        super.onStart();
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_START);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public void onStop() {
        super.onStop();
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.HandlerAction
    public boolean post(@NotNull Runnable runnable) {
        return HandlerAction.DefaultImpls.post(this, runnable);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.HandlerAction
    public boolean postAtTime(@NotNull Runnable runnable, long j) {
        return HandlerAction.DefaultImpls.postAtTime(this, runnable, j);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.HandlerAction
    public boolean postDelayed(@NotNull Runnable runnable, long j) {
        return HandlerAction.DefaultImpls.postDelayed(this, runnable, j);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.HandlerAction
    public void removeCallbacks() {
        HandlerAction.DefaultImpls.removeCallbacks(this);
    }

    public void removeOnCancelListener(@Nullable OnCancelListener listener) {
        List<OnCancelListener> list = this.cancelListeners;
        if (list != null) {
            list.remove(listener);
        }
    }

    public void removeOnDismissListener(@Nullable OnDismissListener listener) {
        List<OnDismissListener> list = this.dismissListeners;
        if (list != null) {
            list.remove(listener);
        }
    }

    public void removeOnShowListener(@Nullable OnShowListener listener) {
        List<OnShowListener> list = this.showListeners;
        if (list != null) {
            list.remove(listener);
        }
    }

    public void setBackgroundDimAmount(@FloatRange(from = 0.0d, to = 1.0d) float dimAmount) {
        Window window = getWindow();
        if (window != null) {
            window.setDimAmount(dimAmount);
        }
    }

    public void setBackgroundDimEnabled(boolean enabled) {
        if (enabled) {
            Window window = getWindow();
            if (window != null) {
                window.addFlags(2);
                return;
            }
            return;
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.clearFlags(2);
        }
    }

    public void setGravity(int gravity) {
        Window window = getWindow();
        if (window != null) {
            window.setGravity(gravity);
        }
    }

    public void setHeight(int height) {
        Window window = getWindow();
        if (window == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (attributes != null) {
            attributes.height = height;
        }
        window.setAttributes(attributes);
    }

    @Override // android.app.Dialog
    @Deprecated(message = "请使用 {@link #addOnCancelListener(BaseDialog.OnCancelListener)}")
    public void setOnCancelListener(@Nullable DialogInterface.OnCancelListener listener) {
        if (listener == null) {
            return;
        }
        addOnCancelListener(new CancelListenerWrapper(listener));
    }

    @Override // android.app.Dialog
    @Deprecated(message = "请使用 {@link #addOnDismissListener(BaseDialog.OnDismissListener)}")
    public void setOnDismissListener(@Nullable DialogInterface.OnDismissListener listener) {
        if (listener == null) {
            return;
        }
        addOnDismissListener$default(this, new DismissListenerWrapper(listener), null, 2, null);
    }

    @Override // android.app.Dialog
    @Deprecated(message = "请使用 {@link #setOnKeyListener(BaseDialog.OnKeyListener)}", replaceWith = @ReplaceWith(expression = "super.setOnKeyListener(listener)", imports = {"androidx.appcompat.app.AppCompatDialog"}))
    public void setOnKeyListener(@Nullable DialogInterface.OnKeyListener listener) {
        super.setOnKeyListener(listener);
    }

    @Override // android.app.Dialog
    @Deprecated(message = "请使用 {@link #addOnShowListener(BaseDialog.OnShowListener)}}")
    public void setOnShowListener(@Nullable DialogInterface.OnShowListener listener) {
        if (listener == null) {
            return;
        }
        addOnShowListener(new ShowListenerWrapper(listener));
    }

    public void setWidth(int width) {
        Window window = getWindow();
        if (window == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (attributes != null) {
            attributes.width = width;
        }
        window.setAttributes(attributes);
    }

    public void setWindowAnimations(@StyleRes int id) {
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(id);
        }
    }

    public void setXOffset(int offset) {
        Window window = getWindow();
        if (window == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (attributes != null) {
            attributes.x = offset;
        }
        window.setAttributes(attributes);
    }

    public void setYOffset(int offset) {
        Window window = getWindow();
        if (window == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (attributes != null) {
            attributes.y = offset;
        }
        window.setAttributes(attributes);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.KeyboardAction
    public void showKeyboard(@Nullable View view) {
        KeyboardAction.DefaultImpls.showKeyboard(this, view);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.ActivityAction
    public void startActivity(@NotNull Intent intent) {
        ActivityAction.DefaultImpls.startActivity(this, intent);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.KeyboardAction
    public void toggleSoftInput(@Nullable View view) {
        KeyboardAction.DefaultImpls.toggleSoftInput(this, view);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.ResourcesAction
    @Nullable
    public String getString(@StringRes int i, @NotNull Object... objArr) {
        return ResourcesAction.DefaultImpls.getString(this, i, objArr);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.HandlerAction
    public void removeCallbacks(@NotNull Runnable runnable) {
        HandlerAction.DefaultImpls.removeCallbacks(this, runnable);
    }

    public void setOnKeyListener(@Nullable OnKeyListener listener) {
        super.setOnKeyListener(new KeyListenerWrapper(listener));
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.ActivityAction
    public void startActivity(@NotNull Class<? extends Activity> cls) {
        ActivityAction.DefaultImpls.startActivity(this, cls);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDialog(@NotNull Context context, @StyleRes int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.listeners = new ListenersWrapper<>(this);
        this.lifecycleRegistry = new LifecycleRegistry(this);
    }
}
