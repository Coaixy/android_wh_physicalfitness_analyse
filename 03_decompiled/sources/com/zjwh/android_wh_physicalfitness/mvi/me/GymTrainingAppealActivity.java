package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.gtups.sdk.core.ErrorCode;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.adapter.AppealImageAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityGymTrainingAppealBinding;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0002J\b\u0010\u000e\u001a\u00020\rH\u0014J\b\u0010\u000f\u001a\u00020\rH\u0014J\"\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0014J\b\u0010\u0015\u001a\u00020\rH\u0002J\b\u0010\u0016\u001a\u00020\rH\u0002JJ\u0010\u0017\u001a\u00020\r2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u00192\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u001b\u001a\u00020\n2\u0018\u0010\u001c\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0019\u0012\u0004\u0012\u00020\r0\u001dH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/GymTrainingAppealActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityGymTrainingAppealBinding;", "()V", "imageAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/AppealImageAdapter;", "imageList", "", "", "maxImageCount", "", "recordId", "checkSubmitEnable", "", a.c, "initView", "onActivityResult", "requestCode", ErrorCode.RESULT_CODE, "data", "Landroid/content/Intent;", "selectImage", "submitAppeal", "upImg", "adapterRealData", "", "uploadedImages", "upIndex", "complete", "Lkotlin/Function1;", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGymTrainingAppealActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GymTrainingAppealActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/GymTrainingAppealActivity\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,255:1\n37#2,2:256\n*S KotlinDebug\n*F\n+ 1 GymTrainingAppealActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/GymTrainingAppealActivity\n*L\n145#1:256,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class GymTrainingAppealActivity extends BaseActivity<ActivityGymTrainingAppealBinding> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private AppealImageAdapter imageAdapter;
    private int recordId;
    private final int maxImageCount = 6;

    @NotNull
    private final List<String> imageList = new ArrayList();

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/GymTrainingAppealActivity$Companion;", "", "()V", "start", "", "context", "Landroid/content/Context;", "recordId", "", "reason", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nGymTrainingAppealActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GymTrainingAppealActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/GymTrainingAppealActivity$Companion\n+ 2 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,255:1\n325#2,4:256\n329#2,11:261\n340#2,2:273\n13309#3:260\n13310#3:272\n*S KotlinDebug\n*F\n+ 1 GymTrainingAppealActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/GymTrainingAppealActivity$Companion\n*L\n38#1:256,4\n38#1:261,11\n38#1:273,2\n38#1:260\n38#1:272\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Context context, int recordId, @NotNull String reason);

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void checkSubmitEnable();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initData$lambda$0(GymTrainingAppealActivity gymTrainingAppealActivity, BaseQuickAdapter baseQuickAdapter, View view, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initData$lambda$1(GymTrainingAppealActivity gymTrainingAppealActivity, BaseQuickAdapter baseQuickAdapter, View view, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initData$lambda$2(GymTrainingAppealActivity gymTrainingAppealActivity, View view);

    private final native void selectImage();

    private final native void submitAppeal();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void upImg(List<String> adapterRealData, List<String> uploadedImages, int upIndex, Function1<? super List<String>, Unit> complete);

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void upImg$default(GymTrainingAppealActivity gymTrainingAppealActivity, List list, List list2, int i, Function1 function1, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            list2 = new ArrayList();
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        gymTrainingAppealActivity.upImg(list, list2, i, function1);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public native void onActivityResult(int requestCode, int resultCode, @Nullable Intent data);
}
