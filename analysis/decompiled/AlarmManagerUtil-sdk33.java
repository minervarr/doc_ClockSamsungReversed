package j6;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Parcel;
import android.preference.PreferenceManager;
import com.sec.android.app.clockpackage.alarm.activity.AlarmHandleActivity;
import com.sec.android.app.clockpackage.alarm.receiver.AlarmSecurityReceiver;
import com.sec.android.app.clockpackage.common.feature.Feature;
import com.sec.android.app.clockpackage.common.util.ClockUtilsBase;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static PendingIntent f12814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static PendingIntent f12815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static PendingIntent f12816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static PendingIntent f12817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static PendingIntent f12818e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static PendingIntent f12819f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static PendingIntent f12820g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static long f12821h;

    public static void a(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        Intent intent = new Intent("com.samsung.sec.android.clockpackage.alarm.UPCOMING_ALERT");
        intent.setPackage("com.sec.android.app.clockpackage");
        alarmManager.cancel(PendingIntent.getBroadcast(context, 0, intent, ClockUtilsBase.i()));
        Intent intent2 = new Intent("com.samsung.sec.android.clockpackage.alarm.EXPLICIT_ALARM_ALERT");
        intent2.setPackage("com.sec.android.app.clockpackage");
        alarmManager.cancel(PendingIntent.getBroadcast(context, 0, intent2, ClockUtilsBase.i()));
        Intent intent3 = new Intent("com.samsung.sec.android.clockpackage.alarm.UPCOMING_BIXBY_BRIEFING_ALERT");
        intent3.setPackage("com.sec.android.app.clockpackage");
        alarmManager.cancel(PendingIntent.getBroadcast(context, 0, intent3, ClockUtilsBase.i()));
    }

    public static void b(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent pendingIntent = f12818e;
        if (pendingIntent != null) {
            alarmManager.cancel(pendingIntent);
        } else {
            Intent intent = new Intent("com.samsung.sec.android.clockpackage.alarm.BEDTIME_ALARM_NOTIFICATION_CLEAR_AFTER_1HR");
            intent.setPackage("com.sec.android.app.clockpackage");
            intent.setComponent(new ComponentName(context, (Class<?>) AlarmSecurityReceiver.class));
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, ClockUtilsBase.i());
            f12818e = broadcast;
            if (broadcast != null) {
                alarmManager.cancel(broadcast);
            } else {
                com.sec.android.app.clockpackage.common.util.m.e("AlarmManagerUtil", "cancelPendingIntent pendingIntent == null");
            }
        }
        f12818e = null;
    }

    public static void c(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent pendingIntent = f12814a;
        if (pendingIntent != null) {
            alarmManager.cancel(pendingIntent);
        } else {
            Intent intent = new Intent("com.samsung.sec.android.clockpackage.alarm.EXPLICIT_ALARM_ALERT");
            intent.setPackage("com.sec.android.app.clockpackage");
            intent.setComponent(new ComponentName(context, (Class<?>) AlarmSecurityReceiver.class));
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, ClockUtilsBase.i());
            f12814a = broadcast;
            if (broadcast != null) {
                alarmManager.cancel(broadcast);
            } else {
                com.sec.android.app.clockpackage.common.util.m.e("AlarmManagerUtil", "cancelPendingIntent sPendingIntent == null");
            }
        }
        f12814a = null;
        f(context);
        PendingIntent pendingIntent2 = f12819f;
        if (pendingIntent2 != null) {
            alarmManager.cancel(pendingIntent2);
        } else {
            com.sec.android.app.clockpackage.common.util.m.g("AlarmManagerUtil", "cancelPendingIntent sPendingIntentForBixbyBriefing == null");
            Intent intent2 = new Intent("com.samsung.sec.android.clockpackage.alarm.UPCOMING_BIXBY_BRIEFING_ALERT");
            intent2.setPackage("com.sec.android.app.clockpackage");
            intent2.setComponent(new ComponentName(context, (Class<?>) AlarmSecurityReceiver.class));
            PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent2, ClockUtilsBase.i());
            f12819f = broadcast2;
            alarmManager.cancel(broadcast2);
        }
        f12819f = null;
    }

    public static void d(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent pendingIntent = f12820g;
        if (pendingIntent != null) {
            alarmManager.cancel(pendingIntent);
        } else {
            com.sec.android.app.clockpackage.common.util.m.g("AlarmManagerUtil", "cancelPreDismissedAlarmsPendingIntent sPendingIntentForPreDismissedAlarm == null");
            Intent intent = new Intent("com.sec.android.app.clockpackage.alarm.REMOVE_PRE_DISMISSED_ALARMS");
            intent.setPackage("com.sec.android.app.clockpackage");
            intent.setComponent(new ComponentName(context, (Class<?>) AlarmSecurityReceiver.class));
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, ClockUtilsBase.i());
            f12820g = broadcast;
            alarmManager.cancel(broadcast);
        }
        f12820g = null;
    }

    public static void e(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent pendingIntent = f12816c;
        if (pendingIntent != null) {
            alarmManager.cancel(pendingIntent);
        } else {
            Intent intent = new Intent("com.sec.android.app.clockpackage.alarm.SCHEDULE_BEDTIME_NOTIFY");
            intent.setPackage("com.sec.android.app.clockpackage");
            intent.setComponent(new ComponentName(context, (Class<?>) AlarmSecurityReceiver.class));
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, ClockUtilsBase.i());
            f12816c = broadcast;
            if (broadcast != null) {
                alarmManager.cancel(broadcast);
            } else {
                com.sec.android.app.clockpackage.common.util.m.e("AlarmManagerUtil", "cancelPendingIntent sPendingIntent3 == null");
            }
        }
        f12816c = null;
        PendingIntent pendingIntent2 = f12817d;
        if (pendingIntent2 != null) {
            alarmManager.cancel(pendingIntent2);
        } else {
            Intent intent2 = new Intent("com.sec.android.app.clockpackage.alarm.SCHEDULE_WAKEUP_NOTIFY");
            intent2.setPackage("com.sec.android.app.clockpackage");
            intent2.setComponent(new ComponentName(context, (Class<?>) AlarmSecurityReceiver.class));
            PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent2, ClockUtilsBase.i());
            f12817d = broadcast2;
            if (broadcast2 != null) {
                alarmManager.cancel(broadcast2);
            } else {
                com.sec.android.app.clockpackage.common.util.m.e("AlarmManagerUtil", "cancelPendingIntent sPendingIntent4 == null");
            }
        }
        f12817d = null;
    }

    public static void f(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent pendingIntent = f12815b;
        if (pendingIntent != null) {
            alarmManager.cancel(pendingIntent);
        } else {
            Intent intent = new Intent("com.samsung.sec.android.clockpackage.alarm.UPCOMING_ALERT");
            intent.setPackage("com.sec.android.app.clockpackage");
            intent.setComponent(new ComponentName(context, (Class<?>) AlarmSecurityReceiver.class));
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, ClockUtilsBase.i());
            f12815b = broadcast;
            if (broadcast != null) {
                alarmManager.cancel(broadcast);
            } else {
                com.sec.android.app.clockpackage.common.util.m.e("AlarmManagerUtil", "cancelPendingIntent sPendingIntent2 == null");
            }
        }
        f12815b = null;
    }

    public static boolean g(Context context, int i10) {
        com.sec.android.app.clockpackage.common.util.m.f("AlarmManagerUtil", "checkScheduleStatus id=" + i10);
        com.sec.android.app.clockpackage.alarm.model.c cVarD = c.D(context, i10);
        if (cVarD == null) {
            com.sec.android.app.clockpackage.common.util.m.f("AlarmManagerUtil", "checkScheduleStatus schedule == null");
            return false;
        }
        com.sec.android.app.clockpackage.alarm.model.c cVar = new com.sec.android.app.clockpackage.alarm.model.c();
        cVar.f9029j = cVarD.f9029j;
        cVar.f9030k = cVarD.f9030k;
        cVar.o1(context, true);
        long jB = n6.b.b(cVarD.f9029j, cVarD.H, cVar.f9028i) - 2000;
        long jCurrentTimeMillis = System.currentTimeMillis();
        return jCurrentTimeMillis >= jB && jCurrentTimeMillis < cVarD.f9028i;
    }

    public static synchronized void h(Context context) {
        com.sec.android.app.clockpackage.alarm.model.c cVarD;
        String str;
        try {
            c(context);
            cVarD = c.D(context, d.d(context));
        } catch (Exception e10) {
            com.sec.android.app.clockpackage.common.util.n.c("AlarmManagerUtil", "set e = " + e10);
            cVarD = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("enableNextAlert next alarm : ");
        sb.append(cVarD == null ? "null" : cVarD.z1());
        com.sec.android.app.clockpackage.common.util.m.g("AlarmManagerUtil", sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("enableNextAlert next alarm : ");
        sb2.append(cVarD == null ? "null" : cVarD.z1());
        com.sec.android.app.clockpackage.common.util.i.a(context, "AlarmManagerUtil", sb2.toString());
        if (com.sec.android.app.clockpackage.common.util.v.m(context)) {
            try {
                if (cVarD != null) {
                    Calendar.getInstance().setTimeInMillis(cVarD.f9028i);
                    Intent intent = new Intent("com.samsung.sec.android.clockpackage.alarm.EXPLICIT_ALARM_ALERT");
                    intent.setPackage("com.sec.android.app.clockpackage");
                    Parcel parcelObtain = Parcel.obtain();
                    cVarD.G0(parcelObtain);
                    parcelObtain.setDataPosition(0);
                    intent.putExtra("com.samsung.sec.android.clockpackage.alarm.ALARM_DATA", parcelObtain.marshall());
                    intent.addFlags(402653184);
                    intent.setComponent(new ComponentName(context, (Class<?>) AlarmSecurityReceiver.class));
                    PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, ClockUtilsBase.c());
                    f12814a = broadcast;
                    if (Feature.W()) {
                        broadcast = PendingIntent.getActivity(context, 0, new Intent("com.samsung.sec.android.clockpackage.alarm.ALARM_VIEWALARM").putExtra("alarmId", cVarD.f9025f).setComponent(new ComponentName(context, (Class<?>) AlarmHandleActivity.class)), ClockUtilsBase.i());
                    }
                    ((AlarmManager) context.getSystemService("alarm")).setAlarmClock(new AlarmManager.AlarmClockInfo(cVarD.f9028i, broadcast), f12814a);
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("set ");
                    sb3.append(com.sec.android.app.clockpackage.alarm.model.c.S0(n6.b.e(cVarD.f9028i)));
                    sb3.append(' ');
                    sb3.append(com.sec.android.app.clockpackage.alarm.model.c.S0(Integer.toString(cVarD.f9029j)));
                    sb3.append(' ');
                    sb3.append(cVarD.f9026g);
                    if (cVarD.f9032m) {
                        str = "-" + cVarD.o() + '-' + cVarD.q() + '-' + cVarD.f9036q;
                    } else {
                        str = "";
                    }
                    sb3.append(str);
                    com.sec.android.app.clockpackage.common.util.n.c("AlarmManagerUtil", sb3.toString());
                    if (cVarD.G()) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long j10 = cVarD.f9028i;
                        if (jCurrentTimeMillis < j10) {
                            k(context, j10, parcelObtain);
                            if (cVarD.J() && (cVarD.K() || cVarD.L())) {
                                i(context, cVarD.f9025f, parcelObtain);
                            }
                        }
                    } else {
                        l(context);
                    }
                    f12821h = cVarD.f9028i;
                    parcelObtain.recycle();
                } else {
                    com.sec.android.app.clockpackage.common.util.n.c("AlarmManagerUtil", "set null");
                    f12821h = 0L;
                }
                n(context);
                g.e(context);
                j(context);
            } catch (Exception e11) {
                com.sec.android.app.clockpackage.common.util.n.c("AlarmManagerUtil", "set e2 = " + e11);
            }
            if (Feature.a0() && g6.h.e(context)) {
                g6.h.h(context);
            }
        }
    }

    public static synchronized void i(Context context, int i10, Parcel parcel) {
        com.sec.android.app.clockpackage.alarm.model.c cVarD = c.D(context, i10);
        if (cVarD == null) {
            com.sec.android.app.clockpackage.common.util.m.a("AlarmManagerUtil", "enableNextBixbyBriefingAlert return");
            return;
        }
        if (!Feature.d0(context)) {
            com.sec.android.app.clockpackage.common.util.m.a("AlarmManagerUtil", "enableNextBixbyBriefingAlert !isSupportBixbyBriefingMenu return");
            return;
        }
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        Intent intent = new Intent("com.samsung.sec.android.clockpackage.alarm.UPCOMING_BIXBY_BRIEFING_ALERT");
        intent.putExtra("com.samsung.sec.android.clockpackage.alarm.ALARM_DATA", parcel.marshall());
        intent.addFlags(402653184);
        intent.setPackage("com.sec.android.app.clockpackage");
        intent.setComponent(new ComponentName(context, (Class<?>) AlarmSecurityReceiver.class));
        f12819f = PendingIntent.getBroadcast(context, 0, intent, ClockUtilsBase.c());
        long j10 = cVarD.f9028i - 59000;
        if (System.currentTimeMillis() < j10) {
            long jRandom = ((long) (Math.random() * 500.0d)) * 100;
            j10 += jRandom;
            com.sec.android.app.clockpackage.common.util.m.a("AlarmManagerUtil", "alertTime =  " + j10 + ", randomNumber =  " + jRandom + " ms");
        }
        alarmManager.setAlarmClock(new AlarmManager.AlarmClockInfo(j10, f12819f), f12819f);
        com.sec.android.app.clockpackage.common.util.m.a("AlarmManagerUtil", "enableNextBixbyBriefingAlert alertTime : " + com.sec.android.app.clockpackage.alarm.model.c.S0(n6.b.e(j10)));
    }

    public static synchronized void j(Context context) {
        d(context);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jLongValue = com.sec.android.app.clockpackage.alarm.model.k.b(context, jCurrentTimeMillis).longValue();
        if (jLongValue >= jCurrentTimeMillis && jLongValue != -1) {
            Intent intent = new Intent("com.sec.android.app.clockpackage.alarm.REMOVE_PRE_DISMISSED_ALARMS");
            intent.setPackage("com.sec.android.app.clockpackage");
            intent.addFlags(402653184);
            intent.setComponent(new ComponentName(context, (Class<?>) AlarmSecurityReceiver.class));
            f12820g = PendingIntent.getBroadcast(context, 0, intent, ClockUtilsBase.c());
            ((AlarmManager) context.getSystemService("alarm")).setAlarmClock(new AlarmManager.AlarmClockInfo(jLongValue, f12820g), f12820g);
            com.sec.android.app.clockpackage.common.util.m.g("AlarmManagerUtil", "enableNextPreDismissedAlert next alarm : " + com.sec.android.app.clockpackage.alarm.model.c.S0(n6.b.e(jLongValue)));
        }
    }

    private static synchronized void k(Context context, long j10, Parcel parcel) {
        if (z.w(context) == 3) {
            return;
        }
        Intent intent = new Intent("com.samsung.sec.android.clockpackage.alarm.UPCOMING_ALERT");
        intent.setPackage("com.sec.android.app.clockpackage");
        intent.setComponent(new ComponentName(context, (Class<?>) AlarmSecurityReceiver.class));
        long jO = j10 - o(context);
        if (jO < System.currentTimeMillis()) {
            intent.putExtra("direct_register_upcoming", true);
        }
        intent.putExtra("com.samsung.sec.android.clockpackage.alarm.ALARM_DATA", parcel.marshall());
        intent.addFlags(402653184);
        f12815b = PendingIntent.getBroadcast(context, 0, intent, ClockUtilsBase.c());
        ((AlarmManager) context.getSystemService("alarm")).setExactAndAllowWhileIdle(0, jO, f12815b);
        com.sec.android.app.clockpackage.common.util.m.g("AlarmManagerUtil", "UPCOMING_ALERT next alarm : " + com.sec.android.app.clockpackage.alarm.model.c.S0(n6.b.e(jO)));
    }

    public static synchronized void l(Context context) {
        f(context);
        if (z.w(context) == 3) {
            return;
        }
        int iC = d.c(context);
        if (iC == -1) {
            return;
        }
        com.sec.android.app.clockpackage.alarm.model.c cVarD = c.D(context, iC);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (cVarD.G() && jCurrentTimeMillis < cVarD.f9028i) {
            Intent intent = new Intent("com.samsung.sec.android.clockpackage.alarm.UPCOMING_ALERT");
            intent.setPackage("com.sec.android.app.clockpackage");
            intent.setComponent(new ComponentName(context, (Class<?>) AlarmSecurityReceiver.class));
            long jO = cVarD.f9028i - o(context);
            if (jCurrentTimeMillis < jO) {
                Parcel parcelObtain = Parcel.obtain();
                cVarD.G0(parcelObtain);
                parcelObtain.setDataPosition(0);
                intent.putExtra("com.samsung.sec.android.clockpackage.alarm.ALARM_DATA", parcelObtain.marshall());
                parcelObtain.recycle();
                intent.addFlags(402653184);
                f12815b = PendingIntent.getBroadcast(context, 0, intent, ClockUtilsBase.c());
                ((AlarmManager) context.getSystemService("alarm")).setExactAndAllowWhileIdle(0, jO, f12815b);
                com.sec.android.app.clockpackage.common.util.m.g("AlarmManagerUtil", "UPCOMING_ALERT after 5m next alarm : " + com.sec.android.app.clockpackage.alarm.model.c.S0(n6.b.e(jO)));
            }
        }
    }

    private static void m(Context context, long j10, com.sec.android.app.clockpackage.alarm.model.c cVar, boolean z10) {
        if (System.currentTimeMillis() < j10) {
            Intent intent = z10 ? new Intent("com.sec.android.app.clockpackage.alarm.SCHEDULE_BEDTIME_NOTIFY") : new Intent("com.sec.android.app.clockpackage.alarm.SCHEDULE_WAKEUP_NOTIFY");
            intent.setPackage("com.sec.android.app.clockpackage");
            intent.setComponent(new ComponentName(context, (Class<?>) AlarmSecurityReceiver.class));
            Parcel parcelObtain = Parcel.obtain();
            cVar.G0(parcelObtain);
            parcelObtain.setDataPosition(0);
            intent.putExtra("com.samsung.sec.android.clockpackage.alarm.ALARM_DATA", parcelObtain.marshall());
            intent.putExtra("dontShowAlarmIcon", true);
            parcelObtain.recycle();
            intent.addFlags(402653184);
            if (z10) {
                f12816c = PendingIntent.getBroadcast(context, 0, intent, ClockUtilsBase.c());
            } else {
                f12817d = PendingIntent.getBroadcast(context, 0, intent, ClockUtilsBase.c());
            }
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            if (z10) {
                alarmManager.setAlarmClock(new AlarmManager.AlarmClockInfo(j10, f12816c), f12816c);
            } else {
                alarmManager.setAlarmClock(new AlarmManager.AlarmClockInfo(j10, f12817d), f12817d);
            }
            com.sec.android.app.clockpackage.common.util.i.a(context, "AlarmManagerUtil", "SCHEDULE bed= : " + z10 + cVar.z1());
            com.sec.android.app.clockpackage.common.util.m.f("AlarmManagerUtil", "SCHEDULE bed=" + z10 + " at=" + com.sec.android.app.clockpackage.alarm.model.c.S0(n6.b.e(j10)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0061 A[Catch: all -> 0x0082, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x002a, B:9:0x002f, B:11:0x0044, B:13:0x004c, B:15:0x007d, B:14:0x0061), top: B:21:0x0003 }] */
    private static synchronized void n(Context context) {
        long jB;
        e(context);
        com.sec.android.app.clockpackage.alarm.model.c cVarV = new c(context).V();
        s.s(context, cVarV);
        com.sec.android.app.clockpackage.common.util.m.a("AlarmManagerUtil", "getNextSleepSchedule = " + cVarV);
        if (cVarV == null) {
            s.p(context);
            return;
        }
        com.sec.android.app.clockpackage.alarm.model.c cVar = new com.sec.android.app.clockpackage.alarm.model.c();
        cVar.f9029j = cVarV.f9029j;
        cVar.f9030k = cVarV.f9030k;
        cVar.o1(context, true);
        if (cVarV.f9026g > 0) {
            long j10 = cVar.f9028i;
            long j11 = cVarV.f9028i;
            if (j10 == j11) {
                jB = n6.b.b(cVarV.f9029j, cVarV.H, j11);
                m(context, jB, cVarV, true);
                s.e(context, jB, cVarV.f9028i, cVarV.f9025f);
            } else {
                cVar.o1(context, true);
                jB = n6.b.b(cVarV.f9029j, cVarV.H, cVar.f9028i);
                m(context, cVar.f9028i, cVarV, false);
                s.e(context, jB, cVar.f9028i, cVarV.f9025f);
            }
        } else {
            cVar.o1(context, true);
            jB = n6.b.b(cVarV.f9029j, cVarV.H, cVar.f9028i);
            m(context, cVar.f9028i, cVarV, false);
            s.e(context, jB, cVar.f9028i, cVarV.f9025f);
        }
        m(context, jB, cVarV, true);
    }

    public static long o(Context context) {
        int iW = z.w(context);
        if (iW != 0) {
            return iW != 1 ? 1799000L : 899000L;
        }
        return 299000L;
    }

    public static void p(Context context, long j10) {
        try {
            boolean z10 = PreferenceManager.getDefaultSharedPreferences(context).getBoolean("auto_power_up", true);
            String strB = g.b(z10, j10);
            if (strB != null && strB.length() != 0) {
                Intent intent = new Intent("com.samsung.sec.android.clockpackage.AUTO_POWER_UP");
                intent.putExtra("Alarm_Power_Up_Time", j10);
                if (Feature.X()) {
                    intent.setPackage("com.android.settings");
                } else {
                    intent.setPackage("com.samsung.android.SettingsReceiver");
                }
                context.sendBroadcast(intent);
                ((AlarmManager) context.getSystemService("alarm")).semSetAutoPowerUp(strB);
                com.sec.android.app.clockpackage.common.util.m.a("AutoPowerUp", "enabled: " + z10 + ", time: " + com.sec.android.app.clockpackage.alarm.model.c.S0(n6.b.e(j10)) + ", formalFormatData: " + com.sec.android.app.clockpackage.alarm.model.c.S0(strB));
            }
        } catch (IllegalStateException e10) {
            com.sec.android.app.clockpackage.common.util.m.e("AlarmManagerUtil", "IllegalStateException e = " + e10);
        }
    }

    public static com.sec.android.app.clockpackage.alarm.model.c q(Context context, com.sec.android.app.clockpackage.alarm.model.c cVar) {
        com.sec.android.app.clockpackage.alarm.model.c cVarX0 = c.x0(cVar, context);
        h(context);
        return cVarX0;
    }
}
