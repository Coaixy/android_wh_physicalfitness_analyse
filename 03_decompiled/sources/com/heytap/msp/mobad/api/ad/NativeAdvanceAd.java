package com.heytap.msp.mobad.api.ad;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.heytap.msp.mobad.api.listener.INativeAdvanceInteractInfoListener;
import com.heytap.msp.mobad.api.listener.INativeAdvanceInteractListener;
import com.heytap.msp.mobad.api.listener.INativeAdvanceLoadListener;
import com.heytap.msp.mobad.api.listener.INativeAdvanceMediaListener;
import com.heytap.msp.mobad.api.params.INativeAdFile;
import com.heytap.msp.mobad.api.params.INativeAdvanceComplianceInfo;
import com.heytap.msp.mobad.api.params.INativeAdvanceData;
import com.heytap.msp.mobad.api.params.INativeComplianceListener;
import com.heytap.msp.mobad.api.params.MediaView;
import com.heytap.msp.mobad.api.params.NativeAdvanceContainer;
import com.opos.mobad.ad.d.g;
import com.opos.mobad.ad.d.h;
import com.opos.mobad.ad.d.i;
import com.opos.mobad.ad.d.j;
import com.opos.mobad.ad.d.k;
import com.opos.mobad.ad.d.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class NativeAdvanceAd {
    private static final String TAG = "NativeAdvanceAd";
    private Context mContext;
    private c mListener;
    private volatile g mNativeAdImpl;
    private String mPosId;

    public static class a extends com.heytap.msp.mobad.api.params.a {
        private h c;
        private INativeAdvanceComplianceInfo d;

        public a(h hVar) {
            this.c = hVar;
            if (hVar.n() != null) {
                this.d = new INativeAdvanceComplianceInfo() { // from class: com.heytap.msp.mobad.api.ad.NativeAdvanceAd.a.6
                    @Override // com.heytap.msp.mobad.api.params.INativeAdvanceComplianceInfo
                    public String getAppName() {
                        return a.this.c.n().c();
                    }

                    @Override // com.heytap.msp.mobad.api.params.INativeAdvanceComplianceInfo
                    public String getAppVersion() {
                        return a.this.c.n().a();
                    }

                    @Override // com.heytap.msp.mobad.api.params.INativeAdvanceComplianceInfo
                    public String getDeveloperName() {
                        return a.this.c.n().b();
                    }
                };
            }
        }

        private int a(Map<String, Object> map, String str, int i) {
            Object obj;
            int intValue;
            return (map == null || !map.containsKey(str) || (obj = map.get(str)) == null || !(obj instanceof Integer) || (intValue = ((Integer) obj).intValue()) == 0) ? i : ((intValue >>> 24) & 255) < 77 ? (intValue & ViewCompat.MEASURED_SIZE_MASK) + 1291845632 : intValue;
        }

        private int b(Map<String, Object> map, String str, int i, int i2, int i3) {
            Object obj;
            int intValue;
            return (map == null || !map.containsKey(str) || (obj = map.get(str)) == null || !(obj instanceof Integer) || (intValue = ((Integer) obj).intValue()) < i || intValue > i2) ? i3 : intValue;
        }

        @Override // com.heytap.msp.mobad.api.params.a, com.heytap.msp.mobad.api.params.INativeAdvanceData
        public void bindMediaView(Context context, MediaView mediaView, INativeAdvanceMediaListener iNativeAdvanceMediaListener) {
            if (this.c.g() == 13) {
                this.f4886a = 16;
                this.b = 9;
            } else if (this.c.g() == 16) {
                this.f4886a = 9;
                this.b = 16;
            }
            super.bindMediaView(context, mediaView, iNativeAdvanceMediaListener);
            this.c.a(context, mediaView, new d(iNativeAdvanceMediaListener));
        }

        @Override // com.heytap.msp.mobad.api.params.INativeAdvanceData
        public void bindToComplianceView(Context context, List<View> list, final INativeComplianceListener iNativeComplianceListener, List<View> list2, final INativeComplianceListener iNativeComplianceListener2) {
            this.c.a(context, list, new h.a() { // from class: com.heytap.msp.mobad.api.ad.NativeAdvanceAd.a.1
                @Override // com.opos.mobad.ad.d.h.a
                public void a() {
                    INativeComplianceListener iNativeComplianceListener3 = iNativeComplianceListener;
                    if (iNativeComplianceListener3 == null) {
                        return;
                    }
                    iNativeComplianceListener3.onClose();
                }

                @Override // com.opos.mobad.ad.d.h.a
                public void a(View view) {
                    INativeComplianceListener iNativeComplianceListener3 = iNativeComplianceListener;
                    if (iNativeComplianceListener3 == null) {
                        return;
                    }
                    iNativeComplianceListener3.onClick(view);
                }
            }, list2, new h.a() { // from class: com.heytap.msp.mobad.api.ad.NativeAdvanceAd.a.2
                @Override // com.opos.mobad.ad.d.h.a
                public void a() {
                    INativeComplianceListener iNativeComplianceListener3 = iNativeComplianceListener2;
                    if (iNativeComplianceListener3 == null) {
                        return;
                    }
                    iNativeComplianceListener3.onClose();
                }

                @Override // com.opos.mobad.ad.d.h.a
                public void a(View view) {
                    INativeComplianceListener iNativeComplianceListener3 = iNativeComplianceListener2;
                    if (iNativeComplianceListener3 == null) {
                        return;
                    }
                    iNativeComplianceListener3.onClick(view);
                }
            });
        }

        @Override // com.heytap.msp.mobad.api.params.INativeAdvanceData
        public void bindToView(Context context, NativeAdvanceContainer nativeAdvanceContainer, List<View> list) {
            this.c.a(context, nativeAdvanceContainer, (t) null, list, (List<View>) null);
        }

        @Override // com.heytap.msp.mobad.api.params.INativeAdvanceData
        public boolean canIUse(String str) {
            return this.c.a(str);
        }

        @Override // com.heytap.msp.mobad.api.params.INativeAdvanceData
        public String getBidId() {
            return this.c.o();
        }

        @Override // com.heytap.msp.mobad.api.params.INativeAdvanceData
        public String getClickBnText() {
            return this.c.l();
        }

        @Override // com.heytap.msp.mobad.api.params.INativeAdvanceData
        public INativeAdvanceComplianceInfo getComplianceInfo() {
            return this.d;
        }

        @Override // com.heytap.msp.mobad.api.params.INativeAdvanceData
        public int getContentType() {
            return this.c.p();
        }

        @Override // com.heytap.msp.mobad.api.params.INativeAdvanceData
        public int getCreativeType() {
            return this.c.g();
        }

        @Override // com.heytap.msp.mobad.api.params.INativeAdvanceData
        public String getDesc() {
            return this.c.b();
        }

        @Override // com.heytap.msp.mobad.api.ad.IBidding
        public int getECPM() {
            return this.c.f();
        }

        @Override // com.heytap.msp.mobad.api.params.INativeAdvanceData
        public String getExtra() {
            return this.c.k();
        }

        @Override // com.heytap.msp.mobad.api.params.INativeAdvanceData
        public List<INativeAdFile> getIconFiles() {
            List<com.opos.mobad.ad.d.e> c = this.c.c();
            if (c == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (com.opos.mobad.ad.d.e eVar : c) {
                if (eVar != null) {
                    arrayList.add(new e(eVar));
                }
            }
            return arrayList;
        }

        @Override // com.heytap.msp.mobad.api.params.INativeAdvanceData
        public List<INativeAdFile> getImgFiles() {
            List<com.opos.mobad.ad.d.e> d = this.c.d();
            if (d == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (com.opos.mobad.ad.d.e eVar : d) {
                if (eVar != null) {
                    arrayList.add(new e(eVar));
                }
            }
            return arrayList;
        }

        @Override // com.heytap.msp.mobad.api.params.INativeAdvanceData
        public INativeAdFile getLogoFile() {
            com.opos.mobad.ad.d.e i = this.c.i();
            if (i == null) {
                return null;
            }
            return new e(i);
        }

        @Override // com.heytap.msp.mobad.api.params.INativeAdvanceData
        public String getTitle() {
            return this.c.a();
        }

        @Override // com.heytap.msp.mobad.api.params.INativeAdvanceData
        public int getVideoDuration() {
            return this.c.h();
        }

        @Override // com.heytap.msp.mobad.api.params.INativeAdvanceData
        public boolean isAdValid() {
            return this.c.j();
        }

        @Override // com.heytap.msp.mobad.api.ad.IBidding
        public void notifyRankLoss(int i, String str, int i2) {
            this.c.a(i, str, i2);
        }

        @Override // com.heytap.msp.mobad.api.ad.IBidding
        public void notifyRankWin(int i) {
            this.c.b(i);
        }

        @Override // com.heytap.msp.mobad.api.params.INativeAdvanceData
        public void release() {
            this.c.m();
        }

        @Override // com.heytap.msp.mobad.api.ad.IBidding
        public void setBidECPM(int i) {
            this.c.c(i);
        }

        @Override // com.heytap.msp.mobad.api.params.INativeAdvanceData
        public void setInteractListener(INativeAdvanceInteractListener iNativeAdvanceInteractListener) {
            this.c.a(new b(iNativeAdvanceInteractListener));
        }

        private int a(Map<String, Object> map, String str, int i, int i2, int i3) {
            Object obj;
            if (map == null || !map.containsKey(str) || (obj = map.get(str)) == null || !(obj instanceof Integer)) {
                return i3;
            }
            int intValue = ((Integer) obj).intValue();
            return intValue < i ? i : intValue > i2 ? i2 : intValue;
        }

        @Override // com.heytap.msp.mobad.api.params.INativeAdvanceData
        public void bindToComplianceView(Context context, List<View> list, final INativeComplianceListener iNativeComplianceListener, List<View> list2, final INativeComplianceListener iNativeComplianceListener2, List<View> list3, final INativeComplianceListener iNativeComplianceListener3) {
            this.c.a(context, list, new h.a() { // from class: com.heytap.msp.mobad.api.ad.NativeAdvanceAd.a.3
                @Override // com.opos.mobad.ad.d.h.a
                public void a() {
                    INativeComplianceListener iNativeComplianceListener4 = iNativeComplianceListener;
                    if (iNativeComplianceListener4 == null) {
                        return;
                    }
                    iNativeComplianceListener4.onClose();
                }

                @Override // com.opos.mobad.ad.d.h.a
                public void a(View view) {
                    INativeComplianceListener iNativeComplianceListener4 = iNativeComplianceListener;
                    if (iNativeComplianceListener4 == null) {
                        return;
                    }
                    iNativeComplianceListener4.onClick(view);
                }
            }, list2, new h.a() { // from class: com.heytap.msp.mobad.api.ad.NativeAdvanceAd.a.4
                @Override // com.opos.mobad.ad.d.h.a
                public void a() {
                    INativeComplianceListener iNativeComplianceListener4 = iNativeComplianceListener2;
                    if (iNativeComplianceListener4 == null) {
                        return;
                    }
                    iNativeComplianceListener4.onClose();
                }

                @Override // com.opos.mobad.ad.d.h.a
                public void a(View view) {
                    INativeComplianceListener iNativeComplianceListener4 = iNativeComplianceListener2;
                    if (iNativeComplianceListener4 == null) {
                        return;
                    }
                    iNativeComplianceListener4.onClick(view);
                }
            }, list3, new h.a() { // from class: com.heytap.msp.mobad.api.ad.NativeAdvanceAd.a.5
                @Override // com.opos.mobad.ad.d.h.a
                public void a() {
                    INativeComplianceListener iNativeComplianceListener4 = iNativeComplianceListener3;
                    if (iNativeComplianceListener4 == null) {
                        return;
                    }
                    iNativeComplianceListener4.onClose();
                }

                @Override // com.opos.mobad.ad.d.h.a
                public void a(View view) {
                    INativeComplianceListener iNativeComplianceListener4 = iNativeComplianceListener3;
                    if (iNativeComplianceListener4 == null) {
                        return;
                    }
                    iNativeComplianceListener4.onClick(view);
                }
            });
        }

        @Override // com.heytap.msp.mobad.api.params.INativeAdvanceData
        public void bindToView(Context context, NativeAdvanceContainer nativeAdvanceContainer, List<View> list, List<View> list2) {
            this.c.a(context, nativeAdvanceContainer, (t) null, list, list2);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.heytap.msp.mobad.api.params.INativeAdvanceData
        public void bindToView(Context context, NativeAdvanceContainer nativeAdvanceContainer, Map<String, Object> map, List<View> list, List<View> list2) {
            char c;
            if (map != null) {
                t.a aVar = new t.a();
                int width = nativeAdvanceContainer.getWidth() > 0 ? nativeAdvanceContainer.getWidth() : com.opos.cmn.an.h.f.a.b(context);
                int height = nativeAdvanceContainer.getHeight() > 0 ? nativeAdvanceContainer.getHeight() : com.opos.cmn.an.h.f.a.c(context);
                if (map.containsKey(INativeAdvanceData.KEY_CLOSE_BUTTON_POSITION)) {
                    Object obj = map.get(INativeAdvanceData.KEY_CLOSE_BUTTON_POSITION);
                    if (obj != null && (obj instanceof String)) {
                        String str = (String) obj;
                        switch (str.hashCode()) {
                            case -1682792238:
                                if (str.equals(INativeAdvanceData.POSITION_BOTTOM_LEFT)) {
                                    c = 1;
                                    break;
                                }
                                c = 65535;
                                break;
                            case -1140120836:
                                if (str.equals(INativeAdvanceData.POSITION_TOP_LEFT)) {
                                    c = 0;
                                    break;
                                }
                                c = 65535;
                                break;
                            case -978346553:
                                if (str.equals(INativeAdvanceData.POSITION_TOP_RIGHT)) {
                                    c = 3;
                                    break;
                                }
                                c = 65535;
                                break;
                            case -621290831:
                                if (str.equals(INativeAdvanceData.POSITION_BOTTOM_RIGHT)) {
                                    c = 2;
                                    break;
                                }
                                c = 65535;
                                break;
                            default:
                                c = 65535;
                                break;
                        }
                        if (c == 0) {
                            aVar.a(0);
                        } else if (c == 1) {
                            aVar.a(2);
                        } else if (c == 2) {
                            aVar.a(3);
                        }
                    }
                    aVar.a(1);
                }
                aVar.b(a(map, INativeAdvanceData.KEY_NATIVE_APP_INFO_LINES, 1, 2, 1));
                aVar.c(a(map, INativeAdvanceData.KEY_NATIVE_APP_INFO_START_MARGIN, 0, Integer.MAX_VALUE, 16));
                aVar.d(a(map, INativeAdvanceData.KEY_NATIVE_APP_INFO_BOTTOM_MARGIN, 0, Integer.MAX_VALUE, 38));
                aVar.e(a(map, INativeAdvanceData.KEY_NATIVE_PRIVACY_START_MARGIN, 0, Integer.MAX_VALUE, 16));
                aVar.f(a(map, INativeAdvanceData.KEY_NATIVE_PRIVACY_BOTTOM_MARGIN, 0, Integer.MAX_VALUE, 16));
                aVar.g(a(map, INativeAdvanceData.KEY_NATIVE_AD_BUTTON_WIDTH, 44, Integer.MAX_VALUE, 74));
                aVar.h(a(map, INativeAdvanceData.KEY_NATIVE_AD_BUTTON_HEIGHT, 28, 100, 32));
                aVar.i(a(map, INativeAdvanceData.KEY_NATIVE_AD_BUTTON_END_MARGIN, 0, Integer.MAX_VALUE, 16));
                aVar.j(a(map, INativeAdvanceData.KEY_NATIVE_AD_BUTTON_BOTTOM_MARGIN, 0, Integer.MAX_VALUE, 16));
                aVar.k(a(map, INativeAdvanceData.KEY_NATIVE_AD_BUTTON_TEXT_SIZE, 10, 36, 12));
                aVar.l(a(map, INativeAdvanceData.KEY_NATIVE_AD_BUTTON_BORDER_RADIUS, 0, 50, 50));
                aVar.m(a(map, INativeAdvanceData.KEY_NATIVE_AD_BUTTON_BACKGROUND_COLOR, -16777216));
                aVar.n(a(map, INativeAdvanceData.KEY_NATIVE_AD_BUTTON_TEXT_COLOR, -1));
                aVar.o(a(map, INativeAdvanceData.KEY_NATIVE_AD_BUTTON_BORDER_COLOR, Integer.MIN_VALUE, Integer.MAX_VALUE, 0));
                aVar.p(b(map, INativeAdvanceData.KEY_NATIVE_AD_IS_SHOW_INTERACTIVE_COMPONENT, 0, 1, 0));
                aVar.q(a(map, INativeAdvanceData.KEY_NATIVE_AD_INTERACTIVE_COMPONENT_START_MARGIN, 0, width, 12));
                aVar.r(a(map, INativeAdvanceData.KEY_NATIVE_AD_INTERACTIVE_COMPONENT_TOP_MARGIN, 0, height, 12));
                aVar.s(b(map, INativeAdvanceData.KEY_NATIVE_AD_INTERACTIVE_COMPONENT_SIZE_TYPE, 0, 1, 0));
                this.c.a(context, nativeAdvanceContainer, aVar.a(), list, list2);
                return;
            }
            this.c.a(context, nativeAdvanceContainer, (t) null, list, list2);
        }
    }

    public static class b implements i {

        /* renamed from: a, reason: collision with root package name */
        private INativeAdvanceInteractListener f4877a;

        public b(INativeAdvanceInteractListener iNativeAdvanceInteractListener) {
            this.f4877a = iNativeAdvanceInteractListener;
        }

        @Override // com.opos.mobad.ad.d.i
        public void a() {
            INativeAdvanceInteractListener iNativeAdvanceInteractListener = this.f4877a;
            if (iNativeAdvanceInteractListener == null || !(iNativeAdvanceInteractListener instanceof INativeAdvanceInteractInfoListener)) {
                return;
            }
            ((INativeAdvanceInteractInfoListener) iNativeAdvanceInteractListener).onClose();
        }

        @Override // com.opos.mobad.ad.d.i
        public void b() {
            INativeAdvanceInteractListener iNativeAdvanceInteractListener = this.f4877a;
            if (iNativeAdvanceInteractListener != null) {
                iNativeAdvanceInteractListener.onShow();
            }
        }

        @Override // com.opos.mobad.ad.d.i
        public void a(int i) {
            INativeAdvanceInteractListener iNativeAdvanceInteractListener = this.f4877a;
            if (iNativeAdvanceInteractListener != null) {
                if (iNativeAdvanceInteractListener instanceof INativeAdvanceInteractInfoListener) {
                    ((INativeAdvanceInteractInfoListener) iNativeAdvanceInteractListener).onClick(i);
                } else {
                    iNativeAdvanceInteractListener.onClick();
                }
            }
        }

        @Override // com.opos.mobad.ad.d.i
        public void a(int i, String str) {
            INativeAdvanceInteractListener iNativeAdvanceInteractListener = this.f4877a;
            if (iNativeAdvanceInteractListener != null) {
                iNativeAdvanceInteractListener.onError(i, str);
            }
        }
    }

    public static class c implements j {

        /* renamed from: a, reason: collision with root package name */
        private INativeAdvanceLoadListener f4878a;

        public c(INativeAdvanceLoadListener iNativeAdvanceLoadListener) {
            this.f4878a = iNativeAdvanceLoadListener;
        }

        @Override // com.opos.mobad.ad.d.a
        public void a(int i, String str) {
            INativeAdvanceLoadListener iNativeAdvanceLoadListener = this.f4878a;
            if (iNativeAdvanceLoadListener != null) {
                iNativeAdvanceLoadListener.onAdFailed(i, str);
            }
        }

        @Override // com.opos.mobad.ad.d.a
        public void a(List<h> list) {
            ArrayList arrayList;
            if (this.f4878a != null) {
                if (list != null) {
                    arrayList = new ArrayList();
                    Iterator<h> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new a(it.next()));
                    }
                } else {
                    arrayList = null;
                }
                this.f4878a.onAdSuccess(arrayList);
            }
        }
    }

    public static class d implements k {

        /* renamed from: a, reason: collision with root package name */
        private INativeAdvanceMediaListener f4879a;

        public d(INativeAdvanceMediaListener iNativeAdvanceMediaListener) {
            this.f4879a = iNativeAdvanceMediaListener;
        }

        @Override // com.opos.mobad.ad.d.k
        public void a() {
            INativeAdvanceMediaListener iNativeAdvanceMediaListener = this.f4879a;
            if (iNativeAdvanceMediaListener != null) {
                iNativeAdvanceMediaListener.onVideoPlayStart();
            }
        }

        @Override // com.opos.mobad.ad.d.k
        public void b() {
            INativeAdvanceMediaListener iNativeAdvanceMediaListener = this.f4879a;
            if (iNativeAdvanceMediaListener != null) {
                iNativeAdvanceMediaListener.onVideoPlayComplete();
            }
        }

        @Override // com.opos.mobad.ad.d.k
        public void a(int i, String str) {
            INativeAdvanceMediaListener iNativeAdvanceMediaListener = this.f4879a;
            if (iNativeAdvanceMediaListener != null) {
                iNativeAdvanceMediaListener.onVideoPlayError(i, str);
            }
        }
    }

    public static class e implements INativeAdFile {

        /* renamed from: a, reason: collision with root package name */
        private com.opos.mobad.ad.d.e f4880a;

        public e(com.opos.mobad.ad.d.e eVar) {
            this.f4880a = eVar;
        }

        @Override // com.heytap.msp.mobad.api.params.INativeAdFile
        public String getMd5() {
            return this.f4880a.a();
        }

        @Override // com.heytap.msp.mobad.api.params.INativeAdFile
        public String getUrl() {
            return this.f4880a.a();
        }
    }

    public NativeAdvanceAd(Context context, String str, INativeAdvanceLoadListener iNativeAdvanceLoadListener) {
        if (context == null || TextUtils.isEmpty(str) || iNativeAdvanceLoadListener == null) {
            Log.e(TAG, "NativeAd Constructor param context and posId and iNativeAdListener can't be null.");
            return;
        }
        this.mContext = context;
        this.mPosId = str;
        this.mListener = getLoadListener(iNativeAdvanceLoadListener);
        initImplIfNeed();
    }

    private boolean initImplIfNeed() {
        if (this.mNativeAdImpl != null) {
            return true;
        }
        if (this.mContext == null || TextUtils.isEmpty(this.mPosId)) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.mNativeAdImpl != null) {
                    return true;
                }
                this.mNativeAdImpl = com.heytap.msp.mobad.api.a.a().a(this.mContext.getApplicationContext(), this.mPosId, this.mListener);
                return this.mNativeAdImpl != null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void destroyAd() {
        if (this.mNativeAdImpl != null) {
            this.mNativeAdImpl.b();
        }
        this.mContext = null;
        this.mPosId = null;
    }

    public int getECPM() {
        if (this.mNativeAdImpl == null) {
            return 0;
        }
        this.mNativeAdImpl.f();
        return 0;
    }

    public c getLoadListener(INativeAdvanceLoadListener iNativeAdvanceLoadListener) {
        return new c(iNativeAdvanceLoadListener);
    }

    public void loadAd() {
        loadInter((List<String>) null);
    }

    public void loadAdWithData(String str) {
        loadInter(str);
    }

    public void loadInter(String str) {
        if (initImplIfNeed()) {
            this.mNativeAdImpl.a(str);
            return;
        }
        c cVar = this.mListener;
        if (cVar != null) {
            cVar.a(-1, "inter ad create fail");
        }
    }

    private void loadInter(List<String> list) {
        if (initImplIfNeed()) {
            if (list == null) {
                this.mNativeAdImpl.a();
                return;
            } else {
                this.mNativeAdImpl.a(list);
                return;
            }
        }
        c cVar = this.mListener;
        if (cVar != null) {
            cVar.a(-1, "inter ad create fail");
        }
    }

    public void loadAd(List<String> list) {
        if (list != null && list.size() > 0) {
            loadInter(new ArrayList(list));
            return;
        }
        c cVar = this.mListener;
        if (cVar != null) {
            cVar.a(10701, "load error, please check you bidIds");
        }
    }
}
