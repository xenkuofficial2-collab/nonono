.class public final Lv93Itrtl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LdnhQuq5;


# instance fields
.field public final synthetic f6rOkeW:LPoseTrack_fPHcPXCO;


# direct methods
.method public constructor <init>(LPoseTrack_fPHcPXCO;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv93Itrtl;->f6rOkeW:LPoseTrack_fPHcPXCO;

    return-void
.end method


# virtual methods
.method public final f6rOkeW()V
    .locals 1

    iget-object p0, p0, Lv93Itrtl;->f6rOkeW:LPoseTrack_fPHcPXCO;

    invoke-virtual {p0}, LPoseTrack_fPHcPXCO;->qLct9R1Ik()Ljava/lang/Object;

    move-result-object v0

    instance-of v0, v0, LxOWCxum;

    if-eqz v0, :cond_0

    sget-object v0, LRHta768t;->f6rOkeW:LRHta768t;

    invoke-virtual {p0, v0}, LPoseTrack_fPHcPXCO;->resumeWith(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method
