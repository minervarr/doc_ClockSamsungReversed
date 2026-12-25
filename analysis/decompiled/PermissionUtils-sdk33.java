package com.sec.android.app.clockpackage.common.util;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlarmManager;
import android.app.AlertDialog;
import android.app.KeyguardManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.PermissionGroupInfo;
import android.content.pm.PermissionInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.sec.android.app.clockpackage.common.feature.Feature;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f9959a = {"android.permission.READ_MEDIA_AUDIO"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f9960b = {"android.permission.POST_NOTIFICATIONS"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final HashMap<String, String> f9961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static AlertDialog f9962d;

    static {
        HashMap<String, String> map = new HashMap<>();
        f9961c = map;
        map.put("android.permission.READ_MEDIA_AUDIO", "android.permission-group.UNDEFINED");
        map.put("android.permission.POST_NOTIFICATIONS", "android.permission-group.NOTIFICATIONS");
    }

    public static boolean A(int[] iArr) {
        if (iArr.length < 1) {
            return false;
        }
        for (int i10 : iArr) {
            if (i10 != 0) {
                return false;
            }
        }
        return true;
    }

    private static void g(Context context, LinearLayout linearLayout, String str) {
        View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(a7.f.permission_list_item, (ViewGroup) null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        ImageView imageView = (ImageView) viewInflate.findViewById(a7.e.icon);
        TextView textView = (TextView) viewInflate.findViewById(a7.e.name);
        imageView.setImageDrawable(i(context, str));
        textView.setText(h(context, str));
        linearLayout.addView(viewInflate, layoutParams);
    }

    private static String h(Context context, String str) {
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return null;
            }
            PermissionInfo permissionInfo = packageManager.getPermissionInfo(str, 128);
            HashMap<String, String> map = f9961c;
            String str2 = map.containsKey(str) ? map.get(str) : permissionInfo.group;
            if (str2 == null) {
                return null;
            }
            PermissionGroupInfo permissionGroupInfo = packageManager.getPermissionGroupInfo(str2, 128);
            return permissionGroupInfo.labelRes != 0 ? context.getResources().getString(permissionGroupInfo.labelRes) : context.getResources().getString(a7.g.storage);
        } catch (PackageManager.NameNotFoundException e10) {
            m.h("PermissionUtils", "PackageManager.NameNotFoundException : " + e10);
            return null;
        } catch (Exception e11) {
            m.h("PermissionUtils", "Exception : " + e11);
            return null;
        }
    }

    public static Drawable i(Context context, String str) {
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return null;
            }
            PermissionInfo permissionInfo = packageManager.getPermissionInfo(str, 128);
            HashMap<String, String> map = f9961c;
            String str2 = map.containsKey(str) ? map.get(str) : permissionInfo.group;
            if (str2 == null) {
                return null;
            }
            int i10 = packageManager.getPermissionGroupInfo(str2, 128).icon;
            return i10 != 0 ? context.getDrawable(i10) : context.getDrawable(a7.d.ic_ringtone);
        } catch (PackageManager.NameNotFoundException e10) {
            m.h("PermissionUtils", "PackageManager.NameNotFoundException " + e10);
            return null;
        } catch (Exception e11) {
            m.h("PermissionUtils", "Exception : " + e11);
            return null;
        }
    }

    private static String[] j(int i10) {
        if (i10 == 1) {
            return f9959a;
        }
        if (i10 == 103) {
            return f9960b;
        }
        return null;
    }

    public static boolean k(Context context) {
        return n(context, f9959a);
    }

    public static boolean l(Context context) {
        return n(context, f9960b);
    }

    public static boolean m(Context context) {
        boolean zCanScheduleExactAlarms = Feature.Z() ? ((AlarmManager) context.getSystemService("alarm")).canScheduleExactAlarms() : true;
        m.a("PermissionUtils", "hasPermissionScheduleExactAlarm=" + zCanScheduleExactAlarms);
        return zCanScheduleExactAlarms;
    }

    private static boolean n(Context context, String[] strArr) {
        m.g("PermissionUtils", "hasPermissions");
        if (context == null) {
            m.g("PermissionUtils", "context is null");
            return false;
        }
        for (String str : strArr) {
            if (androidx.core.content.a.a(context, str) != 0) {
                m.g("PermissionUtils", "PERMISSION_DENIED : " + str);
                return false;
            }
            m.g("PermissionUtils", "PERMISSION_GRANTED : " + str);
        }
        return true;
    }

    public static boolean o(Context context, String str) {
        try {
            PackageManager packageManager = context.getPackageManager();
            Object objInvoke = packageManager.getClass().getMethod("isPermissionRevokedByUserFixed", String.class, String.class).invoke(packageManager, str, context.getPackageName());
            if (objInvoke instanceof Boolean) {
                return ((Boolean) objInvoke).booleanValue();
            }
        } catch (Exception e10) {
            m.e("PermissionUtils", e10.getMessage());
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void r(Context context, DialogInterface dialogInterface, int i10) {
        m.g("PermissionUtils", "setting");
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setData(Uri.parse("package:com.sec.android.app.clockpackage"));
        intent.setFlags(276824064);
        intent.putExtra("hideInfoButton", true);
        Bundle bundle = new Bundle();
        bundle.putString(":settings:fragment_args_key", "permission_settings");
        intent.putExtra(":settings:show_fragment_args", bundle);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void s(Context context, DialogInterface dialogInterface, int i10) {
        m.g("PermissionUtils", "cancel");
        ((Activity) context).finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void t(Context context, DialogInterface dialogInterface) {
        m.g("PermissionUtils", "cancel");
        ((Activity) context).finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void u(Context context, DialogInterface dialogInterface, int i10) {
        m.g("PermissionUtils", "setting");
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setData(Uri.parse("package:com.sec.android.app.clockpackage"));
        intent.setFlags(276856832);
        intent.putExtra("hideInfoButton", true);
        Bundle bundle = new Bundle();
        bundle.putString(":settings:fragment_args_key", "permission_settings");
        intent.putExtra(":settings:show_fragment_args", bundle);
        PendingIntent activity = PendingIntent.getActivity(context, 0, intent, 201326592);
        KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
        Intent intent2 = new Intent();
        intent2.putExtra("showCoverToast", true);
        intent2.putExtra("ignoreKeyguardState", true);
        keyguardManager.semSetPendingIntentAfterUnlock(activity, intent2);
        ((Activity) context).finish();
    }

    public static void v() {
        AlertDialog alertDialog = f9962d;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    public static void w(Activity activity, int i10) {
        if (activity == null) {
            m.g("PermissionUtils", "activity is null");
        } else {
            androidx.core.app.a.j(activity, j(i10), i10);
        }
    }

    @SuppressLint({"NewApi"})
    public static boolean x(Activity activity) {
        if (m(activity)) {
            return true;
        }
        Intent intent = new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM");
        intent.setData(Uri.parse("package:" + activity.getApplicationContext().getPackageName()));
        activity.startActivityForResult(intent, 11);
        return false;
    }

    public static AlertDialog y(final Context context, String str, int i10, String str2) {
        ScrollView scrollView = (ScrollView) View.inflate(context, a7.f.permission_popup, null);
        LinearLayout linearLayout = (LinearLayout) scrollView.findViewById(a7.e.permission);
        AlertDialog.Builder builder = new AlertDialog.Builder(context, a7.h.MyCustomThemeForDialog);
        ((TextView) linearLayout.findViewById(a7.e.description)).setText(Html.fromHtml(context.getString(i10, "<b>" + str + "</b>"), 0));
        g(context, linearLayout, str2);
        builder.setView(scrollView);
        builder.setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.sec.android.app.clockpackage.common.util.u
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                m.g("PermissionUtils", "cancel");
            }
        });
        builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.sec.android.app.clockpackage.common.util.q
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                m.g("PermissionUtils", "cancel");
            }
        });
        builder.setPositiveButton(a7.g.setting, new DialogInterface.OnClickListener() { // from class: com.sec.android.app.clockpackage.common.util.t
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                v.r(context, dialogInterface, i11);
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        f9962d = alertDialogCreate;
        alertDialogCreate.show();
        return f9962d;
    }

    public static AlertDialog z(final Context context, String str, int i10, String str2) {
        ScrollView scrollView = (ScrollView) View.inflate(context, a7.f.permission_popup, null);
        LinearLayout linearLayout = (LinearLayout) scrollView.findViewById(a7.e.permission);
        AlertDialog.Builder builder = new AlertDialog.Builder(context, a7.h.MyCustomThemeForDialog);
        ((TextView) linearLayout.findViewById(a7.e.description)).setText(Html.fromHtml(context.getString(i10, "<b>" + str + "</b>"), 0));
        g(context, linearLayout, str2);
        builder.setView(scrollView);
        builder.setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.sec.android.app.clockpackage.common.util.s
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                v.s(context, dialogInterface, i11);
            }
        });
        builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.sec.android.app.clockpackage.common.util.p
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                v.t(context, dialogInterface);
            }
        });
        builder.setPositiveButton(a7.g.setting, new DialogInterface.OnClickListener() { // from class: com.sec.android.app.clockpackage.common.util.r
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                v.u(context, dialogInterface, i11);
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        f9962d = alertDialogCreate;
        alertDialogCreate.show();
        return f9962d;
    }
}
