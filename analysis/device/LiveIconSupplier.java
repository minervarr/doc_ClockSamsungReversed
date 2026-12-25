package com.honeyspace.ui.common.iconview;

import Y2.AbstractC1035q;
import android.content.Context;
import android.content.Intent;
import android.content.pm.LauncherActivityInfo;
import android.content.pm.LauncherApps;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import androidx.core.graphics.drawable.DrawableKt;
import androidx.core.util.Supplier;
import androidx.lifecycle.MutableLiveData;
import com.honeyspace.common.iconview.IconSupplier;
import com.honeyspace.common.iconview.IconView;
import com.honeyspace.common.iconview.LiveIconManager;
import com.honeyspace.common.iconview.ScreenVisibilityChangeListener;
import com.honeyspace.common.log.LogTag;
import com.honeyspace.common.log.LogTagBuildersKt;
import com.honeyspace.common.postposition.ReservedPositionSharedPref;
import com.honeyspace.common.utils.BooleanExtensionKt;
import com.honeyspace.common.utils.IconBaseInfo;
import com.honeyspace.common.utils.ViewExtensionKt;
import com.honeyspace.common.wrapper.LauncherActivityInfoWrapper;
import com.honeyspace.sdk.source.entity.AppItem;
import com.honeyspace.sdk.source.entity.ComponentKey;
import com.honeyspace.sdk.source.entity.IconItem;
import com.honeyspace.sdk.source.entity.IconState;
import java.lang.ref.WeakReference;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 '2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001'B+\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0004\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020\u001dH\u0016J\b\u0010!\u001a\u00020\u000eH\u0016J\u0010\u0010\"\u001a\u00020\u001d2\u0006\u0010\u0004\u001a\u00020\u001fH\u0002J\b\u0010#\u001a\u00020\u000eH\u0002J\n\u0010$\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\"\u001a\u00020\u001dH\u0016J\b\u0010%\u001a\u00020\u001dH\u0016J\b\u0010&\u001a\u00020\u001dH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\u00020\u000eX\u0096D¢\u0006\n\n\u0002\b\u0011\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/honeyspace/ui/common/iconview/LiveIconSupplier;", "Lcom/honeyspace/common/iconview/IconSupplier;", "Lcom/honeyspace/common/iconview/ScreenVisibilityChangeListener;", "Lcom/honeyspace/common/log/LogTag;", "view", "Ljava/lang/ref/WeakReference;", "Lcom/honeyspace/common/iconview/IconView;", "appItem", "Lcom/honeyspace/sdk/source/entity/AppItem;", "isScreenVisible", "", "<init>", "(Ljava/lang/ref/WeakReference;Ljava/lang/ref/WeakReference;Z)V", "TAG", "", "getTAG", "()Ljava/lang/String;", "TAG$1", "lastUpdatedTime", "localIcon", "Landroid/graphics/drawable/Drawable;", "type", "Lcom/honeyspace/common/iconview/LiveIconManager$Type;", "updateJob", "Lkotlinx/coroutines/Job;", "viewAttachedListener", "Landroid/view/View$OnAttachStateChangeListener;", "supplierUpdateCallback", "Lkotlin/Function0;", "", "setUpdateJob", "Landroid/view/View;", "clear", "dump", "updateIcon", "getAdditionalInfo", "get", "onScreenShown", "onScreenHidden", "Companion", "ui-uicommon_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LiveIconSupplier implements IconSupplier, ScreenVisibilityChangeListener, LogTag {
    private static final String TAG = "LiveIconSupplier";

    /* JADX INFO: renamed from: TAG$1, reason: from kotlin metadata */
    private final String TAG;
    private final WeakReference<AppItem> appItem;
    private boolean isScreenVisible;
    private String lastUpdatedTime;
    private Drawable localIcon;
    private Function0<Unit> supplierUpdateCallback;
    private final LiveIconManager.Type type;
    private Job updateJob;
    private final WeakReference<IconView> view;
    private View.OnAttachStateChangeListener viewAttachedListener;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Function1<ComponentKey, Boolean> isAttachable = new com.honeyspace.ui.common.a(6);

    /* JADX INFO: renamed from: com.honeyspace.ui.common.iconview.LiveIconSupplier$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/honeyspace/ui/common/iconview/LiveIconSupplier$1", "Landroid/view/View$OnAttachStateChangeListener;", "onViewAttachedToWindow", "", "view", "Landroid/view/View;", "onViewDetachedFromWindow", "ui-uicommon_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements View.OnAttachStateChangeListener {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onViewAttachedToWindow$lambda$0(LiveIconSupplier liveIconSupplier, View view) {
            liveIconSupplier.setUpdateJob(view);
            return Unit.INSTANCE;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            BooleanExtensionKt.then(LiveIconSupplier.this.isScreenVisible, new g(LiveIconSupplier.this, view, 1));
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            Job job = LiveIconSupplier.this.updateJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            LiveIconSupplier.this.updateJob = null;
        }
    }

    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u001c\u0010\u0011\u001a\u00020\u0010*\u00020\u00102\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002J2\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00072\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u001aJ\"\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010 \u001a\u00020\u0007J\u0018\u0010!\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001d\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001d¨\u0006\""}, d2 = {"Lcom/honeyspace/ui/common/iconview/LiveIconSupplier$Companion;", "", "<init>", "()V", "TAG", "", "updateIconsIfNeeded", "", "context", "Landroid/content/Context;", "type", "Lcom/honeyspace/common/iconview/LiveIconManager$Type;", "lastUpdatedTime", "component", "Lcom/honeyspace/sdk/source/entity/ComponentKey;", "getIconFromLauncherApps", "Landroid/graphics/drawable/Drawable;", "getDecoratedIcon", "attach", "", "app", "Lcom/honeyspace/sdk/source/entity/AppItem;", "view", "Landroid/view/View;", "isScreenVisible", "updateCallback", "Lkotlin/Function0;", "isAttachable", "Lkotlin/Function1;", "()Lkotlin/jvm/functions/Function1;", "getIcon", "Landroid/graphics/Bitmap;", "forceNotUpdate", "getUpdateLiveIconForCardLayout", "ui-uicommon_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void attach$default(Companion companion, AppItem appItem, View view, boolean z10, Function0 function0, int i, Object obj) {
            if ((i & 4) != 0) {
                z10 = true;
            }
            if ((i & 8) != 0) {
                function0 = null;
            }
            companion.attach(appItem, view, z10, function0);
        }

        private final Drawable getDecoratedIcon(Drawable drawable, Context context, ComponentKey componentKey) {
            Drawable drawable2;
            AppShortcutBadge appShortcutBadgeCreate = AppShortcutBadgeCreator.INSTANCE.create(context, componentKey);
            return (appShortcutBadgeCreate == null || (drawable2 = AppShortcutBadge.get$default(appShortcutBadgeCreate, drawable, 0, 2, (Object) null)) == null) ? drawable : drawable2;
        }

        public static /* synthetic */ Bitmap getIcon$default(Companion companion, Context context, ComponentKey componentKey, boolean z10, int i, Object obj) {
            if ((i & 4) != 0) {
                z10 = false;
            }
            return companion.getIcon(context, componentKey, z10);
        }

        private final Drawable getIconFromLauncherApps(Context context, ComponentKey component) {
            LauncherActivityInfo launcherActivityInfoResolveActivity;
            Drawable drawableSemGetBadgedIconForIconTray;
            if (Intrinsics.areEqual(Looper.getMainLooper().getThread(), Thread.currentThread())) {
                Log.w(LiveIconSupplier.TAG, "getIconFromLauncherApps should be called on none main thread");
            }
            try {
                Trace.beginSection("LiveIcon getIconFromLauncherApps");
                Log.d(LiveIconSupplier.TAG, "getIconFromLauncherApps - " + component);
                Drawable decoratedIcon = null;
                try {
                    Intent component2 = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").setComponent(component.getComponentName());
                    Intrinsics.checkNotNullExpressionValue(component2, "setComponent(...)");
                    LauncherApps launcherApps = (LauncherApps) context.getApplicationContext().getSystemService(LauncherApps.class);
                    if (launcherApps != null && (launcherActivityInfoResolveActivity = launcherApps.resolveActivity(component2, component.getUser())) != null && (drawableSemGetBadgedIconForIconTray = LauncherActivityInfoWrapper.INSTANCE.semGetBadgedIconForIconTray(launcherActivityInfoResolveActivity, IconBaseInfo.INSTANCE.getIconDensity())) != null) {
                        decoratedIcon = LiveIconSupplier.INSTANCE.getDecoratedIcon(drawableSemGetBadgedIconForIconTray, context, component);
                    }
                    return decoratedIcon;
                } catch (RuntimeException unused) {
                    return null;
                }
            } finally {
                Trace.endSection();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean updateIconsIfNeeded(Context context, LiveIconManager.Type type, String lastUpdatedTime, ComponentKey component) {
            Drawable iconFromLauncherApps;
            Drawable iconFromLauncherApps2;
            try {
                Trace.beginSection("LiveIcon updateIconsIfNeeded");
                LiveIconManager liveIconManager = LiveIconManager.INSTANCE;
                synchronized (liveIconManager.getIcons()) {
                    try {
                        int requiredIconSize = IconBaseInfo.INSTANCE.getRequiredIconSize();
                        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        LiveIconManager.LiveIconKey liveIconKey = new LiveIconManager.LiveIconKey(type, component.getUser());
                        String str = type.formatter().format(LocalDateTime.now());
                        if (!liveIconManager.getIcons().containsKey(liveIconKey) && (iconFromLauncherApps2 = LiveIconSupplier.INSTANCE.getIconFromLauncherApps(context, component)) != null) {
                            Map<LiveIconManager.LiveIconKey, LiveIconManager.Icon> icons = liveIconManager.getIcons();
                            Bitmap bitmap$default = DrawableKt.toBitmap$default(iconFromLauncherApps2, requiredIconSize, requiredIconSize, null, 4, null);
                            Intrinsics.checkNotNull(str);
                            icons.put(liveIconKey, new LiveIconManager.Icon(bitmap$default, str));
                            booleanRef.element = true;
                        }
                        LiveIconManager.Icon icon = liveIconManager.getIcons().get(liveIconKey);
                        if (icon == null) {
                            Trace.endSection();
                            return false;
                        }
                        if (!Intrinsics.areEqual(str, icon.getUpdatedDateTime()) && (iconFromLauncherApps = LiveIconSupplier.INSTANCE.getIconFromLauncherApps(context, component)) != null) {
                            icon.setIcon(DrawableKt.toBitmap$default(iconFromLauncherApps, requiredIconSize, requiredIconSize, null, 4, null));
                            Intrinsics.checkNotNull(str);
                            icon.setUpdatedDateTime(str);
                            booleanRef.element = true;
                        }
                        if (!Intrinsics.areEqual(lastUpdatedTime, str)) {
                            booleanRef.element = true;
                        }
                        boolean z10 = booleanRef.element;
                        Trace.endSection();
                        return z10;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        }

        public final void attach(AppItem app, View view, boolean isScreenVisible, Function0<Unit> updateCallback) {
            Intrinsics.checkNotNullParameter(app, "app");
            Intrinsics.checkNotNullParameter(view, "view");
            if ((view instanceof IconView) && isAttachable().invoke(app.getComponent()).booleanValue()) {
                MutableLiveData<Supplier<Drawable>> supplier = app.getSupplier();
                LiveIconSupplier liveIconSupplier = new LiveIconSupplier(new WeakReference(view), new WeakReference(app), isScreenVisible);
                liveIconSupplier.supplierUpdateCallback = updateCallback;
                supplier.postValue(liveIconSupplier);
            }
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0053 A[Catch: all -> 0x0048, TryCatch #1 {all -> 0x0048, blocks: (B:5:0x0013, B:7:0x001d, B:9:0x0037, B:11:0x0043, B:15:0x004b, B:19:0x005f, B:21:0x006b, B:18:0x0053), top: B:34:0x0013, outer: #0 }] */
        public final Bitmap getIcon(Context context, ComponentKey component, boolean forceNotUpdate) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(component, "component");
            LiveIconManager liveIconManager = LiveIconManager.INSTANCE;
            synchronized (liveIconManager.getIcons()) {
                try {
                    Trace.beginSection("LiveIcon getIcon");
                    LiveIconManager.LiveIconKey liveIconKeyCreateKey = liveIconManager.createKey(component);
                    if (liveIconKeyCreateKey != null) {
                        String str = liveIconKeyCreateKey.getType().formatter().format(LocalDateTime.now());
                        if (liveIconManager.getIcons().get(liveIconKeyCreateKey) == null) {
                            Companion companion = LiveIconSupplier.INSTANCE;
                            LiveIconManager.Type type = liveIconKeyCreateKey.getType();
                            Intrinsics.checkNotNull(str);
                            companion.updateIconsIfNeeded(context, type, str, component);
                        } else {
                            LiveIconManager.Icon icon = liveIconManager.getIcons().get(liveIconKeyCreateKey);
                            if (!Intrinsics.areEqual(icon != null ? icon.getUpdatedDateTime() : null, str) && !forceNotUpdate) {
                                Companion companion2 = LiveIconSupplier.INSTANCE;
                                LiveIconManager.Type type2 = liveIconKeyCreateKey.getType();
                                Intrinsics.checkNotNull(str);
                                companion2.updateIconsIfNeeded(context, type2, str, component);
                            }
                        }
                        LiveIconManager.Icon icon2 = liveIconManager.getIcons().get(liveIconKeyCreateKey);
                        if (icon2 != null) {
                            Bitmap icon3 = icon2.getIcon();
                            Trace.endSection();
                            return icon3;
                        }
                    }
                    Trace.endSection();
                    return null;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
        }

        public final Bitmap getUpdateLiveIconForCardLayout(Context context, ComponentKey component) {
            Drawable iconFromLauncherApps;
            Drawable iconFromLauncherApps2;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(component, "component");
            LiveIconManager.Type type = Intrinsics.areEqual(component.getPackageName(), LiveIconManager.Type.PACKAGE_CLOCK) ? LiveIconManager.Type.CLOCK : LiveIconManager.Type.CALENDAR;
            int requiredIconSize = IconBaseInfo.INSTANCE.getRequiredIconSize();
            LiveIconManager.LiveIconKey liveIconKey = new LiveIconManager.LiveIconKey(type, component.getUser());
            String str = type.formatter().format(LocalDateTime.now());
            LiveIconManager liveIconManager = LiveIconManager.INSTANCE;
            if (!liveIconManager.getIcons().containsKey(liveIconKey) && (iconFromLauncherApps2 = getIconFromLauncherApps(context, component)) != null) {
                Map<LiveIconManager.LiveIconKey, LiveIconManager.Icon> icons = liveIconManager.getIcons();
                Bitmap bitmap$default = DrawableKt.toBitmap$default(iconFromLauncherApps2, requiredIconSize, requiredIconSize, null, 4, null);
                Intrinsics.checkNotNull(str);
                icons.put(liveIconKey, new LiveIconManager.Icon(bitmap$default, str));
            }
            LiveIconManager.Icon icon = liveIconManager.getIcons().get(liveIconKey);
            if (icon != null && !Intrinsics.areEqual(str, icon.getUpdatedDateTime()) && (iconFromLauncherApps = LiveIconSupplier.INSTANCE.getIconFromLauncherApps(context, component)) != null) {
                icon.setIcon(DrawableKt.toBitmap$default(iconFromLauncherApps, requiredIconSize, requiredIconSize, null, 4, null));
                Intrinsics.checkNotNull(str);
                icon.setUpdatedDateTime(str);
            }
            LiveIconManager.Icon icon2 = liveIconManager.getIcons().get(liveIconKey);
            if (icon2 != null) {
                return icon2.getIcon();
            }
            return null;
        }

        public final Function1<ComponentKey, Boolean> isAttachable() {
            return LiveIconSupplier.isAttachable;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.honeyspace.ui.common.iconview.LiveIconSupplier$setUpdateJob$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/time/LocalDateTime;", "kotlin.jvm.PlatformType"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.honeyspace.ui.common.iconview.LiveIconSupplier$setUpdateJob$1", f = "LiveIconSupplier.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C16061 extends SuspendLambda implements Function2<LocalDateTime, Continuation<? super Unit>, Object> {
        final /* synthetic */ View $view;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16061(View view, Continuation<? super C16061> continuation) {
            super(2, continuation);
            this.$view = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C16061 c16061 = LiveIconSupplier.this.new C16061(this.$view, continuation);
            c16061.L$0 = obj;
            return c16061;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LocalDateTime localDateTime = (LocalDateTime) this.L$0;
            AppItem appItem = (AppItem) LiveIconSupplier.this.appItem.get();
            if (appItem != null) {
                LiveIconSupplier liveIconSupplier = LiveIconSupplier.this;
                View view = this.$view;
                String str = liveIconSupplier.type.formatter().format(localDateTime);
                if ((view.getParent() == null && view.getVisibility() != 0) || Intrinsics.areEqual(str, liveIconSupplier.lastUpdatedTime)) {
                    return Unit.INSTANCE;
                }
                int id2 = appItem.getId();
                LiveIconManager.Type type = liveIconSupplier.type;
                String str2 = liveIconSupplier.lastUpdatedTime;
                String additionalInfo = liveIconSupplier.getAdditionalInfo();
                StringBuilder sb2 = new StringBuilder("time tick - ");
                sb2.append(id2);
                sb2.append(", ");
                sb2.append(type);
                sb2.append(", ");
                p054e.a.z(sb2, str, " - ", str2, ", ");
                sb2.append(additionalInfo);
                LogTagBuildersKt.info(liveIconSupplier, sb2.toString());
                liveIconSupplier.updateIcon(view);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(LocalDateTime localDateTime, Continuation<? super Unit> continuation) {
            return ((C16061) create(localDateTime, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public LiveIconSupplier(WeakReference<IconView> view, WeakReference<AppItem> appItem, boolean z10) {
        LiveIconManager.Type type;
        ComponentKey component;
        View view2;
        ComponentKey component2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(appItem, "appItem");
        this.view = view;
        this.appItem = appItem;
        this.isScreenVisible = z10;
        this.TAG = TAG;
        this.lastUpdatedTime = "";
        AppItem appItem2 = appItem.get();
        String packageName = null;
        if (Intrinsics.areEqual((appItem2 == null || (component2 = appItem2.getComponent()) == null) ? null : component2.getPackageName(), LiveIconManager.Type.PACKAGE_CLOCK)) {
            type = LiveIconManager.Type.CLOCK;
        } else {
            AppItem appItem3 = appItem.get();
            if (appItem3 != null && (component = appItem3.getComponent()) != null) {
                packageName = component.getPackageName();
            }
            type = Intrinsics.areEqual(packageName, LiveIconManager.Type.PACKAGE_CALENDAR) ? LiveIconManager.Type.CALENDAR : LiveIconManager.Type.NONE;
        }
        this.type = type;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        IconView iconView = view.get();
        if (iconView != null) {
            iconView.addOnAttachStateChangeListener(anonymousClass1);
        }
        this.viewAttachedListener = anonymousClass1;
        IconView iconView2 = view.get();
        if (iconView2 != null && (view2 = iconView2.getView()) != null && this.isScreenVisible && view2.isAttachedToWindow() && this.updateJob == null) {
            setUpdateJob(view2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getAdditionalInfo() {
        Object obj = this.view.get();
        View view = obj instanceof View ? (View) obj : null;
        String hexString = view != null ? Integer.toHexString(view.hashCode()) : null;
        ViewParent parent = view != null ? view.getParent() : null;
        String hexString2 = parent != null ? Integer.toHexString(parent.hashCode()) : null;
        StringBuilder sbZ = AbstractC1035q.z("view: #", hexString, ", parent: ", parent != null ? parent.getClass().getSimpleName() : null, ReservedPositionSharedPref.COMPONENT_USER_SPLIT);
        sbZ.append(hexString2);
        return sbZ.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isAttachable$lambda$12(ComponentKey component) {
        Intrinsics.checkNotNullParameter(component, "component");
        return Intrinsics.areEqual(component.getPackageName(), LiveIconManager.Type.PACKAGE_CLOCK) || Intrinsics.areEqual(component.getPackageName(), LiveIconManager.Type.PACKAGE_CALENDAR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onScreenShown$lambda$11$lambda$10(LiveIconSupplier liveIconSupplier, View view) {
        liveIconSupplier.setUpdateJob(view);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUpdateJob(View view) {
        Job job = this.updateJob;
        if (job == null || !job.isActive()) {
            this.updateJob = FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(LiveIconManager.INSTANCE.getUpdateEvent(), new C16061(view, null)), Dispatchers.getIO()), ViewExtensionKt.getViewScope(view));
        }
    }

    @Override // com.honeyspace.common.iconview.IconSupplier
    public void clear() {
        IconView iconView;
        LogTagBuildersKt.info(this, "clear " + this.appItem);
        Job job = this.updateJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.updateJob = null;
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.viewAttachedListener;
        if (onAttachStateChangeListener != null && (iconView = this.view.get()) != null) {
            iconView.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        }
        this.viewAttachedListener = null;
        this.view.clear();
        this.appItem.clear();
    }

    @Override // com.honeyspace.common.iconview.IconSupplier
    public String dump() {
        AppItem appItem = this.appItem.get();
        if (appItem == null) {
            return IconSupplier.DefaultImpls.dump(this);
        }
        LiveIconManager.Icon icon = LiveIconManager.INSTANCE.getIcons().get(new LiveIconManager.LiveIconKey(this.type, appItem.getComponent().getUser()));
        LiveIconManager.Type type = this.type;
        Job job = this.updateJob;
        String additionalInfo = getAdditionalInfo();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(type);
        sb2.append(" ");
        sb2.append(job);
        sb2.append(" ");
        sb2.append(icon);
        return androidx.compose.ui.input.key.a.m(sb2, " ", additionalInfo);
    }

    @Override // com.honeyspace.common.iconview.IconSupplier
    public IconSupplier.IconType getIconType() {
        return IconSupplier.DefaultImpls.getIconType(this);
    }

    @Override // com.honeyspace.common.log.LogTag
    public String getTAG() {
        return this.TAG;
    }

    @Override // com.honeyspace.common.iconview.IconSupplier
    public boolean needToGetOnDraw() {
        return IconSupplier.DefaultImpls.needToGetOnDraw(this);
    }

    @Override // com.honeyspace.common.iconview.ScreenVisibilityChangeListener
    public void onScreenHidden() {
        this.isScreenVisible = false;
        Job job = this.updateJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.updateJob = null;
    }

    @Override // com.honeyspace.common.iconview.ScreenVisibilityChangeListener
    public void onScreenShown() {
        View view;
        this.isScreenVisible = true;
        IconView iconView = this.view.get();
        if (iconView == null || (view = iconView.getView()) == null) {
            return;
        }
        BooleanExtensionKt.then(view.isAttachedToWindow(), new g(this, view, 0));
    }

    @Override // com.honeyspace.common.iconview.IconSupplier
    public void updateIcon(IconItem iconItem) {
        IconSupplier.DefaultImpls.updateIcon(this, iconItem);
    }

    @Override // com.honeyspace.common.iconview.IconSupplier
    public void updateIconSize(int i) {
        IconSupplier.DefaultImpls.updateIconSize(this, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateIcon(View view) {
        try {
            Trace.beginSection("LiveIcon updateIcon");
            AppItem appItem = this.appItem.get();
            if (appItem != null) {
                Companion companion = INSTANCE;
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                boolean zUpdateIconsIfNeeded = companion.updateIconsIfNeeded(context, this.type, this.lastUpdatedTime, appItem.getComponent());
                LiveIconManager.Icon icon = LiveIconManager.INSTANCE.getIcons().get(new LiveIconManager.LiveIconKey(this.type, appItem.getComponent().getUser()));
                if (icon != null) {
                    this.lastUpdatedTime = icon.getUpdatedDateTime();
                    this.localIcon = new BitmapDrawable(view.getContext().getResources(), icon.getIcon());
                    appItem.getIcon().postValue(this.localIcon);
                    LogTagBuildersKt.info(this, "updateIcon - " + appItem.getId() + ", " + this.type + ", " + zUpdateIconsIfNeeded + " - " + this.lastUpdatedTime + ", " + getAdditionalInfo());
                }
                Function0<Unit> function0 = this.supplierUpdateCallback;
                if (function0 != null) {
                    function0.invoke();
                    Unit unit = Unit.INSTANCE;
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.core.util.Supplier
    public Drawable get() {
        Drawable.ConstantState constantState;
        MutableLiveData<IconState> iconState;
        if (this.type != LiveIconManager.Type.NONE) {
            AppItem appItem = this.appItem.get();
            if (((appItem == null || (iconState = appItem.getIconState()) == null) ? null : iconState.getValue()) == IconState.NONE) {
                IconView iconView = this.view.get();
                if (iconView != null) {
                    if (!Intrinsics.areEqual(this.lastUpdatedTime, this.type.formatter().format(LocalDateTime.now())) || this.localIcon == null) {
                        BuildersKt__Builders_commonKt.launch$default(ViewExtensionKt.getViewScope(iconView.getView()), Dispatchers.getDefault(), null, new LiveIconSupplier$get$1$1(this, iconView, null), 2, null);
                    }
                }
                Drawable drawable = this.localIcon;
                if (drawable != null && (constantState = drawable.getConstantState()) != null) {
                    return constantState.newDrawable();
                }
            }
        }
        return null;
    }

    @Override // com.honeyspace.common.iconview.IconSupplier
    public void updateIcon() {
        this.localIcon = null;
    }
}
