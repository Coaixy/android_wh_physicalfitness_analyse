package com.zjwh.android_wh_physicalfitness.mvi.extra;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.RawRes;
import androidx.annotation.StringRes;
import com.gtups.sdk.core.ErrorCode;
import com.hjq.bar.TitleBar;
import com.opos.acs.st.STManager;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.adapter.ReductionAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.common.action.StatusAction;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityExtraPointBinding;
import com.zjwh.android_wh_physicalfitness.entity.extraPoint.CategoryDTOSEntity;
import com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ImageUploadItem;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0012\u001a\u00020\u0010H\u0014J\"\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J\u0012\u0010\u0018\u001a\u00020\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0010H\u0002J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002J\b\u0010\u001f\u001a\u00020\u0010H\u0002J>\u0010 \u001a\u00020\u00102\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\n2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020\b2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00100'H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/extra/ExtraPointActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityExtraPointBinding;", "Lcom/zjwh/android_wh_physicalfitness/common/action/StatusAction;", "()V", "adapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/ReductionAdapter;", STManager.KEY_CATEGORY_ID, "", "mList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/extraPoint/CategoryDTOSEntity;", "sid", "getStatusLayout", "Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout;", a.c, "", "initListener", "initView", "onActivityResult", "requestCode", ErrorCode.RESULT_CODE, "data", "Landroid/content/Intent;", "onRightClick", "titleBar", "Lcom/hjq/bar/TitleBar;", "refreshData", "satisfyCondition", "", "isToast", "setActionBtnStyle", "upImg", "adapterRealData", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ImageUploadItem;", "storeImg", "", "upIndex", "complete", "Lkotlin/Function1;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExtraPointActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtraPointActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/extra/ExtraPointActivity\n+ 2 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 TextView.kt\nandroidx/core/widget/TextViewKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,312:1\n325#2,4:313\n329#2,11:318\n340#2,2:330\n13309#3:317\n13310#3:329\n65#4,16:332\n93#4,3:348\n2624#5,3:351\n1549#5:354\n1620#5,3:355\n1549#5:358\n1620#5,3:359\n37#6,2:362\n*S KotlinDebug\n*F\n+ 1 ExtraPointActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/extra/ExtraPointActivity\n*L\n65#1:313,4\n65#1:318,11\n65#1:330,2\n65#1:317\n65#1:329\n69#1:332,16\n69#1:348,3\n188#1:351,3\n273#1:354\n273#1:355,3\n291#1:358\n291#1:359,3\n297#1:362,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExtraPointActivity extends BaseActivity<ActivityExtraPointBinding> implements StatusAction {
    private ReductionAdapter adapter;

    @Nullable
    private List<CategoryDTOSEntity> mList;
    private int categoryId = -1;
    private int sid = -1;

    private final native void initListener();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initListener$lambda$1(ExtraPointActivity extraPointActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void refreshData();

    private final native boolean satisfyCondition(boolean isToast);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void setActionBtnStyle();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void upImg(List<ImageUploadItem> adapterRealData, String storeImg, int upIndex, Function1<? super String, Unit> complete);

    public static /* synthetic */ void upImg$default(ExtraPointActivity extraPointActivity, List list, String str, int i, Function1 function1, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = "";
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        extraPointActivity.upImg(list, str, i, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void upImg$lambda$3(ExtraPointActivity extraPointActivity, ImageUploadItem imageUploadItem);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    @Nullable
    public native StatusLayout getStatusLayout();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public native void onActivityResult(int requestCode, int resultCode, @Nullable Intent data);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction, com.hjq.bar.OnTitleBarListener
    public native void onRightClick(@Nullable TitleBar titleBar);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showComplete();

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showEmptyLayout();

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showEmptyLayout(@Nullable Drawable drawable, @Nullable CharSequence charSequence);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showError(@Nullable Drawable drawable, @Nullable CharSequence charSequence, @Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showError(@Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showLayout(@DrawableRes int i, @StringRes int i2, @Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showLayout(@Nullable Drawable drawable, @Nullable CharSequence charSequence, @Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showLoading(@RawRes int i);
}
