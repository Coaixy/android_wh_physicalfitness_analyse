package com.obs.services.internal.utils;

import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.obs.services.internal.IHeaders;
import com.obs.services.internal.ServiceException;
import com.obs.services.internal.security.BasicSecurityKey;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class AbstractAuthentication {
    public static String calculateSignature(String str, String str2) throws ServiceException {
        return ServiceUtils.signWithHmacSha1(str2, str);
    }

    private StringBuilder transCanonicalString(String str, String str2, SortedMap<String, Object> sortedMap) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("\n");
        String headerMetaPrefix = getIHeaders().headerMetaPrefix();
        for (Map.Entry<String, Object> entry : sortedMap.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof List) {
                value = ServiceUtils.join((List) value, ",", true);
            } else if (value == null) {
                value = "";
            }
            if (key.startsWith(headerMetaPrefix)) {
                sb.append(key);
                sb.append(':');
                sb.append(value.toString().trim());
            } else if (key.startsWith(str2)) {
                sb.append(key);
                sb.append(':');
                sb.append(value);
            } else {
                sb.append(value);
            }
            sb.append("\n");
        }
        return sb;
    }

    private SortedMap<String, Object> transHeaders(Map<String, String> map, String str, String str2) {
        List list;
        String lowerCase = "Date".toLowerCase();
        String lowerCase2 = "Content-Type".toLowerCase();
        String lowerCase3 = "Content-MD5".toLowerCase();
        TreeMap treeMap = new TreeMap();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (key != null) {
                    String lowerCase4 = key.toLowerCase(Locale.getDefault());
                    if (lowerCase4.equals(lowerCase2) || lowerCase4.equals(lowerCase3) || lowerCase4.equals(lowerCase)) {
                        treeMap.put(lowerCase4, value);
                    } else if (lowerCase4.startsWith(str)) {
                        if (treeMap.containsKey(lowerCase4)) {
                            list = (List) treeMap.get(lowerCase4);
                        } else {
                            ArrayList arrayList = new ArrayList();
                            treeMap.put(lowerCase4, arrayList);
                            list = arrayList;
                        }
                        list.add(value);
                    }
                }
            }
        }
        if (treeMap.containsKey(getIHeaders().dateHeader())) {
            treeMap.put(lowerCase, "");
        }
        if (str2 != null) {
            treeMap.put(lowerCase, str2);
        }
        if (!treeMap.containsKey(lowerCase2)) {
            treeMap.put(lowerCase2, "");
        }
        if (!treeMap.containsKey(lowerCase3)) {
            treeMap.put(lowerCase3, "");
        }
        return treeMap;
    }

    public abstract String getAuthPrefix();

    public abstract IHeaders getIHeaders();

    public final IAuthentication makeAuthorizationString(String str, Map<String, String> map, String str2, List<String> list, BasicSecurityKey basicSecurityKey) throws ServiceException {
        try {
            String makeServiceCanonicalString = makeServiceCanonicalString(str, str2, map, null, list);
            return new DefaultAuthentication(makeServiceCanonicalString, makeServiceCanonicalString, getAuthPrefix() + PPSLabelView.Code + basicSecurityKey.getAccessKey() + ":" + calculateSignature(makeServiceCanonicalString, basicSecurityKey.getSecretKey()));
        } catch (UnsupportedEncodingException e) {
            throw new ServiceException(e);
        }
    }

    public final String makeServiceCanonicalString(String str, String str2, Map<String, String> map, String str3, List<String> list) throws UnsupportedEncodingException {
        String headerPrefix = getIHeaders().headerPrefix();
        StringBuilder transCanonicalString = transCanonicalString(str, headerPrefix, transHeaders(map, headerPrefix, str3));
        int indexOf = str2.indexOf(63);
        if (indexOf < 0) {
            transCanonicalString.append(str2);
        } else {
            boolean z = false;
            transCanonicalString.append((CharSequence) str2, 0, indexOf);
            TreeMap treeMap = new TreeMap();
            for (String str4 : str2.substring(indexOf + 1).split("&")) {
                String[] split = str4.split(ContainerUtils.KEY_VALUE_DELIMITER);
                String decode = URLDecoder.decode(split[0], "UTF-8");
                String decode2 = split.length > 1 ? URLDecoder.decode(split[1], "UTF-8") : null;
                if (list.contains(decode.toLowerCase()) || decode.toLowerCase().startsWith(headerPrefix)) {
                    treeMap.put(decode, decode2);
                }
            }
            if (treeMap.size() > 0) {
                transCanonicalString.append("?");
            }
            for (Map.Entry entry : treeMap.entrySet()) {
                if (z) {
                    transCanonicalString.append("&");
                }
                transCanonicalString.append((String) entry.getKey());
                if (entry.getValue() != null) {
                    transCanonicalString.append(ContainerUtils.KEY_VALUE_DELIMITER);
                    transCanonicalString.append((String) entry.getValue());
                }
                z = true;
            }
        }
        return transCanonicalString.toString();
    }
}
