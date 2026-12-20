.class public final LQnsCEK;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LokjsXjq8;


# instance fields
.field public final synthetic ADIKda:LPoseTrack_fPHcPXCO;


# direct methods
.method public synthetic constructor <init>(LPoseTrack_fPHcPXCO;)V
    .locals 0

    iput-object p1, p0, LQnsCEK;->ADIKda:LPoseTrack_fPHcPXCO;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public AAWjF6fH()V
    .locals 1

    iget-object p0, p0, LQnsCEK;->ADIKda:LPoseTrack_fPHcPXCO;

    invoke-virtual {p0}, LPoseTrack_fPHcPXCO;->qLct9R1Ik()Ljava/lang/Object;

    move-result-object v0

    instance-of v0, v0, LxOWCxum;

    if-eqz v0, :cond_0

    sget-object v0, LRHta768t;->f6rOkeW:LRHta768t;

    invoke-virtual {p0, v0}, LPoseTrack_fPHcPXCO;->resumeWith(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

.method public f6rOkeW(LBemFWjc;Ljava/util/List;)V
    .locals 1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p0, p0, LQnsCEK;->ADIKda:LPoseTrack_fPHcPXCO;

    invoke-virtual {p0}, LPoseTrack_fPHcPXCO;->qLct9R1Ik()Ljava/lang/Object;

    move-result-object v0

    instance-of v0, v0, LxOWCxum;

    if-eqz v0, :cond_0

    new-instance v0, LDataModel_yluye;

    invoke-direct {v0, p1, p2}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, LPoseTrack_fPHcPXCO;->resumeWith(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method
