package com.honeyspace.common.iconview;

import C8.C0326a0;
import android.graphics.Bitmap;
import android.os.UserHandle;
import com.honeyspace.common.constants.ParserConstants;
import com.honeyspace.common.stub.SamsungAccountManager;
import com.honeyspace.sdk.source.entity.ComponentKey;
import com.honeyspace.ui.common.dump.DBDumpHelper;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003*+,B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u001f\u001a\u00020\u001b2\b\u0010 \u001a\u0004\u0018\u00010\u00112\u001c\b\u0002\u0010\u001e\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0019JV\u0010!\u001a\u00020\u001b2N\u0010\"\u001aJ\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b( \u0012'\u0012%\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0019¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0019J\u0006\u0010#\u001a\u00020\u001bJ\u0006\u0010$\u001a\u00020\u001bJ\u0006\u0010%\u001a\u00020\u001bJ0\u0010&\u001a\u00020\u001b2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00112\u001c\b\u0002\u0010\u001e\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0019J\"\u0010\u001e\u001a\u00020\u001b2\u0018\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019H\u0002J\u0010\u0010'\u001a\u0004\u0018\u00010\u00062\u0006\u0010(\u001a\u00020)R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001f\u0010\n\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\f0\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000RG\u0010\u0018\u001a;\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012'\u0012%\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0019¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/honeyspace/common/iconview/LiveIconManager;", "", "<init>", "()V", "icons", "", "Lcom/honeyspace/common/iconview/LiveIconManager$LiveIconKey;", "Lcom/honeyspace/common/iconview/LiveIconManager$Icon;", "getIcons", "()Ljava/util/Map;", "updateEvent", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Ljava/time/LocalDateTime;", "kotlin.jvm.PlatformType", "getUpdateEvent", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "localDateString", "", "localTimeString", "SECOND_MILLIS", "", "MINUTE_MILLIS", "timer", "Lkotlinx/coroutines/Job;", "liveIconClearCallback", "Lkotlin/Function2;", "Landroid/os/UserHandle;", "", "Lkotlin/ParameterName;", "name", "removeCacheAndDb", "clear", "packageName", "registerLiveIconCallback", "callback", "init", "createTimer", "cancelTimer", "clearIconMap", "createKey", "component", "Lcom/honeyspace/sdk/source/entity/ComponentKey;", DBDumpHelper.ICON_DB_NAME, "LiveIconKey", "Type", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LiveIconManager {
    private static final long MINUTE_MILLIS = 60000;
    private static final long SECOND_MILLIS = 1000;
    private static Function2<? super String, ? super Function2<? super String, ? super UserHandle, Unit>, Unit> liveIconClearCallback;
    private static String localDateString;
    private static String localTimeString;
    private static Job timer;
    public static final LiveIconManager INSTANCE = new LiveIconManager();
    private static final Map<LiveIconKey, Icon> icons = new LinkedHashMap();
    private static final MutableStateFlow<LocalDateTime> updateEvent = StateFlowKt.MutableStateFlow(LocalDateTime.now());

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/honeyspace/common/iconview/LiveIconManager$Icon;", "", ParserConstants.ATTR_ICON, "Landroid/graphics/Bitmap;", "updatedDateTime", "", "<init>", "(Landroid/graphics/Bitmap;Ljava/lang/String;)V", "getIcon", "()Landroid/graphics/Bitmap;", "setIcon", "(Landroid/graphics/Bitmap;)V", "getUpdatedDateTime", "()Ljava/lang/String;", "setUpdatedDateTime", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Icon {
        private Bitmap icon;
        private String updatedDateTime;

        public Icon(Bitmap icon, String updatedDateTime) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(updatedDateTime, "updatedDateTime");
            this.icon = icon;
            this.updatedDateTime = updatedDateTime;
        }

        public static /* synthetic */ Icon copy$default(Icon icon, Bitmap bitmap, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                bitmap = icon.icon;
            }
            if ((i & 2) != 0) {
                str = icon.updatedDateTime;
            }
            return icon.copy(bitmap, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Bitmap getIcon() {
            return this.icon;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUpdatedDateTime() {
            return this.updatedDateTime;
        }

        public final Icon copy(Bitmap icon, String updatedDateTime) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(updatedDateTime, "updatedDateTime");
            return new Icon(icon, updatedDateTime);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.areEqual(this.icon, icon.icon) && Intrinsics.areEqual(this.updatedDateTime, icon.updatedDateTime);
        }

        public final Bitmap getIcon() {
            return this.icon;
        }

        public final String getUpdatedDateTime() {
            return this.updatedDateTime;
        }

        public int hashCode() {
            return this.updatedDateTime.hashCode() + (this.icon.hashCode() * 31);
        }

        public final void setIcon(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "<set-?>");
            this.icon = bitmap;
        }

        public final void setUpdatedDateTime(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.updatedDateTime = str;
        }

        public String toString() {
            return "Icon(icon=" + this.icon + ", updatedDateTime=" + this.updatedDateTime + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/honeyspace/common/iconview/LiveIconManager$LiveIconKey;", "", "type", "Lcom/honeyspace/common/iconview/LiveIconManager$Type;", "userHandle", "Landroid/os/UserHandle;", "<init>", "(Lcom/honeyspace/common/iconview/LiveIconManager$Type;Landroid/os/UserHandle;)V", "getType", "()Lcom/honeyspace/common/iconview/LiveIconManager$Type;", "getUserHandle", "()Landroid/os/UserHandle;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class LiveIconKey {
        private final Type type;
        private final UserHandle userHandle;

        public LiveIconKey(Type type, UserHandle userHandle) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(userHandle, "userHandle");
            this.type = type;
            this.userHandle = userHandle;
        }

        public static /* synthetic */ LiveIconKey copy$default(LiveIconKey liveIconKey, Type type, UserHandle userHandle, int i, Object obj) {
            if ((i & 1) != 0) {
                type = liveIconKey.type;
            }
            if ((i & 2) != 0) {
                userHandle = liveIconKey.userHandle;
            }
            return liveIconKey.copy(type, userHandle);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Type getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final UserHandle getUserHandle() {
            return this.userHandle;
        }

        public final LiveIconKey copy(Type type, UserHandle userHandle) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(userHandle, "userHandle");
            return new LiveIconKey(type, userHandle);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LiveIconKey)) {
                return false;
            }
            LiveIconKey liveIconKey = (LiveIconKey) other;
            return this.type == liveIconKey.type && Intrinsics.areEqual(this.userHandle, liveIconKey.userHandle);
        }

        public final Type getType() {
            return this.type;
        }

        public final UserHandle getUserHandle() {
            return this.userHandle;
        }

        public int hashCode() {
            return this.userHandle.hashCode() + (this.type.hashCode() * 31);
        }

        public String toString() {
            return "LiveIconKey(type=" + this.type + ", userHandle=" + this.userHandle + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\nH&j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\f"}, d2 = {"Lcom/honeyspace/common/iconview/LiveIconManager$Type;", "", "<init>", "(Ljava/lang/String;I)V", SamsungAccountManager.DEFAULT_COUNTRY_CODE, "CLOCK", "CALENDAR", "packageName", "", "formatter", "Ljava/time/format/DateTimeFormatter;", "Companion", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Type {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        public static final String PACKAGE_CALENDAR = "com.samsung.android.calendar";
        public static final String PACKAGE_CLOCK = "com.sec.android.app.clockpackage";
        private static final DateTimeFormatter dateFormatter;
        private static final DateTimeFormatter timeFormatter;
        public static final Type NONE = new NONE(SamsungAccountManager.DEFAULT_COUNTRY_CODE, 0);
        public static final Type CLOCK = new CLOCK("CLOCK", 1);
        public static final Type CALENDAR = new CALENDAR("CALENDAR", 2);

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/honeyspace/common/iconview/LiveIconManager.Type.CALENDAR", "Lcom/honeyspace/common/iconview/LiveIconManager$Type;", "packageName", "", "formatter", "Ljava/time/format/DateTimeFormatter;", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class CALENDAR extends Type {
            public CALENDAR(String str, int i) {
                super(str, i, null);
            }

            @Override // com.honeyspace.common.iconview.LiveIconManager.Type
            public DateTimeFormatter formatter() {
                DateTimeFormatter dateTimeFormatter = Type.dateFormatter;
                Intrinsics.checkNotNullExpressionValue(dateTimeFormatter, "access$getDateFormatter$cp(...)");
                return dateTimeFormatter;
            }

            @Override // com.honeyspace.common.iconview.LiveIconManager.Type
            public String packageName() {
                return Type.PACKAGE_CALENDAR;
            }
        }

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/honeyspace/common/iconview/LiveIconManager.Type.CLOCK", "Lcom/honeyspace/common/iconview/LiveIconManager$Type;", "packageName", "", "formatter", "Ljava/time/format/DateTimeFormatter;", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class CLOCK extends Type {
            public CLOCK(String str, int i) {
                super(str, i, null);
            }

            @Override // com.honeyspace.common.iconview.LiveIconManager.Type
            public DateTimeFormatter formatter() {
                DateTimeFormatter dateTimeFormatter = Type.timeFormatter;
                Intrinsics.checkNotNullExpressionValue(dateTimeFormatter, "access$getTimeFormatter$cp(...)");
                return dateTimeFormatter;
            }

            @Override // com.honeyspace.common.iconview.LiveIconManager.Type
            public String packageName() {
                return Type.PACKAGE_CLOCK;
            }
        }

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/honeyspace/common/iconview/LiveIconManager.Type.NONE", "Lcom/honeyspace/common/iconview/LiveIconManager$Type;", "packageName", "", "formatter", "Ljava/time/format/DateTimeFormatter;", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class NONE extends Type {
            public NONE(String str, int i) {
                super(str, i, null);
            }

            @Override // com.honeyspace.common.iconview.LiveIconManager.Type
            public DateTimeFormatter formatter() {
                DateTimeFormatter dateTimeFormatter = Type.timeFormatter;
                Intrinsics.checkNotNullExpressionValue(dateTimeFormatter, "access$getTimeFormatter$cp(...)");
                return dateTimeFormatter;
            }

            @Override // com.honeyspace.common.iconview.LiveIconManager.Type
            public String packageName() {
                return "";
            }
        }

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{NONE, CLOCK, CALENDAR};
        }

        static {
            Type[] typeArr$values = $values();
            $VALUES = typeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr$values);
            INSTANCE = new Companion(null);
            timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
            dateFormatter = DateTimeFormatter.ofPattern("dd");
        }

        public /* synthetic */ Type(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i);
        }

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        public abstract DateTimeFormatter formatter();

        public abstract String packageName();

        private Type(String str, int i) {
            super(str, i);
        }
    }

    /* JADX INFO: renamed from: com.honeyspace.common.iconview.LiveIconManager$createTimer$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.honeyspace.common.iconview.LiveIconManager$createTimer$1", f = "LiveIconManager.kt", i = {}, l = {73, 77, 80}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x009d  */
        /* JADX WARN: Code duplicated, block: B:23:0x00b3  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00d0 -> B:20:0x009d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 211
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.honeyspace.common.iconview.LiveIconManager.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        String string = LocalDateTime.now().toLocalDate().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        localDateString = string;
        String string2 = LocalDateTime.now().toLocalTime().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        localTimeString = string2;
    }

    private LiveIconManager() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void clear$default(LiveIconManager liveIconManager, String str, Function2 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            function2 = null;
        }
        liveIconManager.clear(str, function2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void clearIconMap$default(LiveIconManager liveIconManager, String str, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            function2 = null;
        }
        liveIconManager.clearIconMap(str, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit init$lambda$0(String str, Function2 function2) {
        INSTANCE.clearIconMap(str, function2);
        return Unit.INSTANCE;
    }

    private final void removeCacheAndDb(Function2<? super String, ? super UserHandle, Unit> removeCacheAndDb) {
        for (Map.Entry<LiveIconKey, Icon> entry : icons.entrySet()) {
            removeCacheAndDb.invoke(entry.getKey().getType().packageName(), entry.getKey().getUserHandle());
        }
    }

    public final void cancelTimer() {
        Job job = timer;
        if (job != null) {
            if (job == null) {
                Intrinsics.throwUninitializedPropertyAccessException("timer");
                job = null;
            }
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    public final void clear(String packageName, Function2<? super String, ? super UserHandle, Unit> removeCacheAndDb) {
        Function2<? super String, ? super Function2<? super String, ? super UserHandle, Unit>, Unit> function2 = liveIconClearCallback;
        if (function2 != null) {
            function2.invoke(packageName, removeCacheAndDb);
        }
    }

    public final void clearIconMap(String packageName, Function2<? super String, ? super UserHandle, Unit> removeCacheAndDb) {
        Map<LiveIconKey, Icon> map = icons;
        synchronized (map) {
            try {
                if (packageName == null) {
                    if (removeCacheAndDb != null) {
                        INSTANCE.removeCacheAndDb(removeCacheAndDb);
                    }
                    map.clear();
                } else {
                    Iterator<Map.Entry<LiveIconKey, Icon>> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(it.next().getKey().getType().packageName(), packageName)) {
                            it.remove();
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final LiveIconKey createKey(ComponentKey component) {
        Type type;
        Intrinsics.checkNotNullParameter(component, "component");
        if (Intrinsics.areEqual(component.getPackageName(), Type.PACKAGE_CLOCK)) {
            type = Type.CLOCK;
        } else {
            if (!Intrinsics.areEqual(component.getPackageName(), Type.PACKAGE_CALENDAR)) {
                return null;
            }
            type = Type.CALENDAR;
        }
        return new LiveIconKey(type, component.getUser());
    }

    public final void createTimer() {
        Job job = timer;
        if (job != null) {
            if (job == null) {
                Intrinsics.throwUninitializedPropertyAccessException("timer");
                job = null;
            }
            if (job.isActive()) {
                Job job2 = timer;
                if (job2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("timer");
                    job2 = null;
                }
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
        }
        timer = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AnonymousClass1(null), 3, null);
    }

    public final Map<LiveIconKey, Icon> getIcons() {
        return icons;
    }

    public final MutableStateFlow<LocalDateTime> getUpdateEvent() {
        return updateEvent;
    }

    public final void init() {
        registerLiveIconCallback(new C0326a0(12));
    }

    public final void registerLiveIconCallback(Function2<? super String, ? super Function2<? super String, ? super UserHandle, Unit>, Unit> callback) {
        liveIconClearCallback = callback;
    }
}
