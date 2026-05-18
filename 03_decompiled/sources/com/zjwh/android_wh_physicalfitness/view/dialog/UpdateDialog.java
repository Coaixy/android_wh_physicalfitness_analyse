package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.app.Activity;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import com.alipay.sdk.widget.d;
import com.byazt.wmm.AdBaseConstants;
import com.flyjingfish.android_aop_annotation.AndroidAopJoinPoint;
import com.flyjingfish.android_aop_annotation.Conversions;
import com.flyjingfish.android_aop_annotation.aop_anno.AopKeep;
import com.flyjingfish.android_aop_annotation.utils.InvokeMethod;
import com.hjq.permissions.Permission;
import com.huawei.hms.ads.dynamicloader.b;
import com.huawei.hms.push.AttributionReporter;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.constant.br;
import com.opos.acs.st.utils.ErrorContants;
import com.tencent.open.SocialConstants;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.aop.Permissions;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.entity.AppVersion;
import com.zjwh.android_wh_physicalfitness.ext.AppMarket;
import com.zjwh.android_wh_physicalfitness.httpmanager.utils.okDownLoadFile.OkDownUtil;
import com.zjwh.android_wh_physicalfitness.httpmanager.utils.okDownLoadFile.OkDownUtilListener;
import com.zjwh.android_wh_physicalfitness.utils.ActivityStack;
import com.zjwh.android_wh_physicalfitness.utils.CacheFileUtils;
import com.zjwh.android_wh_physicalfitness.utils.NotificationUtil;
import com.zjwh.android_wh_physicalfitness.utils.SdkVersionUtil;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.view.dialog.UpdateDialog;
import java.io.File;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/UpdateDialog;", "", "()V", "Builder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class UpdateDialog {

    @Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\u0018\u00106\u001a\u00020\u00072\u0006\u00107\u001a\u0002082\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u00109\u001a\u00020\u00072\u0006\u00107\u001a\u000208H\u0007J\u0010\u0010:\u001a\u00020\u00002\u0006\u00107\u001a\u000208H\u0007J\u0018\u0010;\u001a\u00020\u00072\u0006\u00107\u001a\u0002082\u0006\u0010<\u001a\u00020\u0006H\u0007J\u001a\u0010=\u001a\u00020\u00072\u0006\u0010>\u001a\u00020?2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0002J\u000e\u0010@\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\u0015J\u0010\u0010B\u001a\u00020\u00002\b\u0010C\u001a\u0004\u0018\u00010\u0006J\u000e\u0010D\u001a\u00020\u00002\u0006\u0010E\u001a\u00020FJ\u0010\u0010D\u001a\u00020\u00002\b\u0010G\u001a\u0004\u0018\u00010\u0006J\u0018\u0010H\u001a\u00020\u00002\u0006\u0010E\u001a\u00020F2\b\u0010I\u001a\u0004\u0018\u00010JJ \u0010H\u001a\u00020\u00002\u0006\u0010E\u001a\u00020F2\u0006\u0010K\u001a\u00020F2\b\u0010I\u001a\u0004\u0018\u00010JJ \u0010H\u001a\u00020\u00002\b\u0010E\u001a\u0004\u0018\u00010\u00062\u0006\u0010K\u001a\u00020F2\u0006\u0010I\u001a\u00020JJ\u000e\u0010L\u001a\u00020\u00072\u0006\u0010M\u001a\u00020FJ\u0016\u0010N\u001a\u00020\u00002\u0006\u0010E\u001a\u00020F2\u0006\u0010I\u001a\u00020JJ\u0018\u0010N\u001a\u00020\u00002\b\u0010O\u001a\u0004\u0018\u00010\u00062\u0006\u0010I\u001a\u00020JJ\u000e\u0010P\u001a\u00020\u00002\u0006\u0010E\u001a\u00020FJ\u0010\u0010P\u001a\u00020\u00002\b\u0010<\u001a\u0004\u0018\u00010\u0006J\u0012\u0010Q\u001a\u00020\u00072\b\u0010R\u001a\u0004\u0018\u00010\u0003H\u0002J\"\u0010S\u001a\u00020\u00072\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010T\u001a\u00020U2\u0006\u0010<\u001a\u00020\u0006H\u0002J$\u0010V\u001a\u00020\u00002\u0006\u00107\u001a\u0002082\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\u001d\u0010\t\u001a\u0004\u0018\u00010\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u000f\u001a\u0004\u0018\u00010\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0010\u0010\fR\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0004\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u000e\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u001d\u001a\u0004\u0018\u00010\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u000e\u001a\u0004\b\u001f\u0010 R\u001d\u0010\"\u001a\u0004\u0018\u00010#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u000e\u001a\u0004\b$\u0010%R\u001d\u0010'\u001a\u0004\u0018\u00010#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u000e\u001a\u0004\b(\u0010%R\u001d\u0010*\u001a\u0004\u0018\u00010#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u000e\u001a\u0004\b+\u0010%R\u001d\u0010-\u001a\u0004\u0018\u00010#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\u000e\u001a\u0004\b.\u0010%R\u001d\u00100\u001a\u0004\u0018\u00010#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010\u000e\u001a\u0004\b1\u0010%R\u001d\u00103\u001a\u0004\u0018\u00010#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010\u000e\u001a\u0004\b4\u0010%¨\u0006W"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/UpdateDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "context", "Landroid/content/Context;", "onSuccessListener", "Lkotlin/Function1;", "", "", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "lLayout_bg", "Landroid/widget/LinearLayout;", "getLLayout_bg", "()Landroid/widget/LinearLayout;", "lLayout_bg$delegate", "Lkotlin/Lazy;", "linBtn", "getLinBtn", "linBtn$delegate", "mBuilder", "Landroidx/core/app/NotificationCompat$Builder;", "mIsForced", "", "nm", "Landroid/app/NotificationManager;", "pbPercent", "Landroid/widget/ProgressBar;", "getPbPercent", "()Landroid/widget/ProgressBar;", "pbPercent$delegate", "relLoad", "Landroid/widget/RelativeLayout;", "getRelLoad", "()Landroid/widget/RelativeLayout;", "relLoad$delegate", "tvAppSize", "Landroid/widget/TextView;", "getTvAppSize", "()Landroid/widget/TextView;", "tvAppSize$delegate", "tvMsg", "getTvMsg", "tvMsg$delegate", "tvNeg", "getTvNeg", "tvNeg$delegate", "tvPercent", "getTvPercent", "tvPercent$delegate", "tvPos", "getTvPos", "tvPos$delegate", "tvTitle", "getTvTitle", "tvTitle$delegate", "downLoadApk", AttributionReporter.APP_VERSION, "Lcom/zjwh/android_wh_physicalfitness/entity/AppVersion;", "downloadApk", "downloadApkDirect", "downloadApkForced", "title", "inStallApk", "apkFile", "Ljava/io/File;", "setForced", "isForced", "setLoad", "appSize", "setMsg", "resId", "", "msg", "setNegative", br.f.s, "Landroid/view/View$OnClickListener;", "textColor", "setPercent", "percent", "setPositive", "content", d.f, "showNotification", SocialConstants.PARAM_ACT, "showProgressDialog", "appsize", "", "showUpdateDialog", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder extends BaseDialog.Builder<Builder> {
        private volatile AndroidAopJoinPoint downloadApk$$2c7493fc384775de400322fc1483a6cd$$AndroidAOPField;
        private volatile AndroidAopJoinPoint downloadApkDirect$$62e26fd0e35c73c1a4d2ed895389a626$$AndroidAOPField;
        private volatile AndroidAopJoinPoint downloadApkForced$$94fce45153d1cd4d689ac32c14afee2c$$AndroidAOPField;

        /* renamed from: lLayout_bg$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy lLayout_bg;

        /* renamed from: linBtn$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy linBtn;

        @Nullable
        private final NotificationCompat.Builder mBuilder;
        private boolean mIsForced;

        @Nullable
        private final NotificationManager nm;

        @Nullable
        private final Function1<String, Unit> onSuccessListener;

        /* renamed from: pbPercent$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy pbPercent;

        /* renamed from: relLoad$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy relLoad;

        /* renamed from: tvAppSize$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy tvAppSize;

        /* renamed from: tvMsg$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy tvMsg;

        /* renamed from: tvNeg$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy tvNeg;

        /* renamed from: tvPercent$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy tvPercent;

        /* renamed from: tvPos$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy tvPos;

        /* renamed from: tvTitle$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy tvTitle;

        public class Invoke1f0f1cd0cb8757a39419421aa930ede4 implements InvokeMethod {
            @Override // com.flyjingfish.android_aop_annotation.utils.InvokeMethod
            public Object invoke(Object obj, Object[] objArr) {
                return ((Builder) obj).downloadApkDirect$$62e26fd0e35c73c1a4d2ed895389a626$$AndroidAOP((AppVersion) objArr[0]);
            }
        }

        public class Invoke271fdc07e2596b82422f0057aedd25f0 implements InvokeMethod {
            @Override // com.flyjingfish.android_aop_annotation.utils.InvokeMethod
            public Object invoke(Object obj, Object[] objArr) {
                ((Builder) obj).downloadApkForced$$94fce45153d1cd4d689ac32c14afee2c$$AndroidAOP((AppVersion) objArr[0], Conversions.stringValue(objArr[1]));
                return null;
            }
        }

        public class Invokedc05ebb40547354127b75277b9be8cdb implements InvokeMethod {
            @Override // com.flyjingfish.android_aop_annotation.utils.InvokeMethod
            public Object invoke(Object obj, Object[] objArr) {
                ((Builder) obj).downloadApk$$2c7493fc384775de400322fc1483a6cd$$AndroidAOP((AppVersion) objArr[0]);
                return null;
            }
        }

        public /* synthetic */ Builder(Context context, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, (i & 2) != 0 ? null : function1);
        }

        private final void downLoadApk(AppVersion appVersion, final Context context) {
            if (TextUtils.isEmpty(appVersion.getDownloadUrl())) {
                return;
            }
            String apkRootPath = CacheFileUtils.getApkRootPath();
            if (TextUtils.isEmpty(apkRootPath)) {
                return;
            }
            final String str = apkRootPath + "/" + appVersion.getAppVersion() + b.b;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            new OkDownUtil((Activity) context, new OkDownUtilListener() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.UpdateDialog$Builder$downLoadApk$1
                @Override // com.zjwh.android_wh_physicalfitness.httpmanager.utils.okDownLoadFile.OkDownUtilListener
                public void downComplete() {
                    UpdateDialog.Builder.this.inStallApk(new File(str), context);
                }

                @Override // com.zjwh.android_wh_physicalfitness.httpmanager.utils.okDownLoadFile.OkDownUtilListener
                public void fail() {
                }

                @Override // com.zjwh.android_wh_physicalfitness.httpmanager.utils.okDownLoadFile.OkDownUtilListener
                public void fileSizeListener(int size) {
                }

                @Override // com.zjwh.android_wh_physicalfitness.httpmanager.utils.okDownLoadFile.OkDownUtilListener
                public void progress(int progress) {
                    NotificationCompat.Builder builder;
                    NotificationManager notificationManager;
                    NotificationCompat.Builder builder2;
                    NotificationCompat.Builder builder3;
                    NotificationManager notificationManager2;
                    NotificationCompat.Builder builder4;
                    builder = UpdateDialog.Builder.this.mBuilder;
                    if (builder != null) {
                        notificationManager = UpdateDialog.Builder.this.nm;
                        if (notificationManager != null) {
                            builder2 = UpdateDialog.Builder.this.mBuilder;
                            builder2.setProgress(100, progress, false);
                            builder3 = UpdateDialog.Builder.this.mBuilder;
                            builder3.setContentText("已下载" + progress + "%");
                            notificationManager2 = UpdateDialog.Builder.this.nm;
                            builder4 = UpdateDialog.Builder.this.mBuilder;
                            notificationManager2.notify(102, builder4.build());
                        }
                    }
                    UpdateDialog.Builder.this.setPercent(progress);
                }
            }).downLoadFile(Utils.formatUrl(appVersion.getDownloadUrl()), new File(str));
        }

        private final LinearLayout getLLayout_bg() {
            return (LinearLayout) this.lLayout_bg.getValue();
        }

        private final LinearLayout getLinBtn() {
            return (LinearLayout) this.linBtn.getValue();
        }

        private final ProgressBar getPbPercent() {
            return (ProgressBar) this.pbPercent.getValue();
        }

        private final RelativeLayout getRelLoad() {
            return (RelativeLayout) this.relLoad.getValue();
        }

        private final TextView getTvAppSize() {
            return (TextView) this.tvAppSize.getValue();
        }

        private final TextView getTvMsg() {
            return (TextView) this.tvMsg.getValue();
        }

        private final TextView getTvNeg() {
            return (TextView) this.tvNeg.getValue();
        }

        private final TextView getTvPercent() {
            return (TextView) this.tvPercent.getValue();
        }

        private final TextView getTvPos() {
            return (TextView) this.tvPos.getValue();
        }

        private final TextView getTvTitle() {
            return (TextView) this.tvTitle.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void inStallApk(File apkFile, Context context) {
            if (apkFile.exists() && context != null) {
                Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
                intent.setFlags(268435456);
                if (SdkVersionUtil.greaterOrEqualN()) {
                    Uri uriForFile = FileProvider.getUriForFile(context, context.getApplicationContext().getPackageName() + ".fileprovider", apkFile);
                    intent.addFlags(1);
                    intent.setDataAndType(uriForFile, AdBaseConstants.MIME_APK);
                } else {
                    intent.setDataAndType(Uri.fromFile(apkFile), AdBaseConstants.MIME_APK);
                }
                context.startActivity(intent);
                if (this.mIsForced) {
                    ActivityStack.INSTANCE.appExit(context);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setNegative$lambda$0(View.OnClickListener onClickListener, Builder this$0, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            this$0.dismiss();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setNegative$lambda$1(View.OnClickListener onClickListener, Builder this$0, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            this$0.dismiss();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setNegative$lambda$2(View.OnClickListener listener, View view) {
            Intrinsics.checkNotNullParameter(listener, "$listener");
            listener.onClick(view);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setPositive$lambda$3(View.OnClickListener listener, View view) {
            Intrinsics.checkNotNullParameter(listener, "$listener");
            listener.onClick(view);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setPositive$lambda$4(View.OnClickListener listener, Builder this$0, View view) {
            Intrinsics.checkNotNullParameter(listener, "$listener");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            listener.onClick(view);
            this$0.dismiss();
        }

        private final void showNotification(Context act) {
            if (act == null) {
                return;
            }
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.LAUNCHER");
            intent.setComponent(new ComponentName(act, act.getClass()));
            intent.setFlags(270532608);
            new NotificationUtil(act).sendNotification(102, "运动世界", "正在下载", "下载更新", PendingIntent.getActivity(act, 0, intent, 67108864), "运动世界正在下载");
        }

        private final void showProgressDialog(Context context, double appsize, String title) {
            if (context == null) {
                return;
            }
            RelativeLayout relLoad = getRelLoad();
            if (relLoad != null) {
                relLoad.setVisibility(0);
            }
            TextView tvAppSize = getTvAppSize();
            if (tvAppSize != null) {
                tvAppSize.setVisibility(0);
            }
            TextView tvPercent = getTvPercent();
            if (tvPercent != null) {
                tvPercent.setVisibility(0);
            }
            TextView tvAppSize2 = getTvAppSize();
            if (tvAppSize2 != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String format = String.format("%s %s", Arrays.copyOf(new Object[]{context.getString(R.string.app_name), appsize + "M"}, 2));
                Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                tvAppSize2.setText(format);
            }
            TextView tvPercent2 = getTvPercent();
            if (tvPercent2 != null) {
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String string = context.getString(R.string.loading);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String format2 = String.format(string, Arrays.copyOf(new Object[]{0}, 1));
                Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
                tvPercent2.setText(format2);
            }
            TextView tvNeg = getTvNeg();
            if (tvNeg != null) {
                tvNeg.setVisibility(0);
            }
            TextView tvNeg2 = getTvNeg();
            if (tvNeg2 != null) {
                tvNeg2.setText(R.string.update_cancel);
            }
            TextView tvNeg3 = getTvNeg();
            if (tvNeg3 != null) {
                tvNeg3.setOnClickListener(new View.OnClickListener() { // from class: wz0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        UpdateDialog.Builder.showProgressDialog$lambda$8(view);
                    }
                });
            }
            setCancelable(false);
            setCanceledOnTouchOutside(false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showProgressDialog$lambda$8(View view) {
            ActivityStack.INSTANCE.finishActivity();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showUpdateDialog$lambda$5(Builder this$0, AppVersion appVersion, String title, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(appVersion, "$appVersion");
            Intrinsics.checkNotNullParameter(title, "$title");
            this$0.downloadApkForced(appVersion, title);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showUpdateDialog$lambda$6(Function1 function1, View view) {
            if (function1 != null) {
                function1.invoke(ErrorContants.NET_NO_CALLBACK);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showUpdateDialog$lambda$7(Builder this$0, AppVersion appVersion, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(appVersion, "$appVersion");
            this$0.downloadApk(appVersion);
        }

        @Permissions(requestCode = {"用于下载APK文件"}, value = {Permission.MANAGE_EXTERNAL_STORAGE})
        @AopKeep
        public final void downloadApk(@NotNull AppVersion appVersion) {
            if (this.downloadApk$$2c7493fc384775de400322fc1483a6cd$$AndroidAOPField == null) {
                synchronized (this) {
                    if (this.downloadApk$$2c7493fc384775de400322fc1483a6cd$$AndroidAOPField == null) {
                        AndroidAopJoinPoint androidAopJoinPoint = new AndroidAopJoinPoint("com_zjwh_android_wh_physicalfitness_view_dialog_UpdateDialog$Builder$Invokedc05ebb40547354127b75277b9be8cdb", Builder.class, "downloadApk", "downloadApk$$2c7493fc384775de400322fc1483a6cd$$AndroidAOP", false, this);
                        androidAopJoinPoint.setCutMatchClassNames(new String[0]);
                        androidAopJoinPoint.setArgClasses(new Class[]{AppVersion.class});
                        androidAopJoinPoint.setParamNames(new String[]{AttributionReporter.APP_VERSION});
                        androidAopJoinPoint.setReturnClass(Void.TYPE);
                        androidAopJoinPoint.setInvokeMethod(new Invokedc05ebb40547354127b75277b9be8cdb(), false);
                        this.downloadApk$$2c7493fc384775de400322fc1483a6cd$$AndroidAOPField = androidAopJoinPoint;
                    }
                }
            }
            this.downloadApk$$2c7493fc384775de400322fc1483a6cd$$AndroidAOPField.joinPointExecute(new Object[]{appVersion}, null);
        }

        @AopKeep
        public final void downloadApk$$2c7493fc384775de400322fc1483a6cd$$AndroidAOP(@NotNull AppVersion appVersion) {
            Intrinsics.checkNotNullParameter(appVersion, "appVersion");
            dismiss();
            downLoadApk(appVersion, getContextBuilder());
            showNotification(getContextBuilder());
        }

        @Permissions(requestCode = {"用于下载APK文件"}, value = {Permission.MANAGE_EXTERNAL_STORAGE})
        @AopKeep
        @NotNull
        public final Builder downloadApkDirect(@NotNull AppVersion appVersion) {
            if (this.downloadApkDirect$$62e26fd0e35c73c1a4d2ed895389a626$$AndroidAOPField == null) {
                synchronized (this) {
                    if (this.downloadApkDirect$$62e26fd0e35c73c1a4d2ed895389a626$$AndroidAOPField == null) {
                        AndroidAopJoinPoint androidAopJoinPoint = new AndroidAopJoinPoint("com_zjwh_android_wh_physicalfitness_view_dialog_UpdateDialog$Builder$Invoke1f0f1cd0cb8757a39419421aa930ede4", Builder.class, "downloadApkDirect", "downloadApkDirect$$62e26fd0e35c73c1a4d2ed895389a626$$AndroidAOP", false, this);
                        androidAopJoinPoint.setCutMatchClassNames(new String[0]);
                        androidAopJoinPoint.setArgClasses(new Class[]{AppVersion.class});
                        androidAopJoinPoint.setParamNames(new String[]{AttributionReporter.APP_VERSION});
                        androidAopJoinPoint.setReturnClass(Builder.class);
                        androidAopJoinPoint.setInvokeMethod(new Invoke1f0f1cd0cb8757a39419421aa930ede4(), false);
                        this.downloadApkDirect$$62e26fd0e35c73c1a4d2ed895389a626$$AndroidAOPField = androidAopJoinPoint;
                    }
                }
            }
            return (Builder) this.downloadApkDirect$$62e26fd0e35c73c1a4d2ed895389a626$$AndroidAOPField.joinPointExecute(new Object[]{appVersion}, null);
        }

        @AopKeep
        public final Builder downloadApkDirect$$62e26fd0e35c73c1a4d2ed895389a626$$AndroidAOP(@NotNull AppVersion appVersion) {
            Intrinsics.checkNotNullParameter(appVersion, "appVersion");
            downLoadApk(appVersion, getContextBuilder());
            String string = getContextBuilder().getString(R.string.find_new, appVersion.getAppVersion());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            showProgressDialog(getContextBuilder(), appVersion.getPkgSize(), string);
            return this;
        }

        @Permissions(requestCode = {"用于下载APK文件"}, value = {Permission.MANAGE_EXTERNAL_STORAGE})
        @AopKeep
        public final void downloadApkForced(@NotNull AppVersion appVersion, @NotNull String title) {
            if (this.downloadApkForced$$94fce45153d1cd4d689ac32c14afee2c$$AndroidAOPField == null) {
                synchronized (this) {
                    if (this.downloadApkForced$$94fce45153d1cd4d689ac32c14afee2c$$AndroidAOPField == null) {
                        AndroidAopJoinPoint androidAopJoinPoint = new AndroidAopJoinPoint("com_zjwh_android_wh_physicalfitness_view_dialog_UpdateDialog$Builder$Invoke271fdc07e2596b82422f0057aedd25f0", Builder.class, "downloadApkForced", "downloadApkForced$$94fce45153d1cd4d689ac32c14afee2c$$AndroidAOP", false, this);
                        androidAopJoinPoint.setCutMatchClassNames(new String[0]);
                        androidAopJoinPoint.setArgClasses(new Class[]{AppVersion.class, String.class});
                        androidAopJoinPoint.setParamNames(new String[]{AttributionReporter.APP_VERSION, "title"});
                        androidAopJoinPoint.setReturnClass(Void.TYPE);
                        androidAopJoinPoint.setInvokeMethod(new Invoke271fdc07e2596b82422f0057aedd25f0(), false);
                        this.downloadApkForced$$94fce45153d1cd4d689ac32c14afee2c$$AndroidAOPField = androidAopJoinPoint;
                    }
                }
            }
            this.downloadApkForced$$94fce45153d1cd4d689ac32c14afee2c$$AndroidAOPField.joinPointExecute(new Object[]{appVersion, title}, null);
        }

        @AopKeep
        public final void downloadApkForced$$94fce45153d1cd4d689ac32c14afee2c$$AndroidAOP(@NotNull AppVersion appVersion, @NotNull String title) {
            Intrinsics.checkNotNullParameter(appVersion, "appVersion");
            Intrinsics.checkNotNullParameter(title, "title");
            if (!appVersion.gotoMarket()) {
                downLoadApk(appVersion, getContextBuilder());
                showProgressDialog(getContextBuilder(), appVersion.getPkgSize(), title);
                return;
            }
            AppMarket appMarket = AppMarket.INSTANCE;
            Context contextBuilder = getContextBuilder();
            Intrinsics.checkNotNull(contextBuilder, "null cannot be cast to non-null type android.app.Activity");
            if (appMarket.hasAppMarket((Activity) contextBuilder)) {
                Context contextBuilder2 = getContextBuilder();
                Intrinsics.checkNotNull(contextBuilder2, "null cannot be cast to non-null type android.app.Activity");
                appMarket.openAppMarket((Activity) contextBuilder2);
            } else {
                Context contextBuilder3 = getContextBuilder();
                Intrinsics.checkNotNull(contextBuilder3, "null cannot be cast to non-null type android.app.Activity");
                appMarket.openTencentMarket((Activity) contextBuilder3);
            }
        }

        @NotNull
        public final Builder setForced(boolean isForced) {
            this.mIsForced = isForced;
            return this;
        }

        @NotNull
        public final Builder setLoad(@Nullable String appSize) {
            RelativeLayout relLoad = getRelLoad();
            if (relLoad != null) {
                relLoad.setVisibility(0);
            }
            TextView tvAppSize = getTvAppSize();
            if (tvAppSize != null) {
                tvAppSize.setVisibility(0);
            }
            TextView tvPercent = getTvPercent();
            if (tvPercent != null) {
                tvPercent.setVisibility(0);
            }
            TextView tvAppSize2 = getTvAppSize();
            if (tvAppSize2 != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String format = String.format("%s %s", Arrays.copyOf(new Object[]{getContextBuilder().getString(R.string.app_name), appSize}, 2));
                Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                tvAppSize2.setText(format);
            }
            TextView tvPercent2 = getTvPercent();
            if (tvPercent2 != null) {
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String string = getContextBuilder().getString(R.string.loading);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String format2 = String.format(string, Arrays.copyOf(new Object[]{0}, 1));
                Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
                tvPercent2.setText(format2);
            }
            return this;
        }

        @NotNull
        public final Builder setMsg(@Nullable String msg) {
            TextView tvMsg = getTvMsg();
            if (tvMsg != null) {
                tvMsg.setVisibility(0);
            }
            TextView tvMsg2 = getTvMsg();
            if (tvMsg2 != null) {
                tvMsg2.setText(msg);
            }
            return this;
        }

        @NotNull
        public final Builder setNegative(int resId, @Nullable final View.OnClickListener listener) {
            LinearLayout linBtn = getLinBtn();
            if (linBtn != null) {
                linBtn.setVisibility(0);
            }
            TextView tvNeg = getTvNeg();
            if (tvNeg != null) {
                tvNeg.setVisibility(0);
            }
            TextView tvNeg2 = getTvNeg();
            if (tvNeg2 != null) {
                tvNeg2.setText(resId);
            }
            TextView tvNeg3 = getTvNeg();
            if (tvNeg3 != null) {
                tvNeg3.setOnClickListener(new View.OnClickListener() { // from class: uz0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        UpdateDialog.Builder.setNegative$lambda$0(listener, this, view);
                    }
                });
            }
            return this;
        }

        public final void setPercent(int percent) {
            ProgressBar pbPercent = getPbPercent();
            if (pbPercent != null) {
                pbPercent.setProgress(percent);
            }
            if (percent >= 100) {
                TextView tvPercent = getTvPercent();
                if (tvPercent != null) {
                    tvPercent.setText(R.string.load_complete);
                    return;
                }
                return;
            }
            TextView tvPercent2 = getTvPercent();
            if (tvPercent2 == null) {
                return;
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = getContextBuilder().getString(R.string.loading);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String format = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(percent)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            tvPercent2.setText(format);
        }

        @NotNull
        public final Builder setPositive(int resId, @NotNull final View.OnClickListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            TextView tvPos = getTvPos();
            if (tvPos != null) {
                tvPos.setVisibility(0);
            }
            TextView tvPos2 = getTvPos();
            if (tvPos2 != null) {
                tvPos2.setText(resId);
            }
            TextView tvPos3 = getTvPos();
            if (tvPos3 != null) {
                tvPos3.setOnClickListener(new View.OnClickListener() { // from class: yz0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        UpdateDialog.Builder.setPositive$lambda$3(listener, view);
                    }
                });
            }
            return this;
        }

        @NotNull
        public final Builder setTitle(int resId) {
            TextView tvTitle = getTvTitle();
            if (tvTitle != null) {
                tvTitle.setVisibility(0);
            }
            TextView tvTitle2 = getTvTitle();
            if (tvTitle2 != null) {
                tvTitle2.setText(resId);
            }
            return this;
        }

        @NotNull
        public final Builder showUpdateDialog(@NotNull final AppVersion appVersion, @Nullable final Function1<? super String, Unit> onSuccessListener) {
            Intrinsics.checkNotNullParameter(appVersion, "appVersion");
            Activity activity = getActivity();
            if (activity == null) {
                if (onSuccessListener != null) {
                    onSuccessListener.invoke("-1");
                }
                ToastUtil.INSTANCE.show("数据异常！");
                return this;
            }
            if (activity.isFinishing()) {
                if (onSuccessListener != null) {
                    onSuccessListener.invoke("-1");
                }
                return this;
            }
            final String string = activity.getString(R.string.find_new, appVersion.getAppVersion());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            setTitle(string).setMsg(appVersion.getUpdateMsg()).setForced(appVersion.isForse() == 1);
            int isForse = appVersion.isForse();
            if (isForse == 1) {
                int i = R.string.update_now_force;
                double pkgSize = appVersion.getPkgSize();
                StringBuilder sb = new StringBuilder();
                sb.append(pkgSize);
                setNegative(activity.getString(i, sb.toString()), R.color.white, new View.OnClickListener() { // from class: zz0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        UpdateDialog.Builder.showUpdateDialog$lambda$5(UpdateDialog.Builder.this, appVersion, string, view);
                    }
                }).setCancelable(false).setCanceledOnTouchOutside(false);
            } else if (isForse == 3) {
                setNegative(R.string.upload_later, new View.OnClickListener() { // from class: a01
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        UpdateDialog.Builder.showUpdateDialog$lambda$6(Function1.this, view);
                    }
                }).setPositive(R.string.update_now, new View.OnClickListener() { // from class: b01
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        UpdateDialog.Builder.showUpdateDialog$lambda$7(UpdateDialog.Builder.this, appVersion, view);
                    }
                }).setCancelable(false).setCanceledOnTouchOutside(false);
            } else if (onSuccessListener != null) {
                onSuccessListener.invoke("-1");
            }
            return this;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Builder(@NotNull Context context, @Nullable Function1<? super String, Unit> function1) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.onSuccessListener = function1;
            this.lLayout_bg = LazyKt.lazy(new Function0<LinearLayout>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.UpdateDialog$Builder$lLayout_bg$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final LinearLayout invoke() {
                    return (LinearLayout) UpdateDialog.Builder.this.findViewById(R.id.lLayout_bg);
                }
            });
            this.tvTitle = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.UpdateDialog$Builder$tvTitle$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) UpdateDialog.Builder.this.findViewById(R.id.tv_title);
                }
            });
            this.tvMsg = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.UpdateDialog$Builder$tvMsg$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) UpdateDialog.Builder.this.findViewById(R.id.tv_msg);
                }
            });
            this.tvAppSize = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.UpdateDialog$Builder$tvAppSize$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) UpdateDialog.Builder.this.findViewById(R.id.tv_size);
                }
            });
            this.tvPercent = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.UpdateDialog$Builder$tvPercent$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) UpdateDialog.Builder.this.findViewById(R.id.tv_percent);
                }
            });
            this.pbPercent = LazyKt.lazy(new Function0<ProgressBar>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.UpdateDialog$Builder$pbPercent$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final ProgressBar invoke() {
                    return (ProgressBar) UpdateDialog.Builder.this.findViewById(R.id.pb_percent);
                }
            });
            this.tvNeg = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.UpdateDialog$Builder$tvNeg$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) UpdateDialog.Builder.this.findViewById(R.id.tv_neg);
                }
            });
            this.tvPos = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.UpdateDialog$Builder$tvPos$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) UpdateDialog.Builder.this.findViewById(R.id.tv_pos);
                }
            });
            this.relLoad = LazyKt.lazy(new Function0<RelativeLayout>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.UpdateDialog$Builder$relLoad$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final RelativeLayout invoke() {
                    return (RelativeLayout) UpdateDialog.Builder.this.findViewById(R.id.rel_load);
                }
            });
            this.linBtn = LazyKt.lazy(new Function0<LinearLayout>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.UpdateDialog$Builder$linBtn$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final LinearLayout invoke() {
                    return (LinearLayout) UpdateDialog.Builder.this.findViewById(R.id.lin_btn);
                }
            });
            setContentView(R.layout.view_update_dialog);
        }

        @NotNull
        public final Builder setMsg(int resId) {
            TextView tvMsg = getTvMsg();
            if (tvMsg != null) {
                tvMsg.setVisibility(0);
            }
            TextView tvMsg2 = getTvMsg();
            if (tvMsg2 != null) {
                tvMsg2.setText(resId);
            }
            return this;
        }

        @NotNull
        public final Builder setTitle(@Nullable String title) {
            TextView tvTitle = getTvTitle();
            if (tvTitle != null) {
                tvTitle.setVisibility(0);
            }
            TextView tvTitle2 = getTvTitle();
            if (tvTitle2 != null) {
                tvTitle2.setText(title);
            }
            return this;
        }

        @NotNull
        public final Builder setPositive(@Nullable String content, @NotNull final View.OnClickListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            TextView tvPos = getTvPos();
            if (tvPos != null) {
                tvPos.setVisibility(0);
            }
            TextView tvPos2 = getTvPos();
            if (tvPos2 != null) {
                tvPos2.setText(content);
            }
            TextView tvPos3 = getTvPos();
            if (tvPos3 != null) {
                tvPos3.setOnClickListener(new View.OnClickListener() { // from class: c01
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        UpdateDialog.Builder.setPositive$lambda$4(listener, this, view);
                    }
                });
            }
            return this;
        }

        @NotNull
        public final Builder setNegative(int resId, int textColor, @Nullable final View.OnClickListener listener) {
            LinearLayout linBtn = getLinBtn();
            if (linBtn != null) {
                linBtn.setVisibility(0);
            }
            TextView tvNeg = getTvNeg();
            if (tvNeg != null) {
                tvNeg.setTextColor(ContextCompat.getColor(getContextBuilder(), textColor));
            }
            TextView tvNeg2 = getTvNeg();
            if (tvNeg2 != null) {
                tvNeg2.setVisibility(0);
            }
            TextView tvNeg3 = getTvNeg();
            if (tvNeg3 != null) {
                tvNeg3.setText(resId);
            }
            TextView tvNeg4 = getTvNeg();
            if (tvNeg4 != null) {
                tvNeg4.setOnClickListener(new View.OnClickListener() { // from class: vz0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        UpdateDialog.Builder.setNegative$lambda$1(listener, this, view);
                    }
                });
            }
            return this;
        }

        @NotNull
        public final Builder setNegative(@Nullable String resId, int textColor, @NotNull final View.OnClickListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            LinearLayout linBtn = getLinBtn();
            if (linBtn != null) {
                linBtn.setVisibility(0);
            }
            TextView tvNeg = getTvNeg();
            if (tvNeg != null) {
                tvNeg.setTextColor(ContextCompat.getColor(getContextBuilder(), textColor));
            }
            TextView tvNeg2 = getTvNeg();
            if (tvNeg2 != null) {
                tvNeg2.setBackgroundResource(R.drawable.shape_dialog_detail_bg);
            }
            TextView tvNeg3 = getTvNeg();
            if (tvNeg3 != null) {
                tvNeg3.setVisibility(0);
            }
            TextView tvNeg4 = getTvNeg();
            if (tvNeg4 != null) {
                tvNeg4.setText(resId);
            }
            TextView tvNeg5 = getTvNeg();
            if (tvNeg5 != null) {
                tvNeg5.setOnClickListener(new View.OnClickListener() { // from class: xz0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        UpdateDialog.Builder.setNegative$lambda$2(listener, view);
                    }
                });
            }
            return this;
        }
    }
}
