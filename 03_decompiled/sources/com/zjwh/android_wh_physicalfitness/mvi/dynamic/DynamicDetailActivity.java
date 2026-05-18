package com.zjwh.android_wh_physicalfitness.mvi.dynamic;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.huawei.openalliance.ad.constant.br;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityDynamicDetailNewBinding;
import com.zjwh.android_wh_physicalfitness.entity.dynamic.DynamicListTO;
import com.zjwh.android_wh_physicalfitness.listener.MyOnTouchListener;
import com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailActivityContract;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0003)*+B\u0005¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0013J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0015H\u0014J\b\u0010\u001b\u001a\u00020\u0015H\u0014J\b\u0010\u001c\u001a\u00020\u0015H\u0014J\u0010\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001fH\u0014J\u0010\u0010 \u001a\u00020\u00152\b\u0010!\u001a\u0004\u0018\u00010\u000fJ\u000e\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u0011J \u0010$\u001a\u00020\u00152\u0016\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bH\u0016J\b\u0010&\u001a\u00020\u0015H\u0016J\u0010\u0010'\u001a\u00020\u00152\b\u0010!\u001a\u0004\u0018\u00010\u000fJ\u000e\u0010(\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u0011R\"\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u0006j\b\u0012\u0004\u0012\u00020\u000f`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0006j\b\u0012\u0004\u0012\u00020\u0011`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityDynamicDetailNewBinding;", "Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailActivityContract$IView;", "()V", "DynamicListTOItems", "Ljava/util/ArrayList;", "Lcom/zjwh/android_wh_physicalfitness/entity/dynamic/DynamicListTO;", "Lkotlin/collections/ArrayList;", "dynamic", "mAdapter2", "Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailActivity$ViewPager2Adapter;", "mPresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailActivityContract$IPresenter;", "onTouchListeners", "Lcom/zjwh/android_wh_physicalfitness/listener/MyOnTouchListener;", "touchList", "Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailActivity$OnTouchListener;", "videoFlag", "", "changeWindowColor", "", "dark", "dispatchTouchEvent", "ev", "Landroid/view/MotionEvent;", a.c, "initView", "onDestroy", "onSaveInstanceState", "outState", "Landroid/os/Bundle;", "registerMyOnTouchListener", "myOnTouchListener", "registerOnTouchListener", br.f.s, "showData", "list", "showExtraError", "unregisterMyOnTouchListener", "unregisterOnTouchListener", "Companion", "OnTouchListener", "ViewPager2Adapter", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class DynamicDetailActivity extends BaseActivity<ActivityDynamicDetailNewBinding> implements DynamicDetailActivityContract.IView {

    @NotNull
    public static final String EXTRA_DYNAMIC_ID = "dynamic_id";

    @NotNull
    public static final String EXTRA_DYNAMIC_LIST = "dynamic_list";

    @NotNull
    public static final String EXTRA_LAST_DYNAMIC_ID = "last_dynamic_id";

    @NotNull
    public static final String EXTRA_LAST_TIMESTAMP = "last_timestamp";

    @NotNull
    public static final String EXTRA_OFFSET = "offset";

    @NotNull
    public static final String EXTRA_PAGE_NUM = "EXTRA_page_num";

    @NotNull
    public static final String EXTRA_POSITION = "position";

    @NotNull
    public static final String EXTRA_REQUEST_TYPE = "request_type";

    @NotNull
    public static final String EXTRA_TOPIC_ID = "topic_id";

    @NotNull
    public static final String EXTRA_UID = "uid";
    public static final int VIEW_TYPE_AD = 2;
    public static final int VIEW_TYPE_IMAGE = 0;
    public static final int VIEW_TYPE_VIDEO = 1;

    @Nullable
    private DynamicListTO dynamic;

    @Nullable
    private ViewPager2Adapter mAdapter2;

    @Nullable
    private DynamicDetailActivityContract.IPresenter mPresenter;

    @Nullable
    private ArrayList<DynamicListTO> DynamicListTOItems = new ArrayList<>();

    @NotNull
    private final ArrayList<OnTouchListener> touchList = new ArrayList<>();

    @NotNull
    private final ArrayList<MyOnTouchListener> onTouchListeners = new ArrayList<>();
    private boolean videoFlag = true;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailActivity$OnTouchListener;", "", "onTouch", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnTouchListener {
        void onTouch();
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\t¢\u0006\u0002\u0010\nJ \u0010\u000b\u001a\u00020\f2\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tH\u0007J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016R\"\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailActivity$ViewPager2Adapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "fragment", "Landroidx/fragment/app/FragmentManager;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "dynamicList", "Ljava/util/ArrayList;", "Lcom/zjwh/android_wh_physicalfitness/entity/dynamic/DynamicListTO;", "Lkotlin/collections/ArrayList;", "(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/Lifecycle;Ljava/util/ArrayList;)V", "addItems", "", "createFragment", "Landroidx/fragment/app/Fragment;", "position", "", "getItemCount", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ViewPager2Adapter extends FragmentStateAdapter {

        @Nullable
        private final ArrayList<DynamicListTO> dynamicList;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewPager2Adapter(@NotNull FragmentManager fragment, @Nullable Lifecycle lifecycle, @Nullable ArrayList<DynamicListTO> arrayList) {
            super(fragment, lifecycle);
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNull(lifecycle);
            this.dynamicList = arrayList;
        }

        @SuppressLint({"NotifyDataSetChanged"})
        public final native void addItems(@NotNull ArrayList<DynamicListTO> dynamicList);

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
        @NotNull
        public native Fragment createFragment(int position);

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public native int getItemCount();
    }

    public final void changeWindowColor(boolean dark) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, android.app.Activity, android.view.Window.Callback
    public native boolean dispatchTouchEvent(@NotNull MotionEvent ev);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public void initData() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onDestroy();

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public native void onSaveInstanceState(@NotNull Bundle outState);

    public final native void registerMyOnTouchListener(@Nullable MyOnTouchListener myOnTouchListener);

    public final native void registerOnTouchListener(@NotNull OnTouchListener listener);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailActivityContract.IView
    public native void showData(@NotNull ArrayList<DynamicListTO> list);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailActivityContract.IView
    public native void showExtraError();

    public final native void unregisterMyOnTouchListener(@Nullable MyOnTouchListener myOnTouchListener);

    public final native void unregisterOnTouchListener(@NotNull OnTouchListener listener);
}
