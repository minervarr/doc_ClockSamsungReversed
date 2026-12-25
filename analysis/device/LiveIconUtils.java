package android.content.om.appicon;

import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageItemInfo;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class LiveIconUtils {
    private static final List<String> sLiveIconAllowed = Arrays.asList("com.sec.android.app.clockpackage", "com.samsung.android.calendar", "com.samsung.android.smartsuggestions.feature.aisuggestion.ui.activity.SuggestionUiActivity", "com.sec.android.daemonapp");

    public static boolean supportLiveIcon(ApplicationInfo applicationInfo) {
        return applicationInfo != null && sLiveIconAllowed.contains(applicationInfo.packageName) && applicationInfo.isSignedWithPlatformKey();
    }

    public static boolean supportLiveIcon(PackageItemInfo packageItemInfo, ApplicationInfo applicationInfo) {
        if (packageItemInfo instanceof ActivityInfo) {
            return sLiveIconAllowed.contains(packageItemInfo.name) && packageItemInfo.getApplicationInfo().isSignedWithPlatformKey();
        }
        return sLiveIconAllowed.contains(applicationInfo.packageName) && applicationInfo.isSignedWithPlatformKey();
    }
}
