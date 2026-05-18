package com.zjwh.android_wh_physicalfitness.mvi.appeal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.gtups.sdk.core.ErrorCode;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.adapter.ReductionAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityAppealBinding;
import com.zjwh.android_wh_physicalfitness.entity.AppealResultBean;
import com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ImageUploadItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0014J\u0012\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\b\u0010\u0011\u001a\u00020\rH\u0014J\"\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0010H\u0014J\b\u0010\u0019\u001a\u00020\rH\u0002JJ\u0010\u001a\u001a\u00020\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u001f2\b\b\u0002\u0010 \u001a\u00020\u000b2\u0018\u0010!\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u001f\u0012\u0004\u0012\u00020\r0\"H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/appeal/AppealActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityAppealBinding;", "()V", "adapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/ReductionAdapter;", "mAppealContent", "", "mAppealResultBean", "Lcom/zjwh/android_wh_physicalfitness/entity/AppealResultBean;", "mRrId", "", a.c, "", "initExtra", "bundle", "Landroid/os/Bundle;", "initView", "onActivityResult", "requestCode", ErrorCode.RESULT_CODE, "data", "Landroid/content/Intent;", "onSaveInstanceState", "outState", "postInfo", "upImg", "adapterRealData", "", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/reduction/ImageUploadItem;", "storeImg", "", "upIndex", "complete", "Lkotlin/Function1;", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppealActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppealActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/appeal/AppealActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,298:1\n1549#2:299\n1620#2,3:300\n1549#2:303\n1620#2,3:304\n37#3,2:307\n*S KotlinDebug\n*F\n+ 1 AppealActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/appeal/AppealActivity\n*L\n249#1:299\n249#1:300,3\n267#1:303\n267#1:304,3\n273#1:307,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AppealActivity extends BaseActivity<ActivityAppealBinding> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String EXTRA_ID = "extra_id";
    public static final int RESULT_CODE_OUT = 1001;
    public static final int RESULT_CODE_SUCCESS = 1000;

    @NotNull
    public static final String RESULT_INFO = "extra_info";
    private ReductionAdapter adapter;

    @Nullable
    private String mAppealContent;

    @Nullable
    private AppealResultBean mAppealResultBean;
    private int mRrId;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/appeal/AppealActivity$Companion;", "", "()V", "EXTRA_ID", "", "RESULT_CODE_OUT", "", "RESULT_CODE_SUCCESS", "RESULT_INFO", "start", "", "activity", "Landroid/app/Activity;", "rrId", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final native void start(@NotNull Activity activity, int rrId);

        private Companion() {
        }
    }

    private final native void initExtra(Bundle bundle);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void postInfo();

    @JvmStatic
    public static final native void start(@NotNull Activity activity, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void upImg(List<ImageUploadItem> adapterRealData, List<String> storeImg, int upIndex, Function1<? super List<String>, Unit> complete);

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void upImg$default(AppealActivity appealActivity, List list, List list2, int i, Function1 function1, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            list2 = new ArrayList();
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        appealActivity.upImg(list, list2, i, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void upImg$lambda$0(AppealActivity appealActivity, ImageUploadItem imageUploadItem);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public native void onActivityResult(int requestCode, int resultCode, @Nullable Intent data);

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public native void onSaveInstanceState(@NotNull Bundle outState);
}
