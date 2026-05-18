package com.byazt.be;

import android.content.ContentValues;
import android.database.Cursor;
import com.byazt.be.mi;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1429, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l implements ix {
    @Override // com.byazt.be.ix
    public void ix(String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("is_using", (Integer) 0);
        com.byazt.ma.st.update(jf.getContext(), "union_meta_cache", contentValues, "rit =?", new String[]{str});
    }

    @Override // com.byazt.be.ix
    public void st(String str, mi.ix ixVar, re reVar, mi.st stVar, st stVar2) {
        Cursor query = com.byazt.ma.st.query(jf.getContext(), "union_meta_cache", null, "rit =?", new String[]{str}, null, null, "create_time ASC");
        if (query != null && query.moveToFirst()) {
            int count = (query.getCount() - stVar.k()) + 1;
            if (count > 0) {
                do {
                    String string = query.getString(query.getColumnIndex(Constant.MAP_KEY_UUID));
                    if (stVar2 != null) {
                        stVar2.st(new mi.ix(query.getString(query.getColumnIndex("meta_data")), query.getLong(query.getColumnIndex("create_time")), query.getLong(query.getColumnIndex(PushConstants.REGISTER_STATUS_EXPIRE_TIME)), query.getString(query.getColumnIndex(Constant.MAP_KEY_UUID))));
                    }
                    com.byazt.ma.st.delete(jf.getContext(), "union_meta_cache", "rit=? AND uuid=?", new String[]{str, string});
                    count--;
                    if (count <= 0) {
                        break;
                    }
                } while (query.moveToNext());
            }
            query.close();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("rit", str);
        contentValues.put(Constant.MAP_KEY_UUID, ixVar.eb);
        contentValues.put("create_time", Long.valueOf(ixVar.st));
        contentValues.put("save_version", Integer.valueOf(ixVar.k));
        contentValues.put(PushConstants.REGISTER_STATUS_EXPIRE_TIME, Long.valueOf(ixVar.ix));
        contentValues.put("slot_type", stVar.st());
        contentValues.put("is_using", Integer.valueOf(reVar.st ? 1 : 0));
        contentValues.put(RemoteMessageConst.Notification.PRIORITY, Integer.valueOf(reVar.ix));
        contentValues.put("ad_index", Integer.valueOf(reVar.l));
        contentValues.put("meta_data", ixVar.l);
        com.byazt.ma.st.insert(jf.getContext(), "union_meta_cache", contentValues);
    }

    @Override // com.byazt.be.ix
    public mi.ix st(String str, mi.st stVar, long j, List<String> list) {
        Cursor st = st(stVar, str);
        if (st == null) {
            return null;
        }
        while (st.moveToNext()) {
            try {
                try {
                    String string = st.getString(st.getColumnIndex(Constant.MAP_KEY_UUID));
                    if (list != null && string != null && list.contains(string)) {
                    }
                    String string2 = st.getString(st.getColumnIndex("meta_data"));
                    long j2 = st.getLong(st.getColumnIndex("create_time"));
                    long j3 = st.getLong(st.getColumnIndex(PushConstants.REGISTER_STATUS_EXPIRE_TIME));
                    if (j <= 0 || j2 >= j) {
                        mi.ix ixVar = new mi.ix(string2, j2, j3, string);
                        st.close();
                        return ixVar;
                    }
                } catch (Exception e) {
                    ax.l("RewardFullLoadManager-DB", "db get error", e);
                }
            } catch (Throwable th) {
                st.close();
                throw th;
            }
        }
        st.close();
        return null;
    }

    @Override // com.byazt.be.ix
    public void st(String str) {
        com.byazt.ma.st.delete(jf.getContext(), "union_meta_cache", "rit =?", new String[]{str});
    }

    @Override // com.byazt.be.ix
    public void st(mi.st stVar) {
        com.byazt.ma.st.delete(jf.getContext(), "union_meta_cache", "slot_type =?", new String[]{stVar.st()});
    }

    @Override // com.byazt.be.ix
    public void st(String str, mi.st stVar, st stVar2) {
        Cursor query;
        long currentTimeMillis = System.currentTimeMillis();
        if (stVar2 != null && (query = com.byazt.ma.st.query(jf.getContext(), "union_meta_cache", null, "expire_time <? AND rit =?", new String[]{String.valueOf(currentTimeMillis), str}, null, null, null)) != null) {
            while (query.moveToNext()) {
                stVar2.st(new mi.ix(query.getString(query.getColumnIndex("meta_data")), query.getLong(query.getColumnIndex("create_time")), query.getLong(query.getColumnIndex(PushConstants.REGISTER_STATUS_EXPIRE_TIME)), query.getString(query.getColumnIndex(Constant.MAP_KEY_UUID))));
            }
            query.close();
        }
        if (stVar.l()) {
            com.byazt.ma.st.delete(jf.getContext(), "union_meta_cache", "rit =? AND (save_version!=? OR expire_time <?)", new String[]{str, "7421", String.valueOf(currentTimeMillis)});
        } else {
            com.byazt.ma.st.delete(jf.getContext(), "union_meta_cache", "rit =? AND expire_time <?", new String[]{str, String.valueOf(currentTimeMillis)});
        }
    }

    @Override // com.byazt.be.ix
    public void st(String str, String str2) {
        com.byazt.ma.st.delete(jf.getContext(), "union_meta_cache", "rit =? AND uuid =?", new String[]{str, str2});
    }

    @Override // com.byazt.be.ix
    public void st(String str, String str2, boolean z) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("is_using", Boolean.valueOf(z));
        com.byazt.ma.st.update(jf.getContext(), "union_meta_cache", contentValues, "rit =? AND uuid =?", new String[]{str, str2});
    }

    private Cursor st(mi.st stVar, String str) {
        long currentTimeMillis = System.currentTimeMillis();
        int eb = stVar.eb();
        if (eb == 1) {
            if (stVar.l()) {
                return com.byazt.ma.st.query(jf.getContext(), "union_meta_cache", null, "expire_time >? AND rit =? AND save_version =? AND is_using = 0", new String[]{String.valueOf(currentTimeMillis), str, "7421"}, null, null, "create_time DESC");
            }
            return com.byazt.ma.st.query(jf.getContext(), "union_meta_cache", null, "expire_time >? AND rit =? AND is_using = 0", new String[]{String.valueOf(currentTimeMillis), str}, null, null, "create_time DESC");
        }
        if (eb == 2) {
            if (stVar.l()) {
                return com.byazt.ma.st.query(jf.getContext(), "union_meta_cache", null, "expire_time >? AND rit =? AND save_version =? AND is_using = 0", new String[]{String.valueOf(currentTimeMillis), str, "7421"}, null, null, "priority DESC");
            }
            return com.byazt.ma.st.query(jf.getContext(), "union_meta_cache", null, "expire_time >? AND rit =? AND is_using = 0", new String[]{String.valueOf(currentTimeMillis), str}, null, null, "priority DESC");
        }
        if (eb != 3) {
            if (stVar.l()) {
                return com.byazt.ma.st.query(jf.getContext(), "union_meta_cache", null, "expire_time >? AND rit =? AND save_version =? AND is_using = 0", new String[]{String.valueOf(currentTimeMillis), str, "7421"}, null, null, null);
            }
            return com.byazt.ma.st.query(jf.getContext(), "union_meta_cache", null, "expire_time >? AND rit =? AND is_using = 0", new String[]{String.valueOf(currentTimeMillis), str}, null, null, null);
        }
        if (stVar.l()) {
            return com.byazt.ma.st.query(jf.getContext(), "union_meta_cache", null, "expire_time >? AND rit =? AND save_version =? AND is_using = 0", new String[]{String.valueOf(currentTimeMillis), str, "7421"}, null, null, "ad_index ASC, create_time DESC");
        }
        return com.byazt.ma.st.query(jf.getContext(), "union_meta_cache", null, "expire_time >? AND rit =? AND is_using = 0", new String[]{String.valueOf(currentTimeMillis), str}, null, null, "ad_index ASC, create_time DESC");
    }
}
