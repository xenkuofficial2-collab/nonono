.class Ldev/palettelab/PaletteLabPanel$2;
.super Ljava/lang/Object;
.source "PaletteLabPanel.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteLabPanel;->create()Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Ldev/palettelab/PaletteLabPanel;


# direct methods
.method constructor <init>(Ldev/palettelab/PaletteLabPanel;)V
    .registers 2

    .prologue
    .line 108
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$2;->this$0:Ldev/palettelab/PaletteLabPanel;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 6

    .prologue
    .line 111
    :try_start_0
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$2;->this$0:Ldev/palettelab/PaletteLabPanel;

    invoke-virtual {v0}, Ldev/palettelab/PaletteLabPanel;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v0

    const-string v1, "palettes_pack.txt"

    invoke-virtual {v0, v1}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object v0

    .line 112
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 113
    const/16 v2, 0x4000

    new-array v2, v2, [B

    .line 114
    :goto_15
    invoke-virtual {v0, v2}, Ljava/io/InputStream;->read([B)I

    move-result v3

    if-lez v3, :cond_30

    const/4 v4, 0x0

    invoke-virtual {v1, v2, v4, v3}, Ljava/io/ByteArrayOutputStream;->write([BII)V
    :try_end_1f
    .catch Ljava/lang/Throwable; {:try_start_0 .. :try_end_1f} :catch_20

    goto :goto_15

    .line 117
    :catch_20
    move-exception v0

    .line 118
    :goto_21
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$2;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->ui:Landroid/os/Handler;
    invoke-static {v0}, Ldev/palettelab/PaletteLabPanel;->access$300(Ldev/palettelab/PaletteLabPanel;)Landroid/os/Handler;

    move-result-object v0

    new-instance v1, Ldev/palettelab/PaletteLabPanel$2$1;

    invoke-direct {v1, p0}, Ldev/palettelab/PaletteLabPanel$2$1;-><init>(Ldev/palettelab/PaletteLabPanel$2;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 119
    return-void

    .line 115
    :cond_30
    :try_start_30
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 116
    new-instance v0, Ljava/lang/String;

    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v1

    # getter for: Ldev/palettelab/PaletteLabPanel;->UTF8:Ljava/nio/charset/Charset;
    invoke-static {}, Ldev/palettelab/PaletteLabPanel;->access$000()Ljava/nio/charset/Charset;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    invoke-static {v0}, Ldev/palettelab/PaletteCore;->loadPack(Ljava/lang/String;)V
    :try_end_43
    .catch Ljava/lang/Throwable; {:try_start_30 .. :try_end_43} :catch_20

    goto :goto_21
.end method
