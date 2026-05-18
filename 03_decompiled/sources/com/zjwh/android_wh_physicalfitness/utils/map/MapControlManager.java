package com.zjwh.android_wh_physicalfitness.utils.map;

import android.content.Context;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.map.gaode.GaoDeChangeCampusControl;
import com.zjwh.map.gaode.GaoDeCheatMapControl;
import com.zjwh.map.gaode.GaoDeDownloadOfflineMapControl;
import com.zjwh.map.gaode.GaoDeDueCreateControl;
import com.zjwh.map.gaode.GaoDeDueWaitControl;
import com.zjwh.map.gaode.GaoDeIndoorLocationControl;
import com.zjwh.map.gaode.GaoDeRunHistoryControl;
import com.zjwh.map.gaode.GaoDeRunLocationControl;
import com.zjwh.map.gaode.GaoDeRunMapControl;
import com.zjwh.map.gaode.GaoDeRunStartLocationControl;
import com.zjwh.sw.map.interfaces.listener.ILocationCallBack;
import com.zjwh.sw.map.interfaces.listener.IOnceLocationCallback;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ&\u0010\u000f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\n2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012J\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0013J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ&\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\t\u001a\u00020\n2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012J\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u0006J&\u0010\u001f\u001a\u00020 2\u0006\u0010\t\u001a\u00020\n2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012J\u000e\u0010!\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00020\u0006¨\u0006#"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/map/MapControlManager;", "", "()V", "getChangeCampusControl", "Lcom/zjwh/map/gaode/GaoDeChangeCampusControl;", "mCallback", "Lcom/zjwh/sw/map/interfaces/listener/ILocationCallBack;", "getCheatMapControl", "Lcom/zjwh/map/gaode/GaoDeCheatMapControl;", "mMapView", "Lcom/zjwh/android_wh_physicalfitness/utils/map/WHMapView;", "getDownloadOfflineMapControl", "Lcom/zjwh/map/gaode/GaoDeDownloadOfflineMapControl;", "context", "Landroid/content/Context;", "getDueCreateControl", "Lcom/zjwh/map/gaode/GaoDeDueCreateControl;", "filePaths", "", "", "getDueWaitControl", "Lcom/zjwh/map/gaode/GaoDeDueWaitControl;", "endFilePath", "getIndoorLocationControl", "Lcom/zjwh/map/gaode/GaoDeIndoorLocationControl;", br.f.L, "Lcom/zjwh/sw/map/interfaces/listener/IOnceLocationCallback;", "getRunHistoryControl", "Lcom/zjwh/map/gaode/GaoDeRunHistoryControl;", "getRunLocationControl", "Lcom/zjwh/map/gaode/GaoDeRunLocationControl;", "getRunMapControl", "Lcom/zjwh/map/gaode/GaoDeRunMapControl;", "getStartLocalControl", "Lcom/zjwh/map/gaode/GaoDeRunStartLocationControl;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class MapControlManager {

    @NotNull
    public static final MapControlManager INSTANCE = new MapControlManager();

    private MapControlManager() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GaoDeDueCreateControl getDueCreateControl$default(MapControlManager mapControlManager, WHMapView wHMapView, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        return mapControlManager.getDueCreateControl(wHMapView, map);
    }

    public static /* synthetic */ GaoDeDueWaitControl getDueWaitControl$default(MapControlManager mapControlManager, WHMapView wHMapView, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return mapControlManager.getDueWaitControl(wHMapView, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GaoDeRunHistoryControl getRunHistoryControl$default(MapControlManager mapControlManager, WHMapView wHMapView, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        return mapControlManager.getRunHistoryControl(wHMapView, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GaoDeRunMapControl getRunMapControl$default(MapControlManager mapControlManager, WHMapView wHMapView, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        return mapControlManager.getRunMapControl(wHMapView, map);
    }

    @NotNull
    public final GaoDeChangeCampusControl getChangeCampusControl(@NotNull ILocationCallBack mCallback) {
        Intrinsics.checkNotNullParameter(mCallback, "mCallback");
        return new GaoDeChangeCampusControl(mCallback);
    }

    @NotNull
    public final GaoDeCheatMapControl getCheatMapControl(@NotNull WHMapView mMapView) {
        Intrinsics.checkNotNullParameter(mMapView, "mMapView");
        return new GaoDeCheatMapControl(mMapView);
    }

    @NotNull
    public final GaoDeDownloadOfflineMapControl getDownloadOfflineMapControl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new GaoDeDownloadOfflineMapControl(context);
    }

    @NotNull
    public final GaoDeDueCreateControl getDueCreateControl(@NotNull WHMapView mMapView, @Nullable Map<String, String> filePaths) {
        Intrinsics.checkNotNullParameter(mMapView, "mMapView");
        return filePaths == null ? new GaoDeDueCreateControl(mMapView) : new GaoDeDueCreateControl(mMapView, filePaths);
    }

    @NotNull
    public final GaoDeDueWaitControl getDueWaitControl(@NotNull WHMapView mMapView, @Nullable String endFilePath) {
        Intrinsics.checkNotNullParameter(mMapView, "mMapView");
        return endFilePath == null ? new GaoDeDueWaitControl(mMapView) : new GaoDeDueWaitControl(mMapView, endFilePath);
    }

    @NotNull
    public final GaoDeIndoorLocationControl getIndoorLocationControl(@NotNull IOnceLocationCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return new GaoDeIndoorLocationControl(callback);
    }

    @NotNull
    public final GaoDeRunHistoryControl getRunHistoryControl(@NotNull WHMapView mMapView, @Nullable Map<String, String> filePaths) {
        Intrinsics.checkNotNullParameter(mMapView, "mMapView");
        return filePaths == null ? new GaoDeRunHistoryControl(mMapView) : new GaoDeRunHistoryControl(mMapView, filePaths);
    }

    @NotNull
    public final GaoDeRunLocationControl getRunLocationControl(@NotNull ILocationCallBack callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return new GaoDeRunLocationControl(callback);
    }

    @NotNull
    public final GaoDeRunMapControl getRunMapControl(@NotNull WHMapView mMapView, @Nullable Map<String, String> filePaths) {
        Intrinsics.checkNotNullParameter(mMapView, "mMapView");
        return filePaths == null ? new GaoDeRunMapControl(mMapView) : new GaoDeRunMapControl(mMapView, filePaths);
    }

    @NotNull
    public final GaoDeRunStartLocationControl getStartLocalControl(@NotNull ILocationCallBack callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return new GaoDeRunStartLocationControl(callback);
    }
}
