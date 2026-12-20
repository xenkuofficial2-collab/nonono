package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class nl extends DRR6J implements yg {
    public int AAWjF6fH;
    public float ADIKda;
    public int ETXmI;
    public final lc HFMOOd6dn;
    public int K9OlLG;
    public int LyrUgTu;
    public int QVd7WzeM;
    public final WindowManager UgSSdblux;
    public final Context l844Z;
    public DisplayMetrics pCMOplmOO;
    public final UI_lt ul9uLJUM;
    public int wZgCypW;
    public int yzolvGg;

    public nl(UI_lt ltVar, Context context, lc lcVar) {
        super(ltVar, 4, "");
        this.AAWjF6fH = -1;
        this.QVd7WzeM = -1;
        this.yzolvGg = -1;
        this.LyrUgTu = -1;
        this.wZgCypW = -1;
        this.K9OlLG = -1;
        this.ul9uLJUM = ltVar;
        this.l844Z = context;
        this.HFMOOd6dn = lcVar;
        this.UgSSdblux = (WindowManager) context.getSystemService("window");
    }

    public final void VqSO4Lt(int i, int i2) {
        int i3;
        Context context = this.l844Z;
        int i4 = 0;
        if (context instanceof Activity) {
            UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
            i3 = UI_d22.VqSO4Lt((Activity) context)[0];
        } else {
            i3 = 0;
        }
        UI_lt ltVar = this.ul9uLJUM;
        Graphics_st stVar = ltVar.ADIKda;
        if (stVar.qLct9R1Ik() == null || !stVar.qLct9R1Ik().whjgU()) {
            int width = ltVar.getWidth();
            int height = ltVar.getHeight();
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.DVehOvVpO)).booleanValue()) {
                if (width == 0) {
                    width = stVar.qLct9R1Ik() != null ? stVar.qLct9R1Ik().ezDzCv6 : 0;
                }
                if (height == 0) {
                    if (stVar.qLct9R1Ik() != null) {
                        i4 = stVar.qLct9R1Ik().whjgU;
                    }
                    Ads_k3 k3Var = Ads_k3.HFMOOd6dn;
                    this.wZgCypW = k3Var.f6rOkeW.pCMOplmOO(context, width);
                    this.K9OlLG = k3Var.f6rOkeW.pCMOplmOO(context, i4);
                }
            }
            i4 = height;
            Ads_k3 k3Var2 = Ads_k3.HFMOOd6dn;
            this.wZgCypW = k3Var2.f6rOkeW.pCMOplmOO(context, width);
            this.K9OlLG = k3Var2.f6rOkeW.pCMOplmOO(context, i4);
        }
        try {
            ((UI_zs) this.ezDzCv6).ul9uLJUM("onDefaultPositionReceived", new JSONObject().put("x", i).put("y", i2 - i3).put("width", this.wZgCypW).put("height", this.K9OlLG));
        } catch (JSONException unused) {
            int i5 = s90.whjgU;
            s90.l844Z();
        }
        UI_ll llVar = stVar.v1apS.rDKpR1;
        if (llVar != null) {
            llVar.UgSSdblux = i;
            llVar.HFMOOd6dn = i2;
        }
    }

    @Override // defpackage.yg
    public final void f6rOkeW(Object obj, Map map) {
        JSONObject jSONObject;
        this.pCMOplmOO = new DisplayMetrics();
        Display defaultDisplay = this.UgSSdblux.getDefaultDisplay();
        defaultDisplay.getMetrics(this.pCMOplmOO);
        this.ADIKda = this.pCMOplmOO.density;
        this.ETXmI = defaultDisplay.getRotation();
        pj0 pj0Var = Ads_k3.HFMOOd6dn.f6rOkeW;
        this.AAWjF6fH = Math.round(r11.widthPixels / this.pCMOplmOO.density);
        this.QVd7WzeM = Math.round(r11.heightPixels / this.pCMOplmOO.density);
        UI_lt ltVar = this.ul9uLJUM;
        Graphics_st stVar = ltVar.ADIKda;
        Activity pCMOplmOO = ltVar.pCMOplmOO();
        if (pCMOplmOO == null || pCMOplmOO.getWindow() == null) {
            this.yzolvGg = this.AAWjF6fH;
            this.LyrUgTu = this.QVd7WzeM;
        } else {
            UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
            int[] K9OlLG = UI_d22.K9OlLG(pCMOplmOO);
            this.yzolvGg = Math.round(K9OlLG[0] / this.pCMOplmOO.density);
            this.LyrUgTu = Math.round(K9OlLG[1] / this.pCMOplmOO.density);
        }
        if (stVar.qLct9R1Ik().whjgU()) {
            this.wZgCypW = this.AAWjF6fH;
            this.K9OlLG = this.QVd7WzeM;
        } else {
            ltVar.measure(0, 0);
        }
        int i = this.AAWjF6fH;
        int i2 = this.QVd7WzeM;
        try {
            ((UI_zs) this.ezDzCv6).ul9uLJUM("onScreenInfoChanged", new JSONObject().put("width", i).put("height", i2).put("maxSizeWidth", this.yzolvGg).put("maxSizeHeight", this.LyrUgTu).put("density", this.ADIKda).put("rotation", this.ETXmI));
        } catch (JSONException unused) {
            int i3 = s90.whjgU;
            s90.l844Z();
        }
        Intent intent = new Intent("android.intent.action.DIAL");
        intent.setData(Uri.parse("tel:"));
        lc lcVar = this.HFMOOd6dn;
        boolean whjgU = lcVar.whjgU(intent);
        Intent intent2 = new Intent("android.intent.action.VIEW");
        intent2.setData(Uri.parse("sms:"));
        boolean whjgU2 = lcVar.whjgU(intent2);
        boolean whjgU3 = lcVar.whjgU(new Intent("android.intent.action.INSERT").setType("vnd.android.cursor.dir/event"));
        Context context = lcVar.ADIKda;
        try {
            jSONObject = new JSONObject().put("sms", whjgU2).put("tel", whjgU).put("calendar", whjgU3).put("storePicture", ((Boolean) PoseTrack_fr1.nccOKIk2y(context, kc.whjgU)).booleanValue() && F2hTx.f6rOkeW(context).ADIKda.checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0).put("inlineVideo", true);
        } catch (JSONException unused2) {
            int i4 = s90.whjgU;
            s90.l844Z();
            jSONObject = null;
        }
        ltVar.ul9uLJUM("onDeviceFeaturesReceived", jSONObject);
        int[] iArr = new int[2];
        ltVar.getLocationOnScreen(iArr);
        Ads_k3 k3Var = Ads_k3.HFMOOd6dn;
        pj0 pj0Var2 = k3Var.f6rOkeW;
        int i5 = iArr[0];
        Context context2 = this.l844Z;
        VqSO4Lt(pj0Var2.pCMOplmOO(context2, i5), k3Var.f6rOkeW.pCMOplmOO(context2, iArr[1]));
        if (s90.AAWjF6fH(2)) {
            s90.UgSSdblux("Dispatching Ready Event.");
        }
        try {
            ((UI_zs) this.ezDzCv6).ul9uLJUM("onReadyEventReceived", new JSONObject().put("js", stVar.yzolvGg.ADIKda));
        } catch (JSONException unused3) {
            int i6 = s90.whjgU;
            s90.l844Z();
        }
    }
}
