package com.google.android.gms.ads.internal;

import android.app.Activity;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import defpackage.PXDHu;
import defpackage.Pb4JcqXq;
import defpackage.a60;
import defpackage.aw;
import defpackage.b60;
import defpackage.c12;
import defpackage.cr0;
import defpackage.cu;
import defpackage.cv;
import defpackage.da0;
import defpackage.dh0;
import defpackage.fh0;
import defpackage.g22;
import defpackage.gFtJR2g0;
import defpackage.gRs0vE;
import defpackage.he0;
import defpackage.hh0;
import defpackage.im0;
import defpackage.iv;
import defpackage.jo;
import defpackage.kh0;
import defpackage.kj0;
import defpackage.l00;
import defpackage.lv;
import defpackage.ly;
import defpackage.mh;
import defpackage.mi;
import defpackage.n8;
import defpackage.nf;
import defpackage.nj;
import defpackage.o60;
import defpackage.o8;
import defpackage.oq;
import defpackage.or1;
import defpackage.pj;
import defpackage.pkIr2G;
import defpackage.pm;
import defpackage.qPOQV9uC;
import defpackage.ql;
import defpackage.qr1;
import defpackage.tg;
import defpackage.tl0;
import defpackage.tp;
import defpackage.tw;
import defpackage.ua0;
import defpackage.ucfY3hUbt;
import defpackage.vQk05GH;
import defpackage.vg0;
import defpackage.vl0;
import defpackage.vv;
import defpackage.wm0;
import defpackage.wu;
import defpackage.xm0;
import defpackage.y40;
import defpackage.zb0;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class ClientApi extends n8 implements cu {
    public ClientApi() {
        super("com.google.android.gms.ads.internal.client.IClientApi");
    }

    @Override // defpackage.cu
    public final ly E9Jdjt(PXDHu pXDHu, int i) {
        return (vv) cv.f6rOkeW((Context) Pb4JcqXq.VyNX2(pXDHu), null, i).j8bBm6Bc.ul9uLJUM();
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        mh mhVar = null;
        switch (i) {
            case 1:
                PXDHu MknLd6D = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                c12 c12Var = (c12) o8.whjgU(parcel, c12.CREATOR);
                String readString = parcel.readString();
                pj kwUGX = nj.kwUGX(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                o8.UgSSdblux(parcel);
                mi u1FG3qB = u1FG3qB(MknLd6D, c12Var, readString, kwUGX, readInt);
                parcel2.writeNoException();
                o8.l844Z(parcel2, u1FG3qB);
                return true;
            case 2:
                PXDHu MknLd6D2 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                c12 c12Var2 = (c12) o8.whjgU(parcel, c12.CREATOR);
                String readString2 = parcel.readString();
                pj kwUGX2 = nj.kwUGX(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                o8.UgSSdblux(parcel);
                mi hlInMcT9v = hlInMcT9v(MknLd6D2, c12Var2, readString2, kwUGX2, readInt2);
                parcel2.writeNoException();
                o8.l844Z(parcel2, hlInMcT9v);
                return true;
            case 3:
                PXDHu MknLd6D3 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                String readString3 = parcel.readString();
                pj kwUGX3 = nj.kwUGX(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                o8.UgSSdblux(parcel);
                tg JYMJURE = JYMJURE(MknLd6D3, readString3, kwUGX3, readInt3);
                parcel2.writeNoException();
                o8.l844Z(parcel2, JYMJURE);
                return true;
            case 4:
                Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                parcel2.writeNoException();
                parcel2.writeStrongBinder(null);
                return true;
            case 5:
                PXDHu MknLd6D4 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                PXDHu MknLd6D5 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                nf K54fJgGL = K54fJgGL(MknLd6D4, MknLd6D5);
                parcel2.writeNoException();
                o8.l844Z(parcel2, K54fJgGL);
                return true;
            case 6:
                PXDHu MknLd6D6 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                pj kwUGX4 = nj.kwUGX(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                o8.UgSSdblux(parcel);
                Context context = (Context) Pb4JcqXq.VyNX2(MknLd6D6);
                cv cvVar = cv.f6rOkeW(context, kwUGX4, readInt4).whjgU;
                context.getClass();
                xm0 xm0Var = (xm0) ((or1) new y40(cvVar, context, (String) null).AAWjF6fH).ul9uLJUM();
                parcel2.writeNoException();
                o8.l844Z(parcel2, xm0Var);
                return true;
            case 7:
                Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                parcel2.writeNoException();
                parcel2.writeStrongBinder(null);
                return true;
            case 8:
                PXDHu MknLd6D7 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                pm zzf = zzf(MknLd6D7);
                parcel2.writeNoException();
                o8.l844Z(parcel2, zzf);
                return true;
            case 9:
                PXDHu MknLd6D8 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                int readInt5 = parcel.readInt();
                o8.UgSSdblux(parcel);
                ly E9Jdjt = E9Jdjt(MknLd6D8, readInt5);
                parcel2.writeNoException();
                o8.l844Z(parcel2, E9Jdjt);
                return true;
            case 10:
                PXDHu MknLd6D9 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                c12 c12Var3 = (c12) o8.whjgU(parcel, c12.CREATOR);
                String readString4 = parcel.readString();
                int readInt6 = parcel.readInt();
                o8.UgSSdblux(parcel);
                g22 g22Var = new g22((Context) Pb4JcqXq.VyNX2(MknLd6D9), c12Var3, readString4, new vQk05GH(ModuleDescriptor.MODULE_VERSION, readInt6, 0, true, false));
                parcel2.writeNoException();
                o8.l844Z(parcel2, g22Var);
                return true;
            case 11:
                PXDHu MknLd6D10 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                PXDHu MknLd6D11 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                PXDHu MknLd6D12 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                a60 a60Var = new a60((View) Pb4JcqXq.VyNX2(MknLd6D10), (HashMap) Pb4JcqXq.VyNX2(MknLd6D11), (HashMap) Pb4JcqXq.VyNX2(MknLd6D12));
                parcel2.writeNoException();
                o8.l844Z(parcel2, a60Var);
                return true;
            case 12:
                PXDHu MknLd6D13 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                String readString5 = parcel.readString();
                pj kwUGX5 = nj.kwUGX(parcel.readStrongBinder());
                int readInt7 = parcel.readInt();
                o8.UgSSdblux(parcel);
                jo OpqCGLpaz = OpqCGLpaz(MknLd6D13, readString5, kwUGX5, readInt7);
                parcel2.writeNoException();
                o8.l844Z(parcel2, OpqCGLpaz);
                return true;
            case 13:
                PXDHu MknLd6D14 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                c12 c12Var4 = (c12) o8.whjgU(parcel, c12.CREATOR);
                String readString6 = parcel.readString();
                pj kwUGX6 = nj.kwUGX(parcel.readStrongBinder());
                int readInt8 = parcel.readInt();
                o8.UgSSdblux(parcel);
                mi qKXwb9 = qKXwb9(MknLd6D14, c12Var4, readString6, kwUGX6, readInt8);
                parcel2.writeNoException();
                o8.l844Z(parcel2, qKXwb9);
                return true;
            case 14:
                PXDHu MknLd6D15 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                pj kwUGX7 = nj.kwUGX(parcel.readStrongBinder());
                int readInt9 = parcel.readInt();
                o8.UgSSdblux(parcel);
                tp KjEUYn = KjEUYn(MknLd6D15, kwUGX7, readInt9);
                parcel2.writeNoException();
                o8.l844Z(parcel2, KjEUYn);
                return true;
            case 15:
                PXDHu MknLd6D16 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                pj kwUGX8 = nj.kwUGX(parcel.readStrongBinder());
                int readInt10 = parcel.readInt();
                o8.UgSSdblux(parcel);
                ql ZvcCxQJ = ZvcCxQJ(MknLd6D16, kwUGX8, readInt10);
                parcel2.writeNoException();
                o8.l844Z(parcel2, ZvcCxQJ);
                return true;
            case 16:
                PXDHu MknLd6D17 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                pj kwUGX9 = nj.kwUGX(parcel.readStrongBinder());
                int readInt11 = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.h5.client.IH5AdsEventListener");
                    mhVar = queryLocalInterface instanceof mh ? (mh) queryLocalInterface : new mh(readStrongBinder, "com.google.android.gms.ads.internal.h5.client.IH5AdsEventListener", 4);
                }
                o8.UgSSdblux(parcel);
                Context context2 = (Context) Pb4JcqXq.VyNX2(MknLd6D17);
                cv cvVar2 = cv.f6rOkeW(context2, kwUGX9, readInt11).whjgU;
                context2.getClass();
                mhVar.getClass();
                ua0 ua0Var = (ua0) new iv(cvVar2, context2, mhVar).l844Z.ul9uLJUM();
                parcel2.writeNoException();
                o8.l844Z(parcel2, ua0Var);
                return true;
            case 17:
                PXDHu MknLd6D18 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                pj kwUGX10 = nj.kwUGX(parcel.readStrongBinder());
                int readInt12 = parcel.readInt();
                o8.UgSSdblux(parcel);
                o60 xiLTFQbO = xiLTFQbO(MknLd6D18, kwUGX10, readInt12);
                parcel2.writeNoException();
                o8.l844Z(parcel2, xiLTFQbO);
                return true;
            case 18:
                PXDHu MknLd6D19 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                pj kwUGX11 = nj.kwUGX(parcel.readStrongBinder());
                int readInt13 = parcel.readInt();
                o8.UgSSdblux(parcel);
                oq KZQH4xdDe = KZQH4xdDe(MknLd6D19, kwUGX11, readInt13);
                parcel2.writeNoException();
                o8.l844Z(parcel2, KZQH4xdDe);
                return true;
            default:
                return false;
        }
    }

    @Override // defpackage.cu
    public final tg JYMJURE(PXDHu pXDHu, String str, pj pjVar, int i) {
        Context context = (Context) Pb4JcqXq.VyNX2(pXDHu);
        return new dh0(cv.f6rOkeW(context, pjVar, i), context, str);
    }

    @Override // defpackage.cu
    public final nf K54fJgGL(PXDHu pXDHu, PXDHu pXDHu2) {
        return new b60((FrameLayout) Pb4JcqXq.VyNX2(pXDHu), (FrameLayout) Pb4JcqXq.VyNX2(pXDHu2));
    }

    @Override // defpackage.cu
    public final oq KZQH4xdDe(PXDHu pXDHu, pj pjVar, int i) {
        return (cr0) cv.f6rOkeW((Context) Pb4JcqXq.VyNX2(pXDHu), pjVar, i).Nz1TwXGk.ul9uLJUM();
    }

    @Override // defpackage.cu
    public final tp KjEUYn(PXDHu pXDHu, pj pjVar, int i) {
        return (gRs0vE) cv.f6rOkeW((Context) Pb4JcqXq.VyNX2(pXDHu), pjVar, i).UhKhm3qDn.ul9uLJUM();
    }

    @Override // defpackage.cu
    public final jo OpqCGLpaz(PXDHu pXDHu, String str, pj pjVar, int i) {
        Context context = (Context) Pb4JcqXq.VyNX2(pXDHu);
        cv cvVar = cv.f6rOkeW(context, pjVar, i).whjgU;
        context.getClass();
        return (wm0) ((or1) new y40(cvVar, context, str).QVd7WzeM).ul9uLJUM();
    }

    @Override // defpackage.cu
    public final ql ZvcCxQJ(PXDHu pXDHu, pj pjVar, int i) {
        return (he0) cv.f6rOkeW((Context) Pb4JcqXq.VyNX2(pXDHu), pjVar, i).vnhhF08tq.ul9uLJUM();
    }

    @Override // defpackage.cu
    public final mi hlInMcT9v(PXDHu pXDHu, c12 c12Var, String str, pj pjVar, int i) {
        Context context = (Context) Pb4JcqXq.VyNX2(pXDHu);
        cv cvVar = cv.f6rOkeW(context, pjVar, i).whjgU;
        context.getClass();
        c12Var.getClass();
        str.getClass();
        return (kh0) new lv(cvVar, context, str, c12Var).f6rOkeW.ul9uLJUM();
    }

    @Override // defpackage.cu
    public final mi qKXwb9(PXDHu pXDHu, c12 c12Var, String str, pj pjVar, int i) {
        Context context = (Context) Pb4JcqXq.VyNX2(pXDHu);
        cv cvVar = cv.f6rOkeW(context, pjVar, i).whjgU;
        str.getClass();
        context.getClass();
        qr1 f6rOkeW = qr1.f6rOkeW(context);
        qr1 f6rOkeW2 = qr1.f6rOkeW(str);
        or1 or1Var = cvVar.s58UT5AXy;
        im0 im0Var = new im0(f6rOkeW, or1Var, cvVar.f8UnRI8, 0);
        or1 f6rOkeW3 = or1.f6rOkeW(new kj0(or1Var, 10));
        or1 or1Var2 = cvVar.ezDzCv6;
        qr1 qr1Var = cvVar.IexGxNR;
        wu wuVar = cvVar.pCMOplmOO;
        return (tl0) or1.f6rOkeW(new l00(qr1Var, f6rOkeW, f6rOkeW2, or1.f6rOkeW(new tw(f6rOkeW, or1Var2, qr1Var, im0Var, f6rOkeW3, wuVar)), f6rOkeW3, wuVar, cvVar.yzolvGg)).ul9uLJUM();
    }

    @Override // defpackage.cu
    public final mi u1FG3qB(PXDHu pXDHu, c12 c12Var, String str, pj pjVar, int i) {
        Context context = (Context) Pb4JcqXq.VyNX2(pXDHu);
        cv cvVar = cv.f6rOkeW(context, pjVar, i).whjgU;
        context.getClass();
        c12Var.getClass();
        str.getClass();
        qr1 f6rOkeW = qr1.f6rOkeW(context);
        qr1 f6rOkeW2 = qr1.f6rOkeW(c12Var);
        or1 or1Var = cvVar.yzolvGg;
        or1 f6rOkeW3 = or1.f6rOkeW(new aw(or1Var, 27));
        vl0 vl0Var = (vl0) or1.f6rOkeW(new l00(f6rOkeW, cvVar.ezDzCv6, f6rOkeW2, cvVar.IexGxNR, f6rOkeW3, or1.f6rOkeW(gFtJR2g0.UgSSdblux), or1.f6rOkeW(vg0.HFMOOd6dn))).ul9uLJUM();
        hh0 hh0Var = (hh0) f6rOkeW3.ul9uLJUM();
        vQk05GH vqk05gh = cvVar.f6rOkeW.f6rOkeW;
        ucfY3hUbt.lfEweIeJ(vqk05gh);
        return new fh0(context, c12Var, str, vl0Var, hh0Var, vqk05gh, (da0) or1Var.ul9uLJUM());
    }

    @Override // defpackage.cu
    public final o60 xiLTFQbO(PXDHu pXDHu, pj pjVar, int i) {
        return (zb0) cv.f6rOkeW((Context) Pb4JcqXq.VyNX2(pXDHu), pjVar, i).wG8XtF.ul9uLJUM();
    }

    @Override // defpackage.cu
    public final pm zzf(PXDHu pXDHu) {
        Activity activity = (Activity) Pb4JcqXq.VyNX2(pXDHu);
        AdOverlayInfoParcel f6rOkeW = AdOverlayInfoParcel.f6rOkeW(activity.getIntent());
        if (f6rOkeW == null) {
            return new qPOQV9uC(activity, 4);
        }
        int i = f6rOkeW.rj2oTU;
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? new qPOQV9uC(activity, 4) : new qPOQV9uC(activity, 0) : new pkIr2G(activity, f6rOkeW) : new qPOQV9uC(activity, 2) : new qPOQV9uC(activity, 1) : new qPOQV9uC(activity, 3);
    }
}
