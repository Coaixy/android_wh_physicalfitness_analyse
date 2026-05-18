package com.amap.api.navi;

import android.annotation.SuppressLint;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.amap.api.col.p0003nsl.et;
import com.amap.api.col.p0003nsl.fa;
import com.amap.api.col.p0003nsl.fb;
import com.amap.api.col.p0003nsl.ff;
import com.amap.api.col.p0003nsl.fg;
import com.amap.api.col.p0003nsl.fh;
import com.amap.api.col.p0003nsl.ga;
import com.amap.api.col.p0003nsl.hx;
import com.amap.api.col.p0003nsl.ib;
import com.amap.api.col.p0003nsl.ic;
import com.amap.api.col.p0003nsl.id;
import com.amap.api.navi.model.AMapCarInfo;
import com.amap.api.navi.model.NaviPoi;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class AmapRouteActivity extends CheckPermissionsActivity {
    public static final String CAR_INFO = "car_info";
    public static final int DEFAULT_ORIENTATION = 999;
    public static final int PAGE_STACK_LENGTH = 32;
    public static final String POI_DATA = "data";
    public static final String POI_END = "end_poi";
    public static final String POI_START = "start_poi";
    public static final String POI_WAYS = "ways";
    public static final String THEME_DATA = "theme";
    public static final String THEME_ID = "themeId";
    public static boolean isMuteMode = false;
    private et currentModule;
    private ff naviPage;
    private fg routePage;
    private fh searchPage;
    public int orientation = 999;
    private int pageStackLength = 0;
    private int pageStackTop = -1;
    private fa[] pageStack = new fa[32];
    private boolean isResumed = false;
    private fb searchResult = new fb();

    private boolean backScr(Bundle bundle) {
        try {
            int i = this.pageStackLength;
            if ((i != 1 || this.currentModule == null) && i > 1) {
                this.pageStackLength = i - 1;
                int i2 = (this.pageStackTop + 31) % 32;
                this.pageStackTop = i2;
                fa faVar = this.pageStack[i2];
                faVar.b = bundle;
                switchScr(faVar);
                return true;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return false;
    }

    private et creator(fa faVar) {
        int i = faVar.f2602a;
        if (i == 1) {
            if (this.routePage == null) {
                this.routePage = new fg(this);
            }
            return this.routePage;
        }
        if (i == 2) {
            if (this.naviPage == null) {
                this.naviPage = new ff(this);
            }
            return this.naviPage;
        }
        if (i != 3) {
            return null;
        }
        if (this.searchPage == null) {
            this.searchPage = new fh(this);
        }
        return this.searchPage;
    }

    private void initPoi(Bundle bundle) {
        NaviPoi naviPoi;
        NaviPoi naviPoi2;
        NaviPoi naviPoi3 = (NaviPoi) bundle.getParcelable(POI_START);
        NaviPoi naviPoi4 = (NaviPoi) bundle.getParcelable(POI_END);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(POI_WAYS);
        NaviPoi naviPoi5 = null;
        if (!hx.a(naviPoi3)) {
            naviPoi3 = null;
        }
        if (!hx.a(naviPoi4)) {
            naviPoi4 = null;
        }
        if (parcelableArrayList == null || parcelableArrayList.size() <= 0 || !hx.a((NaviPoi) parcelableArrayList.get(0))) {
            naviPoi = null;
        } else {
            naviPoi = (NaviPoi) parcelableArrayList.get(0);
            if (TextUtils.isEmpty(naviPoi.getName())) {
                naviPoi.setName("途经点1");
            }
        }
        if (parcelableArrayList == null || parcelableArrayList.size() <= 1 || !hx.a((NaviPoi) parcelableArrayList.get(1))) {
            naviPoi2 = null;
        } else {
            naviPoi2 = (NaviPoi) parcelableArrayList.get(1);
            if (TextUtils.isEmpty(naviPoi2.getName())) {
                naviPoi2.setName("途经点2");
            }
        }
        if (parcelableArrayList != null && parcelableArrayList.size() > 2 && hx.a((NaviPoi) parcelableArrayList.get(2))) {
            naviPoi5 = (NaviPoi) parcelableArrayList.get(2);
            if (TextUtils.isEmpty(naviPoi5.getName())) {
                naviPoi5.setName("途经点3");
            }
        }
        if (naviPoi3 != null && TextUtils.isEmpty(naviPoi3.getName())) {
            naviPoi3.setName("起点");
        }
        if (naviPoi4 != null && TextUtils.isEmpty(naviPoi4.getName())) {
            naviPoi4.setName("终点");
        }
        this.searchResult.f(naviPoi4);
        this.searchResult.b(naviPoi3);
        this.searchResult.c(naviPoi);
        this.searchResult.d(naviPoi2);
        this.searchResult.e(naviPoi5);
        this.searchResult.a(parcelableArrayList);
    }

    private void switchScr(fa faVar) {
        try {
            et etVar = this.currentModule;
            if (etVar != null) {
                etVar.c();
                this.currentModule.a();
            }
            et creator = creator(faVar);
            this.currentModule = creator;
            if (creator != null) {
                creator.a(faVar.b);
                if (this.isResumed) {
                    this.currentModule.b();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void addPositionMarker(AMapNaviMarkerOptions aMapNaviMarkerOptions) {
        if (this.currentModule instanceof ff) {
            this.naviPage.a(aMapNaviMarkerOptions);
        }
    }

    public void closeScr() {
        try {
            if (backScr(null)) {
                return;
            }
            finish();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public fb getSearchResult() {
        return this.searchResult;
    }

    public void newScr(fa faVar) {
        try {
            Log.e("AmapRouteActivity", "PageType = [" + faVar.f2602a + "], top = [" + this.pageStackTop + "], length=[" + this.pageStackLength + "]");
            this.pageStackLength = this.pageStackLength + 1;
            switchScr(faVar);
            int i = (this.pageStackTop + 1) % 32;
            this.pageStackTop = i;
            this.pageStack[i] = faVar;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        et etVar;
        try {
            etVar = this.currentModule;
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (etVar == null || etVar.d()) {
            if (backScr(null)) {
                return;
            }
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        try {
            super.onConfigurationChanged(configuration);
            et etVar = this.currentModule;
            if (etVar != null) {
                etVar.e();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Activity
    @SuppressLint({"WrongConstant"})
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            requestWindowFeature(1);
            getWindow().addFlags(1024);
            getWindow().setSoftInputMode(32);
            getWindow().setFormat(-3);
            this.orientation = getRequestedOrientation();
            Bundle bundleExtra = getIntent().getBundleExtra(THEME_DATA);
            ib.b(this, bundleExtra != null ? bundleExtra.getInt(THEME_ID) : R.style.AMapNavTheme);
            Bundle bundleExtra2 = getIntent().getBundleExtra("data");
            AMapCarInfo aMapCarInfo = (AMapCarInfo) bundleExtra2.getParcelable(CAR_INFO);
            AmapNaviType naviType = AmapNaviPage.getInstance().getNaviType();
            AmapNaviType amapNaviType = AmapNaviType.MOTORCYCLE;
            if (naviType == amapNaviType) {
                if (aMapCarInfo == null) {
                    aMapCarInfo = new AMapCarInfo();
                }
                aMapCarInfo.setCarType("11");
            }
            this.searchResult.a(aMapCarInfo);
            initPoi(bundleExtra2);
            bundleExtra2.putInt("from", 4);
            int routeStrategy = AmapNaviPage.getInstance().getRouteStrategy();
            if (routeStrategy == -1) {
                routeStrategy = id.a(this);
            } else if (AmapNaviPage.getInstance().getNaviType() == amapNaviType) {
                boolean[] b = ic.b(routeStrategy);
                ga.f(this, b[0]);
                ga.g(this, b[1]);
                ga.h(this, b[2]);
                ga.i(this, b[3]);
            } else {
                boolean[] a2 = ic.a(routeStrategy);
                ga.b(this, a2[0]);
                ga.c(this, a2[1]);
                ga.d(this, a2[2]);
                ga.e(this, a2[3]);
            }
            newScr(new fa(AmapNaviPage.getInstance().isNaviPage() ? 2 : 1, bundleExtra2));
            AmapNaviPage.getInstance().onRouteActivityCreated(this);
            INaviInfoCallback callback = AmapNaviPage.getInstance().getCallback();
            if (callback != null) {
                callback.onStrategyChanged(routeStrategy);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        try {
            et etVar = this.currentModule;
            if (etVar != null) {
                etVar.a();
            }
            if (AmapNaviPage.getInstance().needDestroyManagerOnExit()) {
                AMapNavi.destroy();
            }
            ib.a();
            try {
                INaviInfoCallback callback = AmapNaviPage.getInstance().getCallback();
                if (callback != null) {
                    callback.onExitPage(2);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            AmapNaviPage.getInstance().onRouteActivityDestroyed();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onPause() {
        try {
            super.onPause();
            this.isResumed = false;
            et etVar = this.currentModule;
            if (etVar != null) {
                etVar.c();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        finish();
    }

    @Override // com.amap.api.navi.CheckPermissionsActivity, android.app.Activity
    public void onResume() {
        try {
            super.onResume();
            this.isResumed = true;
            et etVar = this.currentModule;
            if (etVar != null) {
                etVar.b();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        try {
            super.onSaveInstanceState(bundle);
            et etVar = this.currentModule;
            if (etVar != null) {
                etVar.b(bundle);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        try {
            super.onStart();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        try {
            super.onStop();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void removePositionMarker(AMapNaviMarkerOptions aMapNaviMarkerOptions) {
        if (this.currentModule instanceof ff) {
            this.naviPage.c(aMapNaviMarkerOptions);
        }
    }

    public void updateMarkerPosition(AMapNaviMarkerOptions aMapNaviMarkerOptions) {
        if (this.currentModule instanceof ff) {
            this.naviPage.b(aMapNaviMarkerOptions);
        }
    }

    public void closeScr(Bundle bundle) {
        try {
            if (backScr(bundle)) {
                return;
            }
            finish();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
