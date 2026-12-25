package com.sec.android.app.clockpackage.alarm.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.PowerManager;
import com.sec.android.app.clockpackage.alarm.model.AlarmProvider;
import com.sec.android.app.clockpackage.common.feature.Feature;
import com.sec.android.app.clockpackage.common.util.ClockUtilsBase;
import com.sec.android.app.clockpackage.common.util.e0;
import com.sec.android.app.clockpackage.common.util.m;
import com.sec.android.app.clockpackage.common.util.o;
import g6.h;
import g6.x;
import j6.e;
import j6.f;
import j6.i;
import j6.p;
import j6.z;

/* JADX INFO: loaded from: classes.dex */
public class AlarmReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f9124a = new Handler();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f9125b = new Handler();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f9126c = null;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m.g("AlarmReceiver", "mHandler.postDelayed(new Runnable() {");
            d.d();
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Context f9128f;

        b(Context context) {
            this.f9128f = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                m.a("AlarmReceiver", "Preset Alarm created from ACTION_LOCKED_BOOT_COMPLETED");
                j6.c.p(this.f9128f);
            } catch (Exception e10) {
                m.e("AlarmReceiver", e10.getMessage());
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AlarmReceiver.this.f9126c != null) {
                m.g("AlarmReceiver", "ACTION_THEME_APPLY 25s mCallNextAlertHandler.postDelayed(new Runnable() {");
                e.h(AlarmReceiver.this.f9126c);
                AlarmReceiver.this.f9126c = null;
            }
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static PowerManager.WakeLock f9131a;

        /* JADX INFO: Access modifiers changed from: private */
        public static synchronized void c(Context context) {
            PowerManager.WakeLock wakeLock = f9131a;
            if (wakeLock == null || !wakeLock.isHeld()) {
                PowerManager powerManager = (PowerManager) context.getSystemService("power");
                if (powerManager == null) {
                    m.e("AlarmReceiver", "acquire pm is null");
                } else {
                    PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "AlarmReceiver");
                    f9131a = wakeLockNewWakeLock;
                    wakeLockNewWakeLock.acquire(3000L);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static synchronized void d() {
            PowerManager.WakeLock wakeLock = f9131a;
            if (wakeLock != null) {
                if (wakeLock.isHeld()) {
                    f9131a.release();
                }
                f9131a = null;
            }
        }
    }

    private void a(Context context, Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null) {
            m.g("AlarmReceiver", "there is no extras");
            return;
        }
        String string = extras.getString("command");
        m.g("AlarmReceiver", "Alarm BCS_REQUEST : " + string + ' ' + extras.getString("param"));
        if (string == null) {
            return;
        }
        if ("AT+CALRM=NR".equals(string)) {
            m.g("AlarmReceiver", "Number of Alarm" + j6.c.F(context));
            ClockUtilsBase.s(context, Integer.toString(j6.c.F(context)));
            return;
        }
        if (string.contains("AT+CALRM=")) {
            if (j6.c.F(context) <= 0) {
                m.g("AlarmReceiver", "getAlarmCount" + j6.c.F(context));
                ClockUtilsBase.s(context, "00:00");
                return;
            }
            StringBuilder sb = new StringBuilder();
            String strReplace = string.replace("AT+CALRM=", "");
            m.g("AlarmReceiver", "Alarm REQUEST_AT_CMD_TIME_OF_ALARM index str " + strReplace);
            com.sec.android.app.clockpackage.alarm.model.c cVarD = j6.c.D(context, Integer.parseInt(strReplace) + 1);
            if (cVarD == null) {
                m.g("AlarmReceiver", "Not exist Alarm");
                ClockUtilsBase.s(context, "00:00");
                return;
            }
            int i10 = cVarD.f9029j;
            int i11 = i10 / 100;
            int i12 = i10 % 100;
            m.g("AlarmReceiver", "Alarm hour: min " + i11 + ':' + i12);
            sb.append(Integer.toString(i11));
            sb.append(':');
            sb.append(Integer.toString(i12));
            ClockUtilsBase.s(context, sb.toString());
        }
    }

    private void d(Context context, String str) {
        ClockUtilsBase.p(context, "UpcomingAlarmNotification", "SnoozedAlarmIDs", "UpcomingAlarmIds", "PreDismissedAlarmIds", "MissedAlarmIDs");
        j6.c.z0(context, str);
        m.a("AlarmReceiver", "Preset Alarm created from ACTION_BOOT_COMPLETED");
        j6.c.p(context);
        g6.d.b(context);
        if (Feature.a0() && h.e(context)) {
            h.h(context);
        }
        ClockUtilsBase.o(context, "bedTimeAlarmPreferences");
        x.i(context);
    }

    private void e(Context context, String str) {
        if (e0.J(context)) {
            j6.c.z0(context, str);
        }
        for (int i10 : z.v(context)) {
            f.h(context, i10);
            f.D(context, i10);
        }
        new Thread(new b(context)).start();
    }

    private void f(Context context) {
        this.f9126c = context;
        this.f9125b.postDelayed(new c(), 25000L);
    }

    private void g(Context context, String str) {
        AlarmSecurityReceiver.M(null);
        if (e0.J(context) || e0.P0(context)) {
            if (Feature.a0()) {
                h.h(context);
            }
            j6.c.z0(context, str);
            if ("android.intent.action.TIMEZONE_CHANGED".equals(str) || "android.intent.action.MY_PACKAGE_REPLACED".equals(str)) {
                g6.d.b(context);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action;
        if (intent == null || (action = intent.getAction()) == null) {
            return;
        }
        d.c(context);
        m.a("AlarmReceiver", "onReceive() : action = " + action.substring(action.lastIndexOf(46)));
        switch (action) {
            case "com.sec.android.clockpackage.SCLOUD_RESTORE_ALARM":
                j6.c.z0(context, action);
                AlarmProvider.f(context);
                i.V(context, true);
                break;
            case "android.app.action.SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED":
            case "android.intent.action.TIMEZONE_CHANGED":
            case "android.intent.action.TIME_SET":
                g(context, action);
                break;
            case "android.intent.action.LOCKED_BOOT_COMPLETED":
                e(context, action);
                break;
            case "android.intent.action.LOCALE_CHANGED":
                e.h(context);
                o.g(context);
                break;
            case "android.intent.action.PACKAGE_DATA_CLEARED":
                String schemeSpecificPart = intent.getData().getSchemeSpecificPart();
                if (schemeSpecificPart.equalsIgnoreCase("com.samsung.android.app.routines")) {
                    m.a("AlarmReceiver", "ACTION_PACKAGE_DATA_CLEARED: " + schemeSpecificPart);
                    p.b(context).f(true);
                    context.getContentResolver().notifyChange(AlarmProvider.f8962g, null);
                    i.b0(context, false);
                    new j6.c(context).w();
                    break;
                }
                break;
            case "android.intent.action.BOOT_COMPLETED":
                d(context, action);
                break;
            case "com.samsung.intent.action.BCS_REQUEST":
                a(context, intent);
                break;
            case "com.samsung.android.theme.themecenter.THEME_APPLY":
                f(context);
                break;
            case "android.intent.action.MY_PACKAGE_REPLACED":
                e.a(context);
                z.C(context);
                ClockUtilsBase.o(context, "bedTimeAlarmPreferences");
                x.i(context);
                e.h(context);
                break;
        }
        this.f9124a.postDelayed(new a(), 3000L);
    }
}
