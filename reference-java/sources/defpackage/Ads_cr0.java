package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.ads.internal.ClientApi;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class Ads_cr0 extends n8 implements oq {
    public final xq0 AAWjF6fH;
    public final er0 ADIKda;

    public Ads_cr0(er0 er0Var, xq0 xq0Var) {
        super("com.google.android.gms.ads.internal.client.IAdPreloader");
        this.ADIKda = er0Var;
        this.AAWjF6fH = xq0Var;
    }

    @Override // defpackage.oq
    public final void HB8Lld(Ads_nj njVar) {
    }

    public final boolean HEa3aGKs(String str) {
        boolean l844Z;
        er0 er0Var = this.ADIKda;
        synchronized (er0Var) {
            l844Z = er0Var.l844Z(str, PIWWIs.APP_OPEN_AD);
        }
        return l844Z;
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        el elVar = null;
        UI_r6 = null;
        UI_r6 = null;
        oo0 oo0Var = null;
        on onVar = null;
        switch (i) {
            case 1:
                ArrayList createTypedArrayList = parcel.createTypedArrayList(oo0.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloadCallback");
                    elVar = queryLocalInterface instanceof el ? (el) queryLocalInterface : new el(readStrongBinder, "com.google.android.gms.ads.internal.client.IAdPreloadCallback", 4);
                }
                o8.UgSSdblux(parcel);
                kwUGX(createTypedArrayList, elVar);
                parcel2.writeNoException();
                return true;
            case 2:
                String readString = parcel.readString();
                o8.UgSSdblux(parcel);
                boolean RWmEqU2p = RWmEqU2p(readString);
                parcel2.writeNoException();
                parcel2.writeInt(RWmEqU2p ? 1 : 0);
                return true;
            case 3:
                String readString2 = parcel.readString();
                o8.UgSSdblux(parcel);
                jo hO8gI = hO8gI(readString2);
                parcel2.writeNoException();
                o8.l844Z(parcel2, hO8gI);
                return true;
            case 4:
                String readString3 = parcel.readString();
                o8.UgSSdblux(parcel);
                boolean HEa3aGKs = HEa3aGKs(readString3);
                parcel2.writeNoException();
                parcel2.writeInt(HEa3aGKs ? 1 : 0);
                return true;
            case 5:
                String readString4 = parcel.readString();
                o8.UgSSdblux(parcel);
                t9 kcz1d = kcz1d(readString4);
                parcel2.writeNoException();
                o8.l844Z(parcel2, kcz1d);
                return true;
            case 6:
                String readString5 = parcel.readString();
                o8.UgSSdblux(parcel);
                boolean OK3eyrL = OK3eyrL(readString5);
                parcel2.writeNoException();
                parcel2.writeInt(OK3eyrL ? 1 : 0);
                return true;
            case 7:
                String readString6 = parcel.readString();
                o8.UgSSdblux(parcel);
                mi ufnX8BM = ufnX8BM(readString6);
                parcel2.writeNoException();
                o8.l844Z(parcel2, ufnX8BM);
                return true;
            case 8:
                Ads_nj.kwUGX(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                parcel2.writeNoException();
                return true;
            case 9:
                String readString7 = parcel.readString();
                oo0 oo0Var2 = (oo0) o8.whjgU(parcel, oo0.CREATOR);
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloadCallbackV2");
                    onVar = queryLocalInterface2 instanceof on ? (on) queryLocalInterface2 : new on(readStrongBinder2, "com.google.android.gms.ads.internal.client.IAdPreloadCallbackV2", 4);
                }
                o8.UgSSdblux(parcel);
                boolean mtpd5pOCx = mtpd5pOCx(readString7, oo0Var2, onVar);
                parcel2.writeNoException();
                parcel2.writeInt(mtpd5pOCx ? 1 : 0);
                return true;
            case 10:
                int readInt = parcel.readInt();
                String readString8 = parcel.readString();
                o8.UgSSdblux(parcel);
                boolean xzdBJO2 = xzdBJO2(readInt, readString8);
                parcel2.writeNoException();
                parcel2.writeInt(xzdBJO2 ? 1 : 0);
                return true;
            case 11:
                String readString9 = parcel.readString();
                o8.UgSSdblux(parcel);
                mi miVar = (mi) this.AAWjF6fH.whjgU(PIWWIs.INTERSTITIAL, mi.class, readString9);
                parcel2.writeNoException();
                o8.l844Z(parcel2, miVar);
                return true;
            case 12:
                String readString10 = parcel.readString();
                o8.UgSSdblux(parcel);
                t9 t9Var = (t9) this.AAWjF6fH.whjgU(PIWWIs.APP_OPEN_AD, t9.class, readString10);
                parcel2.writeNoException();
                o8.l844Z(parcel2, t9Var);
                return true;
            case 13:
                String readString11 = parcel.readString();
                o8.UgSSdblux(parcel);
                jo joVar = (jo) this.AAWjF6fH.whjgU(PIWWIs.REWARDED, jo.class, readString11);
                parcel2.writeNoException();
                o8.l844Z(parcel2, joVar);
                return true;
            case 14:
                int readInt2 = parcel.readInt();
                String readString12 = parcel.readString();
                o8.UgSSdblux(parcel);
                PIWWIs f6rOkeW = PIWWIs.f6rOkeW(readInt2);
                if (f6rOkeW != null) {
                    xq0 xq0Var = this.AAWjF6fH;
                    HashMap hashMap = xq0Var.f6rOkeW;
                    synchronized (hashMap) {
                        try {
                            if (hashMap.containsKey(f6rOkeW)) {
                                Ads_yq0 yq0Var = (Ads_yq0) ((Map) hashMap.get(f6rOkeW)).get(readString12);
                                UI_c30 c30Var = xq0Var.ezDzCv6;
                                xq0Var.HFMOOd6dn.getClass();
                                c30Var.VqSO4Lt("pgc", System.currentTimeMillis(), readString12, yq0Var == null ? null : yq0Var.qLct9R1Ik(), f6rOkeW, yq0Var == null ? -1 : yq0Var.rj2oTU(), yq0Var != null ? yq0Var.rGxYDgGQl() : -1, 1);
                                if (yq0Var != null) {
                                    oo0Var = (oo0) yq0Var.l844Z.get();
                                }
                            }
                        } finally {
                        }
                    }
                }
                parcel2.writeNoException();
                o8.ul9uLJUM(parcel2, oo0Var);
                return true;
            case 15:
                int readInt3 = parcel.readInt();
                o8.UgSSdblux(parcel);
                xq0 xq0Var2 = this.AAWjF6fH;
                xq0Var2.getClass();
                HashMap hashMap2 = new HashMap();
                HashMap hashMap3 = xq0Var2.f6rOkeW;
                PIWWIs f6rOkeW2 = PIWWIs.f6rOkeW(readInt3);
                synchronized (hashMap3) {
                    if (f6rOkeW2 != null) {
                        try {
                            if (hashMap3.containsKey(f6rOkeW2)) {
                                for (Ads_yq0 yq0Var2 : ((Map) hashMap3.get(f6rOkeW2)).values()) {
                                    hashMap2.put(yq0Var2.ETXmI, (oo0) yq0Var2.l844Z.get());
                                }
                                UI_c30 c30Var2 = xq0Var2.ezDzCv6;
                                xq0Var2.HFMOOd6dn.getClass();
                                c30Var2.VqSO4Lt("pgcs", System.currentTimeMillis(), null, null, f6rOkeW2, -1, -1, hashMap2.size());
                            }
                        } finally {
                        }
                    }
                }
                Bundle bundle = new Bundle();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    String str = (String) entry.getKey();
                    oo0 oo0Var3 = (oo0) entry.getValue();
                    Parcel obtain = Parcel.obtain();
                    oo0Var3.writeToParcel(obtain, 0);
                    byte[] marshall = obtain.marshall();
                    obtain.recycle();
                    bundle.putByteArray(str, marshall);
                }
                parcel2.writeNoException();
                o8.ul9uLJUM(parcel2, bundle);
                return true;
            case 16:
                int readInt4 = parcel.readInt();
                String readString13 = parcel.readString();
                o8.UgSSdblux(parcel);
                PIWWIs f6rOkeW3 = PIWWIs.f6rOkeW(readInt4);
                if (f6rOkeW3 != null) {
                    xq0 xq0Var3 = this.AAWjF6fH;
                    HashMap hashMap4 = xq0Var3.f6rOkeW;
                    synchronized (hashMap4) {
                        try {
                            if (hashMap4.containsKey(f6rOkeW3)) {
                                Ads_yq0 yq0Var3 = (Ads_yq0) ((Map) hashMap4.get(f6rOkeW3)).get(readString13);
                                int rGxYDgGQl = yq0Var3 != null ? yq0Var3.rGxYDgGQl() : 0;
                                UI_c30 c30Var3 = xq0Var3.ezDzCv6;
                                xq0Var3.HFMOOd6dn.getClass();
                                c30Var3.VqSO4Lt("pnav", System.currentTimeMillis(), readString13, yq0Var3 != null ? yq0Var3.qLct9R1Ik() : null, f6rOkeW3, yq0Var3 != null ? yq0Var3.rj2oTU() : -1, rGxYDgGQl, 1);
                                r7 = rGxYDgGQl;
                            }
                        } finally {
                        }
                    }
                }
                parcel2.writeNoException();
                parcel2.writeInt(r7);
                return true;
            case 17:
                int readInt5 = parcel.readInt();
                String readString14 = parcel.readString();
                o8.UgSSdblux(parcel);
                PIWWIs f6rOkeW4 = PIWWIs.f6rOkeW(readInt5);
                if (f6rOkeW4 != null) {
                    xq0 xq0Var4 = this.AAWjF6fH;
                    HashMap hashMap5 = xq0Var4.f6rOkeW;
                    synchronized (hashMap5) {
                        try {
                            if (hashMap5.containsKey(f6rOkeW4)) {
                                Ads_yq0 yq0Var4 = (Ads_yq0) ((Map) hashMap5.get(f6rOkeW4)).remove(readString14);
                                if (yq0Var4 != null) {
                                    yq0Var4.HFMOOd6dn.set(false);
                                    yq0Var4.K9OlLG.set(false);
                                    vq0 vq0Var = xq0Var4.ADIKda;
                                    if (vq0Var != null) {
                                        vq0Var.l844Z(yq0Var4);
                                    }
                                    int rGxYDgGQl2 = yq0Var4.rGxYDgGQl();
                                    Queue queue = yq0Var4.AAWjF6fH;
                                    synchronized (queue) {
                                        queue.clear();
                                    }
                                    UI_c30 c30Var4 = xq0Var4.ezDzCv6;
                                    xq0Var4.HFMOOd6dn.getClass();
                                    c30Var4.VqSO4Lt("pd", System.currentTimeMillis(), readString14, yq0Var4.qLct9R1Ik(), f6rOkeW4, yq0Var4.rj2oTU(), rGxYDgGQl2, 1);
                                    r7 = 1;
                                }
                            }
                        } finally {
                        }
                    }
                }
                parcel2.writeNoException();
                parcel2.writeInt(r7);
                return true;
            case 18:
                int readInt6 = parcel.readInt();
                o8.UgSSdblux(parcel);
                nxY6Wnl(readInt6);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }

    public final boolean OK3eyrL(String str) {
        boolean l844Z;
        er0 er0Var = this.ADIKda;
        synchronized (er0Var) {
            l844Z = er0Var.l844Z(str, PIWWIs.INTERSTITIAL);
        }
        return l844Z;
    }

    public final boolean RWmEqU2p(String str) {
        boolean l844Z;
        er0 er0Var = this.ADIKda;
        synchronized (er0Var) {
            l844Z = er0Var.l844Z(str, PIWWIs.REWARDED);
        }
        return l844Z;
    }

    public final jo hO8gI(String str) {
        jo joVar;
        er0 er0Var = this.ADIKda;
        synchronized (er0Var) {
            joVar = (jo) er0Var.UgSSdblux(PIWWIs.REWARDED, jo.class, str);
        }
        return joVar;
    }

    public final t9 kcz1d(String str) {
        t9 t9Var;
        er0 er0Var = this.ADIKda;
        synchronized (er0Var) {
            t9Var = (t9) er0Var.UgSSdblux(PIWWIs.APP_OPEN_AD, t9.class, str);
        }
        return t9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00d6, code lost:
    
        r8 = 0;
        r10 = defpackage.pj0.whjgU;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00e0, code lost:
    
        if (r0.containsKey(r7) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00e2, code lost:
    
        r8 = r0.get(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00e6, code lost:
    
        r0.put((java.util.EnumMap) r7, (defpackage.PIWWIs) java.lang.Integer.valueOf(((java.lang.Integer) r8).intValue() + 1));
        r9 = new defpackage.fr0(new defpackage.Net_M1A8Hm7(UI_r6, 18, r7));
        UI_r6 = r5.ETXmI;
        r13.pCMOplmOO.getClass();
        r5.ezDzCv6(UI_r6, java.lang.System.currentTimeMillis(), r9, "1");
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0039 A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:4:0x0003, B:7:0x0084, B:9:0x0097, B:14:0x00b1, B:16:0x00b5, B:17:0x00bc, B:18:0x00c5, B:21:0x00d5, B:22:0x00d6, B:24:0x00e2, B:25:0x00e6, B:32:0x0115, B:37:0x0116, B:40:0x000e, B:42:0x0013, B:56:0x0030, B:57:0x0035, B:59:0x0039, B:60:0x0078, B:62:0x0051, B:64:0x005c, B:20:0x00c6, B:44:0x0014, B:50:0x0018, B:46:0x002d, B:52:0x0028), top: B:3:0x0003, inners: #1, #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0097 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:4:0x0003, B:7:0x0084, B:9:0x0097, B:14:0x00b1, B:16:0x00b5, B:17:0x00bc, B:18:0x00c5, B:21:0x00d5, B:22:0x00d6, B:24:0x00e2, B:25:0x00e6, B:32:0x0115, B:37:0x0116, B:40:0x000e, B:42:0x0013, B:56:0x0030, B:57:0x0035, B:59:0x0039, B:60:0x0078, B:62:0x0051, B:64:0x005c, B:20:0x00c6, B:44:0x0014, B:50:0x0018, B:46:0x002d, B:52:0x0028), top: B:3:0x0003, inners: #1, #2, #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void kwUGX(ArrayList arrayList, el elVar) {
        int size;
        int i;
        er0 er0Var = this.ADIKda;
        synchronized (er0Var) {
            try {
                if (!er0Var.HFMOOd6dn.getAndSet(true)) {
                    if (er0Var.UgSSdblux == null) {
                        synchronized (er0Var) {
                            if (er0Var.UgSSdblux == null) {
                                try {
                                    er0Var.UgSSdblux = (ConnectivityManager) er0Var.l844Z.getSystemService("connectivity");
                                } catch (ClassCastException unused) {
                                    int i2 = s90.whjgU;
                                    s90.AAWjF6fH(5);
                                }
                            }
                        }
                    }
                    if (er0Var.UgSSdblux != null) {
                        er0Var.ADIKda = new AtomicInteger(((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.jFnKp)).intValue());
                    } else {
                        try {
                            er0Var.UgSSdblux.registerDefaultNetworkCallback(new mMq1mR(er0Var));
                        } catch (RuntimeException unused2) {
                            int i3 = s90.whjgU;
                            s90.AAWjF6fH(5);
                            er0Var.ADIKda = new AtomicInteger(((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.jFnKp)).intValue());
                        }
                    }
                    h32.YjE2wtb2.HFMOOd6dn.AAWjF6fH(new y9(er0Var));
                }
                ArrayList ul9uLJUM = er0Var.ul9uLJUM(arrayList);
                EnumMap enumMap = new EnumMap(PIWWIs.class);
                size = ul9uLJUM.size();
                i = 0;
                while (i < size) {
                    Object obj = ul9uLJUM.get(i);
                    i++;
                    oo0 oo0Var = (oo0) obj;
                    String str = oo0Var.ADIKda;
                    PIWWIs f6rOkeW = PIWWIs.f6rOkeW(oo0Var.AAWjF6fH);
                    Ads_yq0 f6rOkeW2 = er0Var.ezDzCv6.f6rOkeW(oo0Var, elVar);
                    if (f6rOkeW != null && f6rOkeW2 != null) {
                        AtomicInteger atomicInteger = er0Var.ADIKda;
                        if (atomicInteger != null) {
                            f6rOkeW2.K9OlLG(atomicInteger.get());
                        }
                        UI_c30 c30Var = er0Var.ul9uLJUM;
                        f6rOkeW2.VqSO4Lt = c30Var;
                        String f6rOkeW3 = er0.f6rOkeW(str, f6rOkeW);
                        synchronized (er0Var) {
                            f6rOkeW2.LyrUgTu.submit(new hr0(f6rOkeW2));
                            er0Var.f6rOkeW.put(f6rOkeW3, f6rOkeW2);
                        }
                    }
                }
                UI_c30 c30Var2 = er0Var.ul9uLJUM;
                er0Var.pCMOplmOO.getClass();
                c30Var2.ADIKda(enumMap, System.currentTimeMillis());
            } catch (Throwable th) {
                throw th;
            }
        }
        if (er0Var.UgSSdblux != null) {
        }
        h32.YjE2wtb2.HFMOOd6dn.AAWjF6fH(new y9(er0Var));
        ArrayList ul9uLJUM2 = er0Var.ul9uLJUM(arrayList);
        EnumMap enumMap2 = new EnumMap(PIWWIs.class);
        size = ul9uLJUM2.size();
        i = 0;
        while (i < size) {
        }
        UI_c30 c30Var22 = er0Var.ul9uLJUM;
        er0Var.pCMOplmOO.getClass();
        c30Var22.ADIKda(enumMap2, System.currentTimeMillis());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0188  */
    /* JADX WARN: Type inference failed for: r4v10, types: [int] */
    /* JADX WARN: Type inference failed for: r4v7, types: [int] */
    /* JADX WARN: Type inference failed for: r4v9, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mtpd5pOCx(String str, oo0 oo0Var, on onVar) {
        oo0 oo0Var2;
        PIWWIs f6rOkeW;
        Ads_yq0 yq0Var;
        PIWWIs pIWWIs;
        HashMap hashMap;
        boolean Ads_z;
        int i;
        String str2 = str;
        xq0 xq0Var = this.AAWjF6fH;
        if (!xq0Var.UgSSdblux.getAndSet(true)) {
            if (xq0Var.l844Z == null) {
                synchronized (xq0Var) {
                    if (xq0Var.l844Z == null) {
                        try {
                            xq0Var.l844Z = (ConnectivityManager) xq0Var.ul9uLJUM.getSystemService("connectivity");
                        } catch (ClassCastException unused) {
                            int i2 = s90.whjgU;
                            s90.AAWjF6fH(5);
                        }
                    }
                }
            }
            if (xq0Var.l844Z == null) {
                xq0Var.pCMOplmOO = new AtomicInteger(((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.jFnKp)).intValue());
            } else {
                try {
                    xq0Var.l844Z.registerDefaultNetworkCallback(new mMq1mR(xq0Var));
                } catch (RuntimeException unused2) {
                    int i3 = s90.whjgU;
                    s90.AAWjF6fH(5);
                    xq0Var.pCMOplmOO = new AtomicInteger(((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.jFnKp)).intValue());
                }
            }
            h32.YjE2wtb2.HFMOOd6dn.AAWjF6fH(new y9(xq0Var));
        }
        PIWWIs f6rOkeW2 = PIWWIs.f6rOkeW(oo0Var.AAWjF6fH);
        if (f6rOkeW2 != null) {
            HashMap hashMap2 = xq0Var.f6rOkeW;
            synchronized (hashMap2) {
                try {
                    if (hashMap2.containsKey(f6rOkeW2)) {
                        if (!((Map) hashMap2.get(f6rOkeW2)).containsKey(str2)) {
                            if (xq0Var.ezDzCv6(f6rOkeW2)) {
                                if (oo0Var.yzolvGg) {
                                    if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.UhKhm3qDn)).booleanValue()) {
                                        ms1 ms1Var = xq0Var.AAWjF6fH;
                                        ms1Var.ADIKda();
                                        synchronized (ms1Var.f6rOkeW) {
                                            i = ms1Var.lfEweIeJ;
                                        }
                                        if (i > 0) {
                                            if (i <= 0) {
                                                i = oo0Var.ETXmI;
                                            }
                                            sw1 sw1Var = oo0Var.QVd7WzeM;
                                            int i4 = oo0Var.AAWjF6fH;
                                            oo0Var2 = new oo0(oo0Var.ADIKda, i4, sw1Var, i, oo0Var.yzolvGg);
                                            Ads_kr0 kr0Var = xq0Var.whjgU;
                                            vQk05GH vqk05gh = kr0Var.whjgU;
                                            f6rOkeW = PIWWIs.f6rOkeW(oo0Var2.AAWjF6fH);
                                            if (f6rOkeW != null) {
                                                int ordinal = f6rOkeW.ordinal();
                                                if (ordinal == 1) {
                                                    pIWWIs = f6rOkeW2;
                                                    hashMap = hashMap2;
                                                    ClientApi clientApi = kr0Var.l844Z;
                                                    Context context = kr0Var.f6rOkeW;
                                                    UI_un0 un0Var = kr0Var.UgSSdblux;
                                                    ScheduledExecutorService scheduledExecutorService = kr0Var.ezDzCv6;
                                                    so0 so0Var = kr0Var.ul9uLJUM;
                                                    ?? r4 = vqk05gh.QVd7WzeM;
                                                    str2 = str;
                                                    yq0Var = new Ads_yq0(str2, clientApi, context, r4, un0Var, oo0Var2, onVar, scheduledExecutorService, so0Var, kr0Var.whjgU(), kr0Var.HFMOOd6dn, kr0Var.pCMOplmOO, 1);
                                                    hashMap2 = r4;
                                                } else if (ordinal == 2) {
                                                    pIWWIs = f6rOkeW2;
                                                    hashMap = hashMap2;
                                                    ClientApi clientApi2 = kr0Var.l844Z;
                                                    Context context2 = kr0Var.f6rOkeW;
                                                    UI_un0 un0Var2 = kr0Var.UgSSdblux;
                                                    ScheduledExecutorService scheduledExecutorService2 = kr0Var.ezDzCv6;
                                                    so0 so0Var2 = kr0Var.ul9uLJUM;
                                                    ?? MediaCodec_r42 = vqk05gh.QVd7WzeM;
                                                    str2 = str;
                                                    yq0Var = new Ads_yq0(str2, clientApi2, context2, MediaCodec_r42, un0Var2, oo0Var2, onVar, scheduledExecutorService2, so0Var2, kr0Var.whjgU(), kr0Var.HFMOOd6dn, kr0Var.pCMOplmOO, 2);
                                                    hashMap2 = MediaCodec_r42;
                                                } else if (ordinal == 5) {
                                                    ClientApi clientApi3 = kr0Var.l844Z;
                                                    Context context3 = kr0Var.f6rOkeW;
                                                    UI_un0 un0Var3 = kr0Var.UgSSdblux;
                                                    ScheduledExecutorService scheduledExecutorService3 = kr0Var.ezDzCv6;
                                                    so0 so0Var3 = kr0Var.ul9uLJUM;
                                                    ?? r43 = vqk05gh.QVd7WzeM;
                                                    hashMap = hashMap2;
                                                    pIWWIs = f6rOkeW2;
                                                    yq0Var = new Ads_yq0(str2, clientApi3, context3, r43, un0Var3, oo0Var2, onVar, scheduledExecutorService3, so0Var3, kr0Var.whjgU(), kr0Var.HFMOOd6dn, kr0Var.pCMOplmOO, 0);
                                                    str2 = str;
                                                    hashMap2 = r43;
                                                }
                                                if (yq0Var != null) {
                                                    AtomicInteger atomicInteger = xq0Var.pCMOplmOO;
                                                    if (atomicInteger != null) {
                                                        yq0Var.K9OlLG(atomicInteger.get());
                                                    }
                                                    UI_c30 c30Var = xq0Var.ezDzCv6;
                                                    yq0Var.VqSO4Lt = c30Var;
                                                    synchronized (hashMap) {
                                                        PIWWIs pIWWIs2 = pIWWIs;
                                                        if (!((Map) hashMap.get(pIWWIs2)).containsKey(str2) && xq0Var.ezDzCv6(pIWWIs2)) {
                                                            ((Map) hashMap.get(pIWWIs2)).put(str2, yq0Var);
                                                            vq0 vq0Var = xq0Var.ADIKda;
                                                            if (vq0Var != null) {
                                                                LinkedHashMap linkedHashMap = vq0Var.ul9uLJUM;
                                                                String pCMOplmOO = vq0.pCMOplmOO(str2, pIWWIs2);
                                                                synchronized (linkedHashMap) {
                                                                    if (linkedHashMap.containsKey(pCMOplmOO)) {
                                                                        Ads_z = true;
                                                                    } else {
                                                                        linkedHashMap.put(pCMOplmOO, yq0Var);
                                                                        Ads_z = true;
                                                                        vq0Var.UgSSdblux.execute(new sq0(vq0Var, yq0Var, 1));
                                                                    }
                                                                }
                                                            } else {
                                                                Ads_z = true;
                                                                yq0Var.LyrUgTu.submit(new hr0(yq0Var));
                                                            }
                                                            Net_M1A8Hm7 m1A8Hm7 = new Net_M1A8Hm7(oo0Var2.ADIKda, 18, pIWWIs2);
                                                            m1A8Hm7.ETXmI = str2;
                                                            fr0 fr0Var = new fr0(m1A8Hm7);
                                                            int i5 = oo0Var2.ETXmI;
                                                            xq0Var.HFMOOd6dn.getClass();
                                                            c30Var.ezDzCv6(i5, System.currentTimeMillis(), fr0Var, "2");
                                                            return Ads_z;
                                                        }
                                                    }
                                                }
                                            }
                                            yq0Var = null;
                                            pIWWIs = f6rOkeW2;
                                            hashMap = hashMap2;
                                            hashMap2 = hashMap2;
                                            if (yq0Var != null) {
                                            }
                                        }
                                    }
                                }
                                oo0Var2 = oo0Var;
                                Ads_kr0 kr0Var2 = xq0Var.whjgU;
                                vQk05GH vqk05gh2 = kr0Var2.whjgU;
                                f6rOkeW = PIWWIs.f6rOkeW(oo0Var2.AAWjF6fH);
                                if (f6rOkeW != null) {
                                }
                                yq0Var = null;
                                pIWWIs = f6rOkeW2;
                                hashMap = hashMap2;
                                hashMap2 = hashMap2;
                                if (yq0Var != null) {
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    while (true) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.oq
    public final void nxY6Wnl(int i) {
        xq0 xq0Var = this.AAWjF6fH;
        xq0Var.getClass();
        PIWWIs f6rOkeW = PIWWIs.f6rOkeW(i);
        if (f6rOkeW == null) {
            return;
        }
        HashMap hashMap = xq0Var.f6rOkeW;
        synchronized (hashMap) {
            try {
                if (hashMap.containsKey(f6rOkeW)) {
                    Map map = (Map) hashMap.get(f6rOkeW);
                    int size = map.size();
                    if (size == 0) {
                        return;
                    }
                    h41 O6GpiiET = h41.O6GpiiET(map.values());
                    map.clear();
                    int size2 = O6GpiiET.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        Ads_yq0 yq0Var = (Ads_yq0) O6GpiiET.get(i2);
                        if (yq0Var != null) {
                            yq0Var.HFMOOd6dn.set(false);
                            yq0Var.K9OlLG.set(false);
                            vq0 vq0Var = xq0Var.ADIKda;
                            if (vq0Var != null) {
                                vq0Var.l844Z(yq0Var);
                            }
                            Queue queue = yq0Var.AAWjF6fH;
                            synchronized (queue) {
                                queue.clear();
                            }
                            String valueOf = String.valueOf(yq0Var.ETXmI);
                            int i3 = s90.whjgU;
                            s90.UgSSdblux("Destroyed ad preloader for preloadId: ".concat(valueOf));
                        }
                    }
                    String concat = "Destroyed all ad preloaders for ad format: ".concat(f6rOkeW.toString());
                    int i4 = s90.whjgU;
                    s90.UgSSdblux(concat);
                    UI_c30 c30Var = xq0Var.ezDzCv6;
                    xq0Var.HFMOOd6dn.getClass();
                    c30Var.VqSO4Lt("pda", System.currentTimeMillis(), null, null, f6rOkeW, -1, -1, size);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final mi ufnX8BM(String str) {
        mi miVar;
        er0 er0Var = this.ADIKda;
        synchronized (er0Var) {
            miVar = (mi) er0Var.UgSSdblux(PIWWIs.INTERSTITIAL, mi.class, str);
        }
        return miVar;
    }

    public final boolean xzdBJO2(int i, String str) {
        fr0 fr0Var;
        PIWWIs f6rOkeW = PIWWIs.f6rOkeW(i);
        if (f6rOkeW == null) {
            return false;
        }
        xq0 xq0Var = this.AAWjF6fH;
        xq0Var.HFMOOd6dn.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        HashMap hashMap = xq0Var.f6rOkeW;
        synchronized (hashMap) {
            try {
                if (!hashMap.containsKey(f6rOkeW)) {
                    return false;
                }
                Ads_yq0 yq0Var = (Ads_yq0) ((Map) hashMap.get(f6rOkeW)).get(str);
                String wZgCypW = yq0Var == null ? null : yq0Var.wZgCypW();
                boolean Ads_z = wZgCypW != null && f6rOkeW.equals(yq0Var.VqSO4Lt());
                Long valueOf = Ads_z ? Long.valueOf(System.currentTimeMillis()) : null;
                if (yq0Var == null) {
                    fr0Var = null;
                } else {
                    Net_M1A8Hm7 m1A8Hm7 = new Net_M1A8Hm7(yq0Var.qLct9R1Ik(), 18, f6rOkeW);
                    m1A8Hm7.ETXmI = str;
                    fr0Var = new fr0(m1A8Hm7);
                }
                xq0Var.ezDzCv6.QVd7WzeM(yq0Var == null ? 0 : yq0Var.rj2oTU(), yq0Var != null ? yq0Var.rGxYDgGQl() : 0, currentTimeMillis, valueOf, wZgCypW, fr0Var, "2");
                return Ads_z;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
