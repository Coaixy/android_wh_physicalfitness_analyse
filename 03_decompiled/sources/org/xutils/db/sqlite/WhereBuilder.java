package org.xutils.db.sqlite;

import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.opos.acs.st.STManager;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.xutils.db.converter.ColumnConverterFactory;
import org.xutils.db.table.ColumnUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public class WhereBuilder {
    private final List<String> whereItems = new ArrayList();

    private WhereBuilder() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Iterable] */
    private void appendCondition(String str, String str2, String str3, Object obj) {
        StringBuilder sb = new StringBuilder();
        if (this.whereItems.size() > 0) {
            sb.append(PPSLabelView.Code);
        }
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            sb.append(PPSLabelView.Code);
        }
        sb.append("\"");
        sb.append(str2);
        sb.append("\"");
        if ("!=".equals(str3)) {
            str3 = "<>";
        } else if ("==".equals(str3)) {
            str3 = ContainerUtils.KEY_VALUE_DELIMITER;
        }
        if (obj != null) {
            sb.append(PPSLabelView.Code);
            sb.append(str3);
            sb.append(PPSLabelView.Code);
            int i = 0;
            ?? r2 = 0;
            ?? arrayList = 0;
            if (STManager.REGION_OF_IN.equalsIgnoreCase(str3)) {
                if (obj instanceof Iterable) {
                    arrayList = (Iterable) obj;
                } else if (obj.getClass().isArray()) {
                    int length = Array.getLength(obj);
                    arrayList = new ArrayList(length);
                    while (i < length) {
                        arrayList.add(Array.get(obj, i));
                        i++;
                    }
                }
                if (arrayList == 0) {
                    throw new IllegalArgumentException("value must be an Array or an Iterable.");
                }
                StringBuilder sb2 = new StringBuilder("(");
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object convert2DbValueIfNeeded = ColumnUtils.convert2DbValueIfNeeded(it.next());
                    if (ColumnDbType.TEXT.equals(ColumnConverterFactory.getDbColumnType(convert2DbValueIfNeeded.getClass()))) {
                        String obj2 = convert2DbValueIfNeeded.toString();
                        if (obj2.indexOf(39) != -1) {
                            obj2 = obj2.replace("'", "''");
                        }
                        sb2.append("'");
                        sb2.append(obj2);
                        sb2.append("'");
                    } else {
                        sb2.append(convert2DbValueIfNeeded);
                    }
                    sb2.append(",");
                }
                sb2.deleteCharAt(sb2.length() - 1);
                sb2.append(")");
                sb.append(sb2.toString());
            } else if ("BETWEEN".equalsIgnoreCase(str3)) {
                if (obj instanceof Iterable) {
                    r2 = (Iterable) obj;
                } else if (obj.getClass().isArray()) {
                    int length2 = Array.getLength(obj);
                    r2 = new ArrayList(length2);
                    while (i < length2) {
                        r2.add(Array.get(obj, i));
                        i++;
                    }
                }
                if (r2 == 0) {
                    throw new IllegalArgumentException("value must be an Array or an Iterable.");
                }
                Iterator it2 = r2.iterator();
                if (!it2.hasNext()) {
                    throw new IllegalArgumentException("value must have tow items.");
                }
                Object next = it2.next();
                if (!it2.hasNext()) {
                    throw new IllegalArgumentException("value must have tow items.");
                }
                Object next2 = it2.next();
                Object convert2DbValueIfNeeded2 = ColumnUtils.convert2DbValueIfNeeded(next);
                Object convert2DbValueIfNeeded3 = ColumnUtils.convert2DbValueIfNeeded(next2);
                if (ColumnDbType.TEXT.equals(ColumnConverterFactory.getDbColumnType(convert2DbValueIfNeeded2.getClass()))) {
                    String obj3 = convert2DbValueIfNeeded2.toString();
                    if (obj3.indexOf(39) != -1) {
                        obj3 = obj3.replace("'", "''");
                    }
                    String obj4 = convert2DbValueIfNeeded3.toString();
                    if (obj4.indexOf(39) != -1) {
                        obj4 = obj4.replace("'", "''");
                    }
                    sb.append("'");
                    sb.append(obj3);
                    sb.append("'");
                    sb.append(" AND ");
                    sb.append("'");
                    sb.append(obj4);
                    sb.append("'");
                } else {
                    sb.append(convert2DbValueIfNeeded2);
                    sb.append(" AND ");
                    sb.append(convert2DbValueIfNeeded3);
                }
            } else {
                Object convert2DbValueIfNeeded4 = ColumnUtils.convert2DbValueIfNeeded(obj);
                if (ColumnDbType.TEXT.equals(ColumnConverterFactory.getDbColumnType(convert2DbValueIfNeeded4.getClass()))) {
                    String obj5 = convert2DbValueIfNeeded4.toString();
                    if (obj5.indexOf(39) != -1) {
                        obj5 = obj5.replace("'", "''");
                    }
                    sb.append("'");
                    sb.append(obj5);
                    sb.append("'");
                } else {
                    sb.append(convert2DbValueIfNeeded4);
                }
            }
        } else if (ContainerUtils.KEY_VALUE_DELIMITER.equals(str3)) {
            sb.append(" IS NULL");
        } else if ("<>".equals(str3)) {
            sb.append(" IS NOT NULL");
        } else {
            sb.append(PPSLabelView.Code);
            sb.append(str3);
            sb.append(" NULL");
        }
        this.whereItems.add(sb.toString());
    }

    public static WhereBuilder b() {
        return new WhereBuilder();
    }

    public WhereBuilder and(String str, String str2, Object obj) {
        appendCondition(this.whereItems.size() == 0 ? null : "AND", str, str2, obj);
        return this;
    }

    public WhereBuilder expr(String str) {
        this.whereItems.add(PPSLabelView.Code + str);
        return this;
    }

    public int getWhereItemSize() {
        return this.whereItems.size();
    }

    public WhereBuilder or(String str, String str2, Object obj) {
        appendCondition(this.whereItems.size() == 0 ? null : "OR", str, str2, obj);
        return this;
    }

    public String toString() {
        if (this.whereItems.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = this.whereItems.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
        }
        return sb.toString();
    }

    public static WhereBuilder b(String str, String str2, Object obj) {
        WhereBuilder whereBuilder = new WhereBuilder();
        whereBuilder.appendCondition(null, str, str2, obj);
        return whereBuilder;
    }

    public WhereBuilder and(WhereBuilder whereBuilder) {
        return expr((this.whereItems.size() == 0 ? PPSLabelView.Code : "AND ") + "(" + whereBuilder.toString() + ")");
    }

    public WhereBuilder or(WhereBuilder whereBuilder) {
        return expr((this.whereItems.size() == 0 ? PPSLabelView.Code : "OR ") + "(" + whereBuilder.toString() + ")");
    }
}
