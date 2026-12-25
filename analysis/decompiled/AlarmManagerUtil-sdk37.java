package com.sec.android.app.clockpackage.alarm.repo;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.Parcel;
import android.provider.Settings;
import com.samsung.android.weather.api.entity.type.IndexType;
import com.sec.android.app.clockpackage.alarm.model.Alarm;
import com.sec.android.app.clockpackage.alarm.model.AlarmItem;
import com.sec.android.app.clockpackage.alarm.model.AlarmProvider;
import com.sec.android.app.clockpackage.alarm.model.ChinaHolidayManager;
import com.sec.android.app.clockpackage.alarm.model.PreDismissAlarmUtils;
import com.sec.android.app.clockpackage.alarm.model.g;
import com.sec.android.app.clockpackage.alarm.receiver.AlarmSecurityReceiver;
import com.sec.android.app.clockpackage.alarm.ui.activity.AlarmAlertActivityBase;
import com.sec.android.app.clockpackage.alarm.ui.activity.AlarmHandleActivity;
import com.sec.android.app.clockpackage.alarm.utils.AlarmAlertUtils;
import com.sec.android.app.clockpackage.alarm.utils.AlarmItemUtil;
import com.sec.android.app.clockpackage.alarm.utils.SpotifyUtil;
import com.sec.android.app.clockpackage.common.util.ClockUtilsBase;
import com.sec.android.app.clockpackage.common.util.Const;
import com.sec.android.app.clockpackage.common.util.DropBoxUtils;
import com.sec.android.app.clockpackage.common.util.Feature;
import com.sec.android.app.clockpackage.common.util.Log;
import com.sec.android.app.clockpackage.common.util.Logger;
import java.util.Calendar;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ1\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J!\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0017\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001a\u0010\bJ\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001b\u0010\bJ\u001f\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001f\u0010\bJ\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010\bJ\u0017\u0010!\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b!\u0010\bJ\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\"\u0010\bJ'\u0010%\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b'\u0010\bJ\u001f\u0010)\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\nH\u0007¢\u0006\u0004\b)\u0010\u001eJ\u0019\u0010*\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b,\u0010-J!\u0010/\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010.\u001a\u00020#H\u0007¢\u0006\u0004\b/\u00100J\u001f\u00101\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b1\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082T¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00106\u001a\u0002038\u0002X\u0082T¢\u0006\u0006\n\u0004\b6\u00105R\u0018\u00108\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00109R\u0018\u0010;\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00109R\u0018\u0010<\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00109R\u0018\u0010=\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00109R\u0018\u0010>\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u00109R\u0018\u0010?\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00109R\u0018\u0010@\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u00109R\u0016\u0010A\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006C"}, d2 = {"Lcom/sec/android/app/clockpackage/alarm/repo/AlarmManagerUtil;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lel/s;", "enableNextAlert", "(Landroid/content/Context;)V", "enableSleepSchedulesAndNotifyRoutine", "", "alertTime", "Lcom/sec/android/app/clockpackage/alarm/model/AlarmItem;", "item", "", "bed", "enableSleepScheduleHelper", "(Landroid/content/Context;JLcom/sec/android/app/clockpackage/alarm/model/AlarmItem;Z)V", "Landroid/os/Parcel;", "out", "enableNextUpcomingAlert", "(Landroid/content/Context;JLandroid/os/Parcel;)V", "enableSpotifyUpcomingAlert", "needToAdd", "enableNextUpcomingAlertAfterXmins", "(Landroid/content/Context;Z)V", "enableNextPreDismissedAlert", "cancelAllPendingIntentWithoutComponent", "time", "sendAutoPowerUpData", "(Landroid/content/Context;J)V", "cancelSleepSchedules", "cancelUpcomingPendingIntent", "cancelPendingIntent", "cancelPreDismissedAlarmsPendingIntent", "", "alarmId", "enableNextBixbyBriefingAlert", "(Landroid/content/Context;ILandroid/os/Parcel;)V", "cancelClearBedtimeNotiPendingIntent", "bedtimeAlertTime", "setClearBedtimeNotiPendingIntentAfter1hr", "getNotiBeforeDuration", "(Landroid/content/Context;)J", "updateAndEnableNextAlarm", "(Landroid/content/Context;Lcom/sec/android/app/clockpackage/alarm/model/AlarmItem;)Lcom/sec/android/app/clockpackage/alarm/model/AlarmItem;", "id", "checkScheduleStatus", "(Landroid/content/Context;I)Z", "updateAlarmOnTime", "(Lcom/sec/android/app/clockpackage/alarm/model/AlarmItem;Landroid/content/Context;)Lcom/sec/android/app/clockpackage/alarm/model/AlarmItem;", "", "TAG", "Ljava/lang/String;", "DROPBOX_TAG", "Landroid/app/PendingIntent;", "sPendingIntent", "Landroid/app/PendingIntent;", "sPendingIntent2", "sPendingIntent3", "sPendingIntent4", "sPendingIntentForSpotify", "sClearBedNotiPendingIntent", "sPendingIntentForBixbyBriefing", "sPendingIntentForPreDismissedAlarm", "sNextAlarmAlertTime", "J", "alarm_GLOBALRelease"}, k = 1, mv = {2, 2, 0}, xi = IndexType.PRECIPITATION_AMOUNT_NIGHT)
public final class AlarmManagerUtil {
    private static final String DROPBOX_TAG = "AlarmManager";
    private static final String TAG = "AlarmManagerUtil";
    private static PendingIntent sClearBedNotiPendingIntent;
    public static long sNextAlarmAlertTime;
    private static PendingIntent sPendingIntent;
    private static PendingIntent sPendingIntent2;
    private static PendingIntent sPendingIntent3;
    private static PendingIntent sPendingIntent4;
    private static PendingIntent sPendingIntentForBixbyBriefing;
    private static PendingIntent sPendingIntentForPreDismissedAlarm;
    private static PendingIntent sPendingIntentForSpotify;
    public static final AlarmManagerUtil INSTANCE = new AlarmManagerUtil();
    public static final int $stable = 8;

