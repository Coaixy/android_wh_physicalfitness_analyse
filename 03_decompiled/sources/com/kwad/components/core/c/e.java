package com.kwad.components.core.c;

import android.content.ContentValues;
import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class e implements j {
    private static volatile e OB;

    @Nullable
    private String OC;
    private int OD = 0;
    private int cacheSize = 1;
    private long OE = 1800;
    private boolean enable = false;

    private e() {
    }

    public static synchronized List<e> a(Cursor cursor) {
        synchronized (e.class) {
            if (cursor == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            while (cursor.moveToNext()) {
                try {
                    arrayList.add(b(cursor));
                } catch (Exception e) {
                    com.kwad.sdk.core.d.c.printStackTrace(e);
                }
            }
            return arrayList;
        }
    }

    public static e ax(AdTemplate adTemplate) {
        if (adTemplate == null) {
            return null;
        }
        long j = adTemplate.posId;
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        e eVar = new e(j);
        AdInfo.AdBaseInfo adBaseInfo = eM.adBaseInfo;
        eVar.OD = adBaseInfo.adCacheStrategy;
        eVar.OE = adBaseInfo.adCacheSecond;
        eVar.cacheSize = adBaseInfo.adCacheSize;
        eVar.enable = adBaseInfo.adCacheSwitch == 1;
        return eVar;
    }

    private static synchronized e b(Cursor cursor) {
        e eVar;
        synchronized (e.class) {
            String string = cursor.getString(cursor.getColumnIndex("posId"));
            int i = cursor.getInt(cursor.getColumnIndex("strategyCode"));
            int i2 = cursor.getInt(cursor.getColumnIndex("cacheSize"));
            long j = cursor.getLong(cursor.getColumnIndex("cacheSecond"));
            boolean z = true;
            if (cursor.getInt(cursor.getColumnIndex("enable")) != 1) {
                z = false;
            }
            eVar = new e();
            eVar.OC = string;
            eVar.OD = i;
            eVar.cacheSize = i2;
            eVar.OE = j;
            eVar.enable = z;
        }
        return eVar;
    }

    @NonNull
    private static e oy() {
        if (OB == null) {
            synchronized (e.class) {
                try {
                    if (OB == null) {
                        OB = new e();
                    }
                } finally {
                }
            }
        }
        return OB;
    }

    @NonNull
    @WorkerThread
    public static e x(long j) {
        e af;
        return (a.os() == null || (af = a.os().af(String.valueOf(j))) == null) ? oy() : af;
    }

    public final boolean isDefault() {
        return equals(oy());
    }

    public final boolean isEnable() {
        return this.enable;
    }

    public final int oA() {
        return this.OD;
    }

    public final int oB() {
        return this.cacheSize;
    }

    public final long oC() {
        return this.OE;
    }

    @Override // com.kwad.components.core.c.j
    public final ContentValues oD() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("posId", this.OC);
        contentValues.put("strategyCode", Integer.valueOf(this.OD));
        contentValues.put("cacheSize", Integer.valueOf(this.cacheSize));
        contentValues.put("cacheSecond", Long.valueOf(this.OE));
        contentValues.put("enable", Integer.valueOf(this.enable ? 1 : 0));
        return contentValues;
    }

    public final String oz() {
        return this.OC;
    }

    private e(long j) {
        this.OC = String.valueOf(j);
    }
}
