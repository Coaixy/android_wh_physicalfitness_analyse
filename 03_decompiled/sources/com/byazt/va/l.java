package com.byazt.va;

import com.baidu.oauth.sdkbqt.result.OauthResult;
import com.byazt.mr.sl;
import com.byazt.mr.z;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INCR_ERROR_DETAIL, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements z {
    public static int st;
    public String eb;
    public long ix = 0;
    public boolean k;
    public long l;

    public l() {
        st++;
        this.eb = "image_request_" + st;
    }

    private String st(String str, sl slVar) {
        com.byazt.gg.st v;
        if (str == null) {
            return str;
        }
        switch (str) {
            case "success":
                return OauthResult.RESULT_MSG_SUCCESS;
            case "raw_cache":
                return "查询RAW内存缓存";
            case "image_type":
                return "判断图片类型：";
            case "disk_cache":
                return "查询文件缓存";
            case "decode":
                return "解码";
            case "failed":
                if (!(slVar instanceof com.byazt.gg.l) || (v = ((com.byazt.gg.l) slVar).v()) == null) {
                    return "失败";
                }
                Throwable l = v.l();
                StringBuilder sb = new StringBuilder("失败：code:");
                sb.append(v.st());
                sb.append(", msg:");
                sb.append(v.ix());
                sb.append(", exception:");
                sb.append(l != null ? l.getMessage() : "null \r\n");
                return sb.toString();
            case "check_duplicate":
                return "检查重复请求";
            case "memory_cache":
                return "查询Bitmap内存缓存";
            case "net_request":
                return "请求网络";
            case "generate_key":
                return "生成KEY:" + slVar.getMemoryCacheKey();
            case "cache_policy":
                return "查询缓存策略";
            default:
                return str;
        }
    }

    @Override // com.byazt.mr.z
    public void onStepEnd(String str, sl slVar) {
        this.l += System.currentTimeMillis() - this.ix;
        st(str, slVar);
    }

    @Override // com.byazt.mr.z
    public void onStepStart(String str, sl slVar) {
        if (!this.k) {
            slVar.getUrl();
            slVar.getWidth();
            slVar.getHeight();
            this.k = true;
        }
        this.ix = System.currentTimeMillis();
        st(str, slVar);
    }
}
