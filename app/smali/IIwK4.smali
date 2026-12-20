.class public final LIIwK4;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final ezDzCv6:LR37qge;

.field public final f6rOkeW:LPoseTrack_SidGeT8;

.field public final whjgU:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "ConstraintsCmdHandler"

    invoke-static {v0}, LDepthMeshTextureRenderer;->A05T2PMh(Ljava/lang/String;)Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LPoseTrack_SidGeT8;ILWorkMgr_OgKx9F5m;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LIIwK4;->f6rOkeW:LPoseTrack_SidGeT8;

    iput p3, p0, LIIwK4;->whjgU:I

    iget-object p1, p4, LWorkMgr_OgKx9F5m;->yzolvGg:LWorkMgr_w6epFAJOX;

    iget-object p1, p1, LWorkMgr_w6epFAJOX;->AAWjF6fH:Lvjrotf;

    new-instance p2, LR37qge;

    invoke-direct {p2, p1}, LR37qge;-><init>(Lvjrotf;)V

    iput-object p2, p0, LIIwK4;->ezDzCv6:LR37qge;

    return-void
.end method
