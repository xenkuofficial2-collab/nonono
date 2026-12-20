package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.eureka.keytools.R;
import com.google.android.gms.ads.nativead.NativeAd;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class UI_zb0 extends n8 implements o60 {
    public final Context AAWjF6fH;
    public final HashMap ADIKda;
    public final Ads_tb0 ETXmI;
    public sb0 LyrUgTu;
    public final WeakReference QVd7WzeM;
    public final jq yzolvGg;

    public UI_zb0(Context context, WeakReference weakReference, Ads_tb0 tb0Var, jq jqVar) {
        super("com.google.android.gms.ads.internal.client.IOutOfContextTester");
        this.ADIKda = new HashMap();
        this.AAWjF6fH = context;
        this.QVd7WzeM = weakReference;
        this.ETXmI = tb0Var;
        this.yzolvGg = jqVar;
    }

    public static String kcz1d(Object obj) {
        rZopcBX ezDzCv6;
        l80 l80Var;
        if (obj instanceof O2U4fKawy) {
            ezDzCv6 = ((O2U4fKawy) obj).LyrUgTu;
        } else {
            l80 l80Var2 = null;
            if (obj instanceof Ads_q9) {
                try {
                    l80Var2 = ((Ads_q9) obj).f6rOkeW.l844Z();
                } catch (RemoteException e) {
                    s90.ADIKda(e, "#007 Could not call remote method.");
                }
                ezDzCv6 = new rZopcBX(l80Var2);
            } else if (obj instanceof u0UCnMtVZ) {
                try {
                    mi miVar = ((Ads_hi) ((u0UCnMtVZ) obj)).ezDzCv6;
                    if (miVar != null) {
                        l80Var2 = miVar.nccOKIk2y();
                    }
                } catch (RemoteException e2) {
                    s90.ADIKda(e2, "#007 Could not call remote method.");
                }
                ezDzCv6 = new rZopcBX(l80Var2);
            } else if (obj instanceof so) {
                try {
                    jo joVar = ((so) obj).f6rOkeW;
                    if (joVar != null) {
                        l80Var2 = joVar.QVd7WzeM();
                    }
                } catch (RemoteException e3) {
                    s90.ADIKda(e3, "#007 Could not call remote method.");
                }
                ezDzCv6 = new rZopcBX(l80Var2);
            } else if (obj instanceof yo) {
                try {
                    jo joVar2 = ((yo) obj).f6rOkeW;
                    if (joVar2 != null) {
                        l80Var2 = joVar2.QVd7WzeM();
                    }
                } catch (RemoteException e4) {
                    s90.ADIKda(e4, "#007 Could not call remote method.");
                }
                ezDzCv6 = new rZopcBX(l80Var2);
            } else if (obj instanceof v81PWyPYL) {
                ezDzCv6 = ((v81PWyPYL) obj).getResponseInfo();
            } else {
                if (!(obj instanceof NativeAd)) {
                    return "";
                }
                ezDzCv6 = ((NativeAd) obj).ezDzCv6();
            }
        }
        if (ezDzCv6 == null || (l80Var = ezDzCv6.f6rOkeW) == null) {
            return "";
        }
        try {
            return l80Var.pCMOplmOO();
        } catch (RemoteException unused) {
            return "";
        }
    }

    @Override // defpackage.o60
    public final void ElQwYHj(String str, PXDHu pXDHu, PXDHu pXDHu2) {
        Context context = (Context) Pb4JcqXq.VyNX2(pXDHu);
        ViewGroup viewGroup = (ViewGroup) Pb4JcqXq.VyNX2(pXDHu2);
        if (context == null || viewGroup == null) {
            return;
        }
        HashMap hashMap = this.ADIKda;
        Object obj = hashMap.get(str);
        if (obj != null) {
            hashMap.remove(str);
        }
        if (obj instanceof v81PWyPYL) {
            v81PWyPYL v81pwypyl = (v81PWyPYL) obj;
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setTag("layout");
            EffectDef_t4HKSl2w.nccOKIk2y(linearLayout, -1, -1);
            linearLayout.setGravity(17);
            linearLayout.addView(v81pwypyl);
            v81pwypyl.setTag("ad_view");
            viewGroup.addView(linearLayout);
            return;
        }
        if (obj instanceof NativeAd) {
            NativeAd nativeAd = (NativeAd) obj;
            UI_I1Xq7qpV i1Xq7qpV = new UI_I1Xq7qpV(context);
            i1Xq7qpV.setTag("ad_view_tag");
            EffectDef_t4HKSl2w.nccOKIk2y(i1Xq7qpV, -1, -1);
            viewGroup.addView(i1Xq7qpV);
            LinearLayout linearLayout2 = new LinearLayout(context);
            linearLayout2.setTag("layout_tag");
            linearLayout2.setOrientation(1);
            EffectDef_t4HKSl2w.nccOKIk2y(linearLayout2, -1, -1);
            linearLayout2.setBackgroundColor(-1);
            i1Xq7qpV.addView(linearLayout2);
            Resources ezDzCv6 = h32.YjE2wtb2.pCMOplmOO.ezDzCv6();
            linearLayout2.addView(EffectDef_t4HKSl2w.LjzdkTaiR(context, ezDzCv6 == null ? "Headline" : ezDzCv6.getString(R.string.native_headline), android.R.style.TextAppearance.Small, -9210245, TimelineKeyframeEngine.ezDzCv6, "headline_header_tag"));
            String whjgU = nativeAd.whjgU();
            if (whjgU == null) {
                whjgU = "";
            }
            View LjzdkTaiR = EffectDef_t4HKSl2w.LjzdkTaiR(context, whjgU, android.R.style.TextAppearance.Medium, -16777216, 12.0f, "headline_tag");
            i1Xq7qpV.setHeadlineView(LjzdkTaiR);
            linearLayout2.addView(LjzdkTaiR);
            linearLayout2.addView(EffectDef_t4HKSl2w.LjzdkTaiR(context, ezDzCv6 == null ? "Body" : ezDzCv6.getString(R.string.native_body), android.R.style.TextAppearance.Small, -9210245, TimelineKeyframeEngine.ezDzCv6, "body_header_tag"));
            String f6rOkeW = nativeAd.f6rOkeW();
            if (f6rOkeW == null) {
                f6rOkeW = "";
            }
            View LjzdkTaiR2 = EffectDef_t4HKSl2w.LjzdkTaiR(context, f6rOkeW, android.R.style.TextAppearance.Medium, -16777216, 12.0f, "body_tag");
            i1Xq7qpV.setBodyView(LjzdkTaiR2);
            linearLayout2.addView(LjzdkTaiR2);
            linearLayout2.addView(EffectDef_t4HKSl2w.LjzdkTaiR(context, ezDzCv6 == null ? "Media View" : ezDzCv6.getString(R.string.native_media_view), android.R.style.TextAppearance.Small, -9210245, TimelineKeyframeEngine.ezDzCv6, "media_view_header_tag"));
            UI_Vqc0OsVs6 vqc0OsVs6 = new UI_Vqc0OsVs6(context);
            vqc0OsVs6.setTag("media_view_tag");
            i1Xq7qpV.setMediaView(vqc0OsVs6);
            linearLayout2.addView(vqc0OsVs6);
            i1Xq7qpV.setNativeAd(nativeAd);
        }
    }

    public final Context HEa3aGKs() {
        Context context = (Context) this.QVd7WzeM.get();
        return context == null ? this.AAWjF6fH : context;
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            return false;
        }
        String readString = parcel.readString();
        PXDHu MknLd6D = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
        PXDHu MknLd6D2 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
        o8.UgSSdblux(parcel);
        ElQwYHj(readString, MknLd6D, MknLd6D2);
        parcel2.writeNoException();
        return true;
    }

    public final synchronized void RWmEqU2p(String str) {
        try {
            pq ul9uLJUM = this.LyrUgTu.ul9uLJUM(str);
            l10 l10Var = new l10(5, this);
            ul9uLJUM.l844Z(new Ads_z71(ul9uLJUM, 0, l10Var), this.yzolvGg);
        } catch (NullPointerException e) {
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("OutOfContextTester.setAdAsOutOfContext", e);
            this.ETXmI.whjgU();
        }
    }

    public final synchronized void hO8gI(String str) {
        try {
            pq ul9uLJUM = this.LyrUgTu.ul9uLJUM(str);
            gUgBW1mY gugbw1my = new gUgBW1mY(29, this);
            ul9uLJUM.l844Z(new Ads_z71(ul9uLJUM, 0, gugbw1my), this.yzolvGg);
        } catch (NullPointerException e) {
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("OutOfContextTester.setAdAsShown", e);
            this.ETXmI.whjgU();
        }
    }

    public final synchronized void kwUGX(Object obj, String str) {
        this.ADIKda.put(str, obj);
        RWmEqU2p(kcz1d(obj));
    }
}