    private AlarmManagerUtil() {
    }

    public static final void cancelAllPendingIntentWithoutComponent(Context context) {
        AlarmManager alarmManager = (AlarmManager) g.g(context, "context", "alarm", "null cannot be cast to non-null type android.app.AlarmManager");
        Intent intentC = a0.a.c(Alarm.UPCOMING_ALERT, "com.sec.android.app.clockpackage");
        ClockUtilsBase.Companion companion = ClockUtilsBase.INSTANCE;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intentC, companion.getUpdateCurrentMutablePendingIntentFlag());
        l.b(broadcast);
        alarmManager.cancel(broadcast);
        alarmManager.cancel(PendingIntent.getBroadcast(context, 0, a0.a.c(Alarm.EXPLICIT_ALARM_ALERT, "com.sec.android.app.clockpackage"), companion.getUpdateCurrentMutablePendingIntentFlag()));
        alarmManager.cancel(PendingIntent.getBroadcast(context, 0, a0.a.c(Alarm.UPCOMING_BIXBY_BRIEFING_ALERT, "com.sec.android.app.clockpackage"), companion.getUpdateCurrentMutablePendingIntentFlag()));
    }

    public static final void cancelClearBedtimeNotiPendingIntent(Context context) {
        AlarmManager alarmManager = (AlarmManager) g.g(context, "context", "alarm", "null cannot be cast to non-null type android.app.AlarmManager");
        PendingIntent pendingIntent = sClearBedNotiPendingIntent;
        if (pendingIntent != null) {
            l.b(pendingIntent);
            alarmManager.cancel(pendingIntent);
        } else {
            Intent intentC = a0.a.c(Alarm.ACTION_BEDTIME_NOTIFICATION_CLEAR_AFTER_1HR, "com.sec.android.app.clockpackage");
            intentC.setComponent(new ComponentName(context, (Class<?>) AlarmSecurityReceiver.class));
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intentC, ClockUtilsBase.INSTANCE.getUpdateCurrentMutablePendingIntentFlag());
            sClearBedNotiPendingIntent = broadcast;
            if (broadcast != null) {
                l.b(broadcast);
                alarmManager.cancel(broadcast);
            } else {
                Log.e(TAG, "cancelPendingIntent pendingIntent is null");
            }
        }
        sClearBedNotiPendingIntent = null;
    }

    public static final void cancelPendingIntent(Context context) {
        l.e(context, "context");
        DropBoxUtils.addText(context, DROPBOX_TAG, "cancelPendingIntent()");
        Object systemService = context.getSystemService("alarm");
        l.c(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        AlarmManager alarmManager = (AlarmManager) systemService;
        PendingIntent pendingIntent = sPendingIntent;
        if (pendingIntent != null) {
            l.b(pendingIntent);
            alarmManager.cancel(pendingIntent);
            DropBoxUtils.addText(context, DROPBOX_TAG, "cancelPendingIntent sPendingIntent " + sPendingIntent);
            Log.secD(TAG, "cancelPendingIntent sPendingIntent " + sPendingIntent);
        } else {
            Intent intentC = a0.a.c(Alarm.EXPLICIT_ALARM_ALERT, "com.sec.android.app.clockpackage");
            intentC.setComponent(new ComponentName(context, (Class<?>) AlarmSecurityReceiver.class));
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intentC, ClockUtilsBase.INSTANCE.getUpdateCurrentMutablePendingIntentFlag());
            sPendingIntent = broadcast;
            if (broadcast != null) {
                l.b(broadcast);
                alarmManager.cancel(broadcast);
            } else {
                DropBoxUtils.addText(context, DROPBOX_TAG, "cancelPendingIntent sPendingIntent is null");
                Log.secE(TAG, "cancelPendingIntent sPendingIntent is null");
            }
        }
        sPendingIntent = null;
        INSTANCE.cancelUpcomingPendingIntent(context);
        PendingIntent pendingIntent2 = sPendingIntentForBixbyBriefing;
        if (pendingIntent2 != null) {
            l.b(pendingIntent2);
            alarmManager.cancel(pendingIntent2);
        } else {
            Log.secD(TAG, "cancelPendingIntent sPendingIntentForBixbyBriefing is null");
            Intent intent = new Intent(Alarm.UPCOMING_BIXBY_BRIEFING_ALERT);
            intent.setPackage("com.sec.android.app.clockpackage");
            intent.setComponent(new ComponentName(context, (Class<?>) AlarmSecurityReceiver.class));
            PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent, ClockUtilsBase.INSTANCE.getUpdateCurrentMutablePendingIntentFlag());
            sPendingIntentForBixbyBriefing = broadcast2;
            l.b(broadcast2);
            alarmManager.cancel(broadcast2);
        }
        sPendingIntentForBixbyBriefing = null;
        PendingIntent pendingIntent3 = sPendingIntentForSpotify;
        if (pendingIntent3 != null) {
            l.b(pendingIntent3);
            alarmManager.cancel(pendingIntent3);
        } else {
            Log.secD(TAG, "cancelPendingIntent sPendingIntentForSpotify is null");
            Intent intent2 = new Intent(Alarm.UPCOMING_SPOTIFY_ALERT);
            intent2.setPackage("com.sec.android.app.clockpackage");
            intent2.setComponent(new ComponentName(context, (Class<?>) AlarmSecurityReceiver.class));
            PendingIntent broadcast3 = PendingIntent.getBroadcast(context, 0, intent2, ClockUtilsBase.INSTANCE.getUpdateCurrentMutablePendingIntentFlag());
            sPendingIntentForSpotify = broadcast3;
            if (broadcast3 != null) {
                l.b(broadcast3);
                alarmManager.cancel(broadcast3);
            } else {
                Log.e(TAG, "cancelPendingIntent sPendingIntentForSpotify is null");
            }
        }
        sPendingIntentForSpotify = null;
    }

    public static final void cancelPreDismissedAlarmsPendingIntent(Context context) {
        AlarmManager alarmManager = (AlarmManager) g.g(context, "context", "alarm", "null cannot be cast to non-null type android.app.AlarmManager");
        PendingIntent pendingIntent = sPendingIntentForPreDismissedAlarm;
        if (pendingIntent != null) {
            l.b(pendingIntent);
            alarmManager.cancel(pendingIntent);
        } else {
            Log.secD(TAG, "cancelPreDismissedAlarmsPendingIntent sPendingIntentForPreDismissedAlarm is null");
            Intent intent = new Intent(Alarm.ACTION_REMOVE_PRE_DISMISSED_ALARMS);
            intent.setPackage("com.sec.android.app.clockpackage");
            intent.setComponent(new ComponentName(context, (Class<?>) AlarmSecurityReceiver.class));
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, ClockUtilsBase.INSTANCE.getUpdateCurrentMutablePendingIntentFlag());
            sPendingIntentForPreDismissedAlarm = broadcast;
            l.b(broadcast);
            alarmManager.cancel(broadcast);
        }
        sPendingIntentForPreDismissedAlarm = null;
    }

    public static final void cancelSleepSchedules(Context context) {
        AlarmManager alarmManager = (AlarmManager) g.g(context, "context", "alarm", "null cannot be cast to non-null type android.app.AlarmManager");
        PendingIntent pendingIntent = sPendingIntent3;
        if (pendingIntent != null) {
            l.b(pendingIntent);
            alarmManager.cancel(pendingIntent);
        } else {
            Intent intentC = a0.a.c(Alarm.SCHEDULE_BEDTIME_NOTIFY, "com.sec.android.app.clockpackage");
            intentC.setComponent(new ComponentName(context, (Class<?>) AlarmSecurityReceiver.class));
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intentC, ClockUtilsBase.INSTANCE.getUpdateCurrentMutablePendingIntentFlag());
            sPendingIntent3 = broadcast;
            if (broadcast != null) {
                l.b(broadcast);
                alarmManager.cancel(broadcast);
            } else {
                Log.e(TAG, "cancelPendingIntent sPendingIntent3 is null");
            }
        }
        sPendingIntent3 = null;
        PendingIntent pendingIntent2 = sPendingIntent4;
        if (pendingIntent2 != null) {
            l.b(pendingIntent2);
            alarmManager.cancel(pendingIntent2);
        } else {
            Intent intentC2 = a0.a.c(Alarm.SCHEDULE_WAKEUP_NOTIFY, "com.sec.android.app.clockpackage");
            intentC2.setComponent(new ComponentName(context, (Class<?>) AlarmSecurityReceiver.class));
            PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intentC2, ClockUtilsBase.INSTANCE.getUpdateCurrentMutablePendingIntentFlag());
            sPendingIntent4 = broadcast2;
            if (broadcast2 != null) {
                l.b(broadcast2);
                alarmManager.cancel(broadcast2);
            } else {
                Log.e(TAG, "cancelPendingIntent sPendingIntent4 is null");
            }
        }
        sPendingIntent4 = null;
    }

    private final void cancelUpcomingPendingIntent(Context context) {
        Object systemService = context.getSystemService("alarm");
        l.c(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        AlarmManager alarmManager = (AlarmManager) systemService;
        PendingIntent pendingIntent = sPendingIntent2;
        if (pendingIntent != null) {
            l.b(pendingIntent);
            alarmManager.cancel(pendingIntent);
        } else {
            Intent intentC = a0.a.c(Alarm.UPCOMING_ALERT, "com.sec.android.app.clockpackage");
            intentC.setComponent(new ComponentName(context, (Class<?>) AlarmSecurityReceiver.class));
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intentC, ClockUtilsBase.INSTANCE.getUpdateCurrentMutablePendingIntentFlag());
            sPendingIntent2 = broadcast;
            if (broadcast != null) {
                l.b(broadcast);
                alarmManager.cancel(broadcast);
            } else {
                Log.e(TAG, "cancelPendingIntent sPendingIntent2 is null");
            }
        }
        sPendingIntent2 = null;
    }

    public static final boolean checkScheduleStatus(Context context, int id2) {
        Log.i(TAG, "checkScheduleStatus id=" + id2);
        AlarmItem alarm = AlarmMainDbRepoHelper.getAlarm(context, id2);
        if (alarm == null) {
            Log.i(TAG, "checkScheduleStatus schedule == null");
            return false;
        }
        AlarmItem alarmItem = new AlarmItem();
        alarmItem.mAlarmTime = alarm.mAlarmTime;
        alarmItem.mRepeatType = alarm.mRepeatType;
        alarmItem.setAlarmActive(context, true);
        long bedtimeFromWakeupAlertTime = AlarmItemUtil.getBedtimeFromWakeupAlertTime(alarm.mAlarmTime, alarm.mBedtimeAlarmTime, alarmItem.mAlarmAlertTime);
        long jCurrentTimeMillis = System.currentTimeMillis() + ((long) AlarmAlertActivityBase.DELAY_HUN_AGAIN);
        Log.secD(TAG, bedtimeFromWakeupAlertTime + " " + alarmItem.mAlarmAlertTime + " " + jCurrentTimeMillis + " Bedtime AlertTime CurrentTime");
        DropBoxUtils.addText(context, DROPBOX_TAG, bedtimeFromWakeupAlertTime + " " + alarmItem.mAlarmAlertTime + " " + jCurrentTimeMillis + " Bedtime AlertTime CurrentTime");
        return jCurrentTimeMillis >= bedtimeFromWakeupAlertTime && jCurrentTimeMillis < alarmItem.mAlarmAlertTime;
    }

    public static final synchronized void enableNextAlert(Context context) {
        AlarmItem alarm;
        String stringShort;
        String stringShort2;
        String str;
        l.e(context, "context");
        try {
            cancelPendingIntent(context);
            alarm = AlarmMainDbRepoHelper.getAlarm(context, AlarmMainDbRepoHelper.getNextAlarmId(context));
        } catch (Exception e10) {
            Log.secE(TAG, "set e = " + e10);
            DropBoxUtils.addText(context, DROPBOX_TAG, "next alarm exception = " + e10);
            alarm = null;
        }
        if (alarm == null || (stringShort = alarm.toStringShort()) == null) {
            stringShort = "null";
        }
        Log.secD(TAG, "enableNextAlert next alarm : ".concat(stringShort));
        if (alarm == null || (stringShort2 = alarm.toStringShort()) == null) {
            stringShort2 = "null";
        }
        DropBoxUtils.addText(context, DROPBOX_TAG, "next alarm : ".concat(stringShort2));
        try {
            if (alarm != null) {
                Calendar.getInstance().setTimeInMillis(alarm.mAlarmAlertTime);
                Parcel parcelObtain = Parcel.obtain();
                l.d(parcelObtain, "obtain(...)");
                alarm.writeToParcel(parcelObtain);
                parcelObtain.setDataPosition(0);
                Intent intent = new Intent(Alarm.EXPLICIT_ALARM_ALERT);
                intent.setPackage("com.sec.android.app.clockpackage");
                intent.putExtra(Alarm.ALARM_DATA, parcelObtain.marshall());
                intent.addFlags(402653184);
                intent.setComponent(new ComponentName(context, (Class<?>) AlarmSecurityReceiver.class));
                ClockUtilsBase.Companion companion = ClockUtilsBase.INSTANCE;
                PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, companion.getCancelCurrentMutablePendingIntentFlag());
                sPendingIntent = broadcast;
                if (Feature.isQosAndAbove()) {
                    broadcast = PendingIntent.getActivity(context, 0, new Intent(Alarm.ACTION_ALARM_VIEWALARM).putExtra("alarmId", alarm.mId).setComponent(new ComponentName(context, (Class<?>) AlarmHandleActivity.class)), companion.getUpdateCurrentMutablePendingIntentFlag());
                }
                PendingIntent pendingIntent = sPendingIntent;
                if (pendingIntent != null) {
                    Object systemService = context.getSystemService("alarm");
                    l.c(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
                    ((AlarmManager) systemService).setAlarmClock(new AlarmManager.AlarmClockInfo(alarm.mAlarmAlertTime, broadcast), pendingIntent);
                }
                AlarmItem.Companion companion2 = AlarmItem.INSTANCE;
                String strDigitToAlphabetStr = companion2.digitToAlphabetStr(AlarmItemUtil.getTimeString(alarm.mAlarmAlertTime));
                String strDigitToAlphabetStr2 = companion2.digitToAlphabetStr(String.valueOf(alarm.mAlarmTime));
                int i10 = alarm.mActivate;
                if (alarm.mSnoozeActivate) {
                    str = "-" + alarm.getSnoozeDuration() + "-" + alarm.getSnoozeRepeatTimes() + "-" + alarm.mSnoozeDoneCount;
                } else {
                    str = "";
                }
                Logger.f(TAG, "set " + strDigitToAlphabetStr + " " + strDigitToAlphabetStr2 + " " + i10 + str);
                if (alarm.isFirstAlarm()) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j10 = alarm.mAlarmAlertTime;
                    if (jCurrentTimeMillis < j10) {
                        AlarmManagerUtil alarmManagerUtil = INSTANCE;
                        alarmManagerUtil.enableNextUpcomingAlert(context, j10, parcelObtain);
                        if (alarm.isMasterSoundOn() && (alarm.isNewBixbyOn() || alarm.isNewCelebOn())) {
                            enableNextBixbyBriefingAlert(context, alarm.mId, parcelObtain);
                        }
                        if (alarm.isSpotifyOn()) {
                            alarmManagerUtil.enableSpotifyUpcomingAlert(context, alarm.mAlarmAlertTime, parcelObtain);
                        }
                    }
                } else {
                    enableNextUpcomingAlertAfterXmins$default(context, false, 2, null);
                }
                sNextAlarmAlertTime = alarm.mAlarmAlertTime;
                parcelObtain.recycle();
            } else {
                Logger.f(TAG, "set null");
                sNextAlarmAlertTime = 0L;
            }
            INSTANCE.enableSleepSchedulesAndNotifyRoutine(context);
            AlarmProviderHelper.sendNextAlarmTime(context);
            enableNextPreDismissedAlert(context);
        } catch (Exception e11) {
            Log.secE(TAG, "set e2 = " + e11);
        }
        if (Feature.isSupportAlarmOptionMenuForWorkingDay() && ChinaHolidayManager.isDateToUpdate(context)) {
            ChinaHolidayManager.updateChinaHoliday$default(context, false, 2, null);
        }
    }

    public static final synchronized void enableNextBixbyBriefingAlert(Context context, int alarmId, Parcel out) {
        l.e(context, "context");
        l.e(out, "out");
        AlarmItem alarm = AlarmMainDbRepoHelper.getAlarm(context, alarmId);
        if (alarm == null) {
            Log.d(TAG, "enableNextBixbyBriefingAlert return");
            return;
        }
        if (!Feature.isSupportBixbyBriefingMenu(context)) {
            Log.d(TAG, "enableNextBixbyBriefingAlert !isSupportBixbyBriefingMenu return");
            return;
        }
        Intent intent = new Intent(Alarm.UPCOMING_BIXBY_BRIEFING_ALERT);
        intent.putExtra(Alarm.ALARM_DATA, out.marshall());
        intent.addFlags(402653184);
        intent.setPackage("com.sec.android.app.clockpackage");
        intent.setComponent(new ComponentName(context, (Class<?>) AlarmSecurityReceiver.class));
        sPendingIntentForBixbyBriefing = PendingIntent.getBroadcast(context, 0, intent, ClockUtilsBase.INSTANCE.getCancelCurrentMutablePendingIntentFlag());
        long j10 = alarm.mAlarmAlertTime - Alarm.MINUTE_1;
        if (System.currentTimeMillis() < j10) {
            long jRandom = ((long) (Math.random() * ((double) 500))) * ((long) 100);
            j10 += jRandom;
            Log.d(TAG, "alertTime =  " + j10 + ", randomNumber =  " + jRandom + " ms");
        }
        PendingIntent pendingIntent = sPendingIntentForBixbyBriefing;
        if (pendingIntent != null) {
            Object systemService = context.getSystemService("alarm");
            l.c(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
            ((AlarmManager) systemService).setAlarmClock(new AlarmManager.AlarmClockInfo(j10, sPendingIntentForBixbyBriefing), pendingIntent);
        }
        Log.d(TAG, "enableNextBixbyBriefingAlert alertTime : " + AlarmItem.INSTANCE.digitToAlphabetStr(AlarmItemUtil.getTimeString(j10)));
    }

    public static final synchronized void enableNextPreDismissedAlert(Context context) {
        try {
            l.e(context, "context");
            cancelPreDismissedAlarmsPendingIntent(context);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long closetAlertTimeInPreDismissedAlarms = PreDismissAlarmUtils.getClosetAlertTimeInPreDismissedAlarms(context, jCurrentTimeMillis);
            if (closetAlertTimeInPreDismissedAlarms >= jCurrentTimeMillis && closetAlertTimeInPreDismissedAlarms != -1) {
                long j10 = ((long) AlarmAlertActivityBase.DELAY_HUN_AGAIN) + closetAlertTimeInPreDismissedAlarms;
                Intent intent = new Intent(Alarm.ACTION_REMOVE_PRE_DISMISSED_ALARMS);
                intent.setPackage("com.sec.android.app.clockpackage");
                intent.addFlags(402653184);
                intent.setComponent(new ComponentName(context, (Class<?>) AlarmSecurityReceiver.class));
                PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, ClockUtilsBase.INSTANCE.getCancelCurrentMutablePendingIntentFlag());
                sPendingIntentForPreDismissedAlarm = broadcast;
                if (broadcast != null) {
                    Object systemService = context.getSystemService("alarm");
                    l.c(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
                    ((AlarmManager) systemService).setAlarmClock(new AlarmManager.AlarmClockInfo(j10, sPendingIntentForPreDismissedAlarm), broadcast);
                }
                AlarmItem.Companion companion = AlarmItem.INSTANCE;
                Log.secD(TAG, "enableNextPreDismissedAlert next alarm : " + companion.digitToAlphabetStr(AlarmItemUtil.getTimeString(j10)) + " (offset from " + companion.digitToAlphabetStr(AlarmItemUtil.getTimeString(closetAlertTimeInPreDismissedAlarms)) + ")");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private final synchronized void enableNextUpcomingAlert(Context context, long alertTime, Parcel out) {
        try {
            if (UpcomingAlarmPreferenceManager.getUpcomingAlarmNotiDurationIndex(context) == 3) {
                return;
            }
            Intent intent = new Intent(Alarm.UPCOMING_ALERT);
            intent.setPackage("com.sec.android.app.clockpackage");
            intent.setComponent(new ComponentName(context, (Class<?>) AlarmSecurityReceiver.class));
            long notiBeforeDuration = alertTime - getNotiBeforeDuration(context);
            if (notiBeforeDuration < System.currentTimeMillis()) {
                intent.putExtra(Alarm.EXTRA_DIRECT_REGISTER_UPCOMING, true);
            }
            intent.putExtra(Alarm.ALARM_DATA, out.marshall());
            intent.addFlags(402653184);
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, ClockUtilsBase.INSTANCE.getCancelCurrentMutablePendingIntentFlag());
            sPendingIntent2 = broadcast;
            if (broadcast != null) {
                Object systemService = context.getSystemService("alarm");
                l.c(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
                ((AlarmManager) systemService).setExactAndAllowWhileIdle(0, notiBeforeDuration, broadcast);
            }
            Log.secD(TAG, "UPCOMING_ALERT next alarm : " + AlarmItem.INSTANCE.digitToAlphabetStr(AlarmItemUtil.getTimeString(notiBeforeDuration)));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static final synchronized void enableNextUpcomingAlertAfterXmins(Context context, boolean needToAdd) {
        try {
            l.e(context, "context");
            INSTANCE.cancelUpcomingPendingIntent(context);
            if (UpcomingAlarmPreferenceManager.getUpcomingAlarmNotiDurationIndex(context) == 3) {
                return;
            }
            int nextAlarmAfterXmins = AlarmMainDbRepoHelper.getNextAlarmAfterXmins(context, needToAdd);
            if (nextAlarmAfterXmins == -1) {
                return;
            }
            AlarmItem alarm = AlarmMainDbRepoHelper.getAlarm(context, nextAlarmAfterXmins);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (alarm != null && alarm.isFirstAlarm() && jCurrentTimeMillis < alarm.mAlarmAlertTime) {
                Intent intent = new Intent(Alarm.UPCOMING_ALERT);
                intent.setPackage("com.sec.android.app.clockpackage");
                intent.setComponent(new ComponentName(context, (Class<?>) AlarmSecurityReceiver.class));
                long notiBeforeDuration = alarm.mAlarmAlertTime - getNotiBeforeDuration(context);
                if (jCurrentTimeMillis < notiBeforeDuration) {
                    Parcel parcelObtain = Parcel.obtain();
                    l.d(parcelObtain, "obtain(...)");
                    alarm.writeToParcel(parcelObtain);
                    parcelObtain.setDataPosition(0);
                    intent.putExtra(Alarm.ALARM_DATA, parcelObtain.marshall());
                    parcelObtain.recycle();
                    intent.addFlags(402653184);
                    PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, ClockUtilsBase.INSTANCE.getCancelCurrentMutablePendingIntentFlag());
                    sPendingIntent2 = broadcast;
                    if (broadcast != null) {
                        Object systemService = context.getSystemService("alarm");
                        l.c(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
                        ((AlarmManager) systemService).setExactAndAllowWhileIdle(0, notiBeforeDuration, broadcast);
                    }
                    Log.secD(TAG, "UPCOMING_ALERT after 5m next alarm : " + AlarmItem.INSTANCE.digitToAlphabetStr(AlarmItemUtil.getTimeString(notiBeforeDuration)));
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static /* synthetic */ void enableNextUpcomingAlertAfterXmins$default(Context context, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        enableNextUpcomingAlertAfterXmins(context, z10);
    }

    private final void enableSleepScheduleHelper(Context context, long alertTime, AlarmItem item, boolean bed) {
        String stringShort;
        if (System.currentTimeMillis() < alertTime) {
            Intent intent = new Intent(bed ? Alarm.SCHEDULE_BEDTIME_NOTIFY : Alarm.SCHEDULE_WAKEUP_NOTIFY);
            intent.setPackage("com.sec.android.app.clockpackage");
            intent.setComponent(new ComponentName(context, (Class<?>) AlarmSecurityReceiver.class));
            Parcel parcelObtain = Parcel.obtain();
            l.d(parcelObtain, "obtain(...)");
            if (item != null) {
                item.writeToParcel(parcelObtain);
            }
            parcelObtain.setDataPosition(0);
            intent.putExtra(Alarm.ALARM_DATA, parcelObtain.marshall());
            intent.putExtra("dontShowAlarmIcon", true);
            parcelObtain.recycle();
            intent.addFlags(402653184);
            if (bed) {
                sPendingIntent3 = PendingIntent.getBroadcast(context, 0, intent, ClockUtilsBase.INSTANCE.getCancelCurrentMutablePendingIntentFlag());
            } else {
                sPendingIntent4 = PendingIntent.getBroadcast(context, 0, intent, ClockUtilsBase.INSTANCE.getCancelCurrentMutablePendingIntentFlag());
            }
            Object systemService = context.getSystemService("alarm");
            l.c(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
            AlarmManager alarmManager = (AlarmManager) systemService;
            long j10 = ((long) SpotifyUtil.RESPONSE_DEFAULT_DELAY) + alertTime;
            if (bed) {
                AlarmManager.AlarmClockInfo alarmClockInfo = new AlarmManager.AlarmClockInfo(j10, sPendingIntent3);
                PendingIntent pendingIntent = sPendingIntent3;
                l.b(pendingIntent);
                alarmManager.setAlarmClock(alarmClockInfo, pendingIntent);
            } else {
                AlarmManager.AlarmClockInfo alarmClockInfo2 = new AlarmManager.AlarmClockInfo(j10, sPendingIntent4);
                PendingIntent pendingIntent2 = sPendingIntent4;
                l.b(pendingIntent2);
                alarmManager.setAlarmClock(alarmClockInfo2, pendingIntent2);
            }
            if (item == null || (stringShort = item.toStringShort()) == null) {
                stringShort = "";
            }
            DropBoxUtils.addText(context, DROPBOX_TAG, "SCHEDULE bed= : " + bed + stringShort);
            Log.i(TAG, "SCHEDULE bed=" + bed + " at=" + AlarmItem.INSTANCE.digitToAlphabetStr(AlarmItemUtil.getTimeString(alertTime)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0063 A[Catch: all -> 0x002a, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0025, B:11:0x002d, B:13:0x0042, B:15:0x004a, B:17:0x0082, B:16:0x0063), top: B:22:0x0003 }] */
    private final synchronized void enableSleepSchedulesAndNotifyRoutine(Context context) {
        long j10;
        cancelSleepSchedules(context);
        AlarmItem nextSleepSchedule = new AlarmMainDbRepo(context).getNextSleepSchedule();
        RoutineUtil.notifyRoutineUpcomingScheduleChange(context, nextSleepSchedule);
        Log.d(TAG, "getNextSleepSchedule = " + nextSleepSchedule);
        if (nextSleepSchedule == null) {
            RoutineUtil.notifyRoutineIfBedtimeOn(context);
            return;
        }
        AlarmItem alarmItem = new AlarmItem();
        alarmItem.mAlarmTime = nextSleepSchedule.mAlarmTime;
        alarmItem.mRepeatType = nextSleepSchedule.mRepeatType;
        alarmItem.setAlarmActive(context, true);
        if (nextSleepSchedule.mActivate > 0) {
            long j11 = alarmItem.mAlarmAlertTime;
            long j12 = nextSleepSchedule.mAlarmAlertTime;
            if (j11 == j12) {
                long bedtimeFromWakeupAlertTime = AlarmItemUtil.getBedtimeFromWakeupAlertTime(nextSleepSchedule.mAlarmTime, nextSleepSchedule.mBedtimeAlarmTime, j12);
                enableSleepScheduleHelper(context, bedtimeFromWakeupAlertTime, nextSleepSchedule, true);
                RoutineUtil.checkNotifyRoutine(context, bedtimeFromWakeupAlertTime, nextSleepSchedule.mAlarmAlertTime, nextSleepSchedule.mId);
                j10 = bedtimeFromWakeupAlertTime;
            } else {
                alarmItem.setAlarmActive(context, true);
                long bedtimeFromWakeupAlertTime2 = AlarmItemUtil.getBedtimeFromWakeupAlertTime(nextSleepSchedule.mAlarmTime, nextSleepSchedule.mBedtimeAlarmTime, alarmItem.mAlarmAlertTime);
                enableSleepScheduleHelper(context, alarmItem.mAlarmAlertTime, nextSleepSchedule, false);
                RoutineUtil.checkNotifyRoutine(context, bedtimeFromWakeupAlertTime2, alarmItem.mAlarmAlertTime, nextSleepSchedule.mId);
                j10 = bedtimeFromWakeupAlertTime2;
            }
        } else {
            alarmItem.setAlarmActive(context, true);
            long bedtimeFromWakeupAlertTime3 = AlarmItemUtil.getBedtimeFromWakeupAlertTime(nextSleepSchedule.mAlarmTime, nextSleepSchedule.mBedtimeAlarmTime, alarmItem.mAlarmAlertTime);
            enableSleepScheduleHelper(context, alarmItem.mAlarmAlertTime, nextSleepSchedule, false);
            RoutineUtil.checkNotifyRoutine(context, bedtimeFromWakeupAlertTime3, alarmItem.mAlarmAlertTime, nextSleepSchedule.mId);
            j10 = bedtimeFromWakeupAlertTime3;
        }
        enableSleepScheduleHelper(context, j10, nextSleepSchedule, true);
    }

    private final synchronized void enableSpotifyUpcomingAlert(Context context, long alertTime, Parcel out) {
        try {
            Intent intent = new Intent(Alarm.UPCOMING_SPOTIFY_ALERT);
            intent.setPackage("com.sec.android.app.clockpackage");
            intent.setComponent(new ComponentName(context, (Class<?>) AlarmSecurityReceiver.class));
            long j10 = alertTime - Alarm.MINUTE_10;
            long jNextLong = j10 < System.currentTimeMillis() ? ThreadLocalRandom.current().nextLong(System.currentTimeMillis(), alertTime) : ThreadLocalRandom.current().nextLong(j10, alertTime);
            intent.putExtra(Alarm.ALARM_DATA, out.marshall());
            intent.addFlags(402653184);
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, ClockUtilsBase.INSTANCE.getCancelCurrentMutablePendingIntentFlag());
            sPendingIntentForSpotify = broadcast;
            if (broadcast != null) {
                Object systemService = context.getSystemService("alarm");
                l.c(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
                ((AlarmManager) systemService).setExactAndAllowWhileIdle(0, jNextLong, broadcast);
            }
            Log.secD(TAG, "UPCOMING_SPOTIFY_ALERT : " + AlarmItem.INSTANCE.digitToAlphabetStr(AlarmItemUtil.getTimeString(jNextLong)));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static final long getNotiBeforeDuration(Context context) {
        int upcomingAlarmNotiDurationIndex = UpcomingAlarmPreferenceManager.getUpcomingAlarmNotiDurationIndex(context);
        if (upcomingAlarmNotiDurationIndex != 0) {
            return upcomingAlarmNotiDurationIndex != 1 ? Alarm.MINUTE_30 : Alarm.MINUTE_15;
        }
        return Alarm.MINUTE_5;
    }

    public static final void sendAutoPowerUpData(Context context, long time) {
        l.e(context, "context");
        try {
            boolean z10 = context.getSharedPreferences(context.getPackageName() + "_preferences", 0).getBoolean("auto_power_up", true);
            String autoPowerUpDataString = AlarmProviderHelper.INSTANCE.getAutoPowerUpDataString(z10, time);
            if (autoPowerUpDataString != null && autoPowerUpDataString.length() != 0) {
                Intent intent = new Intent(AlarmProvider.ACTION_AUTO_POWER_UP_FOR_SETTING);
                intent.putExtra(AlarmProvider.KEY_AUTO_POWER_UP_TIME, time);
                if (Feature.isRosAndAbove()) {
                    intent.setPackage("com.android.settings");
                } else {
                    intent.setPackage("com.samsung.android.SettingsReceiver");
                }
                context.sendBroadcast(intent);
                if (Settings.System.getInt(context.getContentResolver(), AlarmProvider.AUTO_POWER_ON_SETTINGS, 0) > 0) {
                    Log.d("AutoPowerUp", "Settings auto power on");
                    return;
                }
                Object systemService = context.getSystemService("alarm");
                l.c(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
                ((AlarmManager) systemService).semSetAutoPowerUp(autoPowerUpDataString);
                AlarmItem.Companion companion = AlarmItem.INSTANCE;
                Log.d("AutoPowerUp", "enabled: " + z10 + ", time: " + companion.digitToAlphabetStr(AlarmItemUtil.getTimeString(time)) + ", formalFormatData: " + companion.digitToAlphabetStr(autoPowerUpDataString));
            }
        } catch (IllegalStateException e10) {
            g.u("IllegalStateException e = ", e10, TAG);
        }
    }

    public static final synchronized void setClearBedtimeNotiPendingIntentAfter1hr(Context context, long bedtimeAlertTime) {
        l.e(context, "context");
        cancelClearBedtimeNotiPendingIntent(context);
        Intent intent = new Intent(Alarm.ACTION_BEDTIME_NOTIFICATION_CLEAR_AFTER_1HR);
        intent.setPackage("com.sec.android.app.clockpackage");
        intent.setComponent(new ComponentName(context, (Class<?>) AlarmSecurityReceiver.class));
        intent.addFlags(402653184);
        long j10 = bedtimeAlertTime + ((long) Const.HOUR_MILLIS);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, ClockUtilsBase.INSTANCE.getCancelCurrentMutablePendingIntentFlag());
        sClearBedNotiPendingIntent = broadcast;
        if (broadcast != null) {
            Object systemService = context.getSystemService("alarm");
            l.c(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
            ((AlarmManager) systemService).setExactAndAllowWhileIdle(0, j10, broadcast);
        }
    }

    public static final AlarmItem updateAlarmOnTime(AlarmItem item, Context context) {
        Context context2;
        l.e(item, "item");
        l.e(context, "context");
        AlarmItem.Companion companion = AlarmItem.INSTANCE;
        String strDigitToAlphabetStr = companion.digitToAlphabetStr(AlarmItemUtil.getTimeString(item.mAlarmAlertTime));
        int i10 = item.mAlarmTime;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        Log.secD(TAG, a0.b.h("updateAlarmOnTime : ", strDigitToAlphabetStr, "(", companion.digitToAlphabetStr(sb2.toString()), ")"));
        ContentResolver contentResolver = context.getContentResolver();
        long j10 = item.mAlarmAlertTime;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(j10);
        Cursor cursorQuery = contentResolver.query(AlarmProvider.CONTENT_URI, null, "alerttime = ? AND active > 0", new String[]{sb3.toString()}, null);
        if (cursorQuery == null) {
            ul.a.r(cursorQuery, null);
            return item;
        }
        try {
            int count = cursorQuery.getCount();
            if (count <= 0) {
                ul.a.r(cursorQuery, null);
                return item;
            }
            cursorQuery.moveToFirst();
            AlarmItem alarmItem = item;
            int i11 = 0;
            while (i11 < count) {
                AlarmItem alarmItemCreateItemFromCursor = AlarmItem.INSTANCE.createItemFromCursor(cursorQuery);
                if (cursorQuery.getInt(0) != item.mId) {
                    AlarmNotificationHelper.INSTANCE.clearNotification(context, alarmItemCreateItemFromCursor.mId);
                    context2 = context;
                    AlarmItem.calculateNextAlertTime$default(alarmItemCreateItemFromCursor, context2, 0L, 2, null);
                } else {
                    context2 = context;
                    alarmItemCreateItemFromCursor.setDynamicSnoozeDuration(item.getDynamicSnoozeDuration());
                    AlarmItem.calculateNextAlertTime$default(alarmItemCreateItemFromCursor, context2, 0L, 2, null);
                    alarmItem = alarmItemCreateItemFromCursor;
                }
                context2.getContentResolver().update(AlarmProvider.CONTENT_URI, alarmItemCreateItemFromCursor.getContentValues(), "_id = " + alarmItemCreateItemFromCursor.mId, null);
                if (cursorQuery.getInt(0) != item.mId && !alarmItemCreateItemFromCursor.isBedTimeAlarm()) {
                    if (cursorQuery.getInt(7) != 1 || cursorQuery.getInt(10) > alarmItemCreateItemFromCursor.mSnoozeDoneCount) {
                        AlarmNotificationHelper.INSTANCE.showMissedNotification(context2, alarmItemCreateItemFromCursor, true);
                    } else {
                        AlarmNotificationHelper.INSTANCE.showSnoozeNotification(context2, alarmItemCreateItemFromCursor, AlarmAlertUtils.sBixbyBriefWeatherConditionCode, AlarmAlertUtils.sBixbyBriefDaytime);
                    }
                }
                cursorQuery.moveToNext();
                i11++;
                context = context2;
            }
            ul.a.r(cursorQuery, null);
            return alarmItem;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                ul.a.r(cursorQuery, th2);
                throw th3;
            }
        }
    }

    public static final AlarmItem updateAndEnableNextAlarm(Context context, AlarmItem item) {
        l.e(context, "context");
        l.e(item, "item");
        AlarmItem alarmItemUpdateAlarmOnTime = updateAlarmOnTime(item, context);
        enableNextAlert(context);
        return alarmItemUpdateAlarmOnTime;
    }
}
