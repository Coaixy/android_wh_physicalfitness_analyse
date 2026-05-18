package com.zjwh.android_wh_physicalfitness.mvi.sport.model;

import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.entity.database.FivePoint;
import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import com.zjwh.android_wh_physicalfitness.entity.response.PointAndPrize;
import com.zjwh.android_wh_physicalfitness.entity.sport.TargetItemBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.sw.map.entity.SWFixedPoint;
import com.zjwh.sw.map.entity.SWLatLng;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/model/RunRandomStartViewModel;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/model/RunStartViewModel;", "()V", "getTargetData", "", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/TargetItemBean;", "requestFivePoint", "", "needFinish", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunRandomStartViewModel extends RunStartViewModel {
    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunStartViewModel
    @NotNull
    public List<TargetItemBean> getTargetData() {
        List<TargetItemBean> targetData = super.getTargetData();
        targetData.add(new TargetItemBean(0, "经过两个普通点和必经点"));
        return targetData;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunStartViewModel
    public void requestFivePoint(final boolean needFinish) {
        AppExtendKt.log("获取随机跑开始" + getMValidLatLng());
        if (getMValidLatLng() == null) {
            return;
        }
        AppExtendKt.log("获取随机跑" + getMValidLatLng());
        String str = "/api/v560/get/1/distance/" + getMDistance();
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        MyLocation mValidLatLng = getMValidLatLng();
        Intrinsics.checkNotNull(mValidLatLng);
        double d = mValidLatLng.getgLng();
        MyLocation mValidLatLng2 = getMValidLatLng();
        Intrinsics.checkNotNull(mValidLatLng2);
        double d2 = mValidLatLng2.getgLat();
        int runUnId = Utils.getRunUnId();
        String uuid = Utils.getUUID();
        String mRunec = getMRunec();
        int runAreaId = getRunAreaId();
        int mDistance = getMDistance();
        HttpCallback<PointAndPrize> httpCallback = new HttpCallback<PointAndPrize>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunRandomStartViewModel$requestFivePoint$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                RunStartView mView = RunRandomStartViewModel.this.getMView();
                if (mView != null) {
                    if (message == null) {
                        message = "获取五个点失败";
                    }
                    mView.showFivePointError(message, needFinish);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable PointAndPrize result) {
                boolean z;
                if (result != null) {
                    RunRandomStartViewModel runRandomStartViewModel = RunRandomStartViewModel.this;
                    ArrayList arrayList = new ArrayList();
                    runRandomStartViewModel.getMFivePoints().clear();
                    runRandomStartViewModel.getMFivePoints().addAll(result.getPointsResModels());
                    ArrayList<FivePoint> mFivePoints = runRandomStartViewModel.getMFivePoints();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(mFivePoints, 10));
                    for (FivePoint fivePoint : mFivePoints) {
                        arrayList2.add(Boolean.valueOf(arrayList.add(new SWFixedPoint(fivePoint.getLat(), fivePoint.getLon(), fivePoint.getGlat(), fivePoint.getGlon(), fivePoint.getIsFixed(), fivePoint.getPosition(), fivePoint.getIsPass(), fivePoint.getPointName()))));
                    }
                    RunStartView mView = runRandomStartViewModel.getMView();
                    if (mView != null) {
                        MyLocation mValidLatLng3 = runRandomStartViewModel.getMValidLatLng();
                        Intrinsics.checkNotNull(mValidLatLng3);
                        double d3 = mValidLatLng3.getgLat();
                        MyLocation mValidLatLng4 = runRandomStartViewModel.getMValidLatLng();
                        Intrinsics.checkNotNull(mValidLatLng4);
                        double d4 = mValidLatLng4.getgLng();
                        MyLocation mValidLatLng5 = runRandomStartViewModel.getMValidLatLng();
                        double lat = mValidLatLng5 != null ? mValidLatLng5.getLat() : -1.0d;
                        MyLocation mValidLatLng6 = runRandomStartViewModel.getMValidLatLng();
                        z = true;
                        mView.showFivePoint(arrayList, new SWLatLng(d3, d4, lat, mValidLatLng6 != null ? mValidLatLng6.getLng() : -1.0d), 1);
                        RunRandomStartViewModel.this.setMIsValid(z);
                        CommonApiManager commonApiManager2 = CommonApiManager.INSTANCE;
                        final RunRandomStartViewModel runRandomStartViewModel2 = RunRandomStartViewModel.this;
                        commonApiManager2.getEmitSenseData(new Function2<String, Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunRandomStartViewModel$requestFivePoint$1$onSuccess$2
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(String str2, Integer num) {
                                invoke(str2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(@Nullable String str2, int i) {
                                try {
                                    CommonApiManager commonApiManager3 = CommonApiManager.INSTANCE;
                                    if (str2 == null) {
                                        str2 = "";
                                    }
                                    FlowKt.launchIn(commonApiManager3.getKeepReceipt(str2, 5, -1, null, i), ViewModelKt.getViewModelScope(RunRandomStartViewModel.this));
                                } catch (JSONException e) {
                                    e.printStackTrace();
                                }
                            }
                        });
                    }
                }
                z = true;
                RunRandomStartViewModel.this.setMIsValid(z);
                CommonApiManager commonApiManager22 = CommonApiManager.INSTANCE;
                final RunRandomStartViewModel runRandomStartViewModel22 = RunRandomStartViewModel.this;
                commonApiManager22.getEmitSenseData(new Function2<String, Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunRandomStartViewModel$requestFivePoint$1$onSuccess$2
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(String str2, Integer num) {
                        invoke(str2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(@Nullable String str2, int i) {
                        try {
                            CommonApiManager commonApiManager3 = CommonApiManager.INSTANCE;
                            if (str2 == null) {
                                str2 = "";
                            }
                            FlowKt.launchIn(commonApiManager3.getKeepReceipt(str2, 5, -1, null, i), ViewModelKt.getViewModelScope(RunRandomStartViewModel.this));
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                });
            }
        };
        Intrinsics.checkNotNull(uuid);
        FlowKt.launchIn(commonApiManager.requestFivePoint(d, d2, runUnId, uuid, mRunec, runAreaId, str, 2, mDistance, httpCallback), ViewModelKt.getViewModelScope(this));
    }
}
