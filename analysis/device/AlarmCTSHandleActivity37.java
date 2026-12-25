package com.sec.android.app.clockpackage.alarm.ui.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import androidx.room.f1;
import com.samsung.android.weather.api.entity.type.IndexType;
import com.sec.android.app.clockpackage.alarm.model.Alarm;
import com.sec.android.app.clockpackage.alarm.model.AlarmItem;
import com.sec.android.app.clockpackage.alarm.model.AlarmItemBase;
import com.sec.android.app.clockpackage.alarm.model.AlarmProvider;
import com.sec.android.app.clockpackage.alarm.model.AlarmRingtoneManager;
import com.sec.android.app.clockpackage.alarm.model.AlarmVariable;
import com.sec.android.app.clockpackage.alarm.repo.AlarmMainDbRepo;
import com.sec.android.app.clockpackage.alarm.repo.AlarmMainDbRepoHelper;
import com.sec.android.app.clockpackage.alarm.repo.AlarmManagerUtil;
import com.sec.android.app.clockpackage.alarm.utils.AlarmUtilBase;
import com.sec.android.app.clockpackage.alarmbackground.model.SelectedAlarmBgPreferenceManager;
import com.sec.android.app.clockpackage.common.activity.ClockActivity;
import com.sec.android.app.clockpackage.common.util.ClockUtilsBaseExtended;
import com.sec.android.app.clockpackage.common.util.Const;
import com.sec.android.app.clockpackage.common.util.CtsVoiceController;
import com.sec.android.app.clockpackage.common.util.Feature;
import com.sec.android.app.clockpackage.common.util.Log;
import com.sec.android.app.clockpackage.common.util.PermissionUtils;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 (2\u00020\u00012\u00020\u0002:\u0001(B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\tJ\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u001f\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u0019\u0010\u0019\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010!\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00102\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010&\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/sec/android/app/clockpackage/alarm/ui/activity/AlarmCTSHandleActivity;", "Landroid/app/Activity;", "Lcom/sec/android/app/clockpackage/alarm/model/AlarmVariable;", "<init>", "()V", "Landroid/content/Intent;", "intent", "Lel/s;", "handleSetAlarm", "(Landroid/content/Intent;)V", "setAlarm", "Lcom/sec/android/app/clockpackage/alarm/model/AlarmRingtoneManager;", "alarmRingtoneManager", "setAlarmSoundUri", "(Lcom/sec/android/app/clockpackage/alarm/model/AlarmRingtoneManager;Landroid/content/Intent;)V", "setSoundMode", "", "curDay", "setAlarmRepeatType", "(Landroid/content/Intent;I)V", "enableNextAlert", "handleShowAlarms", "handleShowAlarmsDelete", "Landroid/os/Bundle;", "icicle", "onCreate", "(Landroid/os/Bundle;)V", "requestCode", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "Lcom/sec/android/app/clockpackage/alarm/model/AlarmItem;", "mItem", "Lcom/sec/android/app/clockpackage/alarm/model/AlarmItem;", "intentSetAlarmSave", "Landroid/content/Intent;", "Companion", "alarm_GLOBALRelease"}, k = 1, mv = {2, 2, 0}, xi = IndexType.PRECIPITATION_AMOUNT_NIGHT)
public final class AlarmCTSHandleActivity extends Activity implements AlarmVariable {
    private static final String TAG = "AlarmCTSHandleActivity";
    private Intent intentSetAlarmSave;
    private final AlarmItem mItem = new AlarmItem();

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/sec/android/app/clockpackage/alarm/ui/activity/AlarmCTSHandleActivity$Companion;", "", "<init>", "()V", "TAG", "", "alarmMainClass", "Ljava/lang/Class;", "getAlarmMainClass", "()Ljava/lang/Class;", "alarm_GLOBALRelease"}, k = 1, mv = {2, 2, 0}, xi = IndexType.PRECIPITATION_AMOUNT_NIGHT)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Class<?> getAlarmMainClass() {
            try {
                AlarmWidgetListActivity.Companion companion = AlarmWidgetListActivity.INSTANCE;
                return AlarmWidgetListActivity.class;
            } catch (ClassNotFoundException unused) {
                Log.secE(AlarmCTSHandleActivity.TAG, "getAlarmMainClass ClassNotFoundException");
                return ClockActivity.class;
            }
        }

        private Companion() {
        }
    }

    private final void enableNextAlert() {
        long jUpdate;
        AlarmMainDbRepo.Companion companion = AlarmMainDbRepo.INSTANCE;
        Context applicationContext = getApplicationContext();
        kotlin.jvm.internal.l.d(applicationContext, "getApplicationContext(...)");
        int iCheckDuplicationAlarm$default = AlarmMainDbRepo.Companion.checkDuplicationAlarm$default(companion, applicationContext, this.mItem, false, false, 12, null);
        if (iCheckDuplicationAlarm$default == -1) {
            AlarmItemBase.generateUUId$default(this.mItem, false, 1, null);
            AlarmItem alarmItem = this.mItem;
            Context applicationContext2 = getApplicationContext();
            kotlin.jvm.internal.l.d(applicationContext2, "getApplicationContext(...)");
            alarmItem.mAlarmBgCategory = SelectedAlarmBgPreferenceManager.getAlarmBgCategory(applicationContext2);
            AlarmItem alarmItem2 = this.mItem;
            Context applicationContext3 = getApplicationContext();
            kotlin.jvm.internal.l.d(applicationContext3, "getApplicationContext(...)");
            alarmItem2.mAlarmBgId = SelectedAlarmBgPreferenceManager.getAlarmBgId(applicationContext3, false);
            AlarmItem alarmItem3 = this.mItem;
            Context applicationContext4 = getApplicationContext();
            kotlin.jvm.internal.l.d(applicationContext4, "getApplicationContext(...)");
            alarmItem3.mAlarmBgLayoutId = SelectedAlarmBgPreferenceManager.getAlarmBgLayoutId(applicationContext4);
            jUpdate = AlarmProvider.INSTANCE.getId(getApplicationContext().getContentResolver().insert(AlarmProvider.CONTENT_URI, this.mItem.getContentValues()));
        } else {
            jUpdate = getApplicationContext().getContentResolver().update(AlarmProvider.CONTENT_URI, this.mItem.getContentValues(), q0.d0.i("_id = ", iCheckDuplicationAlarm$default), null);
        }
        if (jUpdate > 0) {
            AlarmManagerUtil.enableNextAlert(this);
            AlarmUtilBase.Companion companion2 = AlarmUtilBase.INSTANCE;
            Context applicationContext5 = getApplicationContext();
            kotlin.jvm.internal.l.d(applicationContext5, "getApplicationContext(...)");
            companion2.sendAlarmDeleteModeUpdate(applicationContext5);
        }
    }

    private final void handleSetAlarm(Intent intent) {
        List<ResolveInfo> listQueryIntentActivities;
        Log.secD(TAG, "handleSetAlarm()");
        int intExtra = intent.getIntExtra("android.intent.extra.alarm.HOUR", -1);
        int intExtra2 = intent.hasExtra("android.intent.extra.alarm.MINUTES") ? intent.getIntExtra("android.intent.extra.alarm.MINUTES", -1) : 0;
        if (intExtra >= 0 && intExtra <= 23 && intExtra2 >= 0 && intExtra2 <= 59) {
            setAlarm(intent);
            return;
        }
        Log.secD(TAG, "call createAlarmIntent  hour = " + intExtra + " minutes " + intExtra2);
        Intent intent2 = new Intent();
        intent2.setClass(this, AlarmEditActivity.class);
        intent2.setType(Alarm.ALARM_CREATE);
        intent2.putExtra("widgetId", -1);
        PackageManager packageManager = getApplicationContext().getPackageManager();
        if (packageManager == null || (listQueryIntentActivities = packageManager.queryIntentActivities(intent2, 0)) == null || !(!listQueryIntentActivities.isEmpty())) {
            Log.secD(TAG, "Activity Not Found !");
        } else {
            startActivity(intent2);
            CtsVoiceController.INSTANCE.getController().notifyVoiceFailure(this, "Invalid time");
        }
        finish();
    }

    private final void handleShowAlarms() {
        Log.secD(TAG, "handleShowAlarms()");
        Intent intent = new Intent(this, (Class<?>) INSTANCE.getAlarmMainClass());
        intent.putExtra("AlarmLaunchMode", 3);
        startActivity(intent);
        finish();
    }

    private final void handleShowAlarmsDelete() {
        Companion companion = INSTANCE;
        Log.secD(TAG, "handleShowAlarms() " + companion.getAlarmMainClass());
        Intent intent = new Intent(this, (Class<?>) companion.getAlarmMainClass());
        intent.putExtra("AlarmLaunchMode", 3);
        intent.putExtra("AlarmDeleteMode", true);
        startActivity(intent);
        finish();
    }

    private final void setAlarm(Intent intent) {
        Log.secD(TAG, "setAlarm()");
        boolean booleanExtra = intent.getBooleanExtra("android.intent.extra.alarm.SKIP_UI", false);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        boolean booleanExtra2 = intent.getBooleanExtra("android.intent.extra.alarm.VIBRATE", this.mItem.mAlarmSoundType == 2 && Feature.isSupportVibration(getApplicationContext()));
        int intExtra = intent.getIntExtra("android.intent.extra.alarm.HOUR", calendar.get(11));
        int intExtra2 = intent.getIntExtra("android.intent.extra.alarm.MINUTES", calendar.get(12));
        String stringExtra = intent.getStringExtra("android.intent.extra.alarm.MESSAGE");
        this.mItem.setCreateTime();
        if (stringExtra != null && stringExtra.length() != 0) {
            if (stringExtra.length() > 40) {
                AlarmItem alarmItem = this.mItem;
                String strSubstring = stringExtra.substring(0, 40);
                kotlin.jvm.internal.l.d(strSubstring, "substring(...)");
                alarmItem.mAlarmName = strSubstring;
            } else {
                this.mItem.mAlarmName = stringExtra;
            }
        }
        AlarmItem alarmItem2 = this.mItem;
        alarmItem2.mAlarmTime = (intExtra * 100) + intExtra2;
        alarmItem2.mAlarmAlertTime = alarmItem2.mCreateTime;
        if (booleanExtra2 && Feature.isSupportVibration(getApplicationContext())) {
            this.mItem.mAlarmSoundType = 2;
        } else {
            this.mItem.mAlarmSoundType = 0;
        }
        Log.secD(TAG, "setAlarm() vibrate = " + booleanExtra2 + ", mAlarmSoundType = " + this.mItem.mAlarmSoundType);
        setSoundMode();
        AlarmItem alarmItem3 = this.mItem;
        alarmItem3.mSnoozeDoneCount = 0;
        alarmItem3.mActivate = 1;
        Context applicationContext = getApplicationContext();
        kotlin.jvm.internal.l.d(applicationContext, "getApplicationContext(...)");
        AlarmRingtoneManager alarmRingtoneManager = new AlarmRingtoneManager(applicationContext);
        setAlarmSoundUri(alarmRingtoneManager, intent);
        com.sec.android.app.clockpackage.alarm.model.g.D("mItem.mSoundUri :", this.mItem.mSoundUri, TAG);
        AlarmItem alarmItem4 = this.mItem;
        alarmItem4.mAlarmSoundTone = alarmRingtoneManager.getRingtoneIndex(alarmItem4.mSoundUri);
        calendar.set(11, intExtra);
        calendar.set(12, intExtra2);
        calendar.set(13, 0);
        calendar.set(14, 0);
        if (calendar.getTimeInMillis() < this.mItem.mCreateTime) {
            calendar.add(7, 1);
        }
        setAlarmRepeatType(intent, calendar.get(7));
        AlarmItem alarmItem5 = this.mItem;
        Context applicationContext2 = getApplicationContext();
        kotlin.jvm.internal.l.d(applicationContext2, "getApplicationContext(...)");
        AlarmItem.calculateFirstAlertTime$default(alarmItem5, applicationContext2, 0L, 2, null);
        AlarmUtilBase.Companion companion = AlarmUtilBase.INSTANCE;
        Context applicationContext3 = getApplicationContext();
        kotlin.jvm.internal.l.d(applicationContext3, "getApplicationContext(...)");
        if (AlarmUtilBase.Companion.checkSameAlarm$default(companion, applicationContext3, this.mItem, false, false, 12, null) == -1) {
            enableNextAlert();
            if (!booleanExtra) {
                handleShowAlarms();
            }
            CtsVoiceController.INSTANCE.getController().notifyVoiceSuccess(this, "Alarm is set");
            finish();
            return;
        }
        Log.secD(TAG, "Exist same alarm, do not insert/update db");
        Context applicationContext4 = getApplicationContext();
        kotlin.jvm.internal.l.d(applicationContext4, "getApplicationContext(...)");
        companion.sendAlarmDeleteModeUpdate(applicationContext4);
        CtsVoiceController.INSTANCE.getController().notifyVoiceSuccess(this, "Alarm is set");
        finish();
    }

    private final void setAlarmRepeatType(Intent intent, int curDay) {
        Stream<Integer> stream;
        Stream<Integer> streamFilter;
        ArrayList<Integer> integerArrayListExtra = intent.getIntegerArrayListExtra("android.intent.extra.alarm.DAYS");
        ArrayList arrayList = (integerArrayListExtra == null || (stream = integerArrayListExtra.stream()) == null || (streamFilter = stream.filter(new ak.d(new f1(15), 5))) == null) ? null : (ArrayList) streamFilter.collect(Collectors.toCollection(new e(0)));
        if (arrayList == null || arrayList.isEmpty()) {
            AlarmItem alarmItem = this.mItem;
            alarmItem.mRepeatType |= (1 << ((8 - curDay) * 4)) & (-16);
            alarmItem.setOneTimeAlarm();
            return;
        }
        int[] iArr = new int[arrayList.size()];
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = arrayList.get(i10);
            kotlin.jvm.internal.l.d(obj, "get(...)");
            int iIntValue = ((Number) obj).intValue();
            iArr[i10] = iIntValue;
            AlarmItem alarmItem2 = this.mItem;
            alarmItem2.mRepeatType = ((1 << ((8 - iIntValue) * 4)) & (-16)) | alarmItem2.mRepeatType;
        }
        this.mItem.setWeeklyAlarm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setAlarmRepeatType$lambda$0(int i10) {
        return 1 <= i10 && i10 < 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setAlarmRepeatType$lambda$1(sl.k kVar, Object obj) {
        return ((Boolean) kVar.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList setAlarmRepeatType$lambda$2() {
        return new ArrayList();
    }

    private final void setAlarmSoundUri(AlarmRingtoneManager alarmRingtoneManager, Intent intent) {
        AlarmItem alarmItem = this.mItem;
        Context applicationContext = getApplicationContext();
        kotlin.jvm.internal.l.d(applicationContext, "getApplicationContext(...)");
        alarmItem.mSoundUri = alarmRingtoneManager.getAlarmTonePreference(applicationContext);
        String stringExtra = intent.getStringExtra("android.intent.extra.alarm.RINGTONE");
        if (stringExtra != null) {
            if ("silent".equals(stringExtra) || stringExtra.length() == 0) {
                this.mItem.setMasterSoundOn(false);
                return;
            }
            Uri uri = Uri.parse(stringExtra);
            if (kotlin.jvm.internal.l.a(uri != null ? uri.getHost() : null, "media") && !PermissionUtils.hasPermissionExternalStorage(getBaseContext())) {
                PermissionUtils.INSTANCE.requestPermissions(this, 1);
                this.intentSetAlarmSave = intent;
                CtsVoiceController.INSTANCE.getController().notifyVoiceFailure(this, "Alarm media permission error");
            } else {
                ClockUtilsBaseExtended.Companion companion = ClockUtilsBaseExtended.INSTANCE;
                Context applicationContext2 = getApplicationContext();
                kotlin.jvm.internal.l.d(applicationContext2, "getApplicationContext(...)");
                Uri musicLibraryRingtone = companion.setMusicLibraryRingtone(uri, applicationContext2, 4);
                this.mItem.mSoundUri = musicLibraryRingtone != null ? musicLibraryRingtone.toString() : null;
            }
        }
    }

    private final void setSoundMode() {
        boolean zIsSupportBixbyBriefingMenu = Feature.isSupportBixbyBriefingMenu(getApplicationContext());
        boolean zIsSupportSpotifyAlarm = Feature.isSupportSpotifyAlarm();
        SharedPreferences sharedPreferences = getSharedPreferences(Const.CLOCK_LASTALARM_PREF, 0);
        int i10 = sharedPreferences.getInt("alarm_last", 0);
        if (zIsSupportBixbyBriefingMenu && (i10 == 1 || i10 == 2)) {
            this.mItem.setSoundModeNewBixby();
            return;
        }
        if (zIsSupportSpotifyAlarm && i10 == 3) {
            this.mItem.setSoundModeSpotify();
            this.mItem.mSpotifyMusicPath = sharedPreferences.getString("alarm_spotify_path", "");
            com.sec.android.app.clockpackage.alarm.model.g.D("setting spotify", this.mItem.mSpotifyMusicPath, TAG);
            return;
        }
        if (i10 == 4) {
            this.mItem.setSoundModeAlarmBg();
        } else {
            this.mItem.setSoundModeAlarmTone();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Activity
    public void onCreate(Bundle icicle) {
        String strSubstring;
        try {
            super.onCreate(icicle);
            Log.secD(TAG, "onCreate()");
            Intent intent = getIntent();
            CtsVoiceController.Companion companion = CtsVoiceController.INSTANCE;
            CtsVoiceController controller = companion.getController();
            Context applicationContext = getApplicationContext();
            kotlin.jvm.internal.l.d(applicationContext, "getApplicationContext(...)");
            controller.setContext(applicationContext);
            if ((intent != null ? intent.getAction() : null) != null) {
                String action = intent.getAction();
                if (action == null || !go.i.x0(action, ".", false)) {
                    strSubstring = action;
                } else {
                    strSubstring = action.substring(go.i.J0(action, '.', 0, 6));
                    kotlin.jvm.internal.l.d(strSubstring, "substring(...)");
                }
                Log.d(TAG, "onCreate() : action = " + strSubstring);
                if (action != null) {
                    switch (action.hashCode()) {
                        case -805737507:
                            if (action.equals("android.intent.action.SNOOZE_ALARM")) {
                                if (!Alarm.isStopAlarmAlert) {
                                    Intent intent2 = new Intent();
                                    intent2.setAction(Alarm.ACTION_ALARM_SNOOZE);
                                    getApplicationContext().sendBroadcast(intent2);
                                    companion.getController().notifyVoiceSuccess(this, "alarm snoozed");
                                } else {
                                    handleShowAlarms();
                                    companion.getController().notifyVoiceFailure(this, "No firing alarms");
                                }
                            }
                            break;
                        case 128174967:
                            if (action.equals("android.intent.action.DISMISS_ALARM")) {
                                Context applicationContext2 = getApplicationContext();
                                kotlin.jvm.internal.l.d(applicationContext2, "getApplicationContext(...)");
                                if (AlarmMainDbRepoHelper.getAlarmCount(applicationContext2) <= 0) {
                                    handleShowAlarms();
                                    companion.getController().notifyVoiceFailure(this, "No scheduled alarms");
                                } else {
                                    String str = "Pick which alarm to dismiss";
                                    if (Alarm.isStopAlarmAlert) {
                                        handleShowAlarmsDelete();
                                    } else {
                                        str = "alarm dismissed";
                                        Intent intent3 = new Intent();
                                        intent3.setAction(Alarm.ACTION_ALARM_STOP_ALERT);
                                        getApplicationContext().sendBroadcast(intent3);
                                    }
                                    companion.getController().notifyVoiceSuccess(this, str);
                                }
                            }
                            break;
                        case 252113103:
                            if (action.equals("android.intent.action.SET_ALARM")) {
                                handleSetAlarm(intent);
                                return;
                            }
                            break;
                        case 1112785375:
                            if (action.equals("android.intent.action.SHOW_ALARMS")) {
                                handleShowAlarms();
                            }
                            break;
                    }
                }
            }
            finish();
        } catch (Throwable th2) {
            finish();
            throw th2;
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.l.e(permissions, "permissions");
        kotlin.jvm.internal.l.e(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode != 1) {
            finish();
            return;
        }
        if ((grantResults.length == 0) || grantResults[0] != 0) {
            finish();
            return;
        }
        Intent intent = this.intentSetAlarmSave;
        if (intent != null) {
            try {
                setAlarm(intent);
            } catch (Exception unused) {
                finish();
            }
        }
    }
}
