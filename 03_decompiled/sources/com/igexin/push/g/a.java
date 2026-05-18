package com.igexin.push.g;

import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.FileReader;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f6283a = "BasicCheck";

    private static String a(int i) {
        String str;
        try {
            str = a(String.format("/proc/%d/cmdline", Integer.valueOf(i))).trim();
        } catch (Exception e) {
            com.igexin.c.a.c.a.a(e);
            str = null;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return a(String.format("/proc/%d/stat", Integer.valueOf(i))).split("\\s+")[1].replace("(", "").replace(")", "");
            }
        } catch (Exception e2) {
            com.igexin.c.a.c.a.a(e2);
        }
        return str;
    }

    public static boolean b() {
        try {
            for (String str : com.igexin.push.config.d.B.split(",")) {
                if (o.e().toLowerCase().contains(str.toLowerCase())) {
                    return true;
                }
            }
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
        }
        return false;
    }

    private static boolean c() {
        try {
            for (String str : com.igexin.push.core.e.aI.split(",")) {
                if (com.igexin.push.core.e.F.toLowerCase().contains(str.toLowerCase())) {
                    return true;
                }
            }
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
        }
        return false;
    }

    private static String a(String str) {
        FileReader fileReader;
        Throwable th;
        BufferedReader bufferedReader;
        try {
            StringBuilder sb = new StringBuilder();
            fileReader = new FileReader(str);
            try {
                bufferedReader = new BufferedReader(fileReader);
                while (true) {
                    try {
                        try {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                break;
                            }
                            sb.append(readLine);
                            sb.append("\n");
                        } catch (Exception e) {
                            e = e;
                            com.igexin.c.a.c.a.a(e);
                            if (fileReader != null) {
                                try {
                                    fileReader.close();
                                } catch (Exception e2) {
                                    com.igexin.c.a.c.a.a(e2);
                                }
                            }
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception e3) {
                                    com.igexin.c.a.c.a.a(e3);
                                }
                            }
                            return null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (fileReader != null) {
                            try {
                                fileReader.close();
                            } catch (Exception e4) {
                                com.igexin.c.a.c.a.a(e4);
                            }
                        }
                        if (bufferedReader == null) {
                            throw th;
                        }
                        try {
                            bufferedReader.close();
                            throw th;
                        } catch (Exception e5) {
                            com.igexin.c.a.c.a.a(e5);
                            throw th;
                        }
                    }
                }
                if (sb.length() > 2) {
                    String substring = sb.substring(0, sb.length() - 2);
                    try {
                        fileReader.close();
                    } catch (Exception e6) {
                        com.igexin.c.a.c.a.a(e6);
                    }
                    try {
                        bufferedReader.close();
                    } catch (Exception e7) {
                        com.igexin.c.a.c.a.a(e7);
                    }
                    return substring;
                }
                String sb2 = sb.toString();
                try {
                    fileReader.close();
                } catch (Exception e8) {
                    com.igexin.c.a.c.a.a(e8);
                }
                try {
                    bufferedReader.close();
                } catch (Exception e9) {
                    com.igexin.c.a.c.a.a(e9);
                }
                return sb2;
            } catch (Exception e10) {
                e = e10;
                bufferedReader = null;
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        } catch (Exception e11) {
            e = e11;
            bufferedReader = null;
            fileReader = null;
        } catch (Throwable th4) {
            fileReader = null;
            th = th4;
            bufferedReader = null;
        }
    }

    public static boolean a() {
        try {
            Class.forName("com.igexin.push.g.g");
            return true;
        } catch (Exception e) {
            com.igexin.c.a.c.a.a(e);
            return false;
        }
    }
}
