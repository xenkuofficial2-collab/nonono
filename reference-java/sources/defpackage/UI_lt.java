package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.eureka.keytools.R;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class UI_lt extends FrameLayout implements UI_zs {
    public final Graphics_VfGLH9F AAWjF6fH;
    public final Graphics_st ADIKda;
    public final AtomicBoolean QVd7WzeM;

    public UI_lt(Graphics_st stVar, da0 da0Var) {
        super(stVar.getContext());
        this.QVd7WzeM = new AtomicBoolean();
        this.ADIKda = stVar;
        this.AAWjF6fH = new Graphics_VfGLH9F(stVar.ADIKda.ezDzCv6, this, this, da0Var);
        addView(stVar);
    }

    @Override // defpackage.UI_zs
    public final zc AAWjF6fH() {
        return this.ADIKda.NypfFTf;
    }

    @Override // defpackage.UI_zs
    public final MediaCodec_y40 ADIKda() {
        return this.ADIKda.wZgCypW;
    }

    @Override // defpackage.UI_zs
    public final void CaRhJh1() {
        le0 nATouEU;
        UI_ke0 IlzY9q;
        Graphics_st stVar = this.ADIKda;
        TextView textView = new TextView(getContext());
        h32 h32Var = h32.YjE2wtb2;
        UI_d22 d22Var = h32Var.ezDzCv6;
        Resources ezDzCv6 = h32Var.pCMOplmOO.ezDzCv6();
        textView.setText(ezDzCv6 != null ? ezDzCv6.getString(R.string.s7) : "Test Ad");
        textView.setTextSize(15.0f);
        textView.setTextColor(-1);
        textView.setPadding(5, 0, 5, 0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(-12303292);
        gradientDrawable.setCornerRadius(8.0f);
        textView.setBackground(gradientDrawable);
        addView(textView, new FrameLayout.LayoutParams(-2, -2, 49));
        bringChildToFront(textView);
        qc qcVar = PoseTrack_tc.VcK4pvpo;
        g5 g5Var = g5.l844Z;
        int i = 15;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue() && (IlzY9q = stVar.IlzY9q()) != null) {
            synchronized (IlzY9q) {
                UI_ur0 ur0Var = IlzY9q.UgSSdblux;
                if (ur0Var != null) {
                    h32Var.kYyJL6z.getClass();
                    UI_ap.VqSO4Lt(new UI_ut(ur0Var, i, textView));
                    return;
                }
                return;
            }
        }
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.xcKpPL)).booleanValue() && (nATouEU = stVar.nATouEU()) != null && ((or0) nATouEU.whjgU.wZgCypW) == or0.HTML) {
            UI_ap apVar = h32Var.kYyJL6z;
            MLInfer_pr0 pr0Var = nATouEU.f6rOkeW;
            apVar.getClass();
            UI_ap.VqSO4Lt(new UI_qs(pr0Var, i, textView));
        }
    }

    @Override // defpackage.UI_zs
    public final void ChGta(String str, GLRender_qv0 qv0Var) {
        this.ADIKda.ChGta(str, qv0Var);
    }

    @Override // defpackage.UI_zs
    public final void ETXmI(boolean Ads_z, int i, String str, String str2, boolean z2) {
        this.ADIKda.ETXmI(Ads_z, i, str, str2, z2);
    }

    @Override // defpackage.UI_zs
    public final View EdgpIq() {
        return this;
    }

    @Override // defpackage.UI_zs
    public final void GzHHoVv() {
        this.ADIKda.M2b6zB = true;
    }

    @Override // defpackage.UI_zs
    public final vt HFMOOd6dn() {
        return this.ADIKda.HFMOOd6dn();
    }

    @Override // defpackage.UI_zs
    public final void ICM9sxe(int i, boolean Ads_z, boolean z2) {
        this.ADIKda.ICM9sxe(i, Ads_z, z2);
    }

    @Override // defpackage.UI_zs
    public final void Iae6nVod2(UI_qPOQV9uC qpoqv9uc) {
        this.ADIKda.Iae6nVod2(qpoqv9uc);
    }

    @Override // defpackage.UI_zs
    public final zm0 IexGxNR() {
        return this.ADIKda.qLct9R1Ik;
    }

    @Override // defpackage.UI_zs
    public final UI_ke0 IlzY9q() {
        return this.ADIKda.IlzY9q();
    }

    @Override // defpackage.cy1
    public final void JDp16() {
        this.ADIKda.JDp16();
    }

    @Override // defpackage.UI_zs
    public final UI_qPOQV9uC JYycKj() {
        return this.ADIKda.JYycKj();
    }

    @Override // defpackage.UI_zs
    public final void Je7HgT(int i, boolean Ads_z) {
        this.ADIKda.Je7HgT(i, Ads_z);
    }

    @Override // defpackage.UI_zs
    public final void K54fJgGL(boolean Ads_z) {
        this.ADIKda.K54fJgGL(Ads_z);
    }

    @Override // defpackage.UI_zs
    public final String K9OlLG() {
        return this.ADIKda.K9OlLG();
    }

    @Override // defpackage.UI_zs
    public final void KGq6Kc274(le0 le0Var) {
        this.ADIKda.KGq6Kc274(le0Var);
    }

    @Override // defpackage.UI_zs
    public final void Kw4VCW3(boolean Ads_z, int i, String str, boolean z2, boolean z3) {
        this.ADIKda.Kw4VCW3(Ads_z, i, str, z2, z3);
    }

    @Override // defpackage.UI_zs
    public final void LjzdkTaiR(String str, String str2) {
        this.ADIKda.LjzdkTaiR(str, str2);
    }

    @Override // defpackage.UI_zs
    public final WorkMgr_kKz4q LyrUgTu() {
        return this.ADIKda.UhKhm3qDn;
    }

    @Override // defpackage.UI_zs
    public final UI_nn0 M2b6zB() {
        return this.ADIKda.QVd7WzeM;
    }

    @Override // defpackage.UI_zs
    public final void MknLd6D(UI_qPOQV9uC qpoqv9uc) {
        this.ADIKda.MknLd6D(qpoqv9uc);
    }

    @Override // defpackage.UI_zs
    public final void NrZbcH() {
        setBackgroundColor(0);
        this.ADIKda.setBackgroundColor(0);
    }

    @Override // defpackage.UI_zs
    public final tl0 NypfFTf() {
        return this.ADIKda.NypfFTf();
    }

    @Override // defpackage.UI_zs
    public final void Nz1TwXGk(String str, yg ygVar) {
        this.ADIKda.Nz1TwXGk(str, ygVar);
    }

    @Override // defpackage.UI_zs
    public final void O6GpiiET() {
        this.ADIKda.O6GpiiET();
    }

    @Override // defpackage.UI_zs
    public final void OOSfM96gc(C9ZOf8Kr8 c9ZOf8Kr8) {
        this.ADIKda.OOSfM96gc(c9ZOf8Kr8);
    }

    @Override // defpackage.UI_zs
    public final void OR3ZV9Ue(Context context) {
        this.ADIKda.OR3ZV9Ue(context);
    }

    @Override // defpackage.UI_zs
    public final void QVd7WzeM() {
        this.ADIKda.QVd7WzeM();
    }

    @Override // defpackage.UI_zs
    public final bn0 QsFrG() {
        return this.ADIKda.rj2oTU;
    }

    @Override // defpackage.UI_zs
    public final void RB9Whqf() {
        this.ADIKda.RB9Whqf();
    }

    @Override // defpackage.UI_zs
    public final void RJNeFuOXC(xe xeVar) {
        this.ADIKda.RJNeFuOXC(xeVar);
    }

    @Override // defpackage.UI_zs
    public final boolean SVzd8() {
        return this.ADIKda.SVzd8();
    }

    @Override // defpackage.UI_zs
    public final h2YQEP UhKhm3qDn() {
        return this.ADIKda.UhKhm3qDn();
    }

    @Override // defpackage.UI_zs
    public final cs UwABhz(String str) {
        return this.ADIKda.UwABhz(str);
    }

    @Override // defpackage.UI_zs
    public final void VIhQS3(boolean Ads_z) {
        this.ADIKda.VIhQS3(Ads_z);
    }

    @Override // defpackage.UI_zs
    public final boolean VlVBNV4cW() {
        return this.ADIKda.VlVBNV4cW();
    }

    @Override // defpackage.UI_zs
    public final int VqSO4Lt() {
        return this.ADIKda.VqSO4Lt();
    }

    @Override // defpackage.UI_zs
    public final void VyNX2() {
        this.ADIKda.VyNX2();
    }

    @Override // defpackage.UI_zs
    public final Graphics_xt WfEYtijf() {
        return this.ADIKda.v1apS;
    }

    @Override // defpackage.UI_zs
    public final void Wfzx5PyIL(zm0 zm0Var, bn0 bn0Var) {
        Graphics_st stVar = this.ADIKda;
        stVar.qLct9R1Ik = zm0Var;
        stVar.rj2oTU = bn0Var;
    }

    @Override // defpackage.UI_zs
    public final void YjE2wtb2(cm cmVar, boolean Ads_z, boolean z2, String str) {
        this.ADIKda.YjE2wtb2(cmVar, Ads_z, z2, str);
    }

    @Override // defpackage.UI_zs
    public final boolean bZnQgG() {
        return this.ADIKda.bZnQgG();
    }

    @Override // defpackage.UI_zs
    public final boolean canGoBack() {
        return this.ADIKda.canGoBack();
    }

    @Override // defpackage.UI_zs
    public final void destroy() {
        UI_ke0 IlzY9q;
        Graphics_st stVar = this.ADIKda;
        le0 nATouEU = stVar.nATouEU();
        if (nATouEU != null) {
            oj0 oj0Var = UI_d22.ETXmI;
            oj0Var.post(new Net_uc(16, nATouEU));
            oj0Var.postDelayed(new jt(stVar, 1), ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.ruh9Zkc)).intValue());
        } else if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.VcK4pvpo)).booleanValue() || (IlzY9q = stVar.IlzY9q()) == null) {
            stVar.destroy();
        } else {
            UI_d22.ETXmI.post(new Ads_z71(this, 29, IlzY9q));
        }
    }

    @Override // defpackage.UI_zs
    public final void eV98xC0(boolean Ads_z) {
        this.ADIKda.eV98xC0(Ads_z);
    }

    @Override // defpackage.UI_zs
    public final void eqTAAq9U7(boolean Ads_z) {
        this.ADIKda.eqTAAq9U7(Ads_z);
    }

    @Override // defpackage.ii
    public final void ezDzCv6(String str, Map map) {
        this.ADIKda.ezDzCv6(str, map);
    }

    @Override // defpackage.UI_zs
    public final void f14kZkD(String str, yg ygVar) {
        this.ADIKda.f14kZkD(str, ygVar);
    }

    @Override // defpackage.UI_zs
    public final WebView f6rOkeW() {
        return this.ADIKda;
    }

    @Override // defpackage.UI_zs
    public final boolean f8UnRI8() {
        return this.QVd7WzeM.get();
    }

    @Override // defpackage.UI_zs
    public final void goBack() {
        this.ADIKda.goBack();
    }

    @Override // defpackage.UI_zs
    public final UI_c6 hRCPsn() {
        return this.ADIKda.AAWjF6fH;
    }

    @Override // defpackage.UI_zs
    public final void hnbcH(tl0 tl0Var) {
        this.ADIKda.hnbcH(tl0Var);
    }

    @Override // defpackage.UI_zs
    public final int j8bBm6Bc() {
        return ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.fL5ZEZ8)).booleanValue() ? this.ADIKda.getMeasuredHeight() : getMeasuredHeight();
    }

    @Override // defpackage.UI_zs
    public final void jFnKp() {
        this.ADIKda.jFnKp();
    }

    @Override // defpackage.c40
    public final void jaf6vzc1U() {
        Graphics_st stVar = this.ADIKda;
        if (stVar != null) {
            stVar.jaf6vzc1U();
        }
    }

    @Override // defpackage.UI_zs
    public final void jdqpC(boolean Ads_z) {
        this.ADIKda.v1apS.HyZdy = Ads_z;
    }

    @Override // defpackage.UI_zs
    public final boolean kYyJL6z() {
        return this.ADIKda.kYyJL6z();
    }

    @Override // defpackage.UI_zs
    public final void kpJ6UDC(String str, cs csVar) {
        this.ADIKda.kpJ6UDC(str, csVar);
    }

    @Override // defpackage.cy1
    public final void lfEweIeJ() {
        this.ADIKda.lfEweIeJ();
    }

    @Override // defpackage.UI_zs
    public final void loadData(String str, String str2, String str3) {
        this.ADIKda.loadData(str, "text/html", str3);
    }

    @Override // defpackage.UI_zs
    public final void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        this.ADIKda.loadDataWithBaseURL(str, str2, "text/html", "UTF-8", null);
    }

    @Override // defpackage.UI_zs
    public final void loadUrl(String str) {
        this.ADIKda.loadUrl(str);
    }

    @Override // defpackage.UI_zs
    public final boolean mEMVIKn1G() {
        return this.ADIKda.mEMVIKn1G();
    }

    @Override // defpackage.UI_zs
    public final le0 nATouEU() {
        return this.ADIKda.nATouEU();
    }

    @Override // defpackage.UI_zs
    public final UI_qPOQV9uC nRQYckxJL() {
        return this.ADIKda.nRQYckxJL();
    }

    @Override // defpackage.UI_zs
    public final vQk05GH nccOKIk2y() {
        return this.ADIKda.yzolvGg;
    }

    @Override // defpackage.UI_zs
    public final void nxY6Wnl(int i) {
        Graphics_cr crVar = (Graphics_cr) this.AAWjF6fH.LyrUgTu;
        if (crVar != null) {
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.tbvUv)).booleanValue()) {
                crVar.AAWjF6fH.setBackgroundColor(i);
                crVar.QVd7WzeM.setBackgroundColor(i);
            }
        }
    }

    @Override // defpackage.UI_zs
    public final void onPause() {
        xq xqVar;
        Graphics_VfGLH9F vfGLH9F = this.AAWjF6fH;
        vfGLH9F.getClass();
        GLRender_Nah0nt.wZgCypW("onPause must be called from the UI thread.");
        Graphics_cr crVar = (Graphics_cr) vfGLH9F.LyrUgTu;
        if (crVar != null && (xqVar = crVar.wZgCypW) != null) {
            xqVar.LyrUgTu();
        }
        this.ADIKda.onPause();
    }

    @Override // defpackage.UI_zs
    public final void onResume() {
        this.ADIKda.onResume();
    }

    @Override // defpackage.UI_zs
    public final Activity pCMOplmOO() {
        return this.ADIKda.ADIKda.f6rOkeW;
    }

    @Override // defpackage.HgJy4y4c
    public final void qKXwb9() {
        Graphics_st stVar = this.ADIKda;
        if (stVar != null) {
            stVar.qKXwb9();
        }
    }

    @Override // defpackage.UI_zs
    public final C9ZOf8Kr8 qLct9R1Ik() {
        return this.ADIKda.qLct9R1Ik();
    }

    @Override // defpackage.pi
    public final void rGxYDgGQl(String str, String str2) {
        this.ADIKda.rGxYDgGQl("window.inspectorInfo", str2);
    }

    @Override // defpackage.UI_zs
    public final void rhcemTaC(long j, boolean Ads_z) {
        this.ADIKda.rhcemTaC(j, Ads_z);
    }

    @Override // defpackage.UI_zs
    public final void rinpGNjq6(String str, String str2) {
        this.ADIKda.rinpGNjq6(str, str2);
    }

    @Override // defpackage.pi
    public final void rj2oTU(String str) {
        this.ADIKda.wDcZsq(str);
    }

    @Override // defpackage.UI_zs
    public final void s58UT5AXy(int i) {
        this.ADIKda.s58UT5AXy(i);
    }

    @Override // android.view.View, defpackage.UI_zs
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        this.ADIKda.setOnClickListener(onClickListener);
    }

    @Override // android.view.View, defpackage.UI_zs
    public final void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.ADIKda.setOnTouchListener(onTouchListener);
    }

    @Override // defpackage.UI_zs
    public final void setWebChromeClient(WebChromeClient webChromeClient) {
        this.ADIKda.setWebChromeClient(webChromeClient);
    }

    @Override // defpackage.UI_zs
    public final void setWebViewClient(WebViewClient webViewClient) {
        this.ADIKda.setWebViewClient(webViewClient);
    }

    @Override // defpackage.UI_zs
    public final xe tDwmhV29() {
        return this.ADIKda.tDwmhV29();
    }

    @Override // defpackage.UI_zs
    public final Context tGbU5au() {
        return this.ADIKda.ADIKda.ezDzCv6;
    }

    @Override // defpackage.UI_zs
    public final void tbvUv(UI_ke0 ke0Var) {
        this.ADIKda.tbvUv(ke0Var);
    }

    @Override // defpackage.UI_zs
    public final ArrayList u7AVZt5() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt != this.ADIKda) {
                arrayList.add(childAt);
            }
        }
        return arrayList;
    }

    @Override // defpackage.UI_zs
    public final String udFZ2CUi() {
        return this.ADIKda.udFZ2CUi();
    }

    @Override // defpackage.ii
    public final void ul9uLJUM(String str, JSONObject jSONObject) {
        this.ADIKda.ul9uLJUM(str, jSONObject);
    }

    @Override // defpackage.UI_zs
    public final void v1apS(int i) {
        this.ADIKda.v1apS(i);
    }

    @Override // defpackage.UI_zs
    public final void vMWSEP5G(UI_p70 p70Var) {
        this.ADIKda.vMWSEP5G(p70Var);
    }

    @Override // defpackage.c40
    public final void vm8bbaTX() {
        Graphics_st stVar = this.ADIKda;
        if (stVar != null) {
            stVar.vm8bbaTX();
        }
    }

    @Override // defpackage.UI_zs
    public final Graphics_VfGLH9F vw9q9qHLp() {
        return this.AAWjF6fH;
    }

    @Override // defpackage.UI_zs
    public final void w1oFEcp8(vt vtVar) {
        this.ADIKda.w1oFEcp8(vtVar);
    }

    @Override // defpackage.UI_zs
    public final int wG8XtF() {
        return ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.fL5ZEZ8)).booleanValue() ? this.ADIKda.getMeasuredWidth() : getMeasuredWidth();
    }

    public final void wZgCypW() {
        Graphics_VfGLH9F vfGLH9F = this.AAWjF6fH;
        vfGLH9F.getClass();
        GLRender_Nah0nt.wZgCypW("onDestroy must be called from the UI thread.");
        Graphics_cr crVar = (Graphics_cr) vfGLH9F.LyrUgTu;
        if (crVar != null) {
            crVar.yzolvGg.f6rOkeW();
            xq xqVar = crVar.wZgCypW;
            if (xqVar != null) {
                xqVar.ETXmI();
            }
            crVar.ul9uLJUM();
            ((UI_lt) vfGLH9F.ETXmI).removeView((Graphics_cr) vfGLH9F.LyrUgTu);
            vfGLH9F.LyrUgTu = null;
        }
        this.ADIKda.wZgCypW();
    }

    @Override // defpackage.pi
    public final void whjgU(String str, JSONObject jSONObject) {
        this.ADIKda.rGxYDgGQl(str, jSONObject.toString());
    }

    @Override // defpackage.x8
    public final void xBmcM(w8 w8Var) {
        this.ADIKda.xBmcM(w8Var);
    }

    @Override // defpackage.UI_zs
    public final void y5Wb1RRUB(int i) {
        this.ADIKda.y5Wb1RRUB(i);
    }

    @Override // defpackage.UI_zs
    public final String yzolvGg() {
        return this.ADIKda.yzolvGg();
    }
}
