package com.google.android.gms.ads.internal.util;

import android.content.Context;
import android.os.Parcel;
import com.google.android.gms.ads.internal.offline.buffering.OfflineNotificationPoster;
import com.google.android.gms.ads.internal.offline.buffering.OfflinePingSender;
import defpackage.BVWVeKmIb;
import defpackage.Eq0h9UWZu;
import defpackage.JfxwV;
import defpackage.NUGcc17J;
import defpackage.PXDHu;
import defpackage.Pb4JcqXq;
import defpackage.as1;
import defpackage.n8;
import defpackage.o8;
import defpackage.pIgol;
import defpackage.s90;
import defpackage.un0;
import defpackage.vf;
import defpackage.w6epFAJOX;
import defpackage.yKA2A;
import defpackage.z3SpmYI;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class WorkManagerUtil extends n8 implements vf {
    public WorkManagerUtil() {
        super("com.google.android.gms.ads.internal.util.IWorkManagerUtil");
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            PXDHu MknLd6D = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            o8.UgSSdblux(parcel);
            boolean zze = zze(MknLd6D, readString, readString2);
            parcel2.writeNoException();
            parcel2.writeInt(zze ? 1 : 0);
            return true;
        }
        if (i == 2) {
            PXDHu MknLd6D2 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
            o8.UgSSdblux(parcel);
            zzf(MknLd6D2);
            parcel2.writeNoException();
            return true;
        }
        if (i != 3) {
            return false;
        }
        PXDHu MknLd6D3 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
        yKA2A yka2a = (yKA2A) o8.whjgU(parcel, yKA2A.CREATOR);
        o8.UgSSdblux(parcel);
        boolean zzg = zzg(MknLd6D3, yka2a);
        parcel2.writeNoException();
        parcel2.writeInt(zzg ? 1 : 0);
        return true;
    }

    @Override // defpackage.vf
    public final boolean zze(PXDHu pXDHu, String str, String str2) {
        return zzg(pXDHu, new yKA2A(str, str2, ""));
    }

    @Override // defpackage.vf
    public final void zzf(PXDHu pXDHu) {
        Context context = (Context) Pb4JcqXq.VyNX2(pXDHu);
        try {
            w6epFAJOX.ezDzCv6(context.getApplicationContext(), new NUGcc17J(new as1(16)));
        } catch (IllegalStateException unused) {
        }
        try {
            w6epFAJOX whjgU = w6epFAJOX.whjgU(context);
            whjgU.ul9uLJUM.f6rOkeW(new pIgol(whjgU, 0));
            Eq0h9UWZu eq0h9UWZu = new Eq0h9UWZu(2, false, false, false, false, -1L, -1L, BVWVeKmIb.veVFw0SX(new LinkedHashSet()));
            un0 un0Var = new un0(OfflinePingSender.class);
            ((JfxwV) un0Var.QVd7WzeM).AAWjF6fH = eq0h9UWZu;
            ((Set) un0Var.ETXmI).add("offline_ping_sender_work");
            whjgU.f6rOkeW(un0Var.ADIKda());
        } catch (IllegalStateException unused2) {
            s90.AAWjF6fH(5);
        }
    }

    @Override // defpackage.vf
    public final boolean zzg(PXDHu pXDHu, yKA2A yka2a) {
        Context context = (Context) Pb4JcqXq.VyNX2(pXDHu);
        try {
            w6epFAJOX.ezDzCv6(context.getApplicationContext(), new NUGcc17J(new as1(16)));
        } catch (IllegalStateException unused) {
        }
        Eq0h9UWZu eq0h9UWZu = new Eq0h9UWZu(2, false, false, false, false, -1L, -1L, BVWVeKmIb.veVFw0SX(new LinkedHashSet()));
        HashMap hashMap = new HashMap();
        hashMap.put("uri", yka2a.ADIKda);
        hashMap.put("gws_query_id", yka2a.AAWjF6fH);
        hashMap.put("image_url", yka2a.QVd7WzeM);
        z3SpmYI z3spmyi = new z3SpmYI(hashMap);
        z3SpmYI.ezDzCv6(z3spmyi);
        un0 un0Var = new un0(OfflineNotificationPoster.class);
        JfxwV jfxwV = (JfxwV) un0Var.QVd7WzeM;
        jfxwV.AAWjF6fH = eq0h9UWZu;
        jfxwV.l844Z = z3spmyi;
        ((Set) un0Var.ETXmI).add("offline_notification_work");
        try {
            w6epFAJOX.whjgU(context).f6rOkeW(un0Var.ADIKda());
            return true;
        } catch (IllegalStateException unused2) {
            s90.AAWjF6fH(5);
            return false;
        }
    }
}
