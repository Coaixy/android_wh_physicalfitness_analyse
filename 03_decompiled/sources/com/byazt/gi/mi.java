package com.byazt.gi;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_PROCESSOR_ADDR, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class mi extends ix {
    public com.byazt.ul.eb ix;
    public com.byazt.cu.st k;
    public List<String> l;

    public mi(Context context, com.byazt.cu.st stVar, com.byazt.ul.eb ebVar) {
        super(context, ebVar, stVar == null ? com.byazt.cu.st.l() : stVar);
        this.l = new ArrayList();
        this.k = stVar;
        this.ix = ebVar;
        if (stVar == null) {
            this.k = com.byazt.cu.st.l();
        }
    }

    public static String eb(String str) {
        return "ALTER TABLE " + str + " ADD COLUMN encrypt INTEGER default 0";
    }

    @Override // com.byazt.gi.l
    public String delete(List<com.byazt.ul.ix> list) {
        if (list == null || list.size() == 0) {
            return "list is empty";
        }
        LinkedList linkedList = new LinkedList();
        Iterator<com.byazt.ul.ix> it = list.iterator();
        while (it.hasNext()) {
            linkedList.add(it.next().l());
        }
        com.byazt.bw.st.st(list, this.ix, st());
        String st = com.byazt.kk.ix.st(getContext(), "DELETE FROM " + st() + " WHERE " + st("id", (List<?>) linkedList, 1000, true), this.ix);
        st(linkedList);
        return st;
    }

    public byte ix() {
        return (byte) 1;
    }

    @Override // com.byazt.gi.ix
    public com.byazt.ul.eb k() {
        return this.ix;
    }

    public byte l() {
        return (byte) 2;
    }

    @Override // com.byazt.vv.st
    public boolean st(com.byazt.ul.ix ixVar) {
        return com.byazt.bw.st.k(ixVar);
    }

    private void k(List<com.byazt.ul.ix> list) {
        LinkedList linkedList = new LinkedList();
        Iterator<com.byazt.ul.ix> it = list.iterator();
        while (it.hasNext()) {
            linkedList.add(it.next().l());
        }
        com.byazt.kk.ix.st(getContext(), "UPDATE " + st() + " SET retry = retry+1 WHERE " + st("id", (List<?>) linkedList, 1000, true), this.ix);
    }

    public void l(List<String> list) {
        st();
        list.size();
        com.byazt.kk.ix.st(getContext(), "DELETE FROM " + st() + " WHERE " + st("id", (List<?>) list, 1000, true), this.ix);
        com.byazt.bw.ix.st(com.byazt.qp.ix.st.ek(), list.size(), this.ix);
        st(list);
    }

    @Override // com.byazt.gi.ix
    public String st() {
        return this.ix.ix().k();
    }

    @Override // com.byazt.gi.l
    public List<com.byazt.ul.ix> st(int i, String str, int i2, boolean z) {
        long st = com.byazt.qp.st.st(i, getContext(), this.ix);
        if (st <= 0) {
            st = 1;
        } else if (st > 100) {
            st = 100;
        }
        ArrayList arrayList = new ArrayList();
        this.l.clear();
        Cursor query = com.byazt.kk.ix.query(getContext(), st(), new String[]{"id", "value", "encrypt"}, null, null, null, null, str + " DESC limit " + st, this.ix);
        if (query != null) {
            while (true) {
                try {
                    if (query.moveToNext()) {
                        try {
                            String string = query.getString(query.getColumnIndex("id"));
                            String string2 = query.getString(query.getColumnIndex("value"));
                            if (query.getInt(query.getColumnIndex("encrypt")) == 1) {
                                string2 = this.ix.k().st(string2);
                            }
                            if (TextUtils.isEmpty(string2)) {
                                this.l.add(string);
                            } else {
                                if (arrayList.size() > 100) {
                                    break;
                                }
                                com.byazt.st.st stVar = new com.byazt.st.st(string, new JSONObject(string2));
                                stVar.ix(l());
                                stVar.st(ix());
                                arrayList.add(stVar);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                } finally {
                    try {
                        query.close();
                        if (!this.l.isEmpty()) {
                            l(this.l);
                            this.l.clear();
                        }
                        if (com.byazt.bw.st.st(i2) && !z) {
                            st(arrayList, 10, 604800000L);
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
        }
        return arrayList;
    }

    public static String k(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    @Override // com.byazt.gi.l
    public List<com.byazt.ul.ix> st(String str, int i, boolean z) {
        com.byazt.cu.st stVar = this.k;
        if (stVar == null) {
            return new ArrayList();
        }
        return st(stVar.ix(), str, i, z);
    }

    private void st(int i, long j) {
        long currentTimeMillis = System.currentTimeMillis() - j;
        Context context = getContext();
        String st = st();
        StringBuilder sb = new StringBuilder();
        sb.append(currentTimeMillis);
        String sb2 = sb.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(i);
        com.byazt.kk.ix.delete(context, st, "gen_time <? OR retry >?", new String[]{sb2, sb3.toString()}, this.ix);
    }

    public void st(List<com.byazt.ul.ix> list, int i, long j) {
        if (list == null || list.size() == 0) {
            return;
        }
        try {
            k(list);
            st(i, j);
        } catch (Exception unused) {
        }
    }

    private static String st(String str, List<?> list, int i, boolean z) {
        int i2;
        String str2 = z ? " IN " : " NOT IN ";
        String str3 = z ? " OR " : " AND ";
        int min = Math.min(i, 1000);
        int size = list.size();
        if (size % min == 0) {
            i2 = size / min;
        } else {
            i2 = (size / min) + 1;
        }
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i3 * min;
            String st = st(TextUtils.join("','", list.subList(i4, Math.min(i4 + min, size))), "");
            if (i3 != 0) {
                sb.append(str3);
            }
            sb.append(str);
            sb.append(str2);
            sb.append("('");
            sb.append(st);
            sb.append("')");
        }
        return st(sb.toString(), str + str2 + "('')");
    }

    private static String st(String str, String str2) {
        return !TextUtils.isEmpty(str) ? str : str2;
    }
}
