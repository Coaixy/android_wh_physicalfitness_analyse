package com.zjwh.android_wh_physicalfitness.mvi.register;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import com.gtups.sdk.core.ErrorCode;
import com.hjq.bar.TitleBar;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.config.Constant;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityBindAccountBinding;
import com.zjwh.android_wh_physicalfitness.entity.School;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.entity.eventbus.ChooseCampusEvt;
import com.zjwh.android_wh_physicalfitness.entity.eventbus.ChooseClassEvt;
import com.zjwh.android_wh_physicalfitness.entity.request.QCompleteUserInfo;
import com.zjwh.android_wh_physicalfitness.utils.ActivityStack;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.view.dialog.BindAccountDialog;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Job;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 B2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001BB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u001cH\u0002J\b\u0010\u001e\u001a\u00020\u001cH\u0002J\b\u0010\u001f\u001a\u00020\u001cH\u0002J\u0006\u0010 \u001a\u00020\u001cJ\u0010\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020#H\u0007J\u0010\u0010$\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020%H\u0007J\u0012\u0010&\u001a\u00020\u001c2\b\u0010'\u001a\u0004\u0018\u00010(H\u0007J\b\u0010)\u001a\u00020\u001cH\u0014J\b\u0010*\u001a\u00020\u001cH\u0014J\b\u0010+\u001a\u00020\u001cH\u0002J\"\u0010,\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u000b2\b\u0010/\u001a\u0004\u0018\u000100H\u0014J\b\u00101\u001a\u00020\u001cH\u0002J\b\u00102\u001a\u00020\u001cH\u0014J\u0018\u00103\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u000b2\u0006\u00105\u001a\u000206H\u0016J\u0012\u00107\u001a\u00020\u001c2\b\u00108\u001a\u0004\u0018\u000109H\u0016J\u0012\u0010:\u001a\u00020\u001c2\b\u00108\u001a\u0004\u0018\u000109H\u0016J\u0012\u0010;\u001a\u00020\u001c2\b\u0010<\u001a\u0004\u0018\u00010\u0018H\u0002J\b\u0010=\u001a\u00020\u001cH\u0002J\u0010\u0010>\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020@H\u0002J\b\u0010A\u001a\u00020\u001cH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/register/BindAccountActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityBindAccountBinding;", "()V", "isTourist", "", "mBindAccountDialog", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/BindAccountDialog;", "mCheckChangeWatcher", "Landroid/text/TextWatcher;", "mClassId", "", "mDepartment", "", "mDepartmentId", "mSex", "mTextWatcher", "getMTextWatcher", "()Landroid/text/TextWatcher;", "setMTextWatcher", "(Landroid/text/TextWatcher;)V", "mType", "mUnId", "mUserInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/database/UserInfo;", "mUserInfoCancel", "Lkotlinx/coroutines/Job;", "Logout", "", "checkInterface", "completeUserInfo", "getAdItemOpen", "getUserInfo", "handleChooseCampus", "evt", "Lcom/zjwh/android_wh_physicalfitness/entity/eventbus/ChooseCampusEvt;", "handleChooseClass", "Lcom/zjwh/android_wh_physicalfitness/entity/eventbus/ChooseClassEvt;", "handleChooseSchool", "school", "Lcom/zjwh/android_wh_physicalfitness/entity/School;", a.c, "initView", "loginFailure", "onActivityResult", "requestCode", ErrorCode.RESULT_CODE, "data", "Landroid/content/Intent;", "onClick", "onDestroy", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "onLeftClick", "titleBar", "Lcom/hjq/bar/TitleBar;", "onRightClick", "setCheckLayoutState", "userInfo", "setUserInfoInvalid", "submitUserInfo", "ui", "Lcom/zjwh/android_wh_physicalfitness/entity/request/QCompleteUserInfo;", "textChanged", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBindAccountActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BindAccountActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/register/BindAccountActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,707:1\n256#2,2:708\n254#2:733\n254#2:734\n107#3:710\n79#3,22:711\n*S KotlinDebug\n*F\n+ 1 BindAccountActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/register/BindAccountActivity\n*L\n83#1:708,2\n301#1:733\n378#1:734\n183#1:710\n183#1:711,22\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class BindAccountActivity extends BaseActivity<ActivityBindAccountBinding> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String EXTRA_KEY_BACK = "extra_key_back";

    @NotNull
    public static final String EXTRA_LEY_TOURIST = "extra_ley_tourist";

    @Nullable
    private BindAccountDialog mBindAccountDialog;
    private int mClassId;

    @Nullable
    private String mDepartment;
    private int mDepartmentId;
    private int mType;
    private int mUnId;

    @Nullable
    private UserInfo mUserInfo;

    @Nullable
    private Job mUserInfoCancel;
    private int mSex = Constant.getMale();
    private boolean isTourist = true;

    @NotNull
    private TextWatcher mTextWatcher = new TextWatcher() { // from class: com.zjwh.android_wh_physicalfitness.mvi.register.BindAccountActivity$mTextWatcher$1
        @Override // android.text.TextWatcher
        public void afterTextChanged(@NotNull Editable s) {
            Intrinsics.checkNotNullParameter(s, "s");
            BindAccountActivity.this.textChanged();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@NotNull CharSequence s, int start, int count, int after) {
            Intrinsics.checkNotNullParameter(s, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@NotNull CharSequence s, int start, int before, int count) {
            Intrinsics.checkNotNullParameter(s, "s");
        }
    };

    @NotNull
    private TextWatcher mCheckChangeWatcher = new TextWatcher() { // from class: com.zjwh.android_wh_physicalfitness.mvi.register.BindAccountActivity$mCheckChangeWatcher$1
        @Override // android.text.TextWatcher
        public void afterTextChanged(@NotNull Editable s) {
            ActivityBindAccountBinding binding;
            Intrinsics.checkNotNullParameter(s, "s");
            BindAccountActivity.this.setUserInfoInvalid();
            binding = BindAccountActivity.this.getBinding();
            binding.linInfo.setVisibility(8);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@NotNull CharSequence s, int start, int count, int after) {
            Intrinsics.checkNotNullParameter(s, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@NotNull CharSequence s, int start, int before, int count) {
            Intrinsics.checkNotNullParameter(s, "s");
        }
    };

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/register/BindAccountActivity$Companion;", "", "()V", "EXTRA_KEY_BACK", "", "EXTRA_LEY_TOURIST", "start", "", "activity", "Landroid/app/Activity;", "needBack", "", "tourist", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void start$default(Companion companion, Activity activity, boolean z, boolean z2, int i, Object obj) {
            if ((i & 4) != 0) {
                z2 = true;
            }
            companion.start(activity, z, z2);
        }

        @JvmStatic
        public final native void start(@NotNull Activity activity, boolean needBack, boolean tourist);

        private Companion() {
        }
    }

    private final native void Logout();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void checkInterface();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void completeUserInfo();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void completeUserInfo$lambda$2(BindAccountActivity bindAccountActivity, QCompleteUserInfo qCompleteUserInfo, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void getAdItemOpen();

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void loginFailure() {
        UserManager.getInstance().logoutUser();
        ActivityStack activityStack = ActivityStack.INSTANCE;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        activityStack.returnToLogin(applicationContext);
    }

    private final native void onClick();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void setCheckLayoutState(UserInfo userInfo);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void setUserInfoInvalid();

    @JvmStatic
    public static final native void start(@NotNull Activity activity, boolean z, boolean z2);

    private final native void submitUserInfo(QCompleteUserInfo ui);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void textChanged();

    @NotNull
    public final TextWatcher getMTextWatcher() {
        return this.mTextWatcher;
    }

    public final native void getUserInfo();

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final native void handleChooseCampus(@NotNull ChooseCampusEvt evt);

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final native void handleChooseClass(@NotNull ChooseClassEvt evt);

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final native void handleChooseSchool(@Nullable School school);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public native void onActivityResult(int requestCode, int resultCode, @Nullable Intent data);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onDestroy();

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public native boolean onKeyDown(int keyCode, @NotNull KeyEvent event);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction, com.hjq.bar.OnTitleBarListener
    public native void onLeftClick(@Nullable TitleBar titleBar);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction, com.hjq.bar.OnTitleBarListener
    public native void onRightClick(@Nullable TitleBar titleBar);

    public final native void setMTextWatcher(@NotNull TextWatcher textWatcher);
}
