package com.kwai.adclient.kscommerciallogger.snapshot;

import com.huawei.hms.framework.common.BundleUtil;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c {
    private final String btU;
    private final LinkedList<d> btV;
    private int btW;
    private final int btX;
    private long btY;

    public c(String str) {
        this(str, 10);
    }

    public final synchronized long Yg() {
        return this.btY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.btU.equals(((c) obj).btU);
    }

    public final String getName() {
        return this.btU;
    }

    public int hashCode() {
        return Objects.hash(this.btU);
    }

    public synchronized d iF(String str) {
        d dVar;
        try {
            if (this.btV.size() >= this.btX) {
                this.btV.removeFirst();
            }
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(BundleUtil.UNDERLINE_TAG);
            int i = this.btW;
            this.btW = i + 1;
            sb.append(i);
            dVar = new d(sb.toString());
            this.btV.addLast(dVar);
            this.btY = System.currentTimeMillis();
        } catch (Throwable th) {
            throw th;
        }
        return dVar;
    }

    public synchronized JSONObject iG(String str) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator<d> it = this.btV.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().Yf());
                }
                jSONObject.put("session_id", str);
                jSONObject.put("segment_name", this.btU);
                jSONObject.put("spans", jSONArray);
                this.btY = System.currentTimeMillis();
            } catch (JSONException e) {
                e.printStackTrace();
            }
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject;
    }

    public c(String str, int i) {
        this.btU = str == null ? "" : str;
        this.btV = new LinkedList<>();
        this.btX = Math.min(i, 30);
        this.btY = System.currentTimeMillis();
    }
}
