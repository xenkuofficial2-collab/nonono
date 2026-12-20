.class public final Ln8e3U9rp;
.super LZoQjxgQI;
.source "SourceFile"


# instance fields
.field public AAWjF6fH:LPoseTrack_WS0kg;

.field public ADIKda:LPoseTrack_gUo9vfan;

.field public synthetic ETXmI:Ljava/lang/Object;

.field public LyrUgTu:I

.field public QVd7WzeM:J

.field public final synthetic yzolvGg:LPoseTrack_enhMgvW;


# direct methods
.method public constructor <init>(LPoseTrack_enhMgvW;LZoQjxgQI;)V
    .locals 0

    iput-object p1, p0, Ln8e3U9rp;->yzolvGg:LPoseTrack_enhMgvW;

    invoke-direct {p0, p2}, LZoQjxgQI;-><init>(LSkjdi;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iput-object p1, p0, Ln8e3U9rp;->ETXmI:Ljava/lang/Object;

    iget p1, p0, Ln8e3U9rp;->LyrUgTu:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Ln8e3U9rp;->LyrUgTu:I

    const/4 v5, 0x0

    const/4 v6, 0x0

    iget-object v0, p0, Ln8e3U9rp;->yzolvGg:LPoseTrack_enhMgvW;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v7, p0

    invoke-virtual/range {v0 .. v7}, LPoseTrack_enhMgvW;->whjgU(LPoseTrack_gUo9vfan;LPoseTrack_WS0kg;ILjava/io/File;ZLOeH2scV0n;LZoQjxgQI;)Ljava/io/Serializable;

    move-result-object p0

    return-object p0
.end method
