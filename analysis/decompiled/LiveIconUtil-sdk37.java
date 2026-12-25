package com.sec.android.app.clockpackage.common.util;

import android.R;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import com.samsung.android.weather.api.entity.type.IndexType;
import com.sec.android.app.clockpackage.alarm.model.Alarm;
import com.sec.android.app.clockpackage.commonalert.util.Alert;
import java.util.Calendar;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0014\bÇ\u0002\u0018\u00002\u00020\u0001:\u00012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ=\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J+\u0010\u0019\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0016\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010 \u001a\u00020\u001f2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u0010H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\u001b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020\u001b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010%R\u0014\u0010'\u001a\u00020\u001b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010%R\u0014\u0010(\u001a\u00020\u001b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010%R\u0014\u0010)\u001a\u00020\u001b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010%R\u0014\u0010*\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010,\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010%R\u0018\u0010-\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010%R\u0018\u0010.\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010%R\u0018\u0010/\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010%R\u0018\u00100\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010%R\u0018\u00101\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010%¨\u00063"}, d2 = {"Lcom/sec/android/app/clockpackage/common/util/LiveIconUtil;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/res/Resources;", "themeRes", "Landroid/graphics/drawable/Drawable;", "getLiveIcon", "(Landroid/content/Context;Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;", "monoChrome", "res", "getMonoChromeDrawable", "(Landroid/graphics/drawable/Drawable;Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;", "drawable", "", "iconDpi", "getDrawable", "(Landroid/content/Context;Landroid/graphics/drawable/Drawable;Landroid/content/res/Resources;ILandroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;", "Lel/s;", "setClockResources", "ctx", "Lcom/sec/android/app/clockpackage/common/util/LiveIconUtil$DrawStrategy;", "strategy", "overlayDraw", "(Landroid/content/Context;Landroid/graphics/drawable/Drawable;Lcom/sec/android/app/clockpackage/common/util/LiveIconUtil$DrawStrategy;)Landroid/graphics/drawable/Drawable;", "", Alert.KEY_PACKAGE_NAME, "name", "defaultValue", "", "loadLauncherDimen", "(Landroid/content/res/Resources;Ljava/lang/String;Ljava/lang/String;I)F", "loadDensityDpi", "(Landroid/content/Context;)I", "PKG_NAME_LAUNCHER", "Ljava/lang/String;", "PKG_NAME_EASY_LAUNCHER", "PKG_NAME_UPSM_LAUNCHER", "PKG_NAME_SYSTEM_UI", "TAG", "DENSITY_720", "I", "mClockBg", "mClockDial", "mClockDialMono", "mClockHourHand", "mClockMinuteHand", "appIconPackageName", "DrawStrategy", "common_GLOBALRelease"}, k = 1, mv = {2, 2, 0}, xi = IndexType.PRECIPITATION_AMOUNT_NIGHT)
public final class LiveIconUtil {
    private static final int DENSITY_720 = 720;
    private static final String PKG_NAME_EASY_LAUNCHER = "com.sec.android.app.easylauncher";
    private static final String PKG_NAME_LAUNCHER = "com.sec.android.app.launcher";
    private static final String PKG_NAME_SYSTEM_UI = "com.android.systemui";
    private static final String PKG_NAME_UPSM_LAUNCHER = "com.sec.android.emergencylauncher";
    private static final String TAG = "LiveIconUtil";
    private static String appIconPackageName;
    private static String mClockBg;
    private static String mClockDial;
    private static String mClockDialMono;
    private static String mClockHourHand;
    private static String mClockMinuteHand;
    public static final LiveIconUtil INSTANCE = new LiveIconUtil();
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/sec/android/app/clockpackage/common/util/LiveIconUtil$DrawStrategy;", "", "Landroid/graphics/Canvas;", "canvas", "Lel/s;", "draw", "(Landroid/graphics/Canvas;)V", "common_GLOBALRelease"}, k = 1, mv = {2, 2, 0}, xi = IndexType.PRECIPITATION_AMOUNT_NIGHT)
    public interface DrawStrategy {
        void draw(Canvas canvas);
    }

