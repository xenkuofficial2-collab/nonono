package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import java.Ads_io.IOException;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class UI_wq extends xq implements TextureView.SurfaceTextureListener, MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener {
    public static final HashMap wG8XtF;
    public final Graphics_ir ETXmI;
    public int K9OlLG;
    public final boolean LjzdkTaiR;
    public final da0 LyrUgTu;
    public int O6GpiiET;
    public final UI_zs QVd7WzeM;
    public MediaPlayer VqSO4Lt;
    public Integer efpUr;
    public int kYyJL6z;
    public boolean nccOKIk2y;
    public Uri qLct9R1Ik;
    public int rGxYDgGQl;
    public int rj2oTU;
    public Graphics_cr u7AVZt5;
    public GLRender_gr v1apS;
    public int wZgCypW;
    public final boolean yzolvGg;

    static {
        HashMap hashMap = new HashMap();
        wG8XtF = hashMap;
        hashMap.put(-1004, "MEDIA_ERROR_IO");
        hashMap.put(-1007, "MEDIA_ERROR_MALFORMED");
        hashMap.put(-1010, "MEDIA_ERROR_UNSUPPORTED");
        hashMap.put(-110, "MEDIA_ERROR_TIMED_OUT");
        hashMap.put(3, "MEDIA_INFO_VIDEO_RENDERING_START");
        hashMap.put(100, "MEDIA_ERROR_SERVER_DIED");
        hashMap.put(1, "MEDIA_ERROR_UNKNOWN");
        hashMap.put(1, "MEDIA_INFO_UNKNOWN");
        hashMap.put(700, "MEDIA_INFO_VIDEO_TRACK_LAGGING");
        hashMap.put(701, "MEDIA_INFO_BUFFERING_START");
        hashMap.put(702, "MEDIA_INFO_BUFFERING_END");
        hashMap.put(800, "MEDIA_INFO_BAD_INTERLEAVING");
        hashMap.put(801, "MEDIA_INFO_NOT_SEEKABLE");
        hashMap.put(802, "MEDIA_INFO_METADATA_UPDATE");
        hashMap.put(901, "MEDIA_INFO_UNSUPPORTED_SUBTITLE");
        hashMap.put(902, "MEDIA_INFO_SUBTITLE_TIMED_OUT");
    }

    public UI_wq(Context context, UI_zs zsVar, boolean Ads_z, boolean z2, Graphics_ir irVar, da0 da0Var) {
        super(context);
        this.wZgCypW = 0;
        this.K9OlLG = 0;
        this.nccOKIk2y = false;
        this.efpUr = null;
        this.QVd7WzeM = zsVar;
        this.ETXmI = irVar;
        this.LjzdkTaiR = Ads_z;
        this.yzolvGg = z2;
        irVar.f6rOkeW(this);
        this.LyrUgTu = da0Var;
    }

    @Override // defpackage.xq
    public final void AAWjF6fH(Graphics_cr crVar) {
        this.u7AVZt5 = crVar;
    }

    @Override // defpackage.xq
    public final String ADIKda() {
        return "MediaPlayer".concat(true != this.LjzdkTaiR ? "" : " spherical");
    }

    @Override // defpackage.xq
    public final void ETXmI() {
        s90.f6rOkeW("AdMediaPlayerView stop");
        MediaPlayer mediaPlayer = this.VqSO4Lt;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.VqSO4Lt.release();
            this.VqSO4Lt = null;
            lfEweIeJ(0);
            this.K9OlLG = 0;
        }
        Graphics_ir irVar = this.ETXmI;
        if (irVar != null) {
            irVar.whjgU();
        }
    }

    public final void JDp16(boolean Ads_z) {
        s90.f6rOkeW("AdMediaPlayerView release");
        GLRender_gr grVar = this.v1apS;
        if (grVar != null) {
            grVar.whjgU();
            this.v1apS = null;
        }
        MediaPlayer mediaPlayer = this.VqSO4Lt;
        if (mediaPlayer != null) {
            mediaPlayer.reset();
            this.VqSO4Lt.release();
            this.VqSO4Lt = null;
            lfEweIeJ(0);
            if (Ads_z) {
                this.K9OlLG = 0;
            }
        }
    }

    @Override // defpackage.xq
    public final int K9OlLG() {
        if (rDKpR1()) {
            return this.VqSO4Lt.getCurrentPosition();
        }
        return 0;
    }

    @Override // defpackage.xq
    public final long LjzdkTaiR() {
        if (this.efpUr != null) {
            return wZgCypW() * this.efpUr.intValue();
        }
        return -1L;
    }

    @Override // defpackage.xq
    public final void LyrUgTu() {
        s90.f6rOkeW("AdMediaPlayerView pause");
        if (rDKpR1() && this.VqSO4Lt.isPlaying()) {
            this.VqSO4Lt.pause();
            lfEweIeJ(4);
            UI_d22.ETXmI.post(new uq(this, 4));
        }
        this.K9OlLG = 4;
    }

    @Override // defpackage.xq
    public final long O6GpiiET() {
        if (this.efpUr != null) {
            return (LjzdkTaiR() * this.O6GpiiET) / 100;
        }
        return -1L;
    }

    @Override // defpackage.xq
    public final void QVd7WzeM(String str) {
        Uri parse = Uri.parse(str);
        da f6rOkeW = da.f6rOkeW(parse);
        if (f6rOkeW == null || f6rOkeW.ADIKda != null) {
            if (f6rOkeW != null) {
                parse = Uri.parse(f6rOkeW.ADIKda);
            }
            this.qLct9R1Ik = parse;
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.rhcemTaC)).booleanValue()) {
                Uri uri = this.qLct9R1Ik;
                String scheme = uri == null ? null : uri.getScheme();
                if (scheme == null || (!scheme.equals("http") && !scheme.equals("https") && !scheme.equals("gcache"))) {
                    String valueOf = String.valueOf(scheme);
                    int i = s90.whjgU;
                    s90.HFMOOd6dn("Unsupported scheme: ".concat(valueOf));
                    return;
                }
            }
            this.kYyJL6z = 0;
            wDcZsq();
            requestLayout();
            invalidate();
        }
    }

    @Override // defpackage.xq
    public final void VqSO4Lt(int i) {
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 23);
        sb.append("AdMediaPlayerView seek ");
        sb.append(i);
        s90.f6rOkeW(sb.toString());
        if (!rDKpR1()) {
            this.kYyJL6z = i;
        } else {
            this.VqSO4Lt.seekTo(i);
            this.kYyJL6z = 0;
        }
    }

    @Override // defpackage.xq
    public final int kYyJL6z() {
        if (rDKpR1()) {
            return this.VqSO4Lt.getMetrics().getInt("android.media.mediaplayer.dropped");
        }
        return -1;
    }

    public final void lfEweIeJ(int i) {
        jr jrVar = this.AAWjF6fH;
        Graphics_ir irVar = this.ETXmI;
        if (i == 3) {
            if (irVar != null) {
                irVar.ul9uLJUM();
            }
            jrVar.ul9uLJUM = true;
            jrVar.f6rOkeW();
        } else if (this.wZgCypW == 3) {
            if (irVar != null) {
                irVar.yzolvGg = false;
            }
            jrVar.ul9uLJUM = false;
            jrVar.f6rOkeW();
        }
        this.wZgCypW = i;
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setSurfaceTextureListener(this);
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        this.O6GpiiET = i;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        s90.f6rOkeW("AdMediaPlayerView completion");
        lfEweIeJ(5);
        this.K9OlLG = 5;
        UI_d22.ETXmI.post(new uq(this, 0));
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = wG8XtF;
        String str = (String) hashMap.get(valueOf);
        String str2 = (String) hashMap.get(Integer.valueOf(i2));
        String wZgCypW = x81uH1X.wZgCypW(new StringBuilder(String.valueOf(str).length() + 38 + String.valueOf(str2).length()), "AdMediaPlayerView MediaPlayer error: ", str, ":", str2);
        int i3 = s90.whjgU;
        s90.HFMOOd6dn(wZgCypW);
        lfEweIeJ(-1);
        this.K9OlLG = -1;
        UI_d22.ETXmI.post(new WorkMgr_Kbtp3P(12, this, str, str2, false));
        return true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = wG8XtF;
        String str = (String) hashMap.get(valueOf);
        String str2 = (String) hashMap.get(Integer.valueOf(i2));
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 37 + String.valueOf(str2).length());
        sb.append("AdMediaPlayerView MediaPlayer info: ");
        sb.append(str);
        sb.append(":");
        sb.append(str2);
        s90.f6rOkeW(sb.toString());
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x005f, code lost:
    
        if (r1 > UI_r6) goto L31;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int i3;
        int defaultSize = View.getDefaultSize(this.rj2oTU, i);
        int defaultSize2 = View.getDefaultSize(this.rGxYDgGQl, i2);
        if (this.rj2oTU > 0 && this.rGxYDgGQl > 0 && this.v1apS == null) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            int size2 = View.MeasureSpec.getSize(i2);
            if (mode == 1073741824) {
                if (mode2 == 1073741824) {
                    int i4 = this.rj2oTU;
                    int i5 = i4 * size2;
                    int i6 = this.rGxYDgGQl;
                    int i7 = size * i6;
                    if (i5 < i7) {
                        defaultSize = i5 / i6;
                        defaultSize2 = size2;
                    } else {
                        if (i5 > i7) {
                            defaultSize2 = i7 / i4;
                            defaultSize = size;
                        }
                        defaultSize = size;
                        defaultSize2 = size2;
                    }
                } else {
                    mode = 1073741824;
                }
            }
            if (mode == 1073741824) {
                int Ads_i8 = (this.rGxYDgGQl * size) / this.rj2oTU;
                if (mode2 != Integer.MIN_VALUE || Ads_i8 <= size2) {
                    defaultSize2 = Ads_i8;
                    defaultSize = size;
                }
                defaultSize = size;
                defaultSize2 = size2;
            } else {
                int UI_i9 = this.rj2oTU;
                if (mode2 == 1073741824) {
                    i3 = (UI_i9 * size2) / this.rGxYDgGQl;
                    if (mode == Integer.MIN_VALUE) {
                    }
                } else {
                    int i10 = this.rGxYDgGQl;
                    if (mode2 != Integer.MIN_VALUE || i10 <= size2) {
                        size2 = i10;
                        i3 = UI_i9;
                    } else {
                        i3 = (size2 * UI_i9) / i10;
                    }
                    if (mode == Integer.MIN_VALUE && i3 > size) {
                        defaultSize2 = (i10 * size) / UI_i9;
                        defaultSize = size;
                    }
                }
                defaultSize = i3;
                defaultSize2 = size2;
            }
        }
        setMeasuredDimension(defaultSize, defaultSize2);
        GLRender_gr grVar = this.v1apS;
        if (grVar != null) {
            grVar.f6rOkeW(defaultSize, defaultSize2);
        }
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        s90.f6rOkeW("AdMediaPlayerView prepared");
        lfEweIeJ(2);
        Graphics_ir irVar = this.ETXmI;
        if (irVar != null && irVar.ADIKda && !irVar.AAWjF6fH) {
            BitmapEffectRenderer_Merged.ABtCvv(irVar.l844Z, irVar.ul9uLJUM, "vfr2");
            irVar.AAWjF6fH = true;
        }
        UI_d22.ETXmI.post(new Graphics_d10(this, mediaPlayer, false, 28));
        this.rj2oTU = mediaPlayer.getVideoWidth();
        this.rGxYDgGQl = mediaPlayer.getVideoHeight();
        int i = this.kYyJL6z;
        if (i != 0) {
            VqSO4Lt(i);
        }
        if (this.yzolvGg && rDKpR1() && this.VqSO4Lt.getCurrentPosition() > 0 && this.K9OlLG != 3) {
            s90.f6rOkeW("AdMediaPlayerView nudging MediaPlayer");
            MediaPlayer mediaPlayer2 = this.VqSO4Lt;
            if (mediaPlayer2 != null) {
                try {
                    mediaPlayer2.setVolume(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                } catch (IllegalStateException unused) {
                }
            } else {
                s90.HFMOOd6dn("AdMediaPlayerView setMediaPlayerVolume() called before onPrepared().");
            }
            this.VqSO4Lt.start();
            int currentPosition = this.VqSO4Lt.getCurrentPosition();
            h32.YjE2wtb2.QVd7WzeM.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            while (rDKpR1() && this.VqSO4Lt.getCurrentPosition() == currentPosition) {
                h32.YjE2wtb2.QVd7WzeM.getClass();
                if (System.currentTimeMillis() - currentTimeMillis > 250) {
                    break;
                }
            }
            this.VqSO4Lt.pause();
            u7AVZt5();
        }
        int i2 = this.rj2oTU;
        int i3 = this.rGxYDgGQl;
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 40 + String.valueOf(i3).length());
        sb.append("AdMediaPlayerView stream dimensions: ");
        sb.append(i2);
        sb.append(" x ");
        sb.append(i3);
        s90.UgSSdblux(sb.toString());
        if (this.K9OlLG == 3) {
            yzolvGg();
        }
        u7AVZt5();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        s90.f6rOkeW("AdMediaPlayerView surface created");
        wDcZsq();
        UI_d22.ETXmI.post(new uq(this, 1));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        s90.f6rOkeW("AdMediaPlayerView surface destroyed");
        MediaPlayer mediaPlayer = this.VqSO4Lt;
        if (mediaPlayer != null && this.kYyJL6z == 0) {
            this.kYyJL6z = mediaPlayer.getCurrentPosition();
        }
        GLRender_gr grVar = this.v1apS;
        if (grVar != null) {
            grVar.whjgU();
        }
        UI_d22.ETXmI.post(new uq(this, 2));
        JDp16(true);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        s90.f6rOkeW("AdMediaPlayerView surface changed");
        int i3 = this.K9OlLG;
        int i4 = 0;
        boolean Ads_z = this.rj2oTU == i && this.rGxYDgGQl == i2;
        if (this.VqSO4Lt != null && i3 == 3 && Ads_z) {
            int i5 = this.kYyJL6z;
            if (i5 != 0) {
                VqSO4Lt(i5);
            }
            yzolvGg();
        }
        GLRender_gr grVar = this.v1apS;
        if (grVar != null) {
            grVar.f6rOkeW(i, i2);
        }
        UI_d22.ETXmI.post(new vq(this, i, i2, i4));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        Graphics_ir irVar = this.ETXmI;
        if (irVar != null) {
            irVar.ezDzCv6(this);
        }
        this.ADIKda.f6rOkeW(surfaceTexture, this.u7AVZt5);
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 35 + String.valueOf(i2).length());
        sb.append("AdMediaPlayerView size changed: ");
        sb.append(i);
        sb.append(" x ");
        sb.append(i2);
        s90.f6rOkeW(sb.toString());
        this.rj2oTU = mediaPlayer.getVideoWidth();
        int videoHeight = mediaPlayer.getVideoHeight();
        this.rGxYDgGQl = videoHeight;
        if (this.rj2oTU == 0 || videoHeight == 0) {
            return;
        }
        requestLayout();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 47);
        sb.append("AdMediaPlayerView window visibility changed to ");
        sb.append(i);
        s90.f6rOkeW(sb.toString());
        UI_d22.ETXmI.post(new WorkMgr_MmKZ60O(this, i, 5));
        super.onWindowVisibilityChanged(i);
    }

    @Override // defpackage.xq
    public final void qLct9R1Ik(float f, float f2) {
        GLRender_gr grVar = this.v1apS;
        if (grVar != null) {
            grVar.ezDzCv6(f, f2);
        }
    }

    public final boolean rDKpR1() {
        int i;
        return (this.VqSO4Lt == null || (i = this.wZgCypW) == -1 || i == 0 || i == 1) ? false : true;
    }

    @Override // defpackage.xq
    public final int rGxYDgGQl() {
        MediaPlayer mediaPlayer = this.VqSO4Lt;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // defpackage.xq
    public final int rj2oTU() {
        MediaPlayer mediaPlayer = this.VqSO4Lt;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // android.view.View
    public final String toString() {
        String name = UI_wq.class.getName();
        String hexString = Integer.toHexString(hashCode());
        return lwH0w.LyrUgTu(name, "@", hexString, new StringBuilder(name.length() + 1 + String.valueOf(hexString).length()));
    }

    @Override // defpackage.xq
    public final void u7AVZt5() {
        jr jrVar = this.AAWjF6fH;
        boolean Ads_z = jrVar.l844Z;
        float f = TimelineKeyframeEngine.ezDzCv6;
        float f2 = Ads_z ? 0.0f : jrVar.UgSSdblux;
        if (jrVar.ezDzCv6) {
            f = f2;
        }
        MediaPlayer mediaPlayer = this.VqSO4Lt;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.setVolume(f, f);
            } catch (IllegalStateException unused) {
            }
        } else {
            int i = s90.whjgU;
            s90.HFMOOd6dn("AdMediaPlayerView setMediaPlayerVolume() called before onPrepared().");
        }
    }

    @Override // defpackage.xq
    public final long v1apS() {
        return 0L;
    }

    public final void wDcZsq() {
        SurfaceTexture surfaceTexture;
        da0 da0Var;
        s90.f6rOkeW("AdMediaPlayerView init MediaPlayer");
        SurfaceTexture surfaceTexture2 = getSurfaceTexture();
        if (this.qLct9R1Ik == null || surfaceTexture2 == null) {
            return;
        }
        JDp16(false);
        try {
            Graphics_gYOzq72AO gyozq72ao = h32.YjE2wtb2.O6GpiiET;
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.VqSO4Lt = mediaPlayer;
            mediaPlayer.setOnBufferingUpdateListener(this);
            this.VqSO4Lt.setOnCompletionListener(this);
            this.VqSO4Lt.setOnErrorListener(this);
            this.VqSO4Lt.setOnInfoListener(this);
            this.VqSO4Lt.setOnPreparedListener(this);
            this.VqSO4Lt.setOnVideoSizeChangedListener(this);
            this.O6GpiiET = 0;
            if (this.LjzdkTaiR) {
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.qpa2lv)).booleanValue() && (da0Var = this.LyrUgTu) != null) {
                    Analytics_xm f6rOkeW = da0Var.f6rOkeW();
                    f6rOkeW.kYyJL6z("action", "svp_ampv");
                    f6rOkeW.nccOKIk2y();
                }
                GLRender_gr grVar = new GLRender_gr(getContext());
                this.v1apS = grVar;
                int width = getWidth();
                int height = getHeight();
                grVar.O6GpiiET = width;
                grVar.rGxYDgGQl = height;
                grVar.LjzdkTaiR = surfaceTexture2;
                GLRender_gr grVar2 = this.v1apS;
                grVar2.start();
                if (grVar2.LjzdkTaiR == null) {
                    surfaceTexture = null;
                } else {
                    try {
                        grVar2.wG8XtF.await();
                    } catch (InterruptedException unused) {
                    }
                    surfaceTexture = grVar2.v1apS;
                }
                if (surfaceTexture != null) {
                    surfaceTexture2 = surfaceTexture;
                } else {
                    this.v1apS.whjgU();
                    this.v1apS = null;
                }
            }
            this.VqSO4Lt.setDataSource(getContext(), this.qLct9R1Ik);
            this.VqSO4Lt.setSurface(new Surface(surfaceTexture2));
            this.VqSO4Lt.setAudioStreamType(3);
            this.VqSO4Lt.setScreenOnWhilePlaying(true);
            this.VqSO4Lt.prepareAsync();
            lfEweIeJ(1);
        } catch (IOException | IllegalArgumentException | IllegalStateException | SecurityException unused2) {
            "Failed to initialize MediaPlayer at ".concat(String.valueOf(this.qLct9R1Ik));
            s90.AAWjF6fH(5);
            onError(this.VqSO4Lt, 1, 0);
        }
    }

    @Override // defpackage.xq
    public final int wZgCypW() {
        if (rDKpR1()) {
            return this.VqSO4Lt.getDuration();
        }
        return -1;
    }

    @Override // defpackage.xq
    public final void yzolvGg() {
        s90.f6rOkeW("AdMediaPlayerView play");
        if (rDKpR1()) {
            this.VqSO4Lt.start();
            lfEweIeJ(3);
            this.ADIKda.ezDzCv6 = true;
            UI_d22.ETXmI.post(new uq(this, 3));
        }
        this.K9OlLG = 3;
    }
}
