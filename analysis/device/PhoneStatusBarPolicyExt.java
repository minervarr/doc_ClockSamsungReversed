package com.android.systemui.statusbar.phone;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Handler;
import android.util.Log;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl;
import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl$$ExternalSyntheticLambda2;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.LocationController;
import com.android.systemui.util.DeviceState;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: qb/114515143 0f5555cc64860a8f12c93e58ead9e8b87b885d3892e9682556db01d5e53655ce */
/* JADX INFO: loaded from: classes3.dex */
public final class PhoneStatusBarPolicyExt {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final String SLOT_NAME_ALARM_CLOCK;
    public final String SLOT_NAME_LOCATION;
    public final Lazy alarmManager;
    public final SamsungCastIconController castIconController;
    public final Lazy configController;
    public final StatusBarIconController iconController;
    public boolean isDoneCurrentUserSetup;
    public boolean isTimeToEnsureLocationIconDisplay;
    public final LocationController locationController;
    public final Handler mainHandler;
    public final PhoneStatusBarPolicyExt$turnOffTimeToEnsureLocationIconDisplay$1 turnOffTimeToEnsureLocationIconDisplay = new Runnable() { // from class: com.android.systemui.statusbar.phone.PhoneStatusBarPolicyExt$turnOffTimeToEnsureLocationIconDisplay$1
        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.isTimeToEnsureLocationIconDisplay = false;
        }
    };
    public final PhoneStatusBarPolicyExt$removeLocationIconRunnable$1 removeLocationIconRunnable = new PhoneStatusBarPolicyExt$removeLocationIconRunnable$1(this);
    public final PhoneStatusBarPolicyExt$configurationListener$1 configurationListener = new ConfigurationController.ConfigurationListener() { // from class: com.android.systemui.statusbar.phone.PhoneStatusBarPolicyExt$configurationListener$1
        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            if (DeviceState.isTestModeIndicatorGarden()) {
                final PhoneStatusBarPolicyExt phoneStatusBarPolicyExt = this.this$0;
                phoneStatusBarPolicyExt.mainHandler.post(new Runnable() { // from class: com.android.systemui.statusbar.phone.PhoneStatusBarPolicyExt$configurationListener$1$onConfigChanged$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        StatusBarIconControllerImpl statusBarIconControllerImpl = (StatusBarIconControllerImpl) phoneStatusBarPolicyExt.iconController;
                        List list = statusBarIconControllerImpl.mStatusBarIconList.mViewOnlySlots;
                        StatusBarIconControllerImpl$$ExternalSyntheticLambda2 statusBarIconControllerImpl$$ExternalSyntheticLambda2 = new StatusBarIconControllerImpl$$ExternalSyntheticLambda2();
                        statusBarIconControllerImpl$$ExternalSyntheticLambda2.f$0 = statusBarIconControllerImpl;
                        VarHandle.storeStoreFence();
                        list.forEach(statusBarIconControllerImpl$$ExternalSyntheticLambda2);
                    }
                });
            }
        }
    };
    public final PhoneStatusBarPolicyExt$updateAlarmIconRunnable$1 updateAlarmIconRunnable = new Runnable() { // from class: com.android.systemui.statusbar.phone.PhoneStatusBarPolicyExt$updateAlarmIconRunnable$1
        @Override // java.lang.Runnable
        public final void run() {
            boolean zAnyMatch;
            Log.d("PhoneStatusBarPolicyExt", "updateAlarmIcon");
            List nextAlarmClocks = ((AlarmManager) this.this$0.alarmManager.get()).getNextAlarmClocks(-2);
            boolean z = false;
            if (nextAlarmClocks == null || nextAlarmClocks.isEmpty()) {
                zAnyMatch = false;
            } else {
                Stream stream = nextAlarmClocks.stream();
                final PhoneStatusBarPolicyExt phoneStatusBarPolicyExt = this.this$0;
                zAnyMatch = stream.anyMatch(new Predicate() { // from class: com.android.systemui.statusbar.phone.PhoneStatusBarPolicyExt$updateAlarmIconRunnable$1.1
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        boolean zEquals;
                        AlarmManager.AlarmClockInfo alarmClockInfo = (AlarmManager.AlarmClockInfo) obj;
                        alarmClockInfo.getClass();
                        PendingIntent showIntent = alarmClockInfo.getShowIntent();
                        if (showIntent != null) {
                            PhoneStatusBarPolicyExt phoneStatusBarPolicyExt2 = phoneStatusBarPolicyExt;
                            int i = PhoneStatusBarPolicyExt.$r8$clinit;
                            phoneStatusBarPolicyExt2.getClass();
                            String creatorPackage = showIntent.getCreatorPackage();
                            if ("com.sec.android.app.clockpackage".equals(creatorPackage)) {
                                Intent intent = showIntent.getIntent();
                                zEquals = intent != null ? !intent.getBooleanExtra("dontShowAlarmIcon", false) : true;
                            } else {
                                zEquals = "com.google.android.deskclock".equals(creatorPackage);
                            }
                            if (zEquals) {
                                return true;
                            }
                        }
                        return false;
                    }
                });
            }
            PhoneStatusBarPolicyExt phoneStatusBarPolicyExt2 = this.this$0;
            StatusBarIconController statusBarIconController = phoneStatusBarPolicyExt2.iconController;
            String str = phoneStatusBarPolicyExt2.SLOT_NAME_ALARM_CLOCK;
            if (phoneStatusBarPolicyExt2.isDoneCurrentUserSetup && zAnyMatch) {
                z = true;
            }
            ((StatusBarIconControllerImpl) statusBarIconController).setIconVisibility(str, z);
        }
    };

    /* JADX INFO: compiled from: qb/114515143 0f5555cc64860a8f12c93e58ead9e8b87b885d3892e9682556db01d5e53655ce */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(null);
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [com.android.systemui.statusbar.phone.PhoneStatusBarPolicyExt$turnOffTimeToEnsureLocationIconDisplay$1] */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.android.systemui.statusbar.phone.PhoneStatusBarPolicyExt$configurationListener$1] */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.android.systemui.statusbar.phone.PhoneStatusBarPolicyExt$updateAlarmIconRunnable$1] */
    public PhoneStatusBarPolicyExt(Handler handler, Resources resources, LocationController locationController, StatusBarIconController statusBarIconController, SamsungCastIconController samsungCastIconController, Lazy lazy, Lazy lazy2) {
        this.mainHandler = handler;
        this.locationController = locationController;
        this.iconController = statusBarIconController;
        this.castIconController = samsungCastIconController;
        this.alarmManager = lazy;
        this.configController = lazy2;
        this.SLOT_NAME_LOCATION = resources.getString(17043412);
        this.SLOT_NAME_ALARM_CLOCK = resources.getString(17043390);
    }
}
