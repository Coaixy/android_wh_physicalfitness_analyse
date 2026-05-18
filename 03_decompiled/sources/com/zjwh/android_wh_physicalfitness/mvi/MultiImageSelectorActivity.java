package com.zjwh.android_wh_physicalfitness.mvi;

import com.hjq.bar.TitleBar;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityMultiImageSelecterBinding;
import com.zjwh.android_wh_physicalfitness.entity.ImageEntity;
import com.zjwh.android_wh_physicalfitness.listener.MultiImageSelectorCallback;
import java.io.File;
import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001bB\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\rH\u0014J\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0012\u0010\u0016\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u0019\u001a\u00020\rH\u0016J\u0010\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/MultiImageSelectorActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityMultiImageSelecterBinding;", "Lcom/zjwh/android_wh_physicalfitness/listener/MultiImageSelectorCallback;", "()V", "mDefaultCount", "", "resultList", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "resultListAbsPath", a.c, "", "initView", "onCameraShot", "imageFile", "Ljava/io/File;", "onImageSelected", "path", "Lcom/zjwh/android_wh_physicalfitness/entity/ImageEntity;", "onImageUnselected", "onLeftClick", "titleBar", "Lcom/hjq/bar/TitleBar;", "onMultiImageSelect", "onSingleImageSelected", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class MultiImageSelectorActivity extends BaseActivity<ActivityMultiImageSelecterBinding> implements MultiImageSelectorCallback {

    @NotNull
    public static final String EXTRA_DEFAULT_SELECTED_LIST = "default_list";

    @NotNull
    public static final String EXTRA_RESULT = "select_result";

    @NotNull
    public static final String EXTRA_RESULT_ABS_PATN = "select_result_abs_path";

    @NotNull
    public static final String EXTRA_SELECT_COUNT = "max_select_count";

    @NotNull
    public static final String EXTRA_SELECT_MODE = "select_count_mode";

    @NotNull
    public static final String EXTRA_SHOW_CAMERA = "show_camera";
    public static final int MODE_MULTI = 1;
    public static final int MODE_SINGLE = 0;
    private int mDefaultCount;

    @NotNull
    private ArrayList<String> resultList = new ArrayList<>();

    @NotNull
    private final ArrayList<String> resultListAbsPath = new ArrayList<>();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public void initData() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.listener.MultiImageSelectorCallback
    public native void onCameraShot(@NotNull File imageFile);

    @Override // com.zjwh.android_wh_physicalfitness.listener.MultiImageSelectorCallback
    public native void onImageSelected(@NotNull ImageEntity path);

    @Override // com.zjwh.android_wh_physicalfitness.listener.MultiImageSelectorCallback
    public native void onImageUnselected(@NotNull ImageEntity path);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction, com.hjq.bar.OnTitleBarListener
    public native void onLeftClick(@Nullable TitleBar titleBar);

    @Override // com.zjwh.android_wh_physicalfitness.listener.MultiImageSelectorCallback
    public native void onMultiImageSelect();

    @Override // com.zjwh.android_wh_physicalfitness.listener.MultiImageSelectorCallback
    public native void onSingleImageSelected(@NotNull ImageEntity path);
}
