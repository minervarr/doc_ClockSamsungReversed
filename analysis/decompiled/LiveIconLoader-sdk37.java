package com.sec.android.app.clockpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.samsung.android.weather.api.entity.type.IndexType;
import com.sec.android.app.clockpackage.common.util.LiveIconUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007¨\u0006\f"}, d2 = {"Lcom/sec/android/app/clockpackage/LiveIconLoader;", "", "<init>", "()V", "getLiveIcon", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", "flag", "", "themeRes", "Landroid/content/res/Resources;", "ClockPackage_GLOBALRelease"}, k = 1, mv = {2, 2, 0}, xi = IndexType.PRECIPITATION_AMOUNT_NIGHT)
public final class LiveIconLoader {
    public static final int $stable = 0;
    public static final LiveIconLoader INSTANCE = new LiveIconLoader();

    private LiveIconLoader() {
    }

    public static final Drawable getLiveIcon(Context context, int flag, Resources themeRes) {
        l.e(context, "context");
        return LiveIconUtil.getLiveIcon(context, themeRes);
    }

    public static /* synthetic */ Drawable getLiveIcon$default(Context context, int i10, Resources resources, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            resources = null;
        }
        return getLiveIcon(context, i10, resources);
    }
}
