package com.zjwh.android_wh_physicalfitness.utils;

import com.amap.api.navi.AmapRouteActivity;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.umeng.analytics.pro.bm;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.entity.database.AnalysisStateDB;
import com.zjwh.android_wh_physicalfitness.entity.database.FivePoint;
import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import com.zjwh.android_wh_physicalfitness.entity.database.RunPoint;
import com.zjwh.android_wh_physicalfitness.entity.database.SpeedPerTenSec;
import com.zjwh.android_wh_physicalfitness.entity.database.SportRecord;
import com.zjwh.android_wh_physicalfitness.entity.database.SportRecordV2;
import com.zjwh.android_wh_physicalfitness.entity.database.StepsPerTenSec;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import org.xutils.DbManager;
import org.xutils.db.Selector;
import org.xutils.db.sqlite.WhereBuilder;
import org.xutils.ex.DbException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class DbUtils {
    public static void dbUpgrade(DbManager db, int oldVersion, int newVersion) {
        updateFor78(db, oldVersion);
        updateFor77(db, oldVersion);
        updateFor76(db, oldVersion);
        updateFor75(db, oldVersion);
        updateFor74(db, oldVersion);
        updateFor73(db, oldVersion);
        updateFor72(db, oldVersion);
        updateFor71(db, oldVersion);
        updateFor70(db, oldVersion);
        updateFor69(db, oldVersion);
        updateFor68(db, oldVersion);
        updateFor64(db, oldVersion);
        updateFor62(db, oldVersion);
        updateFor60(db, oldVersion);
        updateFor56(db, oldVersion);
        updateFor48(db, oldVersion);
        updateFor46(db, oldVersion);
        updateFor44(db, oldVersion);
        updateForSportRecord(db, oldVersion);
        fixStepAndSpeed(db, oldVersion);
    }

    private static void fixStepAndSpeed(DbManager db, int oldVersion) {
        if (oldVersion <= 50) {
            try {
                db.addColumn(StepsPerTenSec.class, CommonConstant.ReqAccessTokenParam.STATE_LABEL);
                db.addColumn(StepsPerTenSec.class, "queueNum");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (oldVersion <= 50) {
            try {
                db.addColumn(SpeedPerTenSec.class, CommonConstant.ReqAccessTokenParam.STATE_LABEL);
                db.addColumn(SpeedPerTenSec.class, "queueNum");
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static SportRecord getAbnormalSportRecord(int sportType, int roomId, int uId) {
        try {
            Selector and = Utils.getDb().selector(SportRecord.class).where("stopTime", "<=", 1000).and("uid", ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(uId));
            if (sportType > 0) {
                and.and(WebViewActivity.SPORT_TYPE, ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(sportType));
            }
            if (roomId > 0) {
                and.and(MyKey.ROOM_ID, ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(roomId));
            }
            return (SportRecord) and.orderBy("id", true).findFirst();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static SportRecordV2 getAbnormalSportRecordV2(int sportType, int roomId, int uId) {
        try {
            Selector and = Utils.getDb().selector(SportRecordV2.class).where("stopTime", "<=", 1000).and("uid", ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(uId));
            if (sportType > 0) {
                and.and(WebViewActivity.SPORT_TYPE, ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(sportType));
            }
            if (roomId > 0) {
                and.and(MyKey.ROOM_ID, ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(roomId));
            }
            return (SportRecordV2) and.orderBy("id", true).findFirst();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void removeSportRecord(final long timestamp) {
        new SafeAsyncTask() { // from class: com.zjwh.android_wh_physicalfitness.utils.DbUtils.1
            @Override // java.util.concurrent.Callable
            public Object call() throws Exception {
                long currentTimeMillis = System.currentTimeMillis();
                DbManager db = Utils.getDb();
                int delete = db.delete(SportRecord.class, WhereBuilder.b("timestamp", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(timestamp)));
                int delete2 = db.delete(MyLocation.class, WhereBuilder.b("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(timestamp)));
                int delete3 = db.delete(FivePoint.class, WhereBuilder.b("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(timestamp)));
                int delete4 = db.delete(StepsPerTenSec.class, WhereBuilder.b("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(timestamp)));
                int delete5 = db.delete(SpeedPerTenSec.class, WhereBuilder.b("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(timestamp)));
                int delete6 = db.delete(AnalysisStateDB.class, WhereBuilder.b("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(timestamp)));
                Log.i("TAG", "removeSportRecord time: " + (System.currentTimeMillis() - currentTimeMillis));
                Log.i("TAG", "removeSportRecord sport: " + delete + " location: " + delete2 + " point: " + delete3 + " step: " + delete4 + " speed: " + delete5 + " analysis:" + delete6);
                return null;
            }
        }.execute();
    }

    public static void removeSportRecordV2(final long timestamp) {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            DbManager db = Utils.getDb();
            int delete = db.delete(SportRecordV2.class, WhereBuilder.b("timestamp", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(timestamp)));
            int delete2 = db.delete(StepsPerTenSec.class, WhereBuilder.b("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(timestamp)));
            Log.i("TAG", "removeSportRecord time: " + (System.currentTimeMillis() - currentTimeMillis));
            Log.i("TAG", "removeSportRecord sport: " + delete + " step: " + delete2);
        } catch (DbException e) {
            e.printStackTrace();
        }
    }

    private static void updateFor44(DbManager db, int oldVersion) {
        if (oldVersion <= 42) {
            try {
                db.addColumn(MyLocation.class, "bdA");
                db.addColumn(MyLocation.class, "bdD");
                db.addColumn(MyLocation.class, "bdG");
                db.addColumn(MyLocation.class, "bdS");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private static void updateFor46(DbManager db, int oldVersion) {
        if (oldVersion <= 44) {
            try {
                db.addColumn(MyLocation.class, CommonConstant.ReqAccessTokenParam.STATE_LABEL);
                db.addColumn(MyLocation.class, "stepDistance");
                db.addColumn(MyLocation.class, "gLng");
                db.addColumn(MyLocation.class, "gLat");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (oldVersion <= 44) {
            try {
                db.addColumn(SportRecord.class, bm.bw);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private static void updateFor48(DbManager db, int oldVersion) {
        if (oldVersion <= 48) {
            try {
                db.addColumn(SportRecord.class, "selMinRunTime");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (oldVersion <= 48) {
            try {
                db.addColumn(FivePoint.class, CommonConstant.ReqAccessTokenParam.STATE_LABEL);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        if (oldVersion <= 48) {
            try {
                db.addColumn(StepsPerTenSec.class, CommonConstant.ReqAccessTokenParam.STATE_LABEL);
                db.addColumn(StepsPerTenSec.class, "queueNum");
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        if (oldVersion <= 48) {
            try {
                db.addColumn(SpeedPerTenSec.class, CommonConstant.ReqAccessTokenParam.STATE_LABEL);
                db.addColumn(SpeedPerTenSec.class, "queueNum");
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
        if (oldVersion <= 48) {
            try {
                db.addColumn(MyLocation.class, "validTime");
                db.addColumn(MyLocation.class, "validDis");
                db.addColumn(MyLocation.class, "queueNum");
            } catch (Exception e5) {
                e5.printStackTrace();
            }
        }
    }

    private static void updateFor56(DbManager db, int oldVersion) {
        if (oldVersion <= 56) {
            try {
                db.addColumn(SportRecord.class, "speedTop");
                db.addColumn(SportRecord.class, "speedBottom");
                db.addColumn(SportRecord.class, "stepTop");
                db.addColumn(SportRecord.class, "stepBottom");
            } catch (DbException e) {
                e.printStackTrace();
            }
            try {
                db.addColumn(MyLocation.class, "im");
                db.addColumn(MyLocation.class, "ra");
            } catch (DbException e2) {
                e2.printStackTrace();
            }
        }
    }

    private static void updateFor60(DbManager db, int oldVersion) {
        if (oldVersion <= 60) {
            try {
                db.addColumn(UserInfo.class, "talent");
                db.addColumn(UserInfo.class, "canUploadVideo");
            } catch (DbException e) {
                e.printStackTrace();
            }
        }
    }

    private static void updateFor62(DbManager db, int oldVersion) {
        if (oldVersion <= 62) {
            try {
                db.addColumn(MyLocation.class, "locationId");
                db.addColumn(MyLocation.class, "coorType");
                db.addColumn(MyLocation.class, "mp");
                db.addColumn(MyLocation.class, "dtr");
            } catch (DbException e) {
                e.printStackTrace();
            }
        }
    }

    private static void updateFor64(DbManager db, int oldVersion) {
        if (oldVersion <= 64) {
            try {
                db.addColumn(UserInfo.class, "bindingWechat");
                db.addColumn(UserInfo.class, "bingingQQ");
                db.addColumn(UserInfo.class, "activateEmail");
                db.addColumn(UserInfo.class, "email");
            } catch (DbException e) {
                e.printStackTrace();
            }
        }
    }

    private static void updateFor68(DbManager db, int oldVersion) {
        if (oldVersion <= 68) {
            try {
                db.addColumn(AnalysisStateDB.class, "intervalStepModel");
                db.addColumn(AnalysisStateDB.class, "speedStandard");
            } catch (DbException e) {
                e.printStackTrace();
            }
        }
    }

    private static void updateFor69(DbManager db, int oldVersion) {
        if (oldVersion <= 69) {
            try {
                db.addColumn(SportRecord.class, "runAreaId");
                db.addColumn(SportRecord.class, "geoFencesJson");
            } catch (DbException e) {
                e.printStackTrace();
            }
        }
    }

    private static void updateFor70(DbManager db, int oldVersion) {
        if (oldVersion <= 71) {
            try {
                db.addColumn(FivePoint.class, "glon");
                db.addColumn(FivePoint.class, "glat");
            } catch (DbException e) {
                e.printStackTrace();
            }
        }
        if (oldVersion <= 71) {
            try {
                db.addColumn(RunPoint.class, "gLng");
                db.addColumn(RunPoint.class, "gLat");
            } catch (DbException e2) {
                e2.printStackTrace();
            }
        }
    }

    private static void updateFor71(DbManager db, int oldVersion) {
        if (oldVersion <= 72) {
            try {
                db.addColumn(UserInfo.class, "accountBinding");
            } catch (DbException e) {
                e.printStackTrace();
            }
        }
    }

    private static void updateFor72(DbManager db, int oldVersion) {
        if (oldVersion <= 73) {
            try {
                db.addColumn(SportRecord.class, "unauthorized");
            } catch (DbException e) {
                e.printStackTrace();
            }
        }
    }

    private static void updateFor73(DbManager db, int oldVersion) {
        if (oldVersion <= 74) {
            try {
                db.addColumn(SportRecord.class, AmapRouteActivity.THEME_ID);
            } catch (DbException e) {
                e.printStackTrace();
            }
        }
    }

    private static void updateFor74(DbManager db, int oldVersion) {
        if (oldVersion <= 75) {
            try {
                db.addColumn(AnalysisStateDB.class, "originAvgStep");
            } catch (DbException e) {
                e.printStackTrace();
            }
        }
    }

    private static void updateFor75(DbManager db, int oldVersion) {
        if (oldVersion <= 76) {
            try {
                db.addColumn(SportRecord.class, "runFaceCheckConfigDTO");
                db.addColumn(SportRecord.class, "faceCheck");
            } catch (DbException e) {
                e.printStackTrace();
            }
        }
    }

    private static void updateFor76(DbManager db, int oldVersion) {
        if (oldVersion <= 77) {
            try {
                db.addColumn(SportRecord.class, "freedomElectronicFence");
            } catch (DbException e) {
                e.printStackTrace();
            }
        }
    }

    private static void updateFor77(DbManager db, int oldVersion) {
        if (oldVersion <= 78) {
            try {
                db.addColumn(SportRecord.class, "goalId");
                db.addColumn(SportRecord.class, a.G0);
            } catch (DbException e) {
                e.printStackTrace();
            }
        }
    }

    private static void updateFor78(DbManager db, int oldVersion) {
        if (oldVersion <= 79) {
            try {
                db.addColumn(SportRecord.class, "startAlt");
            } catch (DbException e) {
                e.printStackTrace();
            }
        }
    }

    private static void updateForSportRecord(DbManager db, int oldVersion) {
        if (oldVersion <= 67) {
            try {
                db.addColumn(SportRecord.class, "unqualifiedRate");
                db.addColumn(SportRecord.class, "timeInterval");
            } catch (DbException e) {
                e.printStackTrace();
            }
        }
    }

    public static SportRecord getAbnormalSportRecord() {
        return getAbnormalSportRecord(-1, -1, UserManager.getInstance().getUId());
    }

    public static SportRecordV2 getAbnormalSportRecordV2() {
        return getAbnormalSportRecordV2(-1, -1, UserManager.getInstance().getUId());
    }
}
