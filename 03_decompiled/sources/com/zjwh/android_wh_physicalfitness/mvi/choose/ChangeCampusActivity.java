package com.zjwh.android_wh_physicalfitness.mvi.choose;

import android.app.Activity;
import com.umeng.analytics.pro.f;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.adapter.ChangeCampusAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityChangeSchoolBinding;
import com.zjwh.android_wh_physicalfitness.entity.database.NearBySchoolBean;
import com.zjwh.sw.map.interfaces.IChangeCampusControl;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\n\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001dB\u0005¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014J\u0010\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u000fH\u0002J\b\u0010\u0018\u001a\u00020\u0006H\u0014J\b\u0010\u0019\u001a\u00020\u0006H\u0002J\b\u0010\u001a\u001a\u00020\u0006H\u0014J\b\u0010\u001b\u001a\u00020\u0006H\u0014J\u0012\u0010\u001c\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u000fH\u0016R\u0014\u0010\u0005\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/choose/ChangeCampusActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityChangeSchoolBinding;", "Lcom/zjwh/android_wh_physicalfitness/adapter/ChangeCampusAdapter$OnItemClickListener;", "()V", "currentSchool", "", "getCurrentSchool", "()Lkotlin/Unit;", "leftSchool", "getLeftSchool", "mAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/ChangeCampusAdapter;", "mList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/database/NearBySchoolBean;", "mLocationControl", "Lcom/zjwh/sw/map/interfaces/IChangeCampusControl;", "getData", f.C, "", "lon", "getRunModes", "bean", a.c, "initLocation", "initView", "onDestroy", "onItemClickListener", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ChangeCampusActivity extends BaseActivity<ActivityChangeSchoolBinding> implements ChangeCampusAdapter.OnItemClickListener {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private ChangeCampusAdapter mAdapter;

    @NotNull
    private final List<NearBySchoolBean> mList = new ArrayList();

    @Nullable
    private IChangeCampusControl mLocationControl;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/choose/ChangeCampusActivity$Companion;", "", "()V", "start", "", "activity", "Landroid/app/Activity;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Activity activity);

        private Companion() {
        }
    }

    private final native Unit getCurrentSchool();

    private final native Unit getLeftSchool();

    private final native void getRunModes(NearBySchoolBean bean);

    private final native void initLocation();

    public final native void getData(double lat, double lon);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onDestroy();

    @Override // com.zjwh.android_wh_physicalfitness.adapter.ChangeCampusAdapter.OnItemClickListener
    public native void onItemClickListener(@Nullable NearBySchoolBean bean);
}
