package com.zjwh.android_wh_physicalfitness.mvi.dynamic;

import android.content.Context;
import android.os.Bundle;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.entity.dynamic.DynamicListTO;
import com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailActivityContract;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0002\u0010\u0005J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\u0018\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tH\u0016J\b\u0010\u0019\u001a\u00020\rH\u0016J\u0012\u0010\u001a\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u001cH\u0016J\u0010\u0010\"\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\rH\u0016R\"\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailActivityPImpl;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailActivityContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailActivityContract$IPresenter;", "view", "(Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailActivityContract$IView;)V", "mDynamicList", "Ljava/util/ArrayList;", "Lcom/zjwh/android_wh_physicalfitness/entity/dynamic/DynamicListTO;", "Lkotlin/collections/ArrayList;", "mHasMore", "", "mLastDynamicId", "", "mLastTimestamp", "", "mOffset", "mPageNum", "mPosition", "mRequestType", "mTopicId", "mUId", "getDynamicList", "", "getItems", "getPosition", "initExtra", "bundle", "Landroid/os/Bundle;", "loadMoreData", "weakReference", "Landroid/content/Context;", "onSaveInstanceState", "outState", "setPosition", "position", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class DynamicDetailActivityPImpl extends BasePImpl<DynamicDetailActivityContract.IView> implements DynamicDetailActivityContract.IPresenter {

    @Nullable
    private ArrayList<DynamicListTO> mDynamicList;
    private boolean mHasMore;
    private int mLastDynamicId;
    private long mLastTimestamp;
    private int mOffset;
    private int mPageNum;
    private int mPosition;
    private int mRequestType;
    private int mTopicId;
    private int mUId;

    /* JADX WARN: Multi-variable type inference failed */
    public DynamicDetailActivityPImpl(@NotNull DynamicDetailActivityContract.IView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.mRequestType = 5;
        this.mPageNum = 1;
        this.mLastTimestamp = -1L;
        this.mView = view;
    }

    private final native void getDynamicList();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailActivityContract.IPresenter
    @NotNull
    public native ArrayList<DynamicListTO> getItems();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailActivityContract.IPresenter
    /* renamed from: getPosition, reason: from getter */
    public int getMPosition() {
        return this.mPosition;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailActivityContract.IPresenter
    public native void initExtra(@Nullable Bundle bundle);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailActivityContract.IPresenter
    public native void loadMoreData(@NotNull Context weakReference);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailActivityContract.IPresenter
    public native void onSaveInstanceState(@NotNull Bundle outState);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailActivityContract.IPresenter
    public void setPosition(int position) {
        this.mPosition = position;
    }
}