    private LiveIconUtil() {
    }

    private final Drawable getDrawable(final Context context, Drawable drawable, final Resources res, final int iconDpi, final Resources themeRes) {
        return overlayDraw(context, drawable, new DrawStrategy() { // from class: com.sec.android.app.clockpackage.common.util.LiveIconUtil.getDrawable.1
            private final void drawResourceWithDegree(Context context2, Canvas canvas, int id2, float degree) {
                Drawable drawableForDensity = res.getDrawableForDensity(id2, LiveIconUtil.appIconPackageName != null ? 480 : iconDpi, null);
                if (drawableForDensity instanceof BitmapDrawable) {
                    BitmapDrawable bitmapDrawable = (BitmapDrawable) drawableForDensity;
                    Bitmap bitmap = bitmapDrawable.getBitmap();
                    int intrinsicWidth = bitmapDrawable.getIntrinsicWidth();
                    int intrinsicHeight = bitmapDrawable.getIntrinsicHeight();
                    int width = canvas.getWidth();
                    int height = canvas.getHeight();
                    float f10 = intrinsicWidth;
                    float f11 = intrinsicHeight;
                    float fMax = Math.max(width / f10, height / f11);
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) (f10 * fMax), (int) (f11 * fMax), true);
                    Matrix matrix = new Matrix();
                    matrix.setRotate(degree, bitmapCreateScaledBitmap.getWidth() / 2.0f, bitmapCreateScaledBitmap.getHeight() / 2.0f);
                    Paint paint = new Paint();
                    paint.setAntiAlias(true);
                    paint.setFilterBitmap(true);
                    if (LiveIconUtil.appIconPackageName == null) {
                        if (id2 == res.getIdentifier("com.sec.android.app.clockpackage:" + LiveIconUtil.mClockHourHand, null, null)) {
                            StateUtilsBase.Companion companion = StateUtilsBase.INSTANCE;
                            if (companion.isColorThemeEnabled(context2) && companion.isColorThemeAppIconEnabled(context2)) {
                                paint.setAlpha(102);
                            }
                        }
                    }
                    matrix.postTranslate((width - bitmapCreateScaledBitmap.getWidth()) / 2.0f, (height - bitmapCreateScaledBitmap.getHeight()) / 2.0f);
                    canvas.drawBitmap(bitmapCreateScaledBitmap, matrix, paint);
                }
            }

            @Override // com.sec.android.app.clockpackage.common.util.LiveIconUtil.DrawStrategy
            public void draw(Canvas canvas) {
                int identifier;
                int identifier2;
                l.e(canvas, "canvas");
                Calendar calendar = Calendar.getInstance(Locale.getDefault());
                int i10 = calendar.get(11);
                int i11 = calendar.get(12);
                if (themeRes == null) {
                    identifier = res.getIdentifier("com.sec.android.app.clockpackage:" + LiveIconUtil.mClockHourHand, null, null);
                    identifier2 = res.getIdentifier("com.sec.android.app.clockpackage:" + LiveIconUtil.mClockMinuteHand, null, null);
                } else {
                    identifier = res.getIdentifier(LiveIconUtil.mClockHourHand, "drawable", LiveIconUtil.appIconPackageName);
                    identifier2 = res.getIdentifier(LiveIconUtil.mClockMinuteHand, "drawable", LiveIconUtil.appIconPackageName);
                }
                float f10 = i11;
                drawResourceWithDegree(context, canvas, identifier, (0.5f * f10) + (i10 * 30.0f));
                drawResourceWithDegree(context, canvas, identifier2, f10 * 6.0f);
            }
        });
    }

    public static final Drawable getLiveIcon(Context context, Resources themeRes) {
        ApplicationInfo applicationInfo;
        Resources resources;
        int identifier;
        Drawable drawableForDensity;
        l.e(context, "context");
        Log.d(TAG, "getLiveIcon was called in ClockPackage");
        Drawable monoChromeDrawable = null;
        try {
            try {
                appIconPackageName = Settings.System.getString(context.getContentResolver(), "current_sec_appicon_theme_package");
            } catch (Exception unused) {
                Log.d(TAG, "CustomTheme EXCEPTION !!");
            }
            INSTANCE.setClockResources();
            try {
                applicationInfo = context.getPackageManager().getApplicationInfo("com.sec.android.app.clockpackage", Alarm.CHECK_MASTER_SOUND_BIT);
            } catch (PackageManager.NameNotFoundException unused2) {
                Log.d(TAG, "there is no app named com.sec.android.app.clockpackage");
                applicationInfo = null;
            }
            if (themeRes == null) {
                PackageManager packageManager = context.getPackageManager();
                l.b(applicationInfo);
                Resources resourcesForApplication = packageManager.getResourcesForApplication(applicationInfo);
                l.d(resourcesForApplication, "getResourcesForApplication(...)");
                resources = resourcesForApplication;
            } else {
                resources = themeRes;
            }
            Log.d(TAG, "getLiveIcon res = com.sec.android.app.clockpackage");
            LiveIconUtil liveIconUtil = INSTANCE;
            int iLoadDensityDpi = liveIconUtil.loadDensityDpi(context);
            if (themeRes == null) {
                identifier = resources.getIdentifier("com.sec.android.app.clockpackage:" + mClockDial, null, null);
            } else {
                identifier = resources.getIdentifier(mClockDial, "drawable", appIconPackageName);
            }
            if (identifier == 0) {
                return null;
            }
            Drawable drawableForDensity2 = resources.getDrawableForDensity(identifier, appIconPackageName != null ? 480 : iLoadDensityDpi, null);
            if (appIconPackageName == null) {
                int identifier2 = resources.getIdentifier("com.sec.android.app.clockpackage:" + mClockBg, null, null);
                if (identifier2 == 0) {
                    return null;
                }
                drawableForDensity = resources.getDrawableForDensity(identifier2, iLoadDensityDpi, null);
            } else {
                drawableForDensity = null;
            }
            if (appIconPackageName == null) {
                int identifier3 = resources.getIdentifier("com.sec.android.app.clockpackage:" + mClockDialMono, null, null);
                if (identifier3 == 0) {
                    return null;
                }
                monoChromeDrawable = liveIconUtil.getMonoChromeDrawable(resources.getDrawableForDensity(identifier3, iLoadDensityDpi, null), resources);
            }
            Drawable drawable = liveIconUtil.getDrawable(context, drawableForDensity2, resources, iLoadDensityDpi, themeRes);
            return appIconPackageName == null ? new AdaptiveIconDrawable(drawableForDensity, drawable, liveIconUtil.getDrawable(context, monoChromeDrawable, resources, iLoadDensityDpi, themeRes)) : drawable;
        } catch (PackageManager.NameNotFoundException unused3) {
            Log.d(TAG, "there is no app named_ com.sec.android.app.clockpackage");
            return null;
        }
    }

    public static /* synthetic */ Drawable getLiveIcon$default(Context context, Resources resources, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            resources = null;
        }
        return getLiveIcon(context, resources);
    }

    private final Drawable getMonoChromeDrawable(Drawable monoChrome, Resources res) {
        float f10 = Calendar.getInstance(Locale.getDefault()).get(12) * 6.0f;
        BitmapDrawable bitmapDrawable = (BitmapDrawable) monoChrome;
        l.b(bitmapDrawable);
        Bitmap bitmap = bitmapDrawable.getBitmap();
        l.b(monoChrome);
        BitmapDrawable bitmapDrawable2 = (BitmapDrawable) monoChrome;
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, bitmapDrawable2.getIntrinsicWidth(), bitmapDrawable2.getIntrinsicHeight(), true);
        Matrix matrix = new Matrix();
        matrix.setRotate(f10, bitmapCreateScaledBitmap.getWidth() / 2.0f, bitmapCreateScaledBitmap.getHeight() / 2.0f);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        int width = bitmapCreateScaledBitmap.getWidth();
        int height = bitmapCreateScaledBitmap.getHeight();
        Bitmap.Config config = bitmapCreateScaledBitmap.getConfig();
        l.b(config);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, config);
        l.d(bitmapCreateBitmap, "createBitmap(...)");
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmapCreateScaledBitmap, matrix, paint);
        return new BitmapDrawable(res, bitmapCreateBitmap);
    }

    private final int loadDensityDpi(Context ctx) {
        Resources resources = ctx.getResources();
        int dimensionPixelSize = Resources.getSystem().getDimensionPixelSize(R.dimen.app_icon_size);
        l.b(resources);
        int iMax = (int) Math.max((int) Math.max((int) Math.max((int) Math.max((int) Math.max((int) loadLauncherDimen(resources, PKG_NAME_LAUNCHER, "app_icon_size", dimensionPixelSize), (int) loadLauncherDimen(resources, PKG_NAME_LAUNCHER, "menu_icon_size", dimensionPixelSize)), (int) loadLauncherDimen(resources, PKG_NAME_EASY_LAUNCHER, "grid_app_icon_size", dimensionPixelSize)), (int) loadLauncherDimen(resources, "com.android.systemui", "shortcut_icon_default_size", dimensionPixelSize)), (int) loadLauncherDimen(resources, "com.android.systemui", "recents_app_list_item_icon_size", dimensionPixelSize)), (int) loadLauncherDimen(resources, PKG_NAME_UPSM_LAUNCHER, "grid_app_icon_size", dimensionPixelSize));
        a0.b.o(dimensionPixelSize, "stdIconSize : ", iMax, " , targetIconSize : ", TAG);
        int i10 = resources.getDisplayMetrics().densityDpi;
        if (iMax == dimensionPixelSize) {
            return i10;
        }
        int i11 = (int) ((iMax / dimensionPixelSize) * i10);
        int i12 = 120;
        if (i11 > 120) {
            i12 = 160;
            if (i11 > 160) {
                i12 = 240;
                if (i11 > 240) {
                    i12 = Const.EASYMODE_SCREENWIDTH;
                    if (i11 > 320) {
                        i12 = 480;
                        if (i11 > 480) {
                            i12 = 640;
                            if (i11 > 640) {
                                i12 = DENSITY_720;
                            }
                        }
                    }
                }
            }
        }
        a0.b.o(i12, "iconDpi : ", i10, " , mTargetIconDpi : ", TAG);
        return i12;
    }

    private final float loadLauncherDimen(Resources res, String packageName, String name, int defaultValue) {
        int identifier = res.getIdentifier(name, "dimen", packageName);
        return identifier > 0 ? res.getDimension(identifier) : defaultValue;
    }

    private final Drawable overlayDraw(Context ctx, Drawable drawable, DrawStrategy strategy) {
        if (drawable == null) {
            return null;
        }
        boolean z10 = drawable instanceof BitmapDrawable;
        boolean z11 = z10 && ((BitmapDrawable) drawable).getBitmap().isMutable();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmap = z11 ? ((BitmapDrawable) drawable).getBitmap() : Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        if (!z11) {
            drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            drawable.draw(canvas);
        }
        strategy.draw(canvas);
        if (z11) {
            return drawable;
        }
        BitmapDrawable bitmapDrawable = new BitmapDrawable(ctx.getResources(), bitmap);
        if (z10) {
            bitmapDrawable.setTargetDensity(((BitmapDrawable) drawable).getBitmap().getDensity());
        }
        return bitmapDrawable;
    }

    private final void setClockResources() {
        if (appIconPackageName != null) {
            mClockBg = null;
            mClockDial = "mipmap/clock_bg";
            mClockHourHand = "mipmap/clock_hour_hand";
            mClockMinuteHand = "mipmap/clock_minute_hand";
            return;
        }
        mClockBg = "mipmap/clock_adaptive_bg_default";
        mClockDial = "mipmap/clock_adaptive_dial_default";
        mClockDialMono = "mipmap/clock_color_dial_default";
        mClockHourHand = "mipmap/clock_adaptive_hour_default";
        mClockMinuteHand = "mipmap/clock_adaptive_min_default";
    }
}
