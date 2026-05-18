package com.byazt.eid;

import android.net.Uri;
import android.text.TextUtils;
import com.byazt.bgw.ax;
import com.byazt.bgw.x;
import com.byazt.bk.eb;
import com.byazt.bk.lg;
import com.byazt.eox.re;
import com.byazt.juy.iy;
import com.byazt.leu.BaseException;
import com.byazt.leu.mi;
import com.byazt.oqj.DownloadStatus;
import com.byazt.pw.BaseConstants;
import com.byazt.yon.DownloadInfo;
import com.byazt.yon.DownloadTask;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.adapter.internal.CommonCode;
import com.meizu.cloud.pushsdk.constants.SerializeConstants;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 673, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static void st(DownloadTask downloadTask, BaseException baseException, int i) {
        if (downloadTask == null) {
            return;
        }
        try {
            DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
            if (downloadInfo == null) {
                return;
            }
            x monitorDepend = downloadTask.getMonitorDepend();
            boolean isMonitorStatus = DownloadStatus.isMonitorStatus(i);
            if (!isMonitorStatus && !(isMonitorStatus = st(downloadInfo.getExtraMonitorStatus(), i)) && monitorDepend != null && (monitorDepend instanceof com.byazt.bgw.l)) {
                isMonitorStatus = st(((com.byazt.bgw.l) monitorDepend).st(), i);
            }
            if (isMonitorStatus) {
                try {
                    ax depend = downloadTask.getDepend();
                    if (depend != null) {
                        depend.st(downloadInfo, baseException, i);
                    }
                } catch (Throwable th) {
                    com.byazt.hd.ax.st(th);
                }
                st(monitorDepend, downloadInfo, baseException, i);
                st(com.byazt.juy.l.mi(), downloadInfo, baseException, i);
            }
        } catch (Throwable th2) {
            com.byazt.hd.ax.st(th2);
        }
    }

    private static boolean st(int[] iArr, int i) {
        if (iArr != null && iArr.length > 0) {
            for (int i2 : iArr) {
                if (i == i2) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void st(x xVar, DownloadInfo downloadInfo, BaseException baseException, int i) {
        if (xVar == null) {
            return;
        }
        try {
            String ix = xVar.ix();
            if (TextUtils.isEmpty(ix)) {
                ix = "default";
            }
            JSONObject st = st(ix, downloadInfo, baseException, i);
            if (st == null) {
                st = new JSONObject();
            }
            xVar.st(st);
        } catch (Throwable unused) {
        }
    }

    public static void st(ix ixVar, DownloadInfo downloadInfo, BaseException baseException, int i) {
        if (ixVar == null || !downloadInfo.isNeedSDKMonitor() || TextUtils.isEmpty(downloadInfo.getMonitorScene())) {
            return;
        }
        try {
            JSONObject st = st(downloadInfo.getMonitorScene(), downloadInfo, baseException, i);
            if (st == null) {
                st = new JSONObject();
            }
            if (i == -1) {
                st.put("status", baseException.getErrorCode());
            } else {
                st(i, st, downloadInfo);
            }
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    private static void st(int i, JSONObject jSONObject, DownloadInfo downloadInfo) throws JSONException {
        String str;
        if (i == -5) {
            str = "download_uncomplete";
        } else if (i == -4) {
            str = "download_cancel";
        } else if (i == -3) {
            double downloadSpeed = downloadInfo.getDownloadSpeed();
            if (downloadSpeed >= 0.0d) {
                jSONObject.put("download_speed", downloadSpeed);
            }
            str = "download_success";
        } else if (i == -2) {
            str = "download_pause";
        } else if (i == 0) {
            str = "download_create";
        } else if (i == 2) {
            str = "download_start";
        } else if (i != 6) {
            str = "";
        } else {
            str = "download_first_start";
        }
        jSONObject.put("status", str);
    }

    public static String st(String str) {
        try {
            if (TextUtils.isDigitsOnly(str)) {
                return String.valueOf(Long.valueOf(str).longValue() % 100);
            }
            return "";
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
            return "";
        }
    }

    private static JSONObject st(String str, DownloadInfo downloadInfo, BaseException baseException, int i) {
        String str2;
        Object obj;
        Object obj2;
        int i2;
        Object obj3;
        String str3;
        String str4;
        String str5;
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                iy v = com.byazt.juy.l.v();
                if (v == null) {
                    str2 = "";
                    obj = str2;
                    obj2 = obj;
                    i2 = 0;
                } else {
                    str2 = v.ix();
                    obj = st(str2);
                    obj2 = v.st();
                    i2 = v.l();
                }
                if (baseException == null || !(baseException instanceof mi)) {
                    obj3 = "";
                } else {
                    obj3 = ((mi) baseException).st();
                }
                jSONObject2.put("event_page", str);
                jSONObject2.put("app_id", obj2);
                jSONObject2.put("device_id", str2);
                jSONObject2.put("device_id_postfix", obj);
                jSONObject2.put(CommonCode.MapKey.UPDATE_VERSION, i2);
                jSONObject2.put("download_status", i);
                if (downloadInfo != null) {
                    jSONObject2.put("setting_tag", com.byazt.ytr.st.st(downloadInfo.getId()).l("setting_tag"));
                    jSONObject2.put("download_id", downloadInfo.getId());
                    jSONObject2.put("name", downloadInfo.getName());
                    jSONObject2.put("url", downloadInfo.getUrl());
                    jSONObject2.put("save_path", downloadInfo.getSavePath());
                    jSONObject2.put("download_time", downloadInfo.getDownloadTime());
                    jSONObject2.put("cur_bytes", downloadInfo.getCurBytes());
                    jSONObject2.put("total_bytes", downloadInfo.getTotalBytes());
                    jSONObject2.put("network_quality", downloadInfo.getNetworkQuality());
                    jSONObject2.put("only_wifi", downloadInfo.isOnlyWifi() ? 1 : 0);
                    jSONObject2.put("need_https_degrade", downloadInfo.isNeedHttpsToHttpRetry() ? 1 : 0);
                    jSONObject2.put("https_degrade_retry_used", downloadInfo.isHttpsToHttpRetryUsed() ? 1 : 0);
                    jSONObject2.put("md5", downloadInfo.getMd5() == null ? "" : downloadInfo.getMd5());
                    jSONObject2.put("chunk_count", downloadInfo.getChunkCount());
                    jSONObject2.put("is_force", downloadInfo.isForce() ? 1 : 0);
                    jSONObject2.put("retry_count", downloadInfo.getRetryCount());
                    jSONObject2.put("cur_retry_time", downloadInfo.getCurRetryTime());
                    jSONObject2.put("need_retry_delay", downloadInfo.isNeedRetryDelay() ? 1 : 0);
                    jSONObject2.put("need_reuse_first_connection", downloadInfo.isNeedReuseFirstConnection() ? 1 : 0);
                    jSONObject2.put("default_http_service_backup", downloadInfo.isNeedDefaultHttpServiceBackUp() ? 1 : 0);
                    jSONObject2.put("retry_delay_status", downloadInfo.getRetryDelayStatus().ordinal());
                    jSONObject2.put("backup_url_used", downloadInfo.isBackUpUrlUsed() ? 1 : 0);
                    jSONObject2.put("download_byte_error_retry_status", downloadInfo.getByteInvalidRetryStatus().ordinal());
                    jSONObject2.put("forbidden_handler_status", downloadInfo.getAsyncHandleStatus().ordinal());
                    jSONObject2.put("need_independent_process", downloadInfo.isNeedIndependentProcess() ? 1 : 0);
                    jSONObject2.put("head_connection_error_msg", downloadInfo.getHeadConnectionException() != null ? downloadInfo.getHeadConnectionException() : "");
                    jSONObject2.put(BaseConstants.EVENT_LABEL_EXTRA, downloadInfo.getExtra() != null ? downloadInfo.getExtra() : "");
                    jSONObject2.put("add_listener_to_same_task", downloadInfo.isAddListenerToSameTask() ? 1 : 0);
                    jSONObject2.put("backup_url_count", downloadInfo.getBackUpUrls() != null ? downloadInfo.getBackUpUrls().size() : 0);
                    jSONObject2.put("cur_backup_url_index", downloadInfo.getBackUpUrls() != null ? downloadInfo.getCurBackUpUrlIndex() : -1);
                    jSONObject2.put("forbidden_urls", downloadInfo.getForbiddenBackupUrls() != null ? downloadInfo.getForbiddenBackupUrls().toString() : "");
                    jSONObject2.put(SerializeConstants.TASK_ID, TextUtils.isEmpty(downloadInfo.getTaskId()) ? "" : downloadInfo.getTaskId());
                    try {
                        String url = downloadInfo.getUrl();
                        if (TextUtils.isEmpty(url)) {
                            str3 = "";
                            str4 = str3;
                            str5 = str4;
                        } else {
                            Uri parse = Uri.parse(url);
                            str4 = parse.getHost();
                            str5 = parse.getPath();
                            str3 = parse.getLastPathSegment();
                            if (!TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str3)) {
                                try {
                                    str5 = str5.substring(0, str5.length() - str3.length());
                                } catch (Throwable th) {
                                    com.byazt.hd.ax.st(th);
                                }
                            }
                        }
                        jSONObject2.put("url_host", str4);
                        jSONObject2.put("url_path", str5);
                        jSONObject2.put("url_last_path_segment", str3);
                    } catch (Throwable th2) {
                        com.byazt.hd.ax.st(th2);
                    }
                }
                jSONObject2.put("error_code", baseException != null ? baseException.getErrorCode() : 0);
                jSONObject2.put(a.hnadst, baseException != null ? baseException.getErrorMessage() : "");
                jSONObject2.put("request_log", obj3);
                return jSONObject2;
            } catch (JSONException e) {
                e = e;
                jSONObject = jSONObject2;
                com.byazt.hd.ax.st(e);
                return jSONObject;
            }
        } catch (JSONException e2) {
            e = e2;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:11|(4:68|69|70|(15:72|73|14|(2:49|(1:(2:57|(1:59)(2:60|61)))(1:54))|17|(2:21|22)|25|26|27|(1:29)|30|31|(1:41)|34|(2:38|39)(1:37)))|13|14|(0)|49|(1:51)|(0)|17|(3:19|21|22)|25|26|27|(0)|30|31|(0)|41|34|(0)|38|39) */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00fc, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0118, code lost:
    
        com.byazt.hd.ax.st(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ea A[Catch: all -> 0x003c, JSONException -> 0x00fc, TryCatch #3 {JSONException -> 0x00fc, blocks: (B:27:0x00af, B:29:0x00ea, B:30:0x00fe), top: B:26:0x00af, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x005b A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #4 {all -> 0x003c, blocks: (B:70:0x002f, B:72:0x0033, B:17:0x0081, B:19:0x0097, B:25:0x00aa, B:27:0x00af, B:29:0x00ea, B:30:0x00fe, B:38:0x0129, B:41:0x0121, B:45:0x0118, B:49:0x004a, B:51:0x0050, B:57:0x005b, B:61:0x0068, B:65:0x006e, B:67:0x007a, B:77:0x002c, B:69:0x0025), top: B:68:0x0025, inners: #0, #2, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void st(@androidx.annotation.Nullable com.byazt.bk.mi r13, java.lang.String r14, java.lang.String r15, long r16, java.lang.String r18, int r19, java.io.IOException r20, com.byazt.yon.DownloadInfo r21) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.eid.st.st(com.byazt.bk.mi, java.lang.String, java.lang.String, long, java.lang.String, int, java.io.IOException, com.byazt.yon.DownloadInfo):void");
    }

    public static void st(com.byazt.ytr.st stVar, DownloadInfo downloadInfo, String str, lg lgVar, boolean z, boolean z2, BaseException baseException, long j, long j2, boolean z3, long j3, long j4, long j5, JSONObject jSONObject) {
        st("download_io", stVar.ix("monitor_download_io"), stVar, downloadInfo, str, null, null, lgVar, z, z2, baseException, j, j2, z3, j3, j4, j5, null);
    }

    public static void st(com.byazt.ytr.st stVar, DownloadInfo downloadInfo, String str, String str2, String str3, boolean z, lg lgVar, BaseException baseException, long j, long j2) {
        st("segment_io", stVar.ix("monitor_segment_io"), stVar, downloadInfo, str, str2, str3, lgVar, z, false, baseException, j, j2, false, -1L, -1L, -1L, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    private static void st(String str, int i, com.byazt.ytr.st stVar, DownloadInfo downloadInfo, String str2, String str3, String str4, lg lgVar, boolean z, boolean z2, BaseException baseException, long j, long j2, boolean z3, long j3, long j4, long j5, JSONObject jSONObject) {
        String str5;
        int i2;
        int i3;
        if (i <= 0 || j2 <= 0) {
            return;
        }
        try {
            Uri parse = Uri.parse(str2);
            String host = parse.getHost();
            String path = parse.getPath();
            String lastPathSegment = parse.getLastPathSegment();
            int i4 = 0;
            if (!TextUtils.isEmpty(path) && !TextUtils.isEmpty(lastPathSegment)) {
                try {
                    path = path.substring(0, path.length() - lastPathSegment.length());
                } catch (Throwable unused) {
                }
            }
            String str6 = null;
            if (z) {
                i4 = 1;
            } else if (z2) {
                i4 = 2;
            } else if (baseException != null) {
                i4 = !re.l(com.byazt.juy.l.zw()) ? 1049 : baseException.getErrorCode();
                str6 = baseException.getErrorMessage();
            }
            JSONObject jSONObject2 = new JSONObject();
            String str7 = "";
            if (lgVar != null) {
                i3 = !(lgVar instanceof eb) ? 1 : 0;
                String st = lgVar.st("X-Cache");
                int contains = !TextUtils.isEmpty(st) ? st.toLowerCase().contains("hit") : -1;
                stVar.st("monitor_sla", 1);
                if (lgVar instanceof com.byazt.bk.st) {
                    str7 = ((com.byazt.bk.st) lgVar).re();
                }
                i2 = contains;
                str5 = str6;
            } else {
                str5 = str6;
                i2 = -1;
                i3 = -1;
            }
            double d = j / 1048576.0d;
            double d2 = j2;
            double nanos = d2 / TimeUnit.SECONDS.toNanos(1L);
            jSONObject2.put("setting_tag", stVar.l("setting_tag"));
            jSONObject2.put("url_host", host);
            jSONObject2.putOpt("host_ip", str3);
            jSONObject2.putOpt("host_real_ip", str4);
            jSONObject2.put("url_path", path);
            jSONObject2.put("url_last_path_segment", lastPathSegment);
            jSONObject2.put("net_lib", i3);
            jSONObject2.put("hit_cdn_cache", i2);
            jSONObject2.put("status_code", i4);
            jSONObject2.put("request_log", str7);
            if (str5 != null) {
                jSONObject2.put(a.hnadst, re.st(str5, stVar.st("exception_msg_length", 500)));
            }
            jSONObject2.put("download_sec", nanos);
            jSONObject2.put("download_mb", d);
            if (nanos > 0.0d) {
                jSONObject2.put("download_speed", d / nanos);
            }
            if (z3) {
                jSONObject2.put("rw_read_time", j3 / d2);
                jSONObject2.put("rw_write_time", j4 / d2);
                jSONObject2.put("rw_sync_time", j5 / d2);
            }
            jSONObject2.put("pkg_name", downloadInfo.getPackageName());
            jSONObject2.put("name", downloadInfo.getTitle());
            if (i != 1) {
                if (i == 3) {
                }
                if (i != 2 || i == 3) {
                    com.byazt.juy.l.rt().st(downloadInfo.getId(), str, jSONObject2);
                }
                return;
            }
            com.byazt.juy.l.mi();
            if (i != 2) {
            }
            com.byazt.juy.l.rt().st(downloadInfo.getId(), str, jSONObject2);
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    public static void st(DownloadInfo downloadInfo, List<com.byazt.kwm.lg> list) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("segments", com.byazt.kwm.lg.st(list));
            jSONObject.put("cur_bytes", downloadInfo.getCurBytes());
            jSONObject.put("total_bytes", downloadInfo.getTotalBytes());
            l rt = com.byazt.juy.l.rt();
            if (rt != null) {
                rt.st(downloadInfo.getId(), "segments_error", jSONObject);
            }
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }
}
