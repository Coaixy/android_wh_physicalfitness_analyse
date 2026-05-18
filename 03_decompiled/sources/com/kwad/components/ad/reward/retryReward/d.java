package com.kwad.components.ad.reward.retryReward;

import android.content.SharedPreferences;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ah;
import com.kwad.sdk.utils.ai;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.bq;
import com.kwad.sdk.utils.bz;
import com.kwad.sdk.utils.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d {
    private final Map<String, f> Bc = new HashMap();
    private final ArrayList<String> Bd = new ArrayList<>();
    private final Object lock = new Object();

    public static class a {
        private static final d Bh = new d();
    }

    public static d kA() {
        return a.Bh;
    }

    public final f X(String str) {
        return this.Bc.get(str);
    }

    public final void kB() {
        if (bz.aD(((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).getApiVersion(), "4.9.20.1")) {
            i.execute(new bi() { // from class: com.kwad.components.ad.reward.retryReward.d.1
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    SharedPreferences ie;
                    try {
                        synchronized (d.this.lock) {
                            try {
                                long currentTimeMillis = System.currentTimeMillis();
                                Map<String, ?> hN = ai.hN("ksadsdk_reward_task_cache");
                                com.kwad.sdk.core.d.c.d("RewardRetryTaskCacheManager", "initRewardTaskAsync map cost time: " + (System.currentTimeMillis() - currentTimeMillis));
                                boolean hM = ah.hM("ksadsdk_reward_task_cache");
                                if (hN != null && !hN.isEmpty()) {
                                    for (Map.Entry<String, ?> entry : hN.entrySet()) {
                                        if (entry != null) {
                                            Object value = entry.getValue();
                                            if (value instanceof String) {
                                                String str = (String) value;
                                                if (com.kwad.sdk.core.a.c.isEncodeKsSdk(str)) {
                                                    str = com.kwad.sdk.core.a.c.decodeKsSdk(str);
                                                }
                                                if (!str.trim().isEmpty()) {
                                                    JSONObject jSONObject = new JSONObject(str);
                                                    f fVar = new f();
                                                    fVar.parseJson(jSONObject);
                                                    com.kwad.sdk.core.d.c.d("RewardRetryTaskCacheManager", "json parse " + entry.getKey() + com.kwad.sdk.core.response.b.a.aB(com.kwad.sdk.core.response.b.e.eM(fVar.mAdTemplate)) + " cost time: " + (System.currentTimeMillis() - currentTimeMillis));
                                                    if (fVar.Bp * 1000 <= currentTimeMillis - fVar.Bq) {
                                                        if (hM) {
                                                            d.this.Bd.add(entry.getKey());
                                                        } else {
                                                            ai.ay("ksadsdk_reward_task_cache", entry.getKey());
                                                        }
                                                        com.kwad.sdk.core.d.c.d("RewardRetryTaskCacheManager", "remove task: " + entry.getKey() + com.kwad.sdk.core.response.b.a.aB(com.kwad.sdk.core.response.b.e.eM(fVar.mAdTemplate)) + " out time: " + ((currentTimeMillis - fVar.Bq) - (fVar.Bp * 1000)));
                                                    } else {
                                                        d.this.Bc.put(entry.getKey(), fVar);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (hM && (ie = bq.ie("ksadsdk_reward_task_cache")) != null) {
                                        SharedPreferences.Editor edit = ie.edit();
                                        Iterator it = d.this.Bd.iterator();
                                        while (it.hasNext()) {
                                            edit.remove((String) it.next());
                                        }
                                        edit.apply();
                                    }
                                }
                                com.kwad.sdk.core.d.c.d("RewardRetryTaskCacheManager", " all items: " + d.this.Bc.size() + " cost time: " + (System.currentTimeMillis() - currentTimeMillis));
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        ServiceProvider.reportSdkCaughtException(th2);
                    }
                }
            });
        }
    }

    public final void a(final String str, final f fVar) {
        if (!this.Bc.containsKey(str)) {
            this.Bc.put(str, fVar);
            i.execute(new bi() { // from class: com.kwad.components.ad.reward.retryReward.d.2
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    synchronized (d.this.lock) {
                        ai.ax(str, fVar.toJson().toString());
                        com.kwad.sdk.core.d.c.d("RewardRetryTaskCacheManager", "addTask key: " + str + com.kwad.sdk.core.response.b.a.aB(com.kwad.sdk.core.response.b.e.eM(fVar.mAdTemplate)) + " save success");
                    }
                }
            });
            return;
        }
        com.kwad.sdk.core.d.c.d("RewardRetryTaskCacheManager", "addTask key: " + str + com.kwad.sdk.core.response.b.a.aB(com.kwad.sdk.core.response.b.e.eM(fVar.mAdTemplate)) + " already exist");
    }
}
