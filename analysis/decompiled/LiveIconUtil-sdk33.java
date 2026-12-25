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
import com.sec.android.app.clockpackage.common.feature.Feature;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f9923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f9924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f9925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f9926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f9927e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f9928f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f9929g;

    class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Resources f9930a;

        a(Resources resources) {
            this.f9930a = resources;
        }

        private void b(Canvas canvas, int i10, float f10) {
            Drawable drawableForDensity = this.f9930a.getDrawableForDensity(i10, k.f9929g != null ? 480 : k.f9928f, null);
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(((BitmapDrawable) drawableForDensity).getBitmap(), drawableForDensity.getIntrinsicWidth(), drawableForDensity.getIntrinsicHeight(), true);
            Matrix matrix = new Matrix();
            matrix.setRotate(f10, bitmapCreateScaledBitmap.getWidth() / 2.0f, bitmapCreateScaledBitmap.getHeight() / 2.0f);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setFilterBitmap(true);
            canvas.drawBitmap(bitmapCreateScaledBitmap, matrix, paint);
        }

        @Override // com.sec.android.app.clockpackage.common.util.k.b
        public void a(Canvas canvas) {
            Calendar calendar = Calendar.getInstance(Locale.getDefault());
            int i10 = calendar.get(11);
            int i11 = calendar.get(12);
            int identifier = this.f9930a.getIdentifier("com.sec.android.app.clockpackage:" + k.f9926d, null, null);
            int identifier2 = this.f9930a.getIdentifier("com.sec.android.app.clockpackage:" + k.f9927e, null, null);
            float f10 = (float) i11;
            b(canvas, identifier, (((float) i10) * 30.0f) + (0.5f * f10));
            b(canvas, identifier2, f10 * 6.0f);
        }
    }

    public interface b {
        void a(Canvas canvas);
    }

    private static Drawable e(Context context, Drawable drawable, Resources resources) {
        return i(context, drawable, new a(resources));
    }

    public static Drawable f(Context context) {
        ApplicationInfo applicationInfo;
        Drawable drawableForDensity;
        m.a("LiveIconUtil", "getLiveIcon was called in ClockPackage");
        boolean zX = Feature.X();
        Drawable drawableForDensity2 = null;
        try {
            try {
                f9929g = Settings.System.getString(context.getContentResolver(), "current_sec_appicon_theme_package");
            } catch (Exception unused) {
                m.a("LiveIconUtil", "CustomTheme EXCEPTION !!");
            }
            j(zX, context);
            try {
                applicationInfo = context.getPackageManager().getApplicationInfo("com.sec.android.app.clockpackage", 8192);
            } catch (PackageManager.NameNotFoundException unused2) {
                m.a("LiveIconUtil", "there is no app named com.sec.android.app.clockpackage");
                applicationInfo = null;
            }
            Resources resourcesForApplication = context.getPackageManager().getResourcesForApplication(applicationInfo);
            m.a("LiveIconUtil", "getLiveIcon res = com.sec.android.app.clockpackage");
            g(context);
            int identifier = resourcesForApplication.getIdentifier("com.sec.android.app.clockpackage:" + f9924b, null, null);
            if (identifier == 0) {
                return null;
            }
            Drawable drawableForDensity3 = resourcesForApplication.getDrawableForDensity(identifier, f9929g != null ? 480 : f9928f, null);
            if (zX && f9929g == null) {
                int identifier2 = resourcesForApplication.getIdentifier("com.sec.android.app.clockpackage:" + f9923a, null, null);
                if (identifier2 == 0) {
                    return null;
                }
                drawableForDensity = resourcesForApplication.getDrawableForDensity(identifier2, f9928f);
            } else {
                drawableForDensity = null;
            }
            if (zX && f9929g == null) {
                int identifier3 = resourcesForApplication.getIdentifier("com.sec.android.app.clockpackage:" + f9925c, null, null);
                if (identifier3 == 0) {
                    return null;
                }
                drawableForDensity2 = resourcesForApplication.getDrawableForDensity(identifier3, f9928f);
            }
            Drawable drawableE = e(context, drawableForDensity3, resourcesForApplication);
            return (zX && f9929g == null) ? new AdaptiveIconDrawable(drawableForDensity, drawableE, e(context, drawableForDensity2, resourcesForApplication)) : drawableE;
        } catch (PackageManager.NameNotFoundException unused3) {
            m.a("LiveIconUtil", "there is no app named_ com.sec.android.app.clockpackage");
            return null;
        }
    }

    private static void g(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = Resources.getSystem().getDimensionPixelSize(R.dimen.app_icon_size);
        int iH = (int) h(resources, "com.sec.android.app.launcher", "app_icon_size", dimensionPixelSize);
        int iH2 = (int) h(resources, "com.sec.android.app.launcher", "menu_icon_size", dimensionPixelSize);
        int iH3 = (int) h(resources, "com.sec.android.app.easylauncher", "grid_app_icon_size", dimensionPixelSize);
        int iH4 = (int) h(resources, "com.android.systemui", "shortcut_icon_default_size", dimensionPixelSize);
        int iH5 = (int) h(resources, "com.android.systemui", "recents_app_list_item_icon_size", dimensionPixelSize);
        int iH6 = (int) h(resources, "com.sec.android.emergencylauncher", "grid_app_icon_size", dimensionPixelSize);
        if (iH <= iH2) {
            iH = iH2;
        }
        if (iH > iH3) {
            iH3 = iH;
        }
        if (iH3 > iH4) {
            iH4 = iH3;
        }
        if (iH4 > iH5) {
            iH5 = iH4;
        }
        if (iH5 > iH6) {
            iH6 = iH5;
        }
        m.a("LiveIconUtil", "stdIconSize : " + dimensionPixelSize + " , targetIconSize : " + iH6);
        int i10 = resources.getDisplayMetrics().densityDpi;
        if (iH6 == dimensionPixelSize) {
            f9928f = i10;
            return;
        }
        int i11 = (int) ((iH6 / dimensionPixelSize) * i10);
        if (i11 <= 120) {
            f9928f = 120;
        } else if (i11 <= 160) {
            f9928f = 160;
        } else if (i11 <= 240) {
            f9928f = 240;
        } else if (i11 <= 320) {
            f9928f = 320;
        } else if (i11 <= 480) {
            f9928f = 480;
        } else if (i11 <= 640) {
            f9928f = 640;
        } else {
            f9928f = 720;
        }
        m.a("LiveIconUtil", "mIconDpi : " + f9928f + " , mTargetIconDpi : " + i10);
    }

    private static float h(Resources resources, String str, String str2, int i10) {
        int identifier = resources.getIdentifier(str2, "dimen", str);
        return identifier > 0 ? resources.getDimension(identifier) : i10;
    }

    private static Drawable i(Context context, Drawable drawable, b bVar) {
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
        bVar.a(canvas);
        if (z11) {
            return drawable;
        }
        BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), bitmap);
        if (z10) {
            bitmapDrawable.setTargetDensity(((BitmapDrawable) drawable).getBitmap().getDensity());
        }
        return bitmapDrawable;
    }

    private static void j(boolean z10, Context context) {
        if (f9929g != null) {
            f9923a = null;
            f9924b = "mipmap/clock_bg";
            f9926d = "mipmap/clock_hour_hand";
            f9927e = "mipmap/clock_minute_hand";
            return;
        }
        f9923a = z10 ? "mipmap/clock_adaptive_bg_default" : null;
        f9924b = z10 ? "mipmap/clock_adaptive_dial_default" : "mipmap/clock_bg_default";
        f9925c = "mipmap/clock_color_dial_default";
        f9926d = z10 ? "mipmap/clock_adaptive_hour_default" : "mipmap/clock_hour_hand_default";
        f9927e = z10 ? "mipmap/clock_adaptive_min_default" : "mipmap/clock_minute_hand_default";
    }
}
