package com.zjwh.android_wh_physicalfitness.mvi.tice;

import android.app.Activity;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.adapter.DianaReportAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.FragmentDianaReportRecorderListBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\fH\u0014J\u0018\u0010\u000e\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/tice/DianaReportActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/FragmentDianaReportRecorderListBinding;", "()V", "adapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/DianaReportAdapter;", "physicalId", "", "uid", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/tice/DianaReportViewModel;", a.c, "", "initView", "requestData", "", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDianaReportActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DianaReportActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/tice/DianaReportActivity\n+ 2 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,73:1\n325#2,4:74\n329#2,11:79\n340#2,2:91\n13309#3:78\n13310#3:90\n*S KotlinDebug\n*F\n+ 1 DianaReportActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/tice/DianaReportActivity\n*L\n46#1:74,4\n46#1:79,11\n46#1:91,2\n46#1:78\n46#1:90\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class DianaReportActivity extends BaseActivity<FragmentDianaReportRecorderListBinding> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private String physicalId;

    @Nullable
    private String uid;

    @NotNull
    private final DianaReportViewModel viewModel = new DianaReportViewModel();

    @NotNull
    private final DianaReportAdapter adapter = new DianaReportAdapter();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b¨\u0006\n"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/tice/DianaReportActivity$Companion;", "", "()V", "start", "", "activity", "Landroid/app/Activity;", "uid", "", "physicalId", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Activity activity, @NotNull String uid, @NotNull String physicalId);

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initData$lambda$0(DianaReportActivity dianaReportActivity, BaseQuickAdapter baseQuickAdapter, View view, int i);

    private final native void requestData(int uid, int physicalId);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public void initView() {
    }
}
