package com.byazt.wd;

import com.alibaba.idst.nui.FileUtil;
import com.tencent.smtt.sdk.TbsListener;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

@com.byazt.od.st(st = {0, 1, 960, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class eb implements HostnameVerifier {
    public static final eb st = new eb();

    private eb() {
    }

    private boolean ix(String str, X509Certificate x509Certificate) {
        List<String> st2 = st(x509Certificate, 7);
        int size = st2.size();
        for (int i = 0; i < size; i++) {
            if (str.equalsIgnoreCase(st2.get(i))) {
                return true;
            }
        }
        return false;
    }

    private boolean l(String str, X509Certificate x509Certificate) {
        String st2;
        String lowerCase = str.toLowerCase(Locale.US);
        List<String> st3 = st(x509Certificate, 2);
        int size = st3.size();
        int i = 0;
        boolean z = false;
        while (i < size) {
            if (st(lowerCase, st3.get(i))) {
                return true;
            }
            i++;
            z = true;
        }
        if (z || (st2 = new k(x509Certificate.getSubjectX500Principal()).st("cn")) == null) {
            return false;
        }
        return st(lowerCase, st2);
    }

    public boolean st(String str, X509Certificate x509Certificate) {
        return com.byazt.jj.l.l(str) ? ix(str, x509Certificate) : l(str, x509Certificate);
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        try {
            return st(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
        } catch (SSLException unused) {
            return false;
        }
    }

    public static List<String> st(X509Certificate x509Certificate) {
        List<String> st2 = st(x509Certificate, 7);
        List<String> st3 = st(x509Certificate, 2);
        ArrayList arrayList = new ArrayList(st2.size() + st3.size());
        arrayList.addAll(st2);
        arrayList.addAll(st3);
        return arrayList;
    }

    private static List<String> st(X509Certificate x509Certificate, int i) {
        Integer num;
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return Collections.emptyList();
            }
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && (num = (Integer) list.get(0)) != null && num.intValue() == i && (str = (String) list.get(1)) != null) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return Collections.emptyList();
        }
    }

    public boolean st(String str, String str2) {
        if (str != null && str.length() != 0 && !str.startsWith(FileUtil.FILE_EXTENSION_SEPARATOR) && !str.endsWith("..") && str2 != null && str2.length() != 0 && !str2.startsWith(FileUtil.FILE_EXTENSION_SEPARATOR) && !str2.endsWith("..")) {
            if (!str.endsWith(FileUtil.FILE_EXTENSION_SEPARATOR)) {
                str = str + '.';
            }
            if (!str2.endsWith(FileUtil.FILE_EXTENSION_SEPARATOR)) {
                str2 = str2 + '.';
            }
            String lowerCase = str2.toLowerCase(Locale.US);
            if (!lowerCase.contains("*")) {
                return str.equals(lowerCase);
            }
            if (!lowerCase.startsWith("*.") || lowerCase.indexOf(42, 1) != -1 || str.length() < lowerCase.length() || "*.".equals(lowerCase)) {
                return false;
            }
            String substring = lowerCase.substring(1);
            if (!str.endsWith(substring)) {
                return false;
            }
            int length = str.length() - substring.length();
            return length <= 0 || str.lastIndexOf(46, length - 1) == -1;
        }
        return false;
    }
}
