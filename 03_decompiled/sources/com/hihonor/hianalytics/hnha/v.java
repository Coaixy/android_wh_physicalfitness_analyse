package com.hihonor.hianalytics.hnha;

import android.content.ContentValues;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.alibaba.idst.nui.FileUtil;
import com.hihonor.hianalytics.util.SystemUtils;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class v {
    public static int a(List<p0> list, long j) {
        int size = list == null ? 0 : list.size();
        if (size <= 0) {
            j2.a("StoreUtils", "findTagTypeIndexByID empty list");
            return -1;
        }
        for (int i = 0; i < size; i++) {
            if (list.get(i).a() == j) {
                return i;
            }
        }
        return -1;
    }

    public static ContentValues b(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_state", Integer.valueOf(i));
        contentValues.put("_uTime", Long.valueOf(System.currentTimeMillis()));
        if (i == 1) {
            contentValues.put("_sPId", Long.valueOf(j.b().a()));
        } else {
            contentValues.put("_sPId", (Integer) 0);
        }
        return contentValues;
    }

    @NonNull
    public static Pair<String, String[]> c(int i) {
        return Pair.create("SELECT _id,_iiTtId FROM idsInfo WHERE _iiTtId IN (SELECT _iiTtId FROM idsInfo GROUP BY _iiTtId HAVING count(_iiTtId) > ?) ORDER BY _cTime DESC", new String[]{String.valueOf(i)});
    }

    @NonNull
    public static List<Pair<String, String[]>> d(@NonNull List<n0> list) {
        return f(new LinkedList(list));
    }

    public static Pair<String, String[]> e(@NonNull List<String> list) {
        int size = list.size();
        StringBuilder sb = new StringBuilder();
        sb.append("_id IN (");
        String[] strArr = new String[size];
        int i = 0;
        while (i < size) {
            strArr[i] = String.valueOf(list.get(i));
            sb.append("?");
            sb.append(i == size + (-1) ? ")" : ",");
            i++;
        }
        return Pair.create(sb.toString(), strArr);
    }

    @NonNull
    public static List<Pair<String, String[]>> f(@NonNull List<i0> list) {
        int i;
        Pair<List<Pair<String, String>>, List<String>> i2 = i(list);
        LinkedList linkedList = new LinkedList();
        int size = ((List) i2.first).size();
        int size2 = ((List) i2.second).size();
        int i3 = (size * 2) + size2;
        if (i3 <= 0) {
            linkedList.add(Pair.create(null, null));
        } else {
            int i4 = 0;
            int i5 = 0;
            while (i3 > 0) {
                int min = Math.min(i3, 600);
                String[] strArr = new String[min];
                StringBuilder sb = new StringBuilder();
                int i6 = 0;
                boolean z = false;
                while (i4 < size && i6 + 2 <= min) {
                    if (i6 != 0) {
                        sb.append(" OR ");
                    }
                    Pair pair = (Pair) ((List) i2.first).get(i4);
                    int i7 = i6 + 1;
                    strArr[i6] = (String) pair.first;
                    i6 += 2;
                    strArr[i7] = (String) pair.second;
                    sb.append("_id");
                    sb.append(" BETWEEN ? AND ?");
                    i4++;
                    z = true;
                }
                boolean z2 = false;
                while (i5 < size2) {
                    int i8 = i6 + 1;
                    if (i8 > min) {
                        break;
                    }
                    if (z2) {
                        i = size;
                    } else {
                        if (z) {
                            sb.append(" OR ");
                        }
                        sb.append("_id");
                        sb.append(" IN(");
                        i = size;
                        z2 = true;
                    }
                    strArr[i6] = (String) ((List) i2.second).get(i5);
                    sb.append("?");
                    sb.append((i5 == size2 + (-1) || i8 == min) ? ")" : ",");
                    i5++;
                    i6 = i8;
                    size = i;
                }
                int i9 = size;
                linkedList.add(Pair.create(sb.toString(), strArr));
                i3 -= min;
                size = i9;
            }
        }
        return linkedList;
    }

    @NonNull
    public static List<Pair<String, String[]>> g(@NonNull List<h3> list) {
        return f(new LinkedList(list));
    }

    public static Pair<String, String[]> h(@NonNull List<p0> list) {
        int size = list.size();
        String[] strArr = new String[size];
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT ");
        sb.append("_reqId");
        sb.append(",");
        sb.append("SUM(");
        sb.append("_size");
        sb.append(") as reqIdSize");
        sb.append(" FROM ");
        sb.append("events");
        sb.append(" WHERE ");
        sb.append("_reqId");
        sb.append(" IS NOT NULL AND ");
        sb.append("_state");
        sb.append(" IN (");
        int i = 0;
        sb.append(0);
        sb.append(",");
        sb.append(2);
        sb.append(")");
        sb.append(" AND ");
        sb.append("_dataState");
        sb.append(" != ");
        sb.append(1);
        sb.append(" AND ");
        sb.append("_eTtId");
        sb.append(" IN (");
        while (i < size) {
            p0 p0Var = list.get(i);
            strArr[i] = String.valueOf(p0Var == null ? 0L : p0Var.a());
            sb.append("?");
            sb.append(i == size + (-1) ? ")" : ",");
            i++;
        }
        sb.append(" GROUP BY ");
        sb.append("_reqId");
        return Pair.create(sb.toString(), strArr);
    }

    @NonNull
    private static Pair<List<Pair<String, String>>, List<String>> i(@NonNull List<i0> list) {
        int size = list.size();
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        if (size < 10) {
            Iterator<i0> it = list.iterator();
            while (it.hasNext()) {
                i0 next = it.next();
                linkedList2.add(next == null ? "0" : String.valueOf(next.a()));
            }
        } else {
            List<Pair<String, String>> b = com.hihonor.hianalytics.util.g.b(list);
            if (b.size() <= 0) {
                Iterator<i0> it2 = list.iterator();
                while (it2.hasNext()) {
                    i0 next2 = it2.next();
                    linkedList2.add(next2 == null ? "0" : String.valueOf(next2.a()));
                }
            } else {
                for (Pair<String, String> pair : b) {
                    if (Objects.equals(pair.first, pair.second)) {
                        linkedList2.add((String) pair.first);
                    } else {
                        linkedList.add(pair);
                    }
                }
            }
        }
        return Pair.create(linkedList, linkedList2);
    }

    public static ContentValues a(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_dataState", Integer.valueOf(i));
        return contentValues;
    }

    public static Pair<String, String[]> b() {
        return Pair.create("_state = 1 AND (_uTime < " + (com.hihonor.hianalytics.util.r.b() - 360000) + " OR _sPId IN (SELECT _id FROM processes WHERE _pName=\"" + j.b().c + "\"))", null);
    }

    public static Pair<String, String[]> c(@NonNull List<p0> list) {
        int size = list.size();
        String[] strArr = new String[size];
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT ");
        sb.append("_eTtId");
        sb.append(",COUNT(*) as totalCount,SUM(");
        sb.append("_size");
        sb.append(") as totalSize FROM ");
        sb.append("events");
        sb.append(" WHERE ");
        sb.append("_dataState");
        sb.append(" != ");
        sb.append(1);
        sb.append(" AND ");
        sb.append("_eTtId");
        sb.append(" IN (");
        int i = 0;
        while (i < size) {
            p0 p0Var = list.get(i);
            strArr[i] = String.valueOf(p0Var == null ? 0L : p0Var.a());
            sb.append("?");
            sb.append(i == size + (-1) ? ")" : ",");
            i++;
        }
        sb.append(" GROUP BY ");
        sb.append("_eTtId");
        return Pair.create(sb.toString(), strArr);
    }

    public static Pair<String, String[]> a() {
        LinkedList linkedList = new LinkedList();
        List<String> b = SystemUtils.b();
        for (o0 o0Var : j.a()) {
            long a2 = o0Var.a();
            if (a2 > 0 && !o0Var.c() && !b.contains(o0Var.c)) {
                linkedList.add(Long.valueOf(a2));
            }
        }
        String[] strArr = !linkedList.isEmpty() ? new String[linkedList.size()] : null;
        long b2 = com.hihonor.hianalytics.util.r.b() - 360000;
        StringBuilder sb = new StringBuilder();
        sb.append("_state");
        sb.append(" = ");
        sb.append(1);
        sb.append(" AND (");
        sb.append("_uTime");
        sb.append(" < ");
        sb.append(b2);
        if (strArr != null) {
            sb.append(" OR ");
            sb.append("_sPId");
            sb.append(" IN (");
            int i = 0;
            while (i < strArr.length) {
                strArr[i] = String.valueOf(linkedList.get(i));
                sb.append("?");
                sb.append(i == strArr.length - 1 ? ")" : ",");
                i++;
            }
        }
        sb.append(")");
        return Pair.create(sb.toString(), strArr);
    }

    public static Pair<String, String[]> b(@NonNull List<String> list) {
        int size = list.size();
        String[] strArr = new String[size];
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT ");
        sb.append("_eIdsId");
        sb.append(",COUNT(*) as totalCount");
        sb.append(" FROM ");
        sb.append("events");
        sb.append(" WHERE ");
        sb.append("_eIdsId");
        sb.append(" IN (");
        int i = 0;
        while (i < size) {
            strArr[i] = list.get(i);
            sb.append("?");
            sb.append(i == size + (-1) ? ")" : ",");
            i++;
        }
        sb.append(" GROUP BY ");
        sb.append("_eIdsId");
        return Pair.create(sb.toString(), strArr);
    }

    public static Pair<String, String[]> c(@NonNull List<p0> list, long j) {
        int size = list.size();
        String[] strArr = new String[size + 1];
        int i = 0;
        strArr[0] = String.valueOf(j);
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT ");
        sb.append("events");
        sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
        sb.append("_id");
        sb.append(" as evtId");
        sb.append(",");
        sb.append("_size");
        sb.append(" FROM ");
        sb.append("events");
        sb.append(" INNER JOIN ");
        sb.append("idsInfo");
        sb.append(" ON ");
        sb.append("events");
        sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
        sb.append("_eIdsId");
        sb.append(" = ");
        sb.append("idsInfo");
        sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
        sb.append("_id");
        sb.append(" WHERE ");
        sb.append("_reqId");
        sb.append(" IS NULL AND ");
        sb.append("evtId >");
        sb.append("? AND ");
        sb.append("_state");
        sb.append(" IN (");
        sb.append(0);
        sb.append(",");
        sb.append(2);
        sb.append(")");
        sb.append(" AND ");
        sb.append("_dataState");
        sb.append(" != ");
        sb.append(1);
        sb.append(" AND ");
        sb.append("events");
        sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
        sb.append("_eTtId");
        sb.append(" IN (");
        while (i < size) {
            p0 p0Var = list.get(i);
            int i2 = i + 1;
            strArr[i2] = String.valueOf(p0Var == null ? 0L : p0Var.a());
            sb.append("?");
            sb.append(i == size + (-1) ? ")" : ",");
            i = i2;
        }
        sb.append(" ORDER BY evtId ASC");
        return Pair.create(sb.toString(), strArr);
    }

    @NonNull
    public static Pair<String, String[]> a(long j) {
        return Pair.create("_sTime < ?", new String[]{String.valueOf(j)});
    }

    public static p0 b(List<p0> list, long j) {
        int a2 = a(list, j);
        if (a2 < 0) {
            return null;
        }
        return list.get(a2);
    }

    public static Pair<String, String[]> a(@NonNull String str) {
        return Pair.create("_eTtId IN (SELECT _id FROM tagTypes WHERE _tag = ?)", new String[]{str});
    }

    @NonNull
    public static Pair<String, String[]> a(@NonNull String str, Set<String> set, Set<String> set2, Set<String> set3) {
        int i;
        String[] strArr;
        int size = set.size();
        int size2 = set2.size();
        int size3 = set3.size();
        int i2 = size + size2 + size3;
        if (TextUtils.isEmpty(str) || i2 <= 0) {
            j2.g("StoreUtils", "getStatQuery illegal tableName=" + str + ",totalSize=" + i2);
            return Pair.create(null, null);
        }
        StringBuilder sb = new StringBuilder();
        if (size3 > 0 && size3 < 600) {
            String[] strArr2 = new String[size3];
            sb.append("SELECT * FROM ");
            sb.append(str);
            sb.append(" WHERE ");
            sb.append("_reportType");
            sb.append(" IN(");
            Iterator<String> it = set3.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                int i4 = i3 + 1;
                strArr2[i3] = it.next();
                sb.append("?");
                sb.append(i4 == size3 ? ")" : ",");
                i3 = i4;
            }
            sb.append(" AND ");
            sb.append("_state");
            sb.append(" = ");
            sb.append(0);
            sb.append(" AND ");
            sb.append("_dataState");
            sb.append(" != ");
            sb.append(1);
            return Pair.create(sb.toString(), strArr2);
        }
        if (size <= 0) {
            i = 600;
        } else {
            if (size < 600) {
                String[] strArr3 = new String[size];
                sb.append("SELECT * FROM ");
                sb.append(str);
                sb.append(" WHERE ");
                sb.append("_statType");
                sb.append(" IN(");
                Iterator<String> it2 = set.iterator();
                int i5 = 0;
                while (it2.hasNext()) {
                    int i6 = i5 + 1;
                    strArr3[i5] = it2.next();
                    sb.append("?");
                    sb.append(i6 == size ? ")" : ",");
                    i5 = i6;
                }
                strArr = strArr3;
                sb.append(" AND ");
                sb.append("_state");
                sb.append(" = ");
                sb.append(0);
                sb.append(" AND ");
                sb.append("_dataState");
                sb.append(" != ");
                sb.append(1);
                return Pair.create(sb.toString(), strArr);
            }
            i = 600;
        }
        if (size2 >= i || size2 <= 0) {
            sb.append("SELECT * FROM ");
            sb.append(str);
            sb.append(" WHERE ");
            sb.append("_state");
            sb.append(" = ");
            sb.append(0);
            sb.append(" AND ");
            sb.append("_dataState");
            sb.append(" != ");
            sb.append(1);
            strArr = null;
            return Pair.create(sb.toString(), strArr);
        }
        String[] strArr4 = new String[size2];
        sb.append("SELECT * FROM ");
        sb.append(str);
        sb.append(" WHERE ");
        sb.append("_sTime");
        sb.append(" IN(");
        Iterator<String> it3 = set2.iterator();
        int i7 = 0;
        while (it3.hasNext()) {
            int i8 = i7 + 1;
            strArr4[i7] = it3.next();
            sb.append("?");
            sb.append(i8 == size2 ? ")" : ",");
            i7 = i8;
        }
        strArr = strArr4;
        sb.append(" AND ");
        sb.append("_state");
        sb.append(" = ");
        sb.append(0);
        sb.append(" AND ");
        sb.append("_dataState");
        sb.append(" != ");
        sb.append(1);
        return Pair.create(sb.toString(), strArr);
    }

    public static Pair<String, String[]> a(@NonNull List<p0> list, long j, long j2) {
        int size = list.size();
        String[] strArr = new String[size + 2];
        int i = 0;
        strArr[0] = String.valueOf(j);
        strArr[1] = String.valueOf(j2);
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT ");
        sb.append("idsInfo");
        sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
        sb.append("_id");
        sb.append(" as idsId,");
        sb.append("idsInfo");
        sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
        sb.append("_cTime");
        sb.append(" as idsTime,");
        sb.append("_iiTtId");
        sb.append(",");
        sb.append("_appId");
        sb.append(",");
        sb.append("_url");
        sb.append(",");
        sb.append("_idsInfo");
        sb.append(",");
        sb.append("idsInfo");
        sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
        sb.append("_crMd");
        sb.append(" as idsCMd,");
        sb.append("idsInfo");
        sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
        sb.append("_kMd");
        sb.append(" as idsKMd,");
        sb.append("idsInfo");
        sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
        sb.append("_ksMd");
        sb.append(" as idsKsMd,");
        sb.append("events");
        sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
        sb.append("_id");
        sb.append(" as evtId,");
        sb.append("events");
        sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
        sb.append("_cTime");
        sb.append(" as evtCTime,");
        sb.append("_cTimeZone");
        sb.append(",");
        sb.append("_uTime");
        sb.append(",");
        sb.append("_evtId");
        sb.append(",");
        sb.append("_sourceType");
        sb.append(",");
        sb.append("_cnt");
        sb.append(",");
        sb.append("_state");
        sb.append(",");
        sb.append("_sId");
        sb.append(",");
        sb.append("_sState");
        sb.append(",");
        sb.append("_reqId");
        sb.append(",");
        sb.append("_eTtId");
        sb.append(",");
        sb.append("_evtAppId");
        sb.append(",");
        sb.append("events");
        sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
        sb.append("_crMd");
        sb.append(" as evtCMd,");
        sb.append("events");
        sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
        sb.append("_kMd");
        sb.append(" as evtKMd,");
        sb.append("events");
        sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
        sb.append("_ksMd");
        sb.append(" as evtKsMd");
        sb.append(" FROM ");
        sb.append("events");
        sb.append(" INNER JOIN ");
        sb.append("idsInfo");
        sb.append(" ON ");
        sb.append("events");
        sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
        sb.append("_eIdsId");
        sb.append(" = ");
        sb.append("idsInfo");
        sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
        sb.append("_id");
        sb.append(" WHERE ");
        sb.append("_reqId");
        sb.append(" IS NULL AND ");
        sb.append("evtId >");
        sb.append("? AND ");
        sb.append("evtId <");
        sb.append("? AND ");
        sb.append("_state");
        sb.append(" IN (");
        sb.append(0);
        sb.append(",");
        sb.append(2);
        sb.append(")");
        sb.append(" AND ");
        sb.append("_dataState");
        sb.append(" != ");
        sb.append(1);
        sb.append(" AND ");
        sb.append("events");
        sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
        sb.append("_eTtId");
        sb.append(" IN (");
        while (i < size) {
            p0 p0Var = list.get(i);
            strArr[i + 2] = String.valueOf(p0Var == null ? 0L : p0Var.a());
            sb.append("?");
            sb.append(i == size + (-1) ? ")" : ",");
            i++;
        }
        sb.append(" ORDER BY evtId ASC");
        return Pair.create(sb.toString(), strArr);
    }

    public static Pair<String, String[]> a(@NonNull List<p0> list, @NonNull List<String> list2) {
        int size = list.size();
        int size2 = list2.size();
        String[] strArr = new String[size + size2];
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT ");
        sb.append("idsInfo");
        sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
        sb.append("_id");
        sb.append(" as idsId,");
        sb.append("idsInfo");
        sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
        sb.append("_cTime");
        sb.append(" as idsTime,");
        sb.append("_iiTtId");
        sb.append(",");
        sb.append("_appId");
        sb.append(",");
        sb.append("_url");
        sb.append(",");
        sb.append("_idsInfo");
        sb.append(",");
        sb.append("idsInfo");
        sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
        sb.append("_crMd");
        sb.append(" as idsCMd,");
        sb.append("idsInfo");
        sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
        sb.append("_kMd");
        sb.append(" as idsKMd,");
        sb.append("idsInfo");
        sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
        sb.append("_ksMd");
        sb.append(" as idsKsMd,");
        sb.append("events");
        sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
        sb.append("_id");
        sb.append(" as evtId,");
        sb.append("events");
        sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
        sb.append("_cTime");
        sb.append(" as evtCTime,");
        sb.append("_cTimeZone");
        sb.append(",");
        sb.append("_uTime");
        sb.append(",");
        sb.append("_evtId");
        sb.append(",");
        sb.append("_sourceType");
        sb.append(",");
        sb.append("_cnt");
        sb.append(",");
        sb.append("_state");
        sb.append(",");
        sb.append("_sId");
        sb.append(",");
        sb.append("_sState");
        sb.append(",");
        sb.append("_reqId");
        sb.append(",");
        sb.append("_eTtId");
        sb.append(",");
        sb.append("_evtAppId");
        sb.append(",");
        sb.append("events");
        sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
        sb.append("_crMd");
        sb.append(" as evtCMd,");
        sb.append("events");
        sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
        sb.append("_kMd");
        sb.append(" as evtKMd,");
        sb.append("events");
        sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
        sb.append("_ksMd");
        sb.append(" as evtKsMd");
        sb.append(" FROM ");
        sb.append("events");
        sb.append(" INNER JOIN ");
        sb.append("idsInfo");
        sb.append(" ON ");
        sb.append("events");
        sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
        sb.append("_eIdsId");
        sb.append(" = ");
        sb.append("idsInfo");
        sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
        sb.append("_id");
        sb.append(" WHERE ");
        sb.append("_reqId");
        sb.append(" IS NOT NULL AND ");
        sb.append("_state");
        sb.append(" IN (");
        int i = 0;
        sb.append(0);
        sb.append(",");
        sb.append(2);
        sb.append(")");
        sb.append(" AND ");
        sb.append("_dataState");
        sb.append(" != ");
        sb.append(1);
        sb.append(" AND ");
        sb.append("events");
        sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
        sb.append("_eTtId");
        sb.append(" IN (");
        int i2 = 0;
        while (i2 < size) {
            p0 p0Var = list.get(i2);
            strArr[i2] = String.valueOf(p0Var == null ? 0L : p0Var.a());
            sb.append("?");
            sb.append(i2 == size + (-1) ? ")" : ",");
            i2++;
        }
        sb.append(" AND ");
        sb.append("_reqId");
        sb.append(" IN (");
        while (i < size2) {
            strArr[i + size] = list2.get(i);
            sb.append("?");
            sb.append(i == size2 + (-1) ? ")" : ",");
            i++;
        }
        sb.append(" ORDER BY evtId ASC");
        return Pair.create(sb.toString(), strArr);
    }

    public static String a(int i, int i2) {
        return "SELECT events._id,events._cTime as eTime,events._uTime,events._cTimeZone,events._evtId,events._sourceType,events._cnt,events._state,events._sId,events._sState,events._reqId,tagTypes._tag,tagTypes._type FROM events INNER JOIN tagTypes ON events._eTtId = tagTypes._id WHERE events._state IN (0,2) AND events._dataState != 1 ORDER BY eTime ASC LIMIT " + Math.max(i, 1) + " OFFSET " + Math.max(i2, 0);
    }

    @NonNull
    public static List<h3> a(List<h3> list) {
        if (list == null || list.isEmpty()) {
            return Collections.emptyList();
        }
        LinkedList linkedList = new LinkedList();
        for (h3 h3Var : list) {
            if (h3Var.g()) {
                linkedList.add(h3Var);
            }
        }
        return linkedList;
    }
}
