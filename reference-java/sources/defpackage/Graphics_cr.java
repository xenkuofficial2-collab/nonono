package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.eureka.keytools.R;
import java.util.HashMap;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class Graphics_cr extends FrameLayout {
    public final FrameLayout AAWjF6fH;
    public final UI_zs ADIKda;
    public final bd ETXmI;
    public boolean K9OlLG;
    public String[] LjzdkTaiR;
    public final long LyrUgTu;
    public long O6GpiiET;
    public final View QVd7WzeM;
    public boolean VqSO4Lt;
    public Bitmap kYyJL6z;
    public boolean nccOKIk2y;
    public boolean qLct9R1Ik;
    public long rGxYDgGQl;
    public boolean rj2oTU;
    public final ImageView u7AVZt5;
    public String v1apS;
    public final xq wZgCypW;
    public final br yzolvGg;

    public Graphics_cr(Context context, UI_zs zsVar, int i, boolean Ads_z, bd bdVar, hr hrVar, da0 da0Var) {
        super(context);
        bd bdVar2;
        xq wqVar;
        xq xqVar;
        this.ADIKda = zsVar;
        this.ETXmI = bdVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.AAWjF6fH = frameLayout;
        qc qcVar = PoseTrack_tc.rGxYDgGQl;
        g5 g5Var = g5.l844Z;
        Ads_sc scVar = g5Var.ezDzCv6;
        Ads_sc scVar2 = g5Var.ezDzCv6;
        if (((Boolean) scVar.f6rOkeW(qcVar)).booleanValue()) {
            frameLayout.setBackgroundColor(-16777216);
        }
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        GLRender_Nah0nt.rj2oTU(zsVar.ADIKda());
        Object obj = zsVar.ADIKda().AAWjF6fH;
        Graphics_ir irVar = new Graphics_ir(context, zsVar.nccOKIk2y(), zsVar.yzolvGg(), bdVar, zsVar.AAWjF6fH());
        if (i == 3) {
            xqVar = new UI_vs(context, irVar);
            bdVar2 = bdVar;
        } else {
            if (i == 2) {
                zsVar.qLct9R1Ik().getClass();
                wqVar = new UI_pr(context, irVar, zsVar, Ads_z, hrVar, da0Var);
                bdVar2 = bdVar;
            } else {
                bdVar2 = bdVar;
                wqVar = new UI_wq(context, zsVar, Ads_z, zsVar.qLct9R1Ik().whjgU(), new Graphics_ir(context, zsVar.nccOKIk2y(), zsVar.yzolvGg(), bdVar, zsVar.AAWjF6fH()), da0Var);
            }
            xqVar = wqVar;
        }
        this.wZgCypW = xqVar;
        View view = new View(context);
        this.QVd7WzeM = view;
        view.setBackgroundColor(0);
        frameLayout.addView(xqVar, new FrameLayout.LayoutParams(-1, -1, 17));
        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.tbvUv)).booleanValue()) {
            frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
            frameLayout.bringChildToFront(view);
        }
        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.IlzY9q)).booleanValue()) {
            f6rOkeW();
        }
        this.u7AVZt5 = new ImageView(context);
        this.LyrUgTu = ((Long) scVar2.f6rOkeW(PoseTrack_tc.vMWSEP5G)).longValue();
        boolean booleanValue = ((Boolean) scVar2.f6rOkeW(PoseTrack_tc.ICM9sxe)).booleanValue();
        this.rj2oTU = booleanValue;
        bdVar2.ezDzCv6("spinner_used", true != booleanValue ? "0" : "1");
        this.yzolvGg = new br(this);
        xqVar.AAWjF6fH(this);
    }

    public final void AAWjF6fH(int i, int i2) {
        if (this.rj2oTU) {
            qc qcVar = PoseTrack_tc.y5Wb1RRUB;
            g5 g5Var = g5.l844Z;
            int max = Math.max(i / ((Integer) g5Var.ezDzCv6.f6rOkeW(qcVar)).intValue(), 1);
            int max2 = Math.max(i2 / ((Integer) g5Var.ezDzCv6.f6rOkeW(qcVar)).intValue(), 1);
            Bitmap bitmap = this.kYyJL6z;
            if (bitmap != null && bitmap.getWidth() == max && this.kYyJL6z.getHeight() == max2) {
                return;
            }
            this.kYyJL6z = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
            this.nccOKIk2y = false;
        }
    }

    public final void ADIKda() {
        if (this.nccOKIk2y && this.kYyJL6z != null) {
            ImageView imageView = this.u7AVZt5;
            if (imageView.getParent() == null) {
                imageView.setImageBitmap(this.kYyJL6z);
                imageView.invalidate();
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                FrameLayout frameLayout = this.AAWjF6fH;
                frameLayout.addView(imageView, layoutParams);
                frameLayout.bringChildToFront(imageView);
            }
        }
        this.yzolvGg.f6rOkeW();
        this.O6GpiiET = this.rGxYDgGQl;
        UI_d22.ETXmI.post(new UI_yq(this, 1));
    }

    public final void ETXmI(int i, int i2, int i3, int i4) {
        if (s90.whjgU()) {
            int length = String.valueOf(i).length();
            StringBuilder sb = new StringBuilder(length + 25 + String.valueOf(i2).length() + 3 + String.valueOf(i3).length() + 3 + String.valueOf(i4).length());
            cJndfciT.O6GpiiET(i, i2, "Set video bounds to x:", ";y:", sb);
            sb.append(";w:");
            sb.append(i3);
            sb.append(";h:");
            sb.append(i4);
            s90.f6rOkeW(sb.toString());
        }
        if (i3 == 0 || i4 == 0) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i3, i4);
        layoutParams.setMargins(i, i2, 0, 0);
        this.AAWjF6fH.setLayoutParams(layoutParams);
        requestLayout();
    }

    public final void HFMOOd6dn() {
        ezDzCv6("pause", new String[0]);
        ul9uLJUM();
        this.K9OlLG = false;
    }

    public final void QVd7WzeM() {
        this.QVd7WzeM.setVisibility(4);
        UI_d22.ETXmI.post(new UI_yq(this, 2));
    }

    public final void UgSSdblux() {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.mTwSo6MX3)).booleanValue()) {
            br brVar = this.yzolvGg;
            brVar.QVd7WzeM = false;
            oj0 oj0Var = UI_d22.ETXmI;
            oj0Var.removeCallbacks(brVar);
            oj0Var.postDelayed(brVar, 250L);
        }
        UI_zs zsVar = this.ADIKda;
        if (zsVar.pCMOplmOO() != null && !this.VqSO4Lt) {
            boolean Ads_z = (zsVar.pCMOplmOO().getWindow().getAttributes().flags & Token.CATCH) != 0;
            this.qLct9R1Ik = Ads_z;
            if (!Ads_z) {
                zsVar.pCMOplmOO().getWindow().addFlags(Token.CATCH);
                this.VqSO4Lt = true;
            }
        }
        this.K9OlLG = true;
    }

    public final void ezDzCv6(String str, String... strArr) {
        HashMap hashMap = new HashMap();
        xq xqVar = this.wZgCypW;
        Integer nccOKIk2y = xqVar != null ? xqVar.nccOKIk2y() : null;
        if (nccOKIk2y != null) {
            hashMap.put("playerId", nccOKIk2y.toString());
        }
        hashMap.put("event", str);
        String str2 = null;
        for (String str3 : strArr) {
            if (str2 == null) {
                str2 = str3;
            } else {
                hashMap.put(str2, str3);
                str2 = null;
            }
        }
        this.ADIKda.ezDzCv6("onVideoEvent", hashMap);
    }

    public final void f6rOkeW() {
        xq xqVar = this.wZgCypW;
        if (xqVar == null) {
            return;
        }
        TextView textView = new TextView(xqVar.getContext());
        Resources ezDzCv6 = h32.YjE2wtb2.pCMOplmOO.ezDzCv6();
        textView.setText(String.valueOf(ezDzCv6 == null ? "AdMob - " : ezDzCv6.getString(R.string.watermark_label_prefix)).concat(xqVar.ADIKda()));
        textView.setTextColor(-65536);
        textView.setBackgroundColor(-256);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 17);
        FrameLayout frameLayout = this.AAWjF6fH;
        frameLayout.addView(textView, layoutParams);
        frameLayout.bringChildToFront(textView);
    }

    public final void finalize() {
        try {
            this.yzolvGg.f6rOkeW();
            xq xqVar = this.wZgCypW;
            if (xqVar != null) {
                kq.UgSSdblux.execute(new Net_uc(11, xqVar));
            }
        } finally {
            super.finalize();
        }
    }

    public final void l844Z() {
        xq xqVar = this.wZgCypW;
        if (xqVar != null && this.O6GpiiET == 0) {
            ezDzCv6("canplaythrough", "duration", String.valueOf(xqVar.wZgCypW() / 1000.0f), "videoWidth", String.valueOf(xqVar.rj2oTU()), "videoHeight", String.valueOf(xqVar.rGxYDgGQl()));
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean Ads_z) {
        super.onWindowFocusChanged(Ads_z);
        br brVar = this.yzolvGg;
        if (Ads_z) {
            brVar.QVd7WzeM = false;
            oj0 oj0Var = UI_d22.ETXmI;
            oj0Var.removeCallbacks(brVar);
            oj0Var.postDelayed(brVar, 250L);
        } else {
            brVar.f6rOkeW();
            this.O6GpiiET = this.rGxYDgGQl;
        }
        UI_d22.ETXmI.post(new br(this, Ads_z, 1));
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        boolean Ads_z;
        super.onWindowVisibilityChanged(i);
        int i2 = 0;
        br brVar = this.yzolvGg;
        if (i == 0) {
            brVar.QVd7WzeM = false;
            oj0 oj0Var = UI_d22.ETXmI;
            oj0Var.removeCallbacks(brVar);
            oj0Var.postDelayed(brVar, 250L);
            Ads_z = true;
        } else {
            brVar.f6rOkeW();
            this.O6GpiiET = this.rGxYDgGQl;
            Ads_z = false;
        }
        UI_d22.ETXmI.post(new br(this, Ads_z, i2));
    }

    public final void pCMOplmOO() {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.mTwSo6MX3)).booleanValue()) {
            this.yzolvGg.f6rOkeW();
        }
        ezDzCv6("ended", new String[0]);
        ul9uLJUM();
    }

    public final void ul9uLJUM() {
        UI_zs zsVar = this.ADIKda;
        if (zsVar.pCMOplmOO() == null || !this.VqSO4Lt || this.qLct9R1Ik) {
            return;
        }
        zsVar.pCMOplmOO().getWindow().clearFlags(Token.CATCH);
        this.VqSO4Lt = false;
    }

    public final void whjgU() {
        xq xqVar = this.wZgCypW;
        if (xqVar == null) {
            return;
        }
        long K9OlLG = xqVar.K9OlLG();
        if (this.rGxYDgGQl == K9OlLG || K9OlLG <= 0) {
            return;
        }
        float f = K9OlLG / 1000.0f;
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.WNWt17i)).booleanValue()) {
            String valueOf = String.valueOf(f);
            String valueOf2 = String.valueOf(xqVar.LjzdkTaiR());
            String valueOf3 = String.valueOf(xqVar.v1apS());
            String valueOf4 = String.valueOf(xqVar.O6GpiiET());
            String valueOf5 = String.valueOf(xqVar.kYyJL6z());
            h32.YjE2wtb2.QVd7WzeM.getClass();
            ezDzCv6("timeupdate", "time", valueOf, "totalBytes", valueOf2, "qoeCachedBytes", valueOf3, "qoeLoadedBytes", valueOf4, "droppedFrames", valueOf5, "reportTime", String.valueOf(System.currentTimeMillis()));
        } else {
            ezDzCv6("timeupdate", "time", String.valueOf(f));
        }
        this.rGxYDgGQl = K9OlLG;
    }
}
