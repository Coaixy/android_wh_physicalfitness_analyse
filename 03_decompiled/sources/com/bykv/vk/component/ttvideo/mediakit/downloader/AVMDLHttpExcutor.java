package com.bykv.vk.component.ttvideo.mediakit.downloader;

import android.annotation.SuppressLint;
import com.byazt.lx.ax;
import com.byazt.lx.e;
import com.byazt.lx.ek;
import com.byazt.lx.ix;
import com.byazt.lx.re;
import com.byazt.lx.sl;
import com.byazt.lx.t;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoaderConfigure;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLLog;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class AVMDLHttpExcutor {
    private static final String TAG = "AVMDLHttpExcutor";
    private static sl okHttpClient;

    public static String buildRangeHeader(long j, long j2) {
        String formRangeStrBySize = formRangeStrBySize(j, j2);
        if (formRangeStrBySize == null) {
            return null;
        }
        return "bytes=".concat(formRangeStrBySize);
    }

    @SuppressLint({"CI_DefaultLocale"})
    public static AVMDLResponse excute(AVMDLRequest aVMDLRequest, int i) throws IOException {
        ax.st stVar = new ax.st();
        stVar.st(aVMDLRequest.urls[i]);
        stVar.st("GET", (ek) null);
        stVar.st(toOkHttpHeaders(aVMDLRequest));
        ix st = getOkHttpClient().st(stVar.ix());
        try {
            long currentTimeMillis = System.currentTimeMillis();
            e ix = st.ix();
            long currentTimeMillis2 = System.currentTimeMillis();
            aVMDLRequest.mCurlUrlIndex = i;
            String.format("http open cost time:%d url:%s", Long.valueOf(currentTimeMillis2 - currentTimeMillis), aVMDLRequest.urls[i]);
            return new AVMDLResponse(aVMDLRequest, ix, st);
        } catch (Exception e) {
            AVMDLLog.e(TAG, "request exception is " + e.getLocalizedMessage());
            throw e;
        }
    }

    public static String formRangeStrByPos(long j, long j2) {
        if (j >= 0 && j2 > 0) {
            return j + "-" + j2;
        }
        if (j >= 0) {
            return j + "-";
        }
        if (j >= 0 || j2 <= 0) {
            return null;
        }
        return "-".concat(String.valueOf(j2));
    }

    public static String formRangeStrBySize(long j, long j2) {
        return formRangeStrByPos(j, j2 > 0 ? (j2 + j) - 1 : -1L);
    }

    private static synchronized sl getOkHttpClient() {
        sl slVar;
        long j;
        synchronized (AVMDLHttpExcutor.class) {
            try {
                if (okHttpClient == null) {
                    AVMDLDataLoaderConfigure config = AVMDLDataLoader.getInstance().getConfig();
                    if (config != null) {
                        long j2 = config.mOpenTimeOut > 0 ? r4 * 1000 : 10000L;
                        r2 = j2;
                        j = config.mRWTimeOut > 0 ? r1 * 1000 : 10000L;
                    } else {
                        j = 10000;
                    }
                    sl.st stVar = new sl.st();
                    stVar.st(Collections.singletonList(t.HTTP_1_1));
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    stVar.st(r2, timeUnit).ix(j, timeUnit).l(j, timeUnit);
                    okHttpClient = stVar.st();
                }
                slVar = okHttpClient;
            } catch (Throwable th) {
                throw th;
            }
        }
        return slVar;
    }

    private static re toOkHttpHeaders(AVMDLRequest aVMDLRequest) {
        re.st stVar = new re.st();
        HashMap<String, String> hashMap = aVMDLRequest.headers;
        if (hashMap != null) {
            for (Map.Entry<String, String> entry : hashMap.entrySet()) {
                entry.getKey();
                entry.getValue();
                stVar.ix(entry.getKey(), entry.getValue());
            }
        }
        String buildRangeHeader = buildRangeHeader(aVMDLRequest.reqOff, aVMDLRequest.size);
        if (buildRangeHeader != null) {
            stVar.ix("Range", buildRangeHeader);
        }
        stVar.ix("Accept-Encoding", "identity");
        return stVar.st();
    }
}
