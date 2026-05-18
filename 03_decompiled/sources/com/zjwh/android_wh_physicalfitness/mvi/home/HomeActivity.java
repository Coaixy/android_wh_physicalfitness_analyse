package com.zjwh.android_wh_physicalfitness.mvi.home;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.viewbinding.ViewBinding;
import com.baidu.mobads.sdk.internal.ay;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.adapter.NavigationAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.common.BaseFragment;
import com.zjwh.android_wh_physicalfitness.common.FragmentPagerAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityHomeBinding;
import com.zjwh.android_wh_physicalfitness.entity.eventbus.MainDataEvt;
import com.zjwh.android_wh_physicalfitness.entity.eventbus.MainTabChangeEvt;
import com.zjwh.android_wh_physicalfitness.entity.homepage.HomepageBounceWithType;
import com.zjwh.android_wh_physicalfitness.entity.mine.IconBean;
import com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment;
import com.zjwh.android_wh_physicalfitness.mvi.home.fragment.MeFragment;
import com.zjwh.android_wh_physicalfitness.mvi.home.fragment.SportFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 <2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001<B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0007J\b\u0010&\u001a\u00020#H\u0002J\b\u0010'\u001a\u00020#H\u0002J\u0012\u0010(\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010)H\u0007J\b\u0010*\u001a\u00020#H\u0014J\b\u0010+\u001a\u00020#H\u0014J\b\u0010,\u001a\u00020#H\u0002J\b\u0010-\u001a\u00020#H\u0002J\b\u0010.\u001a\u00020#H\u0014J\u001a\u0010/\u001a\u00020\f2\u0006\u00100\u001a\u00020\u00132\b\u00101\u001a\u0004\u0018\u000102H\u0016J\b\u00103\u001a\u00020#H\u0014J\b\u00104\u001a\u00020#H\u0002J\u0010\u00105\u001a\u00020#2\u0006\u00106\u001a\u00020\u0013H\u0002J\u0010\u00107\u001a\u00020#2\u0006\u00108\u001a\u00020\u0013H\u0002J\u0012\u00109\u001a\u00020#*\b\u0012\u0004\u0012\u00020;0:H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010\u0006\u001a\"\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\t0\b0\u0007j\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\t0\b`\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001e\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\u001f\u0010 ¨\u0006="}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/HomeActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityHomeBinding;", "()V", "firstClickTime", "", "fragmentList", "Ljava/util/ArrayList;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseFragment;", "Landroidx/viewbinding/ViewBinding;", "Lkotlin/collections/ArrayList;", "isDataChanged", "", "mAgreeDialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "mList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/HomepageBounceWithType;", "mModuleId", "", "navigationAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/NavigationAdapter;", "pagerAdapter", "Lcom/zjwh/android_wh_physicalfitness/common/FragmentPagerAdapter;", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/HomeViewModel;", "getViewModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/home/HomeViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "vipTime", "getVipTime", "()J", "vipTime$delegate", "changeTab", "", "evt", "Lcom/zjwh/android_wh_physicalfitness/entity/eventbus/MainTabChangeEvt;", "getNetState", "getPromoPush", "handleRunDataChanged", "Lcom/zjwh/android_wh_physicalfitness/entity/eventbus/MainDataEvt;", a.c, "initView", "initViewModelObs", ay.b, "onDestroy", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "onResume", "showAgreementDialog", "showHandleNetworkTime", "errorCount", "switchFragment", "fragmentIndex", "addFragment", "", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/IconBean;", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHomeActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/HomeActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,786:1\n75#2,13:787\n1855#3,2:800\n350#3,7:802\n350#3,7:809\n1855#3:816\n288#3,2:817\n288#3,2:819\n288#3,2:821\n288#3,2:823\n288#3,2:825\n1856#3:827\n*S KotlinDebug\n*F\n+ 1 HomeActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/HomeActivity\n*L\n103#1:787,13\n145#1:800,2\n361#1:802,7\n363#1:809,7\n415#1:816\n417#1:817,2\n422#1:819,2\n428#1:821,2\n434#1:823,2\n439#1:825,2\n415#1:827\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HomeActivity extends BaseActivity<ActivityHomeBinding> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final MutableLiveData<Pair<String, Integer>> changeCampus = new MutableLiveData<>();

    @NotNull
    private static final List<Integer> constantList = CollectionsKt.listOf((Object[]) new Integer[]{10002, 10001, 10004});
    private long firstClickTime;

    @NotNull
    private final ArrayList<BaseFragment<? extends ViewBinding>> fragmentList;
    private boolean isDataChanged;

    @Nullable
    private BaseDialog mAgreeDialog;

    @NotNull
    private final List<HomepageBounceWithType> mList;
    private int mModuleId;

    @NotNull
    private final NavigationAdapter navigationAdapter = new NavigationAdapter(false, 1, null);

    @Nullable
    private FragmentPagerAdapter<BaseFragment<?>> pagerAdapter;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    /* renamed from: vipTime$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy vipTime;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R%\u0010\u0003\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/HomeActivity$Companion;", "", "()V", "changeCampus", "Landroidx/lifecycle/MutableLiveData;", "Lkotlin/Pair;", "", "", "getChangeCampus", "()Landroidx/lifecycle/MutableLiveData;", "constantList", "", "getConstantList", "()Ljava/util/List;", "start", "", "context", "Landroid/content/Context;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final native MutableLiveData<Pair<String, Integer>> getChangeCampus();

        @NotNull
        public final native List<Integer> getConstantList();

        public final native void start(@NotNull Context context);

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HomeActivity() {
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.HomeActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelProvider.Factory invoke() {
                return ComponentActivity.this.getDefaultViewModelProviderFactory();
            }
        };
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(HomeViewModel.class);
        Function0<ViewModelStore> function02 = new Function0<ViewModelStore>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.HomeActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return ComponentActivity.this.getViewModelStore();
            }
        };
        final Object[] objArr = 0 == true ? 1 : 0;
        this.viewModel = new ViewModelLazy(orCreateKotlinClass, function02, function0, new Function0<CreationExtras>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.HomeActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function03 = Function0.this;
                return (function03 == null || (creationExtras = (CreationExtras) function03.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
        this.vipTime = LazyKt.lazy(new Function0<Long>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.HomeActivity$vipTime$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final native Long invoke();
        });
        this.mList = new ArrayList();
        this.mModuleId = 10002;
        this.fragmentList = CollectionsKt.arrayListOf(new HomeFragment(), new SportFragment(), new MeFragment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void addFragment(List<IconBean> list);

    private final native void getNetState();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void getPromoPush();

    /* JADX INFO: Access modifiers changed from: private */
    public final native HomeViewModel getViewModel();

    private final native long getVipTime();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initData$lambda$3(HomeActivity homeActivity, BaseQuickAdapter baseQuickAdapter, View view, int i);

    private final native void initViewModelObs();

    private final native void logout();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void showAgreementDialog();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void showAgreementDialog$lambda$17(HomeActivity homeActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void showAgreementDialog$lambda$18(HomeActivity homeActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void showHandleNetworkTime(int errorCount);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void switchFragment(int fragmentIndex);

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final native void changeTab(@Nullable MainTabChangeEvt evt);

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final native void handleRunDataChanged(@Nullable MainDataEvt evt);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onDestroy();

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public native boolean onKeyDown(int keyCode, @Nullable KeyEvent event);

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onResume();
}
