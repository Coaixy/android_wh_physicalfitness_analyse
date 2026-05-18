package com.zjwh.android_wh_physicalfitness.mvi.indoor;

import android.content.Context;
import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.entity.HomePageInfo;
import com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity;
import com.zjwh.android_wh_physicalfitness.entity.homepage.SemesterInfo;
import com.zjwh.android_wh_physicalfitness.entity.sport.ExerciseRecordBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0002\u0010\u0005J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u001c\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00162\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\tH\u0016J\u0010\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\"H\u0016J\u0019\u0010#\u001a\u0004\u0018\u00010$2\b\u0010%\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0002\u0010&J\b\u0010'\u001a\u00020\tH\u0016J\b\u0010(\u001a\u00020\tH\u0016J\u0010\u0010)\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\tH\u0016J\u0010\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u0007H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRecordPImpl;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRecordContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRecordContract$IPresenter;", "view", "(Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRecordContract$IView;)V", "mCurSid", "", "mHasMore", "", "mList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/ExerciseRecordBean;", "mModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRecordContract$IModel;", "mPageNum", "mRequestType", "mSemesterBeginTime", "", "mSemesterEndTime", "mSemesterList", "Ljava/util/ArrayList;", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/SemesterInfo;", "Lkotlin/collections/ArrayList;", "mSid", "addSemesterData", "", "clickSingleSemester", "bean", "context", "Landroid/content/Context;", "getData", "needLoading", "getSemesterList", "", "getSportRecord", "Lcom/zjwh/android_wh_physicalfitness/entity/UploadFormatEntity;", "timestamp", "(Ljava/lang/Long;)Lcom/zjwh/android_wh_physicalfitness/entity/UploadFormatEntity;", "isFirstPage", "isHasMore", "refreshData", "setRequestType", "requestType", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExerciseRecordPImpl extends BasePImpl<ExerciseRecordContract.IView> implements ExerciseRecordContract.IPresenter {
    private int mCurSid;
    private boolean mHasMore;

    @NotNull
    private List<ExerciseRecordBean> mList;

    @NotNull
    private ExerciseRecordContract.IModel mModel;
    private int mPageNum;
    private int mRequestType;
    private long mSemesterBeginTime;
    private long mSemesterEndTime;

    @NotNull
    private final ArrayList<SemesterInfo> mSemesterList;
    private int mSid;

    /* JADX WARN: Multi-variable type inference failed */
    public ExerciseRecordPImpl(@NotNull ExerciseRecordContract.IView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.mPageNum = 1;
        this.mList = new ArrayList();
        this.mRequestType = 1;
        this.mSemesterList = new ArrayList<>();
        this.mView = view;
        this.mModel = new ExerciseRecordMImpl();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IPresenter
    public void addSemesterData() {
        List<SemesterInfo> semesterInfo;
        SemesterInfo semesterInfo2 = new SemesterInfo();
        semesterInfo2.setSname("当前选择");
        semesterInfo2.setViewType(1);
        this.mSemesterList.add(semesterInfo2);
        SemesterInfo semesterInfo3 = new SemesterInfo();
        semesterInfo3.setSname("更多选择");
        semesterInfo3.setViewType(1);
        this.mSemesterList.add(semesterInfo3);
        SemesterInfo semesterInfo4 = new SemesterInfo();
        semesterInfo4.setSid(0);
        semesterInfo4.setSname("累计汇总");
        semesterInfo4.setViewType(2);
        this.mSemesterList.add(semesterInfo4);
        SemesterInfo semesterInfo5 = new SemesterInfo();
        semesterInfo5.setSid(0);
        semesterInfo5.setSname("累计汇总");
        semesterInfo5.setViewType(2);
        HomePageInfo cacheHomePageInfo = CacheDataUtils.getCacheHomePageInfo();
        if (cacheHomePageInfo != null && (semesterInfo = cacheHomePageInfo.getSemesterInfo()) != null && semesterInfo.size() > 0) {
            SemesterInfo semesterInfo6 = semesterInfo.get(0);
            Intrinsics.checkNotNullExpressionValue(semesterInfo6, "get(...)");
            semesterInfo5 = semesterInfo6;
            this.mSid = semesterInfo5.getSid();
            this.mCurSid = semesterInfo5.getSid();
            this.mSemesterBeginTime = semesterInfo5.getStartDate();
            this.mSemesterEndTime = semesterInfo5.getEndDate();
            this.mSemesterList.addAll(semesterInfo);
        }
        this.mSemesterList.add(1, semesterInfo5);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IPresenter
    public void clickSingleSemester(@Nullable SemesterInfo bean, @Nullable Context context) {
        Intrinsics.checkNotNull(bean);
        this.mSemesterBeginTime = bean.getStartDate();
        this.mSemesterEndTime = bean.getEndDate();
        this.mSid = bean.getSid();
        this.mSemesterList.set(1, bean);
        T t = this.mView;
        Intrinsics.checkNotNull(t);
        ((ExerciseRecordContract.IView) t).clickSingleSemester();
        T t2 = this.mView;
        Intrinsics.checkNotNull(t2);
        ((ExerciseRecordContract.IView) t2).refreshDrawerData(this.mSemesterList);
        refreshData(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IPresenter
    public void getData(boolean needLoading) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pageNum", this.mPageNum);
        jSONObject.put("pageSize", 20);
        jSONObject.put("type", this.mRequestType);
        jSONObject.put("sid", this.mSid);
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        FlowKt.launchIn(commonApiManager.getIndoorRecordList(jSONObject2, new HttpCallback<List<? extends ExerciseRecordBean>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordPImpl$getData$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                int i;
                Object obj;
                Object obj2;
                i = ExerciseRecordPImpl.this.mPageNum;
                if (i == 1) {
                    obj2 = ((BasePImpl) ExerciseRecordPImpl.this).mView;
                    ExerciseRecordContract.IView iView = (ExerciseRecordContract.IView) obj2;
                    if (iView != null) {
                        if (message == null) {
                            message = "";
                        }
                        iView.showFirstError(message);
                        return;
                    }
                    return;
                }
                obj = ((BasePImpl) ExerciseRecordPImpl.this).mView;
                ExerciseRecordContract.IView iView2 = (ExerciseRecordContract.IView) obj;
                if (iView2 != null) {
                    if (message == null) {
                        message = "";
                    }
                    iView2.showMoreError(message);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                Object obj;
                Object obj2;
                obj = ((BasePImpl) ExerciseRecordPImpl.this).mView;
                ExerciseRecordContract.IView iView = (ExerciseRecordContract.IView) obj;
                if (iView != null) {
                    iView.dismissLoading();
                }
                obj2 = ((BasePImpl) ExerciseRecordPImpl.this).mView;
                ExerciseRecordContract.IView iView2 = (ExerciseRecordContract.IView) obj2;
                if (iView2 != null) {
                    iView2.setRefresh(false);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public /* bridge */ /* synthetic */ void onSuccess(List<? extends ExerciseRecordBean> list) {
                onSuccess2((List<ExerciseRecordBean>) list);
            }

            /* renamed from: onSuccess, reason: avoid collision after fix types in other method */
            public void onSuccess2(@Nullable List<ExerciseRecordBean> result) {
                Object obj;
                boolean z;
                ExerciseRecordContract.IModel iModel;
                List<ExerciseRecordBean> list;
                List list2;
                int i;
                Object obj2;
                int i2;
                Object obj3;
                List<ExerciseRecordBean> list3;
                List list4;
                if (result != null) {
                    ExerciseRecordPImpl exerciseRecordPImpl = ExerciseRecordPImpl.this;
                    List<ExerciseRecordBean> list5 = result;
                    if (!list5.isEmpty()) {
                        list4 = exerciseRecordPImpl.mList;
                        list4.addAll(list5);
                    }
                    exerciseRecordPImpl.mHasMore = (list5.isEmpty() ^ true) && result.size() >= 20;
                    iModel = exerciseRecordPImpl.mModel;
                    list = exerciseRecordPImpl.mList;
                    iModel.distinctData(list);
                    list2 = exerciseRecordPImpl.mList;
                    if (!list2.isEmpty()) {
                        obj3 = ((BasePImpl) exerciseRecordPImpl).mView;
                        ExerciseRecordContract.IView iView = (ExerciseRecordContract.IView) obj3;
                        if (iView != null) {
                            list3 = exerciseRecordPImpl.mList;
                            iView.showData(list3);
                        }
                    } else {
                        i = exerciseRecordPImpl.mPageNum;
                        if (i == 1) {
                            obj2 = ((BasePImpl) exerciseRecordPImpl).mView;
                            ExerciseRecordContract.IView iView2 = (ExerciseRecordContract.IView) obj2;
                            if (iView2 != null) {
                                iView2.showEmpty();
                            }
                        }
                    }
                    i2 = exerciseRecordPImpl.mPageNum;
                    exerciseRecordPImpl.mPageNum = i2 + 1;
                }
                obj = ((BasePImpl) ExerciseRecordPImpl.this).mView;
                ExerciseRecordContract.IView iView3 = (ExerciseRecordContract.IView) obj;
                if (iView3 != null) {
                    z = ExerciseRecordPImpl.this.mHasMore;
                    iView3.removeMoreItem(z);
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IPresenter
    @Nullable
    public List<SemesterInfo> getSemesterList() {
        return this.mSemesterList;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IPresenter
    @Nullable
    public UploadFormatEntity getSportRecord(@Nullable Long timestamp) {
        return this.mModel.getSportRecord(timestamp);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IPresenter
    public boolean isFirstPage() {
        return this.mPageNum == 1;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IPresenter
    /* renamed from: isHasMore, reason: from getter */
    public boolean getMHasMore() {
        return this.mHasMore;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IPresenter
    public void refreshData(final boolean needLoading) {
        ExerciseRecordContract.IView iView;
        this.mPageNum = 1;
        this.mList.clear();
        if (needLoading && (iView = (ExerciseRecordContract.IView) this.mView) != null) {
            iView.showLoading();
        }
        this.mModel.getLocalRecord(true, new ExerciseRecordContract.ExerciseRecordCallback() { // from class: com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordPImpl$refreshData$1
            @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.ExerciseRecordCallback
            public void onError(@NotNull String error) {
                Intrinsics.checkNotNullParameter(error, "error");
            }

            @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.ExerciseRecordCallback
            public void onFinish() {
            }

            @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.ExerciseRecordCallback
            public void onSuccess(@NotNull List<ExerciseRecordBean> list) {
                List list2;
                Intrinsics.checkNotNullParameter(list, "list");
                list2 = ExerciseRecordPImpl.this.mList;
                list2.addAll(list);
                ExerciseRecordPImpl.this.getData(needLoading);
            }
        });
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IPresenter
    public void setRequestType(int requestType) {
        this.mRequestType = requestType;
    }
}
