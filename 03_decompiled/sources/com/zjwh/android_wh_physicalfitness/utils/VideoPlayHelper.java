package com.zjwh.android_wh_physicalfitness.utils;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.bytedance.pangle.provider.ContentProviderManager;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0013\u0014B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0004J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0007\u001a\u00020\u0004J\u000e\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/VideoPlayHelper;", "", "()V", "TAG", "", "checkVideoUrlAccessibility", "", "videoUrl", "clearVideoCache", "", "context", "Landroid/content/Context;", "diagnosePlaybackIssue", "Lcom/zjwh/android_wh_physicalfitness/utils/VideoPlayHelper$PlaybackDiagnosis;", "getVideoInfo", "Lcom/zjwh/android_wh_physicalfitness/utils/VideoPlayHelper$VideoInfo;", "isValidVideoUri", ContentProviderManager.PROVIDER_URI, "Landroid/net/Uri;", "PlaybackDiagnosis", "VideoInfo", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class VideoPlayHelper {

    @NotNull
    public static final VideoPlayHelper INSTANCE = new VideoPlayHelper();

    @NotNull
    private static final String TAG = "VideoPlayHelper";

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0003J\u0006\u0010\u0014\u001a\u00020\u0003J\u0006\u0010\u0015\u001a\u00020\u0016R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/VideoPlayHelper$PlaybackDiagnosis;", "", "videoUrl", "", "(Ljava/lang/String;)V", "issues", "", "getIssues", "()Ljava/util/List;", "videoInfo", "Lcom/zjwh/android_wh_physicalfitness/utils/VideoPlayHelper$VideoInfo;", "getVideoInfo", "()Lcom/zjwh/android_wh_physicalfitness/utils/VideoPlayHelper$VideoInfo;", "setVideoInfo", "(Lcom/zjwh/android_wh_physicalfitness/utils/VideoPlayHelper$VideoInfo;)V", "getVideoUrl", "()Ljava/lang/String;", "addIssue", "", "issue", "getIssuesSummary", "hasIssues", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class PlaybackDiagnosis {

        @NotNull
        private final List<String> issues;

        @Nullable
        private VideoInfo videoInfo;

        @NotNull
        private final String videoUrl;

        public PlaybackDiagnosis(@NotNull String videoUrl) {
            Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
            this.videoUrl = videoUrl;
            this.issues = new ArrayList();
        }

        public final void addIssue(@NotNull String issue) {
            Intrinsics.checkNotNullParameter(issue, "issue");
            this.issues.add(issue);
        }

        @NotNull
        public final List<String> getIssues() {
            return this.issues;
        }

        @NotNull
        public final String getIssuesSummary() {
            if (this.issues.isEmpty()) {
                return "未发现问题";
            }
            return "发现 " + this.issues.size() + " 个问题: " + CollectionsKt.joinToString$default(this.issues, ", ", null, null, 0, null, null, 62, null);
        }

        @Nullable
        public final VideoInfo getVideoInfo() {
            return this.videoInfo;
        }

        @NotNull
        public final String getVideoUrl() {
            return this.videoUrl;
        }

        public final boolean hasIssues() {
            return !this.issues.isEmpty();
        }

        public final void setVideoInfo(@Nullable VideoInfo videoInfo) {
            this.videoInfo = videoInfo;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/VideoPlayHelper$VideoInfo;", "", "url", "", "contentLength", "", "contentType", "lastModified", "isAccessible", "", "(Ljava/lang/String;JLjava/lang/String;JZ)V", "getContentLength", "()J", "getContentType", "()Ljava/lang/String;", "()Z", "getLastModified", "getUrl", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class VideoInfo {
        private final long contentLength;

        @Nullable
        private final String contentType;
        private final boolean isAccessible;
        private final long lastModified;

        @NotNull
        private final String url;

        public VideoInfo(@NotNull String url, long j, @Nullable String str, long j2, boolean z) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.contentLength = j;
            this.contentType = str;
            this.lastModified = j2;
            this.isAccessible = z;
        }

        public static /* synthetic */ VideoInfo copy$default(VideoInfo videoInfo, String str, long j, String str2, long j2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = videoInfo.url;
            }
            if ((i & 2) != 0) {
                j = videoInfo.contentLength;
            }
            long j3 = j;
            if ((i & 4) != 0) {
                str2 = videoInfo.contentType;
            }
            String str3 = str2;
            if ((i & 8) != 0) {
                j2 = videoInfo.lastModified;
            }
            long j4 = j2;
            if ((i & 16) != 0) {
                z = videoInfo.isAccessible;
            }
            return videoInfo.copy(str, j3, str3, j4, z);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* renamed from: component2, reason: from getter */
        public final long getContentLength() {
            return this.contentLength;
        }

        @Nullable
        /* renamed from: component3, reason: from getter */
        public final String getContentType() {
            return this.contentType;
        }

        /* renamed from: component4, reason: from getter */
        public final long getLastModified() {
            return this.lastModified;
        }

        /* renamed from: component5, reason: from getter */
        public final boolean getIsAccessible() {
            return this.isAccessible;
        }

        @NotNull
        public final VideoInfo copy(@NotNull String url, long contentLength, @Nullable String contentType, long lastModified, boolean isAccessible) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new VideoInfo(url, contentLength, contentType, lastModified, isAccessible);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VideoInfo)) {
                return false;
            }
            VideoInfo videoInfo = (VideoInfo) other;
            return Intrinsics.areEqual(this.url, videoInfo.url) && this.contentLength == videoInfo.contentLength && Intrinsics.areEqual(this.contentType, videoInfo.contentType) && this.lastModified == videoInfo.lastModified && this.isAccessible == videoInfo.isAccessible;
        }

        public final long getContentLength() {
            return this.contentLength;
        }

        @Nullable
        public final String getContentType() {
            return this.contentType;
        }

        public final long getLastModified() {
            return this.lastModified;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            int hashCode = ((this.url.hashCode() * 31) + Long.hashCode(this.contentLength)) * 31;
            String str = this.contentType;
            return ((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.lastModified)) * 31) + Boolean.hashCode(this.isAccessible);
        }

        public final boolean isAccessible() {
            return this.isAccessible;
        }

        @NotNull
        public String toString() {
            return "VideoInfo(url=" + this.url + ", contentLength=" + this.contentLength + ", contentType=" + this.contentType + ", lastModified=" + this.lastModified + ", isAccessible=" + this.isAccessible + ")";
        }
    }

    private VideoPlayHelper() {
    }

    public final boolean checkVideoUrlAccessibility(@NotNull String videoUrl) {
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        try {
            URLConnection openConnection = new URL(videoUrl).openConnection();
            Intrinsics.checkNotNull(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
            httpURLConnection.setRequestMethod("HEAD");
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(10000);
            int responseCode = httpURLConnection.getResponseCode();
            StringBuilder sb = new StringBuilder();
            sb.append("视频URL检查结果: ");
            sb.append(videoUrl);
            sb.append(", 响应码: ");
            sb.append(responseCode);
            return responseCode == 200;
        } catch (Exception e) {
            Log.e(TAG, "检查视频URL失败: " + videoUrl, e);
            return false;
        }
    }

    public final void clearVideoCache(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            VideoCache.clear();
        } catch (Exception e) {
            Log.e(TAG, "清理视频缓存失败", e);
        }
    }

    @NotNull
    public final PlaybackDiagnosis diagnosePlaybackIssue(@NotNull String videoUrl) {
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        PlaybackDiagnosis playbackDiagnosis = new PlaybackDiagnosis(videoUrl);
        Uri parse = Uri.parse(videoUrl);
        Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
        if (!isValidVideoUri(parse)) {
            playbackDiagnosis.addIssue("URL格式无效");
            return playbackDiagnosis;
        }
        if (!checkVideoUrlAccessibility(videoUrl)) {
            playbackDiagnosis.addIssue("视频URL无法访问");
        }
        VideoInfo videoInfo = getVideoInfo(videoUrl);
        if (videoInfo != null) {
            playbackDiagnosis.setVideoInfo(videoInfo);
            if (videoInfo.getContentLength() <= 0) {
                playbackDiagnosis.addIssue("视频文件大小异常");
            }
            String contentType = videoInfo.getContentType();
            if (contentType == null || !StringsKt.contains$default((CharSequence) contentType, (CharSequence) "video", false, 2, (Object) null)) {
                playbackDiagnosis.addIssue("内容类型可能不是视频");
            }
        } else {
            playbackDiagnosis.addIssue("无法获取视频信息");
        }
        return playbackDiagnosis;
    }

    @Nullable
    public final VideoInfo getVideoInfo(@NotNull String videoUrl) {
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        try {
            URLConnection openConnection = new URL(videoUrl).openConnection();
            Intrinsics.checkNotNull(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
            httpURLConnection.setRequestMethod("HEAD");
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(10000);
            return new VideoInfo(videoUrl, httpURLConnection.getContentLength(), httpURLConnection.getContentType(), httpURLConnection.getLastModified(), httpURLConnection.getResponseCode() == 200);
        } catch (Exception e) {
            Log.e(TAG, "获取视频信息失败: " + videoUrl, e);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        if (r2.length() <= 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:?, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isValidVideoUri(@org.jetbrains.annotations.NotNull android.net.Uri r6) {
        /*
            r5 = this;
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r0 = 0
            java.lang.String r1 = r6.getScheme()     // Catch: java.lang.Exception -> L22
            java.lang.String r2 = r6.getPath()     // Catch: java.lang.Exception -> L22
            if (r1 == 0) goto L44
            java.lang.String r3 = "http"
            r4 = 1
            boolean r3 = kotlin.text.StringsKt.equals(r1, r3, r4)     // Catch: java.lang.Exception -> L22
            if (r3 != 0) goto L24
            java.lang.String r3 = "https"
            boolean r1 = kotlin.text.StringsKt.equals(r1, r3, r4)     // Catch: java.lang.Exception -> L22
            if (r1 == 0) goto L44
            goto L24
        L22:
            r1 = move-exception
            goto L2e
        L24:
            if (r2 == 0) goto L44
            int r6 = r2.length()     // Catch: java.lang.Exception -> L22
            if (r6 <= 0) goto L44
            r0 = r4
            goto L44
        L2e:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "验证URI格式失败: "
            r2.append(r3)
            r2.append(r6)
            java.lang.String r6 = r2.toString()
            java.lang.String r2 = "VideoPlayHelper"
            android.util.Log.e(r2, r6, r1)
        L44:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.VideoPlayHelper.isValidVideoUri(android.net.Uri):boolean");
    }
}
