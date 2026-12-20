.class public final LuIPuN;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public AAWjF6fH:J

.field public ADIKda:Ljava/util/List;

.field public ETXmI:LF6ohoFf;

.field public HFMOOd6dn:Ljava/util/List;

.field public K9OlLG:Ljava/lang/Float;

.field public LjzdkTaiR:Ljava/util/List;

.field public LyrUgTu:I

.field public O6GpiiET:[F

.field public QVd7WzeM:Z

.field public UgSSdblux:Ljava/util/List;

.field public VqSO4Lt:LPoseTrack_oXtxfp9;

.field public YjE2wtb2:Z

.field public efpUr:LPoseTrack_oXtxfp9;

.field public final ezDzCv6:LGLRender_NOXDWhz;

.field public final f6rOkeW:LPoseTrack_WS0kg;

.field public kYyJL6z:LQdZT73;

.field public l844Z:Ljava/util/List;

.field public nccOKIk2y:Ljava/lang/Float;

.field public pCMOplmOO:LR6Iu8;

.field public qLct9R1Ik:I

.field public rGxYDgGQl:LPoseTrack_oXtxfp9;

.field public rj2oTU:Ljava/lang/Float;

.field public u7AVZt5:Lx2H0KUDb1;

.field public ul9uLJUM:LgmEdy1;

.field public v1apS:Ljava/util/List;

.field public wDcZsq:Z

.field public wG8XtF:LfaUi95Od;

.field public wZgCypW:Ljava/nio/FloatBuffer;

.field public final whjgU:LPoseTrack_gUo9vfan;

.field public yzolvGg:LGIicG;


# direct methods
.method public constructor <init>(LPoseTrack_gUo9vfan;LPoseTrack_WS0kg;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LuIPuN;->f6rOkeW:LPoseTrack_WS0kg;

    iput-object p1, p0, LuIPuN;->whjgU:LPoseTrack_gUo9vfan;

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    new-instance p1, LGLRender_NOXDWhz;

    const/4 p2, 0x2

    invoke-direct {p1, p2}, LGLRender_NOXDWhz;-><init>(I)V

    iput-object p1, p0, LuIPuN;->ezDzCv6:LGLRender_NOXDWhz;

    sget-object p1, LiSrlW8ZYG;->ADIKda:LiSrlW8ZYG;

    iput-object p1, p0, LuIPuN;->HFMOOd6dn:Ljava/util/List;

    iput-object p1, p0, LuIPuN;->ADIKda:Ljava/util/List;

    const/4 p2, 0x1

    iput p2, p0, LuIPuN;->qLct9R1Ik:I

    iput-object p1, p0, LuIPuN;->v1apS:Ljava/util/List;

    iput-object p1, p0, LuIPuN;->LjzdkTaiR:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final f6rOkeW()LF6ohoFf;
    .locals 0

    iget-object p0, p0, LuIPuN;->ETXmI:LF6ohoFf;

    return-object p0
.end method
