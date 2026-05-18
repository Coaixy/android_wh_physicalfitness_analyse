package com.hihonor.hianalytics.hnha;

import com.xiaomi.security.devicecredential.SecurityDeviceCredentialManager$OperationFailedException;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class n3 {

    /* renamed from: a, reason: collision with root package name */
    private String f5106a;
    private List<p3> b = new LinkedList();

    public n3(String str) {
        this.f5106a = str;
    }

    public m3 a(byte[] bArr, Map<String, String> map) {
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            p3 p3Var = this.b.get(i);
            if (p3Var.a()) {
                m3 a2 = l3.a(p3Var.f5113a, bArr, map);
                j2.c("ReportInstance", "response code : " + a2.b());
                if (-104 != a2.b()) {
                    p3Var.c();
                    return a2;
                }
                p3Var.b();
            } else {
                j2.c("ReportInstance " + this.f5106a, "No." + i + " address failed more than 5 times. Try with backup address...");
            }
        }
        j2.c("ReportInstance " + this.f5106a, "All backup address not valid.");
        return new m3(SecurityDeviceCredentialManager$OperationFailedException.ERROR_CODE_RELOAD_FAILURE_INTERNAL, "");
    }

    public void a(String[] strArr) {
        for (String str : strArr) {
            this.b.add(new p3(str));
        }
    }
}
