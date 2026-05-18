package com.zjwh.android_wh_physicalfitness.mvi.dynamic;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.viewbinding.ViewBinding;
import com.sw.emoji.EmoticonsKeyboard;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseFragment;
import com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailContract;
import com.zjwh.android_wh_physicalfitness.utils.KeyboardUtils;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.view.ImageBoxView;
import com.zjwh.android_wh_physicalfitness.view.recycler.HeaderAndFooterRecyclerViewAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b&\u0018\u0000 b*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u00020\u0004:\u0001bB\u0005¢\u0006\u0002\u0010\u0005J\u0010\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020\rH\u0016J\b\u0010O\u001a\u00020MH\u0016J\u0012\u0010P\u001a\u00020M2\b\u0010Q\u001a\u0004\u0018\u00010RH\u0016J\u0012\u0010S\u001a\u00020M2\b\u0010Q\u001a\u0004\u0018\u00010RH\u0016J\b\u0010T\u001a\u00020MH\u0016J\b\u0010U\u001a\u00020MH\u0016J\u0010\u0010V\u001a\u00020M2\u0006\u0010W\u001a\u00020RH\u0016J\u001a\u0010X\u001a\u00020M2\u0006\u0010Y\u001a\u00020Z2\b\u0010Q\u001a\u0004\u0018\u00010RH\u0016J\u0010\u0010[\u001a\u00020M2\u0006\u0010\\\u001a\u00020]H\u0016J\u0006\u0010^\u001a\u00020MJ \u0010_\u001a\u00020M2\u0006\u0010`\u001a\u00020]2\u0006\u0010\\\u001a\u00020]2\u0006\u0010a\u001a\u00020*H\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u000f\"\u0004\b \u0010\u0011R\u001a\u0010!\u001a\u00020\"X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010)\u001a\u00020*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001c\u0010/\u001a\u0004\u0018\u000100X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001c\u00105\u001a\u0004\u0018\u000106X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0010\u0010;\u001a\u0004\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010=\u001a\u00020>X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001a\u0010C\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u000f\"\u0004\bE\u0010\u0011R\u001c\u0010F\u001a\u0004\u0018\u000100X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u00102\"\u0004\bH\u00104R\u001c\u0010I\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u001b\"\u0004\bK\u0010\u001d¨\u0006c"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailFragment;", "VB", "Landroidx/viewbinding/ViewBinding;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseFragment;", "Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailContract$IView;", "()V", "mAvatarIv", "Lcom/zjwh/android_wh_physicalfitness/view/ImageBoxView;", "getMAvatarIv", "()Lcom/zjwh/android_wh_physicalfitness/view/ImageBoxView;", "setMAvatarIv", "(Lcom/zjwh/android_wh_physicalfitness/view/ImageBoxView;)V", "mCurBottom", "", "getMCurBottom", "()I", "setMCurBottom", "(I)V", "mHFAdapter", "Lcom/zjwh/android_wh_physicalfitness/view/recycler/HeaderAndFooterRecyclerViewAdapter;", "getMHFAdapter", "()Lcom/zjwh/android_wh_physicalfitness/view/recycler/HeaderAndFooterRecyclerViewAdapter;", "setMHFAdapter", "(Lcom/zjwh/android_wh_physicalfitness/view/recycler/HeaderAndFooterRecyclerViewAdapter;)V", "mIvSex", "Landroid/widget/ImageView;", "getMIvSex", "()Landroid/widget/ImageView;", "setMIvSex", "(Landroid/widget/ImageView;)V", "mKeyboardHeight", "getMKeyboardHeight", "setMKeyboardHeight", "mKeyboardLayout", "Lcom/sw/emoji/EmoticonsKeyboard;", "getMKeyboardLayout", "()Lcom/sw/emoji/EmoticonsKeyboard;", "setMKeyboardLayout", "(Lcom/sw/emoji/EmoticonsKeyboard;)V", "mLocalBroadcastManager", "Landroidx/localbroadcastmanager/content/LocalBroadcastManager;", "mNeedLikeList", "", "getMNeedLikeList", "()Z", "setMNeedLikeList", "(Z)V", "mNickName", "Landroid/widget/TextView;", "getMNickName", "()Landroid/widget/TextView;", "setMNickName", "(Landroid/widget/TextView;)V", "mPresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailContract$IPresenter;", "getMPresenter", "()Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailContract$IPresenter;", "setMPresenter", "(Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailContract$IPresenter;)V", "mReceiver", "Landroid/content/BroadcastReceiver;", "mScrolledY", "", "getMScrolledY", "()F", "setMScrolledY", "(F)V", "mSoftChangeHeight", "getMSoftChangeHeight", "setMSoftChangeHeight", "mSubTitle", "getMSubTitle", "setMSubTitle", "topImageBg", "getTopImageBg", "setTopImageBg", "changeConcernStatus", "", "interestStatus", "deleteSuccess", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onCreate", "onDestroy", "onResume", "onSaveInstanceState", "outState", "onViewCreated", "view", "Landroid/view/View;", "showError", "message", "", "showInput", "showSubmitDialog", "title", "needFinish", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public abstract class DynamicDetailFragment<VB extends ViewBinding> extends BaseFragment<VB> implements DynamicDetailContract.IView {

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

    @Nullable
    private ImageBoxView mAvatarIv;
    private int mCurBottom;

    @Nullable
    private HeaderAndFooterRecyclerViewAdapter mHFAdapter;

    @Nullable
    private ImageView mIvSex;
    private int mKeyboardHeight;
    public EmoticonsKeyboard mKeyboardLayout;

    @Nullable
    private LocalBroadcastManager mLocalBroadcastManager;
    private boolean mNeedLikeList = true;

    @Nullable
    private TextView mNickName;

    @Nullable
    private DynamicDetailContract.IPresenter mPresenter;

    @Nullable
    private BroadcastReceiver mReceiver;
    private float mScrolledY;
    private int mSoftChangeHeight;

    @Nullable
    private TextView mSubTitle;

    @Nullable
    private ImageView topImageBg;

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailContract.IView
    public void changeConcernStatus(int interestStatus) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailContract.IView
    public void deleteSuccess() {
        ToastUtil.showSuccessToast(getString(R.string.delete_success), true);
        requireActivity().finish();
    }

    @Nullable
    public final ImageBoxView getMAvatarIv() {
        return this.mAvatarIv;
    }

    public final int getMCurBottom() {
        return this.mCurBottom;
    }

    @Nullable
    public final HeaderAndFooterRecyclerViewAdapter getMHFAdapter() {
        return this.mHFAdapter;
    }

    @Nullable
    public final ImageView getMIvSex() {
        return this.mIvSex;
    }

    public final int getMKeyboardHeight() {
        return this.mKeyboardHeight;
    }

    @NotNull
    public final EmoticonsKeyboard getMKeyboardLayout() {
        EmoticonsKeyboard emoticonsKeyboard = this.mKeyboardLayout;
        if (emoticonsKeyboard != null) {
            return emoticonsKeyboard;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mKeyboardLayout");
        return null;
    }

    public final boolean getMNeedLikeList() {
        return this.mNeedLikeList;
    }

    @Nullable
    public final TextView getMNickName() {
        return this.mNickName;
    }

    @Nullable
    public final DynamicDetailContract.IPresenter getMPresenter() {
        return this.mPresenter;
    }

    public final float getMScrolledY() {
        return this.mScrolledY;
    }

    public final int getMSoftChangeHeight() {
        return this.mSoftChangeHeight;
    }

    @Nullable
    public final TextView getMSubTitle() {
        return this.mSubTitle;
    }

    @Nullable
    public final ImageView getTopImageBg() {
        return this.topImageBg;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        DynamicDetailPImpl dynamicDetailPImpl = new DynamicDetailPImpl(this);
        this.mPresenter = dynamicDetailPImpl;
        if (savedInstanceState == null) {
            savedInstanceState = getArguments();
        }
        dynamicDetailPImpl.initExtra(savedInstanceState);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        LocalBroadcastManager localBroadcastManager = this.mLocalBroadcastManager;
        if (localBroadcastManager != null && this.mReceiver != null) {
            Intrinsics.checkNotNull(localBroadcastManager);
            BroadcastReceiver broadcastReceiver = this.mReceiver;
            Intrinsics.checkNotNull(broadcastReceiver);
            localBroadcastManager.unregisterReceiver(broadcastReceiver);
            this.mLocalBroadcastManager = null;
        }
        DynamicDetailContract.IPresenter iPresenter = this.mPresenter;
        if (iPresenter != null) {
            iPresenter.onDestroy();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        DynamicDetailContract.IPresenter iPresenter = this.mPresenter;
        if (iPresenter != null) {
            iPresenter.onResume();
        }
        if (getIsViewCreated()) {
            DynamicDetailContract.IPresenter iPresenter2 = this.mPresenter;
            if (iPresenter2 != null) {
                Context requireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                iPresenter2.getDetail(requireContext, this.mNeedLikeList);
            }
            setViewCreated(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        DynamicDetailContract.IPresenter iPresenter = this.mPresenter;
        if (iPresenter != null) {
            iPresenter.onSaveInstanceState(outState);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
    }

    public final void setMAvatarIv(@Nullable ImageBoxView imageBoxView) {
        this.mAvatarIv = imageBoxView;
    }

    public final void setMCurBottom(int i) {
        this.mCurBottom = i;
    }

    public final void setMHFAdapter(@Nullable HeaderAndFooterRecyclerViewAdapter headerAndFooterRecyclerViewAdapter) {
        this.mHFAdapter = headerAndFooterRecyclerViewAdapter;
    }

    public final void setMIvSex(@Nullable ImageView imageView) {
        this.mIvSex = imageView;
    }

    public final void setMKeyboardHeight(int i) {
        this.mKeyboardHeight = i;
    }

    public final void setMKeyboardLayout(@NotNull EmoticonsKeyboard emoticonsKeyboard) {
        Intrinsics.checkNotNullParameter(emoticonsKeyboard, "<set-?>");
        this.mKeyboardLayout = emoticonsKeyboard;
    }

    public final void setMNeedLikeList(boolean z) {
        this.mNeedLikeList = z;
    }

    public final void setMNickName(@Nullable TextView textView) {
        this.mNickName = textView;
    }

    public final void setMPresenter(@Nullable DynamicDetailContract.IPresenter iPresenter) {
        this.mPresenter = iPresenter;
    }

    public final void setMScrolledY(float f) {
        this.mScrolledY = f;
    }

    public final void setMSoftChangeHeight(int i) {
        this.mSoftChangeHeight = i;
    }

    public final void setMSubTitle(@Nullable TextView textView) {
        this.mSubTitle = textView;
    }

    public final void setTopImageBg(@Nullable ImageView imageView) {
        this.topImageBg = imageView;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailContract.IView
    public void showError(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        hasExist();
    }

    public final void showInput() {
        if (this.mKeyboardLayout == null || getMKeyboardLayout().getEditText().hasFocus()) {
            return;
        }
        getMKeyboardLayout().getEditText().requestFocus();
        KeyboardUtils.hideOrShowKeyboard(getMKeyboardLayout().getEditText());
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailContract.IView
    public void showSubmitDialog(@NotNull String title, @NotNull String message, boolean needFinish) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        hasExist();
    }
}
