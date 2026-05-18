package com.zjwh.android_wh_physicalfitness.mvi.me.viewmode;

import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.entity.AttendanceListBean;
import com.zjwh.android_wh_physicalfitness.entity.BluetoothTabBean;
import com.zjwh.android_wh_physicalfitness.entity.HomePageInfo;
import com.zjwh.android_wh_physicalfitness.entity.homepage.SemesterInfo;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceListContract;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003B\u000f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000fH\u0016J\u0018\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007H\u0016J\b\u0010\u001b\u001a\u00020\u0007H\u0016J\b\u0010\u001c\u001a\u00020\u0007H\u0016J\u0010\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0007H\u0016J\b\u0010\u001e\u001a\u00020\u0016H\u0016J\b\u0010\u001f\u001a\u00020\u0016H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/AttendanceListPImpl;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/AttendanceListContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/AttendanceListContract$IPresenter;", "view", "(Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/AttendanceListContract$IView;)V", "mCurSId", "", "mHasMoreItems", "", "mItems", "", "Lcom/zjwh/android_wh_physicalfitness/entity/AttendanceListBean;", "mPageNum", "mSemesterInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/SemesterInfo;", "getMSemesterInfo", "()Ljava/util/List;", "setMSemesterInfo", "(Ljava/util/List;)V", "mStatus", "changeSemester", "", "bean", "getList", "status", "sId", "getSId", "getStatus", "getTabData", "initSemesterData", "loadMore", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AttendanceListPImpl extends BasePImpl<AttendanceListContract.IView> implements AttendanceListContract.IPresenter {
    private int mCurSId;
    private boolean mHasMoreItems;
    private int mStatus;

    @Nullable
    private List<AttendanceListBean> mItems = new ArrayList();

    @NotNull
    private List<SemesterInfo> mSemesterInfo = new ArrayList();
    private int mPageNum = 1;

    /* JADX WARN: Multi-variable type inference failed */
    public AttendanceListPImpl(@Nullable AttendanceListContract.IView iView) {
        this.mView = iView;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceListContract.IPresenter
    public void changeSemester(@NotNull SemesterInfo bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        this.mSemesterInfo.remove(1);
        this.mSemesterInfo.add(1, bean);
        T t = this.mView;
        Intrinsics.checkNotNull(t);
        ((AttendanceListContract.IView) t).notifySemesterView(this.mSemesterInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceListContract.IPresenter
    public void getList(final int status, final int sId) {
        if (status != this.mStatus || sId != this.mCurSId) {
            this.mPageNum = 1;
        }
        T t = this.mView;
        Intrinsics.checkNotNull(t);
        ((AttendanceListContract.IView) t).showLoadingDialog();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sid", sId);
            jSONObject.put("pageNum", this.mPageNum);
            jSONObject.put("pageSize", 20);
            jSONObject.put("status", status);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        FlowKt.launchIn(commonApiManager.getSignInRecordList(jSONObject2, new HttpCallback<List<? extends AttendanceListBean>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceListPImpl$getList$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                int i;
                Object obj;
                Object obj2;
                i = AttendanceListPImpl.this.mPageNum;
                if (i == 1) {
                    obj2 = ((BasePImpl) AttendanceListPImpl.this).mView;
                    Intrinsics.checkNotNull(obj2);
                    AttendanceListContract.IView iView = (AttendanceListContract.IView) obj2;
                    if (message == null) {
                        message = "加载失败";
                    }
                    iView.showFirstError(message, status, sId);
                    return;
                }
                obj = ((BasePImpl) AttendanceListPImpl.this).mView;
                Intrinsics.checkNotNull(obj);
                AttendanceListContract.IView iView2 = (AttendanceListContract.IView) obj;
                if (message == null) {
                    message = "暂无更多数据";
                }
                iView2.showMoreError(message, status, sId);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                Object obj;
                obj = ((BasePImpl) AttendanceListPImpl.this).mView;
                Intrinsics.checkNotNull(obj);
                ((AttendanceListContract.IView) obj).dismissLoadingDialog();
                AttendanceListPImpl.this.mStatus = status;
                AttendanceListPImpl.this.mCurSId = sId;
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable List<? extends AttendanceListBean> result) {
                List list;
                Object obj;
                Object obj2;
                boolean z;
                int i;
                List list2;
                List list3;
                Object obj3;
                int i2;
                Object obj4;
                Object obj5;
                if (result != null) {
                    i = AttendanceListPImpl.this.mPageNum;
                    if (i != 1) {
                        list2 = AttendanceListPImpl.this.mItems;
                        if (list2 == null) {
                            AttendanceListPImpl.this.mItems = new ArrayList();
                        }
                        list3 = AttendanceListPImpl.this.mItems;
                        Intrinsics.checkNotNull(list3);
                        list3.addAll(result);
                        obj3 = ((BasePImpl) AttendanceListPImpl.this).mView;
                        AttendanceListContract.IView iView = (AttendanceListContract.IView) obj3;
                        if (iView != null) {
                            iView.showAttendanceList(false, result);
                        }
                    } else if (!result.isEmpty()) {
                        obj5 = ((BasePImpl) AttendanceListPImpl.this).mView;
                        AttendanceListContract.IView iView2 = (AttendanceListContract.IView) obj5;
                        if (iView2 != null) {
                            iView2.showAttendanceList(true, result);
                        }
                    } else {
                        obj4 = ((BasePImpl) AttendanceListPImpl.this).mView;
                        AttendanceListContract.IView iView3 = (AttendanceListContract.IView) obj4;
                        if (iView3 != null) {
                            iView3.showEmpty();
                        }
                    }
                    AttendanceListPImpl attendanceListPImpl = AttendanceListPImpl.this;
                    i2 = attendanceListPImpl.mPageNum;
                    attendanceListPImpl.mPageNum = i2 + 1;
                    AttendanceListPImpl.this.mHasMoreItems = result.size() >= 20;
                } else {
                    list = AttendanceListPImpl.this.mItems;
                    Intrinsics.checkNotNull(list);
                    if (list.size() <= 0) {
                        obj = ((BasePImpl) AttendanceListPImpl.this).mView;
                        AttendanceListContract.IView iView4 = (AttendanceListContract.IView) obj;
                        if (iView4 != null) {
                            iView4.showEmpty();
                            return;
                        }
                        return;
                    }
                }
                obj2 = ((BasePImpl) AttendanceListPImpl.this).mView;
                AttendanceListContract.IView iView5 = (AttendanceListContract.IView) obj2;
                if (iView5 != null) {
                    z = AttendanceListPImpl.this.mHasMoreItems;
                    iView5.removeMoreItem(z);
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @NotNull
    public final List<SemesterInfo> getMSemesterInfo() {
        return this.mSemesterInfo;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceListContract.IPresenter
    /* renamed from: getSId, reason: from getter */
    public int getMCurSId() {
        return this.mCurSId;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceListContract.IPresenter
    /* renamed from: getStatus, reason: from getter */
    public int getMStatus() {
        return this.mStatus;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceListContract.IPresenter
    public void getTabData(int sId) {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getSignInRecordTab(String.valueOf(sId), new HttpCallback<BluetoothTabBean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceListPImpl$getTabData$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                Object obj;
                obj = ((BasePImpl) AttendanceListPImpl.this).mView;
                AttendanceListContract.IView iView = (AttendanceListContract.IView) obj;
                if (iView != null) {
                    iView.changeTabView(0, 0, "");
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable BluetoothTabBean result) {
                Object obj;
                Object obj2;
                if (result != null) {
                    obj2 = ((BasePImpl) AttendanceListPImpl.this).mView;
                    AttendanceListContract.IView iView = (AttendanceListContract.IView) obj2;
                    if (iView != null) {
                        iView.changeTabView(result.getInvalidTab(), result.getTotalTab(), result.getFinishedTab());
                        return;
                    }
                    return;
                }
                obj = ((BasePImpl) AttendanceListPImpl.this).mView;
                AttendanceListContract.IView iView2 = (AttendanceListContract.IView) obj;
                if (iView2 != null) {
                    iView2.changeTabView(0, 0, "");
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceListContract.IPresenter
    public void initSemesterData() {
        List<SemesterInfo> semesterInfo;
        HomePageInfo cacheHomePageInfo = CacheDataUtils.getCacheHomePageInfo();
        if (cacheHomePageInfo == null || (semesterInfo = cacheHomePageInfo.getSemesterInfo()) == null || semesterInfo.size() <= 0) {
            return;
        }
        SemesterInfo semesterInfo2 = new SemesterInfo();
        semesterInfo2.setSname("当前选择");
        semesterInfo2.setViewType(1);
        this.mSemesterInfo.add(0, semesterInfo2);
        SemesterInfo semesterInfo3 = semesterInfo.get(0);
        this.mCurSId = semesterInfo3.getSid();
        SemesterInfo semesterInfo4 = new SemesterInfo();
        semesterInfo4.setSid(semesterInfo3.getSid());
        semesterInfo4.setSname(semesterInfo3.getSname());
        semesterInfo4.setStartDate(semesterInfo3.getStartDate());
        semesterInfo4.setEndDate(semesterInfo3.getEndDate());
        semesterInfo4.setViewType(2);
        this.mSemesterInfo.add(1, semesterInfo4);
        SemesterInfo semesterInfo5 = new SemesterInfo();
        semesterInfo5.setSname("更多选择");
        semesterInfo5.setViewType(1);
        this.mSemesterInfo.add(2, semesterInfo5);
        this.mSemesterInfo.addAll(semesterInfo);
        T t = this.mView;
        Intrinsics.checkNotNull(t);
        ((AttendanceListContract.IView) t).initSemesterView(this.mSemesterInfo);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceListContract.IPresenter
    public void loadMore() {
        if (!this.mHasMoreItems || this.mPageNum == 1) {
            return;
        }
        getList(this.mStatus, this.mCurSId);
        T t = this.mView;
        Intrinsics.checkNotNull(t);
        ((AttendanceListContract.IView) t).showMoreItem();
    }

    public final void setMSemesterInfo(@NotNull List<SemesterInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mSemesterInfo = list;
    }
}
