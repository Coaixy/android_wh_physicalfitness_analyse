package com.xiaomi.push;

import android.content.Context;
import android.database.Cursor;
import com.xiaomi.push.bx;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class bs extends bx.b<Long> {

    /* renamed from: a, reason: collision with root package name */
    private long f12086a;

    /* renamed from: a, reason: collision with other field name */
    private String f199a;

    public bs(String str, List<String> list, String str2, String[] strArr, String str3, String str4, String str5, int i, String str6) {
        super(str, list, str2, strArr, str3, str4, str5, i);
        this.f12086a = 0L;
        this.f199a = str6;
    }

    public static bs a(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("count(*)");
        return new bs(str, arrayList, null, null, null, null, null, 0, "job to get count of all message");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.xiaomi.push.bx.b
    public Long a(Context context, Cursor cursor) {
        return Long.valueOf(cursor.getLong(0));
    }

    @Override // com.xiaomi.push.bx.a
    /* renamed from: a */
    public Object mo276a() {
        return Long.valueOf(this.f12086a);
    }

    @Override // com.xiaomi.push.bx.b
    public void a(Context context, List<Long> list) {
        if (context == null || list == null || list.size() <= 0) {
            return;
        }
        this.f12086a = list.get(0).longValue();
    }
}
