package defpackage;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class x02 extends AudioDeviceCallback {
    public final /* synthetic */ bn f6rOkeW;

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.f6rOkeW.rj2oTU();
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        bn bnVar;
        String str = to0.f6rOkeW;
        int length = audioDeviceInfoArr.length;
        int i = 0;
        while (true) {
            bnVar = this.f6rOkeW;
            if (i >= length) {
                break;
            }
            if (Objects.equals(audioDeviceInfoArr[i], (AudioDeviceInfo) bnVar.qLct9R1Ik)) {
                bnVar.qLct9R1Ik = null;
                break;
            }
            i++;
        }
        bnVar.rj2oTU();
    }
}
