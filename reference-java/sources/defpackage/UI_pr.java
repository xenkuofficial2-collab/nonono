package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.view.Surface;
import android.view.TextureView;
import java.Ads_io.IOException;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.net.SocketException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class UI_pr extends xq implements TextureView.SurfaceTextureListener, dr {
    public final Graphics_ir ETXmI;
    public Surface K9OlLG;
    public final boolean LjzdkTaiR;
    public final da0 LyrUgTu;
    public int O6GpiiET;
    public final UI_zs QVd7WzeM;
    public rs VqSO4Lt;
    public int efpUr;
    public boolean kYyJL6z;
    public int nccOKIk2y;
    public String qLct9R1Ik;
    public boolean rGxYDgGQl;
    public String[] rj2oTU;
    public boolean u7AVZt5;
    public GLRender_gr v1apS;
    public float wG8XtF;
    public Graphics_cr wZgCypW;
    public final hr yzolvGg;

    public UI_pr(Context context, Graphics_ir irVar, UI_zs zsVar, boolean Ads_z, hr hrVar, da0 da0Var) {
        super(context);
        this.O6GpiiET = 1;
        this.QVd7WzeM = zsVar;
        this.ETXmI = irVar;
        this.LjzdkTaiR = Ads_z;
        this.yzolvGg = hrVar;
        irVar.f6rOkeW(this);
        this.LyrUgTu = da0Var;
    }

    public static String IexGxNR(Exception exc, String str) {
        String canonicalName = exc.getClass().getCanonicalName();
        String message = exc.getMessage();
        int length = String.valueOf(canonicalName).length();
        StringBuilder sb = new StringBuilder(str.length() + 1 + length + 1 + String.valueOf(message).length());
        x81uH1X.O6GpiiET(sb, str, "/", canonicalName, ":");
        sb.append(message);
        return sb.toString();
    }

    @Override // defpackage.xq
    public final void AAWjF6fH(Graphics_cr crVar) {
        this.wZgCypW = crVar;
    }

    @Override // defpackage.xq
    public final String ADIKda() {
        return "ExoPlayer/2".concat(true != this.LjzdkTaiR ? "" : " spherical");
    }

    @Override // defpackage.xq
    public final void ETXmI() {
        if (wDcZsq()) {
            ry1 ry1Var = this.VqSO4Lt.wZgCypW;
            ry1Var.QVd7WzeM.whjgU();
            ry1Var.AAWjF6fH.TgaWQ();
            lfEweIeJ();
        }
        Graphics_ir irVar = this.ETXmI;
        irVar.yzolvGg = false;
        jr jrVar = this.AAWjF6fH;
        jrVar.ul9uLJUM = false;
        jrVar.f6rOkeW();
        irVar.whjgU();
    }

    @Override // defpackage.xq
    public final void HFMOOd6dn(int i) {
        rs rsVar = this.VqSO4Lt;
        if (rsVar != null) {
            js jsVar = rsVar.AAWjF6fH;
            synchronized (jsVar) {
                jsVar.l844Z = i * 1000;
            }
        }
    }

    public final boolean JDp16() {
        return wDcZsq() && this.O6GpiiET != 1;
    }

    @Override // defpackage.xq
    public final int K9OlLG() {
        if (JDp16()) {
            return (int) this.VqSO4Lt.wZgCypW.E9Jdjt();
        }
        return 0;
    }

    @Override // defpackage.xq
    public final long LjzdkTaiR() {
        rs rsVar = this.VqSO4Lt;
        if (rsVar != null) {
            return rsVar.VqSO4Lt();
        }
        return -1L;
    }

    @Override // defpackage.xq
    public final void LyrUgTu() {
        rs rsVar;
        if (JDp16()) {
            if (this.yzolvGg.f6rOkeW && (rsVar = this.VqSO4Lt) != null) {
                rsVar.rj2oTU(false);
            }
            ry1 ry1Var = this.VqSO4Lt.wZgCypW;
            ry1Var.QVd7WzeM.whjgU();
            ry1Var.AAWjF6fH.v3ytl(false);
            this.ETXmI.yzolvGg = false;
            jr jrVar = this.AAWjF6fH;
            jrVar.ul9uLJUM = false;
            jrVar.f6rOkeW();
            UI_d22.ETXmI.post(new kr(this, 4));
        }
    }

    @Override // defpackage.dr
    public final void NypfFTf(int i) {
        rs rsVar;
        if (this.O6GpiiET != i) {
            this.O6GpiiET = i;
            if (i == 3) {
                Nz1TwXGk();
                return;
            }
            if (i != 4) {
                return;
            }
            if (this.yzolvGg.f6rOkeW && (rsVar = this.VqSO4Lt) != null) {
                rsVar.rj2oTU(false);
            }
            this.ETXmI.yzolvGg = false;
            jr jrVar = this.AAWjF6fH;
            jrVar.ul9uLJUM = false;
            jrVar.f6rOkeW();
            UI_d22.ETXmI.post(new kr(this, 2));
        }
    }

    public final void Nz1TwXGk() {
        if (this.kYyJL6z) {
            return;
        }
        this.kYyJL6z = true;
        UI_d22.ETXmI.post(new kr(this, 0));
        u7AVZt5();
        Graphics_ir irVar = this.ETXmI;
        if (irVar.ADIKda && !irVar.AAWjF6fH) {
            BitmapEffectRenderer_Merged.ABtCvv(irVar.l844Z, irVar.ul9uLJUM, "vfr2");
            irVar.AAWjF6fH = true;
        }
        if (this.u7AVZt5) {
            yzolvGg();
        }
    }

    @Override // defpackage.xq
    public final long O6GpiiET() {
        rs rsVar = this.VqSO4Lt;
        if (rsVar == null) {
            return -1L;
        }
        if (rsVar.efpUr == null || !rsVar.efpUr.kYyJL6z) {
            return rsVar.rj2oTU;
        }
        return 0L;
    }

    @Override // defpackage.xq
    public final void QVd7WzeM(String str) {
        if (str != null) {
            efpUr(str, null, null);
        }
    }

    @Override // defpackage.dr
    public final void UgSSdblux(Exception exc, String str) {
        rs rsVar;
        String IexGxNR = IexGxNR(exc, str);
        String concat = "ExoPlayerAdapter error: ".concat(IexGxNR);
        int i = s90.whjgU;
        s90.HFMOOd6dn(concat);
        this.rGxYDgGQl = true;
        if (this.yzolvGg.f6rOkeW && (rsVar = this.VqSO4Lt) != null) {
            rsVar.rj2oTU(false);
        }
        UI_d22.ETXmI.post(new Ads_z71(this, 28, IexGxNR));
        h32.YjE2wtb2.pCMOplmOO.l844Z("AdExoPlayerView.onError", exc);
    }

    @Override // defpackage.xq
    public final void VqSO4Lt(int i) {
        if (JDp16()) {
            ry1 ry1Var = this.VqSO4Lt.wZgCypW;
            ry1Var.YOD5Gbn6z(ry1Var.vzmVbI(), i);
        }
    }

    @Override // defpackage.xq
    public final void YjE2wtb2(int i) {
        rs rsVar = this.VqSO4Lt;
        if (rsVar != null) {
            js jsVar = rsVar.AAWjF6fH;
            synchronized (jsVar) {
                jsVar.ezDzCv6 = i * 1000;
            }
        }
    }

    @Override // defpackage.xq
    public final void efpUr(String str, String[] strArr, Integer num) {
        if (str == null) {
            return;
        }
        if (strArr == null) {
            this.rj2oTU = new String[]{str};
        } else {
            this.rj2oTU = (String[]) Arrays.copyOf(strArr, strArr.length);
        }
        String str2 = this.qLct9R1Ik;
        boolean Ads_z = false;
        if (this.yzolvGg.QVd7WzeM && str2 != null && !str.equals(str2) && this.O6GpiiET == 4) {
            Ads_z = true;
        }
        this.qLct9R1Ik = str;
        rDKpR1(Ads_z, num);
    }

    @Override // defpackage.dr
    public final void ezDzCv6(IOException iOException) {
        String IexGxNR = IexGxNR(iOException, "onLoadException");
        String concat = "ExoPlayerAdapter exception: ".concat(IexGxNR);
        int i = s90.whjgU;
        s90.HFMOOd6dn(concat);
        h32.YjE2wtb2.pCMOplmOO.l844Z("AdExoPlayerView.onException", iOException);
        UI_d22.ETXmI.post(new Graphics_d10(this, 29, IexGxNR));
    }

    @Override // defpackage.dr
    public final void f6rOkeW() {
        UI_d22.ETXmI.post(new kr(this, 1));
    }

    public final void j8bBm6Bc(Surface surface) {
        if (surface != null && !surface.isValid()) {
            int i = s90.whjgU;
            s90.ezDzCv6("Trying to set an invalid surface to player adapter.");
            return;
        }
        rs rsVar = this.VqSO4Lt;
        if (rsVar == null) {
            int i2 = s90.whjgU;
            s90.HFMOOd6dn("Trying to set surface before player Net_is initialized.");
            return;
        }
        if (surface != null) {
            try {
                if (!surface.isValid()) {
                    int i3 = s90.whjgU;
                    s90.ezDzCv6("Skipping setVideoSurface on invalid surface.");
                    return;
                }
            } catch (IOException unused) {
                int i4 = s90.whjgU;
                s90.AAWjF6fH(5);
                return;
            }
        }
        ry1 ry1Var = rsVar.wZgCypW;
        if (ry1Var != null) {
            ry1Var.QVd7WzeM.whjgU();
            MLInfer_gw1 gw1Var = ry1Var.AAWjF6fH;
            gw1Var.QEqajtNvz();
            gw1Var.Q6NpCu(surface);
            int i5 = surface == null ? 0 : -1;
            gw1Var.bIrYQZnc(i5, i5);
        }
    }

    @Override // defpackage.xq
    public final int kYyJL6z() {
        rs rsVar = this.VqSO4Lt;
        if (rsVar != null) {
            return rsVar.rGxYDgGQl;
        }
        return -1;
    }

    @Override // defpackage.dr
    public final void l844Z(int i, int i2) {
        this.nccOKIk2y = i;
        this.efpUr = i2;
        float f = i2 > 0 ? i / i2 : 1.0f;
        if (this.wG8XtF != f) {
            this.wG8XtF = f;
            requestLayout();
        }
    }

    public final void lfEweIeJ() {
        if (this.VqSO4Lt != null) {
            j8bBm6Bc(null);
            rs rsVar = this.VqSO4Lt;
            if (rsVar != null) {
                rsVar.qLct9R1Ik = null;
                ry1 ry1Var = rsVar.wZgCypW;
                if (ry1Var != null) {
                    ry1Var.QVd7WzeM.whjgU();
                    ry1Var.AAWjF6fH.E9Jdjt(rsVar);
                    ry1 ry1Var2 = rsVar.wZgCypW;
                    ry1Var2.QVd7WzeM.whjgU();
                    ry1Var2.AAWjF6fH.ISKYepzJ();
                    rsVar.wZgCypW = null;
                    rs.wDcZsq.decrementAndGet();
                }
                this.VqSO4Lt = null;
            }
            this.O6GpiiET = 1;
            this.rGxYDgGQl = false;
            this.kYyJL6z = false;
            this.u7AVZt5 = false;
        }
    }

    @Override // defpackage.xq
    public final Integer nccOKIk2y() {
        rs rsVar = this.VqSO4Lt;
        if (rsVar != null) {
            return rsVar.u7AVZt5;
        }
        return null;
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setSurfaceTextureListener(this);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f = this.wG8XtF;
        if (f != TimelineKeyframeEngine.ezDzCv6 && this.v1apS == null) {
            float f2 = measuredWidth;
            float f3 = f2 / measuredHeight;
            if (f > f3) {
                measuredHeight = (int) (f2 / f);
            }
            if (f < f3) {
                measuredWidth = (int) (measuredHeight * f);
            }
        }
        setMeasuredDimension(measuredWidth, measuredHeight);
        GLRender_gr grVar = this.v1apS;
        if (grVar != null) {
            grVar.f6rOkeW(measuredWidth, measuredHeight);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        rs rsVar;
        float f;
        int i3;
        SurfaceTexture surfaceTexture2;
        da0 da0Var;
        if (this.LjzdkTaiR) {
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.qpa2lv)).booleanValue() && (da0Var = this.LyrUgTu) != null) {
                Analytics_xm f6rOkeW = da0Var.f6rOkeW();
                f6rOkeW.kYyJL6z("action", "svp_aepv");
                f6rOkeW.nccOKIk2y();
            }
            GLRender_gr grVar = new GLRender_gr(getContext());
            this.v1apS = grVar;
            grVar.O6GpiiET = i;
            grVar.rGxYDgGQl = i2;
            grVar.LjzdkTaiR = surfaceTexture;
            grVar.start();
            if (grVar.LjzdkTaiR == null) {
                surfaceTexture2 = null;
            } else {
                try {
                    grVar.wG8XtF.await();
                } catch (InterruptedException unused) {
                }
                surfaceTexture2 = grVar.v1apS;
            }
            if (surfaceTexture2 != null) {
                surfaceTexture = surfaceTexture2;
            } else {
                this.v1apS.whjgU();
                this.v1apS = null;
            }
        }
        Surface surface = new Surface(surfaceTexture);
        this.K9OlLG = surface;
        if (this.VqSO4Lt == null) {
            rDKpR1(false, null);
        } else {
            j8bBm6Bc(surface);
            if (!this.yzolvGg.f6rOkeW && (rsVar = this.VqSO4Lt) != null) {
                rsVar.rj2oTU(true);
            }
        }
        int i4 = this.nccOKIk2y;
        if (i4 == 0 || (i3 = this.efpUr) == 0) {
            f = i2 > 0 ? i / i2 : 1.0f;
            if (this.wG8XtF != f) {
                this.wG8XtF = f;
                requestLayout();
            }
        } else {
            f = i3 > 0 ? i4 / i3 : 1.0f;
            if (this.wG8XtF != f) {
                this.wG8XtF = f;
                requestLayout();
            }
        }
        UI_d22.ETXmI.post(new kr(this, 5));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        LyrUgTu();
        GLRender_gr grVar = this.v1apS;
        if (grVar != null) {
            grVar.whjgU();
            this.v1apS = null;
        }
        rs rsVar = this.VqSO4Lt;
        if (rsVar != null) {
            if (rsVar != null) {
                rsVar.rj2oTU(false);
            }
            Surface surface = this.K9OlLG;
            if (surface != null) {
                surface.release();
            }
            this.K9OlLG = null;
            j8bBm6Bc(null);
        }
        UI_d22.ETXmI.post(new kr(this, 6));
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        GLRender_gr grVar = this.v1apS;
        if (grVar != null) {
            grVar.f6rOkeW(i, i2);
        }
        UI_d22.ETXmI.post(new vq(this, i, i2, 1));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.ETXmI.ezDzCv6(this);
        this.ADIKda.f6rOkeW(surfaceTexture, this.wZgCypW);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 46);
        sb.append("AdExoPlayerView3 window visibility changed to ");
        sb.append(i);
        s90.f6rOkeW(sb.toString());
        UI_d22.ETXmI.post(new WorkMgr_MmKZ60O(this, i, 6));
        super.onWindowVisibilityChanged(i);
    }

    @Override // defpackage.xq
    public final void pCMOplmOO(int i) {
        rs rsVar = this.VqSO4Lt;
        if (rsVar != null) {
            Iterator it = rsVar.wG8XtF.iterator();
            while (it.hasNext()) {
                Net_is isVar = (Net_is) ((WeakReference) it.next()).get();
                if (isVar != null) {
                    isVar.nccOKIk2y = i;
                    Iterator it2 = isVar.efpUr.iterator();
                    while (it2.hasNext()) {
                        Socket socket = (Socket) it2.next();
                        if (!socket.isClosed()) {
                            try {
                                socket.setReceiveBufferSize(isVar.nccOKIk2y);
                            } catch (SocketException unused) {
                                int i2 = s90.whjgU;
                                s90.AAWjF6fH(5);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // defpackage.xq
    public final void qLct9R1Ik(float f, float f2) {
        GLRender_gr grVar = this.v1apS;
        if (grVar != null) {
            grVar.ezDzCv6(f, f2);
        }
    }

    public final void rDKpR1(boolean Ads_z, Integer num) {
        rs rsVar = this.VqSO4Lt;
        if (rsVar != null && !Ads_z) {
            rsVar.u7AVZt5 = num;
            return;
        }
        if (this.qLct9R1Ik == null || this.K9OlLG == null) {
            return;
        }
        if (Ads_z) {
            if (!wDcZsq()) {
                int i = s90.whjgU;
                s90.HFMOOd6dn("No valid ExoPlayerAdapter exists when switch source.");
                return;
            } else {
                ry1 ry1Var = rsVar.wZgCypW;
                ry1Var.QVd7WzeM.whjgU();
                ry1Var.AAWjF6fH.TgaWQ();
                lfEweIeJ();
            }
        }
        if (this.qLct9R1Ik.startsWith("cache:")) {
            cs UwABhz = this.QVd7WzeM.UwABhz(this.qLct9R1Ik);
            if (UwABhz instanceof gs) {
                gs gsVar = (gs) UwABhz;
                synchronized (gsVar) {
                    gsVar.wZgCypW = true;
                    gsVar.notify();
                }
                rs rsVar2 = gsVar.ETXmI;
                rsVar2.qLct9R1Ik = null;
                gsVar.ETXmI = null;
                this.VqSO4Lt = rsVar2;
                rsVar2.u7AVZt5 = num;
                if (rsVar2.wZgCypW == null) {
                    int i2 = s90.whjgU;
                    s90.HFMOOd6dn("Precached video player has been released.");
                    return;
                }
            } else {
                if (!(UwABhz instanceof fs)) {
                    String valueOf = String.valueOf(this.qLct9R1Ik);
                    int i3 = s90.whjgU;
                    s90.HFMOOd6dn("Stream cache miss: ".concat(valueOf));
                    return;
                }
                fs fsVar = (fs) UwABhz;
                UI_zs zsVar = this.QVd7WzeM;
                h32.YjE2wtb2.ezDzCv6.wDcZsq(zsVar.getContext(), zsVar.nccOKIk2y().ADIKda);
                synchronized (fsVar.rj2oTU) {
                    try {
                        ByteBuffer byteBuffer = fsVar.VqSO4Lt;
                        if (byteBuffer != null && !fsVar.qLct9R1Ik) {
                            byteBuffer.flip();
                            fsVar.qLct9R1Ik = true;
                        }
                        fsVar.LyrUgTu = true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                ByteBuffer byteBuffer2 = fsVar.VqSO4Lt;
                boolean z2 = fsVar.v1apS;
                String str = fsVar.ETXmI;
                if (str == null) {
                    int i4 = s90.whjgU;
                    s90.HFMOOd6dn("Stream cache URL Net_is null.");
                    return;
                }
                hr hrVar = this.yzolvGg;
                UI_zs zsVar2 = this.QVd7WzeM;
                rs rsVar3 = new rs(zsVar2.getContext(), hrVar, zsVar2, num);
                int i5 = s90.whjgU;
                s90.UgSSdblux("ExoPlayerAdapter initialized.");
                this.VqSO4Lt = rsVar3;
                rsVar3.O6GpiiET(new Uri[]{Uri.parse(str)}, byteBuffer2, z2);
            }
        } else {
            hr hrVar2 = this.yzolvGg;
            UI_zs zsVar3 = this.QVd7WzeM;
            rs rsVar4 = new rs(zsVar3.getContext(), hrVar2, zsVar3, num);
            int i6 = s90.whjgU;
            s90.UgSSdblux("ExoPlayerAdapter initialized.");
            this.VqSO4Lt = rsVar4;
            UI_zs zsVar4 = this.QVd7WzeM;
            h32.YjE2wtb2.ezDzCv6.wDcZsq(zsVar4.getContext(), zsVar4.nccOKIk2y().ADIKda);
            Uri[] uriArr = new Uri[this.rj2oTU.length];
            int i7 = 0;
            while (true) {
                String[] strArr = this.rj2oTU;
                if (i7 >= strArr.length) {
                    break;
                }
                uriArr[i7] = Uri.parse(strArr[i7]);
                i7++;
            }
            rs rsVar5 = this.VqSO4Lt;
            rsVar5.getClass();
            rsVar5.O6GpiiET(uriArr, ByteBuffer.allocate(0), false);
        }
        this.VqSO4Lt.qLct9R1Ik = this;
        j8bBm6Bc(this.K9OlLG);
        ry1 ry1Var2 = this.VqSO4Lt.wZgCypW;
        if (ry1Var2 != null) {
            int jtb1B = ry1Var2.jtb1B();
            this.O6GpiiET = jtb1B;
            if (jtb1B == 3) {
                Nz1TwXGk();
            }
        }
    }

    @Override // defpackage.xq
    public final int rGxYDgGQl() {
        return this.efpUr;
    }

    @Override // defpackage.xq
    public final int rj2oTU() {
        return this.nccOKIk2y;
    }

    @Override // defpackage.xq
    public final void u7AVZt5() {
        UI_d22.ETXmI.post(new kr(this, 7));
    }

    @Override // defpackage.xq
    public final void ul9uLJUM(int i) {
        rs rsVar = this.VqSO4Lt;
        if (rsVar != null) {
            js jsVar = rsVar.AAWjF6fH;
            synchronized (jsVar) {
                jsVar.ul9uLJUM = i * 1000;
            }
        }
    }

    @Override // defpackage.xq
    public final long v1apS() {
        rs rsVar = this.VqSO4Lt;
        if (rsVar != null) {
            return rsVar.K9OlLG();
        }
        return -1L;
    }

    public final boolean wDcZsq() {
        rs rsVar = this.VqSO4Lt;
        return (rsVar == null || rsVar.wZgCypW == null || this.rGxYDgGQl) ? false : true;
    }

    @Override // defpackage.xq
    public final void wG8XtF(int i) {
        rs rsVar = this.VqSO4Lt;
        if (rsVar != null) {
            js jsVar = rsVar.AAWjF6fH;
            synchronized (jsVar) {
                jsVar.whjgU = i * 1000;
            }
        }
    }

    @Override // defpackage.xq
    public final int wZgCypW() {
        if (JDp16()) {
            return (int) this.VqSO4Lt.wZgCypW.A18VK();
        }
        return 0;
    }

    @Override // defpackage.dr
    public final void whjgU(long j, boolean Ads_z) {
        if (this.QVd7WzeM != null) {
            kq.UgSSdblux.execute(new or(this, Ads_z, j, 0));
        }
    }

    @Override // defpackage.xq
    public final void yzolvGg() {
        rs rsVar;
        if (!JDp16()) {
            this.u7AVZt5 = true;
            return;
        }
        if (this.yzolvGg.f6rOkeW && (rsVar = this.VqSO4Lt) != null) {
            rsVar.rj2oTU(true);
        }
        ry1 ry1Var = this.VqSO4Lt.wZgCypW;
        ry1Var.QVd7WzeM.whjgU();
        ry1Var.AAWjF6fH.v3ytl(true);
        this.ETXmI.ul9uLJUM();
        jr jrVar = this.AAWjF6fH;
        jrVar.ul9uLJUM = true;
        jrVar.f6rOkeW();
        this.ADIKda.ezDzCv6 = true;
        UI_d22.ETXmI.post(new kr(this, 3));
    }
}
