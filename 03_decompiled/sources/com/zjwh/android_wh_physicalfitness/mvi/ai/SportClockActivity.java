package com.zjwh.android_wh_physicalfitness.mvi.ai;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.huawei.openalliance.ad.constant.br;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.adapter.SportClockActivityAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivitySportClockBinding;
import com.zjwh.android_wh_physicalfitness.entity.ai.SportRecord;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB\u0005¢\u0006\u0002\u0010\u0003J-\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0002J\b\u0010\u000f\u001a\u00020\rH\u0014J\b\u0010\u0010\u001a\u00020\rH\u0014J\b\u0010\u0011\u001a\u00020\rH\u0014J\u0018\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0014\u0010\u0016\u001a\u00020\r*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\tH\u0002J\u0014\u0010\u0019\u001a\u00020\r*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\tH\u0002J,\u0010\u001a\u001a\u00020\r*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/ai/SportClockActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivitySportClockBinding;", "()V", "rvAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/SportClockActivityAdapter;", "httpData", "Lkotlinx/coroutines/Job;", "scoreDate", "", br.f.s, "Lkotlin/Function1;", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/SportRecord;", "", "Lkotlin/ExtensionFunctionType;", a.c, "initView", "onResume", "requestAiList", "dateFormat1", "today", "", "setDayStyle", "Landroid/widget/TextView;", "content", "setNeedCompleteStyle", "setNeedCompleteStyle2", "reductionNum", "reductionUnit", "", WebViewActivity.SPORT_TYPE, "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SportClockActivity extends BaseActivity<ActivitySportClockBinding> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String intentKeyTaskId = "intentKeyTaskId";

    @NotNull
    private final SportClockActivityAdapter rvAdapter = new SportClockActivityAdapter(null, 1, 0 == true ? 1 : 0);

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/ai/SportClockActivity$Companion;", "", "()V", SportClockActivity.intentKeyTaskId, "", "start", "", "context", "Landroid/content/Context;", "id", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSportClockActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportClockActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/ai/SportClockActivity$Companion\n+ 2 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,199:1\n325#2,4:200\n329#2,11:205\n340#2,2:217\n13309#3:204\n13310#3:216\n*S KotlinDebug\n*F\n+ 1 SportClockActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/ai/SportClockActivity$Companion\n*L\n35#1:200,4\n35#1:205,11\n35#1:217,2\n35#1:204\n35#1:216\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Context context, long id);

        private Companion() {
        }
    }

    private final native Job httpData(String scoreDate, Function1<? super SportRecord, Unit> listener);

    public static /* synthetic */ Job httpData$default(SportClockActivity sportClockActivity, String str, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return sportClockActivity.httpData(str, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initData$lambda$0(SportClockActivity sportClockActivity, BaseQuickAdapter baseQuickAdapter, View view, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void requestAiList(String dateFormat1, boolean today);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void setDayStyle(TextView textView, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void setNeedCompleteStyle(TextView textView, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void setNeedCompleteStyle2(TextView textView, String str, String str2, int i, int i2);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public void initView() {
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onResume();
}
