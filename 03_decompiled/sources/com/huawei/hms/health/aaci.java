package com.huawei.hms.health;

import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.idst.nui.FileUtil;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.health.aabz;
import com.huawei.hms.health.aaci;
import com.huawei.hms.hihealth.HiHealthKitClient;
import com.huawei.hms.hihealth.HiHealthStatusCodes;
import com.huawei.hms.hihealth.data.HealthKitApiInvoker;
import com.huawei.hms.hihealth.data.HealthKitApiResult;
import com.huawei.hms.hihealth.data.aabc;
import com.huawei.hms.hihealth.options.aaba;
import com.huawei.hms.support.api.client.Status;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import okhttp3.HttpUrl;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class aaci {
    private static volatile aaci aabk;
    private static volatile HealthKitApiInvoker aabl;
    private long aab;
    private com.huawei.hms.hihealth.data.aab aaba;
    private com.huawei.hms.hihealth.data.aaba aabe;
    private int aabf;
    private long aabg;
    private long aabh;
    private long aabj;
    private Map<String, com.huawei.hms.hihealth.data.aabb> aabb = new HashMap();
    private Map<String, Pair<String, Long>> aabc = new HashMap();
    private Map<String, Long> aabd = new HashMap();
    private int aabi = -1;

    public static class aab extends aaba.aab {
        private CountDownLatch aab;
        private List<String> aaba;

        public aab(@NonNull CountDownLatch countDownLatch, @NonNull List<String> list) {
            this.aab = countDownLatch;
            this.aaba = list;
        }

        public void aab(List list, int i, int i2, int i3) throws RemoteException {
            String str;
            aabz.aabb("CommonMethodImpl", "onTransmissionResult enter");
            if (i == 3) {
                aabz.aabb("CommonMethodImpl", "transfer complete");
                this.aab.countDown();
                return;
            }
            if (list == null || list.isEmpty()) {
                return;
            }
            Object obj = list.get(0);
            if (i == 1) {
                StringBuilder aab = com.huawei.hms.health.aab.aab("transmission slice get:");
                aab.append(System.currentTimeMillis());
                aabz.aabb("CommonMethodImpl", aab.toString());
                if (obj instanceof String) {
                    this.aaba.add((String) obj);
                    return;
                }
                return;
            }
            if (i != 2) {
                str = "unknown transmissionType" + i;
            } else {
                if (obj instanceof String) {
                    this.aaba.add((String) obj);
                }
                this.aab.countDown();
                str = "transmission complete no need slice";
            }
            aabz.aabb("CommonMethodImpl", str);
        }
    }

    @NonNull
    private String aabc(HealthKitApiInvoker healthKitApiInvoker) {
        return healthKitApiInvoker.getInterfaceProvider() + FileUtil.FILE_EXTENSION_SEPARATOR + healthKitApiInvoker.getInterfaceInvoked();
    }

    private void aabd() {
        long j = this.aab;
        if (j == 0 || aacs.aab(j, 86400000L)) {
            StringBuilder aab2 = com.huawei.hms.health.aab.aab("init InterfacePolicy, last time ");
            aab2.append(this.aab);
            aabz.aabb("CommonMethodImpl", aab2.toString());
            aacp.aabg().aabd().addOnSuccessListener(new OnSuccessListener() { // from class: re1
                @Override // com.huawei.hmf.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    aaci.this.aab((aabc) obj);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: se1
                @Override // com.huawei.hmf.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    aabz.aabc("CommonMethodImpl", "init InterfacePolicy fail");
                }
            });
        }
    }

    public synchronized String aab(HealthKitApiInvoker healthKitApiInvoker) throws RemoteException, ApiException {
        return aaba(healthKitApiInvoker, false);
    }

    public HealthKitApiInvoker aaba() {
        return aabl;
    }

    public int aabb() {
        com.huawei.hms.hihealth.data.aab aabVar = this.aaba;
        if (aabVar == null || aabVar.aab() == -1 || this.aaba.aab() == 0) {
            return 30000;
        }
        return this.aaba.aab();
    }

    @NonNull
    private String aabb(HealthKitApiInvoker healthKitApiInvoker) {
        return healthKitApiInvoker.getInterfaceProvider() + healthKitApiInvoker.getInterfaceInvoked() + healthKitApiInvoker.getRequestBody().hashCode();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0064 A[Catch: all -> 0x0045, TryCatch #1 {, blocks: (B:6:0x0007, B:8:0x000b, B:28:0x002e, B:31:0x0035, B:11:0x0056, B:13:0x0064, B:16:0x006b, B:18:0x006f, B:20:0x007b, B:21:0x008d, B:24:0x0082, B:34:0x004b, B:36:0x0090), top: B:5:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007b A[Catch: all -> 0x0045, RuntimeException -> 0x007e, NameNotFoundException -> 0x0086, TRY_LEAVE, TryCatch #1 {, blocks: (B:6:0x0007, B:8:0x000b, B:28:0x002e, B:31:0x0035, B:11:0x0056, B:13:0x0064, B:16:0x006b, B:18:0x006f, B:20:0x007b, B:21:0x008d, B:24:0x0082, B:34:0x004b, B:36:0x0090), top: B:5:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.huawei.hms.health.aaci aabc() {
        /*
            com.huawei.hms.health.aaci r0 = com.huawei.hms.health.aaci.aabk
            if (r0 != 0) goto L94
            java.lang.Class<com.huawei.hms.health.aaci> r0 = com.huawei.hms.health.aaci.class
            monitor-enter(r0)
            com.huawei.hms.health.aaci r1 = com.huawei.hms.health.aaci.aabk     // Catch: java.lang.Throwable -> L45
            if (r1 != 0) goto L90
            com.huawei.hms.health.aaci r1 = new com.huawei.hms.health.aaci     // Catch: java.lang.Throwable -> L45
            r1.<init>()     // Catch: java.lang.Throwable -> L45
            com.huawei.hms.health.aaci.aabk = r1     // Catch: java.lang.Throwable -> L45
            com.huawei.hms.hihealth.data.HealthKitApiInvoker r1 = new com.huawei.hms.hihealth.data.HealthKitApiInvoker     // Catch: java.lang.Throwable -> L45
            r1.<init>()     // Catch: java.lang.Throwable -> L45
            com.huawei.hms.health.aaci.aabl = r1     // Catch: java.lang.Throwable -> L45
            com.huawei.hms.hihealth.HiHealthKitClient r1 = com.huawei.hms.hihealth.HiHealthKitClient.getInstance()     // Catch: java.lang.Throwable -> L45
            android.content.Context r1 = r1.getContext()     // Catch: java.lang.Throwable -> L45
            com.huawei.hms.hihealth.data.HealthKitApiInvoker r2 = com.huawei.hms.health.aaci.aabl     // Catch: java.lang.Throwable -> L45
            java.lang.String r3 = com.huawei.hms.utils.Util.getAppId(r1)     // Catch: java.lang.Throwable -> L45
            r2.setAppId(r3)     // Catch: java.lang.Throwable -> L45
            com.huawei.hms.hihealth.data.HealthKitApiInvoker r2 = com.huawei.hms.health.aaci.aabl     // Catch: java.lang.Throwable -> L45
            if (r1 == 0) goto L54
            android.content.pm.PackageManager r3 = r1.getPackageManager()     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47 android.content.pm.PackageManager.NameNotFoundException -> L4f
            if (r3 != 0) goto L35
            goto L54
        L35:
            android.content.pm.PackageManager r3 = r1.getPackageManager()     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47 android.content.pm.PackageManager.NameNotFoundException -> L4f
            java.lang.String r4 = r1.getPackageName()     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47 android.content.pm.PackageManager.NameNotFoundException -> L4f
            r5 = 0
            android.content.pm.PackageInfo r3 = r3.getPackageInfo(r4, r5)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47 android.content.pm.PackageManager.NameNotFoundException -> L4f
            java.lang.String r3 = r3.packageName     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47 android.content.pm.PackageManager.NameNotFoundException -> L4f
            goto L56
        L45:
            r1 = move-exception
            goto L92
        L47:
            java.lang.String r3 = "PackageManagerUtil"
            java.lang.String r4 = "catch basic exception"
        L4b:
            com.huawei.hms.health.aabz.aab(r3, r4)     // Catch: java.lang.Throwable -> L45
            goto L54
        L4f:
            java.lang.String r3 = "PackageManagerUtil"
            java.lang.String r4 = "can not find PackageManager"
            goto L4b
        L54:
            java.lang.String r3 = ""
        L56:
            r2.setPackageName(r3)     // Catch: java.lang.Throwable -> L45
            com.huawei.hms.hihealth.data.HealthKitApiInvoker r2 = com.huawei.hms.health.aaci.aabl     // Catch: java.lang.Throwable -> L45
            java.lang.String r3 = "6.15.0.300"
            r2.setSdkVersion(r3)     // Catch: java.lang.Throwable -> L45
            com.huawei.hms.hihealth.data.HealthKitApiInvoker r2 = com.huawei.hms.health.aaci.aabl     // Catch: java.lang.Throwable -> L45
            if (r1 == 0) goto L8b
            android.content.pm.PackageManager r3 = r1.getPackageManager()     // Catch: java.lang.Throwable -> L45
            if (r3 != 0) goto L6b
            goto L8b
        L6b:
            android.content.pm.PackageManager r3 = r1.getPackageManager()     // Catch: java.lang.Throwable -> L45
            java.lang.String r1 = r1.getPackageName()     // Catch: java.lang.Throwable -> L45 java.lang.RuntimeException -> L7e android.content.pm.PackageManager.NameNotFoundException -> L86
            r4 = 16384(0x4000, float:2.2959E-41)
            android.content.pm.PackageInfo r1 = r3.getPackageInfo(r1, r4)     // Catch: java.lang.Throwable -> L45 java.lang.RuntimeException -> L7e android.content.pm.PackageManager.NameNotFoundException -> L86
            if (r1 == 0) goto L8b
            java.lang.String r1 = r1.versionName     // Catch: java.lang.Throwable -> L45 java.lang.RuntimeException -> L7e android.content.pm.PackageManager.NameNotFoundException -> L86
            goto L8d
        L7e:
            java.lang.String r1 = "PackageManagerUtil"
            java.lang.String r3 = "getPackageInfo exists exception!"
        L82:
            com.huawei.hms.health.aabz.aab(r1, r3)     // Catch: java.lang.Throwable -> L45
            goto L8b
        L86:
            java.lang.String r1 = "PackageManagerUtil"
            java.lang.String r3 = "getAppVersion NameNotFoundException"
            goto L82
        L8b:
            java.lang.String r1 = ""
        L8d:
            r2.setAppVersion(r1)     // Catch: java.lang.Throwable -> L45
        L90:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L45
            goto L94
        L92:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L45
            throw r1
        L94:
            com.huawei.hms.health.aaci r0 = com.huawei.hms.health.aaci.aabk
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.health.aaci.aabc():com.huawei.hms.health.aaci");
    }

    public void aab() {
        this.aabc.clear();
    }

    public synchronized String aaba(HealthKitApiInvoker healthKitApiInvoker) throws RemoteException, ApiException {
        aabz.aabb("CommonMethodImpl", "invoke read interface");
        return aaba(healthKitApiInvoker, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x011a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String aaba(com.huawei.hms.hihealth.data.HealthKitApiInvoker r10, boolean r11) throws android.os.RemoteException, com.huawei.hms.common.ApiException {
        /*
            Method dump skipped, instructions count: 575
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.health.aaci.aaba(com.huawei.hms.hihealth.data.HealthKitApiInvoker, boolean):java.lang.String");
    }

    @Nullable
    private String aab(HealthKitApiInvoker healthKitApiInvoker, boolean z) throws RemoteException, ApiException {
        boolean z2;
        if (HiHealthKitClient.getInstance().bindService(100) == null) {
            throw new ApiException(new Status(HiHealthStatusCodes.API_EXCEPTION_ERROR, "the client is not connected"));
        }
        if (z) {
            String aab2 = aacs.aab(healthKitApiInvoker);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList = new ArrayList();
            aack.aabe().aabb().aab(aab2, new aab(countDownLatch, arrayList));
            try {
                z2 = countDownLatch.await(1L, TimeUnit.MINUTES);
            } catch (InterruptedException unused) {
                aabz.aab("CommonMethodImpl", "invokeReadInterface interruptedException");
                z2 = false;
            }
            String str = null;
            if (!z2) {
                aabz.aab("CommonMethodImpl", "invokeReadInterface time Out");
                return null;
            }
            if (arrayList.isEmpty()) {
                aabz.aabc("CommonMethodImpl", "build result fail for return empty body");
            } else {
                StringBuilder sb = new StringBuilder();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    sb.append((String) it.next());
                }
                aabz.aabb("CommonMethodImpl", "build result by StringBuilder appending");
                str = sb.toString();
            }
            HealthKitApiResult healthKitApiResult = (HealthKitApiResult) aacs.aab(str, (Type) HealthKitApiResult.class);
            if (healthKitApiResult != null) {
                return healthKitApiResult.isResultGzipped() ? aacs.aabd(healthKitApiResult.getResponse()) : healthKitApiResult.getResponse();
            }
            aabz.aab("CommonMethodImpl", "result from core is null");
            return "";
        }
        HealthKitApiResult healthKitApiResult2 = (HealthKitApiResult) aacs.aab(aack.aabe().aabb().aabb(aacs.aab(healthKitApiInvoker)), (Type) HealthKitApiResult.class);
        if (healthKitApiResult2 == null) {
            aabz.aab("CommonMethodImpl", "result from core is null");
            return "";
        }
        if (!healthKitApiResult2.isResultGzipped()) {
            return healthKitApiResult2.getResponse();
        }
        StringBuilder aab3 = com.huawei.hms.health.aab.aab("the result length from core is ");
        aab3.append(healthKitApiResult2.getResponse().length());
        aabz.aab("CommonMethodImpl", aab3.toString());
        return aacs.aabd(healthKitApiResult2.getResponse());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void aab(com.huawei.hms.hihealth.data.aabc aabcVar) {
        Objects.toString(aabcVar);
        if (aabcVar == null) {
            return;
        }
        this.aab = System.currentTimeMillis();
        this.aaba = aabcVar.aab();
        if (aabz.aaba(aabcVar.aaba()).booleanValue()) {
            for (com.huawei.hms.hihealth.data.aabb aabbVar : aabcVar.aaba()) {
                this.aabb.put(aabbVar.aaba(), aabbVar);
            }
        }
        this.aabe = aabcVar.aabb();
        Object[] objArr = {Boolean.valueOf(this.aaba != null), Integer.valueOf(this.aabb.size()), Boolean.valueOf(this.aabe != null)};
        StringBuilder sb = new StringBuilder();
        sb.append("HmsHealth_kit ");
        sb.append("CommonMethodImpl");
        aacs.aab("getInterfacePolicy success bgLimit %s, cachePolicy size %s, flow %s", objArr);
    }

    private boolean aab(HealthKitApiInvoker healthKitApiInvoker, String str) {
        int i;
        boolean z = false;
        if (!"AuthController".equals(healthKitApiInvoker.getInterfaceProvider())) {
            return false;
        }
        Long l = this.aabd.get(str);
        if (l != null) {
            long longValue = l.longValue();
            com.huawei.hms.hihealth.data.aabb aabbVar = this.aabb.get(aacs.aab("AuthController", "TIME_WINDOW"));
            if (aabbVar != null) {
                aabz.aabb("CommonMethodImpl", "getInvokeTimeWindow with timeWindowPolicy");
                i = aabbVar.aab();
            } else {
                aabz.aabb("CommonMethodImpl", "getInvokeTimeWindow with default TimeWindow");
                i = 10500;
            }
            if (aacs.aab(longValue, i)) {
                z = true;
            }
        }
        aabz.aabb("CommonMethodImpl", "timeWindow lastTime " + l + " result " + z);
        this.aabd.put(str, Long.valueOf(System.currentTimeMillis()));
        return z;
    }

    private void aaba(HealthKitApiInvoker healthKitApiInvoker, String str) {
        if (this.aabb.get(aabc(healthKitApiInvoker)) != null) {
            String aabb = aabb(healthKitApiInvoker);
            if (!"AuthController".equals(healthKitApiInvoker.getInterfaceProvider()) || (!TextUtils.isEmpty(str) && !HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(str))) {
                this.aabc.put(aabb, new Pair<>(str, Long.valueOf(System.currentTimeMillis())));
            } else {
                aabz.aabb("CommonMethodImpl", "skip cache empty result, and clear cache");
                this.aabc.remove(aabb);
            }
        }
    }
}
