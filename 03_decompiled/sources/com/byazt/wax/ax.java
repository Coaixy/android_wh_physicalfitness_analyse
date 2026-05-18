package com.byazt.wax;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import com.byazt.wax.iy;
import com.hihonor.adsdk.base.g.j.e.a;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 201, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class ax implements iy {
    public ix<Boolean> st = new ix<Boolean>() { // from class: com.byazt.wax.ax.1
        @Override // com.byazt.wax.ix
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public Boolean st(Object... objArr) {
            try {
                PackageManager packageManager = ((Context) objArr[0]).getPackageManager();
                if (packageManager != null) {
                    return Boolean.valueOf(packageManager.resolveContentProvider("com.meizu.flyme.openidsdk", 0) != null);
                }
            } catch (Exception unused) {
            }
            return Boolean.FALSE;
        }
    };

    private String st(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return null;
        }
        cursor.moveToFirst();
        int columnIndex = cursor.getColumnIndex("value");
        if (columnIndex >= 0) {
            return cursor.getString(columnIndex);
        }
        return null;
    }

    @Override // com.byazt.wax.iy
    public boolean ix(Context context) {
        if (context == null) {
            return false;
        }
        return this.st.ix(context).booleanValue();
    }

    @Override // com.byazt.wax.iy
    public iy.st l(Context context) {
        Cursor cursor;
        try {
            cursor = context.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{a.hnadsw}, null);
            if (cursor == null) {
                return null;
            }
            try {
                iy.st stVar = new iy.st();
                stVar.ix = st(cursor);
                return stVar;
            } catch (Throwable th) {
                th = th;
                try {
                    com.byazt.oeb.m.st(th);
                    return null;
                } finally {
                    com.byazt.oeb.t.st(cursor);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            cursor = null;
        }
    }
}
