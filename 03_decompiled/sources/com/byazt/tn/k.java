package com.byazt.tn;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import com.byazt.qjk.DownloadModel;
import com.byazt.yon.DownloadInfo;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface k {
    mi ix();

    void ix(String str);

    boolean ix(DownloadModel downloadModel, DownloadInfo downloadInfo);

    boolean l();

    AlertDialog st(Activity activity, boolean z, st stVar);

    String st(boolean z);

    JSONObject st();

    void st(int i, String str, Map<String, Object> map, eb ebVar);

    void st(Activity activity, String[] strArr, re reVar);

    void st(dm dmVar, boolean z);

    void st(String str, byte[] bArr, String str2, eb ebVar);

    void st(WeakReference<Context> weakReference, boolean z, st stVar);

    void st(JSONObject jSONObject, String str);

    boolean st(Context context, String str);

    boolean st(DownloadModel downloadModel);

    boolean st(DownloadModel downloadModel, DownloadInfo downloadInfo);

    boolean st(String str);
}
