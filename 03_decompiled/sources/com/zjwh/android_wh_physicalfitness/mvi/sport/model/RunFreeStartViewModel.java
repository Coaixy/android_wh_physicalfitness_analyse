package com.zjwh.android_wh_physicalfitness.mvi.sport.model;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.amap.api.maps.model.LatLng;
import com.byazt.pw.BaseConstants;
import com.hihonor.adsdk.base.g.j.e.a;
import com.umeng.analytics.pro.f;
import com.zjwh.android_wh_physicalfitness.config.SpKey;
import com.zjwh.android_wh_physicalfitness.entity.RunAreaModels;
import com.zjwh.android_wh_physicalfitness.entity.RunRuleModel;
import com.zjwh.android_wh_physicalfitness.entity.ValidTime;
import com.zjwh.android_wh_physicalfitness.entity.database.FivePoint;
import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import com.zjwh.android_wh_physicalfitness.entity.sport.GeoFenceBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.GeoFencesBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.GeoFencesPointBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.TargetItemBean;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.location.LocationData;
import com.zjwh.android_wh_physicalfitness.utils.location.LocationManager;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import com.zjwh.map.gaode.GaoDeUtils;
import com.zjwh.sw.map.entity.SWLatLng;
import com.zjwh.sw.sport.SportJniUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010=\u001a\b\u0012\u0004\u0012\u00020?0>2\b\u0010@\u001a\u0004\u0018\u00010A2\u0006\u0010B\u001a\u00020CH\u0002J\u0006\u0010D\u001a\u00020\u0004J\u000e\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\u0006J\b\u0010H\u001a\u0004\u0018\u00010\bJ\b\u0010I\u001a\u0004\u0018\u000102J\b\u0010J\u001a\u0004\u0018\u000108J\f\u0010K\u001a\b\u0012\u0004\u0012\u00020M0LJ\u0010\u0010N\u001a\u00020F2\u0006\u0010O\u001a\u00020PH\u0002Jº\u0001\u0010Q\u001a\u00020F2\u0006\u0010R\u001a\u00020\u00062\u0006\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00020T2\b\u0010V\u001a\u0004\u0018\u00010\b2\u0006\u0010W\u001a\u00020\u00062\u0006\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020\u00042\u0006\u0010[\u001a\u00020T2\u0006\u0010\\\u001a\u00020Y2\u0006\u0010]\u001a\u00020\u00062\u0006\u0010^\u001a\u00020Y2\u0006\u0010_\u001a\u00020T2\u0006\u0010`\u001a\u00020T2\u0006\u0010a\u001a\u00020\u00062\b\u0010b\u001a\u0004\u0018\u00010\b2\u0006\u0010c\u001a\u00020\u00062\b\u0010d\u001a\u0004\u0018\u00010\b2\b\u0010e\u001a\u0004\u0018\u00010\b2\b\u0010f\u001a\u0004\u0018\u00010\b2\u0006\u0010g\u001a\u00020\u00062\u0006\u0010h\u001a\u00020TH\u0002J\u0010\u0010i\u001a\u00020F2\b\u0010j\u001a\u0004\u0018\u00010kJ\u000e\u0010l\u001a\u00020F2\u0006\u0010m\u001a\u00020\nJ\u0010\u0010n\u001a\u00020\u00042\u0006\u0010o\u001a\u00020\u0013H\u0002J\u0006\u0010p\u001a\u00020\u0004JD\u0010p\u001a\u00020\u00042,\u0010q\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0012j\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00130\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u0014`\u00142\u0006\u0010r\u001a\u00020T2\u0006\u0010s\u001a\u00020TJ\u0006\u0010t\u001a\u00020\u0004J@\u0010u\u001a\u00020F2\u0006\u0010v\u001a\u00020\u00062\u0006\u0010w\u001a\u00020\u00042\u0006\u0010x\u001a\u00020\u00062\b\u0010y\u001a\u0004\u0018\u00010\b2\u0016\b\u0002\u0010z\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020F\u0018\u00010{J\u0006\u0010|\u001a\u00020FJ\u000e\u0010}\u001a\u00020F2\u0006\u0010~\u001a\u00020kJ\u000f\u0010\u007f\u001a\u00020F2\u0007\u0010\u0080\u0001\u001a\u00020\u0004J\u0019\u0010\u0081\u0001\u001a\n\u0012\u0004\u0012\u00020?\u0018\u00010>2\u0006\u0010G\u001a\u00020\u0006H\u0002J\u000f\u0010\u0082\u0001\u001a\u00020F2\u0006\u0010\u0003\u001a\u00020\u0004J\u000f\u0010\u0083\u0001\u001a\u00020F2\u0006\u0010\u0005\u001a\u00020\u0006J\u0011\u0010\u0084\u0001\u001a\u00020F2\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u0010\u0010\u0085\u0001\u001a\u00020F2\u0007\u0010\u0086\u0001\u001a\u00020\u0004J\u000f\u0010\u0087\u0001\u001a\u00020F2\u0006\u00109\u001a\u00020\u0006J\u0018\u0010\u0088\u0001\u001a\u00020F2\u0007\u0010\u0089\u0001\u001a\u0002082\u0006\u0010m\u001a\u00020\nJ\u000f\u0010\u008a\u0001\u001a\u00020F2\u0006\u0010<\u001a\u00020\u0004J\u0007\u0010\u008b\u0001\u001a\u00020FJ\u0007\u0010\u008c\u0001\u001a\u00020FR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\u0006X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R>\u0010\u0011\u001a2\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00130\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u00140\u0012j\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00130\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u0014`\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0012j\b\u0012\u0004\u0012\u00020\u0016`\u0014X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u0004X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0010\u0010 \u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010'\u001a\u00020\bX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u000e\u0010,\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010-\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b.\u0010\u000eR\u001c\u00101\u001a\u0004\u0018\u000102X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u0010\u00107\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00109\u001a\u00020\u0006X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u000e\"\u0004\b;\u0010\u0010R\u000e\u0010<\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u008d\u0001"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/model/RunFreeStartViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "checkStatus", "", "failureReason", "", "imageUrl", "", "mContext", "Landroid/content/Context;", "mCount", "mDistance", "getMDistance", "()I", "setMDistance", "(I)V", "mFences", "Ljava/util/ArrayList;", "Lcom/zjwh/sw/map/entity/SWLatLng;", "Lkotlin/collections/ArrayList;", "mFivePoints", "Lcom/zjwh/android_wh_physicalfitness/entity/database/FivePoint;", "getMFivePoints", "()Ljava/util/ArrayList;", "setMFivePoints", "(Ljava/util/ArrayList;)V", "mIsValid", "getMIsValid", "()Z", "setMIsValid", "(Z)V", "mLastLatLng", "mLocationManager", "Lcom/zjwh/android_wh_physicalfitness/utils/location/LocationManager;", "mPoint", "mPolicy", "mRunRuleModel", "Lcom/zjwh/android_wh_physicalfitness/entity/RunRuleModel;", "mRunec", "getMRunec", "()Ljava/lang/String;", "setMRunec", "(Ljava/lang/String;)V", "mRunes", "mUId", "getMUId", "mUId$delegate", "Lkotlin/Lazy;", "mValidLatLng", "Lcom/zjwh/android_wh_physicalfitness/entity/database/MyLocation;", "getMValidLatLng", "()Lcom/zjwh/android_wh_physicalfitness/entity/database/MyLocation;", "setMValidLatLng", "(Lcom/zjwh/android_wh_physicalfitness/entity/database/MyLocation;)V", "mView", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/model/RunStartView;", "runAreaId", "getRunAreaId", "setRunAreaId", "serverCheckStatus", "filterGeoFences", "", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/GeoFencesBean;", "geoFence", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/GeoFenceBean;", "runAreaModels", "Lcom/zjwh/android_wh_physicalfitness/entity/RunAreaModels;", "getCheckStatus", "getGeoFence", "", "selectedPoint", "getImageUrl", "getLastLatLng", "getRunStartView", "getTargetData", "", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/TargetItemBean;", "handleLocationData", "locationData", "Lcom/zjwh/android_wh_physicalfitness/utils/location/LocationData;", "handleRunData", a.Q0, "gLat", "", "gLng", "getTime", "locType", "radius", "", "isGPSLocation", "bdAltitude", "bdDirection", "bdGpsStatus", "bdSpeed", "bLat", "bLng", "userIndoorState", "provider", "mockGpsStrategy", "realAddress", "locationId", "coorType", "mockGpsProbability", "disToRealLocation", "initExtra", BaseConstants.EVENT_LABEL_EXTRA, "Landroid/os/Bundle;", "initLocation", "context", "isEquals", "curLatLng", "isInFences", "list", f.C, "lon", "isSequence", "jump2Sport", "type", "faceEnable", "faceVerifyType", "alipayUuid", "jump2SportComplete", "Lkotlin/Function1;", "onDestroy", "onSaveInstanceState", "outState", "requestFivePoint", "needFinish", "requestGeoFence", "setCheckStatus", "setFailureReason", "setImageUrl", "setLocationPoint", "points", "setRunAreaIdInternal", "setRunStartView", "view", "setServerCheckStatus", "startLocation", "stopLocation", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunFreeStartViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunFreeStartViewModel.kt\ncom/zjwh/android_wh_physicalfitness/mvi/sport/model/RunFreeStartViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,445:1\n1549#2:446\n1620#2,2:447\n1549#2:449\n1620#2,3:450\n1622#2:453\n1194#2,2:454\n1222#2,4:456\n1603#2,9:460\n1855#2:469\n1856#2:471\n1612#2:472\n1#3:470\n*S KotlinDebug\n*F\n+ 1 RunFreeStartViewModel.kt\ncom/zjwh/android_wh_physicalfitness/mvi/sport/model/RunFreeStartViewModel\n*L\n189#1:446\n189#1:447,2\n191#1:449\n191#1:450,3\n189#1:453\n417#1:454,2\n417#1:456,4\n420#1:460,9\n420#1:469\n420#1:471\n420#1:472\n420#1:470\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunFreeStartViewModel extends ViewModel {
    private boolean checkStatus;
    private int failureReason;
    private Context mContext;
    private int mCount;
    private int mDistance;
    private boolean mIsValid;

    @Nullable
    private SWLatLng mLastLatLng;

    @Nullable
    private RunRuleModel mRunRuleModel;

    @Nullable
    private MyLocation mValidLatLng;

    @Nullable
    private RunStartView mView;
    private boolean serverCheckStatus;

    @NotNull
    private String mRunec = "";

    @NotNull
    private ArrayList<FivePoint> mFivePoints = new ArrayList<>();
    private int mPolicy = -1;

    @NotNull
    private String mRunes = "";

    @NotNull
    private final LocationManager mLocationManager = LocationManager.INSTANCE.getInstance();

    /* renamed from: mUId$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mUId = LazyKt.lazy(new Function0<Integer>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunFreeStartViewModel$mUId$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Integer invoke() {
            return Integer.valueOf(UserManager.getInstance().getUId());
        }
    });

    @NotNull
    private final ArrayList<ArrayList<SWLatLng>> mFences = new ArrayList<>();
    private boolean mPoint = true;

    @Nullable
    private String imageUrl = "";
    private int runAreaId = -1;

    public RunFreeStartViewModel() {
        RunRuleModel runRuleModel = CacheDataUtils.getRunRuleModel();
        this.mRunRuleModel = runRuleModel;
        if (runRuleModel != null) {
            this.mDistance = runRuleModel != null ? runRuleModel.getMinDistance() : 2;
        }
    }

    private final List<GeoFencesBean> filterGeoFences(GeoFenceBean geoFence, RunAreaModels runAreaModels) {
        List<GeoFencesBean> geoFences;
        if (geoFence == null || (geoFences = geoFence.getGeoFences()) == null || geoFences.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        List<GeoFencesBean> geoFences2 = geoFence.getGeoFences();
        Intrinsics.checkNotNullExpressionValue(geoFences2, "getGeoFences(...)");
        List<GeoFencesBean> list = geoFences2;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(Integer.valueOf(((GeoFencesBean) obj).getId()), obj);
        }
        List<Integer> fenceIds = runAreaModels.getFenceIds();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = fenceIds.iterator();
        while (it.hasNext()) {
            GeoFencesBean geoFencesBean = (GeoFencesBean) linkedHashMap.get(Integer.valueOf(((Number) it.next()).intValue()));
            if (geoFencesBean != null) {
                arrayList.add(geoFencesBean);
            }
        }
        return arrayList;
    }

    private final int getMUId() {
        return ((Number) this.mUId.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleLocationData(LocationData locationData) {
        handleRunData(locationData.getCount(), locationData.getGLat(), locationData.getGLng(), locationData.getGetTime(), locationData.getLocType(), locationData.getRadius(), locationData.isGPSLocation(), locationData.getBdAltitude(), locationData.getBdDirection(), locationData.getBdGpsStatus(), locationData.getBdSpeed(), locationData.getBLat(), locationData.getBLng(), locationData.getUserIndoorState(), locationData.getProvider(), locationData.getMockGpsStrategy(), locationData.getRealAddress(), locationData.getLocationId(), locationData.getCoorType(), locationData.getMockGpsProbability(), locationData.getDisToRealLocation());
    }

    private final void handleRunData(int count, double gLat, double gLng, String getTime, int locType, float radius, boolean isGPSLocation, double bdAltitude, float bdDirection, int bdGpsStatus, float bdSpeed, double bLat, double bLng, int userIndoorState, String provider, int mockGpsStrategy, String realAddress, String locationId, String coorType, int mockGpsProbability, double disToRealLocation) {
        int i;
        Context context = this.mContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        if (Utils.isNetworkConnected(context)) {
            RunStartView runStartView = this.mView;
            if (runStartView != null) {
                runStartView.setMyLocation(gLat, gLng, bdDirection);
            }
            SWLatLng sWLatLng = new SWLatLng(gLat, gLng, bLat, bLng);
            Log.i("vivoTag", "bdGpsStatus: " + bdGpsStatus + ", bdSpeed : " + bdSpeed + ", count :" + count + ", radius : " + radius + ", isGPSLocation:" + isGPSLocation + ", isEquals " + isEquals(sWLatLng));
            if (this.runAreaId != -1 ? SportJniUtils.isValidPoint(bdGpsStatus, bdSpeed, count, radius, isGPSLocation, isEquals(sWLatLng)) && isGPSLocation : SportJniUtils.isValidPoint(bdGpsStatus, bdSpeed, count, radius, isGPSLocation, isEquals(sWLatLng))) {
                this.mCount = 0;
                i = 0;
                MyLocation initPoint = Utils.initPoint(count, bLat, bLng, getTime, locType, radius, bdAltitude, bdDirection, bdGpsStatus, bdSpeed, gLat, gLng, mockGpsStrategy, realAddress, 1, locationId, coorType, mockGpsProbability, disToRealLocation);
                initPoint.setType(5);
                boolean z = this.mFences.isEmpty() || isInFences(this.mFences, sWLatLng.getGLat(), sWLatLng.getGLon());
                RunStartView runStartView2 = this.mView;
                if (runStartView2 != null) {
                    runStartView2.showGpsState(1);
                }
                if (z) {
                    RunStartView runStartView3 = this.mView;
                    if (runStartView3 != null) {
                        runStartView3.showTopState(1);
                    }
                } else {
                    RunStartView runStartView4 = this.mView;
                    if (runStartView4 != null) {
                        runStartView4.showTopState(3);
                    }
                }
                if (this.mValidLatLng == null) {
                    this.mValidLatLng = initPoint;
                    if (this.mPoint) {
                        requestFivePoint(true);
                    }
                } else {
                    this.mValidLatLng = initPoint;
                }
            } else {
                i = 0;
                RunStartView runStartView5 = this.mView;
                if (runStartView5 != null) {
                    runStartView5.showGpsState(2);
                }
                this.mCount++;
            }
            this.mLastLatLng = sWLatLng;
            if (this.mCount == 4) {
                this.mCount = i;
                RunStartView runStartView6 = this.mView;
                if (runStartView6 != null) {
                    runStartView6.showTopState(2);
                }
            }
        }
    }

    private final boolean isEquals(SWLatLng curLatLng) {
        SWLatLng sWLatLng = this.mLastLatLng;
        if (sWLatLng != null) {
            Intrinsics.checkNotNull(sWLatLng);
            if (sWLatLng.getGLat() == curLatLng.getGLat()) {
                SWLatLng sWLatLng2 = this.mLastLatLng;
                Intrinsics.checkNotNull(sWLatLng2);
                if (sWLatLng2.getGLon() == curLatLng.getGLon()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static /* synthetic */ void jump2Sport$default(RunFreeStartViewModel runFreeStartViewModel, int i, boolean z, int i2, String str, Function1 function1, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            function1 = null;
        }
        runFreeStartViewModel.jump2Sport(i, z, i2, str, function1);
    }

    private final List<GeoFencesBean> requestGeoFence(int selectedPoint) {
        List<GeoFencesBean> geoFences;
        GeoFenceBean geoFence = CacheDataUtils.getGeoFence();
        List<RunAreaModels> runAreaModelsList = CacheDataUtils.getRunAreaModelsList();
        if (geoFence == null || (geoFences = geoFence.getGeoFences()) == null || geoFences.size() <= 0) {
            return null;
        }
        if (runAreaModelsList == null) {
            return geoFences;
        }
        RunAreaModels runAreaModels = runAreaModelsList.get(selectedPoint);
        Intrinsics.checkNotNullExpressionValue(runAreaModels, "get(...)");
        return filterGeoFences(geoFence, runAreaModels);
    }

    public final boolean getCheckStatus() {
        return this.checkStatus;
    }

    public final void getGeoFence(int selectedPoint) {
        this.mFences.clear();
        if (CacheDataUtils.getRunRuleModel().getFreedomElectronicFence() == 0) {
            return;
        }
        List<GeoFencesBean> requestGeoFence = requestGeoFence(selectedPoint);
        if (requestGeoFence != null) {
            List<GeoFencesBean> list = requestGeoFence;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (GeoFencesBean geoFencesBean : list) {
                ArrayList<SWLatLng> arrayList2 = new ArrayList<>();
                List<GeoFencesPointBean> points = geoFencesBean.getPoints();
                Intrinsics.checkNotNullExpressionValue(points, "getPoints(...)");
                List<GeoFencesPointBean> list2 = points;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (GeoFencesPointBean geoFencesPointBean : list2) {
                    arrayList3.add(Boolean.valueOf(arrayList2.add(new SWLatLng(geoFencesPointBean.getGlat(), geoFencesPointBean.getGlon(), geoFencesPointBean.getLat(), geoFencesPointBean.getLng()))));
                }
                arrayList.add(Boolean.valueOf(this.mFences.add(arrayList2)));
            }
        }
        RunStartView runStartView = this.mView;
        if (runStartView != null) {
            runStartView.showGeoFence(this.mFences);
        }
    }

    @Nullable
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @Nullable
    /* renamed from: getLastLatLng, reason: from getter */
    public final MyLocation getMValidLatLng() {
        return this.mValidLatLng;
    }

    public final int getMDistance() {
        return this.mDistance;
    }

    @NotNull
    public final ArrayList<FivePoint> getMFivePoints() {
        return this.mFivePoints;
    }

    public final boolean getMIsValid() {
        return this.mIsValid;
    }

    @NotNull
    public final String getMRunec() {
        return this.mRunec;
    }

    @Nullable
    public final MyLocation getMValidLatLng() {
        return this.mValidLatLng;
    }

    public final int getRunAreaId() {
        return this.runAreaId;
    }

    @Nullable
    /* renamed from: getRunStartView, reason: from getter */
    public final RunStartView getMView() {
        return this.mView;
    }

    @NotNull
    public final List<TargetItemBean> getTargetData() {
        ArrayList arrayList = new ArrayList();
        RunRuleModel runRuleModel = this.mRunRuleModel;
        if (runRuleModel != null && arrayList.isEmpty()) {
            arrayList.add(new TargetItemBean(0, "最少要跑" + Utils.convertDouble4(runRuleModel.getMinDistance() / 1000.0d) + "公里"));
            if (runRuleModel.getMinRunTime() > 0) {
                arrayList.add(new TargetItemBean(0, "跑" + DateUtil.INSTANCE.formatDate2HourMinSen(runRuleModel.getMinRunTime()) + "以上"));
            }
            arrayList.add(new TargetItemBean(0, "配速控制在" + Utils.formatSpeed(runRuleModel.getSpeedTop()) + "分钟/公里-" + Utils.formatSpeed(runRuleModel.getSpeedBottom()) + "分钟/公里"));
            if (runRuleModel.getStepTop() > 0) {
                arrayList.add(new TargetItemBean(0, "步频控制在" + runRuleModel.getStepBottom() + "步/分钟-" + runRuleModel.getStepTop() + "步/分钟之间"));
            }
            List<ValidTime> validTime = runRuleModel.getValidTime();
            if (validTime != null && !validTime.isEmpty()) {
                int size = runRuleModel.getValidTime().size();
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < size; i++) {
                    ValidTime validTime2 = runRuleModel.getValidTime().get(i);
                    String start = validTime2.getStart();
                    String end = validTime2.getEnd();
                    if (start != null && !StringsKt.isBlank(start) && end != null && !StringsKt.isBlank(end)) {
                        arrayList2.add(start + "-" + end);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    arrayList.add(new TargetItemBean(0, "有效时间：" + CollectionsKt.joinToString$default(arrayList2, "、", null, null, 0, null, null, 62, null)));
                }
            }
        }
        return arrayList;
    }

    public final void initExtra(@Nullable Bundle extra) {
        if (extra != null) {
            this.mPolicy = extra.getInt(SpKey.EXTRA_KEY_POLICY, -1);
            String string = extra.getString(SpKey.EXTRA_KEY_RUNES, "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.mRunes = string;
            return;
        }
        RunStartView runStartView = this.mView;
        if (runStartView != null) {
            runStartView.showExtraError();
        }
    }

    public final void initLocation(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.mLocationManager.initLocation(context);
        FlowKt.launchIn(FlowKt.onEach(this.mLocationManager.getLocationFlow(), new RunFreeStartViewModel$initLocation$1(this, null)), ViewModelKt.getViewModelScope(this));
    }

    public final boolean isInFences(@NotNull ArrayList<ArrayList<SWLatLng>> list, double lat, double lon) {
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator<ArrayList<SWLatLng>> it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            ArrayList<SWLatLng> next = it.next();
            ArrayList arrayList = new ArrayList();
            Iterator<SWLatLng> it2 = next.iterator();
            while (it2.hasNext()) {
                SWLatLng next2 = it2.next();
                double gLat = next2.getGLat();
                double gLon = next2.getGLon();
                double bLat = next2.getBLat();
                double bLon = next2.getBLon();
                Context context = this.mContext;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContext");
                    context = null;
                }
                SWLatLng initLatLng = GaoDeUtils.initLatLng(gLat, gLon, bLat, bLon, context);
                arrayList.add(new LatLng(initLatLng.getGLat(), initLatLng.getGLon()));
            }
            z = GaoDeUtils.ptInPolygon(new LatLng(lat, lon), arrayList);
            if (z) {
                break;
            }
        }
        return z;
    }

    public final boolean isSequence() {
        return this.mPolicy == 1;
    }

    public final void jump2Sport(int type, boolean faceEnable, int faceVerifyType, @Nullable String alipayUuid, @Nullable Function1<? super String, Unit> jump2SportComplete) {
        String json = GsonUtil.getInstance().toJson(this.mValidLatLng);
        String json2 = GsonUtil.getInstance().toJson(this.mFivePoints);
        RunStartView runStartView = this.mView;
        if (runStartView != null) {
            int i = this.mPolicy;
            String str = this.mRunes;
            Intrinsics.checkNotNull(json);
            Intrinsics.checkNotNull(json2);
            runStartView.jump2Sport(i, str, json, json2, this.imageUrl, this.checkStatus, this.failureReason, this.serverCheckStatus, faceEnable, faceVerifyType, alipayUuid);
        }
    }

    public final void onDestroy() {
        this.mLocationManager.onDestroy();
    }

    public final void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putInt(SpKey.EXTRA_KEY_POLICY, this.mPolicy);
        outState.putString(SpKey.EXTRA_KEY_RUNES, this.mRunes);
    }

    public final void requestFivePoint(boolean needFinish) {
        this.mIsValid = true;
    }

    public final void setCheckStatus(boolean checkStatus) {
        this.checkStatus = checkStatus;
    }

    public final void setFailureReason(int failureReason) {
        this.failureReason = failureReason;
    }

    public final void setImageUrl(@Nullable String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public final void setLocationPoint(boolean points) {
        this.mPoint = points;
    }

    public final void setMDistance(int i) {
        this.mDistance = i;
    }

    public final void setMFivePoints(@NotNull ArrayList<FivePoint> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.mFivePoints = arrayList;
    }

    public final void setMIsValid(boolean z) {
        this.mIsValid = z;
    }

    public final void setMRunec(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mRunec = str;
    }

    public final void setMValidLatLng(@Nullable MyLocation myLocation) {
        this.mValidLatLng = myLocation;
    }

    public final void setRunAreaId(int i) {
        this.runAreaId = i;
    }

    public final void setRunAreaIdInternal(int runAreaId) {
        this.runAreaId = runAreaId;
    }

    public final void setRunStartView(@NotNull RunStartView view, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        this.mView = view;
        this.mContext = context;
    }

    public final void setServerCheckStatus(boolean serverCheckStatus) {
        this.serverCheckStatus = serverCheckStatus;
    }

    public final void startLocation() {
        this.mLocationManager.startLocation();
        RunStartView runStartView = this.mView;
        if (runStartView != null) {
            runStartView.showTopState(4);
        }
    }

    public final void stopLocation() {
        this.mLocationManager.stopLocation();
    }

    public final boolean isInFences() {
        if (!this.mFences.isEmpty()) {
            ArrayList<ArrayList<SWLatLng>> arrayList = this.mFences;
            SWLatLng sWLatLng = this.mLastLatLng;
            double gLat = sWLatLng != null ? sWLatLng.getGLat() : 0.0d;
            SWLatLng sWLatLng2 = this.mLastLatLng;
            if (!isInFences(arrayList, gLat, sWLatLng2 != null ? sWLatLng2.getGLon() : 0.0d)) {
                return false;
            }
        }
        return true;
    }
}
