package defpackage;

import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.net.Uri;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.Ads_io.FileNotFoundException;
import java.Ads_io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class MediaCodec_p02 implements wy1 {
    public final Context ADIKda;
    public final PlaybackSession ETXmI;
    public int JDp16;
    public ax1 LjzdkTaiR;
    public final k02 QVd7WzeM;
    public boolean YjE2wtb2;
    public i42 efpUr;
    public boolean j8bBm6Bc;
    public ax1 kYyJL6z;
    public int lfEweIeJ;
    public i42 nccOKIk2y;
    public String qLct9R1Ik;
    public int rDKpR1;
    public PlaybackMetrics.Builder rj2oTU;
    public ax1 u7AVZt5;
    public ot1 v1apS;
    public boolean wDcZsq;
    public i42 wG8XtF;
    public final Executor AAWjF6fH = EffectDef_r20.rinpGNjq6();
    public final o7 LyrUgTu = new o7();
    public final a7 wZgCypW = new a7();
    public final HashMap VqSO4Lt = new HashMap();
    public final HashMap K9OlLG = new HashMap();
    public final long yzolvGg = SystemClock.elapsedRealtime();
    public int rGxYDgGQl = 0;
    public int O6GpiiET = 0;

    public MediaCodec_p02(Context context, PlaybackSession playbackSession) {
        this.ADIKda = context.getApplicationContext();
        this.ETXmI = playbackSession;
        k02 k02Var = new k02();
        this.QVd7WzeM = k02Var;
        k02Var.ul9uLJUM = this;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0079, code lost:
    
        if (r4.equals("isml") != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008e, code lost:
    
        r4 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008c, code lost:
    
        if (r4.equals("ism") != false) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void AAWjF6fH(g8 g8Var, w52 w52Var) {
        int l844Z;
        int i;
        PlaybackMetrics.Builder builder = this.rj2oTU;
        if (w52Var == null || (l844Z = g8Var.l844Z(w52Var.f6rOkeW)) == -1) {
            return;
        }
        a7 a7Var = this.wZgCypW;
        int i2 = 0;
        g8Var.ul9uLJUM(l844Z, a7Var, false);
        int i3 = a7Var.ezDzCv6;
        o7 o7Var = this.LyrUgTu;
        g8Var.whjgU(i3, o7Var, 0L);
        hu1BIISQ hu1biisq = o7Var.whjgU.whjgU;
        if (hu1biisq != null) {
            Uri uri = hu1biisq.f6rOkeW;
            String str = to0.f6rOkeW;
            String scheme = uri.getScheme();
            if (scheme == null || !(EffectDef_p54LN8d.y5Wb1RRUB(scheme, "rtsp") || EffectDef_p54LN8d.y5Wb1RRUB(scheme, "rtspt"))) {
                String lastPathSegment = uri.getLastPathSegment();
                if (lastPathSegment != null) {
                    int lastIndexOf = lastPathSegment.lastIndexOf(46);
                    if (lastIndexOf >= 0) {
                        String tGbU5au = EffectDef_p54LN8d.tGbU5au(lastPathSegment.substring(lastIndexOf + 1));
                        switch (tGbU5au.hashCode()) {
                            case 104579:
                                break;
                            case 108321:
                                if (tGbU5au.equals("mpd")) {
                                    i = 0;
                                    break;
                                }
                                i = 4;
                                break;
                            case 3242057:
                                break;
                            case 3299913:
                                if (tGbU5au.equals("m3u8")) {
                                    i = 2;
                                    break;
                                }
                                i = 4;
                                break;
                            default:
                                i = 4;
                                break;
                        }
                        if (i != 4) {
                            i2 = i;
                        }
                    }
                    Pattern pattern = to0.ezDzCv6;
                    String path = uri.getPath();
                    path.getClass();
                    Matcher matcher = pattern.matcher(path);
                    if (matcher.matches()) {
                        String group = matcher.group(2);
                        if (group != null) {
                            if (!group.contains("format=mpd-time-csf")) {
                                if (group.contains("format=m3u8-aapl")) {
                                    i2 = 2;
                                }
                            }
                        }
                        i2 = 1;
                    }
                }
                i2 = 4;
            } else {
                i2 = 3;
            }
            i2 = i2 != 0 ? i2 != 1 ? i2 != 2 ? 1 : 4 : 5 : 3;
        }
        builder.setStreamType(i2);
        long j = o7Var.AAWjF6fH;
        if (j != -9223372036854775807L && !o7Var.ADIKda && !o7Var.HFMOOd6dn && !o7Var.whjgU()) {
            builder.setMediaDurationMillis(to0.rGxYDgGQl(j));
        }
        builder.setPlaybackType(true != o7Var.whjgU() ? 1 : 2);
        this.j8bBm6Bc = true;
    }

    @Override // defpackage.wy1
    public final void ADIKda(zi ziVar) {
        ax1 ax1Var = this.LjzdkTaiR;
        if (ax1Var != null) {
            i42 i42Var = ax1Var.ADIKda;
            if (i42Var.LjzdkTaiR == -1) {
                f32 f32Var = new f32(i42Var);
                f32Var.O6GpiiET = ziVar.f6rOkeW;
                f32Var.v1apS = ziVar.whjgU;
                this.LjzdkTaiR = new ax1((String) ax1Var.AAWjF6fH, new i42(f32Var));
            }
        }
    }

    public final void ETXmI() {
        PlaybackMetrics build;
        PlaybackMetrics.Builder builder = this.rj2oTU;
        if (builder != null && this.j8bBm6Bc) {
            builder.setAudioUnderrunCount(this.lfEweIeJ);
            this.rj2oTU.setVideoFramesDropped(this.JDp16);
            this.rj2oTU.setVideoFramesPlayed(this.rDKpR1);
            Long l = (Long) this.K9OlLG.get(this.qLct9R1Ik);
            this.rj2oTU.setNetworkTransferDurationMillis(l == null ? 0L : l.longValue());
            Long l2 = (Long) this.VqSO4Lt.get(this.qLct9R1Ik);
            this.rj2oTU.setNetworkBytesRead(l2 == null ? 0L : l2.longValue());
            this.rj2oTU.setStreamSource((l2 == null || l2.longValue() <= 0) ? 0 : 1);
            build = this.rj2oTU.build();
            this.AAWjF6fH.execute(new wt1(this, 4, build));
        }
        this.rj2oTU = null;
        this.qLct9R1Ik = null;
        this.lfEweIeJ = 0;
        this.JDp16 = 0;
        this.rDKpR1 = 0;
        this.nccOKIk2y = null;
        this.efpUr = null;
        this.wG8XtF = null;
        this.j8bBm6Bc = false;
    }

    @Override // defpackage.wy1
    public final void HFMOOd6dn(ot1 ot1Var) {
        this.v1apS = ot1Var;
    }

    public final void K9OlLG(ty1 ty1Var, String str) {
        w52 w52Var = ty1Var.ul9uLJUM;
        if ((w52Var == null || !w52Var.whjgU()) && str.equals(this.qLct9R1Ik)) {
            ETXmI();
        }
        this.K9OlLG.remove(str);
        this.VqSO4Lt.remove(str);
    }

    @Override // defpackage.wy1
    public final void LyrUgTu(bt1 bt1Var) {
        this.JDp16 += bt1Var.HFMOOd6dn;
        this.rDKpR1 += bt1Var.l844Z;
    }

    @Override // defpackage.wy1
    public final void QVd7WzeM(ty1 ty1Var, mhYgwG mhygwg) {
        w52 w52Var = ty1Var.ul9uLJUM;
        if (w52Var == null) {
            return;
        }
        i42 i42Var = (i42) mhygwg.ul9uLJUM;
        i42Var.getClass();
        ax1 ax1Var = new ax1(this.QVd7WzeM.f6rOkeW(ty1Var.whjgU, w52Var), i42Var);
        int i = mhygwg.f6rOkeW;
        if (i != 0) {
            if (i == 1) {
                this.kYyJL6z = ax1Var;
                return;
            } else if (i != 2) {
                if (i != 3) {
                    return;
                }
                this.u7AVZt5 = ax1Var;
                return;
            }
        }
        this.LjzdkTaiR = ax1Var;
    }

    @Override // defpackage.wy1
    public final void UgSSdblux(int i) {
        if (i == 1) {
            this.YjE2wtb2 = true;
        }
    }

    public final boolean VqSO4Lt(ax1 ax1Var) {
        String str;
        if (ax1Var == null) {
            return false;
        }
        k02 k02Var = this.QVd7WzeM;
        String str2 = (String) ax1Var.AAWjF6fH;
        synchronized (k02Var) {
            str = k02Var.UgSSdblux;
        }
        return str2.equals(str);
    }

    @Override // defpackage.wy1
    public final void pCMOplmOO(ty1 ty1Var, int i, long j) {
        w52 w52Var = ty1Var.ul9uLJUM;
        if (w52Var != null) {
            String f6rOkeW = this.QVd7WzeM.f6rOkeW(ty1Var.whjgU, w52Var);
            HashMap hashMap = this.VqSO4Lt;
            Long l = (Long) hashMap.get(f6rOkeW);
            HashMap hashMap2 = this.K9OlLG;
            Long l2 = (Long) hashMap2.get(f6rOkeW);
            hashMap.put(f6rOkeW, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            hashMap2.put(f6rOkeW, Long.valueOf((l2 != null ? l2.longValue() : 0L) + i));
        }
    }

    public final void ul9uLJUM(int i, long j, i42 i42Var, int i2) {
        TrackChangeEvent.Builder timeSinceCreatedMillis;
        TrackChangeEvent build;
        timeSinceCreatedMillis = drwz0HZ.wZgCypW(i).setTimeSinceCreatedMillis(j - this.yzolvGg);
        if (i42Var != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(i2 != 1 ? 1 : 2);
            String str = i42Var.LyrUgTu;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = i42Var.wZgCypW;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = i42Var.QVd7WzeM;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i3 = i42Var.AAWjF6fH;
            if (i3 != -1) {
                timeSinceCreatedMillis.setBitrate(i3);
            }
            int i4 = i42Var.v1apS;
            if (i4 != -1) {
                timeSinceCreatedMillis.setWidth(i4);
            }
            int i5 = i42Var.LjzdkTaiR;
            if (i5 != -1) {
                timeSinceCreatedMillis.setHeight(i5);
            }
            int i6 = i42Var.j8bBm6Bc;
            if (i6 != -1) {
                timeSinceCreatedMillis.setChannelCount(i6);
            }
            int i7 = i42Var.IexGxNR;
            if (i7 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i7);
            }
            String str4 = i42Var.ul9uLJUM;
            if (str4 != null) {
                String str5 = to0.f6rOkeW;
                String[] split = str4.split("-", -1);
                Pair create = Pair.create(split[0], split.length >= 2 ? split[1] : null);
                timeSinceCreatedMillis.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = i42Var.nccOKIk2y;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.j8bBm6Bc = true;
        build = timeSinceCreatedMillis.build();
        this.AAWjF6fH.execute(new c51(this, 5, build));
    }

    @Override // defpackage.wy1
    public final void wZgCypW(IOException iOException) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:208:0x02b2, code lost:
    
        if (r14 != 1) goto L182;
     */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0214 A[PHI: r4
      0x0214: PHI (r4v38 int) = (r4v29 int), (r4v59 int) binds: [B:231:0x0304, B:161:0x0211] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0218 A[PHI: r4
      0x0218: PHI (r4v37 int) = (r4v29 int), (r4v59 int) binds: [B:231:0x0304, B:161:0x0211] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x021c A[PHI: r4
      0x021c: PHI (r4v36 int) = (r4v29 int), (r4v59 int) binds: [B:231:0x0304, B:161:0x0211] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0220 A[PHI: r4
      0x0220: PHI (r4v35 int) = (r4v29 int), (r4v59 int) binds: [B:231:0x0304, B:161:0x0211] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0224 A[PHI: r4
      0x0224: PHI (r4v34 int) = (r4v29 int), (r4v59 int) binds: [B:231:0x0304, B:161:0x0211] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x055a A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x043a  */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [ax1, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r8v4 */
    @Override // defpackage.wy1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void yzolvGg(ry1 ry1Var, uy1 uy1Var) {
        ?? r8;
        int i;
        int i2;
        boolean Ads_z;
        MLInfer_gw1 gw1Var;
        int i3;
        MediaCodec_p02 p02Var;
        PlaybackStateEvent.Builder state;
        PlaybackStateEvent.Builder timeSinceCreatedMillis;
        PlaybackStateEvent build;
        NetworkEvent.Builder networkType;
        NetworkEvent.Builder timeSinceCreatedMillis2;
        NetworkEvent build2;
        boolean z2;
        i42 i42Var;
        int i4;
        int errorCode;
        PlaybackErrorEvent.Builder timeSinceCreatedMillis3;
        PlaybackErrorEvent.Builder errorCode2;
        PlaybackErrorEvent.Builder subErrorCode;
        PlaybackErrorEvent.Builder exception;
        PlaybackErrorEvent build3;
        g02 g02Var;
        int i5;
        int i6;
        if (((e22) uy1Var.ADIKda).f6rOkeW.size() == 0) {
            return;
        }
        int i7 = 0;
        for (int Ads_i8 = 0; Ads_i8 < ((e22) uy1Var.ADIKda).f6rOkeW.size(); Ads_i8++) {
            SparseBooleanArray sparseBooleanArray = ((e22) uy1Var.ADIKda).f6rOkeW;
            PoseTrack_ATPsxy9L.WfEYtijf(Ads_i8, sparseBooleanArray.size());
            int keyAt = sparseBooleanArray.keyAt(Ads_i8);
            ty1 ty1Var = (ty1) ((SparseArray) uy1Var.AAWjF6fH).get(keyAt);
            ty1Var.getClass();
            k02 k02Var = this.QVd7WzeM;
            if (keyAt == 0) {
                synchronized (k02Var) {
                    try {
                        if (k02Var.ul9uLJUM == null) {
                            throw null;
                        }
                        g8 g8Var = k02Var.l844Z;
                        k02Var.l844Z = ty1Var.whjgU;
                        Iterator it = k02Var.ezDzCv6.values().iterator();
                        while (it.hasNext()) {
                            j02 j02Var = (j02) it.next();
                            if (j02Var.f6rOkeW(g8Var, k02Var.l844Z) && !j02Var.whjgU(ty1Var)) {
                            }
                            it.remove();
                            if (j02Var.f6rOkeW.equals(k02Var.UgSSdblux)) {
                                k02Var.ul9uLJUM(j02Var);
                            }
                            if (j02Var.l844Z) {
                                k02Var.ul9uLJUM.K9OlLG(ty1Var, j02Var.f6rOkeW);
                            }
                        }
                        k02Var.ezDzCv6(ty1Var);
                    } finally {
                    }
                }
            } else if (keyAt == 11) {
                synchronized (k02Var) {
                    try {
                        if (k02Var.ul9uLJUM == null) {
                            throw null;
                        }
                        Iterator it2 = k02Var.ezDzCv6.values().iterator();
                        while (it2.hasNext()) {
                            j02 j02Var2 = (j02) it2.next();
                            if (j02Var2.whjgU(ty1Var)) {
                                it2.remove();
                                if (j02Var2.f6rOkeW.equals(k02Var.UgSSdblux)) {
                                    k02Var.ul9uLJUM(j02Var2);
                                }
                                if (j02Var2.l844Z) {
                                    k02Var.ul9uLJUM.K9OlLG(ty1Var, j02Var2.f6rOkeW);
                                }
                            }
                        }
                        k02Var.ezDzCv6(ty1Var);
                    } finally {
                    }
                }
            } else {
                k02Var.whjgU(ty1Var);
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (uy1Var.f6rOkeW(0)) {
            ty1 ty1Var2 = (ty1) ((SparseArray) uy1Var.AAWjF6fH).get(0);
            ty1Var2.getClass();
            if (this.rj2oTU != null) {
                AAWjF6fH(ty1Var2.whjgU, ty1Var2.ul9uLJUM);
            }
        }
        int UI_i9 = 6;
        int i10 = 3;
        if (uy1Var.f6rOkeW(2) && this.rj2oTU != null) {
            h41 h41Var = ry1Var.zPZt4ZDH().f6rOkeW;
            int size = h41Var.size();
            int i11 = 0;
            loop3: while (true) {
                if (i11 >= size) {
                    g02Var = null;
                    break;
                }
                je jeVar = (je) h41Var.get(i11);
                int i12 = i7;
                while (true) {
                    i6 = i11 + 1;
                    if (i12 < jeVar.f6rOkeW) {
                        if (jeVar.l844Z[i12] && (g02Var = jeVar.whjgU.ul9uLJUM[i12].rj2oTU) != null) {
                            break loop3;
                        } else {
                            i12++;
                        }
                    }
                }
                i11 = i6;
                i7 = 0;
            }
            if (g02Var != null) {
                PlaybackMetrics.Builder builder = this.rj2oTU;
                String str = to0.f6rOkeW;
                PlaybackMetrics.Builder rj2oTU = UI_tHwGk9.rj2oTU(builder);
                int i13 = 0;
                while (true) {
                    if (i13 >= g02Var.ETXmI) {
                        i5 = 1;
                        break;
                    }
                    UUID uuid = g02Var.ADIKda[i13].AAWjF6fH;
                    if (uuid.equals(mt0.ul9uLJUM)) {
                        i5 = 3;
                        break;
                    } else if (uuid.equals(mt0.l844Z)) {
                        i5 = 2;
                        break;
                    } else {
                        if (uuid.equals(mt0.ezDzCv6)) {
                            i5 = 6;
                            break;
                        }
                        i13++;
                    }
                }
                rj2oTU.setDrmType(i5);
            }
        }
        if (uy1Var.f6rOkeW(1011)) {
            this.lfEweIeJ++;
        }
        ot1 ot1Var = this.v1apS;
        if (ot1Var != null) {
            Context context = this.ADIKda;
            int i14 = ot1Var.ADIKda;
            if (i14 == 1001) {
                i4 = 20;
            } else {
                boolean z3 = ot1Var.QVd7WzeM == 1;
                int i15 = ot1Var.wZgCypW;
                Throwable cause = ot1Var.getCause();
                cause.getClass();
                if (cause instanceof IOException) {
                    if (cause instanceof kq1) {
                        errorCode = ((kq1) cause).QVd7WzeM;
                        i4 = 5;
                    } else if (cause instanceof y) {
                        errorCode = 0;
                        i4 = 11;
                    } else {
                        boolean Ads_z4 = cause instanceof jp1;
                        if (Ads_z4 || (cause instanceof gs1)) {
                            if (GLRender_lg0.yzolvGg(context).LyrUgTu() == 1) {
                                i4 = 3;
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    i4 = 6;
                                } else if (cause2 instanceof SocketTimeoutException) {
                                    errorCode = 0;
                                    i4 = 7;
                                } else if (Ads_z4 && ((jp1) cause).AAWjF6fH == 1) {
                                    errorCode = 0;
                                    i4 = 4;
                                } else {
                                    errorCode = 0;
                                    i4 = 8;
                                }
                            }
                        } else if (i14 == 1002) {
                            i4 = 21;
                        } else if (cause instanceof e42) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                errorCode = to0.QVd7WzeM(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                switch (to0.HFMOOd6dn(errorCode)) {
                                    case 6002:
                                        i4 = 24;
                                        break;
                                    case 6003:
                                        i4 = 28;
                                        break;
                                    case 6004:
                                        i4 = 25;
                                        break;
                                    case 6005:
                                        i4 = 26;
                                        break;
                                    default:
                                        i4 = 27;
                                        break;
                                }
                            } else if (cause3 instanceof MediaDrmResetException) {
                                i4 = 27;
                            } else if (cause3 instanceof NotProvisionedException) {
                                i4 = 24;
                            } else if (cause3 instanceof DeniedByServerException) {
                                i4 = 29;
                            } else {
                                if (!(cause3 instanceof h42)) {
                                    i4 = 30;
                                }
                                i4 = 23;
                            }
                        } else if ((cause instanceof tn1) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            i4 = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? 32 : 31;
                        } else {
                            i4 = 9;
                        }
                    }
                    timeSinceCreatedMillis3 = drwz0HZ.QVd7WzeM().setTimeSinceCreatedMillis(elapsedRealtime - this.yzolvGg);
                    errorCode2 = timeSinceCreatedMillis3.setErrorCode(i4);
                    subErrorCode = errorCode2.setSubErrorCode(errorCode);
                    exception = subErrorCode.setException(ot1Var);
                    build3 = exception.build();
                    this.AAWjF6fH.execute(new c51(this, UI_i9, build3));
                    this.j8bBm6Bc = true;
                    this.v1apS = null;
                } else {
                    if (z3) {
                        i4 = 35;
                        if (i15 != 0) {
                        }
                    }
                    if (z3 && i15 == 3) {
                        i4 = 15;
                    } else {
                        if (!z3 || i15 != 2) {
                            if (cause instanceof x42) {
                                errorCode = to0.QVd7WzeM(((x42) cause).QVd7WzeM);
                                i4 = 13;
                            } else {
                                i4 = 14;
                                if (cause instanceof MediaCodec_t42) {
                                    errorCode = ((MediaCodec_t42) cause).ADIKda;
                                } else if (!(cause instanceof OutOfMemoryError)) {
                                    if (cause instanceof n22) {
                                        i4 = 17;
                                    } else if (cause instanceof o22) {
                                        errorCode = ((o22) cause).ADIKda;
                                        i4 = 18;
                                    } else if (cause instanceof MediaCodec.CryptoException) {
                                        errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                                        switch (to0.HFMOOd6dn(errorCode)) {
                                        }
                                    } else {
                                        i4 = 22;
                                    }
                                }
                            }
                            timeSinceCreatedMillis3 = drwz0HZ.QVd7WzeM().setTimeSinceCreatedMillis(elapsedRealtime - this.yzolvGg);
                            errorCode2 = timeSinceCreatedMillis3.setErrorCode(i4);
                            subErrorCode = errorCode2.setSubErrorCode(errorCode);
                            exception = subErrorCode.setException(ot1Var);
                            build3 = exception.build();
                            this.AAWjF6fH.execute(new c51(this, UI_i9, build3));
                            this.j8bBm6Bc = true;
                            this.v1apS = null;
                        }
                        i4 = 23;
                    }
                }
            }
            errorCode = 0;
            timeSinceCreatedMillis3 = drwz0HZ.QVd7WzeM().setTimeSinceCreatedMillis(elapsedRealtime - this.yzolvGg);
            errorCode2 = timeSinceCreatedMillis3.setErrorCode(i4);
            subErrorCode = errorCode2.setSubErrorCode(errorCode);
            exception = subErrorCode.setException(ot1Var);
            build3 = exception.build();
            this.AAWjF6fH.execute(new c51(this, UI_i9, build3));
            this.j8bBm6Bc = true;
            this.v1apS = null;
        }
        if (uy1Var.f6rOkeW(2)) {
            cf zPZt4ZDH = ry1Var.zPZt4ZDH();
            boolean f6rOkeW = zPZt4ZDH.f6rOkeW(2);
            boolean f6rOkeW2 = zPZt4ZDH.f6rOkeW(1);
            boolean f6rOkeW3 = zPZt4ZDH.f6rOkeW(3);
            if (f6rOkeW || f6rOkeW2) {
                z2 = f6rOkeW3;
            } else if (f6rOkeW3) {
                z2 = true;
            }
            if (f6rOkeW) {
                i42Var = null;
            } else {
                i42Var = null;
                if (!Objects.equals(this.nccOKIk2y, null)) {
                    int i16 = this.nccOKIk2y == null ? 1 : 0;
                    this.nccOKIk2y = null;
                    i = 4;
                    ul9uLJUM(1, elapsedRealtime, null, i16);
                    if (!f6rOkeW2 && !Objects.equals(this.efpUr, i42Var)) {
                        int i17 = this.efpUr != null ? 1 : 0;
                        this.efpUr = i42Var;
                        ul9uLJUM(0, elapsedRealtime, i42Var, i17);
                    }
                    if (!z2 && !Objects.equals(this.wG8XtF, i42Var)) {
                        int i18 = this.wG8XtF != null ? 1 : 0;
                        this.wG8XtF = i42Var;
                        ul9uLJUM(2, elapsedRealtime, i42Var, i18);
                    }
                    r8 = i42Var;
                    if (VqSO4Lt(this.LjzdkTaiR)) {
                        i42 i42Var2 = this.LjzdkTaiR.ADIKda;
                        if (i42Var2.LjzdkTaiR != -1) {
                            if (!Objects.equals(this.nccOKIk2y, i42Var2)) {
                                int i19 = this.nccOKIk2y == null ? 1 : 0;
                                this.nccOKIk2y = i42Var2;
                                ul9uLJUM(1, elapsedRealtime, i42Var2, i19);
                            }
                            this.LjzdkTaiR = r8;
                        }
                    }
                    if (VqSO4Lt(this.kYyJL6z)) {
                        i42 i42Var3 = this.kYyJL6z.ADIKda;
                        if (!Objects.equals(this.efpUr, i42Var3)) {
                            int i20 = this.efpUr == null ? 1 : 0;
                            this.efpUr = i42Var3;
                            ul9uLJUM(0, elapsedRealtime, i42Var3, i20);
                        }
                        this.kYyJL6z = r8;
                    }
                    if (VqSO4Lt(this.u7AVZt5)) {
                        i42 i42Var4 = this.u7AVZt5.ADIKda;
                        if (!Objects.equals(this.wG8XtF, i42Var4)) {
                            int DataModel_i21 = this.wG8XtF == null ? 1 : 0;
                            this.wG8XtF = i42Var4;
                            ul9uLJUM(2, elapsedRealtime, i42Var4, DataModel_i21);
                        }
                        this.u7AVZt5 = r8;
                    }
                    switch (GLRender_lg0.yzolvGg(this.ADIKda).LyrUgTu()) {
                        case 0:
                            i2 = 0;
                            break;
                        case 1:
                            i2 = 9;
                            break;
                        case 2:
                            i2 = 2;
                            break;
                        case 3:
                            i2 = i;
                            break;
                        case 4:
                            i2 = 5;
                            break;
                        case 5:
                            i2 = 6;
                            break;
                        case 6:
                        case 8:
                        default:
                            i2 = 1;
                            break;
                        case 7:
                            i2 = 3;
                            break;
                        case 9:
                            i2 = 8;
                            break;
                        case 10:
                            i2 = 7;
                            break;
                    }
                    if (i2 != this.O6GpiiET) {
                        this.O6GpiiET = i2;
                        networkType = drwz0HZ.AAWjF6fH().setNetworkType(i2);
                        timeSinceCreatedMillis2 = networkType.setTimeSinceCreatedMillis(elapsedRealtime - this.yzolvGg);
                        build2 = timeSinceCreatedMillis2.build();
                        this.AAWjF6fH.execute(new c51(this, i, build2));
                    }
                    if (ry1Var.jtb1B() != 2) {
                        Ads_z = false;
                        this.YjE2wtb2 = false;
                    } else {
                        Ads_z = false;
                    }
                    ry1Var.QVd7WzeM.whjgU();
                    gw1Var = ry1Var.AAWjF6fH;
                    gw1Var.QEqajtNvz();
                    if (gw1Var.oi1me3gJ.UgSSdblux == null) {
                        this.wDcZsq = Ads_z;
                    } else if (uy1Var.f6rOkeW(10)) {
                        this.wDcZsq = true;
                    }
                    int jtb1B = ry1Var.jtb1B();
                    if (this.YjE2wtb2) {
                        i3 = 5;
                    } else if (this.wDcZsq) {
                        i3 = 13;
                    } else if (jtb1B == i) {
                        i3 = 11;
                    } else {
                        i3 = 12;
                        if (jtb1B == 2) {
                            int i22 = this.rGxYDgGQl;
                            i3 = (i22 == 0 || i22 == 2 || i22 == 12) ? 2 : !ry1Var.czBZ9f() ? 7 : ry1Var.cjTGaAf() != 0 ? 10 : 6;
                        } else if (jtb1B == 3) {
                            i3 = !ry1Var.czBZ9f() ? i : ry1Var.cjTGaAf() != 0 ? 9 : 3;
                        } else if (jtb1B != 1 || this.rGxYDgGQl == 0) {
                            i3 = this.rGxYDgGQl;
                        }
                    }
                    if (this.rGxYDgGQl != i3) {
                        this.rGxYDgGQl = i3;
                        this.j8bBm6Bc = true;
                        state = drwz0HZ.LyrUgTu().setState(this.rGxYDgGQl);
                        timeSinceCreatedMillis = state.setTimeSinceCreatedMillis(elapsedRealtime - this.yzolvGg);
                        build = timeSinceCreatedMillis.build();
                        this.AAWjF6fH.execute(new wt1(this, i10, build));
                    }
                    if (uy1Var.f6rOkeW(1028)) {
                        k02 k02Var2 = this.QVd7WzeM;
                        ty1 ty1Var3 = (ty1) ((SparseArray) uy1Var.AAWjF6fH).get(1028);
                        ty1Var3.getClass();
                        synchronized (k02Var2) {
                            try {
                                String str2 = k02Var2.UgSSdblux;
                                if (str2 != null) {
                                    j02 j02Var3 = (j02) k02Var2.ezDzCv6.get(str2);
                                    if (j02Var3 == null) {
                                        throw r8;
                                    }
                                    k02Var2.ul9uLJUM(j02Var3);
                                }
                                Iterator it3 = k02Var2.ezDzCv6.values().iterator();
                                while (it3.hasNext()) {
                                    j02 j02Var4 = (j02) it3.next();
                                    it3.remove();
                                    if (j02Var4.l844Z && (p02Var = k02Var2.ul9uLJUM) != null) {
                                        p02Var.K9OlLG(ty1Var3, j02Var4.f6rOkeW);
                                    }
                                }
                            } finally {
                            }
                        }
                        return;
                    }
                    return;
                }
            }
            i = 4;
            if (!f6rOkeW2) {
                if (this.efpUr != null) {
                }
                this.efpUr = i42Var;
                ul9uLJUM(0, elapsedRealtime, i42Var, i17);
            }
            if (!z2) {
                if (this.wG8XtF != null) {
                }
                this.wG8XtF = i42Var;
                ul9uLJUM(2, elapsedRealtime, i42Var, i18);
            }
            r8 = i42Var;
            if (VqSO4Lt(this.LjzdkTaiR)) {
            }
            if (VqSO4Lt(this.kYyJL6z)) {
            }
            if (VqSO4Lt(this.u7AVZt5)) {
            }
            switch (GLRender_lg0.yzolvGg(this.ADIKda).LyrUgTu()) {
            }
            if (i2 != this.O6GpiiET) {
            }
            if (ry1Var.jtb1B() != 2) {
            }
            ry1Var.QVd7WzeM.whjgU();
            gw1Var = ry1Var.AAWjF6fH;
            gw1Var.QEqajtNvz();
            if (gw1Var.oi1me3gJ.UgSSdblux == null) {
            }
            int jtb1B2 = ry1Var.jtb1B();
            if (this.YjE2wtb2) {
            }
            if (this.rGxYDgGQl != i3) {
            }
            if (uy1Var.f6rOkeW(1028)) {
            }
        }
        r8 = 0;
        i = 4;
        if (VqSO4Lt(this.LjzdkTaiR)) {
        }
        if (VqSO4Lt(this.kYyJL6z)) {
        }
        if (VqSO4Lt(this.u7AVZt5)) {
        }
        switch (GLRender_lg0.yzolvGg(this.ADIKda).LyrUgTu()) {
        }
        if (i2 != this.O6GpiiET) {
        }
        if (ry1Var.jtb1B() != 2) {
        }
        ry1Var.QVd7WzeM.whjgU();
        gw1Var = ry1Var.AAWjF6fH;
        gw1Var.QEqajtNvz();
        if (gw1Var.oi1me3gJ.UgSSdblux == null) {
        }
        int jtb1B22 = ry1Var.jtb1B();
        if (this.YjE2wtb2) {
        }
        if (this.rGxYDgGQl != i3) {
        }
        if (uy1Var.f6rOkeW(1028)) {
        }
    }
}
