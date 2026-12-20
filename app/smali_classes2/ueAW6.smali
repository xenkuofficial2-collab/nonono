.class public final LueAW6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHZG6iE9;


# instance fields
.field public final synthetic AAWjF6fH:J

.field public final synthetic ADIKda:LKDFtU;

.field public final synthetic ETXmI:LxxxBs8;

.field public final synthetic QVd7WzeM:Z

.field public final synthetic yzolvGg:LXDTT9UA2s;


# direct methods
.method public constructor <init>(LKDFtU;JZLxxxBs8;LXDTT9UA2s;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LueAW6;->ADIKda:LKDFtU;

    iput-wide p2, p0, LueAW6;->AAWjF6fH:J

    iput-boolean p4, p0, LueAW6;->QVd7WzeM:Z

    iput-object p5, p0, LueAW6;->ETXmI:LxxxBs8;

    iput-object p6, p0, LueAW6;->yzolvGg:LXDTT9UA2s;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eq v0, v1, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    and-int/2addr p2, v2

    invoke-virtual {p1, p2, v0}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result p2

    if-eqz p2, :cond_1

    sget-object p2, LRyRPy;->rj2oTU:LjKCVpB2J;

    iget-object v0, p0, LueAW6;->ADIKda:LKDFtU;

    invoke-virtual {p2, v0}, LjKCVpB2J;->f6rOkeW(Ljava/lang/Object;)LUI_l8wZe;

    move-result-object p2

    new-instance v0, LPoseTrack_Wdag6J;

    iget-object v4, p0, LueAW6;->ETXmI:LxxxBs8;

    iget-object v5, p0, LueAW6;->yzolvGg:LXDTT9UA2s;

    iget-wide v1, p0, LueAW6;->AAWjF6fH:J

    iget-boolean v3, p0, LueAW6;->QVd7WzeM:Z

    invoke-direct/range {v0 .. v5}, LPoseTrack_Wdag6J;-><init>(JZLxxxBs8;LXDTT9UA2s;)V

    const p0, 0x4b1ac501    # 1.0142977E7f

    invoke-static {p0, v0, p1}, LEffectDef_ahYTF0COw;->ABtCvv(ILEevsR;LPoseTrack_A9wpCYS;)LPoseTrack_I5TUgJER;

    move-result-object p0

    const/16 v0, 0x38

    invoke-static {p2, p0, p1, v0}, LEffectDef_gFtJR2g0;->ezDzCv6(LUI_l8wZe;LHZG6iE9;LPoseTrack_A9wpCYS;I)V

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_1
    sget-object p0, LRHta768t;->f6rOkeW:LRHta768t;

    return-object p0
.end method
