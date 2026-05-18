package com.zjwh.android_wh_physicalfitness.mvi.run;

import android.app.Activity;
import android.view.View;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.adapter.RunLapsFullAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityRunLapsLandscapeBinding;
import com.zjwh.android_wh_physicalfitness.entity.database.LapsBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B\u0005¢\u0006\u0002\u0010\u0003J\u0014\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0014J\b\u0010\u0012\u001a\u00020\u0011H\u0014J\u0018\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u000eH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/RunLapsLandscapeActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityRunLapsLandscapeBinding;", "()V", "lapsFullAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/RunLapsFullAdapter;", "getLapsFullAdapter", "()Lcom/zjwh/android_wh_physicalfitness/adapter/RunLapsFullAdapter;", "lapsFullAdapter$delegate", "Lkotlin/Lazy;", "lapsList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/database/LapsBean;", "decompressOrRaw", "", "raw", a.c, "", "initView", "parseLapRows", "", "lapsJson", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunLapsLandscapeActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunLapsLandscapeActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/RunLapsLandscapeActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,66:1\n1#2:67\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunLapsLandscapeActivity extends BaseActivity<ActivityRunLapsLandscapeBinding> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String EXTRA_LAPS_JSON = "extra_laps_json";

    /* renamed from: lapsFullAdapter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy lapsFullAdapter = LazyKt.lazy(new Function0<RunLapsFullAdapter>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.RunLapsLandscapeActivity$lapsFullAdapter$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final native RunLapsFullAdapter invoke();
    });

    @NotNull
    private final List<LapsBean> lapsList = new ArrayList();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/RunLapsLandscapeActivity$Companion;", "", "()V", "EXTRA_LAPS_JSON", "", "start", "", "activity", "Landroid/app/Activity;", "lapsJson", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Activity activity, @Nullable String lapsJson);

        private Companion() {
        }
    }

    private final native String decompressOrRaw(String raw);

    private final native RunLapsFullAdapter getLapsFullAdapter();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$0(RunLapsLandscapeActivity runLapsLandscapeActivity, View view);

    private final native List<LapsBean> parseLapRows(String lapsJson);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();
}
