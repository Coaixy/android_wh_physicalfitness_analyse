package com.huawei.hms.health;

import com.huawei.hmf.tasks.Task;
import com.huawei.hms.health.aacm;
import com.huawei.hms.hihealth.data.HealthKitApiInvoker;
import com.huawei.hms.hihealth.options.HealthRecordDeleteOptions;
import com.huawei.hms.hihealth.options.HealthRecordInsertOptions;
import com.huawei.hms.hihealth.options.HealthRecordReadOptions;
import com.huawei.hms.hihealth.options.HealthRecordUpdateOptions;
import com.huawei.hms.hihealth.result.HealthRecordResult;
import java.lang.reflect.Type;
import java.util.concurrent.Callable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class aacm {
    private static volatile aacm aab;
    private static volatile HealthKitApiInvoker aaba;

    public Task<Void> aab(final HealthRecordDeleteOptions healthRecordDeleteOptions) {
        final HealthKitApiInvoker healthKitApiInvoker = new HealthKitApiInvoker(aaba);
        return aacq.aab(new Callable() { // from class: ef1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Void aab2;
                aab2 = aacm.aab(HealthKitApiInvoker.this, healthRecordDeleteOptions);
                return aab2;
            }
        });
    }

    public Task<String> aab(final HealthRecordInsertOptions healthRecordInsertOptions) {
        final HealthKitApiInvoker healthKitApiInvoker = new HealthKitApiInvoker(aaba);
        return aacq.aab(new Callable() { // from class: ff1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String aab2;
                aab2 = aacm.aab(HealthKitApiInvoker.this, healthRecordInsertOptions);
                return aab2;
            }
        });
    }

    public Task<HealthRecordResult> aab(final HealthRecordReadOptions healthRecordReadOptions) {
        final HealthKitApiInvoker healthKitApiInvoker = new HealthKitApiInvoker(aaba);
        return aacq.aab(new Callable() { // from class: gf1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                HealthRecordResult aab2;
                aab2 = aacm.aab(HealthKitApiInvoker.this, healthRecordReadOptions);
                return aab2;
            }
        });
    }

    public Task<Void> aab(final HealthRecordUpdateOptions healthRecordUpdateOptions) {
        final HealthKitApiInvoker healthKitApiInvoker = new HealthKitApiInvoker(aaba);
        return aacq.aab(new Callable() { // from class: hf1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Void aab2;
                aab2 = aacm.aab(HealthKitApiInvoker.this, healthRecordUpdateOptions);
                return aab2;
            }
        });
    }

    public static aacm aab() {
        if (aab == null) {
            synchronized (aacm.class) {
                try {
                    if (aab == null) {
                        aab = new aacm();
                        aaba = aaci.aabc().aaba();
                    }
                } finally {
                }
            }
        }
        return aab;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ HealthRecordResult aab(HealthKitApiInvoker healthKitApiInvoker, HealthRecordReadOptions healthRecordReadOptions) throws Exception {
        healthKitApiInvoker.setInterfaceProvider("HealthRecordsController");
        healthKitApiInvoker.setInterfaceInvoked("getHealthRecord");
        healthKitApiInvoker.setRequestBody(aacs.aab(healthRecordReadOptions));
        return (HealthRecordResult) aacs.aab(aaci.aabc().aaba(healthKitApiInvoker), (Type) HealthRecordResult.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String aab(HealthKitApiInvoker healthKitApiInvoker, HealthRecordInsertOptions healthRecordInsertOptions) throws Exception {
        healthKitApiInvoker.setInterfaceProvider("HealthRecordsController");
        healthKitApiInvoker.setInterfaceInvoked("addHealthRecord");
        healthKitApiInvoker.setRequestBody(aacs.aab(healthRecordInsertOptions));
        return aaci.aabc().aab(healthKitApiInvoker);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Void aab(HealthKitApiInvoker healthKitApiInvoker, HealthRecordDeleteOptions healthRecordDeleteOptions) throws Exception {
        healthKitApiInvoker.setInterfaceProvider("HealthRecordsController");
        healthKitApiInvoker.setInterfaceInvoked("deleteHealthRecord");
        healthKitApiInvoker.setRequestBody(aacs.aab(healthRecordDeleteOptions));
        aaci.aabc().aab(healthKitApiInvoker);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Void aab(HealthKitApiInvoker healthKitApiInvoker, HealthRecordUpdateOptions healthRecordUpdateOptions) throws Exception {
        healthKitApiInvoker.setInterfaceProvider("HealthRecordsController");
        healthKitApiInvoker.setInterfaceInvoked("updateHealthRecord");
        healthKitApiInvoker.setRequestBody(aacs.aab(healthRecordUpdateOptions));
        aaci.aabc().aab(healthKitApiInvoker);
        return null;
    }
}
