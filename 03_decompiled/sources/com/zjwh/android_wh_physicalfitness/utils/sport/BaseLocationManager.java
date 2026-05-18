package com.zjwh.android_wh_physicalfitness.utils.sport;

import android.content.Context;
import android.content.Intent;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.zjwh.android_wh_physicalfitness.listener.ILocationManager;
import com.zjwh.android_wh_physicalfitness.listener.LocationCallback;
import com.zjwh.android_wh_physicalfitness.utils.map.MapControlManager;
import com.zjwh.sw.map.entity.SWLatLng;
import com.zjwh.sw.map.interfaces.IRunLocationControl;
import com.zjwh.sw.map.interfaces.listener.ILocationCallBack;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\b\u0010\u0019\u001a\u00020\u0017H&J\u0010\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0016J\b\u0010!\u001a\u00020\u0007H\u0016J\u0010\u0010\"\u001a\u00020\u00172\u0006\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020\u0017H\u0016J\u0010\u0010&\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\tH\u0016J\b\u0010(\u001a\u00020\u0017H\u0016J\b\u0010)\u001a\u00020\u0017H\u0016J\u0006\u0010*\u001a\u00020\u0017J\b\u0010+\u001a\u00020\u0017H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/sport/BaseLocationManager;", "Lcom/zjwh/android_wh_physicalfitness/listener/ILocationManager;", "Lcom/zjwh/sw/map/interfaces/listener/ILocationCallBack;", "mContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "isLocationStart", "", "mCallback", "Lcom/zjwh/android_wh_physicalfitness/listener/LocationCallback;", "mIsFinish", "mIsValid", "mLocationControl", "Lcom/zjwh/sw/map/interfaces/IRunLocationControl;", "mTotalTime", "", "mXDirection", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "timeJob", "Lkotlinx/coroutines/Job;", "disableBackgroundLocation", "", "enableBackgroundLocation", "handleTime", "initLocationControl", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "isAroundEnd", "targetLat", "", "targetLng", "isValid", "locDataChanged", "latLng", "Lcom/zjwh/sw/map/entity/SWLatLng;", "onDestroy", "registerCallback", "myCallback", "setValid", "startLocation", "startTime", "unRegisterCallback", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public abstract class BaseLocationManager implements ILocationManager, ILocationCallBack {
    private boolean isLocationStart;

    @JvmField
    @Nullable
    public LocationCallback mCallback;

    @JvmField
    @NotNull
    public Context mContext;

    @JvmField
    public boolean mIsFinish;

    @JvmField
    public boolean mIsValid;

    @JvmField
    @Nullable
    public IRunLocationControl mLocationControl;

    @JvmField
    public long mTotalTime;

    @JvmField
    public float mXDirection;

    @NotNull
    private final CoroutineScope scope;

    @Nullable
    private Job timeJob;

    public BaseLocationManager(@NotNull Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mContext = mContext;
        this.mTotalTime = -1L;
        this.scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void disableBackgroundLocation() {
        IRunLocationControl iRunLocationControl = this.mLocationControl;
        if (iRunLocationControl != null) {
            Intrinsics.checkNotNull(iRunLocationControl);
            iRunLocationControl.disableBackgroundLocation();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void enableBackgroundLocation() {
        IRunLocationControl iRunLocationControl = this.mLocationControl;
        if (iRunLocationControl != null) {
            Intrinsics.checkNotNull(iRunLocationControl);
            iRunLocationControl.enableBackgroundLocation();
        }
    }

    public abstract void handleTime();

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void initLocationControl(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.mLocationControl = MapControlManager.INSTANCE.getRunLocationControl(this);
        startTime();
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public boolean isAroundEnd(double targetLat, double targetLng) {
        return false;
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    /* renamed from: isValid, reason: from getter */
    public boolean getMIsValid() {
        return this.mIsValid;
    }

    @Override // com.zjwh.sw.map.interfaces.listener.ILocationCallBack
    public void locDataChanged(@NotNull SWLatLng latLng) {
        Intrinsics.checkNotNullParameter(latLng, "latLng");
        LocationCallback locationCallback = this.mCallback;
        if (locationCallback != null) {
            Intrinsics.checkNotNull(locationCallback);
            locationCallback.locDataChanged(latLng, this.mXDirection);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void onDestroy() {
        IRunLocationControl iRunLocationControl = this.mLocationControl;
        if (iRunLocationControl != null) {
            Intrinsics.checkNotNull(iRunLocationControl);
            iRunLocationControl.onDestroy();
            this.mLocationControl = null;
        }
        Job job = this.timeJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.timeJob = null;
        if (this.mCallback != null) {
            this.mCallback = null;
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void recordConsumptionSegment(long j, long j2, int i, int i2) {
        ILocationManager.DefaultImpls.recordConsumptionSegment(this, j, j2, i, i2);
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void registerCallback(@NotNull LocationCallback myCallback) {
        Intrinsics.checkNotNullParameter(myCallback, "myCallback");
        this.mCallback = myCallback;
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setEndLeLapsData() {
        ILocationManager.DefaultImpls.setEndLeLapsData(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void setValid() {
        this.mIsValid = true;
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void startLocation() {
        IRunLocationControl iRunLocationControl;
        if (this.isLocationStart || (iRunLocationControl = this.mLocationControl) == null) {
            return;
        }
        Intrinsics.checkNotNull(iRunLocationControl);
        iRunLocationControl.startLocation(this.mContext.getApplicationContext());
        this.isLocationStart = true;
    }

    public final void startTime() {
        Job launch$default;
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new BaseLocationManager$startTime$1(this, null), 3, null);
        this.timeJob = launch$default;
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.ILocationManager
    public void unRegisterCallback() {
        this.mCallback = null;
    }
}
