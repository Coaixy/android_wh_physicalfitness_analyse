package com.byazt.yc;

import android.content.Context;
import android.os.Looper;
import android.util.SparseArray;
import com.byazt.us.ax;
import com.byazt.us.ix;
import com.byazt.us.l;
import com.byazt.us.lg;
import com.byazt.us.sl;
import com.byazt.us.v;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 724, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements l, Function {
    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        switch (((Integer) sparseArray.get(0)).intValue()) {
            case 1:
                lg createTTLiveVideoPlayer = createTTLiveVideoPlayer((Context) sparseArray.get(1), ((Boolean) sparseArray.get(2)).booleanValue(), ((Long) sparseArray.get(3)).longValue(), (JSONObject) sparseArray.get(4), (Looper) sparseArray.get(2));
                return createTTLiveVideoPlayer != null ? new v(createTTLiveVideoPlayer) : createTTLiveVideoPlayer;
            case 2:
                lg createTTVideoPlayer = createTTVideoPlayer((Context) sparseArray.get(1), (String) sparseArray.get(2));
                return createTTVideoPlayer != null ? new v(createTTVideoPlayer) : createTTVideoPlayer;
            case 3:
                preloadTTVideo((Context) sparseArray.get(1), (String) sparseArray.get(2), ((Integer) sparseArray.get(3)).intValue(), (String[]) sparseArray.get(4), (long[]) sparseArray.get(2), ((Boolean) sparseArray.get(3)).booleanValue());
                return null;
            case 4:
                return Boolean.valueOf(isTTVideoOk());
            case 5:
                openDebugLog(((Boolean) sparseArray.get(1)).booleanValue());
                return null;
            case 6:
                sl createVideoPreload = createVideoPreload();
                return createVideoPreload != null ? new ax(createVideoPreload) : createVideoPreload;
            case 7:
                com.byazt.us.st createVideoCacheDir = createVideoCacheDir();
                return createVideoCacheDir != null ? new ix(createVideoCacheDir) : createVideoCacheDir;
            case 8:
                return Integer.valueOf(st());
            default:
                return null;
        }
    }

    @Override // com.byazt.us.l
    public lg createTTLiveVideoPlayer(Context context, boolean z, long j, JSONObject jSONObject, Looper looper) {
        return new com.byazt.fw.st(context, z, j, jSONObject, looper);
    }

    @Override // com.byazt.us.l
    public lg createTTVideoPlayer(Context context, String str) {
        return new com.byazt.ok.ix(context, str);
    }

    @Override // com.byazt.us.l
    public com.byazt.us.st createVideoCacheDir() {
        return new com.byazt.jr.st();
    }

    @Override // com.byazt.us.l
    public sl createVideoPreload() {
        return new com.byazt.fy.st();
    }

    @Override // com.byazt.us.l
    public boolean isTTVideoOk() {
        return com.byazt.ok.ix.st();
    }

    @Override // com.byazt.us.l
    public void openDebugLog(boolean z) {
        com.byazt.ok.st.st(z);
    }

    @Override // com.byazt.us.l
    public void preloadTTVideo(Context context, String str, int i, String[] strArr, long[] jArr, boolean z) {
        com.byazt.ok.ix.st(context, str, i, strArr, jArr, z);
    }

    public int st() {
        return 0;
    }
}
