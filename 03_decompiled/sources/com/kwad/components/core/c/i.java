package com.kwad.components.core.c;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class i implements j, Comparable<i> {
    private final String OC;
    private final String ON;
    private final String OO;
    private final String OP;
    private final long OQ;
    private final long createTime;
    private final int ecpm;

    private i(String str, String str2, String str3, int i, String str4, long j, long j2) {
        this.ON = str;
        this.OC = str2;
        this.OO = str3;
        this.ecpm = i;
        this.OP = str4;
        this.createTime = j;
        this.OQ = j2;
    }

    public static List<i> a(e eVar, AdResultData adResultData) {
        List<AdTemplate> proceedTemplateList = adResultData.getProceedTemplateList();
        int size = proceedTemplateList.size();
        long currentTimeMillis = System.currentTimeMillis();
        long oC = (currentTimeMillis / 1000) + eVar.oC();
        ArrayList arrayList = new ArrayList();
        SceneImpl defaultAdScene = adResultData.getDefaultAdScene();
        Iterator<AdTemplate> it = proceedTemplateList.iterator();
        while (it.hasNext()) {
            AdTemplate next = it.next();
            arrayList.add(new i(String.valueOf(com.kwad.sdk.core.response.b.e.eW(next)), String.valueOf(adResultData.getPosId()), new AdResultData(adResultData, defaultAdScene, Collections.singletonList(next)).getResponseJson(), com.kwad.sdk.core.response.b.e.fa(next), adResultData.getDefaultAdScene().toJson().toString(), currentTimeMillis + size, oC));
            size--;
            it = it;
            defaultAdScene = defaultAdScene;
        }
        return arrayList;
    }

    @SuppressLint({"Range"})
    private static synchronized i c(@NonNull Cursor cursor) {
        i iVar;
        synchronized (i.class) {
            iVar = new i(cursor.getString(cursor.getColumnIndex("creativeId")), cursor.getString(cursor.getColumnIndex("posId")), cursor.getString(cursor.getColumnIndex("adJson")), cursor.getInt(cursor.getColumnIndex("ecpm")), cursor.getString(cursor.getColumnIndex("adSenseJson")), cursor.getLong(cursor.getColumnIndex("createTime")), cursor.getLong(cursor.getColumnIndex("expireTime")));
        }
        return iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public int compareTo(i iVar) {
        return iVar.oK() == oK() ? (int) (iVar.oL() - oL()) : iVar.oK() - oK();
    }

    public static AdResultData k(List<i> list) {
        ArrayList arrayList = new ArrayList();
        AdResultData adResultData = null;
        if (list == null || list.size() == 0) {
            return null;
        }
        Iterator<i> it = list.iterator();
        SceneImpl sceneImpl = null;
        while (it.hasNext()) {
            adResultData = c(it.next());
            if (adResultData != null) {
                if (sceneImpl == null) {
                    sceneImpl = adResultData.getDefaultAdScene();
                }
                arrayList.addAll(adResultData.getProceedTemplateList());
            }
        }
        AdResultData adResultData2 = new AdResultData(adResultData, sceneImpl, arrayList);
        adResultData2.setAdSource("cache");
        return adResultData2;
    }

    private String oJ() {
        return this.OO;
    }

    private int oK() {
        return this.ecpm;
    }

    private long oL() {
        return this.createTime;
    }

    private String oN() {
        return this.OP;
    }

    @Override // com.kwad.components.core.c.j
    public final ContentValues oD() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("creativeId", this.ON);
        contentValues.put("posId", this.OC);
        contentValues.put("adJson", this.OO);
        contentValues.put("ecpm", Integer.valueOf(this.ecpm));
        contentValues.put("adSenseJson", this.OP);
        contentValues.put("createTime", Long.valueOf(this.createTime));
        contentValues.put("expireTime", Long.valueOf(this.OQ));
        contentValues.put("playAgainJson", (String) null);
        return contentValues;
    }

    public final long oM() {
        return this.OQ;
    }

    public final String oO() {
        return this.ON;
    }

    public final String oz() {
        return this.OC;
    }

    @Nullable
    private static AdResultData c(i iVar) {
        if (iVar == null) {
            return null;
        }
        if (iVar.oJ() != null && iVar.oN() != null) {
            try {
                String oN = iVar.oN();
                SceneImpl sceneImpl = new SceneImpl();
                sceneImpl.parseJson(new JSONObject(oN));
                AdResultData createFromResponseJson = AdResultData.createFromResponseJson(iVar.oJ(), sceneImpl);
                Iterator<AdTemplate> it = createFromResponseJson.getProceedTemplateList().iterator();
                while (it.hasNext()) {
                    it.next().fromCache = true;
                }
                return createFromResponseJson;
            } catch (JSONException e) {
                com.kwad.sdk.core.d.c.printStackTraceOnly(e);
                return null;
            }
        }
        com.kwad.sdk.core.d.c.w("CachedAd", "createAdResultData cachedAd data illegal");
        return null;
    }

    public static List<i> a(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            try {
                arrayList.add(c(cursor));
            } catch (Exception e) {
                com.kwad.sdk.core.d.c.printStackTrace(e);
            }
        }
        return arrayList;
    }
}
