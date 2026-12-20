.class public final LgZVzOU;
.super Ljava/lang/UnsupportedOperationException;
.source "SourceFile"


# instance fields
.field public final ADIKda:LMLInfer_WIy18LJq;


# direct methods
.method public constructor <init>(LMLInfer_WIy18LJq;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    iput-object p1, p0, LgZVzOU;->ADIKda:LMLInfer_WIy18LJq;

    return-void
.end method


# virtual methods
.method public final getMessage()Ljava/lang/String;
    .locals 1

    iget-object p0, p0, LgZVzOU;->ADIKda:LMLInfer_WIy18LJq;

    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    const-string v0, "Missing "

    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
