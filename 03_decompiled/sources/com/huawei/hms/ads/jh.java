package com.huawei.hms.ads;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.huawei.openalliance.ad.beans.parameter.DecoupleStylePackageInfo;
import com.huawei.openalliance.ad.ipc.CallResult;
import com.huawei.openalliance.ad.ipc.RemoteCallResultCallback;
import java.io.File;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jh {
    private static final String B = "fc_flag";
    private static final String C = "style_decouple";
    private static final String Code = "DecoupleStyleProcessor";
    private static final String D = ".zip";
    private static final String F = "_";
    private static final String I = "styleVersion";
    private static final String L = "dsl";
    private static final String S = "style";
    private static final String V = "styleFilePath";
    private static final String Z = "pps";

    /* renamed from: a, reason: collision with root package name */
    private static final String f5389a = "packageInfo.json";
    private static jh c;
    private static final byte[] d = new byte[0];
    private final Context b;
    private final String e;
    private String f;
    private int g;

    private jh(Context context) {
        this.b = context.getApplicationContext();
        String V2 = com.huawei.openalliance.ad.utils.az.V(com.huawei.openalliance.ad.utils.q.L(context));
        StringBuilder sb = new StringBuilder();
        sb.append(V2);
        String str = File.separator;
        sb.append(str);
        sb.append(Z);
        sb.append(str);
        sb.append(C);
        this.e = sb.toString();
        this.g = ej.Code(context).at();
    }

    public static jh Code(Context context) {
        return V(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        ek Code2 = ek.Code(this.b);
        fh.Code(Code, "queryStyleConfigInner updateStyleFcFlag: %s", Integer.valueOf(Code2.Code()));
        boolean z = Code2.Code() == 1;
        long Code3 = com.huawei.openalliance.ad.utils.z.Code();
        fh.Code(Code, "requestNow: %s, cur time: %s", Boolean.valueOf(z), com.huawei.openalliance.ad.utils.z.Code("HH:mm:ss").format(Long.valueOf(Code3)));
        if (z) {
            Code(1);
            Code2.Code(Code3);
            return;
        }
        long V2 = Code2.V();
        boolean z2 = Code3 - V2 > 600000;
        fh.Code(Code, "last query time: %s", com.huawei.openalliance.ad.utils.z.Code("HH:mm:ss").format(Long.valueOf(V2)));
        if (z2) {
            Code(0);
            Code2.Code(Code3);
        }
    }

    private Pair<File, File> Z() {
        File file;
        File file2 = new File(this.f);
        File file3 = null;
        if (!file2.isDirectory()) {
            fh.I(Code, "style not dir");
            return null;
        }
        File[] listFiles = file2.listFiles();
        if (com.huawei.openalliance.ad.utils.ag.Code(listFiles)) {
            file = null;
        } else {
            file = null;
            for (File file4 : listFiles) {
                if (file4 != null && !com.huawei.openalliance.ad.utils.bc.Code(file4.getName())) {
                    if (file4.getName().endsWith(f5389a)) {
                        file3 = file4;
                    } else if (file4.getName().endsWith(D)) {
                        file = file4;
                    }
                }
            }
        }
        return new Pair<>(file3, file);
    }

    public void Code() {
        I();
    }

    private void Code(int i) {
        try {
            if (TextUtils.isEmpty(h.Code())) {
                fh.I(Code, "ui EngineVer is Empty");
                return;
            }
            this.g = ej.Code(this.b).at();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(B, i);
            com.huawei.openalliance.ad.ipc.h.Code(this.b, true).Code(com.huawei.openalliance.ad.constant.s.Q, jSONObject.toString(), new RemoteCallResultCallback<String>() { // from class: com.huawei.hms.ads.jh.2
                @Override // com.huawei.openalliance.ad.ipc.RemoteCallResultCallback
                public void onRemoteCallResult(String str, CallResult<String> callResult) {
                    if (callResult == null) {
                        return;
                    }
                    try {
                        String data = callResult.getData();
                        if (com.huawei.openalliance.ad.utils.bc.Code(data)) {
                            return;
                        }
                        JSONObject jSONObject2 = new JSONObject(data);
                        final String optString = jSONObject2.optString(jh.V);
                        final String optString2 = jSONObject2.optString(jh.I);
                        final String Code2 = h.Code();
                        fh.Code(jh.Code, "max dsl cnt: %s, style ver: %s, file path: %s, ", Integer.valueOf(jh.this.g), optString2, com.huawei.openalliance.ad.utils.bl.Code(optString));
                        if (jh.this.Code(optString2)) {
                            fh.V(jh.Code, "no need update");
                        } else {
                            fh.V(jh.Code, "need update");
                            com.huawei.openalliance.ad.utils.i.Code(new Runnable() { // from class: com.huawei.hms.ads.jh.2.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(jh.this.e);
                                    String str2 = File.separator;
                                    sb.append(str2);
                                    sb.append("style");
                                    sb.append("_");
                                    sb.append(optString2);
                                    sb.append(jh.D);
                                    String sb2 = sb.toString();
                                    if (!com.huawei.openalliance.ad.utils.u.Code(jh.this.b, optString, sb2)) {
                                        fh.V(jh.Code, "copy failed");
                                        return;
                                    }
                                    Pair V2 = jh.this.V(sb2);
                                    if (V2 == null) {
                                        fh.V(jh.Code, "style file pair null");
                                        return;
                                    }
                                    boolean Code3 = jh.this.Code((Pair<File, File>) V2, optString2);
                                    fh.V(jh.Code, "check result: %s", Boolean.valueOf(Code3));
                                    if (Code3) {
                                        File file = (File) V2.second;
                                        if (!file.exists()) {
                                            fh.V(jh.Code, "dsl zip not exist");
                                            return;
                                        }
                                        String str3 = jh.this.f + str2 + jh.L;
                                        if (!jh.this.Code(file, str3)) {
                                            fh.V(jh.Code, "unzip dsl fail");
                                            return;
                                        }
                                        fh.Code(jh.Code, "unzip dsl maxCnt: %s, dir path: %s", Integer.valueOf(jh.this.g), com.huawei.openalliance.ad.utils.bl.Code(str3));
                                        boolean Code4 = com.huawei.openalliance.ad.utils.c.Code(str3, optString2);
                                        fh.Code(jh.Code, "updateResult: %s", Boolean.valueOf(Code4));
                                        if (Code4) {
                                            com.huawei.openalliance.ad.utils.at.Code(jh.this.b).Z(optString2);
                                            com.huawei.openalliance.ad.utils.at.Code(jh.this.b).B(Code2);
                                        }
                                        jh.this.I(sb2);
                                    }
                                }
                            });
                        }
                    } catch (Throwable th) {
                        fh.I(jh.Code, "query style config error: %s", th.getClass().getSimpleName());
                    }
                }
            }, String.class);
        } catch (Throwable th) {
            fh.I(Code, "query style config error: %s", th.getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Pair<File, File> V(String str) {
        try {
            if (com.huawei.openalliance.ad.utils.bc.Code(str)) {
                fh.V(Code, "file path empty");
                return null;
            }
            if (!str.endsWith(D)) {
                fh.V(Code, "not zip file");
                return null;
            }
            String substring = str.substring(0, str.lastIndexOf(D));
            this.f = substring;
            fh.Code(Code, "unzip dir path: %s", com.huawei.openalliance.ad.utils.bl.Code(substring));
            boolean Code2 = com.huawei.openalliance.ad.utils.bn.Code(str, this.f, true, this.g);
            fh.V(Code, "unzip result: %s", Boolean.valueOf(Code2));
            if (Code2) {
                return Z();
            }
            fh.V(Code, "unzip failed");
            return null;
        } catch (Throwable th) {
            fh.I(Code, "get unzipped file error: %s", th.getClass().getSimpleName());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(final String str) {
        com.huawei.openalliance.ad.utils.i.Code(new Runnable() { // from class: com.huawei.hms.ads.jh.4
            @Override // java.lang.Runnable
            public void run() {
                com.huawei.openalliance.ad.utils.u.Code(jh.this.f);
                com.huawei.openalliance.ad.utils.u.I(new File(str));
            }
        });
    }

    private static jh V(Context context) {
        jh jhVar;
        synchronized (d) {
            try {
                if (c == null) {
                    c = new jh(context);
                }
                jhVar = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jhVar;
    }

    private void Code(final String str, final String str2, final String str3) {
        com.huawei.openalliance.ad.utils.i.Code(new Runnable() { // from class: com.huawei.hms.ads.jh.3
            @Override // java.lang.Runnable
            public void run() {
                dd.Code(jh.this.b, str, str2, str3);
            }
        });
    }

    public void V() {
        com.huawei.openalliance.ad.utils.i.I(new Runnable() { // from class: com.huawei.hms.ads.jh.1
            @Override // java.lang.Runnable
            public void run() {
                jh.this.I();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Code(Pair<File, File> pair, String str) {
        File file = (File) pair.first;
        File file2 = (File) pair.second;
        if (file == null || file2 == null) {
            fh.I(Code, "package info or dsl file null");
            return false;
        }
        DecoupleStylePackageInfo decoupleStylePackageInfo = (DecoupleStylePackageInfo) com.huawei.openalliance.ad.utils.ad.V(com.huawei.openalliance.ad.utils.u.Z(file), DecoupleStylePackageInfo.class, new Class[0]);
        if (decoupleStylePackageInfo == null) {
            fh.V(Code, "package info empty");
            return false;
        }
        String V2 = decoupleStylePackageInfo.V();
        if (com.huawei.openalliance.ad.utils.bc.Code(V2)) {
            fh.V(Code, "check sha256 failed: %s", com.huawei.openalliance.ad.constant.ag.Z);
            Code("1", str, com.huawei.openalliance.ad.constant.ag.Z);
            return false;
        }
        if (V2.equalsIgnoreCase(com.huawei.openalliance.ad.utils.ay.Code(file2))) {
            fh.V(Code, com.huawei.openalliance.ad.constant.ag.B);
            Code("0", str, com.huawei.openalliance.ad.constant.ag.B);
            return true;
        }
        fh.V(Code, "check sha256 failed: %s", com.huawei.openalliance.ad.constant.ag.I);
        Code("1", str, com.huawei.openalliance.ad.constant.ag.I);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Code(File file, String str) {
        try {
            return com.huawei.openalliance.ad.utils.bn.Code(com.huawei.openalliance.ad.utils.u.V(file), str, true, this.g);
        } catch (Throwable th) {
            fh.I(Code, "unzip dsl zip failed: %s", th.getClass().getSimpleName());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Code(String str) {
        String str2;
        String e = com.huawei.openalliance.ad.utils.at.Code(this.b).e();
        String Code2 = h.Code();
        if (TextUtils.isEmpty(Code2)) {
            str2 = "new UiEngineVer is Empty";
        } else {
            fh.Code(Code, "new uiEngineVer:%s, old uiengineVersion:%s", Code2, e);
            if (!Code2.equals(e)) {
                fh.V(Code, "uiEngineVer is not same");
                return false;
            }
            if (!com.huawei.openalliance.ad.utils.bc.Code(str)) {
                String d2 = com.huawei.openalliance.ad.utils.at.Code(this.b).d();
                fh.Code(Code, "cachedStylePkgVer:%s, updateStyleVer:%s", d2, str);
                return str.equals(d2);
            }
            str2 = "update style ver empty";
        }
        fh.I(Code, str2);
        return true;
    }
}
