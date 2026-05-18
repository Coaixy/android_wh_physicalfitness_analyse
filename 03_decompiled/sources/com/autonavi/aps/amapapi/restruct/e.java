package com.autonavi.aps.amapapi.restruct;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellLocation;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import android.telephony.TelephonyManager$CellInfoCallback;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import android.text.TextUtils;
import com.amap.api.col.p0003nsl.qc;
import com.amap.api.col.p0003nsl.rk;
import com.amap.api.col.p0003nsl.rl;
import com.amap.api.col.p0003nsl.rm;
import com.amap.api.col.p0003nsl.rn;
import com.amap.api.col.p0003nsl.ro;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import defpackage.em1;
import defpackage.xl1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.internal.ws.WebSocketProtocol;

@SuppressLint({"NewApi"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class e {
    TelephonyManager b;
    SignalStrength d;
    private Context h;
    private c m;

    @SuppressLint({"NewApi"})
    private TelephonyManager$CellInfoCallback q;
    private com.autonavi.aps.amapapi.c x;
    private boolean i = false;
    private boolean j = false;

    /* renamed from: a, reason: collision with root package name */
    ArrayList<d> f3472a = new ArrayList<>();
    private String k = null;
    private ArrayList<d> l = new ArrayList<>();
    private long n = 0;
    PhoneStateListener c = null;
    private boolean o = false;
    private Object p = new Object();
    private boolean r = false;
    boolean e = false;
    StringBuilder f = null;
    private String s = null;
    private String t = null;
    String g = null;
    private volatile boolean u = true;
    private volatile boolean v = true;
    private volatile boolean w = false;

    @SuppressLint({"NewApi"})
    public class a extends TelephonyManager$CellInfoCallback {
        public a() {
        }

        public final void onCellInfo(List<CellInfo> list) {
            try {
                com.autonavi.aps.amapapi.utils.d.a();
                StringBuilder sb = new StringBuilder("noLocReqCgiEnable:");
                sb.append(e.this.v);
                sb.append(" isStartLocation:");
                sb.append(e.this.u);
                com.autonavi.aps.amapapi.utils.d.a();
                if ((e.this.v || e.this.u) && com.autonavi.aps.amapapi.utils.j.b() - e.this.n >= 500) {
                    e.d(e.this);
                    e.this.a(e.this.v());
                    e.this.a(list);
                    e.this.n = com.autonavi.aps.amapapi.utils.j.b();
                }
            } catch (SecurityException e) {
                e.this.g = e.getMessage();
            } catch (Throwable th) {
                com.autonavi.aps.amapapi.utils.b.a(th, "Cgi", "cellInfo");
            }
        }
    }

    public class b extends PhoneStateListener {
        public b() {
        }

        @Override // android.telephony.PhoneStateListener
        public final void onCellInfoChanged(List<CellInfo> list) {
            try {
                com.autonavi.aps.amapapi.utils.d.a();
                StringBuilder sb = new StringBuilder("noLocReqCgiEnable:");
                sb.append(e.this.v);
                sb.append(" isStartLocation:");
                sb.append(e.this.u);
                com.autonavi.aps.amapapi.utils.d.a();
                if (e.this.v || e.this.u) {
                    if (e.this.x != null) {
                        e.this.x.c();
                    }
                    if (com.autonavi.aps.amapapi.utils.j.b() - e.this.n < 500) {
                        return;
                    }
                    e.this.a(e.this.v());
                    e.this.a(list);
                    e.this.n = com.autonavi.aps.amapapi.utils.j.b();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // android.telephony.PhoneStateListener
        public final void onCellLocationChanged(CellLocation cellLocation) {
            com.autonavi.aps.amapapi.utils.d.a();
            StringBuilder sb = new StringBuilder("noLocReqCgiEnable:");
            sb.append(e.this.v);
            sb.append(" isStartLocation:");
            sb.append(e.this.u);
            com.autonavi.aps.amapapi.utils.d.a();
            if ((e.this.v || e.this.u) && com.autonavi.aps.amapapi.utils.j.b() - e.this.n >= 500) {
                try {
                    e.this.a(cellLocation);
                    e.this.a(e.this.w());
                    e.this.n = com.autonavi.aps.amapapi.utils.j.b();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }

        @Override // android.telephony.PhoneStateListener
        public final void onDataConnectionStateChanged(int i) {
            super.onDataConnectionStateChanged(i);
            com.autonavi.aps.amapapi.utils.d.a();
        }

        @Override // android.telephony.PhoneStateListener
        public final void onServiceStateChanged(ServiceState serviceState) {
            try {
                com.autonavi.aps.amapapi.utils.d.a();
                StringBuilder sb = new StringBuilder("noLocReqCgiEnable:");
                sb.append(e.this.v);
                sb.append(" isStartLocation:");
                sb.append(e.this.u);
                com.autonavi.aps.amapapi.utils.d.a();
                if (e.this.v || e.this.u) {
                    int state = serviceState.getState();
                    if (state == 0) {
                        e.this.a(false, false);
                    } else {
                        if (state != 1) {
                            return;
                        }
                        e.this.j();
                    }
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.telephony.PhoneStateListener
        public final void onSignalStrengthChanged(int i) {
            super.onSignalStrengthChanged(i);
            com.autonavi.aps.amapapi.utils.d.a();
        }

        @Override // android.telephony.PhoneStateListener
        public final void onSignalStrengthsChanged(SignalStrength signalStrength) {
            com.autonavi.aps.amapapi.utils.d.a();
            StringBuilder sb = new StringBuilder("noLocReqCgiEnable:");
            sb.append(e.this.v);
            sb.append(" isStartLocation:");
            sb.append(e.this.u);
            com.autonavi.aps.amapapi.utils.d.a();
            if (signalStrength == null) {
                return;
            }
            e eVar = e.this;
            eVar.d = signalStrength;
            if (eVar.v || e.this.u) {
                try {
                    if (e.this.x != null) {
                        e.this.x.c();
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public e(Context context, Handler handler) {
        this.b = null;
        this.m = null;
        com.autonavi.aps.amapapi.utils.d.a();
        this.h = context;
        if (this.b == null) {
            this.b = (TelephonyManager) com.autonavi.aps.amapapi.utils.j.a(context, "phone");
        }
        o();
        c cVar = new c(context, "cellAge", handler);
        this.m = cVar;
        cVar.a();
    }

    public static boolean a(int i) {
        return i > 0 && i <= 15;
    }

    private static int b(int i) {
        return (i * 2) - 113;
    }

    public static /* synthetic */ boolean d(e eVar) {
        eVar.r = true;
        return true;
    }

    private void o() {
        if (this.b == null) {
            return;
        }
        p();
    }

    private void p() {
        try {
            if (this.c == null) {
                this.c = new b();
            }
            int i = Build.VERSION.SDK_INT;
            int i2 = MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_DEVICE_WAIT_START_TIME;
            if (i < 31) {
                com.autonavi.aps.amapapi.utils.d.b();
            } else if (this.h.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0) {
                this.t = "hasFineLocPerm";
                com.autonavi.aps.amapapi.utils.d.b();
            } else {
                this.t = "hasNoFineLocPerm";
                com.autonavi.aps.amapapi.utils.d.b();
                i2 = 320;
            }
            if (i >= 31) {
                boolean z = this.h.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
                boolean z2 = this.h.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0;
                if (z && z2) {
                    i2 |= 1024;
                }
                com.autonavi.aps.amapapi.utils.d.b();
                this.s = z ? "hasReadPhoneStatePerm" : "hasNoReadPhoneStatePerm";
                this.t = z2 ? "hasFineLocPerm" : "hasNoFineLocPerm";
                com.autonavi.aps.amapapi.utils.d.b();
            } else {
                com.autonavi.aps.amapapi.utils.d.b();
                i2 |= 1024;
            }
            PhoneStateListener phoneStateListener = this.c;
            if (phoneStateListener != null) {
                this.b.listen(phoneStateListener, i2);
                this.w = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private int q() {
        d e = e();
        if (e != null) {
            return e.l;
        }
        return 0;
    }

    private CellLocation r() {
        TelephonyManager telephonyManager = this.b;
        if (telephonyManager != null) {
            try {
                CellLocation cellLocation = telephonyManager.getCellLocation();
                com.autonavi.aps.amapapi.utils.d.a();
                this.g = null;
                return cellLocation;
            } catch (SecurityException e) {
                this.g = e.getMessage();
            } catch (Throwable th) {
                this.g = null;
                com.autonavi.aps.amapapi.utils.b.a(th, "CgiManager", "getCellLocation");
            }
        }
        return null;
    }

    private List<CellInfo> s() {
        TelephonyManager telephonyManager = this.b;
        if (telephonyManager == null) {
            return null;
        }
        List<CellInfo> allCellInfo = telephonyManager.getAllCellInfo();
        com.autonavi.aps.amapapi.utils.d.a();
        return allCellInfo;
    }

    private boolean t() {
        return !this.e && com.autonavi.aps.amapapi.utils.j.b() - this.n >= 45000;
    }

    private void u() {
        PhoneStateListener phoneStateListener;
        TelephonyManager telephonyManager = this.b;
        if (telephonyManager != null && (phoneStateListener = this.c) != null) {
            try {
                telephonyManager.listen(phoneStateListener, 0);
                this.w = false;
            } catch (Throwable th) {
                com.autonavi.aps.amapapi.utils.b.a(th, "CgiManager", "destroy");
            }
        }
        this.c = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CellLocation v() {
        if (this.b == null) {
            return null;
        }
        return r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NewApi"})
    public List<CellInfo> w() {
        List<CellInfo> list;
        try {
            if (com.autonavi.aps.amapapi.utils.j.c() < 18 || this.b == null) {
                return null;
            }
            try {
                list = s();
                try {
                    this.g = null;
                } catch (SecurityException e) {
                    e = e;
                    this.g = e.getMessage();
                    return list;
                }
            } catch (SecurityException e2) {
                e = e2;
                list = null;
            }
            return list;
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "Cgi", "getNewCells");
            return null;
        }
    }

    public final int h() {
        return q() & 3;
    }

    public final TelephonyManager i() {
        return this.b;
    }

    public final synchronized void j() {
        this.g = null;
        this.f3472a.clear();
        this.l.clear();
        this.i = false;
        this.j = false;
    }

    public final String k() {
        return this.g;
    }

    public final String l() {
        return this.k;
    }

    public final synchronized String m() {
        try {
            if (this.e) {
                j();
            }
            StringBuilder sb = this.f;
            if (sb == null) {
                this.f = new StringBuilder();
            } else {
                sb.delete(0, sb.length());
            }
            if (h() == 1) {
                for (int i = 1; i < this.f3472a.size(); i++) {
                    StringBuilder sb2 = this.f;
                    sb2.append("#");
                    sb2.append(this.f3472a.get(i).b);
                    StringBuilder sb3 = this.f;
                    sb3.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    sb3.append(this.f3472a.get(i).c);
                    StringBuilder sb4 = this.f;
                    sb4.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    sb4.append(this.f3472a.get(i).d);
                }
            }
            for (int i2 = 1; i2 < this.l.size(); i2++) {
                d dVar = this.l.get(i2);
                int i3 = dVar.l;
                if (i3 != 1 && i3 != 3 && i3 != 4 && i3 != 5) {
                    if (i3 == 2) {
                        StringBuilder sb5 = this.f;
                        sb5.append("#");
                        sb5.append(dVar.l);
                        StringBuilder sb6 = this.f;
                        sb6.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                        sb6.append(dVar.f3471a);
                        StringBuilder sb7 = this.f;
                        sb7.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                        sb7.append(dVar.h);
                        StringBuilder sb8 = this.f;
                        sb8.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                        sb8.append(dVar.i);
                        StringBuilder sb9 = this.f;
                        sb9.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                        sb9.append(dVar.j);
                    }
                }
                StringBuilder sb10 = this.f;
                sb10.append("#");
                sb10.append(dVar.l);
                StringBuilder sb11 = this.f;
                sb11.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                sb11.append(dVar.f3471a);
                StringBuilder sb12 = this.f;
                sb12.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                sb12.append(dVar.b);
                StringBuilder sb13 = this.f;
                sb13.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                sb13.append(dVar.c);
                StringBuilder sb14 = this.f;
                sb14.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                sb14.append(dVar.a());
            }
            if (this.f.length() > 0) {
                this.f.deleteCharAt(0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f.toString();
    }

    public final boolean n() {
        try {
            TelephonyManager telephonyManager = this.b;
            if (telephonyManager != null) {
                if (!TextUtils.isEmpty(telephonyManager.getSimOperator())) {
                    return true;
                }
                if (!TextUtils.isEmpty(this.b.getSimCountryIso())) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        try {
            int a2 = com.autonavi.aps.amapapi.utils.j.a(com.autonavi.aps.amapapi.utils.j.c(this.h));
            return a2 == 0 || a2 == 4 || a2 == 2 || a2 == 5 || a2 == 3;
        } catch (Throwable unused2) {
            return false;
        }
    }

    public final synchronized ArrayList<d> c() {
        ArrayList<d> arrayList;
        arrayList = new ArrayList<>();
        ArrayList<d> arrayList2 = this.f3472a;
        if (arrayList2 != null) {
            Iterator<d> it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().clone());
            }
        }
        return arrayList;
    }

    public final synchronized ArrayList<d> d() {
        ArrayList<d> arrayList;
        arrayList = new ArrayList<>();
        ArrayList<d> arrayList2 = this.l;
        if (arrayList2 != null) {
            Iterator<d> it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().clone());
            }
        }
        return arrayList;
    }

    public final synchronized d e() {
        if (this.e) {
            return null;
        }
        ArrayList<d> arrayList = this.f3472a;
        if (arrayList.size() <= 0) {
            return null;
        }
        return arrayList.get(0).clone();
    }

    public final synchronized d f() {
        if (this.e) {
            return null;
        }
        ArrayList<d> arrayList = this.l;
        if (arrayList.size() <= 0) {
            return null;
        }
        Iterator<d> it = arrayList.iterator();
        while (it.hasNext()) {
            d next = it.next();
            if (next.n) {
                return next.clone();
            }
        }
        return arrayList.get(0).clone();
    }

    public final int g() {
        return q() | (this.i ? 4 : 0) | (this.j ? 8 : 0);
    }

    public final void b() {
        String str;
        String str2;
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                if (this.h.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0) {
                    str = "hasFineLocPerm";
                } else {
                    str = "hasNoFineLocPerm";
                }
                if (this.h.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                    str2 = "hasReadPhoneStatePerm";
                } else {
                    str2 = "hasNoReadPhoneStatePerm";
                }
                boolean z = true;
                boolean z2 = (TextUtils.isEmpty(this.t) || this.t.equals(str)) ? false : true;
                if (TextUtils.isEmpty(this.s) || this.s.equals(str2)) {
                    z = z2;
                }
                if (z) {
                    com.autonavi.aps.amapapi.utils.d.b();
                    p();
                }
            }
        } catch (Throwable unused) {
            com.autonavi.aps.amapapi.utils.d.b();
        }
    }

    public final List<rk> a() {
        ArrayList arrayList = new ArrayList();
        List<CellInfo> s = s();
        if (s != null) {
            for (CellInfo cellInfo : s) {
                if (cellInfo instanceof CellInfoCdma) {
                    CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
                    CellIdentityCdma cellIdentity = cellInfoCdma.getCellIdentity();
                    rl rlVar = new rl(cellInfo.isRegistered(), true);
                    rlVar.m = cellIdentity.getLatitude();
                    rlVar.n = cellIdentity.getLongitude();
                    rlVar.j = cellIdentity.getSystemId();
                    rlVar.k = cellIdentity.getNetworkId();
                    rlVar.l = cellIdentity.getBasestationId();
                    rlVar.d = cellInfoCdma.getCellSignalStrength().getAsuLevel();
                    rlVar.c = cellInfoCdma.getCellSignalStrength().getCdmaDbm();
                    arrayList.add(rlVar);
                } else if (cellInfo instanceof CellInfoGsm) {
                    CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
                    CellIdentityGsm cellIdentity2 = cellInfoGsm.getCellIdentity();
                    rm rmVar = new rm(cellInfo.isRegistered(), true);
                    rmVar.f3127a = String.valueOf(cellIdentity2.getMcc());
                    rmVar.b = String.valueOf(cellIdentity2.getMnc());
                    rmVar.j = cellIdentity2.getLac();
                    rmVar.k = cellIdentity2.getCid();
                    rmVar.c = cellInfoGsm.getCellSignalStrength().getDbm();
                    rmVar.d = cellInfoGsm.getCellSignalStrength().getAsuLevel();
                    rmVar.m = cellIdentity2.getArfcn();
                    rmVar.n = cellIdentity2.getBsic();
                    arrayList.add(rmVar);
                } else if (cellInfo instanceof CellInfoLte) {
                    CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                    CellIdentityLte cellIdentity3 = cellInfoLte.getCellIdentity();
                    rn rnVar = new rn(cellInfo.isRegistered());
                    rnVar.f3127a = String.valueOf(cellIdentity3.getMcc());
                    rnVar.b = String.valueOf(cellIdentity3.getMnc());
                    rnVar.l = cellIdentity3.getPci();
                    rnVar.d = cellInfoLte.getCellSignalStrength().getAsuLevel();
                    rnVar.k = cellIdentity3.getCi();
                    rnVar.j = cellIdentity3.getTac();
                    rnVar.n = cellInfoLte.getCellSignalStrength().getTimingAdvance();
                    rnVar.c = cellInfoLte.getCellSignalStrength().getDbm();
                    rnVar.m = cellIdentity3.getEarfcn();
                    arrayList.add(rnVar);
                } else if (cellInfo instanceof CellInfoWcdma) {
                    CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
                    CellIdentityWcdma cellIdentity4 = cellInfoWcdma.getCellIdentity();
                    ro roVar = new ro(cellInfo.isRegistered(), true);
                    roVar.f3127a = String.valueOf(cellIdentity4.getMcc());
                    roVar.b = String.valueOf(cellIdentity4.getMnc());
                    roVar.j = cellIdentity4.getLac();
                    roVar.k = cellIdentity4.getCid();
                    roVar.l = cellIdentity4.getPsc();
                    roVar.d = cellInfoWcdma.getCellSignalStrength().getAsuLevel();
                    roVar.c = cellInfoWcdma.getCellSignalStrength().getDbm();
                    roVar.m = cellIdentity4.getUarfcn();
                    arrayList.add(roVar);
                }
            }
        }
        return arrayList;
    }

    public final void c(boolean z) {
        this.v = z;
    }

    public final void b(boolean z) {
        this.u = z;
        if (this.v) {
            return;
        }
        if (z && !this.w) {
            p();
        } else {
            if (z || !this.w) {
                return;
            }
            u();
        }
    }

    @SuppressLint({"NewApi"})
    private void b(boolean z, boolean z2) {
        if (!this.e && this.b != null && Build.VERSION.SDK_INT >= 29 && this.h.getApplicationInfo().targetSdkVersion >= 29) {
            if (this.q == null) {
                this.q = new a();
            }
            try {
                this.b.requestCellInfoUpdate(qc.a().d(), this.q);
            } catch (Throwable th) {
                com.autonavi.aps.amapapi.utils.b.a(th, "Cgi", "refreshCgi");
            }
            if (z2 || z) {
                for (int i = 0; !this.r && i < 20; i++) {
                    try {
                        Thread.sleep(5L);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        this.j = false;
        TelephonyManager telephonyManager = this.b;
        if (telephonyManager != null) {
            String networkOperator = telephonyManager.getNetworkOperator();
            this.k = networkOperator;
            if (!TextUtils.isEmpty(networkOperator)) {
                this.j = true;
            }
        }
        this.n = com.autonavi.aps.amapapi.utils.j.b();
    }

    public final void a(boolean z, boolean z2) {
        try {
            this.e = com.autonavi.aps.amapapi.utils.j.a(this.h);
            if (t()) {
                b(z, z2);
                a(v());
                a(w());
            }
            if (this.e) {
                j();
            }
        } catch (SecurityException e) {
            this.g = e.getMessage();
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "CgiManager", com.alipay.sdk.widget.d.n);
        }
    }

    public final void a(boolean z) {
        this.m.a(z);
        this.n = 0L;
        synchronized (this.p) {
            this.o = true;
        }
        u();
        this.d = null;
        this.b = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(CellLocation cellLocation) {
        try {
            String[] a2 = com.autonavi.aps.amapapi.utils.j.a(this.b);
            this.f3472a.clear();
            if (cellLocation instanceof GsmCellLocation) {
                GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
                d dVar = new d(1, true);
                dVar.f3471a = com.autonavi.aps.amapapi.utils.j.e(a2[0]);
                dVar.b = com.autonavi.aps.amapapi.utils.j.e(a2[1]);
                dVar.c = gsmCellLocation.getLac();
                dVar.d = gsmCellLocation.getCid();
                SignalStrength signalStrength = this.d;
                if (signalStrength != null) {
                    int gsmSignalStrength = signalStrength.getGsmSignalStrength();
                    dVar.s = gsmSignalStrength == 99 ? Integer.MAX_VALUE : b(gsmSignalStrength);
                }
                dVar.r = false;
                this.m.a((c) dVar);
                this.f3472a.add(dVar);
                return;
            }
            if (cellLocation instanceof CdmaCellLocation) {
                CdmaCellLocation cdmaCellLocation = (CdmaCellLocation) cellLocation;
                d dVar2 = new d(2, true);
                dVar2.f3471a = Integer.parseInt(a2[0]);
                dVar2.b = Integer.parseInt(a2[1]);
                dVar2.f = cdmaCellLocation.getBaseStationLatitude();
                dVar2.g = cdmaCellLocation.getBaseStationLongitude();
                dVar2.h = cdmaCellLocation.getSystemId();
                dVar2.i = cdmaCellLocation.getNetworkId();
                dVar2.j = cdmaCellLocation.getBaseStationId();
                SignalStrength signalStrength2 = this.d;
                if (signalStrength2 != null) {
                    dVar2.s = signalStrength2.getCdmaDbm();
                }
                dVar2.r = false;
                this.m.a((c) dVar2);
                this.f3472a.add(dVar2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void a(List<CellInfo> list) {
        d a2;
        try {
            ArrayList<d> arrayList = this.l;
            if (arrayList != null) {
                arrayList.clear();
            }
            if (list != null && list.size() > 0) {
                for (int i = 0; i < list.size(); i++) {
                    CellInfo cellInfo = list.get(i);
                    if (cellInfo != null) {
                        boolean isRegistered = cellInfo.isRegistered();
                        if (cellInfo instanceof CellInfoCdma) {
                            a2 = a((CellInfoCdma) cellInfo, isRegistered);
                        } else if (cellInfo instanceof CellInfoGsm) {
                            a2 = a((CellInfoGsm) cellInfo, isRegistered);
                        } else if (cellInfo instanceof CellInfoWcdma) {
                            a2 = a((CellInfoWcdma) cellInfo, isRegistered);
                        } else if (cellInfo instanceof CellInfoLte) {
                            a2 = a((CellInfoLte) cellInfo, isRegistered);
                        } else {
                            a2 = (Build.VERSION.SDK_INT < 29 || !xl1.OooO00o(cellInfo)) ? null : a(em1.OooO00o(cellInfo), isRegistered);
                        }
                        if (a2 != null) {
                            this.m.a((c) a2);
                            a2.m = (short) Math.min(WebSocketProtocol.PAYLOAD_SHORT_MAX, this.m.e((c) a2));
                            a2.r = true;
                            this.l.add(a2);
                        }
                    }
                }
                this.i = false;
                ArrayList<d> arrayList2 = this.l;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    this.i = true;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @SuppressLint({"NewApi"})
    private static d a(CellInfoGsm cellInfoGsm, boolean z) {
        if (cellInfoGsm == null || cellInfoGsm.getCellIdentity() == null) {
            return null;
        }
        CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
        d a2 = a(1, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getLac(), cellIdentity.getCid(), cellInfoGsm.getCellSignalStrength().getDbm());
        a2.o = cellInfoGsm.getCellIdentity().getBsic();
        a2.p = cellInfoGsm.getCellIdentity().getArfcn();
        a2.q = cellInfoGsm.getCellSignalStrength().getTimingAdvance();
        a2.s = cellInfoGsm.getCellSignalStrength().getDbm();
        return a2;
    }

    private static d a(CellInfoWcdma cellInfoWcdma, boolean z) {
        if (cellInfoWcdma == null || cellInfoWcdma.getCellIdentity() == null) {
            return null;
        }
        CellIdentityWcdma cellIdentity = cellInfoWcdma.getCellIdentity();
        d a2 = a(4, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getLac(), cellIdentity.getCid(), cellInfoWcdma.getCellSignalStrength().getDbm());
        a2.o = cellIdentity.getPsc();
        a2.p = cellInfoWcdma.getCellIdentity().getUarfcn();
        a2.s = cellInfoWcdma.getCellSignalStrength().getDbm();
        return a2;
    }

    private static d a(CellInfoLte cellInfoLte, boolean z) {
        if (cellInfoLte == null || cellInfoLte.getCellIdentity() == null) {
            return null;
        }
        CellIdentityLte cellIdentity = cellInfoLte.getCellIdentity();
        d a2 = a(3, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getTac(), cellIdentity.getCi(), cellInfoLte.getCellSignalStrength().getDbm());
        a2.o = cellIdentity.getPci();
        a2.p = cellIdentity.getEarfcn();
        a2.q = cellInfoLte.getCellSignalStrength().getTimingAdvance();
        a2.s = cellInfoLte.getCellSignalStrength().getDbm();
        return a2;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.autonavi.aps.amapapi.restruct.d a(android.telephony.CellInfoNr r14, boolean r15) {
        /*
            if (r14 == 0) goto L96
            android.telephony.CellIdentity r0 = defpackage.im1.OooO00o(r14)
            if (r0 != 0) goto La
            goto L96
        La:
            android.telephony.CellIdentity r0 = defpackage.im1.OooO00o(r14)
            android.telephony.CellIdentityNr r0 = defpackage.sm1.OooO00o(r0)
            int r1 = defpackage.km1.OooO00o(r0)
            r2 = 2147483647(0x7fffffff, float:NaN)
            r3 = 0
            if (r1 != r2) goto L33
            java.lang.String r2 = "HUAWEI"
            java.lang.String r4 = android.os.Build.MANUFACTURER
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto L33
            java.lang.String r2 = "getHwTac"
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L2f
            int r1 = com.autonavi.aps.amapapi.utils.f.b(r0, r2, r4)     // Catch: java.lang.Throwable -> L2f
            goto L33
        L2f:
            r2 = move-exception
            r2.printStackTrace()
        L33:
            long r4 = defpackage.um1.OooO00o(r0)
            java.lang.String r2 = defpackage.zl1.OooO00o(r0)     // Catch: java.lang.Throwable -> L4c
            int r2 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.Throwable -> L4c
            java.lang.String r6 = defpackage.am1.OooO00o(r0)     // Catch: java.lang.Throwable -> L4a
            int r3 = java.lang.Integer.parseInt(r6)     // Catch: java.lang.Throwable -> L4a
        L47:
            r9 = r2
            r10 = r3
            goto L52
        L4a:
            r6 = move-exception
            goto L4e
        L4c:
            r6 = move-exception
            r2 = r3
        L4e:
            r6.printStackTrace()
            goto L47
        L52:
            android.telephony.CellSignalStrength r2 = defpackage.qm1.OooO00o(r14)
            android.telephony.CellSignalStrengthNr r2 = defpackage.bm1.OooO00o(r2)
            int r13 = defpackage.cm1.OooO00o(r2)
            int r11 = defpackage.km1.OooO00o(r0)
            r12 = 0
            r7 = 5
            r8 = r15
            com.autonavi.aps.amapapi.restruct.d r15 = a(r7, r8, r9, r10, r11, r12, r13)
            r15.e = r4
            r2 = 16777215(0xffffff, float:2.3509886E-38)
            r3 = 65535(0xffff, float:9.1834E-41)
            if (r1 <= r2) goto L76
            r15.c = r3
            goto L7f
        L76:
            if (r1 <= r3) goto L7d
            r15.c = r3
            r15.q = r1
            goto L7f
        L7d:
            r15.c = r1
        L7f:
            int r1 = defpackage.mm1.OooO00o(r0)
            r15.o = r1
            int r0 = defpackage.om1.OooO00o(r0)
            r15.p = r0
            android.telephony.CellSignalStrength r14 = defpackage.qm1.OooO00o(r14)
            int r14 = r14.getDbm()
            r15.s = r14
            return r15
        L96:
            r14 = 0
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autonavi.aps.amapapi.restruct.e.a(android.telephony.CellInfoNr, boolean):com.autonavi.aps.amapapi.restruct.d");
    }

    private d a(CellInfoCdma cellInfoCdma, boolean z) {
        int i;
        if (cellInfoCdma != null && cellInfoCdma.getCellIdentity() != null) {
            CellIdentityCdma cellIdentity = cellInfoCdma.getCellIdentity();
            if (cellIdentity.getSystemId() > 0 && cellIdentity.getNetworkId() >= 0 && cellIdentity.getBasestationId() >= 0) {
                CellIdentityCdma cellIdentity2 = cellInfoCdma.getCellIdentity();
                String[] a2 = com.autonavi.aps.amapapi.utils.j.a(this.b);
                int i2 = 0;
                try {
                    i = Integer.parseInt(a2[0]);
                    try {
                        i2 = Integer.parseInt(a2[1]);
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    i = 0;
                }
                d a3 = a(2, z, i, i2, 0, 0, cellInfoCdma.getCellSignalStrength().getCdmaDbm());
                a3.h = cellIdentity2.getSystemId();
                a3.i = cellIdentity2.getNetworkId();
                a3.j = cellIdentity2.getBasestationId();
                a3.f = cellIdentity2.getLatitude();
                a3.g = cellIdentity2.getLongitude();
                a3.s = cellInfoCdma.getCellSignalStrength().getCdmaDbm();
                return a3;
            }
        }
        return null;
    }

    private static d a(int i, boolean z, int i2, int i3, int i4, int i5, int i6) {
        d dVar = new d(i, z);
        dVar.f3471a = i2;
        dVar.b = i3;
        dVar.c = i4;
        dVar.d = i5;
        dVar.k = i6;
        return dVar;
    }

    public final void a(com.autonavi.aps.amapapi.c cVar) {
        this.x = cVar;
    }
}
