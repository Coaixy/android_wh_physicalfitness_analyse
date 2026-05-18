package com.byazt.im;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.LinkedList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1552, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public static volatile l st;
    public Uri ix;

    private l() {
        if (com.byazt.cm.ix.getContext() != null) {
            this.ix = Uri.parse("content://" + com.byazt.cm.ix.getContext().getPackageName() + ".TTMultiProvider/gromore_prime_rit_adn_perform");
        }
    }

    public static l st() {
        if (st == null) {
            synchronized (l.class) {
                try {
                    if (st == null) {
                        st = new l();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public void insert(String str, String str2, String str3, String str4) {
        if (com.byazt.cm.ix.getContext() == null || this.ix == null) {
            return;
        }
        ContentResolver contentResolver = com.byazt.cm.ix.getContext().getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put(MediationConstant.EXTRA_ADN_NAME, str);
        contentValues.put(MediationConstant.KEY_GM_PRIME_RIT, str2);
        contentValues.put("adn_rit", str3);
        contentValues.put("ad_action", str4);
        contentValues.put("time_stamp", Long.valueOf(System.currentTimeMillis()));
        contentResolver.insert(this.ix, contentValues);
    }

    public List<ix> query(String str, String str2, long j, long j2) {
        String str3;
        String[] strArr;
        if (com.byazt.cm.ix.getContext() == null || this.ix == null) {
            return null;
        }
        ContentResolver contentResolver = com.byazt.cm.ix.getContext().getContentResolver();
        String[] strArr2 = {str, str2, String.valueOf(j), String.valueOf(j2)};
        if (TextUtils.isEmpty(str)) {
            strArr = new String[]{str2, String.valueOf(j), String.valueOf(j2)};
            str3 = "prime_rit=? AND time_stamp>=? AND time_stamp<?";
        } else {
            str3 = "adn_name=? AND prime_rit=? AND time_stamp>=? AND time_stamp<?";
            strArr = strArr2;
        }
        Cursor query = contentResolver.query(this.ix, null, str3, strArr, null);
        if (query == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        while (query.moveToNext()) {
            try {
                String string = query.getString(query.getColumnIndex(MediationConstant.EXTRA_ADN_NAME));
                String string2 = query.getString(query.getColumnIndex(MediationConstant.KEY_GM_PRIME_RIT));
                String string3 = query.getString(query.getColumnIndex("adn_rit"));
                String string4 = query.getString(query.getColumnIndex("ad_action"));
                long j3 = query.getLong(query.getColumnIndex("time_stamp"));
                ix ixVar = new ix();
                ixVar.l(string);
                ixVar.st(string2);
                ixVar.ix(string3);
                ixVar.k(string4);
                ixVar.st(j3);
                linkedList.add(ixVar);
            } finally {
                query.close();
            }
        }
        return linkedList;
    }

    public void st(String str, long j) {
        if (com.byazt.cm.ix.getContext() == null || this.ix == null || j <= 0) {
            return;
        }
        try {
            com.byazt.cm.ix.getContext().getContentResolver().delete(this.ix, "prime_rit=? AND time_stamp<?", new String[]{str, String.valueOf(j)});
        } catch (IllegalStateException unused) {
        }
    }
}
