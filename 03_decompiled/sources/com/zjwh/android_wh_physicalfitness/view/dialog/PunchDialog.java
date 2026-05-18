package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bumptech.glide.Glide;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.gtups.sdk.core.ErrorCode;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.huawei.openalliance.ad.constant.br;
import com.umeng.analytics.pro.f;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.aop.PermissionCallback;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.databinding.DialogPunchBinding;
import com.zjwh.android_wh_physicalfitness.entity.PermissionsEntity;
import com.zjwh.android_wh_physicalfitness.entity.eventbus.RecordOperateEvt;
import com.zjwh.android_wh_physicalfitness.entity.sport.ExercisePunchBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.ExerciseRecordBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.othe.PermissionManager;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.DeepKnowUtils;
import com.zjwh.android_wh_physicalfitness.utils.FileUtil;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.map.MapControlManager;
import com.zjwh.android_wh_physicalfitness.utils.pic.PictureUtils;
import com.zjwh.android_wh_physicalfitness.view.TextViewDrawable;
import com.zjwh.android_wh_physicalfitness.view.dialog.PunchDialog;
import com.zjwh.map.gaode.GaoDeIndoorLocationControl;
import com.zjwh.sw.map.interfaces.IIndoorLocationControl;
import com.zjwh.sw.map.interfaces.listener.IOnceLocationCallback;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import top.zibin.luban.Luban;
import top.zibin.luban.OnCompressListener;

