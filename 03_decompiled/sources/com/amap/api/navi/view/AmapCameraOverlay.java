package com.amap.api.navi.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.amap.api.col.p0003nsl.ib;
import com.amap.api.col.p0003nsl.nv;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.BitmapDescriptorFactory;
import com.amap.api.maps.model.Marker;
import com.amap.api.navi.R;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@SuppressLint({"NewApi"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class AmapCameraOverlay {
    private BitmapDescriptor mBusLeftIcon;
    private BitmapDescriptor mBusRightIcon;
    private BitmapDescriptor mCameraIcon;
    private BitmapDescriptor mCameraLeftIcon;
    private BitmapDescriptor mCameraRightIcon;
    private Context mContext;
    private BitmapDescriptor mRedLeftIcon;
    private BitmapDescriptor mRedRightIcon;
    private Resources mResources;
    private Bitmap mSpeedLeftIcon;
    private Bitmap mSpeedRightIcon;
    private BitmapDescriptor mYingjiLeftIcon;
    private BitmapDescriptor mYingjiRightIcon;
    private Map<String, List<Marker>> markerMap = new HashMap();
    private boolean mLastFlag = false;
    private boolean mIsCameraVisible = true;
    private boolean mIsRouteVisible = true;

    public AmapCameraOverlay(Context context) {
        this.mCameraIcon = null;
        this.mBusLeftIcon = null;
        this.mBusRightIcon = null;
        this.mCameraRightIcon = null;
        this.mCameraLeftIcon = null;
        this.mYingjiRightIcon = null;
        this.mYingjiLeftIcon = null;
        this.mRedRightIcon = null;
        this.mRedLeftIcon = null;
        this.mSpeedRightIcon = null;
        this.mSpeedLeftIcon = null;
        try {
            this.mContext = context;
            Resources b = ib.b(context);
            this.mResources = b;
            this.mCameraIcon = BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeResource(b, R.drawable.amap_navi_cameraicon));
            this.mBusLeftIcon = BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeResource(this.mResources, R.drawable.amap_navi_edog_bus_lane_left));
            this.mBusRightIcon = BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeResource(this.mResources, R.drawable.amap_navi_edog_bus_lane_right));
            this.mCameraLeftIcon = BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeResource(this.mResources, R.drawable.amap_navi_edog_camera_left));
            this.mCameraRightIcon = BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeResource(this.mResources, R.drawable.amap_navi_edog_camera_right));
            this.mYingjiLeftIcon = BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeResource(this.mResources, R.drawable.amap_navi_edog_emergency_left));
            this.mYingjiRightIcon = BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeResource(this.mResources, R.drawable.amap_navi_edog_emergency_right));
            this.mRedLeftIcon = BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeResource(this.mResources, R.drawable.amap_navi_edog_light_left));
            this.mRedRightIcon = BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeResource(this.mResources, R.drawable.amap_navi_edog_light_right));
            this.mSpeedRightIcon = BitmapFactory.decodeResource(this.mResources, R.drawable.amap_navi_edog_unknown_right);
            this.mSpeedLeftIcon = BitmapFactory.decodeResource(this.mResources, R.drawable.amap_navi_edog_unknown_left);
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "CameraOverlay", "CameraOverlay()");
        }
    }

    public void destroy() {
        try {
            removeAllCamera();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0214 A[Catch: all -> 0x004e, TryCatch #0 {all -> 0x004e, blocks: (B:9:0x000b, B:12:0x0010, B:16:0x0017, B:18:0x0045, B:20:0x026e, B:21:0x0051, B:23:0x0056, B:24:0x005d, B:27:0x006c, B:29:0x009a, B:32:0x00a1, B:45:0x0269, B:47:0x00c4, B:49:0x00e1, B:50:0x00e6, B:52:0x00f2, B:55:0x00f9, B:57:0x00e4, B:58:0x0100, B:60:0x0120, B:61:0x0125, B:63:0x0131, B:66:0x0138, B:68:0x0123, B:69:0x0141, B:71:0x0161, B:72:0x0166, B:74:0x0172, B:77:0x0179, B:79:0x0164, B:81:0x0181, B:83:0x01a0, B:84:0x01a5, B:86:0x01b1, B:89:0x01b8, B:91:0x01a3, B:92:0x01c0, B:96:0x01dd, B:98:0x01fd, B:99:0x020f, B:101:0x0214, B:102:0x021b, B:104:0x0220, B:105:0x0225, B:107:0x025c, B:110:0x0263, B:112:0x0223, B:114:0x0207, B:115:0x01ed, B:118:0x005a, B:120:0x0276, B:121:0x0286, B:123:0x028c, B:125:0x0298, B:127:0x02c9, B:133:0x02cc, B:134:0x02dd, B:136:0x02e3, B:139:0x02ed, B:140:0x02f1, B:142:0x02f7, B:6:0x0304), top: B:8:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0220 A[Catch: all -> 0x004e, TryCatch #0 {all -> 0x004e, blocks: (B:9:0x000b, B:12:0x0010, B:16:0x0017, B:18:0x0045, B:20:0x026e, B:21:0x0051, B:23:0x0056, B:24:0x005d, B:27:0x006c, B:29:0x009a, B:32:0x00a1, B:45:0x0269, B:47:0x00c4, B:49:0x00e1, B:50:0x00e6, B:52:0x00f2, B:55:0x00f9, B:57:0x00e4, B:58:0x0100, B:60:0x0120, B:61:0x0125, B:63:0x0131, B:66:0x0138, B:68:0x0123, B:69:0x0141, B:71:0x0161, B:72:0x0166, B:74:0x0172, B:77:0x0179, B:79:0x0164, B:81:0x0181, B:83:0x01a0, B:84:0x01a5, B:86:0x01b1, B:89:0x01b8, B:91:0x01a3, B:92:0x01c0, B:96:0x01dd, B:98:0x01fd, B:99:0x020f, B:101:0x0214, B:102:0x021b, B:104:0x0220, B:105:0x0225, B:107:0x025c, B:110:0x0263, B:112:0x0223, B:114:0x0207, B:115:0x01ed, B:118:0x005a, B:120:0x0276, B:121:0x0286, B:123:0x028c, B:125:0x0298, B:127:0x02c9, B:133:0x02cc, B:134:0x02dd, B:136:0x02e3, B:139:0x02ed, B:140:0x02f1, B:142:0x02f7, B:6:0x0304), top: B:8:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0223 A[Catch: all -> 0x004e, TryCatch #0 {all -> 0x004e, blocks: (B:9:0x000b, B:12:0x0010, B:16:0x0017, B:18:0x0045, B:20:0x026e, B:21:0x0051, B:23:0x0056, B:24:0x005d, B:27:0x006c, B:29:0x009a, B:32:0x00a1, B:45:0x0269, B:47:0x00c4, B:49:0x00e1, B:50:0x00e6, B:52:0x00f2, B:55:0x00f9, B:57:0x00e4, B:58:0x0100, B:60:0x0120, B:61:0x0125, B:63:0x0131, B:66:0x0138, B:68:0x0123, B:69:0x0141, B:71:0x0161, B:72:0x0166, B:74:0x0172, B:77:0x0179, B:79:0x0164, B:81:0x0181, B:83:0x01a0, B:84:0x01a5, B:86:0x01b1, B:89:0x01b8, B:91:0x01a3, B:92:0x01c0, B:96:0x01dd, B:98:0x01fd, B:99:0x020f, B:101:0x0214, B:102:0x021b, B:104:0x0220, B:105:0x0225, B:107:0x025c, B:110:0x0263, B:112:0x0223, B:114:0x0207, B:115:0x01ed, B:118:0x005a, B:120:0x0276, B:121:0x0286, B:123:0x028c, B:125:0x0298, B:127:0x02c9, B:133:0x02cc, B:134:0x02dd, B:136:0x02e3, B:139:0x02ed, B:140:0x02f1, B:142:0x02f7, B:6:0x0304), top: B:8:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0207 A[Catch: all -> 0x004e, TryCatch #0 {all -> 0x004e, blocks: (B:9:0x000b, B:12:0x0010, B:16:0x0017, B:18:0x0045, B:20:0x026e, B:21:0x0051, B:23:0x0056, B:24:0x005d, B:27:0x006c, B:29:0x009a, B:32:0x00a1, B:45:0x0269, B:47:0x00c4, B:49:0x00e1, B:50:0x00e6, B:52:0x00f2, B:55:0x00f9, B:57:0x00e4, B:58:0x0100, B:60:0x0120, B:61:0x0125, B:63:0x0131, B:66:0x0138, B:68:0x0123, B:69:0x0141, B:71:0x0161, B:72:0x0166, B:74:0x0172, B:77:0x0179, B:79:0x0164, B:81:0x0181, B:83:0x01a0, B:84:0x01a5, B:86:0x01b1, B:89:0x01b8, B:91:0x01a3, B:92:0x01c0, B:96:0x01dd, B:98:0x01fd, B:99:0x020f, B:101:0x0214, B:102:0x021b, B:104:0x0220, B:105:0x0225, B:107:0x025c, B:110:0x0263, B:112:0x0223, B:114:0x0207, B:115:0x01ed, B:118:0x005a, B:120:0x0276, B:121:0x0286, B:123:0x028c, B:125:0x0298, B:127:0x02c9, B:133:0x02cc, B:134:0x02dd, B:136:0x02e3, B:139:0x02ed, B:140:0x02f1, B:142:0x02f7, B:6:0x0304), top: B:8:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01fd A[Catch: all -> 0x004e, TryCatch #0 {all -> 0x004e, blocks: (B:9:0x000b, B:12:0x0010, B:16:0x0017, B:18:0x0045, B:20:0x026e, B:21:0x0051, B:23:0x0056, B:24:0x005d, B:27:0x006c, B:29:0x009a, B:32:0x00a1, B:45:0x0269, B:47:0x00c4, B:49:0x00e1, B:50:0x00e6, B:52:0x00f2, B:55:0x00f9, B:57:0x00e4, B:58:0x0100, B:60:0x0120, B:61:0x0125, B:63:0x0131, B:66:0x0138, B:68:0x0123, B:69:0x0141, B:71:0x0161, B:72:0x0166, B:74:0x0172, B:77:0x0179, B:79:0x0164, B:81:0x0181, B:83:0x01a0, B:84:0x01a5, B:86:0x01b1, B:89:0x01b8, B:91:0x01a3, B:92:0x01c0, B:96:0x01dd, B:98:0x01fd, B:99:0x020f, B:101:0x0214, B:102:0x021b, B:104:0x0220, B:105:0x0225, B:107:0x025c, B:110:0x0263, B:112:0x0223, B:114:0x0207, B:115:0x01ed, B:118:0x005a, B:120:0x0276, B:121:0x0286, B:123:0x028c, B:125:0x0298, B:127:0x02c9, B:133:0x02cc, B:134:0x02dd, B:136:0x02e3, B:139:0x02ed, B:140:0x02f1, B:142:0x02f7, B:6:0x0304), top: B:8:0x000b }] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [int] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void draw(com.amap.api.maps.AMap r19, com.amap.api.navi.model.AMapNaviCameraInfo[] r20) {
        /*
            Method dump skipped, instructions count: 787
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.navi.view.AmapCameraOverlay.draw(com.amap.api.maps.AMap, com.amap.api.navi.model.AMapNaviCameraInfo[]):void");
    }

    public void removeAllCamera() {
        try {
            Iterator<List<Marker>> it = this.markerMap.values().iterator();
            while (it.hasNext()) {
                Iterator<Marker> it2 = it.next().iterator();
                while (it2.hasNext()) {
                    it2.next().remove();
                }
            }
            this.markerMap.clear();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setAllCameraVisible(boolean z) {
        try {
            this.mIsCameraVisible = z;
            Iterator<List<Marker>> it = this.markerMap.values().iterator();
            while (it.hasNext()) {
                Iterator<Marker> it2 = it.next().iterator();
                while (it2.hasNext()) {
                    it2.next().setVisible(this.mIsCameraVisible && this.mIsRouteVisible);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setBusBitmap(Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap != null) {
            try {
                this.mBusLeftIcon = BitmapDescriptorFactory.fromBitmap(bitmap);
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        }
        if (bitmap2 != null) {
            this.mBusRightIcon = BitmapDescriptorFactory.fromBitmap(bitmap2);
        }
    }

    public void setCameraBitmap(Bitmap bitmap) {
        if (bitmap != null) {
            try {
                this.mCameraIcon = BitmapDescriptorFactory.fromBitmap(bitmap);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public void setCameraMoniterBitmap(Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap != null) {
            try {
                this.mCameraLeftIcon = BitmapDescriptorFactory.fromBitmap(bitmap);
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        if (bitmap2 != null) {
            this.mCameraRightIcon = BitmapDescriptorFactory.fromBitmap(bitmap2);
        }
    }

    public void setEmergencyBitmap(Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap != null) {
            try {
                this.mYingjiLeftIcon = BitmapDescriptorFactory.fromBitmap(bitmap);
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        if (bitmap2 != null) {
            this.mYingjiRightIcon = BitmapDescriptorFactory.fromBitmap(bitmap2);
        }
    }

    public void setRedLightBitmap(Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap != null) {
            try {
                this.mRedLeftIcon = BitmapDescriptorFactory.fromBitmap(bitmap);
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        }
        if (bitmap2 != null) {
            this.mRedRightIcon = BitmapDescriptorFactory.fromBitmap(bitmap2);
        }
    }

    public void setRouteOverlayVisible(boolean z) {
        try {
            this.mIsRouteVisible = z;
            Iterator<List<Marker>> it = this.markerMap.values().iterator();
            while (it.hasNext()) {
                Iterator<Marker> it2 = it.next().iterator();
                while (it2.hasNext()) {
                    it2.next().setVisible(this.mIsCameraVisible && this.mIsRouteVisible);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
