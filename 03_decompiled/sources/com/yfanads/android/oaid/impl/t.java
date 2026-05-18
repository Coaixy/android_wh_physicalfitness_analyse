package com.yfanads.android.oaid.impl;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import com.yfanads.android.oaid.utils.RomUtils;
import com.yfanads.android.utils.YFLog;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class t implements com.yfanads.android.oaid.ifs.b {

    /* renamed from: a, reason: collision with root package name */
    public final Context f12562a;

    public t(Context context) {
        this.f12562a = context;
    }

    @Override // com.yfanads.android.oaid.ifs.b
    public final boolean a() {
        if (Build.VERSION.SDK_INT < 28) {
            return false;
        }
        return RomUtils.sysProperty("persist.sys.identifierid.supported", "0").equals("1");
    }

    @Override // com.yfanads.android.oaid.ifs.b
    public final void a(com.yfanads.android.oaid.ifs.a aVar) {
        if (this.f12562a != null) {
            try {
                Cursor query = this.f12562a.getContentResolver().query(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), null, null, null, null);
                try {
                    Objects.requireNonNull(query);
                    query.moveToFirst();
                    String string = query.getString(query.getColumnIndex("value"));
                    if (string != null && string.length() != 0) {
                        YFLog.debug("OAID query success: ".concat(string));
                        aVar.onOAIDGetSuccess(string);
                        query.close();
                        return;
                    }
                    throw new com.yfanads.android.oaid.a("OAID query failed");
                } finally {
                }
            } catch (Exception e) {
                YFLog.debug(e);
                aVar.onOAIDGetFail(e);
            }
        }
    }
}
