package com.amap.api.navi;

import android.content.Context;
import android.os.PowerManager;
import android.text.TextUtils;
import com.amap.api.col.p0003nsl.gs;
import com.amap.api.col.p0003nsl.hx;
import com.amap.api.col.p0003nsl.mo;
import com.amap.api.col.p0003nsl.nv;
import com.amap.api.col.p0003nsl.ot;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class NaviSetting {
    private gs mTbtControl;
    private PowerManager.WakeLock wl;
    private boolean mIsMonitorCameraEnabled = true;
    private boolean trafficStatusUpdateEnabled = true;
    private boolean trafficInfoUpdateEnabled = true;
    private boolean mCameraInfoUpdateEnabled = true;
    private boolean crossingDrawingEnabled = true;
    private boolean screenAlwaysBright = true;
    private boolean isOpenNextRoadInfo = false;
    private int etaShowMode = 0;
    private boolean mIsFilterShowCrossMsg = false;

    public NaviSetting(Context context, gs gsVar) {
        try {
            this.mTbtControl = gsVar;
            PowerManager.WakeLock newWakeLock = ((PowerManager) context.getApplicationContext().getSystemService("power")).newWakeLock(10, "autonavi:wakeLockTag");
            this.wl = newWakeLock;
            newWakeLock.setReferenceCounted(false);
            this.wl.acquire();
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "NaviSetting", "NaviSetting(Context context, WtbtControl tbtControl)");
        }
    }

    public static void setHost(String str) {
        if (TextUtils.isEmpty(str)) {
            ot.f3062a = -1;
            ot.b = "";
        } else {
            ot.f3062a = 1;
            ot.b = str;
        }
    }

    public static void updatePrivacyAgree(Context context, boolean z) {
        mo.a(context, z, hx.a());
    }

    public static void updatePrivacyShow(Context context, boolean z, boolean z2) {
        mo.a(context, z, z2, hx.a());
    }

    public void SetFilterShowCrossMessageStatus(boolean z) {
        this.mIsFilterShowCrossMsg = z;
    }

    public void destroy() {
        try {
            if (this.wl.isHeld()) {
                this.wl.release();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "NaviSetting", "destroy()");
        }
    }

    public int getEtaShowMode() {
        return this.etaShowMode;
    }

    public boolean isCameraInfoUpdateEnabled() {
        return this.mCameraInfoUpdateEnabled;
    }

    public boolean isCrossingDrawingEnabled() {
        return this.crossingDrawingEnabled;
    }

    public boolean isFilterShowCrossMessage() {
        return this.mIsFilterShowCrossMsg;
    }

    public boolean isMonitorCameraEnabled() {
        return this.mIsMonitorCameraEnabled;
    }

    public boolean isScreenAlwaysBright() {
        return this.screenAlwaysBright;
    }

    public boolean isTrafficInfoUpdateEnabled() {
        return this.trafficInfoUpdateEnabled;
    }

    public boolean isTrafficStatusUpdateEnabled() {
        return this.trafficStatusUpdateEnabled;
    }

    public void setCameraInfoUpdateEnabled(boolean z) {
        this.mCameraInfoUpdateEnabled = z;
        gs gsVar = this.mTbtControl;
        if (gsVar != null) {
            gsVar.c(z);
        }
    }

    public void setCrossingDrawingEnabled(boolean z) {
        this.crossingDrawingEnabled = z;
    }

    public void setEscortMissonID(long j) {
        try {
            gs gsVar = this.mTbtControl;
            if (gsVar != null) {
                gsVar.a(j);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "naviSetting", "setEescortId");
        }
    }

    public void setEtaShowMode(int i) {
        this.etaShowMode = i;
    }

    public void setMonitorCameraEnabled(boolean z) {
        this.mIsMonitorCameraEnabled = z;
    }

    public void setOpenNextRoadInfo(boolean z) {
    }

    public void setScreenAlwaysBright(boolean z) {
        this.screenAlwaysBright = z;
        try {
            if (z) {
                this.wl.acquire();
            } else if (this.wl.isHeld()) {
                this.wl.release();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "NaviSetting", "setScreenAlwaysBright(boolean isAlwaysBright)");
        }
    }

    public void setTrafficInfoUpdateEnabled(boolean z) {
        this.trafficInfoUpdateEnabled = z;
        gs gsVar = this.mTbtControl;
        if (gsVar != null) {
            gsVar.b(z);
        }
    }

    public void setTrafficStatusUpdateEnabled(boolean z) {
        this.trafficStatusUpdateEnabled = z;
        gs gsVar = this.mTbtControl;
        if (gsVar != null) {
            gsVar.a(z);
        }
    }
}
