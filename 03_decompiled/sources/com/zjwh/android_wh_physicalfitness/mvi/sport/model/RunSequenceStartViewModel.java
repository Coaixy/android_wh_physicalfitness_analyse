package com.zjwh.android_wh_physicalfitness.mvi.sport.model;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.entity.RunRuleModel;
import com.zjwh.android_wh_physicalfitness.entity.database.FivePoint;
import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import com.zjwh.android_wh_physicalfitness.entity.response.PointAndPrize;
import com.zjwh.android_wh_physicalfitness.entity.sport.TargetItemBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunSequenceStartViewModel;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import com.zjwh.map.gaode.GaoDeUtils;
import com.zjwh.sw.map.entity.SWFixedPoint;
import com.zjwh.sw.map.entity.SWLatLng;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010\u0006\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001#B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0002JH\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00062\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0002J~\u0010\u0011\u001a\u00020\n\"\u0004\b\u0000\u0010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\b2\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u0002H\u00120\u0004j\b\u0012\u0004\u0012\u0002H\u0012`\u00062,\u0010\u0015\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00120\u00040\u0004j\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u0002H\u00120\u0004j\b\u0012\u0004\u0012\u0002H\u0012`\u0006`\u00062\u0016\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u0002H\u00120\u0004j\b\u0012\u0004\u0012\u0002H\u0012`\u00062\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J*\u0010\u0019\u001a\u00020\u001a2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b2\b\b\u0002\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u001c\u001a\u00020\u001aH\u0002J\u000e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0016JL\u0010 \u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00120\u00040\u0004j\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u0002H\u00120\u0004j\b\u0012\u0004\u0012\u0002H\u0012`\u0006`\u0006\"\u0004\b\u0000\u0010\u00122\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u0002H\u00120\u0004j\b\u0012\u0004\u0012\u0002H\u0012`\u0006H\u0002J\u0010\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u000eH\u0016R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/model/RunSequenceStartViewModel;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/model/RunStartViewModel;", "()V", "mCalculateFivePoint", "Ljava/util/ArrayList;", "Lcom/zjwh/android_wh_physicalfitness/entity/database/FivePoint;", "Lkotlin/collections/ArrayList;", "mPointSize", "", "calculateRoute", "", "calculateRouteWrapper", "fivePoint", "isHighStrength", "", "maxDistance", "minDistance", "dfsAlgorithm", ExifInterface.GPS_DIRECTION_TRUE, "depth", "originArray", "resultArray", "track", "used", "", "getDistance", "", "", "result", "getTargetData", "", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/TargetItemBean;", "permute", "requestFivePoint", "needFinish", "PointDistance", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunSequenceStartViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunSequenceStartViewModel.kt\ncom/zjwh/android_wh_physicalfitness/mvi/sport/model/RunSequenceStartViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,243:1\n1855#2,2:244\n1002#2,2:246\n1855#2,2:248\n1#3:250\n*S KotlinDebug\n*F\n+ 1 RunSequenceStartViewModel.kt\ncom/zjwh/android_wh_physicalfitness/mvi/sport/model/RunSequenceStartViewModel\n*L\n127#1:244,2\n131#1:246,2\n153#1:248,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunSequenceStartViewModel extends RunStartViewModel {

    @NotNull
    private ArrayList<FivePoint> mCalculateFivePoint = new ArrayList<>();
    private int mPointSize;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\u0002\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0019\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/model/RunSequenceStartViewModel$PointDistance;", "", "distance", "", "fivePoint", "Ljava/util/ArrayList;", "Lcom/zjwh/android_wh_physicalfitness/entity/database/FivePoint;", "Lkotlin/collections/ArrayList;", "(DLjava/util/ArrayList;)V", "getDistance", "()D", "getFivePoint", "()Ljava/util/ArrayList;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class PointDistance {
        private final double distance;

        @NotNull
        private final ArrayList<FivePoint> fivePoint;

        public PointDistance(double d, @NotNull ArrayList<FivePoint> fivePoint) {
            Intrinsics.checkNotNullParameter(fivePoint, "fivePoint");
            this.distance = d;
            this.fivePoint = fivePoint;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PointDistance copy$default(PointDistance pointDistance, double d, ArrayList arrayList, int i, Object obj) {
            if ((i & 1) != 0) {
                d = pointDistance.distance;
            }
            if ((i & 2) != 0) {
                arrayList = pointDistance.fivePoint;
            }
            return pointDistance.copy(d, arrayList);
        }

        /* renamed from: component1, reason: from getter */
        public final double getDistance() {
            return this.distance;
        }

        @NotNull
        public final ArrayList<FivePoint> component2() {
            return this.fivePoint;
        }

        @NotNull
        public final PointDistance copy(double distance, @NotNull ArrayList<FivePoint> fivePoint) {
            Intrinsics.checkNotNullParameter(fivePoint, "fivePoint");
            return new PointDistance(distance, fivePoint);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PointDistance)) {
                return false;
            }
            PointDistance pointDistance = (PointDistance) other;
            return Double.compare(this.distance, pointDistance.distance) == 0 && Intrinsics.areEqual(this.fivePoint, pointDistance.fivePoint);
        }

        public final double getDistance() {
            return this.distance;
        }

        @NotNull
        public final ArrayList<FivePoint> getFivePoint() {
            return this.fivePoint;
        }

        public int hashCode() {
            return (Double.hashCode(this.distance) * 31) + this.fivePoint.hashCode();
        }

        @NotNull
        public String toString() {
            return "PointDistance(distance=" + this.distance + ", fivePoint=" + this.fivePoint + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void calculateRoute() throws Exception {
        RunRuleModel runRuleModel = CacheDataUtils.getRunRuleModel();
        ArrayList<FivePoint> calculateRouteWrapper = calculateRouteWrapper(this.mCalculateFivePoint, runRuleModel.getSequenceStrength() == 1, runRuleModel.getDayGoal(), runRuleModel.getMinDistance());
        this.mCalculateFivePoint = calculateRouteWrapper;
        int size = calculateRouteWrapper.size();
        for (int i = 0; i < size; i++) {
            FivePoint fivePoint = this.mCalculateFivePoint.get(i);
            Intrinsics.checkNotNullExpressionValue(fivePoint, "get(...)");
            fivePoint.setPosition(i);
        }
    }

    private final ArrayList<FivePoint> calculateRouteWrapper(ArrayList<FivePoint> fivePoint, boolean isHighStrength, int maxDistance, int minDistance) {
        float min;
        float f;
        ArrayList<ArrayList> permute = permute(fivePoint);
        ArrayList<PointDistance> arrayList = new ArrayList();
        for (ArrayList arrayList2 : permute) {
            arrayList.add(new PointDistance(getDistance$default(this, arrayList2, 0, 0.0d, 6, null), arrayList2));
        }
        if (arrayList.size() > 1) {
            CollectionsKt.sortWith(arrayList, new Comparator() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunSequenceStartViewModel$calculateRouteWrapper$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Double.valueOf(((RunSequenceStartViewModel.PointDistance) t).getDistance()), Double.valueOf(((RunSequenceStartViewModel.PointDistance) t2).getDistance()));
                }
            });
        }
        Log.e("Tag", arrayList.toString());
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        if (isHighStrength) {
            float f2 = maxDistance;
            f = 0.6f * f2;
            min = f2 * 1.0f;
        } else {
            float f3 = minDistance;
            float f4 = 0.8f * f3;
            min = maxDistance > 0 ? Math.min(f3 * 1.2f, maxDistance * 1.0f) : f3 * 1.2f;
            f = f4;
        }
        for (PointDistance pointDistance : arrayList) {
            if (pointDistance.getDistance() < f) {
                arrayList3.add(pointDistance);
            } else if (pointDistance.getDistance() > min) {
                arrayList4.add(pointDistance);
            } else {
                arrayList5.add(pointDistance);
            }
        }
        return arrayList5.isEmpty() ^ true ? ((PointDistance) CollectionsKt.random(arrayList5, Random.INSTANCE)).getFivePoint() : arrayList3.isEmpty() ^ true ? ((PointDistance) CollectionsKt.last((List) arrayList3)).getFivePoint() : arrayList4.isEmpty() ^ true ? ((PointDistance) CollectionsKt.first((List) arrayList4)).getFivePoint() : fivePoint;
    }

    private final <T> void dfsAlgorithm(int depth, ArrayList<T> originArray, ArrayList<ArrayList<T>> resultArray, ArrayList<T> track, boolean[] used) {
        if (depth == originArray.size()) {
            ArrayList<T> arrayList = new ArrayList<>();
            arrayList.addAll(track);
            resultArray.add(arrayList);
            return;
        }
        int size = originArray.size();
        for (int i = 0; i < size; i++) {
            if (!used[i]) {
                track.add(originArray.get(i));
                used[i] = true;
                dfsAlgorithm(depth + 1, originArray, resultArray, track, used);
                used[i] = false;
                CollectionsKt.removeLast(track);
            }
        }
    }

    public static /* synthetic */ void dfsAlgorithm$default(RunSequenceStartViewModel runSequenceStartViewModel, int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, boolean[] zArr, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        runSequenceStartViewModel.dfsAlgorithm(i, arrayList, arrayList2, arrayList3, zArr);
    }

    private final double getDistance(List<? extends FivePoint> fivePoint, int depth, double result) {
        if (depth == fivePoint.size() - 1) {
            return result;
        }
        FivePoint fivePoint2 = fivePoint.get(depth);
        int i = depth + 1;
        FivePoint fivePoint3 = fivePoint.get(i);
        return getDistance(fivePoint, i, result + GaoDeUtils.getDistance(fivePoint2.getGlat(), fivePoint2.getGlon(), fivePoint3.getGlat(), fivePoint3.getGlon()));
    }

    public static /* synthetic */ double getDistance$default(RunSequenceStartViewModel runSequenceStartViewModel, List list, int i, double d, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            d = 0.0d;
        }
        return runSequenceStartViewModel.getDistance(list, i, d);
    }

    private final <T> ArrayList<ArrayList<T>> permute(ArrayList<T> originArray) {
        ArrayList<ArrayList<T>> arrayList = new ArrayList<>();
        int size = originArray.size();
        if (size <= 0) {
            return arrayList;
        }
        if (size == 1) {
            arrayList.add(originArray);
            return arrayList;
        }
        dfsAlgorithm(0, originArray, arrayList, new ArrayList<>(), new boolean[size]);
        return arrayList;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunStartViewModel
    @NotNull
    public List<TargetItemBean> getTargetData() {
        List<TargetItemBean> targetData = super.getTargetData();
        targetData.add(new TargetItemBean(0, "按顺序通过点位"));
        return targetData;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunStartViewModel
    public void requestFivePoint(final boolean needFinish) {
        AppExtendKt.log("获取顺序跑开始" + getMValidLatLng());
        if (getMValidLatLng() == null) {
            return;
        }
        AppExtendKt.log("获取顺序跑" + getMValidLatLng());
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
        HttpCallback<PointAndPrize> httpCallback = new HttpCallback<PointAndPrize>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunSequenceStartViewModel$requestFivePoint$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                RunStartView mView = RunSequenceStartViewModel.this.getMView();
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
                ArrayList arrayList;
                ArrayList arrayList2;
                ArrayList arrayList3;
                if (result != null) {
                    RunSequenceStartViewModel runSequenceStartViewModel = RunSequenceStartViewModel.this;
                    ArrayList arrayList4 = new ArrayList();
                    runSequenceStartViewModel.getMFivePoints().clear();
                    runSequenceStartViewModel.getMFivePoints().addAll(result.getPointsResModels());
                    arrayList = runSequenceStartViewModel.mCalculateFivePoint;
                    arrayList.clear();
                    arrayList2 = runSequenceStartViewModel.mCalculateFivePoint;
                    arrayList2.addAll(result.getPointsResModels());
                    runSequenceStartViewModel.calculateRoute();
                    arrayList3 = runSequenceStartViewModel.mCalculateFivePoint;
                    ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                    for (Iterator it = arrayList3.iterator(); it.hasNext(); it = it) {
                        FivePoint fivePoint = (FivePoint) it.next();
                        arrayList5.add(Boolean.valueOf(arrayList4.add(new SWFixedPoint(fivePoint.getLat(), fivePoint.getLon(), fivePoint.getGlat(), fivePoint.getGlon(), fivePoint.getIsFixed(), fivePoint.getPosition(), fivePoint.getIsPass(), fivePoint.getPointName()))));
                    }
                    CollectionsKt.sort(runSequenceStartViewModel.getMFivePoints());
                    RunStartView mView = runSequenceStartViewModel.getMView();
                    if (mView != null) {
                        MyLocation mValidLatLng3 = runSequenceStartViewModel.getMValidLatLng();
                        Intrinsics.checkNotNull(mValidLatLng3);
                        double d3 = mValidLatLng3.getgLat();
                        MyLocation mValidLatLng4 = runSequenceStartViewModel.getMValidLatLng();
                        Intrinsics.checkNotNull(mValidLatLng4);
                        double d4 = mValidLatLng4.getgLng();
                        MyLocation mValidLatLng5 = runSequenceStartViewModel.getMValidLatLng();
                        double lat = mValidLatLng5 != null ? mValidLatLng5.getLat() : -1.0d;
                        MyLocation mValidLatLng6 = runSequenceStartViewModel.getMValidLatLng();
                        mView.showFivePoint(arrayList4, new SWLatLng(d3, d4, lat, mValidLatLng6 != null ? mValidLatLng6.getLng() : -1.0d), 3);
                    }
                } else {
                    RunStartView mView2 = RunSequenceStartViewModel.this.getMView();
                    if (mView2 != null) {
                        mView2.showFivePointError("获取五个点失败", needFinish);
                    }
                }
                RunSequenceStartViewModel.this.setMIsValid(true);
                CommonApiManager commonApiManager2 = CommonApiManager.INSTANCE;
                final RunSequenceStartViewModel runSequenceStartViewModel2 = RunSequenceStartViewModel.this;
                commonApiManager2.getEmitSenseData(new Function2<String, Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunSequenceStartViewModel$requestFivePoint$1$onSuccess$2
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
                            FlowKt.launchIn(commonApiManager3.getKeepReceipt(str2, 5, -1, null, i), ViewModelKt.getViewModelScope(RunSequenceStartViewModel.this));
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
