package com.sec.android.app.clockpackage.alarm.receiver;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Handler;
import android.provider.Settings;
import android.widget.Toast;
import com.sec.android.app.clockpackage.alarm.model.Alarm;
import com.sec.android.app.clockpackage.alarm.model.AlarmProvider;
import com.sec.android.app.clockpackage.alarm.model.c;
import com.sec.android.app.clockpackage.alarm.model.k;
import com.sec.android.app.clockpackage.alarm.service.AlarmService;
import com.sec.android.app.clockpackage.common.feature.Feature;
import com.sec.android.app.clockpackage.common.util.e0;
import com.sec.android.app.clockpackage.common.util.i;
import com.sec.android.app.clockpackage.common.util.m;
import com.sec.android.app.clockpackage.common.util.n;
import com.sec.android.app.clockpackage.common.util.w;
import g6.y;
import g6.z;
import h6.d;
import h6.j;
import j6.e;
import j6.f;
import j6.s;
import java.util.ArrayList;
import n6.g;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public class AlarmSecurityReceiver extends com.sec.android.app.clockpackage.alarm.receiver.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static com.sec.android.app.clockpackage.alarm.receiver.b f9132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static com.sec.android.app.clockpackage.alarm.receiver.b f9133e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static c f9134f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f9135a = new Handler();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f9136b = new Handler();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w f9137c = new w();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m.g("AlarmSecurityReceiver", "mHandler.postDelayed(new Runnable() {");
            if (AlarmSecurityReceiver.this.f9137c != null) {
                AlarmSecurityReceiver.this.f9137c.d();
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m.g("AlarmSecurityReceiver", "mHandler2.postDelayed(new Runnable() {");
            if (AlarmSecurityReceiver.this.f9137c != null) {
                AlarmSecurityReceiver.this.f9137c.c();
            }
        }
    }

    private void A(Context context, boolean z10) {
        f.c(context, 17895424);
        if (z10) {
            e.b(context);
        }
    }

    private void B(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("listitemId", -1);
        boolean booleanExtra = intent.getBooleanExtra("deleteall", false);
        if (Feature.f9790a && booleanExtra) {
            j6.c.v(context);
        } else {
            j6.c.t(context, intExtra);
        }
        g.P(context);
    }

    private void C(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("_id", -1);
        boolean booleanExtra = intent.getBooleanExtra("bDismiss", false);
        if (booleanExtra) {
            j6.c.A(context, j6.c.D(context, intExtra), null);
        }
        m.g("AlarmSecurityReceiver", "Id= " + intExtra + ",bDismiss= " + booleanExtra);
    }

    private void D(Context context) {
        SharedPreferences sharedPreferences = com.sec.android.app.clockpackage.common.util.b.K(context).getSharedPreferences("PreDismissedAlarmIds", 0);
        if (sharedPreferences != null && sharedPreferences.getInt("PreDismissedAlarmIdCount", 0) > 0) {
            sharedPreferences.edit().putInt("PreDismissedAlarmIdCount", 0).apply();
        }
        k.e(context);
    }

    private void E(Context context, String str) {
        h7.a.e(context);
        j6.c.z0(context, str);
    }

    private void F(Intent intent, Context context) {
        N(context, intent.getIntExtra("AlarmID", -1));
    }

    private void G(Context context, Intent intent) {
        n.c("AlarmSecurityReceiver", "ALARM_ALERT");
        L(context, intent);
    }

    private void H(Context context, Intent intent, String str) {
        str.hashCode();
        switch (str) {
            case "com.sec.android.app.clockpackage.alarm.FORWARD_TO_CLOCK":
                String stringExtra = intent.getStringExtra("message");
                m.a("AlarmSecurityReceiver", "ACTION_FORWARD_TO_CLOCK data=" + stringExtra);
                j.a(context, intent, stringExtra);
                break;
            case "com.samsung.sec.android.clockpackage.alarm.BEDTIME_ALARM_NOTIFICATION_CLEAR":
                A(context, true);
                break;
            case "com.samsung.sec.android.clockpackage.alarm.BEDTIME_ALARM_NOTIFICATION_CLEAR_AFTER_1HR":
                A(context, false);
                break;
            case "com.samsung.sec.android.clockpackage.alarm.ALARM_NOTIFICATION_CLEAR_SNOOZE_ALL_COVERSTATE":
                f.b(context);
                break;
            case "com.sec.android.app.clockpackage.alarm.FORWARD_TO_WATCH_REFRESH":
                h6.k.b(context, new h6.f().a());
                break;
            case "com.samsung.android.calendar.UPDATE_CHINA_HOLIDAY_DATA_REMINDER":
                E(context, str);
                break;
            case "com.sec.android.app.clockpackage.alarm.FORWARD_TO_WATCH_LAUNCH_PERMISSION":
                h6.k.b(context, new d().a());
                break;
            case "com.sec.android.app.clockpackage.alarm.REQUEST_SORT_ORDER_TYPE":
                h6.k.a(context);
                break;
            case "com.samsung.sec.android.clockpackage.alarm.ALARM_NOTIFICATION_DISMISS_COVERSTATE":
                z(intent, context, str);
                break;
            case "com.samsung.sec.android.clockpacakge.alarm.ALARM_EDIT_MESSAGE":
                F(intent, context);
                break;
            case "com.samsung.sec.android.clockpackage.alarm.ALARM_NOTIFICATION_DISMISS_ALL_COVERSTATE":
                y(context, intent);
                break;
            case "com.samsung.sec.android.clockpackage.alarm.ACTION_HANDLE_SMARTTHINGS":
                com.sec.android.app.clockpackage.alarm.model.m.g(context);
                break;
            case "com.sec.android.app.clockpackage.alarm.SYNC_WATCH_INFO":
                String stringExtra2 = intent.getStringExtra("watch_info_list");
                ArrayList arrayList = new ArrayList();
                try {
                    JSONArray jSONArray = new JSONArray(stringExtra2);
                    int length = jSONArray.length();
                    for (int i10 = 0; i10 < length; i10++) {
                        y yVarA = y.a(jSONArray.getString(i10));
                        if (yVarA != null) {
                            arrayList.add(yVarA);
                        }
                    }
                } catch (Exception e10) {
                    m.e("AlarmSecurityReceiver", "ACTION_SYNC_WATCH_INFO e=" + e10);
                }
                z.a(context.getApplicationContext(), arrayList);
                m.a("AlarmSecurityReceiver", "ACTION_SYNC_WATCH_INFO data=" + stringExtra2);
                break;
        }
    }

    private void I(Context context, Intent intent) {
        String stringExtra = intent.getStringExtra("save_msg");
        if (stringExtra != null) {
            Toast.makeText(context, stringExtra, 1).show();
        }
    }

    private void J(Context context, Intent intent, String str) {
        str.hashCode();
        switch (str) {
            case "com.samsung.sec.android.clockpackage.alarm.STK_SLEEP_TIME":
                com.sec.android.app.clockpackage.alarm.model.m.h(context, intent, 3);
                break;
            case "com.sec.android.app.clockpackage.alarm.SCHEDULE_BEDTIME_NOTIFY":
                h6.k.b(context, new h6.g().a());
                c cVar = new c();
                cVar.b0(intent);
                s.q(context, 1, cVar.f9025f, false);
                m.f("AlarmSecurityReceiver", "Notify Routine Bedtime=" + cVar);
                break;
            case "com.sec.android.clockpackage.SET_ALARM":
                i(context, intent);
                break;
            case "com.sec.android.app.clockpackage.alarm.REMOVE_PRE_DISMISSED_ALARMS":
                D(context);
                break;
            case "com.sec.android.clockpackage.EDIT_ALARM":
                g.H(context, intent.getIntExtra("listitemId", -1), -1, 0, "alarm_edit_direct");
                break;
            case "com.samsung.sec.android.clockpackage.alarm.UPCOMING_ALERT":
                e(context, intent);
                break;
            case "com.sec.android.clockpackage.DELETE_ALARM":
                B(context, intent);
                break;
            case "com.sec.android.app.clockpackage.intent.action.RESPONSE_BIXBY_ALARM":
                o6.a.b(context, intent, AlarmService.f9160r0, AlarmService.f9161s0);
                break;
            case "com.sec.android.app.clockpackage.alarm.SCHEDULE_WAKEUP_NOTIFY":
                c cVar2 = new c();
                cVar2.b0(intent);
                s.q(context, 2, cVar2.f9025f, false);
                if (!cVar2.P()) {
                    j6.c.C0(context, cVar2);
                }
                m.f("AlarmSecurityReceiver", "Notify Routine Wakeup=" + cVar2);
                break;
            case "com.samsung.sec.android.clockpackage.DIRECT_ALARM_STOP":
                C(context, intent);
                break;
            case "com.samsung.sec.android.clockpackage.alarm.UPCOMING_BIXBY_BRIEFING_ALERT":
                K(context, intent);
                break;
            case "com.sec.android.clockpackage.DIRECT_EDIT_ALARM":
                h(context, intent);
                break;
            case "com.samsung.sec.android.clockpackage.alarm.EXPLICIT_ALARM_ALERT":
                G(context, intent);
                break;
            case "com.samsung.sec.android.clockpackage.alarm.NOTIFY_ALARM_DIRECTSAVED":
                I(context, intent);
                break;
            case "com.sec.android.clockpackage.REQUEST_ALARM_BACKUPVERSION":
                m(context);
                break;
            case "com.sec.android.clockpackage.ADD_ALARM":
                x(context, intent);
                break;
            default:
                H(context, intent, str);
                break;
        }
    }

    private void K(Context context, Intent intent) {
        c cVar = new c();
        cVar.b0(intent);
        o6.a.c(context, cVar);
    }

    private void L(Context context, Intent intent) {
        c cVar = new c();
        StringBuilder[] sbArrR = g.r(context);
        n.c("AlarmSecurityReceiver", "DeviceState :" + ((Object) sbArrR[0]) + ((Object) sbArrR[1]));
        StringBuilder sb = new StringBuilder();
        sb.append("Dev_State_1 :");
        sb.append((Object) sbArrR[0]);
        i.a(context, "AlarmSecurityReceiver", sb.toString());
        i.a(context, "AlarmSecurityReceiver", "Dev_State_2 :" + ((Object) sbArrR[1]));
        cVar.b0(intent);
        m.a("AlarmSecurityReceiver", "item = " + cVar.toString());
        if (cVar.equals(f9134f)) {
            m.a("AlarmSecurityReceiver", "sPrevAlarm = " + f9134f.toString());
            m.g("AlarmSecurityReceiver", "EXPLICIT_ALARM_ALERT received twice for the same alarm.");
            i.a(context, "AlarmSecurityReceiver", "ALARM_ALERT ret twice rec");
            e.q(context, cVar);
            n.c("AlarmSecurityReceiver", "ALARM_ALERT ret twice rec");
            return;
        }
        M(cVar);
        f.f(context, cVar.f9025f);
        if (cVar.B() && cVar.Q()) {
            m.f("AlarmSecurityReceiver", "Notify Routine Wakeup EXPLICIT");
            s.q(context, 2, cVar.f9025f, false);
        }
        if (g.f(context)) {
            a(context, cVar);
            i.a(context, "AlarmSecurityReceiver", "ALARM_ALERT ret doNotAllow");
            n.c("AlarmSecurityReceiver", "ALARM_ALERT ret doNotAllow");
            return;
        }
        n.c("AlarmSecurityReceiver", cVar.n1());
        if (Feature.a0()) {
            if (!Feature.k(context, new Intent("com.sec.android.intent.calendar.setting")) && e0.P0(context)) {
                f.C(context);
            } else if (cVar.a0() && !g.B(context)) {
                f.y(context);
            }
        }
        u(context, cVar, intent);
        g.O(context, intent);
    }

    public static void M(c cVar) {
        f9134f = cVar;
    }

    private void N(Context context, int i10) {
        Intent intent;
        Intent intent2;
        c cVar = new c();
        com.sec.android.app.clockpackage.alarm.receiver.b bVar = f9132d;
        if (bVar == null || (intent2 = bVar.f9145b) == null) {
            com.sec.android.app.clockpackage.alarm.receiver.b bVar2 = f9133e;
            if (bVar2 != null && (intent = bVar2.f9145b) != null) {
                cVar.b0(intent);
            }
        } else {
            cVar.b0(intent2);
        }
        m.g("AlarmSecurityReceiver", "id = " + i10 + " mItem.mId = " + cVar.f9025f);
        if (i10 == cVar.f9025f) {
            f.o().a(context, 268439552);
            v();
        }
    }

    private void O(Context context, Intent intent, c cVar) {
        m.g("AlarmSecurityReceiver", "waitForCallDismissOrAnswer");
        v();
        if (e0.N(context)) {
            if (f9133e == null || f9132d == null) {
                f9132d = new com.sec.android.app.clockpackage.alarm.receiver.b(cVar, this);
                f9133e = new com.sec.android.app.clockpackage.alarm.receiver.b(cVar, this);
            }
            com.sec.android.app.clockpackage.alarm.receiver.b bVar = f9133e;
            bVar.f9144a = 1;
            bVar.f9145b = intent;
            bVar.f9146c = context;
            d(context).registerTelephonyCallback(context.getMainExecutor(), f9133e);
        } else if (f9132d == null) {
            f9132d = new com.sec.android.app.clockpackage.alarm.receiver.b(cVar, this);
        }
        com.sec.android.app.clockpackage.alarm.receiver.b bVar2 = f9132d;
        bVar2.f9144a = 1;
        bVar2.f9145b = intent;
        bVar2.f9146c = context;
        d(context).registerTelephonyCallback(context.getMainExecutor(), f9132d);
    }

    private void t(Context context) {
        int i10 = Settings.System.getInt(context.getContentResolver(), "alertoncall_mode", 1);
        m.a("AlarmSecurityReceiver", "beepSound mAlertMode = " + i10);
        if (i10 != 1) {
            return;
        }
        com.sec.android.app.clockpackage.alarm.model.f fVar = new com.sec.android.app.clockpackage.alarm.model.f(context, Alarm.PLAYERTYPES.RINGTONE_PLAYER);
        fVar.w(5);
        fVar.U();
        this.f9137c.d();
        this.f9137c.a(context, "AlarmSecurityReceiver", 500);
        this.f9136b.postDelayed(new b(), 500L);
    }

    private void u(Context context, c cVar, Intent intent) {
        int i10;
        int iC = c(context, cVar, intent.getAction());
        if (iC != 1) {
            String str = "Notification type = " + iC;
            i.a(context, "AlarmSecurityReceiver", str);
            n.c("AlarmSecurityReceiver", str);
        }
        boolean zQ0 = e0.Q0(context);
        if (iC == 1) {
            if (AlarmProvider.b(context)) {
                b(context, intent);
                i.a(context, "AlarmSecurityReceiver", "ALARM_ALERT ECBM");
                n.c("AlarmSecurityReceiver", "ALARM_ALERT ECBM");
            } else if (!e0.X(context) || zQ0) {
                if (e0.Q0(context)) {
                    i.a(context, "AlarmSecurityReceiver", "ALARM_ALERT BEEP VIDEO_CALL");
                    n.c("AlarmSecurityReceiver", "ALARM_ALERT BEEP VIDEO_CALL");
                    t(context);
                }
                k6.e.a(context, intent);
            } else {
                com.sec.android.app.clockpackage.common.util.b.f9839g = cVar.f9028i;
                if (!e0.v0(context)) {
                    i.a(context, "AlarmSecurityReceiver", "ALARM_ALERT BEEP");
                    n.c("AlarmSecurityReceiver", "ALARM_ALERT BEEP");
                    t(context);
                }
                if (e0.B(context)) {
                    r(context, cVar);
                    g.b0(false);
                    O(context, intent, cVar);
                } else {
                    k6.e.a(context, intent);
                }
            }
            e.q(context, cVar);
            return;
        }
        if (iC == 2) {
            e.q(context, cVar);
            c cVarD = j6.c.D(context, cVar.f9025f);
            if (cVarD != null) {
                if (cVarD.G() || (i10 = cVarD.f9026g) == 0) {
                    f.z(context, cVar);
                    return;
                } else {
                    if (i10 == 2) {
                        f.A(context, cVar, n6.a.f14244b, n6.a.f14245c);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (iC == 0) {
            String str2 = "ALARM_ALERT is ignored: " + cVar.f9025f;
            n.c("AlarmSecurityReceiver", str2);
            m.f("AlarmSecurityReceiver", str2 + cVar.toString());
        }
    }

    private int w(Context context, Intent intent, int i10) {
        if (j6.c.F(context) >= 100) {
            g.e0(context);
            m.g("AlarmSecurityReceiver", "JavaE : ACTION_ADD_ALARM / Alarm Max Size / mSVoiceReqId=" + i10);
            return -2;
        }
        int iF = f(context, intent);
        m.g("AlarmSecurityReceiver", "JavaE : ACTION_ADD_ALARM /launchDirectAddAlarm() result = " + iF + "/mSVoiceReqId=" + i10);
        return iF;
    }

    private void x(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("svoice_req_id", -1);
        l(context, intExtra, w(context, intent, intExtra));
    }

    private void y(Context context, Intent intent) {
        String action = intent.getAction();
        boolean booleanExtra = intent.getBooleanExtra("com.samsung.sec.android.clockpackage.alarm.ALARM_DISMISS_ALL", false);
        m.g("AlarmSecurityReceiver", "dismiss all" + booleanExtra);
        com.sec.android.app.clockpackage.common.util.b.n0("310", "3093");
        f.x(context, false);
        if (booleanExtra) {
            int[] intArrayExtra = intent.getIntArrayExtra("com.samsung.sec.android.clockpackage.alarm.ALARM_DATA");
            int length = intArrayExtra != null ? intArrayExtra.length : 0;
            for (int i10 = 0; i10 < length; i10++) {
                c cVarD = j6.c.D(context, intArrayExtra[i10]);
                if (cVarD != null) {
                    j6.c.A(context, cVarD, action);
                }
            }
        }
    }

    private void z(Intent intent, Context context, String str) {
        c cVar = new c();
        cVar.b0(intent);
        j6.c.A(context, cVar, str);
        com.sec.android.app.clockpackage.common.util.b.n0("309", "3091");
    }

    @Override // com.sec.android.app.clockpackage.alarm.receiver.a, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action;
        if (intent == null || (action = intent.getAction()) == null) {
            return;
        }
        w wVar = this.f9137c;
        if (wVar != null) {
            wVar.b(context, "AlarmSecurityReceiver", 5000);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("onReceive() : action = ");
        sb.append(action.contains(".") ? action.substring(action.lastIndexOf(46)) : action);
        m.a("AlarmSecurityReceiver", sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("onReceive() : action = ");
        sb2.append(action.contains(".") ? action.substring(action.lastIndexOf(46)) : action);
        i.a(context, "AlarmSecurityReceiver", sb2.toString());
        J(context, intent, action);
        this.f9135a.postDelayed(new a(), 5000L);
    }

    protected void v() {
        Context context;
        if (f9132d != null) {
            m.g("AlarmSecurityReceiver", "destroyListener if (mCallPendingAlarmListener != null) {");
            d(f9132d.f9146c).unregisterTelephonyCallback(f9132d);
            com.sec.android.app.clockpackage.alarm.receiver.b bVar = f9132d;
            bVar.f9145b = null;
            bVar.f9146c = null;
        }
        f9132d = null;
        com.sec.android.app.clockpackage.alarm.receiver.b bVar2 = f9133e;
        if (bVar2 != null && (context = bVar2.f9146c) != null && e0.N(context)) {
            d(f9133e.f9146c).unregisterTelephonyCallback(f9133e);
            com.sec.android.app.clockpackage.alarm.receiver.b bVar3 = f9133e;
            bVar3.f9145b = null;
            bVar3.f9146c = null;
        }
        f9133e = null;
    }
}
