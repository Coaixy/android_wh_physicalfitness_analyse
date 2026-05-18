package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bumptech.glide.request.target.ViewTarget;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.gtups.sdk.core.ErrorCode;
import com.hjq.bar.TitleBar;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.adapter.DynamicAdapter;
import com.zjwh.android_wh_physicalfitness.adapter.UserInfoTagAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityUserInfoBinding;
import com.zjwh.android_wh_physicalfitness.entity.mine.BaseExtendedInfoEntity;
import com.zjwh.android_wh_physicalfitness.entity.mine.BaseUserInfoEntity;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.UserInfoViewModel;
import com.zjwh.android_wh_physicalfitness.view.XCollapsingToolbarLayout;
import java.io.File;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u00011B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u0012H\u0002J\b\u0010\u0014\u001a\u00020\u0012H\u0014J\b\u0010\u0015\u001a\u00020\u0012H\u0014J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\b\u0010\u0019\u001a\u00020\u0017H\u0014J\"\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0014J\u0012\u0010\u001f\u001a\u00020\u00122\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u001a\u0010\"\u001a\u00020\u00122\b\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\u0017H\u0016J\u0010\u0010&\u001a\u00020\u00122\u0006\u0010'\u001a\u00020(H\u0002J(\u0010)\u001a\u001e\u0012\f\u0012\n ,*\u0004\u0018\u00010+0+\u0012\f\u0012\n ,*\u0004\u0018\u00010-0-0**\u00020.H\u0002J\f\u0010/\u001a\u00020\u0012*\u000200H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u00062"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/UserInfoActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityUserInfoBinding;", "Lcom/zjwh/android_wh_physicalfitness/view/XCollapsingToolbarLayout$OnScrimsListener;", "()V", "mAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/UserInfoTagAdapter;", "mDynamicAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/DynamicAdapter;", "mPageNum", "", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/UserInfoViewModel;", "getViewModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/UserInfoViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getDynamicList", "", "getUserData", a.c, "initView", "isActivityColor", "", "isStatusBarDarkFont", "isStatusBarEnabled", "onActivityResult", "requestCode", ErrorCode.RESULT_CODE, "data", "Landroid/content/Intent;", "onRightClick", "titleBar", "Lcom/hjq/bar/TitleBar;", "onScrimsStateChange", TtmlNode.TAG_LAYOUT, "Lcom/zjwh/android_wh_physicalfitness/view/XCollapsingToolbarLayout;", "shown", "uploadFile", "file", "Ljava/io/File;", "setUserExtendedData", "Lcom/bumptech/glide/request/target/ViewTarget;", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "Landroid/graphics/drawable/Drawable;", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/BaseExtendedInfoEntity;", "setUserInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/BaseUserInfoEntity;", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUserInfoActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserInfoActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/UserInfoActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,429:1\n75#2,13:430\n1#3:443\n*S KotlinDebug\n*F\n+ 1 UserInfoActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/UserInfoActivity\n*L\n80#1:430,13\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class UserInfoActivity extends BaseActivity<ActivityUserInfoBinding> implements XCollapsingToolbarLayout.OnScrimsListener {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String EXTRA_USER_ID = "extra_user_id";

    @NotNull
    public static final String KEY_INTEREST_STATUS = "key_interest_status";

    @NotNull
    public static final String KEY_INTEREST_USER_ID = "key_interest_user_id";

    @NotNull
    public static final String SAVE_PHOTO_OPERATE = "save_photo_operate";

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @NotNull
    private final DynamicAdapter mDynamicAdapter = new DynamicAdapter();

    @NotNull
    private UserInfoTagAdapter mAdapter = new UserInfoTagAdapter();
    private int mPageNum = 1;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/UserInfoActivity$Companion;", "", "()V", "EXTRA_USER_ID", "", "KEY_INTEREST_STATUS", "KEY_INTEREST_USER_ID", "SAVE_PHOTO_OPERATE", "start", "", "activity", "Landroid/app/Activity;", "uid", "", "requestCode", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Activity activity, int uid);

        public final native void start(@NotNull Activity activity, int uid, int requestCode);

        private Companion() {
        }
    }

    public UserInfoActivity() {
        final Function0 function0 = null;
        this.viewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(UserInfoViewModel.class), new Function0<ViewModelStore>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.UserInfoActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return ComponentActivity.this.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.UserInfoActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelProvider.Factory invoke() {
                return ComponentActivity.this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.UserInfoActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = Function0.this;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void getDynamicList();

    private final native void getUserData();

    private final native UserInfoViewModel getViewModel();

    /* JADX INFO: Access modifiers changed from: private */
    public final native ViewTarget<ImageView, Drawable> setUserExtendedData(BaseExtendedInfoEntity baseExtendedInfoEntity);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void setUserInfo(BaseUserInfoEntity baseUserInfoEntity);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void uploadFile(File file);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public boolean isActivityColor() {
        return false;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native boolean isStatusBarDarkFont();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public boolean isStatusBarEnabled() {
        return false;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public native void onActivityResult(int requestCode, int resultCode, @Nullable Intent data);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction, com.hjq.bar.OnTitleBarListener
    public native void onRightClick(@Nullable TitleBar titleBar);

    @Override // com.zjwh.android_wh_physicalfitness.view.XCollapsingToolbarLayout.OnScrimsListener
    public native void onScrimsStateChange(@Nullable XCollapsingToolbarLayout layout, boolean shown);
}
