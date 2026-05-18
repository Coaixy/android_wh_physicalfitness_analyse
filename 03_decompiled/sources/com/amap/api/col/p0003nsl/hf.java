package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.util.SparseArray;
import com.amap.api.navi.AMapNavi;
import com.amap.api.navi.SimpleNaviListener;
import com.amap.api.navi.model.AMapLaneInfo;
import com.autonavi.amap.navicore.eyrie.AMapNaviCoreEyrieManager;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class hf extends SimpleNaviListener {

    /* renamed from: a, reason: collision with root package name */
    public static SparseArray<String> f2712a = new SparseArray<>();
    private static volatile hf d = null;
    private AMapNaviCoreEyrieManager b;
    private he c;

    private hf(Context context) {
        try {
            AMapNavi.getInstance(context).addAMapNaviListener(this);
            a(context, "horusAssets", "/horusAssets");
            StringBuilder sb = new StringBuilder();
            sb.append(context.getFilesDir().getAbsolutePath());
            String str = File.separator;
            sb.append(str);
            sb.append("horusAssets");
            sb.append(str);
            this.b = new AMapNaviCoreEyrieManager(sb.toString());
            hu.a().a(this.b);
            JSONObject jSONObject = new JSONObject(this.b.getResourceIdImageJson());
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                f2712a.put(Integer.parseInt(next), jSONObject.getString(next).toLowerCase());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void a(Context context, String str, String str2) {
        try {
            String[] list = context.getAssets().list(str);
            if (list.length > 0) {
                File file = new File(context.getFilesDir(), str2);
                if (!file.exists()) {
                    file.mkdirs();
                }
                for (String str3 : list) {
                    if (str.equals("")) {
                        a(context, str3, str2 + File.separator + str3);
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append(str);
                        String str4 = File.separator;
                        sb.append(str4);
                        sb.append(str3);
                        a(context, sb.toString(), str2 + str4 + str3);
                    }
                }
                return;
            }
            File file2 = new File(context.getFilesDir(), str2);
            InputStream open = context.getAssets().open(str);
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            byte[] bArr = new byte[1024];
            while (true) {
                int read = open.read(bArr);
                if (read == -1) {
                    fileOutputStream.flush();
                    open.close();
                    fileOutputStream.close();
                    return;
                }
                fileOutputStream.write(bArr, 0, read);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void b() {
        synchronized (AMapNavi.class) {
            try {
                if (d != null) {
                    d.c();
                    d = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void c() {
        he heVar = this.c;
        if (heVar != null) {
            heVar.b();
        }
        AMapNaviCoreEyrieManager aMapNaviCoreEyrieManager = this.b;
        if (aMapNaviCoreEyrieManager != null) {
            aMapNaviCoreEyrieManager.nativeDestroy();
        }
        f2712a.clear();
    }

    @Override // com.amap.api.navi.SimpleNaviListener, com.amap.api.navi.AMapNaviListener
    public final void hideLaneInfo() {
        super.hideLaneInfo();
        he heVar = this.c;
        if (heVar != null) {
            heVar.hideLaneInfo();
        }
    }

    @Override // com.amap.api.navi.SimpleNaviListener, com.amap.api.navi.AMapNaviListener
    public final void showLaneInfo(AMapLaneInfo aMapLaneInfo) {
        super.showLaneInfo(aMapLaneInfo);
        he heVar = this.c;
        if (heVar != null) {
            heVar.showLaneInfo(aMapLaneInfo);
        }
    }

    public static hf a(Context context) {
        synchronized (AMapNavi.class) {
            try {
                if (d == null) {
                    d = new hf(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return d;
    }

    public final void a(he heVar) {
        he heVar2 = this.c;
        if (heVar2 != null) {
            heVar2.b();
        }
        this.c = heVar;
    }

    public final void a() {
        this.c = null;
    }
}
