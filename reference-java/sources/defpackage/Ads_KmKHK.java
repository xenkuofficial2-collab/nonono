package defpackage;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import dalvik.system.DelegateLastClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class Ads_KmKHK {
    public static Ads_f02 ETXmI = null;
    public static Boolean HFMOOd6dn = null;
    public static Ads_pz1 QVd7WzeM = null;
    public static int UgSSdblux = -1;
    public static Boolean ezDzCv6;
    public static boolean l844Z;
    public static String ul9uLJUM;
    public final Context f6rOkeW;
    public static final ThreadLocal pCMOplmOO = new ThreadLocal();
    public static final fhuwURNv ADIKda = new fhuwURNv(4);
    public static final MLInfer_cn AAWjF6fH = new MLInfer_cn(21, 0);
    public static final UI_ap whjgU = new UI_ap(23);

    public Ads_KmKHK(Context context) {
        this.f6rOkeW = context;
    }

    public static void HFMOOd6dn(ClassLoader classLoader) {
        try {
            Ads_f02 f02Var = null;
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder != null) {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                f02Var = queryLocalInterface instanceof Ads_f02 ? (Ads_f02) queryLocalInterface : new Ads_f02(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2", 1);
            }
            ETXmI = f02Var;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            throw new MHitOO("Failed to instantiate dynamite loader", e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0137, code lost:
    
        if (r7 != false) goto L92;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int UgSSdblux(Context context, boolean Ads_z, boolean z2) {
        Exception exc;
        Throwable th;
        Cursor query;
        MatrixCursor matrixCursor;
        boolean z3;
        MatrixCursor matrixCursor2 = null;
        try {
            try {
                boolean Ads_z4 = true;
                Uri build = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != Ads_z ? "api" : "api_force_staging").appendPath(ModuleDescriptor.MODULE_ID).appendQueryParameter("requestStartUptime", String.valueOf(((Long) ADIKda.get()).longValue())).build();
                ContentProviderClient acquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(build);
                boolean z5 = false;
                if (acquireUnstableContentProviderClient != null) {
                    try {
                        query = acquireUnstableContentProviderClient.query(build, null, null, null, null);
                    } catch (RemoteException unused) {
                    } catch (Throwable th2) {
                        acquireUnstableContentProviderClient.release();
                        throw th2;
                    }
                    if (query != null) {
                        try {
                            int count = query.getCount();
                            int columnCount = query.getColumnCount();
                            matrixCursor = new MatrixCursor(query.getColumnNames(), count);
                            for (int i = 0; i < count; i++) {
                                if (!query.moveToPosition(i)) {
                                    throw new RemoteException("Cursor read incomplete (ContentProvider dead?)");
                                }
                                Object[] objArr = new Object[columnCount];
                                for (int i2 = 0; i2 < columnCount; i2++) {
                                    int type = query.getType(i2);
                                    if (type == 0) {
                                        objArr[i2] = null;
                                    } else if (type == 1) {
                                        objArr[i2] = Long.valueOf(query.getLong(i2));
                                    } else if (type == 2) {
                                        objArr[i2] = Double.valueOf(query.getDouble(i2));
                                    } else if (type == 3) {
                                        objArr[i2] = query.getString(i2);
                                    } else {
                                        if (type != 4) {
                                            throw new RemoteException("Unknown column type");
                                        }
                                        objArr[i2] = query.getBlob(i2);
                                    }
                                }
                                matrixCursor.addRow(objArr);
                            }
                            query.close();
                            acquireUnstableContentProviderClient.release();
                            if (matrixCursor != null) {
                                try {
                                    if (matrixCursor.moveToFirst()) {
                                        int i3 = matrixCursor.getInt(0);
                                        if (i3 > 0) {
                                            synchronized (Ads_KmKHK.class) {
                                                try {
                                                    ul9uLJUM = matrixCursor.getString(2);
                                                    int columnIndex = matrixCursor.getColumnIndex("loaderVersion");
                                                    if (columnIndex >= 0) {
                                                        UgSSdblux = matrixCursor.getInt(columnIndex);
                                                    }
                                                    int columnIndex2 = matrixCursor.getColumnIndex("disableStandaloneDynamiteLoader2");
                                                    if (columnIndex2 >= 0) {
                                                        z3 = matrixCursor.getInt(columnIndex2) != 0;
                                                        l844Z = z3;
                                                    } else {
                                                        z3 = false;
                                                    }
                                                } finally {
                                                }
                                            }
                                            by1 by1Var = (by1) pCMOplmOO.get();
                                            if (by1Var == null || by1Var.f6rOkeW != null) {
                                                Ads_z4 = false;
                                            } else {
                                                by1Var.f6rOkeW = matrixCursor;
                                            }
                                            z5 = z3;
                                        }
                                        matrixCursor2 = matrixCursor;
                                        if (z2 && z5) {
                                            throw new MHitOO("forcing fallback to container DynamiteLoader impl");
                                        }
                                        if (matrixCursor2 != null) {
                                            matrixCursor2.close();
                                        }
                                        return i3;
                                    }
                                } catch (Exception e) {
                                    exc = e;
                                    if (exc instanceof MHitOO) {
                                        throw exc;
                                    }
                                    String message = exc.getMessage();
                                    StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 25);
                                    sb.append("V2 version check failed: ");
                                    sb.append(message);
                                    throw new MHitOO(sb.toString(), exc);
                                } catch (Throwable th3) {
                                    th = th3;
                                    matrixCursor2 = matrixCursor;
                                    if (matrixCursor2 == null) {
                                        throw th;
                                    }
                                    matrixCursor2.close();
                                    throw th;
                                }
                            }
                            throw new MHitOO("Failed to connect to dynamite module ContentResolver.");
                        } catch (Throwable th4) {
                            try {
                                query.close();
                                throw th4;
                            } catch (Throwable th5) {
                                th4.addSuppressed(th5);
                                throw th4;
                            }
                        }
                    }
                    acquireUnstableContentProviderClient.release();
                }
                matrixCursor = null;
                if (matrixCursor != null) {
                }
                throw new MHitOO("Failed to connect to dynamite module ContentResolver.");
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Exception e2) {
            exc = e2;
        }
    }

    public static Ads_KmKHK ezDzCv6(Context context, UI_ap apVar) {
        long j;
        long j2;
        Ads_KmKHK kmKHK;
        int i;
        Boolean bool;
        PXDHu LJVHr;
        Ads_f02 f02Var;
        boolean Ads_z;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new MHitOO("null application Context");
        }
        ThreadLocal threadLocal = pCMOplmOO;
        by1 by1Var = (by1) threadLocal.get();
        by1 by1Var2 = new by1();
        threadLocal.set(by1Var2);
        fhuwURNv fhuwurnv = ADIKda;
        Long l = (Long) fhuwurnv.get();
        long longValue = l.longValue();
        try {
            j2 = 0;
            try {
                fhuwurnv.set(Long.valueOf(SystemClock.uptimeMillis()));
                C9ZOf8Kr8 whjgU2 = apVar.whjgU(context, AAWjF6fH);
                j = longValue;
                try {
                    new StringBuilder(ModuleDescriptor.MODULE_ID.length() + 26 + String.valueOf(whjgU2.f6rOkeW).length() + 19 + ModuleDescriptor.MODULE_ID.length() + 1 + String.valueOf(whjgU2.whjgU).length());
                    int i2 = whjgU2.ezDzCv6;
                    if (i2 != 0) {
                        if (i2 == -1) {
                            if (whjgU2.f6rOkeW != 0) {
                                i2 = -1;
                            }
                        }
                        if (i2 != 1 || whjgU2.whjgU != 0) {
                            if (i2 == -1) {
                                "Selected local version Ads_of ".concat(ModuleDescriptor.MODULE_ID);
                                Ads_KmKHK kmKHK2 = new Ads_KmKHK(applicationContext);
                                if (j == 0) {
                                    fhuwurnv.remove();
                                } else {
                                    fhuwurnv.set(l);
                                }
                                Cursor cursor = by1Var2.f6rOkeW;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                threadLocal.set(by1Var);
                                return kmKHK2;
                            }
                            if (i2 != 1) {
                                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 36);
                                sb.append("VersionPolicy returned invalid code:");
                                sb.append(i2);
                                throw new MHitOO(sb.toString());
                            }
                            try {
                                i = whjgU2.whjgU;
                            } catch (MHitOO e) {
                                new StringBuilder(String.valueOf(e.getMessage()).length() + 30);
                                int i3 = whjgU2.f6rOkeW;
                                if (i3 == 0 || apVar.whjgU(context, new yvIgG(i3, 9)).ezDzCv6 != -1) {
                                    throw new MHitOO("Remote load failed. No local fallback found.", e);
                                }
                                "Selected local version Ads_of ".concat(ModuleDescriptor.MODULE_ID);
                                kmKHK = new Ads_KmKHK(applicationContext);
                            }
                            try {
                                synchronized (Ads_KmKHK.class) {
                                    if (!l844Z(context)) {
                                        throw new MHitOO("Remote loading disabled");
                                    }
                                    bool = ezDzCv6;
                                }
                                if (bool == null) {
                                    throw new MHitOO("Failed to determine which loading route to use.");
                                }
                                if (bool.booleanValue()) {
                                    new StringBuilder(ModuleDescriptor.MODULE_ID.length() + 40 + String.valueOf(i).length());
                                    synchronized (Ads_KmKHK.class) {
                                        f02Var = ETXmI;
                                    }
                                    if (f02Var == null) {
                                        throw new MHitOO("DynamiteLoaderV2 was not cached.");
                                    }
                                    by1 by1Var3 = (by1) threadLocal.get();
                                    if (by1Var3 == null || by1Var3.f6rOkeW == null) {
                                        throw new MHitOO("No result cursor");
                                    }
                                    Context applicationContext2 = context.getApplicationContext();
                                    Cursor cursor2 = by1Var3.f6rOkeW;
                                    new Pb4JcqXq(null);
                                    synchronized (Ads_KmKHK.class) {
                                        Ads_z = UgSSdblux >= 2;
                                    }
                                    Context context2 = (Context) Pb4JcqXq.VyNX2(Ads_z ? f02Var.LJVHr(new Pb4JcqXq(applicationContext2), i, new Pb4JcqXq(cursor2)) : f02Var.ubMtR(new Pb4JcqXq(applicationContext2), i, new Pb4JcqXq(cursor2)));
                                    if (context2 == null) {
                                        throw new MHitOO("Failed to get module context");
                                    }
                                    kmKHK = new Ads_KmKHK(context2);
                                } else {
                                    new StringBuilder(ModuleDescriptor.MODULE_ID.length() + 40 + String.valueOf(i).length());
                                    Ads_pz1 pCMOplmOO2 = pCMOplmOO(context);
                                    if (pCMOplmOO2 == null) {
                                        throw new MHitOO("Failed to create IDynamiteLoader.");
                                    }
                                    Parcel vnhhF08tq = pCMOplmOO2.vnhhF08tq(pCMOplmOO2.rinpGNjq6(), 6);
                                    int readInt = vnhhF08tq.readInt();
                                    vnhhF08tq.recycle();
                                    if (readInt >= 3) {
                                        by1 by1Var4 = (by1) threadLocal.get();
                                        if (by1Var4 == null) {
                                            throw new MHitOO("No cached result cursor holder");
                                        }
                                        LJVHr = pCMOplmOO2.owLafKR(new Pb4JcqXq(context), i, new Pb4JcqXq(by1Var4.f6rOkeW));
                                    } else {
                                        LJVHr = readInt == 2 ? pCMOplmOO2.LJVHr(new Pb4JcqXq(context), i) : pCMOplmOO2.ubMtR(new Pb4JcqXq(context), i);
                                    }
                                    Object VyNX2 = Pb4JcqXq.VyNX2(LJVHr);
                                    if (VyNX2 == null) {
                                        throw new MHitOO("Failed to load remote module.");
                                    }
                                    kmKHK = new Ads_KmKHK((Context) VyNX2);
                                }
                                if (j == 0) {
                                    ADIKda.remove();
                                } else {
                                    ADIKda.set(l);
                                }
                                Cursor cursor3 = by1Var2.f6rOkeW;
                                if (cursor3 != null) {
                                    cursor3.close();
                                }
                                pCMOplmOO.set(by1Var);
                                return kmKHK;
                            } catch (MHitOO e2) {
                                throw e2;
                            } catch (RemoteException e3) {
                                throw new MHitOO("Failed to load remote module.", e3);
                            } catch (Throwable th) {
                                throw new MHitOO("Failed to load remote module.", th);
                            }
                        }
                    }
                    int i4 = whjgU2.f6rOkeW;
                    int i5 = whjgU2.whjgU;
                    StringBuilder sb2 = new StringBuilder(ModuleDescriptor.MODULE_ID.length() + 46 + String.valueOf(i4).length() + 23 + String.valueOf(i5).length() + 1);
                    sb2.append("No acceptable module com.google.android.gms.ads.dynamite found. Local version Net_is ");
                    sb2.append(i4);
                    sb2.append(" and remote version Net_is ");
                    sb2.append(i5);
                    sb2.append(".");
                    throw new MHitOO(sb2.toString());
                } catch (Throwable th2) {
                    th = th2;
                    if (j == j2) {
                        ADIKda.remove();
                    } else {
                        ADIKda.set(l);
                    }
                    Cursor cursor4 = by1Var2.f6rOkeW;
                    if (cursor4 != null) {
                        cursor4.close();
                    }
                    pCMOplmOO.set(by1Var);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                j = longValue;
            }
        } catch (Throwable th4) {
            th = th4;
            j = longValue;
            j2 = 0;
        }
    }

    public static int f6rOkeW(Context context) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb = new StringBuilder(ModuleDescriptor.MODULE_ID.length() + 61);
            sb.append("com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor");
            Class<?> loadClass = classLoader.loadClass(sb.toString());
            Field declaredField = loadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = loadClass.getDeclaredField("MODULE_VERSION");
            if (EffectDef_mkhcLAB.IexGxNR(declaredField.get(null), ModuleDescriptor.MODULE_ID)) {
                return declaredField2.getInt(null);
            }
            new StringBuilder(String.valueOf(declaredField.get(null)).length() + 50 + ModuleDescriptor.MODULE_ID.length() + 1);
            return 0;
        } catch (ClassNotFoundException unused) {
            new StringBuilder(ModuleDescriptor.MODULE_ID.length() + 45);
            return 0;
        } catch (Exception e) {
            "Failed to load module descriptor class: ".concat(String.valueOf(e.getMessage()));
            return 0;
        }
    }

    public static boolean l844Z(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(HFMOOd6dn)) {
            return true;
        }
        boolean Ads_z = false;
        if (HFMOOd6dn == null) {
            ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", Build.VERSION.SDK_INT >= 29 ? 268435456 : 0);
            if (eOtbc5OOe.whjgU.ezDzCv6(context, 10000000) == 0 && resolveContentProvider != null && "com.google.android.gms".equals(resolveContentProvider.packageName)) {
                Ads_z = true;
            }
            HFMOOd6dn = Boolean.valueOf(Ads_z);
            if (Ads_z && (applicationInfo = resolveContentProvider.applicationInfo) != null && (applicationInfo.flags & Token.FINALLY) == 0) {
                l844Z = true;
            }
        }
        return Ads_z;
    }

    public static Ads_pz1 pCMOplmOO(Context context) {
        Ads_pz1 pz1Var;
        synchronized (Ads_KmKHK.class) {
            Ads_pz1 pz1Var2 = QVd7WzeM;
            if (pz1Var2 != null) {
                return pz1Var2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    pz1Var = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    pz1Var = queryLocalInterface instanceof Ads_pz1 ? (Ads_pz1) queryLocalInterface : new Ads_pz1(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader", 1);
                }
                if (pz1Var != null) {
                    QVd7WzeM = pz1Var;
                    return pz1Var;
                }
            } catch (Exception e) {
                new StringBuilder(String.valueOf(e.getMessage()).length() + 45);
            }
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0164, code lost:
    
        if (r3 != false) goto L102;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int ul9uLJUM(Context context, boolean Ads_z) {
        Field declaredField;
        Throwable th;
        RemoteException e;
        int readInt;
        Cursor cursor;
        try {
            synchronized (Ads_KmKHK.class) {
                Boolean bool = ezDzCv6;
                boolean z2 = true;
                Cursor cursor2 = null;
                if (bool == null) {
                    try {
                        declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteModule$DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e2) {
                        new StringBuilder(e2.toString().length() + 30);
                        bool = Boolean.FALSE;
                    }
                    synchronized (declaredField.getDeclaringClass()) {
                        ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                        if (classLoader == ClassLoader.getSystemClassLoader()) {
                            bool = Boolean.FALSE;
                        } else if (classLoader != null) {
                            try {
                                HFMOOd6dn(classLoader);
                            } catch (MHitOO unused) {
                            }
                            bool = Boolean.TRUE;
                        } else {
                            if (!l844Z(context)) {
                                return 0;
                            }
                            if (!l844Z) {
                                Boolean bool2 = Boolean.TRUE;
                                if (!bool2.equals(null)) {
                                    try {
                                        int UgSSdblux2 = UgSSdblux(context, Ads_z, true);
                                        String str = ul9uLJUM;
                                        if (str != null && !str.isEmpty()) {
                                            ClassLoader ofb4fG = EffectDef_s4.ofb4fG();
                                            if (ofb4fG == null) {
                                                if (Build.VERSION.SDK_INT >= 29) {
                                                    String str2 = ul9uLJUM;
                                                    GLRender_Nah0nt.rj2oTU(str2);
                                                    ofb4fG = new DelegateLastClassLoader(str2, ClassLoader.getSystemClassLoader());
                                                } else {
                                                    String str3 = ul9uLJUM;
                                                    GLRender_Nah0nt.rj2oTU(str3);
                                                    ofb4fG = new jz(str3, ClassLoader.getSystemClassLoader());
                                                }
                                            }
                                            HFMOOd6dn(ofb4fG);
                                            declaredField.set(null, ofb4fG);
                                            ezDzCv6 = bool2;
                                            return UgSSdblux2;
                                        }
                                        return UgSSdblux2;
                                    } catch (MHitOO unused2) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    }
                                }
                            }
                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                            bool = Boolean.FALSE;
                        }
                        ezDzCv6 = bool;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return UgSSdblux(context, Ads_z, false);
                    } catch (MHitOO e3) {
                        new StringBuilder(String.valueOf(e3.getMessage()).length() + 42);
                        return 0;
                    }
                }
                Ads_pz1 pCMOplmOO2 = pCMOplmOO(context);
                try {
                    if (pCMOplmOO2 == null) {
                        return 0;
                    }
                    try {
                        Parcel vnhhF08tq = pCMOplmOO2.vnhhF08tq(pCMOplmOO2.rinpGNjq6(), 6);
                        int readInt2 = vnhhF08tq.readInt();
                        vnhhF08tq.recycle();
                        if (readInt2 < 3) {
                            if (readInt2 == 2) {
                                Pb4JcqXq pb4JcqXq = new Pb4JcqXq(context);
                                Parcel rinpGNjq6 = pCMOplmOO2.rinpGNjq6();
                                wl.whjgU(rinpGNjq6, pb4JcqXq);
                                rinpGNjq6.writeString(ModuleDescriptor.MODULE_ID);
                                rinpGNjq6.writeInt(Ads_z ? 1 : 0);
                                Parcel vnhhF08tq2 = pCMOplmOO2.vnhhF08tq(rinpGNjq6, 5);
                                readInt = vnhhF08tq2.readInt();
                                vnhhF08tq2.recycle();
                            } else {
                                Pb4JcqXq pb4JcqXq2 = new Pb4JcqXq(context);
                                Parcel rinpGNjq62 = pCMOplmOO2.rinpGNjq6();
                                wl.whjgU(rinpGNjq62, pb4JcqXq2);
                                rinpGNjq62.writeString(ModuleDescriptor.MODULE_ID);
                                rinpGNjq62.writeInt(Ads_z ? 1 : 0);
                                Parcel vnhhF08tq3 = pCMOplmOO2.vnhhF08tq(rinpGNjq62, 3);
                                readInt = vnhhF08tq3.readInt();
                                vnhhF08tq3.recycle();
                            }
                            return readInt;
                        }
                        ThreadLocal threadLocal = pCMOplmOO;
                        by1 by1Var = (by1) threadLocal.get();
                        if (by1Var != null && (cursor = by1Var.f6rOkeW) != null) {
                            return cursor.getInt(0);
                        }
                        Cursor cursor3 = (Cursor) Pb4JcqXq.VyNX2(pCMOplmOO2.czBZ9f(new Pb4JcqXq(context), Ads_z, ((Long) ADIKda.get()).longValue()));
                        if (cursor3 != null) {
                            try {
                                if (cursor3.moveToFirst()) {
                                    int i = cursor3.getInt(0);
                                    if (i > 0) {
                                        by1 by1Var2 = (by1) threadLocal.get();
                                        if (by1Var2 == null || by1Var2.f6rOkeW != null) {
                                            z2 = false;
                                        } else {
                                            by1Var2.f6rOkeW = cursor3;
                                        }
                                    }
                                    cursor2 = cursor3;
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    return i;
                                }
                            } catch (RemoteException e4) {
                                e = e4;
                                cursor2 = cursor3;
                                new StringBuilder(String.valueOf(e.getMessage()).length() + 42);
                                if (cursor2 == null) {
                                    return 0;
                                }
                                cursor2.close();
                                return 0;
                            } catch (Throwable th2) {
                                th = th2;
                                cursor2 = cursor3;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                throw th;
                            }
                        }
                        if (cursor3 == null) {
                            return 0;
                        }
                        cursor3.close();
                        return 0;
                    } catch (RemoteException e5) {
                        e = e5;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            try {
                GLRender_Nah0nt.rj2oTU(context);
            } catch (Exception unused3) {
            }
            throw th4;
        }
    }

    public final IBinder whjgU(String str) {
        try {
            return (IBinder) this.f6rOkeW.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e) {
            throw new MHitOO("Failed to instantiate module class: ".concat(str), e);
        }
    }
}
