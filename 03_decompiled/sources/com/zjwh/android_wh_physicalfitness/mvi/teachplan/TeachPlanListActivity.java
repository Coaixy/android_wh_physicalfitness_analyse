package com.zjwh.android_wh_physicalfitness.mvi.teachplan;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityTeachPlanListBinding;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0005\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\r\u001a\u00020\u000eH\u0014J\u0012\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0013J\b\u0010\u0014\u001a\u00020\u000eH\u0014J\u0010\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0011H\u0014R\u001c\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/teachplan/TeachPlanListActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityTeachPlanListBinding;", "()V", "mAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "mCid", "", "mClassName", "mClassNum", "mSemesterName", a.c, "", "initExtra", "bundle", "Landroid/os/Bundle;", "initList", "", "initView", "onSaveInstanceState", "outState", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class TeachPlanListActivity extends BaseActivity<ActivityTeachPlanListBinding> {

    @NotNull
    public static final String EXTRA_CID = "extra_cid";

    @NotNull
    public static final String EXTRA_CLASS_NAME = "extra_class_name";

    @NotNull
    public static final String EXTRA_CLASS_NUM = "extra_class_num";

    @NotNull
    public static final String EXTRA_SEMESTER_NUM = "extra_semester_num";

    @Nullable
    private BaseQuickAdapter<String, BaseViewHolder> mAdapter;
    private int mCid;
    private int mClassNum;

    @NotNull
    private String mClassName = "";

    @NotNull
    private String mSemesterName = "";

    private final native void initExtra(Bundle bundle);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public void initData() {
    }

    @NotNull
    public final native List<String> initList();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public native void onSaveInstanceState(@NotNull Bundle outState);
}