@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 Q2\u00020\u0001:\u0001QB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\bH\u0002J\b\u0010,\u001a\u00020*H\u0002J\u0012\u0010-\u001a\u00020*2\b\u0010.\u001a\u0004\u0018\u00010/H\u0002J\"\u00100\u001a\u00020*2\u0006\u00101\u001a\u00020\b2\u0006\u00102\u001a\u00020\b2\b\u00103\u001a\u0004\u0018\u000104H\u0016J\u0012\u00105\u001a\u00020*2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J$\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\b\u0010<\u001a\u00020*H\u0016J\u0010\u0010=\u001a\u00020*2\u0006\u0010>\u001a\u00020/H\u0016J\b\u0010?\u001a\u00020*H\u0016J\u001a\u0010@\u001a\u00020*2\u0006\u0010A\u001a\u0002072\b\u0010.\u001a\u0004\u0018\u00010/H\u0016JN\u0010B\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010E0D0C2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020\b2\b\u0010I\u001a\u0004\u0018\u00010\n2\u0006\u0010J\u001a\u00020\u00152\u0006\u0010K\u001a\u00020\u00152\u000e\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010E0MJ\b\u0010N\u001a\u00020*H\u0002J\b\u0010O\u001a\u00020*H\u0002J\b\u0010P\u001a\u00020*H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0012\u0010\u000eR\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0010\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010 \u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0010\u001a\u0004\b!\u0010\u001eR\u001b\u0010#\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0010\u001a\u0004\b$\u0010\u001eR\u001b\u0010&\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u0010\u001a\u0004\b'\u0010\u001e¨\u0006R"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/PunchDialog;", "Landroidx/fragment/app/DialogFragment;", "()V", "binding", "Lcom/zjwh/android_wh_physicalfitness/databinding/DialogPunchBinding;", "mBean", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/ExerciseRecordBean;", "mFromType", "", "mImgPath", "", "mIvClose", "Landroid/widget/ImageView;", "getMIvClose", "()Landroid/widget/ImageView;", "mIvClose$delegate", "Lkotlin/Lazy;", "mIvPunchImg", "getMIvPunchImg", "mIvPunchImg$delegate", "mLat", "", "mLng", "mLocation", "mLocationControl", "Lcom/zjwh/sw/map/interfaces/IIndoorLocationControl;", "mRetryCount", "mTvLoading", "Landroid/widget/TextView;", "getMTvLoading", "()Landroid/widget/TextView;", "mTvLoading$delegate", "mTvPunch", "getMTvPunch", "mTvPunch$delegate", "mTvRetry", "getMTvRetry", "mTvRetry$delegate", "mTvSetting", "getMTvSetting", "mTvSetting$delegate", "closeDialog", "", "operateType", "dismissDialog", "initExtra", "savedInstanceState", "Landroid/os/Bundle;", "onActivityResult", "requestCode", ErrorCode.RESULT_CODE, "data", "Landroid/content/Intent;", "onCreate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "onDestroy", "onSaveInstanceState", "outState", "onStart", "onViewCreated", "view", "punch", "Lkotlinx/coroutines/flow/Flow;", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult;", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/ExercisePunchBean;", "indoorId", "", "fid", "location", f.C, f.D, br.f.s, "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "setButtonState", "startLoading", "stopLoading", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class PunchDialog extends DialogFragment {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String EXTRA_FROM_TYPE = "extra_from_type";

    @NotNull
    public static final String EXTRA_PUNCH_BEAN = "extra_punch_bean";
    public static final int FROM_TYPE_CAMPUS = 4;
    public static final int FROM_TYPE_HOME = 1;
    public static final int FROM_TYPE_RECORD = 2;
    public static final int FROM_TYPE_RUN = 3;

    @NotNull
    private static final String TAG;
    private DialogPunchBinding binding;

    @Nullable
    private ExerciseRecordBean mBean;
    private int mFromType;
    private double mLat;
    private double mLng;

    @Nullable
    private String mLocation;

    @Nullable
    private IIndoorLocationControl mLocationControl;
    private int mRetryCount;

    /* renamed from: mTvPunch$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mTvPunch = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.PunchDialog$mTvPunch$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            DialogPunchBinding dialogPunchBinding;
            dialogPunchBinding = PunchDialog.this.binding;
            if (dialogPunchBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogPunchBinding = null;
            }
            TextView tvPunch = dialogPunchBinding.tvPunch;
            Intrinsics.checkNotNullExpressionValue(tvPunch, "tvPunch");
            return tvPunch;
        }
    });

    /* renamed from: mTvLoading$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mTvLoading = LazyKt.lazy(new Function0<TextViewDrawable>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.PunchDialog$mTvLoading$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextViewDrawable invoke() {
            DialogPunchBinding dialogPunchBinding;
            dialogPunchBinding = PunchDialog.this.binding;
            if (dialogPunchBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogPunchBinding = null;
            }
            return dialogPunchBinding.tvLocationLabel;
        }
    });

    /* renamed from: mIvClose$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mIvClose = LazyKt.lazy(new Function0<ImageView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.PunchDialog$mIvClose$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ImageView invoke() {
            DialogPunchBinding dialogPunchBinding;
            dialogPunchBinding = PunchDialog.this.binding;
            if (dialogPunchBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogPunchBinding = null;
            }
            ImageView ivClose = dialogPunchBinding.ivClose;
            Intrinsics.checkNotNullExpressionValue(ivClose, "ivClose");
            return ivClose;
        }
    });

    /* renamed from: mIvPunchImg$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mIvPunchImg = LazyKt.lazy(new Function0<ImageView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.PunchDialog$mIvPunchImg$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ImageView invoke() {
            DialogPunchBinding dialogPunchBinding;
            dialogPunchBinding = PunchDialog.this.binding;
            if (dialogPunchBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogPunchBinding = null;
            }
            ImageView layoutUploadImg = dialogPunchBinding.layoutUploadImg;
            Intrinsics.checkNotNullExpressionValue(layoutUploadImg, "layoutUploadImg");
            return layoutUploadImg;
        }
    });

    /* renamed from: mTvRetry$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mTvRetry = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.PunchDialog$mTvRetry$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            DialogPunchBinding dialogPunchBinding;
            dialogPunchBinding = PunchDialog.this.binding;
            if (dialogPunchBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogPunchBinding = null;
            }
            TextView tvRetry = dialogPunchBinding.tvRetry;
            Intrinsics.checkNotNullExpressionValue(tvRetry, "tvRetry");
            return tvRetry;
        }
    });

    /* renamed from: mTvSetting$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mTvSetting = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.PunchDialog$mTvSetting$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            DialogPunchBinding dialogPunchBinding;
            dialogPunchBinding = PunchDialog.this.binding;
            if (dialogPunchBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogPunchBinding = null;
            }
            TextView tvSetting = dialogPunchBinding.tvSetting;
            Intrinsics.checkNotNullExpressionValue(tvSetting, "tvSetting");
            return tvSetting;
        }
    });

    @Nullable
    private String mImgPath = "";

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/PunchDialog$Companion;", "", "()V", "EXTRA_FROM_TYPE", "", "EXTRA_PUNCH_BEAN", "FROM_TYPE_CAMPUS", "", "FROM_TYPE_HOME", "FROM_TYPE_RECORD", "FROM_TYPE_RUN", "TAG", "getTAG", "()Ljava/lang/String;", "newInstance", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/PunchDialog;", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/ExerciseRecordBean;", "fromType", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getTAG() {
            return PunchDialog.TAG;
        }

        @NotNull
        public final PunchDialog newInstance(@Nullable ExerciseRecordBean bean, int fromType) {
            PunchDialog punchDialog = new PunchDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelable(PunchDialog.EXTRA_PUNCH_BEAN, bean);
            bundle.putInt(PunchDialog.EXTRA_FROM_TYPE, fromType);
            punchDialog.setArguments(bundle);
            return punchDialog;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = PunchDialog.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        TAG = simpleName;
    }

    private final void closeDialog(int operateType) {
        ExerciseRecordBean exerciseRecordBean = this.mBean;
        Intrinsics.checkNotNull(exerciseRecordBean);
        if (exerciseRecordBean.isAfterUpload()) {
            ExerciseRecordBean exerciseRecordBean2 = this.mBean;
            Intrinsics.checkNotNull(exerciseRecordBean2);
            exerciseRecordBean2.setState(1);
            EventBus eventBus = EventBus.getDefault();
            ExerciseRecordBean exerciseRecordBean3 = this.mBean;
            Intrinsics.checkNotNull(exerciseRecordBean3);
            eventBus.post(new RecordOperateEvt(exerciseRecordBean3, exerciseRecordBean3.isAfterUpload(), this.mFromType, operateType));
        } else {
            EventBus eventBus2 = EventBus.getDefault();
            ExerciseRecordBean exerciseRecordBean4 = this.mBean;
            Intrinsics.checkNotNull(exerciseRecordBean4);
            eventBus2.post(new RecordOperateEvt(null, exerciseRecordBean4.isAfterUpload(), this.mFromType, operateType));
        }
        dismissDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismissDialog() {
        if (isResumed()) {
            dismiss();
        } else {
            dismissAllowingStateLoss();
        }
    }

    private final ImageView getMIvClose() {
        return (ImageView) this.mIvClose.getValue();
    }

    private final ImageView getMIvPunchImg() {
        return (ImageView) this.mIvPunchImg.getValue();
    }

    private final TextView getMTvLoading() {
        Object value = this.mTvLoading.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final TextView getMTvPunch() {
        return (TextView) this.mTvPunch.getValue();
    }

    private final TextView getMTvRetry() {
        return (TextView) this.mTvRetry.getValue();
    }

    private final TextView getMTvSetting() {
        return (TextView) this.mTvSetting.getValue();
    }

    private final void initExtra(Bundle savedInstanceState) {
        if (savedInstanceState == null) {
            savedInstanceState = getArguments();
        }
        if (savedInstanceState != null) {
            this.mBean = (ExerciseRecordBean) savedInstanceState.getParcelable(EXTRA_PUNCH_BEAN);
            this.mFromType = savedInstanceState.getInt(EXTRA_FROM_TYPE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(final PunchDialog this$0, final double d, final double d2, final String str, final int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: xk0
            @Override // java.lang.Runnable
            public final void run() {
                PunchDialog.onViewCreated$lambda$1$lambda$0(d, d2, str, this$0, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1$lambda$0(double d, double d2, String str, PunchDialog this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (d > 0.0d && d2 > 0.0d && !TextUtils.isEmpty(str)) {
            this$0.mLat = d;
            this$0.mLng = d2;
            this$0.mLocation = str;
            this$0.getMTvLoading().setText(this$0.mLocation);
            this$0.setButtonState();
            this$0.getMTvRetry().setVisibility(0);
            this$0.getMTvRetry().setText("刷新");
            this$0.getMTvSetting().setVisibility(8);
            return;
        }
        boolean isLocationEnabled = Utils.isLocationEnabled(this$0.getContext());
        this$0.getMTvRetry().setVisibility(isLocationEnabled ? 0 : 8);
        this$0.getMTvSetting().setVisibility(isLocationEnabled ? 8 : 0);
        String str2 = isLocationEnabled ? "" : "，请开启定位功能";
        this$0.getMTvLoading().setText("获取定位失败(" + i + ")" + str2);
        if (this$0.mRetryCount >= 3) {
            this$0.closeDialog(3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(final PunchDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DialogPunchBinding dialogPunchBinding = this$0.binding;
        DialogPunchBinding dialogPunchBinding2 = null;
        if (dialogPunchBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogPunchBinding = null;
        }
        dialogPunchBinding.tvPunch.setEnabled(false);
        DialogPunchBinding dialogPunchBinding3 = this$0.binding;
        if (dialogPunchBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogPunchBinding2 = dialogPunchBinding3;
        }
        dialogPunchBinding2.tvPunch.setText("上传中...");
        String str = MyKey.TAKE_PICTURE_SAVE_PATH;
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        Luban.with(this$0.requireContext()).load(this$0.mImgPath).setTargetDir(str).setCompressListener(new OnCompressListener() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.PunchDialog$onViewCreated$2$1
            @Override // top.zibin.luban.OnCompressListener
            public void onError(@NotNull Throwable e) {
                DialogPunchBinding dialogPunchBinding4;
                DialogPunchBinding dialogPunchBinding5;
                Intrinsics.checkNotNullParameter(e, "e");
                e.printStackTrace();
                ToastUtil.show(R.string.msg_set_pic_error);
                dialogPunchBinding4 = PunchDialog.this.binding;
                DialogPunchBinding dialogPunchBinding6 = null;
                if (dialogPunchBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    dialogPunchBinding4 = null;
                }
                dialogPunchBinding4.tvPunch.setEnabled(true);
                dialogPunchBinding5 = PunchDialog.this.binding;
                if (dialogPunchBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    dialogPunchBinding6 = dialogPunchBinding5;
                }
                dialogPunchBinding6.tvPunch.setText("重试");
            }

            @Override // top.zibin.luban.OnCompressListener
            public void onStart() {
            }

            @Override // top.zibin.luban.OnCompressListener
            public void onSuccess(@Nullable File file2) {
                if (file2 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(file2);
                    LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(PunchDialog.this);
                    final PunchDialog punchDialog = PunchDialog.this;
                    FileUtil.uploadFile(lifecycleScope, arrayList, 14, 1, new HttpCallback<List<? extends Integer>>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.PunchDialog$onViewCreated$2$1$onSuccess$1
                        @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                        public void onError(int code, @Nullable String message, @Nullable String data) {
                            DialogPunchBinding dialogPunchBinding4;
                            DialogPunchBinding dialogPunchBinding5;
                            ToastUtil toastUtil = ToastUtil.INSTANCE;
                            if (message == null) {
                                message = "";
                            }
                            toastUtil.show(message);
                            dialogPunchBinding4 = PunchDialog.this.binding;
                            DialogPunchBinding dialogPunchBinding6 = null;
                            if (dialogPunchBinding4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                dialogPunchBinding4 = null;
                            }
                            dialogPunchBinding4.tvPunch.setEnabled(true);
                            dialogPunchBinding5 = PunchDialog.this.binding;
                            if (dialogPunchBinding5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                dialogPunchBinding6 = dialogPunchBinding5;
                            }
                            dialogPunchBinding6.tvPunch.setText("重试");
                        }

                        @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                        public void onFinished() {
                            HttpCallback.DefaultImpls.onFinished(this);
                        }

                        @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                        public /* bridge */ /* synthetic */ void onSuccess(List<? extends Integer> list) {
                            onSuccess2((List<Integer>) list);
                        }

                        /* renamed from: onSuccess, reason: avoid collision after fix types in other method */
                        public void onSuccess2(@Nullable List<Integer> result) {
                            ExerciseRecordBean exerciseRecordBean;
                            String str2;
                            double d;
                            double d2;
                            List<Integer> list = result;
                            if (list == null || list.isEmpty()) {
                                return;
                            }
                            PunchDialog punchDialog2 = PunchDialog.this;
                            exerciseRecordBean = punchDialog2.mBean;
                            Intrinsics.checkNotNull(exerciseRecordBean);
                            long indoorId = exerciseRecordBean.getIndoorId();
                            int intValue = result.get(0).intValue();
                            str2 = PunchDialog.this.mLocation;
                            d = PunchDialog.this.mLat;
                            d2 = PunchDialog.this.mLng;
                            final PunchDialog punchDialog3 = PunchDialog.this;
                            FlowKt.launchIn(punchDialog2.punch(indoorId, intValue, str2, d, d2, new HttpCallback<ExercisePunchBean>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.PunchDialog$onViewCreated$2$1$onSuccess$1$onSuccess$1
                                @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                                public void onError(int code, @Nullable String message, @Nullable String data) {
                                }

                                @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                                public void onFinished() {
                                    HttpCallback.DefaultImpls.onFinished(this);
                                }

                                @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                                public void onSuccess(@Nullable ExercisePunchBean result2) {
                                    ExerciseRecordBean exerciseRecordBean2;
                                    ExerciseRecordBean exerciseRecordBean3;
                                    String str3;
                                    ExerciseRecordBean exerciseRecordBean4;
                                    ExerciseRecordBean exerciseRecordBean5;
                                    ExerciseRecordBean exerciseRecordBean6;
                                    int i;
                                    ExerciseRecordBean exerciseRecordBean7;
                                    if (result2 != null) {
                                        PunchDialog punchDialog4 = PunchDialog.this;
                                        exerciseRecordBean2 = punchDialog4.mBean;
                                        Intrinsics.checkNotNull(exerciseRecordBean2);
                                        exerciseRecordBean2.setState(result2.getState());
                                        exerciseRecordBean3 = punchDialog4.mBean;
                                        Intrinsics.checkNotNull(exerciseRecordBean3);
                                        str3 = punchDialog4.mLocation;
                                        exerciseRecordBean3.setLocation(str3);
                                        exerciseRecordBean4 = punchDialog4.mBean;
                                        Intrinsics.checkNotNull(exerciseRecordBean4);
                                        exerciseRecordBean4.setImageUrl(result2.getImageUrl());
                                        exerciseRecordBean5 = punchDialog4.mBean;
                                        Intrinsics.checkNotNull(exerciseRecordBean5);
                                        exerciseRecordBean5.setPunchedTime(result2.getPunchedTime());
                                        punchDialog4.dismissDialog();
                                        EventBus eventBus = EventBus.getDefault();
                                        exerciseRecordBean6 = punchDialog4.mBean;
                                        i = punchDialog4.mFromType;
                                        eventBus.post(new RecordOperateEvt(exerciseRecordBean6, true, i, 1, result2.getPrizeList()));
                                        DeepKnowUtils deepKnowUtils = DeepKnowUtils.INSTANCE;
                                        int uId = UserManager.getInstance().getUId();
                                        exerciseRecordBean7 = punchDialog4.mBean;
                                        Intrinsics.checkNotNull(exerciseRecordBean7);
                                        deepKnowUtils.emitSenseData(11, uId, exerciseRecordBean7.getIndoorId());
                                    }
                                }
                            }), LifecycleOwnerKt.getLifecycleScope(PunchDialog.this));
                        }
                    });
                }
            }
        }).launch();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3(final PunchDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PermissionsEntity(0, "摄像头", "用于拍摄照片，并将照片用于上传运动凭证", "📷", false));
        arrayList.add(new PermissionsEntity(0, "存储权限", "用于选择相册照片", "💾", false));
        PermissionManager permissionManager = PermissionManager.INSTANCE;
        Context requireContext = this$0.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        permissionManager.showPermissions(requireContext, (List<String>) CollectionsKt.arrayListOf(Permission.CAMERA, "android.permission.WRITE_EXTERNAL_STORAGE"), (List<PermissionsEntity>) arrayList, true, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.PunchDialog$onViewCreated$3$1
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
                XXPermissions permission = XXPermissions.with(PunchDialog.this.requireContext()).permission(Permission.CAMERA, "android.permission.WRITE_EXTERNAL_STORAGE");
                final PunchDialog punchDialog = PunchDialog.this;
                permission.request(new PermissionCallback() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.PunchDialog$onViewCreated$3$1.1
                    @Override // com.hjq.permissions.OnPermissionCallback
                    public void onGranted(@NotNull List<String> permissions, boolean all) {
                        Intrinsics.checkNotNullParameter(permissions, "permissions");
                        if (all) {
                            PunchDialog punchDialog2 = PunchDialog.this;
                            PictureUtils.showCameraAction(punchDialog2, punchDialog2.requireContext());
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$4(PunchDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.closeDialog(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$5(PunchDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.mRetryCount++;
        IIndoorLocationControl iIndoorLocationControl = this$0.mLocationControl;
        if (iIndoorLocationControl != null) {
            Intrinsics.checkNotNull(iIndoorLocationControl);
            iIndoorLocationControl.startLocation();
        }
        this$0.startLoading();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$6(PunchDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.closeDialog(2);
        try {
            Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
            if (this$0.requireActivity().getPackageManager().resolveActivity(intent, 65536) != null) {
                this$0.startActivity(intent);
            } else {
                ToastUtil.INSTANCE.show("启动错误，请手动开启gps");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void setButtonState() {
        boolean z = TextUtils.isEmpty(this.mImgPath) || this.mLat == 0.0d || this.mLng == 0.0d || TextUtils.isEmpty(this.mLocation);
        getMTvPunch().setBackgroundResource(z ? R.drawable.shape_disable_radius_medium : R.drawable.shape_primary_radius_medium);
        getMTvPunch().setTextColor(z ? ContextCompat.getColor(requireContext(), R.color.color_text_gray) : ContextCompat.getColor(requireContext(), R.color.color_card_1));
        getMTvPunch().setEnabled(!z);
    }

    private final void startLoading() {
        getMTvLoading().setVisibility(0);
    }

    private final void stopLoading() {
        getMTvLoading().setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 && requestCode == 1) {
            String string = PreferenceManager.getDefaultSharedPreferences(getContext()).getString(PictureUtils.KEY_LAST_CAMERA_PHOTO, null);
            this.mImgPath = string;
            if (!TextUtils.isEmpty(string)) {
                Glide.with(requireContext()).load(this.mImgPath).into(getMIvPunchImg());
            }
            setButtonState();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initExtra(savedInstanceState);
        setStyle(2, R.style.BaseDialog);
        setCancelable(false);
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DialogPunchBinding bind = DialogPunchBinding.bind(inflater.inflate(R.layout.dialog_punch, container, false));
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        if (bind == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bind = null;
        }
        FrameLayout root = bind.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        IIndoorLocationControl iIndoorLocationControl = this.mLocationControl;
        if (iIndoorLocationControl != null) {
            iIndoorLocationControl.onDestroy();
        }
        this.mLocationControl = null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putParcelable(EXTRA_PUNCH_BEAN, this.mBean);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -2;
        attributes.gravity = 80;
        window.setAttributes(attributes);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        GaoDeIndoorLocationControl indoorLocationControl = MapControlManager.INSTANCE.getIndoorLocationControl(new IOnceLocationCallback() { // from class: rk0
            @Override // com.zjwh.sw.map.interfaces.listener.IOnceLocationCallback
            public final void onLocationChanged(double d, double d2, String str, int i) {
                PunchDialog.onViewCreated$lambda$1(PunchDialog.this, d, d2, str, i);
            }
        });
        this.mLocationControl = indoorLocationControl;
        if (indoorLocationControl != null) {
            indoorLocationControl.initLocation(requireActivity());
        }
        setButtonState();
        DialogPunchBinding dialogPunchBinding = this.binding;
        DialogPunchBinding dialogPunchBinding2 = null;
        if (dialogPunchBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogPunchBinding = null;
        }
        TextViewDrawable textViewDrawable = dialogPunchBinding.tvStartTime;
        DateUtil dateUtil = DateUtil.INSTANCE;
        ExerciseRecordBean exerciseRecordBean = this.mBean;
        Intrinsics.checkNotNull(exerciseRecordBean);
        textViewDrawable.setText("锻炼开始时间：" + dateUtil.dateFormat(DateUtil.FORMAT_TYPE_YMDHM, exerciseRecordBean.getStartTime()));
        DialogPunchBinding dialogPunchBinding3 = this.binding;
        if (dialogPunchBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogPunchBinding3 = null;
        }
        TextView textView = dialogPunchBinding3.tvStep;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Locale locale = Locale.getDefault();
        ExerciseRecordBean exerciseRecordBean2 = this.mBean;
        Intrinsics.checkNotNull(exerciseRecordBean2);
        String format = String.format(locale, "步数：%d", Arrays.copyOf(new Object[]{Integer.valueOf(exerciseRecordBean2.getTotalStep())}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        textView.setText(format);
        DialogPunchBinding dialogPunchBinding4 = this.binding;
        if (dialogPunchBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogPunchBinding4 = null;
        }
        TextView textView2 = dialogPunchBinding4.tvTime;
        Intrinsics.checkNotNull(this.mBean);
        String format2 = String.format("时长：%s", Arrays.copyOf(new Object[]{Utils.formatTime(r1.getTotalTime())}, 1));
        Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
        textView2.setText(format2);
        DialogPunchBinding dialogPunchBinding5 = this.binding;
        if (dialogPunchBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogPunchBinding2 = dialogPunchBinding5;
        }
        dialogPunchBinding2.tvPunch.setOnClickListener(new View.OnClickListener() { // from class: sk0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PunchDialog.onViewCreated$lambda$2(PunchDialog.this, view2);
            }
        });
        getMIvPunchImg().setOnClickListener(new View.OnClickListener() { // from class: tk0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PunchDialog.onViewCreated$lambda$3(PunchDialog.this, view2);
            }
        });
        getMIvClose().setOnClickListener(new View.OnClickListener() { // from class: uk0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PunchDialog.onViewCreated$lambda$4(PunchDialog.this, view2);
            }
        });
        getMTvRetry().setOnClickListener(new View.OnClickListener() { // from class: vk0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PunchDialog.onViewCreated$lambda$5(PunchDialog.this, view2);
            }
        });
        getMTvSetting().setOnClickListener(new View.OnClickListener() { // from class: wk0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PunchDialog.onViewCreated$lambda$6(PunchDialog.this, view2);
            }
        });
        startLoading();
    }

    @NotNull
    public final Flow<HttpResult<ExercisePunchBean>> punch(long indoorId, int fid, @Nullable String location, double lat, double lng, @NotNull HttpCallback<ExercisePunchBean> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("indoorId", indoorId);
            jSONObject.put("fid", fid);
            jSONObject.put("latitude", lat);
            jSONObject.put("longitude", lng);
            jSONObject.put("location", location);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        return commonApiManager.getIndoorCheckRecord(jSONObject2, listener);
    }
}
