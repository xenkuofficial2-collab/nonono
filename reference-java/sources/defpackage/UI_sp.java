package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public abstract class UI_sp extends n8 implements tp {
    public static final /* synthetic */ int ADIKda = 0;

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        Pb4JcqXq pb4JcqXq;
        qp qpVar = null;
        switch (i) {
            case 1:
                PXDHu MknLd6D = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                xp xpVar = (xp) o8.whjgU(parcel, xp.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalCallback");
                    qpVar = queryLocalInterface instanceof qp ? (qp) queryLocalInterface : new pp(readStrongBinder, "com.google.android.gms.ads.internal.signals.ISignalCallback", 4);
                }
                o8.UgSSdblux(parcel);
                ((Ads_gRs0vE) this).jaf6vzc1U(MknLd6D, xpVar, qpVar);
                parcel2.writeNoException();
                return true;
            case 2:
                PXDHu MknLd6D2 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                Ads_gRs0vE grs0ve = (Ads_gRs0vE) this;
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.QQyhf6dn)).booleanValue()) {
                    MotionEvent motionEvent = (MotionEvent) Pb4JcqXq.VyNX2(MknLd6D2);
                    UI_ym ymVar = grs0ve.VqSO4Lt;
                    View view = ymVar != null ? ymVar.ADIKda : null;
                    int[] iArr = new int[2];
                    if (view != null) {
                        view.getLocationOnScreen(iArr);
                    }
                    grs0ve.qLct9R1Ik = new Point(((int) motionEvent.getRawX()) - iArr[0], ((int) motionEvent.getRawY()) - iArr[1]);
                    if (motionEvent.getAction() == 0) {
                        grs0ve.rj2oTU = grs0ve.qLct9R1Ik;
                    }
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    Point point = grs0ve.qLct9R1Ik;
                    obtain.setLocation(point.x, point.y);
                    grs0ve.ETXmI.whjgU.whjgU(obtain);
                    obtain.recycle();
                }
                parcel2.writeNoException();
                return true;
            case 3:
                Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                parcel2.writeNoException();
                parcel2.writeStrongBinder(null);
                return true;
            case 4:
                Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                parcel2.writeNoException();
                parcel2.writeStrongBinder(null);
                return true;
            case 5:
                ArrayList createTypedArrayList = parcel.createTypedArrayList(Uri.CREATOR);
                PXDHu MknLd6D3 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                vm kwUGX = Ads_um.kwUGX(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                ((Ads_gRs0vE) this).kwUGX(createTypedArrayList, MknLd6D3, kwUGX, false);
                parcel2.writeNoException();
                return true;
            case 6:
                ArrayList createTypedArrayList2 = parcel.createTypedArrayList(Uri.CREATOR);
                PXDHu MknLd6D4 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                vm kwUGX2 = Ads_um.kwUGX(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                ((Ads_gRs0vE) this).RWmEqU2p(createTypedArrayList2, MknLd6D4, kwUGX2, false);
                parcel2.writeNoException();
                return true;
            case 7:
                UI_ym ymVar2 = (UI_ym) o8.whjgU(parcel, UI_ym.CREATOR);
                o8.UgSSdblux(parcel);
                Ads_gRs0vE grs0ve2 = (Ads_gRs0vE) this;
                grs0ve2.VqSO4Lt = ymVar2;
                grs0ve2.LyrUgTu.f6rOkeW(1);
                parcel2.writeNoException();
                return true;
            case 8:
                PXDHu MknLd6D5 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                Ads_gRs0vE grs0ve3 = (Ads_gRs0vE) this;
                qc qcVar = PoseTrack_tc.qb1PpZK;
                Ads_sc scVar = g5.l844Z.ezDzCv6;
                if (((Boolean) scVar.f6rOkeW(qcVar)).booleanValue()) {
                    qc qcVar2 = PoseTrack_tc.UmM6x;
                    if (!((Boolean) scVar.f6rOkeW(qcVar2)).booleanValue()) {
                        grs0ve3.hO8gI();
                    }
                    WebView webView = (WebView) Pb4JcqXq.VyNX2(MknLd6D5);
                    if (webView == null) {
                        int i2 = s90.whjgU;
                        s90.ul9uLJUM("The webView cannot be null.");
                    } else {
                        NlXgJi nlXgJi = grs0ve3.nxY6Wnl;
                        Graphics_u90 u90Var = new Graphics_u90(webView, nlXgJi, kq.UgSSdblux);
                        webView.addJavascriptInterface(new EAVuhBs(webView, grs0ve3.ETXmI, grs0ve3.rGxYDgGQl, grs0ve3.O6GpiiET, grs0ve3.yzolvGg, grs0ve3.DeqBrqJkz, nlXgJi, u90Var), "gmaSdk");
                        if (((Boolean) scVar.f6rOkeW(PoseTrack_tc.lV2pJ5)).booleanValue()) {
                            h32.YjE2wtb2.pCMOplmOO.ETXmI.incrementAndGet();
                        }
                        if (((Boolean) fe.ezDzCv6.udFZ2CUi()).booleanValue()) {
                            nlXgJi.f6rOkeW(webView);
                            if (((Boolean) fe.ul9uLJUM.udFZ2CUi()).booleanValue()) {
                                u90Var.ul9uLJUM = kq.ul9uLJUM.scheduleWithFixedDelay(new fm(u90Var, 1), 0L, ((Integer) scVar.f6rOkeW(PoseTrack_tc.wbZUL)).intValue(), TimeUnit.MILLISECONDS);
                            }
                        }
                        if (((Boolean) scVar.f6rOkeW(qcVar2)).booleanValue()) {
                            grs0ve3.hO8gI();
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 9:
                ArrayList createTypedArrayList3 = parcel.createTypedArrayList(Uri.CREATOR);
                PXDHu MknLd6D6 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                vm kwUGX3 = Ads_um.kwUGX(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                ((Ads_gRs0vE) this).kwUGX(createTypedArrayList3, MknLd6D6, kwUGX3, true);
                parcel2.writeNoException();
                return true;
            case 10:
                ArrayList createTypedArrayList4 = parcel.createTypedArrayList(Uri.CREATOR);
                PXDHu MknLd6D7 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                vm kwUGX4 = Ads_um.kwUGX(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                ((Ads_gRs0vE) this).RWmEqU2p(createTypedArrayList4, MknLd6D7, kwUGX4, true);
                parcel2.writeNoException();
                return true;
            case 11:
                PXDHu MknLd6D8 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                PXDHu MknLd6D9 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                String readString = parcel.readString();
                PXDHu MknLd6D10 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                Ads_gRs0vE grs0ve4 = (Ads_gRs0vE) this;
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.gW0ZUbm)).booleanValue()) {
                    Context context = (Context) Pb4JcqXq.VyNX2(MknLd6D8);
                    w1fUr94ul w1fur94ul = (w1fUr94ul) Pb4JcqXq.VyNX2(MknLd6D9);
                    IE4Vw iE4Vw = (IE4Vw) Pb4JcqXq.VyNX2(MknLd6D10);
                    id idVar = grs0ve4.HyZdy;
                    idVar.getClass();
                    if (context == null) {
                        Analytics_hLre3N.wZgCypW("App Context parameter Net_is null");
                        return false;
                    }
                    if (TextUtils.isEmpty(readString)) {
                        Analytics_hLre3N.wZgCypW("Origin parameter Net_is empty or null");
                        return false;
                    }
                    if (w1fur94ul == null) {
                        Analytics_hLre3N.wZgCypW("CustomTabsClient parameter Net_is null");
                        return false;
                    }
                    idVar.ETXmI = context;
                    idVar.pCMOplmOO = readString;
                    ja0 ja0Var = idVar.ul9uLJUM;
                    hd hdVar = new hd(idVar, iE4Vw, ja0Var);
                    idVar.UgSSdblux = hdVar;
                    PoseTrack_BwRocq whjgU = w1fur94ul.whjgU(hdVar);
                    idVar.HFMOOd6dn = whjgU;
                    if (whjgU == null) {
                        int i3 = s90.whjgU;
                        s90.ul9uLJUM("CustomTabsClient failed to create new session.");
                    }
                    EffectDef_swMCD5Wa.HyZdy(ja0Var, "pact_action", new Pair("pe", "pact_init"));
                    if (((Boolean) fe.l844Z.udFZ2CUi()).booleanValue()) {
                        ns1 ns1Var = grs0ve4.DeqBrqJkz;
                        synchronized (ns1Var) {
                            ns1Var.ezDzCv6(true);
                            ns1Var.ezDzCv6(false);
                        }
                    }
                    if (((Boolean) fe.ezDzCv6.udFZ2CUi()).booleanValue()) {
                        grs0ve4.nxY6Wnl.f6rOkeW(null);
                    }
                    pb4JcqXq = new Pb4JcqXq(idVar.HFMOOd6dn);
                } else {
                    pb4JcqXq = new Pb4JcqXq(null);
                }
                parcel2.writeNoException();
                o8.l844Z(parcel2, pb4JcqXq);
                return true;
            default:
                return false;
        }
    }
}
