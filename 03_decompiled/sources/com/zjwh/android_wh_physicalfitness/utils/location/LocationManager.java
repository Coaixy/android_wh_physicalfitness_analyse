package com.zjwh.android_wh_physicalfitness.utils.location;

import android.content.Context;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.zjwh.android_wh_physicalfitness.utils.location.LocationManager;
import com.zjwh.map.gaode.GaoDeUtils;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u000fJ\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0006\u0010\u0016\u001a\u00020\u000fJ\u0006\u0010\u0017\u001a\u00020\u000fR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/location/LocationManager;", "", "()V", "_locationFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/zjwh/android_wh_physicalfitness/utils/location/LocationData;", "isLocationStarted", "", "locationClient", "Lcom/amap/api/location/AMapLocationClient;", "locationFlow", "Lkotlinx/coroutines/flow/SharedFlow;", "getLocationFlow", "()Lkotlinx/coroutines/flow/SharedFlow;", "initLocation", "", "context", "Landroid/content/Context;", "onDestroy", "setDefaultOption", "option", "Lcom/amap/api/location/AMapLocationClientOption;", "startLocation", "stopLocation", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class LocationManager {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private static volatile LocationManager INSTANCE;

    @NotNull
    private final MutableSharedFlow<LocationData> _locationFlow;
    private boolean isLocationStarted;

    @Nullable
    private AMapLocationClient locationClient;

    @NotNull
    private final SharedFlow<LocationData> locationFlow;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/location/LocationManager$Companion;", "", "()V", "INSTANCE", "Lcom/zjwh/android_wh_physicalfitness/utils/location/LocationManager;", "getInstance", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLocationManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationManager.kt\ncom/zjwh/android_wh_physicalfitness/utils/location/LocationManager$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,112:1\n1#2:113\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final LocationManager getInstance() {
            LocationManager locationManager = LocationManager.INSTANCE;
            if (locationManager == null) {
                synchronized (this) {
                    locationManager = LocationManager.INSTANCE;
                    if (locationManager == null) {
                        locationManager = new LocationManager(null);
                        Companion companion = LocationManager.INSTANCE;
                        LocationManager.INSTANCE = locationManager;
                    }
                }
            }
            return locationManager;
        }

        private Companion() {
        }
    }

    public /* synthetic */ LocationManager(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initLocation$lambda$2$lambda$1(LocationManager this$0, AMapLocation aMapLocation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (aMapLocation.getLatitude() < 1.0d || aMapLocation.getLongitude() < 1.0d) {
            return;
        }
        boolean z = aMapLocation.getLocationType() == 1;
        int satellites = aMapLocation.getSatellites();
        double latitude = aMapLocation.getLatitude();
        double longitude = aMapLocation.getLongitude();
        String formatDateTime = GaoDeUtils.formatDateTime(aMapLocation.getTime());
        int locationType = aMapLocation.getLocationType();
        float accuracy = aMapLocation.getAccuracy();
        double altitude = aMapLocation.getAltitude();
        float bearing = aMapLocation.getBearing();
        int gpsAccuracyStatus = aMapLocation.getGpsAccuracyStatus();
        float speed = aMapLocation.getSpeed();
        int conScenario = aMapLocation.getConScenario();
        String provider = aMapLocation.getProvider();
        String address = aMapLocation.getAddress();
        String adCode = aMapLocation.getAdCode();
        String coordType = aMapLocation.getCoordType();
        Intrinsics.checkNotNullExpressionValue(coordType, "getCoordType(...)");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = coordType.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        this$0._locationFlow.tryEmit(new LocationData(satellites, latitude, longitude, formatDateTime, locationType, accuracy, z, altitude, bearing, gpsAccuracyStatus, speed, -1.0d, -1.0d, conScenario, provider, 1, address, adCode, lowerCase, aMapLocation.getTrustedLevel() - 1, 0.0d));
    }

    private final void setDefaultOption(AMapLocationClientOption option) {
        option.setLocationMode(AMapLocationClientOption.AMapLocationMode.Hight_Accuracy);
        option.setGpsFirst(true);
        option.setHttpTimeOut(30000L);
        option.setNeedAddress(false);
        option.setOnceLocation(false);
        option.setOnceLocationLatest(false);
        AMapLocationClientOption.setLocationProtocol(AMapLocationClientOption.AMapLocationProtocol.HTTP);
        option.setSensorEnable(false);
        option.setWifiScan(true);
        option.setLocationCacheEnable(false);
        option.setMockEnable(true);
    }

    @NotNull
    public final SharedFlow<LocationData> getLocationFlow() {
        return this.locationFlow;
    }

    public final void initLocation(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.locationClient != null) {
            return;
        }
        AMapLocationClientOption aMapLocationClientOption = new AMapLocationClientOption();
        setDefaultOption(aMapLocationClientOption);
        aMapLocationClientOption.setInterval(5000L);
        AMapLocationClient aMapLocationClient = new AMapLocationClient(context);
        aMapLocationClient.setLocationOption(aMapLocationClientOption);
        aMapLocationClient.setLocationListener(new AMapLocationListener() { // from class: f10
            @Override // com.amap.api.location.AMapLocationListener
            public final void onLocationChanged(AMapLocation aMapLocation) {
                LocationManager.initLocation$lambda$2$lambda$1(LocationManager.this, aMapLocation);
            }
        });
        this.locationClient = aMapLocationClient;
    }

    public final void onDestroy() {
        stopLocation();
        AMapLocationClient aMapLocationClient = this.locationClient;
        if (aMapLocationClient != null) {
            aMapLocationClient.onDestroy();
        }
        this.locationClient = null;
        this.isLocationStarted = false;
    }

    public final void startLocation() {
        if (this.isLocationStarted) {
            return;
        }
        AMapLocationClient aMapLocationClient = this.locationClient;
        if (aMapLocationClient != null) {
            aMapLocationClient.startLocation();
        }
        this.isLocationStarted = true;
    }

    public final void stopLocation() {
        if (this.isLocationStarted) {
            AMapLocationClient aMapLocationClient = this.locationClient;
            if (aMapLocationClient != null) {
                aMapLocationClient.stopLocation();
            }
            this.isLocationStarted = false;
        }
    }

    private LocationManager() {
        MutableSharedFlow<LocationData> MutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
        this._locationFlow = MutableSharedFlow$default;
        this.locationFlow = FlowKt.asSharedFlow(MutableSharedFlow$default);
    }
}
